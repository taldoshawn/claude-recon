package com.anthropic.voice.internal.dictation;

/* JADX INFO: loaded from: classes6.dex */
public final class SpeechToTextConnectionStalledException extends RuntimeException {
    public SpeechToTextConnectionStalledException() {
        super("Speech-to-text server sent nothing for too long, so the connection was given up");
    }
}
