package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pd implements p69.j {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ long CJ;
    public final /* synthetic */ j6.w CK;
    public final /* synthetic */ int CL;
    public final /* synthetic */ int CM;
    public final /* synthetic */ byte CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pd(int i, String str, n4.bs bsVar, long j, j6.w wVar, o5.m mVar, int i24, int i39) {
        this.CL = i;
        this.CG = str;
        this.CH = bsVar;
        this.CJ = j;
        this.CK = wVar;
        this.CP = mVar;
        this.CM = i24;
        this.CN = i39;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CM;
        Object obj3 = this.CH;
        Object obj4 = this.CP;
        Object obj5 = this.CG;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                pk.C(this.CL, (String) obj5, (n4.bs) obj3, this.CJ, this.CK, (o5.m) obj4, (h9.m) obj, iC2, this.CN);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                e74.b0.B((String) obj5, (n4.bs) obj3, this.CJ, this.CK, (o6.r) obj4, this.CL, (h9.m) obj, iC3, this.CN);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                ((h0.c7) obj5).B((Long) obj3, this.CL, (h0.c8) obj4, this.CK, this.CJ, (h9.m) obj, iC4, this.CN);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC5 = h9.j.C2(i | 1);
                j88.bl.B5((String) obj5, (String) obj4, (n4.bs) obj3, this.CJ, this.CK, this.CL, (h9.m) obj, iC5, this.CN);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pd(h0.c7 c7Var, Long l, int i, h0.c8 c8Var, j6.w wVar, long j, int i24, int i39) {
        this.CG = c7Var;
        this.CH = l;
        this.CL = i;
        this.CP = c8Var;
        this.CK = wVar;
        this.CJ = j;
        this.CM = i24;
        this.CN = i39;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pd(String str, String str2, n4.bs bsVar, long j, j6.w wVar, int i, int i24, int i39) {
        this.CG = str;
        this.CP = str2;
        this.CH = bsVar;
        this.CJ = j;
        this.CK = wVar;
        this.CL = i;
        this.CM = i24;
        this.CN = i39;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pd(String str, n4.bs bsVar, long j, j6.w wVar, o6.r rVar, int i, int i24, int i39) {
        this.CG = str;
        this.CH = bsVar;
        this.CJ = j;
        this.CK = wVar;
        this.CP = rVar;
        this.CL = i;
        this.CM = i24;
        this.CN = i39;
    }
}
