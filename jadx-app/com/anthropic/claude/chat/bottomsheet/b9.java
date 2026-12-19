package com.anthropic.claude.chat.bottomsheet;

/* JADX INFO: loaded from: classes4.dex */
public final class b9 extends p60.d {
    public /* synthetic */ Object CF;
    public final /* synthetic */ bb CG;
    public boolean CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(bb bbVar, p58.f fVar) {
        super(fVar);
        this.CG = bbVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.CF = obj;
        return this.CG.J(null, this);
    }
}
