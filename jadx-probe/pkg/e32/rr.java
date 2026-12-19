package e32;

/* JADX INFO: loaded from: classes.dex */
public final class rr {
    public final boolean B;
    public final boolean C;
    public final r4 D;

    public rr(boolean z, boolean z8, r4 r4Var) {
        this.B = z;
        this.C = z8;
        this.D = r4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr)) {
            return false;
        }
        rr rrVar = (rr) obj;
        return this.B == rrVar.B && this.C == rrVar.C && p70.q.H(this.D, rrVar.D);
    }

    public final int hashCode() {
        int iJ = d2.fn.J(Boolean.hashCode(this.B) * 31, 31, this.C);
        r4 r4Var = this.D;
        return iJ + (r4Var != null ? r4Var.hashCode() : 0);
    }
}
