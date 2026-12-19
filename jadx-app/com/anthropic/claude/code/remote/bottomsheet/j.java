package com.anthropic.claude.code.remote.bottomsheet;

import c70.k1;
import e90.br;
import f16.ks;
import f16.p6;
import f16.pf;
import f16.rf;
import f19.c9;
import f23.bq;
import f33.lm;
import f33.nw;
import f34.fq;
import f36.jx;
import f44.fp;
import f44.j0;
import h14.h3;
import h9.bf;
import h9.ct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements g82.p {
    public final /* synthetic */ p6 CF;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ h3 CH;

    public j(p6 p6Var, h3 h3Var, p69.b bVar) {
        this.CF = p6Var;
        this.CG = bVar;
        this.CH = h3Var;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        p6 p6Var = this.CF;
        p51.p pVar = p6Var.VW;
        bf bfVar = (bf) mVar;
        bfVar.CG(-2062920869);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
            i9.d dVarG = i9.k.G(-298827530, new ks(p6Var, (byte) 23), bfVar);
            bq bqVarQ2 = p6Var.Q2("ultrareview_menu_v1", "/ultrareview", k1.ULTRAREVIEW, this.CG);
            if (p6Var.SS().ordinal() != 0) {
                bfVar.CD(211928133);
                nw nwVarS = p6Var.B54.S();
                rf rfVar = lm.B(nwVarS != null ? nwVarS.B : null, p6Var.ZM()) != null ? new rf(p6Var, this.CH, (byte) 6) : null;
                fq fqVarBK = n.BK(p6Var);
                List list = null;
                if (fqVarBK != null) {
                    if (fqVarBK.K5) {
                        fqVarBK = null;
                    }
                    if (fqVarBK != null) {
                        list = fqVarBK.JX.B;
                    }
                }
                if (list == null) {
                    list = p52.b9.CF;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strPS = ((h26.p) it.next()).PS();
                    if (strPS != null) {
                        arrayList.add(strPS);
                    }
                }
                jx.R(p52.b2.BS(arrayList), (p69.g) g51.r.C(bfVar, bfVar.L(p6Var), new pf(p6Var, (byte) 24)), p6Var.BB0.C(), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(p6Var), new c9(0, p6Var, null, "", "9af92b4b9d02", 0, (byte) 3))), rfVar != null ? (p69.b) rfVar.invoke(CodeRemoteBottomSheetDestination.DiffBaseSelection.CH) : null, rfVar != null ? (p69.b) rfVar.invoke(CodeRemoteBottomSheetDestination.DiffCommitSelection.CH) : null, dVarG, bqVarQ2, (j0) pVar.getValue(), bfVar, 1572864);
                bfVar.Z(false);
            } else {
                bfVar.CD(1807946196);
                fp.Q(dVarG, null, bqVarQ2, (j0) pVar.getValue(), null, bfVar, 6, 18);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new br(this, i, (byte) 26);
        }
    }
}
