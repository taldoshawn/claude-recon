package com.anthropic.claude.conversation.bardhub;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class HubOpeningDeadlineException extends IOException {
    public HubOpeningDeadlineException() {
        super("the hub timeline could not be kept up within the opening deadline");
    }
}
