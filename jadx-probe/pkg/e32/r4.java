package e32;

/* JADX INFO: loaded from: classes.dex */
public final class r4 {
    public final String B;
    public final String C;
    public final String D;
    public final String F;
    public final boolean G;
    public final Integer H;

    public r4(String str, String str2, String str3, String str4, boolean z, Integer num, int i) {
        str2 = (i & 2) != 0 ? null : str2;
        str4 = (i & 8) != 0 ? null : str4;
        z = (i & 16) != 0 ? false : z;
        num = (i & 32) != 0 ? null : num;
        this.B = str;
        this.C = str2;
        this.D = str3;
        this.F = str4;
        this.G = z;
        this.H = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) obj;
        return p70.q.H(this.B, r4Var.B) && p70.q.H(this.C, r4Var.C) && p70.q.H(this.D, r4Var.D) && p70.q.H(this.F, r4Var.F) && this.G == r4Var.G && p70.q.H(this.H, r4Var.H);
    }

    public final int hashCode() {
        int iHashCode = this.B.hashCode() * 31;
        String str = this.C;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.D;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.F;
        int iJ = d2.fn.J((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.G);
        Integer num = this.H;
        return iJ + (num != null ? num.hashCode() : 0);
    }
}
