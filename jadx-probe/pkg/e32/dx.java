package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dx implements p69.b {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ h9.c6 CH;
    public final /* synthetic */ ks CJ;
    public final /* synthetic */ h9.c6 CK;
    public final /* synthetic */ h9.c6 CL;
    public final /* synthetic */ h9.c6 CM;

    public /* synthetic */ dx(k0 k0Var, ks ksVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4) {
        this.CG = k0Var;
        this.CJ = ksVar;
        this.CH = c6Var;
        this.CK = c6Var2;
        this.CL = c6Var3;
        this.CM = c6Var4;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:58:0x0119  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        boolean z8;
        h2 h2VarS6;
        switch (this.CF) {
            case 0:
                if (((Boolean) this.CH.getValue()).booleanValue()) {
                    k0 k0Var = this.CG;
                    if (k0Var.XX(this.CJ) || !((k0Var.VS() || (k0Var.S5().W() && ((Boolean) k0Var.QR.getValue()).booleanValue())) && ft.V(k0Var, this.CK))) {
                        z = false;
                    } else {
                        z = true;
                        if (((Boolean) this.CL.getValue()).booleanValue() && ((Boolean) this.CM.getValue()).booleanValue()) {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                k0 k0Var2 = this.CG;
                if (k0Var2.S5().B0() == null && ((j77.f9) k0Var2.PG.getValue()) == j77.f9.Mic && !k0Var2.XQ() && p70.q.H(k0Var2.NL.D(), Boolean.TRUE)) {
                    h2 h2VarS7 = k0Var2.S6();
                    if (p70.q.H(h2VarS7 != null ? h2VarS7.B : null, k0Var2.Q3()) && (h2VarS6 = k0Var2.S6()) != null) {
                        h1 h1Var = h2VarS6.B;
                        if (h2VarS6.B() && !h2VarS6.G && n4.br.F(h2VarS6.C) && !p79.x.D1(h1Var.getText()) && !p79.x.DT(p79.x.FM(h1Var.getText()).toString(), '/')) {
                            h9.c6 c6Var = this.CH;
                            if (!((Boolean) c6Var.getValue()).booleanValue() && ft.G(k0Var2, this.CJ, c6Var, this.CK, this.CL, this.CM) && !k0Var2.TT() && !k0Var2.XJ()) {
                                g21.k kVar = k0Var2.JZ.B;
                                k2.C.getClass();
                                z8 = g21.p.C(kVar, k2.N());
                            }
                        }
                    }
                }
                return Boolean.valueOf(z8);
        }
    }

    public /* synthetic */ dx(k0 k0Var, h9.c6 c6Var, ks ksVar, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4) {
        this.CG = k0Var;
        this.CH = c6Var;
        this.CJ = ksVar;
        this.CK = c6Var2;
        this.CL = c6Var3;
        this.CM = c6Var4;
    }
}
