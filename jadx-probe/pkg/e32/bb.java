package e32;

/* JADX INFO: loaded from: classes5.dex */
public final class bb extends p60.d {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public long CH;
    public /* synthetic */ Object CJ;
    public byte CK;
    public Object CL;
    public Object CM;
    public Object CN;
    public Object CP;
    public Object JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bb(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.JX = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CJ = obj;
                return bd.F(null, null, null, null, 0L, false, null, this);
            case 1:
                this.CJ = obj;
                return ((e37.bb) this.JX).C2(null, null, null, false, 0L, this);
            case 2:
                this.CJ = obj;
                return ((e81.fq) this.JX).D(null, null, null, 0L, null, this);
            default:
                this.CJ = obj;
                return ((h34.gg) this.JX).B(null, null, 0L, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(b9 b9Var) {
        super(b9Var);
        this.CF = (byte) 0;
    }
}
