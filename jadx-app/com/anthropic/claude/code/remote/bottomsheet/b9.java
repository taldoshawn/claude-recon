package com.anthropic.claude.code.remote.bottomsheet;

import f33.cb2;
import f33.ct2;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b9 extends g51.f implements p69.g {
    public boolean CH;
    public final /* synthetic */ ct2 CJ;
    public final /* synthetic */ List CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(ct2 ct2Var, List list) {
        super(1, null);
        this.CJ = ct2Var;
        this.CK = list;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            this.CH = true;
            ct2 ct2Var = this.CJ;
            ct2Var.getClass();
            Object objB = ct2Var.B(this.CK, new cb2(ct2Var, this, (byte) 2));
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
