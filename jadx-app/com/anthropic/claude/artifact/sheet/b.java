package com.anthropic.claude.artifact.sheet;

import q41.bn;
import q41.bs;
import q41.l;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements bn {
    public final bn CF;

    public b(bn bnVar) {
        this.CF = bnVar;
    }

    @Override // q41.bn
    public final void GL(l lVar, long j) throws LargeHtmlFileStore$NotText {
        if (lVar.BZ((byte) 0, 0L, j) >= 0) {
            throw new LargeHtmlFileStore$NotText("The body holds a NUL byte");
        }
        this.CF.GL(lVar, j);
    }

    @Override // q41.bn
    public final bs T() {
        return this.CF.T();
    }

    @Override // q41.bn, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.CF.close();
    }

    @Override // q41.bn, java.io.Flushable
    public final void flush() {
        this.CF.flush();
    }
}
