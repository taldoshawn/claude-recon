package f4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b9 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g5.b7 CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ i9.d CJ;
    public final /* synthetic */ int CK;

    public /* synthetic */ b9(g5.b7 b7Var, boolean z, i9.d dVar, int i, byte b) {
        this.CF = b;
        this.CG = b7Var;
        this.CH = z;
        this.CJ = dVar;
        this.CK = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        i9.d dVar = this.CJ;
        boolean z = this.CH;
        g5.b7 b7Var = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                c8.H(b7Var, z, dVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                c8.L(b7Var, z, dVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
