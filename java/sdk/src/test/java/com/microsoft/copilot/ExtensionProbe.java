/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

package com.microsoft.copilot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.copilot.generated.rpc.ExtensionLaunchProfile;
import com.microsoft.copilot.generated.rpc.ExtensionLaunchProviderResolveResult;
import com.microsoft.copilot.rpc.ClientExtensionOptions;
import com.microsoft.copilot.rpc.CopilotClientMode;
import com.microsoft.copilot.rpc.CopilotClientOptions;
import com.microsoft.copilot.rpc.CreateSessionOptions;
import com.microsoft.copilot.rpc.PermissionHandler;
import com.microsoft.copilot.rpc.SessionExtensionOptions;
import com.microsoft.copilot.rpc.SessionPermissionOptions;
import com.microsoft.copilot.rpc.SessionToolOptions;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@AllowCopilotExperimental
final class ExtensionProbe {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private ExtensionProbe() {
    }

    static CopilotClientOptions clientOptions(CopilotClientMode mode, Path assets, String node) {
        return new CopilotClientOptions().setMode(mode)
                .setExtensions(new ClientExtensionOptions().setLaunchProvider(
                        request -> CompletableFuture.completedFuture(ExtensionLaunchProviderResolveResult.builder()
                                .launch(ExtensionLaunchProfile.builder().executable(node)
                                        .args(List.of(assets.resolve("preloads/extension_bootstrap.mjs").toString()))
                                        .env(Map.of("COPILOT_CLI_DIST_DIR", assets.toString(), "EXTENSION_PATH",
                                                request.modulePath()))
                                        .build())
                                .build())));
    }

    static CreateSessionOptions config(E2ETestContext ctx, String sdk) {
        return ctx.newSessionConfig().setConfigDirectory(ctx.getHomeDir().toString()).setEnableConfigDiscovery(false)
                .setExtensions(new SessionExtensionOptions().setEnabled(true).setSdkPath(sdk))
                .setTools(new SessionToolOptions().setAvailableTools(List.of()))
                .setPermissions(new SessionPermissionOptions().setOnRequest(PermissionHandler.APPROVE_ALL));
    }

    static Path write(E2ETestContext ctx, Path directory, String name) throws Exception {
        Files.createDirectories(directory);
        var boots = ctx.getWorkDir().resolve(name + ".boots");
        Files.writeString(directory.resolve("extension.mjs"),
                """
                        import { writeFileSync } from "node:fs";
                        import { joinSession, createCanvas } from "@microsoft/copilot-sdk/extension";
                        writeFileSync(%s, JSON.stringify({ sessionId: process.env.SESSION_ID, pid: process.pid }));
                        await joinSession({ canvases: { definitions: [createCanvas({
                            id: %s, displayName: "Java source probe", description: "Exercises a real extension.",
                            open: () => ({ title: "Project source opened" }),
                            actions: [{
                                name: "triple", description: "Triples the supplied integer.",
                                inputSchema: { type: "object", properties: { value: { type: "integer" } }, required: ["value"] },
                                handler: ({ input }) => ({ tripled: input.value * 3 }),
                            }],
                        })] } });
                        """
                        .formatted(MAPPER.writeValueAsString(boots.toString()),
                                MAPPER.writeValueAsString("canvas-" + name)));
        return boots;
    }

    static Path assets(Path cli) {
        for (var directory = cli.toAbsolutePath().getParent(); directory != null; directory = directory.getParent()) {
            if (Files.isRegularFile(directory.resolve("preloads/extension_bootstrap.mjs"))
                    && Files.isRegularFile(directory.resolve("copilot-sdk/extension.js"))) {
                return directory;
            }
        }
        throw new IllegalStateException("Missing extension assets beside the selected runtime: " + cli);
    }

    static void initRepository(E2ETestContext ctx) throws Exception {
        var builder = new ProcessBuilder("git", "-c", "init.templateDir=", "init", "--quiet")
                .directory(ctx.getWorkDir().toFile()).redirectErrorStream(true);
        builder.environment().keySet().removeAll(List.of("GIT_DIR", "GIT_WORK_TREE", "GIT_COMMON_DIR"));
        builder.environment().put("GIT_CONFIG_NOSYSTEM", "1");
        builder.environment().put("GIT_CONFIG_GLOBAL", ctx.getHomeDir().resolve("empty-gitconfig").toString());
        var process = builder.start();
        try {
            assertEquals(0, process.waitFor(), new String(process.getInputStream().readAllBytes()));
        } finally {
            if (process.isAlive()) {
                process.destroyForcibly().waitFor();
            }
        }
    }
}
