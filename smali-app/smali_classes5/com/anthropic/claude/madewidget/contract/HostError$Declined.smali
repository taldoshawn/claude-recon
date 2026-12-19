.class public final Lcom/anthropic/claude/madewidget/contract/HostError$Declined;
.super Lcom/anthropic/claude/madewidget/contract/HostError;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/madewidget/contract/HostError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Declined"
.end annotation


# instance fields
.field public final CH:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 1

    if-eqz p1, :cond_0

    const-string v0, "this needs a second tap"

    goto :goto_0

    :cond_0
    const-string v0, "the person said no, or this tap has had its one question"

    :goto_0
    invoke-direct {p0, v0}, Lcom/anthropic/claude/madewidget/contract/HostError;-><init>(Ljava/lang/String;)V

    iput-boolean p1, p0, Lcom/anthropic/claude/madewidget/contract/HostError$Declined;->CH:Z

    return-void
.end method
