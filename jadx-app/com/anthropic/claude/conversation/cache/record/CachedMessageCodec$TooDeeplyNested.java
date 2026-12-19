package com.anthropic.claude.conversation.cache.record;

import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes5.dex */
public final class CachedMessageCodec$TooDeeplyNested extends SerializationException {
    public CachedMessageCodec$TooDeeplyNested() {
        super("content nested too deeply to store");
    }
}
