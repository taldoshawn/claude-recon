package com.anthropic.claude.app;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b3 extends g51.l implements p69.g {
    public boolean CF;
    public final /* synthetic */ p69.j CG;
    public final /* synthetic */ ClaudeAppOverlay.FeedbackSheet CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(p69.j jVar, ClaudeAppOverlay.FeedbackSheet feedbackSheet, p58.f fVar) {
        super(1, fVar);
        this.CG = jVar;
        this.CH = feedbackSheet;
    }

    @Override // p60.b
    public final p58.f create(p58.f fVar) {
        return new b3(this.CG, this.CH, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (this.CF) {
            return obj;
        }
        List list = this.CH.G;
        this.CF = true;
        Object objInvoke = this.CG.invoke(list, this);
        p59.b bVar = p59.b.CF;
        return objInvoke == bVar ? bVar : objInvoke;
    }
}
