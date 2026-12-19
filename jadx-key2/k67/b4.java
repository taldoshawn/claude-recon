package k67;

/* JADX INFO: loaded from: classes.dex */
public final class b4 extends j6.v implements m3.b1, m3.j {
    public int K3;

    @Override // m3.b1
    public final m1.c8 BR(m1.cc ccVar, m1.c6 c6Var, long j) {
        boolean zBP = ccVar.BP();
        p52.bb bbVar = p52.bb.CF;
        if (zBP || !o6.b.H(j) || !((Boolean) ((p69.b) m3.d.F(this, d8.D)).invoke()).booleanValue()) {
            m1.d2 d2VarBM = c6Var.BM(j);
            return ccVar.C7(d2VarBM.CF, d2VarBM.CG, bbVar, new d2.fj(ccVar, this, j, d2VarBM));
        }
        int iM = o6.b.M(j);
        int i = this.K3;
        if (i > iM) {
            i = iM;
        }
        int i24 = c6Var.BM(o6.b.C(j, Math.min(o6.b.P(j), i), i, 0, 0, 12)).CG;
        return ccVar.C7(iM, i24, bbVar, new d2.fb(iM, ccVar, this, i24, c6Var, j));
    }
}
