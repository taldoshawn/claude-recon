package j10;

/* JADX INFO: loaded from: classes4.dex */
public final class ld extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ lf CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ld(lf lfVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = lfVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        lf lfVar = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return lfVar.B(null, this);
            default:
                this.CG = obj;
                return lfVar.C(null, this);
        }
    }
}
