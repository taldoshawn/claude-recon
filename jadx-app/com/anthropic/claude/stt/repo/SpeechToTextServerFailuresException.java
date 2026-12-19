package com.anthropic.claude.stt.repo;

import h0.ct;

/* JADX INFO: loaded from: classes6.dex */
public final class SpeechToTextServerFailuresException extends RuntimeException {
    public final int CF;

    public SpeechToTextServerFailuresException(int i) {
        super(ct.Q(i, "Offline dictation: stopped retrying the kept audio after ", " server failure", i == 1 ? "" : "s"));
        this.CF = i;
    }
}
