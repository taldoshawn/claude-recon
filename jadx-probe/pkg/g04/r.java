package g04;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements z {
    public final c92.b9 CF;

    public r(c92.b9 b9Var) {
        this.CF = b9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && p70.q.H(this.CF, ((r) obj).CF);
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }
}
