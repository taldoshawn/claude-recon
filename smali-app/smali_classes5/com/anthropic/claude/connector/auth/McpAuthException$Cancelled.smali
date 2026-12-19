.class public final Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;
.super Lcom/anthropic/claude/connector/auth/McpAuthException;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/connector/auth/McpAuthException;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Cancelled"
.end annotation


# instance fields
.field public final CG:Z


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, v0}, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;-><init>(Z)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 3

    .line 1
    const-string v0, "Authentication cancelled"

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {p0, v1, v0, v2}, Lcom/anthropic/claude/connector/auth/McpAuthException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    iput-boolean p1, p0, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;->CG:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final C()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;->CG:Z

    return v0
.end method
