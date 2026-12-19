package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class md implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ mg CG;

    public /* synthetic */ md(mg mgVar, byte b) {
        this.CF = b;
        this.CG = mgVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        mg mgVar = this.CG;
        switch (b) {
            case 0:
                mgVar.W.invoke();
                break;
            default:
                mgVar.V.invoke();
                break;
        }
        return b2Var;
    }
}
