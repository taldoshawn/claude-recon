package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ q2 CH;
    public byte CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(q2 q2Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = q2Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        q2 q2Var = this.CH;
        this.CG = obj;
        switch (b) {
            case 0:
                return q2Var.C(this);
            case 1:
                return q2Var.V(null, this);
            case 2:
                return q2Var.W(this);
            case 3:
                return q2Var.Z(null, this);
            case 4:
                return q2Var.B0(this);
            default:
                return q2Var.B1(null, this);
        }
    }
}
