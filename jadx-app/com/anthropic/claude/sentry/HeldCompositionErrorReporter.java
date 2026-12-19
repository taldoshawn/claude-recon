package com.anthropic.claude.sentry;

import io.sentry.SentryOptions;
import io.sentry.ct;
import j07.p;
import j07.x;

/* JADX INFO: loaded from: classes2.dex */
public final class HeldCompositionErrorReporter implements ct {
    public final p69.b CF = x.CF;

    @Override // io.sentry.ct
    public final void F(SentryOptions sentryOptions) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler == null) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new p(this, defaultUncaughtExceptionHandler, (byte) 1));
    }
}
