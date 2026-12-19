package com.anthropic.claude.conversation.bardhub;

import com.anthropic.claude.api.errors.b;

/* JADX INFO: loaded from: classes5.dex */
public final class RefusedForThisAttempt extends IllegalStateException {
    public final b CF;

    public RefusedForThisAttempt(b bVar) {
        super("refused for this attempt alone");
        this.CF = bVar;
    }
}
