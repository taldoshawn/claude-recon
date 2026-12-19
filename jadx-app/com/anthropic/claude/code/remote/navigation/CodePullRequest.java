package com.anthropic.claude.code.remote.navigation;

import f30.b1;
import g51.c;

/* JADX INFO: loaded from: classes.dex */
public final class CodePullRequest extends c implements OpensBesideProjectChat {
    public static final String a = "com.anthropic.claude.code.remote.navigation.CodePullRequest\nparams\nbesideItsChat\nc:MzZ";
    public final b1 B;
    public final boolean C;

    public CodePullRequest(b1 b1Var, boolean z) {
        this.B = b1Var;
        this.C = z;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final OpensBesideProjectChat T7(boolean z) {
        return new CodePullRequest(this.B, z);
    }

    @Override // com.anthropic.claude.code.remote.navigation.OpensBesideProjectChat
    public final boolean VT() {
        return this.C;
    }
}
