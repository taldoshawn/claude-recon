package com.anthropic.claude.conversation.bardhub;

import d85.x;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class FileNotReached extends IOException implements x {
    public FileNotReached(IOException iOException) {
        super("The session was not reached for a file", iOException);
    }
}
