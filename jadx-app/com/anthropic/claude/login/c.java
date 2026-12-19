package com.anthropic.claude.login;

import d48.cf;
import g51.l;
import h75.dt;
import p51.b2;
import p69.j;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends l implements j {
    public final /* synthetic */ g CF;
    public final /* synthetic */ LoginScreens CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, LoginScreens loginScreens, p58.f fVar) {
        super(2, fVar);
        this.CF = gVar;
        this.CG = loginScreens;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new c(this.CF, this.CG, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        this.CF.B.H(new dt((byte) 0), new cf(new LoginScreens[]{new LoginScreens.Welcome(((LoginScreens.WelcomeBack) this.CG).B)}, (byte) 1));
        return b2.B;
    }
}
