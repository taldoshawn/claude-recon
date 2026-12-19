package com.anthropic.claude.networking.http;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class CallerTimedOut extends CancellationException {
    public CallerTimedOut() {
        super("The caller's time ran out");
    }
}
