package com.anthropic.claude.sessions.store;

import j18.mc;
import j18.mf;
import p51.b2;
import p70.b5;
import p90.bf;
import p93.q;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements q {
    public final /* synthetic */ bf CF;
    public final /* synthetic */ f CG;
    public final /* synthetic */ b5 CH;

    public c(bf bfVar, f fVar, b5 b5Var) {
        this.CF = bfVar;
        this.CG = fVar;
        this.CH = b5Var;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) throws Throwable {
        mf mfVar = (mf) obj;
        if (mfVar instanceof mc) {
            if (!f.G(this.CG, this.CH, (mc) mfVar)) {
                this.CF.B1(new SessionEventStore$StreamCouldNotBeRevived("the stream failed again after its revives"));
            }
        }
        return b2.B;
    }
}
