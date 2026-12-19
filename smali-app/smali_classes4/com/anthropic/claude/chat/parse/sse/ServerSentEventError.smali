.class public final Lcom/anthropic/claude/chat/parse/sse/ServerSentEventError;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:Lcom/anthropic/claude/api/errors/b;

.field public final CG:Z


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/api/errors/b;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventError;->CF:Lcom/anthropic/claude/api/errors/b;

    iput-boolean p2, p0, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventError;->CG:Z

    return-void
.end method
