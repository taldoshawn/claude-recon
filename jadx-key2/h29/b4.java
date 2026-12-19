package h29;

/* JADX INFO: loaded from: classes4.dex */
public final class b4 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ b7 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b4(b7 b7Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = b7Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        b7 b7Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return b7Var.BG(this);
            case 1:
                this.CG = obj;
                return b7Var.BJ(null, this);
            case 2:
                this.CG = obj;
                return this.CH.C1(null, null, false, null, this);
            default:
                this.CG = obj;
                return b7Var.C5(null, null, null, this);
        }
    }
}
