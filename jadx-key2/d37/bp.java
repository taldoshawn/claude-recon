package d37;

import d54.b27;
import d54.b54;
import d54.b59;
import d54.b60;
import d54.bc4;
import d54.bf9;
import d54.bl7;
import d54.n7;
import d54.tl;
import d54.vw;
import d54.xf;
import d54.xg;
import d54.xw;
import d54.zq;
import d54.zv;
import d98.b55;
import d98.mm;
import e89.pc;
import e89.pd;
import e89.r2;
import e89.r4;
import e92.lz;
import f16.b09;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k56.ng;
import k56.nj;
import m90.jk;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bp implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ bp(p69.b bVar, p69.b bVar2) {
        this.CF = (byte) 11;
        this.CH = bVar;
        this.CG = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:149:0x040a  */
    /* JADX WARN: Code duplicated, block: B:164:0x0486  */
    /* JADX WARN: Code duplicated, block: B:167:0x048e  */
    /* JADX WARN: Code duplicated, block: B:172:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:288:0x049e A[SYNTHETIC] */
    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        j6.w wVar;
        boolean zBooleanValue;
        h03.bg bgVar;
        h03.bg bgVar2;
        Object obj3;
        bc4 bc4Var;
        int size;
        int i;
        Object obj4;
        bc4 bc4Var2;
        boolean z;
        boolean z8;
        l04.bb bbVar;
        byte b = this.CF;
        h9.bs bsVar = h9.l.B;
        p51.b2 b2Var = p51.b2.B;
        Object obj5 = this.CH;
        Object obj6 = this.CG;
        byte b44 = 8;
        int i24 = 0;
        byte b56 = 6;
        byte b78 = 0;
        byte b88 = 1;
        final byte b100 = 2;
        switch (b) {
            case 0:
                d44.g2.B1((d44.g2) obj6, (l04.fd) obj, (String) obj2, (g74.b1) ((p69.b) obj5).invoke(), null, null, 52);
                return b2Var;
            case 1:
                ((d44.h4) obj6).B((l04.fd) obj, (d44.bb) obj2, ((d44.fp) obj5).B);
                return b2Var;
            case 2:
                p69.b bVar = (p69.b) obj5;
                ((Integer) obj2).getClass();
                h9.bf bfVar = (h9.bf) ((h9.m) obj);
                bfVar.CD(-725259467);
                List listV = p52.v.V(((i59.b) ((d45.bh) obj6).K3).B() ? new g82.l(g98.d.F.J, "Internal Settings", (j6.w) null, false, false, (String) null, false, 0, (String) null, (String) null, (String) null, (p69.j) null, (Object) null, (p69.k) null, bVar, 32764) : null);
                bfVar.Z(false);
                return listV;
            case 3:
                cf cfVar = (cf) obj6;
                l08.j jVar = (l08.j) obj5;
                h9.m mVar = (h9.m) obj;
                if (g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    j93.d8.B(false, null, i9.k.G(356126639, new b63.k(cfVar, jVar, b56), mVar), mVar, 384, 3);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 4:
                cf cfVar2 = (cf) obj6;
                p69.b bVar2 = (p69.b) obj5;
                h9.m mVar2 = (h9.m) obj;
                if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (cfVar2 == null) {
                        bfVar2.CD(1341566784);
                    } else {
                        bfVar2.CD(1290202337);
                        cfVar2.C(bVar2, bfVar2, 0);
                    }
                    bfVar2.Z(false);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 5:
                n nVar = (n) obj6;
                i9.d dVar = (i9.d) obj5;
                h9.m mVar3 = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar3 = (h9.bf) mVar3;
                if (bfVar3.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    f89.t.K(bfVar3, 0);
                    d48.cz.S(nVar, dVar, bfVar3, 8);
                } else {
                    bfVar3.C4();
                }
                return b2Var;
            case 6:
                ng ngVar = (ng) obj6;
                i9.d dVar2 = (i9.d) obj5;
                h9.m mVar4 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar4 = (h9.bf) mVar4;
                if (bfVar4.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    nj.B(ngVar, dVar2, bfVar4, 8);
                } else {
                    bfVar4.C4();
                }
                return b2Var;
            case 7:
                i9.d dVar3 = (i9.d) obj6;
                final h48.ff ffVar = (h48.ff) obj5;
                h9.m mVar5 = (h9.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                h9.bf bfVar5 = (h9.bf) mVar5;
                if (bfVar5.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    j6.w wVar2 = j6.s.CF;
                    if (ffVar == null) {
                        bfVar5.CD(573374283);
                        wVar = null;
                    } else {
                        bfVar5.CD(1542516598);
                        j93.b3 b3Var = j93.b4.B;
                        j93.x xVarB = j93.b4.B(bfVar5);
                        final k7.c cVarB0 = k3.k.B0(bfVar5);
                        boolean zL = bfVar5.L(ffVar);
                        Object objBV = bfVar5.BV();
                        Object obj7 = objBV;
                        if (zL || objBV == bsVar) {
                            final boolean z10 = false ? 1 : 0;
                            p69.g gVar = new p69.g() { // from class: h48.fb
                                @Override // p69.g
                                public final Object invoke(Object obj8) {
                                    byte b101 = z10;
                                    p51.b2 b2Var2 = p51.b2.B;
                                    ff ffVar2 = ffVar;
                                    switch (b101) {
                                        case 0:
                                            return new b7.f(ffVar2, (byte) 25);
                                        case 1:
                                            ffVar2.G = (m1.bh) obj8;
                                            return b2Var2;
                                        default:
                                            k3.bx bxVar = (k3.bx) obj8;
                                            int iG = ffVar2.G();
                                            float fFloatValue = ((Number) ffVar2.D.G()).floatValue();
                                            bxVar.L(iG - (fFloatValue != 0.0f ? p72.c.D(fFloatValue * ((float) ffVar2.G())) : 0) <= 0 ? 0 : 1);
                                            return b2Var2;
                                    }
                                }
                            };
                            bfVar5.CQ(gVar);
                            obj7 = gVar;
                        }
                        h9.j.J(ffVar, (p69.g) obj7, bfVar5);
                        boolean zL2 = bfVar5.L(xVarB) | bfVar5.L(cVarB0);
                        Object objBV2 = bfVar5.BV();
                        Object obj8 = objBV2;
                        if (zL2 || objBV2 == bsVar) {
                            j93.s sVar = xVarB.B;
                            boolean z11 = xVarB.C;
                            final long jD = k3.b1.D(sVar.F3(), 1.0f);
                            final long jX = jD;
                            if (!z11) {
                                jX = k3.k.X(xVarB.D3, jD, 0.18f);
                            }
                            final float f = z11 ? 0.4f : 0.2f;
                            final byte b101 = 1;
                            j6.w wVarS = k3.k.S(k0.l.J(m1.x.T(wVar2, new p69.g() { // from class: h48.fb
                                @Override // p69.g
                                public final Object invoke(Object obj9) {
                                    byte b102 = b101;
                                    p51.b2 b2Var2 = p51.b2.B;
                                    ff ffVar2 = ffVar;
                                    switch (b102) {
                                        case 0:
                                            return new b7.f(ffVar2, (byte) 25);
                                        case 1:
                                            ffVar2.G = (m1.bh) obj9;
                                            return b2Var2;
                                        default:
                                            k3.bx bxVar = (k3.bx) obj9;
                                            int iG = ffVar2.G();
                                            float fFloatValue = ((Number) ffVar2.D.G()).floatValue();
                                            bxVar.L(iG - (fFloatValue != 0.0f ? p72.c.D(fFloatValue * ((float) ffVar2.G())) : 0) <= 0 ? 0 : 1);
                                            return b2Var2;
                                    }
                                }
                            }), new p69.g() { // from class: h48.fc
                                @Override // p69.g
                                public final Object invoke(Object obj9) throws Throwable {
                                    long j = jX;
                                    long j30 = jD;
                                    float f22 = f;
                                    k6.f fVar = (k6.f) obj9;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.J() >> 32));
                                    ff ffVar2 = ffVar;
                                    ffVar2.F = fIntBitsToFloat;
                                    float F = ffVar2.F();
                                    p51.b2 b2Var2 = p51.b2.B;
                                    if (F == 0.0f) {
                                        fVar.F1();
                                        return b2Var2;
                                    }
                                    float fC4 = jk.C4(1.0f, Float.intBitsToFloat((int) (fVar.J() >> 32)) < fVar.D9(fj.C) ? 0.93f : 0.97f, ffVar2.F());
                                    j93.b4.B.getClass();
                                    float fD9 = fVar.D9(j93.b3.P);
                                    float f59 = 3.0f * F;
                                    if (f59 > 1.0f) {
                                        f59 = 1.0f;
                                    }
                                    float f83 = fD9 * f59;
                                    k7.c cVar = cVarB0;
                                    cVar.Q(fC4);
                                    cVar.R(fC4);
                                    cVar.P(f83, 0L, 9205357640488583168L);
                                    cVar.L(true);
                                    fVar.DM(o6.p.B2(fVar.J()), cVar, new fd(fVar, (byte) 0));
                                    int iG = ffVar2.G();
                                    float fFloatValue = ((Number) ffVar2.D.G()).floatValue();
                                    float fD = (iG - (fFloatValue != 0.0f ? p72.c.D(fFloatValue * ffVar2.G()) : 0)) - fVar.D9(fj.D);
                                    if (fD < 0.0f) {
                                        fD = 0.0f;
                                    }
                                    boolean z12 = fVar.getLayoutDirection() == o6.r.CG;
                                    float f100 = fD;
                                    if (z12) {
                                        f100 = 0.0f;
                                    }
                                    float fIntBitsToFloat2 = z12 ? Float.intBitsToFloat((int) (fVar.J() >> 32)) - fD : Float.intBitsToFloat((int) (fVar.J() >> 32));
                                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (fVar.J() & 4294967295L));
                                    j7.c cVarDG = fVar.DG();
                                    long jS = cVarDG.S();
                                    cVarDG.L().B();
                                    try {
                                        ((k6.d) cVarDG.CG).C(f100, 0.0f, fIntBitsToFloat2, fIntBitsToFloat3, 1);
                                        fj.C(fVar, j, fC4, f83 * fC4);
                                        k26.b0.S(fVar, cVar);
                                        try {
                                            k6.h.DJ(fVar, j30, 0L, 0L, f22 * F, null, null, 0, 118);
                                            d37.b5.B1(cVarDG, jS);
                                            return b2Var2;
                                        } catch (Throwable th) {
                                            th = th;
                                            d37.b5.B1(cVarDG, jS);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                            }), new p69.g() { // from class: h48.fb
                                @Override // p69.g
                                public final Object invoke(Object obj9) {
                                    byte b102 = b100;
                                    p51.b2 b2Var2 = p51.b2.B;
                                    ff ffVar2 = ffVar;
                                    switch (b102) {
                                        case 0:
                                            return new b7.f(ffVar2, (byte) 25);
                                        case 1:
                                            ffVar2.G = (m1.bh) obj9;
                                            return b2Var2;
                                        default:
                                            k3.bx bxVar = (k3.bx) obj9;
                                            int iG = ffVar2.G();
                                            float fFloatValue = ((Number) ffVar2.D.G()).floatValue();
                                            bxVar.L(iG - (fFloatValue != 0.0f ? p72.c.D(fFloatValue * ((float) ffVar2.G())) : 0) <= 0 ? 0 : 1);
                                            return b2Var2;
                                    }
                                }
                            });
                            bfVar5.CQ(wVarS);
                            obj8 = wVarS;
                        }
                        wVar = (j6.w) obj8;
                    }
                    bfVar5.Z(false);
                    if (wVar != null) {
                        wVar2 = wVar;
                    }
                    dVar3.invoke(wVar2, bfVar5, 0);
                } else {
                    bfVar5.C4();
                }
                return b2Var;
            case 8:
                d50.d7 d7Var = (d50.d7) obj6;
                i9.d dVar4 = (i9.d) obj5;
                h9.m mVar6 = (h9.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                h9.bf bfVar6 = (h9.bf) mVar6;
                if (bfVar6.C1((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    h9.j.D(new h9.cs[]{d50.dr.B.B(Boolean.valueOf(d7Var.C)), d50.dr.C.B(Boolean.valueOf(d7Var.B))}, dVar4, bfVar6, 0);
                } else {
                    bfVar6.C4();
                }
                return b2Var;
            case 9:
                d23.bh bhVar = (d23.bh) obj5;
                ((Integer) obj2).getClass();
                h9.bf bfVar7 = (h9.bf) ((h9.m) obj);
                bfVar7.CD(-150843105);
                d54.g gVarG = ((d54.l) obj6).G(bhVar);
                String strS = gVarG != null ? gVarG.B : null;
                if (strS == null) {
                    bfVar7.CD(1068665444);
                    d23.bg bgVar3 = bhVar.B;
                    d23.bg bgVar4 = d23.bg.CJ;
                    int i39 = R.string._0_resource_name_obfuscated_res_0x7f14237b;
                    if (bgVar3 == bgVar4) {
                        i39 = R.string._0_resource_name_obfuscated_res_0x7f14237a;
                    }
                    strS = g35.f.S(i39, bfVar7);
                } else {
                    bfVar7.CD(1068664886);
                }
                bfVar7.Z(false);
                bfVar7.Z(false);
                return strS;
            case 10:
                d54.fc fcVar = (d54.fc) obj6;
                p69.j jVar2 = (p69.j) obj5;
                h9.m mVar7 = (h9.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                h9.bf bfVar8 = (h9.bf) mVar7;
                if (bfVar8.C1((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    if (fcVar != null) {
                        bfVar8.CD(-1009073153);
                        zBooleanValue = ((Boolean) bfVar8.Q(l07.j.F)).booleanValue();
                        bfVar8.Z(false);
                    } else {
                        bfVar8.CD(-1216495434);
                        bfVar8.Z(false);
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        bfVar8.CD(-1009072494);
                        fcVar.M.B(jVar2, bfVar8, 0);
                    } else {
                        d2.fn.R(bfVar8, -1009071487, 0, jVar2, bfVar8);
                    }
                    bfVar8.Z(false);
                } else {
                    bfVar8.C4();
                }
                return b2Var;
            case 11:
                p69.b bVar3 = (p69.b) obj5;
                p69.b bVar4 = (p69.b) obj6;
                ((Integer) obj2).getClass();
                h9.bf bfVar9 = (h9.bf) ((h9.m) obj);
                bfVar9.CD(-2066069024);
                if (bVar3 == null) {
                    bfVar9.CD(914068827);
                    bfVar9.Z(false);
                    bgVar = null;
                } else {
                    bfVar9.CD(914068828);
                    bgVar = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1411c6, bfVar9), g98.d.F.Z, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, bVar3, 4194300);
                    bfVar9.Z(false);
                }
                if (bVar4 == null) {
                    bfVar9.CD(914189975);
                    bfVar9.Z(false);
                    bgVar2 = null;
                } else {
                    bfVar9.CD(914189976);
                    bgVar2 = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1411c5, bfVar9), g98.d.F.M, false, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, bVar4, 4194300);
                    bfVar9.Z(false);
                }
                List listC0 = p52.t.C0(new h03.bg[]{bgVar, bgVar2});
                bfVar9.Z(false);
                return listC0;
            case 12:
                ArrayList arrayList = (ArrayList) obj6;
                p69.j jVar3 = (p69.j) obj5;
                int size2 = arrayList.size();
                do {
                    obj3 = null;
                    if (i24 < size2) {
                        obj3 = arrayList.get(i24);
                        i24++;
                    }
                    bc4Var = (bc4) obj3;
                    if (bc4Var != null) {
                        size = arrayList.size();
                        i = 0;
                        do {
                            obj4 = null;
                            if (i < size) {
                                obj4 = arrayList.get(i);
                                i++;
                            }
                            bc4Var2 = (bc4) obj4;
                            if (bc4Var2 != null) {
                                jVar3.invoke(bc4Var, bc4Var2);
                                return b2Var;
                            }
                        } while (!((bc4) obj4).B.equals(obj2));
                        bc4Var2 = (bc4) obj4;
                        if (bc4Var2 != null) {
                            jVar3.invoke(bc4Var, bc4Var2);
                            return b2Var;
                        }
                    }
                    return null;
                } while (!((bc4) obj3).B.equals(obj));
                bc4Var = (bc4) obj3;
                if (bc4Var != null) {
                    size = arrayList.size();
                    i = 0;
                    do {
                        obj4 = null;
                        if (i < size) {
                            obj4 = arrayList.get(i);
                            i++;
                        }
                        bc4Var2 = (bc4) obj4;
                        if (bc4Var2 != null) {
                            jVar3.invoke(bc4Var, bc4Var2);
                            return b2Var;
                        }
                    } while (!((bc4) obj4).B.equals(obj2));
                    bc4Var2 = (bc4) obj4;
                    if (bc4Var2 != null) {
                        jVar3.invoke(bc4Var, bc4Var2);
                        return b2Var;
                    }
                }
                return null;
            case 13:
                l04.b6 b6Var = (l04.b6) obj6;
                n nVar2 = (n) obj5;
                ((Integer) obj2).getClass();
                h9.bf bfVar10 = (h9.bf) ((h9.m) obj);
                bfVar10.CD(-1353179327);
                bfVar10.CD(1419670720);
                l04.bf bfVar11 = (l04.bf) bfVar10.Q(k58.b0.C);
                if (bfVar11 != null) {
                    int i100 = bfVar11.CF;
                    bf9 bf9Var = (bf9) bfVar10.Q(tl.B);
                    boolean zJ = bfVar10.J(i100);
                    Object objBV3 = bfVar10.BV();
                    if (zJ || objBV3 == bsVar) {
                        if (bf9Var.F.contains(bfVar11)) {
                            l04.fq fqVarW = ((l04.cp) b6Var.D.getValue()).W(i100);
                            l04.bf bfVar12 = null;
                            if (fqVarW != null && (bbVar = fqVarW.C) != null) {
                                bfVar12 = new l04.bf(bbVar.B);
                            }
                            if (bfVar12 == null || bfVar12.CF != i100) {
                                g21.k kVar = nVar2.B;
                                k.C.getClass();
                                z8 = g21.p.C(kVar, k.BV());
                            }
                        }
                        objBV3 = Boolean.valueOf(z8);
                        bfVar10.CQ(objBV3);
                    }
                    if (((Boolean) objBV3).booleanValue()) {
                        g32.s.C(g32.t.CK, bfVar10, 6, 0);
                        if (((Boolean) bfVar10.Q(k58.b5.L)).booleanValue()) {
                            bfVar10.CD(868203654);
                            p69.g gVar2 = (p69.g) bfVar10.Q(f6.B);
                            h9.j.L(bfVar10, bfVar11, (p69.j) g51.r.C(bfVar10, bfVar10.L(gVar2) | bfVar10.N(b6Var) | bfVar10.J(i100), new d54.jl(gVar2, b6Var, i100, b78)));
                            bfVar10.Z(false);
                        } else {
                            bfVar10.CD(868353570);
                            bfVar10.Z(false);
                        }
                        bfVar10.Z(false);
                        z = true;
                    } else {
                        bfVar10.Z(false);
                        z = false;
                    }
                } else {
                    bfVar10.Z(false);
                    z = false;
                }
                bfVar10.Z(false);
                return Boolean.valueOf(z);
            case 14:
                b27 b27Var = (b27) obj6;
                p69.j jVar4 = (p69.j) obj5;
                h9.m mVar8 = (h9.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                h9.bf bfVar13 = (h9.bf) mVar8;
                if (bfVar13.C1((iIntValue6 & 3) != 2, iIntValue6 & 1)) {
                    b27Var.B(i9.k.G(961413762, new d45.br(jVar4, b88), bfVar13), bfVar13, 6);
                } else {
                    bfVar13.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d44.fp fpVar = (d44.fp) obj6;
                l04.b6 b6Var2 = (l04.b6) obj5;
                h9.m mVar9 = (h9.m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                h9.bf bfVar14 = (h9.bf) mVar9;
                if (bfVar14.C1((iIntValue7 & 3) != 2, iIntValue7 & 1)) {
                    boolean zN = bfVar14.N(b6Var2);
                    Object objBV4 = bfVar14.BV();
                    if (zN || objBV4 == bsVar) {
                        objBV4 = new d54.dv(b6Var2, (byte) 3);
                        bfVar14.CQ(objBV4);
                    }
                    gm.Q(null, null, null, null, null, null, fpVar, (p69.b) objBV4, bfVar14, 2097152);
                } else {
                    bfVar14.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                n nVar3 = (n) obj5;
                boolean z12 = false;
                if (((Boolean) ((vw) obj6).invoke((l04.cp) obj, new l04.fk(((bc4) obj2).C))).booleanValue()) {
                    g21.k kVar2 = nVar3.B;
                    k.C.getClass();
                    if (g21.p.N(kVar2, k.BT())) {
                        z12 = true;
                    }
                }
                return Boolean.valueOf(z12);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return xg.B3(((h48.c9) obj6).FL(), xg.K((l04.cp) obj, ((Boolean) obj2).booleanValue(), (b09) obj5));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                zq zqVar = (zq) obj6;
                p69.j jVar5 = (p69.j) obj5;
                h9.m mVar10 = (h9.m) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                h9.bf bfVar15 = (h9.bf) mVar10;
                if (bfVar15.C1((iIntValue8 & 3) != 2, iIntValue8 & 1)) {
                    l04.dn dnVar = (l04.dn) bfVar15.Q(d68.fs.B);
                    h9.b7 b7Var = p25.g.D;
                    p25.f fVar = (p25.f) bfVar15.Q(b7Var);
                    boolean zL3 = bfVar15.L(zqVar) | bfVar15.L(dnVar) | bfVar15.L(fVar);
                    Object objBV5 = bfVar15.BV();
                    if (zL3 || objBV5 == bsVar) {
                        objBV5 = new zv(fVar, zqVar, dnVar);
                        bfVar15.CQ(objBV5);
                    }
                    h9.j.D(new h9.cs[]{b7Var.B((zv) objBV5), xw.BH(zqVar, (n) g17.b.C(n.class, bfVar15), dnVar, bfVar15, 64, 0)}, jVar5, bfVar15, 0);
                } else {
                    bfVar15.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                c68.b1 b1Var = (c68.b1) obj6;
                xf xfVar = (xf) obj5;
                p69.b bVar5 = (p69.b) obj2;
                int iOrdinal = ((k58.d5) obj).ordinal();
                int i101 = 18;
                if (iOrdinal != 0) {
                    i101 = 17;
                    if (iOrdinal != 1) {
                        i101 = 9;
                        if (iOrdinal != 2) {
                            i101 = 6;
                            if (iOrdinal == 3) {
                                i101 = 22;
                            }
                        }
                    }
                }
                c68.m.H(b1Var, new c70.d(i101));
                xfVar.H(bVar5);
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                b60 b60Var = (b60) obj6;
                b59 b59Var = (b59) obj5;
                h9.m mVar11 = (h9.m) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                h9.bf bfVar16 = (h9.bf) mVar11;
                if (bfVar16.C1((iIntValue9 & 3) != 2, iIntValue9 & 1)) {
                    bl7.F(bfVar16, 0);
                    boolean zN2 = bfVar16.N(b59Var);
                    Object objBV6 = bfVar16.BV();
                    if (zN2 || objBV6 == bsVar) {
                        objBV6 = new n7(b59Var, b44);
                        bfVar16.CQ(objBV6);
                    }
                    b60Var.B(0, 5, bfVar16, null, null, (p69.g) objBV6);
                } else {
                    bfVar16.C4();
                }
                return b2Var;
            case 21:
                k58.bb bbVar2 = (k58.bb) obj6;
                b54 b54Var = (b54) obj5;
                ((Integer) obj2).getClass();
                h9.bf bfVar17 = (h9.bf) ((h9.m) obj);
                bfVar17.CD(-811925354);
                d68.fr frVarB = d68.fs.B(bfVar17, 6, 0);
                h9.c6 c6VarBS = h9.j.BS(j69.h.B0(bbVar2, b54Var, frVarB, bfVar17), bfVar17);
                p69.g gVarM = d55.ff.M(bbVar2, new f23.bl(1), bfVar17, 0);
                b55 b55Var = (b55) g17.b.C(b55.class, bfVar17);
                i88.bv bvVar = (i88.bv) g17.b.C(i88.bv.class, bfVar17);
                boolean zL4 = bfVar17.L(bvVar) | bfVar17.L(bbVar2) | bfVar17.L(b54Var) | bfVar17.L(frVarB) | bfVar17.L(gVarM) | bfVar17.L(b55Var);
                Object objBV7 = bfVar17.BV();
                Object obj9 = objBV7;
                if (zL4 || objBV7 == bsVar) {
                    d55.jq jqVar = new d55.jq(b54Var, frVarB, c6VarBS, bbVar2, gVarM, bvVar, b55Var);
                    bfVar17.CQ(jqVar);
                    obj9 = jqVar;
                }
                d55.jq jqVar2 = (d55.jq) obj9;
                bfVar17.Z(false);
                return jqVar2;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                l01.bd bdVar = (l01.bd) obj6;
                i9.d dVar5 = (i9.d) obj5;
                h9.m mVar12 = (h9.m) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                h9.bf bfVar18 = (h9.bf) mVar12;
                if (bfVar18.C1((iIntValue10 & 3) != 2, iIntValue10 & 1)) {
                    h9.j.C(l01.bf.B.B(bdVar), dVar5, bfVar18, 8);
                } else {
                    bfVar18.C4();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                String str = (String) obj5;
                d70.b5 b5Var = (d70.b5) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                LinkedHashMap linkedHashMap = ((d70.b6) obj6).B;
                if (zBooleanValue2) {
                    k32.c cVar = new k32.c(str);
                    Object obj10 = linkedHashMap.get(cVar);
                    Object obj11 = obj10;
                    if (obj10 == null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        linkedHashMap.put(cVar, linkedHashSet);
                        obj11 = linkedHashSet;
                    }
                    ((Collection) obj11).add(b5Var);
                } else {
                    Set set = (Set) linkedHashMap.get(new k32.c(str));
                    if (set != null) {
                        set.remove(b5Var);
                        if (set.isEmpty()) {
                            linkedHashMap.remove(new k32.c(str));
                        }
                    }
                }
                return b2Var;
            case 24:
                g16.b2 b2Var2 = (g16.b2) obj6;
                return ((l11.b) ((l09.cp) ((k78.n) b2Var2.G(k78.n.class, null)).F.getValue())).C(new d44.h3((Object) b2Var2, obj, obj2, obj5, (byte) 22));
            case 25:
                ((Integer) obj2).getClass();
                h9.bf bfVar19 = (h9.bf) ((h9.m) obj);
                bfVar19.CD(1538542863);
                r2 r2VarC3 = ((r4) obj6).C3(((mm) obj5).ZN, bfVar19);
                bfVar19.Z(false);
                return r2VarC3;
            case 26:
                ((Integer) obj2).getClass();
                h9.bf bfVar20 = (h9.bf) ((h9.m) obj);
                bfVar20.CD(-1202922512);
                pd pdVarBB = ((pc) obj6).BB(((mm) obj5).ZS, bfVar20, 0);
                bfVar20.Z(false);
                return pdVarBB;
            case 27:
                ((lz) ((p51.p) obj6).getValue()).C((String) obj, ((mm) obj5).CK.F, "", (Map) obj2);
                return b2Var;
            case 28:
                mm mmVar = (mm) obj6;
                e32.k0 k0Var = (e32.k0) obj5;
                c92.b9 b9Var = (c92.b9) obj;
                d14.f fVar2 = (d14.f) obj2;
                e89.jt jtVar = mmVar.XB.X;
                if (jtVar != null) {
                    g66.b7 b7VarVH = k0Var.VH();
                    g66.b7 b7Var2 = g66.b7.CF;
                    int i102 = 2;
                    if (fVar2 != null) {
                        int iOrdinal2 = fVar2.ordinal();
                        if (iOrdinal2 != 0) {
                            i102 = 4;
                            if (iOrdinal2 != 3) {
                                i102 = 5;
                            }
                        } else if (b7VarVH != b7Var2) {
                            i102 = 3;
                        }
                    } else if (!(b9Var instanceof c92.b7) || b7VarVH != b7Var2) {
                        i102 = 1;
                    }
                    jtVar.KX(b9Var, i102);
                }
                d98.cx.BH(mmVar, b9Var, e75.m.CF);
                return b2Var;
            default:
                mm mmVar2 = (mm) obj6;
                p69.j jVar6 = (p69.j) obj5;
                h9.m mVar13 = (h9.m) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                h9.bf bfVar21 = (h9.bf) mVar13;
                if (bfVar21.C1((iIntValue11 & 3) != 2, iIntValue11 & 1)) {
                    d98.cz.K(mmVar2, bfVar21, 0);
                    jVar6.invoke(bfVar21, 0);
                } else {
                    bfVar21.C4();
                }
                return b2Var;
        }
    }

    public /* synthetic */ bp(o6.d dVar, i9.d dVar2, h48.ff ffVar) {
        this.CF = (byte) 7;
        this.CG = dVar2;
        this.CH = ffVar;
    }

    public /* synthetic */ bp(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
