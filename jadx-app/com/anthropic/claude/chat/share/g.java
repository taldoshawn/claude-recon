package com.anthropic.claude.chat.share;

import e86.c8;
import e86.ct;
import k32.d5;
import p51.b2;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements p69.g {
    public final /* synthetic */ l08.j CF;

    public g(l08.j jVar) {
        this.CF = jVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        c8 c8Var = new c8(new SharedChatModalBottomSheetDestination.ViewEvent(((d5) obj).B), (byte) 1);
        this.CF.H(new ct((byte) 18), c8Var);
        return b2.B;
    }
}
