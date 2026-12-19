package com.anthropic.claude.app.main;

import i36.b5;
import i36.b7;
import p51.b2;
import p90.b9;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ b7 CJ;
    public final /* synthetic */ MainAppScreens CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(b7 b7Var, MainAppScreens mainAppScreens) {
        super(2, null);
        this.CJ = b7Var;
        this.CK = mainAppScreens;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CH;
        b2 b2Var = b2.B;
        if (!z) {
            String str = ((MainAppScreens.LoggedIn) this.CK).B;
            this.CH = true;
            b7 b7Var = this.CJ;
            Object objBX = b9.BX(b7Var.H.C(), new b5(b7Var, str, (byte) 0), this);
            p59.b bVar = p59.b.CF;
            if (objBX != bVar) {
                objBX = b2Var;
            }
            if (objBX == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }
}
