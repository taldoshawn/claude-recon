package com.anthropic.claude.app.main.loggedin;

import d45.cr;
import d48.cb;
import d54.d1;
import g66.b4;
import p51.b2;
import p93.v;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ l08.j CJ;
    public final /* synthetic */ BootstrapScreen.Bootstrapped CK;
    public final /* synthetic */ b4 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(l08.j jVar, BootstrapScreen.Bootstrapped bootstrapped, b4 b4Var) {
        super(2, null);
        this.CJ = jVar;
        this.CK = bootstrapped;
        this.CL = b4Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CH;
        BootstrapScreen.Bootstrapped bootstrapped = this.CK;
        l08.j jVar = this.CJ;
        if (!z) {
            d1 d1VarF = g10.b.F(new cr(jVar, (byte) 7));
            k kVar = new k(bootstrapped);
            this.CH = true;
            Object objB7 = v.B7(d1VarF, kVar, this);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        BootstrapScreen.NeedsBootstrap needsBootstrap = new BootstrapScreen.NeedsBootstrap(bootstrapped.B, bootstrapped.C);
        b.B(needsBootstrap, this.CL);
        jVar.H(new cb((byte) 9), new c08.g(new BootstrapScreen[]{needsBootstrap}, (byte) 22));
        return b2.B;
    }
}
