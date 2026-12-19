.class public final Lcom/anthropic/claude/madewidget/contract/HostError$InTrouble;
.super Lcom/anthropic/claude/madewidget/contract/HostError;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/madewidget/contract/HostError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "InTrouble"
.end annotation


# instance fields
.field public final CH:Lh88/cp;


# direct methods
.method public constructor <init>(Lh88/cp;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p2}, Lcom/anthropic/claude/madewidget/contract/HostError;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/madewidget/contract/HostError$InTrouble;->CH:Lh88/cp;

    return-void
.end method


# virtual methods
.method public final B()Lh88/cp;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/contract/HostError$InTrouble;->CH:Lh88/cp;

    return-object v0
.end method
