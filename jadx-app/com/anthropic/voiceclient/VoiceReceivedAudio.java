package com.anthropic.voiceclient;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import l37.n;

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceReceivedAudio implements AutoCloseable {
    public final Object CF;
    public long CG;

    public VoiceReceivedAudio(VoicePlayout voicePlayout) {
        long jNativeCreate;
        Object obj = new Object();
        this.CF = obj;
        if (!n.B) {
            p99.d.Q("libvoiceclient is not available in this process");
            throw null;
        }
        if (voicePlayout != null) {
            ReentrantReadWriteLock reentrantReadWriteLock = voicePlayout.CF;
            reentrantReadWriteLock.readLock().lock();
            try {
                jNativeCreate = nativeCreate(voicePlayout.CG);
                reentrantReadWriteLock.readLock().unlock();
            } catch (Throwable th) {
                reentrantReadWriteLock.readLock().unlock();
                throw th;
            }
        } else {
            jNativeCreate = nativeCreate(0L);
        }
        synchronized (obj) {
            this.CG = jNativeCreate;
        }
    }

    private static native void nativeConnectionIs(long j, long j30);

    private static native long nativeCreate(long j);

    private static native void nativeDestroy(long j);

    private static native long[] nativeFigures(long j, boolean z);

    private static native void nativeReplyAnnounced(long j);

    public final void B(long j) {
        synchronized (this.CF) {
            try {
                long j30 = this.CG;
                if (j30 != 0) {
                    nativeConnectionIs(j30, j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final k57.b F(boolean z) {
        synchronized (this.CF) {
            try {
                long j = this.CG;
                if (j == 0) {
                    return null;
                }
                long[] jArrNativeFigures = nativeFigures(j, z);
                if (jArrNativeFigures == null) {
                    return null;
                }
                return new k57.b(jArrNativeFigures);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void J() {
        synchronized (this.CF) {
            try {
                long j = this.CG;
                if (j != 0) {
                    nativeReplyAnnounced(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.CF) {
            try {
                long j = this.CG;
                if (j == 0) {
                    return;
                }
                nativeDestroy(j);
                this.CG = 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
