package d37;

import f16.xz;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g7 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g21.k CG;

    public /* synthetic */ g7(g21.k kVar, byte b) {
        this.CF = b;
        this.CG = kVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        strB = null;
        String strB = null;
        g21.k kVar = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(kVar.J());
            case 1:
                d51.bh.C.getClass();
                g21.b1 b1VarN = d51.bh.N();
                d51.n nVar = d51.n.JX;
                return (d51.n) g21.p.J(kVar, b1VarN, g51.p.B(d51.m.class), g59.z.CH);
            case 2:
                return Boolean.valueOf(kVar.J());
            case 3:
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    xz.C.getClass();
                    return Boolean.valueOf(g21.p.C(kVar, xz.Q()));
                } finally {
                    j4.k.F(lVarB, lVarC, gVarG);
                }
            case 4:
                return Boolean.valueOf(kVar.C());
            case 5:
                j4.l lVarB2 = j4.k.B();
                p69.g gVarG2 = lVarB2 != null ? lVarB2.G() : null;
                j4.l lVarC2 = j4.k.C(lVarB2);
                try {
                    f16.cw.C.getClass();
                    return Boolean.valueOf(g21.p.C(kVar, f16.cw.CP()));
                } finally {
                    j4.k.F(lVarB2, lVarC2, gVarG2);
                }
            case 6:
                f44.fc.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar, f44.fc.J()));
            case 7:
                i56.b0.C.getClass();
                g21.m mVarP = g21.p.P(kVar, i56.b0.J());
                q14.n nVar2 = mVarP != null ? mVarP.C.B : null;
                q14.b4 b4Var = nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null;
                q14.n nVar3 = b4Var != null ? (q14.n) b4Var.get("api_key") : null;
                q14.b9 b9Var = nVar3 instanceof q14.b9 ? (q14.b9) nVar3 : null;
                if (b9Var != null) {
                    if (!b9Var.D()) {
                        b9Var = null;
                    }
                    if (b9Var != null) {
                        strB = b9Var.B();
                    }
                }
                return strB == null ? "" : strB;
            case 8:
                i71.h.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar, i71.h.K()));
            case 9:
                g21.g.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar, g21.g.M()));
            case 10:
                i12.w wVarBQ = f93.h.BQ(kVar);
                if (wVarBQ != null) {
                    return wVarBQ.B;
                }
                return null;
            case 11:
                j78.fm.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar, j78.fm.K()));
            case 12:
                j78.fm.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar, j78.fm.K()));
            default:
                k02.s.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar, k02.s.J()));
        }
    }
}
