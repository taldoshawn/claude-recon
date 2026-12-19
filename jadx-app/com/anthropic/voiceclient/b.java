package com.anthropic.voiceclient;

import com.anthropic.voiceclient.VoiceSpeaker;
import java.util.Arrays;
import java.util.function.LongUnaryOperator;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements AutoCloseable {
    public final Object CF;
    public long CG;
    public final int[] CH;
    public final d CJ;

    public b(d dVar, final int i, final int i24) {
        Object obj = new Object();
        this.CF = obj;
        this.CH = new int[3];
        final int[] iArr = {1};
        this.CJ = dVar;
        long J = dVar.J(new LongUnaryOperator() { // from class: l37.b1
            @Override // java.util.function.LongUnaryOperator
            public final long applyAsLong(long j) {
                return VoiceSpeaker.nativeCreateEnrolment(j, 16000, i, i24, true, iArr);
            }
        });
        synchronized (obj) {
            VoiceSpeaker.B4(J, iArr);
            this.CG = J;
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
                VoiceSpeaker.nativeDestroyEnrolment(j);
                this.CG = 0L;
                Arrays.fill(this.CH, 0);
                this.CJ.B();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
