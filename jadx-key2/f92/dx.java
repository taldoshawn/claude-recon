package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dx implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ f3 CG;

    public /* synthetic */ dx(f3 f3Var, byte b) {
        this.CF = b;
        this.CG = f3Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        f3 f3Var = this.CG;
        switch (b) {
            case 0:
                f60.w wVar = f60.w.CG;
                f3Var.KD = wVar;
                f3Var.KG = false;
                cj cjVar = (cj) f3Var.CF;
                if (!cjVar.B2.T()) {
                    cjVar.B(new b2(wVar, (byte) 2));
                }
                f3Var.JX = true;
                return b2Var;
            case 1:
                f3Var.JZ = true;
                f3Var.JX = true;
                return b2Var;
            case 2:
                cj cjVar2 = (cj) f3Var.CF;
                return cjVar2.F.HK(cjVar2.P);
            case 3:
                return Boolean.valueOf(h47.d.BX((g36.n) ((cj) f3Var.CF).H.B.invoke()));
            default:
                return Boolean.valueOf(g36.s.F((g36.n) ((cj) f3Var.CF).H.B.invoke()));
        }
    }
}
