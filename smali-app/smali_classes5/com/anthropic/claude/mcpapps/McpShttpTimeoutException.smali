.class public abstract Lcom/anthropic/claude/mcpapps/McpShttpTimeoutException;
.super Ljava/io/InterruptedIOException;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/io/IOException;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p2}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    return-void
.end method
