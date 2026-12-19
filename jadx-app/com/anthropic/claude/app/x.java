package com.anthropic.claude.app;

import c67.bg;
import h9.c6;

/* JADX INFO: loaded from: classes.dex */
public final class x extends g51.g implements p69.j {
    public boolean CJ;
    public final /* synthetic */ j29.c CK;
    public final /* synthetic */ c6 CL;
    public final /* synthetic */ p69.j CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(j29.c cVar, c6 c6Var, p69.j jVar) {
        super(2, null);
        this.CK = cVar;
        this.CL = c6Var;
        this.CM = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        j29.b5 b5Var = (j29.b5) this.CH;
        p51.j.F(obj);
        if (!this.CJ) {
            this.CH = b5Var;
            this.CJ = true;
            obj = b4.C(this.CK, this.CL, this.CM, new bg(this, (byte) 1));
            p59.b bVar = p59.b.CF;
            if (obj == bVar) {
                return bVar;
            }
        }
        return ClaudeAppOverlay.FeedbackSheet.B38((ClaudeAppOverlay.FeedbackSheet) obj, null, b5Var == j29.b5.CG, null, 223);
    }
}
