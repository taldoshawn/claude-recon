package i22;

import com.anthropic.claude.networking.http.PathArgumentException;
import d54.ss;
import d98.fq;
import e89.sm;
import java.io.EOFException;
import java.util.ArrayList;
import m90.jk;

/* JADX INFO: loaded from: classes2.dex */
public final class n {
    public final bh B;
    public final String C;
    public final String D;
    public final String[] F;
    public final boolean[] G;
    public final String[] H;
    public final String[] J;
    public final bx K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public final boolean T;
    public final c9 V;

    public n(bh bhVar, String str, String str2, String[] strArr, boolean[] zArr, String[] strArr2, String[] strArr3, bx bxVar, boolean z, boolean z8, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, c9 c9Var) {
        this.B = bhVar;
        this.C = str;
        this.D = str2;
        this.F = strArr;
        this.G = zArr;
        this.H = strArr2;
        this.J = strArr3;
        this.K = bxVar;
        this.L = z;
        this.M = z8;
        this.N = z10;
        this.P = z11;
        this.Q = z12;
        this.R = z13;
        this.S = z14;
        this.T = z15;
        this.V = c9Var;
    }

    public static void B(StringBuilder sb, String str, String[] strArr) {
        if (strArr.length == 0) {
            return;
        }
        sb.append(str);
        sb.append('[');
        int i = 0;
        int iBW = jk.BW(0, strArr.length - 1, 2);
        if (iBW >= 0) {
            while (true) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(strArr[i]);
                if (i == iBW) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        sb.append(']');
    }

    public static n G(n nVar, String[] strArr) {
        return new n(nVar.B, nVar.C, nVar.D, nVar.F, nVar.G, nVar.H, strArr, nVar.K, nVar.L, nVar.M, nVar.N, nVar.P, nVar.Q, nVar.R, nVar.S, nVar.T, nVar.V);
    }

    public final boolean C() {
        return this.D != null;
    }

    public final String D() throws EOFException {
        CharSequence charSequenceSubSequence;
        int i;
        int i24;
        int i39;
        String string = this.D;
        if (string == null) {
            String[] strArr = this.F;
            int iBW = jk.BW(0, strArr.length - 1, 2);
            string = this.C;
            boolean[] zArr = this.G;
            int i100 = 0;
            if (iBW >= 0) {
                while (true) {
                    String str = strArr[i100];
                    int i101 = i100 + 2;
                    p76.l lVarV = p76.v.V(p76.v.X(i101, strArr.length), 2);
                    int i102 = lVarV.CF;
                    int i103 = lVarV.CG;
                    int i104 = lVarV.CH;
                    if ((i104 > 0 && i102 <= i103) || (i104 < 0 && i103 <= i102)) {
                        while (true) {
                            if (p70.q.H(strArr[i102], str)) {
                                p99.d.B5(fq.B5("path argument {", str, "} is bound more than once for template \"", string, "\""));
                                return null;
                            }
                            if (i102 == i103) {
                                break;
                            }
                            i102 += i104;
                        }
                    }
                    bh bhVar = this.B;
                    if (zArr == null || !zArr[i100 / 2]) {
                        String str2 = strArr[i100 + 1];
                        if (str2.length() > 0 && !str2.equals(".")) {
                            if (!str2.equals("..")) {
                                for (int i105 = 0; i105 < str2.length(); i105++) {
                                    if (p79.x.CG("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789._~-", str2.charAt(i105))) {
                                    }
                                }
                            }
                        }
                        StringBuilder sb = new StringBuilder("path argument {");
                        sb.append(str);
                        sb.append("} of ");
                        sb.append(bhVar);
                        sb.append(" ");
                        throw new PathArgumentException(ss.P(sb, string, " is not a plain identifier"));
                    }
                    String str3 = strArr[i100 + 1];
                    if (str3.length() == 0 || str3.equals(".") || str3.equals("..")) {
                        StringBuilder sb2 = new StringBuilder("path argument {");
                        sb2.append(str);
                        sb2.append("} of ");
                        sb2.append(bhVar);
                        sb2.append(" ");
                        throw new PathArgumentException(ss.P(sb2, string, " is empty or a dot-segment"));
                    }
                    if (i100 == iBW) {
                        break;
                    }
                    i100 = i101;
                }
            }
            if (strArr.length != 0 || p79.x.CW(string, '{', 0, 6) != -1) {
                int length = strArr.length / 2;
                boolean[] zArr2 = new boolean[length];
                StringBuilder sb3 = new StringBuilder(string.length() + (length * 40));
                int i106 = 0;
                while (true) {
                    int iCW = p79.x.CW(string, '{', i106, 4);
                    if (iCW == -1) {
                        sb3.append((CharSequence) string, i106, string.length());
                        for (int i107 = 0; i107 < length; i107 -= -1) {
                            if (!zArr2[i107]) {
                                p99.d.B5(fq.B5("path argument {", strArr[i107 * 2], "} does not appear in template \"", string, "\""));
                                return null;
                            }
                        }
                        string = sb3.toString();
                        break;
                    }
                    int iCW2 = p79.x.CW(string, '}', iCW, 4);
                    if (iCW2 == -1) {
                        p99.d.B5(ss.N("template \"", string, "\" has an unclosed placeholder"));
                        return null;
                    }
                    int i108 = iCW + 1;
                    int iBW2 = jk.BW(0, strArr.length - 1, 2);
                    int i109 = 0;
                    if (iBW2 < 0) {
                        i109 = -1;
                        break;
                    }
                    while (true) {
                        String str4 = strArr[i109];
                        if (str4.length() == iCW2 - i108 && string.regionMatches(i108, str4, 0, str4.length())) {
                            break;
                        }
                        if (i109 == iBW2) {
                            i109 = -1;
                            break;
                        }
                        i109 += 2;
                    }
                    if (i109 == -1) {
                        p99.d.B5(ss.N("template \"", string, "\" has a placeholder that no path() or opaquePath() call bound"));
                        return null;
                    }
                    sb3.append((CharSequence) string, i106, iCW);
                    if (zArr == null || !zArr[i109 / 2]) {
                        sb3.append(strArr[i109 + 1]);
                    } else {
                        String str5 = strArr[i109 + 1];
                        int length2 = str5.length();
                        int i110 = 0;
                        while (i110 < length2) {
                            char cCharAt = str5.charAt(i110);
                            if (p79.x.CG("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789._~-", cCharAt) || cCharAt == '+') {
                                i39 = i110 + 1;
                                sb3.append(str5.charAt(i110));
                            } else {
                                i39 = i110 + 1;
                                while (i39 < length2) {
                                    char cCharAt2 = str5.charAt(i39);
                                    if (p79.x.CG("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789._~-", cCharAt2) || cCharAt2 == '+') {
                                        break;
                                    }
                                    i39++;
                                }
                                q41.l lVar = new q41.l();
                                lVar.G6(str5, i110, i39);
                                while (!lVar.DZ()) {
                                    byte b = lVar.readByte();
                                    sb3.append('%');
                                    sb3.append("0123456789ABCDEF".charAt((b & 255) >> 4));
                                    sb3.append("0123456789ABCDEF".charAt(b & 15));
                                }
                            }
                            i110 = i39;
                        }
                    }
                    zArr2[i109 / 2] = true;
                    i106 = iCW2 + 1;
                }
            }
        }
        int length3 = string.length() - 1;
        if (length3 < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i111 = length3 - 1;
            char cCharAt3 = string.charAt(length3);
            if (cCharAt3 != ' ' && cCharAt3 != '\t' && cCharAt3 != '\n' && cCharAt3 != '\f' && cCharAt3 != '\r') {
                charSequenceSubSequence = string.subSequence(0, length3 + 1);
                break;
            }
            length3 = i111;
            if (i111 < 0) {
                charSequenceSubSequence = "";
                break;
            }
        }
        String string2 = charSequenceSubSequence.toString();
        int iCW3 = p79.x.CW(string2, '?', 0, 6);
        if (iCW3 == -1) {
            iCW3 = string2.length();
        }
        int length4 = string2.length();
        int i112 = 0;
        while (true) {
            if (i112 >= length4) {
                i112 = -1;
                break;
            }
            if (b9.K(string2.charAt(i112), i112 >= iCW3 ? "\"'<>" : "\"<>^`{}|")) {
                break;
            }
            i112 -= -1;
        }
        if (i112 != -1) {
            StringBuilder sb4 = new StringBuilder(string2.length() + 16);
            sb4.append((CharSequence) string2, 0, i112);
            int iMax = Math.max(i112, iCW3);
            int i113 = i112;
            while (i113 < iMax) {
                if (b9.K(string2.charAt(i113), "\"<>^`{}|")) {
                    i24 = i113 + 1;
                    while (i24 < iMax && b9.K(string2.charAt(i24), "\"<>^`{}|")) {
                        i24 -= -1;
                    }
                    b9.C(sb4, string2, i113, i24);
                } else {
                    i24 = i113 + 1;
                    sb4.append(string2.charAt(i113));
                }
                i113 = i24;
            }
            int iMax2 = Math.max(i112, iCW3);
            int length5 = string2.length();
            while (iMax2 < length5) {
                if (b9.K(string2.charAt(iMax2), "\"'<>")) {
                    i = iMax2 + 1;
                    while (i < length5 && b9.K(string2.charAt(i), "\"'<>")) {
                        i -= -1;
                    }
                    b9.C(sb4, string2, iMax2, i);
                } else {
                    i = iMax2 + 1;
                    sb4.append(string2.charAt(iMax2));
                }
                iMax2 = i;
            }
            string = sb4.toString();
        } else if (string2.length() != string.length()) {
            string = string2;
        }
        String[] strArr2 = this.H;
        if (strArr2.length == 0) {
            return string;
        }
        StringBuilder sb5 = new StringBuilder(t6.b8.J(strArr2.length, 40, 2, string.length()));
        sb5.append(string);
        char c = p79.x.CW(string, '?', 0, 6) == -1 ? '?' : '&';
        int iBW3 = jk.BW(0, strArr2.length - 1, 2);
        int i114 = 0;
        if (iBW3 >= 0) {
            while (true) {
                sb5.append(c);
                b9.B(sb5, strArr2[i114]);
                sb5.append('=');
                b9.B(sb5, strArr2[i114 + 1]);
                if (i114 == iBW3) {
                    break;
                }
                i114 += 2;
                c = '&';
            }
        }
        return sb5.toString();
    }

    public final n F(String str, String str2) {
        b9.F(str, this.B, this.C, "withHeader()");
        String[] strArr = this.J;
        int length = strArr.length / 2;
        for (int i = 0; i < length; i++) {
            if (p79.b5.BX(strArr[i * 2], str)) {
                sm.L(this, " already has a ", str, " header, so another cannot be added");
                return null;
            }
        }
        c13.q qVar = new c13.q(3);
        qVar.C(strArr);
        qVar.B(str);
        qVar.B(str2);
        ArrayList arrayList = qVar.B;
        return G(this, (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.B.name());
        sb.append(' ');
        sb.append(this.C);
        B(sb, " path=", this.F);
        B(sb, " query=", this.H);
        B(sb, " headers=", this.J);
        bx bxVar = this.K;
        if (bxVar != null) {
            sb.append(" body=");
            sb.append(bxVar);
        }
        if (this.S) {
            sb.append(" gzip");
        }
        if (this.T) {
            sb.append(" oneShot");
        }
        return sb.toString();
    }
}
