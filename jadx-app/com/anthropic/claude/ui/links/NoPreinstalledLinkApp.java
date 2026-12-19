package com.anthropic.claude.ui.links;

import android.content.ActivityNotFoundException;

/* JADX INFO: loaded from: classes6.dex */
public final class NoPreinstalledLinkApp extends ActivityNotFoundException {
    public final int CF;

    public NoPreinstalledLinkApp(int i) {
        this.CF = i;
    }

    public final int B() {
        return this.CF;
    }
}
