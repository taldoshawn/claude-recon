package com.anthropic.claude.mcpapps;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class McpAppApi$McpAppBootstrapMissException extends IOException {
    public final String CF;
    public final Integer CG;

    public McpAppApi$McpAppBootstrapMissException(Integer num, String str) {
        super("Bootstrap entry unusable: ".concat(str));
        this.CF = str;
        this.CG = num;
    }
}
