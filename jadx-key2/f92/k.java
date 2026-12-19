package f92;

import f60.j0;
import f60.j1;
import f60.k0;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class k {
    public final k0 B;
    public final HashSet B0;
    public final String C;
    public final String D;
    public final List F;
    public final h9.cj G;
    public long H;
    public List J;
    public dl K;
    public boolean L;
    public List M;
    public boolean N;
    public boolean P;
    public boolean Q;
    public boolean R;
    public long S;
    public d T;
    public boolean V;
    public boolean W;
    public List X;
    public String Z;

    public k(k0 k0Var, String str, String str2, List list) {
        this.B = k0Var;
        this.C = str;
        this.D = str2;
        this.F = list;
        this.G = h9.j.BH(j.CF);
        p52.b9 b9Var = p52.b9.CF;
        this.J = b9Var;
        this.M = b9Var;
        this.S = Long.MAX_VALUE;
        this.T = new d();
        this.X = b9Var;
        this.B0 = new HashSet();
    }

    public final h B() {
        k0 k0Var = this.B;
        if ((k0Var != null ? k0Var.H : null) != null) {
            return h.CH;
        }
        if (k0Var != null) {
            return F() ? h.CF : h.CG;
        }
        if (this.F != null) {
            return h.CJ;
        }
        return this.C != null ? h.CK : h.CL;
    }

    public final j C() {
        return (j) this.G.getValue();
    }

    public final Boolean D() {
        k0 k0Var = this.B;
        if (k0Var == null) {
            return null;
        }
        j1 j1Var = k0Var.C;
        Boolean bool = k0Var.H;
        if (bool != null) {
            return bool;
        }
        k32.ff ffVar = (k32.ff) f07.b5.BR(j1Var, null);
        String str = ffVar != null ? ffVar.B : null;
        Boolean boolValueOf = Boolean.valueOf(str != null ? str.equals("ultracode") : false);
        if (p70.q.H(j1Var, j0.CH)) {
            return null;
        }
        return boolValueOf;
    }

    public final boolean F() {
        Map map;
        k0 k0Var = this.B;
        return k0Var != null && (map = k0Var.J) != null && map.isEmpty() && k0Var.H == null;
    }

    public final boolean G(k kVar) {
        k0 k0Var = this.B;
        if (k0Var == null) {
            return B() == kVar.B();
        }
        k0 k0Var2 = kVar.B;
        if (k0Var2 == null) {
            return false;
        }
        List<p51.k> listT = p52.v.T(new p51.k(k0Var.B, k0Var2.B), new p51.k(k0Var.D, k0Var2.D), new p51.k(k0Var.F, k0Var2.F));
        if (!listT.isEmpty()) {
            for (p51.k kVar2 : listT) {
                if (!p52.v.T(kVar2.CF, kVar2.CG).contains(j0.CH)) {
                    return true;
                }
            }
        }
        if (D() != null && kVar.D() != null) {
            return true;
        }
        if (k0Var.G != null && k0Var2.G != null) {
            return true;
        }
        Set setKeySet = k0Var.J.keySet();
        Map map = k0Var2.J;
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return false;
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            if (map.containsKey(new k32.d3(((k32.d3) it.next()).B))) {
                return true;
            }
        }
        return false;
    }

    public final void H(j jVar) {
        this.G.setValue(jVar);
    }

    public /* synthetic */ k(k0 k0Var, String str, String str2, List list, int i) {
        this((i & 1) != 0 ? null : k0Var, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : list);
    }
}
