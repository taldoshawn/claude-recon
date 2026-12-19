package com.anthropic.claude.app;

import d00.d1;

/* JADX INFO: loaded from: classes.dex */
public final class n extends g51.g implements p69.j {
    public boolean CJ;
    public final /* synthetic */ p69.j CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p69.j jVar) {
        super(2, null);
        this.CK = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        d1 d1Var = (d1) this.CH;
        p51.j.F(obj);
        if (this.CJ) {
            return obj;
        }
        ClaudeAppOverlay.AuthenticatedWeb authenticatedWeb = new ClaudeAppOverlay.AuthenticatedWeb(d1Var.B, d1Var.C, d1Var.D, d1Var.JX);
        this.CH = null;
        this.CJ = true;
        Object objInvoke = this.CK.invoke(authenticatedWeb, this);
        p59.b bVar = p59.b.CF;
        return objInvoke == bVar ? bVar : objInvoke;
    }
}
