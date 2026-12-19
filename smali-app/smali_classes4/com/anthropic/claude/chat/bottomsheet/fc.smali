.class public final Lcom/anthropic/claude/chat/bottomsheet/fc;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

.field public final C:Ld98/bs7;

.field public final D:Ld71/h7;

.field public final F:Lh9/cj;

.field public G:Ll08/j;

.field public H:Le00/fx;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Ld98/bs7;Ld71/h7;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/fc;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/fc;->C:Ld98/bs7;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/fc;->D:Ld71/h7;

    const/4 v0, 0x0

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/fc;->F:Lh9/cj;

    return-void
.end method


# virtual methods
.method public final B()Lf16/bh6;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/fc;->F:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf16/bh6;

    return-object v0
.end method

.method public final C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)Z
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/fc;->G:Ll08/j;

    if-eqz p0, :cond_2

    iget-object v0, p0, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v0, v0, Ll51/b;->B:Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    instance-of v1, v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v1, v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    :cond_1
    invoke-static {v1, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    return v1

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final D(Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)Z
    .locals 3

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/fc;->G:Ll08/j;

    if-eqz v2, :cond_1

    invoke-virtual {p0, p2}, Lcom/anthropic/claude/chat/bottomsheet/fc;->C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)Z

    move-result p0

    if-nez p0, :cond_0

    const/4 v2, 0x0

    :cond_0
    if-eqz v2, :cond_1

    new-instance v0, Ld98/dq8;

    const/16 v1, 0x12

    invoke-direct {v0, p1, v1}, Ld98/dq8;-><init>(Ljava/lang/Object;B)V

    invoke-static {v2, v0}, Ll51/h;->B9(Ll51/g;Lp69/g;)V

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method
