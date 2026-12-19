package com.anthropic.claude.usage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
public final class SpendLimitWriteOvertaken extends CancellationException {
    public SpendLimitWriteOvertaken() {
        super("A newer write to the same field began while this one waited for its proof");
    }
}
