package d27;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends p60.d {
    public final /* synthetic */ byte CF;
    public Long CG;
    public /* synthetic */ Object CH;
    public byte CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                this.CH = obj;
                return n.X(null, null, this);
            default:
                this.CH = obj;
                return n.B1(0, null, null, null, null, null, null, null, this);
        }
    }
}
