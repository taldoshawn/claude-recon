package com.anthropic.claude.sessions.api;

/* JADX INFO: loaded from: classes6.dex */
public final class SessionEventsTooLarge extends Exception {
    public SessionEventsTooLarge(Throwable th) {
        super("a session's newest events are too large for this device", th);
    }
}
