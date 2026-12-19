package f4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bc_ implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g8.bx CG;
    public final /* synthetic */ i9.d CH;
    public final /* synthetic */ int CJ;

    public /* synthetic */ bc_(g8.bx bxVar, i9.d dVar, int i, byte b) {
        this.CF = b;
        this.CG = bxVar;
        this.CH = dVar;
        this.CJ = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        i9.d dVar = this.CH;
        g8.bx bxVar = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                c8.J(bxVar, dVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                c8.M(bxVar, dVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
