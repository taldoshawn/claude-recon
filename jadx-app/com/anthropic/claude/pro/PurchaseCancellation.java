package com.anthropic.claude.pro;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class PurchaseCancellation extends CancellationException {
    public final boolean CF;
    public final CancellationException CG;

    public PurchaseCancellation(boolean z, CancellationException cancellationException) {
        super(cancellationException.getMessage());
        this.CF = z;
        this.CG = cancellationException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.CG;
    }
}
