package f94;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ bc_ CH;
    public boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(bc_ bc_Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = bc_Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        bc_ bc_Var = this.CH;
        this.CG = obj;
        switch (b) {
            case 0:
                return bc_Var.B2(null, null, null, this);
            case 1:
                return bc_Var.CV(this);
            case 2:
                return bc_Var.D5(null, null, this);
            case 3:
                return bc_Var.DF(null, null, this);
            default:
                return bc_Var.DH(null, this);
        }
    }
}
