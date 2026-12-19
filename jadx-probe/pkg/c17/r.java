package c17;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public final String B;
    public final int C;

    public r(String str, int i) {
        this.B = str;
        this.C = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return p70.q.H(this.B, rVar.B) && this.C == rVar.C;
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + Integer.hashCode(this.C);
    }

    public final String toString() {
        return j7.b.T(this.C, "WorkGenerationalId(workSpecId=", this.B, ", generation=", ")");
    }
}
