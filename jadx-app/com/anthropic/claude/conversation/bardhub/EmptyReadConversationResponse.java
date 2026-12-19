package com.anthropic.claude.conversation.bardhub;

import c61.cr3;
import e8.l;

/* JADX INFO: loaded from: classes5.dex */
public final class EmptyReadConversationResponse extends IllegalStateException {
    public EmptyReadConversationResponse(cr3 cr3Var) {
        super(l.P(cr3Var.CF, "ReadConversation returned no conversation state (outcome ", ")"));
    }
}
