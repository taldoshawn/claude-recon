package com.anthropic.claude.chat.bottomsheet;

import c84.g6;

/* JADX INFO: loaded from: classes4.dex */
public final class fd extends g51.f implements p69.j {
    public final /* synthetic */ g6 CH;
    public final /* synthetic */ p69.b CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd(g6 g6Var, p69.b bVar) {
        super(2, null);
        this.CH = g6Var;
        this.CJ = bVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (this.CH == null) {
            this.CJ.invoke();
        }
        return p51.b2.B;
    }
}
