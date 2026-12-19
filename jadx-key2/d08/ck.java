package d08;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ck {
    public static final List B = p52.v.T("sk-", "sk_", "aiza", "ghp_", "gho_", "ghu_", "ghs_", "ghr_", "github_pat_", "hf_", "whsec_", "figd_", "glpat-", "gocspx-", "xoxb-");
    public static final Set C = p52.t.D9(new String[]{"sk-", "aiza"});
    public static final p79.v D = new p79.v("[a-z0-9]{20,}");
    public static final p79.v F = new p79.v("xn--(?:[a-z]+-)?[a-z0-9]+");

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessInstructionsVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Payload for fill-array not found at 0x01f8
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.initJumps(ProcessInstructionsVisitor.java:112)
        	at jadx.core.dex.visitors.ProcessInstructionsVisitor.visit(ProcessInstructionsVisitor.java:41)
        */
    public static final java.lang.String B(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d08.ck.B(java.lang.String):java.lang.String");
    }

    public static final boolean C(String str) {
        i7.f fVar = new i7.f(p79.v.D(D, str));
        while (true) {
            if (!fVar.hasNext()) {
                return false;
            }
            p79.q qVar = (p79.q) fVar.next();
            String value = qVar.getValue();
            for (int i = 0; i < value.length(); i++) {
                char cCharAt = value.charAt(i);
                if ('a' <= cCharAt && cCharAt < '{') {
                    String value2 = qVar.getValue();
                    for (int i24 = 0; i24 < value2.length(); i24++) {
                        if (D(value2.charAt(i24))) {
                            return true;
                        }
                    }
                    break;
                }
            }
        }
    }

    public static final boolean D(char c) {
        return '0' <= c && c < ':';
    }

    public static final boolean F(String str) {
        String strDH = p79.x.DH(str, ".");
        if (!p79.x.CG(strDH, ':')) {
            List<String> listDQ = p79.x.DQ(strDH, new char[]{'.'}, 0, 6);
            int size = listDQ.size();
            List<String> list = B;
            if (size == 1) {
                if (!p79.b5.C5(strDH, "xn--", false)) {
                    if (G(strDH) && (list == null || !list.isEmpty())) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (p79.b5.C5(strDH, (String) it.next(), false)) {
                            }
                        }
                        if (C(strDH)) {
                        }
                    } else if (C(strDH)) {
                    }
                    return true;
                }
            } else if (!listDQ.isEmpty()) {
                for (String str2 : listDQ) {
                    if (G(str2) && (list == null || !list.isEmpty())) {
                        for (String str3 : list) {
                            if (p79.b5.C5(str2, str3, false) && (!C.contains(str3) || C(str2))) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean G(String str) {
        int i = 0;
        for (int i24 = 0; i24 < str.length(); i24++) {
            if (!Character.isLowSurrogate(str.charAt(i24))) {
                i++;
            }
        }
        return i >= 20;
    }
}
