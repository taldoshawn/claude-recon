package com.anthropic.claude.chat.bottomsheet;

import d98.mm;
import e92.jx;

/* JADX INFO: loaded from: classes4.dex */
public final class f2 extends g51.f implements p69.g {
    public final /* synthetic */ mm CH;
    public final /* synthetic */ ChatScreenModalBottomSheetDestination.ViewCombinedSources CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(mm mmVar, ChatScreenModalBottomSheetDestination.ViewCombinedSources viewCombinedSources) {
        super(1, null);
        this.CH = mmVar;
        this.CJ = viewCombinedSources;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        jx jxVar = this.CH.BB3;
        ChatScreenModalBottomSheetDestination.ViewCombinedSources viewCombinedSources = this.CJ;
        c68.m.H(jxVar.C, new c70.bx(viewCombinedSources.B.size(), viewCombinedSources.C.size(), (byte) 27));
        return p51.b2.B;
    }
}
