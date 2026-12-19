package com.anthropic.claude.app.shell;

import com.anthropic.router.model.Overlay;
import g51.b;

/* JADX INFO: loaded from: classes.dex */
public final class KeyboardShortcutsList extends b implements Overlay {
    public static final KeyboardShortcutsList INSTANCE = new KeyboardShortcutsList(1380793880, null);
    public static final String a = "com.anthropic.claude.app.shell.KeyboardShortcutsList\no";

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

    @Override // g51.b
    public final String toString() {
        return "KeyboardShortcutsList";
    }
}
