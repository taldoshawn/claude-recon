package j10;

/* JADX INFO: loaded from: classes4.dex */
public final class kr extends p60.d {
    public g51.c CF;
    public g59.m CG;
    public char CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ l6 CK;
    public boolean CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(l6 l6Var, p58.f fVar) {
        super(fVar);
        this.CK = l6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CJ = obj;
        return this.CK.K(null, null, 0L, null, null, this);
    }
}
