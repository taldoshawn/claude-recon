.class public final Lcom/anthropic/voiceclient/VoiceClient;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/voiceclient/VoiceClient$Listener;
    }
.end annotation


# instance fields
.field public final CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field public volatile CG:J

.field public final CH:Z

.field public volatile CJ:Z

.field public final CK:Ljava/lang/ThreadLocal;

.field public volatile CL:I

.field public volatile CM:J

.field public volatile CN:J


# direct methods
.method public constructor <init>(JZ)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CK:Ljava/lang/ThreadLocal;

    const/4 v0, 0x0

    iput v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CL:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CM:J

    iput-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CN:J

    iput-boolean p3, p0, Lcom/anthropic/voiceclient/VoiceClient;->CH:Z

    iput-wide p1, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    return-void
.end method

.method public static BX(Z)V
    .locals 1

    sget-boolean v0, Ll37/n;->B:Z

    if-eqz v0, :cond_0

    invoke-static {p0}, Lcom/anthropic/voiceclient/VoiceClient;->nativeSetInfoLogging(Z)V

    :cond_0
    return-void
.end method

.method private static native nativeConnectCounts(J)[J
.end method

.method private static native nativeConnectTimeline(J)[J
.end method

.method private static native nativeConnection(J)I
.end method

.method private static native nativeCreate(Lcom/anthropic/voiceclient/VoiceClient$Listener;ZJIIIIZIIIIIJIIIZIIZIIZIIZZZZZZIIZII[I[IZIZZJZ)J
.end method

.method private static native nativeCreateOffer(JLjava/lang/String;)Ljava/lang/String;
.end method

.method private static native nativeDestroy(J)V
.end method

.method private static native nativeHasPlayout(J)Z
.end method

.method private static native nativeHoldIsShut(J)Z
.end method

.method private static native nativeHoldUntilConnected(JIII)Z
.end method

.method private static native nativeHolds(J)Z
.end method

.method private static native nativeNetworkBegunOn(J)J
.end method

.method private static native nativeNetworkCounts(J)[J
.end method

.method private static native nativeNetworkInUse(J)J
.end method

.method private static native nativeNewSoundBetween(JJJZ)J
.end method

.method private static native nativeNoteSignallingAnswer(J)V
.end method

.method private static native nativeOpenHold(J)V
.end method

.method private static native nativeOtherNetworkWant(J)I
.end method

.method private static native nativePacketCapturedAtMs(JI)J
.end method

.method private static native nativePacketEnteredAtMs(JI)J
.end method

.method private static native nativePathCounts(J)[J
.end method

.method private static native nativePathSelectionAsTaken(J)[I
.end method

.method private static native nativePathState(J)I
.end method

.method private static native nativePlayoutBuiltIn()Z
.end method

.method private static native nativePlayoutControl(JI)V
.end method

.method private static native nativePlayoutHoldsPackets(J)Z
.end method

.method private static native nativePlayoutStats(J)[J
.end method

.method private static native nativePullAudio(JLjava/nio/ByteBuffer;)I
.end method

.method private static native nativeQualityCounts(J)[J
.end method

.method private static native nativeReceivePacket(J[BI)I
.end method

.method private static native nativeSealSentAudio(J)Z
.end method

.method private static native nativeSendPacket(J[BIIJ)Z
.end method

.method private static native nativeSetAnswer(JLjava/lang/String;)Ljava/lang/String;
.end method

.method private static native nativeSetInfoLogging(Z)V
.end method

.method private static native nativeSetNetworks(J[J[I)V
.end method

.method private static native nativeShutHold(J)I
.end method

.method private static native nativeSilentForMs(J)I
.end method

.method private static native nativeStats(J)[J
.end method

.method private static native nativeTakeSentAudio(J[I[B[J)I
.end method


# virtual methods
.method public final B()Ll37/m;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    new-instance v3, Ll37/m;

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativeConnectCounts(J)[J

    move-result-object v0

    invoke-direct {v3, v0}, Ll37/m;-><init>([J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return-object v3

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final synthetic B4(J)Ljava/lang/Long;
    .locals 2

    invoke-static {p1, p2}, Lcom/anthropic/voiceclient/VoiceClient;->nativeNetworkBegunOn(J)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CN:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0
.end method

.method public final B5()Ll37/p;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    new-instance v3, Ll37/p;

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativeNetworkCounts(J)[J

    move-result-object v0

    invoke-direct {v3, v0}, Ll37/p;-><init>([J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return-object v3

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final B9()J
    .locals 5

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->tryLock()Z

    move-result v0

    if-nez v0, :cond_0

    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CM:J

    return-wide v0

    :cond_0
    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativeNetworkInUse(J)J

    move-result-wide v2

    :goto_0
    iput-wide v2, p0, Lcom/anthropic/voiceclient/VoiceClient;->CM:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-wide v2

    :catchall_0
    move-exception v0

    iget-object p0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final BC(JJZ)J
    .locals 7

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const-wide/16 v3, -0x1

    if-eqz v2, :cond_0

    move-wide v2, p1

    move-wide v4, p3

    move v6, p5

    invoke-static/range {v0 .. v6}, Lcom/anthropic/voiceclient/VoiceClient;->nativeNewSoundBetween(JJJZ)J

    move-result-wide v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return-wide v3

    :goto_1
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final BG()I
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->tryLock()Z

    move-result v0

    if-nez v0, :cond_0

    iget p0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CL:I

    return p0

    :cond_0
    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativeOtherNetworkWant(J)I

    move-result v3

    :cond_1
    iput v3, p0, Lcom/anthropic/voiceclient/VoiceClient;->CL:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return v3

    :catchall_0
    move-exception v0

    iget-object p0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final BH(I)J
    .locals 5

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const-wide/16 v3, -0x1

    if-eqz v2, :cond_0

    invoke-static {v0, v1, p1}, Lcom/anthropic/voiceclient/VoiceClient;->nativePacketCapturedAtMs(JI)J

    move-result-wide v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return-wide v3

    :goto_1
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final BM(I)J
    .locals 5

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const-wide/16 v3, -0x1

    if-eqz v2, :cond_0

    invoke-static {v0, v1, p1}, Lcom/anthropic/voiceclient/VoiceClient;->nativePacketEnteredAtMs(JI)J

    move-result-wide v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return-wide v3

    :goto_1
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final BS()Ll37/s;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    new-instance v3, Ll37/s;

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativePathCounts(J)[J

    move-result-object v0

    invoke-direct {v3, v0}, Ll37/s;-><init>([J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return-object v3

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final BT()Ll37/w;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    new-instance v3, Ll37/w;

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativeQualityCounts(J)[J

    move-result-object v0

    invoke-direct {v3, v0}, Ll37/w;-><init>([J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return-object v3

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final BV()Z
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativeSealSentAudio(J)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return v3

    :goto_1
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final C3()Ll37/x;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    new-instance v3, Ll37/x;

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativeStats(J)[J

    move-result-object v0

    invoke-direct {v3, v0}, Ll37/x;-><init>([J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return-object v3

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final C4([I[B[J)I
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, -0x1

    if-eqz v2, :cond_0

    invoke-static {v0, v1, p1, p2, p3}, Lcom/anthropic/voiceclient/VoiceClient;->nativeTakeSentAudio(J[I[B[J)I

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return v3

    :goto_1
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final C6(Ljava/util/function/LongFunction;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    invoke-interface {p1, v0, v1}, Ljava/util/function/LongFunction;->apply(J)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return-object v1

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final F()Lb13/bj;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    new-instance v3, Lb13/bj;

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativeConnectTimeline(J)[J

    move-result-object v0

    invoke-direct {v3, v0}, Lb13/bj;-><init>([J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return-object v3

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final J()V
    .locals 1

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    iget-boolean v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CJ:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CJ:Z

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->close()V

    :cond_0
    return-void
.end method

.method public final S()Z
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativeHoldIsShut(J)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return v3

    :goto_1
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final W()Z
    .locals 4

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceClient;->nativeHolds(J)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    return v3

    :goto_1
    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoiceClient;->J()V

    throw v0
.end method

.method public final close()V
    .locals 6

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->getReadHoldCount()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CJ:Z

    return-void

    :cond_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v0, v0, v4

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CK:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    :try_start_0
    iget-wide v2, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    cmp-long v0, v2, v4

    if-nez v0, :cond_2

    iget-object p0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    return-void

    :cond_2
    :try_start_1
    iput-wide v4, p0, Lcom/anthropic/voiceclient/VoiceClient;->CG:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object p0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    invoke-static {v2, v3}, Lcom/anthropic/voiceclient/VoiceClient;->nativeDestroy(J)V

    return-void

    :catchall_0
    move-exception v0

    iget-object p0, p0, Lcom/anthropic/voiceclient/VoiceClient;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    throw v0

    :cond_3
    const-string v0, "close() inside onState on the network thread: post it to another thread"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void
.end method
