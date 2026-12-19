package com.anthropic.claude.sessions.store;

import q41.b0;
import q41.bq;
import q41.l;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends b0 {
    public long CG;
    public final /* synthetic */ j16.b CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(bq bqVar, j16.b bVar) {
        super(bqVar);
        this.CH = bVar;
    }

    @Override // q41.b0, q41.bq
    public final long CC(l lVar, long j) throws BodyOverLimit {
        long jCC = this.CF.CC(lVar, j);
        j16.b bVar = this.CH;
        if (jCC > 0) {
            this.CG += jCC;
        }
        if (this.CG > bVar.B) {
            bVar.C = true;
        }
        if (bVar.C) {
            throw new BodyOverLimit("The file is over the limit");
        }
        return jCC;
    }
}
