package d71;

import d98.c66;
import d98.d07;
import d98.d82;
import d98.dh9;
import d98.zq;
import d98.zw;
import e89.sb;
import e89.t2;
import e89.vn;
import e89.x2;
import f16.b65;
import f16.c56;
import f34.sv;
import h9.c6;
import j18.d22;
import java.util.Iterator;
import java.util.List;
import k32.cl;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p8 implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    public /* synthetic */ p8(g90.d4 d4Var, g3.w wVar, String str, j6.w wVar2, boolean z, boolean z8, f4.cd cdVar, String str2) {
        this.CF = (byte) 9;
        this.CL = d4Var;
        this.CM = wVar;
        this.CN = str;
        this.CP = wVar2;
        this.CG = z;
        this.CK = z8;
        this.CH = cdVar;
        this.CJ = str2;
    }

    /* JADX WARN: Code duplicated, block: B:285:0x0a13  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v18, types: [boolean, float, int, java.lang.String, n4.bs] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v26 */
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
        k3.b2 b2VarV;
        j6.w wVarBB;
        boolean z;
        t2 t2VarF;
        long jDR;
        byte b = 16;
        p69.g gVar = null;
        ?? r15 = 0;
        z = false;
        boolean z8 = false;
        switch (this.CF) {
            case 0:
                boolean z10 = this.CG;
                d68.l5 l5Var = (d68.l5) this.CL;
                n8 n8Var = (n8) this.CM;
                c42.l lVar = (c42.l) this.CN;
                c26.v vVar = (c26.v) this.CP;
                boolean z11 = this.CK;
                h9.c6 c6Var = (h9.c6) this.CH;
                h9.c6 c6Var2 = (h9.c6) this.CJ;
                j6.w wVar = (j6.w) obj;
                h9.m mVar = (h9.m) obj2;
                if (d54.dz.G((Integer) obj3, mVar, wVar, mVar)) {
                    j6.m mVar2 = j6.c.CG;
                    m1.z zVar = m1.b0.CG;
                    if (z10) {
                        h9.bf bfVar = (h9.bf) mVar;
                        bfVar.CD(-942839283);
                        b2VarV = h0.V(l5Var == d68.l5.CF, bfVar, 0);
                        bfVar.Z(false);
                    } else {
                        h9.bf bfVar2 = (h9.bf) mVar;
                        bfVar2.CD(836826646);
                        bfVar2.Z(false);
                        b2VarV = null;
                    }
                    h9.bf bfVar3 = (h9.bf) mVar;
                    k40.b5.F(0.0f, 0, 14155824, 0, 3344, vVar, bfVar3, mVar2, wVar.TS(n8Var.K), lVar, null, b2VarV, zVar, null, (p69.g) g51.r.C(bfVar3, bfVar3.M(z10) | bfVar3.M(z11), new p7(z11, z10, (Object) c6Var, (Object) c6Var2, (byte) (false ? 1 : 0))), false);
                } else {
                    ((h9.bf) mVar).C4();
                }
                break;
            case 1:
                boolean z12 = this.CG;
                p69.b bVar = (p69.b) this.CL;
                h9.c6 c6Var3 = (h9.c6) this.CH;
                h9.c6 c6Var4 = (h9.c6) this.CJ;
                i9.d dVar = (i9.d) this.CM;
                boolean z13 = this.CK;
                p69.b bVar2 = (p69.b) this.CN;
                p69.b bVar3 = (p69.b) this.CP;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) mVar3;
                if (bfVar4.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                    boolean z14 = false;
                    if (((Boolean) c6Var3.getValue()).booleanValue() && !z12 && !((Boolean) c6Var4.getValue()).booleanValue()) {
                        z14 = true;
                    }
                    i9.d dVarG = i9.k.G(-653471259, new d44.dj((Object) dVar, z13, (Object) bVar2, (Object) bVar3, (Object) c6Var4, (byte) 4), bfVar4);
                    i9.d dVar2 = d72.nh.H;
                    if (dVar2 == null) {
                        dVar2 = new i9.d(-1073590204, new d81.q((byte) 4), false);
                        d72.nh.H = dVar2;
                    }
                    j93.b3 b3Var = j93.b4.B;
                    h21.n.B(z14, dVarG, dVar2, bVar, null, j93.b4.B(bfVar4).B.BJ(), j93.b4.B(bfVar4).B.BJ(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, bfVar4, 432, 0, 8080);
                } else {
                    bfVar4.C4();
                }
                break;
            case 2:
                j6.w wVarT = j6.s.CF;
                List list = (List) this.CL;
                zw zwVar = (zw) this.CM;
                boolean z15 = this.CG;
                e52.fc fcVar = (e52.fc) this.CN;
                dh9 dh9Var = (dh9) this.CP;
                j6.w wVar2 = (j6.w) this.CH;
                List list2 = (List) this.CJ;
                boolean z16 = this.CK;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bs bsVar = h9.l.B;
                h9.bf bfVar5 = (h9.bf) mVar4;
                if (bfVar5.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    m3.cf cfVar = null;
                    if (list.isEmpty() && ((Number) zwVar.FD.invoke()).intValue() == 0) {
                        bfVar5.CD(-2118533085);
                        x2 x2Var = zwVar.DN;
                        if (x2Var == null) {
                            bfVar5.CD(-1249975863);
                            bfVar5.Z(false);
                            t2VarF = null;
                        } else {
                            bfVar5.CD(-2118531784);
                            t2VarF = ((f41.h) x2Var).F(bfVar5);
                            bfVar5.Z(false);
                        }
                        zq.B3(t2VarF, bfVar5, 0);
                    } else {
                        bfVar5.CD(-1249969104);
                    }
                    bfVar5.Z(false);
                    e52.dw dwVarB7 = zq.B7(zwVar);
                    if (z15) {
                        bfVar5.CD(-1249578101);
                        Object objBV = bfVar5.BV();
                        Object objB0 = objBV;
                        if (objBV == bsVar) {
                            objB0 = h0.ct.B0(bfVar5);
                        }
                        cfVar = (m3.cf) objB0;
                        bfVar5.Z(false);
                    } else {
                        bfVar5.CD(-1249536469);
                        bfVar5.Z(false);
                    }
                    e32.pp ppVar = fcVar.B;
                    if (!z15) {
                        ppVar = null;
                    }
                    bfVar5.C8(-2118515346, ppVar);
                    if (cfVar != null) {
                        bfVar5.CD(-1249273960);
                        boolean zN = bfVar5.N(dh9Var) | bfVar5.L(fcVar) | bfVar5.N(cfVar);
                        Object objBV2 = bfVar5.BV();
                        Object obj4 = objBV2;
                        if (zN || objBV2 == bsVar) {
                            d72.f6 f6Var = new d72.f6(dh9Var, fcVar, cfVar, b);
                            bfVar5.CQ(f6Var);
                            obj4 = f6Var;
                        }
                        gVar = (p69.g) obj4;
                        bfVar5.Z(false);
                    } else {
                        bfVar5.CD(-1249152565);
                        bfVar5.Z(false);
                    }
                    int i = zwVar.FL;
                    e89.qk qkVar = (e89.qk) bfVar5.Q(e89.qw.F);
                    if (qkVar == null) {
                        bfVar5.CD(-1248872263);
                        bfVar5.Z(false);
                        wVarBB = null;
                    } else {
                        bfVar5.CD(-1248872262);
                        k42.g gVar2 = e52.fj.B;
                        wVarBB = e4.q.BB(wVarT, 0.0f, ((f15.m3) qkVar).G("pending-upload-send", true, bfVar5), 0.0f, 0.0f, 13);
                        bfVar5.Z(false);
                    }
                    if (wVarBB == null) {
                        if (list2.isEmpty()) {
                            wVarBB = wVarT;
                            if (bfVar5.Q(e29.bl.B) != null) {
                                wVarBB = e52.f5.Q(dwVarB7, c66.B, true);
                            }
                        } else {
                            j6.w wVar3 = d98.fc.D;
                            if (!z16) {
                                d07 d07Var = (d07) p52.b2.CF(list);
                                z = (d07Var != null ? d82.B4(d07Var) : null) != null;
                            }
                            wVarBB = e52.f5.Q(dwVarB7, wVar3, z);
                        }
                    }
                    j6.w wVarTS = wVar2.TS(wVarBB);
                    if (cfVar != null) {
                        bfVar5.CD(-2118472784);
                        boolean zN2 = bfVar5.N(cfVar);
                        Object objBV3 = bfVar5.BV();
                        Object obj5 = objBV3;
                        if (zN2 || objBV3 == bsVar) {
                            d37.hr hrVar = new d37.hr(cfVar, (byte) 6);
                            bfVar5.CQ(hrVar);
                            obj5 = hrVar;
                        }
                        wVarT = m1.x.T(wVarT, (p69.g) obj5);
                    } else {
                        bfVar5.CD(-2118471654);
                    }
                    bfVar5.Z(false);
                    e52.fj.B(fcVar, wVarTS.TS(wVarT), z15, gVar, dwVarB7, i, bfVar5, 0);
                    bfVar5.Z(false);
                } else {
                    bfVar5.C4();
                }
                break;
            case 3:
                boolean z17 = this.CG;
                e00.l8 l8Var = (e00.l8) this.CL;
                e00.gg ggVar = (e00.gg) this.CM;
                List list3 = (List) this.CN;
                p69.g gVar3 = (p69.g) this.CP;
                boolean z18 = this.CK;
                p83.g gVar4 = (p83.g) this.CH;
                p69.g gVar5 = (p69.g) this.CJ;
                h14.fw fwVar = (h14.fw) obj;
                h9.m mVar5 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar5, fwVar, mVar5)) {
                    e6.b8 b8VarH = k67.cd.H(0, mVar5, 1);
                    h9.c6 c6Var5 = (h9.c6) j3.b.H(new Object[0], (p69.b) g51.r.C(mVar5, false, new e00.fw((byte) 1)), mVar5, 48);
                    if (!z17 || ((Boolean) c6Var5.getValue()).booleanValue()) {
                        h9.bf bfVar6 = (h9.bf) mVar5;
                        bfVar6.CD(-1022291813);
                        bfVar6.Z(false);
                    } else {
                        h9.bf bfVar7 = (h9.bf) mVar5;
                        bfVar7.CD(-1834096689);
                        boolean z19 = false;
                        if (((Boolean) ((p69.b) bfVar7.Q(j93.br.C)).invoke()).booleanValue() && l8Var == null) {
                            z19 = true;
                        }
                        d72.ns.L(b8VarH, z19, ggVar.B38(), mVar5, 0, 0);
                        bfVar7.Z(false);
                    }
                    boolean z20 = false;
                    if (ggVar != null && ggVar.B38()) {
                        z20 = true;
                    }
                    boolean z21 = (ggVar != null ? ggVar.L1 : 0) == 2;
                    p69.l lVar2 = ggVar != null ? ggVar.K5 : null;
                    p69.l lVar3 = ggVar != null ? ggVar.K6 : null;
                    p69.l lVar4 = ggVar != null ? ggVar.KC : null;
                    sb sbVar = ggVar != null ? ggVar.KR : null;
                    vn vnVar = ggVar != null ? ggVar.KZ : null;
                    if (ggVar != null && ggVar.K2) {
                        z8 = true;
                    }
                    e94.t.G(list3, gVar3, z18, k1.d.N(j6.s.CF, (p69.g) g51.r.C(mVar5, ((h9.bf) mVar5).L(c6Var5), new d77.bj(c6Var5, (byte) 27))), gVar4, z20, z21, lVar2, lVar3, lVar4, gVar5, sbVar, vnVar, z8, fwVar.C, fwVar.D, b8VarH, mVar5, 0, 0);
                } else {
                    ((h9.bf) mVar5).C4();
                }
                break;
            case 4:
                p69.k kVar = (p69.k) this.CL;
                String str = (String) this.CM;
                String str2 = (String) this.CN;
                String str3 = (String) this.CP;
                boolean z22 = this.CG;
                boolean z23 = this.CK;
                p69.k kVar2 = (p69.k) this.CJ;
                h9.c6 c6Var6 = (h9.c6) this.CH;
                h14.fw fwVar2 = (h14.fw) obj;
                h9.m mVar6 = (h9.m) obj2;
                if (!d55.fc.V((Integer) obj3, mVar6, fwVar2, mVar6)) {
                    ((h9.bf) mVar6).C4();
                } else if (kVar != null) {
                    h9.bf bfVar8 = (h9.bf) mVar6;
                    bfVar8.CD(1118833161);
                    h0.ct.B3(0, kVar, e4.q.BB(e4.dn.F(j6.s.CF, 1.0f), 0.0f, 0.0f, 0.0f, fwVar2.C, 7), bfVar8, false);
                } else {
                    h9.bf bfVar9 = (h9.bf) mVar6;
                    bfVar9.CD(1118935089);
                    d72.nt.N(str, str2, str3, z22, fwVar2.C, z23, (Boolean) c6Var6.getValue(), false, kVar2 != null, bfVar9, 0, 128);
                    bfVar9.Z(false);
                }
                break;
            case 5:
                boolean z24 = this.CG;
                d22 d22Var = (d22) this.CL;
                p69.g gVar6 = (p69.g) this.CM;
                p69.b bVar4 = (p69.b) this.CN;
                boolean z25 = this.CK;
                List list4 = (List) this.CP;
                sv svVar = (sv) this.CH;
                p69.g gVar7 = (p69.g) this.CJ;
                e4.b7 b7Var = (e4.b7) obj;
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar7, b7Var, iIntValue3, iIntValue3);
                if (g51.d.J6(mVar7, iF)) {
                    d2.cc ccVar = j93.b1.J;
                    d3.b1 b1Var = j93.cp.P;
                    d2.r.L(b7Var, z24, null, ccVar.B(d2.c5.G(d3.h.B7(250, 0, b1Var, 2), null, false, null, 14)), j93.b1.K.B(d2.c5.R(new d3.d9(250, 75, b1Var), null, false, null, 14)), null, i9.k.G(837992927, new d44.dq((Object) list4, (Object) svVar, (Object) gVar7, (Object) bVar4, z25, (byte) 16), mVar7), mVar7, (iF & 14) | 1572864, 18);
                    if (d22Var != null) {
                        h9.bf bfVar10 = (h9.bf) mVar7;
                        bfVar10.CD(-1288888558);
                        g98.d dVar3 = d22Var.ordinal() != 1 ? g98.d.F.GP : g98.d.F.KC;
                        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140e2f, bfVar10);
                        int iOrdinal = d22Var.ordinal();
                        int i24 = R.string._0_resource_name_obfuscated_res_0x7f140e32;
                        if (iOrdinal != 1) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f140e30;
                        }
                        c56.B5(dVar3, strS, g35.f.S(i24, bfVar10), b65.B, new e00.kf(d22Var, (byte) 29), gVar6, bVar4, z25, null, bfVar10, 0, 256);
                        bfVar10.Z(false);
                    } else {
                        h9.bf bfVar11 = (h9.bf) mVar7;
                        bfVar11.CD(-1287941973);
                        bfVar11.Z(false);
                    }
                } else {
                    ((h9.bf) mVar7).C4();
                }
                break;
            case 6:
                h14.fw fwVar3 = (h14.fw) this.CL;
                List list5 = (List) this.CM;
                String str4 = (String) this.CN;
                boolean z26 = this.CG;
                boolean z27 = this.CK;
                p69.g gVar8 = (p69.g) this.CP;
                p69.g gVar9 = (p69.g) this.CH;
                j6.w wVar4 = (j6.w) this.CJ;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                h9.bf bfVar12 = (h9.bf) mVar8;
                if (bfVar12.C1((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                    h12.r.C(384, 2, bfVar12, i9.k.G(597529707, new d72.b8(list5, str4, z26, z27, gVar8, gVar9, wVar4), bfVar12), e4.q.BB(j6.s.CF, 0.0f, fwVar3.D, 0.0f, fwVar3.C, 5), false);
                } else {
                    bfVar12.C4();
                }
                break;
            case 7:
                boolean z28 = this.CG;
                k51.fj fjVar = (k51.fj) this.CL;
                h03.bf bfVar13 = (h03.bf) this.CM;
                f80.d dVar4 = (f80.d) this.CN;
                boolean z29 = this.CK;
                m3.cf cfVar2 = (m3.cf) this.CP;
                d5.dl dlVar = (d5.dl) this.CH;
                i9.d dVar5 = (i9.d) this.CJ;
                h9.m mVar9 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                h9.bf bfVar14 = (h9.bf) mVar9;
                if (bfVar14.C1((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    if (z28) {
                        bfVar14.CD(1663216741);
                        if (fjVar == null) {
                            bfVar14.CD(20111420);
                        } else {
                            bfVar14.CD(1663216741);
                            fjVar.B(bfVar14, 0);
                        }
                        bfVar14.Z(false);
                    } else {
                        bfVar14.CD(20125836);
                    }
                    bfVar14.Z(false);
                    Object objBV4 = bfVar14.BV();
                    h9.bs bsVar2 = h9.l.B;
                    Object obj6 = objBV4;
                    if (objBV4 == bsVar2) {
                        boolean[] zArr = new boolean[1];
                        bfVar14.CQ(zArr);
                        obj6 = zArr;
                    }
                    boolean[] zArr2 = (boolean[]) obj6;
                    boolean zN3 = bfVar14.N(cfVar2) | bfVar14.N(bfVar13) | bfVar14.N(dVar4) | bfVar14.N(zArr2) | bfVar14.M(z29);
                    Object objBV5 = bfVar14.BV();
                    Object obj7 = objBV5;
                    if (zN3 || objBV5 == bsVar2) {
                        k1 k1Var = new k1(bfVar13, dVar4, zArr2, z29, cfVar2, (p58.f) null);
                        bfVar14.CQ(k1Var);
                        obj7 = k1Var;
                    }
                    h9.j.L(bfVar14, bfVar13, (p69.j) obj7);
                    boolean zN4 = bfVar14.N(zArr2) | bfVar14.L(dlVar);
                    Object objBV6 = bfVar14.BV();
                    Object obj8 = objBV6;
                    if (zN4 || objBV6 == bsVar2) {
                        g81.f fVar = new g81.f(zArr2, dlVar, (byte) 19);
                        bfVar14.CQ(fVar);
                        obj8 = fVar;
                    }
                    h9.j.J(dlVar, (p69.g) obj8, bfVar14);
                    Object objBV7 = bfVar14.BV();
                    Object obj9 = objBV7;
                    if (objBV7 == bsVar2) {
                        h03.cb cbVar = new h03.cb();
                        bfVar14.CQ(cbVar);
                        obj9 = cbVar;
                    }
                    h03.cb cbVar2 = (h03.cb) obj9;
                    cfVar2.B = cbVar2;
                    h9.j.D(new h9.cs[]{h03.b0.B.B(bfVar13), k61.bm.D.B(cbVar2.C)}, i9.k.G(1635119222, new h02.bj(cbVar2, bfVar13, dVar4, dVar5, z29), bfVar14), bfVar14, 48);
                } else {
                    bfVar14.C4();
                }
                break;
            case 8:
                i63.w wVar5 = (i63.w) this.CL;
                i64.g gVar10 = (i64.g) this.CM;
                boolean z30 = this.CG;
                i64.l lVar5 = (i64.l) this.CN;
                i63.x xVar = (i63.x) this.CP;
                i63.b0 b0Var = (i63.b0) this.CH;
                h14.g6 g6Var = (h14.g6) this.CJ;
                boolean z31 = this.CK;
                h14.fw fwVar4 = (h14.fw) obj;
                h9.m mVar10 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar10, fwVar4, mVar10)) {
                    h9.j.C(i64.j.B.B(wVar5 != null ? new i64.k(gVar10, z30, lVar5) : null), i9.k.G(-1914068608, new h13.v((Object) xVar, (Object) b0Var, (Object) g6Var, (Object) fwVar4, z31, (byte) 9), mVar10), mVar10, 56);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                break;
            case 9:
                g90.d4 d4Var = (g90.d4) this.CL;
                g3.w wVar6 = (g3.w) this.CM;
                String str5 = (String) this.CN;
                j6.w wVar7 = (j6.w) this.CP;
                boolean z32 = this.CG;
                boolean z33 = this.CK;
                f4.cd cdVar = (f4.cd) this.CH;
                String str6 = (String) this.CJ;
                g3.q qVar = (g3.q) obj;
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                int iF2 = g51.d.F(mVar11, qVar, iIntValue6, iIntValue6);
                if (g51.d.J6(mVar11, iF2)) {
                    g90.d2.M(wVar6, str5, d4Var, qVar, com.anthropic.claude.project.details.custominstructions.j.B, wVar7, z32, z33, null, null, i9.k.G(-1800762412, new h88.b8(str6, (byte) 18), mVar11), null, cdVar, null, mVar11, (iF2 << 9) & 7168, 390, 11008);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                break;
            case 10:
                i97.q1 q1Var = (i97.q1) this.CL;
                boolean z34 = this.CG;
                boolean z35 = this.CK;
                String str7 = (String) this.CM;
                p69.b bVar5 = (p69.b) this.CN;
                i97.kx kxVar = (i97.kx) this.CP;
                i9.d dVar6 = (i9.d) this.CH;
                p69.j jVar = (p69.j) this.CJ;
                e4.b4 b4Var = (e4.b4) obj;
                h9.m mVar12 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                i97.kt ktVar = i97.kt.CH;
                if (g51.d.J6(mVar12, g51.d.F(mVar12, b4Var, iIntValue7, iIntValue7))) {
                    e4.cx cxVar = e4.q.J;
                    j6.s sVar = j6.s.CF;
                    j6.w wVarH = e4.dn.H(sVar, 1.0f);
                    e4.cz.DD.getClass();
                    j6.w wVarM = e4.dn.M(h01.bl.L(wVarH, e4.cx.D, null, mVar12, 54, 2), b4Var.D(), 0.0f, 2);
                    float f = h12.c.H;
                    j6.w wVarBB2 = e4.q.BB(wVarM, 0.0f, f, 0.0f, 0.0f, 13);
                    j6.k kVar3 = j6.c.K1;
                    g51.h.B(mVar12, wVarBB2, e4.b5.B(cxVar, kVar3, mVar12, 6));
                    boolean z36 = false;
                    if (q1Var.DH() && !z34) {
                        z36 = true;
                    }
                    g51.h.B(mVar12, sVar, e4.b5.B(e4.q.D, kVar3, mVar12, 0));
                    if (z36) {
                        h9.bf bfVar15 = (h9.bf) mVar12;
                        bfVar15.CD(1696837203);
                        h12.r.D(0, 0, 4, mVar12, n1.x.C(sVar, true, (p69.g) g51.r.C(mVar12, false, new j24.k((byte) 12))), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142140, mVar12));
                        if (z35) {
                            bfVar15.CD(1697091186);
                        } else {
                            bfVar15.CD(-915088246);
                            e4.q.F(e4.dn.K(sVar, f), mVar12);
                        }
                        r15 = 0;
                        bfVar15.Z(false);
                        bfVar15.Z(false);
                    } else {
                        h9.bf bfVar16 = (h9.bf) mVar12;
                        bfVar16.CD(1697113010);
                        bfVar16.Z(false);
                    }
                    if (z35) {
                        h9.bf bfVar17 = (h9.bf) mVar12;
                        bfVar17.CD(1698035570);
                        bfVar17.Z(false);
                    } else {
                        h9.bf bfVar18 = (h9.bf) mVar12;
                        bfVar18.CD(1697178358);
                        if (!z34 && q1Var.MB()) {
                            bfVar18.CD(1697222998);
                            i97.k8 k8VarBG = q1Var.BG();
                            p80.n nVarB = k55.p.B(mVar12);
                            if (!q1Var.MK()) {
                                bVar5 = null;
                            }
                            j24.d3.M(k8VarBG, nVarB, str7, bVar5, q1Var.FR(), mVar12, 0);
                            bfVar18.Z(false);
                        } else if (!z34 && q1Var.MK() && q1Var.LR() == null) {
                            bfVar18.CD(1697481290);
                            j24.d3.F(null, q1Var.FR(), 6, bVar5, mVar12);
                            bfVar18.Z(false);
                        } else {
                            bfVar18.CD(1697704242);
                            bfVar18.Z(false);
                        }
                        if (z34 || (q1Var.LR() == null && kxVar.equals(ktVar))) {
                            bfVar18.CD(1697832210);
                        } else {
                            bfVar18.CD(-915062916);
                            dVar6.invoke(Boolean.FALSE, mVar12, 54);
                        }
                        bfVar18.Z(false);
                        if (q1Var.JX() && kxVar.equals(ktVar)) {
                            bfVar18.CD(-915059172);
                            j24.d3.N(r15, 2, mVar12, r15, (p69.b) ((p70.m) g51.r.C(mVar12, bfVar18.L(q1Var), new j01.b1(0, q1Var, null, "", "638089732fd0", 0, (byte) 28))));
                        } else {
                            bfVar18.CD(1697979026);
                        }
                        bfVar18.Z(r15);
                        jVar.invoke(mVar12, Integer.valueOf((int) r15));
                        bfVar18.Z(r15);
                    }
                    h9.bf bfVar19 = (h9.bf) mVar12;
                    bfVar19.Z(true);
                    if (z36) {
                        bfVar19.CD(2022322364);
                        bfVar19.Z(r15);
                    } else {
                        bfVar19.CD(896503427);
                        g51.h.B(mVar12, e4.dn.H(sVar, 1.0f), e4.z.D(j6.c.CK, r15));
                        if (z34) {
                            bfVar19.CD(1054010800);
                            dVar6.invoke(Boolean.TRUE, mVar12, 54);
                        } else {
                            bfVar19.CD(-1685374519);
                            k9.d dVarB = g98.w.B(g98.d.F.GP, mVar12, r15);
                            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14213f, mVar12);
                            boolean zK5 = q1Var.K5();
                            int i39 = R.string._0_resource_name_obfuscated_res_0x7f14213e;
                            if (zK5) {
                                i39 = R.string._0_resource_name_obfuscated_res_0x7f142140;
                            }
                            g94.p.D(dVarB, strS2, e4.q.B8(sVar, 24.0f, r15, 2), g35.f.S(i39, mVar12), r15, 0.0f, mVar12, 392, 48);
                        }
                        bfVar19.Z(r15);
                        bfVar19.Z(true);
                        bfVar19.Z(r15);
                    }
                    e4.q.F(sVar, mVar12);
                    bfVar19.Z(true);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                break;
            case 11:
                List list6 = (List) this.CL;
                boolean z37 = this.CG;
                p69.b bVar6 = (p69.b) this.CM;
                e4.d3 d3Var = (e4.d3) this.CN;
                final p69.g gVar11 = (p69.g) this.CP;
                boolean z38 = this.CK;
                final h9.c6 c6Var7 = (h9.c6) this.CH;
                final p69.g gVar12 = (p69.g) this.CJ;
                h9.m mVar13 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                h9.bf bfVar20 = (h9.bf) mVar13;
                if (bfVar20.C1((iIntValue8 & 17) != 16, iIntValue8 & 1)) {
                    bfVar20.CD(-1042640608);
                    Iterator it = list6.iterator();
                    while (true) {
                        final byte b44 = 0;
                        p69.b bVar7 = null;
                        if (it.hasNext()) {
                            final j44.d dVar7 = (j44.d) it.next();
                            bfVar20.C8(1337925840, new k32.c(dVar7.VQ().B));
                            if (dVar7 instanceof j44.b) {
                                bfVar20.CD(1337929130);
                                i93.b5.G(((j44.b) dVar7).B, (p69.b) g51.r.C(bfVar20, bfVar20.L(gVar11) | bfVar20.N(dVar7), new p69.b() { // from class: j44.r
                                    @Override // p69.b
                                    public final Object invoke() {
                                        byte b56 = b44;
                                        p51.b2 b2Var = p51.b2.B;
                                        d dVar8 = dVar7;
                                        p69.g gVar13 = gVar11;
                                        switch (b56) {
                                            case 0:
                                                gVar13.invoke(((b) dVar8).B);
                                                break;
                                            default:
                                                String str8 = ((c) dVar8).B.D;
                                                if (str8 == null) {
                                                    str8 = "";
                                                }
                                                gVar13.invoke(new cl(str8));
                                                break;
                                        }
                                        return b2Var;
                                    }
                                }), z38 ? 1 : 0, (p69.b) g51.r.C(bfVar20, bfVar20.L(c6Var7) | bfVar20.N(dVar7), new p69.b() { // from class: j44.s
                                    @Override // p69.b
                                    public final Object invoke() {
                                        byte b56 = b44;
                                        p51.b2 b2Var = p51.b2.B;
                                        d dVar8 = dVar7;
                                        c6 c6Var8 = c6Var7;
                                        switch (b56) {
                                            case 0:
                                                c6Var8.setValue(dVar8);
                                                break;
                                            default:
                                                c6Var8.setValue(dVar8);
                                                break;
                                        }
                                        return b2Var;
                                    }
                                }), null, null, bfVar20, 0, 48);
                                bfVar20.Z(false);
                            } else {
                                bfVar20.CD(1337942989);
                                c62.bp bpVar = ((j44.c) dVar7).B;
                                final byte b56 = 1;
                                if (gVar12 == null) {
                                    bfVar20.CD(-1473314688);
                                    bfVar20.Z(false);
                                } else {
                                    bfVar20.CD(-1473314687);
                                    bVar7 = (p69.b) g51.r.C(bfVar20, bfVar20.L(gVar12) | bfVar20.N(dVar7), new p69.b() { // from class: j44.r
                                        @Override // p69.b
                                        public final Object invoke() {
                                            byte b510 = b56;
                                            p51.b2 b2Var = p51.b2.B;
                                            d dVar8 = dVar7;
                                            p69.g gVar13 = gVar12;
                                            switch (b510) {
                                                case 0:
                                                    gVar13.invoke(((b) dVar8).B);
                                                    break;
                                                default:
                                                    String str8 = ((c) dVar8).B.D;
                                                    if (str8 == null) {
                                                        str8 = "";
                                                    }
                                                    gVar13.invoke(new cl(str8));
                                                    break;
                                            }
                                            return b2Var;
                                        }
                                    });
                                    bfVar20.Z(false);
                                }
                                i93.b5.G(bpVar, bVar7, 2, (p69.b) g51.r.C(bfVar20, bfVar20.L(c6Var7) | bfVar20.N(dVar7), new p69.b() { // from class: j44.s
                                    @Override // p69.b
                                    public final Object invoke() {
                                        byte b510 = b56;
                                        p51.b2 b2Var = p51.b2.B;
                                        d dVar8 = dVar7;
                                        c6 c6Var8 = c6Var7;
                                        switch (b510) {
                                            case 0:
                                                c6Var8.setValue(dVar8);
                                                break;
                                            default:
                                                c6Var8.setValue(dVar8);
                                                break;
                                        }
                                        return b2Var;
                                    }
                                }), null, i9.k.G(-446406037, new j34.r(dVar7, (byte) 5), bfVar20), bfVar20, 196992, 16);
                                bfVar20.Z(false);
                            }
                            bfVar20.Z(false);
                        } else {
                            bfVar20.Z(false);
                            if (z37) {
                                bfVar20.CD(2039081113);
                                h12.r.L(g98.w.B(g98.d.F.C, bfVar20, 0), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140058, bfVar20), bVar6, e4.dn.H(j6.s.CF, 1.0f), false, false, null, null, 0, null, null, 0, null, d3Var, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar20, 3080, 0, 0, 134209520);
                                bfVar20.Z(false);
                            } else {
                                bfVar20.CD(2039466195);
                                bfVar20.Z(false);
                            }
                        }
                    }
                } else {
                    bfVar20.C4();
                }
                break;
            default:
                boolean z39 = this.CG;
                p69.b bVar8 = (p69.b) this.CL;
                boolean z40 = this.CK;
                k16.c9 c9Var = (k16.c9) this.CM;
                p69.j jVar2 = (p69.j) this.CN;
                p69.j jVar3 = (p69.j) this.CP;
                String str8 = (String) this.CH;
                p69.k kVar4 = (p69.k) this.CJ;
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                h9.bf bfVar21 = (h9.bf) mVar14;
                if (bfVar21.C1((iIntValue9 & 17) != 16, iIntValue9 & 1)) {
                    if (z39) {
                        bfVar21.CD(1144632622);
                        j93.b3 b3Var2 = j93.b4.B;
                        jDR = j93.b4.B(bfVar21).B.DR();
                    } else {
                        bfVar21.CD(1144633777);
                        j93.b3 b3Var3 = j93.b4.B;
                        jDR = j93.b4.B(bfVar21).DN;
                    }
                    bfVar21.Z(false);
                    k16.h.C(bVar8, z40, h0.bt.B7(0.0f, 55), f04.dp.BH(bfVar21), null, h0.bt.B6(0L, jDR, 0L, jDR, bfVar21, 24966, 0), bVar8 != null ? k16.x.B : j6.s.CF, i9.k.G(1175723571, new i98.bw(c9Var, jVar2, jVar3, str8, kVar4, z39, bVar8, jDR), bfVar21), bfVar21, 12607488);
                } else {
                    bfVar21.C4();
                }
                break;
        }
        return p51.b2.B;
    }

    public /* synthetic */ p8(i97.q1 q1Var, boolean z, boolean z8, String str, p69.b bVar, i97.kx kxVar, i9.d dVar, p69.j jVar) {
        this.CF = (byte) 10;
        this.CL = q1Var;
        this.CG = z;
        this.CK = z8;
        this.CM = str;
        this.CN = bVar;
        this.CP = kxVar;
        this.CH = dVar;
        this.CJ = jVar;
    }

    public /* synthetic */ p8(List list, boolean z, p69.b bVar, e4.d3 d3Var, p69.g gVar, boolean z8, h9.c6 c6Var, p69.g gVar2) {
        this.CF = (byte) 11;
        this.CL = list;
        this.CG = z;
        this.CM = bVar;
        this.CN = d3Var;
        this.CP = gVar;
        this.CK = z8;
        this.CH = c6Var;
        this.CJ = gVar2;
    }

    public /* synthetic */ p8(boolean z, p69.b bVar, boolean z8, k16.c9 c9Var, p69.j jVar, p69.j jVar2, String str, p69.k kVar) {
        this.CF = (byte) 12;
        this.CG = z;
        this.CL = bVar;
        this.CK = z8;
        this.CM = c9Var;
        this.CN = jVar;
        this.CP = jVar2;
        this.CH = str;
        this.CJ = kVar;
    }

    public /* synthetic */ p8(h14.fw fwVar, List list, String str, boolean z, boolean z8, p69.g gVar, p69.g gVar2, j6.w wVar) {
        this.CF = (byte) 6;
        this.CL = fwVar;
        this.CM = list;
        this.CN = str;
        this.CG = z;
        this.CK = z8;
        this.CP = gVar;
        this.CH = gVar2;
        this.CJ = wVar;
    }

    public /* synthetic */ p8(p69.k kVar, String str, String str2, String str3, boolean z, boolean z8, p69.k kVar2, h9.c6 c6Var) {
        this.CF = (byte) 4;
        this.CL = kVar;
        this.CM = str;
        this.CN = str2;
        this.CP = str3;
        this.CG = z;
        this.CK = z8;
        this.CJ = kVar2;
        this.CH = c6Var;
    }

    public /* synthetic */ p8(boolean z, p69.b bVar, h9.c6 c6Var, h9.c6 c6Var2, i9.d dVar, boolean z8, p69.b bVar2, p69.b bVar3) {
        this.CF = (byte) 1;
        this.CG = z;
        this.CL = bVar;
        this.CH = c6Var;
        this.CJ = c6Var2;
        this.CM = dVar;
        this.CK = z8;
        this.CN = bVar2;
        this.CP = bVar3;
    }

    public /* synthetic */ p8(Object obj, Object obj2, boolean z, Object obj3, Object obj4, Object obj5, Object obj6, boolean z8, byte b) {
        this.CF = b;
        this.CL = obj;
        this.CM = obj2;
        this.CG = z;
        this.CN = obj3;
        this.CP = obj4;
        this.CH = obj5;
        this.CJ = obj6;
        this.CK = z8;
    }

    public /* synthetic */ p8(boolean z, Object obj, Object obj2, Object obj3, Object obj4, boolean z8, Object obj5, Object obj6, byte b) {
        this.CF = b;
        this.CG = z;
        this.CL = obj;
        this.CM = obj2;
        this.CN = obj3;
        this.CP = obj4;
        this.CK = z8;
        this.CH = obj5;
        this.CJ = obj6;
    }

    public /* synthetic */ p8(boolean z, Object obj, Object obj2, Object obj3, boolean z8, Object obj4, Object obj5, p51.d dVar, byte b) {
        this.CF = b;
        this.CG = z;
        this.CL = obj;
        this.CM = obj2;
        this.CN = obj3;
        this.CK = z8;
        this.CP = obj4;
        this.CH = obj5;
        this.CJ = dVar;
    }
}
