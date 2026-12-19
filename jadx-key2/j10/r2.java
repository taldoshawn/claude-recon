package j10;

/* JADX INFO: loaded from: classes4.dex */
public final class r2 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ r3 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r2(r3 r3Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = r3Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        r3 r3Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return r3Var.C(null, this);
            default:
                this.CG = obj;
                return r3Var.D(null, null, this);
        }
    }
}
