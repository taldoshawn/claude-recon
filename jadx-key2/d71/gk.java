package d71;

import j84.bq3;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class gk implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ String CG;
    public final /* synthetic */ j6.w CH;
    public final /* synthetic */ int CJ;
    public final /* synthetic */ int CK;
    public final /* synthetic */ int CL;
    public final /* synthetic */ byte CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gk(bq3 bq3Var, String str, n4.bs bsVar, j6.w wVar, int i, int i24, int i39, int i100) {
        this.CN = bq3Var;
        this.CG = str;
        this.CP = bsVar;
        this.CH = wVar;
        this.CJ = i;
        this.CK = i24;
        this.CL = i39;
        this.CM = i100;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CL;
        Object obj3 = this.CP;
        Object obj4 = this.CN;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                h0.D(this.CG, (String) obj4, this.CH, this.CJ, this.CK, (p69.g) obj3, (h9.m) obj, iC2, this.CM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                j84.jh.CG((bq3) obj4, this.CG, (n4.bs) obj3, this.CH, this.CJ, this.CK, (h9.m) obj, iC3, this.CM);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gk(String str, String str2, j6.w wVar, int i, int i24, p69.g gVar, int i39, int i100) {
        this.CG = str;
        this.CN = str2;
        this.CH = wVar;
        this.CJ = i;
        this.CK = i24;
        this.CP = gVar;
        this.CL = i39;
        this.CM = i100;
    }
}
