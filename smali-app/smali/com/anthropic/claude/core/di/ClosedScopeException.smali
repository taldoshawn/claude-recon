.class public final Lcom/anthropic/claude/core/di/ClosedScopeException;
.super Lcom/anthropic/claude/core/di/DiException;
.source "SourceFile"


# instance fields
.field public final CF:Lg16/b2;


# direct methods
.method public constructor <init>(Lg16/b2;Ljava/lang/String;)V
    .locals 4

    move-object v0, p1

    check-cast v0, Lg16/b4;

    iget-object v0, v0, Lg16/b4;->M:Lg16/b5;

    iget-object v0, v0, Lg16/b5;->C:Ljava/lang/String;

    const-string v1, " from "

    const-string v2, ": the scope is closed (ancestor scopes still resolve through it)"

    const-string v3, "Cannot provide "

    invoke-static {v3, p2, v1, v0, v2}, Ld98/fq;->B5(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    invoke-direct {p0, p2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object p1, p0, Lcom/anthropic/claude/core/di/ClosedScopeException;->CF:Lg16/b2;

    return-void
.end method
