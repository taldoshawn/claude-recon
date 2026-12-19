package d71;

import d54.rw;

/* JADX INFO: loaded from: classes3.dex */
public final class fz implements h9.b5 {
    public final /* synthetic */ byte B = 0;
    public final /* synthetic */ boolean C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;

    public fz(d69.m mVar, d69.l lVar, boolean z, p90.b8 b8Var, q qVar) {
        this.D = mVar;
        this.F = lVar;
        this.C = z;
        this.G = b8Var;
        this.H = qVar;
    }

    @Override // h9.b5
    public final void B() {
        byte b = this.B;
        Object obj = this.H;
        Object obj2 = this.G;
        Object obj3 = this.F;
        Object obj4 = this.D;
        boolean z = this.C;
        switch (b) {
            case 0:
                d69.m mVar = (d69.m) obj4;
                d69.l lVar = (d69.l) obj3;
                j81.bf bfVar = lVar.F;
                byte b44 = 0;
                if (!((Boolean) ((rw) bfVar.CH).get()).booleanValue()) {
                    h9.cj cjVar = mVar.L;
                    if (((d69.l) cjVar.getValue()) == lVar) {
                        cjVar.setValue(null);
                        mVar.C.BL(lVar.B);
                    }
                }
                if (z && ((Boolean) ((rw) bfVar.CH).get()).booleanValue()) {
                    p90.b9.BF((p90.b8) obj2, null, 0, new fw((q) obj, b44), 3);
                    break;
                }
                break;
            default:
                if (z && !((k51.c5) obj4).B() && ((k51.d0) obj3).C()) {
                    k56.h5 h5Var = (k56.h5) obj2;
                    if (h5Var == null || !h5Var.D()) {
                        k51.l.C6((k1.b2) obj);
                    }
                    break;
                }
                break;
        }
    }

    public fz(boolean z, k51.c5 c5Var, k51.d0 d0Var, k56.h5 h5Var, k1.b2 b2Var) {
        this.C = z;
        this.D = c5Var;
        this.F = d0Var;
        this.G = h5Var;
        this.H = b2Var;
    }
}
