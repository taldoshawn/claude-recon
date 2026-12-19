package f89;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import b70.b3;
import c62.bh;
import c84.g4;
import com.anthropic.claude.notification.AccountCheckWorker;
import d2.bd;
import d2.c5;
import d2.cc;
import d2.f1;
import d2.fn;
import d3.d8;
import d3.d9;
import d54.g2;
import d54.r3;
import d55.hc;
import d56.b7;
import d72.fl;
import d98.d03;
import d98.d07;
import e54.b8;
import e58.bl;
import e92.dr;
import f04.ds;
import f15.kf;
import f16.xj;
import f4.cq;
import f4.d7;
import f88.tp;
import g82.d4;
import g86.b4;
import h0.bw;
import h06.br;
import h14.b0;
import h34.gt;
import h75.k5;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.cj;
import h9.ct;
import i05.bz;
import i13.cg;
import i22.c9;
import io.sentry.hl;
import j07.c7;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import k3.b1;
import k32.d5;
import k56.pg;
import k56.ph;
import k58.df;
import k67.cr;
import l04.b6;
import m90.jk;
import m90.l2;
import org.chromium.net.R;
import p52.b2;
import p79.b5;
import p90.b9;
import p90.c8;
import q20.bg;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static Context B;
    public static volatile j07.t C;

    public static final void B(j6.w wVar, boolean z, p69.b bVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1236383285);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(wVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            cc ccVarJ = c5.J(null, 0.0f, 3);
            j6.m mVar2 = j6.c.CK;
            d2.r.G((i24 & 14) | 200064, 18, ccVarJ.B(c5.F(null, mVar2, null, 13)), c5.K(null, 0.0f, 3).B(c5.Q(null, mVar2, null, 13)), bfVar, null, null, i9.k.G(-721169933, new bd(bVar, wVar, (byte) 10), bfVar), z);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b8(z, bVar, wVar, i);
        }
    }

    public static long B0(long j, long j30) {
        int i;
        long j60 = j / j30;
        return (j - (j30 * j60) == 0 || (i = ((int) ((j ^ j30) >> 63)) | 1) >= 0) ? j60 : j60 + ((long) i);
    }

    public static Date B1(String str) {
        try {
            return new Date(p.C9(str));
        } catch (IllegalArgumentException unused) {
            p99.d.B3(e8.l.W("timestamp is not ISO format ", str));
            return null;
        }
    }

    public static Date B2(String str) {
        try {
            return new Date(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
        } catch (NumberFormatException unused) {
            p99.d.B3(e8.l.W("timestamp is not millis format ", str));
            return null;
        }
    }

    public static final String B3(g37.j jVar) {
        if (jVar.equals(g37.g.H) || jVar.equals(g37.h.H)) {
            g37.h hVar = g37.h.H;
            return "https://api-staging.anthropic.com";
        }
        if (jVar.equals(g37.f.H) || jVar.equals(g37.d.H) || jVar.equals(g37.b.H) || (jVar instanceof g37.c)) {
            return "https://api.anthropic.com";
        }
        o80.k.X();
        return null;
    }

    public static final String B4(int i, h9.m mVar) {
        bf bfVar = (bf) mVar;
        bfVar.Q(m4.bf.B);
        return ((Resources) bfVar.Q(m4.bf.D)).getString(i);
    }

    public static final g37.j B5(g37.j jVar) {
        if (jVar.equals(g37.h.H)) {
            return g37.g.H;
        }
        if (jVar.equals(g37.f.H) || jVar.equals(g37.g.H) || jVar.equals(g37.d.H) || jVar.equals(g37.b.H) || (jVar instanceof g37.c)) {
            return jVar;
        }
        o80.k.X();
        return null;
    }

    public static final bg B6(q27.j jVar) {
        p80.j jVar2;
        c9 c9Var = (c9) jVar.G.D(p70.b8.B(c9.class));
        if (c9Var == null || (jVar2 = c9Var.B) == null) {
            return jVar;
        }
        int iP = (int) p80.j.P(jVar2.CF);
        return jVar.D(iP).F(iP);
    }

    public static final int B7(int i, int i24) {
        return (i >> i24) & 31;
    }

    public static final Object[] B8(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        p52.t.BM(objArr, objArr2, 0, i, 6);
        p52.t.BH(objArr, objArr2, i + 2, i, objArr.length);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final boolean B9(View view) {
        if (view.getKeepScreenOn()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        p52.d dVar = new p52.d((ViewGroup) view, (byte) 2);
        while (dVar.hasNext()) {
            if (B9((View) dVar.next())) {
                return true;
            }
        }
        return false;
    }

    public static final long BB(long j, long j30, float f) {
        float fC4 = jk.C4(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j30 >> 32)), f);
        float fC5 = jk.C4(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j30 & 4294967295L)), f);
        return (((long) Float.floatToRawIntBits(fC4)) << 32) | (((long) Float.floatToRawIntBits(fC5)) & 4294967295L);
    }

    public static final boolean BC(h9.m mVar) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean boolValueOf;
        bf bfVar = (bf) mVar;
        df dfVar = (df) bfVar.Q(cr.B);
        if (dfVar == null) {
            bfVar.CD(-2061972214);
            bfVar.Z(false);
            boolValueOf = null;
        } else {
            bfVar.CD(-343609897);
            b65.f fVarP = P(bfVar);
            bfVar.CD(1965465001);
            if (fVarP != dfVar.D) {
                bfVar.CD(-121237137);
                bfVar.Z(false);
                zBooleanValue = true;
            } else {
                bfVar.CD(-973740848);
                zBooleanValue = ((Boolean) bfVar.Q(l07.j.F)).booleanValue();
                bfVar.Z(false);
            }
            if (zBooleanValue) {
                bfVar.CD(-121236269);
                bfVar.Z(false);
                zBooleanValue2 = true;
            } else {
                bfVar.CD(-973738162);
                b6 b6Var = dfVar.B;
                zBooleanValue2 = ((Boolean) k58.j.J(b6Var, new l04.bf(dfVar.C), h9.j.V(b6Var.D, bfVar, 0, 3), bfVar, 0).getValue()).booleanValue();
                bfVar.Z(false);
            }
            bfVar.Z(false);
            bfVar.Z(false);
            boolValueOf = Boolean.valueOf(zBooleanValue2);
        }
        return BD(bfVar) && (boolValueOf != null ? boolValueOf.booleanValue() : true);
    }

    public static final boolean BD(h9.m mVar) {
        bf bfVar = (bf) mVar;
        k67.h hVar = (k67.h) bfVar.Q(k67.j.B);
        return hVar.C != P(bfVar) || ((Boolean) hVar.B.getValue()).booleanValue();
    }

    public static v BF(s sVar) {
        boolean z;
        Object objPrevious;
        z zVar = sVar.D;
        w wVar = sVar.B;
        f87.k kVar = wVar.L;
        List list = wVar.S;
        f87.k kVar2 = kVar;
        if (!list.isEmpty() && wVar.T && (kVar instanceof f87.j) && zVar == null) {
            kVar2 = f87.b.CH;
        }
        boolean z8 = false;
        if (zVar != null && wVar.C == null) {
            z8 = true;
        }
        if (wVar.G == null) {
            Collection collectionValues = wVar.H.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (it.hasNext()) {
                        tp tpVar = (tp) it.next();
                        if (!tpVar.J() && tpVar.H() != null) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        } else {
            z = true;
        }
        c89.q qVar = wVar.B.F().C;
        if (qVar == null || !q33.k.BB(wVar.L)) {
            qVar = null;
        }
        boolean z10 = (qVar != null ? qVar.B : null) == c89.p.CF;
        boolean z11 = wVar.R;
        List list2 = sVar.C;
        ListIterator listIterator = list2.listIterator(list2.size());
        while (true) {
            objPrevious = null;
            if (!listIterator.hasPrevious()) {
                break;
            }
            objPrevious = listIterator.previous();
            d07 d07Var = (d07) objPrevious;
            if (d07Var instanceof d03) {
                d03 d03Var = (d03) d07Var;
                if (!d03Var.B9 && d03Var.Q) {
                    Set set = g4.B;
                    if (g4.B(d03Var.G())) {
                        break;
                    }
                }
            }
        }
        d07 d07Var2 = (d07) objPrevious;
        n nVar = null;
        if (d07Var2 != null) {
            d03 d03Var2 = (d03) d07Var2;
            nVar = new n(((d5) b2.CC(d03Var2.B4)).B, d03Var2.G());
        }
        return new v(kVar, kVar2, z8, z, z10, z11, list, nVar, wVar.C);
    }

    public static final h57.c BG(Intent intent) {
        String strX;
        h57.c cVarB;
        Uri data = intent.getData();
        if (data == null || (strX = g28.c.X(data)) == null || (cVarB = h57.b.B(strX)) == null) {
            return null;
        }
        if (cVarB.B == null) {
            return cVarB;
        }
        String strK = g28.c.K(intent, "com.anthropic.claude.intent.extra.ACCOUNT_ID");
        if (strK == null) {
            strK = null;
        }
        String strK2 = g28.c.K(intent, "com.anthropic.claude.intent.extra.ORGANIZATION_ID");
        if (strK2 == null) {
            strK2 = null;
        }
        String strQ = g28.c.Q(intent, "com.anthropic.claude.intent.extra.SOURCE");
        if (strQ == null) {
            strQ = null;
        }
        return new h57.c(cVarB.B, cVarB.C, cVarB.D, cVarB.F, strK, strK2, strQ);
    }

    public static final p69.g BH(k61.h hVar, h9.m mVar, int i, int i24) {
        if ((i24 & 1) != 0) {
            hVar = k26.h.BJ(mVar);
        }
        bf bfVar = (bf) mVar;
        pg pgVar = (pg) bfVar.Q(ph.B);
        boolean zL = bfVar.L(pgVar);
        boolean z = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.L(hVar)) && (i & 6) != 4) {
            z = false;
        }
        boolean z8 = z | zL;
        Object objBV = bfVar.BV();
        if (z8 || objBV == h9.l.B) {
            objBV = new bh(hVar, pgVar, null, (byte) 10);
            bfVar.CQ(objBV);
        }
        return (p69.g) objBV;
    }

    public static final Object[] BJ(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 2];
        p52.t.BM(objArr, objArr2, 0, i, 6);
        p52.t.BH(objArr, objArr2, i, i + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] BK(Object[] objArr, int i) {
        Object[] objArr2 = new Object[objArr.length - 1];
        p52.t.BM(objArr, objArr2, 0, i, 6);
        p52.t.BH(objArr, objArr2, i, i + 1, objArr.length);
        return objArr2;
    }

    public static final i42.t BL(String str) {
        Integer numT;
        if (!p79.x.CJ(p79.x.DX(str, '.', ""), 1).equals("h") || (numT = l2.T(p79.x.D2(str))) == null) {
            return null;
        }
        return new i42.t(p79.x.CJ(str, 1), numT.intValue());
    }

    public static c08.b2 BM(String str, int i) {
        c08.b2 b2Var = new c08.b2(AccountCheckWorker.class);
        p51.k[] kVarArr = {new p51.k("account", str), new p51.k("earlier_runs", Integer.valueOf(i))};
        b3 b3Var = new b3((byte) 1);
        for (int i24 = 0; i24 < 2; i24++) {
            p51.k kVar = kVarArr[i24];
            b3Var.D((String) kVar.CF, kVar.CG);
        }
        return (c08.b2) ((c08.b2) ((c08.b2) b2Var.M(b3Var.C())).B(ds.DM(str))).H(new c08.d(14));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[EDGE_INSN: B:14:0x002d->B:15:0x002e BREAK  A[LOOP:0: B:6:0x0012->B:12:0x0026]] */
    public static final String BN(g37.j jVar, String str) {
        if (!b5.C5(str, "/", false)) {
            str = null;
            break;
        }
        int i = 0;
        if (!b5.C5(str, "//", false)) {
            while (true) {
                if (i >= str.length()) {
                    k26.b8.B(str);
                    break;
                }
                char cCharAt = str.charAt(i);
                if (cCharAt == '\\' || Character.isISOControl(cCharAt)) {
                    str = null;
                    break;
                }
                i++;
            }
        } else {
            str = null;
            break;
        }
        if (str != null) {
            return BP(jVar, str);
        }
        return null;
    }

    public static final String BP(g37.j jVar, String str) {
        return e8.l.B8(p79.x.FL(jVar.B(), '/'), str);
    }

    public static final i42.b3 BQ(String str) {
        if (p79.x.CJ(p79.x.DX(str, '.', ""), 1).equals("r")) {
            List listDQ = p79.x.DQ(p79.x.F2(str, '.', str), new char[]{'-'}, 0, 6);
            Long lC9 = b5.C9(p79.x.F8((String) b2.C1(listDQ), 12), 16);
            if (lC9 != null) {
                long jLongValue = lC9.longValue();
                String strCH = p79.x.CH((String) b2.C1(listDQ), 12);
                Integer numC7 = b5.C7((String) b2.CC(listDQ), 10);
                if (numC7 != null) {
                    int iIntValue = numC7.intValue();
                    Integer numT = l2.T(p79.x.D2(str));
                    if (numT != null) {
                        return new i42.b3(iIntValue, numT.intValue(), jLongValue, strCH);
                    }
                }
            }
        }
        return null;
    }

    public static final boolean BR(String str, String str2) {
        return str.equals(str2) || M(str).equals(M(str2));
    }

    public static final String BS(i17.p pVar) {
        q20.w wVarBT = BT(pVar);
        if (wVarBT != null) {
            return wVarBT.C;
        }
        return null;
    }

    public static final q20.w BT(i17.p pVar) {
        List listH = pVar.H();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            q20.w wVar = (q20.w) obj;
            String str = pVar.CJ;
            String str2 = wVar.F;
            if (!p70.q.H(str2, str)) {
                if (!wVar.L) {
                    if (b5.BW(str, "." + str2, false) && !p79.x.CG(str, ':')) {
                        for (int i = 0; i < str.length(); i++) {
                            char cCharAt = str.charAt(i);
                            if (Character.isDigit(cCharAt) || cCharAt == '.') {
                            }
                        }
                    }
                }
            }
            arrayList.add(obj);
        }
        return g04.b.B9(arrayList);
    }

    public static final String BV(long j) {
        byte[] bArr = new byte[12];
        int i = 11;
        int i24 = 0;
        while (-1 < i) {
            bArr[i24] = (byte) "0123456789abcdef".charAt(((int) (j >>> (i * 4))) & 15);
            i--;
            i24++;
        }
        return b5.BS(bArr, 0, i24, 4);
    }

    public static final g63.c BW(String str, String str2) {
        c7 c7VarB;
        return (C == null || (c7VarB = j07.t.B(str, str2)) == null) ? g63.b.B : c7VarB;
    }

    public static final g82.n BX(p69.b bVar, i9.d dVar) {
        return new g82.n(new xj(bVar, dVar, (byte) 1), null);
    }

    public static final g80.h BZ(d21.h hVar, q14.c cVar) {
        return new g80.h(hVar.B54(), cVar.C(c00.h.B8(), hVar), hVar.FH());
    }

    public static final void C(final p69.b bVar, final j6.w wVar, final long j, final float f, h9.m mVar, final int i, final int i24) {
        p69.j jVar;
        ct ctVarB5;
        int i39;
        bf bfVar = (bf) mVar;
        bfVar.CG(-410485455);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        int i101 = i24 & 2;
        if (i101 != 0) {
            i100 |= 48;
        } else if ((i & 48) == 0) {
            i100 |= bfVar.L(wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            int i102 = 128;
            if ((i24 & 4) == 0 && bfVar.K(j)) {
                i102 = 256;
            }
            i100 |= i102;
        }
        if ((i & 3072) == 0) {
            i100 |= 1024;
        }
        if (bfVar.C1((i100 & 1171) != 1170, i100 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if (i101 != 0) {
                    wVar = j6.s.CF;
                }
                if ((i24 & 4) != 0) {
                    j = ((b1) bfVar.Q(bw.B)).B;
                    i100 &= -897;
                }
                f = b4.H.D(bfVar, 6);
                i39 = i100 & (-7169);
            } else {
                bfVar.C4();
                if ((i24 & 4) != 0) {
                    i100 &= -897;
                }
                i39 = i100 & (-7169);
            }
            bfVar.B0();
            p69.k kVar = (p69.k) bfVar.Q(k41.d.B);
            final byte b = 0;
            if (kVar == null) {
                bfVar.CD(-1000075178);
                bfVar.Z(false);
                G(g98.d.F.Q, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412b4, bfVar), bVar, wVar, j, f, bfVar, (i39 << 6) & 524160, 0);
            } else {
                bfVar.CD(-1000075177);
                kVar.invoke(bVar, bfVar, Integer.valueOf(i39 & 14));
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: g82.h
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i103 = i;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i103 | 1);
                                    f89.t.C(bVar, wVar, j, f, (h9.m) obj, iC2, i24);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i103 | 1);
                                    f89.t.C(bVar, wVar, j, f, (h9.m) obj, iC3, i24);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: g82.h
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i103 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i103 | 1);
                            f89.t.C(bVar, wVar, j, f, (h9.m) obj, iC2, i24);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i103 | 1);
                            f89.t.C(bVar, wVar, j, f, (h9.m) obj, iC3, i24);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final q20.bf C0(g65.c cVar) {
        q20.bf bfVarC;
        String str = cVar.K2;
        try {
            q20.bd bdVar = new q20.bd();
            bdVar.H(null, str);
            bfVarC = bdVar.C();
        } catch (IllegalArgumentException unused) {
            bfVarC = null;
        }
        if (bfVarC != null) {
            return bfVarC;
        }
        hl.M(cVar, "OkHttp cannot read ", ", which AbsoluteUrl accepted: AbsoluteUrl may need to refuse it too");
        return null;
    }

    public static final ArrayList C1(List list, q14.c cVar) {
        d21.h hVar;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g80.h hVar2 = (g80.h) it.next();
            try {
                hVar = (d21.h) cVar.B(c00.h.B8(), hVar2.B38());
            } catch (Exception e) {
                g59.b1.M(g59.b1.B, e, e8.l.W("Failed to deserialize project ", hVar2.DR()), g59.z.CG, null, null, 56);
                hVar = null;
            }
            if (hVar != null) {
                arrayList.add(hVar);
            }
        }
        return arrayList;
    }

    public static final CharSequence C2(CharSequence charSequence) {
        if (charSequence.length() <= 5000) {
            return charSequence;
        }
        return (Character.isHighSurrogate(charSequence.charAt(4999)) && Character.isLowSurrogate(charSequence.charAt(5000))) ? p79.x.F7(charSequence, 4999) : p79.x.F7(charSequence, 5000);
    }

    public static final void D(p69.b bVar, boolean z, h9.m mVar, int i, int i24) {
        boolean zBC;
        bf bfVar = (bf) mVar;
        bfVar.CG(1325866271);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.B6(bfVar, z, i, i24, g51.d.F(bfVar, "voice-call", i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            if ((i24 & 2) != 0) {
                z = true;
            }
            if (z) {
                bfVar.CD(-1447796009);
                df dfVar = (df) bfVar.Q(cr.B);
                if (dfVar == null) {
                    bfVar.CD(-1932003318);
                } else {
                    bfVar.CD(-1447796009);
                    dfVar.C(P(bfVar), bVar, bfVar, ((iGB << 3) & 112) | (iGB & 896));
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-1931949501);
            }
            bfVar.Z(false);
            if (z) {
                bfVar.CD(-1447792933);
                zBC = BC(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1931906726);
                bfVar.Z(false);
                zBC = false;
            }
            f93.h.B(bVar, zBC, bfVar, (iGB >> 3) & 112, 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b7(bVar, i, i24, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x018f  */
    public static final void F(h31.j jVar, p69.b bVar, p69.g gVar, p69.g gVar2, p69.g gVar3, j6.w wVar, i9.d dVar, h9.m mVar, int i) {
        d8 hVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-212979116);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(jVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(gVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(gVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(gVar3) ? 16384 : 8192;
        }
        int i39 = 196608 | i24;
        if ((1572864 & i) == 0) {
            i39 |= bfVar.N(dVar) ? 1048576 : 524288;
        }
        if (bfVar.C1((599187 & i39) != 599186, i39 & 1)) {
            boolean zL = bfVar.L(jVar != null ? jVar.JX : null);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            boolean zL2 = bfVar.L(jVar != null ? jVar.JX : null);
            Object objBV2 = bfVar.BV();
            if (zL2 || objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            c6 c6Var2 = (c6) objBV2;
            Object[] objArr = new Object[0];
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new b0((byte) 22);
                bfVar.CQ(objBV3);
            }
            c6 c6Var3 = (c6) j3.b.H(objArr, (p69.b) objBV3, bfVar, 48);
            String str = jVar != null ? jVar.JX : null;
            int i100 = i39 & 14;
            int i101 = i39 & 896;
            boolean zL3 = (i100 == 4) | (i101 == 256) | bfVar.L(c6Var);
            Object objBV4 = bfVar.BV();
            if (zL3 || objBV4 == bsVar) {
                objBV4 = new g63.d((Object) jVar, (Object) gVar, (Object) c6Var, (p58.f) null, (byte) 5);
                bfVar.CQ(objBV4);
            }
            h9.j.L(bfVar, str, (p69.j) objBV4);
            boolean zL4 = bfVar.L(c6Var) | (i100 == 4) | ((i39 & 112) == 32) | ((i39 & 57344) == 16384);
            Object objBV5 = bfVar.BV();
            if (zL4 || objBV5 == bsVar) {
                objBV5 = new bl(jVar, c6Var, bVar, gVar3, (byte) 14);
                bfVar.CQ(objBV5);
            }
            p69.b bVar2 = (p69.b) objBV5;
            boolean z = false;
            if (jVar != null && ((Boolean) c6Var.getValue()).booleanValue()) {
                z = true;
            }
            String str2 = jVar != null ? jVar.JZ : null;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = jVar != null ? jVar.K1 : null;
            String str4 = jVar != null ? jVar.K2 : null;
            int i102 = jVar != null ? jVar.K0 : 0;
            if (i102 == 0) {
                bfVar.CD(1485567884);
                hVar = new h31.h(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141246, bfVar));
                bfVar.Z(false);
            } else {
                int iX = fn.X(i102);
                if (iX == 0) {
                    bfVar.CD(1485559673);
                    hVar = new h31.g(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141247, bfVar), bVar2);
                    bfVar.Z(false);
                } else if (iX != 1) {
                    bfVar.CD(1485567884);
                    hVar = new h31.h(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141246, bfVar));
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1485563772);
                    hVar = new h31.g(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141248, bfVar), bVar2);
                    bfVar.Z(false);
                }
            }
            boolean zL5 = bfVar.L(c6Var) | (i100 == 4) | ((i39 & 7168) == 2048);
            Object objBV6 = bfVar.BV();
            if (zL5 || objBV6 == bsVar) {
                objBV6 = new kf(jVar, gVar2, c6Var, (byte) 15);
                bfVar.CQ(objBV6);
            }
            p69.b bVar3 = (p69.b) objBV6;
            boolean zL6 = bfVar.L(c6Var3) | (i100 == 4) | bfVar.L(c6Var2) | (i101 == 256) | bfVar.L(c6Var);
            Object objBV7 = bfVar.BV();
            if (zL6 || objBV7 == bsVar) {
                objBV7 = new g25.c9(jVar, gVar, c6Var2, c6Var, c6Var3, (byte) 2);
                bfVar.CQ(objBV7);
            }
            wVar = j6.s.CF;
            h31.d.B(z, str2, hVar, bVar3, wVar, str3, str4, false, null, null, (p69.b) objBV7, dVar, bfVar, ((i39 >> 3) & 57344) | 512, (i39 >> 15) & 112, 896);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.q(jVar, bVar, gVar, gVar2, gVar3, wVar, dVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    public static final void G(final g98.d dVar, final String str, final p69.b bVar, final j6.w wVar, long j, float f, h9.m mVar, final int i, final int i24) {
        int i39;
        int i100;
        long j30 = j;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1612938865);
        int i101 = i;
        if ((i & 6) == 0) {
            i101 = (bfVar.L(dVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i101 |= bfVar.L(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i101 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i101 |= bfVar.L(wVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i24 & 16) == 0) {
                i100 = bfVar.K(j30) ? 16384 : 8192;
            }
            i101 |= i100;
        }
        if ((196608 & i) == 0) {
            if ((i24 & 32) == 0) {
                i39 = bfVar.H(f) ? 131072 : 65536;
            }
            i101 |= i39;
        }
        if (bfVar.C1((74899 & i101) != 74898, i101 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 16) != 0) {
                    j30 = ((b1) bfVar.Q(bw.B)).B;
                    i101 &= -57345;
                }
                if ((i24 & 32) != 0) {
                    f = b4.H.D(bfVar, 6);
                    i101 &= -458753;
                }
            } else {
                bfVar.C4();
                if ((i24 & 16) != 0) {
                    i101 &= -57345;
                }
                if ((i24 & 32) != 0) {
                    i101 &= -458753;
                }
            }
            bfVar.B0();
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.D(bfVar);
            }
            d4.C(bVar, str, (e2.s) objBV, g86.w.D(wVar, str), null, j30, null, i9.k.G(1107927820, new e33.n((Object) dVar, f, (byte) 2), bfVar), bfVar, ((i101 << 3) & 458752) | ((i101 >> 6) & 14) | 12583296 | (i101 & 112), 80);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final float f22 = f;
            final long j60 = j30;
            ctVarB5.F = new p69.j() { // from class: g82.j
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    f89.t.G(dVar, str, bVar, wVar, j60, f22, (h9.m) obj, iC2, i24);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final long H(float f, float f22) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f22)) & 4294967295L);
    }

    public static final void J(j6.w wVar, p69.b bVar, boolean z, h9.m mVar, int i, int i24) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1092251747);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.M(z) ? 4 : 2) | i;
        }
        int i100 = i24 & 2;
        if (i100 != 0) {
            i39 |= 48;
        } else if ((i & 48) == 0) {
            i39 |= bfVar.L(wVar) ? 32 : 16;
        }
        int i101 = i24 & 4;
        if (i101 != 0) {
            i39 |= 384;
        } else if ((i & 384) == 0) {
            i39 |= bfVar.N(bVar) ? 256 : 128;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            if (i100 != 0) {
                wVar = j6.s.CF;
            }
            if (i101 != 0) {
                bVar = null;
            }
            c6 c6VarBS = h9.j.BS(bVar, bfVar);
            d9 d9VarB7 = d3.h.B7(100, 0, null, 6);
            k26.b4.J((i39 & 14) | 197040, 24, c5.J(d9VarB7, 0.0f, 2), c5.K(d9VarB7, 0.0f, 2), bfVar, null, null, i9.k.G(-1847101430, new bd(wVar, c6VarBS, (byte) 16), bfVar), z);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g82.bg(z, wVar, bVar, i, i24, (byte) 2);
        }
    }

    public static final void K(h9.m mVar, int i) {
        ct ctVarB5;
        gt gtVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-939358834);
        if (bfVar.C1(i != 0, i & 1)) {
            i05.c7 c7Var = (i05.c7) bfVar.Q(bz.D);
            if (c7Var == null || Build.VERSION.SDK_INT < 33) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    gtVar = new gt(i, (byte) 5);
                }
            } else {
                p69.b bVar = (p69.b) bfVar.Q(bz.B);
                p69.b bVar2 = (p69.b) bfVar.Q(bz.C);
                boolean zL = bfVar.L(bVar) | bfVar.L(bVar2) | bfVar.N(c7Var);
                Object objBV = bfVar.BV();
                bs bsVar = h9.l.B;
                if (zL || objBV == bsVar) {
                    objBV = new k5((Object) c7Var, (Object) bVar, (Object) bVar2, (byte) 3);
                    bfVar.CQ(objBV);
                }
                LinkedHashSet linkedHashSet = i05.c7.S;
                h9.j.G(c7Var, bVar, bVar2, (p69.g) objBV, bfVar);
                boolean zN = bfVar.N(c7Var);
                Object objBV2 = bfVar.BV();
                if (zN || objBV2 == bsVar) {
                    objBV2 = new g66.k((Object) c7Var, (p58.f) null, (byte) 24);
                    bfVar.CQ(objBV2);
                }
                h9.j.N(c7Var, bVar, bVar2, (p69.j) objBV2, bfVar);
            }
            ctVarB5.F = gtVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            gtVar = new gt(i, (byte) 6);
            ctVarB5.F = gtVar;
        }
    }

    public static final void L(i9.d dVar, h9.m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-186770434);
        int i24 = i;
        if ((i & 48) == 0) {
            i24 = (bfVar.N(dVar) ? 32 : 16) | i;
        }
        if (bfVar.C1((i24 & 17) != 16, i24 & 1)) {
            dVar.invoke(bfVar, Integer.valueOf((i24 >> 3) & 14));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f1(dVar, i, (byte) 15);
        }
    }

    public static final String M(String str) {
        String strC3 = i93.m.C3(str, "user");
        if (strC3 != null) {
            return strC3;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public static final cj N(r3 r3Var, l56.f fVar) {
        cj cjVarBH = h9.j.BH(r3Var.N());
        d7 d7VarB6 = r3Var.B6(new dr(cjVarBH, (byte) 12));
        if (fVar.F() == l56.d.CF) {
            d7VarB6.F();
            return cjVarBH;
        }
        fVar.G(new g2(d7VarB6, (byte) 1));
        return cjVarBH;
    }

    public static final b65.f P(h9.m mVar) {
        b65.f fVarB = b66.c.B(mVar);
        bf bfVar = (bf) mVar;
        if (fVarB == null) {
            bfVar.CD(-1331375870);
            bfVar.Z(false);
            return null;
        }
        bfVar.CD(-1331375869);
        ((g84.c) bfVar.Q(g84.d.B)).getClass();
        bfVar.CD(-1435225889);
        bfVar.Z(false);
        bfVar.Z(false);
        return fVarB;
    }

    public static final i27.h Q(i22.k kVar, String str, long j, p58.k kVar2) {
        i27.l lVar = new i27.l(kVar, "/claudeai-rpc", new h48.f1(str, (byte) 27));
        g91.b bVar = new g91.b(j, (byte) 14);
        c8 c8VarG = b9.G();
        c8VarG.J(null);
        return new i27.h(lVar, false, null, bVar, kVar2, b9.D(c8VarG), new cg((byte) 16), new i06.n((byte) 3));
    }

    public static final void R(d8.j jVar, d8.p pVar, p69.j jVar2, g5.b7 b7Var, cq cqVar, boolean z) {
        if (z) {
            d8.j.C(jVar, new hc(cqVar, (byte) 15), null, new fl(pVar, jVar2, b7Var, cqVar), 14);
        }
    }

    public static final q20.w S(String str, String str2, Long l, String str3, String str4, boolean z, boolean z8, boolean z10) {
        q20.v vVar = new q20.v();
        vVar.C(str3, false);
        if (!b5.C5(str4, "/", false)) {
            p99.d.B3("path must start with '/'");
            return null;
        }
        vVar.G = str4;
        vVar.F(str);
        vVar.G(str2);
        if (l != null) {
            vVar.D(l.longValue());
        }
        if (z) {
            vVar.H = true;
        }
        if (z8) {
            vVar.J = true;
        }
        if (z10) {
            vVar.C(str3, true);
        }
        return vVar.B();
    }

    public static final q20.bf T(String str) {
        q20.bd bdVar = new q20.bd();
        bdVar.H(null, str);
        return bdVar.C();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:175:0x0503  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:84:0x026d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v24, types: [int] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    public static g59.d V(byte[] bArr) {
        int iD;
        boolean z;
        boolean zB;
        int[] iArr;
        boolean z8;
        int i;
        int i24;
        int i39;
        int i100;
        h06.m mVar = new h06.m(bArr);
        br brVar = mVar.B;
        int iD2 = brVar.D(256);
        int iD3 = brVar.D(256);
        int[] iArr2 = new int[iD2 * 2];
        int i101 = 0;
        int i102 = 0;
        while (true) {
            iD = i102;
            int i103 = 0;
            int i104 = -1;
            if (i101 >= 2) {
                break;
            }
            while (i103 < iD2) {
                if (brVar.B(i101 + 858)) {
                    i100 = iD;
                    iD = brVar.B(i101 + 860) ? brVar.B(i101 + 862) ? brVar.D(iD - i102) + i102 : i104 + 1 : i104;
                } else {
                    i100 = iD + 1;
                }
                iArr2[(i101 * iD2) + i103] = iD;
                i103++;
                i104 = iD;
                iD = i100;
            }
            i101++;
            i102 = iD;
        }
        int[] iArr3 = new int[iD + 1];
        int iD4 = 1;
        int i105 = 0;
        while (true) {
            int i106 = i105;
            if (i106 >= i102) {
                return new g59.d(iD3, iArr2, iArr3, mVar.G, mVar.H);
            }
            if (brVar.B(856)) {
                iD4 = brVar.D(i106 + 1) + 1;
            }
            int i107 = i106 - iD4;
            int i108 = iArr3[Math.max(i107, 0)];
            int i109 = iArr3[i107 + 1];
            int i110 = i109 - i108;
            int iC = mVar.C(46, 2) + i110;
            mVar.BP = brVar.B(857) ? 16 : 256;
            for (int i111 = 0; i111 < iC; i111++) {
                int i112 = mVar.S;
                int[] iArr4 = mVar.C;
                int i113 = iArr4[6];
                mVar.BG = true;
                mVar.BL = 800;
                mVar.BM = 0;
                if (i108 < i109) {
                    z = brVar.B(852);
                }
                mVar.B8 = z;
                int[] iArr5 = mVar.G;
                boolean[] zArr = mVar.P;
                short[] sArr = mVar.K;
                short[] sArr2 = mVar.J;
                short[] sArr3 = mVar.L;
                if (z) {
                    int i114 = (iArr5[(brVar.D(i110) + i108) + 1] * 8) - 1;
                    mVar.BB = i114;
                    mVar.BF = sArr3[i114];
                    mVar.BC = sArr2[i114] + (mVar.C(47, 2) * i113);
                    mVar.BD = sArr[mVar.BB] + (mVar.C(47, 2) * i113);
                    zB = brVar.B((zArr[mVar.BB / 8] ? 1 : 0) + 854);
                } else {
                    mVar.BB = -1;
                    mVar.BF = 0;
                    int i115 = 17920 / i113;
                    mVar.BC = brVar.D(i115) * i113;
                    mVar.BD = brVar.D(i115) * i113;
                    zB = brVar.B(853);
                }
                int i116 = mVar.BC;
                int i117 = mVar.BD;
                boolean z10 = false;
                int i118 = 0;
                while (!z10) {
                    int iMax = iArr5[i108];
                    int iMin = iArr5[i109];
                    if (mVar.B8 && mVar.S > i112) {
                        iMax = Math.max(iMax, (mVar.W / 8) - 1);
                        iMin = Math.min(iMin, (mVar.W / 8) + 2);
                    }
                    int i119 = ((mVar.BG ? 1 : 0) * 4) + ((mVar.B8 ? 1 : 0) * 8) + (mVar.BP >= iArr4[11] ? 0 : 1);
                    int i120 = mVar.BB;
                    if (i120 != -1) {
                        iMin = iMax;
                    }
                    int iMin2 = 800;
                    int i121 = 640000;
                    while (true) {
                        iArr = mVar.N;
                        if (iMax >= iMin) {
                            break;
                        }
                        int i122 = iMax * 8;
                        int i123 = i122 + 3;
                        if (Math.max(Math.abs(sArr2[i123] - mVar.BC), Math.abs(sArr[i123] - mVar.BD)) <= iArr[iMax] + iMin2) {
                            int i124 = i122 + 8;
                            for (int i125 = ((mVar.BG ? 1 : 0) * 7) + i122; i125 < i124; i125++) {
                                int i126 = sArr2[i125] - mVar.BC;
                                int i127 = sArr[i125] - mVar.BD;
                                int i128 = (i127 * i127) + (i126 * i126);
                                if (i128 < i121 && Math.abs((int) ((short) (sArr3[i125] - mVar.BF))) <= 9000) {
                                    iMin2 = Math.min(iMin2, Math.abs(i126) + Math.abs(i127));
                                    i120 = i125;
                                    i121 = i128;
                                }
                            }
                        }
                        iMax++;
                    }
                    int[] iArr6 = mVar.M;
                    if (i120 != -1) {
                        int i129 = i120 % 8;
                        if (i129 == 7) {
                            i120 = i129 < 7 ? i120 - (-1) : iArr6[i120 / 8] * 8;
                        }
                        mVar.V = i120;
                        short s = sArr3[i120];
                        mVar.X = s;
                        mVar.B0 = mVar.BC - sArr2[i120];
                        mVar.B1 = mVar.BD - sArr[i120];
                        int iB7 = ((i3.b.B7(s) * mVar.B1) - (i3.b.CQ(mVar.X) * mVar.B0)) >> 14;
                        mVar.Z = iB7;
                        if (mVar.BB == -1 && !mVar.BG) {
                            mVar.B0 = (i3.b.B7(mVar.X + 16384) * iB7) >> 14;
                            mVar.B1 = (mVar.Z * i3.b.CQ(mVar.X + 16384)) >> 14;
                        }
                        z8 = brVar.B(((Math.abs(mVar.Z) >= 64 ? 0 : 1) * 2) + (i119 + 688));
                    }
                    mVar.B8 = z8;
                    int iBB = i3.b.BB(i116 - mVar.BC, i117 - mVar.BD);
                    mVar.BH = Math.max(16, (((i116 - mVar.BC) * i3.b.B7(iBB)) + ((i117 - mVar.BD) * i3.b.CQ(iBB))) >> 14);
                    int iAbs = Math.abs((int) ((short) (iBB - mVar.BF)));
                    int i130 = mVar.BG ? 3 : (iAbs < 5000 ? 0 : 1) + (iAbs < 12000 ? 0 : 1);
                    z10 = false;
                    if (mVar.S > i112 && brVar.B(((i3.b.C8(mVar.BH >> 4) / 4) * 4) + 704 + i130)) {
                        z10 = true;
                    }
                    mVar.B9 = false;
                    boolean zB2 = zB;
                    if (!z10) {
                        boolean z11 = mVar.B8;
                        mVar.BB = -1;
                        ?? r6 = z11;
                        if (z11) {
                            boolean zD = mVar.D(0, 1);
                            int i131 = (mVar.B7 ? 1 : 0) * 2;
                            if (zD) {
                                i39 = zArr[mVar.W / 8] ? 1 : 0;
                            }
                            int i132 = i131 + i39;
                            boolean zB3 = brVar.B((Math.min(3, i3.b.C8(mVar.B2 >> 7) / 4) * 2) + ((mVar.BG ? 1 : 0) * 32) + 768 + (i132 * 8) + (mVar.BP >= iArr4[11] ? 0 : 1));
                            mVar.B9 = zB3;
                            r6 = z11;
                            if (zB3) {
                                if (brVar.B(i132 + 832)) {
                                    zD = mVar.D(0, 2);
                                }
                                if (zD) {
                                    mVar.BB = mVar.W;
                                }
                                r6 = 2;
                                if (zD) {
                                    r6 = (zArr[mVar.W / 8] ? 1 : 0) + 4;
                                }
                            }
                        }
                        zB2 = brVar.B((r6 * 2) + 840 + (mVar.BG ? 1 : 0));
                        int i133 = iArr4[4];
                        if (mVar.B9) {
                            int i134 = mVar.B2;
                            mVar.BH = i134;
                            if (zB2) {
                                mVar.BH = Math.max(16, mVar.G(2, i133, i3.b.C8(mVar.BP >> 3)) + i134);
                            }
                        } else {
                            int iC8 = (mVar.B8 ? 1 : 0) * i3.b.C8(mVar.B2);
                            int iG = mVar.G(1, 1, 16, i3.b.C8(mVar.BL) * 4, (mVar.BG ? 1 : 0) * 16, iC8 * 4, iC8);
                            long[] jArr = mVar.F;
                            int i135 = (int) (jArr[iG] >> 16);
                            mVar.BH = i135;
                            if (zB2) {
                                mVar.BH = (brVar.D((((((int) (jArr[iG + 1] >> 16)) - i135) + i133) - 1) / i133) * i133) + i135;
                            }
                        }
                    }
                    if (mVar.B8 && !mVar.B9) {
                        mVar.D(mVar.BH, 0);
                    }
                    mVar.BN = 0;
                    if (!z10) {
                        int i136 = mVar.Z;
                        int i137 = mVar.BH;
                        int i138 = (i136 * 10430) / (iArr4[10] + i137);
                        boolean z12 = mVar.BG;
                        int i139 = iArr4[7] + ((iArr4[z12 ? (char) 5 : (char) 1] * 10430) / i137);
                        if (z12) {
                            iBB = mVar.G(4, i139, i138, i3.b.C8(i137), i3.b.C8(mVar.BP >> 3), i3.b.C8(mVar.Z)) + (mVar.B8 ? mVar.B3 : mVar.BF);
                        } else {
                            int iK = p76.v.K((mVar.BM * i137) / mVar.BL, -12000, 12000);
                            int i140 = mVar.B3;
                            int i141 = mVar.BF;
                            int i142 = (short) (i140 - i141);
                            int i143 = (short) (mVar.X - i141);
                            int iC9 = i3.b.C8(mVar.BH);
                            int iC10 = mVar.B8 ? i3.b.C8(mVar.BP >> 3) : i3.b.C8(i3.b.CM(mVar.BM, mVar.BH));
                            int i144 = i142;
                            if (!mVar.B8) {
                                i144 = iK;
                            }
                            iBB = i141 + mVar.G(3, i139, iK, i142, i143, i138, iC9, iC10, i3.b.C8(i3.b.CM(i144, mVar.BH)), i3.b.C8(i3.b.CM(i143, mVar.BH)), i3.b.C8(mVar.Z));
                        }
                    }
                    int i145 = iArr4[2];
                    int i146 = mVar.BH;
                    int i147 = iArr4[8] + ((i145 * 10430) / i146);
                    int iG2 = mVar.BG ? mVar.G(5, i147, mVar.B4, i3.b.C8(i146), i3.b.C8(i3.b.CM(mVar.B4, mVar.BH)), i3.b.C8(mVar.BP >> 3)) : (short) (iBB - mVar.BF);
                    if (mVar.S == i112) {
                        i118 = iBB - iG2;
                    }
                    int iCM = i3.b.CM(mVar.BN, mVar.BH);
                    int iG3 = (short) (i118 - iBB);
                    if (zB2 || !z10) {
                        int i148 = (short) (iBB - mVar.B3);
                        iG3 = mVar.G(6, i147, iG2, mVar.BG ? 0 : mVar.BM, mVar.B5, mVar.B4, i148, i3.b.C8(mVar.BH), i3.b.C8(i3.b.CM(iG2, mVar.BH)), i3.b.C8(mVar.BP >> 3), i3.b.C8(i3.b.CM(mVar.B5, mVar.BH)), (zB2 ? 1 : 0) * 16, i3.b.C8(i3.b.CM(i148, mVar.BH)));
                        iCM = (i3.b.CM(mVar.BN, mVar.BH) / 2) + iCM;
                    }
                    int i149 = iG2 + iG3;
                    int i150 = i149 < 0 ? -1 : 1;
                    if (mVar.B9) {
                        i = mVar.B7 ? 1 : 0;
                    }
                    int i151 = 1 - i;
                    int i152 = iArr4[3];
                    int i153 = mVar.BH;
                    int i154 = ((((iArr4[9] * i153) / 16) + 1024) * i152) >> 10;
                    int iCM2 = i3.b.CM(i149, i153) * i151;
                    int i155 = i151 * i150;
                    long jG = ((long) i150) * 10430 * ((long) mVar.G(7, i154, iCM2, ((mVar.BH * i155) * (i3.b.CQ(iG2) + i3.b.CQ(iG3))) >> 14, i155 * mVar.B6, ((mVar.BH * i155) * (i3.b.CQ(mVar.B4) + i3.b.CQ(mVar.B5))) >> 14, i3.b.C8(mVar.BH), i3.b.C8(i3.b.CM(iG2, mVar.BH) + i3.b.CM(iG3, mVar.BH)), i * 16, i3.b.C8(iCM)));
                    int i156 = mVar.BH;
                    long j = 500640 / i156;
                    long j30 = iG2;
                    long j60 = iG3;
                    long j68 = (j * j) + (j60 * j60) + (j30 * j30);
                    int i157 = (int) ((jG * j30) / j68);
                    int i158 = mVar.W / 8;
                    short[] sArr4 = mVar.Q;
                    int i159 = i157 + (((sArr4[i158] * i) * i156) >> 12);
                    int i160 = (int) ((j60 * jG) / j68);
                    short[] sArr5 = mVar.R;
                    int i161 = i160 + (((sArr5[i158] * i) * i156) >> 12);
                    int i162 = mVar.S;
                    sArr4[i162] = (short) ((i159 << 12) / i156);
                    sArr5[i162] = (short) ((i161 << 12) / i156);
                    int i163 = i156 / 3;
                    mVar.BJ = i159 + i163;
                    mVar.BK = i163 + i161;
                    int i164 = i112;
                    if (!z10) {
                        i164 = i162 + 1;
                    }
                    iArr6[i162] = i164;
                    zArr[i162] = zB2;
                    int iB8 = i116;
                    if (!z10) {
                        iB8 = mVar.BC + ((i3.b.B7(iBB) * i156) >> 14);
                    }
                    int iCQ = i117;
                    if (!z10) {
                        iCQ = mVar.BD + ((mVar.BH * i3.b.CQ(iBB)) >> 14);
                    }
                    int i165 = iBB - iG2;
                    int i166 = iBB + iG3;
                    int iB9 = mVar.BC + ((mVar.BJ * i3.b.B7(i165)) >> 14);
                    int iCQ2 = mVar.BD + ((mVar.BJ * i3.b.CQ(i165)) >> 14);
                    int iB10 = iB8 - ((mVar.BK * i3.b.B7(i166)) >> 14);
                    int iCQ3 = iCQ - ((mVar.BK * i3.b.CQ(i166)) >> 14);
                    int[] iArr7 = {mVar.BC, mVar.BD, iB9, iCQ2, iB10, iCQ3};
                    int i167 = 0;
                    int i168 = 0;
                    while (i168 < 6) {
                        mVar.H[i167 + (mVar.S * 6)] = (short) iArr7[i168];
                        i168++;
                        i167++;
                    }
                    iArr[mVar.S] = ((Math.abs(iB8 - mVar.BC) + Math.abs(iCQ - mVar.BD)) * 5) / 8;
                    int i169 = 0;
                    while (true) {
                        i24 = mVar.S;
                        if (i169 < 8) {
                            int i170 = 7 - i169;
                            sArr2[(i24 * 8) + i169] = (short) h06.m.B(i170, i169, mVar.BC, iB9, iB10, iB8);
                            int i171 = i169;
                            sArr[(mVar.S * 8) + i169] = (short) h06.m.B(i170, i171, mVar.BD, iCQ2, iCQ3, iCQ);
                            int i172 = (mVar.S * 8) + i171;
                            int iBB2 = i165;
                            if (i171 != 0) {
                                iBB2 = i166;
                                if (i169 != 7) {
                                    int i173 = i170 * i170;
                                    int i174 = i170 * 2 * i169;
                                    int i175 = i169 * i169;
                                    iBB2 = i3.b.BB(((iB8 - iB10) * i175) + ((iB9 - mVar.BC) * i173) + ((iB10 - iB9) * i174), ((iCQ2 - mVar.BD) * i173) + (i174 * (iCQ3 - iCQ2)) + (i175 * (iCQ - iCQ3)));
                                }
                            }
                            sArr3[i172] = (short) iBB2;
                            i169++;
                        }
                    }
                    mVar.S = i24 + 1;
                    mVar.BC = iB8;
                    mVar.BD = iCQ;
                    mVar.BF = (short) i166;
                    mVar.BG = zB2 ? 1 : 0;
                    mVar.BL = mVar.BH;
                    mVar.BM = iG3;
                    int i176 = mVar.BP;
                    mVar.BP = i176 + (iCM - (i176 >> 3));
                }
                int i177 = mVar.T + 1;
                mVar.T = i177;
                iArr5[i177] = mVar.S;
            }
            i105++;
            iArr3[i105] = mVar.T;
        }
    }

    public static BigDecimal W(double d) {
        return BigDecimal.valueOf(d).setScale(6, RoundingMode.DOWN);
    }

    public static void X(Context context, String str) {
        c08.b2 b2VarBM = BM(str, 0);
        if (Build.VERSION.SDK_INT >= 31) {
            b2VarBM.J();
        }
        c09.b0 b0VarJ = c09.b0.J(context);
        b0VarJ.getClass();
        b0VarJ.H("account-check-now-".concat(str), 4, (c08.b3) b2VarBM.C());
    }

    public static final i42.j Z(String str) {
        String strCJ = p79.x.CJ(p79.x.DX(str, '.', ""), 1);
        if (strCJ.length() == 2 && p79.x.CG("fesx", p79.x.D2(strCJ))) {
            List listDQ = p79.x.DQ(p79.x.F2(str, '.', str), new char[]{'-'}, 0, 6);
            if (listDQ.size() != 3) {
                listDQ = null;
            }
            if (listDQ != null) {
                String str2 = (String) listDQ.get(0);
                String str3 = (String) listDQ.get(1);
                String str4 = (String) listDQ.get(2);
                Long lC9 = b5.C9(str2, 16);
                if (lC9 != null) {
                    long jLongValue = lC9.longValue();
                    char cCM = p79.x.CM(strCJ);
                    char cD2 = p79.x.D2(strCJ);
                    Integer numT = l2.T(p79.x.D2(str));
                    if (numT != null) {
                        return new i42.j(jLongValue, str3, str4, cCM, cD2, numT.intValue());
                    }
                }
            }
        }
        return null;
    }
}
