package f92;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ c2 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(c2 c2Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = c2Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        c2 c2Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return c2Var.C(null, this);
            case 1:
                this.CG = obj;
                c2Var.M(this);
                return bVar;
            case 2:
                this.CG = obj;
                c2Var.N(this);
                return bVar;
            case 3:
                this.CG = obj;
                return c2Var.P(null, this);
            default:
                this.CG = obj;
                return c2Var.Q(null, false, this);
        }
    }
}
