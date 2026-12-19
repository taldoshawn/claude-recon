package com.anthropic.claude.serverdrivenaction;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class RunCancelledException extends CancellationException {
    public final boolean CF;
    public final CancellationException CG;

    public RunCancelledException(boolean z, CancellationException cancellationException) {
        super("Server-driven run cancelled");
        this.CF = z;
        this.CG = cancellationException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.CG;
    }
}
