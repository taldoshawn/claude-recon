package c84;

/* JADX INFO: loaded from: classes.dex */
public final class bn {
    public final int B;

    public final boolean equals(Object obj) {
        if (obj instanceof bn) {
            return this.B == ((bn) obj).B;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.B);
    }

    public final String toString() {
        return e8.l.P(this.B, "ClientContentWidth(dp=", ")");
    }
}
