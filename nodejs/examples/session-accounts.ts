/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

import type { CopilotSession } from "../src/index.js";

export async function readSessionAccounts(session: CopilotSession) {
    const accounts = await session.rpc.accounts.list({ refresh: true });
    console.log(`Available session accounts: ${accounts.length}`);
    return accounts;
}
