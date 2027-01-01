/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

/**
 * API methods for the {@code permissions} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerPermissionsApi {

    private final RpcCaller caller;

    /** API methods for the {@code permissions.extensionApprovals} sub-namespace. */
    public final ServerPermissionsExtensionApprovalsApi extensionApprovals;
    /** API methods for the {@code permissions.locations} sub-namespace. */
    final ServerPermissionsLocationsApi locations;
    /** API methods for the {@code permissions.folderTrust} sub-namespace. */
    public final ServerPermissionsFolderTrustApi folderTrust;

    /** @param caller the RPC transport function */
    ServerPermissionsApi(RpcCaller caller) {
        this.caller = caller;
        this.extensionApprovals = new ServerPermissionsExtensionApprovalsApi(caller);
        this.locations = new ServerPermissionsLocationsApi(caller);
        this.folderTrust = new ServerPermissionsFolderTrustApi(caller);
    }

}
