package f4;

import d2.fn;

/* JADX INFO: loaded from: classes.dex */
final class d4 extends m3.bt {
    public final n4.bs CF;
    public final int CG;
    public final int CH;
    public final boolean CJ;
    public final boolean CK;
    public final g4.bc_ CL;

    public d4(n4.bs bsVar, int i, int i24, boolean z, boolean z8, g4.bc_ bc_Var) {
        this.CF = bsVar;
        this.CG = i;
        this.CH = i24;
        this.CJ = z;
        this.CK = z8;
        this.CL = bc_Var;
    }

    @Override // m3.bt
    public final j6.v create() {
        d5 d5Var = new d5();
        d5Var.K3 = this.CF;
        d5Var.K4 = this.CG;
        d5Var.K5 = this.CH;
        d5Var.K6 = this.CJ;
        d5Var.K7 = this.CK;
        d5Var.K8 = this.CL;
        d5Var.KB = -1;
        d5Var.KC = -1;
        d5Var.KD = -1;
        return d5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d4)) {
            return false;
        }
        d4 d4Var = (d4) obj;
        return p70.q.H(this.CF, d4Var.CF) && this.CG == d4Var.CG && this.CH == d4Var.CH && this.CJ == d4Var.CJ && this.CK == d4Var.CK && p70.q.H(this.CL, d4Var.CL);
    }

    public final int hashCode() {
        return this.CL.hashCode() + fn.J(fn.J(((((this.CF.hashCode() * 31) + this.CG) * 31) + this.CH) * 31, 31, this.CJ), 31, this.CK);
    }

    @Override // m3.bt
    public final void update(j6.v vVar) {
        d5 d5Var = (d5) vVar;
        n4.bs bsVar = d5Var.K3;
        n4.bs bsVar2 = this.CF;
        if (!p70.q.H(bsVar, bsVar2)) {
            n4.bs bsVarN = n4.bg.N(bsVar2, m3.d.W(d5Var).KJ);
            d5Var.FQ((n8.n) m3.d.F(d5Var, m4.cm.K), bsVarN);
            d5Var.KF = bsVarN;
            d5Var.K3 = bsVar2;
            d5Var.K9 = true;
        }
        int i = d5Var.K4;
        int i24 = this.CG;
        int i39 = this.CH;
        boolean z = this.CJ;
        boolean z8 = this.CK;
        g4.bc_ bc_Var = this.CL;
        if (i != i24 || d5Var.K5 != i39 || d5Var.K6 != z || d5Var.K7 != z8 || !o6.h.F(d5Var.K8.B(), bc_Var.B())) {
            d5Var.K4 = i24;
            d5Var.K5 = i39;
            d5Var.K6 = z;
            d5Var.K7 = z8;
            d5Var.K8 = bc_Var;
            d5Var.K9 = true;
        }
        if (d5Var.K9) {
            m3.d.W(d5Var).BR();
        }
    }
}
