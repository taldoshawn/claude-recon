package com.anthropic.claude.pro.credits;

import i63.dg;

/* JADX INFO: loaded from: classes5.dex */
public final class BillingUnavailable extends Exception {
    public final dg CF;

    public BillingUnavailable(dg dgVar) {
        super("Play Billing rc=" + (dgVar != null ? Integer.valueOf(dgVar.JX) : null));
        this.CF = dgVar;
    }
}
