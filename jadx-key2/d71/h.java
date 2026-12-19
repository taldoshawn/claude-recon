package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ q CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(q qVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = qVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        q qVar = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                qVar.getClass();
                return q.D(null, this);
            default:
                this.CG = obj;
                return q.G(qVar, this);
        }
    }
}
