package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lk implements p69.b {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ p69.g CH;

    public /* synthetic */ lk(p69.g gVar, boolean z) {
        this.CH = gVar;
        this.CG = z;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.g gVar = this.CH;
        boolean z = this.CG;
        switch (b) {
            case 0:
                gVar.invoke(Boolean.valueOf(z));
                break;
            default:
                gVar.invoke(Boolean.valueOf(!z));
                break;
        }
        return b2Var;
    }

    public /* synthetic */ lk(boolean z, p69.g gVar) {
        this.CG = z;
        this.CH = gVar;
    }
}
