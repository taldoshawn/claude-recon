package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class p3 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ p7 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p3(p7 p7Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = p7Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p7 p7Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return p7Var.D(null, null, this);
            default:
                this.CG = obj;
                return p7Var.H(null, null, this);
        }
    }
}
