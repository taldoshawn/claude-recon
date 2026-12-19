package d37;

import j18.d15;
import j18.qm;
import j18.qp;
import j18.qq;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class kc {
    public static final long B;
    public static final long C;
    public static final /* synthetic */ int D = 0;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        B = p80.l.W(1, mVar);
        C = p80.l.W(30, mVar);
    }

    public static final boolean B(boolean z, d6 d6Var, f16.f0 f0Var, n nVar) {
        if (!z || !d6Var.B.C() || !f0Var.B() || f0Var.C()) {
            return false;
        }
        g21.k kVar = nVar.B;
        k.C.getClass();
        return g21.p.C(kVar, k.D7());
    }

    public static final ArrayList C(f34.kl klVar, j10.d8 d8Var) {
        List list = (List) klVar.K.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            f34.k7 k7Var = (f34.k7) obj;
            d15 d15Var = k7Var.B;
            qp qpVar = k7Var.C;
            if (!(qpVar instanceof qm)) {
                if (!p70.q.H(qpVar, qq.CH)) {
                    o80.k.X();
                    return null;
                }
            } else if (!d15Var.B60() && !d15Var.B61() && ((e92.cl) d8Var).B(d15Var) == j10.d9.CF) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
