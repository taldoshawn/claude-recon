package d71;

import d54.ss;
import d98.cw5;
import f16.cq3;
import f16.cr8;
import f16.ct8;
import f16.dp7;
import f16.dq8;
import f16.v3;
import f16.w0;
import f33.dd1;
import f36.b48;
import f36.vw;
import f36.z8;
import f36.zf;
import j18.dv3;
import j18.x8;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d7 implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ d7(Object obj, Object obj2, boolean z, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = z;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    private final Object B(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z8;
        f4.d3 d3Var = (f4.d3) this.CH;
        h9.cj cjVar = d3Var.H;
        e2.s sVar = (e2.s) this.CJ;
        ((Integer) obj3).getClass();
        h9.bf bfVar = (h9.bf) ((h9.m) obj2);
        bfVar.CD(-2137546592);
        boolean z10 = bfVar.Q(m4.cm.N) == o6.r.CG;
        if (((e0.ds) cjVar.getValue()) != e0.ds.CF) {
            z = z10 ? false : true;
        }
        boolean zL = bfVar.L(d3Var);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            objBV = new b48(d3Var, (byte) 9);
            bfVar.CQ(objBV);
        }
        e0.fl flVarL = e0.t.L((p69.g) objBV, bfVar, 0);
        boolean zL2 = bfVar.L(flVarL) | bfVar.L(d3Var);
        Object objBV2 = bfVar.BV();
        if (zL2 || objBV2 == bsVar) {
            objBV2 = new f4.d2(flVarL, d3Var);
            bfVar.CQ(objBV2);
        }
        f4.d2 d2Var = (f4.d2) objBV2;
        e0.ds dsVar = (e0.ds) cjVar.getValue();
        if (this.CG) {
            z8 = d3Var.C.C() != 0.0f;
        }
        j6.w wVarQ = e0.t.Q(j6.s.CF, d2Var, dsVar, z8, z, null, sVar, 160);
        bfVar.Z(false);
        return wVarQ;
    }

    private final Object C(Object obj, Object obj2, Object obj3) {
        String strQ = (String) this.CH;
        i9.d dVar = (i9.d) this.CJ;
        e4.c0 c0Var = (e4.c0) obj;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (g51.d.J6(mVar, g51.d.F(mVar, c0Var, iIntValue, iIntValue))) {
            if (this.CG || strQ != null) {
                h9.bf bfVar = (h9.bf) mVar;
                bfVar.CD(1941912628);
                j6.m mVar2 = j6.c.CJ;
                j6.s sVar = j6.s.CF;
                g51.h.B(bfVar, e4.dn.M(((e4.c1) c0Var).C(sVar, 1.0f, true), g86.b6.H.C(bfVar), 0.0f, 2), e4.z.D(mVar2, false));
                if (strQ == null) {
                    strQ = d37.b5.Q(bfVar, -1613565748, R.string._0_resource_name_obfuscated_res_0x7f14115f, bfVar, false);
                } else {
                    bfVar.CD(-1613565996);
                    bfVar.Z(false);
                }
                j93.b3 b3Var = j93.b4.B;
                f04.f1.N(strQ, e4.h.P(sVar, 2), null, j93.b4.B(bfVar).B.D7(), j93.b4.B(bfVar).B.CG(), null, null, null, null, 1, 0, false, bfVar, 48, 6, 7116);
                bfVar.Z(true);
                bfVar.Z(false);
            } else {
                h9.bf bfVar2 = (h9.bf) mVar;
                bfVar2.CD(1942402087);
                bfVar2.Z(false);
            }
            dVar.invoke(mVar, 0);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0439  */
    /* JADX WARN: Code duplicated, block: B:126:0x043f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0441 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0443  */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object next;
        c72.h hVar;
        boolean z;
        String strB;
        String strBS;
        Object obj4;
        j6.w wVar;
        long jF;
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        boolean z8 = this.CG;
        p51.b2 b2Var = p51.b2.B;
        Object obj5 = this.CJ;
        Object obj6 = this.CH;
        Class cls = null;
        int i = 0;
        byte b44 = 0;
        switch (b) {
            case 0:
                nn nnVar = (nn) obj6;
                d69.fq fqVar = (d69.fq) obj5;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                    h9.j.J(nnVar, (p69.g) g51.r.C(bfVar, bfVar.L(nnVar), new d6(nnVar, (byte) 1)), bfVar);
                    g1.P(e4.q.B7(h14.hj.C(sVar, false, null, 3), 16.0f, 8.0f), (p69.b) g51.r.C(bfVar, bfVar.M(z8) | bfVar.L(fqVar), new b72.g(z8, (Object) fqVar, (byte) 10)), bfVar, 0);
                } else {
                    bfVar.C4();
                }
                return b2Var;
            case 1:
                String str = (String) obj6;
                g98.d dVar = (g98.d) obj5;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar2 = (h9.bf) mVar2;
                if (bfVar2.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    d72.lw.L(0, 0, 6, bfVar2, null, str);
                    d72.bf.N(z8, dVar, true, bfVar2, 384);
                } else {
                    bfVar2.C4();
                }
                return b2Var;
            case 2:
                Boolean bool = (Boolean) obj6;
                p69.g gVar = (p69.g) obj5;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) mVar3;
                if (bfVar3.C1((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    d74.bm.BL("Next session", bool, p52.v.T(null, Boolean.TRUE, Boolean.FALSE), new d45.c6((byte) 3, z8), gVar, null, false, bfVar3, 390, 96);
                } else {
                    bfVar3.C4();
                }
                return b2Var;
            case 3:
                String str2 = (String) obj6;
                h14.g6 g6Var = (h14.g6) obj5;
                h14.fw fwVar = (h14.fw) obj;
                h9.m mVar4 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar4, fwVar, mVar4)) {
                    h9.cs[] csVarArrD = e00.bc_.D(z8, mVar4);
                    h9.j.D((h9.cs[]) Arrays.copyOf(csVarArrD, csVarArrD.length), i9.k.G(846000120, new d77.c4(str2, fwVar, g6Var), mVar4), mVar4, 48);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
            case 4:
                String str3 = (String) obj6;
                j6.w wVar2 = (j6.w) obj5;
                p69.b bVar = (p69.b) obj;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar5, bVar, iIntValue4, iIntValue4);
                if (g51.d.J6(mVar5, iG5)) {
                    g86.cb.B(g98.d.F.DL, g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141668, new Object[]{str3}, mVar5), wVar2, !z8, false, g86.b6.H, null, null, null, null, z8 ? "" : null, null, false, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412bf, mVar5), bVar, mVar5, 196608, (iG5 << 12) & 57344, 7120);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return b2Var;
            case 5:
                n4.l lVar = (n4.l) obj6;
                p69.k kVar = (p69.k) obj5;
                e4.b7 b7Var = (e4.b7) obj;
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar6, b7Var, iIntValue5, iIntValue5);
                if (g51.d.J6(mVar6, iF)) {
                    j93.b3 b3Var = j93.b4.B;
                    long jBQ = j93.b4.B(mVar6).B.BQ();
                    n4.bs bsVar = j93.b4.D(mVar6).W.B.N;
                    j6.w wVarD = e32.pg.D(b7Var.B(sVar, j6.c.K2), mVar6, 0);
                    h9.bf bfVar4 = (h9.bf) mVar6;
                    h0.kt.D(lVar, n1.x.C(wVarD, false, (p69.g) g51.r.C(bfVar4, bfVar4.M(z8), new d52.bj((byte) 10, z8))), jBQ, null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, null, bsVar, bfVar4, 0, 0, 261112);
                    if (kVar != null) {
                        ss.S(12.0f, -957367538, bfVar4, bfVar4, sVar);
                        kVar.invoke(b7Var, bfVar4, Integer.valueOf(iF & 14));
                        h0.ct.B6(sVar, 4.0f, bfVar4, false);
                    } else {
                        ss.S(8.0f, -957213375, bfVar4, bfVar4, sVar);
                        bfVar4.Z(false);
                    }
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var;
            case 6:
                List list = (List) obj6;
                o6.r rVar = (o6.r) obj5;
                int iIntValue6 = ((Integer) obj).intValue();
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar7, g51.d.C(mVar7, iIntValue6, iIntValue7, iIntValue7))) {
                    e44.s.C((e65.cg) list.get(iIntValue6), this.CG, rVar, null, null, null, false, false, mVar7, 1600512, 160);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var;
            case 7:
                p69.g gVar2 = (p69.g) obj6;
                e74.b3 b3Var2 = (e74.b3) obj5;
                g86.f3 f3Var = (g86.f3) obj;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                int iF2 = g51.d.F(mVar8, f3Var, iIntValue8, iIntValue8);
                if (g51.d.J6(mVar8, iF2)) {
                    p51.k kVar2 = new p51.k(e74.b2.CF, new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140c34));
                    g35.h hVar2 = new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140c33);
                    e74.b2 b2Var2 = e74.b2.CG;
                    for (p51.k kVar3 : p52.v.T(kVar2, new p51.k(b2Var2, hVar2))) {
                        e74.b2 b2Var3 = (e74.b2) kVar3.CF;
                        int i24 = ((g35.h) kVar3.CG).B;
                        boolean z10 = true;
                        if (z8 != (b2Var3 == b2Var2)) {
                            z10 = false;
                        }
                        h9.bf bfVar5 = (h9.bf) mVar8;
                        g86.cl.Z(f3Var, z10, (p69.b) g51.r.C(bfVar5, bfVar5.J(b2Var3.ordinal()) | bfVar5.M(z10) | bfVar5.L(gVar2) | bfVar5.L(b3Var2), new d52.cn(z10, gVar2, b3Var2, b2Var3, (byte) 25)), null, null, null, i9.k.G(-438934339, new d37.dr(i24, (byte) 27), bfVar5), bfVar5, (iF2 & 14) | 1572864, 28);
                    }
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var;
            case 8:
                String str4 = (String) obj6;
                e77.c0 c0Var = (e77.c0) obj5;
                i99.gd gdVar = (i99.gd) obj;
                Long l = (Long) obj2;
                l.getClass();
                String str5 = (String) obj3;
                Iterator it = c72.h.MZ.iterator();
                do {
                    next = null;
                    if (it.hasNext()) {
                        next = it.next();
                    }
                    hVar = (c72.h) next;
                    if (hVar != null && str4 != null && !z8) {
                        c72.bb.D(c0Var.P, hVar, c72.c1.CH, str4.concat(str5), null, l, c0Var.Q, null, null, null, null, null, null, null, null, 16328);
                    }
                    return b2Var;
                } while (!((c72.h) next).CF.equals(gdVar.CF));
                hVar = (c72.h) next;
                if (hVar != null) {
                    c72.bb.D(c0Var.P, hVar, c72.c1.CH, str4.concat(str5), null, l, c0Var.Q, null, null, null, null, null, null, null, null, 16328);
                }
                return b2Var;
            case 9:
                j6.w wVar3 = (j6.w) obj6;
                i9.d dVar2 = (i9.d) obj5;
                j6.w wVar4 = (j6.w) obj;
                h9.m mVar9 = (h9.m) obj2;
                if (d54.dz.G((Integer) obj3, mVar9, wVar4, mVar9)) {
                    g51.h.B(mVar9, wVar3.TS(wVar4), e4.z.D(j6.c.CF, false));
                    h9.cs csVarB = cw5.B.B(Boolean.valueOf(z8));
                    h9.b7 b7Var2 = cw5.C;
                    h9.bf bfVar6 = (h9.bf) mVar9;
                    if (z8) {
                        bfVar6.CD(2105129529);
                        z = !((Boolean) bfVar6.Q(j93.cq.B)).booleanValue();
                        bfVar6.Z(false);
                    } else {
                        bfVar6.CD(834507196);
                        bfVar6.Z(false);
                        z = false;
                    }
                    h9.j.D(new h9.cs[]{csVarB, b7Var2.B(Boolean.valueOf(z))}, dVar2, mVar9, 0);
                    ((h9.bf) mVar9).Z(true);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var;
            case 10:
                dd1 dd1Var = (dd1) obj6;
                p80.n nVar = (p80.n) obj5;
                j6.w wVar5 = (j6.w) obj;
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                int iF3 = g51.d.F(mVar10, wVar5, iIntValue9, iIntValue9);
                if (g51.d.J6(mVar10, iF3)) {
                    f15.hx.G(dd1Var.C, wVar5, this.CG, dd1Var.D, nVar, mVar10, (iF3 << 3) & 112);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return b2Var;
            case 11:
                p69.b bVar2 = (p69.b) obj6;
                h9.c6 c6Var = (h9.c6) obj5;
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                h9.bf bfVar7 = (h9.bf) mVar11;
                if (bfVar7.C1((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    if (z8) {
                        bfVar7.CD(-385676552);
                        f15.hx.B(null, (p69.b) g51.r.C(bfVar7, false, new f09.z(c6Var, (byte) 10)), bfVar7, 6);
                    } else {
                        bfVar7.CD(928977789);
                    }
                    bfVar7.Z(false);
                    if (bVar2 != null) {
                        bfVar7.CD(-385673845);
                        f15.hx.J(null, bVar2, bfVar7, 0);
                    } else {
                        bfVar7.CD(929049213);
                    }
                    bfVar7.Z(false);
                } else {
                    bfVar7.C4();
                }
                return b2Var;
            case 12:
                m1.cc ccVar = (m1.cc) obj;
                m1.c6 c6Var2 = (m1.c6) obj2;
                o6.b bVar3 = (o6.b) obj3;
                int iIntValue11 = ((Number) ((p69.g) obj5).invoke(ccVar)).intValue() + ((e4.f2) obj6).D(ccVar) + ccVar.BX(h0.mn.C);
                int iB3 = z8 ? ((c6Var2.B3(Integer.MAX_VALUE) * 2) + c6Var2.B3(o6.b.M(bVar3.B))) / 3 : 0;
                boolean zG = o6.b.G(bVar3.B);
                long jC = bVar3.B;
                if (zG) {
                    int iL = o6.b.L(jC) - iIntValue11;
                    if (iL >= iB3) {
                        iB3 = iL;
                    }
                    jC = o6.b.C(jC, 0, 0, 0, iB3, 3);
                }
                m1.d2 d2VarBM = c6Var2.BM(jC);
                return ccVar.C7(d2VarBM.CF, d2VarBM.CG, p52.bb.CF, new e89.bp(d2VarBM, (byte) 16));
            case 13:
                f16.p6 p6Var = (f16.p6) obj6;
                j6.w wVar6 = (j6.w) obj5;
                String str6 = (String) obj;
                h9.m mVar12 = (h9.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                if (!g51.d.J6(mVar12, g51.d.F(mVar12, str6, iIntValue12, iIntValue12))) {
                    ((h9.bf) mVar12).C4();
                } else if (!z8 && p6Var.SZ() && p6Var.W4) {
                    h9.bf bfVar8 = (h9.bf) mVar12;
                    bfVar8.CD(-1029521671);
                    List list2 = (List) ((Map) p6Var.BP1.getValue()).get(str6);
                    if (list2 == null) {
                        bfVar8.CD(-1850400728);
                        bfVar8.Z(false);
                    } else {
                        bfVar8.CD(-1850400727);
                        int i39 = 1;
                        p69.g gVar3 = (p69.g) ((p70.m) g51.r.C(bfVar8, bfVar8.L(p6Var), new w0(i39, p6Var, cls, "", "3f6a7057aec2", i, b44)));
                        p69.g gVar4 = (p69.g) ((p70.m) g51.r.C(bfVar8, bfVar8.L(p6Var), new w0(i39, p6Var, cls, "", "cf975a1baeee", i, (byte) 1)));
                        int i100 = 2;
                        d72.p1.B1(list2, gVar3, gVar4, (p69.j) ((p70.m) g51.r.C(bfVar8, bfVar8.L(p6Var), new v3(i100, p6Var, cls, "", "333886c33d9d", i, (byte) 13))), (p69.j) ((p70.m) g51.r.C(bfVar8, bfVar8.L(p6Var), new v3(i100, p6Var, cls, "", "be1799b8b776", i, (byte) 14))), wVar6, null, bfVar8, 196608);
                        bfVar8.Z(false);
                    }
                    bfVar8.Z(false);
                } else {
                    h9.bf bfVar9 = (h9.bf) mVar12;
                    bfVar9.CD(-1850082078);
                    bfVar9.Z(false);
                }
                return b2Var;
            case 14:
                List listDJ = (List) obj6;
                h9.c6 c6Var3 = (h9.c6) obj5;
                h9.m mVar13 = (h9.m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                h9.bf bfVar10 = (h9.bf) mVar13;
                if (bfVar10.C1((iIntValue13 & 17) != 16, iIntValue13 & 1)) {
                    bfVar10.CD(1200940137);
                    if (!((Boolean) c6Var3.getValue()).booleanValue() && z8) {
                        listDJ = p52.b2.DJ(listDJ, 3);
                    }
                    Iterator it2 = listDJ.iterator();
                    while (it2.hasNext()) {
                        ct8.B((j18.b8) it2.next(), null, bfVar10, 0);
                    }
                    bfVar10.Z(false);
                    if (z8) {
                        bfVar10.CD(-1425457069);
                        boolean zBooleanValue = ((Boolean) c6Var3.getValue()).booleanValue();
                        int i101 = -1425248470;
                        int i102 = R.string._0_resource_name_obfuscated_res_0x7f142194;
                        if (zBooleanValue) {
                            i101 = -1425373431;
                            i102 = R.string._0_resource_name_obfuscated_res_0x7f142195;
                        }
                        String strQ = d37.b5.Q(bfVar10, i101, i102, bfVar10, false);
                        h13.n nVarL = h12.c.L(false, bfVar10, 1);
                        j93.b3 b3Var3 = j93.b4.B;
                        h12.r.L(null, strQ, (p69.b) g51.r.C(bfVar10, bfVar10.L(c6Var3), new cr8(c6Var3, (byte) 0)), e4.dn.H(sVar, 1.0f), false, false, null, null, 0, null, null, 0, h13.n.B39(nVarL, j93.b4.B(bfVar10).B.BW(), 0L, 0L, 0L, 0L, 0L, 62), null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar10, 3078, 0, 0, 134213616);
                        bfVar10.Z(false);
                    } else {
                        bfVar10.CD(-1424876191);
                        bfVar10.Z(false);
                    }
                } else {
                    bfVar10.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                c68.b1 b1Var = (c68.b1) obj6;
                p69.b bVar4 = (p69.b) obj5;
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                h9.bf bfVar11 = (h9.bf) mVar14;
                if (bfVar11.C1((iIntValue14 & 17) != 16, iIntValue14 & 1)) {
                    cq3.L((p69.b) g51.r.C(bfVar11, bfVar11.N(b1Var) | bfVar11.M(z8) | bfVar11.L(bVar4), new e71.ck((Object) b1Var, z8, (Object) bVar4, (byte) 13)), bfVar11, 0);
                } else {
                    bfVar11.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                dv3 dv3Var = (dv3) obj6;
                f16.p6 p6Var2 = (f16.p6) obj5;
                h9.m mVar15 = (h9.m) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                f41.ll llVar = f44.ll.B;
                h9.bf bfVar12 = (h9.bf) mVar15;
                if (bfVar12.C1((iIntValue15 & 17) != 16, iIntValue15 & 1)) {
                    String strC = dq8.C(dv3Var);
                    if (strC == null) {
                        bfVar12.CD(390574923);
                        strC = cq3.BN(dv3Var, bfVar12, 0);
                    } else {
                        bfVar12.CD(390574241);
                    }
                    bfVar12.Z(false);
                    if (z8) {
                        strC = f44.ll.BS(llVar, strC);
                    }
                    String strBK = k67.bc_.BK(strC, 1);
                    boolean zL = bfVar12.L(dv3Var) | bfVar12.M(z8);
                    Object objBV = bfVar12.BV();
                    if (zL) {
                        strB = dp7.B(dv3Var);
                        strBS = strB;
                        if (strB == null) {
                            strBS = null;
                        } else if (z8) {
                            strBS = f44.ll.BS(llVar, strB);
                        }
                        bfVar12.CQ(strBS);
                        obj4 = strBS;
                    } else {
                        obj4 = objBV;
                        if (objBV == h9.l.B) {
                            strB = dp7.B(dv3Var);
                            strBS = strB;
                            if (strB == null) {
                                strBS = null;
                            } else if (z8) {
                                strBS = f44.ll.BS(llVar, strB);
                            }
                            bfVar12.CQ(strBS);
                            obj4 = strBS;
                        }
                    }
                    cq3.H(strBK, (String) obj4, dp7.M(dv3Var), p6Var2.ZJ(), bfVar12, 0);
                } else {
                    bfVar12.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                int iIntValue16 = ((Integer) obj).intValue();
                ((Integer) obj3).intValue();
                h9.bf bfVar13 = (h9.bf) ((h9.m) obj2);
                bfVar13.CD(-1229846129);
                g92.t tVarCK = f36.jx.CK((String) ((List) obj6).get(iIntValue16), (x8) ((f19.dj) obj5).B.get(iIntValue16), z8, bfVar13, 0);
                bfVar13.Z(false);
                return tVarCK;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                n4.l lVar2 = (n4.l) obj6;
                p69.b bVar5 = (p69.b) obj5;
                n4.bs bsVar2 = (n4.bs) obj;
                h9.m mVar16 = (h9.m) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                int iF4 = g51.d.F(mVar16, bsVar2, iIntValue17, iIntValue17);
                if (g51.d.J6(mVar16, iF4)) {
                    h9.bf bfVar14 = (h9.bf) mVar16;
                    bfVar14.C8(-2103912817, lVar2.CG);
                    k51.l.K(lVar2, null, 0L, bsVar2, null, null, bfVar14, (iF4 << 9) & 7168, 54);
                    bfVar14.Z(false);
                    if (bVar5 != null) {
                        bfVar14.CD(-796692188);
                        f04.f1.G(this.CG, bVar5, null, null, bfVar14, 0, 12);
                        bfVar14.Z(false);
                    } else {
                        bfVar14.CD(-796614347);
                        bfVar14.Z(false);
                    }
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                f36.np npVar = (f36.np) obj6;
                h14.d9 d9Var = (h14.d9) obj5;
                h14.fw fwVar2 = (h14.fw) obj;
                h9.m mVar17 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar17, fwVar2, mVar17)) {
                    f36.mt.C(npVar, z8, i9.k.G(-1302523401, new f19.b6(d9Var, fwVar2, (byte) 1), mVar17), mVar17, 390);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                k12.f fVar = (k12.f) obj6;
                h07.n nVar2 = (h07.n) obj5;
                e4.b4 b4Var = (e4.b4) obj;
                h9.m mVar18 = (h9.m) obj2;
                if (b05.dg.V((Integer) obj3, mVar18, b4Var, mVar18)) {
                    float F = b4Var.F();
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140606, mVar18);
                    p69.b bVar6 = fVar != null ? (p69.b) fVar.CG : null;
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14071b, mVar18);
                    j93.b3 b3Var4 = j93.b4.B;
                    long j = j93.b4.B(mVar18).CM;
                    if (fVar == null || (wVar = (j6.w) fVar.CH) == null) {
                        wVar = sVar;
                    }
                    h01.bm.H(nVar2, this.CG, F, strS, bVar6, wVar, strS2, j, mVar18, 0);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return b2Var;
            case 21:
                dv3 dv3Var2 = (dv3) obj6;
                String str7 = (String) obj5;
                h9.m mVar19 = (h9.m) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                h9.bf bfVar15 = (h9.bf) mVar19;
                if (bfVar15.C1((iIntValue18 & 17) != 16, iIntValue18 & 1)) {
                    g51.h.B(bfVar15, sVar, e4.b5.B(e4.q.D, j6.c.K1, bfVar15, 0));
                    j18.dp7 dp7VarC5 = f07.bb.C5(dv3Var2);
                    if (dp7VarC5 == null) {
                        bfVar15.CD(487981228);
                    } else {
                        bfVar15.CD(487981229);
                        f07.bb.B9(dp7VarC5, this.CG, str7, dv3Var2.F(), bfVar15, 0);
                    }
                    bfVar15.Z(false);
                    j18.cp cpVar = dv3Var2.K4;
                    if (cpVar == null) {
                        bfVar15.CD(488087961);
                    } else {
                        bfVar15.CD(488087962);
                        f04.f2.B(cpVar, bfVar15, 0);
                    }
                    bfVar15.Z(false);
                    bfVar15.Z(true);
                } else {
                    bfVar15.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                j6.w wVar7 = (j6.w) obj6;
                p69.b bVar7 = (p69.b) obj5;
                e6.d dVar3 = (e6.d) obj;
                h9.m mVar20 = (h9.m) obj2;
                if (d55.fc.T((Integer) obj3, mVar20, dVar3, mVar20)) {
                    f27.n.Q(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14068b, mVar20), Boolean.valueOf(z8), bVar7, f27.bg.G, zf.F(dVar3).TS(wVar7), true, false, mVar20, 196608, 64);
                } else {
                    ((h9.bf) mVar20).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                k51.bz bzVar = (k51.bz) obj6;
                p69.b bVar8 = (p69.b) obj5;
                o6.h hVar3 = (o6.h) obj;
                h9.m mVar21 = (h9.m) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                if ((iIntValue19 & 6) == 0) {
                    iIntValue19 |= ((h9.bf) mVar21).H(hVar3.CF) ? 4 : 2;
                }
                if (g51.d.J6(mVar21, iIntValue19)) {
                    f31.j0.BM(this.CG, hVar3.CF, bzVar, (p69.b) g51.r.C(mVar21, false, new f31.cb((byte) 6)), bVar8, mVar21, ((iIntValue19 << 3) & 112) | 3072);
                } else {
                    ((h9.bf) mVar21).C4();
                }
                return b2Var;
            case 24:
                p69.j jVar = (p69.j) obj6;
                i9.d dVar4 = (i9.d) obj5;
                h9.m mVar22 = (h9.m) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                h9.bf bfVar16 = (h9.bf) mVar22;
                if (bfVar16.C1((iIntValue20 & 17) != 16, iIntValue20 & 1)) {
                    f36.v3.B(null, null, jVar, null, this.CG, null, null, null, false, i9.k.G(-75111876, new e28.s(dVar4, (byte) 6), bfVar16), bfVar16, 805309494, 480);
                } else {
                    bfVar16.C4();
                }
                return b2Var;
            case 25:
                z8 z8Var = (z8) obj6;
                String str8 = (String) obj5;
                e4.dg dgVar = (e4.dg) obj;
                h9.m mVar23 = (h9.m) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                int iF5 = g51.d.F(mVar23, dgVar, iIntValue21, iIntValue21);
                if (g51.d.J6(mVar23, iF5)) {
                    if (z8) {
                        h9.bf bfVar17 = (h9.bf) mVar23;
                        bfVar17.CD(854112202);
                        g98.d dVar5 = g98.d.F.LC;
                        j93.b3 b3Var5 = j93.b4.B;
                        long jM = j93.b4.B(bfVar17).B.M();
                        bfVar17.CD(1690127041);
                        String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403e3, bfVar17);
                        if (vw.D5(str8, bfVar17)) {
                            strS3 = null;
                        }
                        bfVar17.Z(false);
                        f04.f1.D(dgVar, dVar5, strS3, null, jM, null, bfVar17, iF5 & 14, 20);
                        bfVar17.Z(false);
                    } else {
                        h9.bf bfVar18 = (h9.bf) mVar23;
                        bfVar18.CD(854394209);
                        bfVar18.Z(false);
                    }
                    if (z8Var.C || z8) {
                        h9.bf bfVar19 = (h9.bf) mVar23;
                        bfVar19.CD(855069792);
                        j93.b3 b3Var6 = j93.b4.B;
                        n4.bs bsVar3 = j93.b4.D(bfVar19).W.B.N;
                        if (z8) {
                            bfVar19.CD(1690155723);
                            jF = j93.b4.B(bfVar19).B.M();
                        } else {
                            bfVar19.CD(1690157003);
                            e4.d3 d3Var = h01.c.B;
                            jF = h01.c.F(bfVar19);
                        }
                        bfVar19.Z(false);
                        h0.kt.C(str8, dgVar.C(sVar, 1.0f, false), jF, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bsVar3, bfVar19, 0, 24960, 110584);
                        bfVar19.Z(false);
                    } else {
                        h9.bf bfVar20 = (h9.bf) mVar23;
                        bfVar20.CD(854475274);
                        j93.b3 b3Var7 = j93.b4.B;
                        n4.bs bsVar4 = j93.b4.D(bfVar20).W.B.N;
                        e4.d3 d3Var2 = h01.c.B;
                        h02.b5.J(str8, dgVar.C(sVar, 1.0f, false), bsVar4, h01.c.B(bfVar20), 1, 2, null, true, false, null, null, bfVar20, 113467392, 0, 1600);
                        bfVar20.Z(false);
                    }
                } else {
                    ((h9.bf) mVar23).C4();
                }
                return b2Var;
            case 26:
                Integer num = (Integer) obj;
                int iIntValue22 = num.intValue();
                ((Integer) obj3).getClass();
                h9.bf bfVar21 = (h9.bf) ((h9.m) obj2);
                bfVar21.CD(-26820426);
                g92.t tVarCK2 = f36.jx.CK((String) ((List) obj6).get(iIntValue22), (x8) ((p69.g) obj5).invoke(num), z8, bfVar21, 0);
                bfVar21.Z(false);
                return tVarCK2;
            case 27:
                return B(obj, obj2, obj3);
            case 28:
                return C(obj, obj2, obj3);
            default:
                String str9 = (String) obj6;
                j93.b7 b7Var3 = (j93.b7) obj5;
                j6.w wVar8 = (j6.w) obj;
                h9.m mVar24 = (h9.m) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                int iF6 = g51.d.F(mVar24, wVar8, iIntValue23, iIntValue23);
                if (g51.d.J6(mVar24, iF6)) {
                    n4.bs bsVar5 = z8 ? b7Var3.N : b7Var3.P;
                    j93.b3 b3Var8 = j93.b4.B;
                    f44.fp.B1(3, 0, ((iF6 << 12) & 57344) | 3072, 32, j93.b4.B(mVar24).B.DR(), mVar24, wVar8, str9, bsVar5);
                } else {
                    ((h9.bf) mVar24).C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ d7(Object obj, boolean z, Object obj2, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = z;
        this.CJ = obj2;
    }

    public /* synthetic */ d7(boolean z, Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = obj;
        this.CJ = obj2;
    }
}
