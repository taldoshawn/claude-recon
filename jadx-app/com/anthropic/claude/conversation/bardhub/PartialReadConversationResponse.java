package com.anthropic.claude.conversation.bardhub;

/* JADX INFO: loaded from: classes5.dex */
public final class PartialReadConversationResponse extends IllegalStateException {
    public PartialReadConversationResponse() {
        super("ReadConversation served part of the conversation, not the whole");
    }
}
