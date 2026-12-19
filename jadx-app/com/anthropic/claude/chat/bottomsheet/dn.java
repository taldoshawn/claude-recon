package com.anthropic.claude.chat.bottomsheet;

import h14.h3;

/* JADX INFO: loaded from: classes4.dex */
public final class dn extends g51.f implements p69.g {
    public final /* synthetic */ h3 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn(h3 h3Var) {
        super(1, null);
        this.CH = h3Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        h3 h3Var = this.CH;
        if (h3Var.Q()) {
            h3Var.X(ResearchDetailsSheetDestination.ResearchTimeline.INSTANCE);
        }
        return p51.b2.B;
    }
}
