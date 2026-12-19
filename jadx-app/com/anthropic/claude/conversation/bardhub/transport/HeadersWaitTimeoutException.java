package com.anthropic.claude.conversation.bardhub.transport;

import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes5.dex */
final class HeadersWaitTimeoutException extends SocketTimeoutException {
    public HeadersWaitTimeoutException() {
        super("gave up waiting for the response headers so that the chat can dial again");
    }
}
