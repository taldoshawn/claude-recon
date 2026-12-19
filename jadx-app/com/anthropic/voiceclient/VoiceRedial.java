package com.anthropic.voiceclient;

import l37.b0;
import l37.n;

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceRedial {
    public final long[] B;
    public final long[] C = new long[16];

    public VoiceRedial(b0 b0Var) {
        if (!n.B) {
            p99.d.Q("libvoiceclient is not available in this process");
            throw null;
        }
        this.B = nativeOptions(b0Var.B, 0, b0Var.D, b0Var.F, b0Var.H, b0Var.J, b0Var.C, b0Var.G, b0Var.K, b0Var.L, b0Var.M, b0Var.N, b0Var.P);
        G(0, 0L, 0L, 0L, 0L);
    }

    public static long D(boolean z) {
        return z ? 1L : 0L;
    }

    private static native long[] nativeOptions(int i, int i24, long j, long j30, double d, double d42, int i39, long j60, boolean z, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4);

    private static native long nativeStep(long[] jArr, long[] jArr2, int i, long j, long j30, long j60, long j68, String str);

    public final int B(int i, String str, boolean z, boolean z8, int i24) {
        return (int) nativeStep(this.B, this.C, 6, i, D(z), D(z8), i24, str);
    }

    public final boolean C(boolean z, boolean z8) {
        return nativeStep(this.B, null, 2, D(z), D(z8), 0L, 0L, null) != 0;
    }

    public final boolean F(int i) {
        return nativeStep(this.B, null, 1, (long) i, 0L, 0L, 0L, null) != 0;
    }

    public final long G(int i, long j, long j30, long j60, long j68) {
        return nativeStep(this.B, this.C, i, j, j30, j60, j68, null);
    }
}
