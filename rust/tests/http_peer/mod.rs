// Copyright (c) Microsoft Corporation. All rights reserved.

//! Runtime side of the SDK's HTTP request-handler transport.

use copilot_sdk::SDK_PROTOCOL_VERSION;
use serde_json::{Value, json};
use tokio::io::{AsyncBufReadExt, AsyncReadExt, AsyncWriteExt, BufReader};
use tokio::net::TcpListener;
use tokio::net::tcp::{OwnedReadHalf, OwnedWriteHalf};

pub fn frame_bytes(message: &Value) -> Vec<u8> {
    let body = serde_json::to_vec(message).expect("a JSON-RPC message serialises");
    let mut frame = format!("Content-Length: {}\r\n\r\n", body.len()).into_bytes();
    frame.extend_from_slice(&body);
    frame
}

pub async fn read_frame(read: &mut BufReader<OwnedReadHalf>) -> Value {
    let mut length = None;
    loop {
        let mut line = String::new();
        let read_bytes = read.read_line(&mut line).await.expect("a header line");
        assert_ne!(read_bytes, 0, "the SDK closed the socket");
        if line == "\r\n" {
            break;
        }
        if let Some(value) = line.strip_prefix("Content-Length:") {
            length = Some(value.trim().parse::<usize>().expect("a decimal length"));
        }
    }
    let mut body = vec![0; length.expect("a Content-Length header")];
    read.read_exact(&mut body).await.expect("the frame body");
    serde_json::from_slice(&body).expect("a JSON frame body")
}

pub async fn accept_provider(listener: &TcpListener) -> (BufReader<OwnedReadHalf>, OwnedWriteHalf) {
    let (socket, _) = listener.accept().await.expect("the SDK connects");
    socket.set_nodelay(true).expect("TCP_NODELAY");
    let (read, mut write) = socket.into_split();
    let mut read = BufReader::new(read);
    for method in ["connect", "llmInference.setProvider"] {
        let message = read_frame(&mut read).await;
        assert_eq!(message["method"], method);
        let result = if method == "connect" {
            json!({"ok": true, "version": "test", "protocolVersion": SDK_PROTOCOL_VERSION})
        } else {
            json!({"success": true})
        };
        let reply = json!({"jsonrpc": "2.0", "id": message["id"], "result": result});
        write
            .write_all(&frame_bytes(&reply))
            .await
            .expect("the handshake reply");
    }
    (read, write)
}
