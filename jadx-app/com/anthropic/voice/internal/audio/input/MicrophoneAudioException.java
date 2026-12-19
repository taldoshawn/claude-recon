package com.anthropic.voice.internal.audio.input;

import com.anthropic.voice.VoiceError;
import l09.fn;
import l11.t;
import l15.g;
import l15.h;
import l15.z;

/* JADX INFO: loaded from: classes6.dex */
public final class MicrophoneAudioException extends RuntimeException implements t {
    public final h CF;
    public final String CG;

    /* JADX WARN: Illegal instructions before constructor call */
    public MicrophoneAudioException(IllegalStateException illegalStateException, boolean z, int i) {
        z zVar;
        z = (i & 2) != 0 ? false : z;
        boolean z8 = (i & 4) == 0;
        if (z) {
            zVar = z.DEAD_OBJECT;
        } else {
            zVar = null;
            if (z8) {
                zVar = z.REFUSED_START;
            }
        }
        this(illegalStateException, zVar, (String) null);
    }

    @Override // l11.t
    public final VoiceError B() {
        return C() ? new VoiceError.MicrophoneBusy("The system refused to start the microphone.", true) : new VoiceError.MicrophoneLost("The microphone failed.", fn.F);
    }

    public final boolean C() {
        return this.CF == z.REFUSED_START;
    }

    public MicrophoneAudioException(Exception exc, g gVar) {
        this(exc, gVar.B, gVar.C);
    }

    public MicrophoneAudioException(Exception exc, h hVar, String str) {
        super(exc);
        this.CF = hVar;
        this.CG = str;
    }
}
