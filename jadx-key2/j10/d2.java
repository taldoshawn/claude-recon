package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class d2 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ d4 CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d2(d4 d4Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = d4Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        d4 d4Var = this.CH;
        switch (b) {
            case 0:
                this.CG = obj;
                return d4Var.B(this);
            default:
                this.CG = obj;
                return d4Var.C(this);
        }
    }
}
