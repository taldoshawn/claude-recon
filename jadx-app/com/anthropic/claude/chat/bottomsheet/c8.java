package com.anthropic.claude.chat.bottomsheet;

import e00.fs;
import h14.g1;

/* JADX INFO: loaded from: classes4.dex */
public final class c8 implements g82.p {
    public final /* synthetic */ b08.c1 CF;

    public c8(b08.c1 c1Var) {
        this.CF = c1Var;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-475407657);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(this) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            g1.B.C(0, 3072, 6, bfVar, null, (String) this.CF.H);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fs(this, i, (byte) 0);
        }
    }
}
