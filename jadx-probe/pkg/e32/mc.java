package e32;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mc implements p69.j {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ int CG;
    public final /* synthetic */ j6.w CH;
    public final /* synthetic */ long CJ;
    public final /* synthetic */ int CK;

    public /* synthetic */ mc(int i, long j, j6.w wVar, int i24) {
        this.CG = i;
        this.CJ = j;
        this.CH = wVar;
        this.CK = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                d72.nw.D(this.CG, iC2, this.CJ, (h9.m) obj, this.CH);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                j78.bx.L(this.CG, iC3, this.CJ, (h9.m) obj, this.CH);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ mc(int i, j6.w wVar, long j, int i24) {
        this.CG = i;
        this.CH = wVar;
        this.CJ = j;
        this.CK = i24;
    }
}
