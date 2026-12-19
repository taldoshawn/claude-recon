package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class h1 extends g51.c {
    public final String B;
    public final int C;
    public final q1 D;

    public h1(String str, int i, q1 q1Var) {
        this.B = str;
        this.C = i;
        this.D = q1Var;
    }

    public static h1 B38(h1 h1Var, String str, int i, int i24) {
        if ((i24 & 1) != 0) {
            str = h1Var.B;
        }
        if ((i24 & 2) != 0) {
            i = h1Var.C;
        }
        return new h1(str, i, h1Var.D);
    }

    public final int B39() {
        return this.C;
    }

    public final q1 B40() {
        return this.D;
    }

    public final String getText() {
        return this.B;
    }
}
