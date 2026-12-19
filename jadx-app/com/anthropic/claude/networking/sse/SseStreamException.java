package com.anthropic.claude.networking.sse;

import d27.d;
import d27.n;

/* JADX INFO: loaded from: classes2.dex */
public final class SseStreamException extends Exception {
    public final d CF;

    public SseStreamException(d dVar) {
        super("SSE stream failed: ".concat(n.B(dVar)));
        this.CF = dVar;
    }
}
