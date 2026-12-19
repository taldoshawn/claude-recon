package f16;

import java.util.ArrayList;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bm2 implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ bm2(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    /* JADX WARN: Code duplicated, block: B:234:0x0770  */
    /* JADX WARN: Code duplicated, block: B:248:0x07aa  */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String strQ;
        boolean zEquals;
        boolean zEquals2;
        byte b = this.CF;
        Object obj4 = this.CG;
        int i = 0;
        int i24 = 0;
        String strT = null;
        int i39 = 0;
        switch (b) {
            case 0:
                df1 df1Var = (df1) obj4;
                List list = (List) obj;
                List list2 = (List) obj2;
                f33.pw pwVar = ((g92.c) obj3) == g92.c.CF ? f33.pw.CK : f33.pw.CL;
                f33.rx rxVar = df1Var.LF;
                ArrayList arrayListCZ = p52.b2.CZ(list, list2);
                ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListCZ, 10));
                int size = arrayListCZ.size();
                while (i < size) {
                    Object obj5 = arrayListCZ.get(i);
                    i++;
                    arrayList.add(((g25.v) obj5).B);
                }
                f33.rx.B(rxVar, pwVar, arrayList, 0, 12);
                return p51.b2.B;
            case 1:
                f34.sv svVar = (f34.sv) obj4;
                f34.sv svVar2 = (f34.sv) obj;
                ((Integer) obj3).intValue();
                h9.bf bfVar = (h9.bf) ((h9.m) obj2);
                bfVar.CD(369011886);
                g98.d dVarCP = f36.vw.CP(svVar2);
                String strB = f34.rj.B(svVar2, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1406d2, bfVar), null);
                if (svVar2 instanceof f34.ss) {
                    bfVar.CD(-1687472637);
                    strQ = g35.f.S(f36.vw.CN(((f34.ss) svVar2).B.B), bfVar);
                    bfVar.Z(false);
                } else {
                    strQ = d37.b5.Q(bfVar, -1687470151, R.string._0_resource_name_obfuscated_res_0x7f1407cf, bfVar, false);
                }
                c63 c63Var = new c63(dVarCP, strB, strQ, svVar2.equals(svVar));
                bfVar.Z(false);
                return c63Var;
            case 2:
                c19 c19Var = (c19) obj4;
                c18 c18Var = (c18) obj;
                ((Integer) obj3).intValue();
                h9.bf bfVar2 = (h9.bf) ((h9.m) obj2);
                bfVar2.CD(-750897644);
                String strC1 = c56.C1(c18Var, bfVar2);
                String str = c18Var != null ? c18Var.B : null;
                c18 c18Var2 = c19Var.C;
                String str2 = c18Var2 != null ? c18Var2.B : null;
                if (str == null) {
                    zEquals = true;
                    if (str2 != null) {
                        zEquals = false;
                    }
                } else if (str2 != null) {
                    zEquals = str.equals(str2);
                } else {
                    zEquals = false;
                }
                c63 c63Var2 = new c63(null, strC1, null, zEquals);
                bfVar2.Z(false);
                return c63Var2;
            case 3:
                c55 c55Var = (c55) obj4;
                c54 c54Var = (c54) obj;
                ((Integer) obj3).getClass();
                h9.bf bfVar3 = (h9.bf) ((h9.m) obj2);
                bfVar3.CD(32006674);
                String strQ2 = c54Var != null ? c54Var.C : null;
                if (strQ2 == null) {
                    strQ2 = d37.b5.Q(bfVar3, -1174242292, R.string._0_resource_name_obfuscated_res_0x7f140ecb, bfVar3, false);
                } else {
                    bfVar3.CD(-1174242788);
                    bfVar3.Z(false);
                }
                if (c54Var == null) {
                    bfVar3.CD(-2041667902);
                    String str3 = c55Var.D;
                    if (str3 == null) {
                        bfVar3.CD(-2041667903);
                        bfVar3.Z(false);
                    } else {
                        bfVar3.CD(-2041667902);
                        strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140ecc, new Object[]{str3}, bfVar3);
                        bfVar3.Z(false);
                    }
                    bfVar3.Z(false);
                } else {
                    bfVar3.CD(-2041591674);
                    bfVar3.Z(false);
                }
                String str4 = c54Var != null ? c54Var.B : null;
                c54 c54Var2 = c55Var.C;
                String str5 = c54Var2 != null ? c54Var2.B : null;
                if (str4 == null) {
                    zEquals2 = true;
                    if (str5 != null) {
                        zEquals2 = false;
                    }
                } else if (str5 != null) {
                    zEquals2 = str4.equals(str5);
                } else {
                    zEquals2 = false;
                }
                c63 c63Var3 = new c63(null, strQ2, strT, zEquals2);
                bfVar3.Z(false);
                return c63Var3;
            case 4:
                f33.b60 b60Var = (f33.b60) obj4;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) mVar;
                if (bfVar4.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140edf, bfVar4);
                    f34.lf lfVarB = b60Var.B();
                    boolean z = false;
                    if (lfVarB != null && lfVarB.B) {
                        z = true;
                    }
                    h12.r.Q(null, strS, !z, (p69.g) g51.r.C(bfVar4, bfVar4.L(b60Var), new ls(b60Var, (byte) 13)), e4.dn.H(j6.s.CF, 1.0f), null, null, false, false, null, false, 0, null, bfVar4, 24582, 0, 8160);
                } else {
                    bfVar4.C4();
                }
                return p51.b2.B;
            case 5:
                g16.b2 b2Var = (g16.b2) obj4;
                f34.dd ddVar = (f34.dd) b2Var.G(f34.dd.class, null);
                d98.g2 g2Var = (d98.g2) b2Var.J(d98.g2.class, null);
                g66.bg bgVar = (g66.bg) b2Var.G(g66.bg.class, null);
                p51.p pVarD = p51.j.D(new fs(b2Var, (byte) 9));
                g12.b bVar = (g12.b) b2Var.G(g12.b.class, null);
                return new f43.r((f43.g) b2Var.J(f43.g.class, null), (p90.b8) obj, (c68.b1) b2Var.G(c68.b1.class, null), new tg(ddVar, g2Var, bgVar, (byte) 24), (p69.b) obj2, (p69.b) obj3, new tg(bVar, pVarD, (k64.n) b2Var.G(k64.n.class, null), (byte) 25), bVar);
            case 6:
                e89.wq wqVar = (e89.wq) obj4;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar5 = (h9.bf) mVar2;
                if (bfVar5.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    f36.vw.BD(wqVar.B, bfVar5, 0);
                } else {
                    bfVar5.C4();
                }
                return p51.b2.B;
            case 7:
                k55.s sVar = (k55.s) obj4;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                h9.bf bfVar6 = (h9.bf) mVar3;
                if (bfVar6.C1((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    String strS2 = g35.f.S(sVar.CF, bfVar6);
                    j93.b3 b3Var = j93.b4.B;
                    h01.bq.R(strS2, null, j93.b4.B(bfVar6).B.BQ(), null, ct8.B, bfVar6, 24576, 10);
                } else {
                    bfVar6.C4();
                }
                return p51.b2.B;
            case 8:
                f33.rx rxVar2 = (f33.rx) obj4;
                List list3 = (List) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                rxVar2.getClass();
                f33.rx.B(rxVar2, ((f33.rd) obj).ordinal() != 0 ? f33.pw.CJ : f33.pw.CH, list3, iIntValue4, 8);
                return p51.b2.B;
            case 9:
                j18.x2 x2Var = (j18.x2) obj4;
                e4.dg dgVar = (e4.dg) obj;
                h9.m mVar4 = (h9.m) obj2;
                if (d55.fc.S((Integer) obj3, mVar4, dgVar, mVar4)) {
                    g51.h.B(mVar4, dgVar.C(j6.s.CF, 1.0f, true), e4.b5.B(e4.q.D, j6.c.K1, mVar4, 0));
                    h9.bf bfVar7 = (h9.bf) mVar4;
                    String strL = f44.b5.L((f44.f3) bfVar7.Q(f44.f4.B), x2Var.K0.size(), false, mVar4, 4);
                    j93.b3 b3Var2 = j93.b4.B;
                    h0.kt.C(strL, null, j93.b4.B(mVar4).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar4).W.B.N, mVar4, 0, 0, 131066);
                    f44.b5.J(x2Var.K0, true, null, null, null, mVar4, 48, 28);
                    bfVar7.Z(true);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return p51.b2.B;
            case 10:
                f44.k5 k5Var = (f44.k5) obj4;
                h14.fw fwVar = (h14.fw) obj;
                h9.m mVar5 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar5, fwVar, mVar5)) {
                    f44.l0.B(k5Var, e4.q.D(0.0f, 0.0f, 0.0f, fwVar.C, 7), e4.dn.H(j6.s.CF, 1.0f), null, false, false, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, mVar5, 24968, 0, 0, 2097128);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return p51.b2.B;
            case 11:
                j12.f fVar = (j12.f) obj4;
                h14.fw fwVar2 = (h14.fw) obj;
                h9.m mVar6 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar6, fwVar2, mVar6)) {
                    f36.vw.BT(fVar, e4.q.B5(j6.s.CF, fwVar2.C()), mVar6, 0);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return p51.b2.B;
            case 12:
                f34.jt jtVar = (f34.jt) obj4;
                g86.f3 f3Var = (g86.f3) obj;
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar7, f3Var, iIntValue5, iIntValue5);
                if (g51.d.J6(mVar7, iF)) {
                    boolean z8 = !jtVar.C();
                    h9.bf bfVar8 = (h9.bf) mVar7;
                    p69.b bVar2 = (p69.b) g51.r.C(bfVar8, bfVar8.L(jtVar), new f19.dq(jtVar, (byte) 1));
                    i9.d dVar = f08.b.B;
                    if (dVar == null) {
                        dVar = new i9.d(-2095925057, new f19.g((byte) 10), false);
                        f08.b.B = dVar;
                    }
                    int i100 = (iF & 14) | 1572864;
                    g86.cl.Z(f3Var, z8, bVar2, null, null, null, dVar, bfVar8, i100, 28);
                    boolean zC = jtVar.C();
                    p69.b bVar3 = (p69.b) g51.r.C(bfVar8, bfVar8.L(jtVar), new f19.dq(jtVar, (byte) 2));
                    i9.d dVar2 = f08.b.C;
                    if (dVar2 == null) {
                        dVar2 = new i9.d(-1621682968, new f19.g((byte) 11), false);
                        f08.b.C = dVar2;
                    }
                    g86.cl.Z(f3Var, zC, bVar3, null, null, null, dVar2, bfVar8, i100, 28);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return p51.b2.B;
            case 13:
                f19.h8 h8Var = (f19.h8) obj4;
                g86.f3 f3Var2 = (g86.f3) obj;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                int iF2 = g51.d.F(mVar8, f3Var2, iIntValue6, iIntValue6);
                if (g51.d.J6(mVar8, iF2)) {
                    for (f19.h9 h9Var : f19.h9.CK) {
                        boolean z10 = false;
                        if (((f19.h9) h8Var.B.getValue()) == h9Var) {
                            z10 = true;
                        }
                        h9.bf bfVar9 = (h9.bf) mVar8;
                        g86.cl.Z(f3Var2, z10, (p69.b) g51.r.C(bfVar9, bfVar9.L(h8Var) | bfVar9.J(h9Var.ordinal()), new f19.bg(h8Var, h9Var, (byte) 22)), null, null, null, i9.k.G(-1563852179, new f15.r0(h9Var, (byte) 26), bfVar9), bfVar9, (iF2 & 14) | 1572864, 28);
                    }
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return p51.b2.B;
            case 14:
                f33.c39 c39Var = (f33.c39) obj4;
                h9.m mVar9 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                h9.bf bfVar10 = (h9.bf) mVar9;
                if (bfVar10.C1((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    for (Object obj6 : c39Var.C) {
                        i39++;
                        if (i24 < 0) {
                            p52.v.B3();
                            throw null;
                        }
                        f33.c38 c38Var = (f33.c38) obj6;
                        int iR = p52.v.R(c39Var.C);
                        int i101 = 1;
                        if (iR != 0) {
                            i101 = 2;
                            if (i24 != 0) {
                                i101 = 3;
                                if (i24 == iR) {
                                    i101 = 4;
                                }
                            }
                        }
                        f04.ds.R(c38Var, i101, bfVar10, 0);
                        i24 = i39;
                    }
                } else {
                    bfVar10.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                f33.c38 c38Var2 = (f33.c38) obj4;
                e4.dg dgVar2 = (e4.dg) obj;
                h9.m mVar10 = (h9.m) obj2;
                if (d55.fc.S((Integer) obj3, mVar10, dgVar2, mVar10)) {
                    g51.h.B(mVar10, dgVar2.C(j6.s.CF, 1.0f, true), e4.b5.B(e4.q.D, j6.c.K1, mVar10, 0));
                    String str6 = c38Var2.B;
                    j93.b3 b3Var3 = j93.b4.B;
                    h0.kt.C(str6, null, j93.b4.B(mVar10).D4, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, j93.b4.D(mVar10).W.B.R, mVar10, 0, 24960, 110586);
                    String str7 = c38Var2.D;
                    if (str7 == null) {
                        str7 = c38Var2.C;
                    }
                    h0.kt.C(str7, null, j93.b4.B(mVar10).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(mVar10).W.B.N, mVar10, 0, 0, 131066);
                    ((h9.bf) mVar10).Z(true);
                    g98.j.D(g98.d.F.D6, null, null, null, j93.b4.B(mVar10).D4, mVar10, 48, 12);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                f33.c43 c43Var = (f33.c43) obj4;
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                h9.bf bfVar11 = (h9.bf) mVar11;
                if (bfVar11.C1((iIntValue8 & 17) != 16, iIntValue8 & 1)) {
                    h12.r.G(0, 2, bfVar11, null, c43Var.D8());
                } else {
                    bfVar11.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                f19.hc hcVar = (f19.hc) obj4;
                h13.p pVar = (h13.p) obj;
                h9.m mVar12 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                int iF3 = g51.d.F(mVar12, pVar, iIntValue9, iIntValue9);
                if (g51.d.J6(mVar12, iF3)) {
                    f04.f0.X(g98.d.F.HW, hcVar.B, pVar, hcVar.F, null, null, 0, hcVar.D, null, null, i9.k.G(1992830037, new f15.r0(hcVar, (byte) 27), mVar12), mVar12, (iF3 << 6) & 896, 6, 880);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                f19.hj hjVar = (f19.hj) obj4;
                h13.p pVar2 = (h13.p) obj;
                h9.m mVar13 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                int iF4 = g51.d.F(mVar13, pVar2, iIntValue10, iIntValue10);
                if (g51.d.J6(mVar13, iF4)) {
                    f04.f0.Z(hjVar.B, hjVar.C, hjVar.D, null, pVar2, hjVar.F, mVar13, ((iF4 << 12) & 57344) | 3072);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                f19.hk hkVar = (f19.hk) obj4;
                h13.p pVar3 = (h13.p) obj;
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                int iF5 = g51.d.F(mVar14, pVar3, iIntValue11, iIntValue11);
                if (g51.d.J6(mVar14, iF5)) {
                    f04.f0.X(g98.d.F.FN, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412e6, mVar14), pVar3, hkVar.C, null, g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140824, new Object[]{String.valueOf(((Number) hkVar.B.invoke()).intValue())}, mVar14), 0, null, null, null, null, mVar14, (iF5 << 6) & 896, 0, 2000);
                } else {
                    ((h9.bf) mVar14).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                f19.hh hhVar = (f19.hh) obj4;
                h13.p pVar4 = (h13.p) obj;
                h9.m mVar15 = (h9.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                int iF6 = g51.d.F(mVar15, pVar4, iIntValue12, iIntValue12);
                if (g51.d.J6(mVar15, iF6)) {
                    f04.f0.Q(hhVar, pVar4, mVar15, (iF6 << 3) & 112);
                } else {
                    ((h9.bf) mVar15).C4();
                }
                return p51.b2.B;
            case 21:
                f36.k3 k3Var = (f36.k3) obj4;
                h13.p pVar5 = (h13.p) obj;
                h9.m mVar16 = (h9.m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                int iF7 = g51.d.F(mVar16, pVar5, iIntValue13, iIntValue13);
                if (g51.d.J6(mVar16, iF7)) {
                    f04.f0.L(k3Var, pVar5, mVar16, (iF7 << 3) & 112);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                f19.hg hgVar = (f19.hg) obj4;
                h13.p pVar6 = (h13.p) obj;
                h9.m mVar17 = (h9.m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                int iF8 = g51.d.F(mVar17, pVar6, iIntValue14, iIntValue14);
                if (g51.d.J6(mVar17, iF8)) {
                    f04.f0.N(hgVar, pVar6, mVar17, (iF8 << 3) & 112);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                f33.c61 c61Var = (f33.c61) obj4;
                h14.fw fwVar3 = (h14.fw) obj;
                h9.m mVar18 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar18, fwVar3, mVar18)) {
                    f33.c60 c60Var = (f33.c60) c61Var;
                    f36.rh.B1(c60Var.B, c60Var.C, c60Var.D, fwVar3.B, e4.q.BB(e4.dn.F(j6.s.CF, 1.0f), 0.0f, 0.0f, 0.0f, fwVar3.C, 7), null, mVar18, 0, 32);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return p51.b2.B;
            case 24:
                j18.cp cpVar = (j18.cp) obj4;
                h9.m mVar19 = (h9.m) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                h9.bf bfVar12 = (h9.bf) mVar19;
                if (bfVar12.C1((iIntValue15 & 17) != 16, iIntValue15 & 1)) {
                    f04.f2.B(cpVar, bfVar12, 0);
                } else {
                    bfVar12.C4();
                }
                return p51.b2.B;
            case 25:
                ((Integer) obj3).getClass();
                h9.bf bfVar13 = (h9.bf) ((h9.m) obj2);
                bfVar13.CD(2124311419);
                List list4 = (List) ((d45.cq) obj4).invoke(bfVar13, 0);
                bfVar13.Z(false);
                return list4;
            case 26:
                f27.bd bdVar = (f27.bd) obj4;
                h9.m mVar20 = (h9.m) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                h9.bf bfVar14 = (h9.bf) mVar20;
                if (bfVar14.C1((iIntValue16 & 17) != 16, iIntValue16 & 1)) {
                    f27.n.S(e4.dn.B8(e4.q.B8(e4.dn.H(j6.s.CF, 1.0f), 0.0f, 32.0f, 1), null, 3), bdVar.H, bfVar14, 48);
                } else {
                    bfVar14.C4();
                }
                return p51.b2.B;
            case 27:
                g98.d dVar3 = (g98.d) obj4;
                h9.m mVar21 = (h9.m) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                h9.bf bfVar15 = (h9.bf) mVar21;
                if (bfVar15.C1((iIntValue17 & 17) != 16, iIntValue17 & 1)) {
                    g98.l lVar = g98.l.CM;
                    j93.b3 b3Var4 = j93.b4.B;
                    g98.j.D(dVar3, null, null, lVar, j93.b4.B(bfVar15).D4, bfVar15, 3120, 4);
                } else {
                    bfVar15.C4();
                }
                return p51.b2.B;
            case 28:
                f19.q qVar = (f19.q) obj4;
                h9.m mVar22 = (h9.m) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                h9.bf bfVar16 = (h9.bf) mVar22;
                if (bfVar16.C1((iIntValue18 & 17) != 16, iIntValue18 & 1)) {
                    h03.bw.F(qVar, bfVar16, 0);
                } else {
                    bfVar16.C4();
                }
                return p51.b2.B;
            default:
                f36.m mVar23 = (f36.m) obj4;
                j6.w wVar = (j6.w) obj;
                h9.m mVar24 = (h9.m) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                int iF9 = g51.d.F(mVar24, wVar, iIntValue19, iIntValue19);
                if (g51.d.J6(mVar24, iF9)) {
                    k84.hh hhVar2 = mVar23.D;
                    k84.br brVar = mVar23.C;
                    h9.bf bfVar17 = (h9.bf) mVar24;
                    p69.b bVar4 = (p69.b) g51.r.C(bfVar17, bfVar17.L(mVar23), new f36.l(mVar23, (byte) 1));
                    p69.g gVar = (p69.g) g51.r.C(bfVar17, bfVar17.L(mVar23), new f33.c83(mVar23, (byte) 8));
                    int i102 = k84.br.N;
                    k84.bk.C(hhVar2, bVar4, brVar, wVar, null, null, null, gVar, bfVar17, ((iF9 << 9) & 7168) | 512, 112);
                } else {
                    ((h9.bf) mVar24).C4();
                }
                return p51.b2.B;
        }
    }
}
