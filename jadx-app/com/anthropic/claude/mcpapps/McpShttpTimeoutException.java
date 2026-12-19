package com.anthropic.claude.mcpapps;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class McpShttpTimeoutException extends InterruptedIOException {
    public McpShttpTimeoutException(IOException iOException, String str) {
        super(str);
        initCause(iOException);
    }
}
