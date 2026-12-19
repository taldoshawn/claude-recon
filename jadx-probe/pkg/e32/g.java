package e32;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends p60.d {
    public final /* synthetic */ byte CF;
    public int CG;
    public int CH;
    public int CJ;
    public /* synthetic */ Object CK;
    public byte CL;
    public Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CN = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        Object obj2 = this.CN;
        switch (b) {
            case 0:
                this.CK = obj;
                return ((n) obj2).B(this);
            case 1:
                this.CK = obj;
                return ((c9) obj2).H(null, 0, 0, this);
            case 2:
                this.CK = obj;
                return ((g19.b2) obj2).G(this);
            case 3:
                this.CK = obj;
                return ((i69.g) obj2).B0(null, this);
            default:
                this.CK = obj;
                return ((k73.fz) obj2).PW(this);
        }
    }
}
