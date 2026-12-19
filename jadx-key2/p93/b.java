package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends p60.d {
    public p94.x CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ cg CH;
    public int CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(cg cgVar, p58.f fVar) {
        super(fVar);
        this.CH = cgVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CG = obj;
        this.CJ |= Integer.MIN_VALUE;
        return this.CH.B(null, this);
    }
}
