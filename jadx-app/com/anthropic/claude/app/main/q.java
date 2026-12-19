package com.anthropic.claude.app.main;

import c09.b3;
import d47.bs;
import d47.cb;
import d47.ct;
import d47.t;
import d47.w;
import g74.b1;
import p51.b2;
import z9.x;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends g51.f implements p69.g {
    public boolean CH;
    public final /* synthetic */ b1 CJ;
    public final /* synthetic */ x CK;
    public final /* synthetic */ bs CL;
    public final /* synthetic */ g56.d CM;
    public final /* synthetic */ MainAppScreens.LoggedIn CN;
    public final /* synthetic */ g53.m CP;
    public final /* synthetic */ MainAppScreens JX;
    public final /* synthetic */ d59.h JZ;
    public final /* synthetic */ l08.j K0;
    public final /* synthetic */ t K1;
    public final /* synthetic */ String K2;
    public final /* synthetic */ g56.c K3;
    public final /* synthetic */ k64.n K4;
    public final /* synthetic */ ct K5;
    public final /* synthetic */ g67.l K6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(b1 b1Var, x xVar, bs bsVar, g56.d dVar, MainAppScreens.LoggedIn loggedIn, g53.m mVar, MainAppScreens mainAppScreens, d59.h hVar, l08.j jVar, t tVar, String str, g56.c cVar, k64.n nVar, ct ctVar, g67.l lVar) {
        super(1, null);
        this.CJ = b1Var;
        this.CK = xVar;
        this.CL = bsVar;
        this.CM = dVar;
        this.CN = loggedIn;
        this.CP = mVar;
        this.JX = mainAppScreens;
        this.JZ = hVar;
        this.K0 = jVar;
        this.K1 = tVar;
        this.K2 = str;
        this.K3 = cVar;
        this.K4 = nVar;
        this.K5 = ctVar;
        this.K6 = lVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            g56.d dVar = this.CM;
            MainAppScreens.LoggedIn loggedIn = this.CN;
            g53.m mVar = this.CP;
            b3 b3Var = new b3(dVar, loggedIn, mVar, (byte) 13);
            c18.t tVar = new c18.t(dVar, loggedIn, this.JX, mVar, (byte) 4);
            byte b = 1;
            cb cbVar = new cb(this.JZ, b);
            l08.j jVar = this.K0;
            MainAppScreens.LoggedIn loggedIn2 = this.CN;
            bs bsVar = this.CL;
            d44.h hVar = new d44.h(jVar, loggedIn2, bsVar, this.K1, this.K2, this.K3, this.K4, this.K5, this.K6, b);
            this.CH = true;
            Object objBC = c00.h.BC(b3Var, tVar, this.CJ, this.CK, cbVar, hVar, bsVar, new w((p58.f) this, (byte) 0));
            p59.b bVar = p59.b.CF;
            if (objBC == bVar) {
                return bVar;
            }
        }
        return b2.B;
    }
}
