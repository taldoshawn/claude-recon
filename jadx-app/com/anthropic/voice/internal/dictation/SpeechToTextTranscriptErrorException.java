package com.anthropic.voice.internal.dictation;

/* JADX INFO: loaded from: classes6.dex */
public final class SpeechToTextTranscriptErrorException extends RuntimeException {
    public final String CF;
    public final boolean CG;
    public final String CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechToTextTranscriptErrorException(String str, boolean z, String str2, int i) {
        super("The speech-to-text server reported a transcription error");
        z = (i & 2) != 0 ? false : z;
        str2 = (i & 4) != 0 ? null : str2;
        this.CF = str;
        this.CG = z;
        this.CH = str2;
    }
}
