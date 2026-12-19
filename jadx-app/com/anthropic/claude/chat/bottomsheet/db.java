package com.anthropic.claude.chat.bottomsheet;

/* JADX INFO: loaded from: classes4.dex */
public final class db extends g51.f implements p69.j {
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ l08.j CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(boolean z, l08.j jVar) {
        super(2, null);
        this.CH = z;
        this.CJ = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CH) {
            bp.C(this.CJ);
        }
        return p51.b2.B;
    }
}
