package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g9 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ String CH;

    public /* synthetic */ g9(k0 k0Var, String str, byte b) {
        this.CF = b;
        this.CG = k0Var;
        this.CH = str;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        String str = this.CH;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                k0Var.B26(str);
                break;
            case 1:
                k0Var.NK.D(str, k0Var.S5().BN());
                break;
            case 2:
                k0.PB(k0Var, true, new g9(k0Var, str, (byte) 3), 2);
                break;
            default:
                k0Var.B64(str);
                break;
        }
        return b2Var;
    }
}
