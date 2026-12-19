package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class bl extends p60.d {
    public /* synthetic */ Object CF;
    public int CG;
    public final /* synthetic */ b5 CH;
    public bn CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(b5 b5Var, p58.f fVar) {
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
