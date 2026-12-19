.class public final Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;
.super Lcom/anthropic/claude/madewidget/contract/HostError;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/madewidget/contract/HostError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Unavailable"
.end annotation


# instance fields
.field public final CH:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/anthropic/claude/madewidget/contract/HostError;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;->CH:Ljava/lang/String;

    return-void
.end method
