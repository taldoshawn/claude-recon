package k67;

import k56.h6;

/* JADX INFO: loaded from: classes2.dex */
public final class g2 {
    public final boolean B;
    public final j4.x C = new j4.x();
    public final h9.cf D = new h9.cf(0);
    public final h9.b3 F = h9.dl.C(new k13.c(this, 29));

    public g2(boolean z) {
        this.B = z;
    }

    public final void B(p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1693998430);
        int iV = g51.d.V(bfVar, this, i, g51.d.G5(bfVar, bVar, i, i));
        byte b = 22;
        if (g51.d.J6(bfVar, iV)) {
            h9.j.H(this, bVar, (p69.g) g51.r.C(bfVar, g51.r.D(iV, 36), new h6(this, bVar, b)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k21.c(this, bVar, i, b);
        }
    }

    public final boolean C() {
        return ((Boolean) this.F.getValue()).booleanValue();
    }
}
