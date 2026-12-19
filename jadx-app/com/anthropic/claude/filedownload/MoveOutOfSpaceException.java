package com.anthropic.claude.filedownload;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class MoveOutOfSpaceException extends IOException {
    public MoveOutOfSpaceException() {
        super("rename failed: no space left");
    }
}
