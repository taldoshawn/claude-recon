package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class b4 extends p60.d {
    public /* synthetic */ Object CF;
    public int CG;
    public final /* synthetic */ b5 CH;
    public q CJ;
    public p94.x CK;
    public int CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(b5 b5Var, p58.f fVar) {
        super(fVar);
        this.CH = b5Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CG |= Integer.MIN_VALUE;
        return this.CH.B(null, this);
    }
}
