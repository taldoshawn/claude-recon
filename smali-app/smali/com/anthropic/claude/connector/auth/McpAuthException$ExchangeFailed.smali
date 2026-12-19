.class public final Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;
.super Lcom/anthropic/claude/connector/auth/McpAuthException;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/connector/auth/McpAuthException;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ExchangeFailed"
.end annotation


# instance fields
.field public final CG:Lf52/d;

.field public final CH:Ld27/d;

.field public final CJ:Z


# direct methods
.method public constructor <init>(Lf52/d;Ljava/lang/Throwable;Ld27/d;ZI)V
    .locals 2

    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 v0, p5, 0x8

    if-eqz v0, :cond_2

    const/4 p4, 0x0

    :cond_2
    const-string v0, "Token exchange failed"

    const/4 v1, 0x4

    invoke-direct {p0, v1, v0, p2}, Lcom/anthropic/claude/connector/auth/McpAuthException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;->CG:Lf52/d;

    iput-object p3, p0, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;->CH:Ld27/d;

    iput-boolean p4, p0, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;->CJ:Z

    return-void
.end method
