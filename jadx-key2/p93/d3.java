package p93;

/* JADX INFO: loaded from: classes7.dex */
public final class d3 extends p60.d {
    public p94.x CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ d4 CH;
    public int CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(d4 d4Var, p58.f fVar) {
        super(fVar);
        this.CH = d4Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CG = obj;
        this.CJ |= Integer.MIN_VALUE;
        return this.CH.B(this);
    }
}
