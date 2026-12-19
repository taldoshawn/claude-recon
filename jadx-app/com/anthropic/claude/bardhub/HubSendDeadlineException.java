package com.anthropic.claude.bardhub;

import d98.fq;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class HubSendDeadlineException extends IOException {
    public HubSendDeadlineException(long j) {
        super(fq.K(j, "send deadline (", "ms) exceeded with no answer"));
    }
}
