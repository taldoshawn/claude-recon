package com.anthropic.claude.app.onboarding;

import d40.r;
import d50.bq;
import j25.bg;
import p51.b2;
import p93.cg;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ f CJ;
    public final /* synthetic */ l08.j CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(f fVar, l08.j jVar) {
        super(2, null);
        this.CJ = fVar;
        this.CK = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CH;
        b2 b2Var = b2.B;
        if (!z) {
            f fVar = this.CJ;
            cg cgVarBX = h9.j.BX(new bq(fVar, this.CK, (byte) 7));
            r rVar = new r(fVar, (byte) 1);
            this.CH = true;
            Object objB = cgVarBX.B(new bg(rVar, (byte) 21), this);
            p59.b bVar = p59.b.CF;
            if (objB != bVar) {
                objB = b2Var;
            }
            if (objB == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }
}
