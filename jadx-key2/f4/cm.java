package f4;

/* JADX INFO: loaded from: classes.dex */
public final class cm {
    public final int B;

    public static int B(boolean z, boolean z8, boolean z10, boolean z11, boolean z12) {
        return (z8 ? 2 : 0) | (z ? 1 : 0) | (z10 ? 4 : 0) | (z11 ? 8 : 0) | (z12 ? 16 : 0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cm) {
            return this.B == ((cm) obj).B;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.B);
    }

    public final String toString() {
        return e8.l.P(this.B, "MenuItemsAvailability(value=", ")");
    }
}
