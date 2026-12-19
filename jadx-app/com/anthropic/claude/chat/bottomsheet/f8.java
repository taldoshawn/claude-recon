package com.anthropic.claude.chat.bottomsheet;

import c70.sb;
import d98.mm;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f8 extends g51.f implements p69.g {
    public final /* synthetic */ mm CH;
    public final /* synthetic */ List CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(mm mmVar, List list) {
        super(1, null);
        this.CH = mmVar;
        this.CJ = list;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        c68.m.H(this.CH.BB3.C, new sb(this.CJ.size(), (byte) 3));
        return p51.b2.B;
    }
}
