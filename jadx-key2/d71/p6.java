package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p6 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ m1.d2 CG;
    public final /* synthetic */ o6.b CH;
    public final /* synthetic */ int CJ;

    public /* synthetic */ p6(m1.d2 d2Var, o6.b bVar, int i, byte b) {
        this.CF = b;
        this.CG = d2Var;
        this.CH = bVar;
        this.CJ = i;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        o6.b bVar = this.CH;
        m1.d2 d2Var = this.CG;
        m1.d1 d1Var = (m1.d1) obj;
        switch (b) {
            case 0:
                d1Var.K(d2Var, (o6.b.M(bVar.B) - d2Var.CF) / 2, i, 0.0f);
                break;
            default:
                d1Var.K(d2Var, (o6.b.M(bVar.B) - i) / 2, 0, 0.0f);
                break;
        }
        return b2Var;
    }
}
