package e32;

/* JADX INFO: loaded from: classes.dex */
public final class nk extends p2 implements nm {
    public final String B;

    public nk(String str) {
        this.B = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nk) && p70.q.H(this.B, ((nk) obj).B);
    }

    public final int hashCode() {
        String str = this.B;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
