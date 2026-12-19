package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g5 implements p69.b {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ e37.j CH;
    public final /* synthetic */ k0 CJ;
    public final /* synthetic */ c70.fb CK;
    public final /* synthetic */ String CL;
    public final /* synthetic */ boolean CM;

    public /* synthetic */ g5(k0 k0Var, boolean z, e37.j jVar, c70.fb fbVar, String str, boolean z8) {
        this.CJ = k0Var;
        this.CG = z;
        this.CH = jVar;
        this.CK = fbVar;
        this.CL = str;
        this.CM = z8;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                boolean z = this.CG;
                e37.j jVar = this.CH;
                k0 k0Var = this.CJ;
                k0.PB(k0Var, !z, new g5(z, jVar, k0Var, this.CK, this.CL, this.CM), 2);
                return b2Var;
            default:
                k0 k0Var2 = this.CJ;
                j77.c3 c3Var = k0Var2.PC;
                g3.w wVar = k0Var2.N3;
                boolean z8 = this.CG;
                e37.j jVar2 = this.CH;
                String str = this.CL;
                if (z8) {
                    if (!p79.x.D1(jVar2.D)) {
                        k0Var2.PM(3);
                        g3.k kVarL = wVar.L();
                        try {
                            d73.l.C3(kVarL, jVar2.D);
                            wVar.B(kVarL);
                            wVar.D();
                            c3Var.B(3);
                        } catch (Throwable th) {
                            wVar.D();
                            throw th;
                        }
                    }
                } else if (this.CK.ordinal() != 1) {
                    k0Var2.PM(3);
                    g3.l.Q(wVar, str);
                    c3Var.B(3);
                } else {
                    k0Var2.B64(str);
                    if (jVar2.T && k0Var2.S5().BN()) {
                        k0Var2.PM(3);
                        g3.k kVarL2 = wVar.L();
                        try {
                            kVarL2.F(0);
                            wVar.B(kVarL2);
                            wVar.D();
                            c3Var.B(3);
                        } catch (Throwable th2) {
                            wVar.D();
                            throw th2;
                        }
                    }
                }
                if (jVar2.H == c84.cd.CJ && !this.CM) {
                    if (p79.x.D1(str)) {
                        str = null;
                    }
                    k0Var2.B85(str);
                }
                return b2Var;
        }
    }

    public /* synthetic */ g5(boolean z, e37.j jVar, k0 k0Var, c70.fb fbVar, String str, boolean z8) {
        this.CG = z;
        this.CH = jVar;
        this.CJ = k0Var;
        this.CK = fbVar;
        this.CL = str;
        this.CM = z8;
    }
}
