package f94;

/* JADX INFO: loaded from: classes4.dex */
public final class cp extends p60.d {
    public final /* synthetic */ byte CF;
    public Object CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ b04.f CJ;
    public boolean CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cp(b04.f fVar, p58.f fVar2, byte b) {
        super(fVar2);
        this.CF = b;
        this.CJ = fVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        b04.f fVar = this.CJ;
        switch (b) {
            case 0:
                this.CH = obj;
                return fVar.B9(this);
            default:
                this.CH = obj;
                return fVar.BK(this);
        }
    }
}
