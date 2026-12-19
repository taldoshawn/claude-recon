package com.anthropic.claude.chat.share;

import h14.h3;
import p51.b2;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends g51.f implements p69.j {
    public final /* synthetic */ e87.j CH;
    public final /* synthetic */ h3 CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e87.j jVar, h3 h3Var) {
        super(2, null);
        this.CH = jVar;
        this.CJ = h3Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH.K()) {
            this.CJ.W(ChatShareDestination.Settings.INSTANCE);
        }
        return b2.B;
    }
}
