package com.anthropic.voice;

import l11.r;
import p76.v;
import p80.j;
import p80.m;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static int B(long j, String str) throws VoiceError.Unsupported {
        if (j.B0(j)) {
            int iM = (int) v.M(j.B6(j, m.MILLISECONDS), -2147483648L, 2147483647L);
            if (iM < 1) {
                return 1;
            }
            return iM;
        }
        throw r.C("WebRtcTransportOptions." + str + " must be above zero, or null.");
    }
}
