package com.anthropic.claude.chat.parse.sse;

/* JADX INFO: loaded from: classes4.dex */
public final class ServerSentEventException extends RuntimeException {
    public final Throwable CF;

    public ServerSentEventException(Throwable th) {
        super(th);
        this.CF = th;
    }
}
