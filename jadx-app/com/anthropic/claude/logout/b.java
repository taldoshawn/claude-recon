package com.anthropic.claude.logout;

import g51.f;
import h80.b4;
import h80.b5;
import h80.cf;
import p51.b2;
import p51.j;
import p58.k;
import p69.g;
import p90.b9;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends f implements g {
    public boolean CH;
    public final /* synthetic */ c CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(1, null);
        this.CJ = cVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws RestoreKeyClearFailed {
        try {
            if (this.CH) {
                j.F(obj);
            } else {
                j.F(obj);
                cf cfVar = this.CJ.V;
                this.CH = true;
                b5 b5Var = (b5) cfVar;
                Object objC = b5Var.C(new b4(b5Var, this, (byte) 0));
                p59.b bVar = p59.b.CF;
                if (objC == bVar) {
                    return bVar;
                }
            }
            return b2.B;
        } catch (Exception e) {
            k kVar = this.CG;
            kVar.getClass();
            b9.X(kVar);
            throw new RestoreKeyClearFailed(i3.b.B4(e));
        }
    }
}
