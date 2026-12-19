package com.anthropic.claude.chat.bottomsheet;

import d98.dh2;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends g51.f implements p69.j {
    public boolean CH;
    public final /* synthetic */ ChatScreenModalBottomSheetDestination.LocalToolApproval CJ;
    public final /* synthetic */ p69.b CK;
    public final /* synthetic */ p69.b CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ChatScreenModalBottomSheetDestination.LocalToolApproval localToolApproval, p69.b bVar, p69.b bVar2) {
        super(2, null);
        this.CJ = localToolApproval;
        this.CK = bVar;
        this.CL = bVar2;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            d54.d1 d1VarF = g10.b.F(new d52.bf(this.CL, (byte) 29));
            dh2 dh2Var = new dh2((byte) 3, 2, null);
            this.CH = true;
            Object objB7 = p93.v.B7(d1VarF, dh2Var, this);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        ChatScreenModalBottomSheetDestination.LocalToolApproval localToolApproval = this.CJ;
        String str = localToolApproval.F;
        f60.b1.D("phone tool approval sheet removed: nothing to answer", g04.b.BC("toolUseId", str != null ? new g59.m(str) : null), new g59.b2("fromVoice", Boolean.valueOf(localToolApproval.H)));
        this.CK.invoke();
        return p51.b2.B;
    }
}
