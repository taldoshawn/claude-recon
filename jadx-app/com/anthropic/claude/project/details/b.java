package com.anthropic.claude.project.details;

import d71.ln;
import d74.bm;
import d98.bf4;
import d99.b7;
import g82.p;
import h02.r;
import h14.fc;
import h9.bf;
import h9.bs;
import h9.ct;
import h9.l;
import h9.m;
import i75.f;
import i75.t;
import i9.k;
import k26.b4;
import p69.g;
import p69.j;
import p70.b8;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements p {
    public final /* synthetic */ t CF;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ g CK;
    public final /* synthetic */ g CL;
    public final /* synthetic */ boolean CM;
    public final /* synthetic */ boolean CN;
    public final /* synthetic */ j CP;
    public final /* synthetic */ String JX;
    public final /* synthetic */ p69.b JZ;

    public b(t tVar, p69.b bVar, boolean z, boolean z8, g gVar, g gVar2, boolean z10, boolean z11, j jVar, String str, p69.b bVar2) {
        this.CF = tVar;
        this.CG = bVar;
        this.CH = z;
        this.CJ = z8;
        this.CK = gVar;
        this.CL = gVar2;
        this.CM = z10;
        this.CN = z11;
        this.CP = jVar;
        this.JX = str;
        this.JZ = bVar2;
    }

    public static final void B(p53.d dVar, i84.j jVar, p69.b bVar, bf bfVar, int i) {
        dVar.addAll(r.BR(jVar, bVar, bfVar));
    }

    @Override // g82.p
    public final void WP(m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1583751941);
        if (g51.d.J9(bfVar, g51.d.F(bfVar, this, i, i))) {
            ProjectDetailsDialogDestination.Dismissed dismissed = ProjectDetailsDialogDestination.Dismissed.INSTANCE;
            String strL = l01.b.L(b8.B(ProjectDetailsDialogDestination.class));
            Object objBV = bfVar.BV();
            bs bsVar = l.B;
            if (objBV == bsVar) {
                objBV = f.CL;
                bfVar.CQ(objBV);
            }
            p69.b bVar = (p69.b) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new bf4(dismissed, (byte) 24);
                bfVar.CQ(objBV2);
            }
            l08.j jVarBK = k28.b.BK(strL, true, bVar, null, dismissed, (p69.b) objBV2, bfVar);
            t tVar = this.CF;
            bm.T(new d56.l(tVar, this.CG, jVarBK, this.CH, this.CJ, this.CK, this.CL), null, false, true, k.G(1582304736, new ln((Object) tVar, this.CM, (byte) 22), bfVar), bfVar, 27648, 6);
            b4.F(jVarBK, null, null, k.G(1639391379, new b7(this.CF, jVarBK, this.CN, this.CP, this.CL, this.JX, this.JZ), bfVar), bfVar, 3072, 6);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fc(this, i, (byte) 27);
        }
    }
}
