package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class c6 extends p60.d {
    public final /* synthetic */ byte CF;
    public Object CG;
    public Object CH;
    public byte CJ;
    public Object CK;
    public Object CL;
    public Object CM;
    public Object CN;
    public Object CP;
    public Object JX;
    public Object JZ;
    public Object K0;
    public Object K1;
    public Object K2;
    public Object K3;
    public Object K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c6(Object obj, p60.d dVar, byte b) {
        super(dVar);
        this.CF = b;
        this.K4 = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CH = obj;
                return ((c9) this.K4).BR(null, null, null, null, null, null, null, null, this);
            case 1:
                this.K3 = obj;
                return ((h82.dj) this.K4).B6(this);
            default:
                this.CH = obj;
                return f15.dz.K(null, null, null, null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c6(p58.f fVar) {
        super(fVar);
        this.CF = (byte) 2;
    }
}
