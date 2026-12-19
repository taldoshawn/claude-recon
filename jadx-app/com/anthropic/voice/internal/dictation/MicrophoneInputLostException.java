package com.anthropic.voice.internal.dictation;

/* JADX INFO: loaded from: classes6.dex */
public final class MicrophoneInputLostException extends RuntimeException {
    public final int CF;

    public MicrophoneInputLostException(int i) {
        super("Microphone input lost: ".concat(i != 1 ? i != 2 ? i != 3 ? "null" : "NEVER_STARTED" : "STALLED" : "INTERRUPTED"));
        this.CF = i;
    }
}
