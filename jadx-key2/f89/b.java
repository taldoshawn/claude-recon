package f89;

import c84.d0;
import f04.ds;
import f88.bc_;
import f88.bd;
import f88.k3;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p52.bh;
import p79.b5;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final k3 B;
    public final List C;

    public b(k3 k3Var, List list) {
        this.B = k3Var;
        this.C = list;
    }

    public final List B() {
        return this.C;
    }

    public final String C() {
        return this.B.B;
    }

    public final k3 D() {
        return this.B;
    }

    public final d0 F() {
        return this.B.D;
    }

    public final boolean G(b bVar) {
        List list = bVar.C;
        if (p70.q.H(this.B, bVar.B)) {
            List list2 = this.C;
            if (list2.size() == list.size()) {
                Iterable iterableQ = p52.v.Q(list2);
                if ((iterableQ instanceof Collection) && ((Collection) iterableQ).isEmpty()) {
                    return true;
                }
                Iterator it = iterableQ.iterator();
                while (((p76.m) it).CH) {
                    int iNextInt = ((bh) it).nextInt();
                    f88.v vVar = (f88.v) list2.get(iNextInt);
                    f88.v vVar2 = (f88.v) list.get(iNextInt);
                    bc_ bc_Var = vVar.B;
                    bd bdVar = vVar.C;
                    bc_ bc_Var2 = vVar2.B;
                    bd bdVar2 = vVar2.C;
                    if (!p70.q.H(bc_Var, bc_Var2) || (bdVar != bdVar2 && (!ds.CH(vVar) || !bd.B(vVar.C, bdVar2.B, bdVar2.C, null, null, null, 28).equals(bdVar2) || !b5.C5(bdVar.H(), bdVar2.H(), false)))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return p70.q.H(this.B, bVar.B) && this.C.equals(bVar.C);
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + this.C.hashCode();
    }
}
