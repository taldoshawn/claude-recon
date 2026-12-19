package com.anthropic.voice.internal.dictation;

import z7.d;

/* JADX INFO: loaded from: classes6.dex */
public final class SpeechToTextServerClosedException extends RuntimeException {
    public final int CF;
    public final String CG;
    public final SpeechToTextTranscriptErrorException CH;

    public SpeechToTextServerClosedException(int i, String str, SpeechToTextTranscriptErrorException speechToTextTranscriptErrorException) {
        super(d.R("Speech-to-text stream closed by the server with code ", i));
        this.CF = i;
        this.CG = str;
        this.CH = speechToTextTranscriptErrorException;
    }

    public /* synthetic */ SpeechToTextServerClosedException(int i, String str, int i24) {
        this(i, (i24 & 2) != 0 ? "" : str, (SpeechToTextTranscriptErrorException) null);
    }
}
