package f60;

/* JADX INFO: loaded from: classes.dex */
public final class hj {
    public static final hj F = new hj(p84.k.CG, false, false);
    public final p83.f B;
    public final boolean C;
    public final boolean D;

    public hj(p83.f fVar, boolean z, boolean z8) {
        this.B = fVar;
        this.C = z;
        this.D = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hj)) {
            return false;
        }
        hj hjVar = (hj) obj;
        return p70.q.H(this.B, hjVar.B) && this.C == hjVar.C && this.D == hjVar.D;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.D) + d2.fn.J(this.B.hashCode() * 31, 31, this.C);
    }
}
