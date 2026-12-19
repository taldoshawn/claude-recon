package com.anthropic.claude.code.remote.bottomsheet;

import d37.ff;
import f16.bh5;
import f16.df4;
import f16.p6;
import h14.h3;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ h3 CJ;
    public final /* synthetic */ p6 CK;
    public final /* synthetic */ i63.b CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h3 h3Var, p6 p6Var, i63.b bVar) {
        super(2, null);
        this.CJ = h3Var;
        this.CK = p6Var;
        this.CL = bVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            h3 h3Var = this.CJ;
            ff ffVar = new ff(h9.j.BX(new df4(h3Var, this.CK, this.CL, (byte) 14)), (byte) 20);
            bh5 bh5Var = new bh5(h3Var, (byte) 5);
            this.CH = true;
            Object objB = ffVar.B(bh5Var, this);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
