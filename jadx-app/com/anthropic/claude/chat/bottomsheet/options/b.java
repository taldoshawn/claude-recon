package com.anthropic.claude.chat.bottomsheet.options;

import c68.m;
import c70.g4;
import g51.f;
import p51.b2;
import p51.j;
import p69.g;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends f implements g {
    public final /* synthetic */ e04.d CH;
    public final /* synthetic */ ChatOptionsBottomSheetDestination CJ;
    public final /* synthetic */ p69.b CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e04.d dVar, ChatOptionsBottomSheetDestination chatOptionsBottomSheetDestination, p69.b bVar) {
        super(1, null);
        this.CH = dVar;
        this.CJ = chatOptionsBottomSheetDestination;
        this.CK = bVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        j.F(obj);
        String str = ((ChatOptionsBottomSheetDestination.SkillDetail) this.CJ).B;
        Boolean bool = (Boolean) this.CK.invoke();
        bool.getClass();
        m.H(this.CH.CK, new g4(str, bool));
        return b2.B;
    }
}
