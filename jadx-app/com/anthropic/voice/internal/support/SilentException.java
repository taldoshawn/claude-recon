package com.anthropic.voice.internal.support;

import java.util.List;
import l28.bc_;
import l28.bf;

/* JADX INFO: loaded from: classes6.dex */
public final class SilentException extends RuntimeException {
    public SilentException(String str) {
        super(str, null, false, true);
    }

    public static /* synthetic */ void C(SilentException silentException, int i, int i24) {
        if ((i24 & 1) != 0) {
            i = 3;
        }
        silentException.B(i, null);
    }

    public final void B(int i, List list) {
        bf bfVar = bc_.B;
        bc_.G(this, null, i, null, list, 10);
    }

    @Override // java.lang.Throwable
    public final Throwable initCause(Throwable th) {
        return this;
    }
}
