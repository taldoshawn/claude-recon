package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class bb extends p60.d {
    public boolean CF;
    public boolean CG;
    public boolean CH;
    public int CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ bj CL;
    public byte CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(bj bjVar, p58.f fVar) {
        super(fVar);
        this.CL = bjVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CK = obj;
        return this.CL.M(null, null, null, null, false, false, false, this);
    }
}
