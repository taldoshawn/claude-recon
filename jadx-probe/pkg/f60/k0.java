package f60;

import f88.kx;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    public final j1 B;
    public final j1 C;
    public final j1 D;
    public final j1 F;
    public final kx G;
    public final Boolean H;
    public final Map J;
    public final List K;
    public final boolean L;
    public final boolean M;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ k0(j1 j1Var, j1 j1Var2, j1 j1Var3, j1 j1Var4, kx kxVar, Boolean bool, Map map, List list, boolean z, int i) {
        int i24 = i & 1;
        j0 j0Var = j0.CH;
        this(i24 != 0 ? j0Var : j1Var, (i & 2) != 0 ? j0Var : j1Var2, (i & 4) != 0 ? j0Var : j1Var3, (i & 8) != 0 ? j0Var : j1Var4, (i & 16) != 0 ? null : kxVar, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? p52.bb.CF : map, (i & 128) != 0 ? null : list, true, (i & 512) != 0 ? false : z);
    }

    public static k0 B(k0 k0Var, j1 j1Var, hz hzVar, j1 j1Var2, kx kxVar, Boolean bool, Map map, boolean z, boolean z8, int i) {
        j1 j1Var3 = (i & 1) != 0 ? k0Var.B : j0.CH;
        if ((i & 2) != 0) {
            j1Var = k0Var.C;
        }
        j1 j1Var4 = hzVar;
        if ((i & 4) != 0) {
            j1Var4 = k0Var.D;
        }
        if ((i & 8) != 0) {
            j1Var2 = k0Var.F;
        }
        if ((i & 16) != 0) {
            kxVar = k0Var.G;
        }
        if ((i & 32) != 0) {
            bool = k0Var.H;
        }
        if ((i & 64) != 0) {
            map = k0Var.J;
        }
        List list = (i & 128) != 0 ? k0Var.K : null;
        if ((i & 256) != 0) {
            z = k0Var.L;
        }
        if ((i & 512) != 0) {
            z8 = k0Var.M;
        }
        k0Var.getClass();
        return new k0(j1Var3, j1Var, j1Var4, j1Var2, kxVar, bool, map, list, z, z8);
    }

    public final boolean C() {
        return (this.B instanceof j0) && (this.C instanceof j0) && (this.D instanceof j0) && (this.F instanceof j0) && this.G == null && this.H == null && this.J.isEmpty() && this.K == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return p70.q.H(this.B, k0Var.B) && p70.q.H(this.C, k0Var.C) && p70.q.H(this.D, k0Var.D) && p70.q.H(this.F, k0Var.F) && this.G == k0Var.G && p70.q.H(this.H, k0Var.H) && p70.q.H(this.J, k0Var.J) && p70.q.H(this.K, k0Var.K) && this.L == k0Var.L && this.M == k0Var.M;
    }

    public final int hashCode() {
        int iHashCode = (this.F.hashCode() + ((this.D.hashCode() + ((this.C.hashCode() + (this.B.hashCode() * 31)) * 31)) * 31)) * 31;
        kx kxVar = this.G;
        int iHashCode2 = (iHashCode + (kxVar == null ? 0 : kxVar.hashCode())) * 31;
        Boolean bool = this.H;
        int iC = t6.b8.C((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.J);
        List list = this.K;
        return Boolean.hashCode(this.M) + d2.fn.J((iC + (list != null ? list.hashCode() : 0)) * 31, 31, this.L);
    }

    public k0(j1 j1Var, j1 j1Var2, j1 j1Var3, j1 j1Var4, kx kxVar, Boolean bool, Map map, List list, boolean z, boolean z8) {
        this.B = j1Var;
        this.C = j1Var2;
        this.D = j1Var3;
        this.F = j1Var4;
        this.G = kxVar;
        this.H = bool;
        this.J = map;
        this.K = list;
        this.L = z;
        this.M = z8;
    }
}
