.class final Lcom/anthropic/claude/conversation/bardhub/transport/HeadersWaitTimeoutException;
.super Ljava/net/SocketTimeoutException;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "gave up waiting for the response headers so that the chat can dial again"

    invoke-direct {p0, v0}, Ljava/net/SocketTimeoutException;-><init>(Ljava/lang/String;)V

    return-void
.end method
