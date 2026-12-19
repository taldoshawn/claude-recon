package p93;

/* JADX INFO: loaded from: classes7.dex */
public final class bj extends p60.d {
    public /* synthetic */ Object CF;
    public final /* synthetic */ bk CG;
    public int CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(bk bkVar, p58.f fVar) {
        super(fVar);
        this.CG = bkVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CH |= Integer.MIN_VALUE;
        return this.CG.emit(null, this);
    }
}
