package com.anthropic.claude.networking.http;

/* JADX INFO: loaded from: classes6.dex */
public final class ServerSentEventOutOfMemoryException extends Exception {
    public ServerSentEventOutOfMemoryException() {
        super("Event stream stopped: memory ran out");
    }
}
