package com.anthropic.webrtc.apm;

import k77.c;

/* JADX INFO: loaded from: classes6.dex */
public final class AudioProcessor implements AutoCloseable {
    public static final boolean CF;
    public static final Throwable CG;

    static {
        boolean z;
        try {
            c.B("anthropic_apm");
            th = null;
            z = true;
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        CF = z;
        CG = th;
    }

    public static long B() {
        if (!CF) {
            return 0L;
        }
        try {
            return nativeCInterface();
        } catch (UnsatisfiedLinkError unused) {
            return 0L;
        }
    }

    private static native long nativeCInterface();

    private static native long nativeCreate(boolean z, boolean z8, boolean z10, int i, boolean z11, float f);

    private static native void nativeDestroy(long j);

    private static native void nativeGetStatistics(long j, double[] dArr);

    private static native int nativeProcess(long j, short[] sArr, int i, int i24, boolean z);

    private static native void nativeReinitialize(long j);

    private static native int nativeSetStreamDelayMs(long j, int i);

    @Override // java.lang.AutoCloseable
    public final void close() {
        throw null;
    }
}
