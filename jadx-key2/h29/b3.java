package h29;

/* JADX INFO: loaded from: classes5.dex */
public final class b3 extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ b7 CH;
    public byte CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b3(b7 b7Var, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CH = b7Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        b7 b7Var = this.CH;
        this.CG = obj;
        switch (b) {
            case 0:
                return b7Var.BF(this);
            default:
                return b7Var.BN(this);
        }
    }
}
