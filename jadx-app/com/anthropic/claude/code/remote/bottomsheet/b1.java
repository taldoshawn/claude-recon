package com.anthropic.claude.code.remote.bottomsheet;

import f33.cs8;
import h9.cf;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b1 extends p70.n implements p69.b {
    @Override // p69.b
    public final Object invoke() {
        cs8 cs8Var = (cs8) this.receiver;
        List listB = cs8Var.B();
        cf cfVar = cs8Var.C;
        if (listB.size() >= 2) {
            cs8Var.B.setValue(p52.b2.BV(cs8Var.B(), 1));
            cfVar.P(cfVar.N() + 1);
        }
        return p51.b2.B;
    }
}
