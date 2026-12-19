package com.anthropic.voice.internal.dictation;

/* JADX INFO: loaded from: classes6.dex */
public final class SpeechToTextServerFailuresException extends RuntimeException {
    public final int CF;

    public SpeechToTextServerFailuresException(int i, String str, Throwable th) {
        super("Offline dictation: ".concat(str), th);
        this.CF = i;
    }
}
