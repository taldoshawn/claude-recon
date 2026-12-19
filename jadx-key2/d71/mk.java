package d71;

import d98.c40;
import d98.d07;
import j18.dv3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mk implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ mk(boolean z, k51.bz bzVar, boolean z8, p69.b bVar) {
        this.CF = (byte) 17;
        this.CG = z;
        this.CK = bzVar;
        this.CH = z8;
        this.CJ = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x018d  */
    /* JADX WARN: Code duplicated, block: B:51:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x021d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0226  */
    /* JADX WARN: Code duplicated, block: B:75:0x0230  */
    /* JADX WARN: Code duplicated, block: B:78:0x023a  */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x021d, please report this as an issue */
    private final Object B(Object obj, Object obj2) {
        j81.q7 q7Var;
        Object next;
        Map map;
        d09.c0 c0Var;
        d09.c0 c0Var2;
        boolean z;
        j81.q9 q9Var;
        p80.m mVar;
        j81.ls lsVar = (j81.ls) this.CJ;
        String str = (String) this.CK;
        Map map2 = (Map) obj2;
        q14.c cVar = lsVar.C;
        d09.cz czVar = (d09.cz) q15.b1.B0(cVar, (q14.n) obj, d09.d3.B, null);
        q14.n nVar = (q14.n) map2.get(d08.cw.InsightsKey);
        String str2 = nVar != null ? (String) q15.b1.B0(cVar, nVar, j81.gw.J, null) : null;
        q14.n nVar2 = (q14.n) map2.get(d08.cw.HiddenAccountsKey);
        String str3 = nVar2 != null ? (String) q15.b1.B0(cVar, nVar2, j81.gn.J, null) : null;
        q14.n nVar3 = (q14.n) map2.get(d08.cw.StatementsIntake);
        if (nVar3 == null) {
            q7Var = null;
        } else {
            if (nVar3 instanceof q14.b1) {
                nVar3 = null;
            }
            if (nVar3 == null || (q9Var = (j81.q9) q15.b1.B0(cVar, nVar3, j81.q8.F, null)) == null) {
                q7Var = null;
            } else {
                ArrayList arrayListB = q9Var.B();
                ArrayList arrayList = new ArrayList();
                int size = arrayListB.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayListB.get(i);
                    i++;
                    p52.b7.BB(arrayList, ((j81.q9.b) ((p51.k) obj3).CF).D);
                }
                Iterable iterable = q9Var.F;
                if (iterable == null) {
                    iterable = p52.b9.CF;
                }
                List listBS = p52.b2.BS(p52.b2.CZ(arrayList, iterable));
                ArrayList arrayListB2 = q9Var.B();
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayListB2, 10));
                int size2 = arrayListB2.size();
                int i24 = 0;
                while (true) {
                    mVar = p80.m.SECONDS;
                    if (i24 >= size2) {
                        break;
                    }
                    Object obj4 = arrayListB2.get(i24);
                    i24++;
                    p51.k kVar = (p51.k) obj4;
                    j81.q9.b bVar = (j81.q9.b) kVar.CF;
                    boolean zBooleanValue = ((Boolean) kVar.CG).booleanValue();
                    String str4 = bVar.B;
                    List list = bVar.C;
                    List list2 = bVar.D;
                    j81.q9.c cVar2 = q9Var.T;
                    p80.j jVar = null;
                    if (cVar2 != null) {
                        if (!zBooleanValue || !cVar2.B.contains(str4)) {
                            cVar2 = null;
                        }
                        if (cVar2 != null) {
                            int i39 = cVar2.C;
                            p80.h hVar = p80.j.CG;
                            jVar = new p80.j(p80.l.W(i39, mVar));
                        }
                    }
                    arrayList2.add(new j81.q5(str4, list, list2, zBooleanValue, jVar));
                }
                List list3 = q9Var.B;
                ArrayList arrayListB3 = q9Var.B();
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayListB3, 10));
                int size3 = arrayListB3.size();
                int i100 = 0;
                while (i100 < size3) {
                    Object obj5 = arrayListB3.get(i100);
                    i100++;
                    arrayList3.add((j81.q9.b) ((p51.k) obj5).CF);
                }
                List listCX = p52.b2.CX(list3, p52.b2.DZ(arrayList3));
                ArrayList arrayList4 = new ArrayList();
                Iterator it = listCX.iterator();
                while (it.hasNext()) {
                    p52.b7.BB(arrayList4, ((j81.q9.b) it.next()).C);
                }
                long j = q9Var.G;
                int iMin = Math.min(q9Var.H, 8388608);
                int i101 = q9Var.J;
                int iMin2 = Math.min(q9Var.K, q9Var.L - 1);
                int i102 = q9Var.L;
                int i103 = q9Var.M;
                p80.h hVar2 = p80.j.CG;
                q7Var = new j81.q7(str, listBS, arrayList2, new j81.q6(j, iMin, i101, iMin2, i102, i103, p80.l.W(q9Var.N, mVar), p80.l.W(q9Var.P, mVar), p80.l.W(q9Var.Q, mVar), p80.l.W(q9Var.R, mVar), p80.l.W(q9Var.S, mVar)), arrayList4);
            }
        }
        j81.qc qcVar = j81.qc.D;
        q14.n nVar4 = (q14.n) map2.get(d08.cw.Statements);
        d09.c0 c0Var3 = d09.c0.CF;
        Map map3 = p52.bb.CF;
        d08.cw cwVar = d08.cw.Audiences;
        j81.qb qbVar = null;
        if (nVar4 != null && ((Boolean) q15.b1.B0(cVar, nVar4, qcVar, null)).booleanValue()) {
            j81.p7 p7Var = j81.p7.D;
            q14.n nVar5 = (q14.n) map2.get(d08.cw.SetupStatements);
            if (nVar5 != null) {
                z = ((Boolean) q15.b1.B0(cVar, nVar5, p7Var, null)).booleanValue();
            }
            if (q7Var != null) {
                q14.n nVar6 = (q14.n) map2.get(cwVar);
                Map map4 = nVar6 != null ? (Map) q15.b1.B0(cVar, nVar6, j81.bh.F, null) : null;
                if (map4 == null) {
                    map4 = map3;
                }
                d09.c0 c0Var4 = (d09.c0) map4.get("statements");
                if (c0Var4 == null) {
                    c0Var4 = c0Var3;
                }
                qbVar = new j81.qb(q7Var, z, c0Var4);
            }
        }
        Iterator it2 = czVar.K.iterator();
        do {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
        } while (!p70.q.H(((d09.ff) next).B, "guest"));
        d09.ff ffVar = (d09.ff) next;
        if (ffVar != null) {
            d09.c0 c0Var5 = ffVar.R;
            c0Var2 = c0Var5;
            if (c0Var5 == null) {
                q14.n nVar7 = (q14.n) map2.get(cwVar);
                map = nVar7 != null ? (Map) q15.b1.B0(cVar, nVar7, j81.bh.F, null) : null;
                if (map == null) {
                    map = map3;
                }
                c0Var = (d09.c0) map.get("guest");
                if (c0Var != null) {
                    c0Var3 = c0Var;
                }
                c0Var2 = c0Var3;
            }
        } else {
            q14.n nVar8 = (q14.n) map2.get(cwVar);
            if (nVar8 != null) {
            }
            if (map == null) {
                map = map3;
            }
            c0Var = (d09.c0) map.get("guest");
            if (c0Var != null) {
                c0Var3 = c0Var;
            }
            c0Var2 = c0Var3;
        }
        q14.n nVar9 = (q14.n) map2.get(cwVar);
        Map map5 = nVar9 != null ? (Map) q15.b1.B0(cVar, nVar9, j81.bh.F, null) : null;
        if (map5 != null) {
            map3 = map5;
        }
        return d09.cz.B38(czVar, null, false, null, null, null, null, null, null, null, null, 0, 0, 0, this.CG, str2, str3, qbVar, c0Var2, map3, this.CH, Integer.MAX_VALUE, 0);
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        j6.w wVarB;
        String strT;
        int i;
        h9.bf bfVar;
        long jDR;
        g82.l lVarD;
        j6.w wVarC;
        byte b = this.CF;
        j6.w wVarC2 = j6.s.CF;
        boolean z = this.CG;
        boolean z8 = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CK;
        Object obj4 = this.CJ;
        byte b44 = 0;
        boolean z10 = false;
        f4.cp cpVar = null;
        switch (b) {
            case 0:
                p69.b bVar = (p69.b) obj4;
                k61.cp cpVar2 = (k61.cp) obj3;
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    g98.d dVar = g98.d.F.JK;
                    h9.bf bfVar2 = (h9.bf) mVar;
                    p69.b bVar2 = (p69.b) g51.r.C(bfVar2, bfVar2.M(z8) | bfVar2.L(bVar), new d52.b9(z8, bVar, (byte) 4));
                    if (cpVar2 == null || (wVarB = k61.cn.B(wVarC2, cpVar2)) == null) {
                        wVarB = wVarC2;
                    }
                    g1.M(dVar, R.string._0_resource_name_obfuscated_res_0x7f1412fb, this.CG, bVar2, wVarB, bfVar2, 0, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                d07 d07Var = (d07) obj3;
                p69.b bVar3 = (p69.b) obj4;
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else if (d07Var != null) {
                    h9.bf bfVar3 = (h9.bf) mVar2;
                    bfVar3.CD(-2003296968);
                    h9.cs[] csVarArrD = e00.bc_.D(z, bfVar3);
                    h9.j.D((h9.cs[]) Arrays.copyOf(csVarArrD, csVarArrD.length), i9.k.G(991465160, new c40((Object) d07Var, (byte) 7), bfVar3), bfVar3, 48);
                    bfVar3.Z(false);
                } else {
                    h9.bf bfVar4 = (h9.bf) mVar2;
                    bfVar4.CD(-2003071009);
                    g51.h.B(bfVar4, e4.dn.H(e4.q.BB(j6.s.CF, 0.0f, k67.f0.K(48.0f, h14.g1.R), 0.0f, 48.0f, 5), 1.0f), e4.z.D(j6.c.CK, false));
                    if (z8) {
                        bfVar4.CD(1154519437);
                        h02.m.B(null, h02.s.CN, 0L, false, false, bfVar4, 48, 29);
                        bfVar4.Z(false);
                    } else {
                        bfVar4.CD(1154623101);
                        h9.j.L(bfVar4, b2Var, (p69.j) g51.r.C(bfVar4, bfVar4.L(bVar3), new e00.jg(bVar3, (byte) 1)));
                        bfVar4.Z(false);
                    }
                    bfVar4.Z(true);
                    bfVar4.Z(false);
                }
                return b2Var;
            case 2:
                String str = (String) obj4;
                h9.cf cfVar = (h9.cf) obj3;
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    j93.b3 b3Var = j93.b4.B;
                    long jDR2 = j93.b4.B(mVar3).B.DR();
                    n4.bs bsVar = j93.b4.D(mVar3).W.B.G;
                    if (!z) {
                        wVarC2 = k67.d8.C(wVarC2, Float.POSITIVE_INFINITY);
                    }
                    j6.w wVarD = e32.pg.D(wVarC2, mVar3, 0);
                    h9.bf bfVar5 = (h9.bf) mVar3;
                    h0.kt.C(str, n1.x.C(wVarD, false, (p69.g) g51.r.C(bfVar5, bfVar5.M(z8), new d52.bj((byte) 17, z8))), jDR2, null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, (p69.g) g51.r.C(bfVar5, false, new d37.jv(cfVar, (byte) 9)), bsVar, bfVar5, 0, 1572864, 64504);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 3:
                i9.d dVar2 = (i9.d) obj3;
                p69.b bVar4 = (p69.b) obj4;
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    h9.bf bfVar6 = (h9.bf) mVar4;
                    if (z) {
                        e8.l.B5(bfVar6, 360669113, 0, dVar2, bfVar6);
                        bfVar6.Z(false);
                    } else {
                        bfVar6.CD(360704670);
                        bfVar6.Z(false);
                        p69.g gVar = (p69.g) g51.r.C(bfVar6, false, new e38.dv((byte) 20));
                        j6.s sVar = j6.s.CF;
                        j6.w wVarB2 = n1.x.B(sVar, gVar);
                        g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140ce3, bfVar6), null, false, null, null, g86.b0.H, null, null, null, 0, null, null, null, bVar4, bfVar6, 196608, 0, 8158);
                        e44.b8.J(dVar2, k56.f6.D(sVar, Boolean.valueOf(z8), null, null, false, false, bfVar6, 30), i9.k.G(-1136816335, new d51.cj(wVarB2, (byte) 3), bfVar6), bfVar6, 384);
                    }
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
            case 4:
                i99.bt btVar = (i99.bt) obj4;
                i99.ds dsVar = (i99.ds) obj3;
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    i99.cc ccVarBN = btVar.BN();
                    i99.cc ccVar = i99.cc.CJ;
                    if (ccVarBN == ccVar) {
                        h9.bf bfVar7 = (h9.bf) mVar5;
                        bfVar7.CD(184729463);
                        e77.dk.F(i94.ch.BW(ccVar, null, bfVar7), null, bfVar7, 0, 2);
                        bfVar7.Z(false);
                    } else {
                        h9.bf bfVar8 = (h9.bf) mVar5;
                        bfVar8.CD(184885765);
                        g51.h.B(bfVar8, wVarC2, e4.b5.B(e4.q.D, j6.c.K1, bfVar8, 0));
                        boolean z11 = this.CG;
                        if (z11 && dsVar == null && !btVar.CB()) {
                            bfVar8.CD(1387767361);
                            e77.dk.F(i94.ch.BW(i99.cc.CG, null, bfVar8), null, bfVar8, 0, 2);
                        } else {
                            bfVar8.CD(71183464);
                        }
                        bfVar8.Z(false);
                        String strQ = d37.b5.Q(bfVar8, 1387776320, R.string._0_resource_name_obfuscated_res_0x7f141c89, bfVar8, false);
                        m4.dm dmVar = (m4.dm) bfVar8.Q(m4.cm.V);
                        bfVar8.CD(1387780999);
                        n4.l lVarB = k67.f0.B(new g35.l(R.string._0_resource_name_obfuscated_res_0x7f141c8a), bfVar8, 0);
                        bfVar8.Z(false);
                        i90.l.B(strQ, lVarB, z11, (p69.b) g51.r.C(bfVar8, bfVar8.L(dmVar), new d52.ck(dmVar, (byte) 2)), null, bfVar8, 0);
                        k61.h hVarBJ = k26.h.BJ(bfVar8);
                        Boolean boolValueOf = Boolean.valueOf(z11);
                        p69.j jVar = (p69.j) g51.r.C(bfVar8, bfVar8.M(z11) | bfVar8.L(hVarBJ) | bfVar8.L(strQ), new e77.dj(z11, hVarBJ, strQ));
                        byte b56 = i99.bt.GD;
                        h9.j.P(btVar, boolValueOf, jVar, bfVar8);
                        j6.w wVarH = e4.dn.H(wVarC2, 1.0f);
                        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141c62, bfVar8);
                        if (!z11 || !z8) {
                            strS = null;
                        }
                        j01.bj.K(btVar, wVarH, strS, ((String) btVar.CG.getValue()) == null, bfVar8, b56 | 432);
                        bfVar8.Z(true);
                        bfVar8.Z(false);
                    }
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 5:
                String str2 = (String) obj4;
                p69.g gVar2 = (p69.g) obj3;
                h9.m mVar6 = (h9.m) obj;
                if (g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    g98.d dVar3 = g98.d.F.KV;
                    boolean z12 = this.CG;
                    h9.bf bfVar9 = (h9.bf) mVar6;
                    if (z12) {
                        bfVar9.CD(-1010961216);
                        strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140ca7, new Object[]{str2}, bfVar9);
                    } else {
                        bfVar9.CD(-1010959106);
                        strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140ca5, new Object[]{str2}, bfVar9);
                    }
                    bfVar9.Z(false);
                    h9.bf bfVar10 = (h9.bf) mVar6;
                    g86.cb.B(dVar3, strT, null, this.CH, z12, g86.b6.H, null, null, null, null, null, null, true, null, (p69.b) g51.r.C(bfVar10, bfVar10.L(gVar2) | bfVar10.L(str2), new g5(gVar2, str2, (byte) 19)), bfVar10, 196608, 384, 12228);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var;
            case 6:
                e55.d4 d4Var = (e55.d4) obj4;
                p69.g gVar3 = (p69.g) obj3;
                h9.m mVar7 = (h9.m) obj;
                if (g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    e55.d3 d3Var = (e55.d3) d4Var;
                    String strV = e94.t.V(d3Var.C, z, mVar7, 0);
                    if (gVar3 == null || d3Var.D == null) {
                        h9.bf bfVar11 = (h9.bf) mVar7;
                        bfVar11.CD(1403279302);
                        bfVar11.Z(false);
                    } else {
                        h9.bf bfVar12 = (h9.bf) mVar7;
                        bfVar12.CD(738003695);
                        z10 = ((o6.d) bfVar12.Q(m4.cm.H)).D7() <= 1.3f;
                        bfVar12.Z(false);
                    }
                    h9.bf bfVar13 = (h9.bf) mVar7;
                    if (z10) {
                        bfVar13.CD(738005725);
                        i = k67.bc_.BN(false, bfVar13, 1) ? 6 : 2;
                        bfVar13.Z(false);
                    } else {
                        bfVar13.CD(-744119962);
                        bfVar13.Z(false);
                        i = Integer.MAX_VALUE;
                    }
                    if (z8) {
                        h9.bf bfVar14 = (h9.bf) mVar7;
                        bfVar14.CD(1403414591);
                        j93.b3 b3Var2 = j93.b4.B;
                        e94.t.F(i, 0, j93.b4.B(bfVar14).B.DR(), bfVar14, strV, (n4.bs) j93.b4.D(bfVar14).W.C.H);
                        bfVar14.Z(false);
                    } else {
                        h9.bf bfVar15 = (h9.bf) mVar7;
                        bfVar15.CD(1403727970);
                        j93.b3 b3Var3 = j93.b4.B;
                        h02.b5.J(strV, null, (n4.bs) j93.b4.D(bfVar15).W.C.H, j93.b4.B(bfVar15).B.DR(), i, 2, null, false, false, null, null, bfVar15, 12779520, 0, 1858);
                        bfVar15.Z(false);
                    }
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var;
            case 7:
                dv3 dv3Var = (dv3) obj4;
                String strK = (String) obj3;
                h9.m mVar8 = (h9.m) obj;
                if (g51.d.J9(mVar8, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar8, e4.q.B8(wVarC2, 0.0f, 8.0f, 1), e4.b5.B(e4.q.D, j6.c.K1, mVar8, 0));
                    if (dv3Var.F()) {
                        bfVar = (h9.bf) mVar8;
                        bfVar.CD(-1455712355);
                        f07.bb.K(f07.bb.CD(dv3Var, z, mVar8), false, 4.0f, mVar8, 384, 2);
                    } else {
                        bfVar = (h9.bf) mVar8;
                        bfVar.CD(2117602420);
                    }
                    bfVar.Z(false);
                    h9.bf bfVar16 = (h9.bf) mVar8;
                    if (strK != null) {
                        bfVar16.CD(-1455709815);
                        k39.d.B3(mVar8);
                    } else {
                        bfVar16.CD(2117637228);
                    }
                    bfVar16.Z(false);
                    h9.bf bfVar17 = (h9.bf) mVar8;
                    bfVar17.CD(2117718205);
                    if (strK == null) {
                        strK = d55.fc.K(bfVar17, -1455706212, R.string._0_resource_name_obfuscated_res_0x7f1409b7, mVar8, false);
                    } else {
                        bfVar17.CD(-1455706460);
                        bfVar17.Z(false);
                    }
                    j93.b3 b3Var4 = j93.b4.B;
                    n4.bs bsVar2 = (n4.bs) j93.b4.D(mVar8).W.C.K;
                    if (!z || dv3Var.F()) {
                        bfVar17.CD(-1455699335);
                        jDR = j93.b4.B(mVar8).B.DR();
                    } else {
                        bfVar17.CD(-1455700456);
                        jDR = j93.b4.B(mVar8).B.M();
                    }
                    bfVar17.Z(false);
                    h0.kt.C(strK, null, jDR, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar2, mVar8, 0, 0, 131066);
                    bfVar17.Z(false);
                    if (z8) {
                        bfVar17.CD(-1455696554);
                        p69.j jVar2 = (p69.j) bfVar17.Q(f44.qp.B);
                        if (jVar2 == null) {
                            bfVar17.CD(2118047083);
                        } else {
                            bfVar17.CD(-1455696554);
                            jVar2.invoke(mVar8, 0);
                        }
                        bfVar17.Z(false);
                    } else {
                        bfVar17.CD(2118054772);
                    }
                    bfVar17.Z(false);
                    bfVar17.Z(true);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var;
            case 8:
                f31.dm dmVar2 = (f31.dm) obj4;
                h14.g6 g6Var = (h14.g6) obj3;
                ((Integer) obj2).getClass();
                h9.bf bfVar18 = (h9.bf) ((h9.m) obj);
                bfVar18.CD(810767062);
                if (!z || z8) {
                    bfVar18.CD(1758068807);
                    lVarD = g82.q.D(null, null, (p69.b) g51.r.C(bfVar18, bfVar18.N(g6Var), new d72.mh(g6Var, (byte) 10)), bfVar18, 3);
                } else {
                    bfVar18.CD(1758067140);
                    lVarD = g82.q.C(null, (p69.b) g51.r.C(bfVar18, bfVar18.L(dmVar2), new f31.bn(dmVar2, (byte) 5)), bfVar18, 1);
                }
                bfVar18.Z(false);
                bfVar18.Z(false);
                return lVarD;
            case 9:
                h9.c6 c6Var = (h9.c6) obj4;
                e6.b8 b8Var = (e6.b8) obj3;
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141d61, mVar9);
                    if (!z && !z8) {
                        z10 = true;
                    }
                    h9.bf bfVar19 = (h9.bf) mVar9;
                    f04.fh.D(strS2, z10, (p69.b) g51.r.C(bfVar19, bfVar19.L(c6Var), new f31.fd(c6Var, (byte) 18)), b8Var, null, false, null, bfVar19, 0, 112);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var;
            case 10:
                d08.c6 c6Var2 = (d08.c6) obj4;
                String str3 = (String) obj3;
                h9.m mVar10 = (h9.m) obj;
                if (g51.d.J9(mVar10, ((Integer) obj2).intValue())) {
                    j78.bx.M(0.0f, 3072, 20, mVar10, null, c6Var2.K, str3, i9.k.G(982920914, new f36.j2(z, z8, b44), mVar10));
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var;
            case 11:
                p69.b bVar5 = (p69.b) obj4;
                h9.c6 c6Var3 = (h9.c6) obj3;
                h9.m mVar11 = (h9.m) obj;
                if (g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    e4.m mVar12 = new e4.m(12.0f, true, new f62.bs((byte) 9));
                    j6.w wVarB6 = e4.q.B6(wVarC2, 16.0f);
                    j6.k kVar = j6.c.K1;
                    g51.h.B(mVar11, wVarB6, e4.b5.B(mVar12, kVar, mVar11, 6));
                    g51.h.B(mVar11, n1.x.C(wVarC2, true, (p69.g) g51.r.C(mVar11, false, new g90.g0((byte) 7))), e4.b5.B(new e4.m(4.0f, true, new f62.bs((byte) 9)), kVar, mVar11, 6));
                    if (((Boolean) c6Var3.getValue()).booleanValue()) {
                        h9.bf bfVar20 = (h9.bf) mVar11;
                        bfVar20.CD(-265105855);
                        String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142619, mVar11);
                        j93.b3 b3Var5 = j93.b4.B;
                        h0.kt.C(strS3, null, j93.b4.B(mVar11).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar11).W.B.S, mVar11, 0, 0, 131066);
                        int i24 = R.string._0_resource_name_obfuscated_res_0x7f142616;
                        if (z) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f142617;
                        }
                        h0.kt.C(g35.f.S(i24, mVar11), null, j93.b4.B(mVar11).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar11).W.B.R, mVar11, 0, 0, 131066);
                        bfVar20.Z(false);
                    } else {
                        h9.bf bfVar21 = (h9.bf) mVar11;
                        bfVar21.CD(-264462884);
                        String strS4 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142618, mVar11);
                        j93.b3 b3Var6 = j93.b4.B;
                        h0.kt.C(strS4, null, j93.b4.B(mVar11).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar11).W.B.R, mVar11, 0, 0, 131066);
                        bfVar21.Z(false);
                    }
                    h9.bf bfVar22 = (h9.bf) mVar11;
                    bfVar22.Z(true);
                    if (bVar5 != null) {
                        bfVar22.CD(-1609614955);
                        h9.j.C(g32.s.H(mVar11), i9.k.G(-1600142876, new d98.fg(z8, bVar5, (byte) 16), mVar11), mVar11, 48);
                    } else {
                        bfVar22.CD(1641657347);
                    }
                    bfVar22.Z(false);
                    bfVar22.Z(true);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return b2Var;
            case 12:
                k9.d dVar4 = (k9.d) obj4;
                h13.n nVar = (h13.n) obj3;
                h9.m mVar13 = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar23 = (h9.bf) mVar13;
                if (bfVar23.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    boolean z13 = false;
                    if (z && !z8) {
                        z13 = true;
                    }
                    h13.j.C(dVar4, null, nVar.B40(z13), null, 0L, bfVar23, 8, 26);
                } else {
                    bfVar23.C4();
                }
                return b2Var;
            case 13:
                e4.cz czVar = (e4.cz) obj4;
                i9.d dVar5 = (i9.d) obj3;
                h9.m mVar14 = (h9.m) obj;
                if (g51.d.J9(mVar14, ((Integer) obj2).intValue())) {
                    dVar5.invoke(mVar14, d54.dz.C(j6.c.CF, false, mVar14, e4.q.B5(k56.cr.B3(k56.k8.B(j6.s.CF, this.CG, null, mVar14, 6, 2), z8), czVar), 0));
                    ((h9.bf) mVar14).Z(true);
                } else {
                    ((h9.bf) mVar14).C4();
                }
                return b2Var;
            case 14:
                p69.b bVar6 = (p69.b) obj4;
                e0.fl flVar = (e0.fl) obj3;
                h9.m mVar15 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar24 = (h9.bf) mVar15;
                if (bfVar24.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    f04.fh.D(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141aef, bfVar24), this.CG, bVar6, flVar, null, this.CH, null, bfVar24, 0, 80);
                } else {
                    bfVar24.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g3.w wVar = (g3.w) obj4;
                List<p51.k> list = (List) obj3;
                h9.m mVar16 = (h9.m) obj;
                if (g51.d.J9(mVar16, ((Integer) obj2).intValue())) {
                    e4.m mVar17 = new e4.m(12.0f, true, new f62.bs((byte) 9));
                    j6.k kVar2 = j6.c.K1;
                    g51.h.B(mVar16, wVarC2, e4.b5.B(mVar17, kVar2, mVar16, 6));
                    if (wVar != null) {
                        h9.bf bfVar25 = (h9.bf) mVar16;
                        bfVar25.CD(1447424413);
                        String strS5 = g35.f.S(R.string.thread_move_project_name, mVar16);
                        String strBQ = h02.bn.BQ(z, mVar16);
                        g51.h.B(mVar16, wVarC2, e4.b5.B(new e4.m(2.0f, true, new f62.bs((byte) 9)), kVar2, mVar16, 6));
                        h02.bk.F(0, 6, 0L, mVar16, strS5, null);
                        cpVar = null;
                        h19.c0.B(wVar, strS5, n1.x.C(e4.dn.H(wVarC2, 1.0f), false, (p69.g) g51.r.C(mVar16, bfVar25.L(strBQ), new i50.fb(strBQ, (byte) 19))), !z8, false, null, null, null, null, null, null, null, h19.cl.B, null, new f4.cd(2, (Boolean) null, 0, 0, (Boolean) null, 126), null, g3.r.C, null, 0L, null, null, false, false, 0, false, null, mVar16, 0, 1597440, 0, 134131696);
                        if (strBQ != null) {
                            bfVar25.CD(-1449878610);
                            h02.bn.M(0, 2, mVar16, null, strBQ);
                        } else {
                            bfVar25.CD(-1996534157);
                        }
                        bfVar25.Z(false);
                        bfVar25.Z(true);
                        bfVar25.Z(false);
                    } else {
                        h9.bf bfVar26 = (h9.bf) mVar16;
                        bfVar26.CD(1448382530);
                        bfVar26.Z(false);
                    }
                    String strS6 = g35.f.S(R.string.thread_move_what_to_know, mVar16);
                    j93.b3 b3Var7 = j93.b4.B;
                    h0.kt.C(strS6, n1.x.C(wVarC2, false, (p69.g) g51.r.C(mVar16, false, new i81.c((byte) 17))), j93.b4.B(mVar16).B.DR(), cpVar, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar16).W.B.P, mVar16, 0, 0, 131064);
                    h9.bf bfVar27 = (h9.bf) mVar16;
                    bfVar27.CD(-1061645589);
                    for (p51.k kVar3 : list) {
                        g98.d dVar6 = (g98.d) kVar3.CF;
                        int i39 = ((g35.h) kVar3.CG).B;
                        g51.h.B(mVar16, wVarC2, e4.dc.B(new e4.m(12.0f, true, new f62.bs((byte) 9)), j6.c.JX, mVar16, 6));
                        j93.b3 b3Var8 = j93.b4.B;
                        g98.j.D(dVar6, null, null, g98.l.CJ, j93.b4.B(mVar16).B.BQ(), mVar16, 3120, 4);
                        h0.kt.C(g35.f.S(i39, mVar16), null, j93.b4.B(mVar16).B.BQ(), cpVar, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar16).W.B.N, mVar16, 0, 0, 131066);
                        bfVar27.Z(true);
                    }
                    bfVar27.Z(false);
                    bfVar27.Z(true);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                j49.hx hxVar = (j49.hx) obj4;
                n4.bs bsVar3 = (n4.bs) obj3;
                h9.m mVar18 = (h9.m) obj;
                if (g51.d.J9(mVar18, ((Integer) obj2).intValue())) {
                    h9.bf bfVar28 = (h9.bf) mVar18;
                    bfVar28.C8(421209142, Boolean.valueOf(z));
                    String strS7 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141bc2, bfVar28);
                    n8.b2 b2Var2 = ((n4.bs) bfVar28.Q(h0.kt.B)).B.F;
                    if (z8) {
                        bfVar28.CD(421220587);
                        bfVar28.Z(false);
                        wVarC = hxVar.C.B();
                    } else {
                        bfVar28.CD(421221363);
                        wVarC = n1.x.C(wVarC2, false, (p69.g) g51.r.C(bfVar28, false, new j42.c((byte) 28)));
                        bfVar28.Z(false);
                    }
                    h0.kt.C(strS7, wVarC, 0L, null, 0L, b2Var2, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar3, bfVar28, 0, 0, 131004);
                    bfVar28.Z(false);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                k51.bz bzVar = (k51.bz) obj3;
                p69.b bVar7 = (p69.b) obj4;
                h9.m mVar19 = (h9.m) obj;
                if (g51.d.J9(mVar19, ((Integer) obj2).intValue())) {
                    f07.b3.K(this.CG, k51.c0.N(wVarC2, bzVar, mVar19, 6), 0, null, 0.0f, i9.k.G(-2032563016, new f31.gj(z8, bVar7, bzVar, (byte) 3), mVar19), mVar19, 196608, 28);
                } else {
                    ((h9.bf) mVar19).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return B(obj, obj2);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                i9.d dVar7 = (i9.d) obj4;
                i9.d dVar8 = (i9.d) obj3;
                h9.m mVar20 = (h9.m) obj;
                if (g51.d.J9(mVar20, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar20, wVarC2, e4.b5.B(new e4.m(z ? j84.jh.CB : 0.0f, true, new f62.bs((byte) 9)), j6.c.K1, mVar20, 0));
                    dVar7.invoke(mVar20, 6);
                    h9.bf bfVar29 = (h9.bf) mVar20;
                    if (z8) {
                        bfVar29.CD(477411488);
                        dVar8.invoke(mVar20, 6);
                    } else {
                        bfVar29.CD(1914860008);
                    }
                    bfVar29.Z(false);
                    ((h9.bf) mVar20).Z(true);
                } else {
                    ((h9.bf) mVar20).C4();
                }
                return b2Var;
            default:
                p69.b bVar8 = (p69.b) obj4;
                String str4 = (String) obj3;
                h9.m mVar21 = (h9.m) obj;
                if (g51.d.J9(mVar21, ((Integer) obj2).intValue())) {
                    g86.b0 b0Var = g86.b0.H;
                    if (!z && z8) {
                        z10 = true;
                    }
                    g86.w.C(str4, null, z10, null, g86.bp.CH, b0Var, null, null, null, 0, null, null, null, bVar8, mVar21, 221184, 0, 8138);
                } else {
                    ((h9.bf) mVar21).C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ mk(boolean z, p69.b bVar, e0.fl flVar, boolean z8) {
        this.CF = (byte) 14;
        this.CG = z;
        this.CJ = bVar;
        this.CK = flVar;
        this.CH = z8;
    }

    public /* synthetic */ mk(d07 d07Var, boolean z, boolean z8, p69.b bVar) {
        this.CF = (byte) 1;
        this.CK = d07Var;
        this.CG = z;
        this.CH = z8;
        this.CJ = bVar;
    }

    public /* synthetic */ mk(boolean z, i9.d dVar, p69.b bVar, boolean z8) {
        this.CF = (byte) 3;
        this.CG = z;
        this.CK = dVar;
        this.CJ = bVar;
        this.CH = z8;
    }

    public /* synthetic */ mk(Object obj, Object obj2, boolean z, boolean z8, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CG = z;
        this.CH = z8;
    }

    public /* synthetic */ mk(Object obj, boolean z, Object obj2, boolean z8, byte b) {
        this.CF = b;
        this.CJ = obj;
        this.CG = z;
        this.CK = obj2;
        this.CH = z8;
    }

    public /* synthetic */ mk(boolean z, Object obj, boolean z8, p51.d dVar, byte b) {
        this.CF = b;
        this.CG = z;
        this.CJ = obj;
        this.CH = z8;
        this.CK = dVar;
    }

    public /* synthetic */ mk(boolean z, boolean z8, Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = z8;
        this.CJ = obj;
        this.CK = obj2;
    }
}
