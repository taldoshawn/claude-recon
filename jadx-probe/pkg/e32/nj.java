package e32;

/* JADX INFO: loaded from: classes.dex */
public final class nj extends p2 implements nm {
    public final String B;

    public nj(String str) {
        this.B = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nj) && p70.q.H(this.B, ((nj) obj).B);
    }

    public final int hashCode() {
        String str = this.B;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
