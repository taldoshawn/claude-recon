package com.anthropic.claude.app.linkrouting;

import c70.rf;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class LinkEnded extends CancellationException {
    public final rf CF;

    public LinkEnded(rf rfVar) {
        super("The link ended: " + rfVar);
        this.CF = rfVar;
    }
}
