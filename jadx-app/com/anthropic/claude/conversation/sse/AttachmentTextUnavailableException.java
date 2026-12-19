package com.anthropic.claude.conversation.sse;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class AttachmentTextUnavailableException extends Exception {
    public AttachmentTextUnavailableException(IOException iOException, String str) {
        super("attachment text not read back: ".concat(str), iOException);
    }

    public /* synthetic */ AttachmentTextUnavailableException(String str) {
        this(null, str);
    }
}
