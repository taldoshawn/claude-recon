package com.anthropic.claude.chat.navigation;

import com.anthropic.router.model.Destination;
import k58.bg;
import k58.d0;

/* JADX INFO: loaded from: classes.dex */
public final class ChatListOnTop extends g51.b implements Destination, bg, d0 {
    public static final ChatListOnTop INSTANCE = new ChatListOnTop(-2025520421, null);
    public static final String a = "com.anthropic.claude.chat.navigation.ChatListOnTop\no";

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
    public final boolean FB() {
        return false;
    }

    @Override // k58.bg
    public final boolean MD() {
        return true;
    }

    @Override // g51.b
    public final String toString() {
        return "ChatListOnTop";
    }
}
