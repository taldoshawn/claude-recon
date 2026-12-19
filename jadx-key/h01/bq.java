package h01;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import c70.pr;
import d2.c5;
import d2.fn;
import d37.hs;
import d50.dt;
import d54.ss;
import d55.g0;
import d55.gn;
import d72.lg;
import d72.n4;
import d72.nh;
import d89.jp;
import d98.v0;
import e00.kc;
import e4.d3;
import e4.dc;
import e4.dn;
import e50.c4;
import f19.f7;
import f36.mw;
import f36.s5;
import f36.x6;
import f41.f1;
import f44.mp;
import f44.n7;
import f53.cd;
import g86.ds;
import g90.d2;
import g90.dm;
import g90.fq;
import g90.gt;
import h0.f5;
import h0.k0;
import h0.kt;
import h14.fc;
import h34.cm;
import h34.hl;
import h35.c9;
import h40.cc;
import h40.cf;
import h48.fv;
import h48.g4;
import h75.j3;
import h9.c6;
import h9.ct;
import i05.cl;
import i13.c8;
import i13.cj;
import i13.cr;
import i75.cv;
import i75.cw;
import i82.d9;
import j77.fg;
import j93.cp;
import j93.cq;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import k32.c2;
import k51.cx;
import k51.jh;
import k56.j0;
import k56.j1;
import k84.gp;
import k84.hp;
import m1.c7;
import m4.cz;
import m90.kq;
import m90.l2;
import okhttp3.OkHttpClient;
import org.chromium.net.R;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: loaded from: classes5.dex */
public abstract class bq {
    public static volatile i9.d B;

