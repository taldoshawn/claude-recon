package com.anthropic.claude.code.remote.stores;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class RepoSourcesUnavailableException extends Exception {
    public final List CF;

    public RepoSourcesUnavailableException(List list) {
        super("No repository source could be listed");
        this.CF = list;
    }
}
