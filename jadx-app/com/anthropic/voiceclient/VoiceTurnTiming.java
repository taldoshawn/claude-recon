package com.anthropic.voiceclient;

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceTurnTiming {
    public static long[] C(long[] jArr, int i, long j, long j30) {
        long[] jArr2 = new long[12];
        nativeStep(jArr, i, j, j30, 0L, 0L, jArr2);
        return jArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeStep(long[] jArr, int i, long j, long j30, long j60, long j68, long[] jArr2);
}
