package com.anthropic.claude.api.result;

import d98.fq;

/* JADX INFO: loaded from: classes3.dex */
public final class RetryAttemptTimeoutException extends Exception {
    public RetryAttemptTimeoutException(long j) {
        super(fq.K(j, "attempt exceeded ", "ms"));
    }
}
