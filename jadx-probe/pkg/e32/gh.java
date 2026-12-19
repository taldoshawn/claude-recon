package e32;

/* JADX INFO: loaded from: classes.dex */
public final class gh extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ k0 CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gh(k0 k0Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = k0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        String strSF;
        switch (this.CH) {
            case 0:
                p51.j.F(obj);
                k0 k0Var = this.CJ;
                if (!((Boolean) k0Var.L3.getValue()).booleanValue()) {
                    k0Var.B89(null);
                }
                break;
            case 1:
                p51.j.F(obj);
                this.CJ.B85(null);
                break;
            case 2:
                p51.j.F(obj);
                this.CJ.Q0();
                break;
            case 3:
                p51.j.F(obj);
                k0 k0Var2 = this.CJ;
                k0Var2.Q0();
                if (p70.q.H(k0Var2.VD(), pz.CH) && k0Var2.TS()) {
                    k0Var2.PV();
                }
                break;
            case 4:
                p51.j.F(obj);
                k0 k0Var3 = this.CJ;
                lb lbVar = k0Var3.NK;
                CharSequence charSequence = k0Var3.N3.G().CH;
                l9 l9Var = (l9) lbVar.C.getValue();
                if (l9Var != null) {
                    lbVar.C.setValue(null);
                    if (l9Var.B().contentEquals(charSequence) || p79.x.D1(charSequence)) {
                        lbVar.B.setValue(Boolean.FALSE);
                    }
                }
                k0Var3.Q0();
                break;
            case 5:
                p51.j.F(obj);
                k0 k0Var4 = this.CJ;
                d54.n9 n9Var = k0Var4.NL;
                CharSequence charSequence2 = k0Var4.N3.G().CH;
                l9 l9Var2 = (l9) n9Var.F.getValue();
                if (l9Var2 != null) {
                    n9Var.J(null);
                    if (l9Var2.B().contentEquals(charSequence2) || p79.x.D1(charSequence2)) {
                        n9Var.C();
                    }
                }
                k0Var4.Q0();
                break;
            case 6:
                p51.j.F(obj);
                k0 k0Var5 = this.CJ;
                if (!k0Var5.RQ) {
                    k0Var5.KZ.B3(k0Var5.KT, true);
                    this.CJ.KZ.BB();
                }
                break;
            case 7:
                p51.j.F(obj);
                k0 k0Var6 = this.CJ;
                k0Var6.B90(true);
                k0Var6.M4 = k0Var6.SH();
                if (k0Var6.SG() && !k0Var6.M4 && (strSF = k0Var6.SF()) != null) {
                    k0Var6.B23(strSF);
                }
                break;
            default:
                p51.j.F(obj);
                this.CJ.PC.S();
                break;
        }
        return p51.b2.B;
    }
}
