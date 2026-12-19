package f60;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final b D = new b(0, null);
    public final int B;
    public final Long C;

    public b(int i, Long l) {
        this.B = i;
        this.C = l;
    }

    public final int B() {
        return this.B;
    }

    public final Long C() {
        return this.C;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.B == bVar.B && p70.q.H(this.C, bVar.C);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.B) * 31;
        Long l = this.C;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }
}
