package f07;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import c70.l1;
import com.anthropic.claude.api.errors.ClaudeApiError$CloudflareChallengeError;
import com.anthropic.claude.api.errors.ResponseJsonParseException;
import d08.bx;
import d08.c6;
import d2.fn;
import d48.c4;
import d54.bc9;
import d68.jv;
import d71.ln;
import d71.p8;
import d72.jn;
import d72.nt;
import e4.dc;
import e4.dn;
import e52.f5;
import e52.g1;
import e55.cp;
import e65.c0;
import e65.c5;
import e77.cv;
import f04.dp;
import f04.fh;
import f16.c98;
import f16.dh5;
import f16.dm3;
import f16.dm4;
import f19.fs;
import f19.h7;
import f19.hm;
import f19.k8;
import f19.k9;
import f33.b15;
import f33.bt6;
import f33.bx7;
import f33.cb2;
import f33.d09;
import f33.d42;
import f33.d43;
import f33.d44;
import f33.d45;
import f33.d46;
import f33.d49;
import f33.d57;
import f33.d59;
import f33.d87;
import f33.d89;
import f33.dd4;
import f33.df2;
import f33.df3;
import f33.df5;
import f33.p2;
import f33.sq;
import f33.ss;
import f36.b02;
import f36.bg6;
import f36.d6;
import f36.jj;
import f36.z4;
import f44.fp;
import f44.lk;
import f53.d0;
import f60.db;
import f60.hx;
import f60.hz;
import f60.j0;
import f60.j1;
import f62.dm;
import f88.f1;
import f88.kj;
import f88.m3;
import f88.q0;
import f88.q3;
import f88.q8;
import f88.qd;
import f88.qx;
import f88.r4;
import f88.r5;
import f88.r8;
import f88.r9;
import f88.rf;
import f88.rl;
import f88.rm;
import f88.rq;
import f88.rr;
import f88.sp;
import f88.sw;
import f88.sz;
import f88.t0;
import f88.v5;
import f88.vb;
import f88.vd;
import g8.c1;
import g86.cb;
import g90.d2;
import g90.g0;
import h0.kt;
import h14.dv;
import h14.fw;
import h9.ct;
import j18.b94;
import j18.b97;
import j18.bc7;
import j18.bc8;
import j18.bj9;
import j18.d41;
import j18.ds2;
import j18.h9;
import j77.cc;
import j77.f6;
import j93.d9;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import k32.cz;
import k56.h8;
import m1.c7;
import m90.l2;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b5 {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;
    public static volatile i9.d F;
    public static volatile i9.d G;

    public static final void B(i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(1423908459);
        int iG5 = g51.d.G5(bfVar2, dVar, i, i);
        if (g51.d.J9(bfVar2, iG5)) {
            bfVar = bfVar2;
            h13.t.B(null, dVar, h13.t.G(dn.H(j6.s.CF, 1.0f), h12.c.P(bfVar2), 0.0f), null, null, h12.c.L(false, bfVar2, 1).B, h12.c.F(bfVar2), 0.0f, null, 0.0f, 0.0f, null, false, null, null, bfVar, ((iG5 << 3) & 112) | 6, 0, 32664);
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c4(dVar, i, (byte) 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    public static final boolean B0(bj9 bj9Var, bj9 bj9Var2, boolean z) {
        boolean z8;
        bc8 bc8Var = bj9Var.K2;
        bc7 bc7Var = bc8Var instanceof bc7 ? (bc7) bc8Var : null;
        if (bc7Var != null) {
            if (bj9Var2.B57()) {
                z8 = p70.q.H(bc7Var.B, bj9Var2.JZ);
            }
            d46 d46VarBJ = BJ(bc7Var);
            if (d46VarBJ.equals(d42.CH)) {
                if (z && z8) {
                    return true;
                }
            } else {
                if (d46VarBJ instanceof d44) {
                    return p70.q.H(((d44) d46VarBJ).B, bj9Var2.JX);
                }
                if (!d46VarBJ.equals(d43.CH)) {
                    if (!d46VarBJ.equals(d45.CH)) {
                        o80.k.X();
                        return false;
                    }
                    if (!z8) {
                        if (!bj9Var2.LH) {
                            b97 b97Var = bj9Var.K1;
                            b94 b94Var = b97Var instanceof b94 ? (b94) b97Var : null;
                            if (b94Var != null) {
                                String str = b94Var.B;
                                b97 b97Var2 = bj9Var2.K1;
                                b94 b94Var2 = b97Var2 instanceof b94 ? (b94) b97Var2 : null;
                                String str2 = b94Var2 != null ? b94Var2.B : null;
                                if (!(str2 != null ? p70.q.H(str, str2) : false)) {
                                }
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static final void B1(p4.q qVar, Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle != null) {
            Bundle bundle2 = new Bundle(0);
            int i = notification.number;
            if (i > 0) {
                qVar.L = i;
            }
            long j = bundle.getLong("com.anthropic.claude.notification.extra.PUSH_SENT_AT");
            Long lValueOf = Long.valueOf(j);
            if (j <= 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                bundle2.putLong("com.anthropic.claude.notification.extra.PUSH_SENT_AT", lValueOf.longValue());
            }
            long j30 = bundle.getLong("com.anthropic.claude.notification.extra.LATEST_PUSH_SENT_AT");
            Long lValueOf2 = Long.valueOf(j30);
            if (j30 <= 0) {
                lValueOf2 = null;
            }
            if (lValueOf2 != null) {
                bundle2.putLong("com.anthropic.claude.notification.extra.LATEST_PUSH_SENT_AT", lValueOf2.longValue());
            }
            for (String str : p52.v.T("com.anthropic.claude.notification.extra.SESSION_KEY", "com.anthropic.claude.notification.extra.SESSION_NOTIF_GROUP_ID", "com.anthropic.claude.notification.extra.SESSION_NOTIF_PROJECT_ID", "com.anthropic.claude.notification.extra.SESSION_APP_PAGE", "com.anthropic.claude.notification.extra.SESSION_NOTIF_THREAD_ID", "com.anthropic.claude.notification.extra.SESSION_OWN_THREAD_ID", "com.anthropic.claude.notification.extra.NOTIF_GROUP_NAME", "com.anthropic.claude.notification.extra.NOTIF_OVERVIEW_SESSION_ID", "com.anthropic.claude.notification.extra.CCR_PROMPT_KEY", "com.anthropic.claude.intent.extra.NOTIFICATION_STACK")) {
                String string = bundle.getString(str);
                if (string != null) {
                    bundle2.putString(str, string);
                }
            }
            for (String str2 : p52.v.T("com.anthropic.claude.notification.extra.IS_CCR_PERMISSION_PROMPT", "com.anthropic.claude.notification.extra.SESSION_IS_COWORK", "com.anthropic.claude.notification.extra.OUTLASTS_OLD_NEWS")) {
                if (bundle.containsKey(str2)) {
                    bundle2.putBoolean(str2, bundle.getBoolean(str2));
                }
            }
            if (bundle.containsKey("com.anthropic.claude.intent.extra.NOTIFICATION_POST_STAMP")) {
                bundle2.putLong("com.anthropic.claude.intent.extra.NOTIFICATION_POST_STAMP", bundle.getLong("com.anthropic.claude.intent.extra.NOTIFICATION_POST_STAMP"));
            }
            g42.bc_ bc_VarBK = bs.BK(bundle);
            if (bc_VarBK != null) {
                bs.C1(bundle2, bc_VarBK);
            }
            qVar.D(bundle2);
            PendingIntent pendingIntent = notification.deleteIntent;
            if (pendingIntent != null) {
                qVar.BF.deleteIntent = pendingIntent;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        if ((r1 != null ? f04.fs.C0(r1.B) : null) == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00aa, code lost:
    
        if (r4 == r5) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object B2(f62.dm r9, boolean r10, f60.dj r11, d38.gr r12) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f07.b5.B2(f62.dm, boolean, f60.dj, d38.gr):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    public static final void B3(ArrayList arrayList, c55.r rVar, e77.f fVar, Set set) {
        df2 df2Var;
        bj9 bj9Var;
        int size = arrayList.size();
        d57 d57Var = null;
        p51.k kVar = null;
        for (int i = 0; i < size; i++) {
            if (((Boolean) rVar.invoke(Integer.valueOf(i))).booleanValue()) {
                d57 d57Var2 = (d57) arrayList.get(i);
                df5 df5Var = d57Var2.JZ;
                String str = d57Var2.JX;
                df3 df3Var = df5Var instanceof df3 ? (df3) df5Var : null;
                bj9 bj9Var2 = (bj9) fVar.invoke(new h9(str));
                if (d57Var2.K6 != 0) {
                    d57Var = null;
                }
                if (df3Var == null || bj9Var2 == null || d57Var == null) {
                    kVar = null;
                } else {
                    d89 d89Var = d57Var.K2;
                    List list = d57Var.K1;
                    String str2 = d57Var.JX;
                    if (d57Var.JZ instanceof df3) {
                        if (!d57Var.K9.isEmpty() || !list.isEmpty() || d89Var.TP()) {
                            kVar = null;
                        }
                    } else if (BM(d57Var) && d59.Q(d57Var) && !d89Var.TP() && list.isEmpty()) {
                        bj9 bj9Var3 = (bj9) fVar.invoke(new h9(str2));
                        if (bj9Var3 != null) {
                            kVar = new p51.k(bj9Var3, df2.CG);
                        } else {
                            kVar = null;
                        }
                    } else {
                        dd4 dd4VarT = d59.T(d57Var);
                        if (p70.q.H(dd4VarT != null ? dd4VarT.JZ : null, d49.CH) && d59.Q(d57Var) && !d89Var.TP() && list.isEmpty() && (bj9Var = (bj9) fVar.invoke(new h9(str2))) != null) {
                            kVar = new p51.k(bj9Var, df2.CH);
                        } else {
                            kVar = null;
                        }
                    }
                }
                if (kVar != null) {
                    bj9 bj9Var4 = (bj9) kVar.CF;
                    if (bj9Var2 == null || !B0(bj9Var2, bj9Var4, set.contains(new h9(str)))) {
                        kVar = null;
                    }
                } else {
                    kVar = null;
                }
                bc8 bc8Var = bj9Var2 != null ? bj9Var2.K2 : null;
                bc7 bc7Var = bc8Var instanceof bc7 ? (bc7) bc8Var : null;
                df2 df2Var2 = df2.CK;
                if (bc7Var != null) {
                    d46 d46VarBJ = BJ(bc7Var);
                    if (d46VarBJ.equals(d42.CH) || d46VarBJ.equals(d43.CH)) {
                        df2Var2 = df2.CJ;
                    } else if (!(d46VarBJ instanceof d44) && !d46VarBJ.equals(d45.CH)) {
                        o80.k.X();
                        return;
                    }
                }
                if (df3Var != null) {
                    if (kVar == null || (df2Var = (df2) kVar.CG) == null) {
                        df2Var = df2Var2;
                    }
                    arrayList.set(i, d57.B38(d57Var2, null, new df3(df3Var.JX, df3Var.JZ, df3Var.K0, df3Var.K1, df3Var.K2, df3Var.K3, df3Var.K4, df3Var.K5, df3Var.K6, df2Var), 0, null, null, null, 1048573));
                }
                d57Var = (d57) arrayList.get(i);
            }
        }
    }

    public static final boolean B4(e55.bb bbVar, int i, boolean z) {
        if (fn.X(i) == 0) {
            return b3.B8(bbVar);
        }
        e55.b9 b9Var = bbVar instanceof e55.b9 ? (e55.b9) bbVar : null;
        c5 c5Var = b9Var != null ? b9Var.B : null;
        c0 c0Var = c5Var instanceof c0 ? (c0) c5Var : null;
        p24.b0 b0Var = c0Var != null ? c0Var.CG : null;
        if (c0Var == null || b0Var == null || cp.P(c0Var, z)) {
            return b3.B8(bbVar);
        }
        if (c0Var.CJ) {
            return true;
        }
        boolean zIsEmpty = c0Var.CP.isEmpty();
        j6.w wVar = f5.B;
        return !(!zIsEmpty ? nt.C4(b0Var, false) : g1.F(b0Var, false).BH()).isEmpty();
    }

    public static final void B5(ArrayList arrayList, c55.r rVar, e77.f fVar, Set set) {
        d09 d09Var;
        dd4 dd4VarT;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            d89 d89Var = ((d57) arrayList.get(i)).K2;
            d87 d87Var = d89Var instanceof d87 ? (d87) d89Var : null;
            if (d87Var != null && (d09Var = d87Var.C) != null) {
                ds2 ds2Var = new ds2(d09Var.NN());
                byte b = 1;
                if (!((Boolean) rVar.invoke(Integer.valueOf(i))).booleanValue() || (dd4VarT = d59.T((d57) arrayList.get(i))) == null || !dd4VarT.B43()) {
                    ds2Var = null;
                }
                String str = ds2Var != null ? ds2Var.B : null;
                if (str != null) {
                    Integer numB6 = B6(arrayList, rVar, i);
                    int iIntValue = i;
                    if (numB6 != null) {
                        if (!BM((d57) arrayList.get(numB6.intValue()))) {
                            numB6 = null;
                        }
                        if (numB6 != null) {
                            iIntValue = numB6.intValue();
                        }
                    }
                    bj9 bj9Var = (bj9) fVar.invoke(new h9(((d57) arrayList.get(iIntValue)).JX));
                    if (bj9Var != null) {
                        p78.k kVar = new p78.k(new p78.d(p78.t.BZ(B6(arrayList, rVar, iIntValue), new d79.w(arrayList, rVar)), new c98(fVar, arrayList, bj9Var, set, (byte) 26), b));
                        while (kVar.hasNext()) {
                            df5 df5Var = ((d57) arrayList.get(((Number) kVar.next()).intValue())).JZ;
                            df3 df3Var = df5Var instanceof df3 ? (df3) df5Var : null;
                            String str2 = df3Var != null ? df3Var.JZ : null;
                            boolean zEquals = false;
                            if (str2 != null) {
                                zEquals = str2.equals(str);
                            }
                            if (zEquals) {
                                arrayList.set(i, d57.B38((d57) arrayList.get(i), null, null, 0, null, null, null, 1048559));
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    public static final Integer B6(ArrayList arrayList, c55.r rVar, int i) {
        Object next;
        Iterator it = p76.v.X(i + 1, arrayList.size()).iterator();
        do {
            next = null;
            if (!((p76.m) it).CH) {
                break;
            }
            next = ((p52.bh) it).next();
        } while (!((Boolean) rVar.invoke(next)).booleanValue());
        Integer num = (Integer) next;
        if (num == null || ((d57) arrayList.get(num.intValue())).K6 != 0) {
            return null;
        }
        return num;
    }

    public static String B7(h9.m mVar) {
        g30.d dVarK = g30.g.K(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(dVarK);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = g30.p.C(dVarK, g30.p.B);
            bfVar.CQ(objBV);
        }
        return (String) objBV;
    }

    public static g30.d B8(h9.m mVar) {
        String languageTag;
        g30.d dVarK = g30.g.K(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(dVarK);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            List list = g30.p.B;
            String strB = dVarK.B();
            ArrayList arrayList = g30.p.C;
            if (arrayList != null && arrayList.isEmpty()) {
                languageTag = "en-US";
                break;
            }
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    languageTag = "en-US";
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                if (((g30.d) obj).B().equals(strB)) {
                    Locale localeStripExtensions = dVarK.B.stripExtensions();
                    localeStripExtensions.getClass();
                    languageTag = localeStripExtensions.toLanguageTag();
                    languageTag.getClass();
                    break;
                }
            }
            objBV = g30.g.B(languageTag);
            bfVar.CQ(objBV);
        }
        return (g30.d) objBV;
    }

    public static final boolean B9(l1 l1Var) {
        int iOrdinal = l1Var.ordinal();
        return iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 7 || iOrdinal == 10;
    }

    public static final boolean BB(t0 t0Var) {
        if (t0Var instanceof r9) {
            return ((r9) t0Var).B.isEmpty();
        }
        return ((t0Var instanceof q8) || (t0Var instanceof rr) || (t0Var instanceof rf) || (t0Var instanceof rq) || (t0Var instanceof q3) || (t0Var instanceof r8) || (t0Var instanceof qx) || (t0Var instanceof sw) || (t0Var instanceof rl) || (t0Var instanceof sz) || (t0Var instanceof qd)) ? false : true;
    }

    public static final boolean BC(kj kjVar) {
        vd vdVarD = v5.D(kjVar);
        vb vbVar = vdVarD instanceof vb ? (vb) vdVarD : null;
        return vbVar != null && vbVar.F;
    }

    public static final boolean BD(t0 t0Var) {
        return (t0Var instanceof q8) || (t0Var instanceof r5);
    }

    public static final k16.s BF(t0 t0Var) {
        if (t0Var instanceof q0) {
            return ((q0) t0Var).B;
        }
        if (t0Var instanceof sp) {
            return k16.s.TRANSLATION;
        }
        if (t0Var instanceof r4) {
            return k16.s.LINK_PREVIEW;
        }
        if ((t0Var instanceof rm) && ((rm) t0Var).JX) {
            return k16.s.QUIZ;
        }
        return null;
    }

    public static final boolean BG(kj kjVar) {
        vd vdVarD = v5.D(kjVar);
        vb vbVar = vdVarD instanceof vb ? (vb) vdVarD : null;
        return vbVar != null && vbVar.G;
    }

    public static final int BH(d41 d41Var) {
        int iOrdinal = d41Var.G.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                        if (d41Var.B) {
                            if (d41Var.D.length() <= 0) {
                                if (d41Var.C) {
                                }
                            }
                        }
                    }
                    return 2;
                }
                return 4;
            }
            return 3;
        }
        return 1;
    }

    public static final d46 BJ(bc7 bc7Var) {
        if (bc7Var.K) {
            return d42.CH;
        }
        String str = bc7Var.H;
        if (str != null) {
            return new d44(str);
        }
        return bc7Var.J ? d43.CH : d45.CH;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e2  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r3 != r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0083, code lost:
    
        if (p93.v.B7(r3, r0, r10) == r4) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object BK(e6.b8 r7, java.lang.String r8, boolean r9, f33.sp r10) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f07.b5.BK(e6.b8, java.lang.String, boolean, f33.sp):java.lang.Object");
    }

    public static Object BL(e6.b8 b8Var, String str, boolean z, bt6 bt6Var, sq sqVar) {
        p70.b2 b2Var;
        p51.j.F(sqVar.CH);
        if (sqVar.CJ) {
            b2Var = sqVar.CG;
        } else {
            j6.x xVar = (j6.x) sqVar.getContext().F0(j6.c.K4);
            float fBH = xVar != null ? xVar.BH() : 1.0f;
            b2Var = new p70.b2();
            ss ssVar = new ss(z, bt6Var, fBH, b8Var, b2Var, str);
            sqVar.CG = b2Var;
            sqVar.CJ = true;
            Object objJ = b8Var.J(d5.cp.CF, ssVar, sqVar);
            p59.b bVar = p59.b.CF;
            if (objJ == bVar) {
                return bVar;
            }
        }
        return Boolean.valueOf(b2Var.CF);
    }

    public static final boolean BM(d57 d57Var) {
        dd4 dd4VarT = d59.T(d57Var);
        return dd4VarT != null && dd4VarT.B47() && dd4VarT.KC == null && dd4VarT.K4 == null && dd4VarT.K3.isEmpty();
    }

    public static final boolean BN(String str) {
        if (!k33.t.B5(str).equals(str)) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (l2.B0(cCharAt) == p79.b.CONTROL) {
                return false;
            }
            if (l2.B0(cCharAt) == p79.b.SPACE_SEPARATOR && cCharAt != ' ') {
                return false;
            }
        }
        return true;
    }

    public static final boolean BP(d27.d dVar) {
        Integer num;
        if (dVar == null) {
            o80.k.X();
            return false;
        }
        boolean z = dVar instanceof d27.b;
        if (z) {
            int i = ((d27.b) dVar).CF;
            if ((i == 403 || i == 404) && j69.h.P(dVar) == null) {
                return (z && (((d27.b) dVar).CG instanceof ClaudeApiError$CloudflareChallengeError)) ? false : true;
            }
            return false;
        }
        Throwable th = ((d27.c) dVar).B;
        ResponseJsonParseException responseJsonParseException = th instanceof ResponseJsonParseException ? (ResponseJsonParseException) th : null;
        if (responseJsonParseException != null && (num = responseJsonParseException.CG) != null && num.intValue() == 404) {
            return true;
        }
        return false;
    }

    public static final g7.m BQ(c1 c1Var, long j, p69.b bVar) {
        return new g7.m(c1Var, j, bVar);
    }

    public static final Object BR(j1 j1Var, Object obj) {
        if (j1Var instanceof hz) {
            return ((hz) j1Var).CF;
        }
        if (j1Var.equals(hx.CH)) {
            return null;
        }
        if (j1Var.equals(j0.CH)) {
            return obj;
        }
        o80.k.X();
        return null;
    }

    public static final p2 BS(String str, int i, int i24) {
        if (str.length() > i24 / 3) {
            byte[] bArrBT = p79.b5.BT(str);
            int length = str.length();
            if (bArrBT.length > i24) {
                while ((bArrBT[i24] & 192) == 128) {
                    i24--;
                }
                length = p79.b5.BS(bArrBT, 0, i24, 4).length();
            }
            int iMin = Math.min(i, length);
            if (str.length() > iMin) {
                return new p2(str.length() - iMin, iMin);
            }
        }
        return null;
    }

    public static final boolean BT(boolean z, boolean z8, boolean z10) {
        if (z) {
            return (z8 && z10) ? false : true;
        }
        return false;
    }

    public static final void BV(dm dmVar, long j) {
        f71.r rVar = dmVar.P1;
        if (rVar != null) {
            if (rVar.B != j || !rVar.D) {
                rVar = null;
            }
            if (rVar != null) {
                dmVar.P1 = new f71.r(rVar.B, rVar.C, false);
            }
        }
    }

    public static final String BW(String str) {
        if (str != null) {
            return "██";
        }
        return null;
    }

    public static final void BX(String str, Throwable th) {
        String strB4 = i3.b.B4(th);
        dp.C8(p52.v.T("sse_store_caught", str, strB4), g59.z.CH, d54.ss.N(str, " failed: ", strB4), th, false, null, null, 232);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        if (p90.b9.BX(new f33.sn(), new d37.hw((java.lang.Object) r8, (java.lang.Object) r9, true, (java.lang.Object) f33.bt6.CF, (byte) 26), r12) == r6) goto L19;
     */
    /* JADX WARN: Type inference failed for: r0v10, types: [int, short] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int, short] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object BZ(e6.b8 r8, java.lang.String r9, long r10, f33.st r12) {
        /*
            java.lang.Object r3 = r12.CJ
            p51.j.F(r3)
            byte r0 = r12.CK
            p59.b r6 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L16
            if (r0 != r1) goto L77
            short r0 = r12.CH
            long r10 = (long) r0
            java.lang.String r9 = r12.CG
            e6.b8 r8 = r12.CF
            goto L2c
        L16:
            f31.f4 r3 = new f31.f4
            r0 = 23
            r3.<init>(r8, r9, r0)
            r12.CF = r8
            r12.CG = r9
            int r0 = (int) r10
            r12.CH = r0
            r12.CK = r1
            java.lang.Object r3 = p90.b9.C1(r10, r3, r12)
            if (r3 == r6) goto L76
        L2c:
            e6.s r3 = (e6.s) r3
            c48.d r0 = r8.G
            java.lang.Object r0 = r0.C
            h9.cf r0 = (h9.cf) r0
            int r0 = r0.N()
            r1 = 0
            if (r0 != 0) goto L50
            c48.d r0 = r8.G
            java.lang.Object r0 = r0.D
            h9.cf r0 = (h9.cf) r0
            int r0 = r0.N()
            if (r0 != 0) goto L50
            e0.bp r0 = r8.M
            boolean r0 = r0.G()
            if (r0 != 0) goto L50
            r1 = 1
        L50:
            if (r3 == 0) goto L7a
            if (r1 == 0) goto L7a
            r0 = 0
            r12.CF = r0
            r12.CG = r0
            int r0 = (int) r10
            r12.CH = r0
            r0 = 2
            r12.CK = r0
            f33.sn r7 = new f33.sn
            r7.<init>()
            d37.hw r0 = new d37.hw
            f33.bt6 r4 = f33.bt6.CF
            r1 = r8
            r2 = r9
            r3 = 1
            r5 = 26
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r0 = p90.b9.BX(r7, r0, r12)
            if (r0 != r6) goto L77
        L76:
            return r6
        L77:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L7a:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f07.b5.BZ(e6.b8, java.lang.String, long, f33.st):java.lang.Object");
    }

    public static final void C(String str, j6.w wVar, String str2, float f, g98.l lVar, n4.bs bsVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1646361203);
        int iBW = g51.d.BW(bfVar, f, i, i24, g51.d.BN(bfVar, str2, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, str, i, i))));
        int i39 = i24 & 16;
        if (i39 != 0) {
            iBW |= 24576;
        } else if ((i & 24576) == 0) {
            iBW |= bfVar.J(lVar != null ? lVar.ordinal() : -1) ? 16384 : 8192;
        }
        int iD5 = g51.d.D5(bfVar, bsVar, i, i24, iBW);
        if (g51.d.J5(bfVar, iD5)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 2) != 0) {
                    wVar = j6.s.CF;
                }
                if ((i24 & 4) != 0) {
                    str2 = null;
                }
                if (i39 != 0) {
                    lVar = g98.l.CH;
                }
                if ((i24 & 32) != 0) {
                    bsVar = null;
                }
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            j6.m mVar2 = j6.c.CK;
            j6.w wVarD = k0.l.D(n1.x.B(dn.W(wVar, f), (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19))), f3.n.B);
            j93.b3 b3Var = j93.b4.B;
            g51.h.B(bfVar, d5.t.K(wVarD, j93.b4.B(bfVar).B.P(), k3.k.C), e4.z.D(mVar2, false));
            bs.J(str2, null, i9.k.G(-1445079451, new g83.f(str, bsVar, lVar, (byte) 0), bfVar), bfVar, ((iD5 >> 3) & 112) | 3462);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d6(str, wVar, str2, f, lVar, bsVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0157  */
    public static final bx7 C0(ArrayList arrayList, c55.r rVar, e77.f fVar, q02.b3 b3Var, b15 b15Var) {
        d45 d45Var;
        String str;
        bj9 bj9Var;
        int iNextIndex;
        Object next;
        Object next2;
        p76.n nVarQ = p52.v.Q(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = nVarQ.iterator();
        while (((p76.m) it).CH) {
            bc7 bc7VarC1 = C1(fVar, arrayList, rVar, ((p52.bh) it).nextInt());
            if (bc7VarC1 != null) {
                arrayList2.add(bc7VarC1);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            d45Var = d45.CH;
            if (i >= size) {
                break;
            }
            Object obj = arrayList2.get(i);
            i++;
            bc7 bc7Var = (bc7) obj;
            if ((BJ(bc7Var) instanceof d44) || BJ(bc7Var).equals(d45Var)) {
                arrayList3.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList3.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList3.get(i24);
            i24++;
            hashSet.add(new ds2(((bc7) obj2).B));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        int size3 = arrayList.size();
        for (int i39 = 0; i39 < size3; i39++) {
            bc7 bc7VarC2 = C1(fVar, arrayList, rVar, i39);
            if (bc7VarC2 != null) {
                d46 d46VarBJ = BJ(bc7VarC2);
                boolean zAdd = hashSet.add(new ds2(bc7VarC2.B));
                d42 d42Var = d42.CH;
                if (d46VarBJ.equals(d42Var)) {
                    h9 h9Var = new h9(bc7VarC2.B);
                    if (!zAdd) {
                        h9Var = null;
                    }
                    str = h9Var != null ? h9Var.B : null;
                } else if (d46VarBJ instanceof d44) {
                    str = ((d44) d46VarBJ).B;
                } else if (!d46VarBJ.equals(d43.CH) && !d46VarBJ.equals(d45Var)) {
                    o80.k.X();
                    return null;
                }
                if (str != null && (bj9Var = (bj9) fVar.invoke(new h9(str))) != null) {
                    List listSubList = arrayList.subList(0, i39);
                    ListIterator listIterator = listSubList.listIterator(listSubList.size());
                    while (true) {
                        iNextIndex = -1;
                        if (!listIterator.hasPrevious()) {
                            break;
                        }
                        if (p70.q.H(((d57) listIterator.previous()).JX, bj9Var.JX)) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(iNextIndex);
                    if (iNextIndex < 0 || !((Boolean) rVar.invoke(Integer.valueOf(iNextIndex))).booleanValue()) {
                        numValueOf = null;
                    } else if (!BM((d57) arrayList.get(iNextIndex))) {
                        dd4 dd4VarT = d59.T((d57) arrayList.get(iNextIndex));
                        if (!p70.q.H(dd4VarT != null ? dd4VarT.JZ : null, d49.CH)) {
                            numValueOf = null;
                        }
                    }
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        linkedHashSet.add(new h9(((d57) arrayList.get(i39)).JX));
                        if (d46VarBJ.equals(d42Var)) {
                            linkedHashSet2.add(new h9(((d57) arrayList.get(i39)).JX));
                        }
                        byte b = 1;
                        Integer num = (Integer) p78.t.C3(new p78.d(p78.t.BR(new p52.b0(p76.v.X(iIntValue + 1, i39), b), rVar), new c98(arrayList, fVar, bj9Var, linkedHashSet2, (byte) 27), b));
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        int i100 = iIntValue + 1;
                        Iterable iterableX = p76.v.X(i100, i39);
                        boolean z = true;
                        if (!(iterableX instanceof Collection) || !((Collection) iterableX).isEmpty()) {
                            Iterator it2 = iterableX.iterator();
                            while (((p76.m) it2).CH) {
                                if (((Boolean) rVar.invoke(((p52.bh) it2).next())).booleanValue()) {
                                    z = false;
                                    break;
                                }
                            }
                        }
                        if (!z || ((d57) arrayList.get(i39)).K6 != 0) {
                            arrayList.set(i39, d57.B38((d57) arrayList.get(i39), null, null, 0, null, null, null, 1048319));
                            linkedHashSet3.add(new h9(((d57) arrayList.get(i39)).JX));
                            if (!z) {
                                b15Var.invoke(Integer.valueOf(i39), Integer.valueOf(i100));
                            }
                            Iterator it3 = p76.v.X(i39 + 1, arrayList.size()).iterator();
                            while (true) {
                                next = null;
                                if (!((p76.m) it3).CH) {
                                    break;
                                }
                                next = ((p52.bh) it3).next();
                                int iIntValue2 = ((Number) next).intValue();
                                if (((Boolean) rVar.invoke(Integer.valueOf(iIntValue2))).booleanValue() && !((d57) arrayList.get(iIntValue2)).K0) {
                                    break;
                                }
                            }
                            Integer num2 = (Integer) next;
                            if (num2 != null) {
                                int iIntValue3 = num2.intValue();
                                Iterator it4 = p76.v.S(iIntValue3 - 1, 0).iterator();
                                while (true) {
                                    next2 = null;
                                    if (!((p76.m) it4).CH) {
                                        break;
                                    }
                                    next2 = ((p52.bh) it4).next();
                                    int iIntValue4 = ((Number) next2).intValue();
                                    if (((Boolean) rVar.invoke(Integer.valueOf(iIntValue4))).booleanValue() && !linkedHashSet3.contains(new h9(((d57) arrayList.get(iIntValue4)).JX))) {
                                        break;
                                    }
                                }
                                Integer num3 = (Integer) next2;
                                arrayList.set(iIntValue3, d57.B38((d57) arrayList.get(iIntValue3), null, null, g70.d.B(num3 != null ? ((d57) arrayList.get(num3.intValue())).K5 : null, ((d57) arrayList.get(iIntValue3)).K5, b3Var), null, null, null, 1048319));
                            }
                        }
                    }
                }
            }
        }
        return new bx7(linkedHashSet, linkedHashSet2, linkedHashSet3);
    }

    public static final bc7 C1(e77.f fVar, ArrayList arrayList, c55.r rVar, int i) {
        bj9 bj9Var = (bj9) fVar.invoke(new h9(((d57) arrayList.get(i)).JX));
        bc8 bc8Var = bj9Var != null ? bj9Var.K2 : null;
        bc7 bc7Var = bc8Var instanceof bc7 ? (bc7) bc8Var : null;
        if (bc7Var != null && ((Boolean) rVar.invoke(Integer.valueOf(i))).booleanValue() && (((d57) arrayList.get(i)).JZ instanceof df3)) {
            return bc7Var;
        }
        return null;
    }

    public static g51.n C2() {
        return g51.p.B(g56.b.class);
    }

    public static final f24.x C3(c08.h hVar) {
        Object lVar;
        try {
            String strG = hVar.G("args");
            if (strG == null) {
                byte[] bArrC = hVar.C("zippedArgs");
                strG = null;
                if (bArrC != null) {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArrC));
                    try {
                        strG = p79.b5.BQ(p65.b.F(gZIPInputStream));
                        gZIPInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            p65.b.B(gZIPInputStream, th);
                            throw th2;
                        }
                    }
                }
            }
            lVar = null;
            if (strG != null) {
                q14.b bVar = q14.c.F;
                b64.q qVar = bVar.C;
                lVar = (f24.x) bVar.B(g51.p.B(f24.x.class), strG);
            }
        } catch (Throwable th3) {
            lVar = new p51.l(th3);
        }
        if (lVar instanceof p51.l) {
            lVar = null;
        }
        return (f24.x) lVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02dc A[PHI: r0 r2 r3 r4 r5 r9 r10 r12 r14 r15 r16 r24
      0x02dc: PHI (r0v49 ??) = (r0v25 ??), (r0v74 ??), (r0v75 ??) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r2v11 boolean) = (r2v6 boolean), (r2v12 boolean), (r2v12 boolean) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r3v22 ??) = (r3v55 ??), (r3v56 ??), (r3v57 ??) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r4v13 ??) = (r4v30 ??), (r4v31 ??), (r4v32 ??) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r5v10 java.lang.Object) = (r5v28 java.lang.Object), (r5v29 java.lang.Object), (r5v30 java.lang.Object) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r9v18 ??) = (r9v34 ??), (r9v35 ??), (r9v36 ??) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r10v15 p70.b7) = (r10v33 p70.b7), (r10v34 p70.b7), (r10v35 p70.b7) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r12v13 long) = (r12v30 long), (r12v31 long), (r12v32 long) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r14v23 p70.b2) = (r14v14 p70.b2), (r14v27 p70.b2), (r14v27 p70.b2) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r15v15 p90.bd) = (r15v33 p90.bd), (r15v34 p90.bd), (r15v35 p90.bd) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r16v21 f60.dj) = (r16v12 f60.dj), (r16v26 f60.dj), (r16v27 f60.dj) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r24v12 boolean) = (r24v8 boolean), (r24v13 boolean), (r24v13 boolean) binds: [B:74:0x0222, B:95:0x02ca, B:96:0x02cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:108:0x0307 A[PHI: r0 r2 r3 r4 r5 r7 r10 r12 r14 r15 r21 r24
      0x0307: PHI (r0v54 ??) = (r0v71 ??), (r0v72 ??) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r2v16 boolean) = (r2v11 boolean), (r2v17 boolean) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r3v33 ??) = (r3v47 ??), (r3v48 ??) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r4v19 ??) = (r4v22 ??), (r4v23 ??) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r5v16 ??) = (r5v20 ??), (r5v21 ??) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r7v19 java.lang.Object) = (r7v17 java.lang.Object), (r7v0 java.lang.Object) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r10v21 p70.b7) = (r10v27 p70.b7), (r10v22 p70.b7) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r12v19 long) = (r12v24 long), (r12v20 long) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r14v34 p70.b2) = (r14v23 p70.b2), (r14v36 p70.b2) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r15v21 p90.bd) = (r15v27 p90.bd), (r15v22 p90.bd) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r21v16 int) = (r21v19 int), (r21v17 int) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0307: PHI (r24v18 boolean) = (r24v12 boolean), (r24v19 boolean) binds: [B:107:0x0305, B:15:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x0337 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:143:0x039e A[Catch: all -> 0x0399, IGNORE_THROW_SPLIT, PHI: r3 r10 r12 r15 r16 r21 r24
      0x039e: PHI (r3v3 ??) = (r3v0 ??), (r3v4 ??) binds: [B:137:0x0363, B:140:0x0395] A[DONT_GENERATE, DONT_INLINE]
      0x039e: PHI (r10v3 p70.b7) = (r10v0 p70.b7), (r10v4 p70.b7) binds: [B:137:0x0363, B:140:0x0395] A[DONT_GENERATE, DONT_INLINE]
      0x039e: PHI (r12v3 long) = (r12v0 long), (r12v4 long) binds: [B:137:0x0363, B:140:0x0395] A[DONT_GENERATE, DONT_INLINE]
      0x039e: PHI (r15v3 p90.bd) = (r15v0 p90.bd), (r15v4 p90.bd) binds: [B:137:0x0363, B:140:0x0395] A[DONT_GENERATE, DONT_INLINE]
      0x039e: PHI (r16v2 'e' java.util.concurrent.CancellationException) = (r16v1 'e' java.util.concurrent.CancellationException), (r16v3 'e' java.util.concurrent.CancellationException) binds: [B:137:0x0363, B:140:0x0395] A[DONT_GENERATE, DONT_INLINE]
      0x039e: PHI (r21v2 ??) = (r21v0 ??), (r21v3 ??) binds: [B:137:0x0363, B:140:0x0395] A[DONT_GENERATE, DONT_INLINE]
      0x039e: PHI (r24v4 boolean) = (r24v1 boolean), (r24v5 boolean) binds: [B:137:0x0363, B:140:0x0395] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #22 {all -> 0x0399, blocks: (B:143:0x039e, B:138:0x0365), top: B:149:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x03cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:149:0x0365 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d5 A[PHI: r6 r7 r9 r10 r12 r14 r15 r16 r24
      0x01d5: PHI (r6v9 ??) = (r6v35 ??), (r6v36 ??) binds: [B:59:0x01d3, B:32:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r7v7 java.lang.Object) = (r7v6 java.lang.Object), (r7v0 java.lang.Object) binds: [B:59:0x01d3, B:32:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r9v12 ??) = (r9v39 ??), (r9v40 ??) binds: [B:59:0x01d3, B:32:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r10v9 p70.b7) = (r10v38 p70.b7), (r10v39 p70.b7) binds: [B:59:0x01d3, B:32:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r12v9 long) = (r12v35 long), (r12v36 long) binds: [B:59:0x01d3, B:32:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r14v14 p70.b2) = (r14v9 p70.b2), (r14v17 p70.b2) binds: [B:59:0x01d3, B:32:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r15v9 p90.bd) = (r15v38 p90.bd), (r15v39 p90.bd) binds: [B:59:0x01d3, B:32:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r16v12 f60.dj) = (r16v10 f60.dj), (r16v17 f60.dj) binds: [B:59:0x01d3, B:32:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x01d5: PHI (r24v8 boolean) = (r24v6 boolean), (r24v9 boolean) binds: [B:59:0x01d3, B:32:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x01dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x01de A[Catch: all -> 0x01e6, CancellationException -> 0x01e9, TRY_LEAVE, TryCatch #24 {CancellationException -> 0x01e9, all -> 0x01e6, blocks: (B:61:0x01d8, B:64:0x01de, B:75:0x0224), top: B:157:0x01d8 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x021e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x021f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0224 A[Catch: all -> 0x01e6, CancellationException -> 0x01e9, TRY_ENTER, TRY_LEAVE, TryCatch #24 {CancellationException -> 0x01e9, all -> 0x01e6, blocks: (B:61:0x01d8, B:64:0x01de, B:75:0x0224), top: B:157:0x01d8 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02cc A[Catch: all -> 0x02d4, CancellationException -> 0x02d9, TRY_LEAVE, TryCatch #21 {CancellationException -> 0x02d9, all -> 0x02d4, blocks: (B:94:0x02c8, B:96:0x02cc), top: B:163:0x02c8 }] */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0393, code lost:
    
        if (r7 != r22) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0250, code lost:
    
        if (r7 != r22) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v1, types: [long] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37, types: [f62.dm] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49, types: [long] */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54, types: [long] */
    /* JADX WARN: Type inference failed for: r0v71 */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v20 */
    /* JADX WARN: Type inference failed for: r21v25 */
    /* JADX WARN: Type inference failed for: r21v26 */
    /* JADX WARN: Type inference failed for: r21v27 */
    /* JADX WARN: Type inference failed for: r21v28 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22, types: [f62.dm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v16, types: [p90.c7] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r6v10, types: [int] */
    /* JADX WARN: Type inference failed for: r6v11, types: [int] */
    /* JADX WARN: Type inference failed for: r6v12, types: [int] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /* JADX WARN: Type inference failed for: r6v9, types: [int] */
    /* JADX WARN: Type inference failed for: r9v0, types: [f62.dm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11, types: [f62.dm] */
    /* JADX WARN: Type inference failed for: r9v12, types: [f62.dm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v14, types: [f62.dm] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v17, types: [f62.dm] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [f62.dm, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object C4(f62.dm r23, boolean r24, f71.f r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f07.b5.C4(f62.dm, boolean, f71.f):java.lang.Object");
    }

    public static final Object C5(dm dmVar, boolean z, p58.f fVar) {
        return C4(dmVar, z, new f71.f(fVar));
    }

    public static Object C6(dm dmVar, p70.b7 b7Var, p70.b2 b2Var, boolean z, f71.k kVar) {
        p51.j.F(kVar.CH);
        if (kVar.CJ) {
            b7Var = kVar.CG;
        } else {
            g04.b2 b2Var2 = dmVar.LH;
            f71.d dVar = new f71.d(b2Var, z);
            kVar.CG = b7Var;
            kVar.CJ = true;
            Object objG = b2Var2.G(dVar, kVar);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        return b7Var.CF;
    }

    public static final boolean C7(boolean z, boolean z8, boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        if (!z) {
            return false;
        }
        if (z8) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    public static final p51.k C8(String str) {
        String string = p79.x.FG(str).toString();
        int length = string.length();
        while (length > 0) {
            char cCharAt = string.charAt(length - 1);
            if (!Character.isDigit(cCharAt) && cCharAt != '-' && cCharAt != ':') {
                break;
            }
            length--;
        }
        int iCW = p79.x.CW(string, ':', length, 4);
        if (iCW < 0) {
            return new p51.k(string, null);
        }
        String strSubstring = string.substring(iCW + 1);
        String strF2 = p79.x.F2(strSubstring, ':', strSubstring);
        return new p51.k(string.substring(0, iCW), p79.b5.C7(p79.x.F2(strF2, '-', strF2), 10));
    }

    public static Object C9(db dbVar, boolean z, p69.b bVar, f71.l lVar) {
        long jLongValue;
        Object objV;
        p59.b bVar2;
        m3 m3Var;
        p51.j.F(lVar.CJ);
        if (lVar.CK) {
            jLongValue = lVar.CH;
            z = lVar.CG;
            bVar = (p69.b) lVar.CM;
            dbVar = (db) lVar.CL;
        } else {
            jLongValue = ((Number) bVar.invoke()).longValue() + 15000;
        }
        do {
            f1 f1VarM = dbVar.M();
            boolean zH = false;
            if (f1VarM != null && (m3Var = f1VarM.B2) != null) {
                zH = p70.q.H(m3Var.V, Boolean.valueOf(z));
            }
            if (zH) {
                return Boolean.TRUE;
            }
            if (((Number) bVar.invoke()).longValue() >= jLongValue) {
                return Boolean.FALSE;
            }
            lVar.CL = dbVar;
            lVar.CM = bVar;
            lVar.CG = z;
            lVar.CH = jLongValue;
            lVar.CK = true;
            objV = p90.b9.V(250L, lVar);
            bVar2 = p59.b.CF;
        } while (objV != bVar2);
        return bVar2;
    }

    public static final ArrayList CB(List list) {
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d12.x xVarB = (d12.x) it.next();
            if (!d12.z.L(xVarB)) {
                xVarB = d12.x.B(xVarB, null, null, 268435391);
            }
            arrayList.add(xVarB);
        }
        return arrayList;
    }

    public static final dh5 CC(dh5 dh5Var, p69.g gVar) {
        String str = (String) gVar.invoke(dh5Var.JX);
        String str2 = dh5Var.JZ;
        String str3 = str2 != null ? (String) gVar.invoke(str2) : null;
        String str4 = dh5Var.K0;
        return dh5.B38(dh5Var, str, str3, str4 != null ? (String) gVar.invoke(str4) : null, 0, null, 24);
    }

    public static Object CD(dm dmVar, f71.r rVar, g59.m mVar, cb2 cb2Var) {
        Object objJ = cb2Var.CH;
        p51.j.F(objJ);
        if (cb2Var.CJ) {
            mVar = (g59.m) cb2Var.CL;
            rVar = (f71.r) cb2Var.CG;
            dmVar = (dm) cb2Var.CK;
        } else {
            g04.b2 b2Var = dmVar.LH;
            f44.r5 r5Var = new f44.r5(rVar, dmVar, (byte) 24);
            cb2Var.CK = dmVar;
            cb2Var.CG = rVar;
            cb2Var.CL = mVar;
            cb2Var.CJ = true;
            objJ = b2Var.J(r5Var, cb2Var);
            p59.b bVar = p59.b.CF;
            if (objJ == bVar) {
                return bVar;
            }
        }
        Boolean bool = (Boolean) objJ;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        dmVar.F9("hub archive request withdrawn", new g59.b2("version", new Long(rVar.B)), g04.b.BC("why", mVar), new g59.b2("may_have_been_sent", Boolean.valueOf(!zBooleanValue)));
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0051  */
    public static final void D(final c6 c6Var, final p92.b2 b2Var, h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1184139715);
        int iH7 = g51.d.H7(bfVar, b2Var, i, g51.d.F(bfVar, c6Var, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            if (c6Var.C() != 1 || bx.B9(c6Var)) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: f53.cx
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var2 = p51.b2.B;
                        int i24 = i;
                        p92.b2 b2Var3 = b2Var;
                        d08.c6 c6Var2 = c6Var;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).intValue();
                        switch (b44) {
                            case 0:
                                f07.b5.D(c6Var2, b2Var3, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                f07.b5.D(c6Var2, b2Var3, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var2;
                    }
                };
            } else {
                g16.b2 b2VarB = g17.b.B(bfVar);
                cz czVar = new cz(c6Var.B);
                boolean zD = g51.r.D(iH7, 4) | bfVar.N(b2VarB);
                if ((iH7 & 112) != 32) {
                    z = false;
                    if ((iH7 & 64) != 0 && bfVar.N(b2Var)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                p69.g gVar = (p69.g) g51.r.C(bfVar, z | zD, new bg6((Object) c6Var, (Object) b2VarB, (Object) b2Var, (byte) 28));
                d0 d0Var = (d0) l01.b.Q(p70.b8.B(d0.class), g04.b.BP(l01.b.L(p70.b8.B(d0.class)), czVar), null, gVar, bfVar, 4);
                cb.B(g98.d.F.LR, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141030, bfVar), null, false, ((Boolean) d0Var.CL.getValue()).booleanValue(), null, null, null, null, null, null, null, true, null, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(d0Var), new f53.cz(0, d0Var, null, "", "d08f5906c5f9", 0, (byte) 0))), bfVar, 0, 384, 12268);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: f53.cx
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var2 = p51.b2.B;
                    int i24 = i;
                    p92.b2 b2Var3 = b2Var;
                    d08.c6 c6Var2 = c6Var;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b410) {
                        case 0:
                            f07.b5.D(c6Var2, b2Var3, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            f07.b5.D(c6Var2, b2Var3, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var2;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void F(j6.w wVar, long j, n4.bs bsVar, boolean z, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1094799722);
        int iC6 = g51.d.C6(bfVar, z, i, i24, g51.d.BH(bfVar, bsVar, i, i24, g51.d.B4(bfVar, j, i, i24, g51.d.P(bfVar, wVar, i, i24, i))));
        if (g51.d.JC(bfVar, iC6)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 1) != 0) {
                    wVar = j6.s.CF;
                }
                if ((i24 & 2) != 0) {
                    j = k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0);
                }
                if ((i24 & 8) != 0) {
                    z = false;
                }
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            kt.C(z ? "·" : " · ", n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, false, new g0((byte) 2))), j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar, (iC6 << 3) & 896, (iC6 << 15) & 29360128, 131064);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new z4(wVar, j, bsVar, z, i, i24);
        }
    }

    public static final void G(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-564567638);
        if (bfVar.C1(i != 0, i & 1)) {
            j6.m mVar2 = j6.c.CK;
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.q.B8(dn.B2(sVar, 20.0f), 0.0f, 4.0f, 1), e4.z.D(mVar2, false));
            j6.w wVarZ = dn.Z(sVar, 1.0f, 16.0f);
            j93.b3 b3Var = j93.b4.B;
            e4.z.B(d5.t.K(wVarZ, j93.b4.B(bfVar).DG, k3.k.C), bfVar, 0);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cv(i, (byte) 18);
        }
    }

    public static final void H(k8 k8Var, p80.n nVar, h9.m mVar, int i) {
        int i24;
        String strT;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1299028011);
        if (g51.d.J6(bfVar, g51.d.G7(bfVar, nVar, i, g51.d.F(bfVar, k8Var, i, i)))) {
            p80.n nVar2 = k8Var.C;
            if (nVar2 == null) {
                bfVar.CD(1688218009);
                bfVar.Z(false);
                strT = null;
            } else {
                bfVar.CD(1688218010);
                bfVar.CD(-298518978);
                q02.b3 b3VarF = j78.k.BV(bfVar, 0, 1).F();
                boolean zL = bfVar.L(nVar2) | bfVar.L(nVar) | bfVar.L(b3VarF);
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                if (zL || objBV == bsVar) {
                    objBV = Integer.valueOf(q02.t.B(fh.BL(nVar2, b3VarF), fh.BL(nVar, b3VarF)));
                    bfVar.CQ(objBV);
                }
                int iIntValue = ((Number) objBV).intValue();
                if (iIntValue == -1 || iIntValue == 0) {
                    bfVar.CD(886083476);
                    bfVar.Z(false);
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1408d9;
                } else {
                    if (iIntValue != 1) {
                        bfVar.CD(1698873696);
                        strT = f6.CF(nVar2, b3VarF, bfVar, 0);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(886084984);
                        bfVar.Z(false);
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f1408da;
                    }
                    bfVar.Z(false);
                    bfVar.Z(false);
                }
                k55.b2 b2VarCH = f6.CH(bfVar);
                boolean zL2 = bfVar.L(nVar2) | bfVar.L(b3VarF) | bfVar.L(b2VarCH);
                Object objBV2 = bfVar.BV();
                if (zL2 || objBV2 == bsVar) {
                    objBV2 = b2VarCH.C(nVar2, b3VarF);
                    bfVar.CQ(objBV2);
                }
                strT = g35.f.T(i24, new Object[]{(String) objBV2}, bfVar);
                bfVar.Z(false);
                bfVar.Z(false);
            }
            float f = h13.q.B;
            n4.bs bsVarJ = h13.q.J(bfVar);
            e4.m mVar2 = new e4.m(12.0f, true, new f62.bs((byte) 9));
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, n1.x.C(dn.H(sVar, 1.0f), true, (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19))), dc.B(mVar2, j6.c.JX, bfVar, 6));
            g51.h.B(bfVar, dn.K(dn.B2(sVar, 20.0f), d9.B(bsVarJ, bfVar)), e4.z.D(j6.c.CK, false));
            j6.w wVarW = dn.W(sVar, 8.0f);
            j93.b3 b3Var = j93.b4.B;
            e4.z.B(d5.t.K(wVarW, j93.b4.B(bfVar).D4, f3.n.B), bfVar, 0);
            bfVar.Z(true);
            g51.h.B(bfVar, sVar, e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            kt.C(k8Var.B, null, j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVarJ, bfVar, 0, 0, 131066);
            if (strT != null) {
                bfVar.CD(-139317835);
                String str = strT;
                kt.C(str, null, h12.c.L(false, bfVar, 1).D, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jj.G(bsVarJ, bfVar), bfVar, 0, 0, 131066);
                bfVar.Z(false);
            } else {
                bfVar.CD(-139204003);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hm(k8Var, nVar, i, (byte) 4);
        }
    }

    public static final void J(d14.h hVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1816815524);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, hVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            String str = hVar.B;
            if (str == null || p79.x.D1(str)) {
                str = null;
            }
            String str2 = str;
            if (str == null && (str2 = hVar.C) == null) {
                str2 = "";
            }
            String str3 = hVar.C;
            if (str == null) {
                str3 = null;
            }
            d2.D(bVar, str2, p52.v.S(new g90.r(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412c1, bfVar), null, false, false, bVar, 14)), null, str3, 0, false, null, bfVar, (iG7 >> 3) & 14, 232);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f16.db(hVar, bVar, i, (byte) 28);
        }
    }

    public static final void K(String str, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(893745771);
        int iG7 = g51.d.G7(bfVar, dVar, i, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            g51.h.B(bfVar, j6.s.CF, e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            h12.r.G(iG7 & 14, 2, bfVar, null, str);
            h12.r.C((iG7 << 3) & 896, 3, bfVar, dVar, null, false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d81.x(str, dVar, i, (byte) 4);
        }
    }

    public static final void L(String str, p69.b bVar, p69.b bVar2, p69.b bVar3, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1842670025);
        if (g51.d.J8(bfVar, g51.d.CN(bfVar, wVar, i, 0, g51.d.GF(bfVar, bVar3, i, g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i))))))) {
            cc.D(false, i9.k.G(1105443564, new f39.b3(str, (Object) bVar3, (Object) bVar, (Object) wVar, (Object) bVar2, (byte) 1), bfVar), bfVar, 48, 1);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f40.b1(str, bVar, bVar2, bVar3, wVar, i, (byte) 0);
        }
    }

    public static final void M(int i, h9.m mVar, j6.w wVar, p69.j jVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1854833411);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(wVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(jVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = g8.c6.B;
                bfVar.CQ(objBV);
            }
            c7 c7Var = (c7) objBV;
            int iHashCode = Long.hashCode(bfVar.BV);
            i9.j jVarS = bfVar.S();
            j6.w wVarD = j6.b.D(bfVar, wVar);
            m3.h.JN.getClass();
            int i39 = ((((i24 << 3) & 112) | (((i24 >> 3) & 14) | 384)) << 6) & 896;
            bfVar.CJ();
            if (bfVar.BT) {
                bfVar.R(m3.b9.L4);
            } else {
                bfVar.CT();
            }
            h9.j.BW(bfVar, c7Var, m3.g.G);
            h9.j.BW(bfVar, jVarS, m3.g.F);
            h9.j.BW(bfVar, Integer.valueOf(iHashCode), m3.g.H);
            h9.j.BR(bfVar);
            h9.j.BW(bfVar, wVarD, m3.g.D);
            ((i9.d) jVar).invoke(bfVar, Integer.valueOf((i39 >> 6) & 14));
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.b0(wVar, (i9.d) jVar, i, (byte) 11);
        }
    }

    public static final void N(List list, String str, boolean z, fw fwVar, p69.g gVar, p69.g gVar2, boolean z8, h9.m mVar, int i, int i24) {
        j6.w wVarBK;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-937194698);
        if (g51.d.JD(bfVar, g51.d.DN(bfVar, z8, i, i24, g51.d.GP(bfVar, gVar2, i, i24, g51.d.GJ(bfVar, gVar, i, g51.d.BT(bfVar, fwVar, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str, i, g51.d.H4(bfVar, list, i, i))))))))) {
            byte b = 0;
            if ((i24 & 32) != 0) {
                gVar2 = (p69.g) g51.r.C(bfVar, false, new k9(b));
            }
            boolean zIsEmpty = list.isEmpty();
            j6.s sVar = j6.s.CF;
            if (!zIsEmpty) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        bfVar.CD(1299044862);
                        bfVar.Z(false);
                        wVarBK = sVar;
                        break;
                    } else if (p70.q.H(((dh5) it.next()).JX, str)) {
                        bfVar.CD(1299042926);
                        wVarBK = h8.BK(fwVar.C, bfVar);
                        bfVar.Z(false);
                        break;
                    }
                }
            } else {
                bfVar.CD(1299044862);
                bfVar.Z(false);
                wVarBK = sVar;
                break;
            }
            dv.G(dn.H(sVar, 1.0f), null, fwVar.C, false, 0.0f, false, i9.k.G(2000325833, new p8(fwVar, list, str, z8, z, gVar2, gVar, wVarBK), bfVar), bfVar, 1572870, 58);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bc9(list, str, z, fwVar, gVar, gVar2, z8, i, i24);
        }
    }

    public static final void P(final dh5 dh5Var, final List list, final boolean z, final fw fwVar, final p69.b bVar, final p80.n nVar, final lk lkVar, h9.m mVar, final int i, final int i24) {
        p69.j jVar;
        ct ctVarB5;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1174147024);
        int iDM = g51.d.DM(bfVar, lkVar, i, i24, g51.d.GN(bfVar, nVar, i, i24, g51.d.GJ(bfVar, bVar, i, g51.d.BT(bfVar, fwVar, i, g51.d.BC(bfVar, z, i, g51.d.H7(bfVar, list, i, g51.d.F(bfVar, dh5Var, i, i)))))));
        if (g51.d.JD(bfVar, iDM)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 32) != 0) {
                    nVar = k55.p.B(bfVar);
                    iDM &= -458753;
                }
                ctVarB5.F = jVar;
            }
            bfVar.C4();
            if ((i24 & 32) != 0) {
                iDM &= -458753;
            }
            bfVar.B0();
            p51.k kVar = new p51.k(dh5Var, list);
            if (lkVar != null) {
                bfVar.CD(800713050);
                kVar = (p51.k) lkVar.C("task", kVar, (p69.j) g51.r.C(bfVar, false, new h7((byte) 3)), bfVar, ((iDM >> 9) & 7168) | 390);
                if (kVar == null) {
                    bfVar.CD(800839902);
                    fp.BN(bfVar, 0);
                    bfVar.Z(false);
                    bfVar.Z(false);
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b = 1;
                    jVar = new p69.j() { // from class: f19.kb
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            switch (b44) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iC2 = h9.j.C2(i39 | 1);
                                    f07.b5.P(dh5Var, list, z, fwVar, bVar, nVar, lkVar, (h9.m) obj, iC2, i24);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iC3 = h9.j.C2(i39 | 1);
                                    f07.b5.P(dh5Var, list, z, fwVar, bVar, nVar, lkVar, (h9.m) obj, iC3, i24);
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    h0.ct.B4(bfVar, -1221096536, false, false);
                }
                ctVarB5.F = jVar;
            }
            bfVar.CD(-1221097097);
            bfVar.Z(false);
            dh5 dh5Var2 = (dh5) kVar.CF;
            List list2 = (List) kVar.CG;
            g51.h.B(bfVar, e4.q.BB(d5.t.B7(dn.H(j6.s.CF, 1.0f), d5.t.B0(0, bfVar, 0, 1), false, null, false, 14), 0.0f, fwVar.D, 0.0f, fwVar.C, 5), e4.b5.B(new e4.m(h12.c.H, true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 0));
            h12.r.C(384, 3, bfVar, i9.k.G(347617512, new ln((Object) dh5Var2, z, (byte) 8), bfVar), null, false);
            K(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1408cc, bfVar), i9.k.G(956250767, new fs(dh5Var2, bVar, (byte) 10), bfVar), bfVar, 48);
            String str = dh5Var2.K0;
            if (str == null) {
                bfVar.CD(1966889462);
                bfVar.Z(false);
            } else {
                bfVar.CD(1966889463);
                K(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1409b1, bfVar), i9.k.G(394273823, new d51.bx(str, (byte) 21), bfVar), bfVar, 48);
                bfVar.Z(false);
            }
            if (list2.isEmpty()) {
                bfVar.CD(1967671004);
                bfVar.Z(false);
            } else {
                bfVar.CD(1967284682);
                K(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1408cd, bfVar), i9.k.G(-435223318, new fs(list2, nVar, (byte) 11), bfVar), bfVar, 48);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 0;
            jVar = new p69.j() { // from class: f19.kb
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            f07.b5.P(dh5Var, list, z, fwVar, bVar, nVar, lkVar, (h9.m) obj, iC2, i24);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            f07.b5.P(dh5Var, list, z, fwVar, bVar, nVar, lkVar, (h9.m) obj, iC3, i24);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void Q(dh5 dh5Var, boolean z, fw fwVar, p69.b bVar, p80.n nVar, lk lkVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(394187110);
        int iD5 = g51.d.D5(bfVar, lkVar, i, 0, g51.d.GJ(bfVar, nVar, i, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, fwVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, dh5Var, i, i))))));
        if (g51.d.J5(bfVar, iD5)) {
            bfVar.CD(856698751);
            List<dm3> list = dh5Var.K2;
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            for (dm3 dm3Var : list) {
                int iX = fn.X(dm3Var.JX);
                int i24 = R.string._0_resource_name_obfuscated_res_0x7f1408c8;
                if (iX != 0) {
                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1408d6;
                    if (iX != 1) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f1408cb;
                        if (iX != 2) {
                            i24 = R.string._0_resource_name_obfuscated_res_0x7f1408d4;
                            if (iX != 3) {
                                i24 = R.string._0_resource_name_obfuscated_res_0x7f1408d2;
                                if (iX != 4) {
                                    i24 = R.string._0_resource_name_obfuscated_res_0x7f1408d3;
                                    if (iX != 5) {
                                        i24 = R.string._0_resource_name_obfuscated_res_0x7f1408dd;
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList.add(new k8(dm3Var.JZ, g35.f.S(i24, bfVar)));
            }
            bfVar.Z(false);
            int i39 = iD5 << 3;
            P(dh5Var, arrayList, z, fwVar, bVar, nVar, lkVar, bfVar, (i39 & 3670016) | (iD5 & 14) | (i39 & 896) | (i39 & 7168) | (57344 & i39) | (458752 & i39), 0);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f19.bf(dh5Var, z, fwVar, bVar, nVar, lkVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    public static final void R(dh5 dh5Var, boolean z, boolean z8, p69.b bVar, j6.w wVar, h9.m mVar, int i, int i24) {
        int i39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-216878482);
        int iCN = g51.d.CN(bfVar, wVar, i, i24, g51.d.GF(bfVar, bVar, i, g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, dh5Var, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            if ((i24 & 16) != 0) {
                wVar = j6.s.CF;
            }
            String strDS = dh5Var.JZ;
            int i100 = dh5Var.K1;
            if (strDS == null) {
                bfVar.CD(2033182942);
                strDS = b02.DS(new dm4(dh5Var.JX), null, bfVar, 2);
            } else {
                bfVar.CD(2033182446);
            }
            bfVar.Z(false);
            if (i100 != 0) {
                int iX = fn.X(i100);
                i39 = 2;
                if (iX != 1) {
                    i39 = 3;
                    if (iX != 2) {
                        i39 = 1;
                    }
                }
            } else {
                i39 = 1;
            }
            if (i100 == 0) {
                i100 = 1;
            }
            int iX2 = fn.X(i100);
            int i101 = R.string._0_resource_name_obfuscated_res_0x7f14269e;
            if (iX2 != 0) {
                i101 = R.string._0_resource_name_obfuscated_res_0x7f14269d;
                if (iX2 != 1) {
                    i101 = R.string._0_resource_name_obfuscated_res_0x7f14269c;
                    if (iX2 != 2) {
                        i101 = R.string._0_resource_name_obfuscated_res_0x7f1408d8;
                    }
                }
            }
            h04.d.G(strDS, i39, z8, wVar, 0, null, g35.f.S(i101, bfVar), z, bVar, bfVar, ((iCN << 15) & 234881024) | (iCN & 896) | ((iCN >> 3) & 7168) | ((iCN << 18) & 29360128), 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new jn(dh5Var, z, z8, bVar, wVar, i, i24);
        }
    }

    public static final boolean S() {
        long J = j4.s.K().J();
        f75.q qVar = j4.s.C;
        j4.l lVar = (j4.l) qVar.Z();
        if (lVar != null) {
            qVar.BX(null);
        }
        try {
            long J2 = j4.s.K().J();
            if (lVar != null) {
                qVar.BX(lVar);
            }
            return J != J2 && J == j4.s.K().J();
        } catch (Throwable th) {
            if (lVar != null) {
                j4.s.C.BX(lVar);
            }
            throw th;
        }
    }

    public static final void T() {
        l60.f.BJ(21, "The cache is closed");
        throw null;
    }

    public static final boolean V(dm dmVar, long j) {
        f71.r rVar = dmVar.P1;
        return rVar != null && rVar.B == j && ((Number) dmVar.K1.invoke()).longValue() < rVar.C;
    }

    public static final long W(dm dmVar, Long l) {
        f71.r rVar = dmVar.P1;
        if (rVar == null) {
            return 0L;
        }
        long j = rVar.B;
        if (l == null || j != l.longValue()) {
            rVar = null;
        }
        if (rVar == null) {
            return 0L;
        }
        dmVar.P1 = new f71.r(rVar.B, rVar.C, true);
        return rVar.C - ((Number) dmVar.K1.invoke()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x004f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004a -> B:17:0x004d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x002d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object X(p90.bd r6, p69.b r7, long r8, java.lang.Object r10, d68.jv r11) {
        /*
            java.lang.Object r3 = r11.CM
            boolean r0 = r11.CJ
            if (r0 == 0) goto L16
            long r8 = r11.CG
            java.lang.Object r10 = r11.CH
            java.lang.Object r7 = r11.CL
            p69.b r7 = (p69.b) r7
            java.lang.Object r6 = r11.CK
            p90.bd r6 = (p90.bd) r6
            p51.j.F(r3)     // Catch: java.util.concurrent.CancellationException -> L50
            goto L4d
        L16:
            p51.j.F(r3)
        L19:
            java.lang.Object r0 = r7.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            long r0 = r8 - r0
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L2d
            r0 = 0
            return r0
        L2d:
            r2 = 1000(0x3e8, double:4.94E-321)
            long r4 = java.lang.Math.min(r0, r2)     // Catch: java.util.concurrent.CancellationException -> L50
            d51.b7 r3 = new d51.b7     // Catch: java.util.concurrent.CancellationException -> L50
            r0 = 5
            r3.<init>(r6, r0)     // Catch: java.util.concurrent.CancellationException -> L50
            r11.CK = r6     // Catch: java.util.concurrent.CancellationException -> L50
            r11.CL = r7     // Catch: java.util.concurrent.CancellationException -> L50
            r11.CH = r10     // Catch: java.util.concurrent.CancellationException -> L50
            r11.CG = r8     // Catch: java.util.concurrent.CancellationException -> L50
            r0 = 1
            r11.CJ = r0     // Catch: java.util.concurrent.CancellationException -> L50
            java.lang.Object r3 = p90.b9.C1(r4, r3, r11)     // Catch: java.util.concurrent.CancellationException -> L50
            p59.b r0 = p59.b.CF
            if (r3 != r0) goto L4d
            return r0
        L4d:
            if (r3 == 0) goto L19
            return r3
        L50:
            p58.k r11 = r11.getContext()
            p90.b9.X(r11)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: f07.b5.X(p90.bd, p69.b, long, java.lang.Object, d68.jv):java.lang.Object");
    }

    public static final Object Z(p90.bd bdVar, p69.b bVar, long j, Object obj, p58.f fVar) {
        return X(bdVar, bVar, j, obj, new jv(fVar, (byte) 5));
    }
}
