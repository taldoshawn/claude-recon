package e32;

/* JADX INFO: loaded from: classes.dex */
public final class jd extends p60.d {
    public boolean CF;
    public boolean CG;
    public int CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ k0 CK;
    public byte CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd(k0 k0Var, p58.f fVar) {
        super(fVar);
        this.CK = k0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CJ = obj;
        return this.CK.ZM(null, null, null, null, false, false, null, this);
    }
}
