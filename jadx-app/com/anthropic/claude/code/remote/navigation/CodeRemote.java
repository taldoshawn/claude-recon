package com.anthropic.claude.code.remote.navigation;

import g51.b;
import k58.d0;
import k58.l;

/* JADX INFO: loaded from: classes.dex */
public final class CodeRemote extends b implements CodePage, l, d0 {
    public static final CodeRemote INSTANCE = new CodeRemote(1825811717, null);
    public static final String a = "com.anthropic.claude.code.remote.navigation.CodeRemote\no";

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
        return "CodeRemote";
    }
}
