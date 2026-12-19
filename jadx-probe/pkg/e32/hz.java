package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class hz extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ k0 CH;
    public byte CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hz(k0 k0Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = k0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        k0 k0Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return k0Var.PG(null, false, this);
            case 1:
                this.CG = obj;
                return k0Var.QC(null, this);
            case 2:
                this.CG = obj;
                return k0Var.QW(this);
            case 3:
                this.CG = obj;
                return k0Var.B15(this);
            case 4:
                this.CG = obj;
                return k0Var.B46(null, this);
            case 5:
                this.CG = obj;
                return k0Var.B47(this);
            case 6:
                this.CG = obj;
                return k0Var.B58(this);
            case 7:
                this.CG = obj;
                return k0Var.B61(this);
            default:
                this.CG = obj;
                return k0Var.B62(this);
        }
    }
}
