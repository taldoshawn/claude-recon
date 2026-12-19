package d37;

import d54.w0;
import d55.m9;
import d72.lw;
import d72.lx;
import d72.lz;
import d72.m0;
import d72.m1;
import d72.nv;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cr implements p69.k {
    public final /* synthetic */ byte CF;

    public /* synthetic */ cr(m9 m9Var) {
        this.CF = (byte) 11;
    }

    /* JADX WARN: Code duplicated, block: B:209:0x063f  */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        String strQ;
        int i = 0;
        switch (this.CF) {
            case 0:
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                    d73.p.B1(d73.l.C5(3, bfVar, 6), k61.b9.B(bfVar), null, bfVar, 0);
                } else {
                    bfVar.C4();
                }
                return p51.b2.B;
            case 1:
                d51.bp bpVar = (d51.bp) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar2, bpVar, iIntValue2, iIntValue2);
                if (g51.d.J6(mVar2, iF)) {
                    b06.l.J(bpVar, null, mVar2, iF & 14);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return p51.b2.B;
            case 2:
                d51.bp bpVar2 = (d51.bp) obj;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                int iF2 = g51.d.F(mVar3, bpVar2, iIntValue3, iIntValue3);
                if (g51.d.J6(mVar3, iF2)) {
                    b96.b.L(bpVar2, null, null, mVar3, iF2 & 14);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return p51.b2.B;
            case 3:
                d51.bp bpVar3 = (d51.bp) obj;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                com.anthropic.claude.app.onboarding.f fVar = bpVar3.B;
                int iF3 = g51.d.F(mVar4, bpVar3, iIntValue4, iIntValue4);
                if (g51.d.J6(mVar4, iF3)) {
                    h9.c6 c6VarB7 = k56.b.B7(new Object[0], 1000L, mVar4, 48, 0);
                    h9.cf cfVar = g90.ck.B;
                    h9.bf bfVar2 = (h9.bf) mVar4;
                    Object objBV = bfVar2.BV();
                    if (objBV == h9.l.B) {
                        objBV = Integer.valueOf(cfVar.N());
                        bfVar2.CQ(objBV);
                    }
                    h9.dq dqVarB8 = k56.b.B8(cfVar.N() - ((Number) objBV).intValue(), bfVar2, 0, 2);
                    boolean zPH = fVar.PH();
                    p77.b bVar = (p70.m) g51.r.C(bfVar2, bfVar2.N(fVar), new c38.q(1, fVar, null, "", "87ed06649319", 0, (byte) 27));
                    boolean zM8 = fVar.M8();
                    if (fVar.K2.N.J()) {
                        z = true;
                    } else {
                        z = false;
                        if ((((Boolean) c6VarB7.getValue()).booleanValue() || ((Boolean) dqVarB8.getValue()).booleanValue()) && fVar.PH()) {
                            z = true;
                        }
                    }
                    l60.f.C(zPH, (p69.g) bVar, zM8, (i12.x) fVar.KG.getValue(), (p69.b) g51.r.C(bfVar2, g51.r.D(iF3, 4), new b72.h(bpVar3, (byte) 26)), null, z, bfVar2, 0);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return p51.b2.B;
            case 4:
                d51.bp bpVar4 = (d51.bp) obj;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                int iF4 = g51.d.F(mVar5, bpVar4, iIntValue5, iIntValue5);
                if (g51.d.J6(mVar5, iF4)) {
                    q69.c.H(bpVar4, mVar5, iF4 & 14);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return p51.b2.B;
            case 5:
                d51.bp bpVar5 = (d51.bp) obj;
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                int iF5 = g51.d.F(mVar6, bpVar5, iIntValue6, iIntValue6);
                if (g51.d.J6(mVar6, iF5)) {
                    j69.h.B(bpVar5, null, mVar6, iF5 & 14);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return p51.b2.B;
            case 6:
                d51.bp bpVar6 = (d51.bp) obj;
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                com.anthropic.claude.app.onboarding.f fVar2 = bpVar6.B;
                int iF6 = g51.d.F(mVar7, bpVar6, iIntValue7, iIntValue7);
                if (g51.d.J6(mVar7, iF6)) {
                    p69.g gVar = (p69.g) g51.r.C(mVar7, g51.r.D(iF6, 4), new b63.b(bpVar6, (byte) 25));
                    String str = (String) fVar2.L9.getValue();
                    if (p79.x.D1(str) && (str = fVar2.CH.G().F) == null) {
                        str = "";
                    }
                    d52.b2.B(gVar, null, str, fVar2.M8(), (p69.b) ((p70.m) g51.r.C(mVar7, ((h9.bf) mVar7).N(fVar2), new b70.b4(i, fVar2, null, "", "1295c331167c", 0, (byte) 25))), mVar7, 0);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return p51.b2.B;
            case 7:
                d51.bp bpVar7 = (d51.bp) obj;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                int iF7 = g51.d.F(mVar8, bpVar7, iIntValue8, iIntValue8);
                if (g51.d.J6(mVar8, iF7)) {
                    q67.f.N(bpVar7, null, mVar8, iF7 & 14);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return p51.b2.B;
            case 8:
                h9.m mVar9 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) mVar9;
                if (bfVar3.C1((iIntValue9 & 17) != 16, iIntValue9 & 1)) {
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141811, bfVar3);
                    j93.b3 b3Var = j93.b4.B;
                    n4.bs bsVar = j93.b4.D(bfVar3).W.B.R;
                    long jBQ = j93.b4.B(bfVar3).B.BQ();
                    j6.s sVar = j6.s.CF;
                    j6.w wVar = d51.cb.B;
                    h0.kt.C(strS, e4.q.B7(sVar, 24.0f, 4.0f), jBQ, null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, bsVar, bfVar3, 0, 0, 130040);
                } else {
                    bfVar3.C4();
                }
                return p51.b2.B;
            case 9:
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) mVar10;
                if (bfVar4.C1((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    b06.l.G(bfVar4, 0);
                } else {
                    bfVar4.C4();
                }
                return p51.b2.B;
            case 10:
                ((Integer) obj3).getClass();
                h9.bf bfVar5 = (h9.bf) ((h9.m) obj2);
                bfVar5.CD(-23667007);
                j6.s sVar2 = j6.s.CF;
                bfVar5.Z(false);
                return sVar2;
            case 11:
                ((Integer) obj3).intValue();
                h9.bf bfVar6 = (h9.bf) ((h9.m) obj2);
                bfVar6.CD(126392575);
                String strJ = m9.J((h50.h) obj, bfVar6);
                bfVar6.Z(false);
                return strJ;
            case 12:
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                h9.bf bfVar7 = (h9.bf) mVar11;
                if (bfVar7.C1((iIntValue11 & 17) != 16, iIntValue11 & 1)) {
                    q69.c.F(bfVar7, 0);
                } else {
                    bfVar7.C4();
                }
                return p51.b2.B;
            case 13:
                d64.dw dwVar = (d64.dw) obj;
                h9.m mVar12 = (h9.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                int iF8 = g51.d.F(mVar12, dwVar, iIntValue12, iIntValue12);
                if (g51.d.J6(mVar12, iF8)) {
                    j69.h.C(dwVar, null, mVar12, iF8 & 14);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return p51.b2.B;
            case 14:
                h9.m mVar13 = (h9.m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                h9.bf bfVar8 = (h9.bf) mVar13;
                if (bfVar8.C1((iIntValue13 & 17) != 16, iIntValue13 & 1)) {
                    h02.p.B(null, null, bfVar8, 0, 3);
                } else {
                    bfVar8.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                m1.cc ccVar = (m1.cc) obj;
                m1.c6 c6Var = (m1.c6) obj2;
                o6.b bVar2 = (o6.b) obj3;
                int iL = o6.b.L(bVar2.B);
                long jC = bVar2.B;
                if (iL <= 0) {
                    jC = o6.b.C(jC, 0, 0, 1, 1, 3);
                }
                m1.d2 d2VarBM = c6Var.BM(jC);
                return ccVar.C7(d2VarBM.CF, o6.c.H(bVar2.B, d2VarBM.CG), p52.bb.CF, new b62.c(d2VarBM, (byte) 11));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                h9.bf bfVar9 = (h9.bf) mVar14;
                if (bfVar9.C1((iIntValue14 & 17) != 16, iIntValue14 & 1)) {
                    h0.kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141301, bfVar9), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bfVar9, 0, 0, 262142);
                } else {
                    bfVar9.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h9.m mVar15 = (h9.m) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                h9.bf bfVar10 = (h9.bf) mVar15;
                if (bfVar10.C1((iIntValue15 & 17) != 16, iIntValue15 & 1)) {
                    h0.kt.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1402af, bfVar10), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bfVar10, 0, 0, 262142);
                } else {
                    bfVar10.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p69.b bVar3 = (p69.b) obj;
                h9.m mVar16 = (h9.m) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar16, bVar3, iIntValue16, iIntValue16);
                if (g51.d.J6(mVar16, iG5)) {
                    h9.bf bfVar11 = (h9.bf) mVar16;
                    g51.h.B(mVar16, k56.h7.C(j6.s.CF, (p69.g) g51.r.C(bfVar11, bfVar11.N((k56.h5) bfVar11.Q(k56.h7.F)), new k51.k1((byte) 26)), bfVar11, 6, 0), e4.z.D(j6.c.CF, false));
                    h14.f4.B.D(null, null, null, null, bVar3, mVar16, ((iG5 << 15) & 458752) | 1572864, 31);
                    ((h9.bf) mVar16).Z(true);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                j6.w wVar2 = (j6.w) obj;
                h9.m mVar17 = (h9.m) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                int iF9 = g51.d.F(mVar17, wVar2, iIntValue17, iIntValue17);
                if (g51.d.J6(mVar17, iF9)) {
                    h02.m.B(wVar2, null, 0L, false, false, mVar17, iF9 & 14, 30);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p52.bb bbVar = p52.bb.CF;
                m1.cc ccVar2 = (m1.cc) obj;
                m1.c6 c6Var2 = (m1.c6) obj2;
                o6.b bVar4 = (o6.b) obj3;
                boolean zG = o6.b.G(bVar4.B);
                long j = bVar4.B;
                if (!zG) {
                    return ccVar2.C7(o6.b.P(j), o6.b.N(j), bbVar, new d62.bc_((byte) 5));
                }
                int iM = o6.b.M(j) * 2;
                int iL2 = o6.b.L(j) * 2;
                if (!((iM >= 0) & (iL2 >= 0))) {
                    d2.fn.S("width(", iM, iL2, ") and height(", ") must be >= 0");
                }
                return ccVar2.C7(o6.b.M(j), o6.b.L(j), bbVar, new b62.c(c6Var2.BM(o6.c.K(iM, iM, iL2, iL2)), (byte) 12));
            case 21:
                m1.cc ccVar3 = (m1.cc) obj;
                m1.c6 c6Var3 = (m1.c6) obj2;
                o6.b bVar5 = (o6.b) obj3;
                boolean zG2 = o6.b.G(bVar5.B);
                long jC2 = bVar5.B;
                if (!zG2) {
                    jC2 = o6.b.C(jC2, 0, 0, 0, o6.b.N(jC2), 7);
                }
                m1.d2 d2VarBM2 = c6Var3.BM(jC2);
                return ccVar3.C7(d2VarBM2.CF, d2VarBM2.CG, p52.bb.CF, new b62.c(d2VarBM2, (byte) 13));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                m1.cc ccVar4 = (m1.cc) obj;
                m1.c6 c6Var4 = (m1.c6) obj2;
                o6.b bVar6 = (o6.b) obj3;
                float fL = o6.b.L(bVar6.B);
                float f = d72.bv.B;
                float fD9 = fL / ccVar4.D9(f);
                long j30 = bVar6.B;
                float fJ = p76.v.J(Math.min(fD9, o6.b.M(j30) / ccVar4.D9(d72.bv.G)), 0.4f, 1.0f);
                int iD = p72.c.D(o6.b.M(j30) / fJ);
                int iBX = ccVar4.BX(d72.bv.C + f + 0.0f);
                if (!((iD >= 0) & (iBX >= 0))) {
                    d2.fn.S("width(", iD, iBX, ") and height(", ") must be >= 0");
                }
                return ccVar4.C7(o6.b.M(j30), p72.c.D(ccVar4.D9(f) * fJ), p52.bb.CF, new w0(c6Var4.BM(o6.c.K(iD, iD, iBX, iBX)), fJ, (byte) 2));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((Integer) obj3).getClass();
                h9.bf bfVar12 = (h9.bf) ((h9.m) obj2);
                bfVar12.CD(-1838074804);
                int iOrdinal = ((c79.c2) obj).ordinal();
                int i24 = R.string._0_resource_name_obfuscated_res_0x7f1401b7;
                if (iOrdinal != 0) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1401b8;
                    if (iOrdinal != 1) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f1401ba;
                        if (iOrdinal != 2) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f1401b9;
                        }
                    }
                }
                String strS2 = g35.f.S(i24, bfVar12);
                bfVar12.Z(false);
                return strS2;
            case 24:
                m1 m1Var = (m1) obj;
                ((Integer) obj3).getClass();
                h9.bf bfVar13 = (h9.bf) ((h9.m) obj2);
                bfVar13.CD(1432006825);
                boolean zEquals = m1Var.equals(lx.CH);
                int i39 = -1090205077;
                int i100 = R.string._0_resource_name_obfuscated_res_0x7f1401bd;
                if (zEquals) {
                    strQ = b5.Q(bfVar13, i39, i100, bfVar13, false);
                } else if (m1Var instanceof lz) {
                    bfVar13.CD(-1090202020);
                    bfVar13.Z(false);
                    strQ = ((lz) m1Var).C;
                } else {
                    boolean zEquals2 = m1Var.equals(m0.CH);
                    i39 = -1090200531;
                    i100 = R.string._0_resource_name_obfuscated_res_0x7f1401be;
                    if (!zEquals2) {
                        throw b5.W(-1090206667, false, bfVar13);
                    }
                    strQ = b5.Q(bfVar13, i39, i100, bfVar13, false);
                }
                bfVar13.Z(false);
                return strQ;
            case 25:
                ((Integer) obj3).getClass();
                h9.bf bfVar14 = (h9.bf) ((h9.m) obj2);
                bfVar14.CD(401960671);
                int iOrdinal2 = ((d72.gc) obj).ordinal();
                int i101 = R.string._0_resource_name_obfuscated_res_0x7f14017d;
                if (iOrdinal2 != 0) {
                    i101 = R.string._0_resource_name_obfuscated_res_0x7f14017e;
                }
                String strS3 = g35.f.S(i101, bfVar14);
                bfVar14.Z(false);
                return strS3;
            case 26:
                int iIntValue18 = ((Integer) obj3).intValue();
                h9.bf bfVar15 = (h9.bf) ((h9.m) obj2);
                bfVar15.CD(95312507);
                n4.l lVarJ = h95.w.J((String) obj, null, null, null, bfVar15, iIntValue18 & 14, 14);
                bfVar15.Z(false);
                return lVarJ;
            case 27:
                h9.m mVar18 = (h9.m) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                h9.bf bfVar16 = (h9.bf) mVar18;
                if (bfVar16.C1((iIntValue19 & 17) != 16, iIntValue19 & 1)) {
                    i9.d dVar = nv.C;
                    if (dVar == null) {
                        dVar = new i9.d(988772468, new cr((byte) 28), false);
                        nv.C = dVar;
                    }
                    lw.X(false, dVar, bfVar16, 48, 1);
                } else {
                    bfVar16.C4();
                }
                return p51.b2.B;
            case 28:
                h9.m mVar19 = (h9.m) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                h9.bf bfVar17 = (h9.bf) mVar19;
                if (bfVar17.C1((iIntValue20 & 17) != 16, iIntValue20 & 1)) {
                    lw.G(bfVar17, 0);
                } else {
                    bfVar17.C4();
                }
                return p51.b2.B;
            default:
                m1.cc ccVar5 = (m1.cc) obj;
                o6.b bVar7 = (o6.b) obj3;
                long j60 = bVar7.B;
                m1.d2 d2VarBM3 = ((m1.c6) obj2).BM(o6.b.C(j60, 0, 0, 0, Math.max(o6.b.L(j60) - ccVar5.BX(96.0f), o6.b.L(bVar7.B) / 2), 3));
                return ccVar5.C7(d2VarBM3.CF, d2VarBM3.CG, p52.bb.CF, new b62.c(d2VarBM3, (byte) 20));
        }
    }

    public /* synthetic */ cr(byte b) {
        this.CF = b;
    }
}
