.class public final Lcom/anthropic/claude/chat/bottomsheet/b9;
.super Lp60/d;
.source "SourceFile"


# instance fields
.field public synthetic CF:Ljava/lang/Object;

.field public final synthetic CG:Lcom/anthropic/claude/chat/bottomsheet/bb;

.field public CH:Z


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/bb;Lp58/f;)V
    .locals 0

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/b9;->CG:Lcom/anthropic/claude/chat/bottomsheet/bb;

    invoke-direct {p0, p2}, Lp60/d;-><init>(Lp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/b9;->CF:Ljava/lang/Object;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/b9;->CG:Lcom/anthropic/claude/chat/bottomsheet/bb;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p0}, Lcom/anthropic/claude/chat/bottomsheet/bb;->J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;Lcom/anthropic/claude/chat/bottomsheet/b9;)Ljava/lang/Enum;

    move-result-object v0

    return-object v0
.end method
