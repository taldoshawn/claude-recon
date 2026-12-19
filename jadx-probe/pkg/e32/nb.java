package e32;

import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class nb {
    public final boolean B;
    public final ArrayList C;
    public final n9 D;
    public final h9.cj F;
    public boolean G;
    public final h9.cf H;
    public final boolean J;
    public final rs K;
    public final String L;
    public final boolean M;
    public final boolean N;

    public nb(ks ksVar, g74.b0 b0Var, boolean z) {
        this.B = z;
        ArrayList arrayListX = p52.v.X(new n9(ksVar, b0Var));
        this.C = arrayListX;
        Object objCC = p52.b2.CC(arrayListX);
        this.D = (n9) (z ? null : objCC);
        this.F = h9.j.BH(p52.b2.CC(arrayListX));
        this.H = new h9.cf(0);
        this.J = ksVar.BF();
        this.K = ksVar.CQ();
        this.L = ksVar.BL();
        this.M = ksVar.B9();
        this.N = ksVar.CW();
    }

    public final n9 B() {
        n9 n9Var = this.D;
        return n9Var == null ? (n9) this.F.getValue() : n9Var;
    }

    public final ks C(ks ksVar) {
        Object obj;
        ArrayList arrayList = this.C;
        int size = arrayList.size();
        int i = 0;
        do {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (((n9) obj).B != ksVar);
        n9 n9Var = (n9) obj;
        if (n9Var == null) {
            return null;
        }
        g74.b0 b0Var = n9Var.C;
        g74.b1 b1Var = b0Var != null ? new g74.b1(b0Var.B) : null;
        n9 n9VarB = B();
        g74.b0 b0Var2 = n9VarB.C;
        if (!p70.q.H(b0Var2 != null ? new g74.b1(b0Var2.B) : null, b1Var)) {
            n9VarB = null;
        }
        if (n9VarB == null) {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (listIterator.hasPrevious()) {
                n9VarB = (n9) listIterator.previous();
                g74.b0 b0Var3 = n9VarB.C;
                if (p70.q.H(b0Var3 != null ? new g74.b1(b0Var3.B) : null, b1Var)) {
                }
            }
            o80.k.B0("List contains no element matching the predicate.");
            return null;
        }
        return n9VarB.B;
    }
}
