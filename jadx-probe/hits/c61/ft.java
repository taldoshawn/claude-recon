package c61;

/* JADX INFO: loaded from: classes3.dex */
public final class ft extends g51.m {
    public static final fs CP = new fs(3, p70.b8.B(ft.class), null, 2, null, 0);
    public final String CK;
    public final String CL;
    public final String CM;
    public final String CN;

    public ft(String str, String str2, String str3, String str4, q41.p pVar) {
        super(CP, pVar);
        this.CK = str;
        this.CL = str2;
        this.CM = str3;
        this.CN = str4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ft)) {
            return false;
        }
        ft ftVar = (ft) obj;
        if (p70.q.H(C(), ftVar.C()) && p70.q.H(this.CK, ftVar.CK) && p70.q.H(this.CL, ftVar.CL) && p70.q.H(this.CM, ftVar.CM) && p70.q.H(this.CN, ftVar.CN)) {
            return F(obj);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.CH;
        if (i != 0) {
            return i;
        }
        int iHashCode = (C().hashCode() + D()) * 37;
        String str = this.CK;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.CL;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.CM;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 37;
        String str4 = this.CN;
        int iHashCode5 = iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        this.CH = iHashCode5;
        return iHashCode5;
    }
}
