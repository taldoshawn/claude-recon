package com.anthropic.claude.audio.input;

/* JADX INFO: loaded from: classes3.dex */
public final class MicrophoneAudioException extends RuntimeException {
    public final boolean CF;

    public MicrophoneAudioException(Exception exc, boolean z) {
        super(exc);
        this.CF = z;
    }
}
