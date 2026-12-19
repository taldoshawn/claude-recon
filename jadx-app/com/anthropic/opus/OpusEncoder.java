package com.anthropic.opus;

import c68.p;
import d98.fq;
import f62.bs;
import io.sentry.hl;
import k99.b;
import p99.d;

/* JADX INFO: loaded from: classes6.dex */
public final class OpusEncoder implements AutoCloseable {
    public long CF;
    public final int CG;

    public OpusEncoder(int i, int i24, int i39, int i100, int i101, int i102, boolean z, int i103, int i104, int i105) {
        if (!b.B) {
            hl.J("libanthropic_opus not loaded", b.C);
            throw null;
        }
        if (i24 != 1 && i24 != 2) {
            d.B3("channels must be 1 or 2");
            throw null;
        }
        if (i102 < 0 || i102 > 2) {
            d.B3("bitrateMode");
            throw null;
        }
        this.CG = i24;
        if (i100 != 0 && (i100 < 500 || i100 > 512000)) {
            d.B3(z7.d.R("bitrate must be 500-512000 or 0, got ", i100));
            throw null;
        }
        if (i101 < -1 || i101 > 10) {
            d.B3(z7.d.R("complexity must be 0-10 or -1, got ", i101));
            throw null;
        }
        if (i103 != 0 && i103 != 3001 && i103 != 3002) {
            d.B3("signal");
            throw null;
        }
        if (i104 < 0 || i104 > 2) {
            d.B3("inbandFec");
            throw null;
        }
        if (i105 < 0 || i105 > 100) {
            d.B3(z7.d.R("packetLossPercent must be 0-100, got ", i105));
            throw null;
        }
        long jNativeCreate = nativeCreate(i, i24, i39, i100, i101, i102, z, i103, i104, i105);
        this.CF = jNativeCreate;
        if (jNativeCreate != 0) {
            return;
        }
        d.B3(fq.M(p.R("opus_encoder_create rejected sampleRate=", i, i24, " channels=", " application="), " or a setting", i39));
        throw null;
    }

    public static long F() {
        if (!b.B) {
            return 0L;
        }
        try {
            return nativeEncoderApi();
        } catch (UnsatisfiedLinkError unused) {
            return 0L;
        }
    }

    private static native long nativeCreate(int i, int i24, int i39, int i100, int i101, int i102, boolean z, int i103, int i104, int i105);

    private static native void nativeDestroy(long j);

    private static native int nativeEncode(long j, short[] sArr, int i, int i24, byte[] bArr);

    private static native long nativeEncoderApi();

    private static native String nativeVersion();

    public final int B(short[] sArr, int i, byte[] bArr) {
        long j = this.CF;
        if (j == 0) {
            d.Q("closed");
            return 0;
        }
        if (i <= 0 || ((long) i) * ((long) this.CG) > sArr.length) {
            bs.D();
            return 0;
        }
        if (bArr.length < 4000) {
            throw new IllegalArgumentException("out must hold MAX_PACKET_BYTES (4000), got " + bArr.length);
        }
        int iNativeEncode = nativeEncode(j, sArr, 0, i, bArr);
        if (iNativeEncode >= 0) {
            return iNativeEncode;
        }
        d.Q(z7.d.R("opus_encode failed: ", iNativeEncode));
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
}
