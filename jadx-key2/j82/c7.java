package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class c7 extends p60.d {
    public long CF;
    public long CG;
    public cs CH;
    public int CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ c9 CL;
    public byte CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(c9 c9Var, p58.f fVar) {
        super(fVar);
        this.CL = c9Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CK = obj;
        return this.CL.F(this);
    }
}
