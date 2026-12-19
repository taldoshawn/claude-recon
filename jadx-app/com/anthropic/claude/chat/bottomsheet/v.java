package com.anthropic.claude.chat.bottomsheet;

import d98.bg6;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ d77.m CJ;
    public final /* synthetic */ bg6 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(d77.m mVar, bg6 bg6Var) {
        super(2, null);
        this.CJ = mVar;
        this.CK = bg6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        boolean z = this.CH;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            return b2Var;
        }
        d77.m mVar = this.CJ;
        d77.m.b bVar = mVar instanceof d77.m.b ? (d77.m.b) mVar : null;
        if (bVar != null) {
            e64.w wVar = this.CK.D;
            this.CH = true;
            wVar.getClass();
            d73.h hVar = bVar.B;
            d73.b5 b5Var = hVar instanceof d73.b5 ? (d73.b5) hVar : null;
            if (b5Var == null || bVar.D == d77.dw.CG) {
                b5Var = null;
            }
            e92.l lVar = wVar.LB;
            lVar.getClass();
            if (d98.n.B(hVar) != null) {
                ((h9.cj) lVar.P).setValue(Boolean.TRUE);
            }
            Object objT = p90.b9.T(new e64.l(b5Var, wVar, hVar), this);
            p59.b bVar2 = p59.b.CF;
            if (objT != bVar2) {
                objT = b2Var;
            }
            if (objT == bVar2) {
                return bVar2;
            }
        }
        return b2Var;
    }
}
