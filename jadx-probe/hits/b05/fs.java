package b05;

/* JADX INFO: loaded from: classes3.dex */
public final class fs {
    public static final fs F = new fs(0, 0);
    public static final String G;
    public static final String H;
    public static final String J;
    public final int B;
    public final int C;
    public final float D;

    static {
        String str = b08.bx.B;
        G = Integer.toString(0, 36);
        H = Integer.toString(1, 36);
        J = Integer.toString(3, 36);
    }

    public fs(int i, float f, int i24) {
        this.B = i;
        this.C = i24;
        this.D = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs)) {
            return false;
        }
        fs fsVar = (fs) obj;
        return this.B == fsVar.B && this.C == fsVar.C && this.D == fsVar.D;
    }

    public final int hashCode() {
        return ((((this.B + 217) * 31) + this.C) * 31) + Float.floatToRawIntBits(this.D);
    }

    public fs(int i, int i24) {
        this(i, 1.0f, i24);
    }
}
