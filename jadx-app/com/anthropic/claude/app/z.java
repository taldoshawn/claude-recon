package com.anthropic.claude.app;

import g59.bd;
import h9.c6;

/* JADX INFO: loaded from: classes.dex */
public final class z extends g51.g implements p69.j {
    public final /* synthetic */ c6 CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(c6 c6Var) {
        super(2, null);
        this.CJ = c6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        ClaudeAppOverlay.FeedbackSheet feedbackSheetC = (ClaudeAppOverlay.FeedbackSheet) this.CH;
        p51.j.F(obj);
        p69.g gVar = (p69.g) this.CJ.getValue();
        if (bd.K.G || k56.q.B9()) {
            feedbackSheetC = q.C(feedbackSheetC.F, feedbackSheetC.B, null, null, feedbackSheetC.G);
        }
        gVar.invoke(feedbackSheetC);
        return p51.b2.B;
    }
}
