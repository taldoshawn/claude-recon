package com.anthropic.claude.bardhub.mutations;

import d87.b5;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
final class HubMutationQueue$HungAttemptCancelled extends CancellationException {
    public final b5 CF;
    public final long CG;

    public HubMutationQueue$HungAttemptCancelled(b5 b5Var, long j) {
        super("hung attempt cancelled: " + b5Var + " returned " + j + "ms into it");
        this.CF = b5Var;
        this.CG = j;
    }
}
