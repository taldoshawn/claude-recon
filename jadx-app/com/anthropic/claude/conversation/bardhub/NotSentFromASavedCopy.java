package com.anthropic.claude.conversation.bardhub;

import d85.x;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class NotSentFromASavedCopy extends IOException implements x {
    public NotSentFromASavedCopy() {
        super("not sent: the server has not answered the open");
    }
}
