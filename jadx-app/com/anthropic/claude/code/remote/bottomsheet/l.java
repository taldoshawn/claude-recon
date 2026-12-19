package com.anthropic.claude.code.remote.bottomsheet;

import e90.br;
import f36.rh;
import h9.bf;
import h9.ct;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements g82.p {
    public final /* synthetic */ j10.b CF;
    public final /* synthetic */ String CG;

    public l(j10.b bVar, String str) {
        this.CF = bVar;
        this.CG = str;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1102295003);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
            rh.J(null, this.CF.getFileName(), this.CG, bfVar, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new br(this, i, (byte) 29);
        }
    }
}
