package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class bt extends p60.d {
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
    public final /* synthetic */ Object K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.K1 = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        Object obj2 = this.K1;
        switch (b) {
            case 0:
                this.CH = obj;
                return ((c9) obj2).F(null, null, null, null, null, null, null, null, null, this);
            case 1:
                this.K0 = obj;
                return ((e38.cm) obj2).C9(null, null, null, null, null, this);
            case 2:
                this.K0 = obj;
                return ((e81.f7) obj2).F8(null, null, null, this);
            case 3:
                this.CH = obj;
                return ((f34.qv) obj2).K(null, null, null, null, null, this);
            case 4:
                this.CH = obj;
                return ((h34.kq) obj2).B5(null, null, null, null, null, null, null, null, null, null, null, this);
            case 5:
                this.CH = obj;
                return ((com.anthropic.claude.filedownload.h) obj2).K(null, null, null, null, null, null, null, this);
            case 6:
                this.CH = obj;
                return ((j83.qd) obj2).B(null, null, null, this);
            default:
                this.K0 = obj;
                ((k88.w) obj2).W(null, null, this);
                return p59.b.CF;
        }
    }
}
