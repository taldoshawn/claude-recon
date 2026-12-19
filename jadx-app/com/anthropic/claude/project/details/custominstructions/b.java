package com.anthropic.claude.project.details.custominstructions;

import d37.hj;
import p51.b2;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ g CJ;
    public final /* synthetic */ String CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, String str) {
        super(2, null);
        this.CJ = gVar;
        this.CK = str;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            boolean z = this.CK != null;
            this.CH = true;
            g gVar = this.CJ;
            Object objP1 = gVar.P1(z, new hj(gVar, this, (byte) 14));
            p59.b bVar = p59.b.CF;
            if (objP1 == bVar) {
                return bVar;
            }
        }
        return b2.B;
    }
}
