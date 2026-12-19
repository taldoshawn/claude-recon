.class public final Lcom/anthropic/claude/chat/input/draft/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq41/bn;


# instance fields
.field public final synthetic CF:Lp70/b6;

.field public final synthetic CG:J


# direct methods
.method public constructor <init>(Lq41/g;Lp70/b6;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/chat/input/draft/b;->CF:Lp70/b6;

    iput-wide p3, p0, Lcom/anthropic/claude/chat/input/draft/b;->CG:J

    return-void
.end method


# virtual methods
.method public final GL(Lq41/l;J)V
    .locals 5

    iget-object v0, p0, Lcom/anthropic/claude/chat/input/draft/b;->CF:Lp70/b6;

    iget-wide v1, v0, Lp70/b6;->CF:J

    add-long/2addr v1, p2

    iput-wide v1, v0, Lp70/b6;->CF:J

    iget-wide v3, p0, Lcom/anthropic/claude/chat/input/draft/b;->CG:J

    cmp-long v0, v1, v3

    if-gtz v0, :cond_0

    invoke-virtual {p1, p2, p3}, Lq41/l;->skip(J)V

    return-void

    :cond_0
    new-instance v0, Lcom/anthropic/claude/chat/input/draft/StreamedJsonFile$OverTheLimit;

    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    throw v0
.end method

.method public final T()Lq41/bs;
    .locals 1

    sget-object v0, Lq41/bs;->G:Lq41/br;

    return-object v0
.end method

.method public final close()V
    .locals 0

    return-void
.end method

.method public final flush()V
    .locals 0

    return-void
.end method
