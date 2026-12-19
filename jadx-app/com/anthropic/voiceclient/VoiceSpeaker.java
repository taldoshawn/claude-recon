package com.anthropic.voiceclient;

import c68.p;
import java.nio.charset.StandardCharsets;
import l37.b2;
import l37.n;

/* JADX INFO: loaded from: classes6.dex */
public abstract class VoiceSpeaker {

    public static final class Refused extends Exception {
        public final int CF;

        public Refused(int i) {
            super(z7.d.R("code ", i));
            this.CF = i;
        }
    }

    public static void B2(short[] sArr, int i) {
        if (i < 0 || i > sArr.length) {
            p99.d.Z(sArr.length, p.Q(i, "offset 0, length ", ", array "));
        }
    }

    public static boolean B3() {
        return b2.B && n.B;
    }

    public static void B4(long j, int[] iArr) throws Refused {
        if (j == 0) {
            throw new Refused(iArr[0]);
        }
    }

    public static int B5(String str) {
        return nativeMsToSay((str + (char) 0).getBytes(StandardCharsets.UTF_8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeApi();

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nativeArm(long j, long j30, long j60, byte[][] bArr, float[] fArr, int[] iArr, byte[] bArr2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nativeAwait(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long[] nativeCounts(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeCreateEnrolment(long j, int i, int i24, int i39, boolean z, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeCreateListener(long j, int i, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeCreateModel(byte[] bArr, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeDestroyEnrolment(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeDestroyModel(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeEncoded(long j, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native byte[] nativeEnrolVoiceClip(long j, byte[] bArr, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFeed(long j, short[] sArr, int i, int i24, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native byte[] nativeFinish(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeHear(long j, short[] sArr, int i, int i24, int i39);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeHeard(long j);

    private static native int nativeMsToSay(byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativePlace(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeRead(long j, long[] jArr, long[] jArr2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeRelease(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSetRoute(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeShut(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSoundWasPlayed(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeTakeVerdict(long j, long[] jArr);
}
