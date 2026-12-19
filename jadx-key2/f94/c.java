package f94;

import d2.fn;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final String B;
    public final String C;
    public final String D;
    public final String F;
    public final boolean G;
    public final boolean H;
    public final boolean J;

    public c(String str, String str2, String str3, String str4, boolean z, boolean z8, boolean z10) {
        this.B = str;
        this.C = str2;
        this.D = str3;
        this.F = str4;
        this.G = z;
        this.H = z8;
        this.J = z10;
    }

    public static c B(c cVar, String str, String str2, boolean z, boolean z8, boolean z10, int i) {
        if ((i & 1) != 0) {
            str = cVar.B;
        }
        String str3 = cVar.C;
        String str4 = cVar.D;
        if ((i & 8) != 0) {
            str2 = cVar.F;
        }
        if ((i & 16) != 0) {
            z = cVar.G;
        }
        if ((i & 32) != 0) {
            z8 = cVar.H;
        }
        if ((i & 64) != 0) {
            z10 = cVar.J;
        }
        cVar.getClass();
        return new c(str, str3, str4, str2, z, z8, z10);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:21:0x0029  */
    /* JADX WARN: Code duplicated, block: B:33:0x0048  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        String str = cVar.B;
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
        if (!zEquals) {
            return false;
        }
        String str3 = cVar.C;
        String str4 = this.C;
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
        if (!zEquals2 || !p70.q.H(this.D, cVar.D)) {
            return false;
        }
        String str5 = cVar.F;
        String str6 = this.F;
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
        return zEquals3 && this.G == cVar.G && this.H == cVar.H && this.J == cVar.J;
    }

    public final int hashCode() {
        String str = this.B;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.C;
        int iF = e8.l.F((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.D);
        String str3 = this.F;
        return fn.J(fn.J((iF + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.G), 31, this.H) + Boolean.hashCode(this.J);
    }
}
