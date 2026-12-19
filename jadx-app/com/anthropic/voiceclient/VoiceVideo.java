package com.anthropic.voiceclient;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceVideo implements AutoCloseable {
    private static native int nativeCodec(long j, int i);

    private static native void nativeCounts(long j, int i, long[] jArr);

    private static native long nativeCreate(int[] iArr, int[] iArr2, int i, int i24, int i39, int i100, int[] iArr3, int[] iArr4, int i101, int i102, boolean z, int i103, int i104, int i105, int i106, int[] iArr5, int[] iArr6);

    private static native long nativeDecoded(long j, int i, long j30, int i24, int i39);

    private static native void nativeEndTheSession(long j);

    private static native void nativeGrant(long j, int i, int i24, int i39, int i100, int i101, int i102, boolean z, boolean z8);

    private static native long nativeIdOfTheNextName(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeJoinCall(long j, long j30);

    private static native void nativeJoinClient(long j, long j30);

    private static native int nativeOffer(long j, int i, int i24, int i39, int i100, long j30, int[] iArr);

    private static native void nativeReceivedCounts(long j, int i, long[] jArr);

    private static native boolean nativeRefuse(long j, int i, long j30);

    private static native void nativeSaid(long j, int i, int i24);

    private static native boolean nativeSend(long j, int i, int i24, int i39, ByteBuffer byteBuffer, int i100, int i101, long j30, int i102);

    private static native void nativeSendLayers(long j, int i);

    private static native void nativeShow(long j, int i, int i24);

    private static native void nativeShutAndRelease(long j);

    private static native void nativeStopTaking(long j);

    private static native boolean nativeTake(long j, ByteBuffer byteBuffer, int i, long[] jArr);

    private static native void nativeWatch(long j, int i, boolean z);

    private static native int nativeWordToSay(long j, int i);

    @Override // java.lang.AutoCloseable
    public final void close() {
        throw null;
    }
}
