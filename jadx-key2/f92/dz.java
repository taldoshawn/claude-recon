package f92;

/* JADX INFO: loaded from: classes5.dex */
public final class dz extends p60.d {
    public long CF;
    public long CG;
    public long CH;
    public boolean CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ f3 CL;
    public byte CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz(f3 f3Var, cd cdVar) {
        super(cdVar);
        this.CL = f3Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CK = obj;
        return this.CL.W(0L, 0L, false, this);
    }
}
