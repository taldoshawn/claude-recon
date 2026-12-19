package com.anthropic.claude.app.appstart;

/* JADX INFO: loaded from: classes3.dex */
public final class AppStartAccountMismatchException extends RuntimeException {
    public AppStartAccountMismatchException() {
        super("The server answered for a different account from this one");
    }
}
