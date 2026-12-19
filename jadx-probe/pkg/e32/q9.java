package e32;

/* JADX INFO: loaded from: classes.dex */
public final class q9 {
    public final boolean B;
    public final boolean C;
    public final boolean D;

    public q9(boolean z, boolean z8, boolean z10) {
        this.B = z;
        this.C = z8;
        this.D = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9)) {
            return false;
        }
        q9 q9Var = (q9) obj;
        return this.B == q9Var.B && this.C == q9Var.C && this.D == q9Var.D;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.D) + d2.fn.J(Boolean.hashCode(this.B) * 31, 31, this.C);
    }
}
