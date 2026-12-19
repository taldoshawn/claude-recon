package com.anthropic.claude.app.main.loggedin;

import d48.cb;
import g66.b4;
import k32.dg;
import p51.b2;
import p70.q;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends g51.f implements p69.j {
    public final /* synthetic */ l08.j CH;
    public final /* synthetic */ BootstrapScreen CJ;
    public final /* synthetic */ b4 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l08.j jVar, BootstrapScreen bootstrapScreen, b4 b4Var) {
        super(2, null);
        this.CH = jVar;
        this.CJ = bootstrapScreen;
        this.CK = b4Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        l08.j jVar = this.CH;
        Object objK = l01.b.K(jVar);
        BootstrapScreen bootstrapScreen = this.CJ;
        boolean zH = q.H(objK, bootstrapScreen);
        b2 b2Var = b2.B;
        if (!zH) {
            return b2Var;
        }
        b4 b4Var = this.CK;
        dg dgVar = (dg) b4Var.C;
        BootstrapScreen.NeedsBootstrap needsBootstrap = new BootstrapScreen.NeedsBootstrap(dgVar != null ? dgVar.B : null, bootstrapScreen.R1());
        b.B(needsBootstrap, b4Var);
        jVar.H(new cb((byte) 0), new c08.g(new BootstrapScreen[]{needsBootstrap}, (byte) 13));
        return b2Var;
    }
}
