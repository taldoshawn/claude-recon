.class public final Lcom/anthropic/claude/madewidget/contract/ScriptFailure$TimedOut;
.super Lcom/anthropic/claude/madewidget/contract/ScriptFailure;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/madewidget/contract/ScriptFailure;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "TimedOut"
.end annotation


# direct methods
.method public constructor <init>(J)V
    .locals 2

    const-string v0, "timed out after "

    const-string v1, " s"

    invoke-static {p1, p2, v0, v1}, Ld98/fq;->K(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/anthropic/claude/madewidget/contract/ScriptFailure;-><init>(Ljava/lang/String;)V

    return-void
.end method
