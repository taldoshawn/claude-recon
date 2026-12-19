package d71;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.FrameLayout;
import d98.b32;
import f36.b35;
import f36.bb5;
import f36.tq;
import f36.wp;
import j18.b34;
import j83.v5;
import j83.v8;
import j83.vt;
import j84.b72;
import j84.bn0;
import j84.c70;
import j84.cd4;
import j84.cg7;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kq implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    public /* synthetic */ kq(h9.c6 c6Var, p37.b5 b5Var, p34.h hVar, p34.b2 b2Var, p36.b4 b4Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4) {
        this.CF = (byte) 14;
        this.CH = c6Var;
        this.CK = b5Var;
        this.CG = hVar;
        this.CL = b2Var;
        this.CM = b4Var;
        this.CJ = c6Var2;
        this.CN = c6Var3;
        this.CP = c6Var4;
    }

    private final Object B(Object obj) {
        h9.c6 c6Var = (h9.c6) this.CH;
        p37.b5 b5Var = (p37.b5) this.CK;
        p34.h hVar = (p34.h) this.CJ;
        p34.b5 b5Var2 = (p34.b5) this.CL;
        p34.b2 b2Var = (p34.b2) this.CM;
        p36.b bVar = (p36.b) this.CN;
        p90.b8 b8Var = (p90.b8) this.CG;
        p39.r rVar = (p39.r) this.CP;
        k6.h hVar2 = (k6.h) obj;
        boolean zK = k2.h.K(hVar2.J());
        p51.b2 b2Var2 = p51.b2.B;
        if (!zK) {
            ((p34.s) c6Var.getValue()).B = Float.intBitsToFloat((int) (hVar2.J() >> 32));
            ((p34.s) c6Var.getValue()).C = hVar2.J();
            p58.f fVar = null;
            b5Var.B = 0.0f;
            b5Var.C = 0.0f;
            b5Var.D = 0.0f;
            b5Var.F = 0.0f;
            b5Var.G = 0.0f;
            p34.r rVar2 = (p34.r) c6Var.getValue();
            long J = hVar2.J();
            float fH = hVar.H(rVar2, b5Var);
            p39.k kVar = hVar.D;
            p35.j jVar = hVar.R;
            int i = (int) (4294967295L & J);
            float fIntBitsToFloat = Float.intBitsToFloat(i);
            g87.k kVar2 = hVar.Q;
            float f = (fIntBitsToFloat - (kVar2.D + kVar2.G)) - fH;
            ListIterator listIterator = hVar.G().listIterator(0);
            while (true) {
                p53.c cVar = (p53.c) listIterator;
                if (!cVar.hasNext()) {
                    break;
                }
                ((p37.c) cVar.next()).B(rVar2, kVar2, f, rVar2.J());
            }
            float f22 = rVar2.H() ? kVar2.C : kVar2.F;
            float f59 = kVar2.D;
            int i24 = (int) (J >> 32);
            float fIntBitsToFloat2 = Float.intBitsToFloat(i24) - (rVar2.H() ? kVar2.F : kVar2.C);
            float fIntBitsToFloat3 = (Float.intBitsToFloat(i) - kVar2.G) - fH;
            hVar.B0 = new k2.f(f22, f59, fIntBitsToFloat2, fIntBitsToFloat3);
            p35.l lVarD = jVar.D();
            Map map = jVar.H;
            if (lVarD != null) {
                lVarD.C(Float.valueOf(rVar2.H() ? 0.0f : Float.intBitsToFloat(i24) - kVar2.C), Float.valueOf(f59), Float.valueOf(rVar2.H() ? kVar2.C + 0.0f : Float.intBitsToFloat(i24)), Float.valueOf(fIntBitsToFloat3));
            }
            p35.l lVarF = jVar.F();
            if (lVarF != null) {
                lVarF.C(Float.valueOf(rVar2.H() ? kVar2.C : kVar2.F), Float.valueOf(0.0f), Float.valueOf(Float.intBitsToFloat(i24) - (rVar2.H() ? kVar2.F : kVar2.C)), Float.valueOf(kVar2.D));
            }
            p35.l lVarC = jVar.C();
            if (lVarC != null) {
                lVarC.C(Float.valueOf(rVar2.H() ? Float.intBitsToFloat(i24) - kVar2.F : 0.0f), Float.valueOf(f59), Float.valueOf(rVar2.H() ? Float.intBitsToFloat(i24) : kVar2.F + 0.0f), Float.valueOf(fIntBitsToFloat3));
            }
            p35.l lVarB = jVar.B();
            if (lVarB != null) {
                lVarB.C(Float.valueOf(rVar2.H() ? kVar2.C : kVar2.F), Float.valueOf(fIntBitsToFloat3), Float.valueOf(Float.intBitsToFloat(i24) - (rVar2.H() ? kVar2.F : kVar2.C)), Float.valueOf(kVar2.G + fIntBitsToFloat3));
            }
            p35.l lVarD2 = jVar.D();
            if (lVarD2 != null) {
                p35.l lVarF2 = jVar.F();
                k2.f fVar2 = lVarF2 != null ? lVarF2.N : null;
                p35.l lVarC2 = jVar.C();
                k2.f fVar3 = lVarC2 != null ? lVarC2.N : null;
                p35.l lVarB2 = jVar.B();
                lVarD2.S(fVar2, fVar3, lVarB2 != null ? lVarB2.N : null);
            }
            p35.l lVarF3 = jVar.F();
            if (lVarF3 != null) {
                p35.l lVarD3 = jVar.D();
                k2.f fVar4 = lVarD3 != null ? lVarD3.N : null;
                p35.l lVarC3 = jVar.C();
                k2.f fVar5 = lVarC3 != null ? lVarC3.N : null;
                p35.l lVarB3 = jVar.B();
                lVarF3.S(fVar4, fVar5, lVarB3 != null ? lVarB3.N : null);
            }
            p35.l lVarC4 = jVar.C();
            if (lVarC4 != null) {
                p35.l lVarF4 = jVar.F();
                k2.f fVar6 = lVarF4 != null ? lVarF4.N : null;
                p35.l lVarD4 = jVar.D();
                k2.f fVar7 = lVarD4 != null ? lVarD4.N : null;
                p35.l lVarB4 = jVar.B();
                lVarC4.S(fVar6, fVar7, lVarB4 != null ? lVarB4.N : null);
            }
            p35.l lVarB5 = jVar.B();
            if (lVarB5 != null) {
                p35.l lVarF5 = jVar.F();
                k2.f fVar8 = lVarF5 != null ? lVarF5.N : null;
                p35.l lVarC5 = jVar.C();
                k2.f fVar9 = lVarC5 != null ? lVarC5.N : null;
                p35.l lVarD5 = jVar.D();
                lVarB5.S(fVar8, fVar9, lVarD5 != null ? lVarD5.N : null);
            }
            if (kVar != null) {
                kVar.C(0, Float.valueOf(hVar.B0.F + kVar2.G), Float.valueOf(Float.intBitsToFloat(i24)), Float.valueOf(hVar.B0.F + kVar2.G + fH));
            }
            if (!hVar.B0.R()) {
                p34.r rVar3 = (p34.r) c6Var.getValue();
                k2.f fVar10 = hVar.B0;
                b2Var.G.C();
                h9.cd cdVar = b2Var.H;
                h9.cd cdVar2 = b2Var.G;
                b5Var2.H = rVar3;
                h9.cj cjVar = b5Var2.G;
                h9.cd cdVar3 = b5Var2.F;
                b5Var2.J = b5Var;
                b5Var2.K = fVar10;
                float F = b5Var.C + b5Var.D + (((float) (rVar3.Q().F() / rVar3.Q().D())) * b5Var.B);
                float f83 = F != 0.0f ? ((fVar10.D - fVar10.B) - (b5Var.F + b5Var.G)) / F : 1.0f;
                float F2 = b5Var2.C.F(rVar3, b5Var, fVar10);
                if (F2 < f83) {
                    p99.d.B5(z7.d.Q("The zoom factor produced by `maxZoom` (", F2, ") must be no smaller than that produced by `minZoom` (", f83, ")."));
                    return null;
                }
                p76.f fVar11 = new p76.f(f83, F2);
                if (!fVar11.equals((p76.g) cjVar.getValue())) {
                    cjVar.setValue(fVar11);
                    b5Var2.B(cdVar3.C());
                }
                if (!b5Var2.D) {
                    b5Var2.B(b5Var2.B.F(rVar3, b5Var, fVar10));
                }
                float fC = cdVar3.C();
                float f100 = b5Var.B * fC;
                float f101 = b5Var.C * fC;
                float f102 = fC * b5Var.D;
                float f103 = b5Var.F;
                float f104 = b5Var.G;
                b5Var.B = f100;
                b5Var.C = f101;
                b5Var.D = f102;
                b5Var.F = f103;
                b5Var.G = f104;
                p34.r rVar4 = (p34.r) c6Var.getValue();
                k2.f fVar12 = hVar.B0;
                b2Var.K = rVar4;
                b2Var.L = b5Var;
                b2Var.M = fVar12;
                float fC2 = cdVar2.C();
                float F3 = ((((((float) (rVar4.Q().F() / rVar4.Q().D())) * b5Var.B) + (b5Var.C + b5Var.D)) + (b5Var.F + b5Var.G)) - (fVar12.D - fVar12.B)) * rVar4.K();
                if (!rVar4.H() ? F3 > 0.0f : F3 < 0.0f) {
                    F3 = 0.0f;
                }
                float fCeil = (float) Math.ceil(F3);
                if (fCeil != cdVar.C()) {
                    cdVar.F(fCeil);
                    b2Var.G(cdVar2.C());
                }
                p36.c cVarQ = rVar4.Q();
                p34.x xVar = b2Var.R;
                if (!b2Var.J) {
                    b2Var.G(b2Var.B.B(cdVar.C()));
                    b2Var.J = true;
                } else if (xVar != null) {
                    double d = xVar.C;
                    double d42 = xVar.B;
                    float f105 = xVar.D;
                    if (f105 != 0.0f && cVarQ.D() != 0.0d && (cVarQ.C() != d42 || cVarQ.D() != d)) {
                        b2Var.G(((((float) (((d42 + (d * ((double) (((fC2 * xVar.G) - xVar.F) / f105)))) - cVarQ.C()) / cVarQ.D())) * b5Var.B) + b5Var.D()) * rVar4.K());
                    }
                }
                b2Var.R = new p34.x(cVarQ.C(), cVarQ.D(), b5Var.B, b5Var.D(), rVar4.K());
                p77.h[] hVarArr = p34.p.B;
                p77.h hVar3 = hVarArr[0];
                if (!p70.q.H(bVar, (p36.b) rVar.B)) {
                    p90.b9.BF(b8Var, null, 4, new h0.lm((Object) b2Var, (Object) bVar, fVar, (byte) 13), 1);
                    p77.h hVar4 = hVarArr[0];
                    rVar.B = bVar;
                }
                p34.r rVar5 = (p34.r) c6Var.getValue();
                p34.q qVar = new p34.q(rVar5, hVar2.DG().L(), hVar.B0, b5Var, cdVar2.C(), cdVar3.C(), new p39.p(hVar2));
                p38.f fVar13 = hVar.B;
                LinkedHashMap linkedHashMap = hVar.M;
                LinkedHashMap linkedHashMap2 = hVar.B2;
                LinkedHashMap linkedHashMap3 = hVar.S;
                List<j97.bm> list = hVar.F;
                for (j97.bm bmVar : list) {
                    bmVar.getClass();
                    k2.f fVar14 = qVar.D;
                    float f106 = fVar14.B;
                    p37.b5 b5Var3 = qVar.F;
                    bmVar.B.setValue(new j97.bl((f106 + b5Var3.D()) - qVar.G, rVar5.Q().C(), b5Var3.B, rVar5.Q().D(), fVar14.B, fVar14.D, fVar14.C, fVar14.F));
                }
                ArrayList arrayList = jVar.B;
                int size = arrayList.size();
                int i39 = 0;
                while (i39 < size) {
                    Object obj2 = arrayList.get(i39);
                    i39++;
                    p35.l lVar = (p35.l) obj2;
                    lVar.T(qVar, (p35.p) p52.bk.B9(map, lVar.N()));
                }
                int size2 = arrayList.size();
                int i100 = 0;
                while (i100 < size2) {
                    Object obj3 = arrayList.get(i100);
                    i100++;
                    ((p35.l) obj3).K(qVar, map);
                }
                p51.k kVarB = p39.d.B(qVar, p34.h.B3, new Object[0]);
                k3.bd bdVar = (k3.bd) kVarB.CF;
                k3.b0 b0Var = (k3.b0) kVarB.CG;
                k3.b0 b0Var2 = qVar.C;
                qVar.C = b0Var;
                p36.b bVarJ = qVar.B.J();
                k63.cl clVar = hVar.T;
                clVar.CG = qVar;
                hVar.C(bVarJ, clVar);
                qVar.C = b0Var2;
                List listDD = p52.b2.DD(p52.bk.BP(linkedHashMap3), new p34.f());
                linkedHashMap3.clear();
                p52.bk.BM(linkedHashMap3, listDD);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    double dDoubleValue = ((Number) entry.getKey()).doubleValue();
                    p38.f fVar15 = (p38.f) entry.getValue();
                    if (((List) linkedHashMap2.get(Double.valueOf(dDoubleValue))) != null) {
                        fVar15.getClass();
                    }
                }
                Double dP = rVar5.P();
                Integer numD = rVar5.D();
                List list2 = p52.b9.CF;
                if (fVar13 != null) {
                    if (dP == null || linkedHashMap2.isEmpty()) {
                        hVar.L = null;
                    } else {
                        List listS = (List) linkedHashMap2.get(dP);
                        if (listS != null) {
                            if (numD == null) {
                                hVar.L = Integer.valueOf(listS.hashCode());
                                list2 = listS;
                            } else {
                                p38.b bVar2 = (p38.b) p52.b2.C4(listS, numD.intValue());
                                if (bVar2 == null) {
                                    hVar.L = null;
                                } else {
                                    listS = p52.v.S(bVar2);
                                    hVar.L = Integer.valueOf(listS.hashCode());
                                    list2 = listS;
                                }
                            }
                        }
                    }
                }
                boolean zIsEmpty = list2.isEmpty();
                qVar.C.X(bdVar, 0L, p39.q.B);
                int size3 = arrayList.size();
                int i101 = 0;
                while (i101 < size3) {
                    Object obj4 = arrayList.get(i101);
                    i101++;
                    ((p35.l) obj4).J(qVar, map);
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((j97.bm) it.next()).getClass();
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    double dDoubleValue2 = ((Number) entry2.getKey()).doubleValue();
                    p38.f fVar16 = (p38.f) entry2.getValue();
                    List list3 = (List) linkedHashMap2.get(Double.valueOf(dDoubleValue2));
                    if (list3 != null) {
                        fVar16.F(qVar, list3);
                    }
                }
                if (kVar != null) {
                    kVar.F(qVar);
                }
                if (!zIsEmpty && fVar13 != null) {
                    fVar13.F(qVar, list2);
                }
                p41.b bVar3 = ((p34.s) c6Var.getValue()).Q;
                bVar3.B = bVar3.C;
                bVar3.C = new LinkedHashMap();
                return b2Var2;
            }
        }
        return b2Var2;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x03da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:164:0x054c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0705  */
    /* JADX WARN: Code duplicated, block: B:45:0x019b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0219  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        Uri data;
        boolean z;
        String str;
        p90.c7 c7Var;
        String str2;
        c70.kl klVar;
        float fFloatValue;
        k84.cg cgVar;
        k84.c4 c4Var;
        boolean z8;
        p51.k kVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CP;
        Object obj3 = this.CN;
        Object obj4 = this.CJ;
        Object obj5 = this.CM;
        Object obj6 = this.CL;
        Object obj7 = this.CG;
        Object obj8 = this.CK;
        Object obj9 = this.CH;
        int i = 0;
        Class cls = null;
        byte b44 = 1;
        int i24 = 0;
        Class cls2 = null;
        switch (b) {
            case 0:
                q qVar = (q) obj8;
                p90.b8 b8Var = (p90.b8) obj7;
                h9.c6 c6Var = (h9.c6) obj9;
                p69.b bVar = (p69.b) obj6;
                d68.fc fcVar = (d68.fc) obj5;
                g12.j jVar = (g12.j) obj3;
                ContentResolver contentResolver = (ContentResolver) obj2;
                h9.c6 c6Var2 = (h9.c6) obj4;
                c0.b bVar2 = (c0.b) obj;
                qVar.F.L6 = false;
                d69.b3 b3Var = (d69.b3) c6Var.getValue();
                Intent intent = bVar2.CG;
                if (intent == null || (data = intent.getData()) == null || bVar2.CF != -1) {
                    data = null;
                }
                p90.b9.BF(b8Var, null, 0, new d37.gb(data, b3Var, bVar, qVar, fcVar, jVar, contentResolver, c6Var, c6Var2), 3);
                return b2Var;
            case 1:
                p90.b8 b8Var2 = (p90.b8) obj7;
                p69.j jVar2 = (p69.j) obj8;
                f0.d dVar = (f0.d) obj6;
                p69.g gVar = (p69.g) obj5;
                f1.d dVar2 = (f1.d) obj3;
                f1.d dVar3 = (f1.d) obj2;
                h9.c6 c6Var3 = (h9.c6) obj4;
                m1.bh bhVar = (m1.bh) obj;
                if (((Boolean) ((h9.c6) obj9).getValue()).booleanValue()) {
                    p90.b9.BF(b8Var2, null, 0, new d37.c0(dVar2, dVar3, (byte) 24), 3);
                } else {
                    Integer num = (Integer) c6Var3.getValue();
                    int iN = ((h9.cf) dVar.G.CH).N();
                    if (num != null) {
                        z = num.intValue() == iN;
                    }
                    jVar2.invoke(bhVar, Boolean.valueOf(z));
                }
                c6Var3.setValue(null);
                if (gVar != null) {
                    gVar.invoke(e28.r.KH);
                }
                return b2Var;
            case 2:
                String str3 = (String) obj8;
                String str4 = (String) obj7;
                String str5 = (String) obj9;
                String str6 = (String) obj4;
                n4.l lVar = (n4.l) obj6;
                String str7 = (String) obj5;
                String str8 = (String) obj3;
                n1.b9 b9Var = (n1.b9) obj;
                if (((f34.lb) obj2).K8) {
                    str3 = null;
                }
                if (lVar == null || (str = lVar.CG) == null || p79.x.D1(str)) {
                    str = null;
                }
                n1.b6.B4(p52.b2.C9(p52.t.C0(new String[]{str3, str4, str5, str6, str, str7, str8}), ", ", null, null, null, 62), b9Var);
                n1.b6.BK(b9Var, 0);
                return b2Var;
            case 3:
                c68.b1 b1Var = (c68.b1) obj8;
                p90.b8 b8Var3 = (p90.b8) obj7;
                h9.c6 c6Var4 = (h9.c6) obj9;
                h9.c6 c6Var5 = (h9.c6) obj4;
                p69.g gVar2 = (p69.g) obj6;
                f33.jf jfVar = (f33.jf) obj5;
                k73.d6 d6Var = (k73.d6) obj3;
                h9.c6 c6Var6 = (h9.c6) obj2;
                int iOrdinal = ((k73.dl) obj).ordinal();
                byte b56 = 29;
                if (iOrdinal == 0) {
                    c68.m.H(b1Var, new c70.js(b56));
                } else if (iOrdinal == 1) {
                    c68.m.H(b1Var, new c70.js(b56));
                    f07.bv.C1(jfVar, c6Var4, c6Var5, c6Var6, d6Var, gVar2, b8Var3, true);
                } else if (iOrdinal == 2 && (c7Var = (p90.c7) c6Var4.getValue()) != null) {
                    c7Var.J(null);
                }
                return b2Var;
            case 4:
                g62.c cVar = (g62.c) obj8;
                p69.b bVar3 = (p69.b) obj6;
                p90.b8 b8Var4 = (p90.b8) obj7;
                g12.j jVar3 = (g12.j) obj3;
                Context context = (Context) obj9;
                g33.n nVar = (g33.n) obj4;
                g66.bg bgVar = (g66.bg) obj5;
                k64.n nVar2 = (k64.n) obj2;
                Uri uri = (Uri) obj;
                if (uri != null) {
                    g72.b bVarD = g72.l.D(uri, cVar.D());
                    wp wpVar = (wp) bVar3.invoke();
                    p90.b9.BF(b8Var4, null, 0, new d54.j5(jVar3, context, wpVar, nVar, bgVar, nVar2, bVarD, uri, (byte) 4), 3).BM(new tq(bVarD, wpVar, (byte) 13));
                }
                return b2Var;
            case 5:
                f41.c4 c4Var2 = (f41.c4) obj8;
                f41.jx jxVar = (f41.jx) obj7;
                e89.rt rtVar = (e89.rt) obj9;
                g12.j jVar4 = (g12.j) obj3;
                f41.c3 c3Var = (f41.c3) obj4;
                p51.p pVar = (p51.p) obj6;
                f41.lx lxVar = (f41.lx) obj5;
                h9.cj cjVar = (h9.cj) obj2;
                e89.rr rrVar = rtVar.C;
                if (rrVar != null) {
                    str2 = rrVar.B;
                    if (rrVar.D != null) {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
                f41.ls lsVarS = f41.cn.S(jxVar.C(str2), c3Var);
                f44.hj hjVar = (f44.hj) pVar.getValue();
                boolean zBooleanValue = ((Boolean) rtVar.H.invoke()).booleanValue();
                k26.bj bjVar = rtVar.G;
                e92.k9 k9Var = jVar4 != null ? new e92.k9(jVar4) : null;
                f4.cx cxVar = new f4.cx((Object) lxVar, (Object) cjVar, (byte) 8);
                c68.b1 b1Var2 = c4Var2.B;
                bb5 bb5Var = new bb5(c4Var2, (byte) 12);
                b35 b35Var = new b35(i, c4Var2.D, cls, "", "7470168de58f", 0, (byte) 20);
                b35 b35Var2 = new b35(0, c4Var2.F, null, "", "65a814703650", i24, (byte) 21);
                f17.f fVar = c4Var2.G;
                int iOrdinal2 = bjVar.ordinal();
                if (iOrdinal2 == 0) {
                    klVar = c70.kl.PILL;
                } else if (iOrdinal2 == 1) {
                    klVar = c70.kl.INLINE_FILE_LINK;
                } else if (iOrdinal2 == 2) {
                    klVar = c70.kl.REPORT_FINDINGS_CARD;
                } else if (iOrdinal2 != 3) {
                    klVar = iOrdinal2 != 4 ? c70.kl.SESSION_DETAILS : c70.kl.SLASH_COMMAND;
                } else {
                    klVar = c70.kl.COMMENTS_CHIP;
                }
                return new f41.cj(new f33.m5(b1Var2, bb5Var, b35Var, b35Var2, fVar, c70.k9.HUB, klVar, new bb5(hjVar, (byte) 13), new f31.cb((byte) 27)), lsVarS, zBooleanValue, k9Var, cxVar);
            case 6:
                Float f = (Float) obj8;
                h88.d8 d8Var = (h88.d8) obj7;
                String str9 = (String) obj9;
                Float f22 = (Float) obj4;
                h85.bg bgVar2 = (h85.bg) obj6;
                Float f59 = (Float) obj5;
                String str10 = (String) obj3;
                h34.gf gfVar = (h34.gf) obj2;
                h85.l lVar2 = (h85.l) obj;
                if (Math.abs(lVar2.C) <= Float.MAX_VALUE) {
                    fFloatValue = lVar2.C;
                } else {
                    fFloatValue = 100.0f;
                    if (Math.abs(lVar2.F) <= Float.MAX_VALUE) {
                        fFloatValue = lVar2.F * (f != null ? f.floatValue() : 1.0f);
                    }
                }
                float fB41 = lVar2.B41(fFloatValue / (f != null ? f.floatValue() : 1.0f));
                if (!p52.b2.BQ(p52.t.D9(new String[]{"Crop", "FillBounds"}), d8Var.B48("contentScale"))) {
                    fFloatValue = Math.min(fFloatValue, (f != null ? f.floatValue() : 1.0f) * fB41);
                }
                float fB43 = lVar2.B43(fFloatValue);
                return new h85.bn(fB43, fB41, 0, new h23.bj(fB43, fB41, d8Var, f, str9, f22, bgVar2, f59, str10, gfVar), 12);
            case 7:
                i46.c0 c0Var = (i46.c0) obj8;
                l56.f fVar2 = (l56.f) obj7;
                p69.b bVar4 = (p69.b) obj6;
                j78.m3 m3Var = (j78.m3) obj5;
                i46.bp bpVar = (i46.bp) obj3;
                h9.c6 c6Var7 = (h9.c6) obj9;
                h9.c6 c6Var8 = (h9.c6) obj4;
                h9.c6 c6Var9 = (h9.c6) obj2;
                i04.b bVar5 = new i04.b(0, m3Var, cls2, "", "7756177d9344", 0, (byte) 17);
                byte b78 = 4;
                if (fVar2 != c0Var.CJ) {
                    c0Var.CJ = fVar2;
                    k30.b.BC(fVar2, new i46.p(c0Var, b78), null, null, new i46.bm(c0Var, bVar5, bVar4, b44), null, 45);
                }
                return new b32(fVar2, k30.b.BC(fVar2, new h48.db((Object) m3Var, (Object) c0Var, (Object) bpVar, (Object) c6Var7, (Object) c6Var8, (Object) c6Var9, (byte) 5), null, null, null, null, 61), (byte) 4);
            case 8:
                j78.gw gwVar = (j78.gw) obj7;
                f80.d dVar4 = (f80.d) obj6;
                l4.c cVar2 = (l4.c) obj5;
                j84.mr[] mrVarArr = (j84.mr[]) obj3;
                String str11 = (String) obj2;
                h9.c6 c6Var10 = (h9.c6) obj9;
                h9.c6 c6Var11 = (h9.c6) obj4;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                j78.gr grVar = (j78.gr) gwVar;
                if (((j78.k3) ((j78.k8) obj8)).B58(grVar.D0()) != null) {
                    ((b34) dVar4.CG).CG = new j83.p8(j84.kl.T(zBooleanValue2, cVar2.B()));
                } else {
                    mrVarArr[0] = new j84.mr(gwVar.getKey(), 1, j84.kl.T(zBooleanValue2, cVar2.B()), grVar.D0().D, j77.f6.B4((List) c6Var10.getValue(), gwVar.getKey()));
                }
                ((p69.g) c6Var11.getValue()).invoke(str11);
                return b2Var;
            case 9:
                v5 v5Var = (v5) obj8;
                b72 b72Var = (b72) obj7;
                p70.b2 b2Var2 = (p70.b2) obj6;
                bn0 bn0Var = (bn0) obj5;
                p69.g gVar3 = (p69.g) obj3;
                vt vtVar = (vt) obj2;
                h9.c6 c6Var12 = (h9.c6) obj9;
                h9.c6 c6Var13 = (h9.c6) obj4;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                if (!zBooleanValue3) {
                    v8 v8VarL = v5Var.L();
                    if ((v8VarL != null ? v8VarL.H : null) == null && !b72Var.M) {
                        b2Var2.CF = true;
                        i9.d dVar5 = cg7.B;
                        bn0.N(bn0Var, null, (List) c6Var12.getValue(), gVar3, null, false, false, null, false, false, true, false, null, null, null, true, null, new c70((Object) bn0Var, (Object) v5Var, (Object) vtVar, (Object) c6Var13, (byte) 11), new cd4(vtVar, (byte) 1), null, null, 0L, null, false, new c26.b5((byte) 13), 24739320);
                    } else if (!zBooleanValue3) {
                        vtVar.C(false);
                    }
                } else if (!zBooleanValue3) {
                    vtVar.C(false);
                }
                return b2Var;
            case 10:
                List list = (List) obj8;
                k6.m mVar = (k6.m) obj7;
                k3.bq bqVar = (k3.bq) obj9;
                k3.b1 b1Var3 = (k3.b1) obj4;
                k6.m mVar2 = (k6.m) obj6;
                k3.bq bqVar2 = (k3.bq) obj5;
                j93.q qVar2 = (j93.q) obj3;
                k6.m mVar3 = (k6.m) obj2;
                k6.h hVar = (k6.h) obj;
                int size = list.size();
                int i39 = 0;
                while (true) {
                    int i100 = i39;
                    if (i100 >= size) {
                        if (bqVar != null && b1Var3 != null) {
                            k3.k.Q(hVar, bqVar, b1Var3.B, mVar2, 0, 52);
                        }
                        k3.k.Q(hVar, bqVar2, qVar2.B, mVar3, 0, 52);
                        return b2Var;
                    }
                    p51.k kVar2 = (p51.k) list.get(i100);
                    k3.k.Q(hVar, (k3.bq) kVar2.CF, ((k3.b1) kVar2.CG).B, mVar, 0, 52);
                    i39++;
                }
                break;
            case 11:
                k51.h7 h7Var = (k51.h7) obj8;
                k2.f fVar3 = (k2.f) obj7;
                k3.h hVar2 = (k3.h) obj9;
                k2.f fVar4 = (k2.f) obj4;
                k39.b6 b6Var = (k39.b6) obj6;
                k3.bq bqVar3 = (k3.bq) obj5;
                j93.q qVar3 = (j93.q) obj3;
                k6.m mVar4 = (k6.m) obj2;
                k6.f fVar5 = (k6.f) obj;
                boolean z10 = h7Var.K;
                boolean z11 = h7Var.J;
                if (z10) {
                    fVar5.DG().L().D(fVar3, hVar2);
                    fVar5.F1();
                    float f83 = fVar4.B;
                    float f100 = fVar4.C;
                    ((k6.d) fVar5.DG().CG).J(f83, f100);
                    try {
                        k3.k.Q(fVar5, bqVar3, qVar3.B, mVar4, 0, 20);
                        ((k6.d) fVar5.DG().CG).J(-f83, -f100);
                        fVar5.DG().L().M();
                    } catch (Throwable th) {
                        ((k6.d) fVar5.DG().CG).J(-f83, -f100);
                        throw th;
                    }
                } else if (z11) {
                    fVar5.F1();
                }
                if (h7Var.H) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar5.J() >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar5.J() & 4294967295L));
                    j7.c cVarDG = fVar5.DG();
                    long jS = cVarDG.S();
                    cVarDG.L().B();
                    try {
                        ((k6.d) cVarDG.CG).C(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, 1);
                        b6Var.invoke(fVar5);
                        d37.b5.B1(cVarDG, jS);
                    } catch (Throwable th2) {
                        d37.b5.B1(cVarDG, jS);
                        throw th2;
                    }
                } else {
                    b6Var.invoke(fVar5);
                }
                if (!z11) {
                    fVar5.F1();
                }
                return b2Var;
            case 12:
                k84.bd bdVar = (k84.bd) obj8;
                Activity activity = (Activity) obj7;
                p69.b bVar6 = (p69.b) obj6;
                p69.g gVar4 = (p69.g) obj5;
                p69.b bVar7 = (p69.b) obj3;
                p69.g gVar5 = (p69.g) obj2;
                h9.c6 c6Var14 = (h9.c6) obj9;
                Context context2 = (Context) obj;
                boolean z12 = bdVar.G;
                boolean z13 = bdVar.B;
                if (z12) {
                    cgVar = null;
                } else if (bdVar.C) {
                    cgVar = bdVar.N;
                } else {
                    bdVar.C = true;
                    k84.c4 c4Var3 = new k84.c4(context2);
                    if (activity != null) {
                        c4Var3.setBaseContext(k84.r.B1(activity));
                    }
                    bVar6.invoke();
                    cgVar = (k84.cg) gVar5.invoke(c4Var3);
                    if (cgVar == null) {
                        c4Var3.setBaseContext(c4Var3.getApplicationContext());
                        cgVar = null;
                    } else {
                        bdVar.D = c4Var3;
                        cgVar.CG = z13;
                        cgVar.S(z13);
                        cgVar.addOnAttachStateChangeListener(bdVar.B2);
                        bdVar.N = cgVar;
                    }
                }
                if (cgVar == null) {
                    return new FrameLayout(context2);
                }
                k59.gj gjVar = new k59.gj(c6Var14, (byte) 22);
                k84.cg cgVar2 = bdVar.N;
                if (cgVar2 != null) {
                    bdVar.C();
                    k67.fq.B4(cgVar2);
                    if (z13) {
                        if (bdVar.K) {
                            z8 = bdVar.L;
                        }
                        bdVar.G(z8);
                        cgVar2.CH = bdVar.K;
                        bdVar.K = false;
                    }
                    if (bdVar.J) {
                        bdVar.G(false);
                        bdVar.J = false;
                    }
                    bdVar.F = obj4;
                    bdVar.W = new WeakReference(activity);
                    bdVar.T = gjVar;
                    if (activity != null && (c4Var = bdVar.D) != null) {
                        c4Var.setBaseContext(k84.r.B1(activity));
                    }
                }
                bVar6.invoke();
                gVar4.invoke(cgVar);
                if (!((Boolean) bVar7.invoke()).booleanValue()) {
                    return cgVar;
                }
                FrameLayout frameLayout = new FrameLayout(context2);
                frameLayout.addView(cgVar, -1, -1);
                return frameLayout;
            case 13:
                return B(obj);
            default:
                h9.c6 c6Var15 = (h9.c6) obj9;
                p37.b5 b5Var = (p37.b5) obj8;
                p34.h hVar3 = (p34.h) obj7;
                p34.b2 b2Var3 = (p34.b2) obj6;
                p36.b4 b4Var = (p36.b4) obj5;
                h9.c6 c6Var16 = (h9.c6) obj4;
                h9.c6 c6Var17 = (h9.c6) obj3;
                h9.c6 c6Var18 = (h9.c6) obj2;
                p38.q qVar4 = (p38.q) obj;
                p39.n nVar3 = (p39.n) c6Var15.getValue();
                long jB = qVar4.B();
                k2.f fVar6 = hVar3.B0;
                p38.c cVar3 = hVar3.J;
                List listF = hVar3.F(Double.valueOf(((((double) ((l58.b.BF(jB) - (l58.m.BJ(fVar6, nVar3.H()) + (nVar3.K() * b5Var.D()))) + b2Var3.G.C())) * b4Var.F) / ((double) b5Var.B)) + b4Var.C), l32.b0.BX((p34.r) c6Var15.getValue(), b5Var, hVar3.B0, b2Var3.G.C()));
                float fBF = l58.b.BF(qVar4.B());
                if (!listF.isEmpty()) {
                    Iterator it = listF.iterator();
                    if (it.hasNext()) {
                        float fC = ((p38.b) it.next()).C();
                        while (it.hasNext()) {
                            fC = Math.max(fC, ((p38.b) it.next()).C());
                        }
                        Iterator it2 = listF.iterator();
                        if (it2.hasNext()) {
                            float fC2 = ((p38.b) it2.next()).C();
                            while (it2.hasNext()) {
                                fC2 = Math.min(fC2, ((p38.b) it2.next()).C());
                            }
                            if (fC - fC2 <= 0.5f) {
                                kVar = new p51.k(listF, null);
                            } else {
                                Iterator it3 = p52.v.Q(listF).iterator();
                                p76.m mVar5 = (p76.m) it3;
                                if (mVar5.CH) {
                                    p52.bh bhVar2 = (p52.bh) it3;
                                    int iNextInt = bhVar2.nextInt();
                                    if (mVar5.CH) {
                                        float fAbs = Math.abs(((p38.b) listF.get(iNextInt)).C() - fBF);
                                        do {
                                            int iNextInt2 = bhVar2.nextInt();
                                            float fAbs2 = Math.abs(((p38.b) listF.get(iNextInt2)).C() - fBF);
                                            if (Float.compare(fAbs, fAbs2) > 0) {
                                                iNextInt = iNextInt2;
                                                fAbs = fAbs2;
                                            }
                                        } while (mVar5.CH);
                                    }
                                    kVar = new p51.k(p52.v.S(listF.get(iNextInt)), Integer.valueOf(iNextInt));
                                } else {
                                    o80.k.B1();
                                }
                            }
                        } else {
                            o80.k.B1();
                        }
                    } else {
                        o80.k.B1();
                    }
                    return null;
                }
                kVar = new p51.k(listF, null);
                List list2 = (List) kVar.CF;
                Integer num2 = (Integer) kVar.CG;
                boolean z14 = false;
                if (cVar3.D(qVar4, list2)) {
                    boolean zB = cVar3.B(qVar4, list2);
                    c6Var16.setValue(qVar4);
                    if (!zB || list2.isEmpty()) {
                        c6Var17.setValue(null);
                        c6Var18.setValue(null);
                    } else {
                        c6Var17.setValue(Double.valueOf(((p38.b) p52.b2.C1(list2)).B()));
                        c6Var18.setValue(num2);
                    }
                    z14 = true;
                }
                return Boolean.valueOf(z14);
        }
    }

    public /* synthetic */ kq(h9.c6 c6Var, p37.b5 b5Var, p34.h hVar, p34.b5 b5Var2, p34.b2 b2Var, p36.b bVar, p90.b8 b8Var, p39.r rVar) {
        this.CF = (byte) 13;
        this.CH = c6Var;
        this.CK = b5Var;
        this.CJ = hVar;
        this.CL = b5Var2;
        this.CM = b2Var;
        this.CN = bVar;
        this.CG = b8Var;
        this.CP = rVar;
    }

    public /* synthetic */ kq(k84.bd bdVar, Activity activity, Object obj, p69.b bVar, p69.g gVar, p69.b bVar2, p69.g gVar2, h9.c6 c6Var) {
        this.CF = (byte) 12;
        this.CK = bdVar;
        this.CG = activity;
        this.CJ = obj;
        this.CL = bVar;
        this.CM = gVar;
        this.CN = bVar2;
        this.CP = gVar2;
        this.CH = c6Var;
    }

    public /* synthetic */ kq(q qVar, p90.b8 b8Var, h9.c6 c6Var, p69.b bVar, d68.fc fcVar, g12.j jVar, ContentResolver contentResolver, h9.c6 c6Var2) {
        this.CF = (byte) 0;
        this.CK = qVar;
        this.CG = b8Var;
        this.CH = c6Var;
        this.CL = bVar;
        this.CM = fcVar;
        this.CN = jVar;
        this.CP = contentResolver;
        this.CJ = c6Var2;
    }

    public /* synthetic */ kq(f41.c4 c4Var, f41.jx jxVar, e89.rt rtVar, g12.j jVar, f41.c3 c3Var, p51.p pVar, f41.lx lxVar, h9.cj cjVar) {
        this.CF = (byte) 5;
        this.CK = c4Var;
        this.CG = jxVar;
        this.CH = rtVar;
        this.CN = jVar;
        this.CJ = c3Var;
        this.CL = pVar;
        this.CM = lxVar;
        this.CP = cjVar;
    }

    public /* synthetic */ kq(g62.c cVar, p69.b bVar, p90.b8 b8Var, g12.j jVar, Context context, g33.n nVar, g66.bg bgVar, k64.n nVar2) {
        this.CF = (byte) 4;
        this.CK = cVar;
        this.CL = bVar;
        this.CG = b8Var;
        this.CN = jVar;
        this.CH = context;
        this.CJ = nVar;
        this.CM = bgVar;
        this.CP = nVar2;
    }

    public /* synthetic */ kq(i46.c0 c0Var, l56.f fVar, p69.b bVar, j78.m3 m3Var, i46.bp bpVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3) {
        this.CF = (byte) 7;
        this.CK = c0Var;
        this.CG = fVar;
        this.CL = bVar;
        this.CM = m3Var;
        this.CN = bpVar;
        this.CH = c6Var;
        this.CJ = c6Var2;
        this.CP = c6Var3;
    }

    public /* synthetic */ kq(p90.b8 b8Var, p69.j jVar, f0.d dVar, p69.g gVar, h9.c6 c6Var, f1.d dVar2, f1.d dVar3, h9.c6 c6Var2) {
        this.CF = (byte) 1;
        this.CG = b8Var;
        this.CK = jVar;
        this.CL = dVar;
        this.CM = gVar;
        this.CH = c6Var;
        this.CN = dVar2;
        this.CP = dVar3;
        this.CJ = c6Var2;
    }

    public /* synthetic */ kq(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, h9.c6 c6Var, h9.c6 c6Var2, byte b) {
        this.CF = b;
        this.CK = obj;
        this.CG = obj2;
        this.CL = obj3;
        this.CM = obj4;
        this.CN = obj5;
        this.CP = obj6;
        this.CH = c6Var;
        this.CJ = c6Var2;
    }

    public /* synthetic */ kq(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.CF = b;
        this.CK = obj;
        this.CG = obj2;
        this.CH = obj3;
        this.CJ = obj4;
        this.CL = obj5;
        this.CM = obj6;
        this.CN = obj7;
        this.CP = obj8;
    }
}
