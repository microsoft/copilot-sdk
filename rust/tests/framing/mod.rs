// Copyright (c) Microsoft Corporation. All rights reserved.

//! Test peer framing, independent of the SDK codec. Callers own their timeouts.

use serde_json::Value;
use tokio::io::{AsyncRead, AsyncReadExt, AsyncWrite, AsyncWriteExt};

pub async fn write_framed(writer: &mut (impl AsyncWrite + Unpin), body: &[u8]) {
    let header = format!("Content-Length: {}\r\n\r\n", body.len());
    writer.write_all(header.as_bytes()).await.unwrap();
    writer.write_all(body).await.unwrap();
    writer.flush().await.unwrap();
}

pub async fn read_framed(reader: &mut (impl AsyncRead + Unpin)) -> Value {
    serde_json::from_slice(&read_framed_bytes(reader).await).unwrap()
}

pub async fn read_framed_bytes(reader: &mut (impl AsyncRead + Unpin)) -> Vec<u8> {
    let mut header = String::new();
    while !header.ends_with("\r\n\r\n") {
        header.push(char::from(reader.read_u8().await.unwrap()));
    }
    let length = header
        .trim()
        .strip_prefix("Content-Length: ")
        .expect("expected Content-Length header")
        .parse()
        .expect("expected numeric frame length");
    let mut body = vec![0; length];
    reader.read_exact(&mut body).await.unwrap();
    body
}
