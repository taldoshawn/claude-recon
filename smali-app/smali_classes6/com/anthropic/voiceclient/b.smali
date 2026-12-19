.class public final Lcom/anthropic/voiceclient/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final CF:Ljava/lang/Object;

.field public CG:J

.field public final CH:[I

.field public final CJ:Lcom/anthropic/voiceclient/d;


# direct methods
.method public constructor <init>(Lcom/anthropic/voiceclient/d;II)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lcom/anthropic/voiceclient/b;->CF:Ljava/lang/Object;

    const/4 v0, 0x3

    new-array v0, v0, [I

    iput-object v0, p0, Lcom/anthropic/voiceclient/b;->CH:[I

    const/4 v0, 0x1

    filled-new-array {v0}, [I

    move-result-object v2

    iput-object p1, p0, Lcom/anthropic/voiceclient/b;->CJ:Lcom/anthropic/voiceclient/d;

    new-instance v0, Ll37/b1;

    invoke-direct {v0, p2, p3, v2}, Ll37/b1;-><init>(II[I)V

    invoke-virtual {p1, v0}, Lcom/anthropic/voiceclient/d;->J(Ljava/util/function/LongUnaryOperator;)J

    move-result-wide p1

    monitor-enter v1

    :try_start_0
    invoke-static {p1, p2, v2}, Lcom/anthropic/voiceclient/VoiceSpeaker;->B4(J[I)V

    iput-wide p1, p0, Lcom/anthropic/voiceclient/b;->CG:J

    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method


# virtual methods
.method public final close()V
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/b;->CF:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/b;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-nez v2, :cond_0

    monitor-exit v3

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceSpeaker;->K(J)V

    iput-wide v4, p0, Lcom/anthropic/voiceclient/b;->CG:J

    iget-object v0, p0, Lcom/anthropic/voiceclient/b;->CH:[I

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p0, p0, Lcom/anthropic/voiceclient/b;->CJ:Lcom/anthropic/voiceclient/d;

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/d;->B()V

    return-void

    :goto_0
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
