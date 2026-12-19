package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class b6 extends p60.d {
    public /* synthetic */ Object CF;
    public int CG;
    public final /* synthetic */ b3 CH;
    public q CJ;
    public int CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(b3 b3Var, p58.f fVar) {
        super(fVar);
        this.CH = b3Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CG |= Integer.MIN_VALUE;
        return this.CH.B(null, this);
    }
}
