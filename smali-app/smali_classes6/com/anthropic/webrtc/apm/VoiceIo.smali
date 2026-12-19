.class public final Lcom/anthropic/webrtc/apm/VoiceIo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/webrtc/apm/VoiceIo$Stats;
    }
.end annotation


# static fields
.field public static final CJ:Z

.field public static final CK:Ljava/lang/Throwable;


# instance fields
.field public final CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field public final CG:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public volatile CH:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    :try_start_0
    const-string v0, "voice_io"

    invoke-static {v0}, Lk77/c;->B(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    const/4 v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    const/4 v1, 0x0

    :goto_0
    sput-boolean v1, Lcom/anthropic/webrtc/apm/VoiceIo;->CJ:Z

    sput-object v0, Lcom/anthropic/webrtc/apm/VoiceIo;->CK:Ljava/lang/Throwable;

    return-void
.end method

.method public constructor <init>(JJ)V
    .locals 5

    .line 96
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 97
    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 98
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CG:Ljava/util/concurrent/atomic/AtomicBoolean;

    const-wide/16 v3, 0x0

    cmp-long v0, p1, v3

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    cmp-long v0, p3, v3

    if-eqz v0, :cond_2

    .line 99
    sget-boolean v0, Lcom/anthropic/webrtc/apm/VoiceIo;->CJ:Z

    if-eqz v0, :cond_1

    .line 100
    invoke-static {p1, p2, p3, p4}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeCreateHandingOver(JJ)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CH:J

    .line 101
    iget-wide p0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CH:J

    cmp-long v0, p0, v3

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const-string v0, "libvoiceclient is too old for this libvoice_io: its capture table is too short"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    throw v2

    .line 102
    :cond_1
    const-string v0, "voice_io native library unavailable. The hold that capturePipeline carries cannot be let go, so that pipeline is never freed: ask VoiceIo.isAvailableHandingOver() before VoiceCapture.deviceHandle()"

    sget-object v1, Lcom/anthropic/webrtc/apm/VoiceIo;->CK:Ljava/lang/Throwable;

    invoke-static {v0, v1}, Lio/sentry/hl;->J(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    .line 103
    :cond_2
    const-string v0, "captureDeviceApi or capturePipeline is 0: libvoiceclient is not loaded, or the VoiceCapture is closed"

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    throw v2
.end method

.method public constructor <init>(Ll38/b;)V
    .locals 11

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CG:Ljava/util/concurrent/atomic/AtomicBoolean;

    sget-boolean v0, Lcom/anthropic/webrtc/apm/VoiceIo;->CJ:Z

    const/4 v8, 0x0

    if-eqz v0, :cond_3

    sget-boolean v0, Lcom/anthropic/webrtc/apm/AudioProcessor;->CF:Z

    if-eqz v0, :cond_2

    invoke-static {}, Lcom/anthropic/webrtc/apm/AudioProcessor;->B()J

    move-result-wide v0

    const-wide/16 v9, 0x0

    cmp-long v2, v0, v9

    if-eqz v2, :cond_1

    iget-boolean v2, p1, Ll38/b;->B:Z

    iget-boolean v3, p1, Ll38/b;->C:Z

    iget-boolean v4, p1, Ll38/b;->D:Z

    iget v5, p1, Ll38/b;->F:I

    iget-boolean v6, p1, Ll38/b;->G:Z

    iget v7, p1, Ll38/b;->H:F

    invoke-static/range {v0 .. v7}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeCreate(JZZZIZF)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CH:J

    iget-wide p0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CH:J

    cmp-long v0, p0, v9

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const-string v0, "audio processing module could not be created"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    throw v8

    :cond_1
    const-string v0, "webrtc_apm native library offers no C interface"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    throw v8

    :cond_2
    const-string v0, "webrtc_apm native library unavailable"

    sget-object v1, Lcom/anthropic/webrtc/apm/AudioProcessor;->CG:Ljava/lang/Throwable;

    invoke-static {v0, v1}, Lio/sentry/hl;->J(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v8

    :cond_3
    const-string v0, "voice_io native library unavailable"

    sget-object v1, Lcom/anthropic/webrtc/apm/VoiceIo;->CK:Ljava/lang/Throwable;

    invoke-static {v0, v1}, Lio/sentry/hl;->J(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v8
.end method

.method public static synthetic B(J)Z
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeReopenInputOrGiveUp(J)Z

    move-result p0

    return p0
.end method

.method public static synthetic B4(J)J
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeRenderedFrames(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public static synthetic B5(J)Z
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeReopenOutput(J)Z

    move-result p0

    return p0
.end method

.method public static synthetic B9(J)Z
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeStartCapture(J)Z

    move-result p0

    return p0
.end method

.method public static synthetic BC(J)V
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeBeginPause(J)V

    return-void
.end method

.method public static synthetic BG(J)V
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeFlush(J)V

    return-void
.end method

.method public static synthetic BH(J)Ljava/lang/String;
    .locals 1

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeLastError(J)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic BM(ZJ)Ljava/lang/Boolean;
    .locals 1

    invoke-static {p1, p2, p0}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeLostInAPause(JZ)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic BS([SIJ)Ljava/lang/Integer;
    .locals 1

    invoke-static {p2, p3, p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeRead(J[SI)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic BT(ZJ)V
    .locals 0

    invoke-static {p1, p2, p0}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeSetCaptureMuted(JZ)V

    return-void
.end method

.method public static synthetic BV(FJ)V
    .locals 0

    invoke-static {p1, p2, p0}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeSetGain(JF)V

    return-void
.end method

.method public static synthetic BX(Ll38/d;J)Ljava/lang/Boolean;
    .locals 8

    iget v2, p0, Ll38/d;->B:I

    iget v3, p0, Ll38/d;->C:I

    iget-byte v4, p0, Ll38/d;->D:B

    iget-byte v6, p0, Ll38/d;->F:B

    iget-boolean v7, p0, Ll38/d;->G:Z

    move-wide v0, p1

    const/4 v5, 0x1

    invoke-static/range {v0 .. v7}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeSetRoute(JIIIIIZ)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic C3(Ll38/c;J)Ljava/lang/Boolean;
    .locals 17

    move-object/from16 v5, p0

    iget-char v2, v5, Ll38/c;->B:C

    iget v3, v5, Ll38/c;->C:I

    iget-byte v4, v5, Ll38/c;->D:B

    iget-byte v6, v5, Ll38/c;->F:B

    iget-boolean v7, v5, Ll38/c;->G:Z

    iget-boolean v8, v5, Ll38/c;->J:Z

    iget v9, v5, Ll38/c;->K:I

    iget v10, v5, Ll38/c;->L:I

    iget-boolean v11, v5, Ll38/c;->H:Z

    iget-boolean v12, v5, Ll38/c;->M:Z

    iget-boolean v13, v5, Ll38/c;->N:Z

    iget-boolean v14, v5, Ll38/c;->P:Z

    iget-boolean v15, v5, Ll38/c;->Q:Z

    iget v0, v5, Ll38/c;->R:I

    move/from16 v16, v0

    move-wide/from16 v0, p1

    const/4 v5, 0x1

    invoke-static/range {v0 .. v16}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeStart(JIIIIIZZIIZZZZZI)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic C4(Lcom/anthropic/webrtc/apm/VoiceIo$Stats;J)V
    .locals 0

    invoke-static {p1, p2, p0}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeGetStats(JLcom/anthropic/webrtc/apm/VoiceIo$Stats;)V

    return-void
.end method

.method public static synthetic C6(J)V
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeStop(J)V

    return-void
.end method

.method public static synthetic C8([SIIJ)Ljava/lang/Integer;
    .locals 3

    move-wide v1, p3

    const/4 p3, 0x0

    invoke-static/range {v1 .. v6}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeWrite(J[SIIZ)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic CG([SIJ)Ljava/lang/Integer;
    .locals 4

    move-wide v1, p2

    move-object v3, p0

    const/4 p0, 0x0

    const/4 p2, 0x1

    invoke-static/range {v1 .. v6}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeWrite(J[SIIZ)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public static CS(Z)V
    .locals 1

    sget-boolean v0, Lcom/anthropic/webrtc/apm/VoiceIo;->CJ:Z

    if-eqz v0, :cond_0

    invoke-static {p0}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeSetInfoLogging(Z)V

    :cond_0
    return-void
.end method

.method public static synthetic F(J)Z
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeEndPause(J)Z

    move-result p0

    return p0
.end method

.method public static synthetic J(J)Z
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeStopCapture(J)Z

    move-result p0

    return p0
.end method

.method public static synthetic S(J)Z
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeReopenInput(J)Z

    move-result p0

    return p0
.end method

.method public static synthetic W(J)Z
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativePlayoutSourceLive(J)Z

    move-result p0

    return p0
.end method

.method private static native nativeBeginPause(J)V
.end method

.method private static native nativeBufferedFrames(J)I
.end method

.method private static native nativeCreate(JZZZIZF)J
.end method

.method private static native nativeCreateHandingOver(JJ)J
.end method

.method private static native nativeDestroy(J)V
.end method

.method private static native nativeEndPause(J)Z
.end method

.method private static native nativeFlush(J)V
.end method

.method private static native nativeGetStats(JLcom/anthropic/webrtc/apm/VoiceIo$Stats;)V
.end method

.method private static native nativeLastError(J)Ljava/lang/String;
.end method

.method private static native nativeLostInAPause(JZ)Z
.end method

.method private static native nativePlayoutSourceLive(J)Z
.end method

.method private static native nativeRead(J[SI)I
.end method

.method private static native nativeReleasePlayoutSource(JJ)V
.end method

.method private static native nativeRenderedFrames(J)J
.end method

.method private static native nativeReopenInput(J)Z
.end method

.method private static native nativeReopenInputOrGiveUp(J)Z
.end method

.method private static native nativeReopenOutput(J)Z
.end method

.method private static native nativeSetCaptureMuted(JZ)V
.end method

.method private static native nativeSetGain(JF)V
.end method

.method private static native nativeSetInfoLogging(Z)V
.end method

.method private static native nativeSetPlayoutSource(JJJ)Z
.end method

.method private static native nativeSetRoute(JIIIIIZ)Z
.end method

.method private static native nativeStart(JIIIIIZZIIZZZZZI)Z
.end method

.method private static native nativeStartCapture(J)Z
.end method

.method private static native nativeStop(J)V
.end method

.method private static native nativeStopCapture(J)Z
.end method

.method private static native nativeWrite(J[SIIZ)I
.end method


# virtual methods
.method public final D2(JJ)Z
    .locals 6

    const-wide/16 v2, 0x0

    cmp-long v0, p1, v2

    if-eqz v0, :cond_2

    cmp-long v0, p3, v2

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CH:J

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    move-wide v2, p1

    move-wide v4, p3

    invoke-static/range {v0 .. v5}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeSetPlayoutSource(JJJ)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    iget-object p0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    if-nez v3, :cond_1

    invoke-static {p1, p2, p3, p4}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeReleasePlayoutSource(JJ)V

    :cond_1
    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    return v0

    :catchall_0
    move-exception v0

    iget-object p0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final close()V
    .locals 5

    iget-object v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CG:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-wide v3, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CH:J

    const-wide/16 v1, 0x0

    cmp-long v0, v3, v1

    if-nez v0, :cond_1

    :cond_0
    return-void

    :cond_1
    invoke-static {v3, v4}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeStop(J)V

    iget-object v0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    :try_start_0
    iput-wide v1, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CH:J

    invoke-static {v3, v4}, Lcom/anthropic/webrtc/apm/VoiceIo;->nativeDestroy(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    return-void

    :catchall_0
    move-exception v0

    iget-object p0, p0, Lcom/anthropic/webrtc/apm/VoiceIo;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    throw v0
.end method
