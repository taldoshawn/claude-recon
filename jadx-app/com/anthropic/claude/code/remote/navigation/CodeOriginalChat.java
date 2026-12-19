package com.anthropic.claude.code.remote.navigation;

import f16.bx9;
import g51.c;

/* JADX INFO: loaded from: classes.dex */
public final class CodeOriginalChat extends c implements OpensBesideProjectChat {
    public static final String a = "com.anthropic.claude.code.remote.navigation.CodeOriginalChat\nparams\nbesideItsChat\nc:MzZ";
    public final bx9 B;
    public final boolean C;

    public CodeOriginalChat(bx9 bx9Var, boolean z) {
        this.B = bx9Var;
        this.C = z;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final OpensBesideProjectChat T7(boolean z) {
        return new CodeOriginalChat(this.B, z);
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final boolean VT() {
        return this.C;
    }
}
