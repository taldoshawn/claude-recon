package d37;

import d54.b84;
import d54.bj1;
import d54.n4;
import d54.nr;
import d54.nx;
import d54.xw;
import d98.cq2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fv implements p69.g {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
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

    public /* synthetic */ fv(j63.bb bbVar, g74.b0 b0Var, j63.c0 c0Var, h9.c6 c6Var, boolean z, boolean z8, g20.b bVar, h70.b2 b2Var, p90.b8 b8Var, cq2 cq2Var, h9.c6 c6Var2, h70.x xVar, h9.c6 c6Var3, h9.c6 c6Var4, h9.c6 c6Var5) {
        this.CJ = bbVar;
        this.CK = b0Var;
        this.CL = c0Var;
        this.CM = c6Var;
        this.CG = z;
        this.CH = z8;
        this.K0 = bVar;
        this.K1 = b2Var;
        this.K2 = b8Var;
        this.K3 = cq2Var;
        this.CN = c6Var2;
        this.K4 = xVar;
        this.CP = c6Var3;
        this.JX = c6Var4;
        this.JZ = c6Var5;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x076d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0773  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList] */
    @Override // p69.g
    public final Object invoke(Object obj) {
        j63.c0 c0Var;
        boolean z;
        boolean z8;
        ?? arrayList;
        ArrayList arrayList2;
        float fMax;
        switch (this.CF) {
            case 0:
                j63.bb bbVar = (j63.bb) this.CJ;
                g74.b0 b0Var = (g74.b0) this.CK;
                j63.c0 c0Var2 = (j63.c0) this.CL;
                h9.c6 c6Var = (h9.c6) this.CM;
                boolean z10 = this.CG;
                boolean z11 = this.CH;
                g20.b bVar = (g20.b) this.K0;
                h70.b2 b2Var = (h70.b2) this.K1;
                p90.b8 b8Var = (p90.b8) this.K2;
                cq2 cq2Var = (cq2) this.K3;
                h9.c6 c6Var2 = (h9.c6) this.CN;
                h70.x xVar = (h70.x) this.K4;
                h9.c6 c6Var3 = (h9.c6) this.CP;
                h9.c6 c6Var4 = (h9.c6) this.JX;
                h9.c6 c6Var5 = (h9.c6) this.JZ;
                b00.w wVar = (b00.w) obj;
                bbVar.L(b0Var);
                synchronized (bbVar.D) {
                    c0Var = (j63.c0) p78.t.C3(p78.t.BZ(c0Var2, new i20.bk(bbVar, (byte) 18)));
                }
                if (((Boolean) c6Var.getValue()).booleanValue() && !bbVar.BR(b0Var, c0Var)) {
                    z = bbVar.BR(null, c0Var);
                }
                if (z10) {
                    z8 = z ? false : true;
                }
                if (z) {
                    c0Var = null;
                }
                j63.c0 c0VarX = gm.X(bbVar, cq2Var, c0Var);
                p70.b7 b7Var = new p70.b7();
                if (z8 || z11) {
                    g35.h hVarD = dl.D(bVar);
                    if (hVarD == null) {
                        gm.V(bbVar, b0Var, c6Var2, xVar, b2Var, c0VarX);
                    } else if ((xVar.F(b0Var) || (bbVar.R(b0Var) && gm.BC(c0VarX))) && dl.C(bVar)) {
                        b7Var.CF = p90.b9.BF(b8Var, null, 0, new gb(xVar, b0Var, bbVar, bVar, c6Var4, c6Var5, cq2Var, c6Var3, c6Var2), 3);
                    } else {
                        gm.W(xVar, b0Var, bbVar, c6Var3, c6Var2, hVarD.B, c0VarX);
                    }
                }
                return new gc(wVar, b7Var, (byte) 0);
            default:
                final List list = (List) this.CJ;
                final boolean z12 = this.CG;
                e4.cz czVar = (e4.cz) this.CK;
                final List list2 = (List) this.CL;
                bj1 bj1Var = (bj1) this.CM;
                final j93.x xVar2 = (j93.x) this.CN;
                final n4.bq bqVar = (n4.bq) this.CP;
                n4.bs bsVar = (n4.bs) this.JX;
                final nr nrVar = (nr) this.JZ;
                final p69.b bVar2 = (p69.b) this.K0;
                final p69.b bVar3 = (p69.b) this.K1;
                final nx nxVar = (nx) this.K2;
                final k3.b1 b1Var = (k3.b1) this.K3;
                final boolean z13 = this.CH;
                final n4.bs bsVar2 = (n4.bs) this.K4;
                final k0.k kVar = (k0.k) obj;
                float f = n4.L;
                float f22 = n4.F;
                final float size = (list.size() - 1) / 2.0f;
                final float fBF = xw.BF(kVar, (int) Float.intBitsToFloat((int) (kVar.CF.J() >> 32)), list.size(), z12);
                final float fIntBitsToFloat = Float.intBitsToFloat((int) (kVar.CF.J() & 4294967295L)) - (((czVar.GT() + 24.0f) + 0.0f) * kVar.B());
                if (z12) {
                    arrayList = new ArrayList(p52.b3.B5(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(n4.bq.B(bqVar, (String) it.next(), bsVar, 0, false, 1, 0L, null, null, null, false, 2028));
                    }
                } else {
                    arrayList = p52.b9.CF;
                }
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Integer.valueOf((int) (((n4.bn) it2.next()).D >> 32)));
                }
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (kVar.CF.J() >> 32));
                float fB = kVar.B() * 8.0f;
                float fJ = h0.ct.J(fBF, arrayList3.size(), fIntBitsToFloat2, 2.0f);
                float fB2 = kVar.B() * 1.0f;
                float fMin = Math.min(fJ + fB2, kVar.B() * 8.0f);
                p76.n nVarQ = p52.v.Q(arrayList3);
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(nVarQ, 10));
                Iterator it3 = nVarQ.iterator();
                while (((p76.m) it3).CH) {
                    int iNextInt = ((p52.bh) it3).nextInt();
                    float f59 = ((float) ((Number) arrayList3.get(iNextInt)).intValue()) <= fBF - (2.0f * fB2) ? -fB2 : -fB;
                    float fMax2 = fMin;
                    if (iNextInt != 0) {
                        fMax2 = ((iNextInt * fBF) + fJ) - Math.max(p76.v.J(((fBF - ((Number) arrayList3.get(iNextInt - 1)).floatValue()) / 2.0f) - fB, (-fB) / 2.0f, kVar.B() * 11.0f), f59);
                    }
                    if (iNextInt == p52.v.R(arrayList3)) {
                        fMax = fIntBitsToFloat2 - fMin;
                    } else {
                        int i = iNextInt + 1;
                        fMax = (i * fBF) + fJ + Math.max(p76.v.J(((fBF - ((Number) arrayList3.get(i)).floatValue()) / 2.0f) - fB, (-fB) / 2.0f, kVar.B() * 11.0f), f59);
                    }
                    arrayList4.add(new p76.f(fMax2, Math.max(fMax2, fMax)));
                }
                final ArrayList arrayList5 = new ArrayList(p52.b3.B5(arrayList, 10));
                int i24 = 0;
                for (Object obj2 : arrayList) {
                    int i39 = i24 + 1;
                    if (i24 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    n4.bn bnVarB = (n4.bn) obj2;
                    int iFloatValue = (int) (((Number) ((p76.g) arrayList4.get(i24)).G()).floatValue() - ((Number) ((p76.g) arrayList4.get(i24)).B6()).floatValue());
                    if (((int) (bnVarB.D >> 32)) > iFloatValue) {
                        bnVarB = n4.bq.B(bqVar, (String) list2.get(i24), bsVar, 2, false, 1, o6.c.C(0, iFloatValue, 0, 0, 13), null, null, null, false, 1992);
                    }
                    arrayList5.add(bnVarB);
                    i24 = i39;
                }
                Iterator it4 = arrayList5.iterator();
                Float fValueOf = null;
                if (it4.hasNext()) {
                    float fB3 = ((int) (((n4.bn) it4.next()).D & 4294967295L)) + (kVar.B() * 2.0f);
                    while (it4.hasNext()) {
                        fB3 = Math.max(fB3, ((int) (((n4.bn) it4.next()).D & 4294967295L)) + (kVar.B() * 2.0f));
                    }
                    fValueOf = Float.valueOf(fB3);
                }
                final float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
                float fB4 = (kVar.B() * 24.0f) + fFloatValue;
                final ArrayList arrayList6 = new ArrayList(p52.b3.B5(arrayList5, 10));
                int size2 = arrayList5.size();
                int i100 = 0;
                int i101 = 0;
                while (i101 < size2) {
                    Object obj3 = arrayList5.get(i101);
                    i101++;
                    int i102 = i100 + 1;
                    if (i100 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    n4.bn bnVar = (n4.bn) obj3;
                    float fL = bnVar.L(0);
                    long j = bnVar.D;
                    float fK = fL - bnVar.K(0);
                    float f83 = (int) (j >> 32);
                    if (fK > f83) {
                        fK = f83;
                    }
                    float f100 = fK / 2.0f;
                    float fB5 = (kVar.B() * 8.0f) + f100;
                    float fB6 = n4.B(kVar, size, fBF, i100);
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (kVar.CF.J() >> 32)) - fB5;
                    if (fB6 > fIntBitsToFloat3) {
                        fB6 = fIntBitsToFloat3;
                    }
                    if (fB6 >= fB5) {
                        fB5 = fB6;
                    }
                    float fFloatValue2 = ((Number) ((p76.g) arrayList4.get(i100)).G()).floatValue() - f100;
                    if (fB5 > fFloatValue2) {
                        fB5 = fFloatValue2;
                    }
                    float fFloatValue3 = ((Number) ((p76.g) arrayList4.get(i100)).B6()).floatValue() + f100;
                    if (fB5 < fFloatValue3) {
                        fB5 = fFloatValue3;
                    }
                    float fRint = (float) Math.rint(n4.C(kVar, fB5) - f100);
                    float f101 = (int) (j & 4294967295L);
                    arrayList6.add(i3.b.Q((((long) Float.floatToRawIntBits((float) Math.rint(((fB4 / 2.0f) + fIntBitsToFloat) - f101))) & 4294967295L) | (((long) Float.floatToRawIntBits(fRint)) << 32), (((long) Float.floatToRawIntBits(f100 * 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f101)) & 4294967295L)));
                    i100 = i102;
                }
                int size3 = arrayList5.size();
                final float[] fArr = new float[size3];
                for (int i103 = 0; i103 < size3; i103++) {
                    fArr[i103] = ((k2.f) arrayList6.get(i103)).B - ((n4.bn) arrayList5.get(i103)).K(0);
                }
                float fB7 = ((fIntBitsToFloat - (fFloatValue / 2.0f)) - (kVar.B() * 10.0f)) - Float.intBitsToFloat((int) (kVar.CF.J() & 4294967295L));
                if (bj1Var != null) {
                    p76.n nVarQ2 = p52.v.Q(list);
                    ArrayList arrayList7 = new ArrayList(p52.b3.B5(nVarQ2, 10));
                    Iterator it5 = nVarQ2.iterator();
                    while (((p76.m) it5).CH) {
                        arrayList7.add(i3.b.P((((long) Float.floatToRawIntBits(n4.C(kVar, n4.B(kVar, size, fBF, ((p52.bh) it5).nextInt()) + (kVar.B() * 11.0f)))) << 32) | (((long) Float.floatToRawIntBits(fB7)) & 4294967295L), kVar.B() * 4.0f));
                    }
                    bj1Var.P.setValue(arrayList7);
                }
                final float fB8 = fIntBitsToFloat - (kVar.B() * 24.0f);
                long j30 = xVar2.D3;
                final k3.bk bkVarB4 = c81.bj.B4(new p51.k[]{new p51.k(Float.valueOf(0.0f), new k3.b1(k3.b1.D(j30, 0.0f))), new p51.k(Float.valueOf(0.25f), new k3.b1(k3.b1.D(j30, 0.65f))), new p51.k(Float.valueOf(0.6f), new k3.b1(k3.b1.D(j30, 0.93f))), new p51.k(Float.valueOf(1.0f), new k3.b1(j30))}, 0.0f, 0.0f + (n4.C * kVar.B()), 8);
                final k3.l lVarB = k3.p.B();
                final float fMax3 = z12 ? Math.max(kVar.B() * 48.0f, (n4.K * kVar.B() * 2.0f) + fB4) : kVar.B() * f22;
                if (z12) {
                    float fB9 = kVar.B() * 15.0f;
                    ArrayList arrayList8 = new ArrayList(p52.b3.B5(arrayList6, 10));
                    int size4 = arrayList6.size();
                    int i104 = 0;
                    int i105 = 0;
                    while (i104 < size4) {
                        Object obj4 = arrayList6.get(i104);
                        i104++;
                        int i106 = i105 + 1;
                        if (i105 < 0) {
                            p52.v.B3();
                            throw null;
                        }
                        k2.f fVar = (k2.f) obj4;
                        float f102 = i105;
                        float f103 = fMax3 / 2.0f;
                        arrayList8.add(new k2.f(Math.min(fVar.B, n4.C(kVar, n4.B(kVar, size, fBF, f102)) - fB9), fIntBitsToFloat - f103, Math.max(fVar.D, n4.C(kVar, n4.B(kVar, size, fBF, f102)) + fB9), fIntBitsToFloat + f103));
                        i105 = i106;
                    }
                    float fMin2 = Math.min(fBF - (kVar.B() * f), n4.H * kVar.B());
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (kVar.CF.J() >> 32));
                    arrayList2 = new ArrayList(p52.b3.B5(arrayList8, 10));
                    int size5 = arrayList8.size();
                    int i107 = 0;
                    int i108 = 0;
                    while (i108 < size5) {
                        Object obj5 = arrayList8.get(i108);
                        i108++;
                        int i109 = i107 + 1;
                        if (i107 < 0) {
                            p52.v.B3();
                            throw null;
                        }
                        k2.f fVar2 = (k2.f) obj5;
                        k2.f fVar3 = (k2.f) p52.b2.C4(arrayList8, i107 - 1);
                        float fMax4 = fVar3 != null ? Math.max(fVar2.B - fVar3.D, Math.max(fVar3.B - fVar2.D, 0.0f)) : Float.MAX_VALUE;
                        k2.f fVar4 = (k2.f) p52.b2.C4(arrayList8, i109);
                        float fMax5 = Float.MAX_VALUE;
                        if (fVar4 != null) {
                            fMax5 = Math.max(fVar2.B - fVar4.D, Math.max(fVar4.B - fVar2.D, 0.0f));
                        }
                        float f104 = fVar2.B;
                        float f105 = fVar2.D;
                        float fMin3 = Math.min(fMax4, Math.min(fMax5, Math.max(Math.min(f104, fIntBitsToFloat4 - f105), kVar.B() * 8.0f)));
                        float fMin4 = Math.min(Math.max(n4.J * kVar.B(), (fMin2 - (f105 - f104)) / 2.0f), Math.max(fMin3 - (kVar.B() * f), fMin3 / 2.0f));
                        arrayList2.add(k2.f.C(fVar2, f104 - fMin4, 0.0f, f105 + fMin4, 0.0f, 10));
                        i107 = i109;
                    }
                } else {
                    float fJ2 = p76.v.J(fBF - (n4.G * kVar.B()), kVar.B() * f22, n4.D * kVar.B());
                    if (fJ2 > fBF) {
                        fJ2 = fBF;
                    }
                    float f106 = fJ2 / 2.0f;
                    p76.n nVarQ3 = p52.v.Q(list);
                    arrayList2 = new ArrayList(p52.b3.B5(nVarQ3, 10));
                    Iterator it6 = nVarQ3.iterator();
                    while (((p76.m) it6).CH) {
                        float fNextInt = ((p52.bh) it6).nextInt();
                        float f107 = fMax3 / 2.0f;
                        arrayList2.add(new k2.f(n4.C(kVar, n4.B(kVar, size, fBF, fNextInt)) - f106, fIntBitsToFloat - f107, n4.C(kVar, n4.B(kVar, size, fBF, fNextInt)) + f106, fIntBitsToFloat + f107));
                    }
                }
                final float fMin5 = fMax3 / 2.0f;
                int size6 = arrayList6.size();
                int i110 = 0;
                int i111 = 0;
                while (i111 < size6) {
                    Object obj6 = arrayList6.get(i111);
                    i111++;
                    int i112 = i110 + 1;
                    if (i110 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    k2.f fVar5 = (k2.f) obj6;
                    float fMin6 = Math.min(fVar5.B - ((k2.f) arrayList2.get(i110)).B, ((k2.f) arrayList2.get(i110)).D - fVar5.D);
                    float f108 = (fMax3 - fB4) / 2.0f;
                    fMin5 = Math.min(fMin5, ((float) Math.sqrt(fMin6 * 2.0f * f108)) + fMin6 + f108);
                    i110 = i112;
                }
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(kVar.B() * 60.0f)) << 32) | (((long) Float.floatToRawIntBits(kVar.B() * 42.0f)) & 4294967295L);
                final k3.l lVarB2 = k3.p.B();
                b84.B(lVarB2, jFloatToRawIntBits);
                final n4.bn[] bnVarArr = new n4.bn[list.size()];
                int iIntBitsToFloat = (int) (Float.intBitsToFloat((int) (kVar.CF.J() >> 32)) - ((kVar.B() * 22.0f) * 2.0f));
                if (iIntBitsToFloat < 0) {
                    iIntBitsToFloat = 0;
                }
                final long jC = o6.c.C(0, iIntBitsToFloat, 0, 0, 13);
                final ArrayList arrayList9 = arrayList2;
                return kVar.G(new p69.g() { // from class: d54.n3
                    @Override // p69.g
                    public final Object invoke(Object obj7) throws Throwable {
                        ArrayList arrayList10;
                        nx nxVar2;
                        float f109;
                        k0.k kVar2;
                        float f110;
                        float f111;
                        k3.l lVar = lVarB2;
                        k6.f fVar6 = (k6.f) obj7;
                        nr nrVar2 = nrVar;
                        nrVar2.P.N();
                        ArrayList arrayList11 = nrVar2.C;
                        cj cjVar = nrVar2.F;
                        cj cjVar2 = nrVar2.D;
                        float fJ3 = p76.v.J(nrVar2.J.F, 0.0f, 1.0f);
                        if (fJ3 > 0.0f) {
                            k6.h.DB(fVar6, bkVarB4, 0L, 0L, fJ3 * 0.9f, null, 0, 118);
                        }
                        float fFloatValue4 = ((Number) bVar2.invoke()).floatValue();
                        j93.x xVar3 = xVar2;
                        if (fFloatValue4 > 0.0f) {
                            long j60 = xVar3.D3;
                            long jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
                            float f112 = fB8;
                            k6.h.DJ(fVar6, j60, (jFloatToRawIntBits2 << 32) | (((long) Float.floatToRawIntBits(f112)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar6.J() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar6.J() & 4294967295L)) - f112)) & 4294967295L), fFloatValue4, null, null, 0, 112);
                        }
                        boolean zBooleanValue = ((Boolean) bVar3.invoke()).booleanValue();
                        List list3 = list;
                        int size7 = list3.size();
                        int i113 = 0;
                        while (true) {
                            arrayList10 = arrayList9;
                            nxVar2 = nxVar;
                            f109 = fMin5;
                            kVar2 = kVar;
                            f110 = size;
                            f111 = fBF;
                            if (i113 >= size7) {
                                break;
                            }
                            float f113 = ((np) arrayList11.get(i113)).F.F;
                            if (f113 > 0.0f) {
                                float fC4 = m90.jk.C4(0.8f, 1.0f, f113);
                                long jL = k2.h.L(((k2.f) arrayList10.get(i113)).L(), fC4);
                                long jL2 = k2.d.L(((k2.f) arrayList10.get(i113)).H(), g04.b.V(jL));
                                float f114 = i113;
                                long jM = k2.d.M(jL2, (((long) Float.floatToRawIntBits(nxVar2.B(i113, n4.C(kVar2, n4.B(kVar2, f110, f111, f114))))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                                float f115 = f109 * fC4;
                                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f115)) << 32) | (((long) Float.floatToRawIntBits(f115)) & 4294967295L);
                                if (f113 > 1.0f) {
                                    f113 = 1.0f;
                                }
                                float fJ4 = p76.v.J(cjVar.F, 0.0f, 1.0f);
                                float fAbs = 1.0f - Math.abs(cjVar2.F - f114);
                                if (fAbs < 0.0f) {
                                    fAbs = 0.0f;
                                }
                                float fB10 = h0.ct.B9(fJ4, fAbs, 1.0f, f113);
                                k6.h.BZ(fVar6, zBooleanValue ? xVar3.B.C5() : xVar3.B.C4(), jM, jL, jFloatToRawIntBits3, null, fB10, 208);
                                k3.b1 b1Var2 = b1Var;
                                if (b1Var2 != null) {
                                    k2.g gVarS = f93.h.S(i3.b.Q(jM, jL), jFloatToRawIntBits3);
                                    long j68 = b1Var2.B;
                                    g86.fk.H(fVar6, gVarS, e8.l.J(fB10, j68, j68), lVarB);
                                }
                            }
                            i113++;
                        }
                        float f116 = cjVar.F;
                        float f117 = fIntBitsToFloat;
                        if (f116 > 0.0f) {
                            float fAbs2 = 0.0f;
                            if (!nrVar2.B3) {
                                fAbs2 = Math.abs(cjVar2.G) / 38.0f;
                                if (fAbs2 > 0.28f) {
                                    fAbs2 = 0.28f;
                                }
                            }
                            float fC = n4.C(kVar2, n4.B(kVar2, f110, f111, cjVar2.F));
                            long j90 = jFloatToRawIntBits;
                            long jFloatToRawIntBits4 = j90;
                            float fIntBitsToFloat5 = fC - (Float.intBitsToFloat((int) (j90 >> 32)) / 2.0f);
                            boolean z14 = z12;
                            if (z14) {
                                float fJ5 = p76.v.J(cjVar2.F, 0.0f, list3.size() - 1.0f);
                                double d = fJ5;
                                k2.f fVar7 = (k2.f) arrayList10.get((int) Math.floor(d));
                                k2.f fVar8 = (k2.f) arrayList10.get((int) Math.ceil(d));
                                float f118 = fVar7.D;
                                float f119 = fVar7.B;
                                float f120 = f118 - f119;
                                float f121 = fVar8.D;
                                float f122 = fVar8.B;
                                float f123 = fJ5 % 1.0f;
                                jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(m90.jk.C4(f120, f121 - f122, f123))) << 32) | (((long) Float.floatToRawIntBits(fMax3)) & 4294967295L);
                                fIntBitsToFloat5 = (m90.jk.C4(f119, f122, f123) + n4.C(kVar2, n4.B(kVar2, f110, f111, cjVar2.F))) - n4.C(kVar2, n4.B(kVar2, f110, f111, fJ5));
                            }
                            float f124 = cjVar.F;
                            if (f124 > 1.0f) {
                                f124 = 1.0f;
                            }
                            float f125 = f124 * 0.75f;
                            int i114 = (int) (jFloatToRawIntBits4 & 4294967295L);
                            float fIntBitsToFloat6 = f117 - (Float.intBitsToFloat(i114) / 2.0f);
                            ((k6.d) fVar6.DG().CG).J(fIntBitsToFloat5, fIntBitsToFloat6);
                            try {
                                try {
                                    float f126 = nrVar2.G.F;
                                    float f127 = (1.0f + fAbs2) * f126;
                                    float f128 = f126 * (1.0f - (fAbs2 * 0.55f));
                                    long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i114) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits4 >> 32)) / 2.0f)) << 32);
                                    j7.c cVarDG = fVar6.DG();
                                    long jS = cVarDG.S();
                                    cVarDG.L().B();
                                    try {
                                        ((k6.d) cVarDG.CG).H(f127, f128, jFloatToRawIntBits5);
                                        try {
                                            if (z14) {
                                                try {
                                                    k6.h.BZ(fVar6, xVar3.B.C5(), 0L, jFloatToRawIntBits4, (((long) Float.floatToRawIntBits(f109)) << 32) | (((long) Float.floatToRawIntBits(f109)) & 4294967295L), null, f125, 208);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    cVarDG.L().M();
                                                    cVarDG.B9(jS);
                                                    throw th;
                                                }
                                            } else {
                                                try {
                                                    k6.h.C0(fVar6, lVar, xVar3.B.C5(), f125, null, null, 0, 56);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    cVarDG.L().M();
                                                    cVarDG.B9(jS);
                                                    throw th;
                                                }
                                            }
                                            cVarDG.L().M();
                                            cVarDG.B9(jS);
                                            ((k6.d) fVar6.DG().CG).J(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    ((k6.d) fVar6.DG().CG).J(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                ((k6.d) fVar6.DG().CG).J(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                throw th;
                            }
                        }
                        fVar6.F1();
                        int size8 = list3.size();
                        for (int i115 = 0; i115 < size8; i115++) {
                            np npVar = (np) arrayList11.get(i115);
                            float f129 = nrVar2.B3 ? 1.0f : npVar.C.F;
                            float fFloatValue5 = 1.0f;
                            if (Float.isNaN(nxVar2.D[i115])) {
                                fFloatValue5 = 1.0f - ((Number) nxVar2.F.G()).floatValue();
                                if (fFloatValue5 < 0.0f) {
                                    fFloatValue5 = 0.0f;
                                }
                            }
                            float f130 = f129 * fFloatValue5;
                            float fD9 = fVar6.D9(24.0f) * f130;
                            float f131 = i115;
                            float fB11 = nxVar2.B(i115, n4.C(kVar2, n4.B(kVar2, f110, f111, f131)));
                            float fC2 = n4.C(kVar2, n4.B(kVar2, f110, f111, f131)) + fB11;
                            float f132 = f117 - (fFloatValue / 2.0f);
                            float fD10 = fVar6.D9(2.0f);
                            float f133 = (f130 - 1.0f) / 0.1f;
                            if (f133 < 0.0f) {
                                f133 = 0.0f;
                            }
                            float f134 = f132 - (fD10 * f133);
                            n4.bn bnVar2 = (n4.bn) p52.b2.C4(arrayList5, i115);
                            if (bnVar2 != null) {
                                n4.bg.D(fVar6, bnVar2, z13 ? xVar3.B.DR() : ((mx) list3.get(i115)).B(Math.max(npVar.B.F, npVar.F.F), zBooleanValue), (((long) Float.floatToRawIntBits(fArr[i115] + fB11)) << 32) | (((long) Float.floatToRawIntBits(((k2.f) arrayList6.get(i115)).C)) & 4294967295L), 0.0f, 248);
                            }
                            float f135 = fD9 / 2.0f;
                            float fRint2 = (float) Math.rint(fC2 - f135);
                            float fRint3 = (float) Math.rint(f134 - f135);
                            ((k6.d) fVar6.DG().CG).J(fRint2, fRint3);
                            try {
                                j7.c cVarDG2 = fVar6.DG();
                                long jS2 = cVarDG2.S();
                                cVarDG2.L().B();
                                try {
                                    ((k6.d) cVarDG2.CG).H(f130, f130, 0L);
                                    try {
                                        ((mx) list3.get(i115)).D(fVar6, fVar6.D9(24.0f), npVar.B.F, npVar.K / 0.46f, zBooleanValue, npVar.D.F);
                                        try {
                                            cVarDG2.L().M();
                                            cVarDG2.B9(jS2);
                                            ((k6.d) fVar6.DG().CG).J(-fRint2, -fRint3);
                                        } catch (Throwable th7) {
                                            th = th7;
                                            ((k6.d) fVar6.DG().CG).J(-fRint2, -fRint3);
                                            throw th;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        cVarDG2.L().M();
                                        cVarDG2.B9(jS2);
                                        throw th;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                            }
                        }
                        if (fJ3 > 0.0f) {
                            int i116 = nrVar2.V;
                            n4.bn[] bnVarArr2 = bnVarArr;
                            n4.bq bqVar2 = bqVar;
                            List list4 = list2;
                            n4.bs bsVar3 = bsVar2;
                            long j100 = jC;
                            n4.bn bnVarD = n4.D(bnVarArr2, bqVar2, list4, bsVar3, j100, i116);
                            long j101 = bnVarD.D;
                            float fJ6 = p76.v.J(nrVar2.K.F, 0.0f, list3.size() - 1.0f);
                            double d42 = fJ6;
                            float fC5 = m90.jk.C4((int) (n4.D(bnVarArr2, bqVar2, list4, bsVar3, j100, (int) Math.floor(d42)).D >> 32), (int) (n4.D(bnVarArr2, bqVar2, list4, bsVar3, j100, (int) Math.ceil(d42)).D >> 32), fJ6 - ((float) Math.floor(d42))) + (fVar6.D9(14.0f) * 2.0f);
                            float fD11 = ((int) (j101 & 4294967295L)) + (fVar6.D9(7.0f) * 2.0f);
                            float f136 = fC5 / 2.0f;
                            float fD12 = fVar6.D9(8.0f) + f136;
                            float fJ7 = p76.v.J(n4.C(kVar2, n4.B(kVar2, f110, f111, nrVar2.H.F)), fD12, Math.max(fD12, Float.intBitsToFloat((int) (fVar6.J() >> 32)) - fD12));
                            float F = d2.fn.F(1.0f, fJ3, fVar6.D9(12.0f), (f117 - fVar6.D9(34.0f)) - fD11);
                            float fC6 = m90.jk.C4(0.7f, 1.0f, fJ3);
                            float f137 = fD11 / 2.0f;
                            long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(F + f137)) & 4294967295L) | (((long) Float.floatToRawIntBits(fJ7)) << 32);
                            j7.c cVarDG3 = fVar6.DG();
                            long jS3 = cVarDG3.S();
                            cVarDG3.L().B();
                            try {
                                ((k6.d) cVarDG3.CG).H(fC6, fC6, jFloatToRawIntBits6);
                                try {
                                    k6.h.BZ(fVar6, xVar3.B.BJ(), (((long) Float.floatToRawIntBits(F)) & 4294967295L) | (((long) Float.floatToRawIntBits(fJ7 - f136)) << 32), (((long) Float.floatToRawIntBits(fD11)) & 4294967295L) | (((long) Float.floatToRawIntBits(fC5)) << 32), (((long) Float.floatToRawIntBits(f137)) & 4294967295L) | (((long) Float.floatToRawIntBits(f137)) << 32), null, fJ3, 208);
                                    long jBL = xVar3.B.BL();
                                    long jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits(fJ7 - (((int) (j101 >> 32)) / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(fVar6.D9(7.0f) + F)) & 4294967295L);
                                    float f138 = 4.0f * fJ3;
                                    if (f138 > 1.0f) {
                                        f138 = 1.0f;
                                    }
                                    n4.bg.D(fVar6, bnVarD, jBL, jFloatToRawIntBits7, f138 * p76.v.J(nrVar2.L.F, 0.0f, 1.0f), 240);
                                    d37.b5.B1(cVarDG3, jS3);
                                } catch (Throwable th11) {
                                    th = th11;
                                    d37.b5.B1(cVarDG3, jS3);
                                    throw th;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                            }
                        }
                        return p51.b2.B;
                    }
                });
        }
    }

    public /* synthetic */ fv(List list, boolean z, e4.cz czVar, List list2, bj1 bj1Var, j93.x xVar, n4.bq bqVar, n4.bs bsVar, nr nrVar, p69.b bVar, p69.b bVar2, nx nxVar, k3.b1 b1Var, boolean z8, n4.bs bsVar2) {
        this.CJ = list;
        this.CG = z;
        this.CK = czVar;
        this.CL = list2;
        this.CM = bj1Var;
        this.CN = xVar;
        this.CP = bqVar;
        this.JX = bsVar;
        this.JZ = nrVar;
        this.K0 = bVar;
        this.K1 = bVar2;
        this.K2 = nxVar;
        this.K3 = b1Var;
        this.CH = z8;
        this.K4 = bsVar2;
    }
}
