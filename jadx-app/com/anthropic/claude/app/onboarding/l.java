package com.anthropic.claude.app.onboarding;

import d51.p;
import p51.b2;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends g51.f implements p69.j {
    public final /* synthetic */ b CH;
    public final /* synthetic */ l08.j CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(b bVar, l08.j jVar) {
        super(2, null);
        this.CH = bVar;
        this.CJ = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        OnboardingPage.Intro intro = OnboardingPage.Intro.INSTANCE;
        b bVar = this.CH;
        bVar.getClass();
        l51.h.B9(this.CJ, new p(intro, bVar, (byte) 0));
        return b2.B;
    }
}
