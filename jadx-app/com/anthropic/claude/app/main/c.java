package com.anthropic.claude.app.main;

import c67.bq;
import h75.lp;
import p51.b2;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ l08.j CJ;
    public final /* synthetic */ MainAppScreens.LoggedIn CK;
    public final /* synthetic */ lp CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l08.j jVar, MainAppScreens.LoggedIn loggedIn, lp lpVar) {
        super(2, null);
        this.CJ = jVar;
        this.CK = loggedIn;
        this.CL = lpVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CH;
        l08.j jVar = this.CJ;
        if (!z) {
            this.CH = true;
            Object objG = h.G(jVar, this.CK, new bq(this, (byte) 12));
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        jVar.H(new d47.c((byte) 1), new c08.g(new MainAppScreens[]{new MainAppScreens.LoggedOut(this.CL, (String) null, 6)}, (byte) 2));
        return b2.B;
    }
}
