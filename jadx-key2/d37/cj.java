package d37;

import d72.rf;
import d98.cg0;
import f36.ld;
import f88.np;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cj implements p69.j {
    public final /* synthetic */ byte CF = 2;
    public final /* synthetic */ int CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ int CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    public /* synthetic */ cj(int i, String str, String str2, k11.c cVar, h9.c6 c6Var, j6.w wVar, g62.c cVar2, int i24) {
        this.CG = i;
        this.CK = str;
        this.CL = str2;
        this.CM = cVar;
        this.CH = c6Var;
        this.CN = wVar;
        this.CP = cVar2;
        this.CJ = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        long jBQ;
        i9.d dVarG;
        byte b = this.CF;
        int i = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CP;
        Object obj4 = this.CN;
        Object obj5 = this.CK;
        Object obj6 = this.CM;
        Object obj7 = this.CH;
        Object obj8 = this.CL;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iC2 = h9.j.C2(i | 1);
                ((ck) obj8).D((ArrayList) obj6, this.CG, (String) obj5, (p69.b) obj7, (p69.b) obj4, (p69.b) obj3, (h9.m) obj, iC2);
                break;
            case 1:
                j93.b3 b3Var = j93.b4.B;
                d89.h0 h0Var = (d89.h0) obj8;
                g98.d dVar = (g98.d) obj6;
                d89.gz gzVar = (d89.gz) obj4;
                p69.b bVar = (p69.b) obj7;
                String str = (String) obj5;
                p69.j jVar = (p69.j) obj3;
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    j6.l lVar = j6.c.JZ;
                    e4.m mVar2 = new e4.m(10.0f, true, new f62.bs((byte) 9));
                    p69.g gVar = (p69.g) g51.r.C(mVar, false, new d50.v((byte) 19));
                    j6.w wVarN = j6.s.CF;
                    j6.w wVarC = n1.x.C(wVarN, true, gVar);
                    if (h0Var != null) {
                        wVarN = k56.cr.N(wVarN, false, h0Var.B, null, null, h0Var.C, 13);
                    }
                    g51.h.B(mVar, e4.q.B9(wVarC.TS(wVarN), 14.0f, 8.0f, 12.0f, 8.0f), e4.dc.B(mVar2, lVar, mVar, 54));
                    if (d2.fn.X(this.CG) != 0) {
                        h9.bf bfVar = (h9.bf) mVar;
                        bfVar.CD(761896390);
                        jBQ = j93.b4.B(mVar).B.CG();
                        bfVar.Z(false);
                    } else {
                        h9.bf bfVar2 = (h9.bf) mVar;
                        bfVar2.CD(761892968);
                        jBQ = j93.b4.B(mVar).B.BQ();
                        bfVar2.Z(false);
                    }
                    g98.j.D(dVar, null, null, null, jBQ, mVar, 48, 12);
                    n4.bs bsVar = j93.b4.D(mVar).W.B.N;
                    d89.gz gzVar2 = null;
                    if (gzVar != null && !gzVar.C) {
                        gzVar2 = gzVar;
                    }
                    if (gzVar2 == null) {
                        h9.bf bfVar3 = (h9.bf) mVar;
                        bfVar3.CD(2144141517);
                        bfVar3.Z(false);
                        dVarG = null;
                    } else {
                        h9.bf bfVar4 = (h9.bf) mVar;
                        bfVar4.CD(2144141518);
                        dVarG = i9.k.G(957209913, new b63.g(gzVar2, (byte) 23), mVar);
                        bfVar4.Z(false);
                    }
                    rf.B6(bsVar, dVarG, 10.0f, i9.k.G(94456779, new jf((Object) h0Var, (Object) str, (Object) gzVar, (Object) jVar, (byte) 23), mVar), mVar, 27654);
                    rf.G(bVar, null, this.CJ, 0L, mVar, 0, 10);
                    ((h9.bf) mVar).Z(true);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iC3 = h9.j.C2(i | 1);
                d74.bm.G(this.CG, (cg0) obj8, (String) obj5, (g86.b8) obj6, (g86.bt) obj3, (p69.b) obj7, (p69.b) obj4, (h9.m) obj, iC3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iC4 = h9.j.C2(i | 1);
                e90.bt.X((np) obj8, (List) obj6, (String) obj5, (e90.bz) obj7, this.CG, (List) obj4, (k61.cp) obj3, (h9.m) obj, iC4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iC5 = h9.j.C2(i | 1);
                ld.B(this.CG, (String) obj5, (p69.b) obj7, (p69.b) obj4, (p69.b) obj3, (j6.w) obj8, (String) obj6, (h9.m) obj, iC5);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iC6 = h9.j.C2(i | 1);
                f44.gr.D((String) obj5, this.CG, (f44.fn) obj8, (p69.b) obj7, (p69.b) obj4, (k61.cp) obj6, (j6.w) obj3, (h9.m) obj, iC6);
                break;
            case 6:
                ((Integer) obj2).getClass();
                int iC7 = h9.j.C2(i | 1);
                i93.cc.M((String) obj5, (String) obj8, (i93.bl) obj6, (String) obj7, this.CG, (j6.w) obj4, (i93.b8) obj3, (h9.m) obj, iC7);
                break;
            case 7:
                ((Integer) obj2).getClass();
                int iC8 = h9.j.C2(i | 1);
                j36.c.F((String) obj5, this.CG, (p69.g) obj8, (String) obj6, (List) obj7, (String) obj4, (j6.w) obj3, (h9.m) obj, iC8);
                break;
            case 8:
                ((Integer) obj2).getClass();
                int iC9 = h9.j.C2(i | 1);
                j49.db.C((j50.p) obj8, (j49.hx) obj6, (p69.b) obj7, (p69.b) obj4, (p69.b) obj3, this.CG, (p69.b) obj5, (h9.m) obj, iC9);
                break;
            case 9:
                ((Integer) obj2).getClass();
                int iC10 = h9.j.C2(i | 1);
                j58.f.G((String) obj5, (String) obj8, (p69.b) obj7, (g82.p) obj6, this.CG, (j6.w) obj4, (j6.w) obj3, (h9.m) obj, iC10);
                break;
            case 10:
                ((Integer) obj2).getClass();
                int iC11 = h9.j.C2(i | 1);
                k11.b1.B(this.CG, (String) obj5, (String) obj8, (k11.c) obj6, (h9.c6) obj7, (j6.w) obj4, (g62.c) obj3, (h9.m) obj, iC11);
                break;
            case 11:
                ((Integer) obj2).getClass();
                int iC12 = h9.j.C2(i | 1);
                j77.f5.B5((List) obj8, this.CG, (p69.j) obj6, (p69.g) obj5, (p69.g) obj7, (p69.j) obj4, (j6.w) obj3, (h9.m) obj, iC12);
                break;
            default:
                ((Integer) obj2).getClass();
                int iC13 = h9.j.C2(i | 1);
                k87.q.B((e6.b8) obj8, this.CG, (p69.b) obj7, (e4.m) obj6, (e4.d3) obj5, (j6.w) obj4, (p69.k) obj3, (h9.m) obj, iC13);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ cj(e6.b8 b8Var, int i, p69.b bVar, e4.m mVar, e4.d3 d3Var, j6.w wVar, p69.k kVar, int i24) {
        this.CL = b8Var;
        this.CG = i;
        this.CH = bVar;
        this.CM = mVar;
        this.CK = d3Var;
        this.CN = wVar;
        this.CP = kVar;
        this.CJ = i24;
    }

    public /* synthetic */ cj(j50.p pVar, j49.hx hxVar, p69.b bVar, p69.b bVar2, p69.b bVar3, int i, p69.b bVar4, int i24) {
        this.CL = pVar;
        this.CM = hxVar;
        this.CH = bVar;
        this.CN = bVar2;
        this.CP = bVar3;
        this.CG = i;
        this.CK = bVar4;
        this.CJ = i24;
    }

    public /* synthetic */ cj(String str, String str2, p69.b bVar, g82.p pVar, int i, j6.w wVar, j6.w wVar2, int i24) {
        this.CK = str;
        this.CL = str2;
        this.CH = bVar;
        this.CM = pVar;
        this.CG = i;
        this.CN = wVar;
        this.CP = wVar2;
        this.CJ = i24;
    }

    public /* synthetic */ cj(List list, int i, p69.j jVar, p69.g gVar, p69.g gVar2, p69.j jVar2, j6.w wVar, int i24) {
        this.CL = list;
        this.CG = i;
        this.CM = jVar;
        this.CK = gVar;
        this.CH = gVar2;
        this.CN = jVar2;
        this.CP = wVar;
        this.CJ = i24;
    }

    public /* synthetic */ cj(int i, cg0 cg0Var, String str, g86.b8 b8Var, g86.bt btVar, p69.b bVar, p69.b bVar2, int i24) {
        this.CG = i;
        this.CL = cg0Var;
        this.CK = str;
        this.CM = b8Var;
        this.CP = btVar;
        this.CH = bVar;
        this.CN = bVar2;
        this.CJ = i24;
    }

    public /* synthetic */ cj(int i, String str, p69.b bVar, p69.b bVar2, p69.b bVar3, j6.w wVar, String str2, int i24) {
        this.CG = i;
        this.CK = str;
        this.CH = bVar;
        this.CN = bVar2;
        this.CP = bVar3;
        this.CL = wVar;
        this.CM = str2;
        this.CJ = i24;
    }

    public /* synthetic */ cj(ck ckVar, ArrayList arrayList, int i, String str, p69.b bVar, p69.b bVar2, p69.b bVar3, int i24) {
        this.CL = ckVar;
        this.CM = arrayList;
        this.CG = i;
        this.CK = str;
        this.CH = bVar;
        this.CN = bVar2;
        this.CP = bVar3;
        this.CJ = i24;
    }

    public /* synthetic */ cj(d89.h0 h0Var, g98.d dVar, int i, d89.gz gzVar, p69.b bVar, int i24, String str, p69.j jVar) {
        this.CL = h0Var;
        this.CM = dVar;
        this.CG = i;
        this.CN = gzVar;
        this.CH = bVar;
        this.CJ = i24;
        this.CK = str;
        this.CP = jVar;
    }

    public /* synthetic */ cj(np npVar, List list, String str, e90.bz bzVar, int i, List list2, k61.cp cpVar, int i24) {
        this.CL = npVar;
        this.CM = list;
        this.CK = str;
        this.CH = bzVar;
        this.CG = i;
        this.CN = list2;
        this.CP = cpVar;
        this.CJ = i24;
    }

    public /* synthetic */ cj(String str, int i, f44.fn fnVar, p69.b bVar, p69.b bVar2, k61.cp cpVar, j6.w wVar, int i24) {
        this.CK = str;
        this.CG = i;
        this.CL = fnVar;
        this.CH = bVar;
        this.CN = bVar2;
        this.CM = cpVar;
        this.CP = wVar;
        this.CJ = i24;
    }

    public /* synthetic */ cj(String str, int i, p69.g gVar, String str2, List list, String str3, j6.w wVar, int i24) {
        this.CK = str;
        this.CG = i;
        this.CL = gVar;
        this.CM = str2;
        this.CH = list;
        this.CN = str3;
        this.CP = wVar;
        this.CJ = i24;
    }

    public /* synthetic */ cj(String str, String str2, i93.bl blVar, String str3, int i, j6.w wVar, i93.b8 b8Var, int i24) {
        this.CK = str;
        this.CL = str2;
        this.CM = blVar;
        this.CH = str3;
        this.CG = i;
        this.CN = wVar;
        this.CP = b8Var;
        this.CJ = i24;
    }
}
