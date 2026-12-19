package f92;

/* JADX INFO: loaded from: classes5.dex */
public final class dh extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ dk CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dh(dk dkVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = dkVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        dk dkVar = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                dkVar.B3(this);
                break;
            default:
                this.CG = obj;
                dkVar.B8(this);
                break;
        }
        return bVar;
    }
}
