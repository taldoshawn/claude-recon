package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class pm {
    public final k65.bw B;
    public final d68.l0 C;

    public pm(k65.bw bwVar, d68.l0 l0Var) {
        this.B = bwVar;
        this.C = l0Var;
    }

    public final void B(k3.b2 b2Var, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(310549890);
        int iV = g51.d.V(bfVar, this, i, g51.d.P(bfVar, b2Var, i, i24, i));
        if (g51.d.J6(bfVar, iV)) {
            if ((i24 & 1) != 0) {
                b2Var = null;
            }
            d68.l0 l0Var = this.C;
            if (l0Var == null) {
                bfVar.CD(232279934);
            } else {
                bfVar.CD(232279935);
                h0.F(l0Var, b2Var, bfVar, ((iV << 3) & 112) | 8);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.r(this, b2Var, i, i24);
        }
    }
}
