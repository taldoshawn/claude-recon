.class public final Lcom/anthropic/voiceclient/VoiceReceivedAudio;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final CF:Ljava/lang/Object;

.field public CG:J


# direct methods
.method public constructor <init>(Lcom/anthropic/voiceclient/VoicePlayout;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CF:Ljava/lang/Object;

    sget-boolean v0, Ll37/n;->B:Z

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    iget-object v3, p1, Lcom/anthropic/voiceclient/VoicePlayout;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p1, Lcom/anthropic/voiceclient/VoicePlayout;->CG:J

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->nativeCreate(J)J

    move-result-wide v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0

    :cond_0
    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->nativeCreate(J)J

    move-result-wide v4

    :goto_0
    monitor-enter v2

    :try_start_1
    iput-wide v4, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CG:J

    monitor-exit v2

    return-void

    :catchall_1
    move-exception v0

    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw v0

    :cond_1
    const-string v0, "libvoiceclient is not available in this process"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method private static native nativeConnectionIs(JJ)V
.end method

.method private static native nativeCreate(J)J
.end method

.method private static native nativeDestroy(J)V
.end method

.method private static native nativeFigures(JZ)[J
.end method

.method private static native nativeReplyAnnounced(J)V
.end method


# virtual methods
.method public final B(J)V
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CF:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-eqz v2, :cond_0

    invoke-static {v0, v1, p1, p2}, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->nativeConnectionIs(JJ)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v3

    return-void

    :goto_1
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final F(Z)Lk57/b;
    .locals 5

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CF:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-wide v1, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CG:J

    const-wide/16 v3, 0x0

    cmp-long p0, v1, v3

    const/4 v3, 0x0

    if-nez p0, :cond_0

    monitor-exit v0

    return-object v3

    :catchall_0
    move-exception p0

    goto :goto_0

    :cond_0
    invoke-static {v1, v2, p1}, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->nativeFigures(JZ)[J

    move-result-object p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p0, :cond_1

    return-object v3

    :cond_1
    new-instance p1, Lk57/b;

    invoke-direct {p1, p0}, Lk57/b;-><init>([J)V

    return-object p1

    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public final J()V
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CF:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->nativeReplyAnnounced(J)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v3

    return-void

    :goto_1
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final close()V
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CF:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-nez v2, :cond_0

    monitor-exit v3

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->nativeDestroy(J)V

    iput-wide v4, p0, Lcom/anthropic/voiceclient/VoiceReceivedAudio;->CG:J

    monitor-exit v3

    return-void

    :goto_0
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
