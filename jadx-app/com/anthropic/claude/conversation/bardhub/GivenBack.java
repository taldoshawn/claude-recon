package com.anthropic.claude.conversation.bardhub;

import com.anthropic.claude.api.result.NotSentAfterCheckException;
import d85.x;
import f62.b2;

/* JADX INFO: loaded from: classes5.dex */
public final class GivenBack extends IllegalStateException implements x {
    public final b2 CF;

    public GivenBack(b2 b2Var) {
        super("given back unsent: " + b2Var, new NotSentAfterCheckException());
        this.CF = b2Var;
    }
}
