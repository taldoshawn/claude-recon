.class public final Lcom/anthropic/claude/conversation/bardhub/RefusedForThisAttempt;
.super Ljava/lang/IllegalStateException;
.source "SourceFile"


# instance fields
.field public final CF:Lcom/anthropic/claude/api/errors/b;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/api/errors/b;)V
    .locals 1

    const-string v0, "refused for this attempt alone"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/bardhub/RefusedForThisAttempt;->CF:Lcom/anthropic/claude/api/errors/b;

    return-void
.end method
