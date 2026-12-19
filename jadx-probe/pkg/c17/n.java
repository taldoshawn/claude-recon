package c17;

import d98.fq;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final String B;
    public final int C;
    public final int D;

    public n(String str, int i, int i24) {
        this.B = str;
        this.C = i;
        this.D = i24;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return p70.q.H(this.B, nVar.B) && this.C == nVar.C && this.D == nVar.D;
    }

    public final int hashCode() {
        return Integer.hashCode(this.D) + c68.p.B1(this.C, this.B.hashCode() * 31, 31);
    }

    public final String toString() {
        return fq.M(j7.b.X(this.C, "SystemIdInfo(workSpecId=", this.B, ", generation=", ", systemId="), ")", this.D);
    }
}
