package com.anthropic.claude.chat.bottomsheet;

import e00.lk;
import h14.h3;

/* JADX INFO: loaded from: classes4.dex */
public final class c7 extends g51.f implements p69.j {
    public final /* synthetic */ h3 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(h3 h3Var) {
        super(2, null);
        this.CH = h3Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        h3 h3Var = this.CH;
        if (h3Var.Q()) {
            h3Var.X(lk.INSTANCE);
        }
        return p51.b2.B;
    }
}
