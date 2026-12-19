package com.anthropic.claude.chat.bottomsheet;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements p69.g {
    public final /* synthetic */ p69.b CF;
    public final /* synthetic */ p69.g CG;

    public d0(p69.b bVar, p69.g gVar) {
        this.CF = bVar;
        this.CG = gVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        String str = ((k32.cz) obj).B;
        this.CF.invoke();
        this.CG.invoke(new k26.m(str));
        return p51.b2.B;
    }
}
