.class public final Lcom/anthropic/claude/chat/bottomsheet/dv;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewAllOutputs;

.field public final synthetic CK:Ld98/mm;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewAllOutputs;Ld98/mm;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/dv;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewAllOutputs;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/dv;->CK:Ld98/mm;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dv;->CH:Z

    sget-object v7, Lp51/b2;->B:Lp51/b2;

    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/dv;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewAllOutputs;

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/dv;->CK:Ld98/mm;

    const/4 v6, 0x2

    const/4 v8, 0x1

    if-nez v0, :cond_1

    iget-object v0, v5, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewAllOutputs;->C:Le00/b5;

    if-eqz v0, :cond_0

    return-object v7

    :cond_0
    new-instance v0, Ld98/qg;

    const/16 v1, 0x1b

    invoke-direct {v0, v3, v1}, Ld98/qg;-><init>(Ld98/mm;B)V

    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    move-result-object v0

    new-instance v1, Ld98/dh2;

    const/4 v2, 0x6

    const/4 v4, 0x0

    invoke-direct {v1, v2, v6, v4}, Ld98/dh2;-><init>(BILp58/f;)V

    iput-boolean v8, p0, Lcom/anthropic/claude/chat/bottomsheet/dv;->CH:Z

    invoke-static {v0, v1, p0}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p0, v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, v3, Ld98/mm;->R6:Le64/w;

    iget-object v4, v3, Ld98/mm;->BB3:Le92/jx;

    invoke-virtual {v0}, Le64/w;->L()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    iget-boolean v0, v5, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewAllOutputs;->B:Z

    const/4 v5, 0x4

    if-nez v0, :cond_2

    const/4 v5, 0x2

    :cond_2
    iget-object v0, v3, Ld98/mm;->VW:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld98/gc;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_3

    if-eq v0, v8, :cond_3

    invoke-virtual {v4, v6, v5, v2}, Le92/jx;->C(III)V

    iget-object v0, v3, Ld98/mm;->B08:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp83/f;

    check-cast v0, Lp52/b;

    invoke-virtual {v0}, Lp52/b;->B()I

    move-result v1

    iget-object v0, v3, Ld98/mm;->B09:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp83/f;

    check-cast v0, Lp52/b;

    invoke-virtual {v0}, Lp52/b;->B()I

    move-result v6

    iget-object v8, v4, Le92/jx;->C:Lc68/b1;

    new-instance v0, Lc70/d0;

    iget-object v5, v4, Le92/jx;->B:Lc09/b6;

    invoke-virtual {v5}, Lc09/b6;->M()Lc70/gn;

    move-result-object v3

    invoke-virtual {v5}, Lc09/b6;->R()Lc70/m2;

    move-result-object v4

    iget-object v5, v5, Lc09/b6;->CH:Ljava/lang/Object;

    check-cast v5, Le92/bk;

    invoke-virtual {v5}, Le92/bk;->B()Z

    move-result v5

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-direct/range {v0 .. v6}, Lc70/d0;-><init>(IILc70/gn;Lc70/m2;Ljava/lang/Boolean;I)V

    invoke-static {v8, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    return-object v7

    :cond_3
    const/4 v0, 0x3

    invoke-virtual {v4, v0, v5, v2}, Le92/jx;->C(III)V

    return-object v7
.end method
