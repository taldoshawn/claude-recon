package com.anthropic.opus;

import e8.l;
import f62.bs;
import io.sentry.hl;
import k99.b;
import p99.d;

/* JADX INFO: loaded from: classes6.dex */
public final class OpusDecoder implements AutoCloseable {
    public long CF;
    public final int CG;
    public final int CH;

    public OpusDecoder(int i, int i24) {
        if (!b.B) {
            hl.J("libanthropic_opus not loaded", b.C);
            throw null;
        }
        if (i24 != 1 && i24 != 2) {
            d.B3("channels must be 1 or 2");
            throw null;
        }
        this.CG = i24;
        this.CH = i;
        long jNativeCreate = nativeCreate(i, i24, 0);
        this.CF = jNativeCreate;
        if (jNativeCreate != 0) {
            return;
        }
        d.B3(l.Q(i, "opus_decoder_create rejected sampleRate=", " channels=", i24));
        throw null;
    }

    public static long F() {
        if (!b.B) {
            return 0L;
        }
        try {
            return nativeDecoderApi();
        } catch (UnsatisfiedLinkError unused) {
            return 0L;
        }
    }

    private static native long nativeCreate(int i, int i24, int i39);

    private static native int nativeDecode(long j, byte[] bArr, int i, short[] sArr, int i24, int i39, boolean z);

    private static native long nativeDecoderApi();

    private static native void nativeDestroy(long j);

    private static native void nativeReset(long j);

    public final int B(byte[] bArr, int i, short[] sArr, int i24, boolean z) {
        long j = this.CF;
        if (j == 0) {
            d.Q("closed");
            return 0;
        }
        if (bArr != null && (i < 0 || i > bArr.length)) {
            bs.D();
            return 0;
        }
        if (i24 <= 0 || ((long) i24) * ((long) this.CG) > sArr.length) {
            bs.D();
            return 0;
        }
        if (bArr == null || i == 0 || z) {
            int i39 = this.CH / 400;
            if (i24 % i39 != 0) {
                d.B3(l.Q(i39, "a concealed or FEC-recovered frame must be a multiple of 2.5 ms (", " samples), got ", i24));
                return 0;
            }
        }
        int iNativeDecode = nativeDecode(j, bArr, i, sArr, 0, i24, z);
        if (iNativeDecode >= 0) {
            return iNativeDecode;
        }
        d.Q(z7.d.R("opus_decode failed: ", iNativeDecode));
        return 0;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        long j = this.CF;
        if (j != 0) {
            nativeDestroy(j);
            this.CF = 0L;
        }
    }

    public final void reset() {
        long j = this.CF;
        if (j != 0) {
            nativeReset(j);
        } else {
            d.Q("closed");
        }
    }
}
