package com.anthropic.claude.app.main;

import k32.dg;

/* JADX INFO: loaded from: classes.dex */
public final class n implements p69.g {
    public final /* synthetic */ p69.j CF;
    public final /* synthetic */ MainAppScreens CG;

    public n(p69.j jVar, MainAppScreens mainAppScreens) {
        this.CF = jVar;
        this.CG = mainAppScreens;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        String str = ((dg) obj).B;
        return (Boolean) this.CF.invoke(new k32.c(((MainAppScreens.LoggedIn) this.CG).B), new dg(str));
    }
}
