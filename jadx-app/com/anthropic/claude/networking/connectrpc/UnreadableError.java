package com.anthropic.claude.networking.connectrpc;

/* JADX INFO: loaded from: classes5.dex */
final class UnreadableError extends Exception {
    public final Exception CF;

    public UnreadableError(Exception exc) {
        this.CF = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.CF;
    }
}
