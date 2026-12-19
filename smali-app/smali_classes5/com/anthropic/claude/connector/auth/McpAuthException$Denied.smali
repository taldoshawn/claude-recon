.class public final Lcom/anthropic/claude/connector/auth/McpAuthException$Denied;
.super Lcom/anthropic/claude/connector/auth/McpAuthException;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/connector/auth/McpAuthException;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Denied"
.end annotation


# instance fields
.field public final CG:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "Authentication failed: the authorization server returned an error"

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
    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/McpAuthException$Denied;->CG:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final C()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/connector/auth/McpAuthException$Denied;->CG:Ljava/lang/String;

    return-object v0
.end method
