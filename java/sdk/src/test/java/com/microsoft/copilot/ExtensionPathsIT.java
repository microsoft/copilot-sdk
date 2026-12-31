/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

package com.microsoft.copilot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.microsoft.copilot.generated.rpc.ExtensionSource;
import com.microsoft.copilot.generated.rpc.ExtensionStatus;
import com.microsoft.copilot.generated.rpc.SessionCanvasActionInvokeParams;
import com.microsoft.copilot.generated.rpc.SessionCanvasCloseParams;
import com.microsoft.copilot.generated.rpc.SessionCanvasOpenParams;
import com.microsoft.copilot.rpc.CopilotClientMode;
import com.microsoft.copilot.rpc.PermissionHandler;
import com.microsoft.copilot.rpc.ResumeSessionOptions;
import com.microsoft.copilot.rpc.SessionExtensionOptions;
import com.microsoft.copilot.rpc.SessionPermissionOptions;
import com.microsoft.copilot.rpc.SessionToolOptions;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

@AllowCopilotExperimental
@Timeout(value = 900, unit = TimeUnit.SECONDS, threadMode = Timeout.ThreadMode.SAME_THREAD)
class ExtensionPathsIT {
    @ParameterizedTest
    @EnumSource(CopilotClientMode.class)
    void clonedPathListsKeepCreateAndResumeSelectionIndependent(CopilotClientMode mode) throws Exception {
        try (var ctx = E2ETestContext.create()) {
            ctx.initializeProxy();
            ExtensionProbe.initRepository(ctx);
            var assets = ExtensionProbe.assets(Path.of(ctx.getCliPath()));
            var sdk = assets.resolve("copilot-sdk").toString();
            var selected = ctx.getWorkDir().resolve("selected");
            var excluded = ctx.getWorkDir().resolve("excluded");
            ExtensionProbe.write(ctx, selected, "selected");
            var excludedBoots = ExtensionProbe.write(ctx, excluded, "excluded");
            var entry = selected.resolve("extension.mjs").toString();
            var paths = new ArrayList<>(List.of(entry));
            var create = ExtensionProbe.config(ctx, sdk).setExtensionPaths(paths).clone();
            paths.set(0, excluded.resolve("extension.mjs").toString());
            var node = TestUtil.findExecutableInPath("node");
            assertNotNull(node, "The extension launch fixture requires Node.js");
            try (var client = ctx.createClient(ExtensionProbe.clientOptions(mode, assets, node));
                    var session = client.createSession(create).get()) {
                assertSelectedPath(session, entry);
                assertFalse(Files.exists(excludedBoots));
                var resumePaths = new ArrayList<>(List.of(entry));
                var resume = new ResumeSessionOptions().setWorkingDirectory(ctx.getWorkDir().toString())
                        .setConfigDirectory(ctx.getHomeDir().toString()).setEnableConfigDiscovery(false)
                        .setExtensions(new SessionExtensionOptions().setEnabled(true).setSdkPath(sdk))
                        .setExtensionPaths(resumePaths).setTools(new SessionToolOptions().setAvailableTools(List.of()))
                        .setPermissions(new SessionPermissionOptions().setOnRequest(PermissionHandler.APPROVE_ALL))
                        .clone();
                resumePaths.clear();
                resumePaths.add(excluded.resolve("extension.mjs").toString());
                try (var resumed = client.resumeSession(session.getSessionId(), resume).get()) {
                    assertEquals(session.getSessionId(), resumed.getSessionId());
                    assertSelectedPath(resumed, entry);
                    assertFalse(Files.exists(excludedBoots));
                }
            }
        }
    }

    private static void assertSelectedPath(CopilotSession session, String entry) throws Exception {
        session.getRpc().tools.initializeAndValidate().get();
        session.getRpc().extensions.reload().get();
        var extensions = session.getRpc().extensions.reconcile().get().extensions();
        assertEquals(1, extensions.size());
        var extension = extensions.get(0);
        assertEquals(entry, extension.modulePath());
        assertEquals(ExtensionSource.EXPLICIT, extension.source());
        assertEquals(ExtensionStatus.RUNNING, extension.status());
        var instance = "java-path-" + session.getSessionId();
        var opened = session.getRpc().canvas.open(SessionCanvasOpenParams.builder().canvasId("canvas-selected")
                .instanceId(instance).input(Map.of()).build()).get();
        assertEquals(extension.id(), opened.extensionId());
        var result = session.getRpc().canvas.action.invoke(SessionCanvasActionInvokeParams.builder()
                .instanceId(instance).actionName("triple").input(Map.of("value", 17)).build()).get();
        assertEquals(Map.of("tripled", 51), result.result());
        session.getRpc().canvas.close(SessionCanvasCloseParams.builder().instanceId(instance).build()).get();
    }
}
