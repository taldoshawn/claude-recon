package com.anthropic.claude.code.remote.stores;

import p80.j;

/* JADX INFO: loaded from: classes4.dex */
final class LoadTimeoutException extends Exception {
    public LoadTimeoutException(long j) {
        super("environment load did not settle within ".concat(j.B7(j)));
    }
}
