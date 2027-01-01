/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

package com.microsoft.copilot;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

import com.fasterxml.jackson.databind.JsonNode;

/** A real SDK client connected to a test-owned, Content-Length framed peer. */
class RpcSocketPair implements AutoCloseable {
    private final Socket clientSocket;
    final Socket serverSocket;
    final JsonRpcClient rpcClient;

    RpcSocketPair() throws IOException {
        this(0);
    }

    RpcSocketPair(int readTimeoutMillis) throws IOException {
        var loopback = InetAddress.getLoopbackAddress();
        try (var listener = new ServerSocket(0, 1, loopback)) {
            clientSocket = new Socket(loopback, listener.getLocalPort());
            serverSocket = listener.accept();
        }
        if (readTimeoutMillis != 0) {
            serverSocket.setSoTimeout(readTimeoutMillis);
        }
        rpcClient = JsonRpcClient.fromSocket(clientSocket);
    }

    JsonRpcClient client() {
        return rpcClient;
    }

    @Override
    public void close() throws Exception {
        rpcClient.close();
        clientSocket.close();
        serverSocket.close();
    }

    static void writeFrame(OutputStream out, byte[] body) throws IOException {
        out.write(("Content-Length: " + body.length + "\r\n\r\n").getBytes(StandardCharsets.US_ASCII));
        out.write(body);
        out.flush();
    }

    static void writeMessage(OutputStream out, Object message) throws IOException {
        writeFrame(out, JsonRpcClient.getObjectMapper().writeValueAsBytes(message));
    }

    private static String readHeader(InputStream in) throws IOException {
        var header = new StringBuilder();
        int b;
        while ((b = in.read()) != -1) {
            header.append((char) b);
            if (b == '\n' && header.length() >= 2 && header.charAt(header.length() - 2) == '\r') {
                break;
            }
        }
        return header.toString();
    }

    private static JsonNode readBody(InputStream in, String header) throws IOException {
        in.read();
        in.read();
        String hdr = header.trim();
        int length = Integer.parseInt(hdr.substring(hdr.indexOf(':') + 1).trim());
        return JsonRpcClient.getObjectMapper().readTree(in.readNBytes(length));
    }

    /** Background reader loops end when the client closes the socket. */
    static JsonNode readMessageOrEof(InputStream in) throws IOException {
        String header = readHeader(in);
        return header.endsWith("\r\n") ? readBody(in, header) : null;
    }

    /**
     * Synchronous assertions require a message, even if the peer has already
     * closed.
     */
    static class Peer {
        private final InputStream in;
        final OutputStream out;

        Peer(Socket socket) {
            try {
                in = socket.getInputStream();
                out = socket.getOutputStream();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        JsonNode readOneMessage() throws IOException {
            return readBody(in, readHeader(in));
        }
    }
}
