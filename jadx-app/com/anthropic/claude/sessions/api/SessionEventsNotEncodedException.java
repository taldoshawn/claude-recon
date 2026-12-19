package com.anthropic.claude.sessions.api;

import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes6.dex */
public final class SessionEventsNotEncodedException extends SerializationException {
    public SessionEventsNotEncodedException() {
        super("Session events were not sent: one could not be encoded as JSON, or nests too deep");
    }
}
