package com.anthropic.claude.api.mcp.institutions;

import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes3.dex */
final class UnreadableTextEntry extends SerializationException {
    public final String CF;

    public UnreadableTextEntry(String str) {
        super("A list of text entries breaks the rule on ".concat(str));
        this.CF = str;
    }
}
