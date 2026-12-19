package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class c1 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ c9 CH;
    public byte CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(c9 c9Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = c9Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CG = obj;
                return this.CH.K(null, this);
            default:
                this.CG = obj;
                return this.CH.BM(null, null, null, null, this);
        }
    }
}
