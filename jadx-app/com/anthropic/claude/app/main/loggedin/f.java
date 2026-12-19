package com.anthropic.claude.app.main.loggedin;

import d48.b7;
import d48.bm;
import d48.cf;
import d48.cg;
import g66.b4;
import j4.b1;
import k32.dg;
import p51.b2;
import p70.q;

/* JADX INFO: loaded from: classes.dex */
public final class f implements p69.g {
    public final /* synthetic */ BootstrapScreen CF;
    public final /* synthetic */ b7 CG;
    public final /* synthetic */ p69.g CH;
    public final /* synthetic */ p69.b CJ;
    public final /* synthetic */ bm CK;
    public final /* synthetic */ l08.j CL;
    public final /* synthetic */ g69.j CM;

    public f(BootstrapScreen bootstrapScreen, b7 b7Var, p69.g gVar, p69.b bVar, bm bmVar, l08.j jVar, g69.j jVar2) {
        this.CF = bootstrapScreen;
        this.CG = b7Var;
        this.CH = gVar;
        this.CJ = bVar;
        this.CK = bmVar;
        this.CL = jVar;
        this.CM = jVar2;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        String str = ((dg) obj).B;
        BootstrapScreen.NeedsBootstrap needsBootstrap = (BootstrapScreen.NeedsBootstrap) this.CF;
        h47.d.C3(needsBootstrap.C);
        b7 b7Var = this.CG;
        b1 b1Var = b7Var.D;
        dg dgVar = new dg(str);
        b2 b2Var = b2.B;
        b1Var.put(dgVar, b2Var);
        b7Var.H = false;
        if (!((Boolean) this.CH.invoke(new dg(str))).booleanValue()) {
            this.CJ.invoke();
            this.CK.B.clear();
            c67.p pVar = needsBootstrap.C;
            String str2 = needsBootstrap.CF;
            BootstrapScreen.Bootstrapped bootstrapped = new BootstrapScreen.Bootstrapped(str, pVar);
            b4 b4VarB = this.CM.B();
            if (b4VarB == null || !q.H(b4VarB.B, str2)) {
                b4VarB = null;
            }
            b.B(bootstrapped, b4VarB);
            this.CL.H(new cg(), new cf(new BootstrapScreen[]{bootstrapped}, (byte) 0));
        }
        return b2Var;
    }
}
