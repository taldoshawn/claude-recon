package com.anthropic.claude.chat.bottomsheet;

import d98.mm;

/* JADX INFO: loaded from: classes3.dex */
public final class dt extends g51.f implements p69.j {
    public final /* synthetic */ mm CH;
    public final /* synthetic */ l08.j CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt(mm mmVar, l08.j jVar) {
        super(2, null);
        this.CH = mmVar;
        this.CJ = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (this.CH.R7()) {
            bp.C(this.CJ);
        }
        return p51.b2.B;
    }
}
