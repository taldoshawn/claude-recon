package com.anthropic.claude.app;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements l55.c {
    public final ClaudeAppOverlay.ProvidedPage CF;
    public final j87.d CG;

    public r(ClaudeAppOverlay.ProvidedPage providedPage) {
        this.CF = providedPage;
        this.CG = providedPage.JX;
        providedPage.JX = null;
        providedPage.JZ = true;
    }

    @Override // l55.c
    public final void onDestroy() {
        this.CF.JZ = false;
    }
}
