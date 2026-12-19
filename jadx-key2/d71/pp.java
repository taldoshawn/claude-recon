package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class pp extends j6.v implements m3.b1 {
    public nn K3;
    public final h9.cf K4 = new h9.cf(0);

    public pp(nn nnVar) {
        this.K3 = nnVar;
    }

    @Override // m3.b1
    public final m1.c8 BR(m1.cc ccVar, m1.c6 c6Var, long j) {
        m1.d2 d2VarBM = c6Var.BM(o6.c.M(j, 0, (-this.K3.B.N()) - this.K3.D.N(), 1));
        int iN = this.K3.B.N() + this.K3.D.N();
        int iN2 = (this.K3.C.N() + this.K3.D.N()) - this.K4.N();
        int i = d2VarBM.CG;
        int i24 = iN2 - i;
        if (i24 < 0) {
            i24 = 0;
        }
        if (iN > i24) {
            iN = i24;
        }
        return ccVar.C7(d2VarBM.CF, iN + i, p52.bb.CF, new hq(d2VarBM, this, (byte) 12));
    }
}
