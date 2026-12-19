package com.anthropic.claude.settings.navigation;

import g51.c;
import h64.b;
import h64.f;

/* JADX INFO: loaded from: classes6.dex */
public final class SettingsPageHint extends c implements SettingsHint {
    public final String B;
    public final b C;
    public final f D;
    public final boolean F;

    public SettingsPageHint(String str, b bVar, f fVar, boolean z) {
        this.B = str;
        this.C = bVar;
        this.D = fVar;
        this.F = z;
    }

    public final b B38() {
        return this.C;
    }

    public final f B39() {
        return this.D;
    }

    public final boolean B40() {
        return this.F;
    }

    public final String B41() {
        return this.B;
    }

    public final SettingsPageHint B42(String str) {
        return new SettingsPageHint(this.B, this.C, this.D, str != null ? str.equals("Widget") : false);
    }

    public /* synthetic */ SettingsPageHint(String str, b bVar, f fVar) {
        this(str, bVar, fVar, false);
    }
}
