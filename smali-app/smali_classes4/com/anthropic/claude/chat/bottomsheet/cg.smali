.class public final Lcom/anthropic/claude/chat/bottomsheet/cg;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Lh14/h3;

.field public final synthetic CJ:Lcom/anthropic/claude/chat/bottomsheet/fc;

.field public final synthetic CK:Ljava/util/List;

.field public final synthetic CL:Le00/gg;

.field public final synthetic CM:Le65/c6;

.field public final synthetic CN:Lp69/g;

.field public final synthetic CP:Z

.field public final synthetic JX:Lp69/j;

.field public final synthetic JZ:Lp69/j;


# direct methods
.method public constructor <init>(Lh14/h3;Lcom/anthropic/claude/chat/bottomsheet/fc;Ljava/util/List;Le00/gg;Le65/c6;Lp69/g;ZLp69/j;Lp69/j;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CH:Lh14/h3;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CJ:Lcom/anthropic/claude/chat/bottomsheet/fc;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CK:Ljava/util/List;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CL:Le00/gg;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CM:Le65/c6;

    iput-object p6, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CN:Lp69/g;

    iput-boolean p7, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CP:Z

    iput-object p8, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->JX:Lp69/j;

    iput-object p9, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->JZ:Lp69/j;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CH:Lh14/h3;

    invoke-virtual {v3}, Lh14/h3;->Q()Z

    move-result v0

    sget-object v9, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_e

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CJ:Lcom/anthropic/claude/chat/bottomsheet/fc;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/anthropic/claude/chat/bottomsheet/fc;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    if-eqz v0, :cond_0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;

    invoke-direct {v1, v0}, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)V

    invoke-virtual {v3, v1}, Lh14/h3;->X(Ljava/lang/Object;)V

    return-object v9

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CK:Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->D9(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-nez p1, :cond_1

    sget-object p1, Lp52/b9;->CF:Lp52/b9;

    :cond_1
    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CM:Le65/c6;

    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CL:Le00/gg;

    const/4 v7, 0x0

    if-eqz v5, :cond_7

    invoke-virtual {v5}, Le00/gg;->B38()Z

    move-result v0

    if-nez v0, :cond_7

    if-nez v4, :cond_7

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    const/4 v6, 0x0

    const/4 v8, 0x0

    :cond_2
    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v0, v11

    check-cast v0, Le55/b7;

    iget-boolean v1, v5, Le00/gg;->K1:Z

    if-eqz v1, :cond_3

    instance-of v0, v0, Le55/b5;

    if-nez v0, :cond_2

    :cond_3
    move-object v6, v11

    if-eqz v8, :cond_5

    :cond_4
    const/4 v6, 0x0

    goto :goto_1

    :cond_5
    const/4 v8, 0x1

    goto :goto_0

    :cond_6
    if-eqz v8, :cond_4

    :goto_1
    check-cast v6, Le55/b7;

    if-eqz v6, :cond_7

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CN:Lp69/g;

    invoke-interface {v0, v6}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;

    :cond_7
    if-eqz v4, :cond_8

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->CP:Z

    goto :goto_2

    :cond_8
    const/4 v0, 0x0

    if-eqz v7, :cond_a

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_a

    if-eqz v5, :cond_9

    iget v1, v5, Le00/gg;->L1:I

    const/4 v2, 0x4

    if-ne v1, v2, :cond_a

    :cond_9
    const/4 v0, 0x1

    :cond_a
    :goto_2
    if-nez v0, :cond_b

    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Summary;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$Summary;

    invoke-virtual {v3, v0}, Lh14/h3;->X(Ljava/lang/Object;)V

    :cond_b
    if-eqz v7, :cond_c

    invoke-virtual {v3, v7}, Lh14/h3;->X(Ljava/lang/Object;)V

    :cond_c
    if-eqz v4, :cond_e

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->JZ:Lp69/j;

    const/4 v1, 0x0

    invoke-interface {v0, v4, v1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le65/bm;

    if-eqz v0, :cond_d

    iget-object v1, v0, Le65/bm;->KG:Ljava/lang/String;

    :cond_d
    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/cg;->JX:Lp69/j;

    invoke-interface {p0, v4, v1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v0}, Lh14/h3;->X(Ljava/lang/Object;)V

    :cond_e
    return-object v9
.end method
