package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dg implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d69.fq CG;
    public final /* synthetic */ d64.f9 CH;

    public /* synthetic */ dg(d69.fq fqVar, d64.f9 f9Var, byte b) {
        this.CF = b;
        this.CG = fqVar;
        this.CH = f9Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        d64.f9 f9Var = this.CH;
        d69.fq fqVar = this.CG;
        switch (b) {
            case 0:
                p90.b9.BF(fqVar.C, null, 0, new d69.fp(fqVar, f9Var, (byte) 0), 3);
                break;
            case 1:
                if (fqVar.J() != f9Var && !((Boolean) f9Var.H.getValue()).booleanValue()) {
                    fqVar.B1.N(f9Var.C);
                }
                break;
            case 2:
                fqVar.P(f9Var);
                break;
            default:
                fqVar.P(f9Var);
                break;
        }
        return b2Var;
    }
}
