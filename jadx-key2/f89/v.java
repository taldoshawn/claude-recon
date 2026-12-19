package f89;

import d2.fn;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public final f87.k B;
    public final f87.k C;
    public final boolean D;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final List J;
    public final n K;
    public final String L;

    public v(f87.k kVar, f87.k kVar2, boolean z, boolean z8, boolean z10, boolean z11, List list, n nVar, String str) {
        this.B = kVar;
        this.C = kVar2;
        this.D = z;
        this.F = z8;
        this.G = z10;
        this.H = z11;
        this.J = list;
        this.K = nVar;
        this.L = str;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (!this.B.equals(vVar.B) || !p70.q.H(this.C, vVar.C) || this.D != vVar.D || this.F != vVar.F || this.G != vVar.G || this.H != vVar.H || !this.J.equals(vVar.J) || !p70.q.H(this.K, vVar.K)) {
            return false;
        }
        String str = vVar.L;
        String str2 = this.L;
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
        return zEquals;
    }

    public final int hashCode() {
        int iG = e8.l.G(fn.J(fn.J(fn.J(fn.J((this.C.hashCode() + (this.B.hashCode() * 31)) * 31, 31, this.D), 31, this.F), 31, this.G), 31, this.H), 31, this.J);
        n nVar = this.K;
        int iHashCode = (iG + (nVar == null ? 0 : nVar.hashCode())) * 31;
        String str = this.L;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
