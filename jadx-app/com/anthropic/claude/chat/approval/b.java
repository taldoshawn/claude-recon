package com.anthropic.claude.chat.approval;

import g51.f;
import h14.h3;
import p51.b2;
import p69.j;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends f implements j {
    public final /* synthetic */ h3 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h3 h3Var) {
        super(2, null);
        this.CH = h3Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        h3 h3Var = this.CH;
        if (h3Var.Q()) {
            h3Var.X(ScheduleTaskSheetPage.ScheduleTaskApproval.INSTANCE);
        }
        return b2.B;
    }
}
