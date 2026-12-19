package com.anthropic.claude.mcpapps;

import d98.fq;
import java.io.IOException;
import p80.j;

/* JADX INFO: loaded from: classes5.dex */
public final class HandoffReadLimitExceeded extends McpShttpTimeoutException {
    public HandoffReadLimitExceeded(long j, IOException iOException) {
        super(iOException, fq.K(j.P(j), "no response headers within ", " ms"));
    }
}
