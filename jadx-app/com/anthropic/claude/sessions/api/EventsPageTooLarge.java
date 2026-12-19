package com.anthropic.claude.sessions.api;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class EventsPageTooLarge extends IOException {
    public EventsPageTooLarge() {
        super("a page of a session's events is too large for this device");
    }
}
