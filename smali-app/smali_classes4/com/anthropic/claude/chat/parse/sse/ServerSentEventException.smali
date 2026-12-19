.class public final Lcom/anthropic/claude/chat/parse/sse/ServerSentEventException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 0

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    iput-object p1, p0, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventException;->CF:Ljava/lang/Throwable;

    return-void
.end method
