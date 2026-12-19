package com.anthropic.voiceclient;

import com.anthropic.voiceclient.VoiceSpeaker;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.LongUnaryOperator;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements AutoCloseable {
    public final ReentrantReadWriteLock CF = new ReentrantReadWriteLock();
    public long CG;
    public d CH;

    public c() throws VoiceSpeaker.Refused {
        if (!VoiceSpeaker.B3()) {
            p99.d.Q("libvoicespeaker or libvoiceclient is not available in this process");
            throw null;
        }
        int[] iArr = new int[1];
        long jNativeCreateListener = VoiceSpeaker.nativeCreateListener(VoiceSpeaker.nativeApi(), 16000, iArr);
        VoiceSpeaker.B4(jNativeCreateListener, iArr);
        this.CG = jNativeCreateListener;
    }

    public static long F(c cVar, LongUnaryOperator longUnaryOperator) {
        if (cVar == null) {
            return longUnaryOperator.applyAsLong(0L);
        }
        ReentrantReadWriteLock reentrantReadWriteLock = cVar.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            return longUnaryOperator.applyAsLong(cVar.CG);
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final void B(final d dVar, final byte[][] bArr, final c9.b bVar) throws VoiceSpeaker.Refused {
        Objects.requireNonNull(bArr, "profiles");
        final float[] fArr = {Float.NaN, Float.NaN, Float.NaN, Float.NaN};
        Integer num = bVar.B;
        final int[] iArr = {Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, num != null ? num.intValue() : Integer.MIN_VALUE};
        final int[] iArr2 = {1};
        VoiceSpeaker.B4(dVar.J(new LongUnaryOperator() { // from class: l37.b6
            @Override // java.util.function.LongUnaryOperator
            public final long applyAsLong(final long j) {
                final com.anthropic.voiceclient.c cVar = this.B;
                final int[] iArr3 = iArr2;
                final byte[][] bArr2 = bArr;
                final float[] fArr2 = fArr;
                final int[] iArr4 = iArr;
                final c9.b bVar2 = bVar;
                final com.anthropic.voiceclient.d dVar2 = dVar;
                return com.anthropic.voiceclient.c.F(cVar, new LongUnaryOperator(iArr3, j, bArr2, fArr2, iArr4, bVar2, dVar2) { // from class: l37.b7
                    public final /* synthetic */ int[] C;
                    public final /* synthetic */ long D;
                    public final /* synthetic */ byte[][] F;
                    public final /* synthetic */ float[] G;
                    public final /* synthetic */ int[] H;
                    public final /* synthetic */ com.anthropic.voiceclient.d J;

                    {
                        this.J = dVar2;
                    }

                    @Override // java.util.function.LongUnaryOperator
                    public final long applyAsLong(long j30) {
                        int iNativeArm = j30 != 0 ? VoiceSpeaker.nativeArm(j30, VoiceSpeaker.nativeApi(), this.D, this.F, this.G, this.H, null) : 5;
                        this.C[0] = iNativeArm;
                        if (iNativeArm == 0) {
                            this.B.CH = this.J;
                        }
                        if (iNativeArm == 0) {
                            return j30;
                        }
                        return 0L;
                    }
                });
            }
        }), iArr2);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.CF;
        reentrantReadWriteLock.readLock().lock();
        try {
            long j = this.CG;
            if (j != 0) {
                VoiceSpeaker.nativeShut(j);
            }
            reentrantReadWriteLock.readLock().unlock();
            reentrantReadWriteLock.writeLock().lock();
            try {
                long j30 = this.CG;
                this.CG = 0L;
                reentrantReadWriteLock.writeLock().unlock();
                if (j30 != 0) {
                    VoiceSpeaker.nativeRelease(j30);
                    d dVar = this.CH;
                    if (dVar != null) {
                        dVar.B();
                    }
                }
            } catch (Throwable th) {
                reentrantReadWriteLock.writeLock().unlock();
                throw th;
            }
        } catch (Throwable th2) {
            reentrantReadWriteLock.readLock().unlock();
            throw th2;
        }
    }
}
