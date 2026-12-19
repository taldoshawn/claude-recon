package d71;

import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.router.model.Destination;
import d54.wh;
import d98.b50;
import f16.dh5;
import f33.bn3;
import f36.bb8;
import f36.x6;
import f36.xn;
import j18.b01;
import j84.bf9;
import j84.bq3;
import java.util.LinkedHashMap;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ln implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ ln(Object obj, boolean z, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = z;
    }

    private final Object B(Object obj, Object obj2, Object obj3) {
        h9.bf bfVar;
        j78.b0 b0Var = (j78.b0) this.CH;
        bq3 bq3Var = (bq3) obj;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        int iF = g51.d.F(mVar, bq3Var, iIntValue, iIntValue);
        if (g51.d.J6(mVar, iF)) {
            boolean z = b0Var.C;
            boolean z8 = this.CG;
            if (z || z8) {
                bfVar = (h9.bf) mVar;
                bfVar.CD(-877593876);
            } else {
                bfVar = (h9.bf) mVar;
                bfVar.CD(2049899727);
                bf9.H(bq3Var, bfVar, iF & 14);
            }
            bfVar.Z(false);
            h9.bf bfVar2 = (h9.bf) mVar;
            boolean zL = bfVar2.L(b0Var);
            Object objBV = bfVar2.BV();
            if (zL || objBV == h9.l.B) {
                List list = bf9.G;
                d09.dz dzVar = bf9.D;
                if (b0Var.C) {
                    dzVar = null;
                }
                d09.dz dzVar2 = bf9.F;
                if (b0Var.B) {
                    dzVar2 = null;
                }
                objBV = p52.b2.CX(list, p52.t.C0(new d09.dz[]{dzVar, dzVar2}));
                bfVar2.CQ(objBV);
            }
            List list2 = (List) objBV;
            int i = 2;
            if (b0Var.C && !z8) {
                i = 1;
            }
            int i24 = iF & 14;
            bf9.J(bq3Var, list2, i, bfVar2, i24);
            bf9.M(bq3Var, d09.g6.CG, 3, false, b0Var.D, bfVar2, i24 | 3504);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        g98.d dVarB;
        h9.bf bfVar;
        h9.bf bfVar2;
        long jDR;
        j6.w wVarT;
        int i;
        boolean z = false;
        iN = 0;
        int iN = 0;
        z = false;
        z = false;
        switch (this.CF) {
            case 0:
                boolean z8 = this.CG;
                r5 r5Var = (r5) this.CH;
                p69.j jVar = (p69.j) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar, g51.d.G5(mVar, jVar, iIntValue, iIntValue))) {
                    q6.C(z8, i9.k.G(-966729412, new lh(r5Var, jVar, (byte) 1), mVar), mVar, 48);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return p51.b2.B;
            case 1:
                f88.hj hjVar = (f88.hj) this.CH;
                boolean z10 = this.CG;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) mVar2;
                if (bfVar3.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    g51.h.B(bfVar3, n1.x.C(j6.s.CF, true, (p69.g) g51.r.C(bfVar3, false, new d50.v((byte) 19))), e4.b5.B(new e4.m(2.0f, true, new f62.bs((byte) 9)), j6.c.K1, bfVar3, 6));
                    String str = hjVar.B;
                    j93.b3 b3Var = j93.b4.B;
                    d72.rf.H(str, j93.b4.D(bfVar3).W.B.P, j93.b4.B(bfVar3).B.DR(), hjVar.B40() ? 2 : Integer.MAX_VALUE, bfVar3, 0, 0);
                    String str2 = hjVar.C;
                    if (str2 == null) {
                        bfVar3.CD(821493986);
                    } else {
                        bfVar3.CD(821493987);
                        d72.rf.H(str2, j93.b4.D(bfVar3).W.B.N, j93.b4.B(bfVar3).B.BQ(), 0, bfVar3, 0, 8);
                    }
                    bfVar3.Z(false);
                    if (z10) {
                        bfVar3.CD(1134882264);
                        d72.rf.H(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1426ab, bfVar3), j93.b4.D(bfVar3).W.B.R, j93.b4.B(bfVar3).B.BQ(), 0, bfVar3, 0, 8);
                    } else {
                        bfVar3.CD(821750202);
                    }
                    bfVar3.Z(false);
                    bfVar3.Z(true);
                } else {
                    bfVar3.C4();
                }
                return p51.b2.B;
            case 2:
                e15.b3 b3Var2 = (e15.b3) this.CH;
                boolean z11 = this.CG;
                h14.fw fwVar = (h14.fw) obj;
                h9.m mVar3 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar3, fwVar, mVar3)) {
                    j96.z zVar = b3Var2.CK;
                    zVar.getClass();
                    j6.w wVarH = e4.dn.H(j6.s.CF, 1.0f);
                    if (z11 && !((Boolean) zVar.CP.getValue()).booleanValue() && zVar.NZ().isEmpty()) {
                        z = true;
                    }
                    d72.nv.G(zVar, e4.q.BB(h01.bm.BB(wVarH, z, 0.0f), 0.0f, 0.0f, 0.0f, fwVar.C, 7), mVar3, 0);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return p51.b2.B;
            case 3:
                k58.bb bbVar = (k58.bb) this.CH;
                boolean z12 = this.CG;
                b50 b50Var = (b50) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                l04.d0 d0Var = (l04.d0) obj3;
                l04.bf bfVar4 = bbVar.C;
                if (!zBooleanValue) {
                    bfVar4 = null;
                }
                bbVar.B.J(new l04.d6((Destination) new Chat(b50.B(b50Var, null, null, null, false, null, false, !zBooleanValue, false, z12, false, false, false, false, null, null, false, null, false, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, false, false, false, false, false, false, false, false, null, null, null, bfVar4, false, false, -5121, -1, 3583)), (String) null, bbVar.C, false, d0Var, false, 0, false, false, 1002));
                return p51.b2.B;
            case 4:
                e55.b7 b7Var = (e55.b7) this.CH;
                boolean z13 = this.CG;
                o6.h hVar = (o6.h) obj;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((h9.bf) mVar4).H(hVar.CF) ? 4 : 2;
                }
                if (g51.d.J6(mVar4, iIntValue3)) {
                    j6.w wVarB = j6.s.CF;
                    g51.h.B(mVar4, e4.dn.W(wVarB, hVar.CF), e4.z.D(j6.c.CK, false));
                    e65.ch chVar = ((e55.b6) b7Var).CF;
                    k09.pb pbVarXW = chVar.XW();
                    if (pbVarXW == null || (dVarB = k09.cc.K(pbVarXW)) == null) {
                        dVarB = g98.d.F.B(chVar.KX());
                    }
                    String strC = e71.k.C(chVar.M5(), mVar4);
                    String strPR = chVar.PR();
                    if (!z13) {
                        strPR = null;
                    }
                    String strT6 = chVar.T6();
                    if (strT6 == null || p79.x.D1(strT6)) {
                        bfVar = (h9.bf) mVar4;
                        bfVar.CD(-47402682);
                        wVarB = n1.x.B(wVarB, (p69.g) g51.r.C(mVar4, false, new d50.v((byte) 19)));
                    } else {
                        bfVar = (h9.bf) mVar4;
                        bfVar.CD(-47401738);
                    }
                    bfVar.Z(false);
                    f07.bb.H(dVarB, strC, hVar.CF, wVarB, strPR, mVar4, (iIntValue3 << 6) & 896, 0);
                    ((h9.bf) mVar4).Z(true);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return p51.b2.B;
            case 5:
                boolean z14 = this.CG;
                h9.c6 c6Var = (h9.c6) this.CH;
                Integer num = (Integer) obj;
                int iIntValue4 = num.intValue();
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                int iC = g51.d.C(mVar5, iIntValue4, iIntValue5, iIntValue5);
                if (g51.d.J6(mVar5, iC)) {
                    h9.bf bfVar5 = (h9.bf) mVar5;
                    bfVar5.C8(-1750618586, Boolean.valueOf(z14));
                    ((p69.k) c6Var.getValue()).invoke(num, bfVar5, Integer.valueOf(iC & 14));
                    bfVar5.Z(false);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return p51.b2.B;
            case 6:
                p52.bb bbVar2 = p52.bb.CF;
                boolean z15 = this.CG;
                m3.cf cfVar = (m3.cf) this.CH;
                m1.cc ccVar = (m1.cc) obj;
                m1.c6 c6Var2 = (m1.c6) obj2;
                o6.b bVar = (o6.b) obj3;
                if (z15) {
                    o6.b bVar2 = (o6.b) cfVar.B;
                    c6Var2.BM(bVar2 != null ? o6.b.C(bVar2.B, o6.b.P(bVar.B), o6.b.M(bVar.B), 0, 0, 12) : o6.b.C(bVar.B, 0, 0, 0, Integer.MAX_VALUE, 3));
                    return ccVar.C7(o6.b.P(bVar.B), 0, bbVar2, new d62.bc_((byte) 5));
                }
                cfVar.B = bVar;
                m1.d2 d2VarBM = c6Var2.BM(bVar.B);
                return ccVar.C7(d2VarBM.CF, d2VarBM.CG, bbVar2, new e89.bp(d2VarBM, (byte) 12));
            case 7:
                boolean z16 = this.CG;
                f33.ks ksVar = (f33.ks) this.CH;
                String str3 = (String) obj;
                String str4 = (String) obj2;
                if (z16) {
                    f33.ks.D(ksVar, str3, str4, 56);
                }
                return p51.b2.B;
            case 8:
                dh5 dh5Var = (dh5) this.CH;
                boolean z17 = this.CG;
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                h9.bf bfVar6 = (h9.bf) mVar6;
                if (bfVar6.C1((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    f07.b5.R(dh5Var, false, z17, null, null, bfVar6, 3120, 16);
                } else {
                    bfVar6.C4();
                }
                return p51.b2.B;
            case 9:
                f26.b6 b6Var = (f26.b6) this.CH;
                boolean z18 = this.CG;
                g86.f3 f3Var = (g86.f3) obj;
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar7, f3Var, iIntValue7, iIntValue7);
                if (g51.d.J6(mVar7, iF)) {
                    for (p51.k kVar : p52.v.T(new p51.k(Boolean.FALSE, new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14044f)), new p51.k(Boolean.TRUE, new g35.h(R.string._0_resource_name_obfuscated_res_0x7f140598)))) {
                        boolean zBooleanValue2 = ((Boolean) kVar.CF).booleanValue();
                        int i24 = ((g35.h) kVar.CG).B;
                        boolean z19 = false;
                        if (((Boolean) b6Var.CH.getValue()).booleanValue() == zBooleanValue2) {
                            z19 = true;
                        }
                        h9.bf bfVar7 = (h9.bf) mVar7;
                        g86.cl.Z(f3Var, z19, (p69.b) g51.r.C(bfVar7, bfVar7.M(z18) | bfVar7.L(b6Var) | bfVar7.M(zBooleanValue2), new wh(z18, (Object) b6Var, zBooleanValue2, (byte) 6)), null, null, null, i9.k.G(201939795, new e77.cv(i24, (byte) 22), bfVar7), bfVar7, (iF & 14) | 1572864, 28);
                    }
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return p51.b2.B;
            case 10:
                boolean z20 = this.CG;
                f31.dm dmVar = (f31.dm) this.CH;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                ((Integer) obj3).getClass();
                h9.bf bfVar8 = (h9.bf) ((h9.m) obj2);
                bfVar8.CD(-96738496);
                int i39 = R.string._0_resource_name_obfuscated_res_0x7f141d97;
                if (!z20) {
                    i39 = R.string._0_resource_name_obfuscated_res_0x7f141d76;
                    if (zBooleanValue3 && ((Boolean) dmVar.Z.getValue()).booleanValue()) {
                        i39 = R.string._0_resource_name_obfuscated_res_0x7f141d70;
                    }
                }
                String strS = g35.f.S(i39, bfVar8);
                bfVar8.Z(false);
                return strS;
            case 11:
                boolean z21 = this.CG;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.CH;
                b01 b01Var = (b01) obj;
                String str5 = (String) obj2;
                if ((!((Boolean) obj3).booleanValue() || !z21) && b01Var != null && str5 != null) {
                    linkedHashMap.put(str5, b01Var);
                }
                return p51.b2.B;
            case 12:
                g98.d dVar = (g98.d) this.CH;
                boolean z22 = this.CG;
                e4.dg dgVar = (e4.dg) obj;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                int iF2 = g51.d.F(mVar8, dgVar, iIntValue8, iIntValue8);
                if (g51.d.J6(mVar8, iF2)) {
                    j93.b3 b3Var3 = j93.b4.B;
                    f04.f1.D(dgVar, dVar, null, null, k56.k8.D(j93.b4.B(mVar8).D4, z22, mVar8), null, mVar8, (iF2 & 14) | 384, 20);
                } else {
                    ((h9.bf) mVar8).C4();
                }
                return p51.b2.B;
            case 13:
                boolean z23 = this.CG;
                n4.l lVar = (n4.l) this.CH;
                e4.dg dgVar2 = (e4.dg) obj;
                h9.m mVar9 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                int iF3 = g51.d.F(mVar9, dgVar2, iIntValue9, iIntValue9);
                if (g51.d.J6(mVar9, iF3)) {
                    if (z23) {
                        bfVar2 = (h9.bf) mVar9;
                        bfVar2.CD(-1218760982);
                        g98.d dVar2 = g98.d.F.L4;
                        String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140a5f, bfVar2);
                        j93.b3 b3Var4 = j93.b4.B;
                        f04.f1.D(dgVar2, dVar2, strS2, null, j93.b4.B(bfVar2).B.M(), g98.l.CJ, bfVar2, (iF3 & 14) | 196608, 4);
                    } else {
                        bfVar2 = (h9.bf) mVar9;
                        bfVar2.CD(873286282);
                    }
                    bfVar2.Z(false);
                    j93.b3 b3Var5 = j93.b4.B;
                    n4.bs bsVar = j93.b4.D(mVar9).W.B.N;
                    e4.d3 d3Var = h01.c.B;
                    h0.kt.D(lVar, dgVar2.C(j6.s.CF, 1.0f, false), h01.c.F(mVar9), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, bsVar, mVar9, 0, 24960, 241656);
                } else {
                    ((h9.bf) mVar9).C4();
                }
                return p51.b2.B;
            case 14:
                boolean z24 = this.CG;
                xn xnVar = (xn) this.CH;
                e4.dg dgVar3 = (e4.dg) obj;
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                int iF4 = g51.d.F(mVar10, dgVar3, iIntValue10, iIntValue10);
                if (g51.d.J6(mVar10, iF4)) {
                    d2.cc ccVar2 = d2.cc.C;
                    d2.cd cdVar = d2.cd.C;
                    j6.w wVarBP = k26.b0.BP(dgVar3.C(j6.s.CF, 1.0f, true), z24);
                    i9.d dVar3 = f36.hn.BH;
                    if (dVar3 == null) {
                        dVar3 = new i9.d(-1977121886, new f20.bn((byte) 29), false);
                        f36.hn.BH = dVar3;
                    }
                    d2.r.N(dgVar3, z24, wVarBP, ccVar2, cdVar, null, dVar3, mVar10, (iF4 & 14) | 1572864, 16);
                    if (z24) {
                        h9.bf bfVar9 = (h9.bf) mVar10;
                        bfVar9.CD(-162232845);
                        g86.w.C(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412eb, bfVar9), null, false, null, g86.br.CH, g86.b6.H, null, null, null, 0, null, null, null, xnVar, bfVar9, 221184, 0, 8142);
                        bfVar9.Z(false);
                    } else {
                        h9.bf bfVar10 = (h9.bf) mVar10;
                        bfVar10.CD(-161997400);
                        bfVar10.Z(false);
                    }
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                j6.s sVar = j6.s.CF;
                j93.b3 b3Var6 = j93.b4.B;
                boolean z25 = this.CG;
                bn3 bn3Var = (bn3) this.CH;
                e4.dg dgVar4 = (e4.dg) obj;
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                g98.l lVar2 = g98.l.CJ;
                if (g51.d.J6(mVar11, g51.d.F(mVar11, dgVar4, iIntValue11, iIntValue11))) {
                    h9.bf bfVar11 = (h9.bf) mVar11;
                    if (z25) {
                        bfVar11.CD(-1565897328);
                        jDR = j93.b4.B(bfVar11).B.BQ();
                    } else {
                        bfVar11.CD(-1565896114);
                        jDR = j93.b4.B(bfVar11).B.DR();
                    }
                    bfVar11.Z(false);
                    h9.bf bfVar12 = (h9.bf) mVar11;
                    if (((Boolean) bfVar12.Q(g99.h.B)).booleanValue()) {
                        bfVar12.CD(-1298025971);
                        g99.f.D(48, 1, bfVar12, i9.k.G(1260477659, new d54.gm(jDR, (byte) 7), bfVar12), null);
                        bfVar12.Z(false);
                    } else {
                        bfVar12.CD(-1297889447);
                        g51.h.B(bfVar12, e4.dn.W(sVar, 20.0f), e4.z.D(j6.c.CK, false));
                        g98.j.D(g98.d.F.BZ, null, null, lVar2, jDR, bfVar12, 3120, 4);
                        bfVar12.Z(true);
                        bfVar12.Z(false);
                    }
                    String strQ = bn3Var.B.C;
                    if (strQ == null) {
                        strQ = d37.b5.Q(bfVar12, -1565878832, R.string._0_resource_name_obfuscated_res_0x7f141303, bfVar12, false);
                    } else {
                        bfVar12.CD(-1565879452);
                        bfVar12.Z(false);
                    }
                    h0.kt.C(strQ, dgVar4.C(sVar, 1.0f, true), jDR, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, bb8.BP(bfVar12), bfVar12, 0, 24960, 110584);
                    g98.c cVar = g98.d.F;
                    g98.j.D(z25 ? cVar.C9 : cVar.V, null, null, lVar2, j93.b4.B(bfVar12).B.BQ(), bfVar12, 3120, 4);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                j93.b7 b7Var2 = (j93.b7) this.CH;
                boolean z26 = this.CG;
                h9.m mVar12 = (h9.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                h9.bf bfVar13 = (h9.bf) mVar12;
                if (bfVar13.C1((iIntValue12 & 17) != 16, iIntValue12 & 1)) {
                    j6.s sVar2 = j6.s.CF;
                    g51.h.B(bfVar13, sVar2, e4.z.D(j6.c.CF, false));
                    e4.b3 b3Var7 = e4.b3.B;
                    String strS3 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142290, bfVar13);
                    n4.bs bsVar2 = b7Var2.S;
                    if (z26) {
                        bfVar13.CD(-722292767);
                        wVarT = k56.q.T(sVar2, (p69.b) g51.r.C(bfVar13, false, new f44.ch((byte) 26)));
                        bfVar13.Z(false);
                    } else {
                        bfVar13.CD(-722291978);
                        bfVar13.Z(false);
                        wVarT = sVar2;
                    }
                    h0.kt.C(strS3, wVarT, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar2, bfVar13, 0, 0, 131068);
                    if (z26) {
                        bfVar13.CD(-916167933);
                        h02.s sVar3 = h02.s.Icon;
                        j93.b3 b3Var8 = j93.b4.B;
                        h02.m.B(e4.dn.B8(b3Var7.C(sVar2), null, 1).TS(k56.d0.B), sVar3, j93.b4.B(bfVar13).B.BQ(), false, false, bfVar13, 48, 24);
                    } else {
                        bfVar13.CD(-915997836);
                    }
                    bfVar13.Z(false);
                    bfVar13.Z(true);
                } else {
                    bfVar13.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h0.hw.B.D((h0.j7) obj, null, this.CG, (h0.hp) this.CH, null, null, 0.0f, 0.0f, (h9.m) obj2, (((Integer) obj3).intValue() & 14) | 100663296);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h48.t tVar = (h48.t) this.CH;
                boolean z27 = this.CG;
                h9.m mVar13 = (h9.m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                h9.bf bfVar14 = (h9.bf) mVar13;
                if (bfVar14.C1((iIntValue13 & 17) != 16, iIntValue13 & 1)) {
                    h01.bs.J(tVar, z27, bfVar14, 0);
                } else {
                    bfVar14.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                h85.b3 b3Var9 = (h85.b3) obj;
                b3Var9.J(b3Var9.B3(e98.bk.BR((q14.f) this.CH, this.CG, 1), (h84.c) obj2), (p69.b) obj3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                i54.b bVar3 = (i54.b) this.CH;
                boolean z28 = this.CG;
                j6.w wVar = (j6.w) obj;
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                int iF5 = g51.d.F(mVar14, wVar, iIntValue14, iIntValue14);
                if (g51.d.J6(mVar14, iF5)) {
                    h05.b.B0(bVar3, wVar, 2, z28, mVar14, ((iF5 << 3) & 112) | 384, 0);
                } else {
                    ((h9.bf) mVar14).C4();
                }
                return p51.b2.B;
            case 21:
                i63.bk bkVar = (i63.bk) this.CH;
                boolean z29 = this.CG;
                h9.m mVar15 = (h9.m) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                h9.bf bfVar15 = (h9.bf) mVar15;
                if (bfVar15.C1((iIntValue15 & 17) != 16, iIntValue15 & 1)) {
                    String strP = g35.f.P(R.plurals._0_resource_name_obfuscated_res_0x7f120021, bkVar.C, new Object[]{j77.b0.BS(bfVar15).C(bkVar.C)}, bfVar15);
                    j93.b3 b3Var10 = j93.b4.B;
                    h0.kt.C(strP, null, j93.b4.B(bfVar15).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar15).W.B.L, bfVar15, 0, 0, 131066);
                    String str6 = bkVar.H;
                    if (str6 == null || p79.x.D1(str6)) {
                        str6 = null;
                    }
                    if (str6 == null) {
                        bfVar15.CD(1733158360);
                    } else {
                        bfVar15.CD(1733158361);
                        i63.b3.L(str6, z29, bfVar15, 0);
                    }
                    bfVar15.Z(false);
                } else {
                    bfVar15.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                i75.t tVar2 = (i75.t) this.CH;
                boolean z30 = this.CG;
                p69.b bVar4 = (p69.b) obj;
                h9.m mVar16 = (h9.m) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                p51.b2 b2Var = p51.b2.B;
                if (!g51.d.J6(mVar16, g51.d.G5(mVar16, bVar4, iIntValue16, iIntValue16))) {
                    ((h9.bf) mVar16).C4();
                } else if (tVar2 != null) {
                    com.anthropic.claude.project.details.c.C(z30, i9.k.G(101724297, new x6(bVar4, (byte) 18), mVar16), mVar16, 48);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                boolean z31 = this.CG;
                n4.bs bsVar3 = (n4.bs) this.CH;
                h9.m mVar17 = (h9.m) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                h9.bf bfVar16 = (h9.bf) mVar17;
                if (bfVar16.C1((iIntValue17 & 17) != 16, iIntValue17 & 1)) {
                    int i100 = 1339953037;
                    int i101 = R.string._0_resource_name_obfuscated_res_0x7f1412f7;
                    if (z31) {
                        i100 = 1339838957;
                        i101 = R.string._0_resource_name_obfuscated_res_0x7f1412f6;
                    }
                    h0.kt.C(d37.b5.Q(bfVar16, i100, i101, bfVar16, false), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar3, bfVar16, 0, 0, 131070);
                } else {
                    bfVar16.C4();
                }
                return p51.b2.B;
            case 24:
                k12.f fVar = (k12.f) this.CH;
                boolean z32 = this.CG;
                h9.m mVar18 = (h9.m) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                h9.bf bfVar17 = (h9.bf) mVar18;
                if (bfVar17.C1((iIntValue18 & 17) != 16, iIntValue18 & 1)) {
                    h01.b1 b1VarB3 = i90.h.B3(bfVar17);
                    e4.d3 d3VarF = h12.c.F(bfVar17);
                    j6.w wVarN = k56.cr.N(h13.t.J(h13.t.G(e4.dn.H(j6.s.CF, 1.0f), h12.c.P(bfVar17), 0.0f).TS((j6.w) fVar.CH), null, bfVar17, 0, 3), false, null, new n1.r(0), null, (p69.b) fVar.CG, 11);
                    i9.d dVarG = i9.k.G(1362391260, new d45.c3((byte) 23, z32), bfVar17);
                    i9.d dVar4 = i93.c4.C;
                    if (dVar4 == null) {
                        dVar4 = new i9.d(-811023713, new j39.b((byte) 5), false);
                        i93.c4.C = dVar4;
                    }
                    h13.t.B(null, dVarG, wVarN, null, dVar4, 0L, d3VarF, 0.0f, null, 0.0f, 0.0f, b1VarB3, false, null, null, bfVar17, 24630, 0, 30632);
                } else {
                    bfVar17.C4();
                }
                return p51.b2.B;
            case 25:
                j62.b6 b6Var2 = (j62.b6) this.CH;
                boolean z33 = this.CG;
                h9.m mVar19 = (h9.m) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                h9.bf bfVar18 = (h9.bf) mVar19;
                if (bfVar18.C1((iIntValue19 & 17) != 16, iIntValue19 & 1)) {
                    if (b6Var2 == j62.b6.CG) {
                        bfVar18.CD(1889947513);
                        bfVar18.Z(false);
                        i = R.string._0_resource_name_obfuscated_res_0x7f142315;
                    } else if (z33) {
                        bfVar18.CD(1889951014);
                        int iOrdinal = ((k34.b) bfVar18.Q(k34.c.D)).ordinal();
                        i = R.string._0_resource_name_obfuscated_res_0x7f142317;
                        if (iOrdinal != 0) {
                            i = R.string._0_resource_name_obfuscated_res_0x7f142319;
                        }
                        bfVar18.Z(false);
                    } else {
                        bfVar18.CD(1889953093);
                        bfVar18.Z(false);
                        i = R.string._0_resource_name_obfuscated_res_0x7f142212;
                    }
                    h12.r.G(0, 0, bfVar18, e4.q.BB(j6.s.CF, 0.0f, h12.c.H, 0.0f, 0.0f, 13), g35.f.S(i, bfVar18));
                } else {
                    bfVar18.C4();
                }
                return p51.b2.B;
            case 26:
                boolean z34 = this.CG;
                h34.kg kgVar = (h34.kg) this.CH;
                h9.m mVar20 = (h9.m) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                h9.bf bfVar19 = (h9.bf) mVar20;
                if (bfVar19.C1((iIntValue20 & 17) != 16, iIntValue20 & 1)) {
                    j62.b4.F(z34, kgVar, bfVar19, 0);
                } else {
                    bfVar19.C4();
                }
                return p51.b2.B;
            case 27:
                return B(obj, obj2, obj3);
            case 28:
                boolean z35 = this.CG;
                j85.hx hxVar = (j85.hx) this.CH;
                m1.cc ccVar3 = (m1.cc) obj;
                m1.c6 c6Var3 = (m1.c6) obj2;
                o6.b bVar5 = (o6.b) obj3;
                if (z35 && o6.b.G(bVar5.B)) {
                    iN = hxVar.B.N();
                }
                hxVar.C.P(iN);
                hxVar.D.P(o6.b.L(bVar5.B));
                long jC = bVar5.B;
                if (iN > 0) {
                    jC = o6.b.C(jC, 0, 0, o6.b.N(jC) + iN, o6.b.L(bVar5.B) + iN, 3);
                }
                m1.d2 d2VarBM2 = c6Var3.BM(jC);
                return ccVar3.C7(d2VarBM2.CF, d2VarBM2.CG - iN, p52.bb.CF, new j85.bb(d2VarBM2, (byte) 6));
            default:
                j6.s sVar4 = j6.s.CF;
                boolean z36 = this.CG;
                h9.c5 c5Var = (h9.c5) this.CH;
                e4.b4 b4Var = (e4.b4) obj;
                h9.m mVar21 = (h9.m) obj2;
                if (b05.dg.V((Integer) obj3, mVar21, b4Var, mVar21)) {
                    h9.bf bfVar20 = (h9.bf) mVar21;
                    boolean zH = bfVar20.H(b4Var.F());
                    Object objBV = bfVar20.BV();
                    if (zH || objBV == h9.l.B) {
                        objBV = j78.k.BL(b4Var.F());
                        bfVar20.CQ(objBV);
                    }
                    k07.bn bnVar = (k07.bn) objBV;
                    g51.h.B(bfVar20, e4.q.BB(e4.dn.B9(sVar4, j6.c.K1, true), bnVar.D, 0.0f, 0.0f, 0.0f, 14), e4.dc.B(new e4.m(bnVar.C, true, new f62.bs((byte) 9)), j6.c.JX, bfVar20, 0));
                    bfVar20.CD(-1518772170);
                    int i102 = bnVar.G + 1;
                    for (int i103 = 0; i103 < i102; i103++) {
                        if (z36) {
                            bfVar20.CD(439182513);
                            k07.c8.F(c5Var, e4.dn.B2(sVar4, bnVar.B), false, bfVar20, 0, 4);
                        } else {
                            bfVar20.CD(439184466);
                            k07.bs.F(c5Var, e4.dn.B2(sVar4, bnVar.B), bfVar20, 0);
                        }
                        bfVar20.Z(false);
                    }
                    bfVar20.Z(false);
                    bfVar20.Z(true);
                } else {
                    ((h9.bf) mVar21).C4();
                }
                return p51.b2.B;
        }
    }

    public /* synthetic */ ln(boolean z, Object obj, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = obj;
    }
}
