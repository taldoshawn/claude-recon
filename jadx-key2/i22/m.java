package i22;

import d54.ss;
import dalvik.annotation.optimization.NeverInline;
import e89.sm;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static final String[] B2 = new String[0];
    public final bh B;
    public boolean B0;
    public boolean B1;
    public final String C;
    public String D;
    public String[] F;
    public int G;
    public boolean[] H;
    public String[] J;
    public int K;
    public String[] L;
    public int M;
    public bx N;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public boolean W;
    public p80.j X;
    public p80.j Z;

    public m(bh bhVar, String str) {
        this.B = bhVar;
        this.C = str;
    }

    @NeverInline
    public static String[] B(String[] strArr, int i, String str, String str2) {
        if (strArr == null) {
            strArr = new String[4];
        } else if (i + 2 > strArr.length) {
            strArr = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        strArr[i] = str;
        strArr[i + 1] = str2;
        return strArr;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0170  */
    public final n C() {
        int i;
        c9 c9Var;
        char cCharAt;
        int iCW;
        String str = this.C;
        boolean zH = b9.H(str);
        bh bhVar = this.B;
        if (!zH) {
            int i24 = 0;
            if (!p79.b5.C5(str, "//", false)) {
                while (i24 < str.length() && (cCharAt = str.charAt(i24)) != '#' && cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?') {
                            break;
                        }
                        if (cCharAt == '{' && (iCW = p79.x.CW(str, '}', i24, 4)) != -1) {
                            i24 = iCW;
                        }
                        i24 -= -1;
                    }
                }
            }
            sm.L(bhVar, " \"", str, "\": a path template must start with lower-case http:// or https://, or be a path on the base URL's host: no leading //, and no ':' in its first segment (write ./ before such a segment)");
            return null;
        }
        int iCW2 = p79.x.CW(str, '?', 0, 6);
        if (iCW2 != -1 && p79.x.CW(str, '{', iCW2, 4) != -1) {
            p99.d.B5(ss.N("URL query string in \"", str, "\" must not have a {placeholder}; use query() for dynamic query parameters"));
            return null;
        }
        bx bxVar = this.N;
        bh bhVar2 = bh.CF;
        if (bxVar != null && bhVar == bhVar2) {
            p99.d.B5(ss.N("GET \"", str, "\" cannot carry a request body"));
            return null;
        }
        if (this.D != null && this.G != 0) {
            f62.bs.K("An issued-path request has no placeholders to bind (", bhVar, " ", str, ")");
            return null;
        }
        if (p79.x.CW(str, '#', 0, 6) != -1) {
            sm.L(bhVar, " \"", str, "\": a path template must not contain '#', because nothing after it would be sent; write a literal '#' as %23");
            return null;
        }
        if (p79.x.CW(str, '\\', 0, 6) != -1) {
            sm.L(bhVar, " \"", str, "\": a path template must not contain a backslash: HTTP stacks disagree on it, and in a path some read it as '/', which can send the request to another host; write %5C for a literal one");
            return null;
        }
        String str2 = this.D;
        if (str2 != null && p79.x.CG(str2, '#')) {
            f62.bs.K("An issued path must not carry a raw '#' (", bhVar, " ", str, ")");
            return null;
        }
        boolean z = this.W;
        if (z) {
            bx bxVar2 = this.N;
            if (!(bxVar2 instanceof bw) && !(bxVar2 instanceof bt)) {
                throw new IllegalArgumentException(("gzipBody() needs a JSON or bytes body to compress; " + bhVar + " " + str + " has " + (bxVar2 == null ? "no body" : "a multipart body")).toString());
            }
        }
        if (z) {
            bx bxVar3 = this.N;
            bt btVar = bxVar3 instanceof bt ? (bt) bxVar3 : null;
            if ((btVar != null ? btVar.D : null) != null) {
                f62.bs.K("gzipBody() would compress bytes that bytesBody() says are already encoded; remove gzipBody() or the contentEncoding argument (", bhVar, " ", str, ")");
                return null;
            }
        }
        if (this.B1 && (this.N == null || this.B0)) {
            f62.bs.K("oneShot() needs a body and cannot be combined with safeToResend() (", bhVar, " ", str, ")");
            return null;
        }
        String str3 = this.D;
        String[] strArr = this.F;
        int i39 = this.G;
        String[] strArr2 = B2;
        if (strArr == null) {
            strArr = strArr2;
        } else if (strArr.length != i39) {
            strArr = (String[]) Arrays.copyOf(strArr, i39);
        }
        boolean[] zArr = this.H;
        boolean[] zArrCopyOf = zArr != null ? Arrays.copyOf(zArr, this.G / 2) : null;
        String[] strArr3 = this.J;
        int i100 = this.K;
        if (strArr3 == null) {
            strArr3 = strArr2;
        } else if (strArr3.length != i100) {
            strArr3 = (String[]) Arrays.copyOf(strArr3, i100);
        }
        String[] strArr4 = this.L;
        int i101 = this.M;
        if (strArr4 != null) {
            strArr2 = strArr4;
            if (strArr4.length != i101) {
                strArr2 = (String[]) Arrays.copyOf(strArr4, i101);
            }
        }
        bx bxVar4 = this.N;
        boolean z8 = this.P;
        boolean z10 = this.Q;
        boolean z11 = this.R;
        boolean z12 = this.S;
        boolean z13 = this.T;
        boolean z14 = this.V;
        boolean z15 = this.W;
        boolean z16 = this.B1;
        p80.j jVar = this.X;
        p80.j jVar2 = this.Z;
        if (!this.B0) {
            i = bhVar == bhVar2 ? 2 : 1;
        }
        if (jVar == null && jVar2 == null) {
            c9Var = i == 1 ? c9.F : c9.G;
        } else {
            c9Var = new c9(jVar, jVar2, i);
        }
        return new n(bhVar, this.C, str3, strArr, zArrCopyOf, strArr3, strArr2, bxVar4, z8, z10, z11, z12, z13, z14, z15, z16, c9Var);
    }

    public final void D(String str, String str2, q41.p pVar) {
        if (this.N == null) {
            this.N = new bt(str, str2, pVar);
        } else {
            f62.bs.K("A request has one body (", this.B, " ", this.C, ")");
        }
    }

    public final void F(long j, String str) {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.MILLISECONDS;
        long jW = p80.l.W(1, mVar);
        if (new p80.j(j).compareTo(new p80.j(p80.l.W(Integer.MAX_VALUE, mVar))) > 0 || new p80.j(j).compareTo(new p80.j(jW)) < 0) {
            String strB7 = p80.j.B7(j);
            StringBuilder sb = new StringBuilder(str);
            sb.append(" of ");
            sb.append(this.B);
            sb.append(" ");
            sb.append(this.C);
            p99.d.B5(ss.P(sb, " must be between 1 ms and 2147483647 ms (just under 25 days), not ", strB7));
        }
    }

    public final void G(long j) {
        F(j, "deadline");
        this.Z = new p80.j(j);
    }

    public final void H(String str, String str2) {
        bh bhVar = this.B;
        String str3 = this.C;
        b9.F(str, bhVar, str3, "header()");
        String[] strArr = this.L;
        if (strArr != null) {
            p76.l lVarV = p76.v.V(p76.v.X(0, this.M), 2);
            int i = lVarV.CF;
            int i24 = lVarV.CG;
            int i39 = lVarV.CH;
            if ((i39 > 0 && i <= i24) || (i39 < 0 && i24 <= i)) {
                while (!p79.b5.BX(strArr[i], str)) {
                    if (i != i24) {
                        i += i39;
                    }
                }
                StringBuilder sb = new StringBuilder("Header ");
                sb.append(str);
                sb.append(" is added twice (");
                sb.append(bhVar);
                sb.append(" ");
                p99.d.B5(ss.P(sb, str3, ")"));
                return;
            }
        }
        this.L = B(strArr, this.M, str, str2);
        this.M += 2;
    }

    public final void J(long j) {
        F(j, "idleTimeout");
        this.X = new p80.j(j);
    }

    public final void K(Object obj, q09.j jVar) {
        if (this.N == null) {
            this.N = new bw(obj, jVar);
        } else {
            f62.bs.K("A request has one body (", this.B, " ", this.C, ")");
        }
    }

    public final void L(List list) {
        bx bxVar = this.N;
        String str = this.C;
        bh bhVar = this.B;
        if (bxVar != null) {
            f62.bs.K("A request has one body (", bhVar, " ", str, ")");
        } else if (list.isEmpty()) {
            f62.bs.K("A multipart body has at least one part (", bhVar, " ", str, ")");
        } else {
            this.N = new bv(p52.b2.DT(list));
        }
    }

    public final void M(String str, String str2) {
        N(str, str2);
        int i = this.G / 2;
        int i24 = i - 1;
        boolean[] zArrCopyOf = this.H;
        if (zArrCopyOf == null) {
            zArrCopyOf = new boolean[Math.max(2, i)];
        }
        if (zArrCopyOf.length <= i24) {
            zArrCopyOf = Arrays.copyOf(zArrCopyOf, Math.max(zArrCopyOf.length * 2, i));
        }
        zArrCopyOf[i24] = true;
        this.H = zArrCopyOf;
    }

    @NeverInline
    public final void N(String str, String str2) {
        this.F = B(this.F, this.G, str, str2);
        this.G += 2;
    }

    public final void P(Integer num, String str) {
        if (num != null) {
            S(str, String.valueOf(num.intValue()));
        }
    }

    public final void Q(Long l, String str) {
        if (l != null) {
            S(str, String.valueOf(l.longValue()));
        }
    }

    public final void R(String str, Boolean bool) {
        if (bool != null) {
            S(str, String.valueOf(bool.booleanValue()));
        }
    }

    public final void S(String str, String str2) {
        if (str2 == null) {
            return;
        }
        this.J = B(this.J, this.K, str, str2);
        this.K += 2;
    }
}
