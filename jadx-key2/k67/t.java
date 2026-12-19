package k67;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean J;
    public final boolean K;

    public t(boolean z, boolean z8, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.B = z;
        this.C = z8;
        this.D = z10;
        this.F = z11;
        this.G = z12;
        this.H = z13;
        this.J = z14;
        this.K = z15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.B == tVar.B && this.C == tVar.C && this.D == tVar.D && this.F == tVar.F && this.G == tVar.G && this.H == tVar.H && this.J == tVar.J && this.K == tVar.K;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.K) + d2.fn.J(d2.fn.J(d2.fn.J(d2.fn.J(d2.fn.J(d2.fn.J(Boolean.hashCode(this.B) * 31, 31, this.C), 31, this.D), 31, this.F), 31, this.G), 31, this.H), 31, this.J);
    }

    public /* synthetic */ t() {
        this(false, false, false, false, false, false, false, false);
    }
}
