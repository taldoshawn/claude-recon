package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class hc extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ hk CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hc(hk hkVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = hkVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        hk hkVar = this.CH;
        this.CG = obj;
        switch (b) {
            case 0:
                return hkVar.B(this);
            default:
                return hkVar.D(this);
        }
    }
}
