package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class ln extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ lr CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ln(lr lrVar, g51.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = lrVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        lr lrVar = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return lrVar.B(null, this);
            default:
                this.CG = obj;
                return lrVar.D(null, this);
        }
    }
}
