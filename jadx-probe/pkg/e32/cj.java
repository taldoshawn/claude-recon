package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cj implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ int CJ;
    public final /* synthetic */ p69.j CK;

    public /* synthetic */ cj(boolean z, boolean z8, p69.j jVar, int i, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = z8;
        this.CK = jVar;
        this.CJ = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        p69.j jVar = this.CK;
        boolean z = this.CH;
        boolean z8 = this.CG;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                g4.P(z8, z, jVar, (h9.m) obj, h9.j.C2(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                h19.cg.C(z8, z, (i9.d) jVar, (h9.m) obj, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
