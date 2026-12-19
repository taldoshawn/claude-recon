package com.anthropic.claude.webview;

/* JADX INFO: loaded from: classes6.dex */
public final class IsolatedWebViewProfile$Refused extends IllegalStateException {
    public final boolean CF;

    public IsolatedWebViewProfile$Refused(String str, boolean z) {
        super(str);
        this.CF = z;
    }

    public final boolean B() {
        return this.CF;
    }
}
