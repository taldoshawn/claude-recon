package com.anthropic.claude.app;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends g51.l implements p69.j {
    public boolean CF;
    public /* synthetic */ Object CG;
    public final /* synthetic */ j29.c CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(j29.c cVar, p58.f fVar) {
        super(2, fVar);
        this.CH = cVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        b0 b0Var = new b0(this.CH, fVar);
        b0Var.CG = obj;
        return b0Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object objB;
        ClaudeAppOverlay.FeedbackSheet feedbackSheet = (ClaudeAppOverlay.FeedbackSheet) this.CG;
        p51.j.F(obj);
        boolean z = this.CF;
        p51.b2 b2Var = p51.b2.B;
        if (!z) {
            this.CG = null;
            this.CF = true;
            String str = feedbackSheet.B;
            p59.b bVar = p59.b.CF;
            if (str == null || (objB = this.CH.B(str, this)) != bVar) {
                objB = b2Var;
            }
            if (objB == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }
}
