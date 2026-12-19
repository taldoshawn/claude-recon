package f60;

/* JADX INFO: loaded from: classes3.dex */
public final class g5 {
    public final String B;
    public final Boolean C;
    public final String D;
    public final k26.b F;
    public final boolean G;
    public final boolean H;
    public final String J;
    public final k26.bm K;
    public final String L;
    public final String M;
    public final boolean N;

    public g5(String str, Boolean bool, String str2, k26.b bVar, boolean z, boolean z8, String str3, k26.bm bmVar, String str4, String str5, boolean z10) {
        this.B = str;
        this.C = bool;
        this.D = str2;
        this.F = bVar;
        this.G = z;
        this.H = z8;
        this.J = str3;
        this.K = bmVar;
        this.L = str4;
        this.M = str5;
        this.N = z10;
    }

    public static g5 B(g5 g5Var) {
        String str = g5Var.B;
        Boolean bool = g5Var.C;
        String str2 = g5Var.D;
        k26.b bVar = g5Var.F;
        String str3 = g5Var.J;
        k26.bm bmVar = g5Var.K;
        String str4 = g5Var.L;
        String str5 = g5Var.M;
        boolean z = g5Var.N;
        g5Var.getClass();
        return new g5(str, bool, str2, bVar, false, false, str3, bmVar, str4, str5, z);
    }

    public final String C() {
        return this.D;
    }

    public final String D() {
        return this.B;
    }

    public final String F() {
        return this.M;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:24:0x0034  */
    /* JADX WARN: Code duplicated, block: B:42:0x005d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0087  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        boolean zEquals4;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g5)) {
            return false;
        }
        g5 g5Var = (g5) obj;
        String str = g5Var.B;
        String str2 = this.B;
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
        if (!zEquals || !p70.q.H(this.C, g5Var.C)) {
            return false;
        }
        String str3 = g5Var.D;
        String str4 = this.D;
        if (str4 == null) {
            zEquals2 = true;
            if (str3 != null) {
                zEquals2 = false;
            }
        } else if (str3 != null) {
            zEquals2 = str4.equals(str3);
        } else {
            zEquals2 = false;
        }
        if (!zEquals2 || this.F != g5Var.F || this.G != g5Var.G || this.H != g5Var.H) {
            return false;
        }
        String str5 = g5Var.J;
        String str6 = this.J;
        if (str6 == null) {
            zEquals3 = true;
            if (str5 != null) {
                zEquals3 = false;
            }
        } else if (str5 != null) {
            zEquals3 = str6.equals(str5);
        } else {
            zEquals3 = false;
        }
        if (!zEquals3 || !p70.q.H(this.K, g5Var.K) || !p70.q.H(this.L, g5Var.L)) {
            return false;
        }
        String str7 = g5Var.M;
        String str8 = this.M;
        if (str8 == null) {
            zEquals4 = true;
            if (str7 != null) {
                zEquals4 = false;
            }
        } else if (str7 != null) {
            zEquals4 = str8.equals(str7);
        } else {
            zEquals4 = false;
        }
        return zEquals4 && this.N == g5Var.N;
    }

    public final int hashCode() {
        String str = this.B;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Boolean bool = this.C;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        String str2 = this.D;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        k26.b bVar = this.F;
        int iJ = d2.fn.J(d2.fn.J((iHashCode3 + (bVar != null ? bVar.hashCode() : 0)) * 31, 31, this.G), 31, this.H);
        String str3 = this.J;
        int iHashCode4 = (iJ + (str3 != null ? str3.hashCode() : 0)) * 31;
        k26.bm bmVar = this.K;
        int iHashCode5 = (iHashCode4 + (bmVar != null ? bmVar.hashCode() : 0)) * 31;
        String str4 = this.L;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.M;
        return ((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.N);
    }

    public /* synthetic */ g5(String str, Boolean bool, String str2, k26.b bVar, boolean z, boolean z8, String str3, k26.bm bmVar, String str4, String str5, boolean z10, int i) {
        this(str, bool, str2, bVar, z, z8, str3, bmVar, str4, str5, z10);
    }
}
