package com.anthropic.claude.conversation.sse;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public final class SavedMessageNotAnsweredException extends RuntimeException {
    public SavedMessageNotAnsweredException(String str) {
        super("the resumed send's reply did not answer its saved message ".concat(str));
    }
}
