package e32;

/* JADX INFO: loaded from: classes.dex */
public final class nx extends p2 implements ng {
    public final String B;
    public final c84.fc C;
    public final String D;
    public final String F;
    public final boolean G;

    public nx(String str, c84.fc fcVar, String str2, String str3, boolean z) {
        this.B = str;
        this.C = fcVar;
        this.D = str2;
        this.F = str3;
        this.G = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nx)) {
            return false;
        }
        nx nxVar = (nx) obj;
        return p70.q.H(this.B, nxVar.B) && this.C == nxVar.C && p70.q.H(this.D, nxVar.D) && p70.q.H(this.F, nxVar.F) && this.G == nxVar.G;
    }

    public final int hashCode() {
        String str = this.B;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        c84.fc fcVar = this.C;
        int iHashCode2 = (iHashCode + (fcVar != null ? fcVar.hashCode() : 0)) * 31;
        String str2 = this.D;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.F;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.G);
    }
}
