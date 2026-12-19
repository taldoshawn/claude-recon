package com.anthropic.claude.api.result;

import d98.fq;

/* JADX INFO: loaded from: classes4.dex */
public final class RetryBudgetExceededException extends Exception {
    public RetryBudgetExceededException(long j) {
        super(fq.K(j, "retry budget exceeded ", "ms"));
    }
}
