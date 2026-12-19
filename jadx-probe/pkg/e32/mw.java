package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class mw extends p60.d {
    public final /* synthetic */ byte CF;
    public mz CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ mz CJ;
    public boolean CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw(mz mzVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CJ = mzVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        mz mzVar = this.CJ;
        switch (b) {
            case 0:
                this.CH = obj;
                return mzVar.K(null, null, null, this);
            default:
                this.CH = obj;
                return mzVar.M(null, null, this);
        }
    }
}
