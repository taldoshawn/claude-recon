.class public abstract Lcom/anthropic/claude/chat/bottomsheet/model/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Le56/b3;Lh14/h3;Lp69/j;Lh14/fw;ZLh9/m;I)V
    .locals 47

    move-object/from16 v8, p5

    check-cast v8, Lh9/bf;

    const v0, -0x8a78c03

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p6, 0x6

    move/from16 v6, p6

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v6, 0x2

    if-eqz v0, :cond_0

    const/4 v6, 0x4

    :cond_0
    or-int v6, v6, p6

    :cond_1
    and-int/lit8 v0, p6, 0x30

    move-object/from16 v10, p1

    if-nez v0, :cond_4

    and-int/lit8 v0, p6, 0x40

    if-nez v0, :cond_2

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v6, v1

    :cond_4
    move/from16 v3, p6

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_6

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int/2addr v6, v1

    :cond_6
    and-int/lit16 v0, v3, 0xc00

    if-nez v0, :cond_8

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_7

    const/16 v1, 0x800

    :cond_7
    or-int/2addr v6, v1

    :cond_8
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_a

    move/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_9

    const/16 v1, 0x4000

    :cond_9
    or-int/2addr v6, v1

    :cond_a
    and-int/lit16 v0, v6, 0x2493

    const/4 v1, 0x0

    const/16 v2, 0x2492

    if-eq v0, v2, :cond_b

    const/4 v1, 0x1

    :cond_b
    and-int/lit8 v0, v6, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_31

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v4, v9, :cond_c

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v4, Lp90/b8;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_d

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v3, Lh9/c6;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_e

    invoke-virtual/range {p1 .. p1}, Lh14/h3;->R()Z

    move-result v0

    const/4 v5, 0x0

    if-eqz v0, :cond_f

    :cond_e
    const/4 v5, 0x1

    :cond_f
    invoke-interface/range {p0 .. p0}, Le56/b3;->JG()Ljava/util/List;

    move-result-object v21

    invoke-interface/range {p0 .. p0}, Le56/b3;->DT()Ljava/lang/String;

    move-result-object v22

    invoke-interface/range {p0 .. p0}, Le56/b3;->C6()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/lit8 v23, v0, 0x1

    invoke-interface/range {p0 .. p0}, Le56/b3;->C6()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_10
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v7, 0x0

    if-eqz v0, :cond_12

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v0, v7

    check-cast v0, Ld12/x;

    iget-object v0, v0, Ld12/x;->B:Ljava/lang/String;

    invoke-interface/range {p0 .. p0}, Le56/b3;->M6()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_11

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    :cond_11
    if-eqz v2, :cond_10

    :cond_12
    check-cast v7, Ld12/x;

    const/4 v0, 0x0

    if-eqz v7, :cond_13

    iget-object v0, v7, Ld12/x;->C:Ljava/lang/String;

    :cond_13
    invoke-interface/range {p0 .. p0}, Le56/b3;->B1()Z

    move-result v1

    if-nez v1, :cond_14

    const/4 v0, 0x0

    :cond_14
    const/4 v15, 0x0

    invoke-static {v5, v0, v8, v15}, Ld98/b97;->BP(ZLjava/lang/Object;Lh9/m;I)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Ljava/lang/String;

    invoke-interface/range {p0 .. p0}, Le56/b3;->M6()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_15

    new-instance v1, Lk32/d7;

    invoke-direct {v1, v0}, Lk32/d7;-><init>(Ljava/lang/String;)V

    :cond_15
    invoke-interface/range {p0 .. p0}, Le56/b3;->B1()Z

    move-result v0

    if-nez v0, :cond_16

    const/4 v1, 0x0

    :cond_16
    const/16 v25, 0x0

    if-eqz v1, :cond_17

    iget-object v0, v1, Lk32/d7;->B:Ljava/lang/String;

    move-object/from16 v25, v0

    :cond_17
    invoke-interface/range {p0 .. p0}, Le56/b3;->N5()Ljava/util/Map;

    move-result-object v26

    invoke-interface/range {p0 .. p0}, Le56/b3;->B1()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_18

    invoke-interface/range {p0 .. p0}, Le56/b3;->GT()Z

    move-result v0

    if-eqz v0, :cond_18

    invoke-interface/range {p0 .. p0}, Le56/b3;->BP()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_18

    const/4 v1, 0x1

    :cond_18
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v5, v0, v8, v15}, Ld98/b97;->BP(ZLjava/lang/Object;Lh9/m;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27

    invoke-interface/range {p0 .. p0}, Le56/b3;->KP()Ld12/bn;

    move-result-object v0

    invoke-static {v5, v0, v8, v15}, Ld98/b97;->BP(ZLjava/lang/Object;Lh9/m;I)Ljava/lang/Object;

    move-result-object v28

    check-cast v28, Ld12/bn;

    invoke-interface/range {p0 .. p0}, Le56/b3;->HF()Le56/t;

    move-result-object v0

    invoke-interface/range {p0 .. p0}, Le56/b3;->B1()Z

    move-result v1

    if-eqz v1, :cond_19

    invoke-interface/range {p0 .. p0}, Le56/b3;->GT()Z

    move-result v1

    if-nez v1, :cond_1a

    :cond_19
    const/4 v0, 0x0

    :cond_1a
    invoke-static {v5, v0, v8, v15}, Ld98/b97;->BP(ZLjava/lang/Object;Lh9/m;I)Ljava/lang/Object;

    move-result-object v39

    check-cast v39, Le56/t;

    invoke-interface/range {p0 .. p0}, Le56/b3;->GR()Ld12/bn;

    move-result-object v0

    invoke-interface/range {p0 .. p0}, Le56/b3;->B1()Z

    move-result v1

    if-eqz v1, :cond_1b

    invoke-interface/range {p0 .. p0}, Le56/b3;->GT()Z

    move-result v1

    if-nez v1, :cond_1c

    :cond_1b
    const/4 v0, 0x0

    :cond_1c
    invoke-static {v5, v0, v8, v15}, Ld98/b97;->BP(ZLjava/lang/Object;Lh9/m;I)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Ld12/bn;

    invoke-interface/range {p0 .. p0}, Le56/b3;->NK()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v5, v0, v8, v15}, Ld98/b97;->BP(ZLjava/lang/Object;Lh9/m;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v30

    invoke-interface/range {p0 .. p0}, Le56/b3;->JG()Ljava/util/List;

    move-result-object v0

    invoke-interface/range {p0 .. p0}, Le56/b3;->C6()Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v16

    invoke-interface/range {p0 .. p0}, Le56/b3;->M6()Ljava/lang/String;

    move-result-object v17

    const v0, 0xe000

    and-int/2addr v0, v6

    const/4 v1, 0x0

    const/16 v2, 0x4000

    if-ne v0, v2, :cond_1d

    const/4 v1, 0x1

    :cond_1d
    and-int/lit8 v11, v6, 0xe

    const/4 v0, 0x0

    const/4 v14, 0x4

    if-ne v11, v14, :cond_1e

    const/4 v0, 0x1

    :cond_1e
    or-int/2addr v0, v1

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v5, v0

    and-int/lit8 v12, v6, 0x70

    const/16 v7, 0x20

    if-eq v12, v7, :cond_1f

    and-int/lit8 v0, v6, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_20

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_20

    :cond_1f
    const/4 v1, 0x1

    :cond_20
    or-int/2addr v1, v5

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v2, p0

    if-nez v1, :cond_21

    if-ne v13, v9, :cond_22

    :cond_21
    new-instance v13, Le02/t;

    move-object v0, v13

    move/from16 v1, p4

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Le02/t;-><init>(ZLe56/b3;Lh9/c6;Lp90/b8;Lh14/h3;)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_22
    check-cast v13, Lp69/g;

    move-object/from16 v0, v16

    move-object/from16 v1, v17

    invoke-static {v0, v1, v13, v8, v15}, Le40/d;->G(Ljava/util/ArrayList;Ljava/lang/String;Lp69/g;Lh9/m;I)Lp69/g;

    move-result-object v31

    const/4 v1, 0x0

    if-ne v11, v14, :cond_23

    const/4 v1, 0x1

    :cond_23
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v1, :cond_24

    if-ne v0, v9, :cond_25

    :cond_24
    new-instance v0, Ld37/jr;

    const-string v3, "58134a48420a"

    const/4 v1, 0x1

    const/16 v4, 0x8

    move v5, v4

    invoke-direct/range {v0 .. v5}, Ld37/jr;-><init>(ILjava/lang/Object;Ljava/lang/String;IB)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_25
    check-cast v0, Lp69/g;

    const/4 v1, 0x0

    if-ne v11, v14, :cond_26

    const/4 v1, 0x1

    :cond_26
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v1, :cond_27

    if-ne v13, v9, :cond_28

    :cond_27
    new-instance v13, Le00/h5;

    const-string v17, ""

    const-string v18, "023d90ef172d"

    move-object v15, v2

    const/4 v14, 0x1

    const/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x5

    invoke-direct/range {v13 .. v20}, Le00/h5;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_28
    check-cast v13, Lp70/m;

    if-eq v12, v7, :cond_29

    and-int/lit8 v1, v6, 0x40

    const/4 v2, 0x0

    if-eqz v1, :cond_2a

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2a

    :cond_29
    const/4 v2, 0x1

    :cond_2a
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_2b

    if-ne v3, v9, :cond_2c

    :cond_2b
    new-instance v3, Le00/g1;

    const/4 v1, 0x1

    invoke-direct {v3, v10, v1}, Le00/g1;-><init>(Lh14/h3;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2c
    check-cast v3, Lp69/b;

    if-eq v12, v7, :cond_2d

    and-int/lit8 v1, v6, 0x40

    const/4 v2, 0x0

    if-eqz v1, :cond_2e

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2e

    :cond_2d
    const/4 v2, 0x1

    :cond_2e
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_2f

    if-ne v4, v9, :cond_30

    :cond_2f
    new-instance v4, Le00/g1;

    const/4 v1, 0x2

    invoke-direct {v4, v10, v1}, Le00/g1;-><init>(Lh14/h3;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_30
    check-cast v4, Lp69/b;

    check-cast v13, Lp69/g;

    shr-int/lit8 v1, v6, 0x3

    and-int/lit8 v1, v1, 0x70

    shl-int/lit8 v2, v6, 0x6

    const/high16 v5, 0x70000

    and-int/2addr v2, v5

    or-int/2addr v1, v2

    shl-int/lit8 v2, v6, 0x9

    const/high16 v5, 0x1c00000

    and-int/2addr v2, v5

    or-int v44, v2, v1

    move-object/from16 v32, p2

    move-object/from16 v33, v0

    move-object/from16 v34, v3

    move-object/from16 v35, v4

    move-object/from16 v36, p3

    move/from16 v38, p4

    move-object/from16 v40, v13

    move-object/from16 v42, v8

    const/16 v37, 0x0

    const/16 v41, 0x0

    const/16 v43, 0x0

    const/16 v45, 0x0

    invoke-static/range {v21 .. v45}, Lcom/anthropic/claude/chat/bottomsheet/model/d;->D(Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLd12/bn;Ld12/bn;ZLp69/g;Lp69/j;Lp69/g;Lp69/b;Lp69/b;Lh14/fw;Lj6/w;ZLe56/t;Lp69/g;Lk61/b8;Lh9/m;III)V

    goto :goto_1

    :cond_31
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_32

    new-instance v46, Ld44/dr;

    move/from16 p5, p6

    invoke-direct/range {v46 .. v52}, Ld44/dr;-><init>(Le56/b3;Lh14/h3;Lp69/j;Lh14/fw;ZI)V

    move-object/from16 v1, v46

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_32
    return-void
.end method

.method public static final C(Le56/b3;Lh14/h3;Lp69/j;Lh14/fw;Le40/k;ZLh9/m;I)V
    .locals 27

    move-object/from16 v8, p6

    check-cast v8, Lh9/bf;

    const v0, 0x7175bb74

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p7, 0x6

    move/from16 v6, p7

    move-object/from16 v7, p0

    if-nez v0, :cond_1

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v6, 0x2

    if-eqz v0, :cond_0

    const/4 v6, 0x4

    :cond_0
    or-int v6, v6, p7

    :cond_1
    and-int/lit8 v0, p7, 0x30

    move-object/from16 v9, p1

    if-nez v0, :cond_4

    and-int/lit8 v0, p7, 0x40

    if-nez v0, :cond_2

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v6, v1

    :cond_4
    move/from16 v3, p7

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_6

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int/2addr v6, v1

    :cond_6
    and-int/lit16 v0, v3, 0xc00

    if-nez v0, :cond_8

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_7

    const/16 v1, 0x800

    :cond_7
    or-int/2addr v6, v1

    :cond_8
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_a

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_9

    const/16 v1, 0x4000

    :cond_9
    or-int/2addr v6, v1

    :cond_a
    const/high16 v0, 0x30000

    and-int/2addr v0, v3

    if-nez v0, :cond_c

    move/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_b

    const/high16 v1, 0x20000

    :cond_b
    or-int/2addr v6, v1

    :cond_c
    const v0, 0x12493

    and-int/2addr v0, v6

    const/4 v1, 0x0

    const v2, 0x12492

    if-eq v0, v2, :cond_d

    const/4 v1, 0x1

    :cond_d
    and-int/lit8 v0, v6, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p6, p7

    if-eqz v0, :cond_17

    const/4 v10, 0x0

    if-nez p4, :cond_e

    const v0, 0x73a7439c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit16 v9, v6, 0x1ffe

    shr-int/lit8 v0, v6, 0x3

    const v1, 0xe000

    and-int/2addr v0, v1

    or-int/2addr v9, v0

    move-object v3, v7

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    move/from16 v7, p5

    invoke-static/range {v3 .. v9}, Lcom/anthropic/claude/chat/bottomsheet/model/d;->B(Le56/b3;Lh14/h3;Lp69/j;Lh14/fw;ZLh9/m;I)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_18

    new-instance v26, Le02/q;

    const/16 p7, 0x0

    invoke-direct/range {v26 .. v34}, Le02/q;-><init>(Le56/b3;Lh14/h3;Lp69/j;Lh14/fw;Le40/k;ZIB)V

    :goto_1
    move-object/from16 v0, v26

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_e
    const v0, 0x73a8ef8e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    invoke-interface/range {p0 .. p0}, Le56/b3;->JG()Ljava/util/List;

    move-result-object v0

    invoke-interface/range {p0 .. p0}, Le56/b3;->C6()Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Ld12/s;->C(Ljava/util/List;Ljava/util/List;)Z

    move-result v12

    invoke-interface/range {p0 .. p0}, Le56/b3;->JG()Ljava/util/List;

    move-result-object v0

    invoke-interface/range {p0 .. p0}, Le56/b3;->C6()Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v13

    invoke-interface/range {p0 .. p0}, Le56/b3;->DT()Ljava/lang/String;

    move-result-object v14

    invoke-interface/range {p0 .. p0}, Le56/b3;->M6()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_f

    new-instance v1, Lk32/d7;

    invoke-direct {v1, v0}, Lk32/d7;-><init>(Ljava/lang/String;)V

    :cond_f
    invoke-interface/range {p0 .. p0}, Le56/b3;->B1()Z

    move-result v0

    if-nez v0, :cond_10

    const/4 v1, 0x0

    :cond_10
    const/4 v15, 0x0

    if-eqz v1, :cond_11

    iget-object v0, v1, Lk32/d7;->B:Ljava/lang/String;

    move-object v15, v0

    :cond_11
    invoke-interface/range {p0 .. p0}, Le56/b3;->N5()Ljava/util/Map;

    move-result-object v16

    invoke-interface/range {p0 .. p0}, Le56/b3;->JG()Ljava/util/List;

    move-result-object v0

    invoke-interface/range {p0 .. p0}, Le56/b3;->C6()Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v4

    invoke-interface/range {p0 .. p0}, Le56/b3;->M6()Ljava/lang/String;

    move-result-object v5

    and-int/lit8 v0, v6, 0xe

    const/4 v1, 0x4

    const/4 v3, 0x0

    if-ne v0, v1, :cond_12

    const/4 v3, 0x1

    :cond_12
    and-int/lit8 v0, v6, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_13

    and-int/lit8 v0, v6, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_14

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    :cond_13
    const/4 v1, 0x1

    :cond_14
    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_15

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_16

    :cond_15
    new-instance v3, Le02/p;

    const/4 v0, 0x1

    invoke-direct {v3, v7, v9, v0}, Le02/p;-><init>(Le56/b3;Lh14/h3;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_16
    check-cast v3, Lp69/g;

    invoke-static {v4, v5, v3, v8, v10}, Le40/d;->G(Ljava/util/ArrayList;Ljava/lang/String;Lp69/g;Lh9/m;I)Lp69/g;

    move-result-object v17

    new-instance v0, Ld52/c;

    move-object v1, v7

    move-object v2, v9

    move-object/from16 v3, p2

    move/from16 v4, p5

    const/4 v5, 0x7

    invoke-direct/range {v0 .. v5}, Ld52/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    const v1, 0x3e7cca13

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v21

    shr-int/lit8 v0, v6, 0xc

    and-int/lit8 v0, v0, 0xe

    shl-int/lit8 v1, v6, 0xf

    const/high16 v2, 0x1c00000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0xe000000

    and-int/2addr v1, v2

    or-int v23, v0, v1

    move-object/from16 v11, p4

    move-object/from16 v18, p2

    move-object/from16 v19, p3

    move-object/from16 v22, v8

    const/16 v20, 0x0

    const/16 v24, 0x6

    const/16 v25, 0x200

    invoke-static/range {v11 .. v25}, Le40/n;->B(Le40/k;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lp69/g;Lp69/j;Lh14/fw;Lj6/w;Li9/d;Lh9/m;III)V

    goto :goto_2

    :cond_17
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_18

    new-instance v26, Le02/q;

    const/16 p7, 0x1

    invoke-direct/range {v26 .. v34}, Le02/q;-><init>(Le56/b3;Lh14/h3;Lp69/j;Lh14/fw;Le40/k;ZIB)V

    goto/16 :goto_1

    :cond_18
    return-void
.end method

.method public static final D(Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLd12/bn;Ld12/bn;ZLp69/g;Lp69/j;Lp69/g;Lp69/b;Lp69/b;Lh14/fw;Lj6/w;ZLe56/t;Lp69/g;Lk61/b8;Lh9/m;III)V
    .locals 23

    move-object/from16 v8, p21

    check-cast v8, Lh9/bf;

    const v0, -0x385266c4

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p22, 0x6

    move/from16 v6, p22

    if-nez v0, :cond_2

    and-int/lit8 v0, p22, 0x8

    move-object/from16 v1, p0

    if-nez v0, :cond_0

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/4 v6, 0x2

    if-eqz v0, :cond_1

    const/4 v6, 0x4

    :cond_1
    or-int v6, p22, v6

    :cond_2
    and-int/lit8 v0, p22, 0x30

    if-nez v0, :cond_5

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    new-instance v0, Lk32/cv;

    move-object/from16 v1, p1

    invoke-direct {v0, v1}, Lk32/cv;-><init>(Ljava/lang/String;)V

    :cond_3
    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_4

    const/16 v1, 0x20

    :cond_4
    or-int/2addr v6, v1

    :cond_5
    move/from16 v3, p22

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_7

    move/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_6

    const/16 v1, 0x100

    :cond_6
    or-int/2addr v6, v1

    :cond_7
    and-int/lit16 v0, v3, 0xc00

    if-nez v0, :cond_9

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_8

    const/16 v1, 0x800

    :cond_8
    or-int/2addr v6, v1

    :cond_9
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_c

    const/4 v0, 0x0

    if-eqz p4, :cond_a

    new-instance v0, Lk32/d7;

    move-object/from16 v1, p4

    invoke-direct {v0, v1}, Lk32/d7;-><init>(Ljava/lang/String;)V

    :cond_a
    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_b

    const/16 v1, 0x4000

    :cond_b
    or-int/2addr v6, v1

    :cond_c
    const/high16 v4, 0x30000

    and-int v0, p22, v4

    if-nez v0, :cond_f

    const/high16 v0, 0x40000

    and-int/2addr v0, v3

    move-object/from16 v1, p5

    if-nez v0, :cond_d

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_d
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/high16 v1, 0x10000

    if-eqz v0, :cond_e

    const/high16 v1, 0x20000

    :cond_e
    or-int/2addr v6, v1

    :cond_f
    const/high16 v7, 0x180000

    and-int v0, p22, v7

    if-nez v0, :cond_11

    move/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_10

    const/high16 v1, 0x100000

    :cond_10
    or-int/2addr v6, v1

    :cond_11
    const/high16 v5, 0xc00000

    and-int v0, p22, v5

    if-nez v0, :cond_13

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_12

    const/high16 v1, 0x800000

    :cond_12
    or-int/2addr v6, v1

    :cond_13
    const/high16 v9, 0x6000000

    and-int v0, p22, v9

    if-nez v0, :cond_15

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_14

    const/high16 v1, 0x4000000

    :cond_14
    or-int/2addr v6, v1

    :cond_15
    const/high16 v10, 0x30000000

    and-int v0, p22, v10

    if-nez v0, :cond_17

    move/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_16

    const/high16 v1, 0x20000000

    :cond_16
    or-int/2addr v6, v1

    :cond_17
    and-int/lit8 v0, p23, 0x6

    move/from16 v3, p23

    if-nez v0, :cond_19

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_18

    const/4 v3, 0x4

    :cond_18
    or-int v3, p23, v3

    :cond_19
    and-int/lit8 v0, p23, 0x30

    if-nez v0, :cond_1b

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_1a

    const/16 v1, 0x20

    :cond_1a
    or-int/2addr v3, v1

    :cond_1b
    move/from16 v11, p23

    and-int/lit16 v0, v11, 0x180

    if-nez v0, :cond_1d

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1c

    const/16 v1, 0x100

    :cond_1c
    or-int/2addr v3, v1

    :cond_1d
    and-int/lit16 v0, v11, 0xc00

    if-nez v0, :cond_1f

    move-object/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_1e

    const/16 v1, 0x800

    :cond_1e
    or-int/2addr v3, v1

    :cond_1f
    and-int/lit16 v0, v11, 0x6000

    if-nez v0, :cond_21

    move-object/from16 v0, p14

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_20

    const/16 v1, 0x4000

    :cond_20
    or-int/2addr v3, v1

    :cond_21
    and-int v0, p23, v4

    move-object/from16 v4, p15

    if-nez v0, :cond_23

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_22

    const/high16 v1, 0x20000

    :cond_22
    or-int/2addr v3, v1

    :cond_23
    or-int/2addr v7, v3

    and-int v0, p23, v5

    if-nez v0, :cond_25

    move/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_24

    const/high16 v1, 0x800000

    :cond_24
    or-int/2addr v7, v1

    :cond_25
    and-int v0, p23, v9

    move-object/from16 v9, p18

    if-nez v0, :cond_27

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_26

    const/high16 v1, 0x4000000

    :cond_26
    or-int/2addr v7, v1

    :cond_27
    and-int v0, p23, v10

    if-nez v0, :cond_29

    move-object/from16 v0, p19

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_28

    const/high16 v1, 0x20000000

    :cond_28
    or-int/2addr v7, v1

    :cond_29
    and-int/lit8 v0, p24, 0x6

    move/from16 v1, p24

    if-nez v0, :cond_2a

    or-int/lit8 v1, p24, 0x2

    :cond_2a
    const v2, 0x12492493

    and-int v0, v6, v2

    const v3, 0x12492492

    if-ne v0, v3, :cond_2b

    and-int v0, v7, v2

    if-ne v0, v3, :cond_2b

    and-int/lit8 v0, v1, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_2c

    :cond_2b
    const/4 v1, 0x1

    :cond_2c
    and-int/lit8 v0, v6, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_35

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p22, 0x1

    if-eqz v0, :cond_2d

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_2d

    invoke-virtual {v8}, Lh9/bf;->C4()V

    goto :goto_2

    :cond_2d
    invoke-static {v8}, Lk61/b9;->B(Lh9/m;)Lk61/b8;

    move-result-object p20

    sget-object p16, Lj6/s;->CF:Lj6/s;

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B0()V

    sget-object v0, Lj93/br;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v21

    sget v0, Lh12/c;->H:F

    new-instance v10, Le4/m;

    new-instance v1, Lf62/bs;

    const/16 v2, 0x9

    invoke-direct {v1, v2}, Lf62/bs;-><init>(B)V

    const/4 v2, 0x1

    invoke-direct {v10, v0, v2, v1}, Le4/m;-><init>(FZLe4/n;)V

    iget v4, v4, Lh14/fw;->C:F

    move-object/from16 v0, p16

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x7

    invoke-static/range {v0 .. v5}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v0

    sget-object v1, Lj6/c;->K1:Lj6/k;

    const/4 v13, 0x0

    invoke-static {v10, v1, v8, v2}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    and-int/lit8 v0, v6, 0xe

    shr-int/lit8 v1, v6, 0x9

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    shl-int/lit8 v1, v7, 0x6

    and-int/lit16 v1, v1, 0x380

    or-int/2addr v0, v1

    shl-int/lit8 v1, v7, 0x9

    const v2, 0xe000

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    const/high16 v1, 0x70000

    and-int/2addr v1, v6

    or-int/2addr v0, v1

    shl-int/lit8 v1, v6, 0xf

    const/high16 v2, 0x380000

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    const/high16 v1, 0x1c00000

    and-int/2addr v7, v1

    or-int v19, v0, v7

    move-object/from16 v10, p0

    move-object/from16 v11, p4

    move-object/from16 v12, p10

    move-object/from16 v14, p11

    move-object/from16 v15, p5

    move-object/from16 v16, p1

    move/from16 v17, p17

    move-object/from16 v18, v8

    const/16 v20, 0x8

    invoke-static/range {v10 .. v20}, Le40/j;->D(Ljava/util/List;Ljava/lang/String;Lp69/g;Lj6/w;Lp69/j;Ljava/util/Map;Ljava/lang/String;ZLh9/m;II)V

    if-eqz p6, :cond_31

    const v0, -0x7cbd3296

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v2, 0x0

    if-eqz p7, :cond_2e

    move-object/from16 v0, p7

    iget-object v2, v0, Ld12/bn;->C:Ljava/lang/String;

    :cond_2e
    const/4 v1, 0x0

    if-nez v21, :cond_2f

    move-object v1, v9

    :cond_2f
    if-nez v1, :cond_30

    const v0, -0x7cbad2f1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v5, 0x0

    :goto_3
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_30
    const v0, -0x7cbad2f0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v1, Le56/t;->H:Le89/hq;

    iget-boolean v3, v1, Le56/t;->G:Z

    invoke-interface {v0, v3, v8, v13}, Le89/hq;->D(ZLh9/m;I)Lh15/k;

    move-result-object v5

    goto :goto_3

    :goto_4
    new-instance v0, Ld65/b1;

    move-object/from16 v3, p7

    move-object/from16 v4, p13

    const/16 v6, 0xb

    invoke-direct/range {v0 .. v6}, Ld65/b1;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x23351557

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v3

    move-object v2, v8

    const/16 v0, 0x180

    const/4 v1, 0x3

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lh12/r;->C(IILh9/m;Li9/d;Lj6/w;Z)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_31
    const v0, -0x7cb133e4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_5
    if-eqz p18, :cond_32

    if-eqz v21, :cond_32

    const v0, -0x7cb05ffa

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Le40/b;

    iget-object v1, v9, Le56/t;->B:Ljava/lang/String;

    iget-boolean v2, v9, Le56/t;->G:Z

    iget-object v4, v9, Le56/t;->D:Ljava/lang/String;

    new-instance v5, Ld98/c40;

    const/16 v3, 0x1d

    invoke-direct {v5, v9, v3}, Ld98/c40;-><init>(Ljava/lang/Object;B)V

    move-object/from16 v3, p19

    invoke-direct/range {v0 .. v5}, Le40/b;-><init>(Ljava/lang/String;ZLp69/g;Ljava/lang/String;Lp69/j;)V

    invoke-static {v0, v8, v13}, Le40/d;->C(Le40/b;Lh9/m;I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_32
    const v0, -0x7caf1d24

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_6
    const/16 v6, 0x180

    const/4 v7, 0x3

    const/4 v10, 0x0

    const/4 v11, 0x0

    if-nez p6, :cond_33

    if-eqz p8, :cond_33

    const v0, -0x7cadd022

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v15, Ld52/c;

    move-object/from16 v16, p8

    move/from16 v17, p9

    move-object/from16 v18, p12

    move-object/from16 v19, p20

    invoke-direct/range {v15 .. v20}, Ld52/c;-><init>(Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;B)V

    const v0, -0x5e5188f

    invoke-static {v0, v15, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v9

    invoke-static/range {v6 .. v11}, Lh12/r;->C(IILh9/m;Li9/d;Lj6/w;Z)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_7

    :cond_33
    const v0, -0x7ca30cc4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_7
    const/4 v1, 0x1

    if-eqz p2, :cond_34

    const v0, -0x7ca26225

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld98/cg3;

    move-object/from16 v2, p3

    move-object/from16 v3, p14

    invoke-direct {v0, v3, v2, v1}, Ld98/cg3;-><init>(Lp69/b;Ljava/lang/String;B)V

    const v2, 0x2ff0e250

    invoke-static {v2, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v9

    invoke-static/range {v6 .. v11}, Lh12/r;->C(IILh9/m;Li9/d;Lj6/w;Z)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_8

    :cond_34
    const v0, -0x7c9d3504

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_8
    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    goto :goto_9

    :cond_35
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_9
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_36

    new-instance v22, Le02/r;

    move/from16 p21, p22

    move/from16 p22, p23

    move/from16 p23, p24

    invoke-direct/range {v22 .. v46}, Le02/r;-><init>(Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLd12/bn;Ld12/bn;ZLp69/g;Lp69/j;Lp69/g;Lp69/b;Lp69/b;Lh14/fw;Lj6/w;ZLe56/t;Lp69/g;Lk61/b8;III)V

    move-object/from16 v1, v22

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_36
    return-void
.end method
