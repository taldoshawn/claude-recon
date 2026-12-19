.class public final Lcom/anthropic/claude/conversation/sse/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:J

.field public final C:Ld98/nv;

.field public volatile D:J

.field public volatile F:Z


# direct methods
.method public constructor <init>(JLd98/nv;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/anthropic/claude/conversation/sse/g;->B:J

    iput-object p3, p0, Lcom/anthropic/claude/conversation/sse/g;->C:Ld98/nv;

    invoke-virtual {p3}, Ld98/nv;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/claude/conversation/sse/g;->D:J

    return-void
.end method


# virtual methods
.method public final B(Ld98/bq2;)V
    .locals 10

    iget-object v0, p1, Ld98/bq2;->CJ:Ljava/lang/Object;

    sget-object v9, Lp59/b;->CF:Lp59/b;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Ld98/bq2;->CK:Z

    if-eqz v0, :cond_0

    iget-wide v5, p1, Ld98/bq2;->CH:J

    iget-wide v3, p1, Ld98/bq2;->CG:J

    goto :goto_1

    :cond_0
    iget-wide v0, p0, Lcom/anthropic/claude/conversation/sse/g;->B:J

    invoke-static {v0, v1}, Lp80/j;->P(J)J

    move-result-wide v3

    const-wide/16 v0, 0x4

    div-long/2addr v3, v0

    iget-object v0, p0, Lcom/anthropic/claude/conversation/sse/g;->C:Ld98/nv;

    invoke-virtual {v0}, Ld98/nv;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v5

    :goto_0
    iput-wide v3, p1, Ld98/bq2;->CG:J

    iput-wide v5, p1, Ld98/bq2;->CH:J

    const/4 v0, 0x1

    iput-boolean v0, p1, Ld98/bq2;->CK:Z

    invoke-static {v3, v4, p1}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_1

    return-void

    :cond_1
    :goto_1
    iget-object v0, p0, Lcom/anthropic/claude/conversation/sse/g;->C:Ld98/nv;

    invoke-virtual {v0}, Ld98/nv;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    sub-long v0, v7, v5

    const-wide/16 v5, 0x2

    mul-long/2addr v5, v3

    cmp-long v0, v0, v5

    const/4 v1, 0x0

    if-lez v0, :cond_2

    const/4 v1, 0x1

    :cond_2
    iget-wide v5, p0, Lcom/anthropic/claude/conversation/sse/g;->D:J

    sub-long v5, v7, v5

    iget-boolean v0, p0, Lcom/anthropic/claude/conversation/sse/g;->F:Z

    if-eqz v0, :cond_3

    if-nez v1, :cond_3

    iget-wide v0, p0, Lcom/anthropic/claude/conversation/sse/g;->B:J

    invoke-static {v0, v1}, Lp80/j;->P(J)J

    move-result-wide v0

    cmp-long v0, v5, v0

    if-lez v0, :cond_3

    new-instance v3, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventException;

    new-instance v0, Lcom/anthropic/claude/conversation/sse/StreamStalledException;

    const-string v1, "The reply stream received nothing from the server, not even a ping, for "

    const-string v2, " ms, so it was closed and the reply is polled for."

    invoke-static {v5, v6, v1, v2}, Ld98/fq;->K(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/net/SocketTimeoutException;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, v0}, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventException;-><init>(Ljava/lang/Throwable;)V

    throw v3

    :cond_3
    move-wide v5, v7

    goto :goto_0
.end method
