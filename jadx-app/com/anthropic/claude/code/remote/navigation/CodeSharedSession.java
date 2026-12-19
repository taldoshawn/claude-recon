package com.anthropic.claude.code.remote.navigation;

import g51.c;
import j77.z;
import k32.f5;

/* JADX INFO: loaded from: classes.dex */
public final class CodeSharedSession extends c implements CodePage {
    public static final String a = "com.anthropic.claude.code.remote.navigation.CodeSharedSession\nsessionId\nc:VÒÓ";
    public final String B;

    public CodeSharedSession(String str) {
        this.B = str;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return new f5(z.C0(this.B));
    }
}
