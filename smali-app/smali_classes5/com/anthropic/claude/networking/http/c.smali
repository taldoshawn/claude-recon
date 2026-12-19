.class public abstract Lcom/anthropic/claude/networking/http/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lp69/b;)Lcom/anthropic/claude/networking/http/b;
    .locals 4

    const/4 v2, 0x1

    :try_start_0
    invoke-interface {p0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq41/bq;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/anthropic/claude/networking/http/b;

    invoke-direct {v1, v0}, Lq41/b0;-><init>(Lq41/bq;)V

    return-object v1

    :cond_0
    new-instance v0, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;

    sget-object v1, Li22/bp;->JZ:Li22/bp;

    const/4 v3, 0x0

    invoke-direct {v0, v2, v1, v3}, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;-><init>(ILi22/bp;Ljava/lang/String;)V

    throw v0

    :catch_0
    move-exception v0

    new-instance v1, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;

    invoke-direct {v1, v2, v0}, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;-><init>(ILjava/lang/Exception;)V

    throw v1
.end method
