package com.anthropic.claude.app.linkrouting;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class LinkReplaced extends CancellationException {
    public LinkReplaced() {
        super("A newer request takes the link's place");
    }
}
