package com.anthropic.claude.app.shell.content;

import com.anthropic.router.model.Overlay;

/* JADX INFO: loaded from: classes.dex */
public final class WidgetTemplatesOverlay extends g51.c implements Overlay {
    public static final String a = "com.anthropic.claude.app.shell.content.WidgetTemplatesOverlay\nisOverItsChat\nc:Z";
    public final boolean B;

    public WidgetTemplatesOverlay(boolean z) {
        this.B = z;
    }

    @Override // g32.j
    public final int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Overlay
    public final boolean BH() {
        return false;
    }

    @Override // com.anthropic.router.model.Overlay
    public final boolean C4() {
        return false;
    }
}
