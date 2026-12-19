package com.anthropic.claude.sessions.api;

/* JADX INFO: loaded from: classes6.dex */
public final class AnsweredAsViewer extends Exception {
    public AnsweredAsViewer() {
        super("The session's own read answered with its shared view");
    }
}
