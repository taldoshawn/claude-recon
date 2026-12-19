package com.anthropic.claude.conversation.cache.record;

import e8.l;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes.dex */
public final class CachedMessageCodec$StaleRow extends SerializationException {
    public CachedMessageCodec$StaleRow(int i) {
        super(l.P(i, "a row build ", " wrote does not decode"));
    }
}
