package com.anthropic.claude.code.remote.bottomsheet;

import f19.c1;
import f19.d0;
import f19.d1;
import f19.df;
import f33.m5;
import h14.h3;
import h23.cm;
import h9.cf;
import h9.cj;
import m90.jm;

/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public final f19.k B;
    public final m5 C;
    public final c1 D;
    public final c1 F;
    public final c1 G;
    public final cj H = h9.j.BH(d0.CH);
    public final cf J = new cf(0);
    public final p92.k K = jm.B(-2, 0, null, 6);
    public final cj L = h9.j.BH(null);
    public final cm M = new cm();

    public q(f19.k kVar, m5 m5Var, c1 c1Var, c1 c1Var2, c1 c1Var3) {
        this.B = kVar;
        this.C = m5Var;
        this.D = c1Var;
        this.F = c1Var2;
        this.G = c1Var3;
    }

    public final void B() {
        d1 d1VarC = C();
        d0 d0Var = d0.CH;
        if (p70.q.H(d1VarC, d0Var)) {
            return;
        }
        this.H.setValue(d0Var);
        this.C.D();
    }

    public final d1 C() {
        return (d1) this.H.getValue();
    }

    public final boolean D() {
        if (C() instanceof p) {
            return ((h3) this.L.getValue()) != null || this.F.invoke() == null;
        }
        return false;
    }

    public final boolean F(CodeRemoteBottomSheetDestination.DiffView diffView, boolean z) {
        d1 d1VarC = C();
        boolean z8 = d1VarC instanceof p;
        if (!z8 && (p70.q.H(this.B.D.getValue(), Boolean.TRUE) || !((Boolean) this.D.invoke()).booleanValue())) {
            return false;
        }
        if (diffView.B != null || z) {
            this.G.invoke();
        }
        cj cjVar = this.H;
        if (!z8) {
            cjVar.setValue(new p(diffView, new df()));
            return true;
        }
        if (diffView.B == null) {
            cf cfVar = this.J;
            cfVar.P(cfVar.N() + 1);
            return true;
        }
        df dfVar = ((p) d1VarC).CG;
        dfVar.D.setValue(new Object());
        cjVar.setValue(new p(diffView, dfVar));
        return true;
    }
}
