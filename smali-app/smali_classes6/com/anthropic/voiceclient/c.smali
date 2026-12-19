.class public final Lcom/anthropic/voiceclient/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field public CG:J

.field public CH:Lcom/anthropic/voiceclient/d;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v0, p0, Lcom/anthropic/voiceclient/c;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-static {}, Lcom/anthropic/voiceclient/VoiceSpeaker;->B3()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    new-array v0, v0, [I

    invoke-static {}, Lcom/anthropic/voiceclient/VoiceSpeaker;->B()J

    move-result-wide v1

    invoke-static {v1, v2, v0}, Lcom/anthropic/voiceclient/VoiceSpeaker;->H(J[I)J

    move-result-wide v1

    invoke-static {v1, v2, v0}, Lcom/anthropic/voiceclient/VoiceSpeaker;->B4(J[I)V

    iput-wide v1, p0, Lcom/anthropic/voiceclient/c;->CG:J

    return-void

    :cond_0
    const-string v0, "libvoicespeaker or libvoiceclient is not available in this process"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public static F(Lcom/anthropic/voiceclient/c;Ljava/util/function/LongUnaryOperator;)J
    .locals 4

    if-nez p0, :cond_0

    const-wide/16 v0, 0x0

    invoke-interface {p1, v0, v1}, Ljava/util/function/LongUnaryOperator;->applyAsLong(J)J

    move-result-wide v0

    return-wide v0

    :cond_0
    iget-object v3, p0, Lcom/anthropic/voiceclient/c;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/c;->CG:J

    invoke-interface {p1, v0, v1}, Ljava/util/function/LongUnaryOperator;->applyAsLong(J)J

    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-wide v0

    :catchall_0
    move-exception v0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method


# virtual methods
.method public final B(Lcom/anthropic/voiceclient/d;[[BLc9/b;)V
    .locals 12

    const-string v0, "profiles"

    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x4

    new-array v11, v0, [F

    fill-array-data v11, :array_0

    iget-object v0, p3, Lc9/b;->B:Ljava/lang/Integer;

    const/high16 v10, -0x80000000

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v10

    :cond_0
    const/high16 v0, -0x80000000

    move v1, v0

    move v2, v0

    move v3, v0

    move v4, v0

    move v5, v0

    move v6, v0

    move v7, v0

    move v8, v0

    move v9, v0

    filled-new-array/range {v0 .. v10}, [I

    move-result-object v5

    const/4 v0, 0x1

    filled-new-array {v0}, [I

    move-result-object v9

    new-instance v10, Ll37/b6;

    move-object v0, v10

    move-object v1, p0

    move-object v2, v9

    move-object v3, p2

    move-object v4, v11

    move-object v6, p3

    move-object v7, p1

    invoke-direct/range {v0 .. v7}, Ll37/b6;-><init>(Lcom/anthropic/voiceclient/c;[I[[B[F[ILc9/b;Lcom/anthropic/voiceclient/d;)V

    invoke-virtual {p1, v10}, Lcom/anthropic/voiceclient/d;->J(Ljava/util/function/LongUnaryOperator;)J

    move-result-wide p1

    invoke-static {p1, p2, v9}, Lcom/anthropic/voiceclient/VoiceSpeaker;->B4(J[I)V

    return-void

    nop

    :array_0
    .array-data 4
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
        0x7fc00000    # Float.NaN
    .end array-data
.end method

.method public final close()V
    .locals 8

    iget-object v3, p0, Lcom/anthropic/voiceclient/c;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/c;->CG:J

    const-wide/16 v6, 0x0

    cmp-long v2, v0, v6

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->Z(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    :try_start_1
    iget-wide v4, p0, Lcom/anthropic/voiceclient/c;->CG:J

    iput-wide v6, p0, Lcom/anthropic/voiceclient/c;->CG:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    cmp-long v0, v4, v6

    if-eqz v0, :cond_1

    invoke-static {v4, v5}, Lcom/anthropic/voiceclient/VoiceSpeaker;->W(J)V

    iget-object p0, p0, Lcom/anthropic/voiceclient/c;->CH:Lcom/anthropic/voiceclient/d;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/d;->B()V

    :cond_1
    return-void

    :catchall_1
    move-exception v0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    throw v0

    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method
