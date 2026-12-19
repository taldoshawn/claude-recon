package d71;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d9 implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ long CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ int CL;
    public final /* synthetic */ byte CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d9(String str, String str2, long j, String str3, boolean z, boolean z8, String str4, int i, int i24) {
        this.CG = str;
        this.CN = str2;
        this.CH = j;
        this.CP = str3;
        this.CJ = z;
        this.CK = z8;
        this.JX = str4;
        this.CL = i;
        this.CM = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CL;
        Object obj3 = this.JX;
        Object obj4 = this.CP;
        Object obj5 = this.CG;
        Object obj6 = this.CN;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                g3.B((p69.b) obj6, (j6.w) obj4, this.CJ, this.CK, (String) obj5, this.CH, (p69.j) obj3, (h9.m) obj, iC2, this.CM);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                f44.qp.H((String) obj5, (String) obj6, this.CH, (String) obj4, this.CJ, this.CK, (String) obj3, (h9.m) obj, iC3, this.CM);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                f44.qp.J((n4.l) obj5, (j6.w) obj4, this.CH, this.CJ, (p69.b) obj6, this.CK, (i9.d) obj3, (h9.m) obj, iC4, this.CM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC5 = h9.j.C2(i | 1);
                l02.d6.B(this.CJ, (e2.s) obj6, this.CK, (i9.d) obj5, (j6.w) obj4, this.CH, (i9.d) obj3, (h9.m) obj, iC5, this.CM);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d9(n4.l lVar, j6.w wVar, long j, boolean z, p69.b bVar, boolean z8, i9.d dVar, int i, int i24) {
        this.CG = lVar;
        this.CP = wVar;
        this.CH = j;
        this.CJ = z;
        this.CN = bVar;
        this.CK = z8;
        this.JX = dVar;
        this.CL = i;
        this.CM = i24;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d9(p69.b bVar, j6.w wVar, boolean z, boolean z8, String str, long j, p69.j jVar, int i, int i24) {
        this.CN = bVar;
        this.CP = wVar;
        this.CJ = z;
        this.CK = z8;
        this.CG = str;
        this.CH = j;
        this.JX = jVar;
        this.CL = i;
        this.CM = i24;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d9(boolean z, e2.s sVar, boolean z8, i9.d dVar, j6.w wVar, long j, i9.d dVar2, int i, int i24) {
        this.CJ = z;
        this.CN = sVar;
        this.CK = z8;
        this.CG = dVar;
        this.CP = wVar;
        this.CH = j;
        this.JX = dVar2;
        this.CL = i;
        this.CM = i24;
    }
}
