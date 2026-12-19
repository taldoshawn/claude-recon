package d71;

import f15.tp;
import f16.c25;
import f16.c38;
import f33.cw0;
import f36.b68;
import f36.x5;
import j84.b38;
import java.util.ArrayList;
import java.util.Iterator;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l6 implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ l6(int i, Object obj, byte b) {
        this.CF = b;
        this.CG = i;
        this.CH = obj;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        byte b = 2;
        switch (this.CF) {
            case 0:
                b2 b2Var = (b2) this.CH;
                int i = this.CG;
                p69.b bVar = (p69.b) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar, bVar, iIntValue, iIntValue);
                if (g51.d.J6(mVar, iG5)) {
                    h9.bf bfVar = (h9.bf) mVar;
                    h14.f4.B.H(null, null, null, false, (p69.b) g51.r.C(bfVar, g51.r.D(iG5, 4) | bfVar.L(b2Var) | bfVar.J(i), new d37.k0(bVar, b2Var, i, b)), bfVar, 196608, 15);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return p51.b2.B;
            case 1:
                i9.d dVar = (i9.d) this.CH;
                int i24 = this.CG;
                Object obj4 = (e6.d) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((h9.bf) mVar2).L(obj4) ? 4 : 2;
                }
                h9.bf bfVar2 = (h9.bf) mVar2;
                if (bfVar2.C1((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    dVar.invoke(obj4, Integer.valueOf(i24), bfVar2, Integer.valueOf(iIntValue2 & 14));
                } else {
                    bfVar2.C4();
                }
                return p51.b2.B;
            case 2:
                p52.bb bbVar = p52.bb.CF;
                int i39 = this.CG;
                e19.x xVar = (e19.x) this.CH;
                m1.cc ccVar = (m1.cc) obj;
                m1.d2 d2VarBM = ((m1.c6) obj2).BM(o6.b.C(((o6.b) obj3).B, 0, 0, 0, 0, 11));
                int i100 = d2VarBM.CG;
                if (i39 == Integer.MAX_VALUE) {
                    return ccVar.C7(d2VarBM.CF, i100, bbVar, new e89.bp(d2VarBM, (byte) 0));
                }
                int iK = p76.v.K(((Number) xVar.invoke()).intValue(), 0, i39);
                int i101 = (i39 - i100) / 2;
                if (i101 < 0) {
                    i101 = 0;
                }
                if ((i39 - i101) - i100 < iK && (i101 = (i39 - iK) - i100) < 0) {
                    i101 = 0;
                }
                return ccVar.C7(d2VarBM.CF, Math.max(i39, i100 + i101 + iK), bbVar, new d51.bw(d2VarBM, i101, (byte) 12));
            case 3:
                int i102 = this.CG;
                e89.fk fkVar = (e89.fk) this.CH;
                j6.w wVar = (j6.w) obj;
                h9.m mVar3 = (h9.m) obj2;
                if (d54.dz.G((Integer) obj3, mVar3, wVar, mVar3)) {
                    f36.fw.Q(e4.q.B5(wVar, tp.B), i102 == 1, !((Boolean) fkVar.P.invoke()).booleanValue(), mVar3, 0);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return p51.b2.B;
            case 4:
                int i103 = this.CG;
                c25 c25Var = (c25) this.CH;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) mVar4;
                if (bfVar3.C1((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    g51.h.B(bfVar3, e4.q.BB(j6.s.CF, 0.0f, i103 != 0 ? c38.N : 0.0f, 0.0f, 0.0f, 13), e4.z.D(j6.c.CF, false));
                    h0.ct.B1(0, c25Var.C, bfVar3, true);
                } else {
                    bfVar3.C4();
                }
                return p51.b2.B;
            case 5:
                int i104 = this.CG;
                j18.q qVar = (j18.q) this.CH;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) mVar5;
                if (bfVar4.C1((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    f04.ds.T(i104 > 0, i9.k.G(1619555121, new f15.r0(qVar, (byte) 19), bfVar4), bfVar4, 48, 0);
                } else {
                    bfVar4.C4();
                }
                return p51.b2.B;
            case 6:
                f19.h4 h4Var = (f19.h4) this.CH;
                int i105 = this.CG;
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                h9.bf bfVar5 = (h9.bf) mVar6;
                if (bfVar5.C1((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    h12.r.G(0, 0, bfVar5, e4.q.BB(j6.s.CF, 0.0f, i105 > 0 ? (h12.c.H * 2.0f) + 0.0f : 0.0f, 0.0f, 0.0f, 13), g35.f.S(h4Var.C, bfVar5));
                } else {
                    bfVar5.C4();
                }
                return p51.b2.B;
            case 7:
                d5.dl dlVar = (d5.dl) this.CH;
                int i106 = this.CG;
                e4.cz czVar = (e4.cz) obj;
                h9.m mVar7 = (h9.m) obj2;
                if (d26.g.G((Integer) obj3, mVar7, czVar, mVar7)) {
                    byte b44 = 23;
                    g51.h.B(mVar7, d5.t.B7(e4.q.B5(e4.dn.F(j6.s.CF, 1.0f), czVar), dlVar, false, null, false, 14), e4.b5.B(new e4.m(16.0f, false, new b05.d2(j6.c.JZ, b44)), j6.c.K2, mVar7, 48));
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f6d, mVar7);
                    int iX = d2.fn.X(i106);
                    int i107 = R.string._0_resource_name_obfuscated_res_0x7f140d7e;
                    if (iX != 0) {
                        i107 = R.string._0_resource_name_obfuscated_res_0x7f140d7d;
                        if (iX != 2) {
                            i107 = R.string._0_resource_name_obfuscated_res_0x7f140d7f;
                        }
                    }
                    String strS2 = g35.f.S(i107, mVar7);
                    i9.d dVar2 = f36.fw.K;
                    if (dVar2 == null) {
                        dVar2 = new i9.d(1625858531, new f20.bn(b44), false);
                        f36.fw.K = dVar2;
                    }
                    f36.fw.Z(strS, strS2, null, 0L, dVar2, mVar7, 24576, 12);
                    g94.g.C(false, null, mVar7, 6, 2);
                    ((h9.bf) mVar7).Z(true);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return p51.b2.B;
            case 8:
                cw0 cw0Var = (cw0) this.CH;
                int i108 = this.CG;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                h9.bf bfVar6 = (h9.bf) mVar8;
                if (bfVar6.C1((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    j6.l lVar = j6.c.JZ;
                    e4.m mVar9 = new e4.m(k67.bc_.J(4, bfVar6), true, new f62.bs((byte) 9));
                    j6.s sVar = j6.s.CF;
                    g51.h.B(bfVar6, sVar, e4.dc.B(mVar9, lVar, bfVar6, 48));
                    f08.b.B(cw0Var.K1, i108, 0, bfVar6, null);
                    String strB7 = b68.B7(cw0Var, bfVar6);
                    j93.b3 b3Var = j93.b4.B;
                    h0.kt.C(strB7, n1.x.B(sVar, (p69.g) g51.r.C(bfVar6, false, new x5((byte) 10))), j93.b4.B(bfVar6).B.BQ(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, j93.b4.D(bfVar6).W.B.R, bfVar6, 0, 24576, 114680);
                    bfVar6.Z(true);
                } else {
                    bfVar6.C4();
                }
                return p51.b2.B;
            case 9:
                j46.b4 b4Var = (j46.b4) this.CH;
                int i109 = this.CG;
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                h9.bf bfVar7 = (h9.bf) mVar10;
                if (bfVar7.C1((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    i12.x xVarP0 = b4Var.P0();
                    if (xVarP0 == null || (str = (String) b4Var.JX.getValue()) == null) {
                        p99.d.B3("Required value was null.");
                        return null;
                    }
                    i93.h.L(xVarP0, str, g35.f.S(i109, bfVar7), null, bfVar7, 0, 8);
                } else {
                    bfVar7.C4();
                }
                return p51.b2.B;
            case 10:
                j51.l lVar2 = (j51.l) this.CH;
                int i110 = this.CG;
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                h9.bf bfVar8 = (h9.bf) mVar11;
                if (bfVar8.C1((iIntValue8 & 17) != 16, iIntValue8 & 1)) {
                    h12.r.G(0, 0, bfVar8, e4.q.BB(j6.s.CF, 0.0f, i110 > 0 ? h12.c.H : 0.0f, 0.0f, 0.0f, 13), g35.f.S(lVar2.JX.CF, bfVar8));
                } else {
                    bfVar8.C4();
                }
                return p51.b2.B;
            case 11:
                d51.t tVar = (d51.t) this.CH;
                int i111 = this.CG;
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                tVar.invoke(new j83.b3(i111), (String) obj, bool, (String) obj3);
                return p51.b2.B;
            case 12:
                b38 b38Var = (b38) this.CH;
                m1.cc ccVar2 = (m1.cc) obj;
                m1.c6 c6Var = (m1.c6) obj2;
                o6.b bVar2 = (o6.b) obj3;
                b38Var.D[this.CG] = o6.b.M(bVar2.B);
                long j = bVar2.B;
                int iM = o6.b.M(j);
                boolean zBP = ccVar2.BP();
                ArrayList arrayList = b38Var.C;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i112 = 0;
                while (i112 < size) {
                    Object obj5 = arrayList.get(i112);
                    i112++;
                    o6.q qVar2 = (o6.q) ((h9.c6) obj5).getValue();
                    if (qVar2 != null) {
                        arrayList2.add(qVar2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                int i113 = 0;
                while (i113 < size2) {
                    Object obj6 = arrayList2.get(i113);
                    i113++;
                    if (((int) (((o6.q) obj6).B >> 32)) == iM) {
                        arrayList3.add(obj6);
                    }
                }
                Iterator it = arrayList3.iterator();
                Integer numValueOf = null;
                if (it.hasNext()) {
                    numValueOf = Integer.valueOf((int) (((o6.q) it.next()).B & 4294967295L));
                    while (it.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf((int) (((o6.q) it.next()).B & 4294967295L));
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                }
                int iMax = Math.max(((h9.cf) b38Var.B.get(zBP ? 1 : 0)).N(), numValueOf != null ? numValueOf.intValue() : 0);
                long j30 = bVar2.B;
                m1.d2 d2VarBM2 = c6Var.BM(o6.b.C(j30, 0, 0, p76.v.K(iMax, o6.b.N(j30), o6.b.L(j)), 0, 11));
                return ccVar2.C7(d2VarBM2.CF, d2VarBM2.CG, p52.bb.CF, new i98.p(d2VarBM2, (byte) 28));
            case 13:
                p25.x xVar2 = (p25.x) this.CH;
                int i114 = this.CG;
                ((Integer) obj).intValue();
                h9.m mVar12 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                h9.bf bfVar9 = (h9.bf) mVar12;
                if (bfVar9.C1((iIntValue9 & 17) != 16, iIntValue9 & 1)) {
                    xVar2.B(i114, bfVar9, 0);
                } else {
                    bfVar9.C4();
                }
                return p51.b2.B;
            default:
                int i115 = this.CG;
                d3.g gVar = (d3.g) this.CH;
                m1.d2 d2VarBM3 = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                return ((m1.cc) obj).C7(d2VarBM3.CF, m90.jk.C5(Math.min(i115, d2VarBM3.CG), d2VarBM3.CG, ((Number) gVar.G()).floatValue()), p52.bb.CF, new k67.bn(d2VarBM3, (byte) 9));
        }
    }

    public /* synthetic */ l6(Object obj, int i, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = i;
    }
}
