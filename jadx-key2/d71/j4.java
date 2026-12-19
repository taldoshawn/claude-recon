package d71;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j4 implements p69.j {
    public final /* synthetic */ byte CF = 2;
    public final /* synthetic */ int CG;
    public final /* synthetic */ int CH;
    public final /* synthetic */ int CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    public /* synthetic */ j4(int i, int i24, p69.g gVar, p69.g gVar2, p69.b bVar, i9.d dVar, int i39) {
        this.CG = i;
        this.CH = i24;
        this.CN = gVar;
        this.CK = gVar2;
        this.CM = bVar;
        this.CL = dVar;
        this.CJ = i39;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        Object obj3 = this.CM;
        Object obj4 = this.CL;
        Object obj5 = this.CK;
        Object obj6 = this.CN;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                jb.B((d69.g1) obj5, this.CG, this.CH, (k84.hn) obj4, (p69.b) obj3, (p69.g) obj6, (h9.m) obj, iC2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                f44.hz.K((String) obj5, (String) obj4, this.CG, this.CH, (n4.bs) obj3, (j6.w) obj6, (h9.m) obj, iC3);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                j77.b0.V(this.CG, this.CH, (p69.g) obj6, (p69.g) obj5, (p69.b) obj3, (i9.d) obj4, (h9.m) obj, iC4);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC5 = h9.j.C2(i | 1);
                k73.cz.D(this.CG, this.CH, (p69.g) obj6, (p69.k) obj5, (String) obj4, (k73.bz) obj3, (h9.m) obj, iC5);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ j4(int i, int i24, p69.g gVar, p69.k kVar, String str, k73.bz bzVar, int i39) {
        this.CG = i;
        this.CH = i24;
        this.CN = gVar;
        this.CK = kVar;
        this.CL = str;
        this.CM = bzVar;
        this.CJ = i39;
    }

    public /* synthetic */ j4(d69.g1 g1Var, int i, int i24, k84.hn hnVar, p69.b bVar, p69.g gVar, int i39) {
        this.CK = g1Var;
        this.CG = i;
        this.CH = i24;
        this.CL = hnVar;
        this.CM = bVar;
        this.CN = gVar;
        this.CJ = i39;
    }

    public /* synthetic */ j4(String str, String str2, int i, int i24, n4.bs bsVar, j6.w wVar, int i39) {
        this.CK = str;
        this.CL = str2;
        this.CG = i;
        this.CH = i24;
        this.CM = bsVar;
        this.CN = wVar;
        this.CJ = i39;
    }
}
