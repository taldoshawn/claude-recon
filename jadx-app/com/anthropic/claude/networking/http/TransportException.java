package com.anthropic.claude.networking.http;

import f88.g6;
import h05.k;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class TransportException extends IOException {
    public final int CF;
    public final String CG;

    /* JADX WARN: Illegal instructions before constructor call */
    public TransportException(int i, String str, Throwable th) {
        String strCS = k.CS(str);
        super(strCS != null ? j7.b.V(g6.M(i), " (", strCS, ")") : g6.M(i), th);
        this.CF = i;
        this.CG = k.CS(str);
    }

    public final String B() {
        return this.CG;
    }

    public final int C() {
        return this.CF;
    }

    public /* synthetic */ TransportException(int i, int i24, IOException iOException) {
        this(i, (i24 & 2) == 0 ? "TOO_LARGE" : null, (i24 & 4) != 0 ? null : iOException);
    }
}
