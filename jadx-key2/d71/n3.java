package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n3 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ n6 CG;

    public /* synthetic */ n3(n6 n6Var, byte b) {
        this.CF = b;
        this.CG = n6Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        n6 n6Var = this.CG;
        switch (b) {
            case 0:
                n6Var.D.F.BC(d69.n.CM);
                return b2Var;
            case 1:
                q qVar = n6Var.D;
                if (hw.P(qVar.F)) {
                    d69.g1 g1Var = qVar.B;
                    Object value = g1Var.K3.getValue();
                    if (value != null) {
                        g1Var.BT(g1Var.M4.N() + 1);
                        g1Var.CM.invoke(value, "window.postMessage({ __frame_chrome: true, cmd: \"open\", dialog: \"permissions\" }, location.origin)");
                    }
                }
                return b2Var;
            case 2:
                q qVar2 = n6Var.D;
                d69.bj bjVarZ = qVar2.F.Z();
                if (bjVarZ != null && bjVarZ.K0) {
                    d69.g1 g1Var2 = qVar2.B;
                    Object value2 = g1Var2.K3.getValue();
                    if (value2 != null) {
                        g1Var2.BT(g1Var2.M4.N() + 1);
                        g1Var2.CM.invoke(value2, "window.postMessage({ __frame_chrome: true, cmd: \"open\", dialog: \"usage\" }, location.origin)");
                    }
                }
                return b2Var;
            case 3:
                return Boolean.valueOf(n6Var.D.F.B7());
            case 4:
                return Integer.valueOf(n6Var.D.F.KM.N());
            case 5:
                return Integer.valueOf(n6Var.D.B.M2.N());
            case 6:
                b09.t tVar = n6Var.T;
                j1 j1Var = new j1(0, n6Var.D.B, null, "", "856c46c4716b", 0, (byte) 29);
                ((h9.cj) tVar.CJ).setValue(Boolean.TRUE);
                ((d68.gr) tVar.CG).invoke();
                p90.b9.BF((p90.b8) tVar.CF, null, 0, new d37.c0(tVar, j1Var, (byte) 5), 3);
                return b2Var;
            case 7:
                q qVar3 = n6Var.D;
                if (g1.BC(qVar3.B, qVar3.F, (8 & 4) != 0, false)) {
                    n6Var.M.invoke(qVar3.F.B0());
                }
                return b2Var;
            case 8:
                q qVar4 = n6Var.D;
                g3.B8(qVar4.B, qVar4.F, n6Var.P);
                return b2Var;
            default:
                n6Var.Q.invoke(c70.hm.VIEWER);
                return b2Var;
        }
    }
}
