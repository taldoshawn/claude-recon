package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class kb extends p60.d {
    public final /* synthetic */ byte CF;
    public int CG;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kb(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.K0 = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.K0 = obj;
                return kd.B(null, null, null, 0, null, null, null, null, null, this);
            case 1:
                this.CH = obj;
                return ((e37.c6) this.K0).F(null, null, this);
            case 2:
                this.CH = obj;
                return ((e38.fk) this.K0).N(null, null, 0, null, null, this);
            case 3:
                this.CH = obj;
                return ((f15.ms) this.K0).B(null, null, this);
            case 4:
                this.CH = obj;
                return ((d47.b2) this.K0).G(null, null, null, this);
            case 5:
                this.JX = obj;
                return ((com.anthropic.claude.design.draganddrop.c) this.JZ).D(this);
            case 6:
                this.CH = obj;
                return ((h91.s) this.K0).J(null, null, this);
            case 7:
                this.K0 = obj;
                return ((h93.p) this.JZ).D(null, null, null, this);
            case 8:
                this.JX = obj;
                return ((i34.p) this.JZ).G(this);
            default:
                this.CH = obj;
                return ((i88.g) this.K0).S(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kb(Object obj, boolean z, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.JZ = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kb(p58.f fVar) {
        super(fVar);
        this.CF = (byte) 0;
    }
}
