package com.anthropic.voiceclient;

import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import l37.n;
import l37.v;

/* JADX INFO: loaded from: classes6.dex */
public final class VoicePlayout implements AutoCloseable {
    public static final int[] CJ = {50, 100, 200, 500, 1000, 2000, 5000};
    public final ReentrantReadWriteLock CF = new ReentrantReadWriteLock();
    public long CG;
    public final boolean CH;

    public VoicePlayout(long j, boolean z) {
        nativeRetain(j);
        this.CG = j;
        this.CH = z;
    }

    public static long F() {
        if (n.B) {
            return nativeDeviceApi();
        }
        return 0L;
    }

    private static native void nativeControl(long j, long j30, int i);

    private static native boolean nativeCounts(long j, long[] jArr);

    private static native long nativeCreate(long j, int i, int i24, int i39, int i100, boolean z, int i101, int i102, boolean z8, int i103, int i104, boolean z10, int i105, int i106, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15);

    private static native long nativeCreateEvents(long j, int i, int i24, int i39, boolean z);

    private static native long nativeCreateNotes(long j);

    private static native long nativeDeviceApi();

    private static native boolean nativeHoldsPackets(long j);

    private static native boolean nativeNewest(long j, short[] sArr);

    private static native void nativeRelease(long j);

    private static native void nativeReleaseEvents(long j);

    private static native void nativeReleaseNotes(long j);

    private static native int nativeReplyAnnounced(long j);

    private static native void nativeReplyFigures(long j, long[] jArr);

    private static native void nativeRetain(long j);

    private static native int nativeSay(long j, int i, int i24);

    private static native long[] nativeStats(long j);

    private static native boolean nativeTakeEvent(long j, long[] jArr);

    private static native void nativeUseConnection(long j, long j30, int i);

    public final boolean B(long[] jArr) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            boolean z = false;
            if (j != 0 && jArr.length >= 35 && nativeCounts(j, jArr)) {
                z = true;
            }
            return z;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final v B4() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? new v(nativeStats(j)) : null;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final long J() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            if (j != 0) {
                nativeRetain(j);
            }
            return this.CG;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final boolean S() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            boolean z = false;
            if (j != 0 && nativeHoldsPackets(j)) {
                z = true;
            }
            return z;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final boolean W(short[] sArr) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            boolean z = false;
            if (j != 0) {
                Objects.requireNonNull(sArr);
                if (nativeNewest(j, sArr)) {
                    z = true;
                }
            }
            return z;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        reentrantReadWriteLock.readLock().unlock();
        reentrantReadWriteLock.writeLock().lock();
        try {
            long j = this.CG;
            if (j != 0) {
                nativeRelease(j);
                this.CG = 0L;
            }
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }
}
