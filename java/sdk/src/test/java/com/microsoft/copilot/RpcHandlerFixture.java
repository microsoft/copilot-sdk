/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

package com.microsoft.copilot;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;

import org.junit.jupiter.api.AfterEach;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Invoke registered SDK handlers directly and read their responses from the
 * peer socket.
 */
abstract class RpcHandlerFixture {
    static final ObjectMapper MAPPER = JsonRpcClient.getObjectMapper();
    static final int SOCKET_TIMEOUT_MS = 5000;

    private Socket clientSideSocket;
    Socket serverSideSocket;
    JsonRpcClient rpc;
    Map<String, CopilotSession> sessions;
    RpcHandlerDispatcher dispatcher;
    GitHubTokenProviderRegistry gitHubTokenProviders;
    private InputStream responseStream;
    private Map<String, BiConsumer<String, JsonNode>> handlers;

    void registerDispatcher(RpcHandlerDispatcher.LifecycleEventDispatcher lifecycle) throws Exception {
        var loopback = InetAddress.getLoopbackAddress();
        try (ServerSocket ss = new ServerSocket(0, 1, loopback)) {
            clientSideSocket = new Socket(loopback, ss.getLocalPort());
            serverSideSocket = ss.accept();
        }
        serverSideSocket.setSoTimeout(SOCKET_TIMEOUT_MS);
        rpc = JsonRpcClient.fromSocket(clientSideSocket);
        responseStream = serverSideSocket.getInputStream();
        sessions = new ConcurrentHashMap<>();
        gitHubTokenProviders = new GitHubTokenProviderRegistry();
        dispatcher = new RpcHandlerDispatcher(sessions, lifecycle, null, gitHubTokenProviders, sessions.values());
        dispatcher.registerHandlers(rpc);

        // Keep the live map: a test can re-register handlers on a different executor.
        var field = JsonRpcClient.class.getDeclaredField("notificationHandlers");
        field.setAccessible(true);
        @SuppressWarnings("unchecked")
        var registered = (Map<String, BiConsumer<String, JsonNode>>) field.get(rpc);
        handlers = registered;
    }

    @AfterEach
    void closeDispatcher() throws Exception {
        if (rpc != null) {
            rpc.close();
        }
        if (serverSideSocket != null) {
            serverSideSocket.close();
        }
        if (clientSideSocket != null) {
            clientSideSocket.close();
        }
    }

    void invokeHandler(String method, String requestId, JsonNode params) {
        handlers.get(method).accept(requestId, params);
    }

    JsonNode readResponse() throws IOException {
        StringBuilder header = new StringBuilder();
        while (!header.toString().endsWith("\r\n\r\n")) {
            int b = responseStream.read();
            if (b == -1) {
                throw new IOException("Unexpected end of stream");
            }
            header.append((char) b);
        }
        String headerStr = header.toString().trim();
        int idx = headerStr.indexOf(':');
        int contentLength = Integer.parseInt(headerStr.substring(idx + 1).trim());
        return MAPPER.readTree(responseStream.readNBytes(contentLength));
    }
}
