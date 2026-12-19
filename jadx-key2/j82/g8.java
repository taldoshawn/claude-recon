package j82;

/* JADX INFO: loaded from: classes6.dex */
public final class g8 {
    public final String B;

    public /* synthetic */ g8(String str) {
        this.B = str;
    }

    public static final /* synthetic */ g8 B(String str) {
        return new g8(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g8) {
            return p70.q.H(this.B, ((g8) obj).B);
        }
        return false;
    }

    public final int hashCode() {
        return this.B.hashCode();
    }

    public final String toString() {
        return "ScreensOpening";
    }
}
