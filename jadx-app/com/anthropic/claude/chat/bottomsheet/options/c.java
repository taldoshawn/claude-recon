package com.anthropic.claude.chat.bottomsheet.options;

import e00.fs;
import e00.g1;
import e04.q;
import g51.r;
import g82.p;
import h14.h3;
import h9.bf;
import h9.ct;
import h9.m;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements p {
    public final /* synthetic */ e04.d CF;
    public final /* synthetic */ h3 CG;
    public final /* synthetic */ p69.b CH;

    public c(e04.d dVar, h3 h3Var, p69.b bVar) {
        this.CF = dVar;
        this.CG = h3Var;
        this.CH = bVar;
    }

    @Override // g82.p
    public final void WP(m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1311680770);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
            e04.d dVar = this.CF;
            boolean zB = dVar.K0.B();
            h3 h3Var = this.CG;
            p69.b bVar = (p69.b) r.C(bfVar, bfVar.N(h3Var), new g1(h3Var, (byte) 4));
            boolean zN = bfVar.N(dVar);
            p69.b bVar2 = this.CH;
            d.C(bVar, (p69.b) r.C(bfVar, zN | bfVar.L(bVar2) | bfVar.N(h3Var), new q(dVar, h3Var, bVar2)), zB, bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fs(this, i, (byte) 6);
        }
    }
}
