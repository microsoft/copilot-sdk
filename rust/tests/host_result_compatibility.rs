#![cfg(test)]

use copilot_sdk::rpc::{HostReadyRequest, HostStartResult};
use serde_json::json;

#[test]
fn host_results_preserve_existing_construction_and_patterns() {
    let HostStartResult {
        environment_id: _,
        host_id: _,
        pid: _,
        token: _,
        url: _,
    } = HostStartResult {
        environment_id: None,
        host_id: "host".into(),
        pid: None,
        token: Some("secret".into()),
        url: Some("ws://127.0.0.1:12345".into()),
    };
    let HostReadyRequest {
        address: _,
        environment_id: _,
        token: _,
    } = HostReadyRequest {
        address: Some("ws://127.0.0.1:12345".into()),
        environment_id: Some("environment".into()),
        token: Some("secret".into()),
    };
}

#[test]
fn host_start_result_preserves_wire_contract_and_optionality() -> Result<(), serde_json::Error> {
    let minimal = HostStartResult {
        environment_id: None,
        host_id: "host".into(),
        pid: None,
        token: None,
        url: None,
    };
    assert_eq!(serde_json::to_value(&minimal)?, json!({"hostId": "host"}));

    let decoded_minimal: HostStartResult = serde_json::from_value(json!({"hostId": "host"}))?;
    assert_eq!(decoded_minimal.host_id, "host");
    assert_eq!(decoded_minimal.environment_id, None);
    assert_eq!(decoded_minimal.pid, None);
    assert_eq!(decoded_minimal.token, None);
    assert_eq!(decoded_minimal.url, None);

    let wire = json!({
        "environmentId": "env-1",
        "hostId": "host",
        "pid": 4242,
        "token": "secret",
        "url": "ws://127.0.0.1:12345",
    });
    let mut expanded = wire.clone();
    expanded["publicIdentity"] = json!({"hostKey": "ssh-ed25519 AAAA"});
    let decoded: HostStartResult = serde_json::from_value(expanded)?;
    assert_eq!(decoded.environment_id.as_deref(), Some("env-1"));
    assert_eq!(decoded.host_id, "host");
    assert_eq!(decoded.pid, Some(4242));
    assert_eq!(decoded.token.as_deref(), Some("secret"));
    assert_eq!(decoded.url.as_deref(), Some("ws://127.0.0.1:12345"));
    assert_eq!(serde_json::to_value(&decoded)?, wire);

    let missing_host_id = serde_json::from_value::<HostStartResult>(json!({
        "url": "ws://127.0.0.1:12345",
    }))
    .expect_err("HostStartResult must require hostId");
    assert!(
        missing_host_id.to_string().contains("hostId"),
        "{missing_host_id}"
    );
    Ok(())
}

#[test]
fn host_ready_request_preserves_wire_contract_and_optionality() -> Result<(), serde_json::Error> {
    let empty = HostReadyRequest {
        address: None,
        environment_id: None,
        token: None,
    };
    assert_eq!(serde_json::to_value(&empty)?, json!({}));

    let decoded_empty: HostReadyRequest = serde_json::from_value(json!({}))?;
    assert_eq!(decoded_empty.address, None);
    assert_eq!(decoded_empty.environment_id, None);
    assert_eq!(decoded_empty.token, None);

    let partial = HostReadyRequest {
        address: Some("ws://127.0.0.1:12345".into()),
        environment_id: None,
        token: None,
    };
    assert_eq!(
        serde_json::to_value(&partial)?,
        json!({"address": "ws://127.0.0.1:12345"}),
    );

    let wire = json!({
        "address": "ws://127.0.0.1:12345",
        "environmentId": "environment",
        "token": "secret",
    });
    let mut expanded = wire.clone();
    expanded["futureField"] = json!(true);
    let decoded: HostReadyRequest = serde_json::from_value(expanded)?;
    assert_eq!(decoded.address.as_deref(), Some("ws://127.0.0.1:12345"));
    assert_eq!(decoded.environment_id.as_deref(), Some("environment"));
    assert_eq!(decoded.token.as_deref(), Some("secret"));
    assert_eq!(serde_json::to_value(&decoded)?, wire);
    Ok(())
}
