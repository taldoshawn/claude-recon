package com.anthropic.claude.code.remote.stores;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class GitHubSsoRequiredException extends Exception {
    public final List CF;

    public GitHubSsoRequiredException(List list) {
        super("GitHub SSO authorization required");
        this.CF = list;
    }
}
