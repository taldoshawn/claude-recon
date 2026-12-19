package com.anthropic.claude.mcpapps;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class McpAppApi$ShttpException extends IOException {
    public final int CF;

    public McpAppApi$ShttpException(int i, String str) {
        super(str);
        this.CF = i;
    }
}
