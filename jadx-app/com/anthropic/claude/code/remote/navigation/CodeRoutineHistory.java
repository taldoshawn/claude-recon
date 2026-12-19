package com.anthropic.claude.code.remote.navigation;

import c70.ld;
import g51.c;

/* JADX INFO: loaded from: classes.dex */
public final class CodeRoutineHistory extends c implements OpensBesideProjectChat {
    public static final String a = "com.anthropic.claude.code.remote.navigation.CodeRoutineHistory\ntriggerId\nentryPoint\nbesideItsChat\nc:Vîïk0MzZ";
    public final String B;
    public final ld C;
    public final boolean D;

    public CodeRoutineHistory(String str, ld ldVar, boolean z) {
        this.B = str;
        this.C = ldVar;
        this.D = z;
    }

    public static Object a(int i, Object obj) {
        return ld.UNSPECIFIED;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final OpensBesideProjectChat T7(boolean z) {
        return new CodeRoutineHistory(this.B, this.C, z);
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final boolean VT() {
        return this.D;
    }
}
