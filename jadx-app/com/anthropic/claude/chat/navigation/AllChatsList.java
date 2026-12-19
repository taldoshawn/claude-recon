package com.anthropic.claude.chat.navigation;

import com.anthropic.router.model.Destination;
import k58.d0;
import k58.l;

/* JADX INFO: loaded from: classes.dex */
public final class AllChatsList extends g51.b implements Destination, l, d0 {
    public static final AllChatsList INSTANCE = new AllChatsList(1467876605, null);
    public static final String a = "com.anthropic.claude.chat.navigation.AllChatsList\no";

    @Override // g32.j
    public final int B() {
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final l04.c CT() {
        return j67.b.CH;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean VM() {
        return true;
    }

    @Override // g51.b
    public final String toString() {
        return "AllChatsList";
    }
}
