package f94;

/* JADX INFO: loaded from: classes5.dex */
public final class b3 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ bc_ CH;
    public byte CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b3(bc_ bc_Var, p58.f fVar, byte b) {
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
                return bc_Var.CL(this);
            case 1:
                return bc_Var.CR(this);
            default:
                return bc_Var.DL(null, this);
        }
    }
}
