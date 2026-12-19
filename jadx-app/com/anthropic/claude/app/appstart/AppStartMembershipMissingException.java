package com.anthropic.claude.app.appstart;

/* JADX INFO: loaded from: classes3.dex */
public final class AppStartMembershipMissingException extends RuntimeException {
    public AppStartMembershipMissingException() {
        super("App start response does not list the organization it was fetched for");
    }
}
