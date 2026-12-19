package com.anthropic.claude.app.main.loggedin;

import d48.cb;
import k32.dg;
import p51.b2;

/* JADX INFO: loaded from: classes.dex */
public final class j implements p69.g {
    public final /* synthetic */ l08.j CF;
    public final /* synthetic */ BootstrapScreen CG;
    public final /* synthetic */ g69.j CH;

    public j(l08.j jVar, BootstrapScreen bootstrapScreen, g69.j jVar2) {
        this.CF = jVar;
        this.CG = bootstrapScreen;
        this.CH = jVar2;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        BootstrapScreen.NeedsBootstrap needsBootstrap = new BootstrapScreen.NeedsBootstrap(((dg) obj).B, ((BootstrapScreen.Bootstrapped) this.CG).C);
        b.B(needsBootstrap, this.CH.B());
        this.CF.H(new cb((byte) 3), new c08.g(new BootstrapScreen[]{needsBootstrap}, (byte) 16));
        return b2.B;
    }
}
