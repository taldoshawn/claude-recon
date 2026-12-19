package f60;

import f88.k3;
import f88.tp;
import f88.tq;
import f88.tr;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class d9 {
    public static final Set B = p52.t.D9(new String[]{"hub_opening_deadline", "hub_opening_limit", "HubOpeningDeadlineException"});

    public static final fv B(db dbVar, fv fvVar) {
        return (dbVar.B4() && (fvVar instanceof fr) && ((fr) fvVar).CF == x.CF) ? new fr(x.CG, false) : fvVar;
    }

    public static final int D(tp tpVar, k3 k3Var) {
        d8 d8Var = tpVar.BJ;
        boolean z = k3Var.H;
        if (!k3Var.G) {
            return 0;
        }
        if (!z && !tpVar.J()) {
            return 0;
        }
        if (z) {
            d5 d5Var = d8Var instanceof d5 ? (d5) d8Var : null;
            if (d5Var != null && !d5Var.B40() && !d5Var.B39()) {
                return 0;
            }
        }
        if (z) {
            return 2;
        }
        return d8Var instanceof d6 ? 3 : 1;
    }

    public static final boolean F(db dbVar) {
        fc fcVarDD;
        g0 g0Var;
        fv fvVarCP = dbVar.CP();
        fr frVar = fvVarCP instanceof fr ? (fr) fvVarCP : null;
        if ((frVar != null ? frVar.CF : null) != x.CH && ((fcVarDD = dbVar.DD()) == null || (g0Var = fcVarDD.F) == null || !g0Var.F())) {
            Collection<tp> collectionValues = dbVar.BC().values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                return false;
            }
            for (tp tpVar : collectionValues) {
                if ((tpVar.B instanceof tr) || tpVar.M != null || tpVar.N != null || tpVar.L != null) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean G(db dbVar) {
        fc fcVarDD;
        fv fvVarCP = dbVar.CP();
        if (p70.q.H(fvVarCP, ft.CH) || (fvVarCP instanceof fs)) {
            return false;
        }
        if (fvVarCP instanceof fq) {
            return true;
        }
        if (fvVarCP instanceof fr) {
            return ((fr) fvVarCP).CF == x.CH || !dbVar.BC().isEmpty() || (fcVarDD = dbVar.DD()) == null || fcVarDD.F != null;
        }
        o80.k.X();
        return false;
    }

    public static final fk H(db dbVar) {
        fv fvVarB7 = q33.k.B7(dbVar);
        if (fvVarB7 instanceof fq) {
            return ((fq) fvVarB7).JX;
        }
        if (fvVarB7 instanceof fs) {
            return ((fs) fvVarB7).CG;
        }
        if (p70.q.H(fvVarB7, ft.CH) || (fvVarB7 instanceof fr) || fvVarB7 == null) {
            return null;
        }
        o80.k.X();
        return null;
    }

    public static final boolean J(tp tpVar) {
        return !tpVar.J() && tpVar.BJ == null && (tpVar.B instanceof tq);
    }
}
