package f60;

/* JADX INFO: loaded from: classes.dex */
public final class g6 {
    public final g8 B;
    public final int C;
    public final boolean D;
    public final String F;

    public /* synthetic */ g6(g8 g8Var, int i, boolean z, String str, int i24) {
        this((i24 & 1) != 0 ? g8.CF : g8Var, (i24 & 2) != 0 ? 0 : i, (i24 & 4) != 0 ? false : z, (i24 & 8) != 0 ? null : str);
    }

    public static g6 B(g6 g6Var, g8 g8Var, int i, int i24) {
        if ((i24 & 1) != 0) {
            g8Var = g6Var.B;
        }
        if ((i24 & 2) != 0) {
            i = g6Var.C;
        }
        boolean z = g6Var.D;
        String str = g6Var.F;
        g6Var.getClass();
        return new g6(g8Var, i, z, str);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002a  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g6)) {
            return false;
        }
        g6 g6Var = (g6) obj;
        if (this.B != g6Var.B || this.C != g6Var.C || this.D != g6Var.D) {
            return false;
        }
        String str = g6Var.F;
        String str2 = this.F;
        if (str2 == null) {
            zEquals = true;
            if (str != null) {
                zEquals = false;
            }
        } else if (str != null) {
            zEquals = str2.equals(str);
        } else {
            zEquals = false;
        }
        return zEquals;
    }

    public final int hashCode() {
        int iJ = d2.fn.J(c68.p.B1(this.C, this.B.hashCode() * 31, 31), 31, this.D);
        String str = this.F;
        return iJ + (str != null ? str.hashCode() : 0);
    }

    public g6(g8 g8Var, int i, boolean z, String str) {
        this.B = g8Var;
        this.C = i;
        this.D = z;
        this.F = str;
    }
}
