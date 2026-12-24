/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: session-events.schema.json

package com.microsoft.copilot.generated;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Function;

@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class WireJson {
    private WireJson() {}

    static <T> T required(T value, String name) {
        return required(value, name, value != null);
    }

    static <T> T required(T value, String name, boolean present) {
        if (!present) throw new IllegalStateException("Missing required property: " + name);
        return value;
    }

    static JsonNode readObject(JsonParser parser, DeserializationContext context, Class<?> type) throws IOException {
        JsonNode tree = context.readTree(parser);
        if (!tree.isObject()) return context.reportInputMismatch(type, "Expected a JSON object");
        return tree;
    }

    static <T> T readProperty(DeserializationContext context, JsonNode tree, String name,
            TypeReference<T> type) throws IOException {
        if (!tree.has(name)) return null;
        return context.readTreeAsValue(tree.get(name), context.getTypeFactory().constructType(type));
    }

    static Set<String> explicitNulls(JsonNode tree, String... names) {
        Set<String> keys = new LinkedHashSet<>();
        for (String name : names) {
            if (tree.has(name) && tree.get(name).isNull()) keys.add(name);
        }
        return keys;
    }

    static <T extends Enum<T>> T enumValue(T[] values, Function<T, String> wireName, String value, String type) {
        for (T candidate : values) {
            if (wireName.apply(candidate).equals(value)) return candidate;
        }
        throw new IllegalArgumentException("Unknown " + type + " value: " + value);
    }
}
