package com.anthropic.claude.filedownload;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class CancelPressed extends CancellationException {
    public final boolean CF;

    public CancelPressed(boolean z) {
        super("The person pressed Cancel");
        this.CF = z;
    }

    public final boolean B() {
        return this.CF;
    }
}
