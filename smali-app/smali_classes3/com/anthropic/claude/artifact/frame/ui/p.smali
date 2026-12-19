.class public abstract Lcom/anthropic/claude/artifact/frame/ui/p;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ld69/fq;Ld64/df;Ld69/g1;Lcom/anthropic/claude/artifact/frame/ui/q;Ll07/h;Lh9/m;I)V
    .locals 25

    move-object/from16 v8, p5

    check-cast v8, Lh9/bf;

    const v0, -0x2521c5bb

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p6

    move-object/from16 v7, p0

    invoke-static {v8, v7, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v9, p1

    invoke-static {v8, v9, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v15, p3

    invoke-static {v8, v15, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v13, p4

    invoke-static {v8, v13, v1, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v11

    invoke-static {v8, v11}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_13

    iget-object v3, v7, Ld69/fq;->B1:Ld64/dm;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    sget-object v0, Lh9/l;->B:Lh9/bs;

    const/4 v12, 0x1

    if-ne v10, v0, :cond_3

    iget-object v0, v15, Lcom/anthropic/claude/artifact/frame/ui/q;->CG:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    iget-object v1, v15, Lcom/anthropic/claude/artifact/frame/ui/q;->CF:Ld64/df;

    if-eq v1, v9, :cond_0

    const/4 v0, 0x0

    :cond_0
    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;

    :cond_1
    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v10

    iget-object v0, v15, Lcom/anthropic/claude/artifact/frame/ui/q;->CF:Ld64/df;

    if-ne v0, v9, :cond_2

    iput-boolean v12, v15, Lcom/anthropic/claude/artifact/frame/ui/q;->CH:Z

    :cond_2
    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v10, Lh9/c6;

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    and-int/lit8 v4, v11, 0x70

    const/16 v0, 0x20

    if-eq v4, v0, :cond_4

    and-int/lit8 v0, v11, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    or-int/2addr v1, v5

    new-instance v0, Lcom/anthropic/claude/artifact/frame/ui/b;

    invoke-direct {v0, v15, v9, v10}, Lcom/anthropic/claude/artifact/frame/ui/b;-><init>(Lcom/anthropic/claude/artifact/frame/ui/q;Ld64/df;Lh9/c6;)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    const/4 v0, 0x4

    invoke-static {v11, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld69/fl;

    invoke-direct {v1, v7, v12}, Ld69/fl;-><init>(Ld69/fq;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v7, v0, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld71/dp;

    const/4 v14, 0x0

    invoke-direct {v1, v3, v14}, Ld71/dp;-><init>(Ld64/dm;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v3, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    new-instance v0, Ld56/k;

    const/16 v1, 0x17

    invoke-direct {v0, v10, v1}, Ld56/k;-><init>(Lh9/c6;B)V

    invoke-static {v8, v14, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    invoke-interface {v10}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    instance-of v0, v1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactCommentDraft;

    if-eqz v0, :cond_6

    check-cast v1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactCommentDraft;

    goto :goto_0

    :cond_6
    const/4 v1, 0x0

    :goto_0
    const/4 v0, 0x0

    if-eqz v1, :cond_7

    iget-object v0, v1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactCommentDraft;->B:Ld64/bk;

    :cond_7
    if-nez v0, :cond_8

    const v1, -0x1515c642

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    const/16 v17, 0x0

    goto :goto_1

    :cond_8
    const v1, -0x1515c641

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Ld67/l;

    const/16 v5, 0xe

    invoke-direct {v2, v0, v3, v6, v5}, Ld67/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/b;

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    :goto_1
    const/4 v1, 0x4

    invoke-static {v11, v1}, Lg51/r;->D(II)Z

    move-result v5

    const/16 v1, 0x20

    if-eq v4, v1, :cond_9

    and-int/lit8 v1, v11, 0x40

    const/4 v2, 0x0

    if-eqz v1, :cond_a

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    :cond_9
    const/4 v2, 0x1

    :cond_a
    or-int/2addr v2, v5

    new-instance v1, Ld71/dd;

    invoke-direct {v1, v7, v9, v12}, Ld71/dd;-><init>(Ld69/fq;Ld64/df;B)V

    invoke-static {v8, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lp69/b;

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Ld55/h2;

    const/16 v4, 0x17

    invoke-direct {v2, v3, v10, v4}, Ld55/h2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lp69/g;

    invoke-interface {v10}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    check-cast v1, Lg32/j;

    const/4 v2, 0x2

    invoke-static {v1, v14, v8, v14, v2}, Li36/bj;->D(Lg32/j;Lp69/b;Lh9/m;II)V

    invoke-interface {v10}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    const/4 v2, 0x4

    invoke-static {v11, v2}, Lg51/r;->D(II)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Lc76/f;

    const/4 v4, 0x6

    invoke-direct {v2, v15, v0, v7, v4}, Lc76/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/j;

    invoke-static {v8, v3, v1}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    const/16 v7, 0x1a

    if-nez v0, :cond_b

    const v0, -0x150d146f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    const/4 v3, 0x0

    goto :goto_2

    :cond_b
    const v1, -0x150d146e

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const v1, 0x59b83cf0

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    move-object/from16 v2, v17

    if-nez v17, :cond_c

    move-object v2, v6

    :cond_c
    new-instance v1, Ld37/db;

    invoke-direct {v1, v7}, Ld37/db;-><init>(B)V

    invoke-static {v8, v14, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    shl-int/lit8 v1, v11, 0x3

    and-int/lit8 v1, v1, 0x70

    or-int/lit16 v5, v1, 0xc00

    move-object/from16 v1, p0

    move-object v4, v8

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/artifact/frame/ui/p;->J(Ld64/bk;Ld69/fq;Lp69/b;Lp69/b;Lh9/m;I)Lh14/fz;

    move-result-object v3

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    :goto_2
    instance-of v0, v3, Lh14/fx;

    nop

    if-eqz v0, :cond_d

    const v0, -0x63c68a77

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld37/b6;

    const/16 v1, 0x11

    invoke-direct {v0, v6, v1}, Ld37/b6;-><init>(Lp69/b;B)V

    invoke-static {v8, v14, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_3
    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_d
    const v0, -0x150a3d43

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_3

    :goto_4
    instance-of v0, v3, Lh14/d9;

    nop

    if-eqz v0, :cond_e

    check-cast v3, Lh14/d9;

    goto :goto_5

    :cond_e
    const/4 v3, 0x0

    :goto_5
    if-nez v3, :cond_10

    const v0, -0x63c66dd2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld65/b4;

    invoke-direct {v0, v7}, Ld65/b4;-><init>(B)V

    invoke-static {v8, v14, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    iget-object v0, v9, Ld64/df;->C:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/t;

    const/4 v7, 0x0

    if-eqz v0, :cond_f

    iget-object v7, v0, Lk32/t;->B:Ljava/lang/String;

    :cond_f
    move-object/from16 v3, p0

    move-object/from16 v4, p2

    move-object v5, v12

    const/4 v9, 0x0

    invoke-static/range {v3 .. v9}, Lcom/anthropic/claude/artifact/frame/ui/p;->K(Ld69/fq;Ld69/g1;Lp69/g;Lp69/b;Ljava/lang/String;Lh9/m;I)Lh14/d9;

    move-result-object v3

    :goto_6
    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_7

    :cond_10
    const v0, -0x63c672aa

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_6

    :goto_7
    invoke-static {v3, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v18

    sget-object v3, Lh14/h8;->B:Lh9/b7;

    const v0, 0xe000

    and-int/2addr v0, v11

    const/4 v1, 0x1

    const/16 v2, 0x4000

    if-eq v0, v2, :cond_12

    const v0, 0x8000

    and-int/2addr v11, v0

    if-eqz v11, :cond_11

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    :cond_11
    const/4 v1, 0x0

    :cond_12
    new-instance v0, Ld64/dx;

    const/4 v2, 0x7

    invoke-direct {v0, v13, v2}, Ld64/dx;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-virtual {v3, v0}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    new-instance v15, Ld45/cq;

    move-object/from16 v19, p0

    move-object/from16 v20, p1

    move-object/from16 v21, v10

    const/16 v22, 0x5

    invoke-direct/range {v15 .. v22}, Ld45/cq;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x1821ad85

    invoke-static {v1, v15, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x38

    invoke-static {v0, v1, v8, v2}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_8

    :cond_13
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_8
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_14

    new-instance v23, Ld48/d;

    move/from16 v24, p6

    const/16 p5, 0xa

    invoke-direct/range {v23 .. v30}, Ld48/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v1, v23

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_14
    return-void
.end method

.method public static final C(Ld69/fq;Ld64/df;Ld69/g1;Lcom/anthropic/claude/artifact/frame/ui/q;Lh9/m;I)V
    .locals 35

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, -0xddc2594

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move-object/from16 v15, p0

    invoke-static {v8, v15, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p1

    invoke-static {v8, v14, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v33

    move/from16 v0, v33

    invoke-static {v8, v0}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_f

    iget-object v12, v15, Ld69/fq;->B1:Ld64/dm;

    iget-boolean v1, v14, Ld64/df;->B:Z

    if-eqz v1, :cond_0

    sget-object v20, Lh14/h9;->CG:Lh14/h9;

    goto :goto_0

    :cond_0
    sget-object v20, Lh14/h9;->CF:Lh14/h9;

    :goto_0
    new-instance v16, Ld71/dd;

    move-object/from16 v1, v16

    const/4 v10, 0x2

    invoke-direct {v1, v15, v14, v10}, Ld71/dd;-><init>(Ld69/fq;Ld64/df;B)V

    const-class v1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v13, v9, :cond_1

    sget-object v13, Ld71/dr;->CG:Ld71/dr;

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v13, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v9, :cond_2

    sget-object v1, Ld71/ds;->CG:Ld71/ds;

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v1, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_3

    sget-object v3, Lcom/anthropic/claude/artifact/frame/ui/h;->CF:Lcom/anthropic/claude/artifact/frame/ui/h;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v3, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_4

    new-instance v7, Ld71/ds;

    const/4 v0, 0x4

    invoke-direct {v7, v0}, Ld71/ds;-><init>(B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v7, Lp69/b;

    sget-object v6, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v11

    const v3, 0x2bdb3de2

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    const/4 v6, 0x0

    const/16 v7, 0x8

    invoke-static {v11, v4, v8, v7, v10}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    invoke-static {v2, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v3, :cond_5

    if-ne v10, v9, :cond_6

    :cond_5
    new-instance v10, Lcom/anthropic/claude/artifact/frame/ui/j;

    invoke-direct {v10, v5, v11}, Lcom/anthropic/claude/artifact/frame/ui/j;-><init>(Lh14/b4;Ll08/j;)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v10, Lp69/b;

    const v3, -0x1a17b4e2

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    invoke-static {v11, v2, v10, v8, v7}, Lg04/b;->H(Ll08/j;Ljava/lang/String;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v3, v19

    if-ne v3, v9, :cond_7

    invoke-static {v6, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v19

    :cond_7
    check-cast v19, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_8

    invoke-static {v6}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v3, Lh9/c6;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v6, v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v6, :cond_9

    if-ne v4, v9, :cond_a

    :cond_9
    new-instance v4, Ld37/b8;

    const/4 v0, 0x1

    invoke-direct {v4, v10, v0}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v4, Lp69/b;

    new-instance v29, Ld38/gf;

    move-object/from16 v6, v29

    move-object/from16 v7, v16

    const/4 v0, 0x4

    invoke-direct {v6, v10, v7, v0}, Ld38/gf;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v22, Lh14/gz;->CG:Lh14/gz;

    move-object/from16 v16, v3

    move-object/from16 v17, v2

    move-object/from16 v18, v11

    move-object/from16 v23, v13

    move-object/from16 v25, v1

    move-object/from16 v27, v5

    move-object/from16 v28, v4

    move-object/from16 v30, v8

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v31, 0xe06

    const/16 v32, 0x0

    invoke-static/range {v16 .. v32}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v1, :cond_b

    if-ne v13, v9, :cond_c

    :cond_b
    new-instance v13, Lh14/h3;

    move-object v1, v13

    move-object v2, v11

    move-object/from16 v4, v19

    move-object v6, v10

    invoke-direct/range {v1 .. v6}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v13, Lh14/h3;

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    move-object/from16 v4, p3

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v3, v1

    and-int/lit8 v1, v33, 0x70

    const/16 v2, 0x20

    if-eq v1, v2, :cond_d

    and-int/lit8 v1, v33, 0x40

    const/4 v2, 0x0

    if-eqz v1, :cond_e

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_e

    :cond_d
    const/4 v2, 0x1

    :cond_e
    or-int/2addr v2, v3

    move/from16 v1, v33

    invoke-static {v1, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v0, v2

    new-instance v1, Lcom/anthropic/claude/artifact/frame/ui/n;

    invoke-direct {v1, v13, v4, v14, v15}, Lcom/anthropic/claude/artifact/frame/ui/n;-><init>(Lh14/h3;Lcom/anthropic/claude/artifact/frame/ui/q;Ld64/df;Ld69/fq;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld71/dp;

    const/4 v2, 0x1

    invoke-direct {v1, v12, v2}, Ld71/dp;-><init>(Ld64/dm;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v12, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v13}, Lh14/h3;->G()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v22

    new-instance v0, Lf53/k;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, Lf53/k;-><init>(B)V

    sget-object v1, Lj6/s;->CF:Lj6/s;

    invoke-static {v1, v0}, Lj6/b;->B(Lj6/w;Lp69/k;)Lj6/w;

    move-result-object v19

    new-instance v0, Lcom/anthropic/claude/artifact/frame/ui/g;

    move-object v1, v13

    move-object v2, v12

    move-object v3, v4

    move-object v4, v15

    move-object/from16 v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/artifact/frame/ui/g;-><init>(Lh14/h3;Ld64/dm;Lcom/anthropic/claude/artifact/frame/ui/q;Ld69/fq;Ld69/g1;)V

    move-object/from16 v18, v13

    move-object/from16 v29, v0

    const/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v31, 0x0

    const/16 v33, 0x7ec

    invoke-static/range {v18 .. v33}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_1

    :cond_f
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_10

    new-instance v34, Ld37/bg;

    move/from16 p4, p5

    const/16 p5, 0x12

    invoke-direct/range {v34 .. v40}, Ld37/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v34

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_10
    return-void
.end method

.method public static final D(Ld69/fq;Ld69/g1;Ld69/f0;ZZZLd71/nv;Lh9/m;II)V
    .locals 10

    move-object/from16 v8, p7

    move-object/from16 p7, p1

    check-cast v8, Lh9/bf;

    const v0, 0x1ce1e6e0

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p8

    invoke-static {v8, p0, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p1, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p2, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p3, v3, v0}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {v8, p4, v3, v0}, Lg51/d;->CC(Ljava/lang/Object;ZII)I

    move-result v0

    move/from16 v1, p9

    invoke-static {v8, p5, v3, v1, v0}, Lg51/d;->D6(Ljava/lang/Object;ZIII)I

    move-result v0

    move-object/from16 v2, p6

    invoke-static {v8, v2, v3, v1, v0}, Lg51/d;->HS(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v9

    invoke-static {v8, v9}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    and-int/lit8 v0, p9, 0x20

    if-eqz v0, :cond_0

    const/4 p5, 0x0

    :cond_0
    and-int/lit8 v0, p9, 0x40

    if-eqz v0, :cond_1

    sget-object p6, Ld71/nt;->CH:Ld71/nt;

    :cond_1
    invoke-static {p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    const/16 v0, 0x104

    invoke-static {v9, v0}, Lg51/r;->D(II)Z

    move-result v0

    const/16 v1, 0x4020

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int v7, v0, v1

    new-instance v0, Ld55/jz;

    move-object v1, p0

    move-object v2, p2

    move-object v3, p1

    move v4, p4

    const/4 v5, 0x2

    invoke-direct/range {v0 .. v5}, Ld55/jz;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    and-int/lit8 v2, v9, 0xe

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    invoke-static/range {v3 .. v8}, Lh9/j;->F(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {p1}, Ld69/g1;->B9()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v4

    const/4 p1, 0x4

    invoke-static {v9, p1}, Lg51/r;->D(II)Z

    move-result v5

    or-int/2addr v4, v5

    new-instance v5, Ld71/dv;

    const/4 v7, 0x0

    invoke-direct {v5, v0, p0, v7}, Ld71/dv;-><init>(ZLd69/fq;B)V

    invoke-static {v8, v4, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p0, v3, v0, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-virtual {p0}, Ld69/fq;->F()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v9, p1}, Lg51/r;->D(II)Z

    move-result v3

    new-instance v4, Ld38/b;

    const/16 v5, 0x13

    invoke-direct {v4, p0, v5}, Ld38/b;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v3, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    invoke-static {p0, v0, v3, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const/16 v3, 0x804

    invoke-static {v9, v3}, Lg51/r;->D(II)Z

    move-result v3

    new-instance v4, Ld71/dv;

    const/4 v5, 0x1

    invoke-direct {v4, p3, p0, v5}, Ld71/dv;-><init>(ZLd69/fq;B)V

    invoke-static {v8, v3, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    invoke-static {p0, v0, v3, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-static {v9, p1}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v3, Ld69/fl;

    const/4 v4, 0x2

    invoke-direct {v3, p0, v4}, Ld69/fl;-><init>(Ld69/fq;B)V

    invoke-static {v8, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    move-object v4, v8

    move v5, v2

    const/4 v2, 0x0

    const/4 v6, 0x2

    invoke-static/range {v1 .. v6}, Lh47/d;->W(Ljava/lang/Object;Lz9/b4;Lp69/g;Lh9/m;II)V

    invoke-static {v8}, Lh14/d2;->C(Lh9/m;)Lh14/cx;

    move-result-object v3

    invoke-static {v8}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v4

    invoke-static {v8}, Lg35/k;->B(Lh9/m;)Lg35/j;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v5

    iget-object v6, p0, Ld69/fq;->M:Lp92/k;

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v9, p1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld68/k5;

    const/16 v2, 0xf

    invoke-direct {v1, v3, p0, v2}, Ld68/k5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v6, v0, v8, v7}, Lf89/p;->F(Lp92/p;Lp69/b;Lh9/m;I)V

    iget-object v6, p0, Ld69/fq;->P:Lp92/k;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld71/dw;

    invoke-direct {v1, v4, v5, v7}, Ld71/dw;-><init>(Lk61/cc;Lh9/c6;Lp58/f;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v6, v0, v8, v7}, Li3/b;->K(Lp92/p;Lp69/j;Lh9/m;I)V

    sget-object v0, Lh14/d2;->B:Lh9/b7;

    invoke-virtual {v0, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v6

    new-instance v0, Ld45/c5;

    move-object/from16 v1, p6

    move-object v2, p0

    move-object/from16 v3, p7

    move v4, p5

    const/4 v5, 0x4

    invoke-direct/range {v0 .. v5}, Ld45/c5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    const v1, 0x3b2fca20

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v1, 0x38

    invoke-static {v6, v0, v8, v1}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_0

    :cond_2
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v9, Ld71/dn;

    move-object/from16 p1, p7

    move/from16 p7, p8

    move/from16 p8, p9

    invoke-direct/range {v9 .. v18}, Ld71/dn;-><init>(Ld69/fq;Ld69/g1;Ld69/f0;ZZZLd71/nv;II)V

    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method

.method public static final F(Ld69/fq;Ld64/f9;Ld69/g1;Ld69/f0;Ld71/nn;Lh9/cj;Lj6/w;Lh9/m;I)V
    .locals 26

    move-object/from16 v8, p7

    check-cast v8, Lh9/bf;

    const v0, 0x3f16d45d

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p8

    move-object/from16 v5, p0

    invoke-static {v8, v5, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p1

    invoke-static {v8, v10, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v4, p2

    invoke-static {v8, v4, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v11, p3

    invoke-static {v8, v11, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v9, p4

    invoke-static {v8, v9, v3, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v12, p6

    const/4 v13, 0x0

    invoke-static {v8, v12, v3, v13, v0}, Lg51/d;->DM(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_6

    and-int/lit8 v18, v3, 0xe

    and-int/lit8 v19, v3, 0x70

    and-int/lit8 v0, v3, 0x7e

    invoke-static {v5, v10, v8, v0}, Lcom/anthropic/claude/artifact/frame/ui/p;->M(Ld69/fq;Ld64/f9;Lh9/m;I)Ld64/b3;

    move-result-object v20

    const/16 v0, 0x24

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld71/dg;

    const/4 v14, 0x2

    invoke-direct {v1, v5, v10, v14}, Ld71/dg;-><init>(Ld69/fq;Ld64/f9;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lp69/b;

    invoke-static {v8}, Lf89/t;->BD(Lh9/m;)Z

    move-result v0

    if-eqz v0, :cond_0

    const v0, -0x2b4c9be8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lk61/bm;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    const v0, -0x3e46dc43

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    :goto_0
    invoke-static {v15, v0, v8, v13, v13}, Lf93/h;->B(Lp69/b;ZLh9/m;II)V

    invoke-static {v15, v8, v13}, Lk56/dl;->B(Lp69/b;Lh9/m;I)V

    const/16 v0, 0x100

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld68/kq;

    const/4 v2, 0x1

    invoke-direct {v1, v15, v4, v2}, Ld68/kq;-><init>(Lp69/b;Ld69/g1;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v4, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual/range {p3 .. p3}, Ld69/f0;->B6()Z

    move-result v0

    sget-object v5, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_1

    const v0, -0x2b4c8021

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld37/b6;

    const/16 v4, 0x12

    invoke-direct {v1, v15, v4}, Ld37/b6;-><init>(Lp69/b;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v5, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_1
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_1
    const v0, -0x3e43045b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_1

    :goto_2
    const/16 v0, 0x4800

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld55/h2;

    const/16 v4, 0x1a

    invoke-direct {v1, v11, v9, v4}, Ld55/h2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v9, v11, v0, v8}, Lh9/j;->H(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    sget-object v0, Lm4/cm;->H:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lo6/d;

    const v0, 0x7f1400ca

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    sget-object v7, Lh9/l;->B:Lh9/bs;

    if-ne v0, v7, :cond_4

    iget-boolean v0, v10, Ld64/f9;->F:Z

    if-nez v0, :cond_2

    invoke-virtual/range {p2 .. p2}, Ld69/g1;->B6()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_3

    invoke-virtual/range {p5 .. p5}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    const/4 v1, 0x0

    :cond_3
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v21

    const/16 v0, 0x20

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld71/dl;

    invoke-direct {v1, v10, v2}, Ld71/dl;-><init>(Ld64/f9;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    sget-object v10, Lj6/c;->CN:Lj6/m;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v12, v0}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    iget-object v1, v9, Ld71/nn;->F:Lh9/cf;

    invoke-virtual {v1}, Lh9/cf;->N()I

    move-result v1

    invoke-interface {v4, v1}, Lo6/d;->D1(I)F

    move-result v1

    invoke-static {v0, v1, v13, v14}, Le4/dn;->M(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    const/16 v1, 0x4000

    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    move-result v1

    new-instance v2, Ld71/d6;

    invoke-direct {v2, v9, v14}, Ld71/d6;-><init>(Ld71/nn;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    invoke-static {v0, v1}, Lm1/x;->V(Lj6/w;Lp69/g;)Lj6/w;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v13, v13, v1}, Lh14/hj;->C(Lj6/w;ZLh14/hf;I)Lj6/w;

    move-result-object v0

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Ld55/hz;

    const/16 v12, 0x8

    invoke-direct {v2, v6, v12}, Ld55/hz;-><init>(Ljava/lang/String;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    invoke-static {v0, v13, v1}, Ln1/x;->C(Lj6/w;ZLp69/g;)Lj6/w;

    move-result-object v6

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_5

    sget-object v0, Ld71/dz;->CG:Ld71/dz;

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v0, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    invoke-static {v6, v5, v0}, Ll8/bd;->C(Lj6/w;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lj6/w;

    move-result-object v0

    sget-object v1, Lh14/g1;->B:Lh14/g1;

    invoke-static {v8}, Lh14/g1;->L(Lh9/m;)J

    move-result-wide v1

    sget-object v5, Lk3/k;->C:Lk3/bw;

    invoke-static {v0, v1, v2, v5}, Ld5/t;->K(Lj6/w;JLk3/c1;)Lj6/w;

    move-result-object v0

    invoke-static {v10, v13}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    new-instance v12, Lh14/fw;

    sget-object v0, Lh14/g1;->H:Le4/d3;

    const/16 v1, 0x1e

    invoke-direct {v12, v0, v13, v1}, Lh14/fw;-><init>(Le4/cz;FI)V

    sget-object v5, Lj6/s;->CF:Lj6/s;

    const/high16 v0, 0x44200000    # 640.0f

    const/4 v2, 0x1

    invoke-static {v5, v13, v0, v2}, Le4/dn;->B4(Lj6/w;FFI)Lj6/w;

    move-result-object v13

    iget-object v0, v11, Ld69/f0;->LK:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v16

    const/16 v0, 0x4000

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld55/h2;

    const/16 v3, 0x1b

    invoke-direct {v1, v9, v4, v3}, Ld55/h2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/g;

    const/high16 v9, 0x30000

    or-int v9, v18, v9

    or-int v19, v9, v19

    move-object/from16 v9, p0

    move-object/from16 v10, p1

    move-object/from16 v11, v20

    move/from16 v14, v21

    move-object/from16 v18, v8

    const/16 v20, 0x0

    invoke-static/range {v9 .. v20}, Lcom/anthropic/claude/artifact/frame/ui/p;->H(Ld69/fq;Ld64/f9;Ld64/b3;Lh14/fw;Lj6/w;ZLp69/b;ZLp69/g;Lh9/m;II)V

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v6, v0, Lj93/x;->DG:J

    sget-object v0, Lj6/c;->CG:Lj6/m;

    sget-object v1, Le4/b3;->B:Le4/b3;

    invoke-virtual {v1, v5, v0}, Le4/b3;->B(Lj6/w;Lj6/g;)Lj6/w;

    move-result-object v9

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x4

    invoke-static/range {v3 .. v9}, Lf07/x;->B(FIIJLh9/m;Lj6/w;)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_6
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v22, Ld2/bb;

    move/from16 v24, p8

    move-object/from16 v25, p6

    const/16 v23, 0x6

    invoke-direct/range {v22 .. v31}, Ld2/bb;-><init>(BILj6/w;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v22

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method

.method public static final G(Ld69/fq;Ld64/f9;Lh9/m;I)V
    .locals 34

    move-object/from16 v6, p2

    check-cast v6, Lh9/bf;

    const v0, -0x62351260

    invoke-virtual {v6, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v7, p0

    move/from16 v9, p3

    invoke-static {v6, v7, v9, v9}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v8, p1

    invoke-static {v6, v8, v9, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v6, v0}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_0

    and-int/lit8 v1, v0, 0x7e

    invoke-static {v7, v8, v6, v1}, Lcom/anthropic/claude/artifact/frame/ui/p;->M(Ld69/fq;Ld64/f9;Lh9/m;I)Ld64/b3;

    move-result-object v3

    const/16 v1, 0x24

    invoke-static {v0, v1}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld71/dg;

    const/4 v2, 0x3

    invoke-direct {v1, v7, v8, v2}, Ld71/dg;-><init>(Ld69/fq;Ld64/f9;B)V

    invoke-static {v6, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lp69/b;

    sget-object v10, Lh14/h9;->CK:Lh14/h9;

    move-object/from16 v22, v6

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x6

    const/16 v24, 0x0

    const/16 v25, 0xffe

    invoke-static/range {v10 .. v25}, Lf93/h;->C4(Lh14/h9;Lh14/gz;Lh14/f6;ZLjava/lang/Integer;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp90/b8;Lp69/b;Lp69/b;Lh9/m;III)Lh14/g6;

    move-result-object v4

    const v0, 0x7f1400ca

    invoke-static {v0, v6}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v11

    new-instance v0, Ld47/bd;

    move-object v1, v7

    move-object v2, v8

    const/4 v5, 0x7

    invoke-direct/range {v0 .. v5}, Ld47/bd;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x7347810d

    invoke-static {v1, v0, v6}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v29

    move-object v10, v4

    move-object/from16 v30, v6

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const v31, 0x180008

    const/high16 v32, 0x30000000

    const v33, 0x7ffbc

    invoke-static/range {v10 .. v33}, Lh14/gk;->C(Lh14/g6;Ljava/lang/String;Lj6/w;Lh14/f7;Lh14/hn;ILg82/p;Lp69/j;Lg82/p;Lg82/p;Lh0/jh;Lp69/k;Lp69/k;ZZLjava/lang/Object;FZLp69/j;Lp69/k;Lh9/m;III)V

    goto :goto_0

    :cond_0
    invoke-virtual {v6}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v6}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Ld51/bq;

    const/16 v2, 0x14

    invoke-direct {v1, v7, v8, v9, v2}, Ld51/bq;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final H(Ld69/fq;Ld64/f9;Ld64/b3;Lh14/fw;Lj6/w;ZLp69/b;ZLp69/g;Lh9/m;II)V
    .locals 30

    move-object/from16 v8, p9

    move-object/from16 v5, p1

    iget-object v11, v5, Ld64/f9;->C:Ld64/bm;

    iget-object v4, v5, Ld64/f9;->D:Lh9/cj;

    check-cast v8, Lh9/bf;

    const v0, -0x1e0fd37e

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p10

    move-object/from16 v6, p0

    invoke-static {v8, v6, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, v5, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    move/from16 v7, p11

    invoke-static {v8, v1, v3, v7, v0}, Lg51/d;->CN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move/from16 v1, p5

    invoke-static {v8, v1, v3, v7, v0}, Lg51/d;->D6(Ljava/lang/Object;ZIII)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v7, v0}, Lg51/d;->GS(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move/from16 v1, p7

    invoke-static {v8, v1, v3, v7, v0}, Lg51/d;->F5(Ljava/lang/Object;ZIII)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v3, v7, v0}, Lg51/d;->H0(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->J7(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_6

    and-int/lit8 v0, p11, 0x10

    if-eqz v0, :cond_0

    sget-object p4, Lj6/s;->CF:Lj6/s;

    :cond_0
    and-int/lit8 v0, p11, 0x40

    if-eqz v0, :cond_1

    const/16 p6, 0x0

    :cond_1
    and-int/lit16 v0, v7, 0x80

    if-eqz v0, :cond_2

    const/16 p7, 0x0

    :cond_2
    and-int/lit16 v0, v7, 0x100

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    new-instance v0, Ld68/dn;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, Ld68/dn;-><init>(B)V

    invoke-static {v8, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p8

    check-cast p8, Lp69/g;

    :cond_3
    invoke-virtual {v4}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld64/f1;

    iget-object v9, v0, Ld64/f1;->B:Ljava/lang/String;

    invoke-virtual {v4}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld64/f1;

    iget-object v10, v0, Ld64/f1;->C:Ljava/lang/String;

    iget-object v4, v6, Ld69/fq;->B1:Ld64/dm;

    invoke-virtual {v4}, Ld64/dm;->H()Ld64/c;

    move-result-object v0

    iget-object v0, v0, Ld64/c;->D:Ld64/c7;

    iget-object v1, v0, Ld64/c7;->G:Ljava/lang/String;

    if-eqz v1, :cond_4

    iget-boolean v0, v0, Ld64/c7;->D:Z

    const/4 v12, 0x1

    if-nez v0, :cond_5

    :cond_4
    const/4 v12, 0x0

    :cond_5
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v5, Ld64/f9;->G:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v4, v0, v11}, Ld64/dm;->B1(ZLd64/bm;)I

    move-result v13

    iget-object v0, v6, Ld69/fq;->G:Ld68/x;

    invoke-virtual {v0}, Ld68/x;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    invoke-virtual {v4}, Ld64/dm;->M()Z

    move-result v15

    iget-object v0, v5, Ld64/f9;->H:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v16

    const/16 v0, 0x20

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld54/nt;

    const/16 v4, 0x16

    invoke-direct {v1, v5, v4}, Ld54/nt;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/g;

    const/16 v0, 0x24

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld71/dg;

    invoke-direct {v1, v6, v5, v2}, Ld71/dg;-><init>(Ld69/fq;Ld64/f9;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lp69/b;

    shl-int/lit8 v27, v3, 0x12

    const/high16 v0, 0xe000000

    and-int v27, v27, v0

    shr-int/lit8 v28, v3, 0x6

    const v0, 0x3ffff0

    and-int v28, v28, v0

    move-object/from16 v17, p2

    move-object/from16 v20, p3

    move-object/from16 v21, p4

    move/from16 v22, p5

    move-object/from16 v23, p6

    move/from16 v24, p7

    move-object/from16 v25, p8

    move-object/from16 v26, v8

    invoke-static/range {v9 .. v28}, Lj69/l;->B(Ljava/lang/String;Ljava/lang/String;Ld64/bm;ZIZZZLd64/b3;Lp69/g;Lp69/b;Lh14/fw;Lj6/w;ZLp69/b;ZLp69/g;Lh9/m;II)V

    goto :goto_0

    :cond_6
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v29, Ld71/dh;

    move/from16 p9, p10

    move/from16 p10, p11

    invoke-direct/range {v29 .. v40}, Ld71/dh;-><init>(Ld69/fq;Ld64/f9;Ld64/b3;Lh14/fw;Lj6/w;ZLp69/b;ZLp69/g;II)V

    move-object/from16 v1, v29

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method

.method public static final J(Ld64/bk;Ld69/fq;Lp69/b;Lp69/b;Lh9/m;I)Lh14/fz;
    .locals 14

    move-object/from16 v0, p4

    move/from16 v10, p5

    move-object/from16 p4, p3

    move-object/from16 p3, p2

    check-cast v0, Lh9/bf;

    const v1, -0x36a28ef9

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    iget-object v12, p1, Ld69/fq;->B1:Ld64/dm;

    iget-object v1, v12, Ld64/dm;->M:Lh9/cj;

    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld64/d2;

    instance-of v2, v1, Ld64/cx;

    if-eqz v2, :cond_0

    check-cast v1, Ld64/cx;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const/4 v6, 0x0

    if-eqz v1, :cond_17

    iget-object v1, v1, Ld64/cx;->B:Ld64/cv;

    move-object v4, v1

    if-eqz v1, :cond_17

    invoke-virtual {v12, p0}, Ld64/dm;->L(Ld64/bk;)Z

    move-result v1

    sget-object v8, Lp51/b2;->B:Lp51/b2;

    if-nez v1, :cond_3

    const v1, 0x10e9af00

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v0, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v1, p5, 0xe

    xor-int/lit8 v1, v1, 0x6

    const/4 v2, 0x1

    const/4 v5, 0x4

    if-le v1, v5, :cond_1

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    :cond_1
    and-int/lit8 v1, p5, 0x6

    if-eq v1, v5, :cond_2

    const/4 v2, 0x0

    :cond_2
    or-int/2addr v2, v3

    new-instance v1, Lc67/t;

    const/16 v3, 0x17

    invoke-direct {v1, v12, p0, v3}, Lc67/t;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/j;

    invoke-static {v0, v8, v1}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    new-instance v1, Lh14/fx;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v6}, Lh9/bf;->Z(Z)V

    invoke-virtual {v0, v6}, Lh9/bf;->Z(Z)V

    return-object v1

    :cond_3
    const v1, 0x10eb7cbb

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v0, v6}, Lh9/bf;->Z(Z)V

    iget-object v1, v12, Ld64/dm;->R:Lj4/b1;

    invoke-virtual {v1, p0}, Lj4/b1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Ld64/bg;

    invoke-virtual {v0}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v1, Lh9/l;->B:Lh9/bs;

    if-ne v3, v1, :cond_4

    invoke-static {v0}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v3

    :cond_4
    check-cast v3, Lm3/cf;

    and-int/lit8 v1, v10, 0x70

    xor-int/lit8 v9, v1, 0x30

    const/4 v2, 0x1

    const/16 v5, 0x20

    if-le v9, v5, :cond_5

    invoke-virtual {v0, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    :cond_5
    and-int/lit8 v1, v10, 0x30

    if-eq v1, v5, :cond_6

    const/4 v2, 0x0

    :cond_6
    new-instance v1, Ld69/fl;

    const/4 v5, 0x3

    invoke-direct {v1, p1, v5}, Ld69/fl;-><init>(Ld69/fq;B)V

    invoke-static {v0, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    invoke-virtual {v0, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v13

    and-int/lit8 p2, v10, 0xe

    xor-int/lit8 v11, p2, 0x6

    const/4 v5, 0x4

    if-le v11, v5, :cond_7

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    :cond_7
    and-int/lit8 v1, v10, 0x6

    const/4 v2, 0x0

    if-ne v1, v5, :cond_9

    :cond_8
    const/4 v2, 0x1

    :cond_9
    or-int/2addr v2, v13

    new-instance v1, Ld71/dj;

    invoke-direct {v1, v12, p0}, Ld71/dj;-><init>(Ld64/dm;Ld64/bk;)V

    invoke-static {v0, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    new-instance v2, Ld65/b4;

    const/16 v5, 0x1b

    invoke-direct {v2, v5}, Ld65/b4;-><init>(B)V

    invoke-static {v0, v6, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    const/16 v5, 0x180

    invoke-static {v7, v1, v2, v0, v5}, Lc00/h;->W(Lp69/g;Lp69/b;Lp69/b;Lh9/m;I)Ld64/b3;

    move-result-object v13

    if-eqz p5, :cond_a

    move-object/from16 v1, p5

    iput-object v1, v3, Lm3/cf;->B:Ljava/lang/Object;

    :cond_a
    iget-object v1, v3, Lm3/cf;->B:Ljava/lang/Object;

    move-object v7, v1

    check-cast v7, Ld64/bg;

    if-nez v7, :cond_b

    new-instance v1, Lh14/fx;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v6}, Lh9/bf;->Z(Z)V

    return-object v1

    :cond_b
    if-nez p5, :cond_f

    const v1, -0x183a1798

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    and-int/lit16 v1, v10, 0x380

    xor-int/2addr v1, v5

    move-object/from16 v5, p3

    const/16 v2, 0x100

    if-le v1, v2, :cond_c

    invoke-virtual {v0, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    :cond_c
    and-int/lit16 v1, v10, 0x180

    if-ne v1, v2, :cond_e

    :cond_d
    const/4 v2, 0x1

    goto :goto_1

    :cond_e
    const/4 v2, 0x0

    :goto_1
    new-instance v1, Ld37/b6;

    const/16 v6, 0x13

    invoke-direct {v1, v5, v6}, Ld37/b6;-><init>(Lp69/b;B)V

    invoke-static {v0, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/j;

    invoke-static {v0, v8, v1}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_2
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_f
    const v1, 0x10f7a07b

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    goto :goto_2

    :goto_3
    and-int/lit16 v1, v10, 0x1c00

    xor-int/lit16 v1, v1, 0xc00

    move-object/from16 v6, p4

    const/16 v2, 0x800

    if-le v1, v2, :cond_10

    invoke-virtual {v0, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    :cond_10
    and-int/lit16 v1, v10, 0xc00

    if-ne v1, v2, :cond_12

    :cond_11
    const/4 v3, 0x1

    goto :goto_4

    :cond_12
    const/4 v3, 0x0

    :goto_4
    const/4 v2, 0x1

    const/16 v5, 0x20

    if-le v9, v5, :cond_13

    invoke-virtual {v0, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    :cond_13
    and-int/lit8 v1, v10, 0x30

    if-eq v1, v5, :cond_14

    const/4 v2, 0x0

    :cond_14
    or-int/2addr v2, v3

    new-instance v1, Ld50/dq;

    const/4 v3, 0x6

    invoke-direct {v1, v6, p1, v3}, Ld50/dq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    const/4 v6, 0x0

    invoke-static {v1, v0, v6}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    invoke-virtual {v12}, Ld64/dm;->H()Ld64/c;

    move-result-object v1

    move/from16 v2, p2

    invoke-static {p0, v4, v1, v0, v2}, Ld89/cn;->B8(Ld64/bk;Ld64/cv;Ld64/c;Lh9/m;I)Ld64/bc_;

    move-result-object v1

    iget-object v1, v1, Ld64/bc_;->B:Ld64/bb;

    invoke-static {v1, v0}, Ld89/cn;->BP(Ld64/bb;Lh9/m;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    const/4 v5, 0x4

    if-le v11, v5, :cond_15

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    :cond_15
    and-int/lit8 v1, v10, 0x6

    if-eq v1, v5, :cond_16

    const/4 v3, 0x0

    :cond_16
    invoke-virtual {v0, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v3

    new-instance v3, Ld71/dj;

    invoke-direct {v3, p0, v12}, Ld71/dj;-><init>(Ld64/bk;Ld64/dm;)V

    invoke-static {v0, v1, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    new-instance v9, Ld71/dk;

    move-object v10, p0

    move-object v11, v4

    move-object p0, p1

    move-object/from16 p1, p5

    move-object/from16 p2, v13

    move-object v13, v7

    invoke-direct/range {v9 .. v17}, Ld71/dk;-><init>(Ld64/bk;Ld64/cv;Ld64/dm;Ld64/bg;Ld69/fq;Ld64/bg;Ld64/b3;Lp69/b;)V

    const v1, 0x417a4c64

    invoke-static {v1, v9, v0}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object p3

    new-instance v1, Lh14/d9;

    move-object v12, v3

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 p0, 0x0

    const/4 p1, 0x0

    const/16 p2, 0x1

    const p4, 0x1f67e

    invoke-direct/range {v1 .. v18}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v0, v6}, Lh9/bf;->Z(Z)V

    return-object v1

    :cond_17
    new-instance v1, Lh14/fx;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v6}, Lh9/bf;->Z(Z)V

    return-object v1
.end method

.method public static final K(Ld69/fq;Ld69/g1;Lp69/g;Lp69/b;Ljava/lang/String;Lh9/m;I)Lh14/d9;
    .locals 11

    and-int/lit8 v0, p6, 0x10

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    iget-object v1, p0, Ld69/fq;->B1:Ld64/dm;

    invoke-static/range {p5 .. p5}, Lk55/p;->B(Lh9/m;)Lp80/n;

    move-result-object v10

    iget-object v0, v1, Ld64/dm;->M:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld64/d2;

    instance-of v2, v0, Ld64/cx;

    if-eqz v2, :cond_1

    check-cast v0, Ld64/cx;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const/4 v2, 0x0

    if-eqz v0, :cond_2

    iget-object v0, v0, Ld64/cx;->B:Ld64/cv;

    if-eqz v0, :cond_2

    iget v2, v0, Ld64/cv;->K4:I

    :cond_2
    const/4 v7, 0x0

    if-lez v2, :cond_3

    move-object/from16 v0, p5

    check-cast v0, Lh9/bf;

    const v3, -0x76855c4

    invoke-virtual {v0, v3}, Lh9/bf;->CD(I)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const v3, 0x7f1400f3

    invoke-static {v3, v2, v0}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object p6

    invoke-virtual {v0, v7}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_3
    move-object/from16 v0, p5

    check-cast v0, Lh9/bf;

    const v2, -0x7684cf9

    const v3, 0x7f1400c9

    invoke-static {v0, v2, v3, v0, v7}, Ld37/b5;->Q(Lh9/bf;IILh9/bf;Z)Ljava/lang/String;

    move-result-object p6

    :goto_1
    new-instance v6, Lg82/n;

    new-instance v0, Ld37/jf;

    move-object v2, p0

    move-object v3, p1

    move-object v4, p3

    const/16 v5, 0xa

    invoke-direct/range {v0 .. v5}, Ld37/jf;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-direct {v6, v0, v7}, Lg82/n;-><init>(Lp69/j;Lp69/k;)V

    new-instance v0, Lh14/d9;

    new-instance v7, Ld55/g0;

    move-object v8, v1

    move-object v9, p0

    move-object p0, p2

    move-object p2, p3

    move-object p3, p4

    const/4 p4, 0x1

    invoke-direct/range {v7 .. v15}, Ld55/g0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/b;Ljava/lang/Object;B)V

    move-object/from16 v1, p5

    const v2, -0x21eea8a2

    invoke-static {v2, v7, v1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object p5

    move-object/from16 v1, p6

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 p0, 0x0

    const/4 p1, 0x0

    const/4 p2, 0x0

    const/4 p3, 0x0

    const p6, 0x1ff5e

    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    return-object v0
.end method

.method public static final L(ZLh9/m;)Z
    .locals 4

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    move-object v3, p1

    check-cast v3, Lh9/bf;

    const v0, 0x49624361

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    invoke-static {v3}, Lk67/bc_;->B7(Lh9/m;)Lh9/cj;

    move-result-object v0

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {v3, v1}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    move-object v0, p1

    check-cast v0, Lh9/bf;

    const v2, -0x1d19d26c

    invoke-virtual {v0, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v0, v1}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    :goto_0
    check-cast p1, Lh9/bf;

    if-eqz v0, :cond_1

    const v0, 0x4962488d

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    invoke-static {p1}, Lk67/bc_;->P(Lh9/m;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p1, v1}, Lh9/bf;->Z(Z)V

    return v0

    :cond_1
    const v0, -0x1d193218

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p1, v1}, Lh9/bf;->Z(Z)V

    return v1
.end method

.method public static final M(Ld69/fq;Ld64/f9;Lh9/m;I)Ld64/b3;
    .locals 9

    iget-object v0, p1, Ld64/f9;->B:Ljava/lang/String;

    const-string v1, "artifact-new-comment-"

    invoke-static {v1, v0}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    and-int/lit8 v0, p3, 0xe

    xor-int/lit8 v4, v0, 0x6

    const/4 v8, 0x4

    if-le v4, v8, :cond_0

    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p3, 0x6

    const/4 v1, 0x0

    if-ne v0, v8, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    new-instance v0, Ld54/z7;

    const/4 v2, 0x2

    invoke-direct {v0, p0, v2}, Ld54/z7;-><init>(Ljava/lang/Object;B)V

    invoke-static {p2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    const/4 v7, 0x0

    invoke-static {v3, v0, p2, v7}, Ll01/b;->C(Ljava/lang/String;Lp69/g;Lh9/m;I)V

    sget-object v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactNewComment;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactNewComment;

    const/4 v1, 0x6

    invoke-static {v0, v7, p2, v1, v2}, Li36/bj;->D(Lg32/j;Lp69/b;Lh9/m;II)V

    iget-object v0, p0, Ld69/fq;->B1:Ld64/dm;

    invoke-virtual {v0}, Ld64/dm;->H()Ld64/c;

    move-result-object v0

    iget-object v0, v0, Ld64/c;->D:Ld64/c7;

    invoke-virtual {v0}, Ld64/c7;->B38()Z

    move-result v0

    move-object v3, p2

    if-eqz v0, :cond_7

    iget-object v0, p0, Ld69/fq;->R:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v0

    if-lez v0, :cond_3

    invoke-virtual {p0}, Ld69/fq;->K()Ld64/df;

    move-result-object v0

    if-nez v0, :cond_7

    :cond_3
    check-cast v3, Lh9/bf;

    const v0, -0x4f1346e6

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    iget-object v5, p0, Ld69/fq;->B1:Ld64/dm;

    if-le v4, v8, :cond_4

    invoke-virtual {v3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    and-int/lit8 v0, p3, 0x6

    const/4 v1, 0x0

    if-ne v0, v8, :cond_6

    :cond_5
    const/4 v1, 0x1

    :cond_6
    new-instance v0, Ld71/dv;

    invoke-direct {v0, p0}, Ld71/dv;-><init>(Ld69/fq;)V

    invoke-static {p2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p2, v5, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_0
    invoke-virtual {v3, v7}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_7
    check-cast v3, Lh9/bf;

    const v0, 0x6cab311d

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    if-le v4, v8, :cond_8

    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    :cond_8
    and-int/lit8 v0, p3, 0x6

    const/4 v1, 0x0

    if-ne v0, v8, :cond_a

    :cond_9
    const/4 v1, 0x1

    :cond_a
    new-instance v0, Ld69/fl;

    invoke-direct {v0, p0, v8}, Ld69/fl;-><init>(Ld69/fq;B)V

    invoke-static {p2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    and-int/lit8 v0, p3, 0x70

    xor-int/lit8 v5, v0, 0x30

    const/16 v2, 0x20

    if-le v5, v2, :cond_b

    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    :cond_b
    and-int/lit8 v0, p3, 0x30

    const/4 v1, 0x0

    if-ne v0, v2, :cond_d

    :cond_c
    const/4 v1, 0x1

    :cond_d
    new-instance v0, Ld71/dl;

    invoke-direct {v0, p1, v7}, Ld71/dl;-><init>(Ld64/f9;B)V

    invoke-static {p2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    if-le v4, v8, :cond_e

    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    :cond_e
    and-int/lit8 v0, p3, 0x6

    const/4 v4, 0x0

    if-ne v0, v8, :cond_10

    :cond_f
    const/4 v4, 0x1

    :cond_10
    if-le v5, v2, :cond_11

    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    :cond_11
    and-int/lit8 v0, p3, 0x30

    const/4 v1, 0x0

    if-ne v0, v2, :cond_13

    :cond_12
    const/4 v1, 0x1

    :cond_13
    or-int/2addr v1, v4

    new-instance v0, Ld71/dg;

    const/4 v2, 0x1

    invoke-direct {v0, p0, p1, v2}, Ld71/dg;-><init>(Ld69/fq;Ld64/f9;B)V

    invoke-static {p2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v3, v6, v0, p2, v7}, Lc00/h;->W(Lp69/g;Lp69/b;Lp69/b;Lh9/m;I)Ld64/b3;

    move-result-object v0

    return-object v0
.end method
