package p93;

/* JADX INFO: loaded from: classes.dex */
public final class bb extends p60.d {
    public /* synthetic */ Object CF;
    public int CG;
    public final /* synthetic */ d54.d1 CH;
    public q CJ;
    public Throwable CK;
    public int CL;
    public int CM;
    public long CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(d54.d1 d1Var, p58.f fVar) {
        super(fVar);
        this.CH = d1Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CG |= Integer.MIN_VALUE;
        return this.CH.B(null, this);
    }
}
