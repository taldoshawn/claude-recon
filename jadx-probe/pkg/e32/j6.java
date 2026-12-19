package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class j6 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ long CH;
    public final /* synthetic */ String CJ;

    public /* synthetic */ j6(k0 k0Var, long j, String str, byte b) {
        this.CF = b;
        this.CG = k0Var;
        this.CH = j;
        this.CJ = str;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        String str = this.CJ;
        long j = this.CH;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                j77.w.C2(k0Var.N3, j, str, false);
                return b2Var;
            default:
                g3.w wVar = k0Var.N3;
                g3.k kVarL = wVar.L();
                try {
                    k47.cd.H(kVarL, j, str, false);
                    wVar.B(kVarL);
                    return b2Var;
                } finally {
                    wVar.D();
                }
        }
    }
}
