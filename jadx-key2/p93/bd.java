package p93;

/* JADX INFO: loaded from: classes.dex */
public final class bd extends p60.d {
    public Object CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ c69.j CH;
    public int CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(c69.j jVar, p58.f fVar) {
        super(fVar);
        this.CH = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CG = obj;
        this.CJ |= Integer.MIN_VALUE;
        return this.CH.emit(null, this);
    }
}
