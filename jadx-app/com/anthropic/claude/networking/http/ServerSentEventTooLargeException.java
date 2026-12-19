package com.anthropic.claude.networking.http;

import d98.fq;

/* JADX INFO: loaded from: classes6.dex */
public final class ServerSentEventTooLargeException extends Exception {
    public ServerSentEventTooLargeException(long j) {
        super(fq.K(j, "Event stream stopped: a line or event was larger than the ", "-byte limit"));
    }
}
