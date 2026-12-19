package com.anthropic.claude.conversation.bardhub;

/* JADX INFO: loaded from: classes5.dex */
public final class SendGivenUpBehindAnotherSend extends IllegalStateException {
    public SendGivenUpBehindAnotherSend(Throwable th) {
        super("send given up behind a send the queue gave up on", th);
    }
}
