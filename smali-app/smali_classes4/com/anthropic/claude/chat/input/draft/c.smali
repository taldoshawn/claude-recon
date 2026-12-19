.class public abstract Lcom/anthropic/claude/chat/input/draft/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static B(Lq41/w;Lq41/bf;Lq14/c;Lg51/n;)Ljava/lang/Object;
    .locals 5

    invoke-virtual {p0, p1}, Lq41/w;->BX(Lq41/bf;)Lq41/bq;

    move-result-object p0

    new-instance v3, Lq41/bj;

    invoke-direct {v3, p0}, Lq41/bj;-><init>(Lq41/bq;)V

    :try_start_0
    new-instance v0, Lq41/j;

    const/4 v1, 0x1

    invoke-direct {v0, v3, v1}, Lq41/j;-><init>(Lq41/n;B)V

    invoke-static {p2, p3, v0}, Lm90/l2;->P(Lq14/c;Lq09/c;Ljava/io/InputStream;)Ljava/lang/Object;

    move-result-object v4
    :try_end_0
    .catch Lkotlinx/serialization/json/JsonDecodingException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {v3}, Lq41/bj;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v2, 0x0

    goto :goto_0

    :catchall_0
    move-exception v2

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_0

    move-object v0, v1

    :cond_0
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception v2

    const/4 v4, 0x0

    :try_start_3
    invoke-virtual {v3}, Lq41/bj;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v0

    invoke-static {v2, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_0
    if-nez v2, :cond_1

    return-object v4

    :cond_1
    throw v2
.end method

.method public static C(JLq14/c;Lq09/d;Ljava/lang/Object;)Ljava/lang/Long;
    .locals 3

    new-instance v0, Lp70/b6;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lq41/g;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lcom/anthropic/claude/chat/input/draft/b;

    invoke-direct {v2, v1, v0, p0, p1}, Lcom/anthropic/claude/chat/input/draft/b;-><init>(Lq41/g;Lp70/b6;J)V

    const/4 p0, 0x0

    :try_start_0
    new-instance p1, Lq41/bh;

    invoke-direct {p1, v2}, Lq41/bh;-><init>(Lq41/bn;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-static {p2, p3, p4, p1}, Lm90/jk;->BP(Lq14/c;Lq09/j;Ljava/lang/Object;Lq41/m;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {p1}, Lq41/bh;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object p1, p0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_1

    :catchall_1
    move-exception p2

    :try_start_3
    invoke-virtual {p1}, Lq41/bh;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception p1

    :try_start_4
    invoke-static {p2, p1}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_0
    move-object p1, p2

    :goto_1
    if-nez p1, :cond_0

    iget-wide p1, v0, Lp70/b6;->CF:J

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_0
    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :goto_2
    instance-of p2, p1, Lcom/anthropic/claude/chat/input/draft/StreamedJsonFile$OverTheLimit;

    if-nez p2, :cond_2

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p2

    instance-of p2, p2, Lcom/anthropic/claude/chat/input/draft/StreamedJsonFile$OverTheLimit;

    if-eqz p2, :cond_1

    goto :goto_3

    :cond_1
    throw p1

    :cond_2
    :goto_3
    return-object p0
.end method

.method public static D(Lq41/w;Lq41/bf;Lq14/c;Lq09/d;Ljava/lang/Object;)V
    .locals 3

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lq41/w;->BV(Lq41/bf;Z)Lq41/bn;

    move-result-object p0

    new-instance v2, Lq41/bh;

    invoke-direct {v2, p0}, Lq41/bh;-><init>(Lq41/bn;)V

    :try_start_0
    invoke-static {p2, p3, p4, v2}, Lm90/jk;->BP(Lq14/c;Lq09/j;Ljava/lang/Object;Lq41/m;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {v2}, Lq41/bh;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v1, 0x0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_0

    :catchall_1
    move-exception v1

    :try_start_2
    invoke-virtual {v2}, Lq41/bh;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v0

    invoke-static {v1, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_0
    if-nez v1, :cond_0

    return-void

    :cond_0
    throw v1
.end method
