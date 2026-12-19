package d71;

import d54.rw;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kf implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ q CG;
    public final /* synthetic */ p69.b CH;

    public /* synthetic */ kf(q qVar, p69.b bVar, byte b) {
        this.CF = b;
        this.CG = qVar;
        this.CH = bVar;
    }

    @Override // p69.b
    public final Object invoke() {
        d69.gc gcVar;
        switch (this.CF) {
            case 0:
                q qVar = this.CG;
                d69.cx cxVar = (d69.cx) this.CH.invoke();
                int i = kd.C;
                d69.g1 g1Var = qVar.B;
                d69.f2 f2Var = g1Var.MC;
                h9.cj cjVar = f2Var.B;
                Boolean bool = Boolean.FALSE;
                cjVar.setValue(bool);
                f2Var.C.setValue(bool);
                d69.f2 f2Var2 = g1Var.MJ;
                f2Var2.B.setValue(bool);
                f2Var2.C.setValue(bool);
                g1Var.C(false);
                g1Var.BK();
                g1Var.LV.setValue(null);
                g1Var.L0++;
                g1Var.LJ.setValue(bool);
                g1Var.LD.setValue(null);
                g1Var.LF.setValue(null);
                g1Var.LG.setValue(null);
                g1Var.LH.setValue(bool);
                g1Var.M9.setValue(null);
                if (g1Var.L0 > g1Var.LC && (gcVar = g1Var.L9) != null) {
                    gcVar.D();
                }
                g1Var.K9 = null;
                if (p70.q.H((Boolean) g1Var.LX.getValue(), Boolean.TRUE)) {
                    g1Var.LX.setValue(null);
                }
                d69.f0 f0Var = qVar.F;
                p90.cx cxVar2 = f0Var.KW;
                if (cxVar2 != null) {
                    cxVar2.J(null);
                }
                f0Var.KX = false;
                f0Var.KB.setValue(null);
                f0Var.KC.setValue(null);
                f0Var.KD.setValue(d69.f0.LN);
                f0Var.KF.setValue(null);
                f0Var.LB.setValue(null);
                f0Var.KL.setValue(null);
                f0Var.KN.setValue(bool);
                f0Var.KP.setValue(bool);
                f0Var.KR.setValue(null);
                f0Var.LD.setValue(null);
                f0Var.LF.setValue(null);
                f0Var.LG.setValue(bool);
                f0Var.LH.setValue(bool);
                f0Var.LJ.setValue(null);
                f0Var.KZ.setValue(null);
                f0Var.L0 = null;
                f0Var.L1 = null;
                f0Var.L5 = null;
                f0Var.KJ.setValue(null);
                f0Var.KK.setValue(d69.cz.CF);
                f0Var.BF(false);
                f0Var.KT.setValue(bool);
                f0Var.KV.setValue(bool);
                f0Var.L6 = false;
                f0Var.L7 = false;
                f0Var.CJ.B();
                d69.c7 c7Var = qVar.G;
                d69.c0 c0Var = d69.c0.CH;
                c7Var.JX.clear();
                c7Var.JZ = null;
                d69.c4 c4VarB = c7Var.B();
                if (c4VarB instanceof d69.bx) {
                    c7Var.C(((d69.bx) c4VarB).B, d69.bw.Unavailable, true);
                    c7Var.CM.setValue(c0Var);
                } else if ((c4VarB instanceof d69.c1) || (c4VarB instanceof d69.c2)) {
                    c7Var.CM.setValue(c0Var);
                } else if (!p70.q.H(c4VarB, c0Var) && !p70.q.H(c4VarB, d69.bz.CH)) {
                    o80.k.X();
                    return null;
                }
                d69.bp bpVar = qVar.H;
                int i24 = bpVar.K1 + 1;
                bpVar.K1 = i24;
                if (i24 > bpVar.K2) {
                    p90.cx cxVar3 = bpVar.CP;
                    if (cxVar3 != null) {
                        cxVar3.J(null);
                    }
                    bpVar.CP = null;
                    bpVar.JX = false;
                    bpVar.JZ = false;
                    bpVar.K0 = false;
                    bpVar.CN.setValue(bpVar.CM);
                    bpVar.B(30000L);
                }
                if (cxVar != null) {
                    cxVar.B();
                }
                return p51.b2.B;
            default:
                q qVar2 = this.CG;
                p69.b bVar = this.CH;
                b98.m mVar = qVar2.B7;
                if (mVar != null) {
                    mVar.B.remove();
                }
                qVar2.B7 = null;
                d69.cx cxVar4 = (d69.cx) bVar.invoke();
                if (cxVar4 != null && cxVar4.G == null) {
                    d69.cw cwVar = new d69.cw();
                    cxVar4.F = cwVar;
                    cxVar4.G = new j81.bf(cxVar4.C, new rw(cwVar, d69.cw.class, "isUp", "isUp()Z", 0, (byte) 1));
                }
                return p51.b2.B;
        }
    }
}
