package k67;

import d54.ss;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bt {
    public static final Set B;
    public static final LinkedHashSet C;

    static {
        Set setD9 = p52.t.D9(new String[]{"p", "div", "li", "ul", "ol", "h1", "h2", "h3", "h4", "h5", "h6", "blockquote", "tr", "table", "hr"});
        B = setD9;
        C = p52.bs.B8(setD9, p52.t.D9(new String[]{"span", "font", "big", "small", "sup", "sub", "s", "strike", "del", "tt", "code", "cite", "dfn", "img", "mark", "center", "td", "th"}));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    public static final String B(String str, LinkedHashSet linkedHashSet, boolean z) {
        boolean z8;
        if (p79.x.CW(str, '&', 0, 6) < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            if (str.charAt(i) == '&') {
                int i24 = i + 1;
                int i39 = i24;
                while (i39 < str.length() && (Character.isLetterOrDigit(str.charAt(i39)) || str.charAt(i39) == '#')) {
                    i39++;
                }
                String strSubstring = str.substring(i24, i39);
                if (i39 < str.length()) {
                    z8 = str.charAt(i39) == ';';
                }
                String strB = z8 ? g26.b.B(strSubstring) : null;
                if (strB != null) {
                    sb.append(strB);
                    i = i39 + 1;
                } else if (strSubstring.length() != 0 && (z8 || z)) {
                    if (p79.b5.C5(strSubstring, "#", false)) {
                        if (z8 || strSubstring.length() > 1) {
                            linkedHashSet.add("a numbered character reference");
                        }
                    } else if (z8) {
                        linkedHashSet.add("a named character reference, withheld");
                    } else if (g26.b.B(strSubstring) != null) {
                        linkedHashSet.add("a character reference without its ;");
                    }
                }
            }
            sb.append(str.charAt(i));
            i++;
        }
        return sb.toString();
    }

    public static final void C(LinkedHashSet linkedHashSet, StringBuilder sb, String str) {
        String strB = B(str, linkedHashSet, true);
        int length = strB.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strB.charAt(i);
            if (cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ') {
                char cCharAt2 = sb.length() != 0 ? sb.charAt(sb.length() - 1) : '\n';
                if (cCharAt2 != ' ' && cCharAt2 != '\n') {
                    sb.append(' ');
                }
            } else {
                sb.append(cCharAt);
            }
        }
    }

    public static final void D(LinkedHashMap linkedHashMap, StringBuilder sb, ArrayList arrayList, p77.c cVar) {
        bs bsVar;
        int i;
        ArrayList arrayList2 = (ArrayList) linkedHashMap.get(cVar);
        if (arrayList2 == null || (bsVar = (bs) p52.b7.BL(arrayList2)) == null || (i = bsVar.B) >= sb.length()) {
            return;
        }
        arrayList.add(new c1(bsVar.C, i, sb.length()));
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:169:0x0280  */
    /* JADX WARN: Code duplicated, block: B:175:0x0297  */
    /* JADX WARN: Code duplicated, block: B:177:0x029f  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:181:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:186:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00eb  */
    public static br F(String str) {
        int i;
        boolean z;
        boolean z8;
        int i24;
        int i39;
        String strN;
        StringBuilder sb = new StringBuilder(str.length());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int iD3 = p79.x.D3(str, '>', 0, 6);
        int i100 = 0;
        boolean z10 = true;
        while (i100 < str.length()) {
            int iCW = p79.x.CW(str, '<', i100, 4);
            if (iCW < 0 || iCW > iD3) {
                C(linkedHashSet, sb, str.substring(i100));
                if (iCW < 0 || (i = iCW + 1) >= str.length() || (!Character.isLetter(str.charAt(i)) && str.charAt(i) != '/')) {
                    break;
                    break;
                    break;
                }
                linkedHashSet.add("a tag that has no end");
                break;
            }
            C(linkedHashSet, sb, str.substring(i100, iCW));
            i100 = iCW + 1;
            char cCharAt = str.charAt(i100);
            fs fsVar = null;
            if (p79.b5.C4(str, "<!--", iCW, false)) {
                int iCX = z10 ? p79.x.CX(str, "-->", iCW + 4, false, 4) : -1;
                if (iCX < 0) {
                    z10 = false;
                } else {
                    fsVar = new fs(null, i100, i100, iCX + 2, false);
                }
                if (fsVar == null) {
                    linkedHashSet.add("a tag that has no end");
                }
            } else if (Character.isLetter(cCharAt) || cCharAt == '/' || cCharAt == '!' || cCharAt == '?') {
                int iMin = Math.min(str.length(), iCW + 8193);
                int i101 = i100;
                if (str.charAt(i100) == '/') {
                    i101 = iCW + 2;
                    while (true) {
                        int i102 = i101;
                        if (i102 >= iMin || !H(str.charAt(i102))) {
                            break;
                        }
                        i101++;
                    }
                }
                int i103 = i101;
                while (i103 < iMin && !H(str.charAt(i103)) && str.charAt(i103) != '>' && str.charAt(i103) != '/') {
                    i103++;
                }
                if (i103 < iMin) {
                    z = str.charAt(i103) == '/';
                }
                int i104 = i103;
                boolean z11 = false;
                String strSubstring = null;
                while (true) {
                    if (i104 < iMin) {
                        char cCharAt2 = str.charAt(i104);
                        if (cCharAt2 == '>') {
                            if (!z) {
                                z8 = z11;
                            }
                            fsVar = new fs(strSubstring, i101, i103, i104, z8);
                            break;
                        }
                        z11 = cCharAt2 == '/';
                        if (H(cCharAt2)) {
                            i24 = i104 + 1;
                        } else {
                            int i105 = i104;
                            if (cCharAt2 != '/') {
                                while (i105 < iMin && str.charAt(i105) != '=' && str.charAt(i105) != '>' && str.charAt(i105) != '/' && !H(str.charAt(i105))) {
                                    i105++;
                                }
                                i24 = i105;
                                while (i24 < iMin && H(str.charAt(i24))) {
                                    i24++;
                                }
                                if (i24 < iMin && str.charAt(i24) == '=') {
                                    int i106 = i24 + 1;
                                    while (i106 < iMin && H(str.charAt(i106))) {
                                        i106++;
                                    }
                                    if (i106 >= iMin || !(str.charAt(i106) == '\"' || str.charAt(i106) == '\'')) {
                                        i39 = i106;
                                        while (i39 < iMin && !H(str.charAt(i39)) && str.charAt(i39) != '>') {
                                            i39++;
                                        }
                                        i24 = i39;
                                    } else {
                                        char cCharAt3 = str.charAt(i106);
                                        i106++;
                                        i39 = i106;
                                        while (i39 < iMin && str.charAt(i39) != cCharAt3) {
                                            i39++;
                                        }
                                        if (i39 < iMin) {
                                            i24 = i39 + 1;
                                        }
                                    }
                                    if (strSubstring == null && str.regionMatches(true, i104, "href", 0, 4) && i105 - i104 == 4) {
                                        strSubstring = str.substring(i106, i39);
                                    }
                                }
                            } else {
                                i24 = i104 + 1;
                            }
                        }
                        i104 = i24;
                    }
                    fsVar = null;
                    break;
                }
                if (fsVar == null) {
                    linkedHashSet.add("a tag that has no end");
                }
            }
            if (fsVar == null) {
                C(linkedHashSet, sb, "<");
            } else {
                String str2 = fsVar.F;
                boolean z12 = cCharAt == '/';
                String lowerCase = "";
                if (cCharAt != '!' && cCharAt != '?') {
                    lowerCase = str.substring(fsVar.B, fsVar.C).toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != -891980137) {
                    if (iHashCode != 0) {
                        if (iHashCode != 105) {
                            if (iHashCode != 117) {
                                if (iHashCode != 3152) {
                                    if (iHashCode != 3240) {
                                        if (iHashCode != 97) {
                                            if (iHashCode == 98 && lowerCase.equals("b")) {
                                                G(linkedHashSet, linkedHashMap, sb, arrayList, bv.CH, z12, fsVar.G);
                                            }
                                        } else if (lowerCase.equals("a")) {
                                            if (z12) {
                                                D(linkedHashMap, sb, arrayList, p70.b8.B(bx.class));
                                            } else if (str2 != null) {
                                                if (p79.x.CG(str2, '<')) {
                                                    linkedHashSet.add("a tag that has no end");
                                                }
                                                G(linkedHashSet, linkedHashMap, sb, arrayList, new bx(B(str2, linkedHashSet, false)), false, fsVar.G);
                                            }
                                        }
                                    } else if (lowerCase.equals("em")) {
                                        G(linkedHashSet, linkedHashMap, sb, arrayList, bw.CH, z12, fsVar.G);
                                    }
                                    if (C.contains(lowerCase)) {
                                        strN = ss.N("the tag <", lowerCase, ">");
                                    } else {
                                        strN = "a tag whose name is withheld";
                                    }
                                    linkedHashSet.add(strN);
                                    if (B.contains(lowerCase) && sb.length() > 0 && sb.charAt(sb.length() - 1) != '\n') {
                                        sb.append('\n');
                                    }
                                } else if (!lowerCase.equals("br")) {
                                    if (C.contains(lowerCase)) {
                                        strN = ss.N("the tag <", lowerCase, ">");
                                    } else {
                                        strN = "a tag whose name is withheld";
                                    }
                                    linkedHashSet.add(strN);
                                    if (B.contains(lowerCase)) {
                                        sb.append('\n');
                                    }
                                } else if (!z12) {
                                    sb.append('\n');
                                }
                            } else if (lowerCase.equals("u")) {
                                G(linkedHashSet, linkedHashMap, sb, arrayList, bz.CH, z12, fsVar.G);
                            } else {
                                if (C.contains(lowerCase)) {
                                    strN = ss.N("the tag <", lowerCase, ">");
                                } else {
                                    strN = "a tag whose name is withheld";
                                }
                                linkedHashSet.add(strN);
                                if (B.contains(lowerCase)) {
                                    sb.append('\n');
                                }
                            }
                        } else if (lowerCase.equals("i")) {
                            G(linkedHashSet, linkedHashMap, sb, arrayList, bw.CH, z12, fsVar.G);
                        } else {
                            if (C.contains(lowerCase)) {
                                strN = ss.N("the tag <", lowerCase, ">");
                            } else {
                                strN = "a tag whose name is withheld";
                            }
                            linkedHashSet.add(strN);
                            if (B.contains(lowerCase)) {
                                sb.append('\n');
                            }
                        }
                    } else if (!lowerCase.equals("")) {
                        if (C.contains(lowerCase)) {
                            strN = ss.N("the tag <", lowerCase, ">");
                        } else {
                            strN = "a tag whose name is withheld";
                        }
                        linkedHashSet.add(strN);
                        if (B.contains(lowerCase)) {
                            sb.append('\n');
                        }
                    }
                } else if (lowerCase.equals("strong")) {
                    G(linkedHashSet, linkedHashMap, sb, arrayList, bv.CH, z12, fsVar.G);
                } else {
                    if (C.contains(lowerCase)) {
                        strN = ss.N("the tag <", lowerCase, ">");
                    } else {
                        strN = "a tag whose name is withheld";
                    }
                    linkedHashSet.add(strN);
                    if (B.contains(lowerCase)) {
                        sb.append('\n');
                    }
                }
                i100 = fsVar.D + 1;
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            p77.c cVar = (p77.c) entry.getKey();
            ArrayList arrayList2 = (ArrayList) entry.getValue();
            while (!arrayList2.isEmpty()) {
                D(linkedHashMap, sb, arrayList, cVar);
            }
        }
        return new br(sb.toString(), p52.b2.DD(arrayList, p55.c.B(new k56.c5((byte) 28), new k56.c5((byte) 29))), p52.b2.DT(linkedHashSet));
    }

    public static final void G(LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap, StringBuilder sb, ArrayList arrayList, c0 c0Var, boolean z, boolean z8) {
        if (z) {
            D(linkedHashMap, sb, arrayList, p70.b8.B(c0Var.getClass()));
            return;
        }
        if (z8) {
            linkedHashSet.add("a tag that closes itself");
            return;
        }
        p70.h hVarB = p70.b8.B(c0Var.getClass());
        Object arrayList2 = linkedHashMap.get(hVarB);
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
            linkedHashMap.put(hVarB, arrayList2);
        }
        ((Collection) arrayList2).add(new bs(sb.length(), c0Var));
    }

    public static final boolean H(char c) {
        return c == ' ' || c == '\n' || c == '\r' || c == '\t';
    }
}
