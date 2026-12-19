package com.anthropic.claude.conversation.bardhub;

/* JADX INFO: loaded from: classes5.dex */
public class SendWithdrawnOnDevice extends IllegalStateException {
    public SendWithdrawnOnDevice() {
        super("send withdrawn on this device before delivery");
    }
}
