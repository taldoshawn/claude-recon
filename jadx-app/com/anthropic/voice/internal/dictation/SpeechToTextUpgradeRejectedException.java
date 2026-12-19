package com.anthropic.voice.internal.dictation;

import e8.l;

/* JADX INFO: loaded from: classes6.dex */
public final class SpeechToTextUpgradeRejectedException extends RuntimeException {
    public final int CF;
    public final boolean CG;
    public final boolean CH;

    public SpeechToTextUpgradeRejectedException(int i, boolean z, Throwable th, boolean z8) {
        super(l.P(i, "The server refused the speech-to-text connection (HTTP status ", ")"), th);
        this.CF = i;
        this.CG = z;
        this.CH = z8;
    }
}
