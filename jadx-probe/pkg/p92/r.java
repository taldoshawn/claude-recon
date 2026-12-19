package p92;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends s {
    public final Throwable B;

    public r(Throwable th) {
        this.B = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return p70.q.H(this.B, ((r) obj).B);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.B;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p92.s
    public final String toString() {
        return "Closed(" + this.B + ')';
    }
}
