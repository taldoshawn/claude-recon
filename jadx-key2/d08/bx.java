package d08;

import d54.ss;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class bx {
    public static final p79.v B = new p79.v("\\d{4}-\\d{2}-\\d{2}");
    public static final p79.v C = new p79.v("-[0-9a-f]{32}");

    public static final Map B(c7 c7Var, cg cgVar, boolean z) {
        String strF = F(c7Var);
        if (strF != null) {
            int iOrdinal = cgVar.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                if (z) {
                    Map mapSingletonMap = Collections.singletonMap(new k32.d3(strF), null);
                    mapSingletonMap.getClass();
                    return mapSingletonMap;
                }
            } else if (iOrdinal != 3) {
                Map mapSingletonMap2 = Collections.singletonMap(new k32.d3(strF), Boolean.FALSE);
                mapSingletonMap2.getClass();
                return mapSingletonMap2;
            }
        }
        return p52.bb.CF;
    }

    public static final boolean B0(List list, c6 c6Var) {
        String str = c6Var.B0;
        String lowerCase = null;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        String str2 = c6Var.D;
        String strFL = null;
        if (str2 != null) {
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            strFL = p79.x.FL(lowerCase2, '/');
        }
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c6 c6Var2 = (c6) it.next();
                if (!p70.q.H(c6Var2.B, c6Var.B)) {
                    if (lowerCase != null) {
                        String str3 = c6Var2.B0;
                        String lowerCase3 = null;
                        if (str3 != null) {
                            lowerCase3 = str3.toLowerCase(Locale.ROOT);
                            lowerCase3.getClass();
                        }
                        if (!lowerCase.equals(lowerCase3)) {
                        }
                        return true;
                    }
                    if (strFL != null) {
                        String str4 = c6Var2.D;
                        String strFL2 = null;
                        if (str4 != null) {
                            String lowerCase4 = str4.toLowerCase(Locale.ROOT);
                            lowerCase4.getClass();
                            strFL2 = p79.x.FL(lowerCase4, '/');
                        }
                        if (strFL.equals(strFL2)) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean B1(c7 c7Var, Map map) {
        String strF = F(c7Var);
        if (!p70.q.H(map.get(strF != null ? new k32.d3(strF) : null), Boolean.FALSE)) {
            return false;
        }
        String str = c7Var.J;
        return !p70.q.H(map.get(str != null ? new k32.d3(str) : null), Boolean.TRUE);
    }

    public static final boolean B2(String str) {
        return p79.b5.C5(str, "alwaysaskinauto=", false) && !p79.x.CG(str, ':');
    }

    public static final boolean B3(c6 c6Var) {
        int iOrdinal;
        if (!p79.b5.BX(c6Var.B, "6f616b42-0ed8-571e-823f-ee4aca6b7ce9")) {
            return false;
        }
        if (!c6Var.R.contains(k.CH) && !c6Var.R.contains(k.CG)) {
            return false;
        }
        s sVar = c6Var.T;
        return (sVar == null || !((iOrdinal = sVar.ordinal()) == 1 || iOrdinal == 2)) && !c6Var.B3;
    }

    public static final boolean B4(c7 c7Var) {
        return c7Var.M == cb.CH;
    }

    public static final boolean B5(c6 c6Var) {
        return c6Var.R.contains(k.CM);
    }

    public static final boolean B6(c6 c6Var) {
        return c6Var.T == s.CH;
    }

    public static final boolean B7(c6 c6Var, Map map) {
        ArrayList arrayListX = X(c6Var);
        if (arrayListX.isEmpty()) {
            return false;
        }
        int size = arrayListX.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListX.get(i);
            i++;
            String str = ((c7) obj).H;
            if (!p70.q.H(map.get(str != null ? new k32.d3(str) : null), Boolean.FALSE)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean B8(c6 c6Var) {
        return c6Var.R.contains(k.CJ);
    }

    public static final boolean B9(c6 c6Var) {
        return c6Var.R.contains(k.CK);
    }

    public static final boolean BB(c6 c6Var, List list) {
        String str;
        if (!list.isEmpty()) {
            String str2 = c6Var.D;
            String strFL = null;
            if (str2 != null) {
                char[] cArr = g65.l.G;
                g65.l lVarR = g65.n.R(str2);
                if (lVarR != null && (str = lVarR.D) != null) {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    strFL = p79.x.FL(lowerCase, '.');
                }
            }
            if (strFL != null && strFL.length() != 0 && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    if (g65.j.J(strFL, p79.x.FL(lowerCase2, '.'))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final b8 BC(c6 c6Var, boolean z) {
        d bVar;
        String strR = c6Var.V;
        if (strR == null || p79.x.D1(strR)) {
            strR = null;
        }
        String str = c6Var.B2;
        if (str == null || p79.x.D1(str)) {
            str = null;
        }
        if (!z) {
            if (str == null && !c6Var.B3) {
                strR = c6Var.W;
            } else if (strR == null) {
                strR = R(c6Var);
            }
            bVar = new b(strR);
        } else if (str != null) {
            bVar = new b(str);
        } else if (c6Var.B3) {
            if (strR == null) {
                strR = R(c6Var);
            }
            bVar = p79.x.D1(strR) ? new b(c6Var.C) : new c(strR);
        } else {
            if (strR == null) {
                strR = c6Var.C;
            }
            bVar = new b(strR);
        }
        return new b8(bVar, z);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x010e A[RETURN] */
    public static final c6 BD(List list, String str, String str2, String str3, String str4, boolean z) {
        c6 c6Var;
        s sVar;
        Object obj;
        Object obj2;
        s sVar2;
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            c6 c6Var2 = (c6) obj3;
            if (!z) {
                if ((c6Var2.C + ":" + str3).equals(str2)) {
                    arrayList.add(obj3);
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = new ArrayList();
            for (Object obj4 : list) {
                if (p70.q.H(((c6) obj4).C, str)) {
                    arrayList.add(obj4);
                }
            }
        }
        if (z) {
            int size = arrayList.size();
            int i = 0;
            while (true) {
                sVar = s.CJ;
                obj = null;
                if (i >= size) {
                    break;
                }
                obj = arrayList.get(i);
                i++;
                c6 c6Var3 = (c6) obj;
                if (io.sentry.config.b.B4(c6Var3) && ((sVar2 = c6Var3.T) == sVar || sVar2 == null)) {
                    break;
                }
            }
            c6 c6Var4 = (c6) obj;
            if (c6Var4 != null) {
                return c6Var4;
            }
            int size2 = arrayList.size();
            int i24 = 0;
            do {
                obj2 = null;
                if (i24 >= size2) {
                    break;
                }
                obj2 = arrayList.get(i24);
                i24++;
            } while (((c6) obj2).T != sVar);
            return (c6) obj2;
        }
        c6 c6Var5 = (c6) p52.b2.C3(arrayList);
        if (c6Var5 == null) {
            return null;
        }
        String strC = C(str4);
        if (strC != null) {
            ArrayList arrayList2 = new ArrayList();
            int size3 = arrayList.size();
            int i39 = 0;
            while (i39 < size3) {
                Object obj5 = arrayList.get(i39);
                i39++;
                if (p70.q.H(C(((c6) obj5).D), strC)) {
                    arrayList2.add(obj5);
                }
            }
            c6 c6Var6 = (c6) p52.b2.D9(arrayList2);
            if (c6Var6 == null || c6Var6.T != s.CG || p70.q.H(c6Var6.G, Boolean.TRUE) || c6Var6.B0 == null) {
                c6Var6 = null;
            }
            if (c6Var6 != null) {
                String str5 = c6Var5.B0;
                String str6 = c6Var6.B0;
                boolean zEquals = false;
                if (str5 == null) {
                    if (str6 == null) {
                        zEquals = true;
                    }
                } else if (str6 != null) {
                    zEquals = str5.equals(str6);
                }
                if (!zEquals) {
                    c6Var = (c6) p52.b2.C3(arrayList2);
                    if (c6Var == null) {
                        return c6Var;
                    }
                }
            } else {
                c6Var = (c6) p52.b2.C3(arrayList2);
                if (c6Var == null) {
                    return c6Var;
                }
            }
        }
        return c6Var5;
    }

    public static final Map BF(c7 c7Var, cg cgVar) {
        cg cgVar2 = cg.CJ;
        if (cgVar != cgVar2 && L(c7Var)) {
            return p52.bb.CF;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = c7Var.H;
        if (str != null) {
        }
        String str2 = c7Var.J;
        if (str2 != null) {
            k32.d3 d3Var = new k32.d3(str2);
            cg cgVar3 = cg.CF;
            if (cgVar == cgVar3 && H(c7Var)) {
                d3Var = null;
            }
            String str3 = d3Var != null ? d3Var.B : null;
            if (str3 != null) {
                linkedHashMap.put(new k32.d3(new k32.d3(str3).B), Boolean.valueOf(cgVar == cgVar3));
            }
        }
        return p52.bl.B5(linkedHashMap);
    }

    public static final ArrayList BG(boolean z, boolean z8) {
        ArrayList arrayList = new ArrayList();
        p52.d dVar = new p52.d(cg.CL, (byte) 0);
        while (dVar.hasNext()) {
            Object next = dVar.next();
            cg cgVar = (cg) next;
            if (z || cgVar != cg.CF) {
                if (z8 || cgVar != cg.CH) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    public static final ArrayList BH(c6 c6Var, cg cgVar, boolean z) {
        boolean z8;
        boolean z10;
        ArrayList arrayListX = X(c6Var);
        if (arrayListX.isEmpty()) {
            z8 = cgVar == cg.CF;
        } else {
            int size = arrayListX.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayListX.get(i);
                    i++;
                    if (!H((c7) obj)) {
                    }
                } else {
                    if (cgVar == cg.CF) {
                    }
                }
            }
        }
        if (z) {
            ArrayList arrayListX2 = X(c6Var);
            if (arrayListX2.isEmpty()) {
                z10 = false;
            } else {
                int size2 = arrayListX2.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj2 = arrayListX2.get(i24);
                    i24++;
                    z10 = true;
                    if (P((c7) obj2)) {
                    }
                }
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return BG(z8, z10);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000d  */
    public static d BJ(c6 c6Var) {
        String strR = c6Var.V;
        if (strR == null) {
            strR = null;
        } else {
            if (p79.x.D1(strR)) {
                strR = null;
            }
            if (strR == null) {
                strR = null;
            }
        }
        String str = c6Var.B2;
        if (str == null || p79.x.D1(str)) {
            str = null;
        }
        if (!c6Var.B3) {
            return new b((str == null || strR == null) ? c6Var.W : ss.N(strR, " ", str));
        }
        if (str == null) {
            if (strR == null) {
                strR = R(c6Var);
            }
            return p79.x.D1(strR) ? new b(c6Var.C) : new c(strR);
        }
        if (strR == null) {
            strR = R(c6Var);
        }
        return new b(e8.l.X(strR, " ", str));
    }

    public static final c6 BK(List list, String str) {
        Object obj;
        String string = p79.x.FG(str).toString();
        Iterator it = list.iterator();
        boolean z = false;
        Object obj2 = null;
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object next = it.next();
            if (p70.q.H(p79.x.FG(((c6) next).C).toString(), string)) {
                obj2 = next;
                if (z) {
                    break;
                }
                z = true;
            }
        }
        return (c6) obj;
    }

    public static final v BL(bv bvVar, String str, String str2) {
        if (bvVar.equals(bs.CH)) {
            return new v(str, str2, null, null, 28);
        }
        if (bvVar instanceof bt) {
            bt btVar = (bt) bvVar;
            return new v(str, str2, btVar.B, btVar.C ? Boolean.TRUE : null, 4);
        }
        o80.k.X();
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r0.booleanValue() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r0 != 3) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final d08.cg BM(d08.c7 r2, java.util.Map r3) {
        /*
            java.lang.String r0 = r2.H
            if (r0 == 0) goto L15
            k32.d3 r1 = new k32.d3
            r1.<init>(r0)
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = p70.q.H(r0, r1)
            if (r0 != 0) goto L3e
        L15:
            java.lang.String r0 = r2.J
            if (r0 == 0) goto L2d
            k32.d3 r1 = new k32.d3
            r1.<init>(r0)
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L2d
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3b
            goto L41
        L2d:
            d08.cb r2 = r2.N
            if (r2 == 0) goto L3b
            int r0 = r2.ordinal()
            r1 = 1
            if (r0 == r1) goto L41
            r1 = 3
            if (r0 == r1) goto L3e
        L3b:
            d08.cg r0 = d08.cg.CG
            return r0
        L3e:
            d08.cg r0 = d08.cg.CJ
            return r0
        L41:
            d08.cg r0 = d08.cg.CF
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d08.bx.BM(d08.c7, java.util.Map):d08.cg");
    }

    public static final String C(String str) {
        g65.g gVarB5;
        if (str != null && (gVarB5 = g65.g.M.B5(str)) != null) {
            if (g65.j.J(p79.x.FL(gVarB5.F, '.'), "invalid")) {
                gVarB5 = null;
            }
            if (gVarB5 != null) {
                if (gVarB5.B()) {
                    gVarB5 = new g65.g(gVarB5.G, gVarB5.B, "", "", gVarB5.F, gVarB5.H, gVarB5.J, gVarB5.K);
                }
                return gVarB5.F().D().G().L;
            }
        }
        return null;
    }

    public static final d D(c6 c6Var) {
        String str;
        if (!c6Var.B3 || V(c6Var) == null || (str = c6Var.V) == null || p79.x.D1(str)) {
            c6Var = null;
        }
        if (c6Var != null) {
            return BJ(c6Var);
        }
        return null;
    }

    public static final String F(c7 c7Var) {
        String str = c7Var.H;
        if (str != null) {
            return "alwaysaskinauto=".concat(p79.b5.C1(p79.b5.C1(str, "%", "%25", false), ":", "%3A", false));
        }
        return null;
    }

    public static final String G(d dVar) {
        return dVar instanceof b ? ((b) dVar).B : ((c) dVar).B;
    }

    public static final boolean H(c7 c7Var) {
        cd cdVar = c7Var.L;
        if (cdVar != null) {
            return p70.q.H(cdVar.D, Boolean.TRUE);
        }
        return false;
    }

    public static final String J(m mVar) {
        String str = mVar.C;
        String str2 = mVar.D;
        if (str2 == null || p79.x.D1(str2) || str == null || p79.x.D1(str)) {
            return null;
        }
        return str;
    }

    public static final String K(c7 c7Var) {
        String str = c7Var.F;
        if (str != null) {
            if (p79.x.D1(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return c7Var.B;
    }

    public static final boolean L(c7 c7Var) {
        String str = c7Var.H;
        if (str == null) {
            return false;
        }
        return C.H(p79.x.FB(str, 33));
    }

    public static final boolean M(c7 c7Var) {
        if (H(c7Var)) {
            return false;
        }
        cb cbVar = c7Var.M;
        return cbVar == null || cbVar == cb.CG;
    }

    public static final boolean N(c6 c6Var) {
        String str = c6Var.Z;
        if (str == null) {
            str = "";
        }
        if (!B.H(str) || str.compareTo("2026-07-28") < 0) {
            return false;
        }
        q14.b4 b4Var = c6Var.S;
        q14.n nVar = b4Var != null ? (q14.n) b4Var.get("extensions") : null;
        q14.b4 b4Var2 = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        if (!((b4Var2 != null ? (q14.n) b4Var2.get("io.modelcontextprotocol/files") : null) instanceof q14.b4)) {
            return false;
        }
        Boolean bool = c6Var.G;
        Boolean bool2 = Boolean.TRUE;
        if (!p70.q.H(bool, bool2) || p70.q.H(c6Var.B8, bool2)) {
            return false;
        }
        Boolean bool3 = c6Var.BB;
        if (bool3 == null) {
            bool3 = c6Var.B9;
        }
        return !p70.q.H(bool3, bool2);
    }

    public static final boolean P(c7 c7Var) {
        return (!M(c7Var) || c7Var.H == null || c7Var.J == null || L(c7Var)) ? false : true;
    }

    public static final ArrayList Q(c6 c6Var) {
        cf cfVar;
        List list;
        Iterable iterable = c6Var.L;
        if (iterable == null) {
            iterable = p52.b9.CF;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            cd cdVar = ((c7) obj).L;
            boolean zContains = true;
            if (cdVar != null && (cfVar = cdVar.B) != null && (list = cfVar.C) != null) {
                zContains = list.contains(ch.CG);
            }
            if (zContains) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final String R(c6 c6Var) {
        String strF8 = p79.x.F8(c6Var.B, 8);
        if (!c6Var.B3 || strF8.length() < 8) {
            return c6Var.C;
        }
        String strConcat = " ".concat(strF8);
        String str = c6Var.C;
        if (!p79.b5.BW(str, strConcat, true)) {
            str = null;
        }
        if (str != null) {
            String strCJ = p79.x.CJ(str, strConcat.length());
            if (p79.x.D1(strCJ)) {
                strCJ = null;
            }
            if (strCJ != null) {
                return strCJ;
            }
        }
        return c6Var.C;
    }

    public static final boolean S(c6 c6Var) {
        return !B9(c6Var) && c6Var.C() == 2;
    }

    public static final ArrayList T(c7 c7Var) {
        int iOrdinal;
        cb cbVar = c7Var.M;
        Iterable iterableCW = cg.CL;
        if (cbVar != null && (iOrdinal = cbVar.ordinal()) != 1) {
            iterableCW = iOrdinal != 3 ? p52.b2.CW(iterableCW, cg.CF) : p52.v.S(cg.CJ);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableCW) {
            int iOrdinal2 = ((cg) obj).ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 != 3 || c7Var.H != null) {
                    arrayList.add(obj);
                }
            } else if (c7Var.J != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final String V(c6 c6Var) {
        String str = c6Var.B0;
        if (str == null) {
            return null;
        }
        k32.cd cdVar = new k32.cd(str);
        s sVar = c6Var.T;
        if (sVar != s.CG && sVar != s.CJ) {
            cdVar = null;
        }
        if (cdVar != null) {
            return cdVar.B;
        }
        return null;
    }

    public static final boolean W(c6 c6Var) {
        ArrayList arrayListX = X(c6Var);
        ArrayList arrayList = new ArrayList();
        int size = arrayListX.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListX.get(i);
            i++;
            if (!H((c7) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList.get(i24);
            i24++;
            if (!M((c7) obj2)) {
                return false;
            }
        }
        return true;
    }

    public static final ArrayList X(c6 c6Var) {
        ArrayList arrayListQ = Q(c6Var);
        ArrayList arrayList = new ArrayList();
        int size = arrayListQ.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListQ.get(i);
            i++;
            c7 c7Var = (c7) obj;
            if (c7Var.H != null && !B4(c7Var)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final ArrayList Z(c6 c6Var) {
        Iterable iterable = c6Var.N;
        if (iterable == null) {
            iterable = p52.b9.CF;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!p70.q.H(((c4) obj).H, Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
