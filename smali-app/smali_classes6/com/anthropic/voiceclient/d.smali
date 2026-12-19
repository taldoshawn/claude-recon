.class public final Lcom/anthropic/voiceclient/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final CF:Ljava/lang/Object;

.field public CG:J

.field public CH:I

.field public CJ:Z


# direct methods
.method public constructor <init>([B)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v3, Ljava/lang/Object;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v3, p0, Lcom/anthropic/voiceclient/d;->CF:Ljava/lang/Object;

    const-string v0, "file"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-static {}, Lcom/anthropic/voiceclient/VoiceSpeaker;->B3()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    new-array v0, v0, [I

    invoke-static {p1, v0}, Lcom/anthropic/voiceclient/VoiceSpeaker;->J([B[I)J

    move-result-wide v1

    invoke-static {v1, v2, v0}, Lcom/anthropic/voiceclient/VoiceSpeaker;->B4(J[I)V

    monitor-enter v3

    :try_start_0
    iput-wide v1, p0, Lcom/anthropic/voiceclient/d;->CG:J

    monitor-exit v3

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_0
    const-string v0, "libvoicespeaker or libvoiceclient is not available in this process"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method


# virtual methods
.method public final B()V
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/d;->CF:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget v0, p0, Lcom/anthropic/voiceclient/d;->CH:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lcom/anthropic/voiceclient/d;->CH:I

    iget-boolean v1, p0, Lcom/anthropic/voiceclient/d;->CJ:Z

    if-eqz v1, :cond_0

    if-gtz v0, :cond_0

    iget-wide v0, p0, Lcom/anthropic/voiceclient/d;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->L(J)V

    iput-wide v4, p0, Lcom/anthropic/voiceclient/d;->CG:J

    :cond_0
    monitor-exit v3

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final F([B)[B
    .locals 3

    const/4 v0, 0x1

    filled-new-array {v0}, [I

    move-result-object v2

    new-instance v0, Ll37/b4;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ll37/b4;-><init>(B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/voiceclient/d;->J(Ljava/util/function/LongUnaryOperator;)J

    move-result-wide v0

    invoke-static {v0, v1, v2}, Lcom/anthropic/voiceclient/VoiceSpeaker;->B4(J[I)V

    :try_start_0
    invoke-static {v0, v1, p1, v2}, Lcom/anthropic/voiceclient/VoiceSpeaker;->N(J[B[I)[B

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/d;->B()V

    return-object p1

    :cond_0
    :try_start_1
    new-instance v0, Lcom/anthropic/voiceclient/VoiceSpeaker$Refused;

    const/4 v1, 0x0

    aget v1, v2, v1

    invoke-direct {v0, v1}, Lcom/anthropic/voiceclient/VoiceSpeaker$Refused;-><init>(I)V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/d;->B()V

    throw v0
.end method

.method public final J(Ljava/util/function/LongUnaryOperator;)J
    .locals 5

    iget-object v2, p0, Lcom/anthropic/voiceclient/d;->CF:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-boolean v0, p0, Lcom/anthropic/voiceclient/d;->CJ:Z

    const-wide/16 v3, 0x0

    if-nez v0, :cond_0

    iget-wide v0, p0, Lcom/anthropic/voiceclient/d;->CG:J

    invoke-interface {p1, v0, v1}, Ljava/util/function/LongUnaryOperator;->applyAsLong(J)J

    move-result-wide v3

    :cond_0
    const-wide/16 v0, 0x0

    cmp-long v0, v3, v0

    if-eqz v0, :cond_1

    iget v0, p0, Lcom/anthropic/voiceclient/d;->CH:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/anthropic/voiceclient/d;->CH:I

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit v2

    return-wide v3

    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public final close()V
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/d;->CF:Ljava/lang/Object;

    monitor-enter v3

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, Lcom/anthropic/voiceclient/d;->CJ:Z

    iget v0, p0, Lcom/anthropic/voiceclient/d;->CH:I

    if-gtz v0, :cond_0

    iget-wide v0, p0, Lcom/anthropic/voiceclient/d;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->L(J)V

    iput-wide v4, p0, Lcom/anthropic/voiceclient/d;->CG:J

    :cond_0
    monitor-exit v3

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
