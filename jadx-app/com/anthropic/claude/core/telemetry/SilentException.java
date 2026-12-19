package com.anthropic.claude.core.telemetry;

import dalvik.annotation.optimization.NeverInline;
import g59.b1;
import g59.z;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class SilentException extends RuntimeException {
    public boolean CF;

    public SilentException(String str) {
        super(str);
    }

    @NeverInline
    public static void B(SilentException silentException, z zVar, List list, int i) {
        if ((i & 1) != 0) {
            zVar = z.CH;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        silentException.getClass();
        b1.M(b1.B, silentException, null, zVar, null, list, 26);
    }

    public SilentException(String str, Throwable th) {
        super(str, th);
    }
}
