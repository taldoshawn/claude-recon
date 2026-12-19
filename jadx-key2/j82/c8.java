package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class c8 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ c9 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c8(c9 c9Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = c9Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        c9 c9Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return c9Var.H(false, this);
            default:
                this.CG = obj;
                return c9Var.J(this);
        }
    }
}
