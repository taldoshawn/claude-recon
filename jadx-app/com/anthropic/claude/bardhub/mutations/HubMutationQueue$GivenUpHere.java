package com.anthropic.claude.bardhub.mutations;

import com.anthropic.claude.bardhub.BardError;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
final class HubMutationQueue$GivenUpHere extends CancellationException {
    public final BardError.Terminal CF;

    public HubMutationQueue$GivenUpHere(BardError.Terminal terminal) {
        super("the request was given up");
        this.CF = terminal;
    }
}
