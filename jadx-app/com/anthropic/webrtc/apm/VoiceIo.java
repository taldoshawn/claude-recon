package com.anthropic.webrtc.apm;

import io.sentry.hl;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k77.c;
import l38.b;
import p99.d;

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceIo implements AutoCloseable {
    public static final boolean CJ;
    public static final Throwable CK;
    public final ReentrantReadWriteLock CF = new ReentrantReadWriteLock();
    public final AtomicBoolean CG = new AtomicBoolean();
    public volatile long CH;

    public static final class Stats {
        public int appliedDelayMs;
        public long callbacksRefused;
        public boolean captureHandedOver;
        public int captureRestarts;
        public boolean captureStopped;
        public long clippedInputSamples;
        public long droppedInputFrames;
        public int inputCapacityFrames;
        public int inputDeviceId;
        public long inputFramesTimed;
        public boolean inputIsRead;
        public int inputLastError;
        public boolean inputLowLatency;
        public boolean inputMmap;
        public long inputMostAheadMs;
        public int inputQuickLosses;
        public int inputRateBelow;
        public int inputRecoveries;
        public long inputSamples;
        public long inputSamplesCountedAtOpenings;
        public int inputStreamReopens;
        public int inputStreamXRuns;
        public long inputTimedMs;
        public int inputXRuns;
        public int longestOutputQuestionMs;
        public long mostInputSamplesCountedAtAnOpening;
        public boolean openedOutputLowLatency;
        public boolean openedOutputMmap;
        public int openingsWithCount;
        public long outputCallbacks;
        public int outputDeviceId;
        public int outputLastError;
        public int outputQuestions;
        public int outputQuickLosses;
        public int outputStreamReopens;
        public int outputXRuns;
        public int outputsClosedLate;
        public boolean pipelineTooOldForBacklogCount;
        public int rawInputPeak;
        public long silenceFrames;
        public int slowOutputQuestions;
        public int startAttempts;
        public int streamReopens;
        public double echoReturnLoss = Double.NaN;
        public double echoReturnLossEnhancement = Double.NaN;
        public double delayMs = Double.NaN;
        public double outputLatencyMs = Double.NaN;
        public double inputLatencyMs = Double.NaN;
        public int captureStopMs = -1;
        public int captureReturnMs = -1;
        public int outputOpenMs = -1;
        public int inputOpenMs = -1;
        public int outputStartMs = -1;
        public int inputStartMs = -1;
        public int openingMs = -1;
        public boolean captureProcessing = true;
    }

    static {
        boolean z;
        try {
            c.B("voice_io");
            th = null;
            z = true;
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        CJ = z;
        CK = th;
    }

    public VoiceIo(b bVar) {
        if (!CJ) {
            hl.J("voice_io native library unavailable", CK);
            throw null;
        }
        if (!AudioProcessor.CF) {
            hl.J("webrtc_apm native library unavailable", AudioProcessor.CG);
            throw null;
        }
        long jB = AudioProcessor.B();
        if (jB == 0) {
            d.Q("webrtc_apm native library offers no C interface");
            throw null;
        }
        this.CH = nativeCreate(jB, bVar.B, bVar.C, bVar.D, bVar.F, bVar.G, bVar.H);
        if (this.CH != 0) {
            return;
        }
        d.Q("audio processing module could not be created");
        throw null;
    }

    public static void CS(boolean z) {
        if (CJ) {
            nativeSetInfoLogging(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeBeginPause(long j);

    private static native int nativeBufferedFrames(long j);

    private static native long nativeCreate(long j, boolean z, boolean z8, boolean z10, int i, boolean z11, float f);

    private static native long nativeCreateHandingOver(long j, long j30);

    private static native void nativeDestroy(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeEndPause(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeFlush(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeGetStats(long j, Stats stats);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String nativeLastError(long j);

    private static native boolean nativeLostInAPause(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativePlayoutSourceLive(long j);

    private static native int nativeRead(long j, short[] sArr, int i);

    private static native void nativeReleasePlayoutSource(long j, long j30);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeRenderedFrames(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeReopenInput(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeReopenInputOrGiveUp(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeReopenOutput(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSetCaptureMuted(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeSetGain(long j, float f);

    private static native void nativeSetInfoLogging(boolean z);

    private static native boolean nativeSetPlayoutSource(long j, long j30, long j60);

    private static native boolean nativeSetRoute(long j, int i, int i24, int i39, int i100, int i101, boolean z);

    private static native boolean nativeStart(long j, int i, int i24, int i39, int i100, int i101, boolean z, boolean z8, int i102, int i103, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i104);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeStartCapture(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeStop(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean nativeStopCapture(long j);

    private static native int nativeWrite(long j, short[] sArr, int i, int i24, boolean z);

    public final boolean D2(long j, long j30) {
        if (j == 0 || j30 == 0) {
            return false;
        }
        this.CF.readLock().lock();
        try {
            long j60 = this.CH;
            Boolean boolValueOf = j60 != 0 ? Boolean.valueOf(nativeSetPlayoutSource(j60, j, j30)) : null;
            this.CF.readLock().unlock();
            if (boolValueOf == null) {
                nativeReleasePlayoutSource(j, j30);
            }
            return boolValueOf != null && boolValueOf.booleanValue();
        } catch (Throwable th) {
            this.CF.readLock().unlock();
            throw th;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.CG.compareAndSet(false, true)) {
            long j = this.CH;
            if (j == 0) {
                return;
            }
            nativeStop(j);
            this.CF.writeLock().lock();
            try {
                this.CH = 0L;
                nativeDestroy(j);
            } finally {
                this.CF.writeLock().unlock();
            }
        }
    }

    public VoiceIo(long j, long j30) {
        if (j != 0 && j30 != 0) {
            if (CJ) {
                this.CH = nativeCreateHandingOver(j, j30);
                if (this.CH != 0) {
                    return;
                }
                d.Q("libvoiceclient is too old for this libvoice_io: its capture table is too short");
                throw null;
            }
            hl.J("voice_io native library unavailable. The hold that capturePipeline carries cannot be let go, so that pipeline is never freed: ask VoiceIo.isAvailableHandingOver() before VoiceCapture.deviceHandle()", CK);
            throw null;
        }
        d.B3("captureDeviceApi or capturePipeline is 0: libvoiceclient is not loaded, or the VoiceCapture is closed");
        throw null;
    }
}
