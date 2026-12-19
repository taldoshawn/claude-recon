package com.anthropic.claude.sentry;

import io.sentry.SentryOptions;
import io.sentry.ct;
import j07.p;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class CrashMarker implements ct {
    @Override // io.sentry.ct
    public final void F(SentryOptions sentryOptions) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath != null) {
            File file = new File(cacheDirPath);
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler == null) {
                return;
            }
            Thread.setDefaultUncaughtExceptionHandler(new p(file, defaultUncaughtExceptionHandler, (byte) 0));
        }
    }
}
