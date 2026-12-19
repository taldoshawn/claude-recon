package com.anthropic.claude.code.remote.stores;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class BinaryContentException extends IOException {
    public BinaryContentException() {
        super("Attachment contents are binary, not previewable text");
    }
}
