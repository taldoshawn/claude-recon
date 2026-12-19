package com.anthropic.claude.app;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends g51.f implements p69.j {
    public final /* synthetic */ p69.b CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(p69.b bVar) {
        super(2, null);
        this.CH = bVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        this.CH.invoke();
        return p51.b2.B;
    }
}
