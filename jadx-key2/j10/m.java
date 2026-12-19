package j10;

import d54.ss;
import j18.b43;
import j18.b53;
import j18.b54;
import j18.bn9;
import j18.bq5;
import j18.cb8;
import j18.cb9;
import j18.cc0;
import j18.cc3;
import j18.cc6;
import j18.cc7;
import j18.cc9;
import j18.cd2;
import j18.cd5;
import j18.cg3;
import j18.cm8;
import j18.cq8;
import j18.ct4;
import j18.ct5;
import j18.cv3;
import j18.cv6;
import j18.cv7;
import j18.cv8;
import j18.d70;
import j18.db3;
import j18.dd8;
import j18.df4;
import j18.dm3;
import j18.rq;
import j18.rr;
import j18.rs;
import j18.rt;
import j18.x7;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m {
    public static final Set B;
    public static final ArrayList C;
    public static final p79.v D;
    public static final Set F;
    public static final p79.v G;
    public static final q14.w H;
    public static final List J;
    public static final p79.v K;

    static {
        Set<String> setD9 = p52.t.D9(new String[]{"claude-code-remote", "Claude_Code_Remote", "bf7c680d-5fdc-5ef4-b4a0-abadb619bf0a"});
        B = setD9;
        ArrayList arrayList = new ArrayList();
        for (String str : setD9) {
            p52.b7.BB(arrayList, p52.v.T(ss.N("mcp__", str, "__send_message"), ss.N("mcp__", str, "__ask_to_message_session")));
        }
        C = arrayList;
        D = new p79.v("[A-Za-z0-9_-]{22}");
        F = p52.t.D9(new String[]{"toolname", "tooluseid", "serverprompt", "serverdisplay", "serverquestionkind", "input"});
        G = new p79.v("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}(\\.\\d{1,9})?(Z|[+-]([01]\\d|2[0-3]):[0-5]\\d)");
        H = m90.kq.B(q14.c.F, new j01.bq((byte) 25));
        J = p52.v.T("mcp__claude-in-chrome__", "mcp__Claude_in_Chrome__");
        K = new p79.v("(?:([Hh][Tt][Tt][Pp][Ss]?)://)?([A-Za-z0-9-]+(?:\\.[A-Za-z0-9-]+){0,127})(?::([0-9]{1,5}))?(?:[/?#][\\s\\S]*)?");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static final t B(dz dzVar) {
        Object next;
        String strB;
        v vVarF;
        String strDF;
        String str = dzVar.D;
        if (str == null) {
            return null;
        }
        if (!str.equals("mcp__remote-devices__Claude_Browser__request_access")) {
            Iterator it = J.iterator();
            while (true) {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                String str2 = (String) next;
                if (p79.b5.C5(str, str2, false) && str.length() > str2.length()) {
                    break;
                }
            }
            String str3 = (String) next;
            if (str3 == null) {
                return null;
            }
            String strDF2 = p79.x.DF(str, str3);
            String strJ = J(dzVar.L);
            if (strJ != null) {
                return new t("browser:".concat(strDF2), strJ);
            }
            return null;
        }
        Map map = dzVar.K;
        if (str.equals("mcp__remote-devices__Claude_Browser__request_access")) {
            Object obj = map.get("url");
            q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
            if (b9Var == null) {
                strDF = null;
            } else {
                if (!b9Var.D()) {
                    b9Var = null;
                }
                if (b9Var == null || (strB = b9Var.B()) == null || (vVarF = F(strB)) == null) {
                    strDF = null;
                } else {
                    Integer num = vVarF.D;
                    strDF = vVarF.B;
                    List listDQ = p79.x.DQ(strDF, new char[]{'.'}, 0, 6);
                    if (listDQ.size() >= 3 && p70.q.H(p52.b2.C1(listDQ), "www") && !p52.t.D9(new String[]{"local", "localhost"}).contains(p52.b2.CC(listDQ))) {
                        strDF = p79.x.DF(strDF, "www.");
                    }
                    if (num != null && num.intValue() != vVarF.C) {
                        strDF = strDF + ":" + num;
                    }
                }
            }
        } else {
            strDF = null;
        }
        if (strDF != null) {
            return new t("browser:request_access", strDF);
        }
        return null;
    }

    public static final boolean B0(dz dzVar) {
        if (!p70.q.H(dzVar.D, "mcp__remote-browser__browser_form_request")) {
            return false;
        }
        q14.n nVar = dzVar.B7;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        String strB = null;
        if (b9Var != null) {
            if (!b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null) {
                strB = b9Var.B();
            }
        }
        return p70.q.H(strB, "browser_form_request");
    }

    public static final String B1(q14.b4 b4Var, String str) {
        String strV;
        String strB9 = B9(b4Var, str);
        if (strB9 == null || (strV = k33.t.V(strB9)) == null || k33.t.H(strV)) {
            return null;
        }
        return strV;
    }

    public static final ArrayList B2(ArrayList arrayList, String str) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((Set) ((p51.k) obj).CF).contains(str)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList2.get(i24);
            i24++;
            arrayList3.add((q14.n) ((p51.k) obj2).CG);
        }
        return arrayList3;
    }

    public static final dz B3(cb9 cb9Var) {
        q14.n nVar = cb9Var.D;
        if (nVar != null) {
            try {
                q14.w wVar = H;
                g51.n nVarB = g51.p.B(dz.class);
                wVar.getClass();
                return (dz) q15.b1.B0(wVar, nVar, nVarB, null);
            } catch (Exception e) {
                if (p70.q.H(cd2.B2(cb9Var), "can_use_tool")) {
                    c92.h hVar = c92.k.B;
                    z7.d.B1(e, c92.j.CJ, "ControlRequestContent");
                }
            }
        }
        return null;
    }

    public static final boolean B4(q14.b4 b4Var, String str) {
        Set setKeySet = b4Var.CF.keySet();
        ArrayList arrayList = new ArrayList(p52.b3.B5(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(B8((String) it.next()));
        }
        LinkedHashSet<String> linkedHashSetB8 = p52.bs.B8(F, p52.v.V(str));
        if (!linkedHashSetB8.isEmpty()) {
            for (String str2 : linkedHashSetB8) {
                int i = 0;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i24 = 0;
                    while (i24 < size) {
                        Object obj = arrayList.get(i24);
                        i24++;
                        if (((Set) obj).contains(str2) && (i = i + 1) < 0) {
                            p52.v.B2();
                            throw null;
                        }
                    }
                }
                if (i > 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0100  */
    public static final ct4 B5(dz dzVar, q14.n nVar) {
        Object next;
        String strBV;
        String strBV2;
        ct4 ct4Var;
        q14.n nVar2;
        String str = dzVar.D;
        q14.n nVar3 = dzVar.B7;
        q14.n nVar4 = dzVar.B8;
        Map map = dzVar.K;
        if (str == null) {
            ct4Var = null;
        } else {
            String strB = g18.g.B(str);
            Iterator it = ct5.C.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!((x7) next).B.contains(strB));
            x7 x7Var = (x7) next;
            if (x7Var == null || (strBV = i94.bw.BV(nVar3)) == null) {
                ct4Var = null;
            } else {
                if (strBV.length() <= 0) {
                    strBV = null;
                }
                if (strBV == null) {
                    ct4Var = null;
                } else {
                    q14.b4 b4Var = nVar4 instanceof q14.b4 ? (q14.b4) nVar4 : null;
                    if (b4Var == null || !p79.b5.BW(str, "__".concat(strBV), false)) {
                        ct4Var = null;
                    } else {
                        Object obj = b4Var.get("v");
                        q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
                        if (b9Var == null) {
                            ct4Var = null;
                        } else {
                            if (b9Var.D()) {
                                b9Var = null;
                            }
                            if (b9Var != null) {
                                Integer numM = q14.p.M(b9Var);
                                byte b = x7Var.C;
                                if (numM == null || numM.intValue() != b) {
                                    ct4Var = null;
                                } else {
                                    String strBV3 = i94.bw.BV((q14.n) b4Var.get("kind"));
                                    if (!p70.q.H(strBV3 != null ? g18.g.B(strBV3) : null, x7Var.D) || (strBV2 = i94.bw.BV((q14.n) map.get("site"))) == null) {
                                        ct4Var = null;
                                    } else {
                                        if (map.size() != 1 || !ct5.B(strBV2)) {
                                            strBV2 = null;
                                        }
                                        if (strBV2 != null) {
                                            ct4Var = new ct4(strBV2, null, i94.bw.BV((q14.n) b4Var.get("no_yes_notice")), p70.q.H(b4Var.get("no_yes"), q14.p.B(Boolean.TRUE)));
                                        } else {
                                            ct4Var = null;
                                        }
                                    }
                                }
                            } else {
                                ct4Var = null;
                            }
                        }
                    }
                }
            }
        }
        if (ct4Var != null) {
            if (dzVar.C == null || !((nVar2 = dzVar.B9) == null || nVar2.equals(q14.p.B(Boolean.FALSE)))) {
                ct4Var = null;
            } else {
                q14.b4 b4Var2 = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
                if (b4Var2 == null || B4(b4Var2, "defaulttono")) {
                    ct4Var = null;
                }
            }
            if (ct4Var != null) {
                return new ct4(ct4Var.B, g37.s.B(ct4Var.B), ct4Var.F, ct4Var.D);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0297  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x012e  */
    public static final cv8 B6(dz dzVar, q14.n nVar) {
        boolean z;
        cv6 cv6Var;
        String strB;
        Integer numM;
        String strB9;
        String strB2;
        v vVarF;
        String strB10;
        String strS;
        String strB3;
        Object obj;
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        if (!i94.ch.BJ(dzVar.D, dzVar.B7, dzVar.B8)) {
            if (b4Var != null) {
                Set<Map.Entry> setEntrySet = b4Var.CF.entrySet();
                ArrayList arrayList = new ArrayList(p52.b3.B5(setEntrySet, 10));
                for (Map.Entry entry : setEntrySet) {
                    arrayList.add(new p51.k(B8((String) entry.getKey()), (q14.n) entry.getValue()));
                }
                ArrayList arrayListB2 = B2(arrayList, "toolname");
                ArrayList arrayList2 = new ArrayList();
                int size = arrayListB2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayListB2.get(i);
                    i++;
                    q14.n nVar2 = (q14.n) obj2;
                    q14.b9 b9Var = nVar2 instanceof q14.b9 ? (q14.b9) nVar2 : null;
                    String strJ = b9Var != null ? q14.p.J(b9Var) : null;
                    if (strJ != null) {
                        arrayList2.add(strJ);
                    }
                }
                int size2 = arrayList2.size();
                int i24 = 0;
                do {
                    obj = null;
                    if (i24 >= size2) {
                        break;
                    }
                    obj = arrayList2.get(i24);
                    i24++;
                } while (!i94.ch.BG((String) obj));
                String str = (String) obj;
                ArrayList arrayListB3 = B2(arrayList, "serverprompt");
                if (!arrayListB3.isEmpty()) {
                    int size3 = arrayListB3.size();
                    int i39 = 0;
                    while (true) {
                        if (i39 < size3) {
                            Object obj3 = arrayListB3.get(i39);
                            i39++;
                            if (i94.ch.BJ(str, (q14.n) obj3, null)) {
                            }
                        }
                    }
                }
                ArrayList arrayListB4 = B2(arrayList, "serverdisplay");
                if (!arrayListB4.isEmpty()) {
                    int size4 = arrayListB4.size();
                    int i100 = 0;
                    while (i100 < size4) {
                        Object obj4 = arrayListB4.get(i100);
                        i100++;
                        if (i94.ch.BJ(str, null, (q14.n) obj4)) {
                        }
                    }
                }
            }
            return null;
        }
        if (b4Var != null) {
            z = B4(b4Var, null) ? false : true;
        }
        if (!i94.ch.BG(dzVar.D) || !z || dzVar.C == null) {
            cv6Var = null;
            break;
        }
        q14.n nVar3 = dzVar.B7;
        q14.b9 b9Var2 = nVar3 instanceof q14.b9 ? (q14.b9) nVar3 : null;
        if (b9Var2 != null) {
            if (!b9Var2.D()) {
                b9Var2 = null;
            }
            if (b9Var2 != null && (strB = b9Var2.B()) != null) {
                if (!g18.g.B(strB).equals("6939b74cfaad13b9177f055796e97737eb19014ffb680ce8ce7968d3b17718c4")) {
                    strB = null;
                }
                if (strB == null) {
                    cv6Var = null;
                    break;
                }
                q14.n nVar4 = dzVar.B8;
                q14.b4 b4Var2 = nVar4 instanceof q14.b4 ? (q14.b4) nVar4 : null;
                if (b4Var2 != null) {
                    Object obj5 = b4Var2.get("v");
                    q14.b9 b9Var3 = obj5 instanceof q14.b9 ? (q14.b9) obj5 : null;
                    if (b9Var3 != null) {
                        if (b9Var3.D()) {
                            b9Var3 = null;
                        }
                        if (b9Var3 != null && (numM = q14.p.M(b9Var3)) != null && numM.intValue() == 6 && p70.q.H(B9(b4Var2, "kind"), strB)) {
                            Object obj6 = b4Var2.get("fields");
                            q14.f fVar = obj6 instanceof q14.f ? (q14.f) obj6 : null;
                            q14.n nVar5 = fVar != null ? (q14.n) p52.b2.D9(fVar) : null;
                            q14.b4 b4Var3 = nVar5 instanceof q14.b4 ? (q14.b4) nVar5 : null;
                            if (b4Var3 != null && p70.q.H(B9(b4Var3, "id"), "site") && (strB9 = B9(b4Var3, "text")) != null) {
                                if (io.sentry.util.k.Z(strB9, true) != null || g37.s.B(strB9) == null) {
                                    strB9 = null;
                                }
                                if (strB9 == null) {
                                    cv6Var = null;
                                    break;
                                }
                                String lowerCase = strB9.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                String strB11 = B9(b4Var2, "ask_id");
                                if (strB11 != null) {
                                    if (!D.H(strB11)) {
                                        strB11 = null;
                                    }
                                    if (strB11 == null) {
                                        cv6Var = null;
                                        break;
                                    }
                                    Object obj7 = b4Var2.get("hidden");
                                    q14.f fVar2 = obj7 instanceof q14.f ? (q14.f) obj7 : null;
                                    if (fVar2 == null) {
                                        cv6Var = null;
                                        break;
                                    }
                                    ArrayList arrayList3 = new ArrayList(p52.b3.B5(fVar2, 10));
                                    Iterator it = fVar2.CF.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            q14.n nVar6 = (q14.n) it.next();
                                            q14.b9 b9Var4 = nVar6 instanceof q14.b9 ? (q14.b9) nVar6 : null;
                                            if (b9Var4 != null) {
                                                if (!b9Var4.D()) {
                                                    b9Var4 = null;
                                                }
                                                if (b9Var4 != null && (strB3 = b9Var4.B()) != null) {
                                                    arrayList3.add(strB3);
                                                }
                                            }
                                        } else {
                                            if (arrayList3.size() != dzVar.K.size() || !p52.b2.DZ(arrayList3).equals(dzVar.K.keySet())) {
                                                break;
                                            }
                                            Set setKeySet = dzVar.K.keySet();
                                            int i101 = 0;
                                            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                                Iterator it2 = setKeySet.iterator();
                                                while (it2.hasNext()) {
                                                    if (B8((String) it2.next()).contains("url") && (i101 = i101 + 1) < 0) {
                                                        p52.v.B2();
                                                        throw null;
                                                    }
                                                }
                                            }
                                            if (i101 == 1) {
                                                Object obj8 = dzVar.K.get("url");
                                                q14.b9 b9Var5 = obj8 instanceof q14.b9 ? (q14.b9) obj8 : null;
                                                if (b9Var5 == null) {
                                                    break;
                                                }
                                                if (!b9Var5.D()) {
                                                    b9Var5 = null;
                                                }
                                                if (b9Var5 == null || (strB2 = b9Var5.B()) == null || (vVarF = F(strB2)) == null) {
                                                    break;
                                                }
                                                Integer num = vVarF.D;
                                                if (num != null) {
                                                    if (num.intValue() == vVarF.C) {
                                                        if (!g65.j.J(vVarF.B, lowerCase) && (strB10 = B9(b4Var2, "expires_at")) != null) {
                                                            if (!G.H(strB10)) {
                                                                strB10 = null;
                                                            }
                                                            if (strB10 != null) {
                                                                p80.n nVar7 = p80.n.CH;
                                                                p80.n nVarG = p80.h.G(strB10);
                                                                if (nVarG != null && (strS = S(dzVar)) != null) {
                                                                    if (!g18.g.B(strS).equals("475b5da9b4d5f2f61960039a40e0219c363191959af8f35dff3811bcd8106e39")) {
                                                                        strS = null;
                                                                    }
                                                                    if (strS != null) {
                                                                        String strB12 = B9(b4Var2, "always_kind");
                                                                        if (strB12 == null || !g18.g.B(strB12).equals("132e09394a8e5381f851baa0ea50a49080a242d1ffa07c07ca4ebc7ecbca5cf8")) {
                                                                            strB12 = null;
                                                                        }
                                                                        cv6Var = new cv6(lowerCase, strB11, strS, strB12, nVarG);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                    }
                                                } else if (!g65.j.J(vVarF.B, lowerCase)) {
                                                }
                                            }
                                        }
                                        cv6Var = null;
                                        break;
                                    }
                                }
                                cv6Var = null;
                                break;
                            }
                            cv6Var = null;
                            break;
                        }
                        cv6Var = null;
                        break;
                    }
                    cv6Var = null;
                    break;
                }
                cv6Var = null;
                break;
            }
            cv6Var = null;
            break;
        }
        cv6Var = null;
        break;
        if (cv6Var != null) {
            return cv6Var;
        }
        cv7 cv7Var = cv7.CH;
        c92.h hVar = c92.k.B;
        c92.k.B(c92.j.CJ, "ServedSiteAsk", null);
        return cv7Var;
    }

    public static final h34.gf B7(List list) {
        String str;
        List<cc7> list2;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cc3 cc3Var = (cc3) it.next();
            if (cc3Var != null) {
                if (cc3Var instanceof cc0) {
                    cc0.b bVar = ((cc0) cc3Var).D;
                    if (bVar != null && (str = bVar.B) != null) {
                        hashSet.add(str);
                        if (bVar.B42()) {
                            hashSet3.add(str);
                        }
                    }
                } else if (cc3Var instanceof cb8) {
                    cb8 cb8Var = (cb8) cc3Var;
                    hashSet.add(cb8Var.C);
                    hashSet3.add(cb8Var.C);
                } else if (cc3Var instanceof cc9) {
                    cc6 cc6Var = ((cc9) cc3Var).H;
                    cd5 cd5Var = cc6Var instanceof cd5 ? (cd5) cc6Var : null;
                    if (cd5Var != null && (list2 = cd5Var.C) != null) {
                        for (cc7 cc7Var : list2) {
                            if (cc7Var instanceof cg3) {
                                hashSet2.add(((cg3) cc7Var).C);
                            }
                        }
                    }
                }
            }
        }
        return new h34.gf(hashSet, hashSet2, hashSet3, (byte) 18);
    }

    public static final Set B8(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if ('a' <= cCharAt && cCharAt < '{') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        for (int i24 = 0; i24 < str.length(); i24++) {
            if (str.charAt(i24) >= 128) {
                StringBuilder sb2 = new StringBuilder();
                int iF = 0;
                while (true) {
                    if (!(iF < str.length())) {
                        return p52.t.D9(new String[]{string, sb2.toString()});
                    }
                    int iJ = k33.b1.J(str, iF);
                    iF += k33.b1.F(iJ);
                    StringBuilder sb3 = new StringBuilder();
                    k33.b1.B(sb3, iJ);
                    String lowerCase2 = k26.b0.B9(sb3.toString(), 4).toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    int length2 = lowerCase2.length();
                    for (int i39 = 0; i39 < length2; i39++) {
                        char cCharAt2 = lowerCase2.charAt(i39);
                        if (cCharAt2 == 223) {
                            sb2.append("ss");
                        } else if (cCharAt2 == 305) {
                            sb2.append('i');
                        } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                            sb2.append(cCharAt2);
                        }
                    }
                }
            }
        }
        return p52.v.B1(string);
    }

    public static final String B9(q14.b4 b4Var, String str) {
        Object obj = b4Var.get(str);
        q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D()) {
            b9Var = null;
        }
        if (b9Var != null) {
            return b9Var.B();
        }
        return null;
    }

    public static final HashSet BB(List list) {
        dz dzVarB3;
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cc3 cc3Var = (cc3) it.next();
            cb9 cb9Var = cc3Var instanceof cb9 ? (cb9) cc3Var : null;
            String str = null;
            if (cb9Var != null && (dzVarB3 = B3(cb9Var)) != null) {
                if (!p70.q.H(dzVarB3.B, "can_use_tool") || !p70.q.H(dzVarB3.M, Boolean.TRUE)) {
                    dzVarB3 = null;
                }
                if (dzVarB3 != null) {
                    str = dzVarB3.C;
                }
            }
            if (str != null) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public static final List BC(dz dzVar) {
        List list = dzVar.L;
        if (list == null) {
            return null;
        }
        Set set = k27.b.B;
        String str = dzVar.D;
        if (str == null) {
            str = "";
        }
        if (k27.b.S(str)) {
            return null;
        }
        return list;
    }

    public static final qw BD(cb9 cb9Var) {
        qv qvVar;
        String strB2 = cd2.B2(cb9Var);
        if (p70.q.H(strB2, "can_use_tool")) {
            return new qs(new j18.qk("deny", null, null, null, null, null, null, null, null, null, "client could not surface approval request", null, null, 31742));
        }
        if (p70.q.H(strB2, "elicitation")) {
            qvVar = qv.ELICITATION;
        } else {
            qvVar = strB2 == null ? qv.SUBTYPE_UNREADABLE : qv.NOT_FOR_THIS_CLIENT;
        }
        return new qt(qvVar);
    }

    public static final cb9 C(bq5 bq5Var) {
        String strB42 = bq5Var.B42();
        q14.b5 b5Var = new q14.b5();
        m90.jm.BG(b5Var, "subtype", "can_use_tool");
        m90.jm.BG(b5Var, "tool_name", bq5Var.B);
        m90.jm.BG(b5Var, "tool_use_id", bq5Var.H);
        String str = bq5Var.C;
        if (str != null) {
            m90.jm.BG(b5Var, "display_name", str);
        }
        String str2 = bq5Var.D;
        if (str2 != null) {
            m90.jm.BG(b5Var, "analytics_tool_name", str2);
        }
        String str3 = bq5Var.B5;
        if (str3 != null) {
            m90.jm.BG(b5Var, "title", str3);
        }
        String str4 = bq5Var.B6;
        if (str4 == null) {
            str4 = bq5Var.F;
            Map map = bq5Var.J;
            if (map != null && !map.isEmpty()) {
                str4 = null;
            }
        }
        if (str4 != null) {
            m90.jm.BG(b5Var, "description", str4);
        }
        String str5 = bq5Var.B7;
        if (str5 != null) {
            m90.jm.BG(b5Var, "scope", str5);
        }
        Map map2 = bq5Var.J;
        if (map2 == null) {
            map2 = p52.bb.CF;
        }
        b5Var.C("input", new q14.b4(map2));
        q14.n nVar = bq5Var.P;
        if (nVar != null) {
            b5Var.C("decision_reason_type", nVar);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str6 = bq5Var.B0;
        if (str6 != null) {
        }
        q14.b4 b4Var = bq5Var.B1;
        if (b4Var != null) {
            linkedHashMap.put("server_display", b4Var);
        }
        for (Map.Entry entry : p52.bl.B5(linkedHashMap).entrySet()) {
            b5Var.C((String) entry.getKey(), (q14.n) entry.getValue());
        }
        q14.n nVar2 = bq5Var.BC;
        if (nVar2 != null) {
            b5Var.C("server_call_label", nVar2);
        }
        q14.n nVar3 = bq5Var.BD;
        if (nVar3 != null) {
            b5Var.C("server_allow_may_cover_more", nVar3);
        }
        q14.n nVar4 = bq5Var.BF;
        if (nVar4 != null) {
            b5Var.C("server_allow_note", nVar4);
        }
        if (!bq5Var.BH.isEmpty()) {
            c89.g gVar = c89.g.G;
            List list = bq5Var.BH;
            q14.w wVar = H;
            wVar.getClass();
            b5Var.C("server_notices", q15.b1.B5(wVar, list, gVar));
        }
        return new cb9("control_request", strB42, b5Var.B(), null, null, 56);
    }

    public static final boolean D(cb9 cb9Var, dz dzVar) {
        String str;
        return (dzVar == null || (str = dzVar.C) == null || !j18.c1.B.H(str) || str.equals(cb9Var.C)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b8  */
    public static final v F(String str) {
        p79.s sVarG;
        Integer numC7;
        if (str.length() <= 2048 && (sVarG = K.G(str)) != null) {
            String str2 = (String) ((p52.bp) sVarG.C()).get(1);
            String str3 = (String) ((p52.bp) sVarG.C()).get(2);
            String str4 = (String) ((p52.bp) sVarG.C()).get(3);
            if (str3.length() <= 253 && (str2.length() != 0 || (p79.x.CG(str3, '.') && str4.length() <= 0))) {
                String lowerCase = str3.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                List listDQ = p79.x.DQ(lowerCase, new char[]{'.'}, 0, 6);
                Character chCN = p79.x.CN((CharSequence) p52.b2.CC(listDQ));
                if (chCN != null && Character.isLetter(chCN.charValue())) {
                    if (listDQ.isEmpty()) {
                        numC7 = p79.b5.C7(str4, 10);
                        if (numC7 != null) {
                        }
                        return new v(str2.equalsIgnoreCase("http") ? 80 : 443, numC7, lowerCase);
                    }
                    Iterator it = listDQ.iterator();
                    while (it.hasNext()) {
                        if (p79.b5.C5((String) it.next(), "xn--", false)) {
                        }
                    }
                    numC7 = p79.b5.C7(str4, 10);
                    if (numC7 != null || numC7.intValue() <= 65535) {
                        return new v(str2.equalsIgnoreCase("http") ? 80 : 443, numC7, lowerCase);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0048  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x007c  */
    /* JADX WARN: Code duplicated, block: B:52:0x007f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0094  */
    /* JADX WARN: Code duplicated, block: B:89:0x0119  */
    public static dm3 G(g73.b bVar, String str, String str2, String str3, boolean z, Map map, List list, String str4, boolean z8, boolean z10, String str5, String str6, boolean z11, String str7, String str8, bn9 bn9Var, int i) {
        if ((i & 128) != 0) {
            str4 = null;
        }
        if ((i & 2048) != 0) {
            str6 = null;
        }
        if ((i & 4096) != 0) {
            z11 = false;
        }
        if ((i & 8192) != 0) {
            str7 = null;
        }
        if ((32768 & i) != 0) {
            str8 = null;
        }
        if ((65536 & i) != 0) {
            bn9Var = null;
        }
        String strD = bVar.B().D();
        String str9 = z ? "allow" : "deny";
        String str10 = null;
        if (str3 != null) {
            if (z || z11) {
                str10 = str3;
            } else {
                Set set = k27.b.B;
                if (str3.equals(k27.c.B.C)) {
                    str10 = str3;
                }
            }
        }
        String str11 = (str3 != null && z && z10) ? str3 : null;
        if (str5 == null || !g18.g.B(str5).equals("45f47011c99ddca7ca563590322208abb7a187729b789abff4e6c1a8aa9ec351")) {
            str5 = null;
        }
        if (str5 == null) {
            if (str6 == null) {
                str6 = null;
                if (bn9Var != null) {
                    str6 = bn9Var.C;
                }
            } else {
                if (!z) {
                    str6 = null;
                }
                if (str6 == null) {
                    str6 = null;
                    if (bn9Var != null) {
                        str6 = bn9Var.C;
                    }
                }
            }
            str5 = null;
            if (str6 != null && str3 != null) {
                Set set2 = k27.b.B;
                if (!str3.equals(k27.c.B.C)) {
                    str5 = str6;
                }
            }
        } else {
            if (str3 != null) {
                Set set3 = k27.b.B;
                if (!str3.equals(k27.c.B.C)) {
                    str5 = null;
                }
            } else {
                str5 = null;
            }
            if (str5 == null) {
                if (str6 == null) {
                    str6 = null;
                    if (bn9Var != null) {
                        str6 = bn9Var.C;
                    }
                } else {
                    if (!z) {
                        str6 = null;
                    }
                    if (str6 == null) {
                        str6 = null;
                        if (bn9Var != null) {
                            str6 = bn9Var.C;
                        }
                    }
                }
                str5 = null;
                if (str6 != null) {
                    Set set4 = k27.b.B;
                    if (!str3.equals(k27.c.B.C)) {
                        str5 = str6;
                    }
                }
            }
        }
        if (!z) {
            map = null;
        } else if (p70.q.H(str3, "mcp__remote-devices__Claude_Browser__request_access")) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            q14.n nVar = (q14.n) map.get("url");
            if (nVar != null) {
            }
            linkedHashMap.put("scope", q14.p.D(z8 ? "site" : "once"));
            map = p52.bl.B5(linkedHashMap);
        } else if (str3 != null) {
            LinkedHashSet linkedHashSet = k27.k.CG;
            if (j78.bx.C9(str3) != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                q14.n nVar2 = (q14.n) map.get("paths");
                if (nVar2 != null) {
                }
                q14.n nVar3 = (q14.n) map.get("reason");
                if (nVar3 != null) {
                }
                q14.n nVar4 = (q14.n) map.get("device");
                if (nVar4 != null) {
                    linkedHashMap2.put("device", nVar4);
                }
                map = p52.bl.B5(linkedHashMap2);
            }
        }
        if (list != null) {
            Set set5 = k27.b.B;
            if (str3 == null) {
                str3 = "";
            }
            if (k27.b.S(str3)) {
                list = null;
            }
        } else {
            list = null;
        }
        String str12 = null;
        if (str8 != null) {
            k32.k kVar = new k32.k(str8);
            if (!z) {
                kVar = null;
            }
            if (kVar != null) {
                str12 = kVar.B;
            }
        }
        if (z) {
            str4 = null;
        } else if (str4 == null) {
            str4 = "Denied by user";
        }
        String str13 = str7;
        String str14 = str4;
        return new dm3(strD, new j18.qj(str, new j18.qk(str9, str2, str10, str11, str5, null, map, list, str13, str12, str14, null, null, 30752)));
    }

    public static final boolean H(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '*' || m90.l2.B4(cCharAt) || p79.x.CG("(),", cCharAt)) {
                return true;
            }
        }
        return false;
    }

    public static final String J(List list) {
        Object next;
        if (list == null) {
            list = p52.b9.CF;
        }
        p78.k kVar = new p78.k(p78.t.C4(p78.t.BR(p78.t.C4(p78.t.BX(p78.t.BR(new p52.b0(list, (byte) 1), new j01.bq((byte) 26)), new j01.bq((byte) 27)), new j01.bq((byte) 28)), new j01.bq((byte) 29)), new l((byte) 0)));
        do {
            next = null;
            if (!kVar.hasNext()) {
                break;
            }
            next = kVar.next();
        } while (p79.x.D1((String) next));
        return (String) next;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    public static final p52.bn K(ArrayList arrayList, Set set) {
        boolean z;
        h34.gf gfVarB7 = B7(arrayList);
        HashSet hashSet = (HashSet) gfVarB7.D;
        b16.m mVar = new b16.m();
        ArrayList arrayList2 = new ArrayList();
        Iterator itF = d54.dz.F(arrayList);
        while (true) {
            ListIterator listIterator = ((p52.bm) itF).CG;
            if (!listIterator.hasPrevious()) {
                return new p52.bn(arrayList2);
            }
            cc3 cc3Var = (cc3) listIterator.previous();
            if (mVar.D(cc3Var) && (cc3Var instanceof cb9)) {
                cb9 cb9Var = (cb9) cc3Var;
                boolean Z = cd2.Z(cb9Var);
                if (!(Z ? (HashSet) gfVarB7.F : (HashSet) gfVarB7.C).contains(cb9Var.C) && !set.contains(cb9Var.C)) {
                    dz dzVarB3 = B3(cb9Var);
                    boolean zH = p70.q.H(dzVarB3 != null ? dzVarB3.B : null, "can_use_tool");
                    if (zH) {
                        z = p52.b2.BQ(hashSet, dzVarB3.C);
                    }
                    boolean z8 = true;
                    if ((!zH || Z(cb9Var)) && !Z) {
                        z8 = false;
                    }
                    boolean z10 = true;
                    if ((!mVar.B || !z8) && (!mVar.C || !Z)) {
                        z10 = false;
                    }
                    if (!z && !z10) {
                        arrayList2.add(cc3Var);
                    }
                }
            }
        }
    }

    public static final String L(dz dzVar) {
        q14.n nVar = dzVar.B0;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        String strB = null;
        if (b9Var != null) {
            if (!b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null) {
                strB = b9Var.B();
            }
        }
        return c68.q.F(strB);
    }

    public static final rt M(dz dzVar) {
        String strB;
        String strB9;
        String strB1;
        String strB2;
        String strB3;
        q14.n nVar = dzVar.B7;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D()) {
            b9Var = null;
        }
        if (b9Var == null || (strB = b9Var.B()) == null) {
            return null;
        }
        Set<String> set = B;
        if ((set instanceof Collection) && set.isEmpty()) {
            return null;
        }
        for (String str : set) {
            if (p70.q.H(dzVar.D, "mcp__" + str + "__" + strB)) {
                q14.n nVar2 = dzVar.B8;
                q14.b4 b4Var = nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null;
                if (b4Var == null) {
                    return null;
                }
                boolean zH = p70.q.H(b4Var.get("always_leads"), q14.p.B(Boolean.TRUE));
                String strC9 = p52.b2.C9(p52.t.C0(new String[]{B1(b4Var, "approve_hint"), B1(b4Var, "always_notice")}), "\n", null, null, null, 62);
                if (strC9.length() == 0) {
                    strC9 = null;
                }
                Object obj = b4Var.get("target");
                q14.b4 b4Var2 = obj instanceof q14.b4 ? (q14.b4) obj : null;
                if (b4Var2 != null) {
                    return new rr(zH, strC9, B9(b4Var2, "icon"), B9(b4Var2, "color"), null);
                }
                Object obj2 = b4Var.get("session_target");
                q14.b4 b4Var3 = obj2 instanceof q14.b4 ? (q14.b4) obj2 : null;
                if (b4Var3 == null) {
                    Object obj3 = b4Var.get("project_access");
                    q14.b4 b4Var4 = obj3 instanceof q14.b4 ? (q14.b4) obj3 : null;
                    if (b4Var4 == null || (strB9 = B9(b4Var4, "project_id")) == null) {
                        return null;
                    }
                    Object obj4 = b4Var.get("wording");
                    q14.b4 b4Var5 = obj4 instanceof q14.b4 ? (q14.b4) obj4 : null;
                    if (b4Var5 == null || (strB1 = B1(b4Var5, "ask")) == null || (strB2 = B1(b4Var5, "note")) == null) {
                        return null;
                    }
                    return new rq(strB9, strB1, strB2);
                }
                Object obj5 = b4Var3.get("rows");
                Iterable iterable = obj5 instanceof q14.f ? (q14.f) obj5 : null;
                Iterable<q14.n> iterable2 = p52.b9.CF;
                if (iterable == null) {
                    iterable = iterable2;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj6 : iterable) {
                    if (obj6 instanceof q14.b4) {
                        arrayList.add(obj6);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj7 = arrayList.get(i);
                    i++;
                    q14.b4 b4Var6 = (q14.b4) obj7;
                    String strB10 = B9(b4Var6, "id");
                    p51.k kVar = null;
                    if (strB10 != null && (strB3 = B1(b4Var6, "label")) != null) {
                        kVar = new p51.k(strB10, strB3);
                    }
                    if (kVar != null) {
                        arrayList2.add(kVar);
                    }
                }
                Map mapBQ = p52.bk.BQ(arrayList2);
                Object obj8 = b4Var3.get("hidden");
                q14.f fVar = obj8 instanceof q14.f ? (q14.f) obj8 : null;
                if (fVar != null) {
                    iterable2 = fVar;
                }
                ArrayList arrayList3 = new ArrayList();
                for (q14.n nVar3 : iterable2) {
                    q14.b9 b9Var2 = nVar3 instanceof q14.b9 ? (q14.b9) nVar3 : null;
                    String strB4 = b9Var2 != null ? b9Var2.B() : null;
                    if (strB4 != null) {
                        arrayList3.add(strB4);
                    }
                }
                return new rr(zH, strC9, B9(b4Var3, "icon"), null, new rs(mapBQ, arrayList3, p70.q.H(B9(b4Var, "kind"), "session_act")));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    public static final String N(dz dzVar) {
        rt rtVarM;
        rs rsVarQN;
        q14.n nVar = dzVar.B8;
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        q14.n nVar2 = b4Var != null ? (q14.n) b4Var.get("title") : null;
        q14.b9 b9Var = nVar2 instanceof q14.b9 ? (q14.b9) nVar2 : null;
        if (b9Var == null) {
            return null;
        }
        if (b9Var.D() && T(dzVar) == null) {
            Set set = k27.b.B;
            String str = dzVar.D;
            if (str == null) {
                str = "";
            }
            if (!k27.c.F.D.contains(str) && ((rtVarM = M(dzVar)) == null || (rsVarQN = rtVarM.QN()) == null || !rsVarQN.D)) {
                b9Var = null;
            }
        } else {
            b9Var = null;
        }
        if (b9Var != null) {
            return b9Var.B();
        }
        return null;
    }

    public static final cq8 P(dz dzVar) {
        String str = dzVar.D;
        if (str == null) {
            return null;
        }
        Set set = cq8.JX;
        q14.n nVar = dzVar.B7;
        dm dmVar = dzVar.BB;
        String str2 = dmVar != null ? dmVar.B : null;
        String str3 = dmVar != null ? dmVar.C : null;
        if (!cq8.JX.contains(str)) {
            return null;
        }
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        String strB = null;
        if (b9Var != null) {
            if (!b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null) {
                strB = b9Var.B();
            }
        }
        if (!p70.q.H(strB, "request_computer_folder") || str2 == null || str3 == null) {
            return null;
        }
        return new cq8(str2, str3);
    }

    public static final cm8 Q(dz dzVar) {
        q14.n nVar = dzVar.B4;
        if (nVar == null) {
            return null;
        }
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        String strB = null;
        if (b9Var != null) {
            if (!b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null) {
                strB = b9Var.B();
            }
        }
        if (strB == null) {
            return null;
        }
        q14.n nVar2 = dzVar.B5;
        String strB2 = null;
        if (nVar2 != null) {
            q14.b9 b9Var2 = nVar2 instanceof q14.b9 ? (q14.b9) nVar2 : null;
            if (b9Var2 != null) {
                if (!b9Var2.D()) {
                    b9Var2 = null;
                }
                if (b9Var2 != null) {
                    strB2 = b9Var2.B();
                }
            }
        }
        return new cm8(strB, strB2);
    }

    public static final cv3 R(dz dzVar) {
        String strB1;
        String strB2;
        q14.n nVar = dzVar.B6;
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        if (b4Var == null) {
            return null;
        }
        String strB9 = B9(b4Var, "allow_kind");
        bn9 bn9Var = null;
        if (strB9 != null && (strB2 = B1(b4Var, "allow")) != null) {
            bn9Var = new bn9(strB2, strB9, true);
        }
        String strB10 = B9(b4Var, "never_kind");
        bn9 bn9Var2 = null;
        if (strB10 != null && (strB1 = B1(b4Var, "never")) != null) {
            bn9Var2 = new bn9(strB1, strB10, false);
        }
        return new cv3(bn9Var, bn9Var2);
    }

    public static final String S(dz dzVar) {
        q14.n nVar = dzVar.V;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D()) {
            b9Var = null;
        }
        if (b9Var != null) {
            return b9Var.B();
        }
        return null;
    }

    public static final String T(dz dzVar) {
        q14.n nVar = dzVar.W;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D() || !p70.q.H(S(dzVar), "session_pair_offer") || !p52.b2.BQ(C, dzVar.D)) {
            b9Var = null;
        }
        if (b9Var != null) {
            return b9Var.B();
        }
        return null;
    }

    public static final String V(dz dzVar) {
        String strB;
        q14.n nVar = dzVar.Z;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D()) {
            b9Var = null;
        }
        if (b9Var == null || (strB = b9Var.B()) == null) {
            return null;
        }
        k32.cm cmVar = k32.cm.B;
        String strH = k32.cm.H(strB);
        if (strH != null) {
            return strH;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    public static final String W(dz dzVar) {
        String strB;
        String strS = S(dzVar);
        q14.n nVar = dzVar.X;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            strB = null;
        } else {
            if (!b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null) {
                strB = b9Var.B();
            } else {
                strB = null;
            }
        }
        p79.v vVar = df4.B;
        if (strB == null) {
            return null;
        }
        if (!p70.q.H(strS, "worded_connector_ask")) {
            strB = null;
        }
        if (strB == null) {
            return null;
        }
        k32.cm cmVar = k32.cm.B;
        String strH = k32.cm.H(strB);
        if (strH != null) {
            return strH;
        }
        return null;
    }

    public static final dd8 X(String str, dz dzVar) {
        String strB;
        String str2 = dzVar.C;
        if (str2 == null) {
            return null;
        }
        if (!p70.q.H(dzVar.B, "can_use_tool")) {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        String str3 = dzVar.D;
        if (p70.q.H(str3, "AskUserQuestion")) {
            j18.c0 c0VarJ = j18.c1.J(dzVar.K);
            if (c0VarJ != null) {
                return new d70(new b43(str, str2, c0VarJ));
            }
            return null;
        }
        if (!p70.q.H(str3, "ExitPlanMode") || (strB = b54.B(dzVar.K)) == null) {
            return null;
        }
        return new db3(new b53(str, str2, strB));
    }

    public static final boolean Z(cb9 cb9Var) {
        if (!j18.c1.B.H(cb9Var.C)) {
            return false;
        }
        dz dzVarB3 = B3(cb9Var);
        return p70.q.H(dzVarB3 != null ? dzVarB3.D : null, "AskUserQuestion");
    }
}
