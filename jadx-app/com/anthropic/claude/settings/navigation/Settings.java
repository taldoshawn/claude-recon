package com.anthropic.claude.settings.navigation;

import com.anthropic.router.model.Destination;
import g51.b;
import k58.bw;
import k58.l;

/* JADX INFO: loaded from: classes2.dex */
public final class Settings extends b implements Destination, bw, l {
    public static final Settings INSTANCE = new Settings(-1065982541, null);
    public static final String a = "com.anthropic.claude.settings.navigation.Settings\no";

    @Override // g32.j
    public final int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean VM() {
        return true;
    }

    @Override // g51.b
    public final String toString() {
        return "Settings";
    }
}
