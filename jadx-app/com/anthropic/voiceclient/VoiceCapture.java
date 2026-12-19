package com.anthropic.voiceclient;

import d98.fq;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import l37.h;
import l37.j;
import l37.k;
import l37.n;

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceCapture implements AutoCloseable {
    public final ReentrantReadWriteLock CF = new ReentrantReadWriteLock();
    public long CG;

    public VoiceCapture(long j, long j30, j jVar) {
        if (!n.B) {
            p99.d.Q("libvoiceclient is not available in this process");
            throw null;
        }
        if (j == 0) {
            p99.d.B3("apmApi is 0: libanthropic_apm is not loaded, or is too old to have AudioProcessor.cInterface()");
            throw null;
        }
        if (j30 == 0) {
            p99.d.B3("opusEncoderApi is 0: libanthropic_opus is not loaded, or is too old to have OpusEncoder.nativeApi()");
            throw null;
        }
        boolean z = jVar.B;
        boolean z8 = jVar.C;
        boolean z10 = jVar.D;
        int i = jVar.G;
        boolean z11 = jVar.F;
        float f = jVar.H;
        int i24 = jVar.J;
        int i39 = jVar.K;
        int i100 = jVar.L;
        int i101 = jVar.M;
        int i102 = jVar.N;
        boolean z12 = jVar.S;
        int i103 = jVar.P;
        int i104 = jVar.Q;
        int i105 = jVar.R;
        int i106 = jVar.T;
        short s = jVar.V;
        byte b = jVar.W;
        boolean z13 = jVar.X;
        long jNativeCreate = nativeCreate(j, j30, z, z8, z10, i, z11, f, i24, i39, i100, i101, i102, z12, i103, i104, i105, i106, s, b, z13 ? 1 : 0, jVar.Z, jVar.B0, true, 100, 20, 4000, jVar.B1, 30, jVar.B2, jVar.B3 & 15);
        this.CG = jNativeCreate;
        if (jNativeCreate != 0) {
            return;
        }
        StringBuilder sb = new StringBuilder("VoiceCapture could not be created (sampleRate=");
        sb.append(jVar.J);
        sb.append(", frameSamples=");
        sb.append(jVar.T);
        sb.append(", ringMs=");
        sb.append((int) jVar.V);
        sb.append(", maxBacklogMs=");
        sb.append((int) jVar.W);
        sb.append(", packetQueue=");
        sb.append(jVar.X ? 1 : 0);
        sb.append(", holdMs=");
        sb.append((int) jVar.Z);
        sb.append(", threadNice=");
        p99.d.B3(fq.M(sb, ", undatedGuardMs=100, dateMarginMs=20, mostAudioHeldMs=4000, apmMemoryMs=30). Either one of these, or one of the Opus encoder's settings, is out of the range that VoiceCapture.Settings names, or libanthropic_apm or libanthropic_opus is too old for this libvoiceclient", jVar.B0));
        throw null;
    }

    public static long BC() {
        if (n.B) {
            return nativeDeviceApi();
        }
        return 0L;
    }

    public static /* synthetic */ long BH(long j, long j30) {
        return nativeIsHeardBy(j, j30) ? 1L : 0L;
    }

    private static native int nativeAllowOnDelivery(long j, long j30, long j60);

    private static native boolean nativeAllowUntil(long j, long j30, long j60);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeAppSound(long j, boolean z);

    private static native int nativeAwaitEvents(long j, int i);

    private static native long nativeCreate(long j, long j30, boolean z, boolean z8, boolean z10, int i, boolean z11, float f, int i24, int i39, int i100, int i101, int i102, boolean z12, int i103, int i104, int i105, int i106, int i107, int i108, int i109, int i110, int i111, boolean z13, int i112, int i113, int i114, boolean z14, int i115, boolean z15, int i116);

    private static native long nativeDeviceApi();

    private static native boolean nativeIsHeardBy(long j, long j30);

    private static native boolean nativeMeasureReplies(long j, long j30, long j60);

    private static native int nativeMeters(long j, double[] dArr);

    private static native int nativeMostFrames(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nativeNextReport(long j, double[] dArr);

    private static native boolean nativeNoteAnswer(long j, long j30);

    private static native int nativeReadPacket(long j, byte[] bArr, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeRelease(long j);

    private static native int nativeReportTotals(long j, double[] dArr);

    private static native void nativeRetain(long j);

    private static native void nativeRevoke(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeRouteIs(long j, int i, boolean z, int i24);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nativeRoutesForgotten(long j);

    private static native void nativeSendTo(long j, int i, long j30);

    private static native void nativeShut(long j);

    private static native long[] nativeStats(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeWithheld(long j, int i);

    public final int B5(long j, long j30) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j60 = this.CG;
            return j60 != 0 ? nativeAllowOnDelivery(j60, j, j30) : 0;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final int B9(int i) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? nativeAwaitEvents(j, i) : 4;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final long BG() {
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

    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    public final h BM(VoicePlayout voicePlayout) {
        long j;
        if (voicePlayout == null) {
            return null;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j30 = this.CG;
            if (j30 != 0) {
                ReentrantReadWriteLock reentrantReadWriteLock2 = voicePlayout.CF;
                reentrantReadWriteLock2.readLock().lock();
                try {
                    long j60 = 0;
                    if (voicePlayout.CH) {
                        j60 = voicePlayout.CG;
                    }
                    if (j60 != 0) {
                        j = nativeMeasureReplies(j30, j60, 0L) ? 1L : 0L;
                    }
                    reentrantReadWriteLock2.readLock().unlock();
                    if (j != 0) {
                        nativeRetain(j30);
                        h hVar = new h(j30);
                        reentrantReadWriteLock.readLock().unlock();
                        return hVar;
                    }
                } catch (Throwable th) {
                    reentrantReadWriteLock2.readLock().unlock();
                    throw th;
                }
            }
            reentrantReadWriteLock.readLock().unlock();
            return null;
        } catch (Throwable th2) {
            reentrantReadWriteLock.readLock().unlock();
            throw th2;
        }
    }

    public final int BS(double[] dArr) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? nativeMeters(j, dArr) : -1;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final boolean BT(long j) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j30 = this.CG;
            boolean z = false;
            if (j30 != 0 && nativeNoteAnswer(j30, j)) {
                z = true;
            }
            return z;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final void BV() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            if (j != 0) {
                nativeRevoke(j);
            }
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final void BX() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            if (j != 0) {
                nativeSendTo(j, 0, 0L);
            }
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final k C3() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            return j != 0 ? new k(nativeStats(j)) : null;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            if (j != 0) {
                nativeShut(j);
            }
            reentrantReadWriteLock.readLock().unlock();
            reentrantReadWriteLock.writeLock().lock();
            try {
                long j30 = this.CG;
                if (j30 != 0) {
                    nativeRelease(j30);
                    this.CG = 0L;
                }
            } finally {
                reentrantReadWriteLock.writeLock().unlock();
            }
        } catch (Throwable th) {
            reentrantReadWriteLock.readLock().unlock();
            throw th;
        }
    }
}
