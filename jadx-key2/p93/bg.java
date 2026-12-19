package p93;

/* JADX INFO: loaded from: classes7.dex */
public final class bg extends p60.d {
    public /* synthetic */ Object CF;
    public int CG;
    public final /* synthetic */ bh CH;
    public Object CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(bh bhVar, p58.f fVar) {
        super(fVar);
        this.CH = bhVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        this.CG |= Integer.MIN_VALUE;
        return this.CH.B(null, this);
    }
}
