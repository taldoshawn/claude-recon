package com.anthropic.claude.stt.repo;

import z7.d;

/* JADX INFO: loaded from: classes6.dex */
public final class SpeechToTextServerClosedException extends RuntimeException {
    public final int CF;

    public SpeechToTextServerClosedException(int i) {
        super(d.R("Speech-to-text stream closed by the server with code ", i), null);
        this.CF = i;
    }
}
