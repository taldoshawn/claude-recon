package com.anthropic.voice.internal.dictation;

import com.anthropic.voice.VoiceError;
import l09.q;
import l11.t;

/* JADX INFO: loaded from: classes6.dex */
public final class SpeakerHasLeft extends Exception implements t {
    @Override // l11.t
    public final VoiceError B() {
        return new VoiceError.AuthFailed("Whoever spoke has signed out.", q.G, false);
    }
}
