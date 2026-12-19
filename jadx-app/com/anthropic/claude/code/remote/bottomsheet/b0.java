package com.anthropic.claude.code.remote.bottomsheet;

import f16.p6;
import f16.tx;
import f33.cs8;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ cs8 CJ;
    public final /* synthetic */ p6 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(cs8 cs8Var, p6 p6Var) {
        super(2, null);
        this.CJ = cs8Var;
        this.CK = p6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            int i = 2;
            p58.f fVar = null;
            p93.b5 b5Var = new p93.b5(h9.j.BX(new tx(this.CK, (byte) 26)), new e99.q((byte) 5, i, fVar), (byte) 1);
            e99.q qVar = new e99.q((byte) 6, i, fVar);
            this.CH = true;
            Object objB7 = p93.v.B7(b5Var, qVar, this);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        this.CJ.B.setValue(p52.b9.CF);
        return p51.b2.B;
    }
}
