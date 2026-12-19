package com.anthropic.claude.chat.input.draft;

import java.io.EOFException;
import p70.b6;
import q41.bn;
import q41.bs;
import q41.g;
import q41.l;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements bn {
    public final /* synthetic */ b6 CF;
    public final /* synthetic */ long CG;

    public b(g gVar, b6 b6Var, long j) {
        this.CF = b6Var;
        this.CG = j;
    }

    @Override // q41.bn
    public final void GL(l lVar, long j) throws EOFException, StreamedJsonFile$OverTheLimit {
        b6 b6Var = this.CF;
        long j30 = b6Var.CF + j;
        b6Var.CF = j30;
        if (j30 > this.CG) {
            throw new StreamedJsonFile$OverTheLimit();
        }
        lVar.skip(j);
    }

    @Override // q41.bn
    public final bs T() {
        return bs.G;
    }

    @Override // q41.bn, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // q41.bn, java.io.Flushable
    public final void flush() {
    }
}
