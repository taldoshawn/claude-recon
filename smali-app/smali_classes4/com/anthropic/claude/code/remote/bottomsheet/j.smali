.class public final Lcom/anthropic/claude/code/remote/bottomsheet/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg82/p;


# instance fields
.field public final synthetic CF:Lf16/p6;

.field public final synthetic CG:Lp69/b;

.field public final synthetic CH:Lh14/h3;


# direct methods
.method public constructor <init>(Lf16/p6;Lh14/h3;Lp69/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/j;->CF:Lf16/p6;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/j;->CG:Lp69/b;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/j;->CH:Lh14/h3;

    return-void
.end method


# virtual methods
.method public final WP(Lh9/m;I)V
    .locals 25

    move-object/from16 v8, p1

    move-object/from16 v9, p0

    iget-object v2, v9, Lcom/anthropic/claude/code/remote/bottomsheet/j;->CF:Lf16/p6;

    iget-object v11, v2, Lf16/p6;->VW:Lp51/p;

    check-cast v8, Lh9/bf;

    const v0, -0x7af5aca5

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v13, p2

    invoke-static {v8, v9, v13, v13}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_a

    new-instance v0, Lf16/ks;

    const/16 v1, 0x17

    invoke-direct {v0, v2, v1}, Lf16/ks;-><init>(Lf16/p6;B)V

    const v1, -0x11cfbf0a

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v20

    const-string v0, "/ultrareview"

    sget-object v1, Lc70/k1;->K0:Lc70/k1;

    const-string v3, "ultrareview_menu_v1"

    iget-object v4, v9, Lcom/anthropic/claude/code/remote/bottomsheet/j;->CG:Lp69/b;

    invoke-virtual {v2, v3, v0, v1, v4}, Lf16/p6;->Q2(Ljava/lang/String;Ljava/lang/String;Lc70/k1;Lp69/b;)Lf23/bq;

    move-result-object v21

    invoke-virtual {v2}, Lf16/p6;->SS()Lf44/hj;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_9

    const v0, 0xca1c445

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v2, Lf16/p6;->B54:Lf33/nq;

    invoke-virtual {v0}, Lf33/nq;->S()Lf33/nw;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    iget-object v3, v0, Lf33/nw;->B:Lj18/bp2;

    :cond_0
    invoke-virtual {v2}, Lf16/p6;->ZM()Lj18/d59;

    move-result-object v0

    invoke-static {v3, v0}, Lf33/lm;->B(Lj18/bp2;Lj18/d59;)Lj18/bp2;

    move-result-object v0

    const/4 v10, 0x0

    if-eqz v0, :cond_1

    new-instance v10, Lf16/rf;

    iget-object v0, v9, Lcom/anthropic/claude/code/remote/bottomsheet/j;->CH:Lh14/h3;

    const/4 v3, 0x6

    invoke-direct {v10, v2, v0, v3}, Lf16/rf;-><init>(Lf16/p6;Lh14/h3;B)V

    :cond_1
    invoke-static {v2}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BK(Lf16/p6;)Lf34/fq;

    move-result-object v0

    const/4 v4, 0x0

    if-eqz v0, :cond_3

    iget-boolean v3, v0, Lf34/fq;->K5:Z

    if-eqz v3, :cond_2

    const/4 v0, 0x0

    :cond_2
    if-eqz v0, :cond_3

    iget-object v0, v0, Lf34/fq;->JX:Lh26/r;

    iget-object v4, v0, Lh26/r;->B:Ljava/util/List;

    :cond_3
    if-nez v4, :cond_4

    sget-object v4, Lp52/b9;->CF:Lp52/b9;

    :cond_4
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :cond_5
    :goto_0
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh26/p;

    invoke-interface {v0}, Lh26/p;->PS()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_6
    invoke-static {v3}, Lp52/b2;->BS(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v14

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v3, Lf16/pf;

    const/16 v4, 0x18

    invoke-direct {v3, v2, v4}, Lf16/pf;-><init>(Lf16/p6;B)V

    invoke-static {v8, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lp69/g;

    iget-object v0, v2, Lf16/p6;->BB0:Lf33/lx;

    invoke-virtual {v0}, Lf33/lx;->C()Lf33/lp;

    move-result-object v16

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v12

    new-instance v0, Lf19/c9;

    const-string v4, ""

    const-string v5, "9af92b4b9d02"

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x3

    invoke-direct/range {v0 .. v7}, Lf19/c9;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp70/m;

    check-cast v17, Lp69/b;

    const/16 v18, 0x0

    if-eqz v10, :cond_7

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffBaseSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffBaseSelection;

    invoke-virtual {v10, v0}, Lf16/rf;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/b;

    :cond_7
    const/16 v19, 0x0

    if-eqz v10, :cond_8

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffCommitSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffCommitSelection;

    invoke-virtual {v10, v0}, Lf16/rf;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lp69/b;

    :cond_8
    invoke-virtual {v11}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lf44/j0;

    move-object/from16 v23, v8

    const/high16 v24, 0x180000

    invoke-static/range {v14 .. v24}, Lf36/jx;->R(Ljava/util/List;Lp69/g;Lf33/lp;Lp69/b;Lp69/b;Lp69/b;Li9/d;Lf23/bq;Lf44/j0;Lh9/m;I)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_9
    const v0, 0x6bc311d4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v11}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf44/j0;

    move-object/from16 v0, v20

    move-object/from16 v2, v21

    move-object v5, v8

    const/4 v4, 0x0

    const/4 v6, 0x6

    const/16 v7, 0x12

    invoke-static/range {v0 .. v7}, Lf44/fp;->Q(Lp69/j;Lp69/b;Lf23/bq;Lf44/j0;Lp69/j;Lh9/m;II)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_a
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v1, Le90/br;

    const/16 v2, 0x1a

    invoke-direct {v1, v9, v13, v2}, Le90/br;-><init>(Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_b
    return-void
.end method
