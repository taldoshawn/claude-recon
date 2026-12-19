package com.anthropic.claude.chat.parse.sse;

import com.anthropic.claude.api.errors.b;

/* JADX INFO: loaded from: classes4.dex */
public final class ServerSentEventError extends RuntimeException {
    public final b CF;
    public final boolean CG;

    public ServerSentEventError(b bVar, boolean z) {
        this.CF = bVar;
        this.CG = z;
    }
}
