package com.anthropic.claude.conversation.bardhub;

/* JADX INFO: loaded from: classes5.dex */
public final class SendGivenUpWithoutSignIn extends IllegalStateException {
    public final boolean CF;

    public SendGivenUpWithoutSignIn(String str, boolean z) {
        super("send refused until a sign-in that did not come ".concat(str));
        this.CF = z;
    }

    public final boolean B() {
        return this.CF;
    }
}
