package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mf implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ mg CG;
    public final /* synthetic */ boolean CH;

    public /* synthetic */ mf(mg mgVar, boolean z, byte b) {
        this.CF = b;
        this.CG = mgVar;
        this.CH = z;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        boolean z = this.CH;
        mg mgVar = this.CG;
        switch (b) {
            case 0:
                mgVar.H.invoke(Boolean.valueOf(z), Boolean.FALSE);
                break;
            default:
                mgVar.H.invoke(Boolean.valueOf(z), Boolean.TRUE);
                break;
        }
        return b2Var;
    }
}
