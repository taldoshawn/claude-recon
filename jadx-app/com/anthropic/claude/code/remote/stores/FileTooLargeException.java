package com.anthropic.claude.code.remote.stores;

import d98.fq;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class FileTooLargeException extends IOException {
    public FileTooLargeException(long j) {
        super(fq.K(j, "Attachment contents exceed the ", "B inline cap"));
    }
}
