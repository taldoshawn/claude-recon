package e32;

/* JADX INFO: loaded from: classes.dex */
public final class nz extends p2 implements nm {
    public final String B;

    public nz(String str) {
        this.B = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof nz) && this.B.equals(((nz) obj).B);
        }
        return true;
    }

    public final int hashCode() {
        return this.B.hashCode();
    }
}
