.class public final Lcom/anthropic/claude/mcpapps/McpAppApi$HandoffReadTimeoutException;
.super Lcom/anthropic/claude/mcpapps/McpShttpTimeoutException;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/mcpapps/HandoffReadLimitExceeded;)V
    .locals 1

    const-string v0, "timeout"

    invoke-direct {p0, p1, v0}, Lcom/anthropic/claude/mcpapps/McpShttpTimeoutException;-><init>(Ljava/io/IOException;Ljava/lang/String;)V

    return-void
.end method
