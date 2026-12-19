package com.anthropic.claude.sessions.api;

/* JADX INFO: loaded from: classes5.dex */
public final class KeptFileNotStored extends Exception {
    public KeptFileNotStored() {
        super("A file kept for a new session could not be stored");
    }
}
