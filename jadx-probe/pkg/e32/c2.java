package e32;

/* JADX INFO: loaded from: classes.dex */
public final class c2 extends p60.d {
    public final /* synthetic */ byte CF;
    public Object CG;
    public boolean CH;
    public byte CJ;
    public Object CK;
    public Object CL;
    public Iterable CM;
    public Object CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c2(Object obj, g51.l lVar, byte b) {
        super(lVar);
        this.CF = b;
        this.CP = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        Object obj2 = this.CP;
        switch (b) {
            case 0:
                this.CG = obj;
                return ((c9) obj2).BF(null, false, null, this);
            default:
                this.CN = obj;
                return ((f62.dm) obj2).GD(null, false, this);
        }
    }
}
