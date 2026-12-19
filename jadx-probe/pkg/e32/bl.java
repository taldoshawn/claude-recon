package e32;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bl implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ int CK;
    public final /* synthetic */ byte CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bl(j77.bm bmVar, p69.b bVar, j77.q qVar, j6.w wVar, boolean z, i9.d dVar, int i, int i24) {
        this.CM = bmVar;
        this.CG = bVar;
        this.CN = qVar;
        this.CH = wVar;
        this.CJ = z;
        this.CP = dVar;
        this.CK = i;
        this.CL = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        Object obj3 = this.CG;
        Object obj4 = this.CP;
        Object obj5 = this.CN;
        Object obj6 = this.CH;
        Object obj7 = this.CM;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                bm.C((p69.b) obj3, (l8) obj7, (j6.w) obj6, this.CJ, (j6.w) obj5, (e33.b) obj4, (h9.m) obj, iC2, this.CL);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                j77.f0.C((j77.bm) obj7, (p69.b) obj3, (j77.q) obj5, (j6.w) obj6, this.CJ, (i9.d) obj4, (h9.m) obj, iC3, this.CL);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                k28.b.F(this.CJ, (String) obj3, (j6.w) obj6, (d2.cc) obj7, (d2.cd) obj5, (i9.d) obj4, (h9.m) obj, iC4, this.CL);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC5 = h9.j.C2(i | 1);
                k28.b.G(this.CJ, (k61.cp) obj7, (List) obj6, (k61.cc) obj5, (String) obj4, (p69.b) obj3, (h9.m) obj, iC5, this.CL);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bl(p69.b bVar, l8 l8Var, j6.w wVar, boolean z, j6.w wVar2, e33.b bVar2, int i, int i24) {
        this.CG = bVar;
        this.CM = l8Var;
        this.CH = wVar;
        this.CJ = z;
        this.CN = wVar2;
        this.CP = bVar2;
        this.CK = i;
        this.CL = i24;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bl(boolean z, String str, j6.w wVar, d2.cc ccVar, d2.cd cdVar, i9.d dVar, int i, int i24) {
        this.CJ = z;
        this.CG = str;
        this.CH = wVar;
        this.CM = ccVar;
        this.CN = cdVar;
        this.CP = dVar;
        this.CK = i;
        this.CL = i24;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bl(boolean z, k61.cp cpVar, List list, k61.cc ccVar, String str, p69.b bVar, int i, int i24) {
        this.CJ = z;
        this.CM = cpVar;
        this.CH = list;
        this.CN = ccVar;
        this.CP = str;
        this.CG = bVar;
        this.CK = i;
        this.CL = i24;
    }
}
