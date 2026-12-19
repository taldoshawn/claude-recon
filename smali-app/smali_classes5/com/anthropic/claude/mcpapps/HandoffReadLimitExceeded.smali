.class public final Lcom/anthropic/claude/mcpapps/HandoffReadLimitExceeded;
.super Lcom/anthropic/claude/mcpapps/McpShttpTimeoutException;
.source "SourceFile"


# direct methods
.method public constructor <init>(JLjava/io/IOException;)V
    .locals 4

    invoke-static {p1, p2}, Lp80/j;->P(J)J

    move-result-wide v0

    const-string v2, "no response headers within "

    const-string v3, " ms"

    invoke-static {v0, v1, v2, v3}, Ld98/fq;->K(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p3, v0}, Lcom/anthropic/claude/mcpapps/McpShttpTimeoutException;-><init>(Ljava/io/IOException;Ljava/lang/String;)V

    return-void
.end method
