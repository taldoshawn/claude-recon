.class public abstract Lcom/anthropic/claude/code/remote/bottomsheet/x;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lf16/p6;Lp69/b;Lh9/m;II)V
    .locals 8

    check-cast p2, Lh9/bf;

    const v0, 0x4c91e20a    # 7.6484688E7f

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, p1, p3, p4, v0}, Lg51/d;->G9(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v5

    invoke-static {p2, v5}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    and-int/lit8 v0, p4, 0x2

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    :cond_0
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v2, v0, :cond_1

    invoke-static {p2}, Ld37/b5;->M(Lh9/bf;)Ljava/lang/Object;

    move-result-object v2

    :cond_1
    sget-object v0, Lk51/bl;->B:Lh9/b7;

    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lk51/bk;

    invoke-static {p1, p2}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v4

    const/4 v0, 0x4

    invoke-static {v5, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {p2, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int v6, v0, v1

    new-instance v0, Lf16/c98;

    move-object v1, p0

    const/16 v5, 0x8

    invoke-direct/range {v0 .. v5}, Lf16/c98;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p2, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v2, v0, p2}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    goto :goto_0

    :cond_2
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v7, Lb61/d;

    move p2, p3

    move p3, p4

    const/16 p4, 0xb

    invoke-direct/range {v7 .. v12}, Lb61/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;IIB)V

    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method

.method public static final C(Lf33/c50;Lf36/pj;Lh35/cc;Lf19/j3;Lc70/pr;Lp69/b;Lh9/m;I)V
    .locals 29

    move-object/from16 v8, p6

    check-cast v8, Lh9/bf;

    const v0, -0x2a0d797f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v4, p7

    move-object/from16 v6, p0

    invoke-static {v8, v6, v4, v4}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v12, p2

    invoke-static {v8, v12, v4, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p3

    invoke-static {v8, v5, v4, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    and-int/lit16 v0, v4, 0x6000

    if-nez v0, :cond_1

    invoke-virtual/range {p4 .. p4}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_0

    const/16 v1, 0x4000

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    move-object/from16 v9, p5

    invoke-static {v8, v9, v4, v3}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v10

    invoke-static {v8, v10}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_9

    iget-object v11, v6, Lf33/c50;->B:Lj10/b;

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;

    invoke-direct {v0, v11}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;-><init>(Lj10/b;)V

    shr-int/lit8 v1, v10, 0xc

    and-int/lit8 v1, v1, 0x70

    or-int/lit8 v1, v1, 0x8

    const/4 v7, 0x0

    invoke-static {v0, v9, v8, v1, v7}, Li36/bj;->D(Lg32/j;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    sget-object v4, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_2

    if-ne v9, v4, :cond_3

    :cond_2
    new-instance v9, Lf36/bn;

    invoke-direct {v9}, Lf36/bn;-><init>()V

    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v9, Lf36/bn;

    and-int/lit16 v0, v10, 0x380

    const/16 v1, 0x100

    if-eq v0, v1, :cond_4

    and-int/lit16 v0, v10, 0x200

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_6

    if-ne v3, v4, :cond_7

    :cond_6
    new-instance v3, Lf36/bj;

    invoke-direct {v3, v12}, Lf36/bj;-><init>(Lh35/cc;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v3, Lf36/bj;

    iget-object v13, v6, Lf33/c50;->C:Ljava/lang/String;

    invoke-virtual {v11}, Lj10/b;->getFileName()Ljava/lang/String;

    move-result-object v14

    iget-object v0, v9, Lf36/bn;->B:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_8

    sget-object v15, Lc70/pt;->CM:Lc70/pt;

    goto :goto_0

    :cond_8
    sget-object v15, Lc70/pt;->CJ:Lc70/pt;

    :goto_0
    const/16 v0, 0x800

    invoke-static {v10, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf19/hv;

    const/4 v2, 0x1

    invoke-direct {v1, v5, v2}, Lf19/hv;-><init>(Lf19/j3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/j;

    shr-int/lit8 v12, v10, 0x3

    and-int/lit16 v0, v12, 0x1c00

    const v24, 0x8000

    or-int v24, v0, v24

    move-object/from16 v16, p4

    move-object/from16 v17, v3

    move-object/from16 v23, v8

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x3c0

    invoke-static/range {v13 .. v25}, Lf36/rh;->D6(Ljava/lang/String;Ljava/lang/String;Lc70/pt;Lc70/pr;Lf36/bl;Lp69/j;Lh34/fx;Lg21/k;Lg36/r;Lg66/bg;Lh9/m;II)Lf36/bp;

    move-result-object v0

    iget-object v1, v0, Lf36/bp;->C:Lp69/b;

    invoke-static {v1, v8, v7}, Lh34/h2;->B(Lp69/b;Lh9/m;I)Lp69/b;

    move-result-object v4

    iget-object v3, v0, Lf36/bp;->B:Lh35/c2;

    iget-object v5, v0, Lf36/bp;->D:Lh35/c1;

    iget-object v6, v0, Lf36/bp;->F:Lh35/c1;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf19/b8;

    invoke-direct {v1, v9, v2}, Lf19/b8;-><init>(Lf36/bn;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    and-int/lit8 v9, v10, 0x70

    and-int/lit16 v0, v12, 0x380

    or-int/2addr v9, v0

    move-object v0, v11

    move-object/from16 v1, p1

    move-object/from16 v2, p3

    invoke-static/range {v0 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/x;->D(Lj10/b;Lf36/pj;Lf19/j3;Lh35/c2;Lp69/b;Lh35/c1;Lh35/c1;Lp69/g;Lh9/m;I)V

    goto :goto_1

    :cond_9
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_a

    new-instance v26, Lf04/fr;

    move/from16 v28, p7

    const/16 v27, 0xe

    invoke-direct/range {v26 .. v34}, Lf04/fr;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v26

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_a
    return-void
.end method

.method public static final D(Lj10/b;Lf36/pj;Lf19/j3;Lh35/c2;Lp69/b;Lh35/c1;Lh35/c1;Lp69/g;Lh9/m;I)V
    .locals 22

    move-object/from16 v8, p8

    check-cast v8, Lh9/bf;

    const v0, 0x47fd5de9

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p9

    move-object/from16 v4, p0

    invoke-static {v8, v4, v3, v3}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p1

    invoke-static {v8, v5, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p2

    invoke-static {v8, v6, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->DB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v9

    invoke-static {v8, v9}, Lg51/d;->JB(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual/range {p0 .. p0}, Lj10/b;->getFileName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {p1 .. p1}, Lf36/pj;->B()Lf36/nd;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lf36/jx;->CT(Lf36/nd;)Ljava/lang/String;

    move-result-object v1

    :cond_0
    const/4 v7, 0x0

    if-nez v1, :cond_1

    const v0, -0x7a63848e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/4 v12, 0x0

    goto :goto_0

    :cond_1
    const v0, -0x7a63848d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v2, Ld52/w;

    const/4 v3, 0x2

    invoke-direct {v2, v1, v3}, Ld52/w;-><init>(Ljava/lang/String;B)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    const/16 v0, 0x100

    invoke-static {v9, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf19/j0;

    invoke-direct {v1, v6, v7}, Lf19/j0;-><init>(Lf19/j3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    new-instance v12, Lh35/b8;

    invoke-direct {v12, v3, v0}, Lh35/b8;-><init>(Lp69/b;Lp69/g;)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_0
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x20

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf19/bg;

    const/16 v2, 0x19

    invoke-direct {v1, v4, v5, v2}, Lf19/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lp69/b;

    new-instance v13, Lf19/hz;

    const/4 v0, 0x1

    invoke-direct {v13, v4, v0}, Lf19/hz;-><init>(Ljava/lang/Object;B)V

    new-instance v0, Lf13/c2;

    move-object/from16 v1, p6

    move-object/from16 v2, p4

    move-object v3, v4

    move-object/from16 v4, p7

    move-object/from16 v6, p3

    const/4 v7, 0x3

    invoke-direct/range {v0 .. v7}, Lf13/c2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x3fe0f4f2

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    shr-int/lit8 v0, v9, 0x6

    and-int/lit8 v0, v0, 0xe

    const/high16 v1, 0x6000000

    or-int/2addr v0, v1

    shl-int/lit8 v1, v9, 0x6

    const/high16 v2, 0x70000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0x380000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0x1c00000

    and-int/2addr v1, v2

    or-int v19, v0, v1

    move-object/from16 v9, p2

    move-object v14, v6

    move-object/from16 v15, p4

    move-object/from16 v16, p5

    move-object/from16 v18, v8

    const/16 v20, 0x0

    invoke-static/range {v9 .. v20}, Lcom/anthropic/claude/code/remote/bottomsheet/x;->J(Lf19/j3;Ljava/lang/String;Lp69/b;Lh35/b8;Lp69/j;Lh35/c2;Lp69/b;Lh35/c1;Li9/d;Lh9/m;II)V

    goto :goto_1

    :cond_2
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v21, Ld55/m7;

    move/from16 p8, p9

    invoke-direct/range {v21 .. v30}, Ld55/m7;-><init>(Lj10/b;Lf36/pj;Lf19/j3;Lh35/c2;Lp69/b;Lh35/c1;Lh35/c1;Lp69/g;I)V

    move-object/from16 v1, v21

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method

.method public static final F(Lf33/c51;Lf36/nd;Lf36/pj;Lf19/j3;Lh9/m;I)V
    .locals 7

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x194db243

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p4, p0, p5, p5}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p4, p1, p5, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p4, p2, p5, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p4, p3, p5, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p4, v0}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    new-instance v0, Lf19/q;

    .line 32
    .line 33
    move-object v1, p0

    .line 34
    move-object v2, p3

    .line 35
    move-object v3, p1

    .line 36
    move-object v4, p2

    .line 37
    const/4 v5, 0x6

    .line 38
    invoke-direct/range {v0 .. v5}, Lf19/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 39
    .line 40
    .line 41
    const v1, 0x48f3b728    # 499129.25f

    .line 42
    .line 43
    .line 44
    invoke-static {v1, v0, p4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const/4 v1, 0x0

    .line 49
    const/16 v2, 0x30

    .line 50
    .line 51
    const/4 v3, 0x1

    .line 52
    invoke-static {v1, v0, p4, v2, v3}, Lj77/cc;->D(ZLp69/j;Lh9/m;II)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 57
    .line 58
    .line 59
    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    new-instance v6, Lf19/d4;

    .line 66
    .line 67
    move p4, p5

    .line 68
    const/4 p5, 0x6

    .line 69
    invoke-direct/range {v6 .. v12}, Lf19/d4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 70
    .line 71
    .line 72
    iput-object v6, v0, Lh9/ct;->F:Lp69/j;

    .line 73
    .line 74
    :cond_1
    return-void
.end method

.method public static final G(Lf33/c51;Lf36/pj;Lf19/j3;Lh9/m;I)V
    .locals 7

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x75106746

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p0, p4, p4}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p3, p1, p4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p3, p2, p4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-static {p3, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Lf33/c51;->B:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v1, p0, Lf33/c51;->C:Ljava/lang/String;

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-static {v0, v1, p3, v2}, Lf07/bb;->CP(Ljava/lang/String;Ljava/lang/String;Lh9/m;I)Lh9/c6;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lf36/nd;

    .line 41
    .line 42
    and-int/lit8 v0, v3, 0xe

    .line 43
    .line 44
    shl-int/lit8 v2, v3, 0x3

    .line 45
    .line 46
    and-int/lit16 v3, v2, 0x380

    .line 47
    .line 48
    or-int/2addr v0, v3

    .line 49
    and-int/lit16 v5, v2, 0x1c00

    .line 50
    .line 51
    or-int/2addr v5, v0

    .line 52
    move-object v0, p0

    .line 53
    move-object v2, p1

    .line 54
    move-object v3, p2

    .line 55
    move-object v4, p3

    .line 56
    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/code/remote/bottomsheet/x;->F(Lf33/c51;Lf36/nd;Lf36/pj;Lf19/j3;Lh9/m;I)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 61
    .line 62
    .line 63
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    new-instance v6, Lf19/c0;

    .line 70
    .line 71
    move p3, p4

    .line 72
    const/16 p4, 0xa

    .line 73
    .line 74
    invoke-direct/range {v6 .. v11}, Lf19/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 75
    .line 76
    .line 77
    iput-object v6, v0, Lh9/ct;->F:Lp69/j;

    .line 78
    .line 79
    :cond_1
    return-void
.end method

.method public static final H(Lf16/p6;Lp69/b;Lh9/m;I)V
    .locals 32

    move-object/from16 v8, p2

    check-cast v8, Lh9/bf;

    const v0, -0x4a79da65

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v11, p0

    move/from16 v12, p3

    invoke-static {v8, v11, v12, v12}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p1

    invoke-static {v8, v14, v12, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v13

    invoke-static {v8, v13}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v10, v11, Lf16/p6;->B83:Lb01/c;

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->ZB()Z

    move-result v0

    const/4 v4, 0x4

    if-nez v0, :cond_0

    const v0, 0x6c935335

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v13, v4}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/cn4;

    const/16 v2, 0x10

    invoke-direct {v1, v11, v2}, Lf16/cn4;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v11, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_0
    const/4 v7, 0x0

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_0
    const v0, 0x25d8dd67

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    invoke-virtual {v10}, Lb01/c;->B7()Lf33/c52;

    move-result-object v9

    if-nez v9, :cond_1

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v4, Lf16/d;

    const/16 v0, 0x8

    invoke-direct {v4, v11, v14, v12, v0}, Lf16/d;-><init>(Lf16/p6;Lp69/b;IB)V

    :goto_2
    iput-object v4, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_1
    iget-object v0, v11, Lf16/p6;->B79:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v31

    check-cast v31, Lf16/mh;

    if-nez v31, :cond_2

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v4, Lf16/d;

    const/16 v0, 0x9

    invoke-direct {v4, v11, v14, v12, v0}, Lf16/d;-><init>(Lf16/p6;Lp69/b;IB)V

    goto :goto_2

    :cond_2
    invoke-virtual/range {p0 .. p0}, Lf16/p6;->WQ()Z

    move-result v0

    if-nez v0, :cond_3

    const v0, 0x25db0388

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf19/d8;

    const/4 v2, 0x1

    invoke-direct {v1, v10, v2}, Lf19/d8;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v9, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v4, Lf16/d;

    const/16 v0, 0xa

    invoke-direct {v4, v11, v14, v12, v0}, Lf16/d;-><init>(Lf16/p6;Lp69/b;IB)V

    goto :goto_2

    :cond_3
    const v0, 0x25dce047

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    sget-object v0, Lh14/h8;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v27

    invoke-interface/range {v27 .. v27}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    const/4 v3, 0x1

    if-nez v0, :cond_4

    const/4 v3, 0x0

    :cond_4
    instance-of v0, v9, Lf33/c51;

    if-eqz v0, :cond_5

    if-nez v3, :cond_5

    iget-object v0, v10, Lb01/c;->CK:Ljava/lang/Object;

    check-cast v0, Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf33/c52;

    invoke-static {v0, v9}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    const v0, 0x25e472de

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf19/j1;

    invoke-direct {v1, v10, v9, v7}, Lf19/j1;-><init>(Lb01/c;Lf33/c52;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v9, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v4, Lf16/d;

    const/16 v0, 0xb

    invoke-direct {v4, v11, v14, v12, v0}, Lf16/d;-><init>(Lf16/p6;Lp69/b;IB)V

    goto/16 :goto_2

    :cond_5
    const v0, 0x25e584e7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    if-nez v3, :cond_6

    const v0, 0x6c93e15d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v13, 0xe

    const/4 v1, 0x2

    invoke-static {v11, v7, v8, v0, v1}, Lcom/anthropic/claude/code/remote/bottomsheet/x;->B(Lf16/p6;Lp69/b;Lh9/m;II)V

    :goto_3
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_6
    const v0, 0x25e8c9e7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_3

    :goto_4
    const v0, 0x6c9400d9

    invoke-virtual {v8, v0, v9}, Lh9/bf;->C8(ILjava/lang/Object;)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    sget-object v3, Lh9/l;->B:Lh9/bs;

    if-ne v15, v3, :cond_7

    new-instance v15, Lf36/np;

    invoke-direct {v15}, Lf36/np;-><init>()V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v15, Lf36/np;

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->BD3()Z

    move-result v30

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v29

    move-object/from16 v0, v29

    if-ne v0, v3, :cond_8

    invoke-static {v8}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v29

    :cond_8
    check-cast v29, Lh0/jh;

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->ZB()Z

    move-result v0

    if-eqz v0, :cond_9

    const v0, 0x6c942332

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v13, v4}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf19/j2;

    move-object/from16 v2, v29

    invoke-direct {v1, v11, v2, v7}, Lf19/j2;-><init>(Lf16/p6;Lh0/jh;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v2, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_5
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_9
    const v0, 0x25f201c7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_5

    :goto_6
    new-instance v1, Lh35/bg;

    invoke-interface {v9}, Lf33/c52;->D()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v9}, Lf33/c52;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Lh35/bg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v2, Lh35/g;

    sget-object v0, Lf19/j4;->CH:Lf19/j4;

    invoke-direct {v2, v0, v7, v7}, Lh35/g;-><init>(Ll07/f;Lp69/b;Lp69/b;)V

    invoke-static {v13, v4}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v16, Lf19/cl;

    const-string v20, ""

    const-string v21, "f5efb5bcbb1e"

    move-object/from16 v18, p0

    const/16 v17, 0x1

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x9

    invoke-direct/range {v16 .. v23}, Lf19/cl;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    move-object/from16 v3, v16

    invoke-static {v8, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp70/m;

    check-cast v4, Lp69/g;

    new-instance v0, Lh35/bn;

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x74

    invoke-direct/range {v0 .. v6}, Lh35/bn;-><init>(Lh35/bg;Lh35/g;Lp69/b;Lp69/g;Lh35/c3;I)V

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Lf19/gv;

    const/4 v3, 0x3

    invoke-direct {v2, v10, v9, v15, v3}, Lf19/gv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lp69/b;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Lf19/hx;

    const/4 v3, 0x1

    invoke-direct {v2, v10, v9, v3}, Lf19/hx;-><init>(Lb01/c;Lf33/c52;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v25

    check-cast v25, Lp69/b;

    const/4 v1, 0x4

    invoke-static {v13, v1}, Lg51/r;->D(II)Z

    move-result v1

    new-instance v16, Lf19/cl;

    const-string v20, ""

    const-string v21, "236b3584e754"

    const/16 v23, 0xa

    invoke-direct/range {v16 .. v23}, Lf19/cl;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    move-object/from16 v2, v16

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Lp70/m;

    check-cast v26, Lp69/g;

    new-instance v1, Lf19/q;

    move-object v2, v11

    move-object/from16 v3, v27

    move-object v4, v10

    move-object v5, v14

    const/4 v6, 0x7

    invoke-direct/range {v1 .. v6}, Lf19/q;-><init>(Ljava/lang/Object;Lh9/c6;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v3, -0x17d8dc64

    invoke-static {v3, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v27

    new-instance v1, Lf16/cs1;

    const/16 v3, 0xe

    invoke-direct {v1, v9, v10, v3}, Lf16/cs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v3, -0x55da7463

    invoke-static {v3, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    new-instance v21, Lf19/j3;

    move-object/from16 v22, v0

    move-object/from16 v23, v29

    move-object/from16 v29, v15

    invoke-direct/range {v21 .. v30}, Lf19/j3;-><init>(Lh35/bn;Lh0/jh;Lp69/b;Lp69/b;Lp69/g;Li9/d;Li9/d;Lf36/np;Z)V

    new-instance v0, Lf16/st;

    move-object v1, v9

    move-object v3, v10

    move-object/from16 v4, v31

    move-object/from16 v5, v21

    const/16 v6, 0xa

    invoke-direct/range {v0 .. v6}, Lf16/st;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x44c025f0

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v1, 0x180

    invoke-static {v7, v7, v0, v8, v1}, Lf44/ll;->W(Lf44/dv;Lg56/bg;Lp69/j;Lh9/m;I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_7

    :cond_a
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_7
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v4, Lf16/d;

    const/4 v0, 0x7

    invoke-direct {v4, v11, v14, v12, v0}, Lf16/d;-><init>(Lf16/p6;Lp69/b;IB)V

    goto/16 :goto_2

    :cond_b
    return-void
.end method

.method public static final J(Lf19/j3;Ljava/lang/String;Lp69/b;Lh35/b8;Lp69/j;Lh35/c2;Lp69/b;Lh35/c1;Li9/d;Lh9/m;II)V
    .locals 32

    move-object/from16 v7, p9

    check-cast v7, Lh9/bf;

    const v0, -0x513afc10

    invoke-virtual {v7, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p10

    move-object/from16 v4, p0

    invoke-static {v7, v4, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v7, v1, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v7, v1, v3, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v7, v1, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v7, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    move/from16 v6, p11

    invoke-static {v7, v1, v3, v6, v0}, Lg51/d;->D5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v7, v1, v3, v6, v0}, Lg51/d;->GS(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v7, v1, v3, v6, v0}, Lg51/d;->F4(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v5, p8

    invoke-static {v7, v5, v3, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v7, v3}, Lg51/d;->J7(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_3

    and-int/lit8 v0, p11, 0x20

    if-eqz v0, :cond_0

    const/16 p5, 0x0

    :cond_0
    and-int/lit8 v0, p11, 0x40

    if-eqz v0, :cond_1

    const/16 p6, 0x0

    :cond_1
    and-int/lit16 v0, v6, 0x80

    if-eqz v0, :cond_2

    const/16 p7, 0x0

    :cond_2
    iget-object v9, v4, Lf19/j3;->B:Lh35/bn;

    iget-object v11, v4, Lf19/j3;->D:Lp69/b;

    iget-object v12, v4, Lf19/j3;->C:Lh0/jh;

    iget-object v0, v4, Lf19/j3;->K:Lf36/np;

    invoke-virtual {v0}, Lf36/np;->B()Z

    move-result v19

    iget-object v0, v4, Lf19/j3;->F:Lp69/b;

    move-object/from16 v20, v0

    new-instance v0, Lf19/fs;

    const/16 v1, 0x9

    invoke-direct {v0, v4, v5, v1}, Lf19/fs;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x7a2780c2

    invoke-static {v1, v0, v7}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v26

    shr-int/lit8 v0, v3, 0x3

    and-int/lit8 v0, v0, 0xe

    and-int/lit16 v1, v3, 0x380

    or-int/2addr v0, v1

    shl-int/lit8 v1, v3, 0xc

    const/high16 v2, 0x1c00000

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    shl-int/lit8 v1, v3, 0x9

    const/high16 v2, 0xe000000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0x70000000

    and-int/2addr v1, v2

    or-int v28, v0, v1

    shr-int/lit8 v0, v3, 0x15

    and-int/lit8 v0, v0, 0xe

    const/high16 v1, 0x6000000

    or-int/2addr v0, v1

    shl-int/lit8 v1, v3, 0x3

    const/high16 v2, 0x70000

    and-int/2addr v1, v2

    or-int v29, v0, v1

    move-object/from16 v8, p1

    move-object/from16 v10, p2

    move-object/from16 v15, p3

    move-object/from16 v16, p5

    move-object/from16 v17, p6

    move-object/from16 v18, p7

    move-object/from16 v23, p4

    move-object/from16 v27, v7

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const v30, 0x36060

    invoke-static/range {v8 .. v30}, Lh35/b7;->F(Ljava/lang/String;Lh35/bn;Lp69/b;Lp69/b;Lh0/jh;Lj6/w;Ljava/lang/String;Lh35/b8;Lh35/c2;Lp69/b;Lh35/c1;ZLp69/b;ZLp69/k;Lp69/j;ZLh35/br;Li9/d;Lh9/m;III)V

    goto :goto_0

    :cond_3
    invoke-virtual {v7}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v7}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v31, Ld71/p9;

    move/from16 p9, p10

    move/from16 p10, p11

    invoke-direct/range {v31 .. v42}, Ld71/p9;-><init>(Lf19/j3;Ljava/lang/String;Lp69/b;Lh35/b8;Lp69/j;Lh35/c2;Lp69/b;Lh35/c1;Li9/d;II)V

    move-object/from16 v1, v31

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4
    return-void
.end method
