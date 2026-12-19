package f94;

import android.app.Activity;
import android.content.ClipData;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import c70.mj;
import c70.mn;
import c70.mp;
import c70.sk;
import c70.sm;
import c84.g4;
import c89.df;
import c89.f2;
import d5.dl;
import d54.bh7;
import d69.ft;
import d72.fz;
import d98.fq;
import d98.nv;
import e4.cz;
import e81.h5;
import e81.jh;
import f04.ds;
import f16.fs;
import f19.kt;
import f31.fr;
import f33.ck4;
import f44.d9;
import f44.kk;
import f60.db;
import f88.k3;
import g82.d4;
import h07.dj;
import h14.h3;
import h14.j5;
import h48.g6;
import h48.g7;
import h9.dq;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k67.fv;
import m1.d1;
import m1.d2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ v(j5 j5Var, h3 h3Var, Object obj, h9.c6 c6Var) {
        this.CF = (byte) 16;
        this.CG = j5Var;
        this.CJ = h3Var;
        this.CH = obj;
        this.CK = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0622  */
    /* JADX WARN: Code duplicated, block: B:218:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:219:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:262:0x079d  */
    /* JADX WARN: Code duplicated, block: B:282:0x084c  */
    /* JADX WARN: Code duplicated, block: B:287:0x0862  */
    /* JADX WARN: Code duplicated, block: B:420:0x0b06  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        String str;
        k3 k3Var;
        p pVarT;
        int size;
        Character chCR;
        char cCharAt;
        Object obj2;
        String str2;
        g92.ch chVarH;
        g51.c c5Var;
        byte b;
        h07.c8 c8Var;
        byte[] bArrArray;
        List listT;
        c70.p cVar;
        byte b44 = 10;
        float fJ = 1.0f;
        int i = 4;
        byte b56 = 16;
        byte b78 = 2;
        byte b88 = 3;
        boolean z8 = true;
        byte b100 = 0;
        int i24 = 0;
        p pVar = null;
        bArr = null;
        byte[] bArr = null;
        switch (this.CF) {
            case 0:
                bc_ bc_Var = (bc_) this.CG;
                Object obj3 = this.CH;
                d dVar = (d) this.CJ;
                String str3 = (String) this.CK;
                bc_Var.KH = obj3;
                dVar.F = true;
                dVar.G = (mp) obj;
                bc_Var.KN.C(new c17.b9(b78, ((Number) ((nv) bc_Var.K2.CG).invoke()).longValue(), str3));
                return p51.b2.B;
            case 1:
                ArrayList arrayList = (ArrayList) this.CH;
                df dfVar = (df) this.CJ;
                p70.b2 b2Var = (p70.b2) this.CK;
                bc_ bc_Var2 = (bc_) this.CG;
                g04.bf bfVar = (g04.bf) obj;
                db dbVar = bfVar.C;
                int size2 = arrayList.size();
                int i39 = 0;
                while (i39 < size2) {
                    Object obj4 = arrayList.get(i39);
                    i39++;
                    f96.p pVar2 = (f96.p) obj4;
                    bfVar.B();
                    cl clVar = (cl) dbVar;
                    List list = bd.B;
                    r rVarG = clVar.G();
                    p pVar3 = rVarG instanceof p ? (p) rVarG : pVar;
                    if (pVar3 != null) {
                        c cVarFQ = pVar3.FQ();
                        if (pVar2 instanceof f96.c) {
                            f96.c cVar2 = (f96.c) pVar2;
                            String str4 = cVar2.B;
                            String str5 = cVar2.C;
                            if (str5 == null) {
                                str5 = cVarFQ.B;
                            }
                            pVarT = new q(c.B(cVarFQ, str5, str4, false, false, false, 6));
                        } else if (pVar2 instanceof f96.b) {
                            pVarT = pVar3.CP(c.B(cVarFQ, null, null, true, false, false, 79));
                        } else if (pVar2 instanceof f96.m) {
                            g04.z zVar = ((f96.m) pVar2).CF;
                            if (zVar instanceof g04.w) {
                                pVarT = pVar3.CP(c.B(cVarFQ, null, null, false, true, false, 95));
                            } else if (zVar.equals(g04.v.CH)) {
                                pVarT = pVar3.CP(c.B(cVarFQ, null, null, false, false, false, 95));
                            } else if (zVar instanceof g04.j) {
                                if ((pVar3 instanceof q ? (q) pVar3 : null) != null) {
                                    pVarT = new q(c.B(cVarFQ, null, null, false, false, ((g04.j) zVar).B.B != c89.p.CG ? 1 : b100, 63));
                                } else {
                                    pVarT = bd.T(pVar3);
                                    if (pVarT != null) {
                                    }
                                }
                            } else {
                                pVarT = bd.T(pVar3);
                                if (pVarT != null) {
                                }
                            }
                        } else if (!p70.q.H(pVar2, f96.g.CH) && (pVarT = bd.T(pVar3)) != null) {
                        }
                        clVar.R(pVarT);
                    }
                    bc_Var2.CX(bfVar, pVar2);
                    if (pVar2 instanceof f96.h) {
                        ArrayList arrayList2 = ((f96.h) pVar2).CG;
                        if (!arrayList2.isEmpty()) {
                            int size3 = arrayList2.size();
                            int i100 = b100;
                            while (i100 < size3) {
                                Object obj5 = arrayList2.get(i100);
                                i100++;
                                f88.bc_ bc_Var3 = ((f88.v) obj5).B;
                                if (!bc_Var3.G && (bc_Var3.K() instanceof f2)) {
                                    if (bc_Var2.KW.T().size() == 1) {
                                        bfVar.B();
                                        clVar.R.setValue(Long.valueOf(bfVar.F.F));
                                    }
                                }
                            }
                        }
                    }
                    if (pVar2 instanceof f96.b) {
                        clVar.K(true);
                    }
                    if (clVar.G() instanceof q) {
                        g04.b8.H(clVar);
                    }
                    b100 = 0;
                    pVar = null;
                }
                if ((dfVar instanceof c89.bn) && p70.q.H(((c89.bn) dfVar).B, Boolean.TRUE)) {
                    bfVar.B();
                    ds.DQ((cl) dbVar, true);
                }
                if (b2Var.CF && arrayList.contains(f96.b.CH)) {
                    bfVar.B();
                    cl clVar2 = (cl) dbVar;
                    r rVarG2 = clVar2.G();
                    q qVar = rVarG2 instanceof q ? (q) rVarG2 : null;
                    if (qVar == null || (str = qVar.CF.F) == null || (k3Var = (k3) fq.H(clVar2.BL().B, str)) == null) {
                        z = false;
                    } else {
                        Set set = g4.B;
                        if (g4.C(k3Var.C())) {
                            z = false;
                            ds.DQ(clVar2, false);
                        } else {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
                bfVar.B();
                r rVarG3 = ((cl) dbVar).G();
                q qVar2 = rVarG3 instanceof q ? (q) rVarG3 : null;
                return Boolean.valueOf((qVar2 == null || qVar2.CF.G) ? z : true);
            case 2:
                ArrayList arrayList3 = (ArrayList) this.CG;
                g02.c9 c9Var = (g02.c9) this.CH;
                int[] iArr = (int[]) this.CJ;
                int[] iArr2 = (int[]) this.CK;
                d1 d1Var = (d1) obj;
                int size4 = arrayList3.size();
                int i101 = 0;
                while (i101 < size4) {
                    Object obj6 = arrayList3.get(i101);
                    int i102 = i101 + 1;
                    int i103 = i24 + 1;
                    if (i24 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    d2 d2Var = (d2) obj6;
                    if (c9Var.D == null) {
                        d1Var.K(d2Var, iArr[i24], iArr2[i24], 0.0f);
                    } else {
                        d1.B5(d1Var, d2Var, iArr[i24], iArr2[i24], null, 12);
                    }
                    i101 = i102;
                    i24 = i103;
                }
                return p51.b2.B;
            case 3:
                p69.b bVar = (p69.b) this.CG;
                p69.b bVar2 = (p69.b) this.CH;
                g5.b7 b7Var = (g5.b7) this.CJ;
                g5.bd bdVar = (g5.bd) this.CK;
                f7.j jVar = (f7.j) obj;
                bVar.invoke();
                if (bVar2 != null ? ((Boolean) bVar2.invoke()).booleanValue() : true) {
                    jVar.close();
                }
                b7Var.BD(bdVar);
                return p51.b2.B;
            case 4:
                p70.b5 b5Var = (p70.b5) this.CG;
                String str6 = (String) this.CK;
                p70.b5 b5Var2 = (p70.b5) this.CH;
                List list2 = (List) this.CJ;
                p79.q qVar3 = (p79.q) obj;
                int i104 = qVar3.D().CF;
                int i105 = i104;
                while (true) {
                    int i106 = b5Var.CF;
                    if (i105 > i106) {
                        int i107 = i105 - 1;
                        p76.l lVarS = p76.v.S(i107, i106);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it = lVarS.iterator();
                        while (((p76.m) it).CH) {
                            Object next = ((p52.bh) it).next();
                            if (p79.x.CG(" \t│", str6.charAt(((Number) next).intValue()))) {
                                arrayList4.add(next);
                            } else {
                                size = arrayList4.size();
                                chCR = p79.x.CR(str6, (i105 - size) - 1);
                                if (size == 0) {
                                    cCharAt = str6.charAt(i107);
                                    g54.k kVar = g54.k.B;
                                    if (!g54.k.P(cCharAt) || p79.x.CG("\\\r\n", cCharAt)) {
                                        size = 1;
                                        i105 -= size;
                                    }
                                } else if (chCR == null || chCR.charValue() == '\n' || p79.x.CG("\r\n", str6.charAt(i105)) || i105 == i104) {
                                    i105 -= size;
                                }
                            }
                        }
                        size = arrayList4.size();
                        chCR = p79.x.CR(str6, (i105 - size) - 1);
                        if (size == 0) {
                            cCharAt = str6.charAt(i107);
                            g54.k kVar2 = g54.k.B;
                            if (!g54.k.P(cCharAt)) {
                            }
                            size = 1;
                            i105 -= size;
                        } else {
                            if (chCR == null) {
                                continue;
                            }
                            i105 -= size;
                        }
                    }
                }
                b5Var.CF = qVar3.D().CG + 1;
                while (b5Var2.CF < list2.size() && ((p76.n) list2.get(b5Var2.CF)).CG < i104) {
                    b5Var2.CF++;
                }
                p76.n nVarX = p76.v.X(i105, i104);
                if (b5Var2.CF == list2.size() || ((p76.n) list2.get(b5Var2.CF)).CF > i104) {
                    return nVarX;
                }
                return null;
            case 5:
                ((m57.f) obj).B3((String) this.CK, (Integer) this.CG, (Long) this.CH, 12, (Map) this.CJ);
                return p51.b2.B;
            case 6:
                ((m57.f) obj).G((String) this.CK, (String) this.CG, (RuntimeException) this.CH, (Map) this.CJ);
                return p51.b2.B;
            case 7:
                g82.bw bwVar = (g82.bw) this.CG;
                g82.bv bvVar = (g82.bv) this.CH;
                g82.k kVar3 = (g82.k) this.CJ;
                dq dqVar = (dq) this.CK;
                k3.bx bxVar = (k3.bx) obj;
                if (bwVar == null) {
                    if (bvVar != null && bvVar.CN) {
                        fJ = 0.0f;
                    } else if (kVar3 == null) {
                        fJ = d4.J(((Number) dqVar.getValue()).floatValue());
                    } else {
                        if ((bvVar != null ? bvVar.K0 : null) == null) {
                            fJ = d4.J(((Number) dqVar.getValue()).floatValue());
                        }
                    }
                    bxVar.D(fJ);
                }
                return p51.b2.B;
            case 8:
                n4.l lVar = (n4.l) this.CG;
                e6.b8 b8Var = (e6.b8) this.CH;
                List list3 = (List) this.CJ;
                p90.b8 b8Var2 = (p90.b8) this.CK;
                n1.b9 b9Var = (n1.b9) obj;
                n1.b6.BS(b9Var, lVar);
                kt ktVar = new kt(b8Var, b44);
                n1.b6.C0(b9Var, new n1.s(ktVar, new f92.c9(b8Var, list3, ktVar, (byte) 25), false));
                n1.b6.X(b9Var, new g82.x(b8Var2, b8Var, b88));
                return p51.b2.B;
            case 9:
                g92.c cVar3 = (g92.c) this.CG;
                ArrayList arrayList5 = (ArrayList) this.CH;
                ft ftVar = (ft) this.CJ;
                ArrayList arrayList6 = (ArrayList) this.CK;
                ClipData.Item item = (ClipData.Item) obj;
                k42.g gVar = g92.c4.B;
                Uri uri = item.getUri();
                Uri uriQ = uri != null ? g72.l.Q(uri) : null;
                CharSequence text = item.getText();
                if (text == null) {
                    if (uriQ == null) {
                        text = null;
                    } else {
                        Uri uri2 = (p70.q.H(uriQ.getScheme(), "https") || p70.q.H(uriQ.getScheme(), "http")) ? uriQ : null;
                        if (uri2 != null) {
                            text = uri2.toString();
                        } else {
                            text = null;
                        }
                    }
                }
                if (uriQ == null) {
                    c5Var = new g92.c5(g92.c4.B(null, text, null, false, ftVar));
                } else if (!p70.q.H(uriQ.getScheme(), "content")) {
                    c5Var = new g92.c5(g92.c4.B(uriQ, text, null, false, ftVar));
                } else if (!ftVar.B && !ftVar.C && (text == null || !ftVar.D)) {
                    c5Var = new g92.c5(ftVar.H(uriQ));
                } else if (cVar3 != g92.c.CG || arrayList5.isEmpty()) {
                    c5Var = new g92.c6(uriQ, text);
                } else {
                    if (!arrayList5.isEmpty()) {
                        int size5 = arrayList5.size();
                        int i108 = 0;
                        while (true) {
                            if (i108 < size5) {
                                Object obj7 = arrayList5.get(i108);
                                i108++;
                                h9.b7 b7Var2 = g92.h.B;
                                String strC = g25.bd.C((String) obj7);
                                if (strC == null || p79.x.CG(strC, '*') || strC.equals("application/octet-stream")) {
                                    c5Var = new g92.c6(uriQ, text);
                                }
                            }
                        }
                    }
                    p69.g gVar2 = (p69.g) ftVar.F;
                    int size6 = arrayList5.size();
                    int i109 = 0;
                    do {
                        if (i109 < size6) {
                            obj2 = arrayList5.get(i109);
                            i109++;
                        } else {
                            obj2 = null;
                        }
                        str2 = (String) obj2;
                        if (str2 != null) {
                            chVarH = g92.c4.B(uriQ, text, str2, true, ftVar);
                        } else {
                            chVarH = ftVar.H(uriQ);
                        }
                        c5Var = new g92.c5(chVarH);
                    } while (!((Boolean) gVar2.invoke(obj2)).booleanValue());
                    str2 = (String) obj2;
                    if (str2 != null) {
                        chVarH = g92.c4.B(uriQ, text, str2, true, ftVar);
                    } else {
                        chVarH = ftVar.H(uriQ);
                    }
                    c5Var = new g92.c5(chVarH);
                }
                Uri uri3 = item.getUri();
                g92.cc ccVar = g92.cc.CH;
                boolean zEquals = c5Var.equals(new g92.c5(ccVar));
                g51.c c5Var2 = c5Var;
                c5Var2 = c5Var;
                if (zEquals && uri3 != null) {
                    c5Var2 = c5Var;
                    if (!((Boolean) ((g92.c0) ftVar.H).invoke(uri3)).booleanValue()) {
                        c5Var2 = new g92.c5(g92.c7.CH);
                    }
                }
                if (c5Var2 instanceof g92.c6) {
                    b = 0;
                } else {
                    b = c5Var2 instanceof g92.c5 ? (byte) 1 : (byte) -2;
                }
                if (b == -1) {
                    o80.k.X();
                    return null;
                }
                if (b != 0) {
                    g92.ch chVar = ((g92.c5) c5Var2).B;
                    if (p70.q.H(chVar, ccVar)) {
                        z8 = false;
                    } else {
                        if (!(chVar instanceof g92.cf)) {
                            o80.k.X();
                            return null;
                        }
                        arrayList6.add(new g92.c2((g92.cf) chVar));
                    }
                } else {
                    arrayList6.add(new g92.c1((g92.c6) c5Var2));
                }
                return Boolean.valueOf(z8);
            case 10:
                ((p69.g) this.CG).invoke(new h01.b4(new p70.b2(), (e6.b1) obj, (cz) this.CH, (p69.k) this.CJ, (p69.l) this.CK));
                return p51.b2.B;
            case 11:
                e4.f2 f2Var = (e4.f2) this.CG;
                o6.d dVar2 = (o6.d) this.CH;
                h9.c6 c6Var = (h9.c6) this.CJ;
                h9.cf cfVar = (h9.cf) this.CK;
                m1.bh bhVar = (m1.bh) obj;
                p51.b2 b2Var2 = p51.b2.B;
                if (!o6.h.F(((cz) c6Var.getValue()).GT(), 0.0f)) {
                    int iD = p72.c.D(Float.intBitsToFloat((int) (bhVar.BT((((long) Float.floatToRawIntBits((int) (bhVar.P() & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32)) & 4294967295L))) - (((int) (m1.x.M(bhVar).P() & 4294967295L)) - f2Var.B(dVar2));
                    cfVar.P(iD >= 0 ? iD : 0);
                }
                return b2Var2;
            case 12:
                h07.cl clVar3 = (h07.cl) this.CG;
                h9.c6 c6Var2 = (h9.c6) this.CH;
                o6.n nVar = (o6.n) this.CJ;
                dq dqVar2 = (dq) this.CK;
                k6.h hVar = (k6.h) obj;
                c6Var2.setValue(Boolean.TRUE);
                if (clVar3 != null) {
                    k6.h.CQ(hVar, clVar3.C, 0L, 0L, nVar.G(), nVar.F(), ((Number) dqVar2.getValue()).floatValue(), null, 0, 966);
                }
                return p51.b2.B;
            case 13:
                fv fvVar = (fv) this.CG;
                k02.b bVar3 = (k02.b) this.CH;
                List list4 = (List) this.CJ;
                h9.c6 c6Var3 = (h9.c6) this.CK;
                int iIntValue = ((Integer) obj).intValue();
                if (!((Boolean) c6Var3.getValue()).booleanValue()) {
                    k67.x xVarH = fvVar.H();
                    if (xVarH instanceof k67.w) {
                        c68.m.H(bVar3.B, new mn(iIntValue, list4.size(), ((k67.w) xVarH).B));
                    } else if (!xVarH.equals(k67.v.CH)) {
                        o80.k.X();
                        return null;
                    }
                }
                return p51.b2.B;
            case 14:
                dj djVar = (dj) this.CG;
                p69.g gVar3 = (p69.g) this.CH;
                h07.c9 c9Var2 = (h07.c9) this.CJ;
                q19.t tVar = (q19.t) this.CK;
                k2.d dVar3 = (k2.d) obj;
                if (!djVar.B) {
                    long j = dVar3.B;
                    if (c9Var2.G()) {
                        c8Var = new h07.c8(j, 2);
                    } else {
                        k2.f fVarV = h02.b5.V(c9Var2.D(), c9Var2.F(), tVar.J(), (((long) Float.floatToRawIntBits(tVar.G())) << 32) | (((long) Float.floatToRawIntBits(tVar.H())) & 4294967295L), c9Var2.H());
                        if (fVarV == null) {
                            c8Var = new h07.c8(j, 3);
                        } else {
                            c8Var = new h07.c8(j, fVarV.B(j) ? (byte) 1 : (byte) 2);
                        }
                    }
                    gVar3.invoke(c8Var);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d2 d2Var2 = (d2) this.CG;
                d2 d2Var3 = (d2) this.CH;
                d2 d2Var4 = (d2) this.CJ;
                dl dlVar = (dl) this.CK;
                d1 d1Var2 = (d1) obj;
                d1Var2.K(d2Var2, 0, 0, 0.0f);
                if (d2Var3 != null) {
                    d1Var2.K(d2Var3, 0, Math.min(dlVar.C.N() + dlVar.B.N(), d2Var2.CG) - d2Var3.CG, 0.0f);
                }
                if (d2Var4 != null) {
                    d1Var2.K(d2Var4, 0, d2Var2.CG, 0.0f);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new bh7((j5) this.CG, (h3) this.CJ, this.CH, (h9.c6) this.CK);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p90.b8 b8Var3 = (p90.b8) this.CG;
                h9.c6 c6Var4 = (h9.c6) this.CH;
                h17.m mVar = (h17.m) this.CJ;
                l4.c cVar4 = (l4.c) this.CK;
                k1.b6 b6Var = (k1.b6) obj;
                if (b6Var.B() != ((Boolean) c6Var4.getValue()).booleanValue()) {
                    c6Var4.setValue(Boolean.valueOf(b6Var.B()));
                    p90.b9.BF(b8Var3, null, 0, new ck4(mVar, cVar4, c6Var4, (byte) 20), 3);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h17.m mVar2 = (h17.m) this.CG;
                d2 d2Var5 = (d2) this.CH;
                d2 d2Var6 = (d2) this.CJ;
                d2 d2Var7 = (d2) this.CK;
                d1 d1Var3 = (d1) obj;
                e0.b4 b4Var = mVar2.B;
                h9.cd cdVar = b4Var.M;
                mVar2.D.setValue(Boolean.valueOf((Float.isNaN(cdVar.C()) || p72.c.D(cdVar.C()) == 0) ? false : true));
                b4Var.C();
                b4Var.J.getValue();
                b4Var.F();
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    h17.d dVar4 = (h17.d) b4Var.L.getValue();
                    j4.k.F(lVarB, lVarC, gVarG);
                    mVar2.C.setValue(dVar4);
                    d1Var3.Q(d2Var5, 0, 0, 1.0f);
                    d1Var3.Q(d2Var6, d2Var5.CF - d2Var6.CF, 0, 0.0f);
                    if (d2Var7 != null) {
                        d1Var3.K(d2Var7, 0, 0, 0.0f);
                    }
                    return p51.b2.B;
                } catch (Throwable th) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th;
                }
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                f75.q qVar4 = (f75.q) this.CG;
                g62.c cVar5 = (g62.c) this.CH;
                p69.b bVar4 = (p69.b) this.CJ;
                h24.bc_ bc_Var4 = (h24.bc_) this.CK;
                h24.bf bfVar2 = (h24.bf) qVar4.CH;
                long jD = cVar5.D();
                g0.j jVar2 = new g0.j(1, bc_Var4, null, "", "fc07c8f07458", 0, (byte) 18);
                synchronized (bfVar2) {
                    try {
                        byte[] bArr2 = (byte[]) jVar2.invoke(new h07.d(0, bfVar2.B, null, "", "b7f5b46b9855", 0, (byte) 25));
                        if (bArr2 != null && bArr2.length == 24) {
                            bArr = bArr2;
                        }
                        if (bArr == null) {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
                            byte[] bArr3 = new byte[16];
                            new SecureRandom().nextBytes(bArr3);
                            bArrArray = byteBufferAllocate.put(bArr3).putLong(jD).array();
                            boolean zH = p70.q.H(jVar2.invoke(new h07.d(0, bfVar2.B, null, "", "e4de6a292c7f", 0, (byte) 24)), Boolean.TRUE);
                            if (!((Boolean) bVar4.invoke()).booleanValue()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            jVar2.invoke(new d9((Object) bfVar2, (Object) bArrArray, zH, (byte) 15));
                        } else {
                            bArrArray = bArr;
                        }
                        bArrArray.getClass();
                        String strT = p79.g.T(bArrArray, 0, 16, 4);
                        Long lValueOf = Long.valueOf(ByteBuffer.wrap(bArrArray).getLong(16));
                        if (bArr != null) {
                            z8 = false;
                        }
                        listT = p52.v.T(strT, lValueOf, Boolean.valueOf(z8));
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return listT;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return new h35.w((b00.x) obj, p90.b9.BF((p90.b8) this.CG, null, 0, new ck4((h35.x) this.CH, (p69.b) this.CJ, (h35.c) this.CK, (byte) 22), 3), b100);
            case 21:
                h35.bj bjVar = (h35.bj) this.CG;
                p69.b bVar5 = (p69.b) this.CH;
                sm smVar = (sm) this.CJ;
                p69.g gVar4 = (p69.g) this.CK;
                mj mjVarB = bjVar.B((h35.c0) obj, (c70.cl) bVar5.invoke(), smVar);
                if (mjVarB != null) {
                    gVar4.invoke(mjVarB);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                k26.bb bbVar = (k26.bb) this.CG;
                h5 h5Var = (h5) this.CH;
                h34.w wVar = (h34.w) this.CJ;
                g16.b2 b2Var3 = (g16.b2) this.CK;
                return new h36.w(bbVar, h5Var, wVar, (jh) b2Var3.G(jh.class, null), (c68.b1) b2Var3.G(c68.b1.class, null), (c72.bb) b2Var3.G(c72.bb.class, null), (g21.k) b2Var3.G(g21.k.class, null), new fs(b2Var3, (byte) 27), (g12.j) b2Var3.G(g12.j.class, null));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                String str7 = (String) this.CK;
                h5 h5Var2 = (h5) this.CG;
                p69.g gVar5 = (p69.g) this.CH;
                g16.b2 b2Var4 = (g16.b2) this.CJ;
                return new h36.bq(str7, h5Var2, gVar5, (c68.b1) b2Var4.G(c68.b1.class, null), (g21.k) b2Var4.G(g21.k.class, null), new fs(b2Var4, (byte) 28), (g12.j) b2Var4.G(g12.j.class, null));
            case 24:
                h37.d dVar5 = (h37.d) this.CG;
                Configuration configuration = (Configuration) this.CH;
                Resources resources = (Resources) this.CJ;
                Activity activity = (Activity) this.CK;
                k84.b2 b2VarC = dVar5.C((k84.c4) obj);
                if (b2VarC != null) {
                    b2VarC.setLayerType(2, null);
                } else {
                    b2VarC = null;
                }
                dVar5.G.B4(configuration, resources, activity, null);
                return b2VarC;
            case 25:
                d44.w wVar2 = (d44.w) this.CG;
                Object obj8 = this.CH;
                p51.k kVar4 = (p51.k) this.CJ;
                h35.c cVar6 = (h35.c) this.CK;
                wVar2.BJ(false, obj8, kVar4, (h40.z) obj);
                if (!cVar6.B() && cVar6.B.C().B(z9.w.CJ)) {
                    cVar6.C(false);
                }
                return p51.b2.B;
            case 26:
                String str8 = (String) this.CK;
                List list5 = (List) this.CG;
                h9.c6 c6Var5 = (h9.c6) this.CH;
                h48.t tVar2 = (h48.t) this.CJ;
                n1.b9 b9Var2 = (n1.b9) obj;
                n1.b6.B4(str8, b9Var2);
                n1.b6.BK(b9Var2, 0);
                if (((Boolean) c6Var5.getValue()).booleanValue()) {
                    n1.b6.BB(b9Var2, true);
                }
                n1.b6.N(b9Var2, null, new h34.cn((Object) tVar2, (byte) 17));
                if (list5 != null) {
                    n1.b6.B6(b9Var2, list5);
                }
                return p51.b2.B;
            case 27:
                h48.c9 c9Var3 = (h48.c9) this.CG;
                h35.b9 b9Var3 = (h35.b9) this.CH;
                e81.bf bfVar3 = (e81.bf) this.CJ;
                sk skVar = (sk) this.CK;
                d27.g gVar6 = (d27.g) obj;
                p51.b2 b2Var5 = p51.b2.B;
                com.anthropic.claude.ui.components.snackbar.b.B(gVar6, c9Var3.KG);
                if (gVar6 instanceof d27.f) {
                    boolean z10 = bfVar3 instanceof e81.b8;
                    c68.b1 b1Var = c9Var3.KB;
                    if (((Boolean) c9Var3.CP.V.getValue()).booleanValue() || !(z10 || (bfVar3 instanceof e81.bb))) {
                        cVar = new c70.c(i, (byte) 23);
                    } else {
                        String strB = h48.c1.B(bfVar3);
                        if (!z10) {
                            strB = null;
                        }
                        cVar = new c70.r(strB, z10 ? null : h48.c1.B(bfVar3), skVar, b56);
                    }
                    c68.m.H(b1Var, cVar);
                } else {
                    b9Var3.invoke();
                }
                return b2Var5;
            case 28:
                List list6 = (List) this.CG;
                h48.dj djVar2 = (h48.dj) this.CH;
                Map map = (Map) this.CJ;
                i9.d dVar6 = (i9.d) this.CK;
                int i110 = g7.CF;
                ((e6.b1) obj).F(list6.size(), new fr(list6), new g6(new h48.d1((byte) 6), list6, b100), new i9.d(802480018, new fz(list6, dVar6, djVar2, map, (byte) 11), true));
                return p51.b2.B;
            default:
                g67.bs bsVar = (g67.bs) this.CG;
                g74.b1 b1Var2 = (g74.b1) this.CH;
                g67.l lVar2 = (g67.l) this.CJ;
                h9.cf cfVar2 = (h9.cf) this.CK;
                p70.b2 b2Var6 = new p70.b2();
                p70.b2 b2Var7 = new p70.b2();
                ((g67.bn) bsVar).D(k26.bl.CF, b1Var2, new kk((Object) b2Var6, (Object) b2Var7, (Object) lVar2, obj, (byte) 21), new h48.cd((byte) 7));
                b2Var6.CF = true;
                if (!b2Var7.CF) {
                    d37.b5.X(1, cfVar2);
                }
                return p51.b2.B;
        }
    }

    public /* synthetic */ v(ArrayList arrayList, df dfVar, p70.b2 b2Var, bc_ bc_Var) {
        this.CF = (byte) 1;
        this.CH = arrayList;
        this.CJ = dfVar;
        this.CK = b2Var;
        this.CG = bc_Var;
    }

    public /* synthetic */ v(p70.b5 b5Var, String str, p70.b5 b5Var2, List list) {
        this.CF = (byte) 4;
        this.CG = b5Var;
        this.CK = str;
        this.CH = b5Var2;
        this.CJ = list;
    }

    public /* synthetic */ v(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
    }

    public /* synthetic */ v(String str, Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CK = str;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }
}
