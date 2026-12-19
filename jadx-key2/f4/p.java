package f4;

import m4.dl;

/* JADX INFO: loaded from: classes.dex */
public final class p extends p60.d {
    public k2.f CF;
    public dl CG;
    public p90.b8 CH;
    public g5.b7 CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ t CL;
    public int CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar, p58.f fVar) {
        super(fVar);
        this.CL = tVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CK = obj;
        this.CM |= Integer.MIN_VALUE;
        return this.CL.B(null, null, this);
    }
}
