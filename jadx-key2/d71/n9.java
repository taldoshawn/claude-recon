package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n9 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ e4.cz CG;
    public final /* synthetic */ i9.d CH;
    public final /* synthetic */ int CJ;

    public /* synthetic */ n9(e4.cz czVar, i9.d dVar, int i, byte b) {
        this.CF = b;
        this.CG = czVar;
        this.CH = dVar;
        this.CJ = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        i9.d dVar = this.CH;
        e4.cz czVar = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                g3.B5(czVar, dVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                i94.bw.C(czVar, dVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
