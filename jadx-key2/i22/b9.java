package i22;

import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import d54.ss;
import d98.fq;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b9 {
    public static final String[] B = {"Host", "Content-Length", "Transfer-Encoding", "Connection", "Accept-Encoding"};

    public static void B(StringBuilder sb, String str) {
        int i;
        int length = str.length();
        int i24 = 0;
        while (i24 < length) {
            char cCharAt = str.charAt(i24);
            if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && !(('0' <= cCharAt && cCharAt < ':') || cCharAt == '*' || cCharAt == '-' || cCharAt == '.' || cCharAt == '_'))) {
                i = i24 + 1;
                while (i < length) {
                    char cCharAt2 = str.charAt(i);
                    if (('a' <= cCharAt2 && cCharAt2 < '{') || (('A' <= cCharAt2 && cCharAt2 < '[') || (('0' <= cCharAt2 && cCharAt2 < ':') || cCharAt2 == '*' || cCharAt2 == '-' || cCharAt2 == '.' || cCharAt2 == '_'))) {
                        break;
                    } else {
                        i++;
                    }
                }
                C(sb, str, i24, i);
            } else {
                i = i24 + 1;
                sb.append(str.charAt(i24));
            }
            i24 = i;
        }
    }

    public static void C(StringBuilder sb, String str, int i, int i24) {
        q41.l lVar = new q41.l();
        lVar.G6(str, i, i24);
        while (!lVar.DZ()) {
            byte b = lVar.readByte();
            sb.append('%');
            sb.append("0123456789ABCDEF".charAt((b & 255) >> 4));
            sb.append("0123456789ABCDEF".charAt(b & 15));
        }
    }

    public static void D(Object obj, String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!J(str.charAt(i))) {
                throw new IllegalArgumentException(("Content-Type of " + str2 + " of " + obj + " has a character HTTP cannot carry at index " + i).toString());
            }
        }
        if (bq.C(str)) {
            return;
        }
        f62.bs.K("Content-Type of ", str2, " of ", obj, " is not a media type (type/subtype, then parameters)");
    }

    public static void F(String str, bh bhVar, String str2, String str3) {
        if (str.equalsIgnoreCase("Content-Type")) {
            StringBuilder sb = new StringBuilder("Content-Type is set from the body's media type, not by ");
            sb.append(str3);
            sb.append(" (");
            sb.append(bhVar);
            sb.append(" ");
            p99.d.B5(ss.P(sb, str2, ")"));
            return;
        }
        if (str.equalsIgnoreCase("Content-Encoding")) {
            StringBuilder sb2 = new StringBuilder("Content-Encoding is set by bytesBody()'s contentEncoding argument or by gzipBody(), not by ");
            sb2.append(str3);
            sb2.append(" (");
            sb2.append(bhVar);
            sb2.append(" ");
            p99.d.B5(ss.P(sb2, str2, ")"));
            return;
        }
        if (str.equalsIgnoreCase("Cookie")) {
            StringBuilder sb3 = new StringBuilder("Cookie is written by the cookie layer, not by ");
            sb3.append(str3);
            sb3.append(" (");
            sb3.append(bhVar);
            sb3.append(" ");
            p99.d.B5(ss.P(sb3, str2, ")"));
            return;
        }
        for (int i = 0; i < 5; i++) {
            String str4 = B[i];
            if (str.equalsIgnoreCase(str4)) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str4);
                sb4.append(" is written by the engine, not by ");
                sb4.append(str3);
                sb4.append(" (");
                sb4.append(bhVar);
                p99.d.B5(j7.b.W(sb4, " ", str2, ")"));
                return;
            }
        }
        if (str.length() <= 0) {
            StringBuilder sb5 = new StringBuilder("Empty header name from ");
            sb5.append(str3);
            sb5.append(" (");
            sb5.append(bhVar);
            sb5.append(" ");
            p99.d.B5(ss.P(sb5, str2, ")"));
            return;
        }
        int length = str.length();
        for (int i24 = 0; i24 < length; i24++) {
            char cCharAt = str.charAt(i24);
            if ('!' > cCharAt || cCharAt >= 127) {
                StringBuilder sbX = j7.b.X(i24, "A header name from ", str3, " has a character HTTP cannot carry at index ", " (");
                sbX.append(bhVar);
                sbX.append(" ");
                sbX.append(str2);
                sbX.append(")");
                throw new IllegalArgumentException(sbX.toString().toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    public static String G(String str, String str2, Object obj) {
        boolean z;
        int length = str2.length();
        for (int i = 0; i < length; i++) {
            if (!J(str2.charAt(i))) {
                StringBuilder sb = new StringBuilder("Header ");
                sb.append(str);
                sb.append(" of ");
                sb.append(obj);
                sb.append(" has a character HTTP cannot carry at index ");
                p99.d.B5(fq.M(sb, " of its value", i));
                return null;
            }
        }
        int length2 = str2.length() - 1;
        int i24 = 0;
        boolean z8 = false;
        while (i24 <= length2) {
            int i39 = length2;
            if (!z8) {
                i39 = i24;
            }
            char cCharAt = str2.charAt(i39);
            if (cCharAt != ' ') {
                z = cCharAt == '\t';
            }
            if (z8) {
                if (!z) {
                    break;
                }
                length2--;
            } else if (z) {
                i24++;
            } else {
                z8 = true;
            }
        }
        return fq.J(length2, 1, i24, str2);
    }

    public static final boolean H(String str) {
        return p79.b5.C5(str, "https://", false) || p79.b5.C5(str, "http://", false);
    }

    public static final boolean J(char c) {
        if (c != '\t') {
            return ' ' <= c && c < 127;
        }
        return true;
    }

    public static boolean K(char c, String str) {
        return c <= ' ' || c == 127 || c >= 128 || p79.x.CW(str, c, 0, 6) != -1;
    }

    public static final d27.b L(boolean z, int i, p69.g gVar) {
        if (!z || i != 409) {
            return null;
        }
        String str = (String) gVar.invoke("x-claude-error-code");
        boolean z8 = gVar.invoke("x-mcp-upstream-content-type") != null;
        if (!p70.q.H(str, "account_mismatch") || z8) {
            return null;
        }
        return M();
    }

    public static final d27.b M() {
        return new d27.b(400, new ClaudeApiError$OtherApiError("refused_as_another_account", null, 400, null, null, null, null, null, null, null, null, 8184), (p80.j) null, 12);
    }
}
