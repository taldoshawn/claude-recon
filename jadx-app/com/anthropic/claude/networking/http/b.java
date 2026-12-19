package com.anthropic.claude.networking.http;

import q41.b0;
import q41.l;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends b0 {
    @Override // q41.b0, q41.bq
    public final long CC(l lVar, long j) throws LocalSourceUnavailableException {
        try {
            return this.CF.CC(lVar, j);
        } catch (Exception e) {
            throw new LocalSourceUnavailableException(2, e);
        }
    }

    @Override // q41.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws LocalSourceUnavailableException {
        try {
            super.close();
        } catch (Exception e) {
            throw new LocalSourceUnavailableException(3, e);
        }
    }
}
