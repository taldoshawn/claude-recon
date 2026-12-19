package com.anthropic.voiceclient;

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceEncoder implements AutoCloseable {
    private static native long nativeCreate(long j, int i, int i24, int i39, int i100, int i101, int i102, boolean z, int i103, int i104, int i105, int i106);

    private static native void nativeDestroy(long j);

    private static native long nativeEncode(long j, short[] sArr, int i, int i24, long j30);

    @Override // java.lang.AutoCloseable
    public final void close() {
        throw null;
    }
}
