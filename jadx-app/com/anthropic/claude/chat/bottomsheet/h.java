package com.anthropic.claude.chat.bottomsheet;

import d98.bd1;
import d98.mm;
import d98.zv;
import k09.nf;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends g51.f implements p69.g {
    public final /* synthetic */ mm CH;
    public final /* synthetic */ ChatScreenModalBottomSheetDestination.ToolApproval CJ;
    public final /* synthetic */ boolean CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(mm mmVar, ChatScreenModalBottomSheetDestination.ToolApproval toolApproval, boolean z) {
        super(1, null);
        this.CH = mmVar;
        this.CJ = toolApproval;
        this.CK = z;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        bd1 bd1Var = this.CH.B54;
        ChatScreenModalBottomSheetDestination.ToolApproval toolApproval = this.CJ;
        String str = toolApproval.F;
        nf nfVar = toolApproval.D;
        bd1Var.B8.C(str, zv.W(nfVar), true, null, toolApproval.K, this.CK);
        return p51.b2.B;
    }
}
