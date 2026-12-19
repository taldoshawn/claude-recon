.class public final Lcom/anthropic/claude/madewidget/contract/HostError$Refused;
.super Lcom/anthropic/claude/madewidget/contract/HostError;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/madewidget/contract/HostError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Refused"
.end annotation


# instance fields
.field public final CH:Ljava/lang/String;

.field public final CJ:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    and-int/lit8 v0, p1, 0x2

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 v0, p1, 0x4

    if-eqz v0, :cond_1

    const/4 p4, 0x0

    :cond_1
    invoke-direct {p0, p2}, Lcom/anthropic/claude/madewidget/contract/HostError;-><init>(Ljava/lang/String;)V

    iput-object p3, p0, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;->CH:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;->CJ:Ljava/lang/String;

    return-void
.end method
