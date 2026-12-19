package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class bh extends p60.d {
    public final /* synthetic */ byte CF;
    public String CG;
    public int CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ bj CK;
    public byte CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bh(bj bjVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CK = bjVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        bj bjVar = this.CK;
        this.CJ = obj;
        switch (b) {
            case 0:
                return bjVar.BL(null, null, null, this);
            default:
                return bjVar.BM(null, null, this);
        }
    }
}
