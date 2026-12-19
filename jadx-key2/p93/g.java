package p93;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends p60.d {
    public /* synthetic */ Object CF;
    public final /* synthetic */ k51.cv CG;
    public int CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k51.cv cvVar, p58.f fVar) {
        super(fVar);
        this.CG = cvVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CH |= Integer.MIN_VALUE;
        return this.CG.emit(null, this);
    }
}
