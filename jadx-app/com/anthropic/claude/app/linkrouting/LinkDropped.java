package com.anthropic.claude.app.linkrouting;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class LinkDropped extends CancellationException {
    public LinkDropped() {
        super("A newer request or a sign-out ends the link");
    }
}
