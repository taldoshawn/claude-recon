package e32;

/* JADX INFO: loaded from: classes.dex */
public final class nw extends p2 implements ng {
    public final qx B;
    public final String C;
    public final k26.bh D;
    public final boolean F;
    public final p80.n G;

    public nw(qx qxVar, String str, k26.bh bhVar, boolean z, p80.n nVar) {
        this.B = qxVar;
        this.C = str;
        this.D = bhVar;
        this.F = z;
        this.G = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nw)) {
            return false;
        }
        nw nwVar = (nw) obj;
        return this.B.equals(nwVar.B) && p70.q.H(this.C, nwVar.C) && p70.q.H(this.D, nwVar.D) && this.F == nwVar.F && p70.q.H(this.G, nwVar.G);
    }

    public final int hashCode() {
        int iHashCode = this.B.hashCode() * 31;
        String str = this.C;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        k26.bh bhVar = this.D;
        int iJ = d2.fn.J((iHashCode2 + (bhVar != null ? bhVar.hashCode() : 0)) * 31, 31, this.F);
        p80.n nVar = this.G;
        return iJ + (nVar != null ? nVar.hashCode() : 0);
    }
}
