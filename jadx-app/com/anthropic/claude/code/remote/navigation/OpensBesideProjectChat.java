package com.anthropic.claude.code.remote.navigation;

import com.anthropic.router.model.Destination;

/* JADX INFO: loaded from: classes.dex */
public interface OpensBesideProjectChat extends CodePage {
    @Override // com.anthropic.router.model.Destination
    default Destination CM(Destination destination) {
        return destination instanceof OpensBesideProjectChat ? T7(((OpensBesideProjectChat) destination).VT()) : this;
    }

    @Override // com.anthropic.router.model.Destination
    default boolean FB() {
        return VT();
    }

    OpensBesideProjectChat T7(boolean z);

    boolean VT();
}
