package f94;

/* JADX INFO: loaded from: classes3.dex */
public final class b2 extends p60.d {
    public final /* synthetic */ byte CF;
    public String CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ bc_ CJ;
    public byte CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b2(bc_ bc_Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CJ = bc_Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        bc_ bc_Var = this.CJ;
        this.CH = obj;
        switch (b) {
            case 0:
                return bc_Var.CK(this);
            case 1:
                return bc_Var.D3(null, this);
            default:
                return bc_Var.DC(null, this);
        }
    }
}
