package p93;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p60.d {
    public /* synthetic */ Object CF;
    public final /* synthetic */ c69.j CG;
    public int CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(c69.j jVar, p58.f fVar) {
        super(fVar);
        this.CG = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CH |= Integer.MIN_VALUE;
        return this.CG.emit(null, this);
    }
}
