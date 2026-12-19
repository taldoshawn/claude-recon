package d71;

import com.anthropic.claude.code.remote.state.ProjectFormPage;
import d98.b50;
import d98.c30;
import f16.bx7;
import f16.c38;
import f16.c75;
import f16.c83;
import f33.b93;
import f33.b94;
import f33.b95;
import f33.b96;
import f33.b97;
import f33.b98;
import f33.bb3;
import f88.tp;
import i97.v8;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lk implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    public /* synthetic */ lk(i98.d1 d1Var, boolean z, String str, boolean z8, String str2, String str3, boolean z10) {
        this.CK = d1Var;
        this.CG = z;
        this.CL = str;
        this.CH = z8;
        this.CM = str2;
        this.CN = str3;
        this.CJ = z10;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:152:0x040d  */
    /* JADX WARN: Code duplicated, block: B:253:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:287:0x08ac  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        j6.w wVarTS;
        boolean z;
        f75.q qVarCR;
        f88.k7 k7VarF;
        boolean zBooleanValue;
        boolean z8;
        String strG;
        float f;
        boolean z10;
        long jB41;
        h9.bf bfVar;
        h9.bf bfVar2;
        h9.bf bfVar3;
        int i;
        int i24;
        String strK;
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        boolean z11 = this.CH;
        boolean z12 = this.CJ;
        boolean z13 = this.CG;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CN;
        Object obj4 = this.CM;
        Object obj5 = this.CL;
        Object obj6 = this.CK;
        byte b44 = 0;
        byte b56 = 0;
        byte b78 = 1;
        switch (b) {
            case 0:
                h14.gw gwVar = (h14.gw) obj6;
                r5 r5Var = (r5) obj5;
                j6.w wVar = (j6.w) obj4;
                n6 n6Var = (n6) obj3;
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    h14.gw gwVar2 = h14.gw.CG;
                    boolean z14 = this.CG;
                    if (gwVar != gwVar2 || z14) {
                        h9.bf bfVar4 = (h9.bf) mVar;
                        bfVar4.CD(1810772915);
                        bfVar4.Z(false);
                    } else {
                        h9.bf bfVar5 = (h9.bf) mVar;
                        bfVar5.CD(1810772192);
                        h14.g1 g1Var = h14.g1.B;
                        float fN = h14.g1.N(bfVar5);
                        bfVar5.Z(false);
                        b44 = fN;
                    }
                    h14.g1 g1Var2 = h14.g1.B;
                    long jL = h14.g1.L(mVar);
                    if (r5Var != null) {
                        r5Var.M.setValue(new o6.h(b44));
                        wVarTS = wVar.TS(r5Var.R);
                        if (wVarTS == null) {
                            wVarTS = wVar;
                        }
                    } else {
                        wVarTS = wVar;
                    }
                    g1.V(jL, wVarTS, this.CH, z14, this.CJ, n6Var, mVar, 0, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                d98.mm mmVar = (d98.mm) obj6;
                p70.b2 b2Var2 = (p70.b2) obj5;
                Collection collection = (Collection) obj4;
                f60.dq dqVar = (f60.dq) obj3;
                boolean zSW = mmVar.RZ().SW();
                d98.ms.M(mmVar, (f88.k2) obj, (Set) obj2);
                if (z13 && !zSW && !z11) {
                    b50 b50Var = mmVar.NH;
                    if (!b50Var.BC && b50Var.BP == null) {
                        tp tpVar = (tp) p52.b2.CD(collection);
                        Long l = null;
                        if (tpVar != null && (k7VarF = tpVar.F()) != null) {
                            l = k7VarF.KG;
                        }
                        c30 c30VarXW = mmVar.XW(l);
                        mmVar.Z3 = c30VarXW;
                        e92.hh hhVarTJ = mmVar.TJ();
                        if ((hhVarTJ != null ? hhVarTJ.B38() : null) == f88.kx.CG) {
                            mmVar.XV.setValue(Boolean.TRUE);
                        }
                        z = mmVar.XT(c30VarXW);
                    }
                }
                b2Var2.CF = z;
                if (z12 && !z13) {
                    mmVar.PM.setValue(null);
                    if (d98.cz.CC(mmVar) && d98.cz.C6(mmVar, ((f60.f0) dqVar).B, false) && ((qVarCR = mmVar.PX.Q().CF.F().CR()) == null || !((Boolean) ((h9.cj) qVarCR.CG).getValue()).booleanValue())) {
                        e92.br brVar = mmVar.PW;
                        String str = brVar.G;
                        e59.h hVar = brVar.F;
                        if (!((Boolean) brVar.P.getValue()).booleanValue() && !hVar.B3(str)) {
                            brVar.N.setValue(Boolean.FALSE);
                            brVar.T.setValue(Boolean.TRUE);
                            if (hVar.K.remove(new k32.bp(str))) {
                                hVar.BT.C(b2Var);
                            }
                            Map mapSingletonMap = Collections.singletonMap("started|new_chats", p52.b2.C9(p52.b2.CW(hVar.BZ(), str), "|", null, null, null, 62));
                            mapSingletonMap.getClass();
                            if (!mapSingletonMap.isEmpty()) {
                                hVar.J(mapSingletonMap, p52.b9.CF);
                            }
                        }
                    }
                }
                return b2Var;
            case 2:
                e65.bn bnVar = (e65.bn) obj6;
                k15.p pVar = (k15.p) obj5;
                String str2 = (String) obj3;
                j6.w wVar2 = (j6.w) obj4;
                h9.m mVar2 = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar6 = (h9.bf) mVar2;
                if (bfVar6.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    j78.cf.W(bnVar.CG, bnVar.JZ, this.CG, bnVar.CN, pVar, this.CH, bnVar.CL, bnVar.T6(), bnVar.CM, str2, this.CJ, wVar2, bnVar.K0, null, bfVar6, 32768, 0, 8192);
                } else {
                    bfVar6.C4();
                }
                return b2Var;
            case 3:
                Boolean bool = (Boolean) obj6;
                String str3 = (String) obj5;
                String str4 = (String) obj4;
                e4.d3 d3Var = (e4.d3) obj3;
                h9.m mVar3 = (h9.m) obj;
                if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    h9.b7 b7Var = k39.s.B;
                    if (bool == null) {
                        h9.bf bfVar7 = (h9.bf) mVar3;
                        bfVar7.CD(1604954651);
                        zBooleanValue = ((Boolean) bfVar7.Q(b7Var)).booleanValue();
                        bfVar7.Z(false);
                    } else {
                        h9.bf bfVar8 = (h9.bf) mVar3;
                        bfVar8.CD(1604953597);
                        bfVar8.Z(false);
                        zBooleanValue = bool.booleanValue();
                    }
                    h9.j.D(new h9.cs[]{b7Var.B(Boolean.valueOf(zBooleanValue)), k39.d.P(mVar3)}, i9.k.G(186335092, new e01.c(str3, this.CG, this.CH, str4, d3Var, this.CJ, b56), mVar3), mVar3, 48);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 4:
                g3.w wVar3 = (g3.w) obj6;
                e7.b9 b9Var = (e7.b9) obj5;
                f33.ks ksVar = (f33.ks) obj4;
                f34.d0 d0Var = (f34.d0) obj3;
                h9.m mVar4 = (h9.m) obj;
                if (!g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar4).C4();
                } else if (z13) {
                    h9.bf bfVar9 = (h9.bf) mVar4;
                    bfVar9.CD(1184328418);
                    h19.b6.C(wVar3, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f3d, bfVar9), b9Var, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140f3b, bfVar9), g98.d.F.C, (p69.b) g51.r.C(bfVar9, bfVar9.L(ksVar), new f16.f2(ksVar, (byte) 0)), null, null, !d0Var.B9().isEmpty(), false, this.CH, null, false, 0, this.CJ, 0L, true, null, bfVar9, 0, 1572864, 178880);
                    bfVar9.Z(false);
                } else {
                    h9.bf bfVar10 = (h9.bf) mVar4;
                    bfVar10.CD(1185034753);
                    bfVar10.Z(false);
                }
                return b2Var;
            case 5:
                String strQ = (String) obj6;
                b98 b98Var = (b98) obj5;
                f34.mp mpVar = (f34.mp) obj4;
                p69.b bVar = (p69.b) obj3;
                h9.m mVar5 = (h9.m) obj;
                if (!g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar5).C4();
                    return b2Var;
                }
                if (z13) {
                    h9.bf bfVar11 = (h9.bf) mVar5;
                    bfVar11.CD(1836419392);
                    c75.D(R.string._0_resource_name_obfuscated_res_0x7f140efa, bfVar11, 0);
                    bfVar11.Z(false);
                    return b2Var;
                }
                if (z11) {
                    h9.bf bfVar12 = (h9.bf) mVar5;
                    bfVar12.CD(1836424580);
                    if (strQ == null) {
                        strQ = d37.b5.Q(bfVar12, 1836425628, R.string._0_resource_name_obfuscated_res_0x7f140efb, bfVar12, false);
                    } else {
                        bfVar12.CD(1836425194);
                        bfVar12.Z(false);
                    }
                    h12.r.D(0, 48, 4, bfVar12, e4.dn.H(sVar, 1.0f), strQ);
                    bfVar12.Z(false);
                    return b2Var;
                }
                b93 b93Var = b93.CH;
                if (p70.q.H(b98Var, b93Var)) {
                    h9.bf bfVar13 = (h9.bf) mVar5;
                    bfVar13.CD(1836430706);
                    h12.r.D(0, 0, 4, bfVar13, n1.x.C(e4.dn.H(sVar, 1.0f), false, (p69.g) g51.r.C(bfVar13, false, new bx7((byte) 14))), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140efc, bfVar13));
                    bfVar13.Z(false);
                    return b2Var;
                }
                if (mpVar != null) {
                    h9.bf bfVar14 = (h9.bf) mVar5;
                    bfVar14.CD(1095025257);
                    h12.r.D(2, 432, 0, bfVar14, e4.dn.H(sVar, 1.0f), c75.F(mpVar, bfVar14));
                    bfVar14.Z(false);
                    return b2Var;
                }
                if (b98Var.equals(b97.CH) || b98Var.equals(b96.CH) || b98Var.equals(b93Var)) {
                    z8 = false;
                } else {
                    z8 = true;
                    if (!b98Var.equals(b94.CH)) {
                        if (!(b98Var instanceof b95)) {
                            o80.k.X();
                            return null;
                        }
                        z8 = ((b95) b98Var).B;
                    }
                }
                if (!z8) {
                    h9.bf bfVar15 = (h9.bf) mVar5;
                    bfVar15.CD(1095274714);
                    bfVar15.Z(false);
                    return b2Var;
                }
                h9.bf bfVar16 = (h9.bf) mVar5;
                bfVar16.CD(1836443402);
                c75.C(bVar, !z12, bfVar16, R.string._0_resource_name_obfuscated_res_0x7f140ef9, 0);
                bfVar16.Z(false);
                return b2Var;
            case 6:
                bb3 bb3Var = (bb3) obj6;
                p69.g gVar = (p69.g) obj5;
                p69.b bVar2 = (p69.b) obj4;
                g90.d4 d4Var = (g90.d4) obj3;
                h9.m mVar6 = (h9.m) obj;
                if (g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    g51.h.B(mVar6, sVar, e4.b5.B(new e4.m(c38.N, true, new f62.bs((byte) 9)), j6.c.K1, mVar6, 0));
                    g3.w wVar4 = bb3Var.N;
                    String str5 = (String) bb3Var.P.getValue();
                    String str6 = (String) bb3Var.Q.getValue();
                    g3.w wVar5 = bb3Var.R;
                    f33.p2 p2VarJ = bb3Var.J();
                    boolean z15 = !bb3Var.X();
                    f34.mp mpVarQ = bb3Var.Q();
                    if (mpVarQ == null) {
                        h9.bf bfVar17 = (h9.bf) mVar6;
                        bfVar17.CD(-1613076772);
                        bfVar17.Z(false);
                        strG = null;
                    } else {
                        h9.bf bfVar18 = (h9.bf) mVar6;
                        bfVar18.CD(-467676731);
                        strG = c75.G(mpVarQ, mVar6);
                        bfVar18.Z(false);
                    }
                    c38.W(wVar4, str5, str6, bVar2, wVar5, p2VarJ, R.plurals._0_resource_name_obfuscated_res_0x7f1200fb, null, null, (j6.w) gVar.invoke(ProjectFormPage.ProjectIcon.CG), z15, false, d4Var, strG, this.CG, mVar6, 0, 0, 2432);
                    h9.bf bfVar19 = (h9.bf) mVar6;
                    if (z11) {
                        bfVar19.CD(-467669690);
                        c83.C(bb3Var, z12, mVar6, 0);
                    } else {
                        bfVar19.CD(-1612811411);
                    }
                    bfVar19.Z(false);
                    ((h9.bf) mVar6).Z(true);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return b2Var;
            case 7:
                k47.ds dsVar = (k47.ds) obj6;
                p69.j jVar = (p69.j) obj5;
                j6.w wVar6 = (j6.w) obj4;
                h9.c6 c6Var = (h9.c6) obj3;
                h9.m mVar7 = (h9.m) obj;
                if (g51.d.J9(mVar7, ((Integer) obj2).intValue())) {
                    j6.w wVar7 = z13 ? dsVar.D : dsVar.C;
                    if (jVar == null) {
                        f = 0.0f;
                        if (z11 && z12) {
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                    }
                    g51.h.B(mVar7, e4.q.BB(wVar7, f, 0.0f, 0.0f, 0.0f, 14).TS(wVar6), e4.z.D(j6.c.CF, false));
                    p69.j jVar2 = (p69.j) c6Var.getValue();
                    if (jVar2 == null) {
                        h9.bf bfVar20 = (h9.bf) mVar7;
                        bfVar20.CD(-561585008);
                        bfVar20.Z(false);
                    } else {
                        h9.bf bfVar21 = (h9.bf) mVar7;
                        bfVar21.CD(-1680683631);
                        jVar2.invoke(mVar7, 0);
                        bfVar21.Z(false);
                    }
                    ((h9.bf) mVar7).Z(true);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return b2Var;
            case 8:
                p69.j jVar3 = (p69.j) obj6;
                h15.k kVar = (h15.k) obj5;
                h13.n nVar = (h13.n) obj4;
                h15.v vVar = (h15.v) obj3;
                h9.m mVar8 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar22 = (h9.bf) mVar8;
                if (bfVar22.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    g51.h.B(bfVar22, sVar, e4.dc.B(e4.q.B, j6.c.JZ, bfVar22, 48));
                    if (jVar3 == null) {
                        bfVar22.CD(-1629162526);
                    } else {
                        d2.fn.R(bfVar22, 917277695, 0, jVar3, bfVar22);
                    }
                    bfVar22.Z(false);
                    if (z13) {
                        z10 = true;
                        if (kVar != null && kVar.D) {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (z11) {
                        if ((kVar != null ? kVar.C : null) != null) {
                            jB41 = nVar.B38(z12);
                        } else {
                            jB41 = vVar.H;
                            if (jB41 == 16) {
                                jB41 = nVar.B41(z12);
                            }
                        }
                    } else {
                        jB41 = nVar.H;
                    }
                    h15.t.G(z10, jB41, bfVar22, 0);
                    bfVar22.Z(true);
                } else {
                    bfVar22.C4();
                }
                return b2Var;
            case 9:
                i98.d1 d1Var = (i98.d1) obj6;
                c26.b5 b5Var = k67.fq.C;
                String str7 = (String) obj5;
                String str8 = (String) obj4;
                String str9 = (String) obj3;
                h9.m mVar9 = (h9.m) obj;
                if (g51.d.J9(mVar9, ((Integer) obj2).intValue())) {
                    e4.m mVar10 = new e4.m(16.0f, true, new f62.bs((byte) 9));
                    j6.k kVar2 = j6.c.K1;
                    g51.h.B(mVar9, sVar, e4.b5.B(mVar10, kVar2, mVar9, 6));
                    if (!d1Var.B0() || z13) {
                        h9.bf bfVar23 = (h9.bf) mVar9;
                        bfVar23.CD(1634641057);
                        bfVar23.Z(false);
                    } else {
                        h9.bf bfVar24 = (h9.bf) mVar9;
                        bfVar24.CD(1634339303);
                        g51.h.B(mVar9, sVar, e4.b5.B(new e4.m(4.0f, true, new f62.bs((byte) 9)), kVar2, mVar9, 6));
                        j93.b3 b3Var = j93.b4.B;
                        i94.ch.X(384, 8, mVar9, null, str9, j93.b4.D(mVar9).W.B.R, false);
                        i94.ch.X(384, 8, mVar9, null, str7, j93.b4.D(mVar9).W.B.R, false);
                        bfVar24.Z(true);
                        bfVar24.Z(false);
                    }
                    if (!d1Var.CT() || (d1Var.BX() && !z13)) {
                        bfVar = (h9.bf) mVar9;
                        bfVar.CD(1634949569);
                    } else {
                        bfVar = (h9.bf) mVar9;
                        bfVar.CD(468377841);
                        i93.m.R(null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141f7d, mVar9), i9.k.G(1123650259, new i98.cf(d1Var, b44), mVar9), mVar9, 384, 1);
                    }
                    bfVar.Z(false);
                    if (d1Var.BN()) {
                        h9.bf bfVar25 = (h9.bf) mVar9;
                        bfVar25.CD(468383664);
                        i98.dh.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141e9c, mVar9), d1Var.B0(), d1Var.FV(), (p69.g) g51.r.C(mVar9, bfVar25.L(d1Var), new i98.c9(d1Var, b78)), mVar9, 0);
                        bfVar25.Z(false);
                    } else {
                        h9.bf bfVar26 = (h9.bf) mVar9;
                        bfVar26.CD(1635129121);
                        bfVar26.Z(false);
                    }
                    if (d1Var.B0() && z13) {
                        bfVar2 = (h9.bf) mVar9;
                        bfVar2.CD(468389747);
                        j93.b3 b3Var2 = j93.b4.B;
                        i94.ch.X(384, 8, mVar9, null, str7, j93.b4.D(mVar9).W.B.R, false);
                    } else {
                        bfVar2 = (h9.bf) mVar9;
                        bfVar2.CD(1635259073);
                    }
                    bfVar2.Z(false);
                    boolean zBF = d1Var.BF();
                    boolean z16 = this.CH;
                    if (zBF || ((Boolean) d1Var.CC.getValue()).booleanValue() || d1Var.BX()) {
                        bfVar3 = (h9.bf) mVar9;
                        i = R.string._0_resource_name_obfuscated_res_0x7f141e33;
                        i24 = 468395680;
                    } else {
                        bfVar3 = (h9.bf) mVar9;
                        i = R.string._0_resource_name_obfuscated_res_0x7f141e36;
                        i24 = 468400636;
                        if (!z16) {
                            i = R.string._0_resource_name_obfuscated_res_0x7f141e32;
                            i24 = 468398494;
                        }
                    }
                    String strK2 = d55.fc.K(bfVar3, i24, i, mVar9, false);
                    if (d1Var.DZ()) {
                        h9.bf bfVar27 = (h9.bf) mVar9;
                        bfVar27.CD(1635660926);
                        v8 v8VarF9 = d1Var.F9();
                        String strQ2 = v8VarF9 != null ? v8VarF9.KV : null;
                        if (strQ2 == null) {
                            bfVar27.CD(1635676456);
                            bfVar27.Z(false);
                            strK = null;
                        } else {
                            bfVar27.CD(1635676457);
                            v8 v8VarF10 = d1Var.F9();
                            if (p70.q.H(v8VarF10 != null ? v8VarF10.KW : null, "google_password_manager")) {
                                strQ2 = d37.b5.Q(bfVar27, -761292634, R.string._0_resource_name_obfuscated_res_0x7f14212a, bfVar27, false);
                            } else {
                                bfVar27.CD(-761290887);
                                bfVar27.Z(false);
                            }
                            strK = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1420a4, new Object[]{k33.b0.B(strQ2)}, mVar9);
                            bfVar27.Z(false);
                        }
                        if (strK == null) {
                            strK = d55.fc.K(bfVar27, 468409654, R.string._0_resource_name_obfuscated_res_0x7f1420ba, mVar9, false);
                        } else {
                            bfVar27.CD(468405252);
                            bfVar27.Z(false);
                        }
                        bfVar27.Z(false);
                    } else if (z13) {
                        h9.bf bfVar28 = (h9.bf) mVar9;
                        bfVar28.CD(468412321);
                        strK = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141e34, mVar9) + " " + str8;
                        bfVar28.Z(false);
                    } else {
                        strK = d55.fc.K((h9.bf) mVar9, 468415155, R.string._0_resource_name_obfuscated_res_0x7f141e34, mVar9, false);
                    }
                    boolean zB0 = d1Var.B0();
                    i98.w wVar8 = i98.w.CG;
                    if (!zB0 && z13) {
                        h9.bf bfVar29 = (h9.bf) mVar9;
                        bfVar29.CD(1636174596);
                        if (z16) {
                            bfVar29.CD(468424716);
                        } else {
                            bfVar29.CD(468427055);
                            strK = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141fc9, mVar9);
                            if (!d1Var.CM() || (!d1Var.BF() && !d1Var.B.BJ())) {
                                strK = null;
                            }
                        }
                        bfVar29.Z(false);
                        i94.bw.T(wVar8, strK2, strK, z16, mVar9, 6, 0);
                        bfVar29.Z(false);
                    } else if (d1Var.B0()) {
                        h9.bf bfVar30 = (h9.bf) mVar9;
                        bfVar30.CD(1636894881);
                        bfVar30.Z(false);
                    } else {
                        h9.bf bfVar31 = (h9.bf) mVar9;
                        bfVar31.CD(468432037);
                        if (!d1Var.CB() || !z16) {
                            wVar8 = null;
                            if (!d1Var.DB()) {
                                wVar8 = i98.w.CF;
                            }
                        }
                        i93.m.N(wVar8, strK2, strK, z16, false, false, b5Var, (p69.g) g51.r.C(mVar9, bfVar31.L(d1Var), new i98.c9(d1Var, (byte) 2)), mVar9, 0, 48);
                        bfVar31.Z(false);
                    }
                    v8 v8VarF11 = d1Var.F9();
                    i97.h3 h3Var = v8VarF11 != null ? v8VarF11.L2 : null;
                    if (h3Var == null || !z12) {
                        h3Var = null;
                    }
                    h9.bf bfVar32 = (h9.bf) mVar9;
                    if (h3Var == null) {
                        bfVar32.CD(1636947487);
                    } else {
                        bfVar32.CD(1636947488);
                        i98.dh.D(h3Var, d1Var, mVar9, 0);
                    }
                    bfVar32.Z(false);
                    ((h9.bf) mVar9).Z(true);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return b2Var;
            default:
                g86.bt btVar = (g86.bf) obj6;
                g86.b8 b8Var = (g86.b8) obj5;
                String str10 = (String) obj4;
                p69.b bVar3 = (p69.b) obj3;
                h9.m mVar11 = (h9.m) obj;
                if (g51.d.J9(mVar11, ((Integer) obj2).intValue())) {
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14206a, mVar11);
                    if (!z13) {
                        btVar = g86.bk.CH;
                    }
                    boolean z17 = false;
                    if (!z11 && !z12) {
                        z17 = true;
                    }
                    g86.w.C(strS, null, z17, null, btVar, b8Var, null, null, g90.d2.B9(sVar, false, (p69.g) g51.r.C(mVar11, false, new fb((byte) 3))), 0, str10, null, null, bVar3, mVar11, 0, 0, 6858);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ lk(p69.j jVar, boolean z, h15.k kVar, boolean z8, h13.n nVar, boolean z10, h15.v vVar) {
        this.CK = jVar;
        this.CG = z;
        this.CL = kVar;
        this.CH = z8;
        this.CM = nVar;
        this.CJ = z10;
        this.CN = vVar;
    }

    public /* synthetic */ lk(boolean z, g86.bf bfVar, boolean z8, boolean z10, g86.b8 b8Var, String str, p69.b bVar) {
        this.CG = z;
        this.CK = bfVar;
        this.CH = z8;
        this.CJ = z10;
        this.CL = b8Var;
        this.CM = str;
        this.CN = bVar;
    }

    public /* synthetic */ lk(d98.mm mmVar, p70.b2 b2Var, boolean z, boolean z8, Collection collection, boolean z10, f60.dq dqVar) {
        this.CK = mmVar;
        this.CL = b2Var;
        this.CG = z;
        this.CH = z8;
        this.CM = collection;
        this.CJ = z10;
        this.CN = dqVar;
    }

    public /* synthetic */ lk(e65.bn bnVar, boolean z, k15.p pVar, boolean z8, String str, boolean z10, j6.w wVar) {
        this.CK = bnVar;
        this.CG = z;
        this.CL = pVar;
        this.CH = z8;
        this.CN = str;
        this.CJ = z10;
        this.CM = wVar;
    }

    public /* synthetic */ lk(bb3 bb3Var, p69.g gVar, p69.b bVar, g90.d4 d4Var, boolean z, boolean z8, boolean z10) {
        this.CK = bb3Var;
        this.CL = gVar;
        this.CM = bVar;
        this.CN = d4Var;
        this.CG = z;
        this.CH = z8;
        this.CJ = z10;
    }

    public /* synthetic */ lk(h14.gw gwVar, boolean z, r5 r5Var, j6.w wVar, boolean z8, boolean z10, n6 n6Var) {
        this.CK = gwVar;
        this.CG = z;
        this.CL = r5Var;
        this.CM = wVar;
        this.CH = z8;
        this.CJ = z10;
        this.CN = n6Var;
    }

    public /* synthetic */ lk(Boolean bool, String str, boolean z, boolean z8, String str2, e4.d3 d3Var, boolean z10) {
        this.CK = bool;
        this.CL = str;
        this.CG = z;
        this.CH = z8;
        this.CM = str2;
        this.CN = d3Var;
        this.CJ = z10;
    }

    public /* synthetic */ lk(k47.ds dsVar, boolean z, p69.j jVar, boolean z8, boolean z10, j6.w wVar, h9.c6 c6Var) {
        this.CK = dsVar;
        this.CG = z;
        this.CL = jVar;
        this.CH = z8;
        this.CJ = z10;
        this.CM = wVar;
        this.CN = c6Var;
    }

    public /* synthetic */ lk(boolean z, g3.w wVar, e7.b9 b9Var, f33.ks ksVar, f34.d0 d0Var, boolean z8, boolean z10) {
        this.CG = z;
        this.CK = wVar;
        this.CL = b9Var;
        this.CM = ksVar;
        this.CN = d0Var;
        this.CH = z8;
        this.CJ = z10;
    }

    public /* synthetic */ lk(boolean z, boolean z8, String str, b98 b98Var, f34.mp mpVar, boolean z10, p69.b bVar) {
        this.CG = z;
        this.CH = z8;
        this.CK = str;
        this.CL = b98Var;
        this.CM = mpVar;
        this.CJ = z10;
        this.CN = bVar;
    }
}
