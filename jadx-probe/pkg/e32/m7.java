package e32;

/* JADX INFO: loaded from: classes.dex */
public final class m7 extends g51.c {
    public final String B;
    public final String C;
    public final boolean D;
    public final String F;

    public m7(String str, String str2, String str3, boolean z) {
        this.B = str;
        this.C = str2;
        this.D = z;
        this.F = str3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    public final boolean B38(m7 m7Var) {
        String str;
        boolean zEquals;
        if (!p70.q.H(this.B, m7Var.B)) {
            return false;
        }
        String str2 = this.C;
        if (str2 == null || (str = m7Var.C) == null) {
            return true;
        }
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
}
