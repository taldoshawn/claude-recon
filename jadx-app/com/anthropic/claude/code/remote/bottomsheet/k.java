package com.anthropic.claude.code.remote.bottomsheet;

import e90.br;
import f16.ks;
import f16.p6;
import f16.rf;
import f19.c9;
import f33.lm;
import f33.lp;
import f33.nw;
import f36.jx;
import h14.h3;
import h9.bf;
import h9.ct;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements g82.p {
    public final /* synthetic */ p6 CF;
    public final /* synthetic */ h3 CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ lp CJ;

    public k(p6 p6Var, h3 h3Var, String str, lp lpVar) {
        this.CF = p6Var;
        this.CG = h3Var;
        this.CH = str;
        this.CJ = lpVar;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(865878833);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
            p6 p6Var = this.CF;
            nw nwVarS = p6Var.B54.S();
            rf rfVar = lm.B(nwVarS != null ? nwVarS.B : null, p6Var.ZM()) != null ? new rf(p6Var, this.CG, (byte) 6) : null;
            jx.B1(this.CH, this.CJ, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(p6Var), new c9(0, p6Var, null, "", "9af92b4b9d02", 0, (byte) 4))), rfVar != null ? (p69.b) rfVar.invoke(CodeRemoteBottomSheetDestination.DiffBaseSelection.CH) : null, rfVar != null ? (p69.b) rfVar.invoke(CodeRemoteBottomSheetDestination.DiffCommitSelection.CH) : null, null, i9.k.G(2143603413, new ks(p6Var, (byte) 24), bfVar), bfVar, 1572864);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new br(this, i, (byte) 28);
        }
    }
}
