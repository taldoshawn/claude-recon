package com.anthropic.claude.connector.auth;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectorSignInPageNotOpened extends IllegalStateException {
    public ConnectorSignInPageNotOpened() {
        super("Refused to launch MCP auth URL");
    }
}
