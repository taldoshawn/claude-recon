package com.anthropic.claude.code.remote.bottomsheet;

import f33.cs8;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends g51.f implements p69.j {
    public final /* synthetic */ cs8 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(cs8 cs8Var) {
        super(2, null);
        this.CH = cs8Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        this.CH.B.setValue(p52.b9.CF);
        return p51.b2.B;
    }
}
