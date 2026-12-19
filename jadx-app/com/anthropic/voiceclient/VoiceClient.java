package com.anthropic.voiceclient;

import b13.bj;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.LongFunction;
import l37.m;
import l37.n;
import l37.p;
import l37.s;
import l37.w;
import l37.x;

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceClient implements AutoCloseable {
    public volatile long CG;
    public final boolean CH;
    public volatile boolean CJ;
    public final ReentrantReadWriteLock CF = new ReentrantReadWriteLock();
    public final ThreadLocal CK = new ThreadLocal();
    public volatile int CL = 0;
    public volatile long CM = 0;
    public volatile long CN = 0;

    public interface Listener {
        void onState(int i, String str);
    }

    public VoiceClient(long j, boolean z) {
        this.CH = z;
        this.CG = j;
    }

    public static void BX(boolean z) {
        if (n.B) {
            nativeSetInfoLogging(z);
        }
    }

    private static native long[] nativeConnectCounts(long j);

    private static native long[] nativeConnectTimeline(long j);

    private static native int nativeConnection(long j);

    private static native long nativeCreate(Listener listener, boolean z, long j, int i, int i24, int i39, int i100, boolean z8, int i101, int i102, int i103, int i104, int i105, long j30, int i106, int i107, int i108, boolean z10, int i109, int i110, boolean z11, int i111, int i112, boolean z12, int i113, int i114, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i115, int i116, boolean z19, int i117, int i118, int[] iArr, int[] iArr2, boolean z20, int i119, boolean z21, boolean z22, long j60, boolean z23);

    private static native String nativeCreateOffer(long j, String str);

    private static native void nativeDestroy(long j);

    private static native boolean nativeHasPlayout(long j);

    private static native boolean nativeHoldIsShut(long j);

    private static native boolean nativeHoldUntilConnected(long j, int i, int i24, int i39);

    private static native boolean nativeHolds(long j);

    private static native long nativeNetworkBegunOn(long j);

    private static native long[] nativeNetworkCounts(long j);

    private static native long nativeNetworkInUse(long j);

    private static native long nativeNewSoundBetween(long j, long j30, long j60, boolean z);

    private static native void nativeNoteSignallingAnswer(long j);

    private static native void nativeOpenHold(long j);

    private static native int nativeOtherNetworkWant(long j);

    private static native long nativePacketCapturedAtMs(long j, int i);

    private static native long nativePacketEnteredAtMs(long j, int i);

    private static native long[] nativePathCounts(long j);

    private static native int[] nativePathSelectionAsTaken(long j);

    private static native int nativePathState(long j);

    private static native boolean nativePlayoutBuiltIn();

    private static native void nativePlayoutControl(long j, int i);

    private static native boolean nativePlayoutHoldsPackets(long j);

    private static native long[] nativePlayoutStats(long j);

    private static native int nativePullAudio(long j, ByteBuffer byteBuffer);

    private static native long[] nativeQualityCounts(long j);

    private static native int nativeReceivePacket(long j, byte[] bArr, int i);

    private static native boolean nativeSealSentAudio(long j);

    private static native boolean nativeSendPacket(long j, byte[] bArr, int i, int i24, long j30);

    private static native String nativeSetAnswer(long j, String str);

    private static native void nativeSetInfoLogging(boolean z);

    private static native void nativeSetNetworks(long j, long[] jArr, int[] iArr);

    private static native int nativeShutHold(long j);

    private static native int nativeSilentForMs(long j);

    private static native long[] nativeStats(long j);

    private static native int nativeTakeSentAudio(long j, int[] iArr, byte[] bArr, long[] jArr);

    public final m B() {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? new m(nativeConnectCounts(j)) : null;
        } finally {
            J();
        }
    }

    public final /* synthetic */ Long B4(long j) {
        long jNativeNetworkBegunOn = nativeNetworkBegunOn(j);
        this.CN = jNativeNetworkBegunOn;
        return Long.valueOf(jNativeNetworkBegunOn);
    }

    public final p B5() {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? new p(nativeNetworkCounts(j)) : null;
        } finally {
            J();
        }
    }

    public final long B9() {
        if (!this.CF.readLock().tryLock()) {
            return this.CM;
        }
        try {
            long j = this.CG;
            long jNativeNetworkInUse = 0;
            if (j != 0) {
                jNativeNetworkInUse = nativeNetworkInUse(j);
            }
            this.CM = jNativeNetworkInUse;
            return jNativeNetworkInUse;
        } finally {
            this.CF.readLock().unlock();
        }
    }

    public final long BC(long j, long j30, boolean z) {
        this.CF.readLock().lock();
        try {
            long j60 = this.CG;
            return j60 != 0 ? nativeNewSoundBetween(j60, j, j30, z) : -1L;
        } finally {
            J();
        }
    }

    public final int BG() {
        if (!this.CF.readLock().tryLock()) {
            return this.CL;
        }
        try {
            long j = this.CG;
            int iNativeOtherNetworkWant = j != 0 ? nativeOtherNetworkWant(j) : 0;
            this.CL = iNativeOtherNetworkWant;
            return iNativeOtherNetworkWant;
        } finally {
            this.CF.readLock().unlock();
        }
    }

    public final long BH(int i) {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? nativePacketCapturedAtMs(j, i) : -1L;
        } finally {
            J();
        }
    }

    public final long BM(int i) {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? nativePacketEnteredAtMs(j, i) : -1L;
        } finally {
            J();
        }
    }

    public final s BS() {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? new s(nativePathCounts(j)) : null;
        } finally {
            J();
        }
    }

    public final w BT() {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? new w(nativeQualityCounts(j)) : null;
        } finally {
            J();
        }
    }

    public final boolean BV() {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            boolean z = false;
            if (j != 0 && nativeSealSentAudio(j)) {
                z = true;
            }
            return z;
        } finally {
            J();
        }
    }

    public final x C3() {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? new x(nativeStats(j)) : null;
        } finally {
            J();
        }
    }

    public final int C4(int[] iArr, byte[] bArr, long[] jArr) {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? nativeTakeSentAudio(j, iArr, bArr, jArr) : -1;
        } finally {
            J();
        }
    }

    public final Object C6(LongFunction longFunction) {
        this.CF.readLock().lock();
        try {
            return this.CG != 0 ? longFunction.apply(this.CG) : null;
        } finally {
            J();
        }
    }

    public final bj F() {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? new bj(nativeConnectTimeline(j)) : null;
        } finally {
            J();
        }
    }

    public final void J() {
        this.CF.readLock().unlock();
        if (this.CJ && this.CF.getReadHoldCount() == 0) {
            this.CJ = false;
            close();
        }
    }

    public final boolean S() {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            boolean z = false;
            if (j != 0 && nativeHoldIsShut(j)) {
                z = true;
            }
            return z;
        } finally {
            J();
        }
    }

    public final boolean W() {
        this.CF.readLock().lock();
        try {
            long j = this.CG;
            boolean z = false;
            if (j != 0 && nativeHolds(j)) {
                z = true;
            }
            return z;
        } finally {
            J();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.CF.getReadHoldCount() > 0) {
            this.CJ = true;
            return;
        }
        if (this.CG == 0) {
            return;
        }
        if (this.CK.get() != null) {
            p99.d.Q("close() inside onState on the network thread: post it to another thread");
            return;
        }
        this.CF.writeLock().lock();
        try {
            long j = this.CG;
            if (j == 0) {
                this.CF.writeLock().unlock();
                return;
            }
            this.CG = 0L;
            this.CF.writeLock().unlock();
            nativeDestroy(j);
        } catch (Throwable th) {
            this.CF.writeLock().unlock();
            throw th;
        }
    }
}
