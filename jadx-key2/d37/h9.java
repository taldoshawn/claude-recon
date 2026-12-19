package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class h9 implements h9.d6 {
    public final boolean CF;
    public final h8 CG;
    public final /* synthetic */ hk CH;

    public h9(hk hkVar, boolean z) {
        this.CH = hkVar;
        this.CF = z;
        h8 h8Var = hkVar.Q;
        h8Var = h8Var == null ? new h8(hkVar) : h8Var;
        this.CG = h8Var;
        hkVar.Q = null;
        if (h8Var.J.B3()) {
            return;
        }
        h8Var.C.setValue(p52.b9.CF);
        h8Var.H.setValue(null);
        h8Var.F = false;
    }

    public final h8 B() {
        return this.CG;
    }

    @Override // h9.d6
    public final void K() {
        if (this.CF) {
            hk hkVar = this.CH;
            hkVar.R.P(hkVar.R.N() + 1);
        }
    }

    @Override // h9.d6
    public final void M() {
        h43.bv bvVar;
        h8 h8Var;
        h43.bv bvVar2;
        boolean z = this.CF;
        h8 h8Var2 = this.CG;
        hk hkVar = this.CH;
        if (!z && (h8Var = hkVar.Q) != null && (bvVar2 = h8Var.J) != null && bvVar2.B3()) {
            h8Var2.J.S();
            return;
        }
        h8 h8Var3 = hkVar.Q;
        if (h8Var3 != null && (bvVar = h8Var3.J) != null) {
            bvVar.S();
        }
        hkVar.Q = h8Var2;
    }

    @Override // h9.d6
    public final void Q() {
        if (this.CF) {
            hk hkVar = this.CH;
            hkVar.R.P(hkVar.R.N() - 1);
            h8 h8Var = this.CG;
            h8Var.F = true;
            hk hkVar2 = h8Var.K;
            h5 h5Var = (h5) h8Var.H.getValue();
            if (h5Var != null) {
                p90.b9.BF(hkVar2.C, null, 0, new h7(hkVar2, h5Var, hkVar2.G(h8Var.G), (byte) 0), 3);
            }
        }
        M();
    }
}
