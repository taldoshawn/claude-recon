package d71;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class nc implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k51.dk CG;
    public final /* synthetic */ p69.b CH;

    public /* synthetic */ nc(k51.dk dkVar, p69.b bVar, byte b) {
        this.CF = b;
        this.CG = dkVar;
        this.CH = bVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.b bVar = this.CH;
        k51.dk dkVar = this.CG;
        switch (b) {
            case 0:
                if (k67.fq.F == null) {
                    dkVar.B();
                }
                bVar.invoke();
                break;
            default:
                dkVar.B();
                bVar.invoke();
                break;
        }
        return b2Var;
    }
}
