package f4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bd implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g8.cq CG;
    public final /* synthetic */ i9.d CH;
    public final /* synthetic */ int CJ;

    public /* synthetic */ bd(g8.cq cqVar, i9.d dVar, int i, byte b) {
        this.CF = b;
        this.CG = cqVar;
        this.CH = dVar;
        this.CJ = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        i9.d dVar = this.CH;
        g8.cq cqVar = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                c8.K(cqVar, dVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                c8.N(cqVar, dVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
