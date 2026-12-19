package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class b8 extends p60.d {
    public final /* synthetic */ byte CF;
    public String CG;
    public String CH;
    public String CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ bj CL;
    public byte CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b8(bj bjVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CL = bjVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        bj bjVar = this.CL;
        switch (b) {
            case 0:
                this.CK = obj;
                return bjVar.B(null, null, null, this);
            case 1:
                this.CK = obj;
                return bjVar.C(null, null, null, this);
            default:
                this.CK = obj;
                return bjVar.BN(null, null, null, this);
        }
    }
}
