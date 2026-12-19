package com.anthropic.claude.sunnypuddle.link;

import j18.bf5;

/* JADX INFO: loaded from: classes6.dex */
final class NotSent extends RuntimeException {
    public final int CF;
    public final Throwable CG;

    public NotSent(int i, Throwable th) {
        super(bf5.D(i));
        this.CF = i;
        this.CG = th;
    }
}
