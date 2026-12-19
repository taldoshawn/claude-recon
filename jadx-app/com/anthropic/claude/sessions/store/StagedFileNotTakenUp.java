package com.anthropic.claude.sessions.store;

/* JADX INFO: loaded from: classes4.dex */
public final class StagedFileNotTakenUp extends Exception {
    public final String CF;
    public final Long CG;

    public StagedFileNotTakenUp(Long l, String str) {
        super("The session did not take up a staged file");
        this.CF = str;
        this.CG = l;
    }

    public /* synthetic */ StagedFileNotTakenUp(String str) {
        this(null, str);
    }
}
