package com.anthropic.claude.app.main;

import c67.bq;
import d38.g9;
import g66.b4;
import p51.b2;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ l08.j CJ;
    public final /* synthetic */ MainAppScreens.LoggedIn CK;
    public final /* synthetic */ d45.g CL;
    public final /* synthetic */ p69.g CM;
    public final /* synthetic */ g56.d CN;
    public final /* synthetic */ g9 CP;
    public final /* synthetic */ b4 JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(l08.j jVar, MainAppScreens.LoggedIn loggedIn, d45.g gVar, p69.g gVar2, g56.d dVar, g9 g9Var, b4 b4Var) {
        super(2, null);
        this.CJ = jVar;
        this.CK = loggedIn;
        this.CL = gVar;
        this.CM = gVar2;
        this.CN = dVar;
        this.CP = g9Var;
        this.JX = b4Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CH;
        l08.j jVar = this.CJ;
        MainAppScreens.LoggedIn loggedIn = this.CK;
        if (!z) {
            this.CH = true;
            Object objG = h.G(jVar, loggedIn, new bq(this, (byte) 12));
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        this.CL.B();
        this.CM.invoke(new k32.c(loggedIn.B));
        String str = loggedIn.B;
        MainAppScreens.LoggedIn loggedIn2 = new MainAppScreens.LoggedIn(str, h.H(this.CN, str, this.CP), c67.p.CP, loggedIn.F + 1);
        loggedIn2.C(this.JX);
        jVar.H(new d47.c((byte) 2), new c08.g(new MainAppScreens[]{loggedIn2}, (byte) 3));
        return b2.B;
    }
}
