package com.anthropic.claude.code.remote.bottomsheet;

import c70.vh;
import h14.h3;
import h9.c6;
import i62.ck;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends g51.f implements p69.g {
    public final /* synthetic */ c6 CH;
    public final /* synthetic */ h3 CJ;
    public final /* synthetic */ i63.b CK;
    public final /* synthetic */ vh CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(c6 c6Var, h3 h3Var, i63.b bVar, vh vhVar) {
        super(1, null);
        this.CH = c6Var;
        this.CJ = h3Var;
        this.CK = bVar;
        this.CL = vhVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        i63.b bVar;
        ck ckVar;
        p51.j.F(obj);
        this.CH.setValue(null);
        h3 h3Var = this.CJ;
        if (h3Var.Q() && ((bVar = this.CK) == null || (ckVar = bVar.CK) == null || !ckVar.G)) {
            h3Var.X(new CodeRemoteBottomSheetDestination.BuyCredits(this.CL));
        }
        return p51.b2.B;
    }
}
