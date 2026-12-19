package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class c4 extends p60.d {
    public /* synthetic */ Object CF;
    public int CG;
    public final /* synthetic */ bn CH;
    public Object CJ;
    public q CK;
    public int CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(bn bnVar, p58.f fVar) {
        super(fVar);
        this.CH = bnVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CG |= Integer.MIN_VALUE;
        return this.CH.emit(null, this);
    }
}
