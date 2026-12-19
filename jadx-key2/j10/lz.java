package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class lz extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ m5 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lz(m5 m5Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = m5Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        m5 m5Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return m5Var.B(null, this);
            case 1:
                this.CG = obj;
                return m5Var.G(null, this);
            case 2:
                this.CG = obj;
                return m5Var.J(null, null, null, this);
            default:
                this.CG = obj;
                return m5Var.M(null, null, 0, this);
        }
    }
}
