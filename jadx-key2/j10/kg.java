package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class kg extends p60.d {
    public final /* synthetic */ byte CF;
    public q00.d CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ f91.q CJ;
    public boolean CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kg(f91.q qVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CJ = qVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        f91.q qVar = this.CJ;
        switch (b) {
            case 0:
                this.CH = obj;
                return qVar.G(this);
            default:
                this.CH = obj;
                return qVar.J(this);
        }
    }
}
