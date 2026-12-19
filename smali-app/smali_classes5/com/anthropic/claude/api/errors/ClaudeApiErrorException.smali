.class public final Lcom/anthropic/claude/api/errors/ClaudeApiErrorException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:Lcom/anthropic/claude/api/errors/b;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/api/errors/b;Ljava/lang/String;I)V
    .locals 2

    and-int/lit8 v0, p3, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    if-eqz p2, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lcom/anthropic/claude/api/errors/b;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiErrorException;->CF:Lcom/anthropic/claude/api/errors/b;

    return-void
.end method


# virtual methods
.method public final B()Lcom/anthropic/claude/api/errors/b;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiErrorException;->CF:Lcom/anthropic/claude/api/errors/b;

    return-object v0
.end method
