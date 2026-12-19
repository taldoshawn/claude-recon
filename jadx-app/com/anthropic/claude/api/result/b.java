package com.anthropic.claude.api.result;

import g51.f;
import p69.j;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends f implements j {
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        return new d27.c(new DeleteUnansweredException());
    }
}
