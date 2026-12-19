package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class bf extends p60.d {
    public int CF;
    public long CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ bj CJ;
    public byte CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf(bj bjVar, p58.f fVar) {
        super(fVar);
        this.CJ = bjVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CH = obj;
        return this.CJ.W(null, null, 0L, this);
    }
}
