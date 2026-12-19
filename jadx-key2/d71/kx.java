package d71;

import d98.bg6;
import java.util.Set;
import k56.h5;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kx implements p69.k {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;
    public final /* synthetic */ Object K2;
    public final /* synthetic */ Object K3;
    public final /* synthetic */ Object K4;
    public final /* synthetic */ Object K5;
    public final /* synthetic */ Object K6;

    public /* synthetic */ kx(jj jjVar, d68.fc fcVar, k84.dj djVar, d57.b3 b3Var, k84.h6 h6Var, k84.hn hnVar, d3 d3Var, g56.k kVar, Set set, k84.g0 g0Var, d70.b5 b5Var, boolean z, d70.c cVar, d70.c1 c1Var, boolean z8, h9.c6 c6Var, h9.c6 c6Var2) {
        this.CJ = jjVar;
        this.CK = fcVar;
        this.CL = djVar;
        this.CM = b3Var;
        this.CN = h6Var;
        this.CP = hnVar;
        this.JX = d3Var;
        this.JZ = kVar;
        this.K0 = set;
        this.K1 = g0Var;
        this.K2 = b5Var;
        this.CG = z;
        this.K3 = cVar;
        this.K4 = c1Var;
        this.CH = z8;
        this.K5 = c6Var;
        this.K6 = c6Var2;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        hd hdVar;
        e00.c1 c1Var;
        p69.l fbVar;
        byte b = this.CF;
        h9.bs bsVar = h9.l.B;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.K6;
        Object obj5 = this.K5;
        Object obj6 = this.K4;
        Object obj7 = this.K3;
        Object obj8 = this.K2;
        Object obj9 = this.K1;
        Object obj10 = this.K0;
        Object obj11 = this.JZ;
        Object obj12 = this.JX;
        Object obj13 = this.CP;
        Object obj14 = this.CN;
        Object obj15 = this.CM;
        Object obj16 = this.CL;
        Object obj17 = this.CK;
        Object obj18 = this.CJ;
        switch (b) {
            case 0:
                jj jjVar = (jj) obj18;
                d68.fc fcVar = (d68.fc) obj17;
                k84.dj djVar = (k84.dj) obj16;
                d57.b3 b3Var = (d57.b3) obj15;
                k84.h6 h6Var = (k84.h6) obj14;
                k84.hn hnVar = (k84.hn) obj13;
                d3 d3Var = (d3) obj12;
                g56.k kVar = (g56.k) obj11;
                Set set = (Set) obj10;
                k84.g0 g0Var = (k84.g0) obj9;
                d70.b5 b5Var = (d70.b5) obj8;
                d70.c cVar = (d70.c) obj7;
                d70.c1 c1Var2 = (d70.c1) obj6;
                h9.c6 c6Var = (h9.c6) obj5;
                h9.c6 c6Var2 = (h9.c6) obj4;
                l0 l0Var = (l0) obj;
                ((Integer) obj3).getClass();
                d69.g1 g1Var = l0Var.B;
                h9.bf bfVar = (h9.bf) ((h9.m) obj2);
                bfVar.CD(-615456035);
                d69.f0 f0Var = l0Var.D;
                if (jjVar != null) {
                    bfVar.CD(1252240490);
                    bfVar.Z(false);
                    hdVar = jjVar.H.M;
                } else {
                    bfVar.CD(164770050);
                    boolean zL = bfVar.L(fcVar.C);
                    Object objBV = bfVar.BV();
                    if (zL || objBV == bsVar) {
                        objBV = set.contains(d68.bg.SelectionMenu) ? new hd(new fc(f0Var, (byte) 2)) : null;
                        bfVar.CQ(objBV);
                    }
                    hdVar = (hd) objBV;
                    bfVar.Z(false);
                }
                if (hdVar != null) {
                    bfVar.CD(164875698);
                    h9.j.L(bfVar, hdVar, (p69.j) g51.r.C(bfVar, bfVar.L(f0Var) | bfVar.N(hdVar), new d69.fp(f0Var, hdVar, (byte) 13)));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(165047717);
                    bfVar.Z(false);
                }
                q qVar = jjVar != null ? jjVar.H : null;
                if (qVar == null) {
                    bfVar.CD(165098402);
                    boolean zL2 = bfVar.L(l0Var.G) | bfVar.L(g1Var) | bfVar.L(set) | bfVar.L(l0Var.C) | bfVar.L(f0Var) | bfVar.L(hdVar) | bfVar.L(l0Var.F) | bfVar.L(djVar) | bfVar.L(b3Var) | bfVar.L(h6Var) | bfVar.L(hnVar) | bfVar.L(l0Var.H) | bfVar.L(g0Var) | bfVar.L(d3Var) | bfVar.L(b5Var) | bfVar.J(kVar.ordinal());
                    boolean z = this.CG;
                    boolean zM = zL2 | bfVar.M(z) | bfVar.L(cVar) | bfVar.L(c1Var2);
                    boolean z8 = this.CH;
                    boolean zM2 = zM | bfVar.M(z8);
                    Object objBV2 = bfVar.BV();
                    if (zM2 || objBV2 == bsVar) {
                        objBV2 = new q(g1Var, set, l0Var.C, f0Var, hdVar, l0Var.F, l0Var.G, djVar, b3Var, h6Var, hnVar, l0Var.H, g0Var, d3Var, b5Var, kVar, null, z, cVar, c1Var2, z8, new b61.b(c6Var, (byte) 23), new b61.b(c6Var2, (byte) 24), 65536);
                        bfVar.CQ(objBV2);
                    }
                    qVar = (q) objBV2;
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1252251279);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
                return qVar;
            case 1:
                bg6 bg6Var = (bg6) obj18;
                e00.c0 c0Var = (e00.c0) obj17;
                k26.bb bbVar = (k26.bb) obj16;
                d73.h hVar = (d73.h) obj15;
                d73.h hVar2 = (d73.h) obj14;
                d73.h hVar3 = (d73.h) obj13;
                d73.h hVar4 = (d73.h) obj12;
                p69.b bVar = (p69.b) obj11;
                j6.w wVar = (j6.w) obj10;
                j6.w wVar2 = (j6.w) obj9;
                p69.g gVar = (p69.g) obj8;
                p69.g gVar2 = (p69.g) obj7;
                p69.k kVar2 = (p69.k) obj6;
                g92.t tVar = (g92.t) obj5;
                g92.t tVar2 = (g92.t) obj4;
                p69.b bVar2 = (p69.b) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((h9.bf) mVar).N(bVar2) ? 4 : 2;
                }
                h9.bf bfVar2 = (h9.bf) mVar;
                if (bfVar2.C1((iIntValue & 19) != 18, iIntValue & 1)) {
                    e81.h3 h3VarF = bg6Var.F(c0Var.K0, c0Var.K1);
                    c70.q5 q5Var = bbVar.F != null ? c70.q5.USER_CONTAINER_FILE : c70.q5.USER_FILES_API_FILE;
                    boolean z10 = bg6Var.H;
                    String strB = hVar != null ? bg6Var.G.B(bbVar) : null;
                    h34.w wVar3 = c0Var.JZ;
                    d73.h hVar5 = c0Var.K2;
                    if (hVar5 == null) {
                        hVar5 = hVar3;
                        if (hVar2 != null) {
                            hVar5 = hVar2;
                        }
                    }
                    h36.bz bzVarCN = d74.bm.CN(bg6Var, hVar5, bfVar2, 0);
                    if (bzVarCN == null || (hVar3 != null && !((e64.q) bzVarCN).B.N())) {
                        bzVarCN = null;
                    }
                    h36.c5 c5Var = new h36.c5(bzVarCN);
                    if (hVar != null) {
                        c1Var = new e00.c1((Object) bg6Var, (Object) hVar, (Object) c0Var, (byte) 1);
                    } else {
                        c1Var = null;
                        if (hVar4 != null) {
                            c1Var = new e00.c1((Object) bg6Var, (Object) hVar4, (Object) bbVar, (byte) 2);
                        }
                    }
                    if (hVar != null) {
                        fbVar = new d68.gc((Object) bg6Var, (Object) hVar, (Object) c0Var, (byte) 9);
                    } else {
                        fbVar = null;
                        if (hVar3 != null) {
                            fbVar = new d38.fb(bg6Var, hVar3, (byte) 7);
                        }
                    }
                    boolean zN = bfVar2.N(tVar);
                    Object objBV3 = bfVar2.BV();
                    if (zN || objBV3 == bsVar) {
                        objBV3 = new d92.x(tVar, (byte) 28);
                        bfVar2.CQ(objBV3);
                    }
                    p69.b bVar3 = (p69.b) objBV3;
                    boolean zN2 = bfVar2.N(tVar2);
                    Object objBV4 = bfVar2.BV();
                    if (zN2 || objBV4 == bsVar) {
                        objBV4 = new d92.x(tVar2, (byte) 28);
                        bfVar2.CQ(objBV4);
                    }
                    h36.b.M(bbVar, h3VarF, q5Var, bVar, wVar3, wVar, z10, strB, this.CG, this.CH, wVar2, gVar, gVar2, kVar2, c5Var, c1Var, fbVar, bVar3, (p69.b) objBV4, bVar2, bfVar2, 0, (iIntValue << 27) & 1879048192, 0);
                } else {
                    bfVar2.C4();
                }
                return b2Var;
            default:
                String str = (String) obj18;
                String str2 = (String) obj17;
                final k61.cp cpVar = (k61.cp) obj16;
                String str3 = (String) obj15;
                final k61.cc ccVar = (k61.cc) obj14;
                final k51.d0 d0Var = (k51.d0) obj13;
                final k56.h5 h5Var = (k56.h5) obj12;
                final p90.b8 b8Var = (p90.b8) obj11;
                final f1.d dVar = (f1.d) obj10;
                final p69.b bVar4 = (p69.b) obj9;
                final String str4 = (String) obj8;
                final k61.cp cpVar2 = (k61.cp) obj7;
                final k61.cp cpVar3 = (k61.cp) obj6;
                final h9.c6 c6Var3 = (h9.c6) obj5;
                final h9.c5 c5Var2 = (h9.c5) obj4;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) mVar2;
                if (bfVar3.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    j6.s sVar = j6.s.CF;
                    if (str == null) {
                        bfVar3.CD(-1543907934);
                        bfVar3.Z(false);
                    } else {
                        bfVar3.CD(-1543907933);
                        bfVar3.CD(781480742);
                        final boolean z11 = this.CG;
                        g98.c cVar2 = g98.d.F;
                        g98.d dVar2 = z11 ? cVar2.BR : cVar2.BM;
                        if (!((Boolean) bfVar3.Q(g99.h.B)).booleanValue()) {
                            dVar2 = null;
                        }
                        bfVar3.Z(false);
                        j6.w wVarC = n1.x.C(k61.cn.B(e4.dn.M(sVar, 48.0f, 0.0f, 2), cpVar), false, (p69.g) g51.r.C(bfVar3, bfVar3.L(str3), new k00.b4(str3, (byte) 2)));
                        boolean zM3 = bfVar3.M(z11) | bfVar3.L(ccVar) | bfVar3.L(d0Var) | bfVar3.N(h5Var) | bfVar3.N(b8Var) | bfVar3.N(dVar) | bfVar3.L(bVar4) | bfVar3.N(cpVar);
                        final boolean z12 = this.CH;
                        j77.ck.V(str, null, wVarC, dVar2, (p69.b) g51.r.C(bfVar3, zM3 | bfVar3.M(z12) | bfVar3.L(str4) | bfVar3.N(cpVar2) | bfVar3.N(cpVar3), new p69.b() { // from class: k00.c7
                            /* JADX WARN: Code duplicated, block: B:16:0x0030  */
                            @Override // p69.b
                            public final Object invoke() {
                                boolean z13;
                                h9.c6 c6Var4 = c6Var3;
                                p90.c7 c7Var = (p90.c7) c6Var4.getValue();
                                p51.b2 b2Var2 = p51.b2.B;
                                if (c7Var != null && c7Var.F()) {
                                    return b2Var2;
                                }
                                boolean z14 = z11;
                                k61.cc ccVar2 = ccVar;
                                if (z14) {
                                    ccVar2.J();
                                }
                                if (d0Var.C()) {
                                    h5 h5Var2 = h5Var;
                                    z13 = true;
                                    if (h5Var2 != null && h5Var2.D()) {
                                        z13 = false;
                                    }
                                } else {
                                    z13 = false;
                                }
                                c6Var4.setValue(p90.b9.BF(b8Var, null, 0, new c9(z14, dVar, bVar4, ccVar2, z13, z12, cpVar, str4, cpVar2, c5Var2, cpVar3), 3));
                                return b2Var2;
                            }
                        }), bfVar3, 48, 0);
                        bfVar3.Z(false);
                    }
                    if (str2 == null) {
                        bfVar3.CD(-1541578129);
                        bfVar3.Z(false);
                    } else {
                        bfVar3.CD(-1541578128);
                        j93.b3 b3Var2 = j93.b4.B;
                        h0.kt.C(str2, e4.q.B7(sVar, 12.0f, 8.0f), j93.b4.B(bfVar3).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar3).W.B.R, bfVar3, 48, 0, 131064);
                        bfVar3.Z(false);
                    }
                } else {
                    bfVar3.C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ kx(bg6 bg6Var, e00.c0 c0Var, k26.bb bbVar, d73.h hVar, d73.h hVar2, d73.h hVar3, d73.h hVar4, p69.b bVar, j6.w wVar, boolean z, boolean z8, j6.w wVar2, p69.g gVar, p69.g gVar2, p69.k kVar, g92.t tVar, g92.t tVar2) {
        this.CJ = bg6Var;
        this.CK = c0Var;
        this.CL = bbVar;
        this.CM = hVar;
        this.CN = hVar2;
        this.CP = hVar3;
        this.JX = hVar4;
        this.JZ = bVar;
        this.K0 = wVar;
        this.CG = z;
        this.CH = z8;
        this.K1 = wVar2;
        this.K2 = gVar;
        this.K3 = gVar2;
        this.K4 = kVar;
        this.K5 = tVar;
        this.K6 = tVar2;
    }

    public /* synthetic */ kx(String str, String str2, boolean z, k61.cp cpVar, String str3, k61.h hVar, k51.d0 d0Var, k56.h5 h5Var, p90.b8 b8Var, f1.d dVar, p69.b bVar, boolean z8, String str4, k61.cp cpVar2, k61.cp cpVar3, h9.c6 c6Var, h9.c5 c5Var) {
        this.CJ = str;
        this.CK = str2;
        this.CG = z;
        this.CL = cpVar;
        this.CM = str3;
        this.CN = hVar;
        this.CP = d0Var;
        this.JX = h5Var;
        this.JZ = b8Var;
        this.K0 = dVar;
        this.K1 = bVar;
        this.CH = z8;
        this.K2 = str4;
        this.K3 = cpVar2;
        this.K4 = cpVar3;
        this.K5 = c6Var;
        this.K6 = c5Var;
    }
}
