package e32;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b6 implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ int CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;

    public /* synthetic */ b6(l4 l4Var, k1.b2 b2Var, boolean z, j6.w wVar, m3.cf cfVar, h9.c6 c6Var, boolean z8, i9.d dVar, int i) {
        this.CK = l4Var;
        this.CL = b2Var;
        this.CG = z;
        this.CM = wVar;
        this.CN = cfVar;
        this.CP = c6Var;
        this.CH = z8;
        this.JX = dVar;
        this.CJ = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        Object obj3 = this.JX;
        Object obj4 = this.CP;
        Object obj5 = this.CN;
        Object obj6 = this.CM;
        Object obj7 = this.CL;
        Object obj8 = this.CK;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                bd.B(this.CG, this.CH, (bf) obj8, (Set) obj7, (p69.b) obj6, (p69.b) obj5, (k61.cp) obj4, (List) obj3, (h9.m) obj, iC2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                lp.C((l4) obj8, (k1.b2) obj7, this.CG, (j6.w) obj6, (m3.cf) obj5, (h9.c6) obj4, this.CH, (i9.d) obj3, (h9.m) obj, iC3);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ b6(boolean z, boolean z8, bf bfVar, Set set, p69.b bVar, p69.b bVar2, k61.cp cpVar, List list, int i) {
        this.CG = z;
        this.CH = z8;
        this.CK = bfVar;
        this.CL = set;
        this.CM = bVar;
        this.CN = bVar2;
        this.CP = cpVar;
        this.JX = list;
        this.CJ = i;
    }
}
