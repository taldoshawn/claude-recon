package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class bx extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ bz CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bx(bz bzVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = bzVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        bz bzVar = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return bzVar.F(null, false, this);
            case 1:
                this.CG = obj;
                return bzVar.H(null, this);
            case 2:
                this.CG = obj;
                return bzVar.J(null, this);
            default:
                this.CG = obj;
                return bzVar.K(null, this);
        }
    }
}
