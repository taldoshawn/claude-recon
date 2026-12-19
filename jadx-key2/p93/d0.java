package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends p60.d {
    public q CF;
    public d2 CG;
    public p90.c7 CH;
    public Object CJ;
    public Object CK;
    public /* synthetic */ Object CL;
    public final /* synthetic */ d1 CM;
    public int CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(d1 d1Var, p58.f fVar) {
        super(fVar);
        this.CM = d1Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CL = obj;
        this.CN |= Integer.MIN_VALUE;
        this.CM.B(null, this);
        return p59.b.CF;
    }
}
