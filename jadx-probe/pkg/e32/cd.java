package e32;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cd implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ int CM;
    public final /* synthetic */ byte CN;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cd(h75.m3 m3Var, boolean z, boolean z8, p69.b bVar, j6.w wVar, int i, int i24) {
        this.CF = (byte) 2;
        this.CG = m3Var;
        this.CJ = z;
        this.CL = z8;
        this.CH = bVar;
        this.CK = wVar;
        this.CM = i;
        this.CN = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CM;
        Object obj3 = this.CK;
        Object obj4 = this.CH;
        Object obj5 = this.CG;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                g4.N((p69.j) obj5, (String) obj4, this.CJ, (List) obj3, this.CL, (h9.m) obj, iC2, this.CN);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                g4.N((p69.j) obj5, (String) obj4, this.CJ, (List) obj3, this.CL, (h9.m) obj, iC3, this.CN);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                h75.fc.K((h75.m3) obj5, this.CJ, this.CL, (p69.b) obj4, (j6.w) obj3, (h9.m) obj, iC4, this.CN);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cd(p69.j jVar, String str, boolean z, List list, boolean z8, int i, int i24, byte b) {
        this.CF = b;
        this.CG = jVar;
        this.CH = str;
        this.CJ = z;
        this.CK = list;
        this.CL = z8;
        this.CM = i;
        this.CN = i24;
    }
}
