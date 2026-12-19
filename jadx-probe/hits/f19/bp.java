package f19;

import com.anthropic.claude.code.remote.bottomsheet.CodeRemoteBottomSheetDestination;
import d98.cg3;
import f15.r0;
import f16.bj2;
import f16.c69;
import f16.cx9;
import f16.db3;
import f16.db4;
import f16.lt;
import f16.p6;
import f16.rf;
import f33.bn2;
import f33.ph;
import f33.pj;
import f33.pk;
import f33.pl;
import f33.qj;
import f33.wn;
import f33.wp;
import f36.bb8;
import f36.n9;
import f36.nd;
import f36.rh;
import f36.rm;
import f36.vk;
import f36.vm;
import f36.zf;
import f44.lk;
import f44.ll;
import f44.ln;
import j18.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bp implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ bp(r rVar, p6 p6Var, h14.h3 h3Var) {
        this.CF = (byte) 1;
        this.CH = rVar;
        this.CG = p6Var;
        this.CJ = h3Var;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:88:0x036d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        j6.w wVarG;
        boolean z;
        boolean z8;
        byte b = this.CF;
        j6.w wVar = j6.s.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.CJ;
        Object obj5 = this.CH;
        Object obj6 = this.CG;
        int i = 0;
        byte b44 = 16;
        switch (b) {
            case 0:
                p6 p6Var = (p6) obj6;
                cz czVar = (cz) obj5;
                f52.g gVar = (f52.g) obj4;
                h14.fw fwVar = (h14.fw) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar, fwVar, iIntValue, iIntValue);
                if (g51.d.J6(mVar, iF)) {
                    h9.bf bfVar = (h9.bf) mVar;
                    h9.j.L(bfVar, b2Var, (p69.j) g51.r.C(bfVar, bfVar.L(p6Var), new lt(p6Var, (byte) 12)));
                    List list = (List) ((h9.cj) p6Var.Z3.CH).getValue();
                    if (list == null) {
                        list = p52.b9.CF;
                    }
                    f07.t.W(czVar, gVar, list, fwVar, null, bfVar, ((iF << 9) & 7168) | 64);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                p6 p6Var2 = (p6) obj6;
                h14.h3 h3Var = (h14.h3) obj4;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar2 = (h9.bf) ((h9.m) obj2);
                bfVar2.CD(1161576057);
                h14.d9 d9Var = (h14.d9) ((r) obj5).X5((CodeRemoteBottomSheetDestination.StepPage) obj, (p69.g) g51.r.C(bfVar2, bfVar2.L(p6Var2) | bfVar2.N(h3Var), new rf(p6Var2, h3Var, (byte) 7)), Boolean.TRUE, bfVar2, Integer.valueOf((iIntValue2 & 14) | 384));
                bfVar2.Z(false);
                return d9Var;
            case 2:
                h8 h8Var = (h8) obj6;
                q14.c cVar = (q14.c) obj5;
                h9.dq dqVar = (h9.dq) obj4;
                h14.fw fwVar2 = (h14.fw) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                int iF2 = g51.d.F(mVar2, fwVar2, iIntValue3, iIntValue3);
                if (g51.d.J6(mVar2, iF2)) {
                    f04.ds.BB((f33.dp) dqVar.getValue(), h8Var, cVar, null, fwVar2, null, mVar2, ((iF2 << 12) & 57344) | 3072);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 3:
                i9.d dVar = (i9.d) obj6;
                String str2 = (String) obj5;
                e4.cz czVar2 = (e4.cz) obj4;
                e4.b4 b4Var = (e4.b4) obj;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                long j = b4Var.C;
                if (g51.d.J6(mVar3, g51.d.F(mVar3, b4Var, iIntValue4, iIntValue4))) {
                    h9.bf bfVar3 = (h9.bf) mVar3;
                    o6.r rVar = (o6.r) bfVar3.Q(m4.cm.N);
                    o6.d dVar2 = (o6.d) bfVar3.Q(m4.cm.H);
                    dVar.invoke(Boolean.valueOf(f07.x.C8(str2, o6.b.H(j) ? dVar2.BX(e4.q.Q(czVar2, rVar)) + dVar2.BX(e4.q.R(czVar2, rVar)) + o6.b.M(j) : Integer.MAX_VALUE, bfVar3)), bfVar3, 0);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 4:
                pl plVar = (pl) obj6;
                pk pkVar = (pk) obj5;
                p69.b bVar = (p69.b) obj4;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) mVar4;
                if (bfVar4.C1((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    k9.d dVarB = g98.w.B(f07.b3.BB(plVar.D), bfVar4, 0);
                    String str3 = pkVar.B;
                    boolean z10 = pkVar.D;
                    p69.g gVar2 = (p69.g) g51.r.C(bfVar4, bfVar4.L(bVar), new e50.bd(bVar, b44));
                    String str4 = pkVar.C;
                    h12.r.Q(dVarB, str3, z10, gVar2, null, str4 != null ? new n4.l(str4) : null, null, pkVar.F, false, null, false, 0, null, bfVar4, 8, 0, 8016);
                } else {
                    bfVar4.C4();
                }
                return b2Var;
            case 5:
                pl plVar2 = (pl) obj6;
                p69.g gVar3 = (p69.g) obj5;
                Object obj7 = (p69.g) obj4;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                h9.bf bfVar5 = (h9.bf) mVar5;
                if (bfVar5.C1((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    bfVar5.CD(201825258);
                    Iterator it = plVar2.K.iterator();
                    while (it.hasNext()) {
                        f07.b3.C((ph) it.next(), gVar3, bfVar5, 0);
                    }
                    bfVar5.Z(false);
                    Object objS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412f9, bfVar5);
                    for (pj pjVar : plVar2.L) {
                        k9.d dVarB2 = g98.w.B(f07.b3.BB(pjVar.F), bfVar5, 0);
                        String str5 = pjVar.C;
                        p69.b bVar2 = (p69.b) g51.r.C(bfVar5, bfVar5.L(obj7) | bfVar5.N(pjVar), new bg(obj7, pjVar, (byte) 9));
                        j6.w wVarC = n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar5, bfVar5.N(pjVar) | bfVar5.L(objS), new bj2(pjVar, objS, (byte) 22)));
                        boolean z11 = pjVar.G;
                        ph phVarB38 = pjVar.B38();
                        if (phVarB38 == null || (str = phVarB38.C) == null) {
                            str = pjVar.D;
                        }
                        float f = h12.c.B;
                        boolean z12 = true;
                        if (pjVar.B38() == null) {
                            z12 = false;
                        }
                        h12.r.L(dVarB2, str5, bVar2, wVarC, z11, false, null, str, 0, null, null, 0, h12.c.L(z12, bfVar5, 0), null, 0L, i9.k.G(2066739676, new r0(pjVar, (byte) 24), bfVar5), null, false, null, null, null, null, null, null, null, false, null, bfVar5, 8, 196608, 0, 134180704);
                    }
                } else {
                    bfVar5.C4();
                }
                return b2Var;
            case 6:
                i9.d dVar3 = (i9.d) obj6;
                p69.b bVar3 = (p69.b) obj5;
                k51.bz bzVar = (k51.bz) obj4;
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                h9.bf bfVar6 = (h9.bf) mVar6;
                if (bfVar6.C1((iIntValue7 & 17) != 16, iIntValue7 & 1)) {
                    g51.h.B(bfVar6, e4.q.B8(d5.t.K(e4.dn.H(wVar, 1.0f), h12.c.D(bfVar6, 6), k3.k.C), 0.0f, 32.0f, 1), e4.b5.B(new e4.m(16.0f, true, new f62.bs((byte) 9)), j6.c.K2, bfVar6, 48));
                    int i24 = R.string._0_resource_name_obfuscated_res_0x7f1405d7;
                    if (bVar3 == null) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f140668;
                    }
                    String strS = g35.f.S(i24, bfVar6);
                    j93.b3 b3Var = j93.b4.B;
                    h0.kt.C(strS, null, j93.b4.B(bfVar6).B.BQ(), null, 0L, null, null, 0L, null, new o5.m(3), 0L, 0, false, 0, 0, null, j93.b4.D(bfVar6).W.B.N, bfVar6, 0, 0, 130042);
                    if (bVar3 != null) {
                        bfVar6.CD(1292389622);
                        if (bzVar == null) {
                            bfVar6.CD(1409450057);
                            bfVar6.Z(false);
                            wVarG = null;
                        } else {
                            bfVar6.CD(1409450058);
                            wVarG = k51.c0.G(wVar, bzVar, bfVar6, 6);
                            bfVar6.Z(false);
                        }
                        if (wVarG != null) {
                            wVar = wVarG;
                        }
                        f04.f1.G(false, bVar3, wVar, null, bfVar6, 6, 8);
                    } else {
                        bfVar6.CD(1409501394);
                    }
                    bfVar6.Z(false);
                    bfVar6.Z(true);
                    dVar3.invoke(bfVar6, 0);
                } else {
                    bfVar6.C4();
                }
                return b2Var;
            case 7:
                String str6 = (String) obj6;
                nd ndVar = (nd) obj5;
                f36.pj pjVar2 = (f36.pj) obj4;
                h14.fw fwVar3 = (h14.fw) obj;
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                int iF3 = g51.d.F(mVar7, fwVar3, iIntValue8, iIntValue8);
                if (g51.d.J6(mVar7, iF3)) {
                    nd n9Var = ndVar;
                    if (str6 != null) {
                        n9Var = new n9(ndVar, str6);
                    }
                    f36.jx.BF(n9Var, null, fwVar3, e4.dn.F(wVar, 1.0f), pjVar2.C, null, null, null, null, mVar7, ((iF3 << 6) & 896) | 35888, 480);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var;
            case 8:
                lk lkVar = (lk) obj6;
                bn2 bn2Var = (bn2) obj5;
                h9.dq dqVar2 = (h9.dq) obj4;
                h14.fw fwVar4 = (h14.fw) obj;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                int iF4 = g51.d.F(mVar8, fwVar4, iIntValue9, iIntValue9);
                if (g51.d.J6(mVar8, iF4)) {
                    if (lkVar == null) {
                        h9.bf bfVar7 = (h9.bf) mVar8;
                        bfVar7.CD(-271795941);
                        bfVar7.Z(false);
                    } else {
                        h9.bf bfVar8 = (h9.bf) mVar8;
                        bfVar8.CD(1099611046);
                        lkVar.B(bfVar8, 0);
                        bfVar8.Z(false);
                    }
                    f07.bb.B6((nd) dqVar2.getValue(), bn2Var, fwVar4, null, mVar8, (iF4 << 6) & 896);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return b2Var;
            case 9:
                String str7 = (String) obj6;
                List list2 = (List) obj5;
                f20.d dVar4 = (f20.d) obj4;
                h9.m mVar9 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                h9.bf bfVar9 = (h9.bf) mVar9;
                if (bfVar9.C1((iIntValue10 & 17) != 16, iIntValue10 & 1)) {
                    f07.x.B4(str7, com.anthropic.claude.code.remote.devices.c.B, null, i9.k.G(425284570, new fs(list2, dVar4, (byte) 13), bfVar9), bfVar9, 3120);
                } else {
                    bfVar9.C4();
                }
                return b2Var;
            case 10:
                String str8 = (String) obj6;
                p69.b bVar4 = (p69.b) obj5;
                h14.fw fwVar5 = (h14.fw) obj4;
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                h9.bf bfVar10 = (h9.bf) mVar10;
                if (bfVar10.C1((iIntValue11 & 17) != 16, iIntValue11 & 1)) {
                    com.anthropic.claude.code.remote.devices.c.P(0, bfVar10, e4.q.B5(wVar, fwVar5.B), str8, bVar4);
                } else {
                    bfVar10.C4();
                }
                return b2Var;
            case 11:
                f20.bf bfVar11 = (f20.bf) obj6;
                h9.c6 c6Var = (h9.c6) obj5;
                db4 db4Var = (db4) obj4;
                p69.b bVar5 = (p69.b) obj;
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar11, bVar5, iIntValue12, iIntValue12);
                if (g51.d.J6(mVar11, iG5)) {
                    h9.bf bfVar12 = (h9.bf) mVar11;
                    bfVar12.C8(-594787254, bfVar12.BK(bfVar11.B, bfVar11.D));
                    h03.bw.B(((Boolean) c6Var.getValue()).booleanValue(), bVar5, new hz(db4Var, (byte) 5), null, 0L, null, null, null, null, 0.0f, false, false, false, null, null, bfVar12, (iG5 << 3) & 112, 0, 131064);
                    bfVar12.Z(false);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return b2Var;
            case 12:
                h14.fw fwVar6 = (h14.fw) obj6;
                p69.b bVar6 = (p69.b) obj5;
                j6.w wVar2 = (j6.w) obj4;
                e6.d dVar5 = (e6.d) obj;
                h9.m mVar12 = (h9.m) obj2;
                if (d55.fc.T((Integer) obj3, mVar12, dVar5, mVar12)) {
                    g51.h.B(mVar12, e4.q.BB(e4.q.B5(zf.D(dVar5), fwVar6.B), 0.0f, 0.0f, 0.0f, 16.0f, 7), e4.z.D(j6.c.CF, false));
                    g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1404dc, mVar12), e4.dn.H(wVar2, 1.0f), false, null, null, g86.b3.H, null, null, null, 0, null, null, null, bVar6, mVar12, 196608, 0, 8156);
                    ((h9.bf) mVar12).Z(true);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return b2Var;
            case 13:
                f26.b bVar7 = (f26.b) obj6;
                p69.g gVar4 = (p69.g) obj5;
                h14.g6 g6Var = (h14.g6) obj4;
                h14.fw fwVar7 = (h14.fw) obj;
                h9.m mVar13 = (h9.m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                int iF5 = g51.d.F(mVar13, fwVar7, iIntValue13, iIntValue13);
                if (g51.d.J6(mVar13, iF5)) {
                    h9.bf bfVar13 = (h9.bf) mVar13;
                    f25.br.N(bVar7, (p69.g) g51.r.C(bfVar13, bfVar13.L(gVar4) | bfVar13.N(g6Var), new d93.g(gVar4, g6Var, (byte) 4)), fwVar7, bfVar13, (iF5 << 6) & 896);
                } else {
                    ((h9.bf) mVar13).C4();
                }
                return b2Var;
            case 14:
                f27.f fVar = (f27.f) obj6;
                f27.p pVar = (f27.p) obj5;
                g92.t tVar = (g92.t) obj4;
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                h9.bf bfVar14 = (h9.bf) mVar14;
                if (bfVar14.C1((iIntValue14 & 17) != 16, iIntValue14 & 1)) {
                    if (fVar == null) {
                        bfVar14.CD(541541888);
                    } else {
                        bfVar14.CD(541541889);
                        bb8.K(fVar.B, fVar.C, tVar, bfVar14, 0);
                    }
                    bfVar14.Z(false);
                    boolean z13 = pVar.B;
                    p69.b bVar8 = (p69.b) g51.r.C(bfVar14, bfVar14.L(pVar), new c69(pVar, (byte) 26));
                    if (tVar == null || fVar != null) {
                        tVar = null;
                    }
                    bb8.L(z13, bVar8, tVar, bfVar14, 0);
                } else {
                    bfVar14.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                qj qjVar = (qj) obj6;
                g92.t tVar2 = (g92.t) obj5;
                f27.b bVar9 = (f27.b) obj4;
                h9.m mVar15 = (h9.m) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                h9.bf bfVar15 = (h9.bf) mVar15;
                if (bfVar15.C1((iIntValue15 & 17) != 16, iIntValue15 & 1)) {
                    String name = qjVar.getName();
                    if (tVar2 == null || bVar9 == null) {
                        tVar2 = null;
                    }
                    f27.n.H(name, tVar2, bfVar15, 0);
                } else {
                    bfVar15.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                f27.r rVar2 = (f27.r) obj6;
                wn wnVar = (wn) obj5;
                p69.g gVar5 = (p69.g) obj4;
                h9.m mVar16 = (h9.m) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                h9.bf bfVar16 = (h9.bf) mVar16;
                if (bfVar16.C1((iIntValue16 & 17) != 16, iIntValue16 & 1)) {
                    f27.n.M(rVar2, wnVar.C, gVar5, bfVar16, 0);
                } else {
                    bfVar16.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                wp wpVar = (wp) obj6;
                String str9 = (String) obj5;
                String str10 = (String) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                h9.m mVar17 = (h9.m) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                int iG = g51.d.G(mVar17, zBooleanValue, iIntValue17, iIntValue17);
                if (g51.d.J6(mVar17, iG)) {
                    f36.r0.B1(wpVar.K3, str9, str10, zBooleanValue, mVar17, (iG << 9) & 7168);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                e4.cz czVar3 = (e4.cz) obj6;
                String str11 = (String) obj5;
                p69.b bVar10 = (p69.b) obj4;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                h9.m mVar18 = (h9.m) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                if (!g51.d.J6(mVar18, g51.d.G(mVar18, zBooleanValue2, iIntValue18, iIntValue18))) {
                    ((h9.bf) mVar18).C4();
                } else if (zBooleanValue2) {
                    h9.bf bfVar17 = (h9.bf) mVar18;
                    bfVar17.CD(24183873);
                    bfVar17.Z(false);
                } else {
                    h9.bf bfVar18 = (h9.bf) mVar18;
                    bfVar18.CD(23847523);
                    h12.r.C(384, 2, bfVar18, i9.k.G(-66894876, new cg3(str11, bVar10, (byte) 9), bfVar18), e4.q.BB(e4.q.B8(wVar, f31.jc.W(czVar3, bfVar18), 0.0f, 2), 0.0f, h12.c.H, 0.0f, 0.0f, 13), false);
                    bfVar18.Z(false);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                f31.dm dmVar = (f31.dm) obj6;
                e40.k kVar = (e40.k) obj5;
                p69.b bVar11 = (p69.b) obj4;
                h14.fw fwVar8 = (h14.fw) obj;
                h9.m mVar19 = (h9.m) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                int iF6 = g51.d.F(mVar19, fwVar8, iIntValue19, iIntValue19);
                if (g51.d.J6(mVar19, iF6)) {
                    f33.ft ftVar = dmVar.J;
                    h9.bf bfVar19 = (h9.bf) mVar19;
                    f31.j0.S((List) ftVar.J.getValue(), (List) ftVar.K.getValue(), dmVar.W(), ftVar.J(), dmVar.X.B2() == null, (p69.g) ((p70.m) g51.r.C(bfVar19, bfVar19.L(dmVar), new f31.cd(1, dmVar, null, "", "47affd93af49", 0, (byte) 20))), (p69.b) ((p70.m) g51.r.C(bfVar19, bfVar19.L(dmVar), new f31.cg(0, dmVar, null == true ? 1 : 0, "", "de7629f04184", null == true ? 1 : 0, (byte) 7))), kVar, fwVar8, bVar11, bfVar19, (iF6 << 24) & 234881024);
                } else {
                    ((h9.bf) mVar19).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                f31.dm dmVar2 = (f31.dm) obj6;
                j77.j jVar = (j77.j) obj5;
                p90.b8 b8Var = (p90.b8) obj4;
                j6.w wVar3 = (j6.w) obj;
                h9.m mVar20 = (h9.m) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                int iF7 = g51.d.F(mVar20, wVar3, iIntValue20, iIntValue20);
                if (g51.d.J6(mVar20, iF7)) {
                    boolean zBooleanValue3 = ((Boolean) dmVar2.BG.getValue()).booleanValue();
                    if (!p79.x.D1((String) dmVar2.W.getValue())) {
                        z = jVar.G() ? false : true;
                    }
                    h9.bf bfVar20 = (h9.bf) mVar20;
                    f31.j0.B0((iF7 << 12) & 57344, bfVar20, wVar3, (p69.b) g51.r.C(bfVar20, bfVar20.N(b8Var) | bfVar20.L(dmVar2), new f27.c2(b8Var, dmVar2, (byte) 8)), (p69.b) g51.r.C(bfVar20, bfVar20.L(dmVar2), new f31.bn(dmVar2, (byte) 6)), zBooleanValue3, z);
                } else {
                    ((h9.bf) mVar20).C4();
                }
                return b2Var;
            case 21:
                f31.bd bdVar = (f31.bd) obj6;
                p69.b bVar12 = (p69.b) obj5;
                p69.b bVar13 = (p69.b) obj4;
                j6.w wVar4 = (j6.w) obj;
                h9.m mVar21 = (h9.m) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                int iF8 = g51.d.F(mVar21, wVar4, iIntValue21, iIntValue21);
                if (g51.d.J6(mVar21, iF8)) {
                    f31.j0.B7(bdVar, bVar12, bVar13, wVar4, mVar21, ((iF8 << 9) & 7168) | 384);
                } else {
                    ((h9.bf) mVar21).C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ArrayList arrayList = (ArrayList) obj6;
                Integer num = (Integer) obj5;
                p69.g gVar6 = (p69.g) obj4;
                h9.m mVar22 = (h9.m) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                h9.bf bfVar21 = (h9.bf) mVar22;
                if (bfVar21.C1((iIntValue22 & 17) != 16, iIntValue22 & 1)) {
                    int size = arrayList.size();
                    int i39 = 0;
                    while (i39 < size) {
                        Object obj8 = arrayList.get(i39);
                        i39++;
                        int i100 = i + 1;
                        if (i < 0) {
                            p52.v.B3();
                            throw null;
                        }
                        String str12 = (String) obj8;
                        if (num != null) {
                            z8 = true;
                            if (i != num.intValue()) {
                                z8 = false;
                            }
                        } else {
                            z8 = false;
                        }
                        h12.r.P(str12, (p69.b) g51.r.C(bfVar21, bfVar21.L(gVar6) | bfVar21.J(i), new e34.d(gVar6, i, (byte) 7)), z8, e4.dn.H(wVar, 1.0f), null, null, null, false, null, 0, null, null, h15.n.G(bfVar21).B39(), null, null, null, null, null, null, bfVar21, 3072, 0, 520176);
                        i = i100;
                    }
                } else {
                    bfVar21.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                List list3 = (List) obj6;
                h9.c6 c6Var2 = (h9.c6) obj5;
                f36.c8 c8Var = (f36.c8) obj4;
                e6.d dVar6 = (e6.d) obj;
                h9.m mVar23 = (h9.m) obj2;
                if (d55.fc.T((Integer) obj3, mVar23, dVar6, mVar23)) {
                    h9.bf bfVar22 = (h9.bf) mVar23;
                    rh.BV(0, 0, 16, bfVar22, zf.D(dVar6).TS(k61.cn.B(c8Var.C.J(f36.c7.CH), c8Var.L)), g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f140a77, new Object[]{Integer.valueOf(list3.size())}, mVar23), (p69.b) g51.r.C(bfVar22, bfVar22.L(c6Var2), new f31.fd(c6Var2, (byte) 24)), ((Boolean) c6Var2.getValue()).booleanValue());
                } else {
                    ((h9.bf) mVar23).C4();
                }
                return b2Var;
            case 24:
                f0.b8 b8Var2 = (f0.b8) obj6;
                List list4 = (List) obj5;
                String str13 = (String) obj4;
                int iIntValue23 = ((Integer) obj).intValue();
                h9.m mVar24 = (h9.m) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                int iC = g51.d.C(mVar24, iIntValue23, iIntValue24, iIntValue24);
                if (g51.d.J6(mVar24, iC)) {
                    rh.CF(b8Var2, iIntValue23, (x8) list4.get(iIntValue23), str13, null, null, null, mVar24, (iC << 3) & 112, 112);
                } else {
                    ((h9.bf) mVar24).C4();
                }
                return b2Var;
            case 25:
                rm rmVar = (rm) obj6;
                b16.b9 b9Var = ((f0.d) obj5).G;
                p69.k kVar2 = (p69.k) obj4;
                h9.m mVar25 = (h9.m) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                h9.bf bfVar23 = (h9.bf) mVar25;
                if (bfVar23.C1((iIntValue25 & 17) != 16, iIntValue25 & 1)) {
                    p69.b bVar14 = rmVar != null ? (p69.b) rmVar.B.invoke(Integer.valueOf(((h9.cf) b9Var.CH).N())) : null;
                    if (bVar14 == null) {
                        bfVar23.CD(-2098625234);
                    } else {
                        bfVar23.CD(-2098625233);
                        bb8.B3(((Boolean) rmVar.C.invoke(Integer.valueOf(((h9.cf) b9Var.CH).N()))).booleanValue(), bVar14, (g92.t) kVar2.invoke(Integer.valueOf(((h9.cf) b9Var.CH).N()), bfVar23, 0), bfVar23, 0, 0);
                    }
                    bfVar23.Z(false);
                    h23.b2.D(null, ((h9.cf) b9Var.CH).N(), bfVar23, 0, 1);
                } else {
                    bfVar23.C4();
                }
                return b2Var;
            case 26:
                vm vmVar = (vm) obj6;
                h0.jh jhVar = (h0.jh) obj5;
                p69.b bVar15 = (p69.b) obj4;
                ((Boolean) obj).getClass();
                h9.m mVar26 = (h9.m) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                h9.bf bfVar24 = (h9.bf) mVar26;
                if (bfVar24.C1((iIntValue26 & 17) != 16, iIntValue26 & 1)) {
                    f36.h5.C(((vk) vmVar).B, jhVar, bVar15, bfVar24, 0);
                } else {
                    bfVar24.C4();
                }
                return b2Var;
            case 27:
                ln lnVar = (ln) obj6;
                p69.k kVar3 = (p69.k) obj5;
                p69.g gVar7 = (p69.g) obj4;
                h9.m mVar27 = (h9.m) obj2;
                int iIntValue27 = ((Integer) obj3).intValue();
                h9.bf bfVar25 = (h9.bf) mVar27;
                if (bfVar25.C1((iIntValue27 & 17) != 16, iIntValue27 & 1)) {
                    ll.W(null, null, i9.k.G(1145320418, new db3((Object) lnVar, (Object) kVar3, (Object) gVar7, (byte) 23), bfVar25), bfVar25, 384);
                } else {
                    bfVar25.C4();
                }
                return b2Var;
            case 28:
                p83.j jVar2 = (p83.j) obj6;
                h9.c6 c6Var3 = (h9.c6) obj5;
                p69.b bVar16 = (p69.b) obj4;
                h14.fw fwVar9 = (h14.fw) obj;
                h9.m mVar28 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar28, fwVar9, mVar28)) {
                    ll.W(null, null, i9.k.G(1285547153, new q((Object) jVar2, c6Var3, (Object) fwVar9, (Object) bVar16, (byte) 20), mVar28), mVar28, 384);
                } else {
                    ((h9.bf) mVar28).C4();
                }
                return b2Var;
            default:
                List<String> list5 = (List) obj5;
                p69.g gVar8 = (p69.g) obj4;
                ((Integer) obj3).getClass();
                h9.bf bfVar26 = (h9.bf) ((h9.m) obj2);
                bfVar26.CD(111318176);
                ((i9.d) obj6).invoke(bfVar26, 0);
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(list5, 10));
                for (String str14 : list5) {
                    p69.b bVar17 = (p69.b) g51.r.C(bfVar26, bfVar26.L(gVar8) | bfVar26.L(str14), new cx9(gVar8, str14, (byte) 8));
                    String strF0 = p79.x.F0(str14, '/', str14);
                    String strF5 = p79.x.F5(str14, '/', "");
                    if (strF5.length() == 0) {
                        strF5 = null;
                    }
                    arrayList2.add(new h03.bg(strF0, null, false, null, false, str14, null, null, 0, strF5, false, null, 1, 0, null, null, bVar17, 4062174));
                }
                bfVar26.Z(false);
                return arrayList2;
        }
    }

    public /* synthetic */ bp(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }
}
