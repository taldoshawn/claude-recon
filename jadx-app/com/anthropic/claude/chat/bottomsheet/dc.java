package com.anthropic.claude.chat.bottomsheet;

import d98.d07;

/* JADX INFO: loaded from: classes4.dex */
public final class dc extends g51.f implements p69.j {
    public final /* synthetic */ d07 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc(d07 d07Var) {
        super(2, null);
        this.CH = d07Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        d07 d07Var = this.CH;
        if (d07Var != null && d07Var.CP()) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.K(g59.z.CH, "Message has unexpected temporary id while giving feedback", new g59.b2[0], null, null, 56);
        }
        return p51.b2.B;
    }
}
