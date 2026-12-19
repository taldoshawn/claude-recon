package e32;

/* JADX INFO: loaded from: classes.dex */
public final class nl extends p2 implements nm {
    public final String B;
    public final c84.d3 C;
    public final String D;
    public final String F;
    public final k26.bh G;
    public final boolean H;
    public final boolean J;
    public final String K;
    public final String L;
    public final String M;

    public nl(String str, c84.d3 d3Var, String str2, String str3, k26.bh bhVar, boolean z, boolean z8, String str4, String str5, String str6) {
        this.B = str;
        this.C = d3Var;
        this.D = str2;
        this.F = str3;
        this.G = bhVar;
        this.H = z;
        this.J = z8;
        this.K = str4;
        this.L = str5;
        this.M = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nl)) {
            return false;
        }
        nl nlVar = (nl) obj;
        return p70.q.H(this.B, nlVar.B) && p70.q.H(this.C, nlVar.C) && p70.q.H(this.D, nlVar.D) && p70.q.H(this.F, nlVar.F) && p70.q.H(this.G, nlVar.G) && this.H == nlVar.H && this.J == nlVar.J && p70.q.H(this.K, nlVar.K) && p70.q.H(this.L, nlVar.L) && p70.q.H(this.M, nlVar.M);
    }

    public final int hashCode() {
        int iF = e8.l.F(((this.B.hashCode() * 31) + this.C.hashCode()) * 31, 31, this.D);
        String str = this.F;
        int iHashCode = (iF + (str != null ? str.hashCode() : 0)) * 31;
        k26.bh bhVar = this.G;
        int iJ = d2.fn.J(d2.fn.J((iHashCode + (bhVar != null ? bhVar.hashCode() : 0)) * 31, 31, this.H), 31, this.J);
        String str2 = this.K;
        int iHashCode2 = (iJ + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.L;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.M;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }
}
