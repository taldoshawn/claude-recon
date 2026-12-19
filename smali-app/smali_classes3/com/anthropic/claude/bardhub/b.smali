.class public abstract Lcom/anthropic/claude/bardhub/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static B(Ljava/lang/Throwable;)Lcom/anthropic/claude/bardhub/BardError;
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/bardhub/BardError;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/anthropic/claude/bardhub/BardError;

    return-object p0

    :cond_0
    invoke-static {p0}, Ld72/pf;->BF(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    move-result-object v0

    if-nez v0, :cond_1

    new-instance v0, Lcom/anthropic/claude/bardhub/BardError$Retryable;

    invoke-direct {v0, p0}, Lcom/anthropic/claude/bardhub/BardError$Retryable;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_1
    iget-object v0, v0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CF:Li28/b;

    invoke-static {v0}, Ld72/p1;->BV(Li28/b;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lcom/anthropic/claude/bardhub/BardError$Retryable;

    invoke-direct {v0, p0}, Lcom/anthropic/claude/bardhub/BardError$Retryable;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_2
    new-instance v0, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    invoke-direct {v0, p0}, Lcom/anthropic/claude/bardhub/BardError$Terminal;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method
