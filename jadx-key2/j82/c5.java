package j82;

/* JADX INFO: loaded from: classes5.dex */
public final class c5 extends g51.c {
    public final int B;
    public final boolean C;

    public c5(int i, boolean z) {
        this.B = i;
        this.C = z;
    }

    public static c5 B38(c5 c5Var) {
        return new c5(c5Var.B, false);
    }

    public final boolean B39() {
        return this.C;
    }

    public final int B40() {
        return this.B;
    }

    public final String toString() {
        String strD = p70.b8.B(c5.class).D();
        return strD == null ? "" : strD;
    }
}
