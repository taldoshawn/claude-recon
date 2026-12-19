package com.anthropic.claude.app.main.loggedin;

import p70.q;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends g51.g implements p69.j {
    public final /* synthetic */ BootstrapScreen.Bootstrapped CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(BootstrapScreen.Bootstrapped bootstrapped) {
        super(2, null);
        this.CJ = bootstrapped;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        BootstrapScreen bootstrapScreen = (BootstrapScreen) this.CH;
        p51.j.F(obj);
        return Boolean.valueOf(q.H(bootstrapScreen, this.CJ));
    }
}
