package d71;

import f33.d47;
import f36.b48;
import f36.sr;
import f36.vw;
import f36.x5;
import f36.zg;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class df implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ float CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ df(float f, boolean z, l02.dw dwVar, j6.w wVar) {
        this.CF = (byte) 5;
        this.CH = f;
        this.CG = z;
        this.CJ = dwVar;
        this.CK = wVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        e4.f2 clVar;
        long jL;
        j6.w wVarV;
        byte b = this.CF;
        j6.w wVar = j6.s.CF;
        float f = this.CH;
        boolean z = this.CG;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CK;
        Object obj4 = this.CJ;
        byte b44 = 23;
        switch (b) {
            case 0:
                l07.g gVar = (l07.g) obj4;
                i9.d dVar = (i9.d) obj3;
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    g51.h.B(mVar, wVar, e4.dc.B(e4.q.B, j6.c.JX, mVar, 0));
                    e4.cj cjVar = new e4.cj(1.0f, true);
                    h9.bf bfVar = (h9.bf) mVar;
                    if (gVar == null) {
                        bfVar.CD(-1102811138);
                        bfVar.Z(false);
                        clVar = e4.q.H(0, 0, 0, 14);
                    } else {
                        bfVar.CD(-1102809654);
                        WeakHashMap weakHashMap = e4.f4.B4;
                        clVar = new e4.cl(e4.cx.F(mVar).P, 6);
                        bfVar.Z(false);
                    }
                    j6.w wVarT = e4.q.T(cjVar, clVar);
                    j6.m mVar2 = j6.c.CF;
                    g51.h.B(mVar, wVarT, e4.z.D(mVar2, false));
                    dVar.invoke(mVar, 0);
                    h9.bf bfVar2 = (h9.bf) mVar;
                    bfVar2.Z(true);
                    if (gVar != null) {
                        bfVar2.CD(172723416);
                        j6.w wVarB2 = e4.dn.B2(wVar, 24.0f);
                        if (z) {
                            bfVar2.CD(-1102804518);
                            jL = f93.h.BH(mVar);
                        } else {
                            bfVar2.CD(-1102803523);
                            h14.g1 g1Var = h14.g1.B;
                            jL = h14.g1.L(mVar);
                        }
                        bfVar2.Z(false);
                        g51.h.B(mVar, d5.t.K(wVarB2, jL, k3.k.C), e4.z.D(j6.c.CK, false));
                        j93.b3 b3Var = j93.b4.B;
                        f07.x.J(0.0f, 0, 6, j93.b4.B(mVar).DH, mVar, null);
                        bfVar2.Z(true);
                        j6.w wVarB3 = e4.dn.B2(wVar, (f - 12.0f) + 0.0f);
                        WeakHashMap weakHashMap2 = e4.f4.B4;
                        g51.h.B(mVar, e4.q.T(wVarB3, new e4.cl(e4.cx.F(mVar).P, 9)), e4.z.D(mVar2, false));
                        gVar.G.invoke(mVar, 0);
                        bfVar2.Z(true);
                        bfVar2.Z(false);
                    } else {
                        bfVar2.CD(173087635);
                        bfVar2.Z(false);
                    }
                    bfVar2.Z(true);
                }
                break;
            case 1:
                e63.bl blVar = (e63.bl) obj4;
                n4.bs bsVar = (n4.bs) obj3;
                h9.m mVar3 = (h9.m) obj;
                if (!g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar3).C4();
                } else {
                    float f22 = this.CH;
                    if (!z) {
                        h9.bf bfVar3 = (h9.bf) mVar3;
                        bfVar3.CD(-543358523);
                        d72.pf.G(f22, bfVar3, 0);
                        bfVar3.Z(false);
                    } else {
                        h9.bf bfVar4 = (h9.bf) mVar3;
                        bfVar4.CD(-543507230);
                        f07.b5.C(blVar.B, null, blVar.C, f22, null, bsVar, bfVar4, 0, 18);
                        bfVar4.Z(false);
                    }
                }
                break;
            case 2:
                j6.w wVar2 = (j6.w) obj4;
                String str = (String) obj3;
                h9.m mVar4 = (h9.m) obj;
                if (!g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar4).C4();
                } else {
                    j6.w wVarC = n1.x.C(wVar2, false, (p69.g) g51.r.C(mVar4, false, new x5((byte) 16)));
                    zg zgVarN = sr.N(mVar4);
                    if (zgVarN == null || !z) {
                        zgVarN = null;
                    }
                    if (zgVarN == null) {
                        h9.bf bfVar5 = (h9.bf) mVar4;
                        bfVar5.CD(-495655272);
                        bfVar5.Z(false);
                        wVarV = null;
                    } else {
                        h9.bf bfVar6 = (h9.bf) mVar4;
                        bfVar6.CD(-495655271);
                        wVarV = m1.x.V(wVar, (p69.g) g51.r.C(mVar4, bfVar6.L(zgVarN), new b48(zgVarN, (byte) 3)));
                        bfVar6.Z(false);
                    }
                    if (wVarV != null) {
                        wVar = wVarV;
                    }
                    j6.w wVarK = e4.dn.K(vw.CG(wVarC.TS(wVar), sr.K(d47.CH, mVar4, 54, 0), null, mVar4, 0, 2), f);
                    h9.bf bfVar7 = (h9.bf) mVar4;
                    if (((p69.b) bfVar7.Q(sr.B)).invoke() == null) {
                        bfVar7.CD(-495260858);
                        h02.v.B(wVarK, str, mVar4, 0);
                        bfVar7.Z(false);
                    } else {
                        bfVar7.CD(-495390810);
                        h02.f.B(2, 6, mVar4, wVarK, str);
                        bfVar7.Z(false);
                    }
                }
                break;
            case 3:
                j6.w wVar3 = (j6.w) obj4;
                i9.d dVar2 = (i9.d) obj3;
                h9.m mVar5 = (h9.m) obj;
                if (!g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar5).C4();
                } else {
                    g51.h.B(mVar5, e4.q.B9(g99.h.M(wVar3, null, 0L, 0L, mVar5, 0, 7), f, f, f, z ? f : 16.0f), e4.b5.B(new e4.m(16.0f, false, new b05.d2(j6.c.K0, b44)), j6.c.K1, mVar5, 6));
                    dVar2.invoke(e4.b7.B, mVar5, 6);
                    ((h9.bf) mVar5).Z(true);
                }
                break;
            case 4:
                k86.bc_ bc_Var = (k86.bc_) obj4;
                j6.w wVar4 = (j6.w) obj3;
                h9.m mVar6 = (h9.m) obj;
                if (!g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar6).C4();
                } else {
                    j77.ck.B9(bc_Var, this.CH, this.CG, wVar4, mVar6, 0);
                }
                break;
            default:
                l02.dw dwVar = (l02.dw) obj4;
                j6.w wVar5 = (j6.w) obj3;
                h9.m mVar7 = (h9.m) obj;
                if (!g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar7).C4();
                } else {
                    e4.z.B(n1.x.C(l8.bd.C(l8.v.B(l02.d6.L(e4.dn.D(wVar, 1.0f), f, z, mVar7), k56.b.G, false), dwVar, new d81.bg(dwVar, (byte) 23)).TS(wVar5), false, (p69.g) g51.r.C(mVar7, false, new l02.df((byte) 18))), mVar7, 0);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ df(j6.w wVar, float f, String str, boolean z) {
        this.CF = (byte) 2;
        this.CJ = wVar;
        this.CH = f;
        this.CK = str;
        this.CG = z;
    }

    public /* synthetic */ df(l07.g gVar, boolean z, float f, i9.d dVar) {
        this.CF = (byte) 0;
        this.CJ = gVar;
        this.CG = z;
        this.CH = f;
        this.CK = dVar;
    }

    public /* synthetic */ df(boolean z, e63.bl blVar, float f, n4.bs bsVar) {
        this.CF = (byte) 1;
        this.CG = z;
        this.CJ = blVar;
        this.CH = f;
        this.CK = bsVar;
    }

    public /* synthetic */ df(Object obj, float f, boolean z, Object obj2, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CH = f;
        this.CG = z;
        this.CK = obj2;
    }
}
