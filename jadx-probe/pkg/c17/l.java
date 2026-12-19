package c17;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ m CG;
    public final /* synthetic */ b87.b CH;

    public /* synthetic */ l(m mVar, b87.b bVar, byte b) {
        this.CF = b;
        this.CG = mVar;
        this.CH = bVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        b87.b bVar = this.CH;
        m mVar = this.CG;
        d0.j jVar = (d0.j) obj;
        switch (b) {
            case 0:
                mVar.B(bVar, jVar);
                break;
            default:
                mVar.C(bVar, jVar);
                break;
        }
        return b2Var;
    }
}
