package d08;

/* JADX INFO: loaded from: classes2.dex */
public final class bm {
    public final String B;

    public final boolean equals(Object obj) {
        if (obj instanceof bm) {
            return this.B.equals(((bm) obj).B);
        }
        return false;
    }

    public final int hashCode() {
        return this.B.hashCode();
    }

    public final String toString() {
        return e8.l.P(this.B.length(), "McpClientRosterToken(", " chars)");
    }
}
