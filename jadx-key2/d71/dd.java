package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dd implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d69.fq CG;
    public final /* synthetic */ d64.df CH;

    public /* synthetic */ dd(d69.fq fqVar, d64.df dfVar, byte b) {
        this.CF = b;
        this.CG = fqVar;
        this.CH = dfVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        d64.df dfVar = this.CH;
        d69.fq fqVar = this.CG;
        switch (b) {
            case 0:
                fqVar.W = dfVar;
                break;
            case 1:
                fqVar.P(dfVar);
                break;
            default:
                fqVar.P(dfVar);
                break;
        }
        return b2Var;
    }
}
