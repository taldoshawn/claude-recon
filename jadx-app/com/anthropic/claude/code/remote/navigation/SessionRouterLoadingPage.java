package com.anthropic.claude.code.remote.navigation;

import com.anthropic.router.model.Destination;
import g51.c;
import k58.cv;

/* JADX INFO: loaded from: classes.dex */
public final class SessionRouterLoadingPage extends c implements CodePage, cv {
    public static final String a = "com.anthropic.claude.code.remote.navigation.SessionRouterLoadingPage\nsessionId\nfromArtifact\nc:VÒÓzZ";
    public final String B;
    public final boolean C;

    public SessionRouterLoadingPage(String str, boolean z) {
        this.B = str;
        this.C = z;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 2;
    }

    @Override // k58.cv
    public final boolean XM(Destination destination) {
        return true;
    }
}
