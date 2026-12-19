.class public final Lcom/anthropic/claude/chat/bottomsheet/f;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;

.field public final synthetic CJ:Lp69/b;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;Lp69/b;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/f;->CH:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/f;->CJ:Lp69/b;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/f;->CH:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;

    iget-object v0, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ServerToolApproval;->B:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v1, Lg59/m;

    invoke-direct {v1, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_0
    const-string v0, "id"

    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "server tool approval sheet lowered: ask not pending"

    invoke-static {v1, v0}, Lf60/b1;->D(Ljava/lang/String;[Lg59/b2;)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/f;->CJ:Lp69/b;

    invoke-interface {p0}, Lp69/b;->invoke()Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
