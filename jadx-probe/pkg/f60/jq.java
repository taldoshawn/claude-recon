package f60;

/* JADX INFO: loaded from: classes5.dex */
public final class jq implements jr {
    public final String CF;
    public final String CG;
    public final String CH;

    public jq(String str, String str2, String str3) {
        this.CF = str;
        this.CG = str2;
        this.CH = str3;
    }

    public final String B() {
        return this.CF;
    }

    public final String C() {
        return this.CH;
    }

    public final String D() {
        return this.CG;
    }

    @Override // f60.jr
    public final String JF() {
        return this.CF;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:24:0x0034  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jq)) {
            return false;
        }
        jq jqVar = (jq) obj;
        if (!p70.q.H(this.CF, jqVar.CF)) {
            return false;
        }
        String str = jqVar.CG;
        String str2 = this.CG;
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
        String str3 = jqVar.CH;
        String str4 = this.CH;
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
        return zEquals2;
    }

    public final int hashCode() {
        int iHashCode = this.CF.hashCode() * 31;
        String str = this.CG;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.CH;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
