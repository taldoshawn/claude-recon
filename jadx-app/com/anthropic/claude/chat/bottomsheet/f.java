package com.anthropic.claude.chat.bottomsheet;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends g51.f implements p69.j {
    public final /* synthetic */ ChatScreenModalBottomSheetDestination.ServerToolApproval CH;
    public final /* synthetic */ p69.b CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ChatScreenModalBottomSheetDestination.ServerToolApproval serverToolApproval, p69.b bVar) {
        super(2, null);
        this.CH = serverToolApproval;
        this.CJ = bVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        String str = this.CH.B;
        f60.b1.D("server tool approval sheet lowered: ask not pending", g04.b.BC("id", str != null ? new g59.m(str) : null));
        this.CJ.invoke();
        return p51.b2.B;
    }
}
