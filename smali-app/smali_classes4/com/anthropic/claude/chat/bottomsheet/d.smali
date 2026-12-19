.class public final Lcom/anthropic/claude/chat/bottomsheet/d;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;

.field public final synthetic CK:Lp69/b;

.field public final synthetic CL:Lp69/b;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;Lp69/b;Lp69/b;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/d;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/d;->CK:Lp69/b;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/d;->CL:Lp69/b;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/d;->CH:Z

    if-nez v0, :cond_0

    new-instance v0, Ld52/bf;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/d;->CL:Lp69/b;

    const/16 v2, 0x1d

    invoke-direct {v0, v1, v2}, Ld52/bf;-><init>(Lp69/b;B)V

    invoke-static {v0}, Lg10/b;->F(Lp69/b;)Ld54/d1;

    move-result-object v0

    new-instance v1, Ld98/dh2;

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-direct {v1, v2, v3, v4}, Ld98/dh2;-><init>(BILp58/f;)V

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/anthropic/claude/chat/bottomsheet/d;->CH:Z

    invoke-static {v0, v1, p0}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/d;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;

    iget-object v0, v3, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;->F:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    new-instance v1, Lg59/m;

    invoke-direct {v1, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_1
    const-string v0, "toolUseId"

    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    iget-boolean v1, v3, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$LocalToolApproval;->H:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    new-instance v2, Lg59/b2;

    const-string v3, "fromVoice"

    invoke-direct {v2, v3, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0, v2}, [Lg59/b2;

    move-result-object v0

    const-string v1, "phone tool approval sheet removed: nothing to answer"

    invoke-static {v1, v0}, Lf60/b1;->D(Ljava/lang/String;[Lg59/b2;)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/d;->CK:Lp69/b;

    invoke-interface {p0}, Lp69/b;->invoke()Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
