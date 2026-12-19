package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends p60.d {
    public p92.b0 CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ d CH;
    public int CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, p58.f fVar) {
        super(fVar);
        this.CH = dVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CG = obj;
        this.CJ |= Integer.MIN_VALUE;
        return this.CH.K(null, this);
    }
}
