package d71;

import f16.ct8;
import f16.cv5;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mm implements p69.j {
    public final /* synthetic */ byte CF = 2;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ int CH;
    public final /* synthetic */ p51.d CJ;
    public final /* synthetic */ int CK;
    public final /* synthetic */ byte CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mm(int i, int i24, int i39, j6.w wVar, String str, p69.b bVar, boolean z) {
        this.CM = str;
        this.CG = z;
        this.CJ = bVar;
        this.CN = wVar;
        this.CH = i;
        this.CK = i24;
        this.CL = i39;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        p51.d dVar = this.CJ;
        Object obj3 = this.CN;
        Object obj4 = this.CM;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                g1.M((g98.d) obj4, this.CH, this.CG, (p69.b) dVar, (j6.w) obj3, (h9.m) obj, iC2, this.CL);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                ct8.V((cv5) obj4, this.CG, this.CH, (k51.b9) obj3, (p69.b) dVar, (h9.m) obj, iC3, this.CL);
                break;
            case 2:
                h9.m mVar = (h9.m) obj;
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                int i24 = this.CH;
                byte b44 = this.CL;
                f36.rh.BV(i24, iC4, b44, mVar, (j6.w) obj3, (String) obj4, (p69.b) dVar, this.CG);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC5 = h9.j.C2(i | 1);
                j78.k.L((f0.b8) obj4, (j6.w) obj3, this.CH, this.CG, (i9.d) dVar, (h9.m) obj, iC5, this.CL);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mm(f0.b8 b8Var, j6.w wVar, int i, boolean z, i9.d dVar, int i24, int i39) {
        this.CM = b8Var;
        this.CN = wVar;
        this.CH = i;
        this.CG = z;
        this.CJ = dVar;
        this.CK = i24;
        this.CL = i39;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mm(cv5 cv5Var, boolean z, int i, k51.b9 b9Var, p69.b bVar, int i24, int i39) {
        this.CM = cv5Var;
        this.CG = z;
        this.CH = i;
        this.CN = b9Var;
        this.CJ = bVar;
        this.CK = i24;
        this.CL = i39;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mm(g98.d dVar, int i, boolean z, p69.b bVar, j6.w wVar, int i24, int i39) {
        this.CM = dVar;
        this.CH = i;
        this.CG = z;
        this.CJ = bVar;
        this.CN = wVar;
        this.CK = i24;
        this.CL = i39;
    }
}
