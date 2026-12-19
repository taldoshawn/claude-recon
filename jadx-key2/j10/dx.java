package j10;

import d54.ss;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class dx {
    public static final Set B = p52.t.D9(new String[]{"system-reminder", "task-notification", "agent-notification", "bash-notification", "slack_context", "uploaded_files", "available-deferred-tools", "new-diagnostics", "critical_user_preferences_reminder", "persisted-output", "local-command-caveat", "tick", "goal", "mcp-resource", "mcp-resource-update", "mcp-polling-update", "teammate-message", "channel-message", "launch-selected-element", "connected_office_files", "thinking", "ide_opened_file", "ide_selection", "ide_diagnostics", "browser_instruction", "cell", "cell_type", "language", "bash-input", "bash-stdout", "bash-stderr", "command-message", "command-args", "local-command-stdout", "local-command-stderr", "no-action-needed", "comprehensive-mode-instructions", "cu_window_hints", "widget_context_hint", "preview-annotation-context", "tools-used-before-summary"});
    public static final p51.p C = p51.j.D(new j02.l(14));
    public static final Set D = p52.v.B1("tool_use_error");
    public static final p51.p F = p51.j.D(new j02.l(15));
    public static final p51.p G = p51.j.D(new j02.l(16));
    public static final p51.p H = p51.j.D(new j02.l(17));
    public static final p51.p J = p51.j.D(new j02.l(18));
    public static final p51.p K = p51.j.D(new j02.l(19));
    public static final List L = p52.v.T("[Request interrupted by user for tool use]", "[Request interrupted by user]");
    public static final ArrayList M;

    static {
        List<String> listT = p52.v.T("command-message", "command-args");
        ArrayList arrayList = new ArrayList(p52.b3.B5(listT, 10));
        for (String str : listT) {
            d98.fq.B1(ss.N("<", str, ">"), ss.N("</", str, ">"), arrayList);
        }
        M = arrayList;
    }

    public static boolean B(Character ch) {
        if (ch != null) {
            return Character.isLetterOrDigit(ch.charValue()) || ch.charValue() == '_' || ch.charValue() == '-';
        }
        return false;
    }

    public static String C(String str) {
        Object obj;
        Object obj2;
        p79.s sVarC = ((p79.v) C.getValue()).C(str, 0);
        if (sVarC == null || !p79.x.D1(p79.x.F8(str, sVarC.D().CF))) {
            return null;
        }
        String strSubstring = str.substring(sVarC.D().CG + 1);
        Object obj3 = ((p52.bp) sVarC.C()).get(1);
        int length = 0;
        while (true) {
            obj = obj3;
            if (length < strSubstring.length()) {
                if (!p79.x.CG(" \t\n\u000b\f\r", strSubstring.charAt(length))) {
                    ArrayList arrayList = M;
                    int size = arrayList.size();
                    int i = 0;
                    do {
                        obj2 = null;
                        if (i >= size) {
                            break;
                        }
                        obj2 = arrayList.get(i);
                        i++;
                    } while (!p79.b5.C4(strSubstring, (String) ((p51.k) obj2).CF, length, false));
                    p51.k kVar = (p51.k) obj2;
                    obj = null;
                    if (kVar == null) {
                        break;
                    }
                    String str2 = (String) kVar.CF;
                    String str3 = (String) kVar.CG;
                    int iCX = p79.x.CX(strSubstring, str3, str2.length() + length, false, 4);
                    if (iCX == -1) {
                        break;
                    }
                    length = iCX + str3.length();
                } else {
                    length++;
                }
            } else {
                break;
            }
        }
        return (String) obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (p79.b5.C5("pr-created", r3, true) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static j10.dv D(java.lang.String r6, int r7) {
        /*
            int r3 = r7 + 1
            int r0 = r6.length()
            r5 = 0
            if (r3 >= r0) goto L14
            char r0 = r6.charAt(r3)
            r1 = 47
            if (r0 != r1) goto L14
            int r3 = r7 + 2
            r5 = 1
        L14:
            int r2 = N(r6, r3)
            java.lang.String r3 = r6.substring(r3, r2)
            int r0 = r6.length()
            java.util.Set r4 = j10.dx.B
            if (r2 != r0) goto L63
            int r0 = r3.length()
            if (r0 == 0) goto La6
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            boolean r0 = r4 instanceof java.util.Collection
            r1 = 0
            if (r0 == 0) goto L3a
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L51
        L3a:
            java.util.Iterator r6 = r4.iterator()
        L3e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r6.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = p79.b5.C5(r0, r3, r1)
            if (r0 == 0) goto L3e
            goto La6
        L51:
            java.lang.String r0 = "routine_summary"
            boolean r0 = p79.b5.C5(r0, r3, r1)
            if (r0 != 0) goto La6
            java.lang.String r0 = "pr-created"
            r1 = 1
            boolean r0 = p79.b5.C5(r0, r3, r1)
            if (r0 == 0) goto L93
            goto La6
        L63:
            boolean r0 = r4.contains(r3)
            if (r0 == 0) goto L93
            r1 = 62
            if (r5 == 0) goto L7b
            char r6 = r6.charAt(r2)
            if (r6 != r1) goto L93
            j10.dq r0 = new j10.dq
            int r1 = r2 + 1
            r0.<init>(r1)
            return r0
        L7b:
            char r0 = r6.charAt(r2)
            if (r0 != r1) goto L89
            j10.dr r0 = new j10.dr
            int r1 = r2 + 1
            r0.<init>(r3, r1)
            return r0
        L89:
            char r0 = r6.charAt(r2)
            boolean r0 = m90.l2.B4(r0)
            if (r0 != 0) goto L96
        L93:
            j10.dt r0 = j10.dt.CH
            return r0
        L96:
            r0 = 4
            int r6 = p79.x.CW(r6, r1, r2, r0)
            r0 = -1
            if (r6 == r0) goto La6
            j10.dr r0 = new j10.dr
            int r1 = r6 + 1
            r0.<init>(r3, r1)
            return r0
        La6:
            j10.ds r0 = j10.ds.CH
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.dx.D(java.lang.String, int):j10.dv");
    }

    public static String F(String str) {
        return L(P(i93.m.BH(str)));
    }

    public static String G(String str) {
        return !p79.x.CG(str, '<') ? M(str) : M(((p79.v) H.getValue()).K(P(i93.m.BH(str)), "$1"));
    }

    public static String H(String str, boolean z) {
        String strM = str;
        if (z && p79.x.CF(str, "</", false)) {
            strM = ((p79.v) F.getValue()).M(str, "$1");
        }
        String strL = L(Q(strM, D, true));
        if (strL.length() == p79.x.CQ(str) && p79.x.CK(str, '\t') && p79.b5.C7(p79.x.F0(strL, '\n', strL), 10) != null) {
            return str;
        }
        return L.contains(strL) ? "" : strL;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    public static String J(String str) {
        String strD;
        String str2;
        String strD2;
        if (!L.contains(str)) {
            LinkedHashMap linkedHashMapB = dl.B(str);
            if (linkedHashMapB == null) {
                strD = null;
            } else {
                if (linkedHashMapB.containsKey("skill-format")) {
                    linkedHashMapB = null;
                }
                if (linkedHashMapB == null || (str2 = (String) linkedHashMapB.get("command-name")) == null || (strD2 = dl.D(str2)) == null) {
                    strD = null;
                } else {
                    if (strD2.length() == 0) {
                        strD2 = null;
                    }
                    if (strD2 != null) {
                        String str3 = (String) linkedHashMapB.get("command-args");
                        if (str3 == null) {
                            str3 = "";
                        }
                        strD = dl.D(strD2 + " " + R(dl.D(str3)));
                    } else {
                        strD = null;
                    }
                }
            }
            String str4 = strD;
            if (strD == null) {
                str4 = str;
            }
            String string = p79.x.FG(p79.x.DJ(R(L(k33.b3.B(str4))), "<create-pr-command>", "</create-pr-command>")).toString();
            if ((!p79.x.CF(str, "<bash-stdout>", false) && !p79.x.CF(str, "<bash-stderr>", false)) || !((p79.v) K.getValue()).H(string)) {
                if (strD == null) {
                    p79.s sVarC = ((p79.v) C.getValue()).C(string, 0);
                    String str5 = sVarC != null ? (String) ((p52.bp) sVarC.C()).get(1) : null;
                    if (str5 != null) {
                        string = str5;
                    }
                }
                if (string.length() != 0) {
                    return string;
                }
            }
        }
        return null;
    }

    public static int K(String str, int i) {
        while (i < str.length() && m90.l2.B4(str.charAt(i))) {
            i++;
        }
        return i;
    }

    public static String L(String str) {
        return p79.x.FG(Q(str, B, false)).toString();
    }

    public static String M(String str) {
        StringBuilder sb = new StringBuilder();
        int iK = 0;
        while (true) {
            int iCW = p79.x.CW(str, '<', iK, 4);
            if (iCW == -1) {
                sb.append((CharSequence) str, iK, str.length());
                String string = sb.toString();
                return L.contains(string) ? "" : p79.x.FG(string).toString();
            }
            sb.append((CharSequence) str, iK, iCW);
            dv dvVarD = D(str, iCW);
            if (dvVarD instanceof dr) {
                dr drVar = (dr) dvVarD;
                int iCX = p79.x.CX(str, ss.N("</", drVar.B, ">"), drVar.C, false, 4);
                if (iCX != -1) {
                    iK = K(str, iCX + drVar.B.length() + 3);
                } else {
                    int i = drVar.C;
                    while (true) {
                        int iCX2 = p79.x.CX(str, "</", i, false, 4);
                        if (iCX2 == -1) {
                            break;
                        }
                        if (D(str, iCX2) instanceof dq) {
                            sb.setLength(0);
                            break;
                        }
                        i = iCX2 - (-1);
                    }
                    iK = str.length();
                }
            } else if (dvVarD instanceof dq) {
                sb.setLength(0);
                iK = K(str, ((dq) dvVarD).B);
            } else if (dvVarD.equals(ds.CH)) {
                iK = str.length();
            } else {
                if (!dvVarD.equals(dt.CH)) {
                    o80.k.X();
                    return null;
                }
                sb.append('<');
                iK = iCW + 1;
            }
        }
    }

    public static int N(String str, int i) {
        while (i < str.length() && (Character.isLetterOrDigit(str.charAt(i)) || str.charAt(i) == '_' || str.charAt(i) == '-')) {
            i++;
        }
        return i;
    }

    public static String P(String str) {
        return !p79.x.CF(str, "</", false) ? str : k33.b1.B9((p79.v) G.getValue(), str, new i98.b8(str, (byte) 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [p52.b9] */
    public static String Q(String str, Set set, boolean z) {
        ?? arrayList;
        if (p79.x.CF(str, "</", false)) {
            arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int iCW = p79.x.CW(str, '<', 0, 6);
            while (iCW != -1) {
                int i = iCW + 1;
                int iN = N(str, i);
                String strSubstring = str.substring(i, iN);
                if (set.contains(strSubstring) && !linkedHashSet.contains(strSubstring) && iN < str.length() && (str.charAt(iN) == '>' || m90.l2.B4(str.charAt(iN)))) {
                    int iCW2 = p79.x.CW(str, '>', iN, 4) + 1;
                    if (iCW2 == 0) {
                        break;
                    }
                    int iCX = p79.x.CX(str, ss.N("</", strSubstring, ">"), iCW2, false, 4);
                    if (iCX == -1) {
                        linkedHashSet.add(strSubstring);
                    } else {
                        iN = z7.d.D(iCX, 3, strSubstring);
                        arrayList.add(new dw(iCW, iCW2, iCX, iN));
                    }
                }
                iCW = p79.x.CW(str, '<', iN, 4);
            }
        } else {
            arrayList = p52.b9.CF;
        }
        if (arrayList.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int iK = 0;
        for (dw dwVar : arrayList) {
            sb.append((CharSequence) str, iK, dwVar.B);
            if (z) {
                sb.append((CharSequence) str, dwVar.C, dwVar.D);
            }
            iK = dwVar.F;
            if (!z) {
                iK = K(str, iK);
            }
        }
        sb.append((CharSequence) str, iK, str.length());
        return sb.toString();
    }

    public static String R(String str) {
        if (!p79.x.CF(str, "</pasted_content", false)) {
            return str;
        }
        List listDQ = p79.x.DQ(str, new char[]{'\n'}, 0, 6);
        p79.v vVar = (p79.v) J.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listDQ) {
            if (!vVar.H((CharSequence) obj)) {
                arrayList.add(obj);
            }
        }
        return p52.b2.C9(arrayList, "\n", null, null, null, 62);
    }
}
