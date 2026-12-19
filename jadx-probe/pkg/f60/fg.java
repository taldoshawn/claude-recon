package f60;

/* JADX INFO: loaded from: classes5.dex */
public final class fg extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ e92.hm CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fg(e92.hm hmVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = hmVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        e92.hm hmVar = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return hmVar.B7(null, this);
            default:
                this.CG = obj;
                return hmVar.BF(null, this);
        }
    }
}
