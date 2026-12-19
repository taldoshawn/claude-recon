package d37;

import d54.b60;
import d89.ln;
import d98.b48;
import d98.b84;
import d98.b96;
import d98.mm;
import d98.sp;
import d98.w3;
import f16.zt;
import f33.c63;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kq implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    public /* synthetic */ kq(d44.bm bmVar, String str, b60 b60Var, d44.fp fpVar, p69.g gVar, p51.h hVar, int i) {
        this.CF = (byte) 4;
        this.CH = bmVar;
        this.CJ = str;
        this.CL = b60Var;
        this.CM = fpVar;
        this.CK = gVar;
        this.CN = hVar;
        this.CG = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        Object obj3 = this.CM;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CG;
        Object obj4 = this.CN;
        Object obj5 = this.CK;
        Object obj6 = this.CL;
        Object obj7 = this.CJ;
        Object obj8 = this.CH;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                com.anthropic.claude.app.b6.B((l04.b6) obj8, (p69.b) obj7, (p69.g) obj5, (p69.g) obj6, (i33.bl) obj3, (g29.d) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                gm.B4((bk) obj8, (i69.g) obj7, (e59.h) obj5, (ln) obj6, (g39.b7) obj3, (g74.n) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                d54.b7.J((l04.b6) obj8, (p93.p) obj7, (c63) obj5, (List) obj6, (e81.f7) obj3, (zt) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                d54.b7.B0((l04.b6) obj8, (k58.f) obj6, (p51.h) obj3, (p69.b) obj7, (p69.g) obj5, (g12.j) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                d54.jw.X((d44.bm) obj8, (String) obj7, (b60) obj6, (d44.fp) obj3, (p69.g) obj5, (p51.h) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                w3.C((b48) obj8, (sp) obj7, (f04.dr) obj5, (j6.w) obj6, (mm) obj3, (b96) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                ((b84) obj8).B((b48) obj7, (sp) obj5, (f04.dr) obj6, (j6.w) obj3, (mm) obj4, (h9.m) obj, h9.j.C2(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                g53.t.B((g53.r) obj8, (g16.b2) obj7, (g53.m) obj6, (p69.g) obj5, this.CM, (i9.d) obj4, (h9.m) obj, iC2);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ kq(g53.r rVar, g16.b2 b2Var, g53.m mVar, p69.g gVar, Object obj, i9.d dVar, int i) {
        this.CF = (byte) 7;
        this.CH = rVar;
        this.CJ = b2Var;
        this.CL = mVar;
        this.CK = gVar;
        this.CM = obj;
        this.CN = dVar;
        this.CG = i;
    }

    public /* synthetic */ kq(l04.b6 b6Var, k58.f fVar, p51.h hVar, p69.b bVar, p69.g gVar, g12.j jVar, int i) {
        this.CF = (byte) 3;
        this.CH = b6Var;
        this.CL = fVar;
        this.CM = hVar;
        this.CJ = bVar;
        this.CK = gVar;
        this.CN = jVar;
        this.CG = i;
    }

    public /* synthetic */ kq(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CL = obj4;
        this.CM = obj5;
        this.CN = obj6;
        this.CG = i;
    }
}
