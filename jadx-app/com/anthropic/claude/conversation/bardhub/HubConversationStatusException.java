package com.anthropic.claude.conversation.bardhub;

/* JADX INFO: loaded from: classes5.dex */
public final class HubConversationStatusException extends Exception {
    public final String CF;
    public final Boolean CG;
    public final boolean CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubConversationStatusException(int i, Boolean bool, String str, String str2, boolean z) {
        super(str);
        str2 = (i & 2) != 0 ? null : str2;
        bool = (i & 8) != 0 ? null : bool;
        z = (i & 16) != 0 ? false : z;
        this.CF = str2;
        this.CG = bool;
        this.CH = z;
    }

    public final boolean B() {
        return this.CH;
    }
}
