package d37;

import android.os.Build;
import c70.q4;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f9 {
    public final g21.k B;

    public /* synthetic */ f9(g21.k kVar) {
        this.B = kVar;
    }

    public int B() {
        h35.c4.C.getClass();
        g21.n nVarQ = h35.c4.Q();
        g21.k kVar = this.B;
        if (g21.p.N(kVar, nVarQ)) {
            return g21.p.N(kVar, h35.c4.P()) ? 4 : 3;
        }
        return g21.p.N(kVar, h35.c4.N()) ? 2 : 1;
    }

    public e65.ck C() {
        e65.b.C.getClass();
        g21.n nVarT = e65.b.T();
        g21.k kVar = this.B;
        return new e65.ck(g21.p.N(kVar, nVarT), g21.p.N(kVar, e65.b.N()));
    }

    public boolean D() {
        d98.d1.C.getClass();
        return g21.p.N(this.B, d98.d1.L());
    }

    public boolean F() {
        h35.c4.C.getClass();
        g21.b1 b1VarR = h35.c4.R();
        p51.p pVar = g21.p.B;
        g21.k kVar = this.B;
        List<g21.m> listT = p52.v.T(kVar.M(b1VarR), g21.p.P(kVar, h35.c4.R()));
        if (listT.isEmpty()) {
            return false;
        }
        for (g21.m mVar : listT) {
            if (p70.q.H(mVar != null ? mVar.C.B : null, q14.p.D("none"))) {
                return true;
            }
        }
        return false;
    }

    public q4 G() {
        Object next;
        q4 q4Var;
        g21.m mVarP;
        Iterator it = p52.v.T(q4.PDF_JS, q4.TUNED).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            q4Var = (q4) next;
            h35.c4.C.getClass();
            mVarP = g21.p.P(this.B, h35.c4.R());
        } while (!p70.q.H(mVarP != null ? mVarP.C.B : null, q14.p.D(q4Var.CF)));
        return (q4) next;
    }

    public boolean H(g21.b1 b1Var) {
        String str = Build.MODEL;
        Collection<String> collection = (List) g21.p.Q(this.B, b1Var, new q13.g(q13.c5.B, (byte) 0), g59.z.CH);
        if (collection == null) {
            collection = p52.b9.CF;
        }
        if (!collection.isEmpty()) {
            for (String str2 : collection) {
                if (p79.x.CK(str2, '*') ? p79.b5.C5(str, p79.x.CJ(str2, 1), false) : p70.q.H(str, str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
