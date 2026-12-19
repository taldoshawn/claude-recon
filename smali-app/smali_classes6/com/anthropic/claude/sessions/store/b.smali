.class public final Lcom/anthropic/claude/sessions/store/b;
.super Lq41/b0;
.source "SourceFile"


# instance fields
.field public CG:J

.field public final synthetic CH:Lj16/b;


# direct methods
.method public constructor <init>(Lq41/bq;Lj16/b;)V
    .locals 0

    iput-object p2, p0, Lcom/anthropic/claude/sessions/store/b;->CH:Lj16/b;

    invoke-direct {p0, p1}, Lq41/b0;-><init>(Lq41/bq;)V

    return-void
.end method


# virtual methods
.method public final CC(Lq41/l;J)J
    .locals 5

    iget-object v0, p0, Lq41/b0;->CF:Lq41/bq;

    invoke-interface {v0, p1, p2, p3}, Lq41/bq;->CC(Lq41/l;J)J

    move-result-wide p1

    iget-object v2, p0, Lcom/anthropic/claude/sessions/store/b;->CH:Lj16/b;

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-lez v0, :cond_0

    iget-wide v0, p0, Lcom/anthropic/claude/sessions/store/b;->CG:J

    add-long/2addr v0, p1

    iput-wide v0, p0, Lcom/anthropic/claude/sessions/store/b;->CG:J

    :cond_0
    iget-wide v0, p0, Lcom/anthropic/claude/sessions/store/b;->CG:J

    iget-wide v3, v2, Lj16/b;->B:J

    cmp-long v0, v0, v3

    if-lez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, v2, Lj16/b;->C:Z

    :cond_1
    iget-boolean v0, v2, Lj16/b;->C:Z

    if-nez v0, :cond_2

    return-wide p1

    :cond_2
    new-instance v0, Lcom/anthropic/claude/sessions/store/BodyOverLimit;

    const-string v1, "The file is over the limit"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
