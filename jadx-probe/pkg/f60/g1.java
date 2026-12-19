package f60;

import f88.l6;
import f88.vf;

/* JADX INFO: loaded from: classes.dex */
public final class g1 implements g3 {
    public final l6 CF;
    public final Boolean CG;
    public final int CH;
    public final Boolean CJ;
    public final vf CK;
    public final f88.f0 CL;
    public final boolean CM;
    public final boolean CN;

    public g1(l6 l6Var, Boolean bool, int i, Boolean bool2, vf vfVar, f88.f0 f0Var, boolean z, int i24) {
        boolean z8 = (i24 & 64) == 0;
        z = (i24 & 128) != 0 ? false : z;
        this.CF = l6Var;
        this.CG = bool;
        this.CH = i;
        this.CJ = bool2;
        this.CK = vfVar;
        this.CL = f0Var;
        this.CM = z8;
        this.CN = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return this.CF.equals(g1Var.CF) && p70.q.H(this.CG, g1Var.CG) && this.CH == g1Var.CH && p70.q.H(this.CJ, g1Var.CJ) && this.CK.equals(g1Var.CK) && this.CL.equals(g1Var.CL) && this.CM == g1Var.CM && this.CN == g1Var.CN;
    }

    public final int hashCode() {
        int iHashCode = this.CF.hashCode() * 31;
        Boolean bool = this.CG;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        int i = this.CH;
        int iX = (iHashCode2 + (i == 0 ? 0 : d2.fn.X(i))) * 31;
        Boolean bool2 = this.CJ;
        return Boolean.hashCode(this.CN) + d2.fn.J((this.CL.hashCode() + ((this.CK.hashCode() + ((iX + (bool2 != null ? bool2.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.CM);
    }
}
