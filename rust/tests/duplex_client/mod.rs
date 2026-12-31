// Copyright (c) Microsoft Corporation. All rights reserved.

use std::path::PathBuf;

use copilot_sdk::{Client, ClientMode};
use tokio::io::{DuplexStream, duplex};

/// Return the client and the peer's reader and writer, with independent backpressure in each direction.
#[track_caller]
pub fn coding_agent(capacity: usize, work_dir: PathBuf) -> (Client, DuplexStream, DuplexStream) {
    let (client_write, reader) = duplex(capacity);
    let (writer, client_read) = duplex(capacity);
    let client = Client::from_streams(ClientMode::CodingAgent, client_read, client_write, work_dir)
        .expect("a client over the streams");
    (client, reader, writer)
}
