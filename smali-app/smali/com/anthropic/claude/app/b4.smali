.class public abstract Lcom/anthropic/claude/app/b4;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lp93/p;Lp93/p;Lp92/p;Lj29/c;Lp69/j;Lh9/m;I)V
    .locals 25

    move-object/from16 v8, p9

    move-object/from16 v10, p7

    check-cast v8, Lh9/bf;

    const v0, -0x1d33429c

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p10, 0x6

    move/from16 v7, p10

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v7, 0x2

    if-eqz v0, :cond_0

    const/4 v7, 0x4

    :cond_0
    or-int v7, v7, p10

    :cond_1
    and-int/lit8 v0, p10, 0x30

    if-nez v0, :cond_3

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v7, v1

    :cond_3
    move/from16 v3, p10

    and-int/lit16 v0, v3, 0x180

    move-object/from16 v15, p2

    if-nez v0, :cond_5

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v7, v1

    :cond_5
    and-int/lit16 v0, v3, 0xc00

    if-nez v0, :cond_7

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_6

    const/16 v1, 0x800

    :cond_6
    or-int/2addr v7, v1

    :cond_7
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_a

    const v0, 0x8000

    and-int/2addr v0, v3

    move-object/from16 v11, p4

    if-nez v0, :cond_8

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_8
    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x2000

    if-eqz v0, :cond_9

    const/16 v1, 0x4000

    :cond_9
    or-int/2addr v7, v1

    :cond_a
    const/high16 v0, 0x30000

    and-int/2addr v0, v3

    if-nez v0, :cond_b

    const/high16 v0, 0x10000

    or-int/2addr v7, v0

    :cond_b
    const/high16 v0, 0x180000

    and-int/2addr v0, v3

    if-nez v0, :cond_c

    const/high16 v0, 0x80000

    or-int/2addr v7, v0

    :cond_c
    const/high16 v0, 0xc00000

    and-int/2addr v0, v3

    if-nez v0, :cond_d

    const/high16 v0, 0x400000

    or-int/2addr v7, v0

    :cond_d
    const/high16 v22, 0x6000000

    and-int v0, p10, v22

    move-object/from16 v12, p8

    if-nez v0, :cond_10

    const/high16 v0, 0x8000000

    and-int/2addr v0, v3

    if-nez v0, :cond_e

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_e
    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/high16 v1, 0x2000000

    if-eqz v0, :cond_f

    const/high16 v1, 0x4000000

    :cond_f
    or-int/2addr v7, v1

    :cond_10
    const v0, 0x2492493

    and-int/2addr v0, v7

    const/4 v1, 0x0

    const v2, 0x2492492

    if-eq v0, v2, :cond_11

    const/4 v1, 0x1

    :cond_11
    and-int/lit8 v0, v7, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_33

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p10, 0x1

    sget-object v9, Lh9/l;->B:Lh9/bs;

    const/4 v14, 0x0

    const v16, -0x1ff0001

    if-eqz v0, :cond_12

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_12

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int v7, v7, v16

    goto/16 :goto_4

    :cond_12
    const-class v0, Lg56/b9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/b9;

    iget-object v0, v0, Lg56/b9;->R:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    const-class v0, Lj29/bh;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lj29/bh;

    invoke-virtual {v8, v4}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_13

    if-ne v3, v9, :cond_14

    :cond_13
    new-instance v3, Lb7/b1;

    const/16 v0, 0x13

    invoke-direct {v3, v4, v10, v0}, Lb7/b1;-><init>(ZLjava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_14
    check-cast v3, Lp69/g;

    move-object v0, v10

    move-object v4, v8

    const/4 v2, 0x0

    const/16 v5, 0x8

    invoke-static/range {v0 .. v5}, Lh47/d;->P(Ljava/lang/Object;Ljava/lang/Object;Lz9/b4;Lp69/g;Lh9/m;I)V

    iget-object v0, v10, Lj29/bh;->F:Lj61/b;

    iget-object v0, v0, Lj61/b;->J:Lp93/cd;

    move-object/from16 p5, v0

    new-instance v0, Ld37/gd;

    const-class v2, Le59/j;

    invoke-static {v2, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v1

    const-string v3, "byAnyAccountInThisRunOrTheOneRestored"

    const-string v4, "getByAnyAccountInThisRunOrTheOneRestored()Z"

    const/4 v5, 0x0

    const/4 v6, 0x2

    invoke-direct/range {v0 .. v6}, Ld37/gd;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    const v1, 0x18ecfc0b

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const-class v1, Lj29/b6;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lj29/b6;

    sget-object v1, Lb7/s;->B:Lh9/b0;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/app/Activity;

    if-nez v11, :cond_15

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    const/16 p6, 0x0

    goto/16 :goto_3

    :cond_15
    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_16

    if-ne v3, v9, :cond_17

    :cond_16
    new-instance v3, Lj29/bb;

    invoke-direct {v3, v10, v11, v14}, Lj29/bb;-><init>(Lj29/b6;Landroid/app/Activity;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_17
    check-cast v3, Lp69/g;

    invoke-static {v11, v10, v3, v8}, Lh9/j;->H(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p6

    move-object/from16 v1, p6

    if-ne v1, v9, :cond_18

    const/4 v1, 0x6

    invoke-static {v14, v14, v14, v1}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object p6

    move-object/from16 v1, p6

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_18
    check-cast p6, Lp92/p;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    move-object/from16 v2, p6

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v1, :cond_19

    if-ne v13, v9, :cond_1a

    :cond_19
    new-instance v13, Lg63/d;

    move-object v1, v13

    move-object v2, v10

    move-object/from16 v3, p6

    const/4 v4, 0x0

    const/16 v6, 0x15

    invoke-direct/range {v1 .. v6}, Lg63/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLp58/f;B)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1a
    check-cast v13, Lp69/j;

    invoke-static {v8, v10, v13}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    const-class v1, Lg66/bg;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg66/bg;

    invoke-virtual {v1}, Lg66/bg;->K()Z

    move-result v1

    if-eqz v1, :cond_1f

    const v1, -0x5dcf062a

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_1b

    if-ne v3, v9, :cond_1c

    :cond_1b
    new-instance v3, Lj29/bb;

    const/4 v1, 0x1

    invoke-direct {v3, v10, v11, v1}, Lj29/bb;-><init>(Lj29/b6;Landroid/app/Activity;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1c
    check-cast v3, Lp69/g;

    invoke-static {v11, v10, v3, v8}, Lh9/j;->H(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    sget-object v1, Lm4/cm;->X:Lh9/b0;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lm4/dt;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    move-object/from16 v3, p6

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v1, :cond_1d

    if-ne v11, v9, :cond_1e

    :cond_1d
    new-instance v11, Li97/w7;

    move-object v1, v10

    move-object v3, v0

    move-object v0, v11

    move-object/from16 v4, p6

    const/16 v5, 0x10

    invoke-direct/range {v0 .. v5}, Li97/w7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1e
    check-cast v11, Lp69/j;

    invoke-static {v10, v2, v11, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_1f
    const v0, -0x5dc2cf29

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    :goto_2
    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    :goto_3
    invoke-static {v8}, Lj29/q;->C(Lh9/m;)Lj29/c;

    move-result-object v10

    and-int v7, v7, v16

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B0()V

    move-object/from16 v0, p1

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v2

    invoke-static {v15, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v4

    move-object/from16 v0, p3

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v6

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_20

    if-ne v3, v9, :cond_21

    :cond_20
    new-instance v3, Ld37/r;

    const/4 v0, 0x6

    invoke-direct {v3, v2, v0}, Ld37/r;-><init>(Lh9/c6;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_21
    check-cast v3, Lp69/b;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v5, v0

    const/high16 v1, 0xe000000

    and-int/2addr v1, v7

    xor-int v23, v1, v22

    move/from16 v0, v23

    const/high16 v1, 0x4000000

    if-le v0, v1, :cond_22

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_23

    :cond_22
    and-int v0, v7, v22

    const/4 v11, 0x0

    if-ne v0, v1, :cond_24

    :cond_23
    const/4 v11, 0x1

    :cond_24
    or-int/2addr v11, v5

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v11, :cond_25

    if-ne v5, v9, :cond_26

    :cond_25
    new-instance v5, Lcom/anthropic/claude/app/x;

    invoke-direct {v5, v10, v4, v12}, Lcom/anthropic/claude/app/x;-><init>(Lj29/c;Lh9/c6;Lp69/j;)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_26
    check-cast v5, Lp69/j;

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_27

    if-ne v11, v9, :cond_28

    :cond_27
    new-instance v11, Lcom/anthropic/claude/app/z;

    invoke-direct {v11, v6}, Lcom/anthropic/claude/app/z;-><init>(Lh9/c6;)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_28
    check-cast v11, Lp69/j;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_29

    if-ne v13, v9, :cond_2a

    :cond_29
    new-instance v13, Lcom/anthropic/claude/app/b0;

    invoke-direct {v13, v10, v14}, Lcom/anthropic/claude/app/b0;-><init>(Lj29/c;Lp58/f;)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2a
    check-cast v13, Lp69/j;

    shl-int/lit8 v0, v7, 0x6

    and-int/lit16 v0, v0, 0x380

    move-object/from16 v14, p6

    move-object/from16 v15, p0

    move-object/from16 v16, v3

    move-object/from16 v17, v5

    move-object/from16 v18, v11

    move-object/from16 v19, v13

    move-object/from16 v13, p5

    move-object/from16 v20, v8

    move/from16 v21, v0

    invoke-static/range {v13 .. v21}, Lj29/q;->B(Lp93/p;Lp92/p;Lp69/b;Lp69/b;Lp69/j;Lp69/j;Lp69/j;Lh9/m;I)V

    const v0, 0xe000

    and-int/2addr v0, v7

    xor-int/lit16 v0, v0, 0x6000

    move-object/from16 v11, p4

    const/16 v5, 0x4000

    if-le v0, v5, :cond_2b

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2c

    :cond_2b
    and-int/lit16 v0, v7, 0x6000

    const/4 v3, 0x0

    if-ne v0, v5, :cond_2d

    :cond_2c
    const/4 v3, 0x1

    :cond_2d
    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v3

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v3, v0

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v3, v0

    move/from16 v0, v23

    if-le v0, v1, :cond_2e

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2f

    :cond_2e
    and-int v7, v7, v22

    const/4 v0, 0x0

    if-ne v7, v1, :cond_30

    :cond_2f
    const/4 v0, 0x1

    :cond_30
    or-int/2addr v0, v3

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v1, :cond_31

    if-ne v0, v9, :cond_32

    :cond_31
    new-instance v0, Lcom/anthropic/claude/app/b2;

    move-object v1, v11

    move-object v3, v10

    move-object v5, v12

    const/4 v7, 0x0

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/app/b2;-><init>(Lp93/p;Lh9/c6;Lj29/c;Lh9/c6;Lp69/j;Lh9/c6;Lp58/f;)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_32
    check-cast v0, Lp69/j;

    invoke-static {v8, v11, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_5

    :cond_33
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_5
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_34

    new-instance v24, Ld37/jh;

    move-object/from16 p7, v10

    move/from16 p9, p10

    invoke-direct/range {v24 .. v34}, Ld37/jh;-><init>(Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lp93/p;Lp93/p;Lp92/p;Lj29/c;Lp69/j;I)V

    move-object/from16 v1, v24

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_34
    return-void
.end method

.method public static C(Lj29/c;Lh9/c6;Lp69/j;Lc67/bg;)Ljava/lang/Object;
    .locals 7

    iget-object v2, p3, Lc67/bg;->CG:Ljava/lang/Object;

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p3, Lc67/bg;->CH:B

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    const/4 v6, 0x0

    if-eqz v0, :cond_1

    if-eq v0, v1, :cond_0

    iget-object v3, p3, Lc67/bg;->CM:Ljava/lang/Object;

    check-cast v3, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    iget-object v0, p3, Lc67/bg;->CL:Ljava/lang/Object;

    check-cast v0, Lp69/g;

    check-cast v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    iget-object v0, p3, Lc67/bg;->CK:Ljava/lang/Object;

    check-cast v0, Lp69/j;

    check-cast v0, Lp69/j;

    goto :goto_1

    :cond_0
    iget-object v3, p3, Lc67/bg;->CL:Ljava/lang/Object;

    check-cast v3, Lp69/g;

    iget-object p2, p3, Lc67/bg;->CK:Ljava/lang/Object;

    check-cast p2, Lp69/j;

    check-cast p2, Lp69/j;

    iget-object p0, p3, Lc67/bg;->CJ:Ljava/lang/Object;

    check-cast p0, Lj29/c;

    goto :goto_0

    :cond_1
    invoke-interface {p1}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    iput-object p0, p3, Lc67/bg;->CJ:Ljava/lang/Object;

    move-object v0, p2

    check-cast v0, Lp69/j;

    iput-object v0, p3, Lc67/bg;->CK:Ljava/lang/Object;

    iput-object v3, p3, Lc67/bg;->CL:Ljava/lang/Object;

    iput-byte v1, p3, Lc67/bg;->CH:B

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lj25/cj;

    const/16 v1, 0xd

    invoke-direct {v0, p0, p3, v1}, Lj25/cj;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lj29/c;->C(Lj25/cj;)Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v4, :cond_2

    :goto_0
    invoke-interface {v3, v2}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    iget-object v5, v3, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->B:Ljava/lang/String;

    new-instance v2, Lcom/anthropic/claude/app/b3;

    invoke-direct {v2, p2, v3, v6}, Lcom/anthropic/claude/app/b3;-><init>(Lp69/j;Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;Lp58/f;)V

    iput-object v6, p3, Lc67/bg;->CJ:Ljava/lang/Object;

    iput-object v6, p3, Lc67/bg;->CK:Ljava/lang/Object;

    iput-object v6, p3, Lc67/bg;->CL:Ljava/lang/Object;

    iput-object v3, p3, Lc67/bg;->CM:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p3, Lc67/bg;->CH:B

    new-instance v0, Ld37/gz;

    invoke-direct {v0, p3}, Ld37/gz;-><init>(Lp58/f;)V

    invoke-static {p0, v5, v2, v0}, Ld37/gm;->BB(Lj29/c;Ljava/lang/String;Lp69/g;Ld37/gz;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_3

    :cond_2
    return-object v4

    :cond_3
    :goto_1
    check-cast v2, Ljava/lang/String;

    const/16 v0, 0xfe

    invoke-static {v3, v2, v6, v6, v0}, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->B38(Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;Ljava/lang/String;ZLjava/lang/String;I)Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    move-result-object v0

    return-object v0
.end method
