package com.anthropic.claude.conversation.bardhub;

import f62.jn;

/* JADX INFO: loaded from: classes3.dex */
public final class KeptFillFailure extends IllegalStateException {
    public final jn CF;

    public KeptFillFailure(jn jnVar) {
        super(jnVar.name());
        this.CF = jnVar;
    }

    public final jn B() {
        return this.CF;
    }
}
