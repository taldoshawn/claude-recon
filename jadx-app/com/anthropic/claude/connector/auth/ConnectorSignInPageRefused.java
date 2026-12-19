package com.anthropic.claude.connector.auth;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectorSignInPageRefused extends IllegalStateException {
    public ConnectorSignInPageRefused() {
        super("Refused to launch MCP auth URL");
    }
}
