package com.anthropic.claude.app.main;

import d37.h4;
import g59.b1;
import h9.c6;
import p51.b2;
import p90.b8;
import p90.b9;

/* JADX INFO: loaded from: classes.dex */
public final class m extends g51.l implements p69.j {
    public final /* synthetic */ c6 CF;
    public final /* synthetic */ MainAppScreens CG;
    public final /* synthetic */ b8 CH;
    public final /* synthetic */ c6 CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(c6 c6Var, MainAppScreens mainAppScreens, b8 b8Var, c6 c6Var2, p58.f fVar) {
        super(2, fVar);
        this.CF = c6Var;
        this.CG = mainAppScreens;
        this.CH = b8Var;
        this.CJ = c6Var2;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new m(this.CF, this.CG, this.CH, this.CJ, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean zBooleanValue = ((Boolean) this.CJ.getValue()).booleanValue();
        b2 b2Var = b2.B;
        if (zBooleanValue) {
            c6 c6Var = this.CF;
            j jVar = (j) c6Var.getValue();
            if (jVar != null) {
                c6Var.setValue(null);
                if (r.N((MainAppScreens.LoggedIn) this.CG, jVar.B)) {
                    b9.BF(this.CH, null, 4, new h4(jVar, (byte) 12), 1);
                    return b2Var;
                }
                b1 b1Var = b1.B;
                b1.C("Add account: the window came back on another route, so the added account is kept without asking", new g59.b2[0], "Log");
                jVar.C.invoke();
                return b2Var;
            }
        }
        return b2Var;
    }
}
