package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class cw extends p60.d {
    public final /* synthetic */ byte CF;
    public d0 CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ d0 CJ;
    public boolean CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cw(d0 d0Var, g51.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CJ = d0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        d0 d0Var = this.CJ;
        switch (b) {
            case 0:
                this.CH = obj;
                return this.CJ.F(null, null, null, null, null, null, this);
            case 1:
                this.CH = obj;
                return d0Var.L(null, null, null, this);
            default:
                this.CH = obj;
                return d0Var.BG(null, null, null, this);
        }
    }
}
