.class public final Lcom/anthropic/claude/artifact/sheet/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq41/bn;


# instance fields
.field public final CF:Lq41/bn;


# direct methods
.method public constructor <init>(Lq41/bn;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/sheet/b;->CF:Lq41/bn;

    return-void
.end method


# virtual methods
.method public final GL(Lq41/l;J)V
    .locals 6

    move-object v0, p1

    move-wide v4, p2

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

    invoke-virtual/range {v0 .. v5}, Lq41/l;->BZ(BJJ)J

    move-result-wide v0

    cmp-long v0, v0, v2

    if-gez v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/artifact/sheet/b;->CF:Lq41/bn;

    invoke-interface {p0, p1, p2, p3}, Lq41/bn;->GL(Lq41/l;J)V

    return-void

    :cond_0
    new-instance v0, Lcom/anthropic/claude/artifact/sheet/LargeHtmlFileStore$NotText;

    const-string v1, "The body holds a NUL byte"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final T()Lq41/bs;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/artifact/sheet/b;->CF:Lq41/bn;

    invoke-interface {p0}, Lq41/bn;->T()Lq41/bs;

    move-result-object v0

    return-object v0
.end method

.method public final close()V
    .locals 0

    iget-object p0, p0, Lcom/anthropic/claude/artifact/sheet/b;->CF:Lq41/bn;

    invoke-interface {p0}, Lq41/bn;->close()V

    return-void
.end method

.method public final flush()V
    .locals 0

    iget-object p0, p0, Lcom/anthropic/claude/artifact/sheet/b;->CF:Lq41/bn;

    invoke-interface {p0}, Lq41/bn;->flush()V

    return-void
.end method
