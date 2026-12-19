package d71;

import d98.bc2;
import j18.bf5;
import j83.v9;
import j83.vb;
import j83.vc;
import j83.vm;
import j83.vq;
import j83.vr;
import j83.vs;
import j84.b31;
import j84.bn0;
import j84.bn6;
import j84.br4;
import java.util.Arrays;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class mp implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;
    public final /* synthetic */ Object K2;
    public final /* synthetic */ Object K3;
    public final /* synthetic */ Object K4;

    public /* synthetic */ mp(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, boolean z, Object obj12, Object obj13, Object obj14, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CL = obj4;
        this.CM = obj5;
        this.CN = obj6;
        this.CP = obj7;
        this.JX = obj8;
        this.JZ = obj9;
        this.K0 = obj10;
        this.K1 = obj11;
        this.CG = z;
        this.K2 = obj12;
        this.K3 = obj13;
        this.K4 = obj14;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:177:0x071e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0738  */
    /* JADX WARN: Code duplicated, block: B:35:0x0164  */
    /* JADX WARN: Code duplicated, block: B:87:0x0306  */
    /* JADX WARN: Code duplicated, block: B:92:0x0339  */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        String strR;
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        j6.w wVarR;
        h9.cs[] csVarArrBP;
        h9.bf bfVar;
        int i;
        String str;
        p69.b bVar;
        boolean z12;
        f44.kb kbVar;
        switch (this.CF) {
            case 0:
                boolean z13 = this.CG;
                d69.f6 f6Var = (d69.f6) this.CH;
                String str2 = (String) this.CJ;
                String str3 = (String) this.CK;
                k3.bd bdVar = (k3.bd) this.CL;
                final d69.f0 f0Var = (d69.f0) this.CM;
                final d69.g1 g1Var = (d69.g1) this.CN;
                d68.c8 c8Var = (d68.c8) this.CP;
                r5 r5Var = (r5) this.JX;
                b2 b2Var = (b2) this.JZ;
                final p69.b bVar2 = (p69.b) this.K0;
                final p69.b bVar3 = (p69.b) this.K1;
                d69.fq fqVar = (d69.fq) this.K2;
                p69.g gVar = (p69.g) this.K3;
                k61.cp cpVar = (k61.cp) this.K4;
                h9.m mVar = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                d69.f4 f4Var = d69.f4.CH;
                if (g51.d.J9(mVar, iIntValue)) {
                    if (z13) {
                        h9.bf bfVar2 = (h9.bf) mVar;
                        bfVar2.CD(-206491909);
                        if (f6Var.equals(f4Var) && str3 != null) {
                            bfVar2.CD(-1537020711);
                            z11 = false;
                            strR = hw.R(f6Var, str3, bfVar2, 0);
                            bfVar2.Z(false);
                        } else if (!f6Var.equals(d69.f5.CH) || str2 == null) {
                            bfVar2.CD(-1537015816);
                            z11 = false;
                            strR = hw.R(f6Var, str2, bfVar2, 0);
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-1537017064);
                            strR = hw.R(f4Var, str2, bfVar2, 6);
                            z11 = false;
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(z11);
                    } else {
                        h9.bf bfVar3 = (h9.bf) mVar;
                        bfVar3.CD(-206489533);
                        strR = hw.R(f4Var, str2, bfVar3, 6);
                        bfVar3.Z(false);
                    }
                    mw mtVar = bdVar != null ? new mt(bdVar) : str2 != null ? ms.CH : mv.CH;
                    d69.b2 b2VarH = f0Var.H();
                    if (f0Var.B5()) {
                        b2VarH = null;
                    }
                    if (g1Var.BX(c8Var)) {
                        z = f0Var.B5() ? false : true;
                    }
                    boolean zBB = g1.BB(g1Var, f0Var);
                    j6.w wVarC = r5Var.C("bar", mVar, 6);
                    i9.d dVarG = null;
                    if (b2Var != null) {
                        b2 b2Var2 = b2Var;
                        if (!z13) {
                            b2Var2 = null;
                        }
                        if (b2Var2 != null) {
                            dVarG = fd.G(g1Var, f0Var, b2Var2);
                        }
                    }
                    if (b2Var != null) {
                        z8 = z13;
                    }
                    if (g1Var.M0.contains(d68.bg.Report)) {
                        z10 = ((Boolean) f0Var.L9.getValue()).booleanValue() ? false : true;
                    }
                    boolean zR = f0Var.R();
                    h9.bf bfVar4 = (h9.bf) mVar;
                    final byte b = 0;
                    p69.b bVar4 = (p69.b) g51.r.C(bfVar4, bfVar4.L(f0Var) | bfVar4.L(g1Var) | bfVar4.L(bVar2), new p69.b() { // from class: d71.mh
                        @Override // p69.b
                        public final Object invoke() {
                            byte b44 = b;
                            p51.b2 b2Var3 = p51.b2.B;
                            d69.g1 g1Var2 = g1Var;
                            d69.f0 f0Var2 = f0Var;
                            p69.b bVar5 = bVar2;
                            switch (b44) {
                                case 0:
                                    if (!f0Var2.B6()) {
                                        bVar5.invoke();
                                    } else {
                                        g1.B6(g1Var2, f0Var2, true);
                                    }
                                    break;
                                default:
                                    if (!f0Var2.B6()) {
                                        bVar5.invoke();
                                    } else {
                                        g1.B6(g1Var2, f0Var2, true);
                                    }
                                    break;
                            }
                            return b2Var3;
                        }
                    });
                    final byte b44 = 1;
                    p69.b bVar5 = (p69.b) g51.r.C(bfVar4, bfVar4.L(f0Var) | bfVar4.L(g1Var) | bfVar4.L(bVar3), new p69.b() { // from class: d71.mh
                        @Override // p69.b
                        public final Object invoke() {
                            byte b410 = b44;
                            p51.b2 b2Var3 = p51.b2.B;
                            d69.g1 g1Var2 = g1Var;
                            d69.f0 f0Var2 = f0Var;
                            p69.b bVar6 = bVar3;
                            switch (b410) {
                                case 0:
                                    if (!f0Var2.B6()) {
                                        bVar6.invoke();
                                    } else {
                                        g1.B6(g1Var2, f0Var2, true);
                                    }
                                    break;
                                default:
                                    if (!f0Var2.B6()) {
                                        bVar6.invoke();
                                    } else {
                                        g1.B6(g1Var2, f0Var2, true);
                                    }
                                    break;
                            }
                            return b2Var3;
                        }
                    });
                    b19.f fVar = new b19.f();
                    fVar.CF = z10;
                    fVar.CG = zR;
                    fVar.CH = bVar4;
                    fVar.CJ = bVar5;
                    if (z13) {
                        fVar = null;
                    }
                    g1.B2(strR, mtVar, b2VarH, z, zBB, (p69.b) g51.r.C(bfVar4, bfVar4.L(f0Var) | bfVar4.L(g1Var) | bfVar4.L(fqVar), new d67.l((Object) g1Var, (Object) f0Var, (Object) fqVar, (byte) 26)), (p69.b) g51.r.C(bfVar4, bfVar4.L(f0Var) | bfVar4.L(g1Var) | bfVar4.L(gVar), new d67.l((Object) g1Var, (Object) f0Var, (Object) gVar, (byte) 27)), wVarC, cpVar, fVar, dVarG, z8, bfVar4, 134217728, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return p51.b2.B;
            case 1:
                j6.w wVar = (j6.w) this.CH;
                d5.cz czVar = (d5.cz) this.CJ;
                e89.kk kkVar = (e89.kk) this.CK;
                e99.bs bsVar = (e99.bs) this.CL;
                e99.dt dtVar = (e99.dt) this.CM;
                f00.v vVar = dtVar.CF;
                f07.br brVar = (f07.br) this.CN;
                e99.t tVar = (e99.t) this.CP;
                e4.cz czVar2 = (e4.cz) this.JX;
                e89.lk lkVar = (e89.lk) this.JZ;
                d79.bs bsVar2 = (d79.bs) this.K0;
                e52.ft ftVar = (e52.ft) this.K1;
                boolean z14 = this.CG;
                h9.c6 c6Var = (h9.c6) this.K2;
                bc2 bc2Var = (bc2) this.K3;
                j6.w wVar2 = (j6.w) this.K4;
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    j6.s sVar = j6.s.CF;
                    j6.w wVarB = d5.d0.B(d5.t.Q(sVar, e0.ds.CF).TS(wVar), czVar);
                    h9.bf bfVar5 = (h9.bf) mVar2;
                    if (kkVar == null) {
                        bfVar5.CD(-1226747153);
                        bfVar5.Z(false);
                        wVarR = sVar;
                    } else {
                        bfVar5.CD(-1226746377);
                        wVarR = m1.x.R(sVar, (p69.g) ((p70.m) g51.r.C(bfVar5, bfVar5.L(kkVar), new e98.bj(1, kkVar, null, "", "62496aca6ba7", 0, (byte) 4))));
                        bfVar5.Z(false);
                    }
                    g51.h.B(mVar2, wVarB.TS(wVarR).TS(bsVar.K), e4.z.D(j6.c.CF, false));
                    e4.b3 b3Var = e4.b3.B;
                    f00.r rVarBT = vVar.BT();
                    if (rVarBT == null) {
                        h9.bf bfVar6 = (h9.bf) mVar2;
                        bfVar6.CD(-324504943);
                        bfVar6.Z(false);
                        csVarArrBP = null;
                    } else {
                        h9.bf bfVar7 = (h9.bf) mVar2;
                        bfVar7.CD(1513552752);
                        csVarArrBP = rVarBT.BP(mVar2);
                        bfVar7.Z(false);
                    }
                    if (csVarArrBP == null) {
                        csVarArrBP = new h9.cs[0];
                    }
                    h9.j.D((h9.cs[]) Arrays.copyOf(csVarArrBP, csVarArrBP.length), i9.k.G(1099583649, new e99.b1(czVar2, dtVar, tVar, lkVar, bsVar, kkVar, bsVar2, ftVar, brVar, z14, c6Var, bc2Var, czVar, wVar2), mVar2), mVar2, 48);
                    if (brVar != null) {
                        bfVar = (h9.bf) mVar2;
                        bfVar.CD(1513635569);
                        f07.bg.B(brVar, vVar.S(mVar2).JZ, b3Var.C(sVar), (p69.g) g51.r.C(mVar2, bfVar.L(tVar), new e99.n(tVar, (byte) 5)), mVar2, 0, 0);
                    } else {
                        bfVar = (h9.bf) mVar2;
                        bfVar.CD(-321768479);
                    }
                    bfVar.Z(false);
                    h9.bf bfVar8 = (h9.bf) mVar2;
                    e29.bz bzVar = (e29.bz) bfVar8.Q(e29.c0.F);
                    if (bzVar == null) {
                        bfVar8.CD(-321730691);
                    } else {
                        bfVar8.CD(1513642244);
                        bzVar.B(b3Var.C(sVar), mVar2, 0);
                    }
                    bfVar8.Z(false);
                    bfVar8.Z(true);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return p51.b2.B;
            case 2:
                j84.fn fnVar = (j84.fn) this.CH;
                boolean z15 = this.CG;
                j6.w wVar3 = (j6.w) this.CJ;
                o6.d dVar = (o6.d) this.CK;
                h9.c6 c6Var2 = (h9.c6) this.CL;
                e4.f2 f2Var = (e4.f2) this.CM;
                d5.dl dlVar = (d5.dl) this.CN;
                m1.bh[] bhVarArr = (m1.bh[]) this.CP;
                h9.c6 c6Var3 = (h9.c6) this.JX;
                h9.cf cfVar = (h9.cf) this.JZ;
                h9.cf cfVar2 = (h9.cf) this.K0;
                e0.b7 b7Var = (e0.b7) this.K1;
                i9.d dVar2 = (i9.d) this.K2;
                p70.m mVar3 = (p70.m) this.K3;
                p69.j jVar = (p69.j) this.K4;
                h9.m mVar4 = (h9.m) obj;
                if (g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    h9.j.C(e0.b9.B.B(fnVar), i9.k.G(-734302421, new e99.b1(z15, wVar3, dVar, c6Var2, f2Var, dlVar, bhVarArr, c6Var3, cfVar, cfVar2, b7Var, dVar2, mVar3, jVar), mVar4), mVar4, 56);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return p51.b2.B;
            case 3:
                List list = (List) this.CH;
                boolean z16 = this.CG;
                j84.kh khVar = (j84.kh) this.CL;
                p69.g gVar2 = (p69.g) this.K3;
                Integer num = (Integer) this.CM;
                String str4 = (String) this.CJ;
                String str5 = (String) this.CK;
                p69.g gVar3 = (p69.g) this.CN;
                p69.g gVar4 = (p69.g) this.CP;
                p69.g gVar5 = (p69.g) this.JX;
                Integer num2 = (Integer) this.JZ;
                String str6 = (String) this.K0;
                p69.g gVar6 = (p69.g) this.K1;
                d5.cc ccVar = (d5.cc) this.K2;
                p69.g gVar7 = (p69.g) this.K4;
                h9.m mVar5 = (h9.m) obj;
                if (g51.d.J9(mVar5, ((Integer) obj2).intValue())) {
                    int size = list.size();
                    for (int i24 = 0; i24 < size; i24++) {
                        if (((j84.cb) list.get(i24)).K0 != 3) {
                            h9.bf bfVar9 = (h9.bf) mVar5;
                            bfVar9.CD(395641156);
                            if (z16 && ((j84.cb) list.get(i24)).K0 == 2) {
                                int iOrdinal = khVar.ordinal();
                                i = R.string._0_resource_name_obfuscated_res_0x7f1424c1;
                                if (iOrdinal != 0) {
                                    i = R.string._0_resource_name_obfuscated_res_0x7f1424c0;
                                    if (iOrdinal != 1 && iOrdinal != 2) {
                                        i = R.string._0_resource_name_obfuscated_res_0x7f1424bc;
                                    }
                                }
                            } else {
                                i = R.string._0_resource_name_obfuscated_res_0x7f1424bc;
                            }
                            String strT = g35.f.T(i, new Object[]{((j84.cb) list.get(i24)).K2, ((j84.cb) list.get(i24)).K4}, bfVar9);
                            boolean zBooleanValue = ((Boolean) gVar2.invoke(Integer.valueOf(i24))).booleanValue();
                            if (num != null) {
                                str = str4;
                                if (i24 != num.intValue()) {
                                    str = str5;
                                }
                            } else {
                                str = str5;
                            }
                            boolean zBooleanValue2 = ((Boolean) gVar3.invoke(Integer.valueOf(i24))).booleanValue();
                            j6.w wVarF = k51.ft.F(n1.x.C(k1.d.N(m1.x.Q(j6.s.CF, new j84.kg(i24)).TS((j6.w) gVar4.invoke(Integer.valueOf(i24))), (p69.g) g51.r.C(bfVar9, bfVar9.L(gVar5) | bfVar9.J(i24), new d89.hm(gVar5, i24, (byte) 6))), false, (p69.g) g51.r.C(bfVar9, bfVar9.L(strT) | bfVar9.J(i24) | bfVar9.L(num2), new h50.b2((Object) strT, i24, (Object) num2, (byte) 8))), (p69.b) g51.r.C(bfVar9, bfVar9.L(gVar3) | bfVar9.J(i24), new e34.d(gVar3, i24, (byte) 23)));
                            String str7 = str;
                            if (zBooleanValue) {
                                str7 = str6;
                            }
                            if (!zBooleanValue || zBooleanValue2) {
                                bfVar9.CD(398049173);
                                bfVar9.Z(false);
                                bVar = null;
                            } else {
                                bfVar9.CD(398020003);
                                bVar = (p69.b) g51.r.C(bfVar9, bfVar9.L(gVar6) | bfVar9.J(i24), new e34.d(gVar6, i24, (byte) 24));
                                bfVar9.Z(false);
                            }
                            e4.z.B(k56.cr.Q(wVarF, null, ccVar, false, str7, new n1.r(0), str, bVar, false, (p69.b) g51.r.C(bfVar9, bfVar9.L(gVar7) | bfVar9.J(i24), new e34.d(gVar7, i24, (byte) 25)), 388), bfVar9, 0);
                            bfVar9.Z(false);
                        } else {
                            h9.bf bfVar10 = (h9.bf) mVar5;
                            bfVar10.CD(398122458);
                            bfVar10.Z(false);
                        }
                    }
                } else {
                    ((h9.bf) mVar5).C4();
                }
                return p51.b2.B;
            case 4:
                vs vsVar = (vs) this.CH;
                j81.pj pjVar = (j81.pj) this.CJ;
                k51.bz bzVar2 = (k51.bz) this.CK;
                boolean z17 = this.CG;
                bn0 bn0Var = (bn0) this.CL;
                h9.c6 c6Var4 = (h9.c6) this.CM;
                vm vmVar = (vm) this.CN;
                h14.fw fwVar = (h14.fw) this.CP;
                j6.w wVar4 = (j6.w) this.JX;
                i9.d dVar3 = (i9.d) this.JZ;
                k61.cp cpVar2 = (k61.cp) this.K4;
                d89.kx kxVar = (d89.kx) this.K0;
                p69.g gVar8 = (p69.g) this.K3;
                k61.cc ccVar2 = (k61.cc) this.K1;
                h9.cf cfVar3 = (h9.cf) this.K2;
                h9.m mVar6 = (h9.m) obj;
                if (g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    h9.bf bfVar11 = (h9.bf) mVar6;
                    bfVar11.C8(791708019, bfVar11.BK(p70.b8.B(vsVar.getClass()), pjVar));
                    d5.dl dlVarB0 = d5.t.B0(0, bfVar11, 0, 1);
                    Object objBV = bfVar11.BV();
                    h9.bs bsVar3 = h9.l.B;
                    if (objBV == bsVar3) {
                        objBV = h9.j.B0(bfVar11);
                        bfVar11.CQ(objBV);
                    }
                    p90.b8 b8Var = (p90.b8) objBV;
                    Object objBV2 = bfVar11.BV();
                    if (objBV2 == bsVar3) {
                        objBV2 = bf5.F(bfVar11);
                    }
                    b31 b31Var = (b31) objBV2;
                    Object objBV3 = bfVar11.BV();
                    if (objBV3 == bsVar3) {
                        objBV3 = h9.j.BH(pjVar);
                        bfVar11.CQ(objBV3);
                    }
                    h9.c6 c6Var5 = (h9.c6) objBV3;
                    Object objBV4 = bfVar11.BV();
                    Object obj3 = objBV4;
                    if (objBV4 == bsVar3) {
                        boolean[] zArr = {false};
                        bfVar11.CQ(zArr);
                        obj3 = zArr;
                    }
                    boolean[] zArr2 = (boolean[]) obj3;
                    b31 b31Var2 = (b31) bfVar11.Q(j85.j0.C);
                    if (b31Var2 == null) {
                        bfVar11.CD(-1226316344);
                        bfVar11.Z(false);
                    } else {
                        bfVar11.CD(-1226316343);
                        if (!((Boolean) c6Var4.getValue()).booleanValue()) {
                            z12 = z17 ? false : true;
                        }
                        bn6.B(dlVarB0, b31Var, b31Var2, z12, bn0Var, true, false, false, null, bfVar11, 197184, 448);
                        bfVar11.Z(false);
                    }
                    String strD = null;
                    g51.h.B(bfVar11, k51.c0.G(e4.dn.F(j6.s.CF, 1.0f).TS(b31Var.C), bzVar2, bfVar11, 0), e4.z.D(j6.c.CF, false));
                    i9.d dVar4 = null;
                    if (!(vsVar instanceof vr) && (dVar4 = j84.kl.B1) == null) {
                        dVar4 = new i9.d(107519570, new j84.kk((byte) 17), false);
                        j84.kl.B1 = dVar4;
                    }
                    String strBH = br4.BH(vmVar);
                    vs vsVar2 = vmVar.CH;
                    d89.kx kxVar2 = vmVar.CF;
                    if (vsVar2 == null) {
                        o80.k.X();
                        return null;
                    }
                    if (vsVar2 instanceof vq) {
                        vc vcVar = (vc) kxVar2.F;
                        if (((vq) vsVar2).G) {
                            vcVar = null;
                        }
                        if (vcVar != null) {
                            strD = vcVar instanceof v9 ? ((v9) vcVar).B : ((vb) vcVar).B;
                        }
                    } else if ((vsVar2 instanceof vr) && (kbVar = (f44.kb) kxVar2.P) != null) {
                        if (((vr) vsVar2).C()) {
                            kbVar = null;
                        }
                        if (kbVar != null) {
                            strD = kbVar.D(((vr) vmVar.CH).B);
                        }
                    }
                    j85.hr.P(4, strBH, strD != null ? new j85.dl(strD, null, 14) : j85.dj.CH, h14.fw.B(fwVar, 0.0f, 0.0f, 29), dVar4, null, 2, j85.hr.BW(bfVar11), false, 0.0f, dlVarB0, wVar4, null, 0, null, null, null, null, null, false, 0, null, null, null, 1, false, i9.k.G(-91007503, new e50.b0(vsVar, dVar3, bzVar2, cpVar2, kxVar, gVar8, ccVar2, b8Var, dlVarB0, pjVar, zArr2, cfVar3, c6Var5), bfVar11), bfVar11, 1572870, 0, 1597440, 50328352);
                    bfVar11.Z(true);
                    bfVar11.Z(false);
                } else {
                    ((h9.bf) mVar6).C4();
                }
                return p51.b2.B;
            default:
                k56.bk bkVar = (k56.bk) this.CH;
                final j6.w wVar5 = (j6.w) this.CJ;
                final j6.w wVar6 = (j6.w) this.CK;
                final j6.w wVar7 = (j6.w) this.CL;
                final j6.w wVar8 = (j6.w) this.CM;
                final j6.w wVar9 = (j6.w) this.CN;
                final j6.w wVar10 = (j6.w) this.CP;
                final k56.kp kpVar = (k56.kp) this.JX;
                final j6.w wVar11 = (j6.w) this.JZ;
                final e6.b8 b8Var2 = (e6.b8) this.K0;
                final e4.cz czVar3 = (e4.cz) this.K1;
                final boolean z18 = this.CG;
                final e4.p pVar = (e4.p) this.K2;
                final p69.g gVar9 = (p69.g) this.K3;
                final e0.b7 b7Var2 = (e0.b7) this.K4;
                h9.m mVar7 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar12 = (h9.bf) mVar7;
                if (bfVar12.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    h9.j.C(e0.b9.B.B(bkVar), i9.k.G(422415452, new p69.j() { // from class: k56.hg
                        @Override // p69.j
                        public final Object invoke(Object obj4, Object obj5) {
                            h9.m mVar8 = (h9.m) obj4;
                            int iIntValue3 = ((Integer) obj5).intValue();
                            h9.bf bfVar13 = (h9.bf) mVar8;
                            if (bfVar13.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                                j6.w wVarTS = l7.h.B(wVar5.TS(wVar6).TS(wVar7).TS(wVar8).TS(wVar9).TS(wVar10), kpVar, null).TS(wVar11).TS(md.CF);
                                p69.g gVar10 = gVar9;
                                boolean zL = bfVar13.L(gVar10);
                                e0.b7 b7Var3 = b7Var2;
                                boolean zL2 = zL | bfVar13.L(b7Var3);
                                Object objBV5 = bfVar13.BV();
                                if (zL2 || objBV5 == h9.l.B) {
                                    objBV5 = new f27.bk(gVar10, b7Var3, (byte) 4);
                                    bfVar13.CQ(objBV5);
                                }
                                d72.nr.F(wVarTS, b8Var2, czVar3, z18, pVar, null, null, false, null, null, (p69.g) objBV5, bfVar13, 0, 0, 992);
                            } else {
                                bfVar13.C4();
                            }
                            return p51.b2.B;
                        }
                    }, bfVar12), bfVar12, 56);
                } else {
                    bfVar12.C4();
                }
                return p51.b2.B;
        }
    }

    public /* synthetic */ mp(d68.c8 c8Var, d69.f0 f0Var, d69.f6 f6Var, d69.fq fqVar, d69.g1 g1Var, b2 b2Var, r5 r5Var, String str, String str2, k3.bd bdVar, k61.cp cpVar, p69.b bVar, p69.b bVar2, p69.g gVar, boolean z) {
        this.CF = (byte) 0;
        this.CG = z;
        this.CH = f6Var;
        this.CJ = str;
        this.CK = str2;
        this.CL = bdVar;
        this.CM = f0Var;
        this.CN = g1Var;
        this.CP = c8Var;
        this.JX = r5Var;
        this.JZ = b2Var;
        this.K0 = bVar;
        this.K1 = bVar2;
        this.K2 = fqVar;
        this.K3 = gVar;
        this.K4 = cpVar;
    }

    public /* synthetic */ mp(vs vsVar, j81.pj pjVar, k51.bz bzVar, boolean z, bn0 bn0Var, h9.c6 c6Var, vm vmVar, h14.fw fwVar, j6.w wVar, i9.d dVar, k61.cp cpVar, d89.kx kxVar, p69.g gVar, k61.h hVar, h9.cf cfVar) {
        this.CF = (byte) 4;
        this.CH = vsVar;
        this.CJ = pjVar;
        this.CK = bzVar;
        this.CG = z;
        this.CL = bn0Var;
        this.CM = c6Var;
        this.CN = vmVar;
        this.CP = fwVar;
        this.JX = wVar;
        this.JZ = dVar;
        this.K4 = cpVar;
        this.K0 = kxVar;
        this.K3 = gVar;
        this.K1 = hVar;
        this.K2 = cfVar;
    }

    public /* synthetic */ mp(j84.fn fnVar, boolean z, j6.w wVar, o6.d dVar, h9.c6 c6Var, e4.f fVar, d5.dl dlVar, m1.bh[] bhVarArr, h9.c6 c6Var2, h9.cf cfVar, h9.cf cfVar2, e0.b7 b7Var, i9.d dVar2, p70.m mVar, p69.j jVar) {
        this.CF = (byte) 2;
        this.CH = fnVar;
        this.CG = z;
        this.CJ = wVar;
        this.CK = dVar;
        this.CL = c6Var;
        this.CM = fVar;
        this.CN = dlVar;
        this.CP = bhVarArr;
        this.JX = c6Var2;
        this.JZ = cfVar;
        this.K0 = cfVar2;
        this.K1 = b7Var;
        this.K2 = dVar2;
        this.K3 = mVar;
        this.K4 = jVar;
    }

    public /* synthetic */ mp(List list, boolean z, j84.kh khVar, p69.g gVar, Integer num, String str, String str2, p69.g gVar2, p69.g gVar3, p69.g gVar4, Integer num2, String str3, p69.g gVar5, d5.cc ccVar, p69.g gVar6) {
        this.CF = (byte) 3;
        this.CH = list;
        this.CG = z;
        this.CL = khVar;
        this.K3 = gVar;
        this.CM = num;
        this.CJ = str;
        this.CK = str2;
        this.CN = gVar2;
        this.CP = gVar3;
        this.JX = gVar4;
        this.JZ = num2;
        this.K0 = str3;
        this.K1 = gVar5;
        this.K2 = ccVar;
        this.K4 = gVar6;
    }
}
