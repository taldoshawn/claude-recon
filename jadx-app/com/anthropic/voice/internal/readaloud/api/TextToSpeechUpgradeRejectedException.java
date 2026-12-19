package com.anthropic.voice.internal.readaloud.api;

import z7.d;

/* JADX INFO: loaded from: classes6.dex */
public final class TextToSpeechUpgradeRejectedException extends RuntimeException {
    public final int CF;
    public final boolean CG;
    public final boolean CH;

    public TextToSpeechUpgradeRejectedException(int i, boolean z, Throwable th, boolean z8) {
        super(d.R("Text-to-speech upgrade rejected with status ", i), th);
        this.CF = i;
        this.CG = z;
        this.CH = z8;
    }
}
