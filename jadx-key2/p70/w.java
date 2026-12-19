package p70;

/* JADX INFO: loaded from: classes6.dex */
public final class w implements g {
    public final Class B;

    public w(Class cls) {
        this.B = cls;
    }

    @Override // p70.g
    public final Class B() {
        return this.B;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return q.H(this.B, ((w) obj).B);
        }
        return false;
    }

    public final int hashCode() {
        return this.B.hashCode();
    }

    public final String toString() {
        return this.B.toString() + " (Kotlin reflection is not available)";
    }
}
