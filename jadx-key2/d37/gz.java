package d37;

/* JADX INFO: loaded from: classes.dex */
public final class gz extends p60.d {
    public final /* synthetic */ byte CF;
    public Object CG;
    public Object CH;
    public byte CJ;
    public Object CK;
    public Object CL;
    public Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gz(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CM = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CH = obj;
                return gm.BB(null, null, null, this);
            case 1:
                this.CH = obj;
                return ((d38.br) this.CM).H(null, null, null, null, this);
            case 2:
                this.CH = obj;
                return ((d38.dw) this.CM).D(this);
            case 3:
                this.CH = obj;
                return ((d38.fn) this.CM).F(null, null, this);
            case 4:
                this.CH = obj;
                return ((d38.gg) this.CM).F(null, this);
            case 5:
                this.CH = obj;
                return d38.gv.D((d38.gv) this.CM, null, null, null, this);
            case 6:
                this.CH = obj;
                return ((e81.jc) this.CM).C(null, this);
            case 7:
                this.CL = obj;
                return ((e92.d3) this.CM).C(null, this);
            case 8:
                this.CL = obj;
                return ((f78.m) this.CM).G(null, null, null, this);
            case 9:
                this.CL = obj;
                return ((f78.p) this.CM).F(null, null, null, this);
            case 10:
                this.CH = obj;
                return g80.n.D((g80.n) this.CM, null, null, this);
            case 11:
                this.CH = obj;
                ((h75.kl) this.CM).C(null, null, null, this);
                return p59.b.CF;
            case 12:
                this.CH = obj;
                return ((i13.b) this.CM).C(null, null, this);
            default:
                this.CH = obj;
                return ((k80.d) this.CM).J(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gz(p58.f fVar) {
        super(fVar);
        this.CF = (byte) 0;
    }
}
