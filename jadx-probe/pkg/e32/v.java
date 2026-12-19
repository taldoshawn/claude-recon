package e32;

import j18.d09;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements p69.l {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;

    public /* synthetic */ v(c31.j jVar, d81.bj bjVar, f16.w wVar, f36.q9 q9Var, h03.cz czVar, d09 d09Var, j6.w wVar2, String str, p69.b bVar, p69.b bVar2, p69.b bVar3, boolean z) {
        this.CK = wVar;
        this.CL = d09Var;
        this.CM = str;
        this.CN = q9Var;
        this.CP = bjVar;
        this.CG = wVar2;
        this.JX = czVar;
        this.CH = bVar;
        this.JZ = bVar2;
        this.K0 = bVar3;
        this.K1 = jVar;
        this.CJ = z;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x048c  */
    /* JADX WARN: Code duplicated, block: B:110:0x049d  */
    /* JADX WARN: Code duplicated, block: B:119:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:138:0x0555  */
    /* JADX WARN: Code duplicated, block: B:145:0x0571  */
    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        rp rpVar;
        p69.b bVar;
        String strMB;
        boolean z;
        boolean z8;
        boolean z10;
        j6.w wVarC;
        String strQ;
        byte b = this.CF;
        boolean z11 = this.CJ;
        j6.w wVarTS = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj5 = this.K1;
        Object obj6 = this.K0;
        Object obj7 = this.CG;
        Object obj8 = this.JZ;
        Object obj9 = this.JX;
        Object obj10 = this.CP;
        Object obj11 = this.CN;
        Object obj12 = this.CM;
        Object obj13 = this.CL;
        Object obj14 = this.CK;
        switch (b) {
            case 0:
                d81.bn bnVar = (d81.bn) obj14;
                p69.g gVar = (p69.g) obj13;
                n nVar = (n) obj10;
                p69.g gVar2 = (p69.g) obj12;
                Set set = (Set) obj9;
                List list = (List) obj8;
                j6.w wVar = (j6.w) obj7;
                p69.k kVar = (p69.k) obj6;
                k61.cp cpVar = (k61.cp) obj5;
                p69.g gVar3 = (p69.g) obj11;
                bn bnVar2 = (bn) obj;
                d81.c cVar = (d81.c) obj2;
                h9.m mVar = (h9.m) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                int iH7 = g51.d.H7(mVar, cVar, iIntValue, g51.d.H4(mVar, bnVar2, iIntValue, iIntValue));
                if (!g51.d.JF(mVar, iH7)) {
                    ((h9.bf) mVar).C4();
                } else {
                    d81.bm bmVarC = bnVar.C(bnVar2.B.B17(), gVar != null ? (k61.cp) gVar.invoke(bnVar2.B.B17()) : null, mVar, 64, 0);
                    h9.bf bfVar = (h9.bf) mVar;
                    if (nVar == null) {
                        bfVar.CD(-355066162);
                        bfVar.Z(false);
                        rpVar = null;
                    } else {
                        bfVar.CD(-1951116397);
                        p82.c cVarB17 = bnVar2.B.B17();
                        bfVar.CD(-938767584);
                        rpVar = (rp) nVar.G.get(cVarB17);
                        if (rpVar == null) {
                            bfVar.Z(false);
                            rpVar = null;
                        } else {
                            h9.j.J(rpVar, (p69.g) g51.r.C(bfVar, bfVar.L(rpVar) | bfVar.L(nVar), new e00.fg(rpVar, nVar, (byte) 28)), bfVar);
                            bfVar.Z(false);
                        }
                        bfVar.Z(false);
                    }
                    if (cVar.B) {
                        h9.bf bfVar2 = (h9.bf) mVar;
                        bfVar2.CD(-354792990);
                        bfVar2.Z(false);
                        bVar = null;
                    } else {
                        if (z11) {
                            e38.bq bqVar = bnVar2.B;
                            if ((bqVar instanceof e38.bd) && (bqVar instanceof e38.bk)) {
                                h9.bf bfVar3 = (h9.bf) mVar;
                                bfVar3.CD(-354792990);
                                bfVar3.Z(false);
                                bVar = null;
                            }
                        }
                        h9.bf bfVar4 = (h9.bf) mVar;
                        bfVar4.CD(-354781178);
                        boolean zL = bfVar4.L(gVar2);
                        if ((iH7 & 14) != 4) {
                            z10 = false;
                            if ((iH7 & 8) != 0 && bfVar4.N(bnVar2)) {
                                z10 = true;
                            }
                        } else {
                            z10 = true;
                        }
                        bVar = (p69.b) g51.r.C(bfVar4, z10 | zL, new w(gVar2, bnVar2, (byte) 0));
                        bfVar4.Z(false);
                    }
                    Set set2 = set;
                    e38.bq bqVar2 = bnVar2.B;
                    if (bqVar2 == null) {
                        strMB = null;
                    } else if (bqVar2 instanceof e38.bk) {
                        strMB = ((e38.bk) bqVar2).BW().MB();
                    } else if (bqVar2 instanceof e38.b7) {
                        strMB = ((e38.b7) bqVar2).JZ.B;
                    } else {
                        strMB = null;
                    }
                    boolean zBQ = p52.b2.BQ(set2, strMB != null ? new k32.cp(strMB) : null);
                    o6.h hVar = new o6.h(200.0f);
                    if (list.size() != 1) {
                        hVar = null;
                    }
                    p82.c cVarB18 = bnVar2.B.B17();
                    bn bnVar3 = (bn) p52.b2.C3(list);
                    if (!p70.q.H(cVarB18, bnVar3 != null ? bnVar3.B.B17() : null)) {
                        wVar = wVarTS;
                    }
                    int i = iH7 & 14;
                    j6.w wVarB = k61.cn.B(k1.d.F(k1.d.H(k1.d.N(k51.ft.G(wVar.TS((j6.w) kVar.invoke(bnVar2, mVar, Integer.valueOf(i))), null, 3), new d71.ml(bmVarC, (byte) 15)), bmVarC.C), new d74.b7((byte) 27)), bmVarC.B);
                    if ((iH7 & 112) != 32) {
                        z = false;
                        if ((iH7 & 64) != 0 && ((h9.bf) mVar).N(cVar)) {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                    h9.bf bfVar5 = (h9.bf) mVar;
                    boolean zL2 = z | bfVar5.L(bnVar) | bfVar5.N(list);
                    if (i != 4) {
                        z8 = false;
                        if ((iH7 & 8) != 0 && bfVar5.N(bnVar2)) {
                            z8 = true;
                        }
                    } else {
                        z8 = true;
                    }
                    boolean zN = bfVar5.N(bmVarC);
                    p69.b bVar2 = this.CH;
                    d73.l.K(bnVar2, bVar, (p69.g) g51.r.C(bfVar5, zN | zL2 | z8 | bfVar5.L(bVar2) | bfVar5.N(cpVar) | bfVar5.L(rpVar) | bfVar5.L(nVar) | bfVar5.L(gVar3), new d79.bl(cVar, bnVar, list, bnVar2, bmVarC, bVar2, cpVar, rpVar, nVar, gVar3, (byte) 1)), cVar, bmVarC, null, zBQ, rpVar, wVarB, hVar, bfVar5, 32768 | ((iH7 << 6) & 7168) | i);
                }
                break;
            case 1:
                f16.w wVar2 = (f16.w) obj14;
                d09 d09Var = (d09) obj13;
                String str = (String) obj12;
                f36.q9 q9Var = (f36.q9) obj11;
                d81.bj bjVar = (d81.bj) obj10;
                j6.w wVar3 = (j6.w) obj7;
                h03.cz czVar = (h03.cz) obj9;
                p69.b bVar3 = (p69.b) obj8;
                p69.b bVar4 = (p69.b) obj6;
                c31.j jVar = (c31.j) obj5;
                j6.w wVar4 = (j6.w) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                h9.m mVar2 = (h9.m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                if (!g51.d.JF(mVar2, g51.d.W(mVar2, zBooleanValue, iIntValue2, g51.d.F(mVar2, wVar4, iIntValue2, iIntValue2)))) {
                    ((h9.bf) mVar2).C4();
                } else {
                    String str2 = d09Var.C;
                    if (str != null) {
                        h9.bf bfVar6 = (h9.bf) mVar2;
                        bfVar6.CD(2088570296);
                        wVarC = n1.x.C(wVarTS, true, (p69.g) g51.r.C(bfVar6, bfVar6.L(str), new f34.bk(str, (byte) 13)));
                        bfVar6.Z(false);
                    } else {
                        h9.bf bfVar7 = (h9.bf) mVar2;
                        bfVar7.CD(2088572759);
                        bfVar7.Z(false);
                        wVarC = wVarTS;
                    }
                    j6.w wVarTS2 = d81.bl.C(k67.fq.Z(f36.b3.B(wVar4.TS(wVarC), q9Var, mVar2)), bjVar, mVar2, 64).TS(wVar3).TS(czVar.K);
                    p69.b bVar5 = this.CH;
                    p69.b bVar6 = bVar5;
                    if (!z11) {
                        bVar6 = null;
                    }
                    j6.w wVarB1 = h03.c1.B1(wVarTS2, bVar6, mVar2);
                    if (bVar5 != null) {
                        h9.bf bfVar8 = (h9.bf) mVar2;
                        bfVar8.CD(321695808);
                        j6.w wVarG = k51.ft.G(k51.cx.G(wVarTS, null, bfVar8, 6, 1), null, 3);
                        p69.b bVar7 = bVar3;
                        if (zBooleanValue) {
                            bVar7 = null;
                        }
                        if (!zBooleanValue) {
                            bVar3 = null;
                        }
                        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14071b, bfVar8);
                        if (bVar4 == null) {
                            bfVar8.CD(322185173);
                            bfVar8.Z(false);
                            strQ = null;
                        } else {
                            strQ = d37.b5.Q(bfVar8, 322185174, R.string._0_resource_name_obfuscated_res_0x7f1412c2, bfVar8, false);
                        }
                        j6.w wVarV = k56.h8.V(wVarG, (p69.b) g51.r.C(bfVar8, bfVar8.L(czVar) | bfVar8.L(bVar5), new d71.gd(czVar, bVar5, (byte) 10)), bVar7, false, false, strS, strQ, new n1.r(0), bVar3, null, false, null, null, null, null, bfVar8, 805306368, 48, 31244);
                        if (zBooleanValue && bVar4 != null) {
                            wVarTS = k56.h8.B5(wVarTS, bVar4);
                        }
                        wVarTS = wVarV.TS(wVarTS);
                        bfVar8.Z(false);
                    } else {
                        h9.bf bfVar9 = (h9.bf) mVar2;
                        bfVar9.CD(322706315);
                        bfVar9.Z(false);
                    }
                    h9.bf bfVar10 = (h9.bf) mVar2;
                    f36.rh.G(wVar2, str2, jVar, wVarB1.TS(wVarTS), null, (p69.g) g51.r.C(bfVar10, bfVar10.N(bjVar), new d81.bk(bjVar, (byte) 2)), bfVar10, 0, 16);
                }
                break;
            case 2:
                h41.m mVar3 = (h41.m) obj14;
                List list2 = (List) obj8;
                e81.h5 h5Var = (e81.h5) obj10;
                p69.g gVar4 = (p69.g) obj13;
                p69.g gVar5 = (p69.g) obj12;
                p69.g gVar6 = (p69.g) obj11;
                h0.jh jhVar = (h0.jh) obj9;
                j6.w wVar5 = (j6.w) obj7;
                p69.g gVar7 = (p69.g) obj6;
                i9.d dVar = (i9.d) obj5;
                f0.b8 b8Var = (f0.b8) obj;
                p69.b bVar8 = (p69.b) obj2;
                h9.m mVar4 = (h9.m) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                int i24 = iIntValue3;
                if ((iIntValue3 & 6) == 0) {
                    i24 = (((h9.bf) mVar4).L(b8Var) ? 4 : 2) | iIntValue3;
                }
                if ((iIntValue3 & 48) == 0) {
                    i24 |= ((h9.bf) mVar4).N(bVar8) ? 32 : 16;
                }
                h9.bf bfVar11 = (h9.bf) mVar4;
                if (!bfVar11.C1((i24 & 147) != 146, i24 & 1)) {
                    bfVar11.C4();
                } else {
                    h9.j.C(h41.n.D.B(mVar3), i9.k.G(-12855645, new e99.b1(mVar3, bVar8, list2, b8Var, h5Var, gVar4, gVar5, gVar6, this.CJ, jhVar, this.CH, wVar5, gVar7, dVar), bfVar11), bfVar11, 56);
                }
                break;
            default:
                String str3 = (String) obj14;
                h9.c6 c6Var = (h9.c6) obj13;
                h9.c6 c6Var2 = (h9.c6) obj12;
                h9.c6 c6Var3 = (h9.c6) obj11;
                e53.d dVar2 = (e53.d) obj10;
                h88.dc dcVar = (h88.dc) obj9;
                h93.p pVar = (h93.p) obj8;
                h88.d3 d3Var = (h88.d3) obj7;
                String str4 = (String) obj6;
                p69.b bVar9 = (p69.b) obj5;
                e4.cz czVar2 = (e4.cz) obj2;
                h9.m mVar5 = (h9.m) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                int iV = g51.d.V(mVar5, czVar2, iIntValue4, iIntValue4);
                h9.bf bfVar12 = (h9.bf) mVar5;
                if (!bfVar12.C1((iV & 145) != 144, iV & 1)) {
                    bfVar12.C4();
                } else {
                    h93.b0 b0VarBR = h01.bm.BR(str3, null, null, bfVar12, 0, 6);
                    boolean zB = h14.gd.B(bfVar12);
                    Boolean boolValueOf = Boolean.valueOf(zB);
                    boolean zM = bfVar12.M(zB);
                    boolean z12 = this.CJ;
                    h9.j.L(bfVar12, boolValueOf, (p69.j) g51.r.C(bfVar12, zM | bfVar12.M(z12) | bfVar12.L(c6Var) | bfVar12.L(c6Var2) | bfVar12.L(c6Var3) | bfVar12.L(b0VarBR) | bfVar12.L(dVar2) | bfVar12.N(dcVar), new d68.kc(zB, z12, b0VarBR, dVar2, dcVar, c6Var, c6Var2, c6Var3)));
                    if (((Map) pVar.Q.getValue()) != null) {
                        bfVar12.CD(-954054027);
                        h01.bm.B3(str3, dcVar, b0VarBR, false, e4.q.BB(e4.q.B5(wVarTS, czVar2), 0.0f, 0.0f, 0.0f, 24.0f, 7), i9.k.G(225915576, new f4.ct((Object) d3Var, (Object) str3, (Object) this.CH, (Object) bVar9, (byte) 19), bfVar12), bfVar12, 199680, 0);
                        bfVar12.Z(false);
                    } else {
                        bfVar12.CD(-953420728);
                        bfVar12.Z(false);
                    }
                    if (((Boolean) c6Var2.getValue()).booleanValue()) {
                        bfVar12.CD(1493265903);
                        h93.b5.D(str3, (p69.b) g51.r.C(bfVar12, bfVar12.L(c6Var2), new h50.br(c6Var2, (byte) 17)), bfVar12, 0);
                    } else {
                        bfVar12.CD(-953346328);
                    }
                    bfVar12.Z(false);
                    if (((Boolean) c6Var3.getValue()).booleanValue() && d3Var != null && d3Var.H.B53()) {
                        bfVar12.CD(1493270043);
                        h93.j.H(d3Var, dcVar, (p69.b) ((p70.m) g51.r.C(bfVar12, bfVar12.L(b0VarBR), new h77.bp(0, b0VarBR, null, "", "c7d9a2f9a572", 0, (byte) 28))), (p69.b) g51.r.C(bfVar12, bfVar12.L(c6Var3), new h50.br(c6Var3, (byte) 18)), bfVar12, 0);
                    } else {
                        bfVar12.CD(-953175704);
                    }
                    bfVar12.Z(false);
                    if (((Boolean) c6Var.getValue()).booleanValue()) {
                        bfVar12.CD(1493274045);
                        h93.j.C(str3, str4, (p69.b) g51.r.C(bfVar12, bfVar12.L(c6Var), new h50.br(c6Var, (byte) 19)), bfVar12, 0);
                    } else {
                        bfVar12.CD(-953080472);
                    }
                    bfVar12.Z(false);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ v(d81.bn bnVar, p69.g gVar, n nVar, boolean z, p69.g gVar2, Set set, List list, j6.w wVar, p69.k kVar, p69.b bVar, k61.cp cpVar, p69.g gVar3) {
        this.CK = bnVar;
        this.CL = gVar;
        this.CP = nVar;
        this.CJ = z;
        this.CM = gVar2;
        this.JX = set;
        this.JZ = list;
        this.CG = wVar;
        this.K0 = kVar;
        this.CH = bVar;
        this.K1 = cpVar;
        this.CN = gVar3;
    }

    public /* synthetic */ v(h41.m mVar, List list, e81.h5 h5Var, p69.g gVar, p69.g gVar2, p69.g gVar3, boolean z, h0.jh jhVar, p69.b bVar, j6.w wVar, p69.g gVar4, i9.d dVar) {
        this.CK = mVar;
        this.JZ = list;
        this.CP = h5Var;
        this.CL = gVar;
        this.CM = gVar2;
        this.CN = gVar3;
        this.CJ = z;
        this.JX = jhVar;
        this.CH = bVar;
        this.CG = wVar;
        this.K0 = gVar4;
        this.K1 = dVar;
    }

    public /* synthetic */ v(String str, boolean z, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, e53.d dVar, h88.dc dcVar, h93.p pVar, h88.d3 d3Var, String str2, p69.b bVar, p69.b bVar2) {
        this.CK = str;
        this.CJ = z;
        this.CL = c6Var;
        this.CM = c6Var2;
        this.CN = c6Var3;
        this.CP = dVar;
        this.JX = dcVar;
        this.JZ = pVar;
        this.CG = d3Var;
        this.K0 = str2;
        this.CH = bVar;
        this.K1 = bVar2;
    }
}
