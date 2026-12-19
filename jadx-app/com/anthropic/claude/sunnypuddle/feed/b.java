package com.anthropic.claude.sunnypuddle.feed;

import d08.q;
import j81.b0;
import j81.b1;
import j81.b7;
import j81.b8;
import j81.bb;
import j81.qj;
import j81.v;
import j81.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import k33.t;
import p52.b3;
import p52.b9;
import p79.x;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static final String B(String str) {
        String strC = C(str);
        if (strC != null) {
            return strC;
        }
        throw new Undrawable();
    }

    public static final String C(String str) {
        String strV = t.V(str);
        if (strV != null) {
            for (int i = 0; i < strV.length(); i++) {
                if (Character.isLetterOrDigit(strV.charAt(i))) {
                    if (x.CF(strV, "@i18n:", false) || x.CG(strV, '{') || x.CG(strV, '}')) {
                        break;
                    }
                    return strV;
                }
            }
        }
        return null;
    }

    public static final b1 D(bb bbVar) {
        if (!bbVar.B) {
            return null;
        }
        String strB = B(bbVar.C.B);
        String strB2 = B(bbVar.C.C);
        b9 b9Var = b9.CF;
        return new b1(true, 0, null, b9Var, strB, b9Var, strB2, null, null, null, null, 126976);
    }

    public static final q F(v vVar) {
        B(vVar.B);
        String str = vVar.C;
        if (str != null) {
            C(str);
        }
        if (vVar.G.length() == 0) {
            throw new Undrawable();
        }
        B(vVar.H.B);
        String str2 = vVar.H.C;
        if (str2 != null) {
            C(str2);
        }
        B(vVar.H.D);
        String str3 = vVar.H.F;
        if (str3 != null) {
            C(str3);
        }
        String str4 = vVar.H.G;
        if (str4 != null) {
            C(str4);
        }
        String str5 = vVar.H.H;
        if (str5 != null) {
            C(str5);
        }
        return new q();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    public static final b1 G(b7 b7Var) {
        List list;
        boolean z;
        String str;
        String str2;
        if (!b7Var.H.isEmpty()) {
            List list2 = b7Var.H;
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (hashSet.add(((b0) obj).B)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == b7Var.H.size() && ((list = b7Var.H) == null || !list.isEmpty())) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (p70.q.H(((b0) it.next()).B, b7Var.G)) {
                        List list3 = b7Var.J.C;
                        ArrayList arrayList2 = new ArrayList(b3.B5(list3, 10));
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(B((String) it2.next()));
                        }
                        boolean z8 = b7Var.B;
                        if (b7Var.C && (str2 = b7Var.D) != null && str2.length() != 0) {
                            z = arrayList2.isEmpty() ? false : true;
                        }
                        String str3 = b7Var.D;
                        int i = b7Var.F;
                        String str4 = b7Var.G;
                        List<b0> list4 = b7Var.H;
                        ArrayList arrayList3 = new ArrayList(b3.B5(list4, 10));
                        for (b0 b0Var : list4) {
                            String str5 = b0Var.B;
                            String strB = B(b0Var.C);
                            String str6 = b0Var.D;
                            String strB2 = null;
                            if (str6 != null) {
                                strB2 = B(str6);
                            }
                            arrayList3.add(new z(str5, strB, strB2));
                        }
                        String strB3 = B(b7Var.J.B);
                        String strB4 = B(b7Var.J.D);
                        String strB5 = B(b7Var.J.F);
                        String str7 = b7Var.J.G;
                        String strB6 = str7 != null ? B(str7) : null;
                        String strB7 = null;
                        if (b7Var.B && b7Var.K && (str = b7Var.J.H) != null) {
                            strB7 = B(str);
                        }
                        String strC = C(b7Var.J.J);
                        b8 b8Var = b7Var.J;
                        List list5 = b8Var.K;
                        C(b8Var.L);
                        List<j81.x> list6 = b7Var.L;
                        ArrayList arrayList4 = new ArrayList(b3.B5(list6, 10));
                        for (j81.x xVar : list6) {
                            String str8 = xVar.B;
                            C(xVar.C);
                            arrayList4.add(new qj());
                        }
                        return new b1(z8, z, str3, i, str4, arrayList3, strB3, arrayList2, strB4, strB5, strB6, strB7, strC, list5);
                    }
                }
            }
        }
        throw new Undrawable();
    }
}
