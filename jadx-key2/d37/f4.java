package d37;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f4 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ j63.bb CG;
    public final /* synthetic */ g74.b0 CH;

    public /* synthetic */ f4(j63.bb bbVar, g74.b0 b0Var, byte b) {
        this.CF = b;
        this.CG = bbVar;
        this.CH = b0Var;
    }

    @Override // p69.b
    public final Object invoke() {
        boolean zB0;
        byte b = this.CF;
        g74.b0 b0Var = this.CH;
        j63.bb bbVar = this.CG;
        switch (b) {
            case 0:
                zB0 = bbVar.B0(b0Var);
                break;
            default:
                zB0 = bbVar.B0(b0Var);
                break;
        }
        return Boolean.valueOf(zB0);
    }
}
