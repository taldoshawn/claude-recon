package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pg implements p69.j {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ String CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ n4.bs CJ;
    public final /* synthetic */ long CK;
    public final /* synthetic */ j6.w CL;
    public final /* synthetic */ int CM;
    public final /* synthetic */ byte CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pg(String str, String str2, n4.bs bsVar, long j, j6.w wVar, o5.m mVar, p69.l lVar, int i, int i24) {
        this.CG = str;
        this.CH = str2;
        this.CJ = bsVar;
        this.CK = j;
        this.CL = wVar;
        this.CP = mVar;
        this.JX = lVar;
        this.CM = i;
        this.CN = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CM;
        Object obj3 = this.JX;
        Object obj4 = this.CP;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                pk.D(this.CG, this.CH, this.CJ, this.CK, this.CL, (o5.m) obj4, (p69.l) obj3, (h9.m) obj, iC2, this.CN);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                j03.bx.B(this.CG, (p69.g) obj4, this.CH, this.CJ, this.CK, this.CL, (String) obj3, (h9.m) obj, iC3, this.CN);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pg(String str, p69.g gVar, String str2, n4.bs bsVar, long j, j6.w wVar, String str3, int i, int i24) {
        this.CG = str;
        this.CP = gVar;
        this.CH = str2;
        this.CJ = bsVar;
        this.CK = j;
        this.CL = wVar;
        this.JX = str3;
        this.CM = i;
        this.CN = i24;
    }
}
