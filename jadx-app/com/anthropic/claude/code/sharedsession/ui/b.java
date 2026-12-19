package com.anthropic.claude.code.sharedsession.ui;

import c42.d;
import c42.l;
import p90.b0;
import p90.b9;
import p90.bd;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements c42.c {
    public final b0 CF;

    public b(l lVar) {
        this.CF = b9.B(new d(null, lVar, new SharePicturesOnlyImageLoader$NotFetched("a shared session's page fetches no image but the share's own")));
    }

    @Override // c42.c
    public final bd F1() {
        return this.CF;
    }
}
