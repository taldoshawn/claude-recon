.class public final Lcom/anthropic/claude/app/linkrouting/LinkEnded;
.super Ljava/util/concurrent/CancellationException;
.source "SourceFile"


# instance fields
.field public final CF:Lc70/rf;


# direct methods
.method public constructor <init>(Lc70/rf;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "The link ended: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/app/linkrouting/LinkEnded;->CF:Lc70/rf;

    return-void
.end method
