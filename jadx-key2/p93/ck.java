package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class ck extends p60.d {
    public cl CF;
    public q CG;
    public cm CH;
    public p90.c7 CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ cl CL;
    public int CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(cl clVar, p58.f fVar) {
        super(fVar);
        this.CL = clVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.CK = obj;
        this.CM |= Integer.MIN_VALUE;
        cl.R(this.CL, null, this);
        return p59.b.CF;
    }
}
