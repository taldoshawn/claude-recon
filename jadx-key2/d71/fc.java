package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fc implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d69.f0 CG;

    public /* synthetic */ fc(d69.f0 f0Var, byte b) {
        this.CF = b;
        this.CG = f0Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        d69.n nVar = d69.n.CH;
        d69.f0 f0Var = this.CG;
        switch (b) {
            case 0:
                return f0Var.L();
            case 1:
                f0Var.BC(d69.n.CP);
                return b2Var;
            case 2:
                f0Var.BC(nVar);
                return b2Var;
            case 3:
                return Boolean.valueOf(f0Var.B8(nVar));
            case 4:
                return Boolean.valueOf(f0Var.B7());
            default:
                return Integer.valueOf(f0Var.KM.N());
        }
    }
}
