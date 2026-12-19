package g04;

/* JADX INFO: loaded from: classes2.dex */
public final class bb {
    public final Long B;
    public final long C;

    public bb(Long l, long j) {
        this.B = l;
        this.C = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb)) {
            return false;
        }
        bb bbVar = (bb) obj;
        return p70.q.H(this.B, bbVar.B) && this.C == bbVar.C;
    }

    public final int hashCode() {
        Long l = this.B;
        return ((l != null ? l.hashCode() : 0) * 31) + Long.hashCode(this.C);
    }
}
