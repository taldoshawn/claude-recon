.class public final Lcom/anthropic/claude/networking/http/b;
.super Lq41/b0;
.source "SourceFile"


# virtual methods
.method public final CC(Lq41/l;J)J
    .locals 3

    :try_start_0
    iget-object p0, p0, Lq41/b0;->CF:Lq41/bq;

    invoke-interface {p0, p1, p2, p3}, Lq41/bq;->CC(Lq41/l;J)J

    move-result-wide p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-wide p1

    :catch_0
    move-exception v0

    new-instance v1, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;

    const/4 v2, 0x2

    invoke-direct {v1, v2, v0}, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;-><init>(ILjava/lang/Exception;)V

    throw v1
.end method

.method public final close()V
    .locals 3

    :try_start_0
    invoke-super {p0}, Lq41/b0;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    new-instance v1, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;

    const/4 v2, 0x3

    invoke-direct {v1, v2, v0}, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;-><init>(ILjava/lang/Exception;)V

    throw v1
.end method
