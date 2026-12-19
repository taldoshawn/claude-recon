.class public final Lcom/anthropic/claude/connector/auth/McpAuthException$StartFailed;
.super Lcom/anthropic/claude/connector/auth/McpAuthException;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/connector/auth/McpAuthException;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "StartFailed"
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;Ld27/d;)V
    .locals 1

    const-string v0, "Unable to start authentication"

    invoke-direct {p0, v0, p1, p2}, Lcom/anthropic/claude/connector/auth/McpAuthException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ld27/d;)V

    return-void
.end method
