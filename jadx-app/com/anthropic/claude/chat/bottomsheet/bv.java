package com.anthropic.claude.chat.bottomsheet;

import d98.bh9;
import f04.fw;

/* JADX INFO: loaded from: classes4.dex */
public final class bv extends g51.f implements p69.g {
    public final /* synthetic */ bh9 CH;
    public final /* synthetic */ f04.fk CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv(bh9 bh9Var, f04.fk fkVar) {
        super(1, null);
        this.CH = bh9Var;
        this.CJ = fkVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        p82.c cVar = this.CJ.B;
        fw fwVar = this.CH.CV;
        f04.fk fkVarF = fwVar.F();
        if (fkVarF != null) {
            if (!p70.q.H(fkVarF.B, cVar) || ((Boolean) fkVarF.J.getValue()).booleanValue()) {
                fkVarF = null;
            }
            if (fkVarF != null) {
                fkVarF.J.setValue(Boolean.TRUE);
                fwVar.B(fkVarF, 2);
            }
        }
        return p51.b2.B;
    }
}
