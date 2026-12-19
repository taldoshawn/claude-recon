package e32;

/* JADX INFO: loaded from: classes.dex */
public final class mv extends p60.d {
    public final /* synthetic */ byte CF;
    public int CG;
    public /* synthetic */ Object CH;
    public boolean CJ;
    public final /* synthetic */ Object CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mv(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CK = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        Object obj2 = this.CK;
        switch (b) {
            case 0:
                this.CH = obj;
                return ((mz) obj2).F(null, null, false, this);
            default:
                this.CH = obj;
                return ((i88.ck) obj2).BT(this);
        }
    }
}
