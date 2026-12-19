.class public final Lcom/anthropic/claude/madewidget/contract/StoreRefusal;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_3

    const/4 v0, 0x2

    if-eq p1, v0, :cond_2

    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    const/4 v0, 0x4

    if-ne p1, v0, :cond_0

    const-string v0, "TooLarge"

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    throw v0

    :cond_1
    const-string v0, "VersionIsGone"

    goto :goto_0

    :cond_2
    const-string v0, "WidgetIsGone"

    goto :goto_0

    :cond_3
    const-string v0, "AccountIsGone"

    :goto_0
    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iput p1, p0, Lcom/anthropic/claude/madewidget/contract/StoreRefusal;->CF:I

    return-void
.end method
