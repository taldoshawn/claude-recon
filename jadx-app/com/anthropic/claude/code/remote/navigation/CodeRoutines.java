package com.anthropic.claude.code.remote.navigation;

import c70.ld;
import g51.c;
import k58.l;
import p70.b8;

/* JADX INFO: loaded from: classes.dex */
public final class CodeRoutines extends c implements CodePage, l {
    public static final String a = "com.anthropic.claude.code.remote.navigation.CodeRoutines\nentryPoint\nck0M";
    public final ld B;

    public CodeRoutines(ld ldVar) {
        this.B = ldVar;
    }

    public static Object a(int i, Object obj) {
        return ld.TOOLBAR;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return b8.B(CodeRoutines.class);
    }
}
