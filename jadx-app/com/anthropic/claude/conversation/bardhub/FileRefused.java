package com.anthropic.claude.conversation.bardhub;

import d85.w;
import d85.x;

/* JADX INFO: loaded from: classes5.dex */
public final class FileRefused extends Exception implements x, w {
    public FileRefused(Throwable th) {
        super("The session did not take up a file", th);
    }
}
