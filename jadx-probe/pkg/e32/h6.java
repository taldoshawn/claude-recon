package e32;

/* JADX INFO: loaded from: classes.dex */
public final class h6 implements k47.cc {
    public final String B;
    public final long C;
    public final long D;
    public final String F;
    public final String G;
    public final boolean H;
    public final String J;
    public final boolean K;
    public final int L;
    public final g65.k M;
    public final long N;

    public h6(String str, long j, long j30, String str2, String str3, boolean z, String str4, boolean z8, int i) {
        long jG;
        this.B = str;
        this.C = j;
        this.D = j30;
        this.F = str2;
        this.G = str3;
        this.H = z;
        this.J = str4;
        this.K = z8;
        this.L = i;
        g65.k kVarB = k47.cd.B(str, j, str2, false);
        this.M = kVarB;
        if (str2.length() == 0) {
            int iJ = n4.br.J(j);
            jG = n4.bg.B(iJ, iJ);
        } else {
            jG = kVarB.G(n4.br.J(j));
        }
        this.N = jG;
    }

    @Override // k47.cc
    public final String B() {
        return this.G;
    }

    @Override // k47.cc
    public final long C() {
        return this.N;
    }

    public final h6 D(String str) {
        if (str.equals(this.G)) {
            return this;
        }
        int length = str.length();
        long jB = n4.bg.B(length, length);
        return new h6(str, jB, jB, "", str, false, null, this.K, 0);
    }

    public final h6 F(String str, String str2, boolean z, n4.br brVar) {
        long jC;
        String str3 = this.B;
        int length = str3.length() - p79.x.FM(str3).toString().length();
        int length2 = str3.length() - p79.x.FJ(str3).toString().length();
        long j = this.C;
        Integer numValueOf = null;
        if (!z) {
            if (p79.b5.BW(str, str3, false)) {
                numValueOf = Integer.valueOf(str.length() - str3.length());
            } else if (!p79.x.D1(str3) && n4.br.J(j) >= length && n4.br.H(j) <= str3.length() - length2 && p79.b5.BW(str, p79.x.FG(str3).toString(), false)) {
                numValueOf = Integer.valueOf((str.length() - p79.x.FG(str3).toString().length()) - length);
            }
        }
        int length3 = str.length();
        long jB = n4.bg.B(length3, length3);
        if (brVar != null) {
            int iJ = n4.br.J(j);
            jC = n4.bg.B(iJ, iJ);
        } else {
            jC = jB;
            if (numValueOf != null) {
                jC = k1.C(j, numValueOf.intValue());
            }
        }
        boolean z8 = true;
        if ((n4.br.J(jC) != 0 || n4.br.H(jC) != str.length()) && !p70.q.H(str2, str)) {
            z8 = false;
        }
        if (brVar != null) {
            jB = brVar.B;
        } else {
            n4.br brVar2 = null;
            if (numValueOf != null) {
                brVar2 = new n4.br(k1.C(this.D, numValueOf.intValue()));
            }
            if (brVar2 != null) {
                jB = brVar2.B;
            }
        }
        if (!p70.q.H(str2, str)) {
            str2 = null;
        }
        return new h6(str, jC, jB, this.F, str, z8, str2, this.K, this.L);
    }
}
