package com.anthropic.voice.internal.readaloud;

/* JADX INFO: loaded from: classes6.dex */
final class AudioPlaybackException extends Exception {
    public final Integer CF;
    public final Integer CG;

    public AudioPlaybackException(Exception exc, Integer num, Integer num2) {
        super(exc);
        this.CF = num;
        this.CG = num2;
    }

    public final Integer B() {
        return this.CG;
    }

    public final Integer C() {
        return this.CF;
    }
}
