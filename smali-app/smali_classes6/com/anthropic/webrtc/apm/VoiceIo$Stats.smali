.class public final Lcom/anthropic/webrtc/apm/VoiceIo$Stats;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/webrtc/apm/VoiceIo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Stats"
.end annotation


# instance fields
.field public appliedDelayMs:I

.field public callbacksRefused:J

.field public captureHandedOver:Z

.field public captureProcessing:Z

.field public captureRestarts:I

.field public captureReturnMs:I

.field public captureStopMs:I

.field public captureStopped:Z

.field public clippedInputSamples:J

.field public delayMs:D

.field public droppedInputFrames:J

.field public echoReturnLoss:D

.field public echoReturnLossEnhancement:D

.field public inputCapacityFrames:I

.field public inputDeviceId:I

.field public inputFramesTimed:J

.field public inputIsRead:Z

.field public inputLastError:I

.field public inputLatencyMs:D

.field public inputLowLatency:Z

.field public inputMmap:Z

.field public inputMostAheadMs:J

.field public inputOpenMs:I

.field public inputQuickLosses:I

.field public inputRateBelow:I

.field public inputRecoveries:I

.field public inputSamples:J

.field public inputSamplesCountedAtOpenings:J

.field public inputStartMs:I

.field public inputStreamReopens:I

.field public inputStreamXRuns:I

.field public inputTimedMs:J

.field public inputXRuns:I

.field public longestOutputQuestionMs:I

.field public mostInputSamplesCountedAtAnOpening:J

.field public openedOutputLowLatency:Z

.field public openedOutputMmap:Z

.field public openingMs:I

.field public openingsWithCount:I

.field public outputCallbacks:J

.field public outputDeviceId:I

.field public outputLastError:I

.field public outputLatencyMs:D

.field public outputOpenMs:I

.field public outputQuestions:I

.field public outputQuickLosses:I

.field public outputStartMs:I

.field public outputStreamReopens:I

.field public outputXRuns:I

.field public outputsClosedLate:I

.field public pipelineTooOldForBacklogCount:Z

.field public rawInputPeak:I

.field public silenceFrames:J

.field public slowOutputQuestions:I

.field public startAttempts:I

.field public streamReopens:I


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/high16 v0, 0x7ff8000000000000L    # Double.NaN

    iput-wide v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->echoReturnLoss:D

    iput-wide v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->echoReturnLossEnhancement:D

    iput-wide v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->delayMs:D

    iput-wide v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->outputLatencyMs:D

    iput-wide v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->inputLatencyMs:D

    const/4 v0, -0x1

    iput v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->captureStopMs:I

    iput v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->captureReturnMs:I

    iput v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->outputOpenMs:I

    iput v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->inputOpenMs:I

    iput v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->outputStartMs:I

    iput v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->inputStartMs:I

    iput v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->openingMs:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo$Stats;->captureProcessing:Z

    return-void
.end method
