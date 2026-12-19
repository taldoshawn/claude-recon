package com.anthropic.claude.sessions.api;

/* JADX INFO: loaded from: classes6.dex */
public final class SseInitialLoadFailedException extends Exception {
    public SseInitialLoadFailedException(int i) {
        super(z7.d.R("listClientEventsV2 initial load failed: HTTP ", i));
    }
}
