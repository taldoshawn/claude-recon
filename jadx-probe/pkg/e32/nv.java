package e32;

/* JADX INFO: loaded from: classes.dex */
public final class nv extends p2 implements ng {
    public final String B;
    public final k26.bh C;
    public final c84.d3 D;
    public final String F;
    public final m6 G;
    public final q8 H;
    public final String J;
    public final boolean K;
    public final p80.n L;

    public nv(String str, k26.bh bhVar, c84.d3 d3Var, String str2, m6 m6Var, q8 q8Var, String str3, boolean z, p80.n nVar) {
        this.B = str;
        this.C = bhVar;
        this.D = d3Var;
        this.F = str2;
        this.G = m6Var;
        this.H = q8Var;
        this.J = str3;
        this.K = z;
        this.L = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nv)) {
            return false;
        }
        nv nvVar = (nv) obj;
        return p70.q.H(this.B, nvVar.B) && p70.q.H(this.C, nvVar.C) && p70.q.H(this.D, nvVar.D) && p70.q.H(this.F, nvVar.F) && p70.q.H(this.G, nvVar.G) && this.H.equals(nvVar.H) && p70.q.H(this.J, nvVar.J) && this.K == nvVar.K && p70.q.H(this.L, nvVar.L);
    }

    public final int hashCode() {
        String str = this.B;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        k26.bh bhVar = this.C;
        int iHashCode2 = (iHashCode + (bhVar != null ? bhVar.hashCode() : 0)) * 31;
        c84.d3 d3Var = this.D;
        int iHashCode3 = (iHashCode2 + (d3Var != null ? d3Var.hashCode() : 0)) * 31;
        String str2 = this.F;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        m6 m6Var = this.G;
        int iHashCode5 = (((iHashCode4 + (m6Var != null ? m6Var.hashCode() : 0)) * 31) + this.H.hashCode()) * 31;
        String str3 = this.J;
        int iJ = d2.fn.J((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.K);
        p80.n nVar = this.L;
        return iJ + (nVar != null ? nVar.hashCode() : 0);
    }
}
