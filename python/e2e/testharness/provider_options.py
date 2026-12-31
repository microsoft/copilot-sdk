from typing import Any


def normalize_headers(headers) -> dict[str, str]:
    flat: dict[str, str] = {}
    if isinstance(headers, list):
        for entry in headers:
            if isinstance(entry, dict):
                key = entry.get("name") or entry.get("key")
                if key is not None:
                    flat[str(key).lower()] = str(entry.get("value"))
    elif isinstance(headers, dict):
        for key, value in headers.items():
            flat[str(key).lower()] = (
                ", ".join(str(v) for v in value) if isinstance(value, list) else str(value)
            )
    return flat


def byok_inference(provider: dict[str, Any], model: str | None = None) -> dict[str, Any]:
    model_fields = {
        "model_id",
        "wire_model",
        "max_prompt_tokens",
        "max_context_window_tokens",
        "max_output_tokens",
        "capabilities",
    }
    connection = {key: value for key, value in provider.items() if key not in model_fields}
    row = {key: value for key, value in provider.items() if key in model_fields}
    return {
        "default_provider": "byok",
        "providers": [{"name": "byok", **connection}],
        "models": [
            {
                "id": model or provider.get("model_id") or "claude-sonnet-5",
                "provider": "byok",
                **row,
            }
        ],
    }
