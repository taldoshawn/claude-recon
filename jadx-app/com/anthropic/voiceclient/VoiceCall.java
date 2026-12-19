package com.anthropic.voiceclient;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import l37.n;
import l37.q;
import l37.r;
import l37.t;
import l37.z;

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceCall implements AutoCloseable {
    public final ReentrantReadWriteLock CF;
    public long CG;
    public final VoicePlayout CH;
    public volatile boolean CJ;

    public VoiceCall(z zVar) {
        this.CF = new ReentrantReadWriteLock();
        if (!n.B) {
            p99.d.Q("libvoiceclient is not available in this process");
            throw null;
        }
        long jNativeCreate = nativeCreate(zVar.B, zVar.C, zVar.D, zVar.F, zVar.G, zVar.H, zVar.J, zVar.K, zVar.L, 500, 6, true, 1, 500, true, true, true, zVar.M, zVar.N, zVar.P, zVar.Q, zVar.R, zVar.S);
        this.CG = jNativeCreate;
        if (jNativeCreate != 0) {
            this.CH = new VoicePlayout(nativePlayout(jNativeCreate), zVar.N);
        } else {
            p99.d.Q("no jitter buffer could be made");
            throw null;
        }
    }

    public static VoiceCall B5() {
        if (n.B) {
            return new VoiceCall(nativeCreateHandingPacketsUp());
        }
        p99.d.Q("libvoiceclient is not available in this process");
        return null;
    }

    public static long B9(long j, int i, int[] iArr, q qVar, long j30) {
        qVar.getClass();
        boolean z = qVar.B;
        int i24 = qVar.C;
        int i39 = qVar.D;
        int i100 = qVar.F;
        boolean z8 = qVar.G;
        int i101 = qVar.H;
        int i102 = qVar.J;
        short s = qVar.K;
        boolean z10 = qVar.M;
        int i103 = qVar.N;
        int i104 = qVar.P;
        boolean z11 = qVar.Q;
        int i105 = qVar.R;
        int i106 = qVar.S;
        t tVar = qVar.T;
        int[] iArr2 = tVar != null ? new int[]{tVar.B, tVar.C, tVar.D, tVar.F, tVar.G, tVar.H, tVar.J, tVar.K, tVar.L, tVar.M, tVar.N, tVar.P, tVar.Q, tVar.R, tVar.S, tVar.T, tVar.V, tVar.W, tVar.X, tVar.Z, tVar.B0, tVar.B1, tVar.B2, tVar.B3, tVar.B4, tVar.B5, tVar.B6, tVar.B7, tVar.B8, tVar.B9, tVar.BB, tVar.BC, tVar.BD, tVar.BF, tVar.BG, tVar.BH, tVar.BJ, tVar.BK, tVar.BL, tVar.BM, tVar.BN, tVar.BP, tVar.BQ, tVar.BR, tVar.BS, tVar.BT, tVar.BV, tVar.BW, tVar.BX, tVar.BZ, tVar.C0, tVar.C1, tVar.C2, tVar.C3, tVar.C5, tVar.C6, tVar.C7, tVar.C8, tVar.C9, tVar.CB, tVar.CC, tVar.CD, tVar.CF, tVar.CG, tVar.CH, tVar.CJ, tVar.CK, tVar.CL, tVar.CM, tVar.CN, tVar.CP, tVar.CQ, tVar.CR, tVar.CS, tVar.CT, tVar.CV, tVar.CW, tVar.CX, tVar.CZ, tVar.D0, tVar.D1, tVar.D2, tVar.D3, tVar.D4, tVar.D5, tVar.D6, tVar.D7, tVar.D8, tVar.D9, tVar.DB, tVar.DC, tVar.DD, tVar.DF, tVar.DG, tVar.DH} : null;
        r rVar = qVar.V;
        return nativePrepare(j, "0.0.0.0", 8000, i, iArr, 40, z, i24, i39, i100, z8 ? 1 : 0, i101, i102, s, false, true, z10, i103, i104, z11, i105, i106, iArr2, rVar != null ? new int[]{rVar.B, rVar.C, rVar.D, rVar.F, rVar.G, rVar.H, rVar.J, rVar.K, rVar.L} : null, qVar.W, qVar.X, qVar.Z, qVar.B0, j30, qVar.B2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeConnectReport(long j, long[] jArr);

    private static native long nativeCreate(long j, int i, int i24, int i39, int i100, boolean z, int i101, int i102, boolean z8, int i103, int i104, boolean z10, int i105, int i106, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i107, int i108, int i109, boolean z16);

    private static native long nativeCreateHandingPacketsUp();

    private static native void nativeDestroy(long j);

    private static native long nativePlayout(long j);

    private static native long nativePrepare(long j, String str, int i, int i24, int[] iArr, int i39, boolean z, int i100, int i101, int i102, int i103, int i104, int i105, int i106, boolean z8, boolean z10, boolean z11, int i107, int i108, boolean z12, int i109, int i110, int[] iArr2, int[] iArr3, boolean z13, int i111, boolean z14, boolean z15, long j30, boolean z16);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nativeReceivePacket(long j, int i, byte[] bArr, int i24);

    private static native int nativeSay(long j, int i, int i24);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeSendPacket(long j, int i, byte[] bArr, int i24, int i39);

    private static native void nativeSendsFrom(long j, long j30);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSetAnswer(long j, int i, String str);

    private static native void nativeSetNetworks(long j, long[] jArr, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nativeSwitchTo(long j, int i, int i24, int i39, int i100);

    private static native boolean nativeTakeEvent(long j, long[] jArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeTakeOffer(long j, int i);

    public final int BC(int i, int i24, int i39) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            if (j != 0) {
                i39 = nativeSay(j, i, i24);
            }
            return i39;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final void BG(VoiceCapture voiceCapture) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            if (j != 0) {
                if (voiceCapture == null) {
                    nativeSendsFrom(j, 0L);
                } else {
                    ReentrantReadWriteLock reentrantReadWriteLock2 = voiceCapture.CF;
                    reentrantReadWriteLock2.readLock().lock();
                    try {
                        nativeSendsFrom(j, voiceCapture.CG);
                        reentrantReadWriteLock2.readLock().unlock();
                    } finally {
                        reentrantReadWriteLock2.readLock().unlock();
                    }
                }
            }
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        } catch (Throwable th) {
            reentrantReadWriteLock.readLock().unlock();
            throw th;
        }
    }

    public final void BH(long[] jArr, int[] iArr, int[] iArr2) {
        if (jArr.length != iArr.length || jArr.length != iArr2.length) {
            p99.d.B3("handles, kinds and flags must have the same length");
            return;
        }
        int[] iArr3 = new int[jArr.length * 2];
        for (int i = 0; i < jArr.length; i++) {
            int i24 = i * 2;
            iArr3[i24] = iArr[i];
            iArr3[i24 + 1] = iArr2[i];
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            if (j != 0) {
                nativeSetNetworks(j, jArr, iArr3);
            }
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final boolean BM(long[] jArr) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            boolean z = false;
            if (j != 0 && jArr.length >= 13 && nativeTakeEvent(j, jArr)) {
                z = true;
            }
            return z;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        BC(13, 0, 0);
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.writeLock().lock();
        try {
            long j = this.CG;
            this.CG = 0L;
            reentrantReadWriteLock.writeLock().unlock();
            if (j != 0) {
                nativeDestroy(j);
            }
            VoicePlayout voicePlayout = this.CH;
            if (voicePlayout != null) {
                voicePlayout.close();
            }
        } catch (Throwable th) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th;
        }
    }

    public VoiceCall(long j) {
        this.CF = new ReentrantReadWriteLock();
        this.CG = j;
        this.CH = null;
    }
}
