package d37;

import c70.vp;
import c70.w2;
import d72.pf;
import d89.ln;

/* JADX INFO: loaded from: classes.dex */
public final class jg {
    public final h70.x B;
    public final h70.b5 C;
    public final ln D;
    public final c68.b1 F;
    public final g62.c G;

    static {
        int i = ln.B0;
    }

    public jg(h70.x xVar, h70.b5 b5Var, ln lnVar, c68.b1 b1Var, g62.c cVar) {
        this.B = xVar;
        this.C = b5Var;
        this.D = lnVar;
        this.F = b1Var;
        this.G = cVar;
    }

    public final void B(g74.b1 b1Var) {
        c68.m.H(this.F, new w2(vp.PROMO_CARD));
        ln lnVar = this.D;
        k26.g gVarC = lnVar.C();
        k32.bp bpVar = (k32.bp) lnVar.H.CF.getValue();
        if (pf.BJ(bpVar != null ? bpVar.B : null, new b6.bd(this, (byte) 19)) == null) {
            gVarC = null;
        }
        h70.b6 b6Var = h70.b6.JX;
        if (gVarC != null) {
            this.C.R(new h70.b3(gVarC, b6Var, b1Var));
        } else {
            this.B.R(new h70.b2(h70.b0.CH, 2, (String) null, (String) null, false, (String) null, false, (h70.q) null, false, (String) null, b6Var, false, Long.valueOf(this.G.B() + 30000), b1Var, (h70.b1) null, (h70.z) null, 109564));
        }
    }
}
