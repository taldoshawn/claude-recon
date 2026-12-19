package com.anthropic.claude.settings.navigation;

import com.anthropic.router.model.Overlay;
import g51.b;

/* JADX INFO: loaded from: classes2.dex */
public final class SettingsDialog extends b implements Overlay {
    public static final SettingsDialog INSTANCE = new SettingsDialog(1548811483, null);
    public static final String a = "com.anthropic.claude.settings.navigation.SettingsDialog\no";

    @Override // g32.j
    public final int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Overlay
    public final boolean K0() {
        return true;
    }

    @Override // com.anthropic.router.model.Overlay
    public final boolean LZ() {
        return true;
    }

    @Override // g51.b
    public final String toString() {
        return "SettingsDialog";
    }
}
