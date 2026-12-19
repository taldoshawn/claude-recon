package com.anthropic.claude.chat.bottomsheet;

/* JADX INFO: loaded from: classes4.dex */
public final class c6 extends g51.f implements p69.j {
    public final /* synthetic */ l08.j CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(l08.j jVar) {
        super(2, null);
        this.CH = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        bp.C(this.CH);
        return p51.b2.B;
    }
}
