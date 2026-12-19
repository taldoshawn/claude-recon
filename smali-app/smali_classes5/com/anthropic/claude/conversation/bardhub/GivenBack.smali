.class public final Lcom/anthropic/claude/conversation/bardhub/GivenBack;
.super Ljava/lang/IllegalStateException;
.source "SourceFile"

# interfaces
.implements Ld85/x;


# instance fields
.field public final CF:Lf62/b2;


# direct methods
.method public constructor <init>(Lf62/b2;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "given back unsent: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/api/result/NotSentAfterCheckException;

    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    invoke-direct {p0, v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/bardhub/GivenBack;->CF:Lf62/b2;

    return-void
.end method
