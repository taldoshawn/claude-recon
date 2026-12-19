package i22;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends p60.d {
    public final /* synthetic */ byte CF;
    public int CG;
    public /* synthetic */ Object CH;
    public byte CJ;
    public final /* synthetic */ Object CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CK = obj;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        Object obj2 = this.CK;
        this.CH = obj;
        switch (b) {
            case 0:
                return ((k) obj2).M(0, null, null, this);
            default:
                return ((k88.c3) obj2).L(this);
        }
    }
}
