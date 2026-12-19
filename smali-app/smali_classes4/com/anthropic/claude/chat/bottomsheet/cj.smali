.class public final Lcom/anthropic/claude/chat/bottomsheet/cj;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Le00/gg;

.field public final synthetic CJ:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;

.field public final synthetic CK:Le65/c0;


# direct methods
.method public constructor <init>(Le00/gg;Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;Le65/c0;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/cj;->CH:Le00/gg;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/cj;->CJ:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/cj;->CK:Le65/c0;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/cj;->CH:Le00/gg;

    if-eqz v0, :cond_4

    iget-object v6, v0, Le00/gg;->L0:Le92/kd;

    if-eqz v6, :cond_4

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/cj;->CJ:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Narration;

    iget-object v0, v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Narration;->B:Le65/c6;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/cj;->CK:Le65/c0;

    iget-object v1, p0, Le65/c0;->CH:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v6}, Le92/kd;->J()Z

    move-result v5

    const/4 v7, 0x0

    if-eqz v5, :cond_0

    invoke-virtual {v6, v0}, Le92/kd;->K(Le65/c6;)Ld98/d03;

    move-result-object v7

    :cond_0
    iget-object v8, v6, Le92/kd;->C:Lc68/b1;

    new-instance v0, Lc70/dz;

    iget-object v1, v6, Le92/kd;->B:Lc09/b6;

    iget-object v1, v1, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz v7, :cond_1

    iget-object v3, v7, Ld98/d03;->B:Ljava/lang/String;

    :cond_1
    const/4 v4, 0x0

    if-eqz v5, :cond_2

    iget-object v4, v6, Le92/kd;->M:Ld98/hq;

    invoke-virtual {v4}, Ld98/hq;->invoke()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    :cond_2
    const/4 v5, 0x0

    if-eqz v7, :cond_3

    invoke-static {v7}, Ld73/l;->BK(Ld98/d03;)Ljava/util/ArrayList;

    move-result-object v5

    invoke-static {v5}, Ld73/l;->BH(Ljava/util/ArrayList;)I

    move-result v5

    :cond_3
    iget-object v6, v6, Le92/kd;->N:Ld98/hq;

    iget-object v6, v6, Ld98/hq;->CG:Ld98/mm;

    invoke-virtual {v6}, Ld98/mm;->XB()Ljava/lang/Boolean;

    move-result-object v6

    invoke-direct/range {v0 .. v6}, Lc70/dz;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;)V

    invoke-static {v8, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_4
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
