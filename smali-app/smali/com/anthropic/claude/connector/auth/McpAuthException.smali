.class public abstract Lcom/anthropic/claude/connector/auth/McpAuthException;
.super Ljava/lang/Exception;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;,
        Lcom/anthropic/claude/connector/auth/McpAuthException$Denied;,
        Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;,
        Lcom/anthropic/claude/connector/auth/McpAuthException$HandedToABrowser;,
        Lcom/anthropic/claude/connector/auth/McpAuthException$MissingCallbackParameters;,
        Lcom/anthropic/claude/connector/auth/McpAuthException$StartFailed;
    }
.end annotation


# instance fields
.field public final CF:Ld27/d;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    and-int/lit8 v0, p1, 0x2

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    const/4 v0, 0x0

    invoke-direct {p0, p2, p3, v0}, Lcom/anthropic/claude/connector/auth/McpAuthException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ld27/d;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;Ld27/d;)V
    .locals 0

    .line 64
    invoke-direct {p0, p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 65
    iput-object p3, p0, Lcom/anthropic/claude/connector/auth/McpAuthException;->CF:Ld27/d;

    return-void
.end method


# virtual methods
.method public final B()Z
    .locals 3

    invoke-static {p0}, Lf52/f;->W(Lcom/anthropic/claude/connector/auth/McpAuthException;)I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, -0x1

    if-eq v0, v2, :cond_2

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v2, :cond_1

    const/4 v2, 0x2

    if-eq v0, v2, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    instance-of v0, p0, Lcom/anthropic/claude/connector/auth/ConnectorSignInPageRefused;

    return v0

    :cond_1
    return v2

    :cond_2
    invoke-static {}, Lo80/k;->X()V

    return v1
.end method
