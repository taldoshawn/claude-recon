package com.anthropic.claude.core.telemetry;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class ClaudeRegionUnavailableException extends IOException {
    public final Integer CF;

    public ClaudeRegionUnavailableException(Integer num) {
        super("Claude is not available in this region");
        this.CF = num;
    }

    public final Integer B() {
        return this.CF;
    }
}
