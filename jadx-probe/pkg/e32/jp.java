package e32;

/* JADX INFO: loaded from: classes.dex */
public final class jp extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ k0 CH;
    public byte CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jp(k0 k0Var, p58.f fVar, byte b) {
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
                return k0Var.B40(this);
            default:
                this.CG = obj;
                return k0Var.B59(null, this);
        }
    }
}
