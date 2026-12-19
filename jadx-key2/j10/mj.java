package j10;

/* JADX INFO: loaded from: classes5.dex */
public final class mj extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ mk CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj(mk mkVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = mkVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CG = obj;
                return this.CH.J(null, false, this);
            default:
                this.CG = obj;
                return this.CH.L(null, null, null, 0, 0L, null, false, false, this);
        }
    }
}
