package j10;

/* JADX INFO: loaded from: classes4.dex */
public final class qq extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ qr CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qq(qr qrVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = qrVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        qr qrVar = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return qrVar.D(null, this);
            default:
                this.CG = obj;
                return qrVar.H(null, null, this);
        }
    }
}
