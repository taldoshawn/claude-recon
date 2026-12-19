package com.anthropic.claude.settings.navigation;

import com.anthropic.router.model.Destination;
import g51.b;
import k58.bw;

/* JADX INFO: loaded from: classes2.dex */
public final class SettingsOverPage extends b implements Destination, bw {
    public static final SettingsOverPage INSTANCE = new SettingsOverPage(-1182994346, null);
    public static final String a = "com.anthropic.claude.settings.navigation.SettingsOverPage\no";

    @Override // g32.j
    public final int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // com.anthropic.router.model.Destination
    public final int SD() {
        return 3;
    }

    @Override // g51.b
    public final String toString() {
        return "SettingsOverPage";
    }
}
