package com.anthropic.claude.chat.bottomsheet;

import d98.d03;
import e00.gg;
import e92.kd;

/* JADX INFO: loaded from: classes4.dex */
public final class cj extends g51.f implements p69.g {
    public final /* synthetic */ gg CH;
    public final /* synthetic */ CollapsedToolsSheetDestination CJ;
    public final /* synthetic */ e65.c0 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(gg ggVar, CollapsedToolsSheetDestination collapsedToolsSheetDestination, e65.c0 c0Var) {
        super(1, null);
        this.CH = ggVar;
        this.CJ = collapsedToolsSheetDestination;
        this.CK = c0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        kd kdVar;
        p51.j.F(obj);
        gg ggVar = this.CH;
        if (ggVar != null && (kdVar = ggVar.L0) != null) {
            e65.c6 c6Var = ((CollapsedToolsSheetDestination.Narration) this.CJ).B;
            int size = this.CK.CH.size();
            boolean zJ = kdVar.J();
            d03 d03VarK = zJ ? kdVar.K(c6Var) : null;
            c68.m.H(kdVar.C, new c70.dz((String) kdVar.B.CM, size, d03VarK != null ? d03VarK.B : null, zJ ? (String) kdVar.M.invoke() : null, d03VarK != null ? d73.l.BH(d73.l.BK(d03VarK)) : 0, kdVar.N.CG.XB()));
        }
        return p51.b2.B;
    }
}
