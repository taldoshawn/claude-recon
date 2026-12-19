package com.anthropic.claude.artifact.frame;

import g59.q;
import p69.g;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements g {
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        Throwable th = (Throwable) obj;
        if (!(th instanceof OwnArtifactPages$TimedOut)) {
            z = q.Q(th);
        }
        return Boolean.valueOf(z);
    }
}
