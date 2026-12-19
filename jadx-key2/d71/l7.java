package d71;

import f16.b97;
import f36.z5;
import j84.bq3;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l7 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ int CH;
    public final /* synthetic */ byte CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l7(String str, int i, p69.b bVar, j6.w wVar, String str2, int i24, int i39) {
        this.CF = (byte) 4;
        this.CL = str;
        this.CG = i;
        this.CK = bVar;
        this.CM = wVar;
        this.CN = str2;
        this.CH = i24;
        this.CJ = i39;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CH;
        Object obj3 = this.CN;
        Object obj4 = this.CM;
        Object obj5 = this.CL;
        Object obj6 = this.CK;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                m9.M(this.CG, (p69.b) obj6, (p69.b) obj5, (g35.h) obj4, (g32.t) obj3, (h9.m) obj, iC2, this.CJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                d72.pf.B2((String) obj6, (j6.w) obj5, this.CG, (String) obj4, (n4.br) obj3, (h9.m) obj, iC3, this.CJ);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                e44.k.J(this.CG, (o6.r) obj6, (e44.bb) obj5, (j6.w) obj4, (i9.d) obj3, (h9.m) obj, iC4, this.CJ);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iC5 = h9.j.C2(i | 1);
                f36.jx.G((j6.w) obj6, (String) obj5, this.CG, (k42.t) obj4, (b97) obj3, (h9.m) obj, iC5, this.CJ);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iC6 = h9.j.C2(i | 1);
                z5.N((String) obj5, this.CG, (p69.b) obj6, (j6.w) obj4, (String) obj3, (h9.m) obj, iC6, this.CJ);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iC7 = h9.j.C2(i | 1);
                g99.f.C((p69.j) obj6, (j6.w) obj5, this.CG, (p69.j) obj4, (i9.d) obj3, (h9.m) obj, iC7, this.CJ);
                break;
            case 6:
                ((Integer) obj2).getClass();
                int iC8 = h9.j.C2(i | 1);
                j84.jh.BM((bq3) obj6, (j84.l2) obj5, this.CG, (d09.dz) obj4, (List) obj3, (h9.m) obj, iC8, this.CJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC9 = h9.j.C2(i | 1);
                k88.b5.B(this.CG, (u5.b) obj6, (u4.q) obj5, (k88.fd) obj4, (i9.d) obj3, (h9.m) obj, iC9, this.CJ);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l7(int i, Object obj, Object obj2, Object obj3, Object obj4, int i24, int i39, byte b) {
        this.CF = b;
        this.CG = i;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
        this.CN = obj4;
        this.CH = i24;
        this.CJ = i39;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l7(Object obj, Object obj2, int i, Object obj3, Object obj4, int i24, int i39, byte b) {
        this.CF = b;
        this.CK = obj;
        this.CL = obj2;
        this.CG = i;
        this.CM = obj3;
        this.CN = obj4;
        this.CH = i24;
        this.CJ = i39;
    }
}
