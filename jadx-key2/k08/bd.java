package k08;

import d2.fn;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import k32.cz;

/* JADX INFO: loaded from: classes2.dex */
public final class bd {
    public final int B;
    public final Throwable C;
    public final Map D;
    public final Set F;
    public final boolean G;
    public final boolean H;
    public final Boolean J;
    public final Set K;

    public bd(int i, Throwable th, Map map, Set set, boolean z, boolean z8, Boolean bool, Set set2) {
        this.B = i;
        this.C = th;
        this.D = map;
        this.F = set;
        this.G = z;
        this.H = z8;
        this.J = bool;
        this.K = set2;
    }

    public static bd B(bd bdVar, Throwable th, Map map, LinkedHashSet linkedHashSet, Boolean bool, LinkedHashSet linkedHashSet2, int i) {
        int i24 = bdVar.B;
        if ((i & 2) != 0) {
            th = bdVar.C;
        }
        if ((i & 4) != 0) {
            map = bdVar.D;
        }
        Set set = linkedHashSet;
        if ((i & 8) != 0) {
            set = bdVar.F;
        }
        boolean z = (i & 16) != 0 ? bdVar.G : true;
        boolean z8 = (i & 32) != 0 ? bdVar.H : true;
        if ((i & 64) != 0) {
            bool = bdVar.J;
        }
        Set set2 = linkedHashSet2;
        if ((i & 128) != 0) {
            set2 = bdVar.K;
        }
        return new bd(i24, th, map, set, z, z8, bool, set2);
    }

    public final boolean C(String str) {
        Boolean bool = (Boolean) this.D.get(new cz(str));
        if (bool == null) {
            return false;
        }
        if (bool.booleanValue()) {
            return this.F.contains(new cz(str));
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd)) {
            return false;
        }
        bd bdVar = (bd) obj;
        return this.B == bdVar.B && p70.q.H(this.C, bdVar.C) && p70.q.H(this.D, bdVar.D) && p70.q.H(this.F, bdVar.F) && this.G == bdVar.G && this.H == bdVar.H && p70.q.H(this.J, bdVar.J) && p70.q.H(this.K, bdVar.K);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.B) * 31;
        Throwable th = this.C;
        int iJ = fn.J(fn.J(t6.b8.D(this.F, t6.b8.C((iHashCode + (th == null ? 0 : th.hashCode())) * 31, 31, this.D), 31), 31, this.G), 31, this.H);
        Boolean bool = this.J;
        return this.K.hashCode() + ((iJ + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ bd(int i, boolean z) {
        p52.bb bbVar = p52.bb.CF;
        p52.bc_ bc_Var = p52.bc_.CF;
        this(i, null, bbVar, bc_Var, z, false, null, bc_Var);
    }
}
