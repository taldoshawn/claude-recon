package com.anthropic.claude.app.main.loggedin;

import d48.cb;
import g59.b1;
import g59.b2;
import j63.bb;
import k32.dg;

/* JADX INFO: loaded from: classes.dex */
public final class h implements p69.g {
    public final /* synthetic */ bb CF;
    public final /* synthetic */ l08.j CG;
    public final /* synthetic */ BootstrapScreen CH;
    public final /* synthetic */ String CJ;
    public final /* synthetic */ g69.j CK;
    public final /* synthetic */ g53.m CL;

    public h(bb bbVar, l08.j jVar, BootstrapScreen bootstrapScreen, String str, g69.j jVar2, g53.m mVar) {
        this.CF = bbVar;
        this.CG = jVar;
        this.CH = bootstrapScreen;
        this.CJ = str;
        this.CK = jVar2;
        this.CL = mVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        String str = ((dg) obj).B;
        b1 b1Var = b1.B;
        b1.C("Opening the organization the person picked", new b2[0], "Log");
        this.CF.BB();
        BootstrapScreen.NeedsBootstrap needsBootstrap = new BootstrapScreen.NeedsBootstrap(str, ((BootstrapScreen.NeedsBootstrap) this.CH).C);
        b.B(needsBootstrap, m.S(str, this.CJ, this.CK, this.CL));
        this.CG.H(new cb((byte) 2), new c08.g(new BootstrapScreen[]{needsBootstrap}, (byte) 15));
        return p51.b2.B;
    }
}