    public static final void B(i74.z zVar, g3.w wVar, boolean z, i74.bj bjVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(782890796);
        if (g51.d.JC(bfVar, g51.d.BT(bfVar, bjVar, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, wVar, i, g51.d.G5(bfVar, zVar, i, i)))))) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV;
            h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, false, new n4(b2Var, (byte) 5)));
            String strBQ = h02.bn.BQ(z, bfVar);
            j6.s sVar = j6.s.CF;
            j6.w wVarH = dn.H(sVar, 1.0f);
            e4.m mVar2 = new e4.m(24.0f, true, new f62.bs((byte) 9));
            j6.k kVar = j6.c.K1;
            g51.h.B(bfVar, wVarH, e4.b5.B(mVar2, kVar, bfVar, 6));
            String str = zVar.K0.D;
            j93.b3 b3Var = j93.b4.B;
            kt.C(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.D, bfVar, 0, 0, 131070);
            g51.h.B(bfVar, sVar, e4.b5.B(new e4.m(6.0f, true, new f62.bs((byte) 9)), kVar, bfVar, 6));
            j93.b4.B.getClass();
            k0.B(dn.H(sVar, 1.0f), j93.b3.L, j93.b4.B(bfVar).B.BK(), 0L, 0.0f, d5.t.B(0.0f, j93.b4.B(bfVar).DJ), i9.k.G(690421875, new i55.f(zVar, b2Var, strBQ, wVar), bfVar), bfVar, 12582918, 56);
            if (strBQ != null) {
                bfVar.CD(-414318726);
                h02.bn.M(48, 0, bfVar, e4.q.B8(sVar, 16.0f, 0.0f, 2), strBQ);
                bfVar.Z(false);
            } else {
                bfVar.CD(-414211094);
                bfVar.Z(false);
            }
            bfVar.Z(true);
            if (bjVar != null) {
                bfVar.CD(-1699804175);
                B0(bjVar.B, bjVar.C, bjVar.D, bjVar.F, bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1699451488);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h93.c1((Object) zVar, (Object) wVar, z, (Object) bjVar, i, (byte) 8);
        }
    }

    public static final void B0(String str, boolean z, boolean z8, p69.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(101235838);
        int iGF = g51.d.GF(bfVar, gVar, i, g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            e4.b6 b6VarB = e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, sVar, b6VarB);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a77, bfVar);
            j93.b3 b3Var = j93.b4.B;
            kt.C(strS, n1.x.B(e4.q.BB(sVar, 0.0f, 0.0f, 0.0f, 16.0f, 7), (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19))), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j93.b4.D(bfVar).W.B.P, bfVar, 0, 0, 131068);
            bz.B1(str, z, gVar, dn.H(sVar, 1.0f), z8, bfVar, (iGF & 14) | 3072 | (iGF & 112) | ((iGF >> 3) & 896) | ((iGF << 6) & 57344), 32);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i74.t(str, z, z8, gVar, i, (byte) 0);
        }
    }

    public static final void B1(String str, List list, Map map, String str2, p69.g gVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-813795957);
        int iHB = g51.d.HB(bfVar, map, i, g51.d.H7(bfVar, list, i, g51.d.F(bfVar, str, i, i)));
        if ((i & 3072) == 0) {
            iHB |= bfVar.L(str2 != null ? new c2(str2) : null) ? 2048 : 1024;
        }
        if (g51.d.J5(bfVar, g51.d.GM(bfVar, bVar, i, g51.d.GJ(bfVar, gVar, i, iHB)))) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1415ea, bfVar);
            byte b = 1;
            fq.B(0, null, bfVar, 1);
            gt.B(bfVar, 0);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            h11.b1.C(null, strS, i9.k.G(1118781456, new h88.b8(strS, b), bfVar), i9.k.G(-695011247, new v0(c6Var, (byte) 15), bfVar), null, null, 0, h12.c.G(bfVar), 0L, false, null, 0.0f, null, i9.k.G(-1005754043, new g0((Object) str, (Object) list, (Object) bVar, (Object) map, (Object) c6Var, (Object) str2, (Object) gVar, (byte) 23), bfVar), bfVar, 3456, 3072, 8049);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new mw(str, (Object) list, (Object) map, (Object) str2, (p51.d) gVar, (p51.d) bVar, i, (byte) 21);
        }
    }

    public static final String B2(h43.h hVar) {
        String str = hVar.H;
        if (str != null) {
            return str;
        }
        p99.d.Q("Required value was null.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    public static final ArrayList B3(Context context) {
        List<ActivityManager.AppTask> appTasks;
        ActivityManager.RecentTaskInfo taskInfo;
        boolean z;
        boolean z8;
        String className;
        String className2;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
            ArrayList arrayList = new ArrayList(p52.b3.B5(appTasks, 10));
            Iterator<T> it = appTasks.iterator();
            while (it.hasNext()) {
                try {
                    taskInfo = ((ActivityManager.AppTask) it.next()).getTaskInfo();
                } catch (IllegalArgumentException unused) {
                    taskInfo = null;
                }
                if (taskInfo != null) {
                    int iG = g28.c.G(taskInfo);
                    int i = taskInfo.numActivities;
                    ComponentName componentName = taskInfo.topActivity;
                    if (componentName != null && (className2 = componentName.getClassName()) != null) {
                        z = p79.b5.C5(className2, "com.plaid.", false);
                    }
                    ComponentName componentName2 = taskInfo.baseActivity;
                    if (componentName2 == null || (className = componentName2.getClassName()) == null) {
                        z8 = false;
                    } else {
                        z8 = true;
                        if (!p79.b5.C5(className, "com.plaid.", false)) {
                            z8 = false;
                        }
                    }
                    arrayList.add(new i52.b(iG, i, z, z8));
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0054  */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    public static final cw B4(cw cwVar, f80.m mVar) {
        boolean z;
        boolean z8;
        HashSet hashSet = (HashSet) mVar.CL;
        cv cvVar = cwVar.B;
        Set set = cwVar.C;
        if (set == null) {
            set = p52.bc_.CF;
        }
        cv cvVarBP = BP(cvVar, mVar, p52.bs.B8(set, cwVar.D));
        ArrayList arrayList = (ArrayList) mVar.CK;
        HashSet hashSet2 = new HashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hashSet2.add(((e81.b9) obj).HC());
        }
        Set set2 = cwVar.C;
        Set setB6 = set2 != null ? p52.bs.B6(set2, hashSet2) : null;
        Set setB7 = p52.bs.B6(cwVar.D, hashSet2);
        if (!cwVar.F) {
            z = hashSet.contains(d21.bn.CF);
        }
        if (!cwVar.G) {
            z8 = hashSet.isEmpty() ? false : true;
        }
        return new cw(cvVarBP, setB6, setB7, z, z8, (List) mVar.CH, cvVarBP.B.size());
    }

    public static final List B5(o6.d dVar, int i, int i24) {
        int iBX = dVar.BX(3.0f);
        int i39 = i - iBX;
        if (i39 < 0) {
            i39 = 0;
        }
        int i100 = i24 - iBX;
        if (i100 < 0) {
            i100 = 0;
        }
        int iD = i39 - p72.c.D(i39 * 0.4f);
        int i101 = i100 / 2;
        int i102 = iD + iBX;
        int i103 = i39 + iBX;
        return p52.v.T(new o6.n(0, 0, iD, i24), new o6.n(i102, 0, i103, i101), new o6.n(i102, i101 + iBX, i103, i100 + iBX));
    }

    public static final d02.f B6() {
        String strG = g14.j.G();
        String strValueOf = String.valueOf(26121151);
        String strF = g14.j.F();
        String languageTag = Locale.getDefault().toLanguageTag();
        languageTag.getClass();
        return new d02.f(strG, strValueOf, strF, languageTag);
    }

    public static h17.c B7(h9.m mVar) {
        j93.b3 b3Var = j93.b4.B;
        return new h17.c(j93.b4.B(mVar).B.DC(), j93.b4.B(mVar).D7, 0L, 48.0f, g98.l.CK);
    }

    public static final String B8(String str) {
        if (str.length() >= 32) {
            if (str.length() % 2 != 1) {
                for (int i = 0; i < str.length(); i++) {
                    if (l2.V(str.charAt(i), 16) != null) {
                    }
                }
                String lowerCase = p79.x.F8(str, 32).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                ArrayList arrayListFP = p79.x.FP(lowerCase, 2, 2, true);
                String strB9 = B9(arrayListFP, 0, 4, true);
                String strB10 = B9(arrayListFP, 4, 6, true);
                String strB11 = B9(arrayListFP, 6, 8, true);
                return d98.fq.N(fn.P(strB9, "-", strB10, "-", strB11), "-", B9(arrayListFP, 8, 10, false), "-", B9(arrayListFP, 10, 16, false));
            }
        }
        return null;
    }

    public static final String B9(ArrayList arrayList, int i, int i24, boolean z) {
        List listSubList = arrayList.subList(i, i24);
        List bpVar = listSubList;
        if (z) {
            bpVar = new p52.bp(listSubList, (byte) 0);
        }
        return p52.b2.C9(bpVar, "", null, null, null, 62);
    }

    public static final Map BB(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        Object next = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i = ((i63.bl) next).D;
                do {
                    Object next2 = it.next();
                    int i24 = ((i63.bl) next2).D;
                    if (i > i24) {
                        i = i24;
                        next = next2;
                    }
                } while (it.hasNext());
            }
        }
        i63.bl blVar = (i63.bl) next;
        if (blVar == null || blVar.D <= 0 || blVar.C <= 0) {
            return p52.bb.CF;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i39 = 0;
        while (i39 < size) {
            Object obj = arrayList.get(i39);
            i39++;
            i63.bl blVar2 = (i63.bl) obj;
            if (blVar2 != blVar) {
                long j = (blVar.C * ((long) blVar2.D)) / ((long) blVar.D);
                int iC = p72.c.C(((j - blVar2.C) * 100.0d) / j);
                if (iC >= 1) {
                    String strB9 = fg.B9(blVar2.C, 6, blVar2.F, h04.h.C3(), null);
                    String strBF = null;
                    if (strB9 != null) {
                        if (!strB9.equals(blVar2.G)) {
                            strB9 = null;
                        }
                        if (strB9 != null) {
                            strBF = BF(j, blVar2.F, null);
                        }
                    }
                    linkedHashMap.put(blVar2.B, new i63.bm(strBF, iC));
                }
            }
        }
        return p52.bl.B5(linkedHashMap);
    }

    public static final i22.bf BC(g16.b2 b2Var, mp mpVar, f47.bp bpVar, f1 f1Var) {
        i13.b6 b6Var = (i13.b6) b2Var.J(i13.b6.class, null);
        if (b6Var != null) {
            if (!((Boolean) mpVar.invoke(b6Var)).booleanValue()) {
                b6Var = null;
            }
            if (b6Var != null) {
                h93.c0 c0Var = new h93.c0(mpVar, b6Var, (byte) 29);
                i13.b7 b7Var = (i13.b7) bpVar.invoke();
                p51.p pVarD = p51.j.D(f1Var);
                g16.v vVar = c8.B;
                return c8.C(b2Var, new i13.q(pVarD), new h85.bw((Object) c0Var, b2Var.G(i20.bm.class, null), b2Var.G(cr.class, null), (byte) 25), b7Var.B, c8.B((cj) b2Var.G(cj.class, null), (i17.b0) b2Var.J(i17.b0.class, null), b7Var), b6Var);
            }
        }
        return (i22.bf) f1Var.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    public static String BD(String str, String str2) {
        Integer numValueOf;
        String strSubstring;
        if (!p79.x.D1(str)) {
            String strN = ss.N("\"", str2, "\"");
            int i = 0;
            while (true) {
                int iCX = p79.x.CX(str, strN, i, false, 4);
                if (iCX < 0) {
                    break;
                }
                i = iCX + 1;
                int length = iCX + strN.length();
                while (length < str.length() && l2.B4(str.charAt(length))) {
                    length++;
                }
                if (length >= str.length() || str.charAt(length) != ':') {
                    numValueOf = null;
                } else {
                    do {
                        length++;
                        if (length >= str.length()) {
                            break;
                        }
                    } while (l2.B4(str.charAt(length)));
                    if (length >= str.length() || str.charAt(length) != '\"') {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(length + 1);
                    }
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    int i24 = iIntValue;
                    while (true) {
                        if (i24 >= str.length()) {
                            strSubstring = str.substring(iIntValue);
                            break;
                        }
                        char cCharAt = str.charAt(i24);
                        if (cCharAt == '\"') {
                            strSubstring = str.substring(iIntValue, i24);
                            break;
                        }
                        if (cCharAt == '\\') {
                            strSubstring = null;
                            if (i24 + 1 >= str.length()) {
                                break;
                            }
                            i24 += 2;
                        } else {
                            i24++;
                        }
                    }
                    if (strSubstring != null) {
                        return !p79.x.CG(strSubstring, '\\') ? strSubstring : p79.b5.C1(p79.b5.C1(p79.b5.C1(p79.b5.C1(p79.b5.C1(p79.b5.C1(p79.b5.C1(strSubstring, "\\\\", WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, false), "\\n", "\n", false), "\\t", "\t", false), "\\r", "\r", false), "\\\"", "\"", false), "\\/", "/", false), WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "\\", false);
                    }
                }
            }
        }
        return null;
    }

    public static final String BF(long j, String str, String str2) {
        String strB9 = fg.B9(j, 6, str, h04.h.C3(), null);
        if (strB9 == null) {
            return str2;
        }
        if (str2 != null && !strB9.equals(str2)) {
            return str2;
        }
        if (j % 1000000 != 0) {
            return str2 == null ? strB9 : str2;
        }
        return fg.B9(j, 6, str, h04.h.C3(), 0);
    }

    public static final double BG(p76.g gVar, double d) {
        if (((Number) gVar.G()).doubleValue() > ((Number) gVar.B6()).doubleValue()) {
            return (d - ((Number) gVar.B6()).doubleValue()) / (((Number) gVar.G()).doubleValue() - ((Number) gVar.B6()).doubleValue());
        }
        return 0.5d;
    }

    public static final ArrayList BH(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof e81.b7) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((e81.b7) obj2).CF);
        }
        return arrayList2;
    }

    public static final List BJ(i42.b1 b1Var) {
        i42.bb bbVar;
        List list;
        i42.r rVar = (i42.r) p52.b2.C3((List) b1Var.K);
        if (rVar == null) {
            return (List) b1Var.K;
        }
        if (p70.q.H(rVar.C, "java.lang") && (bbVar = rVar.G) != null && (list = bbVar.B) != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (p70.q.H(((i42.n) it.next()).B, "com.android.internal.os.RuntimeInit$MethodAndArgsCaller")) {
                    return (List) b1Var.K;
                }
            }
        }
        return new p52.bp((List) b1Var.K, (byte) 0);
    }

    public static p69.j BK() {
        i9.d dVar = B;
        if (dVar != null) {
            return dVar;
        }
        i9.d dVar2 = new i9.d(251500002, new fv((byte) 8), false);
        B = dVar2;
        return dVar2;
    }

    public static final String BL(int i) {
        int iX = fn.X(i);
        if (iX == 0) {
            return "UncaughtExceptionHandler";
        }
        if (iX == 1) {
            return "chained";
        }
        if (iX == 2) {
            return "suppressed";
        }
        if (iX == 3) {
            return "AppExitInfo";
        }
        if (iX != 4) {
            return iX != 5 ? "signalhandler" : "Tombstone";
        }
        return "ANR";
    }

    public static final boolean BM(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = ((h26.c) it.next()).G;
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((h26.d) it2.next()).B38()));
            }
            p52.b7.BB(arrayList, arrayList2);
        }
        List listDC = p52.b2.DC(arrayList);
        Iterable iterableX = p76.v.X(1, listDC.size());
        if ((iterableX instanceof Collection) && ((Collection) iterableX).isEmpty()) {
            return false;
        }
        Iterator it3 = iterableX.iterator();
        while (((p76.m) it3).CH) {
            int iNextInt = ((p52.bh) it3).nextInt();
            if (((Number) listDC.get(iNextInt)).longValue() == ((Number) listDC.get(iNextInt - 1)).longValue()) {
                return true;
            }
        }
        return false;
    }

    public static final void BN(g60.c cVar, i42.s sVar) {
        cVar.H("{");
        int iX = fn.X(sVar.B);
        int i = 1;
        if (iX != 0) {
            i = 2;
            if (iX != 1) {
                i = 4;
                if (iX != 2) {
                    i = 8;
                }
            }
        }
        f93.h.B8(cVar, "type", Integer.valueOf(i));
        f93.h.B8(cVar, "address", sVar.C);
        f93.h.B8(cVar, "package_name", sVar.D);
        f93.h.B8(cVar, "class_name", sVar.F);
        f93.h.B8(cVar, "thread_id", sVar.G);
        cVar.H("}");
    }

    public static final cv BP(cv cvVar, f80.m mVar, LinkedHashSet linkedHashSet) {
        e81.b9 b9Var;
        ArrayList arrayListCZ = (ArrayList) mVar.CK;
        Set set = linkedHashSet;
        if (cvVar != null) {
            if (linkedHashSet == null) {
                set = p52.bc_.CF;
            }
            ArrayList arrayList = new ArrayList();
            int size = arrayListCZ.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListCZ.get(i);
                i++;
                if (set.contains(((e81.b9) obj).HC())) {
                    arrayList.add(obj);
                }
            }
            int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
            if (iB7 < 16) {
                iB7 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
            int size2 = arrayList.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj2 = arrayList.get(i24);
                i24++;
                linkedHashMap.put(((e81.b9) obj2).HC(), obj2);
            }
            List list = cvVar.B;
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(((e81.b9) it.next()).HC());
            }
            List<e81.b9> list2 = cvVar.B;
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
            for (e81.b9 b9Var2 : list2) {
                if (set.contains(b9Var2.HC()) && (b9Var = (e81.b9) linkedHashMap.get(b9Var2.HC())) != null) {
                    b9Var2 = b9Var;
                }
                arrayList2.add(b9Var2);
            }
            ArrayList arrayList3 = new ArrayList();
            int size3 = arrayListCZ.size();
            int i39 = 0;
            while (i39 < size3) {
                Object obj3 = arrayListCZ.get(i39);
                i39++;
                if (!hashSet.contains(((e81.b9) obj3).HC())) {
                    arrayList3.add(obj3);
                }
            }
            arrayListCZ = p52.b2.CZ(arrayList2, arrayList3);
        }
        return new cv(p52.b2.DD(arrayListCZ, new i75.bt((byte) 1)), (String) mVar.CG);
    }

    public static final k42.t BQ(d9 d9Var) {
        int iX = fn.X(d9Var.JX);
        int i = R.plurals._0_resource_name_obfuscated_res_0x7f120164;
        if (iX != 0) {
            i = R.plurals._0_resource_name_obfuscated_res_0x7f120169;
            if (iX != 1) {
                i = R.plurals._0_resource_name_obfuscated_res_0x7f120166;
                if (iX != 2) {
                    i = R.plurals._0_resource_name_obfuscated_res_0x7f120168;
                    if (iX != 3) {
                        i = R.plurals._0_resource_name_obfuscated_res_0x7f12016a;
                    }
                }
            }
        }
        int i24 = d9Var.JZ;
        d27.d dVar = d9Var.K0;
        return com.anthropic.claude.ui.components.error.b.B(i, i24, dVar != null ? com.anthropic.claude.ui.components.error.b.H(dVar) : null);
    }

    public static final boolean BR(Long l, long j) {
        return l == null || j <= l.longValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    public static final void BS(i42.b1 b1Var) {
        String str;
        String str2;
        i42.r rVar = (i42.r) p52.b2.C3((List) b1Var.K);
        if (rVar != null) {
            b10.l lVar = rVar.M;
            if (lVar != null) {
                switch ((String) lVar.CH) {
                    case "SIGBUS":
                        str2 = "BusError";
                        break;
                    case "SIGFPE":
                        str2 = "FloatingPointException";
                        break;
                    case "SIGILL":
                        str2 = "IllegalInstruction";
                        break;
                    case "SIGABRT":
                        str2 = "Abort";
                        break;
                    case "SIGSEGV":
                        str2 = "Segfault";
                        break;
                    case "SIGTRAP":
                        str2 = "Trap";
                        break;
                    default:
                        str2 = null;
                        break;
                }
                rVar.H = str2;
            }
            if (rVar.B == null) {
                int i = rVar.D;
                if (i == 4 || i == 5) {
                    rVar.B = "ApplicationNotResponding";
                    rVar.C = "io.sentry.android.core";
                    if (i == 4) {
                        i42.bb bbVar = rVar.G;
                        List list = bbVar != null ? bbVar.B : null;
                        if (list == null) {
                            list = p52.b9.CF;
                        }
                        boolean zH = p70.q.H((Boolean) b1Var.T, Boolean.TRUE);
                        List listDQ = p79.x.DQ("java.lang java.util android.app android.os.Handler android.os.Looper android.view android.widget com.android.internal com.google.android kotlin", new char[]{' '}, 0, 6);
                        if (list.isEmpty()) {
                            str = "system-frames-only-anr";
                        } else {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    i42.n nVar = (i42.n) it.next();
                                    if (!p70.q.H(nVar.G, Boolean.TRUE)) {
                                        String str3 = nVar.B;
                                        if (str3 != null) {
                                            if (!listDQ.isEmpty()) {
                                                Iterator it2 = listDQ.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        if (p79.b5.C5(str3, (String) it2.next(), false)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    str = "{{ default }}";
                                } else {
                                    str = "system-frames-only-anr";
                                }
                            }
                        }
                        b1Var.M = p52.v.T(str, zH ? "foreground-anr" : "background-anr");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x028e  */
    public static final void BT(g60.c cVar, i42.b1 b1Var) {
        boolean z;
        cVar.B(0L, 3);
        int i = cVar.D;
        if (!((Map) b1Var.Q).isEmpty()) {
            cVar.M((Map) b1Var.Q);
        }
        int i24 = cVar.D - i;
        if (i24 >= 16777216) {
            p99.d.Q("Check failed.");
            return;
        }
        i3.b.CC(i24, i - 3, cVar.C, 3);
        cVar.B(0L, 3);
        int i39 = cVar.D;
        if (!((Collection) b1Var.R).isEmpty()) {
            Collection<i42.q> collection = (Collection) b1Var.R;
            HashSet hashSet = new HashSet();
            for (i42.q qVar : collection) {
                String str = qVar.B;
                Long l = qVar.D;
                String strB8 = B8(str);
                if (l != null || (strB8 != null && hashSet.add(strB8))) {
                    p51.k kVar = new p51.k("type", "elf");
                    String str2 = qVar.B;
                    String strB9 = B8(str2);
                    if (strB9 == null) {
                        strB9 = str2;
                    }
                    Map mapBC = p52.bk.BC(kVar, new p51.k("debug_id", strB9.concat("")), new p51.k("code_id", str2), new p51.k("code_file", qVar.C), new p51.k("debug_file", null), new p51.k("image_addr", l != null ? "0x".concat(kq.BK(l.longValue(), 16)) : null), new p51.k("image_size", qVar.F));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : mapBC.entrySet()) {
                        if (entry.getValue() != null) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    cVar.M(linkedHashMap);
                    cVar.H(",");
                }
            }
        }
        int i100 = cVar.D - i39;
        if (i100 >= 16777216) {
            p99.d.Q("Check failed.");
            return;
        }
        i3.b.CC(i100, i39 - 3, cVar.C, 3);
        cVar.H("{");
        f93.h.B8(cVar, "level", f93.h.BP((g59.z) b1Var.G));
        f93.h.B8(cVar, "platform", b1Var.C ? "native" : "java");
        f93.h.B8(cVar, "fingerprint", (List) b1Var.M);
        String str3 = (String) b1Var.H;
        if (str3 != null) {
            f93.h.BX(cVar, "message");
            cVar.H("{");
            f93.h.B8(cVar, "formatted", str3);
            cVar.H("}");
        }
        if (!((Map) b1Var.P).isEmpty()) {
            f93.h.B8(cVar, "extra", (Map) b1Var.P);
        }
        if (!((List) b1Var.K).isEmpty()) {
            f93.h.BX(cVar, "exception");
            cVar.H("{");
            f93.h.BX(cVar, "values");
            List listBJ = BJ(b1Var);
            cVar.H("[");
            for (Object obj : listBJ) {
                f93.h.B2(cVar);
                i42.r rVar = (i42.r) obj;
                boolean z8 = b1Var.C;
                cVar.H("{");
                f93.h.B8(cVar, "type", rVar.B);
                f93.h.B8(cVar, "value", rVar.J);
                f93.h.B8(cVar, "module", rVar.C);
                f93.h.B8(cVar, "thread_id", rVar.F);
                BZ(cVar, rVar.G, z8);
                int i101 = rVar.D;
                if (i101 != 0) {
                    f93.h.BX(cVar, "mechanism");
                    cVar.H("{");
                    f93.h.B8(cVar, "type", BL(i101));
                    if (i101 == 1 || i101 == 6 || i101 == 7) {
                        f93.h.B8(cVar, "handled", Boolean.FALSE);
                    }
                    b10.l lVar = rVar.M;
                    if (lVar != null) {
                        f93.h.BX(cVar, "meta");
                        cVar.H("{");
                        f93.h.BX(cVar, "signal");
                        cVar.H("{");
                        f93.h.B8(cVar, "number", Integer.valueOf(lVar.CG));
                        f93.h.B8(cVar, "name", (String) lVar.CH);
                        f93.h.B8(cVar, "code", (Integer) lVar.CJ);
                        f93.h.B8(cVar, "code_name", (String) lVar.CK);
                        cVar.H("}");
                        cVar.H("}");
                    }
                    f93.h.B8(cVar, "exception_id", rVar.K);
                    f93.h.B8(cVar, "parent_id", rVar.L);
                    if (rVar.M != null) {
                        f93.h.B8(cVar, "synthetic", Boolean.TRUE);
                    }
                    cVar.H("}");
                }
                cVar.H("}");
            }
            cVar.H("]");
            cVar.H("}");
        }
        if (((List) b1Var.L).isEmpty()) {
            return;
        }
        List<i42.b2> list = (List) b1Var.L;
        boolean z10 = b1Var.C;
        int i102 = cVar.D;
        f93.h.BX(cVar, "threads");
        cVar.H("{\"values\":[");
        for (i42.b2 b2Var : list) {
            boolean zH = p70.q.H(b2Var.G, Boolean.TRUE);
            if (zH || cVar.D - i102 < 679936) {
                f93.h.B2(cVar);
                if (!zH) {
                    z = cVar.D - i102 < 614400;
                }
                cVar.H("{");
                f93.h.B8(cVar, "id", Long.valueOf(b2Var.B));
                f93.h.B8(cVar, "name", b2Var.C);
                f93.h.B8(cVar, "state", b2Var.F);
                f93.h.B8(cVar, "crashed", b2Var.G);
                f93.h.B8(cVar, "current", b2Var.H);
                f93.h.B8(cVar, "main", b2Var.J);
                if (z) {
                    BZ(cVar, b2Var.D, z10);
                }
                HashMap map = b2Var.K;
                if (map != null) {
                    f93.h.BX(cVar, "held_locks");
                    cVar.H("{");
                    for (Map.Entry entry2 : map.entrySet()) {
                        String str4 = (String) entry2.getKey();
                        i42.s sVar = (i42.s) entry2.getValue();
                        f93.h.B2(cVar);
                        cVar.L(str4, cVar.B);
                        cVar.H(":");
                        BN(cVar, sVar);
                    }
                    cVar.H("}");
                }
                cVar.H("}");
            }
        }
        cVar.H("]}");
    }

    public static g51.n BV() {
        return g51.p.B(h83.cr.class);
    }

    public static g51.n BW() {
        return g51.p.B(i03.f.class);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    public static final String BX(String str) {
        char lowerCase;
        ArrayList arrayList = new ArrayList(str.length());
        int iB = 0;
        while (iB < str.length()) {
            char cCharAt = str.charAt(iB);
            if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && ('0' > cCharAt || cCharAt >= ':'))) {
                lowerCase = '_';
                if (cCharAt == '-') {
                    lowerCase = Character.toLowerCase(cCharAt);
                }
            } else {
                lowerCase = Character.toLowerCase(cCharAt);
            }
            iB = z7.d.B(lowerCase, arrayList, iB, 1);
        }
        List listDQ = p79.x.DQ(p52.b2.C9(arrayList, "", null, null, null, 62), new char[]{'_'}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listDQ) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String strC9 = p52.b2.C9(arrayList2, "_", null, null, null, 62);
        if (strC9.length() != 0) {
            return strC9;
        }
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        return lowerCase2;
    }

    public static final void BZ(g60.c cVar, i42.bb bbVar, boolean z) {
        String strB8;
        if (bbVar == null) {
            return;
        }
        List list = bbVar.B;
        List listCZ = list;
        if (list.size() > 500) {
            listCZ = p52.b2.CZ(p52.b2.DJ(list, 100), p52.b2.DK(list, 400));
        }
        f93.h.BX(cVar, "stacktrace");
        cVar.H("{");
        f93.h.BX(cVar, "frames");
        cVar.H("[");
        for (Object obj : listCZ) {
            f93.h.B2(cVar);
            i42.n nVar = (i42.n) obj;
            cVar.H("{");
            f93.h.B8(cVar, "filename", nVar.D);
            f93.h.B8(cVar, "function", nVar.C);
            f93.h.B8(cVar, "module", nVar.B);
            if (nVar.F >= 0) {
                f93.h.BX(cVar, "lineno");
                cVar.G(nVar.F);
            }
            f93.h.B8(cVar, "in_app", nVar.G);
            f93.h.B8(cVar, "package", nVar.K);
            f93.h.B8(cVar, "native", nVar.H);
            if (nVar.M || (nVar.L != null && !z)) {
                f93.h.B8(cVar, "platform", "native");
            }
            f93.h.B8(cVar, "image_addr", nVar.Q);
            f93.h.B8(cVar, "instruction_addr", nVar.L);
            String str = nVar.P;
            if (str != null && (strB8 = B8(str)) != null) {
                f93.h.B8(cVar, "addr_mode", "rel:".concat(strB8));
            }
            i42.s sVar = nVar.J;
            if (sVar != null) {
                f93.h.BX(cVar, "lock");
                BN(cVar, sVar);
            }
            cVar.H("}");
        }
        cVar.H("]");
        if (bbVar.C) {
            f93.h.B8(cVar, "snapshot", Boolean.TRUE);
        }
        i42.n nVar2 = (i42.n) p52.b2.C3(list);
        if (nVar2 != null && nVar2.N) {
            f93.h.B8(cVar, "instruction_addr_adjustment", "none");
        }
        cVar.H("}");
    }

    public static final void C(p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1153439966);
        int iG5 = g51.d.G5(bfVar, bVar, i, i);
        if (g51.d.J9(bfVar, iG5)) {
            d2.C(bVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140026, bfVar), null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140025, bfVar), false, null, null, 0, null, null, false, null, null, i9.k.G(1060589609, new x6(bVar, (byte) 11), bfVar), bfVar, iG5 & 14, 3072, 8180);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new g45.t(bVar, false, i, (byte) 15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [p69.g] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [p52.b9] */
    public static final cw C0(List list, d21.bb bbVar, int i, p69.g gVar) {
        ?? arrayList;
        f80.m mVar = new f80.m(bbVar);
        HashSet hashSet = (HashSet) mVar.CL;
        cv cvVar = new cv(list, null);
        if (list.isEmpty() || (hashSet.isEmpty() && (!((ArrayList) mVar.CK).isEmpty() || ((String) mVar.CG) == null))) {
            cvVar = null;
        }
        if (cvVar != null) {
            HashSet hashSet2 = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                hashSet2.add(((e81.b9) it.next()).HC());
            }
            return cw.B38(B4(new cw(cvVar, hashSet2, null, false, false, null, 0, 124), mVar), null, i, 63);
        }
        cv cvVarBP = BP(null, mVar, null);
        HashSet hashSet3 = (HashSet) mVar.CJ;
        if (hashSet3.contains(d21.bn.CH) || hashSet3.contains(d21.bn.CK)) {
            List list2 = cvVarBP.B;
            HashSet hashSet4 = new HashSet();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                hashSet4.add(((e81.b9) it2.next()).HC());
            }
            arrayList = new ArrayList();
            for (Object obj : list) {
                e81.b9 b9Var = (e81.b9) obj;
                if ((b9Var instanceof e81.bc_) || ((b9Var instanceof e81.b7) && ((e81.b7) b9Var).CF.T != null)) {
                    if (!hashSet4.contains(b9Var.HC()) && (!(b9Var instanceof e81.b7) || ((Boolean) gVar.invoke(b9Var)).booleanValue())) {
                        arrayList.add(obj);
                    }
                }
            }
        } else {
            arrayList = p52.b9.CF;
        }
        cv cvVar2 = cvVarBP;
        if (!arrayList.isEmpty()) {
            cvVar2 = new cv(p52.b2.DD(p52.b2.CZ(cvVarBP.B, arrayList), new i75.bt((byte) 2)), cvVarBP.C);
        }
        HashSet hashSet5 = new HashSet();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            hashSet5.add(((e81.b9) it3.next()).HC());
        }
        boolean zContains = hashSet.contains(d21.bn.CF);
        boolean z = !hashSet.isEmpty();
        List list3 = (List) mVar.CH;
        if (arrayList.isEmpty()) {
            i = cvVarBP.B.size();
        }
        return new cw(cvVar2, null, hashSet5, zContains, z, list3, i, 2);
    }

    public static final h46.q C1(e81.b9 b9Var) {
        if (b9Var instanceof e81.b7) {
            e81.b7 b7Var = (e81.b7) b9Var;
            c84.m mVar = b7Var.CF;
            return new h46.q(new h46.r(mVar.B), mVar.F, b7Var.CH);
        }
        e81.bc_ bc_Var = (e81.bc_) b9Var;
        h46.t tVar = new h46.t(bc_Var.JX);
        String str = bc_Var.K0;
        if (str == null) {
            str = "";
        }
        return new h46.q(tVar, str, bc_Var.K6);
    }

    public static boolean C2() {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        gp gpVarB = hp.B();
        Integer numD = hp.D(gpVarB != null ? gpVarB.C : null);
        return (numD != null ? numD.intValue() : 0) >= 120;
    }

    public static final void D(f3.d dVar, j6.w wVar, i9.d dVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(724098284);
        int i24 = 0;
        int iGB = g51.d.GB(bfVar, dVar2, i, g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, dVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            f3.g gVar = new f3.g(2.0f);
            j6.w wVarK = dn.K(dn.H(wVar, 1.0f), 224.0f);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h07.p.B;
                bfVar.CQ(objBV);
            }
            g51.h.B(bfVar, wVarK, (c7) objBV);
            Object lVar = new f3.l(dVar, gVar, gVar, dVar);
            byte b = 1;
            e74.x xVar = new e74.x(i24, b);
            j6.s sVar = j6.s.CF;
            int i39 = ((iGB << 3) & 7168) | 6;
            dVar2.X5(0, lVar, n1.x.C(sVar, false, xVar), bfVar, Integer.valueOf(i39));
            dVar2.X5(1, new f3.l(gVar, dVar, gVar, gVar), n1.x.C(sVar, false, new e74.x(b, b)), bfVar, Integer.valueOf(i39));
            dVar2.X5(2, new f3.l(gVar, gVar, dVar, gVar), n1.x.C(sVar, false, new e74.x(2, b)), bfVar, Integer.valueOf(i39));
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h06.h((Object) dVar, wVar, (Object) dVar2, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    public static final void F(j6.w wVar, boolean z, p69.b bVar, h9.m mVar, int i) {
        boolean z8;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1946008819);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.G7(bfVar, bVar, i, g51.d.G(bfVar, z, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            if (z) {
                bfVar.CD(-1803696768);
                z8 = !k67.bc_.S(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-80023723);
                bfVar.Z(false);
                z8 = false;
            }
            boolean zBooleanValue = ((Boolean) bfVar.Q(cz.B)).booleanValue();
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                if (zBooleanValue) {
                    z10 = z8;
                }
                objBV = d37.b5.G(z10, bfVar);
            }
            c6 c6Var = (c6) objBV;
            h9.j.L(bfVar, Boolean.valueOf(z8), (p69.j) g51.r.C(bfVar, bfVar.M(z8) | bfVar.M(zBooleanValue), new jp(z8, zBooleanValue, c6Var, (byte) 1)));
            k26.b4.J(((iBN << 3) & 7168) | 196608, 16, c5.H(d3.h.B7(150, 0, cp.Q, 2), 0.01f), j93.b1.K, bfVar, wVar, null, i9.k.G(-500522432, new f53.h(bVar, (byte) 3), bfVar), ((Boolean) c6Var.getValue()).booleanValue());
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dt(z, bVar, wVar, i, (byte) 14);
        }
    }

    public static final void G(String str, j6.w wVar, boolean z, p69.j jVar, h9.m mVar, int i, int i24) {
        float fB;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1244754457);
        int iGH = g51.d.GH(bfVar, jVar, i, i24, g51.d.BP(bfVar, z, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iGH)) {
            if ((i24 & 8) != 0) {
                jVar = null;
            }
            if (jVar != null) {
                bfVar.CD(-2086835350);
                d3 d3Var = z.B;
                fB = z.B(g86.b6.H.C(bfVar));
                bfVar.Z(false);
            } else {
                bfVar.CD(-2086833541);
                bfVar.Z(false);
                fB = 18.0f;
            }
            g51.h.B(bfVar, e4.q.BB(wVar, 0.0f, z ? 24.0f : 16.0f, fB, 0.0f, 9), dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
            j93.b3 b3Var = j93.b4.B;
            R(str, new e4.cj(1.0f, true), j93.b4.B(bfVar).B.BQ(), j93.b4.D(bfVar).W.B.N, new d3(z.F, 8.0f, 6.0f, 8.0f), bfVar, iGH & 14, 0);
            if (jVar == null) {
                bfVar.CD(65503100);
                bfVar.Z(false);
            } else {
                bfVar.CD(1941775653);
                h0.ct.B1((iGH >> 9) & 14, jVar, bfVar, false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bp(str, wVar, z, jVar, i, i24, (byte) 0);
        }
    }

    public static final void H(j6.w wVar, int i, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1223132288);
        if (g51.d.J9(bfVar, g51.d.P(bfVar, wVar, i, i24, i))) {
            if ((i24 & 1) != 0) {
                wVar = j6.s.CF;
            }
            j6.w wVarBB = e4.q.BB(wVar, 0.0f, 16.0f, 0.0f, 0.0f, 13);
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.N;
            float f = z.F;
            bk.K(wVarBB, bsVar, new d3(f, 8.0f, f, 8.0f), 0.0f, bfVar, 0, 8);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.bt((byte) 17, i, i24, wVar);
        }
    }

    public static final void J(List list, p69.g gVar, i74.z zVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1661237701);
        int iGB = g51.d.GB(bfVar, zVar, i, g51.d.G7(bfVar, gVar, i, g51.d.H4(bfVar, list, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            j6.s sVar = j6.s.CF;
            j6.w wVarBB = e4.q.BB(dn.H(sVar, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
            g51.h.B(bfVar, d2.r.W(sVar, null, 3), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            if (zVar == null) {
                bfVar.CD(-1237434917);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    i74.z zVar2 = (i74.z) it.next();
                    Z(zVar2, false, (p69.b) g51.r.C(bfVar, g51.r.D(iGB, 32) | bfVar.N(zVar2), new i54.bl(gVar, zVar2, (byte) 21)), wVarBB, true, bfVar, 27696);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-1237027670);
                Z(zVar, true, (p69.b) g51.r.C(bfVar, false, new i63.b1((byte) 5)), wVarBB, false, bfVar, ((iGB >> 6) & 14) | 28080);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i63.c((Object) list, (Object) gVar, (Object) zVar, i, (byte) 7);
        }
    }

    public static final void K(d54.q qVar, boolean z, j6.w wVar, p69.b bVar, j6.w wVar2, h9.m mVar, int i) {
        long jD1;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(824066541);
        int iCN = g51.d.CN(bfVar, wVar2, i, 0, g51.d.GF(bfVar, bVar, i, g51.d.BB(bfVar, wVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, qVar, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            g51.h.B(bfVar, k51.b4.B1(n1.x.C(wVar2, false, (p69.g) g51.r.C(bfVar, g51.r.D(iCN, 4), new cl((Object) qVar, (byte) 22))).TS(wVar), z, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1427fe, bfVar), 0.0f, bVar, bfVar, 28), dc.B(e4.q.B, j6.c.JZ, bfVar, 48));
            if (z) {
                bfVar.CD(-1063174210);
                j93.b3 b3Var = j93.b4.B;
                jD1 = j93.b4.B(bfVar).B.BQ();
            } else {
                bfVar.CD(-1063172995);
                j93.b3 b3Var2 = j93.b4.B;
                jD1 = j93.b4.B(bfVar).B.D1();
            }
            bfVar.Z(false);
            String string = qVar.N().toString();
            bfVar.CD(1401492084);
            bfVar.Z(false);
            kt.C(string, j6.s.CF, jD1, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bfVar, 0, 0, 262136);
            g98.j.D(g98.d.F.BM, null, null, g98.l.CH, jD1, bfVar, 3120, 4);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cd((Object) qVar, z, (Object) wVar, (Object) bVar, (Object) wVar2, i, (byte) 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0042  */
    public static final void L(int i, h9.m mVar, j6.w wVar, List list, p69.g gVar) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1876705069);
        int iBN = g51.d.BN(bfVar, wVar, i, 4, g51.d.G7(bfVar, gVar, i, g51.d.H4(bfVar, list, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            Class cls = null;
            g3.w wVarL = g3.l.L(null, 0L, bfVar, 0, 3);
            String string = wVarL.G().CH.toString();
            g30.d dVarB8 = f07.b5.B8(bfVar);
            if ((iBN & 14) != 4) {
                z = false;
                if ((iBN & 8) != 0 && bfVar.L(list)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean zL = z | bfVar.L(dVarB8);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                i54.bq bqVar = new i54.bq(1, dVarB8, cls, "", "58e9ec93b168", 1, (byte) 4);
                Collator collator = Collator.getInstance(dVarB8.B);
                collator.getClass();
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    i55.b bVar = (i55.b) it.next();
                    arrayList.add(new i55.c(bVar, (String) bqVar.invoke(bVar.C)));
                }
                objBV = p52.b2.DD(arrayList, new i55.d(collator, (byte) 0));
                bfVar.CQ(objBV);
            }
            List list2 = (List) objBV;
            boolean zL2 = bfVar.L(list2) | bfVar.L(string);
            Object objBV2 = bfVar.BV();
            if (zL2 || objBV2 == bsVar) {
                p51.f fVar = j93.bm.B;
                String string2 = p79.x.FG(string).toString();
                ArrayList arrayList2 = new ArrayList(string2.length());
                int iB = 0;
                while (iB < string2.length()) {
                    char cCharAt = string2.charAt(iB);
                    if (cCharAt == 65291) {
                        cCharAt = '+';
                    } else {
                        Integer numT = l2.T(cCharAt);
                        if (numT != null) {
                            cCharAt = l2.Q(numT.intValue());
                        }
                    }
                    iB = z7.d.B(cCharAt, arrayList2, iB, 1);
                }
                String strBB = j78.bj.BB(p52.b2.C9(arrayList2, "", null, null, null, 62));
                if (strBB.length() != 0) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (true) {
                        list2 = arrayList3;
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        i55.c cVar = (i55.c) next;
                        if (p79.x.CF(cVar.B38(), strBB, false) || p79.x.CF(cVar.K0, strBB, true) || p79.x.CF(cVar.JX.C, strBB, true)) {
                            arrayList3.add(next);
                        }
                    }
                }
                bfVar.CQ(list2);
                objBV2 = list2;
            }
            List list3 = (List) objBV2;
            if (((i55.c) p52.b2.C3(list3)) != null) {
                p51.f fVar2 = j93.bm.B;
            }
            e6.b8 b8VarB = e6.bc_.B(0, 0, bfVar, 0, 3);
            h9.j.P(wVarL, b8VarB, (p69.j) g51.r.C(bfVar, bfVar.L(wVarL) | bfVar.L(b8VarB), new f7(wVarL, b8VarB, (byte) 1)), bfVar);
            h9.b7 b7Var = h0.bw.B;
            j93.b3 b3Var = j93.b4.B;
            h9.j.C(e8.l.L(j93.b4.B(bfVar).B.DR(), b7Var), i9.k.G(-1124764269, new i55.f(gVar, wVarL, b8VarB, list3), bfVar), bfVar, 56);
            wVar = j6.s.CF;
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new s5(list, gVar, wVar, i, (byte) 2);
        }
    }

    public static final void M(i55.c cVar, boolean z, p69.b bVar, h9.m mVar, int i) {
        j6.w wVarK;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1727098416);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.H4(bfVar, cVar, i, i))))) {
            j6.l lVar = j6.c.JZ;
            e4.m mVar2 = new e4.m(12.0f, true, new f62.bs((byte) 9));
            j6.s sVar = j6.s.CF;
            k3.bw bwVar = k3.k.C;
            j6.w wVarD = cx.D(sVar, bwVar, null, false, false, bfVar, 54, 14);
            if (z) {
                bfVar.CD(1884212224);
                j93.b3 b3Var = j93.b4.B;
                wVarK = d5.t.K(sVar, j93.b4.B(bfVar).B.C5(), bwVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1884213912);
                bfVar.Z(false);
                wVarK = sVar;
            }
            g51.h.B(bfVar, dn.H(e4.q.B6(dn.M(k56.cr.N(wVarD.TS(wVarK), false, null, null, null, bVar, 15), ((Boolean) bfVar.Q(cq.B)).booleanValue() ? 32.0f : 48.0f, 0.0f, 2), 8.0f), 1.0f), dc.B(mVar2, lVar, bfVar, 54));
            bfVar.CD(675499803);
            kt.C(bm.BH(cVar.JX.C), n1.x.B(sVar, (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19))), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bfVar, 0, 0, 262140);
            bfVar.Z(false);
            e4.h.B(new e4.cj(1.0f, true), e4.q.J, null, null, 0, 0, i9.k.G(-1491017927, new i50.bg(cVar, (byte) 4), bfVar), bfVar, 1572912, 60);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h98.r((Object) cVar, z, (Object) bVar, i, (byte) 3);
        }
    }

    public static final void N(d54.q qVar, boolean z, p69.g gVar, p69.g gVar2, i9.d dVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1303731360);
        int iGJ = g51.d.GJ(bfVar, dVar, i, g51.d.GH(bfVar, gVar2, i, i24, g51.d.GD(bfVar, gVar, i, i24, g51.d.B6(bfVar, z, i, i24, g51.d.F(bfVar, qVar, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            if ((i24 & 2) != 0) {
                z = true;
            }
            if ((i24 & 4) != 0) {
                gVar = (p69.g) g51.r.C(bfVar, false, new i52.b9((byte) 25));
            }
            if ((i24 & 8) != 0) {
                gVar2 = (p69.g) g51.r.C(bfVar, false, new i52.b9((byte) 27));
            }
            c6 c6Var = (c6) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, false, new i06.n((byte) 22)), bfVar, 48);
            jh jhVarB = k51.b4.BJ(bfVar).B(bfVar, 0);
            dVar.invoke(i9.k.G(-1905833723, new h13.v((Object) jhVarB, (Object) qVar, z, (Object) gVar, (Object) c6Var, (byte) 7), bfVar), bfVar, Integer.valueOf(((iGJ >> 9) & 112) | 6));
            if (((Boolean) c6Var.getValue()).booleanValue() && z) {
                bfVar.CD(72599496);
                d2.P((p69.b) g51.r.C(bfVar, bfVar.L(c6Var) | g51.r.D(iGJ, 2048) | bfVar.L(jhVarB), new i46.bm(gVar2, jhVarB, c6Var, (byte) 13)), null, i9.k.G(-1304732300, new i55.f((byte) 1, (Object) qVar, (Object) c6Var, (Object) jhVarB, (p51.d) gVar2), bfVar), bfVar, 384, 2);
                bfVar.Z(false);
            } else {
                bfVar.CD(73178018);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e29.c1((Object) qVar, z, (p51.d) gVar, (Object) gVar2, (Object) dVar, i, i24, (byte) 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0070  */
    public static final void P(p69.j jVar, p69.b bVar, i74.w wVar, j6.w wVar2, i74.r rVar, c68.b1 b1Var, k61.b8 b8Var, h9.m mVar, int i) {
        boolean z;
        int i24;
        i74.r rVar2 = rVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-606364795);
        int iDH = g51.d.DH(bfVar, b8Var, i, 112, g51.d.HN(bfVar, b1Var, i, 112, g51.d.CH(bfVar, rVar2, i, 112, g51.d.C5(bfVar, wVar2, i, 112, g51.d.HB(bfVar, wVar, i, g51.d.G7(bfVar, bVar, i, g51.d.G5(bfVar, jVar, i, i)))))));
        if (g51.d.JD(bfVar, iDH)) {
            bfVar.C6();
            int i39 = 0;
            if ((i & 1) == 0 || bfVar.BC()) {
                int i100 = iDH >> 6;
                g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
                if (((i100 & 14) ^ 6) <= 4 || !bfVar.N(wVar)) {
                    z = (i100 & 6) == 4;
                }
                rVar2 = (i74.r) l01.b.Q(p70.b8.B(i74.r.class), l01.b.L(p70.b8.B(i74.r.class)), null, (p69.g) g51.r.C(bfVar, bfVar.N(b2Var) | z, new i54.bn((Object) wVar, (Object) b2Var, (byte) 14)), bfVar, 4);
                b1Var = (c68.b1) g17.b.C(c68.b1.class, bfVar);
                b8Var = k61.b9.B(bfVar);
                i24 = (-4186113) & iDH;
            } else {
                bfVar.C4();
                i24 = (-4186113) & iDH;
            }
            bfVar.B0();
            c68.b1 b1Var2 = b1Var;
            l01.b.D((p69.g) g51.r.C(bfVar, bfVar.N(b1Var2), new d51.cq(b1Var2, (byte) 21)), bfVar, 0);
            k61.b8 b8Var2 = b8Var;
            i3.b.K(rVar2.JX, (p69.j) g51.r.C(bfVar, bfVar.L(b8Var2) | g51.r.D(i24, 4), new g80.m((Object) b8Var2, (Object) jVar, (byte) 11)), bfVar, 0);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.F(bfVar);
            }
            h0.jh jhVar = (h0.jh) objBV;
            f89.p.D(rVar2.JZ, jhVar, bfVar, 48);
            i62.cq cqVar = null;
            if (rVar2.NZ().ordinal() != 0) {
                cqVar = new i62.cq(0, rVar2, null, "", "84fc406be508", i39, (byte) 13);
            }
            l01.b.B(cqVar != null, (p69.b) g51.r.C(bfVar, bfVar.L(cqVar), new h94.bh((p69.b) cqVar, (byte) 9)), bfVar, 0);
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, bfVar.L(rVar2) | g51.r.D(i24, 32), new i54.bl(rVar2, bVar, (byte) 22));
            boolean zP = k67.bc_.P(bfVar);
            h11.b1.C(null, null, i9.k.G(1725238752, new d56.bq(cqVar, bVar2, wVar2), bfVar), i9.k.G(-1796686593, new hs(zP, (Object) rVar2, (byte) 28), bfVar), i9.k.G(-1023644642, new d51.cd(jhVar, (byte) 24), bfVar), null, 0, 0L, 0L, false, null, 0.0f, null, i9.k.G(-358026357, new n7((Object) rVar2, (Object) wVar2, zP, (byte) 14), bfVar), bfVar, 28032, 3072, 8163);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i02.f(jVar, bVar, wVar, wVar2, rVar2, b1Var, b8Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e3  */
    public static final void Q(e81.bc_ bc_Var, boolean z, p69.b bVar, p69.b bVar2, j6.w wVar, n4.l lVar, p69.k kVar, h48.b5 b5Var, p69.g gVar, p69.g gVar2, p69.g gVar3, boolean z8, boolean z10, d23.p pVar, j1 j1Var, h9.m mVar, int i, int i24, int i39) {
        boolean z11;
        p69.b bVar3;
        p69.b bVar4;
        String strQ;
        String strQ2;
        Iterable iterableBV;
        p69.b bVar5;
        int i100;
        Object obj = bc_Var.K9;
        boolean z12 = bc_Var.K3;
        boolean z13 = bc_Var.K4;
        String str = bc_Var.K0;
        boolean z14 = bc_Var.K6;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1208535971);
        int iH3 = g51.d.H3(bfVar, gVar2, i, i39, g51.d.H0(bfVar, gVar, i, i39, g51.d.F4(bfVar, b5Var, i, i39, g51.d.GS(bfVar, kVar, i, i39, g51.d.D5(bfVar, lVar, i, i39, g51.d.CN(bfVar, wVar, i, i39, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, bc_Var, i, i))))))))));
        int i101 = i24;
        if ((i24 & 6) == 0) {
            i101 = i24 | (bfVar.N(gVar3) ? 4 : 2);
        }
        int i102 = i39 & 2048;
        if (i102 != 0) {
            i101 |= 48;
        } else if ((i24 & 48) == 0) {
            i101 |= bfVar.M(z8) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            if ((i39 & 4096) == 0) {
                i100 = bfVar.M(z10) ? 256 : 128;
            }
            i101 |= i100;
        }
        int i103 = i39 & 8192;
        if (i103 != 0) {
            i101 |= 3072;
        } else if ((i24 & 3072) == 0) {
            i101 |= bfVar.L(pVar) ? 2048 : 1024;
        }
        int i104 = i39 & 16384;
        if (i104 != 0) {
            i101 |= 24576;
        } else if ((i24 & 24576) == 0) {
            i101 |= (32768 & i24) == 0 ? bfVar.L(j1Var) : bfVar.N(j1Var) ? 16384 : 8192;
        }
        if ((iH3 & 306783379) == 306783378) {
            z11 = (i101 & 9363) != 9362;
        }
        if (bfVar.C1(z11, iH3 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i39 & 32) != 0) {
                    lVar = null;
                }
                if ((i39 & 64) != 0) {
                    kVar = null;
                }
                if ((i39 & 128) != 0) {
                    b5Var = null;
                }
                if ((i39 & 512) != 0) {
                    gVar2 = null;
                }
                if (i102 != 0) {
                    z8 = false;
                }
                if ((i39 & 4096) != 0) {
                    i101 &= -897;
                    z10 = z;
                }
                if (i103 != 0) {
                    pVar = null;
                }
                if (i104 != 0) {
                    j1Var = null;
                }
            } else {
                bfVar.C4();
                if ((i39 & 4096) != 0) {
                    i101 &= -897;
                }
            }
            bfVar.B0();
            h48.b5 b5VarF = h48.bf.F(b5Var, bfVar);
            byte b = 1;
            p69.b bVar6 = (p69.b) g51.r.C(bfVar, g51.r.D(i101, 4) | g51.r.D(iH3, 2052), new c4(gVar3, bc_Var, bVar2, (byte) 1));
            e50.bc_ bc_VarG = e50.bf.G(bc_Var.JZ, gVar, bfVar, (iH3 >> 21) & 112);
            if (bc_VarG == null) {
                bfVar.CD(1216968014);
                bfVar.Z(false);
                bVar3 = null;
            } else {
                bfVar.CD(1216968015);
                bVar3 = (p69.b) g51.r.C(bfVar, g51.r.D(i101, 4) | bfVar.L(bc_VarG), new e50.c5(gVar3, bc_VarG, b));
                bfVar.Z(false);
            }
            e50.b9 b9VarF = e50.bf.F(bc_Var, gVar2, bfVar, (iH3 & 14) | ((iH3 >> 24) & 112));
            if (b9VarF == null) {
                bfVar.CD(1217144590);
                bfVar.Z(false);
                bVar4 = null;
            } else {
                bfVar.CD(1217144591);
                bVar4 = (p69.b) g51.r.C(bfVar, g51.r.D(i101, 4) | bfVar.L(b9VarF), new e50.c6(gVar3, b9VarF, b));
                bfVar.Z(false);
            }
            if (z14) {
                strQ = d37.b5.Q(bfVar, -1761848373, R.string._0_resource_name_obfuscated_res_0x7f14149a, bfVar, false);
            } else {
                bfVar.CD(1217325568);
                bfVar.Z(false);
                strQ = null;
            }
            boolean zF = g4.F(z14, bfVar, 0);
            if (str == null) {
                strQ2 = d37.b5.Q(bfVar, -1761843798, R.string._0_resource_name_obfuscated_res_0x7f141303, bfVar, false);
            } else {
                bfVar.CD(-1761844325);
                bfVar.Z(false);
                strQ2 = str;
            }
            String strC7 = d73.p.C7(bc_Var, strQ2, bfVar);
            if (z13) {
                bfVar.CD(-1761833102);
                iterableBV = nh.BV(z12, bVar6, bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1761830264);
                bfVar.Z(false);
                iterableBV = p52.b9.CF;
            }
            List listC = e50.bf.C(bVar3, bVar4, bfVar);
            Object objQ = bfVar.Q(e50.bt.B);
            if ((bc_VarG == null && b9VarF == null) || z10) {
                objQ = null;
            }
            e50.bs bsVar = (e50.bs) objQ;
            boolean zL = bfVar.L(bsVar) | bfVar.L(obj) | bfVar.L(iterableBV) | bfVar.L(listC);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = p52.b2.CZ(p52.b2.CZ(p52.v.V(bsVar != null ? (n1.k) bsVar.B.invoke(obj, new h40.t((byte) 28)) : null), iterableBV), listC);
                bfVar.CQ(objBV);
            }
            List list = (List) objBV;
            g51.h.B(bfVar, j6.s.CF, e4.z.D(j6.c.CF, false));
            boolean z15 = bc_Var.K3;
            if (!z13 && bc_VarG == null && b9VarF == null) {
                bfVar.CD(-363805126);
                bfVar.Z(false);
                bVar5 = null;
            } else {
                bfVar.CD(-363846789);
                bVar5 = (p69.b) g51.r.C(bfVar, bfVar.L(b5VarF), new h48.n(b5VarF, (byte) 15));
                bfVar.Z(false);
            }
            h48.bf.D(z, bVar, wVar, null, bVar5, null, j1Var, (p69.b) g51.r.C(bfVar, bfVar.L(b5VarF), new h48.n(b5VarF, (byte) 16)), (p69.b) g51.r.C(bfVar, bfVar.L(bc_VarG) | bfVar.L(b9VarF), new cc(bc_VarG, b9VarF, (byte) 10)), null, list, new h48.b4(strC7, strQ), z15, 0, i9.k.G(-675831528, new e52.dc(z8, bc_Var, pVar, zF, strQ, strC7, strQ2, lVar, kVar), bfVar), bfVar, ((iH3 >> 3) & 126) | ((iH3 >> 6) & 896) | ((i101 << 6) & 3670016), 24576, 8744);
            boolean z16 = bfVar.Q(g4.B) != null;
            Object objValueOf = Boolean.valueOf(z12);
            if (!z16) {
                objValueOf = null;
            }
            bfVar.C8(265390922, objValueOf);
            j0.B(j1Var, i9.k.G(-1419905786, new gn((Object) bc_VarG, (Object) b9VarF, (Object) bc_Var, (Object) b5VarF, (Object) bVar3, (Object) bVar6, (Object) bVar4, (byte) 21), bfVar), bfVar, ((i101 >> 12) & 14) | 48);
            bfVar.Z(false);
            if (bc_VarG == null) {
                bfVar.CD(-361750694);
            } else {
                bfVar.CD(265425287);
                bc_VarG.B(str, bfVar, 0);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k21.c5(bc_Var, z, bVar, bVar2, wVar, lVar, kVar, b5Var, gVar, gVar2, gVar3, z8, z10, pVar, j1Var, i, i24, i39);
        }
    }

    public static final void R(String str, j6.w wVar, long j, n4.bs bsVar, e4.cz czVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-188789477);
        int iCN = g51.d.CN(bfVar, czVar, i, i24, g51.d.C0(bfVar, bsVar, i, i24, g51.d.BG(bfVar, j, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 2) != 0) {
                    wVar = j6.s.CF;
                }
                if ((i24 & 4) != 0) {
                    j93.b3 b3Var = j93.b4.B;
                    j = j93.b4.B(bfVar).Z;
                    iCN &= -897;
                }
                if ((i24 & 8) != 0) {
                    d3 d3Var = bn.B;
                    bsVar = j93.b4.D(bfVar).W.B.P;
                    iCN &= -7169;
                }
                if ((i24 & 16) != 0) {
                    czVar = bn.B;
                }
            } else {
                bfVar.C4();
                if ((i24 & 4) != 0) {
                    iCN &= -897;
                }
                if ((i24 & 8) != 0) {
                    iCN &= -7169;
                }
            }
            bfVar.B0();
            long j30 = j;
            n4.bs bsVar2 = bsVar;
            kt.C(str, dn.BB(e4.q.B5(n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, false, new f5((byte) 24))), czVar), j6.c.K1, 2), j30, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar2, bfVar, iCN & 910, (iCN << 12) & 29360128, 131064);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new kc(str, wVar, j, bsVar, czVar, i, i24);
        }
    }

    public static final void S(j6.w wVar, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1060268385);
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.G5(bfVar, bVar, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1425d7, bfVar);
            i9.d dVar = bv.C;
            if (dVar == null) {
                dVar = new i9.d(1843013007, new h14.hp((byte) 22), false);
                bv.C = dVar;
            }
            h04.d.B(strS, dVar, i9.k.G(2024746256, new f53.h(bVar, (byte) 8), bfVar), wVar, bfVar, ((iB5 << 6) & 7168) | 432);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dm(bVar, wVar, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public static final void T(final String str, final h39.h hVar, final hl hlVar, final pr prVar, final float f, final j6.w wVar, final e4.cz czVar, p69.g gVar, final c9 c9Var, final h39.bh bhVar, h9.m mVar, final int i, final int i24, final int i39) {
        boolean z;
        OkHttpClient okHttpClient;
        p69.g gVar2 = gVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-492156381);
        int iH7 = g51.d.H7(bfVar, hVar, i, g51.d.F(bfVar, str, i, i));
        if ((i & 384) == 0) {
            iH7 |= bfVar.J(hlVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            iH7 |= bfVar.J(prVar.ordinal()) ? 2048 : 1024;
        }
        int iG3 = g51.d.G3(bfVar, bhVar, i, i39, g51.d.J0(bfVar, c9Var, i, i39, g51.d.GW(bfVar, gVar, i, i39, g51.d.DM(bfVar, czVar, i, i39, g51.d.D5(bfVar, wVar, i, i39, g51.d.C7(bfVar, f, i, iH7))))));
        int i100 = i24 | 6;
        if ((306783379 & iG3) == 306783378) {
            z = (i100 & 3) != 2;
        }
        if (bfVar.C1(z, iG3 & 1)) {
            if ((i39 & 128) != 0) {
                gVar2 = (p69.g) g51.r.C(bfVar, false, new cm((byte) 25));
            }
            if (hVar instanceof h39.f) {
                bfVar.CD(-515864421);
                okHttpClient = (OkHttpClient) g17.b.C(OkHttpClient.class, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1188101274);
                bfVar.Z(false);
                okHttpClient = null;
            }
            bb.L(str, hVar.getKey(), hlVar, prVar, wVar, f, czVar, gVar2, c9Var, bhVar, null, null, i9.k.G(-1882756184, new h29.bl((Object) hVar, (Object) hlVar, (Object) okHttpClient, (byte) 3), bfVar), bfVar, (iG3 & 1879048192) | (iG3 & 8078) | ((iG3 >> 3) & 57344) | ((iG3 << 3) & 458752) | (3670016 & iG3) | (29360128 & iG3) | 134217728 | (234881024 & iG3), (i100 & 14) | 3072);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final p69.g gVar3 = gVar2;
            ctVarB5.F = new p69.j() { // from class: h39.bt
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    h01.bq.T(str, hVar, hlVar, prVar, f, wVar, czVar, gVar3, c9Var, bhVar, (h9.m) obj, iC2, iC3, i39);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    public static final void V(String str, String str2, boolean z, p69.b bVar, p69.b bVar2, j6.w wVar, String str3, h0.jh jhVar, Long l, h35.c1 c1Var, h35.c2 c2Var, g92.t tVar, h35.bp bpVar, String str4, h40.cd cdVar, h9.m mVar, int i, int i24) {
        boolean z8;
        int i39;
        c37.g gVarF;
        String strBN;
        c26.r rVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(105169719);
        int iG3 = g51.d.G3(bfVar, c1Var, i, 36896, g51.d.FM(bfVar, l, i, 36896, g51.d.F4(bfVar, jhVar, i, 36896, g51.d.DM(bfVar, str3, i, 36896, g51.d.D5(bfVar, wVar, i, 36896, g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, bVar, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))))))));
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = (bfVar.L(c2Var) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i100 |= (i24 & 64) == 0 ? bfVar.L(tVar) : bfVar.N(tVar) ? 32 : 16;
        }
        int i101 = i100 | 384;
        if ((i24 & 3072) == 0) {
            i101 |= bfVar.L(bpVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i101 |= bfVar.L(str4) ? 16384 : 8192;
        }
        if ((196608 & i24) == 0) {
            i101 |= 65536;
        }
        if ((306783379 & iG3) == 306783378) {
            z8 = (74899 & i101) != 74898;
        }
        if (bfVar.C1(z8, iG3 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
                Context applicationContext = ((Context) bfVar.Q(m4.bf.C)).getApplicationContext();
                cdVar = (h40.cd) l01.b.Q(p70.b8.B(h40.cd.class), l01.b.L(p70.b8.B(h40.cd.class)), null, (p69.g) g51.r.C(bfVar, bfVar.N(b2Var) | bfVar.N(applicationContext), new h30.n((Object) b2Var, (Object) applicationContext, (byte) 25)), bfVar, 4);
                i39 = i101 & (-458753);
                wVar = j6.s.CF;
            } else {
                bfVar.C4();
                i39 = i101 & (-458753);
            }
            bfVar.B0();
            Context context = (Context) bfVar.Q(m4.bf.C);
            if (str4 != null) {
                bfVar.CD(-2011090622);
                gVarF = ((c26.v) g17.b.C(c26.v.class, bfVar)).F();
                bfVar.Z(false);
            } else {
                bfVar.CD(2080716806);
                bfVar.Z(false);
                gVarF = null;
            }
            boolean zD = g51.r.D(i39, 16384);
            Object objBV = bfVar.BV();
            h40.cd cdVar2 = cdVar;
            byte b = 1;
            if (zD || objBV == h9.l.B) {
                objBV = null;
                if (str4 != null && (strBN = f89.t.BN(cdVar2.JZ, str4)) != null) {
                    c37.f fVarB = gVarF != null ? gVarF.B(new c37.d(strBN)) : null;
                    if (fVarB != null && (rVar = fVarB.B) != null) {
                        objBV = c27.n.G(rVar, context, 1);
                    }
                }
                bfVar.CQ(objBV);
            }
            h05.b.X(str, str2, z, bVar, bVar2, wVar, str3, jhVar, l, c1Var, c2Var, tVar, bpVar, cdVar, cdVar2.K3, (k9.d) objBV, (p69.j) g51.r.C(bfVar, bfVar.N(cdVar2), new h40.c2(cdVar2, b)), bfVar, iG3 & 2147483646, (i39 & 8190) | 2129920);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cf(str, str2, z, bVar, bVar2, wVar, str3, jhVar, l, c1Var, c2Var, tVar, bpVar, str4, cdVar, i, i24);
        }
    }

    public static final void W(String str, String str2, c26.v vVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1984718543);
        if (g51.d.JF(bfVar, g51.d.HC(bfVar, vVar, i, 4, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                g16.b0 b0Var = g16.b1.J;
                g16.b2 b2VarB = g17.b.B(bfVar);
                boolean zL = bfVar.L(b0Var) | bfVar.L(b2VarB);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = (c26.v) b2VarB.G(c26.v.class, b0Var);
                    bfVar.CQ(objBV);
                }
                vVar = (c26.v) objBV;
            } else {
                bfVar.C4();
            }
            bfVar.B0();
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            Context context = (Context) bfVar.Q(m4.bf.C);
            long jBP = k67.bc_.BP(bfVar);
            e4.q.B(null, j6.c.CK, false, i9.k.G(1231233179, new e36.m(str, vVar, dVar, str2, dVar.BX(((o6.h) h0.ct.N(o6.k.D(jBP), new o6.h(o6.k.F(jBP)))).CF), context), bfVar), bfVar, 3120, 5);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j3((Object) str, (Object) str2, (Object) vVar, i, (byte) 11);
        }
    }

    public static final void X(i74.r rVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1359358320);
        int iF = g51.d.F(bfVar, rVar, i, i);
        if (g51.d.J9(bfVar, iF)) {
            String strQ = rVar.NZ().ordinal() != 0 ? d37.b5.Q(bfVar, 673296492, R.string._0_resource_name_obfuscated_res_0x7f141a79, bfVar, false) : d37.b5.Q(bfVar, 673293380, R.string._0_resource_name_obfuscated_res_0x7f1412b9, bfVar, false);
            boolean zBooleanValue = ((Boolean) rVar.K5.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) rVar.K4.getValue()).booleanValue();
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141a6e, bfVar);
            if (rVar.NZ() != i74.m.CF) {
                strS = null;
            }
            ds.B(strQ, zBooleanValue2, e4.q.B7(dn.H(j6.s.CF, 1.0f), 24.0f, 16.0f), zBooleanValue, null, null, g86.b9.C(g86.b4.H, bfVar), null, null, null, 0, strS, null, false, (p69.b) g51.r.C(bfVar, g51.r.D(iF, 4), new i74.q(rVar, (byte) 2)), bfVar, 384, 0, 28592);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new fc(rVar, i, (byte) 24);
        }
    }

    public static final void Z(i74.z zVar, boolean z, p69.b bVar, j6.w wVar, boolean z8, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1898282267);
        if (g51.d.J8(bfVar, g51.d.CP(bfVar, z8, i, 0, g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.G5(bfVar, zVar, i, i))))))) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.D(bfVar);
            }
            e2.s sVar = (e2.s) objBV;
            j93.b3 b3Var = j93.b4.B;
            j93.b4.B.getClass();
            f3.l lVar = j93.b3.L;
            k0.B(d2.r.W(wVar, null, 3), lVar, j93.b4.B(bfVar).D3, 0L, 0.0f, d5.t.B(z ? 1.0f : 0.0f, j93.b4.B(bfVar).DJ), i9.k.G(-696808214, new h13.v(lVar, sVar, bVar, zVar, z8), bfVar), bfVar, 12582912, 56);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new lg((g51.c) zVar, z, (Object) bVar, (Object) wVar, z8, i, (byte) 20);
        }
    }
}
