package com.anthropic.claude.chat.bottomsheet;

import d98.bb2;
import d98.c39;
import d98.g7;
import d98.mm;
import d98.n9;
import e00.fr;

/* JADX INFO: loaded from: classes4.dex */
public final class f1 extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ mm CJ;
    public final /* synthetic */ g7 CK;
    public final /* synthetic */ bb2 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(mm mmVar, g7 g7Var, bb2 bb2Var) {
        super(2, null);
        this.CJ = mmVar;
        this.CK = g7Var;
        this.CL = bb2Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            f88.f3 f3Var = this.CK.B;
            fr frVar = new fr(0, this.CL, null, "", "a9618266263b", 0, (byte) 21);
            this.CH = true;
            Object objBL = c39.BL(this.CJ, f3Var, frVar, new n9(this, (byte) 3));
            p59.b bVar = p59.b.CF;
            if (objBL == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
