.class public final Lcom/anthropic/claude/sessions/api/SessionSseClosedException;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/Integer;

.field public final CG:Ljava/lang/String;

.field public final CH:Ljava/lang/Throwable;

.field public final CJ:Lcom/anthropic/claude/api/errors/b;


# direct methods
.method public constructor <init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Throwable;Lcom/anthropic/claude/api/errors/b;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SSE closed: http="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object p1, p0, Lcom/anthropic/claude/sessions/api/SessionSseClosedException;->CF:Ljava/lang/Integer;

    iput-object p2, p0, Lcom/anthropic/claude/sessions/api/SessionSseClosedException;->CG:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/sessions/api/SessionSseClosedException;->CH:Ljava/lang/Throwable;

    iput-object p4, p0, Lcom/anthropic/claude/sessions/api/SessionSseClosedException;->CJ:Lcom/anthropic/claude/api/errors/b;

    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/sessions/api/SessionSseClosedException;->CH:Ljava/lang/Throwable;

    return-object v0
.end method
