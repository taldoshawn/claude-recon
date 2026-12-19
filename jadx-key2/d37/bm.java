package d37;

import d54.b60;
import d98.dt9;
import h0.ms;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bm implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ byte CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bm(p69.b bVar, d5.dl dlVar, int i, p69.j jVar, i9.d dVar, int i24) {
        this.CF = (byte) 6;
        this.CK = bVar;
        this.CJ = dlVar;
        this.CH = i;
        this.CL = jVar;
        this.CM = dVar;
        this.CG = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CG;
        Object obj3 = this.CM;
        Object obj4 = this.CL;
        Object obj5 = this.CK;
        Object obj6 = this.CJ;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                gm.D((g74.b1) obj6, (p69.b) obj5, (dt9) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1), this.CH);
                break;
            case 1:
                ((Integer) obj2).getClass();
                h47.d.L((String) obj6, (d44.g2) obj5, (d44.hc) obj4, (g56.b9) obj3, (h9.m) obj, h9.j.C2(i | 1), this.CH);
                break;
            case 2:
                h9.m mVar = (h9.m) obj;
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                byte b44 = this.CH;
                ((b60) obj6).B(iC2, b44, mVar, (j6.w) obj4, (p69.b) obj5, (p69.g) obj3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                e48.m.B((e48.c1) obj6, (com.anthropic.claude.connector.auth.c) obj4, (com.anthropic.claude.mcpapps.b) obj3, (p69.b) obj5, (h9.m) obj, h9.j.C2(i | 1), this.CH);
                break;
            case 4:
                ((Integer) obj2).getClass();
                h0.fl.C((h0.bq) obj6, (h0.hm) obj5, (ms) obj4, (p69.j) obj3, (h9.m) obj, h9.j.C2(i | 1), this.CH);
                break;
            case 5:
                ((Integer) obj2).getClass();
                h75.bm.P((h75.kb) obj6, (p69.b) obj5, (g53.m) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1), this.CH);
                break;
            case 6:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                k26.h.B((p69.b) obj5, (d5.dl) obj6, this.CH, (p69.j) obj4, (i9.d) obj3, (h9.m) obj, iC3);
                break;
            default:
                ((Integer) obj2).getClass();
                k26.b4.F((l08.j) obj6, (j6.w) obj5, (l43.b0) obj4, (i9.d) obj3, (h9.m) obj, h9.j.C2(i | 1), this.CH);
                break;
        }
        return b2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bm(Object obj, int i, Object obj2, p69.b bVar, Object obj3, int i24, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CL = obj2;
        this.CM = obj3;
        this.CK = bVar;
        this.CG = i;
        this.CH = i24;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bm(Object obj, Object obj2, Object obj3, Object obj4, int i, int i24, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
        this.CM = obj4;
        this.CG = i;
        this.CH = i24;
    }
}
