package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class r6 extends g51.c {
    public final String B;
    public final String C;
    public final boolean D;
    public final boolean F;
    public final Integer G;

    public /* synthetic */ r6(int i, Integer num, String str, String str2, boolean z) {
        this(str, str2, (i & 4) != 0 ? true : z, false, (i & 16) != 0 ? null : num);
    }

    public static r6 B38(r6 r6Var, String str, Integer num, int i) {
        String str2 = r6Var.B;
        if ((i & 2) != 0) {
            str = r6Var.C;
        }
        boolean z = r6Var.D;
        boolean z8 = r6Var.F;
        if ((i & 16) != 0) {
            num = r6Var.G;
        }
        r6Var.getClass();
        return new r6(str2, str, z, z8, num);
    }

    public final Integer B39() {
        return this.G;
    }

    public final boolean B40() {
        return this.F;
    }

    public final boolean B41() {
        return this.D;
    }

    public final String getDescription() {
        return this.C;
    }

    public final String getName() {
        return this.B;
    }

    public r6(String str, String str2, boolean z, boolean z8, Integer num) {
        this.B = str;
        this.C = str2;
        this.D = z;
        this.F = z8;
        this.G = num;
    }
}
