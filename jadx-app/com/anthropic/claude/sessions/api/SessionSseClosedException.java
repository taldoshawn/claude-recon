package com.anthropic.claude.sessions.api;

/* JADX INFO: loaded from: classes6.dex */
public final class SessionSseClosedException extends Exception {
    public final Integer CF;
    public final String CG;
    public final Throwable CH;
    public final com.anthropic.claude.api.errors.b CJ;

    public SessionSseClosedException(Integer num, String str, Throwable th, com.anthropic.claude.api.errors.b bVar) {
        super("SSE closed: http=" + num, th);
        this.CF = num;
        this.CG = str;
        this.CH = th;
        this.CJ = bVar;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.CH;
    }
}
