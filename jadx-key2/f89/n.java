package f89;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final String B;
    public final String C;

    public n(String str, String str2) {
        this.B = str;
        this.C = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return p70.q.H(this.B, nVar.B) && p70.q.H(this.C, nVar.C);
    }

    public final int hashCode() {
        int iHashCode = this.B.hashCode() * 31;
        String str = this.C;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
