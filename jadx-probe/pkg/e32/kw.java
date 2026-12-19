package e32;

import f36.b02;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kw implements p69.j {
    public final /* synthetic */ byte CF = 2;
    public final /* synthetic */ float CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ int CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    public /* synthetic */ kw(e52.f8 f8Var, boolean z, p69.g gVar, e4.cz czVar, float f, int i) {
        this.CL = f8Var;
        this.CH = z;
        this.CJ = gVar;
        this.CM = czVar;
        this.CG = f;
        this.CK = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        Object obj3 = this.CJ;
        Object obj4 = this.CM;
        Object obj5 = this.CL;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                int iC2 = h9.j.C2(i | 1);
                d72.nh.R((k53.f) obj5, (kv) obj4, this.CH, this.CG, (p69.g) obj3, (h9.m) obj, iC2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                d72.nt.B2((p69.b) obj5, this.CG, (j6.w) obj4, this.CH, (p69.g) obj3, (h9.m) obj, iC3);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                d72.nh.T((e52.f8) obj5, this.CH, (p69.g) obj3, (e4.cz) obj4, this.CG, (h9.m) obj, iC4);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iC5 = h9.j.C2(i | 1);
                f31.j0.B2((j6.w) obj3, this.CH, (String) obj5, this.CG, (p69.b) obj4, (h9.m) obj, iC5);
                break;
            case 4:
                ((Integer) obj2).intValue();
                int iC6 = h9.j.C2(i | 1);
                f31.j0.BM(this.CH, this.CG, (k51.bz) obj5, (p69.b) obj4, (p69.b) obj3, (h9.m) obj, iC6);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC7 = h9.j.C2(i | 1);
                b02.C6((List) obj5, (p69.b) obj4, (j6.w) obj3, this.CG, this.CH, (h9.m) obj, iC7);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ kw(String str, p69.b bVar, float f, j6.w wVar, boolean z, int i) {
        this.CL = str;
        this.CM = bVar;
        this.CG = f;
        this.CJ = wVar;
        this.CH = z;
        this.CK = i;
    }

    public /* synthetic */ kw(List list, p69.b bVar, j6.w wVar, float f, boolean z, int i) {
        this.CL = list;
        this.CM = bVar;
        this.CJ = wVar;
        this.CG = f;
        this.CH = z;
        this.CK = i;
    }

    public /* synthetic */ kw(k53.f fVar, kv kvVar, boolean z, float f, p69.g gVar, int i) {
        this.CL = fVar;
        this.CM = kvVar;
        this.CH = z;
        this.CG = f;
        this.CJ = gVar;
        this.CK = i;
    }

    public /* synthetic */ kw(p69.b bVar, float f, j6.w wVar, boolean z, p69.g gVar, int i) {
        this.CL = bVar;
        this.CG = f;
        this.CM = wVar;
        this.CH = z;
        this.CJ = gVar;
        this.CK = i;
    }

    public /* synthetic */ kw(boolean z, float f, k51.bz bzVar, p69.b bVar, p69.b bVar2, int i) {
        this.CH = z;
        this.CG = f;
        this.CL = bzVar;
        this.CM = bVar;
        this.CJ = bVar2;
        this.CK = i;
    }
}
