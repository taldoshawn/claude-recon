package e32;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class pp {
    public final String B;
    public String B0;
    public final c84.cd C;
    public final Set D;
    public final boolean F;
    public final q1 G;
    public final Boolean H;
    public final boolean J;
    public final h9.cj K;
    public final h9.cj L = h9.j.BH(pm.CH);
    public final h9.cj M = h9.j.BH(Boolean.FALSE);
    public final h9.cj N = h9.j.BH(Boolean.TRUE);
    public boolean P;
    public String Q;
    public String R;
    public q1 S;
    public boolean T;
    public boolean V;
    public Boolean W;
    public b21.j X;
    public boolean Z;

    public pp(String str, c84.cd cdVar, Set set, boolean z, long j, int i, q1 q1Var, Boolean bool, boolean z8, boolean z10) {
        this.B = str;
        this.C = cdVar;
        this.D = set;
        this.F = z;
        this.G = q1Var;
        this.H = bool;
        this.J = z8;
        this.K = h9.j.BH(Boolean.valueOf(z10));
        this.X = new b21.j(j, i);
    }

    public final boolean B() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    public final pn C() {
        return (pn) this.L.getValue();
    }

    public final boolean D() {
        pn pnVarC = C();
        pl plVar = pnVarC instanceof pl ? (pl) pnVarC : null;
        return (plVar != null ? plVar.B38() : null) != null;
    }

    public final String F() {
        pn pnVarC = C();
        if (pnVarC instanceof pk) {
            return ((pk) pnVarC).B;
        }
        if (pnVarC instanceof pl) {
            return ((pl) pnVarC).B38();
        }
        if (p70.q.H(pnVarC, pm.CH) || p70.q.H(pnVarC, pj.CH)) {
            return null;
        }
        o80.k.X();
        return null;
    }

    public final boolean G() {
        return ((Boolean) this.M.getValue()).booleanValue();
    }

    public final boolean H() {
        return ((Boolean) this.N.getValue()).booleanValue();
    }

    public final void J(pn pnVar) {
        this.L.setValue(pnVar);
        if (pnVar instanceof pk) {
            this.M.setValue(Boolean.TRUE);
        }
    }
}
