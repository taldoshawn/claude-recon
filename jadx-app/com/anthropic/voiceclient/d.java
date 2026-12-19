package com.anthropic.voiceclient;

import java.util.Objects;
import java.util.function.LongUnaryOperator;
import l37.b4;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements AutoCloseable {
    public final Object CF;
    public long CG;
    public int CH;
    public boolean CJ;

    public d(byte[] bArr) throws VoiceSpeaker.Refused {
        Object obj = new Object();
        this.CF = obj;
        Objects.requireNonNull(bArr, "file");
        if (!VoiceSpeaker.B3()) {
            p99.d.Q("libvoicespeaker or libvoiceclient is not available in this process");
            throw null;
        }
        int[] iArr = new int[1];
        long jNativeCreateModel = VoiceSpeaker.nativeCreateModel(bArr, iArr);
        VoiceSpeaker.B4(jNativeCreateModel, iArr);
        synchronized (obj) {
            this.CG = jNativeCreateModel;
        }
    }

    public final void B() {
        synchronized (this.CF) {
            int i = this.CH - 1;
            this.CH = i;
            if (this.CJ && i <= 0) {
                long j = this.CG;
                if (j != 0) {
                    VoiceSpeaker.nativeDestroyModel(j);
                    this.CG = 0L;
                }
            }
        }
    }

    public final byte[] F(byte[] bArr) throws VoiceSpeaker.Refused {
        int[] iArr = {1};
        long J = J(new b4((byte) 2));
        VoiceSpeaker.B4(J, iArr);
        try {
            byte[] bArrNativeEnrolVoiceClip = VoiceSpeaker.nativeEnrolVoiceClip(J, bArr, iArr);
            if (bArrNativeEnrolVoiceClip == null) {
                throw new VoiceSpeaker.Refused(iArr[0]);
            }
            B();
            return bArrNativeEnrolVoiceClip;
        } catch (Throwable th) {
            B();
            throw th;
        }
    }

    public final long J(LongUnaryOperator longUnaryOperator) {
        long jApplyAsLong;
        synchronized (this.CF) {
            try {
                jApplyAsLong = this.CJ ? 0L : longUnaryOperator.applyAsLong(this.CG);
                if (jApplyAsLong != 0) {
                    this.CH++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jApplyAsLong;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.CF) {
            this.CJ = true;
            if (this.CH <= 0) {
                long j = this.CG;
                if (j != 0) {
                    VoiceSpeaker.nativeDestroyModel(j);
                    this.CG = 0L;
                }
            }
        }
    }
}
