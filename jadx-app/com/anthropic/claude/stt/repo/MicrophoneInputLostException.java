package com.anthropic.claude.stt.repo;

import j18.bf5;

/* JADX INFO: loaded from: classes6.dex */
public final class MicrophoneInputLostException extends RuntimeException {
    public final int CF;

    public MicrophoneInputLostException(int i) {
        super("Microphone input lost: ".concat(bf5.G(i)), null);
        this.CF = i;
    }
}
