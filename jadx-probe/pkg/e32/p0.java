package e32;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends p2 implements ng {
    public final m6 B;
    public final String C;
    public final boolean D;
    public final p80.n F;

    public p0(m6 m6Var, String str, boolean z, p80.n nVar) {
        this.B = m6Var;
        this.C = str;
        this.D = z;
        this.F = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return p70.q.H(this.B, p0Var.B) && p70.q.H(this.C, p0Var.C) && this.D == p0Var.D && p70.q.H(this.F, p0Var.F);
    }

    public final int hashCode() {
        m6 m6Var = this.B;
        int iHashCode = (m6Var != null ? m6Var.hashCode() : 0) * 31;
        String str = this.C;
        int iJ = d2.fn.J((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.D);
        p80.n nVar = this.F;
        return iJ + (nVar != null ? nVar.hashCode() : 0);
    }
}
