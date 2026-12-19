package com.anthropic.claude.app.shell.content;

import com.anthropic.router.model.Destination;

/* JADX INFO: loaded from: classes.dex */
public final class OnDemandOne extends g51.b implements Destination, k58.l {
    public static final OnDemandOne INSTANCE = new OnDemandOne(-261409893, null);
    public static final String a = "onDemandOne\no";

    @Override // g32.j
    public final int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final l04.c CT() {
        return j67.b.CH;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean VM() {
        return true;
    }

    @Override // g51.b
    public final String toString() {
        return "OnDemandOne";
    }
}
