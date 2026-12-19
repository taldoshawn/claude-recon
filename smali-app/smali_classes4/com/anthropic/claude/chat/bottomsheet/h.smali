.class public final Lcom/anthropic/claude/chat/bottomsheet/h;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Ld98/mm;

.field public final synthetic CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;

.field public final synthetic CK:Z


# direct methods
.method public constructor <init>(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;Z)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/h;->CH:Ld98/mm;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/h;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;

    iput-boolean p3, p0, Lcom/anthropic/claude/chat/bottomsheet/h;->CK:Z

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/h;->CH:Ld98/mm;

    iget-object v0, v0, Ld98/mm;->B54:Ld98/bd1;

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/h;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;

    iget-object v1, v2, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->F:Ljava/lang/String;

    iget-object v3, v2, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->D:Lk09/nf;

    iget-boolean v5, v2, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ToolApproval;->K:Z

    iget-object v0, v0, Ld98/bd1;->B8:Ld98/bc4;

    invoke-static {v3}, Ld98/zv;->W(Lk09/nf;)I

    move-result v2

    iget-boolean v6, p0, Lcom/anthropic/claude/chat/bottomsheet/h;->CK:Z

    const/4 v3, 0x1

    const/4 v4, 0x0

    invoke-virtual/range {v0 .. v6}, Ld98/bc4;->C(Ljava/lang/String;IZLf88/gn;ZZ)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
