package com.anthropic.claude.conversation.sse;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class c {
    public static /* synthetic */ int B(Throwable th) {
        if (th instanceof SavedMessageNotAnsweredException) {
            return 0;
        }
        return th instanceof AttachmentTextUnavailableException ? 1 : -2;
    }
}
