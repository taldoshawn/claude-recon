package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hv implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ c70.df CH;

    public /* synthetic */ hv(k0 k0Var, c70.df dfVar, byte b) {
        this.CF = b;
        this.CG = k0Var;
        this.CH = dfVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        c70.df dfVar = this.CH;
        k0 k0Var = this.CG;
        int iIntValue = ((Integer) obj).intValue();
        switch (b) {
            case 0:
                if (iIntValue > 0) {
                    k0Var.S5().CH(iIntValue, dfVar);
                }
                break;
            default:
                if (iIntValue > 0) {
                    k0Var.S5().CH(iIntValue, dfVar);
                }
                break;
        }
        return b2Var;
    }
}
