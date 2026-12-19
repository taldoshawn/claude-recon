.class public final Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;
.super Lcom/anthropic/claude/madewidget/contract/ScriptFailure;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/madewidget/contract/ScriptFailure;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "NoEngine"
.end annotation


# instance fields
.field public final CG:Z

.field public final CH:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ZI)V
    .locals 2

    and-int/lit8 v0, p3, 0x2

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    and-int/lit8 v0, p3, 0x4

    if-eqz v0, :cond_1

    const/4 p2, 0x0

    :cond_1
    invoke-direct {p0, p1}, Lcom/anthropic/claude/madewidget/contract/ScriptFailure;-><init>(Ljava/lang/String;)V

    iput-boolean v1, p0, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;->CG:Z

    iput-boolean p2, p0, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;->CH:Z

    return-void
.end method
