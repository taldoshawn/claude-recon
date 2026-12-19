package com.anthropic.claude.media.player;

import androidx.media3.common.ParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class UnreadableContainerException extends ParserException {
    public UnreadableContainerException(String str, ParserException parserException) {
        super(str, parserException, false, 1);
    }
}
