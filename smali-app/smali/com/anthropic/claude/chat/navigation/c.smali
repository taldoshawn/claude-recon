.class public abstract Lcom/anthropic/claude/chat/navigation/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lk58/bb;Lj6/w;ZLh9/m;II)V
    .locals 51

    move-object/from16 v12, p3

    check-cast v12, Lh9/bf;

    const v0, 0x1cb14651

    invoke-virtual {v12, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p4, 0x6

    move-object/from16 v15, p0

    move/from16 v30, p4

    if-nez v0, :cond_1

    invoke-virtual {v12, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v1, 0x4

    :cond_0
    or-int v30, v1, p4

    :cond_1
    and-int/lit8 v0, p4, 0x30

    if-nez v0, :cond_3

    move-object/from16 v0, p1

    invoke-virtual {v12, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int v30, v30, v1

    :cond_3
    and-int/lit8 v16, p5, 0x2

    if-eqz v16, :cond_4

    move/from16 v0, v30

    or-int/lit16 v0, v0, 0x180

    move/from16 v30, v0

    goto :goto_0

    :cond_4
    move/from16 v0, p4

    and-int/lit16 v0, v0, 0x180

    if-nez v0, :cond_6

    move/from16 v0, p2

    invoke-virtual {v12, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int v30, v30, v1

    :cond_6
    :goto_0
    move/from16 v0, v30

    and-int/lit16 v0, v0, 0x93

    const/4 v1, 0x0

    const/16 v2, 0x92

    if-eq v0, v2, :cond_7

    const/4 v1, 0x1

    :cond_7
    and-int/lit8 v0, v30, 0x1

    invoke-virtual {v12, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_26

    if-eqz v16, :cond_8

    const/16 p2, 0x0

    :cond_8
    iget-object v0, v15, Lk58/bb;->C:Ll04/bf;

    if-eqz v0, :cond_25

    iget v10, v0, Ll04/bf;->CF:I

    const-class v0, Ld98/b55;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v31

    check-cast v31, Ld98/b55;

    const-class v0, Le58/bc_;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Le58/bc_;

    const-class v0, Lf16/ct;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v32

    check-cast v32, Lf16/ct;

    const-class v0, Lg20/b;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lg20/b;

    const-class v0, Le59/h;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Le59/h;

    const-class v0, Ld98/dg3;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ld98/dg3;

    const-class v0, Ld89/ln;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Ld89/ln;

    sget-object v0, Lg74/p;->B:Lh9/b7;

    invoke-virtual {v12, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v27

    check-cast v27, Lg74/b1;

    invoke-virtual {v12, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v12, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v5, v24

    invoke-virtual {v12, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v6, v27

    invoke-virtual {v12, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    sget-object v9, Lh9/l;->B:Lh9/bs;

    const/4 v2, 0x0

    if-nez v0, :cond_9

    if-ne v7, v9, :cond_a

    :cond_9
    new-instance v7, Le58/cm;

    new-instance v0, Le58/c1;

    invoke-direct {v0, v5, v6, v2}, Le58/c1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-direct {v7, v13, v4, v0}, Le58/cm;-><init>(Le59/h;Ld98/dg3;Lp69/b;)V

    invoke-virtual {v12, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v7, Le58/cm;

    const v0, 0x76f61577

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    invoke-static {v12}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    move-result-object v0

    invoke-virtual {v12, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-nez v1, :cond_b

    if-ne v14, v9, :cond_c

    :cond_b
    const-class v1, Lk58/cn;

    invoke-virtual {v0, v1}, Lg16/b2;->H(Ljava/lang/Class;)Ljava/util/List;

    move-result-object v14

    invoke-virtual {v12, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v14, Ljava/util/List;

    invoke-virtual {v12, v2}, Lh9/bf;->Z(Z)V

    const-class v0, Ld55/h;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ld55/h;

    const-class v0, Ld55/k;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ld55/k;

    const-class v0, Lf09/cc;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v25

    check-cast v25, Lf09/cc;

    const-class v0, Lh70/x;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v34

    check-cast v34, Lh70/x;

    invoke-static {v12}, Lg74/q;->D(Lh9/m;)Lg74/b0;

    move-result-object v40

    and-int/lit8 v11, v30, 0xe

    invoke-static {v12}, Lk58/bb;->J(Lh9/m;)Z

    move-result v37

    invoke-virtual {v12, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v5, v37

    invoke-virtual {v12, v5}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_d

    if-ne v4, v9, :cond_e

    :cond_d
    new-instance v4, Lb72/g;

    const/16 v0, 0x1c

    invoke-direct {v4, v3, v5, v0}, Lb72/g;-><init>(Ljava/lang/Object;ZB)V

    invoke-virtual {v12, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e
    check-cast v4, Lp69/b;

    sget-object v0, Lk41/d;->H:Lh9/b7;

    invoke-virtual {v12, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_f

    const/4 v1, 0x1

    :cond_f
    sget-object v0, Lk58/d4;->B:Lh9/b7;

    invoke-virtual {v12, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v39

    check-cast v39, Lp69/b;

    sget-object v0, Lcom/anthropic/claude/chat/navigation/AllChatsList;->INSTANCE:Lcom/anthropic/claude/chat/navigation/AllChatsList;

    or-int/lit8 v5, v11, 0x30

    invoke-static {v15, v0, v12, v5}, Ld72/nh;->C0(Lk58/bb;Lcom/anthropic/router/model/Destination;Lh9/m;I)Z

    move-result v29

    const-class v0, Ll04/c7;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Ll04/c7;

    filled-new-array {v6, v14}, [Ljava/lang/Object;

    move-result-object v16

    invoke-virtual {v12, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v12, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_10

    if-ne v5, v9, :cond_11

    :cond_10
    new-instance v5, Le36/dr;

    const/16 v0, 0xb

    invoke-direct {v5, v6, v14, v0}, Le36/dr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v12, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11
    check-cast v5, Lp69/j;

    sget-object v17, Le50/br;->D:Le50/br;

    move-object/from16 v18, v5

    move-object/from16 v19, v12

    move/from16 v20, v11

    invoke-static/range {v15 .. v20}, Lk58/dm;->P(Lk58/bb;[Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;I)Ljava/lang/Object;

    move-result-object v45

    check-cast v45, Le50/br;

    move-object/from16 v0, v45

    invoke-static {v0, v12}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v26

    invoke-static {v12}, Lk56/h7;->K(Lh9/m;)Lp69/b;

    move-result-object v41

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v0, 0x48c2d51b

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Ld54/b55;->B:Lh9/b7;

    invoke-virtual {v12, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld54/b54;

    invoke-virtual {v12, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v16

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    const/4 v5, 0x1

    if-nez v16, :cond_12

    if-ne v6, v9, :cond_13

    :cond_12
    new-instance v6, Ld54/bd7;

    invoke-direct {v6, v0, v5}, Ld54/bd7;-><init>(Ld54/b54;B)V

    invoke-virtual {v12, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_13
    check-cast v6, Lp69/b;

    invoke-virtual {v12, v2}, Lh9/bf;->Z(Z)V

    shl-int/lit8 v0, v30, 0x3

    and-int/lit8 v0, v0, 0x70

    invoke-virtual {v15, v2, v12, v0, v5}, Lk58/bb;->C(Lp69/b;Lh9/m;II)Lk41/c;

    move-result-object v28

    invoke-static {v15, v12, v11}, Lk58/d4;->D(Lk58/bb;Lh9/m;I)Lk58/d9;

    move-result-object v5

    sget-object v0, Le58/c9;->CH:Le58/c9;

    invoke-static {v5, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v36

    const v0, -0x6b57de56

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Ld54/b26;->B:Lh9/b7;

    invoke-virtual {v12, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v38

    invoke-virtual {v12, v2}, Lh9/bf;->Z(Z)V

    const v0, -0x4a82cb46

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15, v12, v11}, Ld55/h;->D(Lk58/bb;Lh9/m;I)Lp69/g;

    move-result-object v33

    invoke-virtual {v12, v2}, Lh9/bf;->Z(Z)V

    invoke-virtual/range {v21 .. v21}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    invoke-virtual {v0}, Lc78/fh;->B()Z

    move-result v0

    if-eqz v0, :cond_17

    const v0, -0x5d49e93

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x0

    const/4 v5, 0x4

    if-ne v11, v5, :cond_14

    const/4 v0, 0x1

    :cond_14
    invoke-virtual {v12, v10}, Lh9/bf;->J(I)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v8}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    move/from16 v5, v37

    invoke-virtual {v12, v5}, Lh9/bf;->M(Z)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual/range {v23 .. v23}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    invoke-virtual {v12, v5}, Lh9/bf;->J(I)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v35

    if-nez v0, :cond_15

    move-object/from16 v0, v35

    if-ne v0, v9, :cond_16

    :cond_15
    new-instance v35, Le58/bw;

    move-object/from16 v16, v35

    move-object/from16 v17, p0

    move/from16 v18, v10

    move-object/from16 v19, v3

    move-object/from16 v20, v13

    move-object/from16 v21, v8

    move/from16 v22, v37

    invoke-direct/range {v16 .. v23}, Le58/bw;-><init>(Lk58/bb;ILe58/bc_;Le59/h;Ld55/h;ZLl04/c7;)V

    move-object/from16 v0, v35

    invoke-virtual {v12, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_16
    check-cast v35, Lp69/j;

    invoke-virtual {v12, v2}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_17
    const v0, -0x5cfc3ab

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v12, v2}, Lh9/bf;->Z(Z)V

    const/16 v35, 0x0

    :goto_1
    invoke-static {v12}, Lk58/bb;->G(Lh9/m;)Z

    move-result v44

    const/4 v0, 0x0

    const/4 v2, 0x4

    if-ne v11, v2, :cond_18

    const/4 v0, 0x1

    :cond_18
    move-object/from16 v5, v25

    invoke-virtual {v12, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v10}, Lh9/bf;->J(I)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v46

    if-nez v0, :cond_19

    move-object/from16 v0, v46

    if-ne v0, v9, :cond_1a

    :cond_19
    new-instance v46, Ld37/k0;

    move-object/from16 v0, v25

    move-object/from16 v2, v46

    const/16 v5, 0xc

    invoke-direct {v2, v15, v0, v10, v5}, Ld37/k0;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    invoke-virtual {v12, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1a
    check-cast v46, Lp69/b;

    if-nez p2, :cond_1b

    const/16 v46, 0x0

    :cond_1b
    const/4 v0, 0x0

    const/4 v2, 0x4

    if-ne v11, v2, :cond_1c

    const/4 v0, 0x1

    :cond_1c
    move-object/from16 v5, v24

    invoke-virtual {v12, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    move-object/from16 v5, v27

    invoke-virtual {v12, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    move-object/from16 v5, v31

    invoke-virtual {v12, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v10}, Lh9/bf;->J(I)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    move-object/from16 v5, v41

    invoke-virtual {v12, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    move-object/from16 v5, v26

    invoke-virtual {v12, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v1}, Lh9/bf;->M(Z)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v0, :cond_1d

    if-ne v15, v9, :cond_1e

    :cond_1d
    new-instance v15, Le58/bz;

    move-object/from16 v16, p0

    move-object/from16 v17, v24

    move-object/from16 v18, v27

    move-object/from16 v19, v31

    move/from16 v20, v10

    move-object/from16 v21, v3

    move-object/from16 v22, v13

    move-object/from16 v23, v41

    move/from16 v24, v1

    move-object/from16 v25, v7

    move-object/from16 v27, v4

    invoke-direct/range {v15 .. v27}, Le58/bz;-><init>(Lk58/bb;Ld89/ln;Lg74/b1;Ld98/b55;ILe58/bc_;Le59/h;Lp69/b;ZLe58/cm;Lh9/c6;Lp69/b;)V

    invoke-virtual {v12, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1e
    check-cast v15, Lp69/j;

    const/4 v0, 0x0

    if-ne v11, v2, :cond_1f

    const/4 v0, 0x1

    :cond_1f
    invoke-virtual {v12, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v12, v8}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v12, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    move-object/from16 v2, v41

    invoke-virtual {v12, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v12, v10}, Lh9/bf;->J(I)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v12, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v12, v1}, Lh9/bf;->M(Z)Z

    move-result v2

    or-int/2addr v0, v2

    move-object/from16 v2, v32

    invoke-virtual {v12, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    move-object/from16 v2, v39

    invoke-virtual {v12, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v16

    if-nez v0, :cond_20

    move-object/from16 v0, v16

    if-ne v0, v9, :cond_21

    :cond_20
    new-instance v16, Le58/c0;

    move-object/from16 v17, p0

    move/from16 v18, v10

    move-object/from16 v19, v3

    move-object/from16 v20, v13

    move-object/from16 v21, v8

    move-object/from16 v22, v32

    move-object/from16 v23, v39

    move-object/from16 v24, v14

    move-object/from16 v25, v41

    move/from16 v26, v1

    invoke-direct/range {v16 .. v26}, Le58/c0;-><init>(Lk58/bb;ILe58/bc_;Le59/h;Ld55/h;Lf16/ct;Lp69/b;Ljava/util/List;Lp69/b;Z)V

    move-object/from16 v0, v16

    invoke-virtual {v12, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_21
    check-cast v16, Lp69/j;

    move-object/from16 v0, v34

    invoke-virtual {v12, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v1, v40

    invoke-virtual {v12, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v31

    invoke-virtual {v12, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/4 v1, 0x0

    const/4 v2, 0x4

    if-ne v11, v2, :cond_22

    const/4 v1, 0x1

    :cond_22
    or-int/2addr v0, v1

    invoke-virtual {v12, v10}, Lh9/bf;->J(I)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v12, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v12, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v12, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v12, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v12, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v0

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v1, :cond_23

    if-ne v0, v9, :cond_24

    :cond_23
    new-instance v0, Le58/bs;

    move-object/from16 v1, v34

    move-object/from16 v2, v40

    move-object v5, v13

    move-object/from16 v8, v31

    move-object v9, v4

    move v4, v10

    move-object v10, v7

    move-object v7, v3

    move-object/from16 v3, p0

    invoke-direct/range {v0 .. v10}, Le58/bs;-><init>(Lh70/x;Lg74/b0;Lk58/bb;ILe59/h;Lp69/b;Le58/bc_;Ld98/b55;Lp69/b;Le58/cm;)V

    invoke-virtual {v12, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_24
    check-cast v0, Lp69/b;

    sget-object v1, Lk41/c;->J:Lk41/c;

    shl-int/lit8 v48, v30, 0xf

    const/high16 v1, 0x380000

    and-int v48, v48, v1

    move/from16 v1, v30

    and-int/lit16 v1, v1, 0x380

    or-int/lit8 v49, v1, 0x30

    move-object/from16 v30, v15

    move-object/from16 v31, v16

    move-object/from16 v32, v0

    move-object/from16 v34, p1

    move/from16 v40, p2

    move-object/from16 v47, v12

    const/16 v39, 0x1

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    invoke-static/range {v28 .. v49}, Lf09/bp;->C(Lk41/c;ZLp69/j;Lp69/j;Lp69/b;Lp69/g;Lj6/w;Lp69/j;ZZZZZLf09/s;Lc68/b1;Lf09/cc;ZLe50/br;Lp69/b;Lh9/m;II)V

    goto :goto_2

    :cond_25
    const-string v0, "The chat list was drawn with no navigation entry, as in an overlay or a detail placeholder. Draw it only from destination<AllChatsList> or destination<ChatListOnTop>."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void

    :cond_26
    invoke-virtual {v12}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v12}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_27

    new-instance v50, Ld54/bd6;

    move/from16 p3, p4

    move/from16 p4, p5

    const/16 p5, 0x3

    invoke-direct/range {v50 .. v56}, Ld54/bd6;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZIIB)V

    move-object/from16 v1, v50

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_27
    return-void
.end method

.method public static final C(Lk58/bb;Lcom/anthropic/claude/chat/navigation/Chat;Lj6/w;Ld98/mm;Lp69/g;Lp69/k;Ld98/gm;Lp69/k;Lh9/m;II)V
    .locals 94

    move-object/from16 v8, p8

    move-object/from16 v75, p6

    move-object/from16 v10, p0

    iget-object v0, v10, Lk58/bb;->P:Lp93/p;

    move-object/from16 v47, v0

    iget-object v0, v10, Lk58/bb;->M:Lp93/p;

    move-object/from16 v48, v0

    iget-object v0, v10, Lk58/bb;->L:Le58/bp;

    move-object/from16 v44, v0

    iget-object v0, v10, Lk58/bb;->B:Ll04/b6;

    move-object/from16 v35, v0

    check-cast v8, Lh9/bf;

    const v0, -0x3548e5c8    # -5999900.0f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p9, 0x6

    move/from16 v74, p9

    if-nez v0, :cond_1

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v1, 0x4

    :cond_0
    or-int v74, v1, p9

    :cond_1
    and-int/lit8 v0, p9, 0x30

    move-object/from16 v14, p1

    if-nez v0, :cond_4

    and-int/lit8 v0, p9, 0x40

    if-nez v0, :cond_2

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int v74, v74, v1

    :cond_4
    move/from16 v3, p9

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_6

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int v74, v74, v1

    :cond_6
    and-int/lit8 v16, p10, 0x4

    if-eqz v16, :cond_7

    move/from16 v0, v74

    or-int/lit16 v0, v0, 0xc00

    move/from16 v74, v0

    goto :goto_1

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
    or-int v74, v74, v1

    :cond_9
    :goto_1
    and-int/lit8 v17, p10, 0x8

    if-eqz v17, :cond_a

    move/from16 v0, v74

    or-int/lit16 v0, v0, 0x6000

    move/from16 v74, v0

    goto :goto_2

    :cond_a
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_c

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_b

    const/16 v1, 0x4000

    :cond_b
    or-int v74, v74, v1

    :cond_c
    :goto_2
    and-int/lit8 v18, p10, 0x10

    const/high16 v0, 0x30000

    if-eqz v18, :cond_d

    or-int v74, v74, v0

    goto :goto_3

    :cond_d
    and-int/2addr v0, v3

    if-nez v0, :cond_f

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_e

    const/high16 v1, 0x20000

    :cond_e
    or-int v74, v74, v1

    :cond_f
    :goto_3
    and-int/lit8 v19, p10, 0x20

    const/high16 v0, 0x180000

    if-eqz v19, :cond_10

    or-int v74, v74, v0

    goto :goto_4

    :cond_10
    and-int/2addr v0, v3

    if-nez v0, :cond_12

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_11

    const/high16 v1, 0x100000

    :cond_11
    or-int v74, v74, v1

    :cond_12
    :goto_4
    and-int/lit8 v20, p10, 0x40

    const/high16 v0, 0xc00000

    if-eqz v20, :cond_13

    or-int v74, v74, v0

    goto :goto_5

    :cond_13
    and-int/2addr v0, v3

    if-nez v0, :cond_15

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_14

    const/high16 v1, 0x800000

    :cond_14
    or-int v74, v74, v1

    :cond_15
    :goto_5
    const v0, 0x492493

    and-int v0, v74, v0

    const/4 v1, 0x0

    const v2, 0x492492

    if-eq v0, v2, :cond_16

    const/4 v1, 0x1

    :cond_16
    and-int/lit8 v0, v74, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p8, p9

    if-eqz v0, :cond_12c

    if-eqz v16, :cond_17

    const/16 p3, 0x0

    :cond_17
    if-eqz v17, :cond_18

    const/16 p4, 0x0

    :cond_18
    if-eqz v18, :cond_19

    const/16 p5, 0x0

    :cond_19
    if-eqz v19, :cond_1a

    sget-object v75, Ld98/gk;->J:Ld98/gk;

    :cond_1a
    if-eqz v20, :cond_1b

    const/16 p7, 0x0

    :cond_1b
    iget-object v13, v10, Lk58/bb;->C:Ll04/bf;

    if-nez v13, :cond_1d

    if-eqz p3, :cond_1c

    if-eqz p4, :cond_1c

    if-nez p5, :cond_1d

    :cond_1c
    const-string v0, "A chat was drawn with no navigation entry, as in an overlay. Draw it from destination<Chat>, or as a chat box with heldData, onReopen and reloadedAsNewChat."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void

    :cond_1d
    move-object/from16 v0, v75

    iget-boolean v1, v0, Ld98/gm;->B:Z

    move/from16 v78, v1

    iget-boolean v0, v0, Ld98/gm;->H:Z

    move/from16 v86, v0

    const/4 v0, 0x0

    if-nez p3, :cond_1e

    const/4 v0, 0x1

    :cond_1e
    if-ne v1, v0, :cond_12b

    if-eqz p3, :cond_22

    if-eqz p7, :cond_1f

    iget-object v0, v14, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v0, v0, Ld98/b50;->B:Lk26/g;

    instance-of v0, v0, Lk26/d;

    if-nez v0, :cond_22

    :cond_1f
    iget-object v0, v14, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v0, v0, Ld98/b50;->B:Lk26/g;

    instance-of v1, v0, Lk26/c;

    if-eqz v1, :cond_20

    check-cast v0, Lk26/c;

    goto :goto_6

    :cond_20
    const/4 v0, 0x0

    :goto_6
    if-eqz v0, :cond_21

    iget-object v0, v0, Lk26/c;->B:Ljava/lang/String;

    if-eqz v0, :cond_21

    invoke-static {v0}, Lj78/cf;->BS(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_22

    :cond_21
    const-string v0, "A chat box was drawn on a session, or on a chat whose id isn\'t a UUID, such as a Code project\'s chat. A box shows only a new chat with a UUID id, or a session not created yet with newSessionActions."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void

    :cond_22
    const-class v0, Lf16/ct;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v43

    check-cast v43, Lf16/ct;

    const-class v0, Ld55/h;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v36

    check-cast v36, Ld55/h;

    const-class v0, Lc68/b1;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v27

    check-cast v27, Lc68/b1;

    const-class v0, Le58/b7;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Le58/b7;

    iget-object v0, v14, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v0, v0, Ld98/b50;->B:Lk26/g;

    invoke-static {v0}, Lk26/h;->B1(Lk26/g;)Ljava/lang/String;

    move-result-object v0

    const/16 v28, 0x0

    if-eqz v0, :cond_24

    invoke-static {v0}, Lk32/f5;->B(Ljava/lang/String;)Lk32/f5;

    move-result-object v0

    invoke-virtual/range {v43 .. v43}, Lf16/ct;->F()Z

    move-result v1

    if-nez v1, :cond_23

    const/4 v0, 0x0

    :cond_23
    if-eqz v0, :cond_24

    iget-object v0, v0, Lk32/f5;->B:Ljava/lang/String;

    move-object/from16 v28, v0

    :cond_24
    move-object/from16 v12, v36

    invoke-virtual {v12, v8}, Ld55/h;->B(Lh9/m;)Ljava/lang/String;

    move-result-object v53

    const/16 v51, 0x0

    if-eqz v13, :cond_25

    const/16 v51, 0x1

    :cond_25
    const/4 v7, 0x0

    if-eqz v51, :cond_26

    const v0, -0x6a56284

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v10, Lk58/bb;->N:Lp93/p;

    invoke-static {v0, v8, v7}, Ld98/bb9;->D(Lp93/p;Lh9/m;I)V

    :goto_7
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_8

    :cond_26
    const v0, 0x31f9992a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_7

    :goto_8
    const-class v0, Ld98/b84;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v85

    check-cast v85, Ld98/b84;

    and-int/lit8 v11, v74, 0xe

    const/4 v3, 0x0

    const/4 v4, 0x4

    if-ne v11, v4, :cond_27

    const/4 v3, 0x1

    :cond_27
    and-int/lit8 v37, v74, 0x70

    move/from16 v6, v37

    const/16 v5, 0x20

    if-eq v6, v5, :cond_28

    and-int/lit8 v0, v74, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_29

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_29

    :cond_28
    const/4 v1, 0x1

    :cond_29
    or-int/2addr v3, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-nez v3, :cond_2a

    if-ne v1, v9, :cond_2b

    :cond_2a
    new-instance v1, Le54/ck;

    invoke-direct {v1, v10, v14, v4}, Le54/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2b
    check-cast v1, Lp69/b;

    shr-int/lit8 v0, v74, 0x3

    and-int/lit8 v0, v0, 0xe

    invoke-virtual {v12, v14, v8, v0}, Ld55/h;->F(Lcom/anthropic/claude/chat/navigation/Chat;Lh9/m;I)Lp69/b;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    const/4 v3, 0x0

    if-ne v11, v4, :cond_2c

    const/4 v3, 0x1

    :cond_2c
    or-int/2addr v3, v0

    if-eq v6, v5, :cond_2d

    and-int/lit8 v0, v74, 0x40

    const/4 v2, 0x0

    if-eqz v0, :cond_2e

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2e

    :cond_2d
    const/4 v2, 0x1

    :cond_2e
    or-int/2addr v2, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v2, :cond_2f

    if-ne v15, v9, :cond_30

    :cond_2f
    new-instance v15, Ld37/m;

    move-object/from16 v17, v13

    move-object/from16 v18, v1

    move-object/from16 v19, p0

    move-object/from16 v20, p1

    const/16 v21, 0x1b

    invoke-direct/range {v15 .. v21}, Ld37/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_30
    check-cast v15, Lp69/b;

    iget-object v2, v14, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v0, v2, Ld98/b50;->B:Lk26/g;

    iget-object v2, v2, Ld98/b50;->CN:Ljava/lang/String;

    shl-int/lit8 v56, v74, 0x3

    move/from16 v3, v56

    and-int/lit16 v3, v3, 0x1c00

    move/from16 v87, v3

    invoke-virtual/range {v85 .. v85}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v3, p2

    move-object v4, v15

    move-object v5, v8

    move/from16 v6, v87

    invoke-static/range {v0 .. v6}, Ld98/b84;->C(Lk26/g;Lp69/b;Ljava/lang/String;Lj6/w;Lp69/b;Lh9/m;I)Z

    move-result v0

    move-object/from16 p6, v75

    if-nez v0, :cond_31

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_12d

    new-instance v93, Le58/bf;

    move/from16 p9, p10

    const/16 p10, 0x0

    invoke-direct/range {v93 .. v104}, Le58/bf;-><init>(Lk58/bb;Lcom/anthropic/claude/chat/navigation/Chat;Lj6/w;Ld98/mm;Lp69/g;Lp69/k;Ld98/gm;Lp69/k;IIB)V

    move-object/from16 v1, v93

    invoke-virtual {v0, v1}, Lh9/ct;->J(Lp69/j;)V

    return-void

    :cond_31
    sget-object v0, Lm4/cm;->J:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v79

    check-cast v79, Lk1/p;

    const-class v0, Ld98/b55;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v91

    check-cast v91, Ld98/b55;

    const-class v0, Le58/bc_;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v58

    check-cast v58, Le58/bc_;

    const-class v0, Lg20/b;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v60

    check-cast v60, Lg20/b;

    const-class v0, Le59/h;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v89

    check-cast v89, Le59/h;

    const-class v0, Lh70/x;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v40

    check-cast v40, Lh70/x;

    const-class v0, Le58/cc;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v90

    check-cast v90, Le58/cc;

    const-class v0, Ld55/k;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v76

    check-cast v76, Ld55/k;

    const-class v0, Lh64/n;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v67

    check-cast v67, Lh64/n;

    sget-object v0, Lg74/p;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v70

    check-cast v70, Lp69/b;

    sget-object v0, Lk58/d4;->F:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lp69/b;

    const-class v0, Ll04/c7;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v34

    check-cast v34, Ll04/c7;

    iget-object v15, v14, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-static {v10, v8}, Lcom/anthropic/claude/chat/navigation/d;->B(Lk58/bb;Lh9/m;)Ld98/gd;

    move-result-object v88

    move-object/from16 v5, v76

    invoke-virtual {v5, v8}, Ld55/k;->B(Lh9/m;)Lp69/g;

    move-result-object v50

    const/4 v4, 0x4

    if-eqz v13, :cond_38

    const v0, 0x32199e9b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v2, v50

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-ne v11, v4, :cond_32

    const/4 v1, 0x1

    :cond_32
    or-int/2addr v0, v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_33

    if-ne v3, v9, :cond_34

    :cond_33
    new-instance v3, Ld98/tt;

    const/16 v0, 0x17

    invoke-direct {v3, v2, v10, v13, v0}, Ld98/tt;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_34
    check-cast v3, Lp69/g;

    const-class v0, Le58/b9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le58/b9;

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_35

    if-ne v6, v9, :cond_36

    :cond_35
    new-instance v6, Le54/ck;

    const/16 v0, 0x8

    invoke-direct {v6, v2, v15, v0}, Le54/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_36
    check-cast v6, Lp69/b;

    invoke-static {v15, v3, v6, v8}, Le58/c8;->T(Ld98/b50;Lp69/g;Lp69/b;Lh9/m;)Z

    move-result v0

    if-nez v0, :cond_37

    invoke-virtual {v8}, Lh9/bf;->B4()V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_12d

    new-instance v93, Le58/bf;

    move/from16 p9, p10

    const/16 p10, 0x1

    invoke-direct/range {v93 .. v104}, Le58/bf;-><init>(Lk58/bb;Lcom/anthropic/claude/chat/navigation/Chat;Lj6/w;Ld98/mm;Lp69/g;Lp69/k;Ld98/gm;Lp69/k;IIB)V

    move-object/from16 v1, v93

    invoke-virtual {v0, v1}, Lh9/ct;->J(Lp69/j;)V

    return-void

    :cond_37
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_9

    :cond_38
    const v0, 0x321e882a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_9
    invoke-virtual {v5, v8}, Ld55/k;->L(Lh9/m;)Lp69/b;

    move-result-object v6

    if-nez v6, :cond_39

    const v0, 0x321fdd29

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v41, 0x0

    goto/16 :goto_a

    :cond_39
    const v0, 0x321fdd2a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const-class v0, Lf09/cc;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf09/cc;

    const v0, -0x6a4165d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v5, v10, v8, v11}, Ld55/k;->G(Lk58/bb;Lh9/m;I)Lp69/b;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const v0, -0x6a3a001

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v41

    if-nez v0, :cond_3a

    move-object/from16 v0, v41

    if-ne v0, v9, :cond_3b

    :cond_3a
    new-instance v41, Ld98/b86;

    new-instance v17, Le54/bw;

    move-object/from16 v0, v17

    const/16 v1, 0xb

    invoke-direct {v0, v3, v10, v2, v1}, Le54/bw;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v18, Le32/fn;

    move-object/from16 v0, v18

    invoke-direct {v0, v3}, Le32/fn;-><init>(Ljava/lang/Object;)V

    new-instance v19, Le32/fm;

    move-object/from16 v0, v19

    const/16 v1, 0x12

    invoke-direct {v0, v3, v1}, Le32/fm;-><init>(Ljava/lang/Object;B)V

    new-instance v20, Lb79/bg;

    move-object/from16 v0, v20

    invoke-direct {v0, v3}, Lb79/bg;-><init>(Ljava/lang/Object;)V

    new-instance v21, Lb70/b0;

    move-object/from16 v0, v21

    const/16 v1, 0xd

    invoke-direct {v0, v6, v1}, Lb70/b0;-><init>(Lp69/b;B)V

    move-object/from16 v16, v41

    invoke-direct/range {v16 .. v21}, Ld98/b86;-><init>(Le54/bw;Le32/fn;Le32/fm;Lb79/bg;Lb70/b0;)V

    move-object/from16 v0, v41

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3b
    check-cast v41, Ld98/b86;

    const v0, -0x6b57de56

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Ld54/b26;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    if-eqz v0, :cond_3c

    const/16 v41, 0x0

    :cond_3c
    invoke-virtual {v8}, Lh9/bf;->B4()V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_a
    move-object/from16 v2, v35

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v7, v91

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v55

    if-nez v0, :cond_3d

    move-object/from16 v0, v55

    if-ne v0, v9, :cond_3e

    :cond_3d
    new-instance v55, Lf04/bv;

    new-instance v0, Ld47/p;

    const/4 v1, 0x7

    invoke-direct {v0, v10, v12, v5, v1}, Ld47/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v1, Ld98/q8;

    const/16 v3, 0x13

    invoke-direct {v1, v10, v7, v3}, Ld98/q8;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v3, v55

    invoke-direct {v3, v0, v1}, Lf04/bv;-><init>(Ld47/p;Ld98/q8;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3e
    check-cast v55, Lf04/bv;

    move/from16 v1, v37

    const/16 v0, 0x20

    if-eq v1, v0, :cond_3f

    and-int/lit8 v0, v74, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_40

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_40

    :cond_3f
    const/4 v1, 0x1

    :cond_40
    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const v1, 0xe000

    and-int v1, v74, v1

    const/4 v2, 0x0

    const/16 v3, 0x4000

    if-ne v1, v3, :cond_41

    const/4 v2, 0x1

    :cond_41
    or-int/2addr v0, v2

    const/high16 v1, 0x70000

    and-int v1, v74, v1

    const/4 v2, 0x0

    const/high16 v3, 0x20000

    if-ne v1, v3, :cond_42

    const/4 v2, 0x1

    :cond_42
    or-int/2addr v0, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v73

    if-nez v0, :cond_43

    move-object/from16 v0, v73

    if-ne v0, v9, :cond_44

    :cond_43
    new-instance v0, Le58/bp;

    const/4 v1, 0x1

    invoke-direct {v0, v10, v1}, Le58/bp;-><init>(Lk58/bb;B)V

    new-instance v1, Ld98/q8;

    const/16 v2, 0x12

    invoke-direct {v1, v7, v15, v2}, Ld98/q8;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v2, Ld54/dl;

    move-object/from16 v3, p5

    const/4 v5, 0x2

    invoke-direct {v2, v3, v7, v15, v5}, Ld54/dl;-><init>(Lp69/k;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v3, p4

    invoke-static {v13, v0, v1, v3, v2}, Le58/c8;->D(Ll04/bf;Le58/bp;Ld98/q8;Lp69/g;Ld54/dl;)Le58/ch;

    move-result-object v73

    move-object/from16 v0, v73

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_44
    check-cast v73, Le58/ch;

    invoke-static {v8}, Lg74/q;->D(Lh9/m;)Lg74/b0;

    move-result-object v72

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v40

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v72

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v5, v89

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/4 v1, 0x0

    if-ne v11, v4, :cond_45

    const/4 v1, 0x1

    :cond_45
    or-int/2addr v0, v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v73

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v38

    if-nez v0, :cond_46

    move-object/from16 v0, v38

    if-ne v0, v9, :cond_47

    :cond_46
    new-instance v38, Le58/c5;

    move-object/from16 v16, v38

    move-object/from16 v17, v91

    move-object/from16 v18, v15

    move-object/from16 v19, v40

    move-object/from16 v20, v72

    move-object/from16 v21, v13

    move-object/from16 v22, v73

    move-object/from16 v23, p0

    move-object/from16 v24, v89

    const/16 v25, 0x0

    invoke-direct/range {v16 .. v25}, Le58/c5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v0, v38

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_47
    check-cast v38, Lp69/j;

    invoke-static {v10, v8}, Lk58/b5;->H(Lk58/bb;Lh9/m;)Lh9/dq;

    move-result-object v45

    iget-object v0, v15, Ld98/b50;->B:Lk26/g;

    move-object/from16 v59, v0

    iget-boolean v1, v15, Ld98/b50;->K:Z

    move/from16 v25, v1

    instance-of v0, v0, Lk26/f;

    const/16 v21, 0x0

    if-eqz v0, :cond_48

    move-object/from16 v21, v59

    check-cast v21, Lk26/f;

    :cond_48
    move-object/from16 v3, v35

    if-nez v21, :cond_49

    const v0, 0x326bd892

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v52, 0x0

    goto :goto_b

    :cond_49
    const v0, 0x326bd893

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, v21

    iget-object v0, v0, Lk26/f;->B:Lk26/bk;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/16 v22, 0x0

    if-nez v0, :cond_4a

    const/16 v22, 0x1

    :cond_4a
    invoke-static/range {v45 .. v45}, Lcom/anthropic/claude/chat/navigation/c;->D(Lh9/dq;)Z

    move-result v6

    move/from16 v1, v37

    const/16 v0, 0x20

    if-eq v1, v0, :cond_4b

    and-int/lit8 v0, v74, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_4c

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4c

    :cond_4b
    const/4 v1, 0x1

    :cond_4c
    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v6}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v52

    if-nez v0, :cond_4d

    move-object/from16 v0, v52

    if-ne v0, v9, :cond_4e

    :cond_4d
    new-instance v52, Ld98/bm4;

    new-instance v16, Le58/c3;

    move-object/from16 v17, p0

    move-object/from16 v18, v13

    move-object/from16 v19, v91

    move-object/from16 v20, v15

    invoke-direct/range {v16 .. v22}, Le58/c3;-><init>(Lk58/bb;Ll04/bf;Ld98/b55;Ld98/b50;Lk26/f;Z)V

    move-object/from16 v0, v52

    move-object/from16 v1, v16

    move/from16 v2, v22

    invoke-direct {v0, v2, v1}, Ld98/bm4;-><init>(ZLe58/c3;)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4e
    check-cast v52, Ld98/bm4;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_b
    iget-object v0, v3, Ll04/b6;->D:Lp93/cz;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-static {v0, v8, v1, v2}, Lh9/j;->V(Lp93/cz;Lh9/m;II)Lh9/c6;

    move-result-object v21

    sget-object v0, Lk51/ft;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v80

    move-object/from16 v1, v21

    if-nez v0, :cond_4f

    move-object/from16 v0, v80

    if-ne v0, v9, :cond_50

    :cond_4f
    new-instance v0, Ld98/vd;

    invoke-direct {v0, v6, v1, v2}, Ld98/vd;-><init>(Lp69/b;Lh9/dq;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v80

    move-object/from16 v0, v80

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_50
    check-cast v80, Lh9/dq;

    move-object/from16 v4, v90

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v81

    if-nez v0, :cond_51

    move-object/from16 v0, v81

    if-ne v0, v9, :cond_52

    :cond_51
    new-instance v0, Le54/ck;

    const/4 v6, 0x6

    invoke-direct {v0, v4, v1, v6}, Le54/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v81

    move-object/from16 v0, v81

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_52
    check-cast v81, Lh9/dq;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v82

    move-object/from16 v0, v82

    if-ne v0, v9, :cond_53

    new-instance v0, Ld54/cd;

    const/16 v6, 0x1c

    invoke-direct {v0, v1, v6}, Ld54/cd;-><init>(Lh9/dq;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v82

    move-object/from16 v0, v82

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_53
    check-cast v82, Lh9/dq;

    const/4 v6, 0x0

    invoke-static {v1, v13, v12, v8, v6}, Lk58/dm;->N(Lh9/c6;Ll04/bf;Lp69/b;Lh9/m;I)Lh9/dq;

    move-result-object v77

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v39

    if-nez v0, :cond_54

    move-object/from16 v0, v39

    if-ne v0, v9, :cond_55

    :cond_54
    new-instance v0, Le58/br;

    invoke-direct {v0, v13, v1, v6}, Le58/br;-><init>(Ll04/bf;Lh9/c6;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v39

    move-object/from16 v0, v39

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_55
    check-cast v39, Lh9/dq;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v49

    if-nez v0, :cond_56

    move-object/from16 v0, v49

    if-ne v0, v9, :cond_57

    :cond_56
    new-instance v0, Le58/bv;

    move-object/from16 v1, v77

    move-object/from16 v12, v39

    invoke-direct {v0, v1, v12, v6}, Le58/bv;-><init>(Lh9/dq;Lh9/dq;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v49

    move-object/from16 v0, v49

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_57
    check-cast v49, Lh9/dq;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v46

    if-nez v0, :cond_58

    move-object/from16 v0, v46

    if-ne v0, v9, :cond_59

    :cond_58
    new-instance v0, Le58/br;

    move-object/from16 v1, v21

    const/4 v6, 0x1

    invoke-direct {v0, v13, v1, v6}, Le58/br;-><init>(Ll04/bf;Lh9/c6;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v46

    move-object/from16 v0, v46

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_59
    check-cast v46, Lh9/dq;

    const/16 v54, 0x0

    if-nez v28, :cond_5a

    const v0, 0x32a43069

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_d

    :cond_5a
    const v0, 0x32a4306a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    if-nez v13, :cond_5b

    const v0, -0x73c60cd8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_c

    :cond_5b
    const v0, -0x73c60cd7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget v6, v13, Ll04/bf;->CF:I

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v6}, Lh9/bf;->J(I)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v12, v36

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v54

    if-nez v0, :cond_5c

    move-object/from16 v0, v54

    if-ne v0, v9, :cond_5d

    :cond_5c
    new-instance v54, Ld54/gf;

    move-object/from16 v0, v54

    invoke-direct {v0, v12, v10, v6, v2}, Ld54/gf;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5d
    check-cast v54, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_c
    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_d
    if-nez v54, :cond_5e

    const v0, 0x32a88af5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v42, 0x0

    goto :goto_e

    :cond_5e
    const v0, 0x32a88af6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, 0x7f140be2

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v6

    move-object/from16 v3, v54

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v12, v27

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v42

    if-nez v0, :cond_5f

    move-object/from16 v0, v42

    if-ne v0, v9, :cond_60

    :cond_5f
    new-instance v42, Ld98/ff;

    new-instance v0, Ld98/fd;

    new-instance v1, Le54/ck;

    const/16 v2, 0xb

    invoke-direct {v1, v12, v3, v2}, Le54/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-direct {v0, v6, v1}, Ld98/fd;-><init>(Ljava/lang/String;Lp69/b;)V

    move-object/from16 v1, v42

    const/4 v2, 0x6

    const/4 v6, 0x0

    invoke-direct {v1, v0, v6, v6, v2}, Ld98/ff;-><init>(Ld98/fd;Ld98/fd;Ld98/fh;I)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_60
    check-cast v42, Ld98/ff;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_e
    sget-object v0, Lk58/cc;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v66

    check-cast v66, Lk58/cb;

    if-nez p3, :cond_61

    const v0, -0x69f5ee1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lk58/b0;->H:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    move-object/from16 v1, v72

    invoke-static {v15, v1, v0, v8}, Lcom/anthropic/claude/chat/navigation/c;->S(Ld98/b50;Lg74/b0;ZLh9/m;)Ld98/mm;

    move-result-object v12

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_f

    :cond_61
    const v0, -0x69f6055

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    move-object/from16 v12, p3

    :goto_f
    if-eqz v78, :cond_63

    const v0, -0x69f4c45    # -7.291999E34f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v12, Ld98/mm;->B85:Ld98/cc9;

    if-nez v0, :cond_62

    const v0, 0x32b5c3a6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    :goto_10
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_11

    :cond_62
    const v1, 0x32b5c3a7

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const/4 v1, 0x0

    invoke-static {v0, v8, v1}, Ld74/bm;->BC(Ld98/cc9;Lh9/m;I)V

    goto :goto_10

    :goto_11
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_12

    :cond_63
    const v0, 0x32b6470a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_11

    :goto_12
    const v0, -0x69f3716

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static/range {v59 .. v59}, Ld98/fq;->B7(Ljava/lang/Object;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_12a

    if-eqz v0, :cond_64

    new-instance v83, Ld98/b46;

    move-object/from16 v0, v83

    invoke-direct {v0, v15}, Ld98/b46;-><init>(Ld98/b50;)V

    goto :goto_14

    :cond_64
    iget-object v6, v12, Ld98/mm;->CG:Ld98/cs5;

    if-eqz v6, :cond_129

    if-eqz p7, :cond_65

    const v0, -0x7ee9aab2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v74, 0x12

    and-int/lit8 v0, v0, 0x70

    or-int/lit8 v0, v0, 0x8

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v1, p7

    invoke-interface {v1, v6, v8, v0}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld98/cr4;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_13

    :cond_65
    const v0, -0x7ee8c178

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    if-eqz v13, :cond_128

    iget v0, v13, Ll04/bf;->CF:I

    move/from16 v29, v0

    invoke-static/range {v45 .. v45}, Lcom/anthropic/claude/chat/navigation/c;->D(Lh9/dq;)Z

    move-result v30

    or-int/lit16 v0, v11, 0x6040

    move/from16 v33, v0

    check-cast v26, Ld55/f;

    move-object/from16 v27, p0

    move-object/from16 v28, v6

    move-object/from16 v32, v8

    const/16 v31, 0x0

    invoke-virtual/range {v26 .. v33}, Ld55/f;->B(Lk58/bb;Ld98/cs5;IZLk47/df;Lh9/m;I)Ld98/cr4;

    move-result-object v0

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_13
    new-instance v83, Ld98/b47;

    move-object/from16 v1, v83

    invoke-direct {v1, v15, v0}, Ld98/b47;-><init>(Ld98/b50;Ld98/cr4;)V

    :goto_14
    invoke-virtual {v8}, Lh9/bf;->B4()V

    const v0, -0x69f05b3

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v1, v36

    invoke-virtual {v1, v10, v8, v11}, Ld55/h;->K(Lk58/bb;Lh9/m;I)Lp69/g;

    move-result-object v71

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const v0, -0x69efc13

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v19, v74, 0x7e

    move/from16 v0, v19

    invoke-virtual {v1, v10, v14, v8, v0}, Ld55/h;->J(Lk58/bb;Lcom/anthropic/claude/chat/navigation/Chat;Lh9/m;I)Lp69/b;

    move-result-object v0

    invoke-virtual {v8}, Lh9/bf;->B4()V

    invoke-virtual/range {v43 .. v43}, Lf16/ct;->C()Z

    move-result v20

    move-object/from16 v2, v44

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    move/from16 v3, v20

    invoke-virtual {v8, v3}, Lh9/bf;->M(Z)Z

    move-result v17

    or-int v16, v16, v17

    move/from16 v6, v37

    const/16 v3, 0x20

    if-eq v6, v3, :cond_66

    and-int/lit8 v17, v74, 0x40

    const/16 v18, 0x0

    if-eqz v17, :cond_67

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_67

    :cond_66
    const/16 v18, 0x1

    :cond_67
    or-int v16, v18, v16

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v17

    or-int v16, v16, v17

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v57

    if-nez v16, :cond_68

    move-object/from16 v6, v57

    if-ne v6, v9, :cond_69

    :cond_68
    move/from16 v3, v20

    invoke-static {v3, v14, v1, v2, v0}, Le58/c8;->Z(ZLcom/anthropic/claude/chat/navigation/Chat;Ld55/h;Le58/bp;Lp69/b;)Le89/c7;

    move-result-object v57

    move-object/from16 v0, v57

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_69
    check-cast v57, Le89/c7;

    iget-object v2, v14, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    new-instance v1, Le19/w;

    move-object/from16 v0, v36

    invoke-direct {v1, v0}, Le19/w;-><init>(Ld55/h;)V

    move-object/from16 v0, v53

    move-object/from16 v6, v57

    invoke-static {v2, v6, v0, v1, v8}, Ld98/b97;->CF(Ld98/b50;Le89/c7;Ljava/lang/String;Le19/w;Lh9/m;)Ld98/ff;

    move-result-object v53

    const v0, -0x69e7524

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move/from16 v0, v19

    move-object/from16 v1, v36

    invoke-virtual {v1, v14, v8, v0}, Ld55/h;->H(Lcom/anthropic/claude/chat/navigation/Chat;Lh9/m;I)Lp69/g;

    move-result-object v1

    invoke-virtual {v8}, Lh9/bf;->B4()V

    if-eqz v20, :cond_6a

    const v0, -0x69e634f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const-class v0, Lf16/f0;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf16/f0;

    invoke-virtual {v0}, Lf16/f0;->B()Z

    move-result v6

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_15

    :cond_6a
    const v0, 0x32d1fe44

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v6, 0x0

    :goto_15
    move-object/from16 v2, v44

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v0, v0, v16

    invoke-virtual {v8, v6}, Lh9/bf;->M(Z)Z

    move-result v16

    or-int v0, v0, v16

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v43

    if-nez v0, :cond_6b

    move-object/from16 v0, v43

    if-ne v0, v9, :cond_6d

    :cond_6b
    if-eqz v6, :cond_6c

    new-instance v43, Le89/c3;

    new-instance v0, Le58/c2;

    const/4 v3, 0x1

    invoke-direct {v0, v10, v1, v3}, Le58/c2;-><init>(Lk58/bb;Lp69/g;B)V

    move-object/from16 v1, v43

    invoke-direct {v1, v0}, Le89/c3;-><init>(Le58/c2;)V

    goto :goto_16

    :cond_6c
    sget-object v43, Le89/c2;->CH:Le89/c2;

    :goto_16
    move-object/from16 v0, v43

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6d
    check-cast v43, Le89/c4;

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v69

    if-nez v0, :cond_6e

    move-object/from16 v0, v69

    if-ne v0, v9, :cond_6f

    :cond_6e
    invoke-static {v15, v7, v2}, Le58/c8;->B0(Ld98/b50;Ld98/b55;Le58/bp;)Le89/lp;

    move-result-object v69

    move-object/from16 v0, v69

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6f
    check-cast v69, Le89/lp;

    const-class v0, Ld89/ln;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Ld89/ln;

    sget-object v0, Lg74/p;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lg74/b1;

    invoke-virtual {v15}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, v48

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    move-object/from16 v2, v47

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    move-object/from16 v2, v16

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_70

    if-ne v6, v9, :cond_71

    :cond_70
    move-object/from16 v0, v47

    invoke-static {v0, v13}, Le58/c8;->C(Lp93/p;Ll04/bf;)Lp93/p;

    move-result-object v0

    new-instance v1, Le58/c4;

    move-object/from16 v3, v17

    invoke-direct {v1, v0, v3, v2, v15}, Le58/c4;-><init>(Lp93/p;Ld89/ln;Lg74/b1;Ld98/b50;)V

    const/4 v0, 0x2

    new-array v0, v0, [Lp93/p;

    const/4 v2, 0x0

    aput-object v48, v0, v2

    const/4 v2, 0x1

    aput-object v1, v0, v2

    invoke-static {v0}, Lp93/br;->C([Lp93/p;)Lp93/k;

    move-result-object v6

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_71
    check-cast v6, Lp93/p;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    const/4 v2, 0x0

    if-nez v1, :cond_72

    if-ne v0, v9, :cond_73

    :cond_72
    new-instance v0, Lc69/g;

    const/16 v1, 0x1a

    invoke-direct {v0, v12, v6, v2, v1}, Lc69/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_73
    check-cast v0, Lp69/j;

    invoke-static {v12, v6, v0, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    if-eqz v51, :cond_74

    const v0, -0x69db95e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static/range {v77 .. v77}, Lcom/anthropic/claude/chat/navigation/c;->F(Lh9/dq;)Z

    move-result v0

    invoke-static/range {v45 .. v45}, Lcom/anthropic/claude/chat/navigation/c;->D(Lh9/dq;)Z

    move-result v1

    invoke-static {v0, v1, v8, v2}, Ld98/bb9;->C(ZZLh9/m;I)V

    :goto_17
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_18

    :cond_74
    const v0, 0x32e7a36a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_17

    :goto_18
    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_75

    if-ne v6, v9, :cond_76

    :cond_75
    new-instance v6, Le54/cz;

    const/4 v0, 0x1

    invoke-direct {v6, v12, v0}, Le54/cz;-><init>(Ld98/mm;B)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_76
    check-cast v6, Lp69/b;

    and-int/lit8 v84, v56, 0x70

    move/from16 v1, v84

    invoke-virtual {v10, v6, v8, v1}, Lk58/bb;->S(Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_77

    if-ne v6, v9, :cond_78

    :cond_77
    new-instance v6, Le54/cz;

    const/4 v0, 0x2

    invoke-direct {v6, v12, v0}, Le54/cz;-><init>(Ld98/mm;B)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_78
    check-cast v6, Lp69/b;

    invoke-virtual {v10, v6, v8, v1}, Lk58/bb;->K(Lp69/b;Lh9/m;I)V

    invoke-static {v8}, Lk58/bb;->J(Lh9/m;)Z

    move-result v33

    move-object/from16 v2, v58

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v6, v33

    invoke-virtual {v8, v6}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v47

    if-nez v0, :cond_79

    move-object/from16 v0, v47

    if-ne v0, v9, :cond_7a

    :cond_79
    new-instance v47, Ld38/bc_;

    move-object/from16 v0, v47

    const/16 v1, 0xb

    invoke-direct {v0, v2, v6, v1}, Ld38/bc_;-><init>(Ljava/lang/Object;ZB)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7a
    check-cast v47, Lp69/b;

    invoke-static {v10, v8, v11}, Lk58/d4;->D(Lk58/bb;Lh9/m;I)Lk58/d9;

    move-result-object v31

    if-eqz v13, :cond_7b

    const v0, -0x69d4d1b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v10, v8}, Lk58/bb;->V(Lh9/m;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_19

    :cond_7b
    const v0, 0x32f3f738

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v0, 0x0

    :goto_19
    const-class v1, Ld98/dg3;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Ld98/dg3;

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    move-object/from16 v2, v26

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    move-object/from16 v3, v17

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    move-object/from16 v3, v16

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v48

    if-nez v1, :cond_7c

    move-object/from16 v1, v48

    if-ne v1, v9, :cond_7d

    :cond_7c
    new-instance v48, Le58/cm;

    new-instance v1, Ld54/mt;

    move-object v2, v3

    move-object/from16 v6, v17

    const/4 v3, 0x1

    invoke-direct {v1, v6, v2, v3}, Ld54/mt;-><init>(Ld89/ln;Lg74/b1;B)V

    move-object/from16 v2, v26

    move-object/from16 v6, v48

    invoke-direct {v6, v5, v2, v1}, Le58/cm;-><init>(Le59/h;Ld98/dg3;Lp69/b;)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7d
    check-cast v48, Le58/cm;

    move-object/from16 v3, v35

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v6

    or-int/2addr v1, v6

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v1, :cond_7e

    if-ne v6, v9, :cond_7f

    :cond_7e
    new-instance v1, Le54/bw;

    move-object/from16 v6, v21

    const/4 v2, 0x6

    invoke-direct {v1, v13, v10, v6, v2}, Le54/bw;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v1}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v6

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7f
    check-cast v6, Lh9/dq;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v18

    move/from16 v1, v37

    const/16 v2, 0x20

    if-eq v1, v2, :cond_80

    and-int/lit8 v16, v74, 0x40

    const/16 v17, 0x0

    if-eqz v16, :cond_81

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_81

    :cond_80
    const/16 v17, 0x1

    :cond_81
    or-int v1, v18, v17

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v1, v1, v16

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_82

    if-ne v1, v9, :cond_83

    :cond_82
    new-instance v16, Lc68/bm;

    move-object/from16 v17, v13

    move-object/from16 v18, v15

    move-object/from16 v19, p1

    move-object/from16 v20, v89

    move-object/from16 v22, v6

    const/16 v23, 0x12

    invoke-direct/range {v16 .. v23}, Lc68/bm;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static/range {v16 .. v16}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v1

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_83
    check-cast v1, Lh9/dq;

    invoke-static {v1}, Lcom/anthropic/claude/chat/navigation/c;->J(Lh9/dq;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_84

    invoke-virtual/range {v58 .. v58}, Le58/bc_;->B()Z

    move-result v0

    if-eqz v0, :cond_84

    const/4 v1, 0x1

    :cond_84
    invoke-interface {v6}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/bc_;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v0, v0, v16

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v0, v0, v16

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v0, v0, v16

    move/from16 v2, v25

    invoke-virtual {v8, v2}, Lh9/bf;->M(Z)Z

    move-result v16

    or-int v0, v0, v16

    invoke-virtual {v8, v1}, Lh9/bf;->M(Z)Z

    move-result v16

    or-int v0, v0, v16

    move-object/from16 v2, v40

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v0, v0, v16

    move-object/from16 v2, v72

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v0, v0, v16

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v44

    if-nez v0, :cond_85

    move-object/from16 v0, v44

    if-ne v0, v9, :cond_8a

    :cond_85
    if-nez v13, :cond_87

    :cond_86
    const/16 v44, 0x0

    goto :goto_1a

    :cond_87
    if-eqz v1, :cond_88

    new-instance v44, Ld98/bt2;

    new-instance v0, Le54/bw;

    move-object/from16 v6, v58

    const/4 v1, 0x7

    invoke-direct {v0, v5, v10, v6, v1}, Le54/bw;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v1, v44

    invoke-direct {v1, v0}, Ld98/bt2;-><init>(Le54/bw;)V

    goto :goto_1a

    :cond_88
    new-instance v16, Lc68/bm;

    move-object/from16 v17, p0

    move-object/from16 v18, v13

    move-object/from16 v19, v91

    move-object/from16 v20, v15

    move-object/from16 v21, v40

    move-object/from16 v22, v72

    const/16 v23, 0x13

    invoke-direct/range {v16 .. v23}, Lc68/bm;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-interface {v6}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/bc_;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_89

    const/4 v1, 0x1

    if-ne v0, v1, :cond_86

    :cond_89
    new-instance v44, Ld98/bt1;

    move-object/from16 v0, v16

    move-object/from16 v1, v44

    invoke-direct {v1, v0}, Ld98/bt1;-><init>(Lc68/bm;)V

    :goto_1a
    move-object/from16 v0, v44

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8a
    check-cast v44, Ld98/bt3;

    move-object/from16 v0, v40

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v58

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v39

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v29

    move-object/from16 v19, v58

    if-nez v0, :cond_8b

    move-object/from16 v0, v29

    if-ne v0, v9, :cond_8c

    :cond_8b
    new-instance v29, Ld98/b66;

    move-object/from16 v16, v29

    move-object/from16 v17, v40

    move-object/from16 v18, v72

    move-object/from16 v20, v39

    const/16 v21, 0x1c

    invoke-direct/range {v16 .. v21}, Ld98/b66;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v0, v29

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8c
    check-cast v29, Lp69/b;

    iget-object v0, v15, Ld98/b50;->C:Ljava/lang/String;

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    const/4 v6, 0x0

    if-eqz v0, :cond_8d

    invoke-static {v0}, Lk32/dn;->B(Ljava/lang/String;)Lk32/dn;

    move-result-object v6

    :cond_8d
    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v58

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v40

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v30

    if-nez v0, :cond_8e

    move-object/from16 v0, v30

    if-ne v0, v9, :cond_90

    :cond_8e
    const/16 v30, 0x0

    if-eqz v13, :cond_8f

    iget v0, v13, Ll04/bf;->CF:I

    move/from16 v18, v0

    new-instance v30, Ld98/dk5;

    new-instance v16, Le58/bd;

    move-object/from16 v17, p0

    move-object/from16 v20, v89

    move-object/from16 v21, v91

    move-object/from16 v22, v15

    move-object/from16 v23, v40

    move-object/from16 v24, v72

    invoke-direct/range {v16 .. v24}, Le58/bd;-><init>(Lk58/bb;ILe58/bc_;Le59/h;Ld98/b55;Ld98/b50;Lh70/x;Lg74/b0;)V

    move-object/from16 v0, v16

    move-object/from16 v1, v30

    invoke-direct {v1, v0}, Ld98/dk5;-><init>(Le58/bd;)V

    :cond_8f
    move-object/from16 v0, v30

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_90
    check-cast v30, Ld98/dk5;

    move-object/from16 v6, v76

    if-eqz v13, :cond_91

    if-eqz v25, :cond_91

    const v0, 0x3335a062

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget v0, v13, Ll04/bf;->CF:I

    invoke-virtual {v6, v10, v0, v8, v11}, Ld55/k;->J(Lk58/bb;ILh9/m;I)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_1b

    :cond_91
    const v0, 0x333505f2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v0, 0x1

    :goto_1b
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v27

    move-object/from16 v0, v79

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v3, 0x4

    if-ne v11, v3, :cond_92

    const/4 v1, 0x1

    :cond_92
    or-int/2addr v0, v1

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v63

    if-nez v0, :cond_93

    move-object/from16 v0, v63

    if-ne v0, v9, :cond_94

    :cond_93
    new-instance v63, Ld98/b66;

    move-object/from16 v16, v63

    move-object/from16 v17, v79

    move-object/from16 v18, p0

    move-object/from16 v19, v15

    move-object/from16 v20, v91

    const/16 v21, 0x1d

    invoke-direct/range {v16 .. v21}, Ld98/b66;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v0, v63

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_94
    check-cast v63, Lp69/b;

    if-eqz v13, :cond_95

    move-object/from16 v0, v59

    move-object/from16 v1, v26

    invoke-virtual {v1, v0}, Ld98/dg3;->D(Lk26/g;)Z

    move-result v0

    if-nez v0, :cond_95

    const v0, -0x69ad50e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v6, v8}, Ld55/k;->C(Lh9/m;)Lp69/g;

    move-result-object v0

    invoke-interface {v0, v13}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_1c

    :cond_95
    const v0, 0x33403823

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v0, 0x0

    :goto_1c
    invoke-static {v12, v0}, Ld98/cz;->B1(Ld98/mm;Z)V

    if-eqz v0, :cond_98

    invoke-static/range {v77 .. v77}, Lcom/anthropic/claude/chat/navigation/c;->F(Lh9/dq;)Z

    move-result v0

    if-eqz v0, :cond_98

    invoke-virtual {v12}, Ld98/mm;->RC()Lf60/fq;

    move-result-object v0

    if-eqz v0, :cond_98

    iget-boolean v0, v0, Lf60/fq;->K2:Z

    const/4 v1, 0x1

    if-ne v0, v1, :cond_98

    const v0, 0x33445286

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v1, v50

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v63

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_96

    if-ne v6, v9, :cond_97

    :cond_96
    new-instance v6, Le37/b9;

    move-object/from16 v1, v50

    move-object/from16 v3, v63

    const/4 v0, 0x7

    invoke-direct {v6, v12, v1, v3, v0}, Le37/b9;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_97
    check-cast v6, Lp69/j;

    invoke-static {v8, v12, v6}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_1d

    :cond_98
    const v0, 0x3348228a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_1d
    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v51

    if-nez v0, :cond_99

    move-object/from16 v0, v51

    if-ne v0, v9, :cond_9a

    :cond_99
    new-instance v0, Le54/bw;

    const/16 v1, 0x8

    invoke-direct {v0, v7, v15, v12, v1}, Le54/bw;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0}, Lg10/b;->B(Lp69/b;)Lg10/d;

    move-result-object v51

    move-object/from16 v0, v51

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9a
    check-cast v51, Lh9/dq;

    if-eqz v78, :cond_9b

    if-eqz v13, :cond_9b

    if-eqz v25, :cond_9b

    const v0, 0x334e2528

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget v0, v13, Ll04/bf;->CF:I

    move/from16 v18, v0

    invoke-virtual {v15}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v19

    move-object/from16 v16, v76

    move-object/from16 v17, p0

    move-object/from16 v20, v8

    move/from16 v21, v11

    invoke-virtual/range {v16 .. v21}, Ld55/k;->H(Lk58/bb;ILjava/lang/String;Lh9/m;I)Lp69/b;

    move-result-object v24

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_1e

    :cond_9b
    const v0, 0x334f34a5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v24, 0x0

    :goto_1e
    move-object/from16 v0, v75

    iget-boolean v0, v0, Ld98/gm;->G:Z

    move/from16 v32, v0

    if-eqz v78, :cond_9f

    if-eqz v13, :cond_9f

    if-nez v25, :cond_9c

    const v0, 0x33574503

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v0, 0x1

    goto :goto_1f

    :cond_9c
    const v0, 0x3357a1ef

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget v0, v13, Ll04/bf;->CF:I

    invoke-virtual {v15}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v6, v76

    invoke-virtual {v6, v10, v0, v1, v8}, Ld55/k;->K(Lk58/bb;ILjava/lang/String;Lh9/m;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_1f
    if-eqz v0, :cond_9f

    invoke-static {}, Lj4/k;->B()Lj4/l;

    move-result-object v6

    const/4 v0, 0x0

    if-eqz v6, :cond_9d

    invoke-virtual {v6}, Lj4/l;->G()Lp69/g;

    move-result-object v0

    :cond_9d
    invoke-static {v6}, Lj4/k;->C(Lj4/l;)Lj4/l;

    move-result-object v17

    if-eqz v24, :cond_9e

    :try_start_0
    invoke-interface/range {v24 .. v24}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/lang/Boolean;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v3, 0x1

    if-ne v1, v3, :cond_9e

    const/4 v1, 0x1

    goto :goto_20

    :cond_9e
    const/4 v1, 0x0

    goto :goto_20

    :catchall_0
    move-exception v1

    move-object/from16 v2, v17

    invoke-static {v6, v2, v0}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    throw v1

    :goto_20
    move-object/from16 v3, v17

    invoke-static {v6, v3, v0}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    const/16 v22, 0x1

    if-eqz v1, :cond_a0

    :cond_9f
    const/16 v22, 0x0

    :cond_a0
    move-object/from16 v1, v27

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v23

    if-nez v0, :cond_a1

    move-object/from16 v0, v23

    if-ne v0, v9, :cond_a2

    :cond_a1
    new-instance v23, Le32/dn;

    move-object/from16 v0, v23

    const/16 v3, 0x12

    invoke-direct {v0, v1, v3}, Le32/dn;-><init>(Lh9/c6;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a2
    check-cast v23, Lp69/b;

    invoke-static/range {v45 .. v45}, Lcom/anthropic/claude/chat/navigation/c;->D(Lh9/dq;)Z

    move-result v25

    const v0, -0x6999cf9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, v40

    invoke-virtual {v0, v2}, Lh53/l;->N(Lg74/b0;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lh70/b2;

    const/4 v3, 0x0

    if-eqz v17, :cond_a7

    invoke-static/range {v46 .. v46}, Lcom/anthropic/claude/chat/navigation/c;->H(Lh9/dq;)Z

    move-result v0

    if-eqz v0, :cond_a7

    const v0, 0x16618c4a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_a3

    if-ne v6, v9, :cond_a4

    :cond_a3
    new-instance v6, Le54/df;

    const/16 v0, 0xd

    invoke-direct {v6, v5, v3, v0}, Le54/df;-><init>(Ljava/lang/Object;ZB)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a4
    check-cast v6, Lp70/m;

    check-cast v6, Lp69/g;

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v16

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v16, :cond_a5

    if-ne v0, v9, :cond_a6

    :cond_a5
    new-instance v0, Le54/df;

    const/16 v1, 0xe

    invoke-direct {v0, v5, v1}, Le54/df;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a6
    check-cast v0, Lp70/m;

    check-cast v0, Lp69/g;

    invoke-static {v14, v6, v0}, Lcom/anthropic/claude/chat/navigation/f;->L(Lcom/anthropic/claude/chat/navigation/Chat;Lp69/g;Lp69/g;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_21

    :cond_a7
    const v0, -0x4a2ffe35

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v0, 0x0

    :goto_21
    if-eqz v0, :cond_ae

    const v0, 0x16619da6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_a8

    if-ne v6, v9, :cond_a9

    :cond_a8
    new-instance v6, Le54/df;

    const/16 v0, 0xf

    invoke-direct {v6, v5, v3, v0}, Le54/df;-><init>(Ljava/lang/Object;ZB)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a9
    check-cast v6, Lp70/m;

    check-cast v6, Lp69/g;

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v18

    if-nez v0, :cond_aa

    move-object/from16 v0, v18

    if-ne v0, v9, :cond_ab

    :cond_aa
    new-instance v18, Le54/df;

    move-object/from16 v1, v18

    const/16 v0, 0x10

    invoke-direct {v1, v5, v0, v3}, Le54/df;-><init>(Ljava/lang/Object;BB)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_ab
    check-cast v18, Lp70/m;

    check-cast v18, Lp69/g;

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v16

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v16, :cond_ac

    if-ne v0, v9, :cond_ad

    :cond_ac
    new-instance v0, Le54/df;

    const/16 v1, 0x11

    invoke-direct {v0, v5, v1, v3}, Le54/df;-><init>(Ljava/lang/Object;BC)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_ad
    check-cast v0, Lp70/m;

    check-cast v0, Lp69/g;

    move-object/from16 v1, v17

    invoke-static {v5, v1, v7}, Lcom/anthropic/claude/chat/navigation/f;->Q(Le59/h;Lh70/b2;Ld98/b55;)Ld03/b0;

    move-result-object v21

    move-object/from16 v16, p1

    move-object/from16 v17, v6

    move-object/from16 v19, v0

    move-object/from16 v20, v29

    invoke-static/range {v16 .. v21}, Lcom/anthropic/claude/chat/navigation/f;->Z(Lcom/anthropic/claude/chat/navigation/Chat;Lp69/g;Lp69/g;Lp69/g;Lp69/b;Lp69/g;)Z

    move-result v26

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_22

    :cond_ae
    const v0, -0x4a2de411    # -1.5654349E-6f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v26, 0x0

    :goto_22
    invoke-virtual {v8}, Lh9/bf;->B4()V

    invoke-static/range {v45 .. v45}, Lcom/anthropic/claude/chat/navigation/c;->D(Lh9/dq;)Z

    move-result v0

    if-nez v0, :cond_af

    const/16 v27, 0x0

    if-eqz v86, :cond_b0

    :cond_af
    const/16 v27, 0x1

    :cond_b0
    const/16 v28, 0x0

    if-eqz v31, :cond_b1

    invoke-static/range {v51 .. v51}, Lcom/anthropic/claude/chat/navigation/c;->K(Lh9/dq;)Ld98/cp5;

    move-result-object v0

    invoke-static {v0}, Ld72/n5;->CK(Ld98/cp5;)Lk58/d9;

    move-result-object v0

    move-object/from16 v1, v31

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b1

    const/16 v28, 0x1

    :cond_b1
    move-object/from16 v0, v75

    iget-boolean v0, v0, Ld98/gm;->C:Z

    if-eqz v0, :cond_b4

    const v0, 0x3374957a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v1, v51

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_b2

    if-ne v6, v9, :cond_b3

    :cond_b2
    new-instance v6, Ld54/cd;

    const/16 v0, 0x1b

    invoke-direct {v6, v1, v0}, Ld54/cd;-><init>(Lh9/dq;B)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b3
    check-cast v6, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_23

    :cond_b4
    const v0, 0x3374ed25

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v6, 0x0

    :goto_23
    if-eqz v30, :cond_b5

    move-object/from16 v0, v40

    invoke-virtual {v0, v2}, Lh53/l;->F(Lg74/b0;)Z

    move-result v0

    if-eqz v0, :cond_b5

    invoke-static/range {v45 .. v45}, Lcom/anthropic/claude/chat/navigation/c;->D(Lh9/dq;)Z

    move-result v0

    if-eqz v0, :cond_b5

    invoke-virtual {v15}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Le59/h;->B3(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_b5

    invoke-interface/range {v29 .. v29}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_b6

    :cond_b5
    sget-object v30, Ld98/dk4;->CH:Ld98/dk4;

    :cond_b6
    new-instance v18, Ld98/sq;

    move/from16 v21, v32

    move-object/from16 v29, v6

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v31, 0x4004

    invoke-direct/range {v18 .. v31}, Ld98/sq;-><init>(ZZZZLp69/b;Lp69/b;ZZZZLp69/b;Ld98/dk7;I)V

    invoke-static {v8}, Le58/c8;->H(Lh9/m;)Ld98/bt7;

    move-result-object v45

    invoke-static/range {v49 .. v49}, Lcom/anthropic/claude/chat/navigation/c;->G(Lh9/dq;)Z

    move-result v0

    if-nez v0, :cond_b7

    const/16 v45, 0x0

    :cond_b7
    invoke-static {v8}, Le58/c8;->H(Lh9/m;)Ld98/bt7;

    move-result-object v46

    invoke-static/range {v77 .. v77}, Lcom/anthropic/claude/chat/navigation/c;->F(Lh9/dq;)Z

    move-result v0

    if-eqz v0, :cond_b8

    if-nez v13, :cond_b9

    :cond_b8
    const/16 v46, 0x0

    :cond_b9
    invoke-static {v8}, Lk58/bb;->H(Lh9/m;)Lp69/g;

    move-result-object v49

    move-object/from16 v0, v73

    iget-object v0, v0, Le58/ch;->B:Lp69/j;

    move-object/from16 v50, v0

    invoke-virtual {v15}, Ld98/b50;->P()Lk26/f;

    move-result-object v0

    if-eqz v0, :cond_bb

    invoke-static {v0}, Lk26/h;->B1(Lk26/g;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_bb

    invoke-static {v0}, Lk32/f5;->B(Ljava/lang/String;)Lk32/f5;

    move-result-object v16

    move-object/from16 v0, v16

    iget-object v3, v0, Lk32/f5;->B:Ljava/lang/String;

    move-object/from16 v0, v36

    iget-object v1, v0, Ld55/h;->B:Lf86/r;

    iget-object v0, v0, Ld55/h;->C:Ld98/b55;

    sget-object v6, Lk26/bk;->CF:Lk26/bk;

    invoke-static {v1, v3, v6, v0}, Lb06/l;->C4(Lf86/r;Ljava/lang/String;Lk26/bk;Ld98/b55;)Lcom/anthropic/router/model/Destination;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/chat/navigation/Chat;

    if-nez v0, :cond_ba

    const/16 v16, 0x0

    :cond_ba
    if-eqz v16, :cond_bb

    move-object/from16 v0, v16

    iget-object v0, v0, Lk32/f5;->B:Ljava/lang/String;

    goto :goto_24

    :cond_bb
    const/4 v0, 0x0

    :goto_24
    move-object/from16 v3, v73

    if-nez v0, :cond_bc

    const v0, 0x33d1002a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v17, 0x0

    goto :goto_25

    :cond_bc
    const v1, 0x33d1002b

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-static {v0}, Lk32/f5;->B(Ljava/lang/String;)Lk32/f5;

    move-result-object v0

    iget-object v6, v0, Lk32/f5;->B:Ljava/lang/String;

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v17

    if-nez v0, :cond_bd

    move-object/from16 v0, v17

    if-ne v0, v9, :cond_be

    :cond_bd
    new-instance v17, Le54/cm;

    move-object/from16 v19, v17

    move-object/from16 v20, v73

    move-object/from16 v21, v91

    move-object/from16 v22, v15

    move-object/from16 v23, v6

    const/16 v24, 0x1

    invoke-direct/range {v19 .. v24}, Le54/cm;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v0, v17

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_be
    check-cast v17, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_25
    if-eqz v42, :cond_bf

    move-object/from16 v53, v42

    :cond_bf
    iget-object v0, v3, Le58/ch;->C:Lp69/m;

    move-object/from16 v56, v0

    const v0, -0x695f07c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v1, v36

    invoke-virtual {v1, v10, v8, v11}, Ld55/h;->G(Lk58/bb;Lh9/m;I)Lp69/g;

    move-result-object v35

    invoke-virtual {v8}, Lh9/bf;->B4()V

    invoke-virtual/range {v60 .. v60}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    invoke-virtual {v0}, Lc78/fh;->B()Z

    move-result v0

    const/4 v7, 0x4

    if-eqz v0, :cond_c3

    const v0, 0x33dce740

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x0

    if-ne v11, v7, :cond_c0

    const/4 v0, 0x1

    :cond_c0
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move/from16 v1, v33

    invoke-virtual {v8, v1}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {v34 .. v34}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    invoke-virtual {v8, v1}, Lh9/bf;->J(I)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v16

    if-nez v0, :cond_c1

    move-object/from16 v0, v16

    if-ne v0, v9, :cond_c2

    :cond_c1
    new-instance v16, Ld55/hb;

    move-object/from16 v29, v16

    move-object/from16 v30, p0

    move-object/from16 v31, v36

    move-object/from16 v32, v13

    invoke-direct/range {v29 .. v34}, Ld55/hb;-><init>(Lk58/bb;Ld55/h;Ll04/bf;ZLl04/c7;)V

    move-object/from16 v0, v16

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c2
    check-cast v16, Lp69/j;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_26

    :cond_c3
    const v0, 0x33e0723e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v16, 0x0

    :goto_26
    const v2, -0x252ec1ec

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    const-class v6, Lk73/dt;

    invoke-static {v6, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk73/dt;

    invoke-virtual {v0}, Lk73/dt;->C()Z

    move-result v0

    const/4 v3, 0x0

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    move-object/from16 v5, v36

    if-eqz v0, :cond_c7

    const v0, 0x33e21cdb

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-ne v11, v7, :cond_c4

    const/4 v1, 0x1

    :cond_c4
    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v65

    if-nez v0, :cond_c5

    move-object/from16 v0, v65

    if-ne v0, v9, :cond_c6

    :cond_c5
    new-instance v65, Le58/bg;

    move-object/from16 v0, v65

    invoke-direct {v0, v5, v10, v3}, Le58/bg;-><init>(Ld55/h;Lk58/bb;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c6
    check-cast v65, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_27

    :cond_c7
    const v0, 0x33e361fe

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v65, 0x0

    :goto_27
    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-static {v6, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk73/dt;

    invoke-virtual {v0}, Lk73/dt;->C()Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    const/4 v3, 0x1

    if-eqz v0, :cond_cb

    const v0, 0x33e52c93

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-ne v11, v7, :cond_c8

    const/4 v1, 0x1

    :cond_c8
    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v92

    if-nez v0, :cond_c9

    move-object/from16 v0, v92

    if-ne v0, v9, :cond_ca

    :cond_c9
    new-instance v92, Le58/bg;

    move-object/from16 v0, v92

    invoke-direct {v0, v5, v10, v3}, Le58/bg;-><init>(Ld55/h;Lk58/bb;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_ca
    check-cast v92, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_28

    :cond_cb
    const v0, 0x33e68fbe

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v92, 0x0

    :goto_28
    invoke-virtual {v15}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    move/from16 v1, v84

    invoke-virtual {v10, v0, v8, v1}, Lk58/bb;->Q(Ljava/lang/String;Lh9/m;I)Lp69/j;

    move-result-object v61

    const v0, -0x694b099

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, v59

    move-object/from16 v1, v76

    invoke-virtual {v1, v10, v0, v8, v11}, Ld55/k;->M(Lk58/bb;Lk26/g;Lh9/m;I)Lp69/g;

    move-result-object v68

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v0, 0x0

    if-ne v11, v7, :cond_cc

    const/4 v0, 0x1

    :cond_cc
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v33

    const/4 v6, 0x0

    if-nez v0, :cond_cd

    move-object/from16 v0, v33

    if-ne v0, v9, :cond_ce

    :cond_cd
    new-instance v33, Le58/bh;

    move-object/from16 v0, v33

    invoke-direct {v0, v10, v4, v12, v6}, Le58/bh;-><init>(Lk58/bb;Le58/cc;Ld98/mm;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_ce
    check-cast v33, Lp69/g;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_cf

    const/4 v0, 0x1

    :cond_cf
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v34

    if-nez v0, :cond_d0

    move-object/from16 v0, v34

    if-ne v0, v9, :cond_d1

    :cond_d0
    new-instance v34, Le58/bj;

    move-object/from16 v0, v34

    invoke-direct {v0, v10, v4, v6}, Le58/bj;-><init>(Lk58/bb;Le58/cc;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d1
    check-cast v34, Lp69/g;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_d2

    const/4 v0, 0x1

    :cond_d2
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v42

    if-nez v0, :cond_d3

    move-object/from16 v0, v42

    if-ne v0, v9, :cond_d4

    :cond_d3
    new-instance v42, Le58/bh;

    move-object/from16 v0, v42

    invoke-direct {v0, v10, v4, v12, v3}, Le58/bh;-><init>(Lk58/bb;Le58/cc;Ld98/mm;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d4
    check-cast v42, Lp69/g;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_d5

    const/4 v0, 0x1

    :cond_d5
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v59

    if-nez v0, :cond_d6

    move-object/from16 v0, v59

    if-ne v0, v9, :cond_d7

    :cond_d6
    new-instance v59, Le58/bj;

    move-object/from16 v0, v59

    invoke-direct {v0, v10, v4, v3}, Le58/bj;-><init>(Lk58/bb;Le58/cc;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d7
    check-cast v59, Lp69/g;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_d8

    const/4 v0, 0x1

    :cond_d8
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v60

    if-nez v0, :cond_d9

    move-object/from16 v0, v60

    if-ne v0, v9, :cond_da

    :cond_d9
    new-instance v60, Le54/ck;

    move-object/from16 v0, v60

    const/4 v1, 0x5

    invoke-direct {v0, v10, v4, v1}, Le54/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_da
    check-cast v60, Lp69/b;

    move-object/from16 v2, v38

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v64

    if-nez v0, :cond_db

    move-object/from16 v0, v64

    if-ne v0, v9, :cond_dc

    :cond_db
    new-instance v64, Ld98/q6;

    move-object/from16 v0, v64

    const/4 v1, 0x2

    invoke-direct {v0, v2, v12, v1}, Ld98/q6;-><init>(Lp69/j;Ld98/mm;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_dc
    check-cast v64, Lp69/g;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v1, v40

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v72

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v6, v91

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/4 v1, 0x0

    if-ne v11, v7, :cond_dd

    const/4 v1, 0x1

    :cond_dd
    or-int/2addr v0, v1

    move-object/from16 v1, v58

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v89

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v51

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v47

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v48

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v62

    if-nez v0, :cond_de

    move-object/from16 v0, v62

    if-ne v0, v9, :cond_df

    :cond_de
    new-instance v62, Le58/bk;

    move-object/from16 v19, v62

    move-object/from16 v20, v13

    move-object/from16 v21, v40

    move-object/from16 v22, v72

    move-object/from16 v23, p0

    move-object/from16 v24, v58

    move-object/from16 v25, v89

    move-object/from16 v26, v91

    move-object/from16 v27, v15

    move-object/from16 v28, v12

    move-object/from16 v29, v47

    move-object/from16 v30, v48

    move-object/from16 v31, v51

    const/16 v32, 0x0

    invoke-direct/range {v19 .. v32}, Le58/bk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v0, v62

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_df
    check-cast v62, Lp69/b;

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v28

    if-nez v0, :cond_e0

    move-object/from16 v0, v28

    if-ne v0, v9, :cond_e1

    :cond_e0
    new-instance v28, Le32/dw;

    move-object/from16 v1, v28

    const/4 v0, 0x1

    invoke-direct {v1, v2, v0}, Le32/dw;-><init>(Lp69/j;B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e1
    check-cast v28, Lp69/g;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_e2

    const/4 v0, 0x1

    :cond_e2
    move-object/from16 v1, v71

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v25

    if-nez v0, :cond_e3

    move-object/from16 v0, v25

    if-ne v0, v9, :cond_e4

    :cond_e3
    new-instance v25, Le58/c2;

    move-object/from16 v0, v25

    move-object/from16 v1, v71

    const/4 v2, 0x0

    invoke-direct {v0, v10, v1, v2}, Le58/c2;-><init>(Lk58/bb;Lp69/g;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e4
    check-cast v25, Lp69/g;

    move-object/from16 v0, v67

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v1, v70

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v27

    if-nez v0, :cond_e5

    move-object/from16 v0, v27

    if-ne v0, v9, :cond_e6

    :cond_e5
    new-instance v27, Le4/cp;

    move-object/from16 v0, v70

    move-object/from16 v2, v27

    move-object/from16 v3, v67

    const/4 v1, 0x7

    invoke-direct {v2, v3, v0, v1}, Le4/cp;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e6
    check-cast v27, Lp69/g;

    move-object/from16 v0, v73

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v19

    or-int v0, v0, v19

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v19

    or-int v0, v0, v19

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v19

    or-int v0, v0, v19

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v19

    if-nez v0, :cond_e7

    move-object/from16 v0, v19

    if-ne v0, v9, :cond_e8

    :cond_e7
    new-instance v19, Le58/bl;

    move-object/from16 v20, v73

    move-object/from16 v21, v91

    move-object/from16 v22, v15

    move-object/from16 v23, v12

    const/16 v24, 0x0

    invoke-direct/range {v19 .. v24}, Le58/bl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v0, v19

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e8
    check-cast v19, Lp69/b;

    move-object/from16 v0, v39

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {v8, v1}, Lh9/bf;->M(Z)Z

    move-result v20

    or-int v0, v0, v20

    move-object/from16 v3, v58

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v20

    or-int v0, v0, v20

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v47

    if-nez v0, :cond_e9

    move-object/from16 v0, v47

    if-ne v0, v9, :cond_ea

    :cond_e9
    new-instance v47, Le54/ck;

    move-object/from16 v0, v39

    move-object/from16 v1, v47

    const/4 v2, 0x7

    invoke-direct {v1, v3, v0, v2}, Le54/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_ea
    check-cast v47, Lp69/b;

    move-object/from16 v2, v73

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v20

    or-int v0, v0, v20

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v20

    or-int v0, v0, v20

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v48

    if-nez v0, :cond_eb

    move-object/from16 v0, v48

    if-ne v0, v9, :cond_ec

    :cond_eb
    new-instance v48, Ld47/p;

    move-object/from16 v0, v48

    const/4 v1, 0x5

    invoke-direct {v0, v2, v6, v15, v1}, Ld47/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_ec
    check-cast v48, Lp69/g;

    move-object/from16 v6, v66

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v24

    if-nez v0, :cond_ed

    move-object/from16 v0, v24

    if-ne v0, v9, :cond_ee

    :cond_ed
    new-instance v24, Le58/bm;

    move-object/from16 v0, v24

    const/4 v1, 0x0

    invoke-direct {v0, v6, v1}, Le58/bm;-><init>(Lk58/cb;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_ee
    check-cast v24, Lp69/b;

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_ef

    if-ne v2, v9, :cond_f0

    :cond_ef
    new-instance v2, Le58/bm;

    const/4 v0, 0x1

    invoke-direct {v2, v6, v0}, Le58/bm;-><init>(Lk58/cb;B)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_f0
    check-cast v2, Lp69/b;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_f1

    const/4 v0, 0x1

    :cond_f1
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v20

    or-int v0, v0, v20

    move/from16 v1, v37

    const/16 v6, 0x20

    if-eq v1, v6, :cond_f2

    and-int/lit8 v20, v74, 0x40

    const/16 v21, 0x0

    if-eqz v20, :cond_f3

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_f3

    :cond_f2
    const/16 v21, 0x1

    :cond_f3
    or-int v0, v0, v21

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v20

    if-nez v0, :cond_f4

    move-object/from16 v0, v20

    if-ne v0, v9, :cond_f5

    :cond_f4
    new-instance v20, Ld47/p;

    move-object/from16 v1, v20

    const/4 v0, 0x6

    invoke-direct {v1, v10, v4, v14, v0}, Ld47/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_f5
    check-cast v20, Lp69/g;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_f6

    const/4 v0, 0x1

    :cond_f6
    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v21

    or-int v0, v0, v21

    move/from16 v1, v37

    if-eq v1, v6, :cond_f7

    and-int/lit8 v21, v74, 0x40

    const/16 v22, 0x0

    if-eqz v21, :cond_f8

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_f8

    :cond_f7
    const/16 v22, 0x1

    :cond_f8
    or-int v0, v0, v22

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v21

    if-nez v0, :cond_f9

    move-object/from16 v0, v21

    if-ne v0, v9, :cond_fa

    :cond_f9
    new-instance v21, Le58/bn;

    move-object/from16 v1, v21

    const/4 v0, 0x0

    invoke-direct {v1, v10, v5, v14, v0}, Le58/bn;-><init>(Lk58/bb;Ld55/h;Lcom/anthropic/claude/chat/navigation/Chat;B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_fa
    check-cast v21, Lp69/g;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_fb

    const/4 v0, 0x1

    :cond_fb
    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v22

    or-int v0, v0, v22

    move/from16 v1, v37

    if-eq v1, v6, :cond_fc

    and-int/lit8 v22, v74, 0x40

    const/16 v23, 0x0

    if-eqz v22, :cond_fd

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_fd

    :cond_fc
    const/16 v23, 0x1

    :cond_fd
    or-int v0, v0, v23

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v22

    if-nez v0, :cond_fe

    move-object/from16 v0, v22

    if-ne v0, v9, :cond_ff

    :cond_fe
    new-instance v22, Le58/bn;

    move-object/from16 v1, v22

    const/4 v0, 0x1

    invoke-direct {v1, v10, v5, v14, v0}, Le58/bn;-><init>(Lk58/bb;Ld55/h;Lcom/anthropic/claude/chat/navigation/Chat;B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_ff
    check-cast v22, Lp69/g;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_100

    const/4 v0, 0x1

    :cond_100
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v66

    if-nez v0, :cond_101

    move-object/from16 v0, v66

    if-ne v0, v9, :cond_102

    :cond_101
    new-instance v66, Le58/bp;

    move-object/from16 v0, v66

    const/4 v1, 0x0

    invoke-direct {v0, v10, v1}, Le58/bp;-><init>(Lk58/bb;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_102
    check-cast v66, Lp69/g;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_103

    const/4 v0, 0x1

    :cond_103
    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v23

    or-int v0, v0, v23

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v67

    if-nez v0, :cond_104

    move-object/from16 v0, v67

    if-ne v0, v9, :cond_105

    :cond_104
    new-instance v67, Le4/cp;

    move-object/from16 v0, v67

    const/16 v5, 0x8

    invoke-direct {v0, v10, v13, v5}, Le4/cp;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_105
    check-cast v67, Lp69/g;

    move-object/from16 v5, v79

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v13

    const/4 v0, 0x0

    if-ne v11, v7, :cond_106

    const/4 v0, 0x1

    :cond_106
    or-int/2addr v13, v0

    move/from16 v0, v37

    if-eq v0, v6, :cond_108

    and-int/lit8 v0, v74, 0x40

    if-eqz v0, :cond_107

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_108

    :cond_107
    const/4 v0, 0x0

    goto :goto_29

    :cond_108
    const/4 v0, 0x1

    :goto_29
    or-int/2addr v0, v13

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_109

    if-ne v13, v9, :cond_10a

    :cond_109
    new-instance v13, Le54/bw;

    invoke-direct {v13, v5, v10, v14}, Le54/bw;-><init>(Lk1/p;Lk58/bb;Lcom/anthropic/claude/chat/navigation/Chat;)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_10a
    check-cast v13, Lp69/b;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_10b

    const/4 v0, 0x1

    :cond_10b
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v0, v14

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v0, v14

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-nez v0, :cond_10c

    if-ne v14, v9, :cond_10d

    :cond_10c
    new-instance v14, Le58/bh;

    const/4 v0, 0x2

    invoke-direct {v14, v10, v4, v12, v0}, Le58/bh;-><init>(Lk58/bb;Le58/cc;Ld98/mm;B)V

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_10d
    check-cast v14, Lp69/g;

    const/4 v0, 0x0

    if-ne v11, v7, :cond_10e

    const/4 v0, 0x1

    :cond_10e
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v23

    or-int v0, v0, v23

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v23

    or-int v0, v0, v23

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v71

    const/16 v5, 0x1d

    if-nez v0, :cond_10f

    move-object/from16 v0, v71

    if-ne v0, v9, :cond_110

    :cond_10f
    new-instance v71, Ld37/bn;

    move-object/from16 v0, v71

    invoke-direct {v0, v10, v4, v12, v5}, Ld37/bn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_110
    check-cast v71, Lp69/j;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v23

    or-int v0, v0, v23

    const/16 v23, 0x0

    if-ne v11, v7, :cond_111

    const/16 v23, 0x1

    :cond_111
    or-int v0, v0, v23

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v72

    if-nez v0, :cond_112

    move-object/from16 v0, v72

    if-ne v0, v9, :cond_113

    :cond_112
    new-instance v72, Le54/bw;

    move-object/from16 v0, v72

    const/16 v1, 0xa

    invoke-direct {v0, v12, v4, v10, v1}, Le54/bw;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_113
    check-cast v72, Lp69/b;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v23

    or-int v0, v0, v23

    const/16 v23, 0x0

    if-ne v11, v7, :cond_114

    const/16 v23, 0x1

    :cond_114
    or-int v23, v0, v23

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v23, :cond_115

    if-ne v0, v9, :cond_116

    :cond_115
    new-instance v0, Le58/bh;

    invoke-direct {v0, v12, v4, v10}, Le58/bh;-><init>(Ld98/mm;Le58/cc;Lk58/bb;)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_116
    check-cast v0, Lp69/g;

    new-instance v26, Ld98/d9;

    move-object/from16 v29, v42

    move-object/from16 v30, v59

    move-object/from16 v31, v60

    move-object/from16 v32, v64

    move-object/from16 v36, v41

    move-object/from16 v37, v25

    move-object/from16 v38, v16

    move-object/from16 v39, v57

    move-object/from16 v40, v43

    move-object/from16 v41, v27

    move-object/from16 v27, v33

    move-object/from16 v33, v62

    move-object/from16 v42, v19

    move-object/from16 v43, v55

    move-object/from16 v51, v17

    move-object/from16 v55, v69

    move-object/from16 v57, v65

    move-object/from16 v58, v92

    move-object/from16 v59, v24

    move-object/from16 v60, v2

    move-object/from16 v62, v20

    move-object/from16 v64, v21

    move-object/from16 v65, v22

    move-object/from16 v69, v13

    move-object/from16 v70, v14

    move-object/from16 v73, v0

    move-object/from16 v1, v28

    move-object/from16 v28, v34

    move-object/from16 v34, v1

    invoke-direct/range {v26 .. v73}, Ld98/d9;-><init>(Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lp69/g;Ld98/b86;Lp69/g;Lp69/j;Le89/c7;Le89/c4;Lp69/g;Lp69/b;Lf04/bw;Ld98/bt3;Ld98/bt7;Ld98/bt7;Lp69/b;Lp69/g;Lp69/g;Lp69/j;Lp69/g;Ld98/bm4;Ld98/ff;Lp69/b;Le89/lq;Lp69/m;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lp69/g;Lp69/b;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/j;Lp69/b;Lp69/g;)V

    invoke-static/range {v77 .. v77}, Lcom/anthropic/claude/chat/navigation/c;->F(Lh9/dq;)Z

    move-result v0

    if-nez v0, :cond_117

    const/16 v28, 0x0

    if-nez v78, :cond_118

    invoke-virtual/range {v75 .. v75}, Ld98/gm;->C()Z

    move-result v0

    if-eqz v0, :cond_118

    :cond_117
    const/16 v28, 0x1

    :cond_118
    const/4 v6, 0x0

    if-nez v78, :cond_11a

    const v0, 0x341376cf

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lk41/c;->J:Lk41/c;

    iget-object v0, v10, Lk58/bb;->F:Lp69/b;

    if-nez v86, :cond_119

    const/4 v0, 0x0

    :cond_119
    invoke-static {v0}, Lk26/h;->B9(Lp69/b;)Lk41/c;

    move-result-object v0

    sget-object v1, Lk58/x;->D:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk58/cz;

    invoke-static {v0, v1}, Lk58/x;->F(Lk41/c;Lk58/cz;)Lk41/c;

    move-result-object v30

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_2a

    :cond_11a
    const v0, 0x3415ebe4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v2, v79

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-ne v11, v7, :cond_11b

    const/4 v1, 0x1

    :cond_11b
    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_11c

    if-ne v3, v9, :cond_11d

    :cond_11c
    new-instance v3, Le54/ck;

    const/16 v0, 0x9

    invoke-direct {v3, v2, v10, v0}, Le54/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11d
    check-cast v3, Lp69/b;

    move/from16 v0, v84

    invoke-virtual {v10, v3, v8, v0, v6}, Lk58/bb;->C(Lp69/b;Lh9/m;II)Lk41/c;

    move-result-object v0

    sget-object v1, Lk58/x;->D:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk58/cz;

    invoke-static {v0, v1}, Lk58/x;->F(Lk41/c;Lk58/cz;)Lk41/c;

    move-result-object v30

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_2a
    invoke-virtual/range {v76 .. v76}, Ld55/k;->D()V

    sget-object v35, Ld37/dt;->B:Li9/d;

    iget-object v0, v10, Lk58/bb;->M:Lp93/p;

    move-object/from16 v4, v77

    move-object/from16 v36, v0

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x380000

    and-int v1, v74, v1

    const/4 v2, 0x0

    const/high16 v3, 0x100000

    if-ne v1, v3, :cond_11e

    const/4 v2, 0x1

    :cond_11e
    or-int/2addr v0, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_11f

    if-ne v3, v9, :cond_120

    :cond_11f
    new-instance v3, Le54/ck;

    move-object/from16 v0, v75

    const/16 v1, 0xa

    invoke-direct {v3, v4, v0, v1}, Le54/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_120
    check-cast v3, Lp69/b;

    move-object/from16 v1, v80

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_121

    if-ne v4, v9, :cond_122

    :cond_121
    new-instance v4, Ld54/cd;

    invoke-direct {v4, v1, v5}, Ld54/cd;-><init>(Lh9/dq;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_122
    check-cast v4, Lp69/b;

    move-object/from16 v7, v81

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_123

    if-ne v5, v9, :cond_124

    :cond_123
    new-instance v5, Le58/bq;

    invoke-direct {v5, v7, v6}, Le58/bq;-><init>(Lh9/dq;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_124
    check-cast v5, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_125

    new-instance v0, Le58/bq;

    move-object/from16 v1, v82

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Le58/bq;-><init>(Lh9/dq;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_125
    check-cast v0, Lp69/b;

    new-instance v27, Ld98/cw;

    move-object/from16 v29, v3

    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v33, v0

    const/16 v34, 0x1

    invoke-direct/range {v27 .. v36}, Ld98/cw;-><init>(ZLp69/b;Lk41/c;Lp69/b;Lp69/b;Lp69/b;ZLi9/d;Lp93/p;)V

    if-nez p3, :cond_126

    const v0, 0x341f9006

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, v76

    invoke-virtual {v0, v10, v15, v8}, Ld55/k;->F(Lk58/bb;Ld98/b50;Lh9/m;)Li50/dg;

    move-result-object v0

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_2b

    :cond_126
    const v0, 0x34202ee5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v0, 0x0

    :goto_2b
    new-instance v29, Ld98/cq6;

    move-object/from16 v1, v29

    invoke-direct {v1, v0}, Ld98/cq6;-><init>(Li50/dg;)V

    new-instance v24, Ld98/sp;

    move-object/from16 v25, v18

    move-object/from16 v28, v88

    move-object/from16 v30, v75

    invoke-direct/range {v24 .. v30}, Ld98/sp;-><init>(Ld98/sq;Ld98/d9;Ld98/cw;Ld98/gd;Ld98/cq6;Ld98/gm;)V

    invoke-static {v8}, Lk67/bc_;->Q(Lh9/m;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_127

    invoke-static/range {v77 .. v77}, Lcom/anthropic/claude/chat/navigation/c;->F(Lh9/dq;)Z

    move-result v0

    if-nez v0, :cond_127

    if-eqz v78, :cond_127

    iget-object v0, v12, Ld98/mm;->PV:Le92/bk;

    invoke-virtual {v0}, Le92/bk;->B()Z

    move-result v0

    if-nez v0, :cond_127

    const/4 v1, 0x0

    :cond_127
    move-object/from16 v0, v24

    invoke-static {v0, v1, v8}, Lcom/anthropic/claude/chat/navigation/c;->M(Ld98/sp;ZLh9/m;)Ld98/sp;

    move-result-object v4

    move/from16 v0, v87

    or-int/lit16 v9, v0, 0x180

    move-object/from16 v2, v85

    move-object/from16 v3, v83

    move-object/from16 v6, p2

    move-object v7, v12

    const/4 v5, 0x0

    invoke-virtual/range {v2 .. v9}, Ld98/b84;->B(Ld98/b48;Ld98/sp;Lf04/dr;Lj6/w;Ld98/mm;Lh9/m;I)V

    goto :goto_2c

    :cond_128
    const-string v0, "A Code session that isn\'t created yet was drawn as a chat box with no newSessionActions."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void

    :cond_129
    const-string v0, "ChatScreenParams.opening(data): the params open a session not created yet, but data.newSessionStart is null. Pass the ChatScreenData built from these same params."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void

    :cond_12a
    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_12b
    const-string v0, "A chat box needs both heldData and a box\'s placement, and a page neither."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void

    :cond_12c
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2c
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_12d

    new-instance v93, Le58/bf;

    move/from16 p9, p10

    const/16 p10, 0x2

    invoke-direct/range {v93 .. v104}, Le58/bf;-><init>(Lk58/bb;Lcom/anthropic/claude/chat/navigation/Chat;Lj6/w;Ld98/mm;Lp69/g;Lp69/k;Ld98/gm;Lp69/k;IIB)V

    move-object/from16 v1, v93

    invoke-virtual {v0, v1}, Lh9/ct;->J(Lp69/j;)V

    :cond_12d
    return-void
.end method

.method public static final D(Lh9/dq;)Z
    .locals 1

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public static final F(Lh9/dq;)Z
    .locals 1

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public static final G(Lh9/dq;)Z
    .locals 1

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public static final H(Lh9/dq;)Z
    .locals 1

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public static final J(Lh9/dq;)Z
    .locals 1

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public static final K(Lh9/dq;)Ld98/cp5;
    .locals 1

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld98/cp5;

    return-object v0
.end method

.method public static final L(Lk58/bb;ILe58/bc_;Le59/h;Lp69/g;Lp69/j;)V
    .locals 5

    iget-object v0, p0, Lk58/bb;->B:Ll04/b6;

    iget-object v0, v0, Ll04/b6;->D:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ll04/cp;

    invoke-virtual {v3, p1}, Ll04/cp;->W(I)Ll04/fq;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v1, v0, Ll04/fq;->B:Ljava/lang/String;

    :cond_0
    const/4 v0, 0x0

    if-eqz v1, :cond_1

    const-string v0, "chats"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_1
    if-nez v0, :cond_2

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p5, v3, v0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    invoke-interface {p4, p5}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_2
    new-instance v3, Ld54/hh;

    const/16 v0, 0xb

    invoke-direct {v3, p0, v0}, Ld54/hh;-><init>(Lk58/bb;B)V

    new-instance v0, Le58/c6;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, p3, v1, v2}, Le58/c6;-><init>(Ljava/lang/Object;ZB)V

    new-instance v1, Ld54/zh;

    const/4 v2, 0x3

    invoke-direct {v1, p2, v2}, Ld54/zh;-><init>(Le58/bc_;B)V

    new-instance v2, Le46/l;

    const/4 v4, 0x2

    invoke-direct {v2, p4, v4}, Le46/l;-><init>(Lp69/g;B)V

    invoke-static {v3, v2, v0, v1}, Le58/c8;->X(Lp69/b;Lp69/g;Lp69/g;Lp69/b;)Z

    move-result v0

    invoke-virtual {v3}, Ld54/hh;->invoke()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p5, v1, v0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    invoke-interface {p4, p5}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static final M(Ld98/sp;ZLh9/m;)Ld98/sp;
    .locals 4

    const/4 v0, 0x0

    new-array v3, v0, [Ljava/lang/Object;

    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    move-object v1, p2

    check-cast v1, Lh9/bf;

    invoke-virtual {v1, p1}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    check-cast p2, Lh9/bf;

    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_0

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v2, v0, :cond_1

    :cond_0
    new-instance v2, Ld38/bc_;

    const/16 v0, 0xc

    invoke-direct {v2, p0, p1, v0}, Ld38/bc_;-><init>(Ljava/lang/Object;ZB)V

    invoke-virtual {p2, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v2, Lp69/b;

    invoke-static {v3, p0, v2, p2}, Lk58/dm;->L([Ljava/lang/Object;Ljava/lang/Object;Lp69/b;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld98/sp;

    return-object v0
.end method

.method public static final N(Lk58/bb;Ll04/cp;ZILp69/g;Ld98/cp5;Ld98/b55;Lp69/b;Lp69/g;Le58/cm;Ljava/lang/Boolean;)Ljava/util/List;
    .locals 36

    .line 1
    new-instance v4, Ld52/b9;

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v1, p7

    .line 6
    .line 7
    const/16 v2, 0xb

    .line 8
    .line 9
    invoke-direct {v4, v0, v1, v2}, Ld52/b9;-><init>(ZLp69/b;B)V

    .line 10
    .line 11
    .line 12
    move-object/from16 v8, p1

    .line 13
    .line 14
    move/from16 v12, p3

    .line 15
    .line 16
    invoke-virtual {v8, v12}, Ll04/cp;->W(I)Ll04/fq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v1, v0, Ll04/fq;->B:Ljava/lang/String;

    .line 24
    .line 25
    :cond_0
    new-instance v3, Le58/c6;

    .line 26
    .line 27
    move-object/from16 v0, p0

    .line 28
    .line 29
    iget-object v9, v0, Lk58/bb;->B:Ll04/b6;

    .line 30
    .line 31
    const/4 v0, 0x2

    .line 32
    const/4 v7, 0x0

    .line 33
    invoke-direct {v3, v9, v0, v7}, Le58/c6;-><init>(Ljava/lang/Object;BB)V

    .line 34
    .line 35
    .line 36
    move-object/from16 v10, p9

    .line 37
    .line 38
    iget-object v5, v10, Le58/cm;->C:Ld50/bx;

    .line 39
    .line 40
    iget-object v13, v10, Le58/cm;->B:Le54/d1;

    .line 41
    .line 42
    move-object v0, v8

    .line 43
    move-object/from16 v6, p8

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-static/range {v0 .. v6}, Le58/c8;->V(Ll04/cp;Ljava/lang/String;Lcom/anthropic/router/model/Destination;Lp69/g;Lp69/b;Ld50/bx;Lp69/g;)Ll04/bb;

    .line 47
    .line 48
    .line 49
    move-result-object v34

    .line 50
    sget-object v1, Ld98/cp4;->CH:Ld98/cp4;

    .line 51
    .line 52
    const-string v11, "chats"

    .line 53
    .line 54
    const/16 v16, 0x0

    .line 55
    .line 56
    if-eqz p2, :cond_7

    .line 57
    .line 58
    invoke-virtual {v8, v11}, Ll04/cp;->V(Ljava/lang/String;)Ll04/fq;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-eqz v2, :cond_6

    .line 63
    .line 64
    iget-object v3, v2, Ll04/fq;->D:Ljava/util/List;

    .line 65
    .line 66
    if-eqz v3, :cond_6

    .line 67
    .line 68
    invoke-static {v3}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Ll04/bb;

    .line 73
    .line 74
    const/4 v5, 0x0

    .line 75
    if-eqz v2, :cond_1

    .line 76
    .line 77
    iget-object v5, v2, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 78
    .line 79
    :cond_1
    instance-of v2, v5, Lcom/anthropic/claude/chat/navigation/ChatListOnTop;

    .line 80
    .line 81
    nop

    .line 82
    if-eqz v2, :cond_2

    .line 83
    .line 84
    const/4 v2, 0x1

    .line 85
    invoke-static {v3, v2}, Lp52/b2;->BV(Ljava/util/List;I)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    :cond_2
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_4

    .line 94
    .line 95
    :cond_3
    const/4 v3, 0x1

    .line 96
    goto/16 :goto_2

    .line 97
    .line 98
    :cond_4
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 99
    .line 100
    .line 101
    move-result-object v17

    .line 102
    :cond_5
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_3

    .line 107
    .line 108
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    check-cast v2, Ll04/bb;

    .line 113
    .line 114
    iget v2, v2, Ll04/bb;->B:I

    .line 115
    .line 116
    invoke-virtual {v9, v2}, Ll04/b6;->K(I)Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-nez v2, :cond_5

    .line 121
    .line 122
    :cond_6
    const/4 v3, 0x0

    .line 123
    goto/16 :goto_2

    .line 124
    .line 125
    :cond_7
    move-object/from16 v2, p5

    .line 126
    .line 127
    invoke-static {v2, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-eqz v2, :cond_d

    .line 132
    .line 133
    if-nez v34, :cond_c

    .line 134
    .line 135
    new-instance v6, Le58/c6;

    .line 136
    .line 137
    const/4 v2, 0x3

    .line 138
    invoke-direct {v6, v9, v2, v7}, Le58/c6;-><init>(Ljava/lang/Object;BB)V

    .line 139
    .line 140
    .line 141
    iget-object v14, v10, Le58/cm;->G:Ld98/tt;

    .line 142
    .line 143
    invoke-virtual {v8, v12}, Ll04/cp;->W(I)Ll04/fq;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    if-eqz v3, :cond_d

    .line 148
    .line 149
    iget-object v2, v3, Ll04/fq;->B:Ljava/lang/String;

    .line 150
    .line 151
    invoke-static {v2, v11}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    if-nez v2, :cond_8

    .line 156
    .line 157
    const/4 v3, 0x0

    .line 158
    :cond_8
    if-eqz v3, :cond_d

    .line 159
    .line 160
    iget-object v2, v3, Ll04/fq;->D:Ljava/util/List;

    .line 161
    .line 162
    invoke-static {v2}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    check-cast v5, Ll04/bb;

    .line 167
    .line 168
    if-eqz v5, :cond_a

    .line 169
    .line 170
    iget v2, v5, Ll04/bb;->B:I

    .line 171
    .line 172
    new-instance v15, Ll04/bf;

    .line 173
    .line 174
    invoke-direct {v15, v2}, Ll04/bf;-><init>(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v6, v15}, Le58/c6;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    check-cast v2, Ljava/lang/Boolean;

    .line 182
    .line 183
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    if-nez v2, :cond_9

    .line 188
    .line 189
    const/4 v5, 0x0

    .line 190
    :cond_9
    if-eqz v5, :cond_a

    .line 191
    .line 192
    iget-object v5, v5, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 193
    .line 194
    goto :goto_0

    .line 195
    :cond_a
    const/4 v5, 0x0

    .line 196
    :goto_0
    instance-of v2, v5, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 197
    .line 198
    nop

    .line 199
    if-eqz v2, :cond_b

    .line 200
    .line 201
    check-cast v5, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 202
    .line 203
    goto :goto_1

    .line 204
    :cond_b
    const/4 v5, 0x0

    .line 205
    :goto_1
    if-eqz v5, :cond_d

    .line 206
    .line 207
    iget-object v2, v3, Ll04/fq;->D:Ljava/util/List;

    .line 208
    .line 209
    const/4 v15, 0x1

    .line 210
    invoke-static {v2, v15}, Lp52/b2;->C4(Ljava/util/List;I)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    check-cast v2, Ll04/bb;

    .line 215
    .line 216
    if-eqz v2, :cond_d

    .line 217
    .line 218
    invoke-virtual {v14, v5}, Ld98/tt;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v5

    .line 222
    check-cast v5, Ljava/lang/Boolean;

    .line 223
    .line 224
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_d

    .line 229
    .line 230
    iget-object v15, v3, Ll04/fq;->B:Ljava/lang/String;

    .line 231
    .line 232
    new-instance v18, Lb7/m;

    .line 233
    .line 234
    move-object/from16 v3, v18

    .line 235
    .line 236
    const/16 v5, 0x1b

    .line 237
    .line 238
    invoke-direct {v3, v5}, Lb7/m;-><init>(B)V

    .line 239
    .line 240
    .line 241
    move-object v14, v8

    .line 242
    move-object/from16 v17, v6

    .line 243
    .line 244
    move-object/from16 v19, p8

    .line 245
    .line 246
    invoke-static/range {v14 .. v19}, Le58/c8;->G(Ll04/cp;Ljava/lang/String;Lcom/anthropic/router/model/Destination;Lp69/g;Lp69/b;Lp69/g;)Ll04/bb;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    invoke-static {v3, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-eqz v2, :cond_d

    .line 255
    .line 256
    invoke-interface/range {p7 .. p7}, Lp69/b;->invoke()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    check-cast v2, Ljava/lang/Boolean;

    .line 261
    .line 262
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 263
    .line 264
    .line 265
    move-result v2

    .line 266
    if-eqz v2, :cond_d

    .line 267
    .line 268
    :cond_c
    const/4 v3, 0x1

    .line 269
    goto :goto_2

    .line 270
    :cond_d
    const/4 v3, 0x0

    .line 271
    :goto_2
    move-object/from16 v2, p5

    .line 272
    .line 273
    invoke-static {v2, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    if-eqz v1, :cond_10

    .line 278
    .line 279
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 280
    .line 281
    move-object/from16 v2, p10

    .line 282
    .line 283
    invoke-static {v2, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    if-nez v1, :cond_10

    .line 288
    .line 289
    invoke-virtual {v8, v12}, Ll04/cp;->W(I)Ll04/fq;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    const/4 v2, 0x0

    .line 294
    if-eqz v1, :cond_e

    .line 295
    .line 296
    iget-object v2, v1, Ll04/fq;->B:Ljava/lang/String;

    .line 297
    .line 298
    :cond_e
    const/4 v1, 0x0

    .line 299
    if-eqz v2, :cond_f

    .line 300
    .line 301
    invoke-virtual {v2, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    :cond_f
    const/4 v2, 0x1

    .line 306
    if-nez v1, :cond_11

    .line 307
    .line 308
    :cond_10
    const/4 v2, 0x0

    .line 309
    :cond_11
    const/16 v22, 0x0

    .line 310
    .line 311
    const/16 v35, 0x1

    .line 312
    .line 313
    if-eqz v3, :cond_1a

    .line 314
    .line 315
    iget-object v1, v10, Le58/cm;->D:Ld98/tt;

    .line 316
    .line 317
    iget-object v3, v10, Le58/cm;->F:Ld98/tt;

    .line 318
    .line 319
    invoke-static {v8, v7, v13, v1, v3}, Le58/c8;->B2(Ll04/cp;Ljava/lang/String;Lp69/g;Lp69/g;Lp69/g;)Lcom/anthropic/claude/chat/navigation/Chat;

    .line 320
    .line 321
    .line 322
    move-result-object v14

    .line 323
    const/16 v17, 0x0

    .line 324
    .line 325
    const/16 v21, 0x0

    .line 326
    .line 327
    if-eqz v14, :cond_12

    .line 328
    .line 329
    new-instance v18, Lcom/anthropic/claude/chat/navigation/ChatOpenedForTyping$AsNewChat;

    .line 330
    .line 331
    invoke-direct/range {v18 .. v18}, Lcom/anthropic/claude/chat/navigation/ChatOpenedForTyping$AsNewChat;-><init>()V

    .line 332
    .line 333
    .line 334
    new-instance v13, Ll04/d6;

    .line 335
    .line 336
    const-string v15, "chats"

    .line 337
    .line 338
    const/16 v19, 0x0

    .line 339
    .line 340
    const/16 v20, 0x2

    .line 341
    .line 342
    const/16 v23, 0x3ac

    .line 343
    .line 344
    invoke-direct/range {v13 .. v23}, Ll04/d6;-><init>(Lcom/anthropic/router/model/Destination;Ljava/lang/String;Ll04/bf;ZLl04/d0;ZIZZI)V

    .line 345
    .line 346
    .line 347
    invoke-static {v13}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 348
    .line 349
    .line 350
    move-result-object v6

    .line 351
    goto/16 :goto_5

    .line 352
    .line 353
    :cond_12
    invoke-virtual {v8, v11}, Ll04/cp;->V(Ljava/lang/String;)Ll04/fq;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    const/4 v5, 0x0

    .line 358
    if-eqz v1, :cond_13

    .line 359
    .line 360
    iget-object v5, v1, Ll04/fq;->H:Ljava/util/ArrayList;

    .line 361
    .line 362
    :cond_13
    sget-object v6, Lp52/b9;->CF:Lp52/b9;

    .line 363
    .line 364
    if-nez v5, :cond_14

    .line 365
    .line 366
    move-object v5, v6

    .line 367
    :cond_14
    new-instance v3, Ljava/util/ArrayList;

    .line 368
    .line 369
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 370
    .line 371
    .line 372
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 373
    .line 374
    .line 375
    move-result-object v18

    .line 376
    :cond_15
    :goto_3
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    if-eqz v1, :cond_17

    .line 381
    .line 382
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    check-cast v1, Ll04/bb;

    .line 387
    .line 388
    iget-object v1, v1, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 389
    .line 390
    instance-of v5, v1, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 391
    .line 392
    if-eqz v5, :cond_16

    .line 393
    .line 394
    check-cast v1, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 395
    .line 396
    goto :goto_4

    .line 397
    :cond_16
    const/4 v1, 0x0

    .line 398
    :goto_4
    if-eqz v1, :cond_15

    .line 399
    .line 400
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    goto :goto_3

    .line 404
    :cond_17
    iget-object v1, v10, Le58/cm;->H:Ld98/tt;

    .line 405
    .line 406
    invoke-static {v3, v7, v13, v1}, Le58/c8;->J(Ljava/util/ArrayList;Ljava/lang/String;Lp69/g;Lp69/g;)Z

    .line 407
    .line 408
    .line 409
    move-result v1

    .line 410
    if-nez v1, :cond_1a

    .line 411
    .line 412
    new-instance v3, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 413
    .line 414
    move-object/from16 v13, p6

    .line 415
    .line 416
    move-object/from16 v30, p10

    .line 417
    .line 418
    const/4 v14, 0x0

    .line 419
    const/4 v15, 0x0

    .line 420
    const/16 v18, 0x1

    .line 421
    .line 422
    const/16 v19, 0x1

    .line 423
    .line 424
    const/16 v20, 0x0

    .line 425
    .line 426
    const/16 v23, 0x0

    .line 427
    .line 428
    const/16 v24, 0x0

    .line 429
    .line 430
    const/16 v25, 0x0

    .line 431
    .line 432
    const/16 v26, 0x0

    .line 433
    .line 434
    const/16 v27, 0x0

    .line 435
    .line 436
    const/16 v28, 0x0

    .line 437
    .line 438
    const/16 v29, 0x0

    .line 439
    .line 440
    const/16 v31, 0x0

    .line 441
    .line 442
    const/16 v32, 0x0

    .line 443
    .line 444
    const v33, 0x1bffcf

    .line 445
    .line 446
    .line 447
    invoke-static/range {v13 .. v33}, Ld98/b55;->T(Ld98/b55;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZLjava/lang/String;ZLd98/k;ZLjava/lang/Long;Ljava/util/List;Ljava/util/List;Le32/rs;Ld98/d38;ZLjava/lang/Boolean;ZZI)Ld98/b50;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    invoke-direct {v3, v1}, Lcom/anthropic/claude/chat/navigation/Chat;-><init>(Ld98/b50;)V

    .line 452
    .line 453
    .line 454
    invoke-virtual/range {p1 .. p1}, Ll04/cp;->M()Ll04/bb;

    .line 455
    .line 456
    .line 457
    move-result-object v5

    .line 458
    iget-object v1, v8, Ll04/cp;->C:Ljava/lang/String;

    .line 459
    .line 460
    const/4 v13, 0x0

    .line 461
    if-eqz v1, :cond_18

    .line 462
    .line 463
    invoke-virtual {v1, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    move-result v13

    .line 467
    :cond_18
    if-eqz v13, :cond_19

    .line 468
    .line 469
    if-eqz v5, :cond_19

    .line 470
    .line 471
    iget-object v1, v5, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 472
    .line 473
    invoke-static {v1, v3}, Ll04/b7;->BF(Lcom/anthropic/router/model/Destination;Lcom/anthropic/router/model/Destination;)Z

    .line 474
    .line 475
    .line 476
    move-result v1

    .line 477
    if-eqz v1, :cond_19

    .line 478
    .line 479
    iget v1, v5, Ll04/bb;->B:I

    .line 480
    .line 481
    invoke-virtual {v9, v1}, Ll04/b6;->K(I)Z

    .line 482
    .line 483
    .line 484
    move-result v1

    .line 485
    if-nez v1, :cond_1b

    .line 486
    .line 487
    :cond_19
    new-instance v15, Ll04/dd;

    .line 488
    .line 489
    const-string v19, "chats"

    .line 490
    .line 491
    const/16 v16, 0x3

    .line 492
    .line 493
    const/16 v18, 0xfc

    .line 494
    .line 495
    invoke-direct/range {v15 .. v22}, Ll04/dd;-><init>(IIILjava/lang/String;ZZZ)V

    .line 496
    .line 497
    .line 498
    new-instance v17, Ll04/d6;

    .line 499
    .line 500
    const-string v19, "chats"

    .line 501
    .line 502
    move-object/from16 v18, v3

    .line 503
    .line 504
    const/16 v21, 0x1

    .line 505
    .line 506
    const/16 v27, 0x3f4

    .line 507
    .line 508
    invoke-direct/range {v17 .. v27}, Ll04/d6;-><init>(Lcom/anthropic/router/model/Destination;Ljava/lang/String;Ll04/bf;ZLl04/d0;ZIZZI)V

    .line 509
    .line 510
    .line 511
    const/4 v1, 0x2

    .line 512
    new-array v1, v1, [Ll04/dk;

    .line 513
    .line 514
    aput-object v15, v1, v7

    .line 515
    .line 516
    aput-object v17, v1, v35

    .line 517
    .line 518
    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 519
    .line 520
    .line 521
    move-result-object v6

    .line 522
    goto :goto_5

    .line 523
    :cond_1a
    const/4 v6, 0x0

    .line 524
    :cond_1b
    :goto_5
    if-nez v6, :cond_23

    .line 525
    .line 526
    const/4 v6, 0x0

    .line 527
    if-eqz v2, :cond_21

    .line 528
    .line 529
    iget-object v1, v10, Le58/cm;->J:Ld98/tt;

    .line 530
    .line 531
    invoke-virtual {v1, v8}, Ld98/tt;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    check-cast v2, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 536
    .line 537
    if-eqz v2, :cond_21

    .line 538
    .line 539
    new-instance v1, Ll04/bf;

    .line 540
    .line 541
    invoke-direct {v1, v12}, Ll04/bf;-><init>(I)V

    .line 542
    .line 543
    .line 544
    invoke-static {v8, v1}, Lcom/anthropic/claude/chat/navigation/f;->J(Ll04/cp;Ll04/bf;)Z

    .line 545
    .line 546
    .line 547
    move-result v24

    .line 548
    new-instance v3, Le58/c6;

    .line 549
    .line 550
    const/16 v1, 0x8

    .line 551
    .line 552
    invoke-direct {v3, v9, v1, v7}, Le58/c6;-><init>(Ljava/lang/Object;BB)V

    .line 553
    .line 554
    .line 555
    const-string v1, "chats"

    .line 556
    .line 557
    move-object/from16 v5, p8

    .line 558
    .line 559
    invoke-static/range {v0 .. v5}, Le58/c8;->G(Ll04/cp;Ljava/lang/String;Lcom/anthropic/router/model/Destination;Lp69/g;Lp69/b;Lp69/g;)Ll04/bb;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    const/4 v5, 0x1

    .line 564
    if-nez v0, :cond_1c

    .line 565
    .line 566
    const/4 v5, 0x0

    .line 567
    :cond_1c
    if-nez v24, :cond_1d

    .line 568
    .line 569
    const/16 v17, 0x0

    .line 570
    .line 571
    if-eqz v5, :cond_1e

    .line 572
    .line 573
    :cond_1d
    const/16 v17, 0x1

    .line 574
    .line 575
    :cond_1e
    new-instance v18, Lcom/anthropic/claude/chat/navigation/ChatOpenedForTyping$AsNewChat;

    .line 576
    .line 577
    invoke-direct/range {v18 .. v18}, Lcom/anthropic/claude/chat/navigation/ChatOpenedForTyping$AsNewChat;-><init>()V

    .line 578
    .line 579
    .line 580
    new-instance v13, Ll04/d6;

    .line 581
    .line 582
    const-string v15, "chats"

    .line 583
    .line 584
    move-object v14, v2

    .line 585
    const/16 v16, 0x0

    .line 586
    .line 587
    const/16 v19, 0x0

    .line 588
    .line 589
    const/16 v20, 0x1

    .line 590
    .line 591
    const/16 v21, 0x0

    .line 592
    .line 593
    const/16 v23, 0x3a4

    .line 594
    .line 595
    invoke-direct/range {v13 .. v23}, Ll04/d6;-><init>(Lcom/anthropic/router/model/Destination;Ljava/lang/String;Ll04/bf;ZLl04/d0;ZIZZI)V

    .line 596
    .line 597
    .line 598
    new-instance v3, Ll04/d7;

    .line 599
    .line 600
    const/4 v0, 0x6

    .line 601
    invoke-direct {v3, v12, v0}, Ll04/d7;-><init>(II)V

    .line 602
    .line 603
    .line 604
    if-eqz v24, :cond_1f

    .line 605
    .line 606
    if-nez v5, :cond_20

    .line 607
    .line 608
    :cond_1f
    const/4 v3, 0x0

    .line 609
    :cond_20
    const/4 v0, 0x2

    .line 610
    new-array v0, v0, [Ll04/dk;

    .line 611
    .line 612
    aput-object v3, v0, v7

    .line 613
    .line 614
    aput-object v13, v0, v35

    .line 615
    .line 616
    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    .line 617
    .line 618
    .line 619
    move-result-object v6

    .line 620
    :cond_21
    if-nez v6, :cond_23

    .line 621
    .line 622
    move-object/from16 p2, p0

    .line 623
    .line 624
    move-object/from16 p5, p4

    .line 625
    .line 626
    move/from16 p4, p3

    .line 627
    .line 628
    move-object/from16 p3, p1

    .line 629
    .line 630
    move-object/from16 p7, v4

    .line 631
    .line 632
    invoke-static/range {p2 .. p8}, Lcom/anthropic/claude/chat/navigation/c;->P(Lk58/bb;Ll04/cp;ILp69/g;Ld98/b55;Lp69/b;Lp69/g;)Ljava/util/List;

    .line 633
    .line 634
    .line 635
    move-result-object v6

    .line 636
    const/4 v0, 0x0

    .line 637
    if-eqz v34, :cond_22

    .line 638
    .line 639
    invoke-static/range {p6 .. p6}, Lcom/anthropic/claude/chat/navigation/f;->B0(Ld98/b55;)Ld98/b50;

    .line 640
    .line 641
    .line 642
    move-result-object v3

    .line 643
    new-instance v0, Ll04/dc;

    .line 644
    .line 645
    move-object/from16 v1, v34

    .line 646
    .line 647
    iget v1, v1, Ll04/bb;->B:I

    .line 648
    .line 649
    new-instance v2, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 650
    .line 651
    invoke-direct {v2, v3}, Lcom/anthropic/claude/chat/navigation/Chat;-><init>(Ld98/b50;)V

    .line 652
    .line 653
    .line 654
    const/4 v3, 0x0

    .line 655
    const/4 v4, 0x1

    .line 656
    const/16 v5, 0xc

    .line 657
    .line 658
    invoke-direct/range {v0 .. v5}, Ll04/dc;-><init>(ILcom/anthropic/router/model/Destination;Ll04/d0;ZI)V

    .line 659
    .line 660
    .line 661
    :cond_22
    invoke-static {v0}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    .line 662
    .line 663
    .line 664
    move-result-object v0

    .line 665
    invoke-static {v6, v0}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 666
    .line 667
    .line 668
    move-result-object v0

    .line 669
    return-object v0

    .line 670
    :cond_23
    return-object v6
.end method

.method public static final P(Lk58/bb;Ll04/cp;ILp69/g;Ld98/b55;Lp69/b;Lp69/g;)Ljava/util/List;
    .locals 10

    .line 1
    invoke-virtual {p1, p2}, Ll04/cp;->W(I)Ll04/fq;

    .line 2
    .line 3
    .line 4
    move-result-object v8

    .line 5
    iget-object v0, p4, Ld98/b55;->F:Ld98/cp1;

    .line 6
    .line 7
    invoke-virtual {v0}, Ld98/cp1;->B()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p3, v6}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    check-cast v7, Ld98/b50;

    .line 20
    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    if-eqz v8, :cond_1

    .line 23
    .line 24
    iget-object v1, v8, Ll04/fq;->B:Ljava/lang/String;

    .line 25
    .line 26
    :cond_1
    const/4 v2, 0x0

    .line 27
    if-eqz v7, :cond_2

    .line 28
    .line 29
    new-instance v2, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 30
    .line 31
    invoke-direct {v2, v7}, Lcom/anthropic/claude/chat/navigation/Chat;-><init>(Ld98/b50;)V

    .line 32
    .line 33
    .line 34
    :cond_2
    new-instance v3, Le58/c6;

    .line 35
    .line 36
    iget-object v0, p0, Lk58/bb;->B:Ll04/b6;

    .line 37
    .line 38
    const/4 v4, 0x6

    .line 39
    invoke-direct {v3, v0, v4, v6}, Le58/c6;-><init>(Ljava/lang/Object;BB)V

    .line 40
    .line 41
    .line 42
    move-object v0, p1

    .line 43
    move-object v4, p5

    .line 44
    move-object/from16 v5, p6

    .line 45
    .line 46
    invoke-static/range {v0 .. v5}, Le58/c8;->G(Ll04/cp;Ljava/lang/String;Lcom/anthropic/router/model/Destination;Lp69/g;Lp69/b;Lp69/g;)Ll04/bb;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_4

    .line 51
    .line 52
    invoke-virtual {p1}, Ll04/cp;->M()Ll04/bb;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    new-instance v1, Ll04/bf;

    .line 59
    .line 60
    invoke-direct {v1, p2}, Ll04/bf;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1, v1}, Lcom/anthropic/claude/chat/navigation/f;->J(Ll04/cp;Ll04/bf;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-nez p1, :cond_4

    .line 68
    .line 69
    :cond_3
    const/4 v0, 0x0

    .line 70
    :cond_4
    if-eqz v0, :cond_7

    .line 71
    .line 72
    iget v3, v0, Ll04/bb;->B:I

    .line 73
    .line 74
    const/4 v2, 0x0

    .line 75
    if-eqz v8, :cond_5

    .line 76
    .line 77
    iget-object v1, v8, Ll04/fq;->H:Ljava/util/ArrayList;

    .line 78
    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    invoke-static {v1}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Ll04/bb;

    .line 86
    .line 87
    if-eqz v1, :cond_5

    .line 88
    .line 89
    iget v1, v1, Ll04/bb;->B:I

    .line 90
    .line 91
    new-instance v2, Ll04/bf;

    .line 92
    .line 93
    invoke-direct {v2, v1}, Ll04/bf;-><init>(I)V

    .line 94
    .line 95
    .line 96
    :cond_5
    invoke-static {v3, v2}, Ll04/bf;->C(ILjava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    move-object v2, v0

    .line 101
    if-nez v1, :cond_6

    .line 102
    .line 103
    const/4 v2, 0x0

    .line 104
    :cond_6
    if-eqz v2, :cond_7

    .line 105
    .line 106
    iget-object v1, v2, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_7
    const/4 v1, 0x0

    .line 110
    :goto_0
    instance-of v2, v1, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 111
    .line 112
    nop

    .line 113
    if-eqz v2, :cond_8

    .line 114
    .line 115
    check-cast v1, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_8
    const/4 v1, 0x0

    .line 119
    :goto_1
    const/4 v2, 0x0

    .line 120
    if-eqz v1, :cond_9

    .line 121
    .line 122
    iget-object v1, v1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    .line 123
    .line 124
    if-eqz v1, :cond_9

    .line 125
    .line 126
    invoke-virtual {v1}, Ld98/b50;->C()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    :cond_9
    if-nez v7, :cond_b

    .line 131
    .line 132
    const/4 v1, 0x0

    .line 133
    if-eqz v2, :cond_a

    .line 134
    .line 135
    new-instance v1, Ld98/d36;

    .line 136
    .line 137
    invoke-direct {v1, v2}, Ld98/d36;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    :cond_a
    invoke-interface {p3, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    check-cast v7, Ld98/b50;

    .line 145
    .line 146
    :cond_b
    const/4 p5, 0x0

    .line 147
    if-eqz v8, :cond_c

    .line 148
    .line 149
    iget-object p5, v8, Ll04/fq;->H:Ljava/util/ArrayList;

    .line 150
    .line 151
    :cond_c
    if-nez p5, :cond_d

    .line 152
    .line 153
    sget-object p5, Lp52/b9;->CF:Lp52/b9;

    .line 154
    .line 155
    :cond_d
    new-instance p1, Le58/c6;

    .line 156
    .line 157
    iget-object p0, p0, Lk58/bb;->B:Ll04/b6;

    .line 158
    .line 159
    const/4 v1, 0x4

    .line 160
    invoke-direct {p1, p0, v1, v6}, Le58/c6;-><init>(Ljava/lang/Object;BB)V

    .line 161
    .line 162
    .line 163
    new-instance p6, Le58/c6;

    .line 164
    .line 165
    move-object/from16 v2, p6

    .line 166
    .line 167
    const/4 v1, 0x5

    .line 168
    invoke-direct {v2, p4, v1}, Le58/c6;-><init>(Ljava/lang/Object;B)V

    .line 169
    .line 170
    .line 171
    new-instance v1, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 172
    .line 173
    invoke-direct {v1, v7}, Lcom/anthropic/claude/chat/navigation/Chat;-><init>(Ld98/b50;)V

    .line 174
    .line 175
    .line 176
    const/4 v2, 0x1

    .line 177
    invoke-static {p5, v2}, Lp52/b2;->BV(Ljava/util/List;I)Ljava/util/List;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    invoke-interface {v2, v3}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    :cond_e
    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    const/4 p4, 0x0

    .line 194
    if-eqz v2, :cond_f

    .line 195
    .line 196
    invoke-interface {v4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p4

    .line 200
    move-object v2, p4

    .line 201
    check-cast v2, Ll04/bb;

    .line 202
    .line 203
    iget-object v2, v2, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 204
    .line 205
    invoke-static {v2, v1}, Ll04/b7;->BF(Lcom/anthropic/router/model/Destination;Lcom/anthropic/router/model/Destination;)Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-eqz v2, :cond_e

    .line 210
    .line 211
    :cond_f
    check-cast p4, Ll04/bb;

    .line 212
    .line 213
    const/4 v5, 0x0

    .line 214
    if-eqz p4, :cond_11

    .line 215
    .line 216
    iget v2, p4, Ll04/bb;->B:I

    .line 217
    .line 218
    new-instance v3, Ll04/bf;

    .line 219
    .line 220
    invoke-direct {v3, v2}, Ll04/bf;-><init>(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p1, v3}, Le58/c6;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    check-cast v2, Ljava/lang/Boolean;

    .line 228
    .line 229
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    move-object v3, p4

    .line 234
    if-eqz v2, :cond_10

    .line 235
    .line 236
    const/4 v3, 0x0

    .line 237
    :cond_10
    if-eqz v3, :cond_11

    .line 238
    .line 239
    iget-object v5, v3, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 240
    .line 241
    :cond_11
    move-object p3, v0

    .line 242
    if-eqz v5, :cond_13

    .line 243
    .line 244
    const/4 v2, 0x0

    .line 245
    if-eqz v0, :cond_12

    .line 246
    .line 247
    iget-object v2, v0, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 248
    .line 249
    :cond_12
    instance-of v2, v2, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 250
    .line 251
    if-eqz v2, :cond_13

    .line 252
    .line 253
    invoke-static {v0, p5, v5}, Le58/c8;->Q(Ll04/bb;Ljava/util/List;Lcom/anthropic/router/model/Destination;)Ll04/bb;

    .line 254
    .line 255
    .line 256
    move-result-object p3

    .line 257
    :cond_13
    if-eqz p3, :cond_16

    .line 258
    .line 259
    iget v3, p3, Ll04/bb;->B:I

    .line 260
    .line 261
    const/4 v4, 0x0

    .line 262
    if-eqz v0, :cond_14

    .line 263
    .line 264
    iget v2, v0, Ll04/bb;->B:I

    .line 265
    .line 266
    new-instance v4, Ll04/bf;

    .line 267
    .line 268
    invoke-direct {v4, v2}, Ll04/bf;-><init>(I)V

    .line 269
    .line 270
    .line 271
    :cond_14
    invoke-static {v3, v4}, Ll04/bf;->C(ILjava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v2

    .line 275
    if-nez v2, :cond_16

    .line 276
    .line 277
    new-instance v2, Ll04/bf;

    .line 278
    .line 279
    invoke-direct {v2, v3}, Ll04/bf;-><init>(I)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p1, v2}, Le58/c6;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    check-cast v2, Ljava/lang/Boolean;

    .line 287
    .line 288
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    if-eqz v2, :cond_16

    .line 293
    .line 294
    invoke-static {p5}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object p3

    .line 298
    check-cast p3, Ll04/bb;

    .line 299
    .line 300
    if-eqz p3, :cond_15

    .line 301
    .line 302
    iget-object v2, p3, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 303
    .line 304
    instance-of v2, v2, Lcom/anthropic/claude/chat/navigation/ChatListOnTop;

    .line 305
    .line 306
    if-nez v2, :cond_17

    .line 307
    .line 308
    :cond_15
    const/4 p3, 0x0

    .line 309
    goto :goto_2

    .line 310
    :cond_16
    if-eqz v0, :cond_17

    .line 311
    .line 312
    iget v2, v0, Ll04/bb;->B:I

    .line 313
    .line 314
    invoke-static {p5}, Lp52/b2;->CC(Ljava/util/List;)Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    check-cast v3, Ll04/bb;

    .line 319
    .line 320
    iget v3, v3, Ll04/bb;->B:I

    .line 321
    .line 322
    if-ne v2, v3, :cond_17

    .line 323
    .line 324
    move-object p3, v0

    .line 325
    :cond_17
    :goto_2
    const/4 v4, 0x0

    .line 326
    if-eqz v0, :cond_18

    .line 327
    .line 328
    iget-object v4, v0, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 329
    .line 330
    :cond_18
    instance-of v0, v4, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 331
    .line 332
    nop

    .line 333
    if-eqz v0, :cond_19

    .line 334
    .line 335
    check-cast v4, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 336
    .line 337
    goto :goto_3

    .line 338
    :cond_19
    const/4 v4, 0x0

    .line 339
    :goto_3
    if-eqz v4, :cond_1b

    .line 340
    .line 341
    const/4 v0, 0x0

    .line 342
    if-eqz p3, :cond_1a

    .line 343
    .line 344
    iget-object v0, p3, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 345
    .line 346
    :cond_1a
    instance-of v0, v0, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 347
    .line 348
    if-nez v0, :cond_1c

    .line 349
    .line 350
    :cond_1b
    const/4 v4, 0x0

    .line 351
    :cond_1c
    invoke-interface {p5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 352
    .line 353
    .line 354
    move-result-object p0

    .line 355
    :cond_1d
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    const/4 v3, 0x0

    .line 360
    if-eqz v0, :cond_1e

    .line 361
    .line 362
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    move-object v0, v3

    .line 367
    check-cast v0, Ll04/bb;

    .line 368
    .line 369
    iget v0, v0, Ll04/bb;->B:I

    .line 370
    .line 371
    if-ne v0, p2, :cond_1d

    .line 372
    .line 373
    :cond_1e
    check-cast v3, Ll04/bb;

    .line 374
    .line 375
    if-eqz v3, :cond_20

    .line 376
    .line 377
    const/4 v0, 0x0

    .line 378
    if-eqz v5, :cond_1f

    .line 379
    .line 380
    invoke-static {v3, p5, v5}, Le58/c8;->Q(Ll04/bb;Ljava/util/List;Lcom/anthropic/router/model/Destination;)Ll04/bb;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    :cond_1f
    if-eqz v0, :cond_20

    .line 385
    .line 386
    iget v0, v0, Ll04/bb;->B:I

    .line 387
    .line 388
    new-instance v3, Ll04/bf;

    .line 389
    .line 390
    invoke-direct {v3, v0}, Ll04/bf;-><init>(I)V

    .line 391
    .line 392
    .line 393
    if-ne v0, p2, :cond_21

    .line 394
    .line 395
    :cond_20
    const/4 v3, 0x0

    .line 396
    :cond_21
    if-eqz v4, :cond_22

    .line 397
    .line 398
    new-instance v1, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 399
    .line 400
    iget-object v0, v4, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    .line 401
    .line 402
    invoke-static {v7, v0}, Le58/c8;->L(Ld98/b50;Ld98/b50;)Ld98/b50;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    invoke-direct {v1, v0}, Lcom/anthropic/claude/chat/navigation/Chat;-><init>(Ld98/b50;)V

    .line 407
    .line 408
    .line 409
    :cond_22
    if-eqz v3, :cond_23

    .line 410
    .line 411
    iget p2, v3, Ll04/bf;->CF:I

    .line 412
    .line 413
    :cond_23
    new-instance v3, Ll04/bf;

    .line 414
    .line 415
    invoke-direct {v3, p2}, Ll04/bf;-><init>(I)V

    .line 416
    .line 417
    .line 418
    new-instance v0, Ll04/d6;

    .line 419
    .line 420
    const/4 v2, 0x0

    .line 421
    const/4 v4, 0x0

    .line 422
    const/4 v5, 0x0

    .line 423
    const/4 v7, 0x0

    .line 424
    const/4 v8, 0x0

    .line 425
    const/4 v9, 0x0

    .line 426
    const/16 p0, 0x3fa

    .line 427
    .line 428
    invoke-direct/range {v0 .. v10}, Ll04/d6;-><init>(Lcom/anthropic/router/model/Destination;Ljava/lang/String;Ll04/bf;ZLl04/d0;ZIZZI)V

    .line 429
    .line 430
    .line 431
    if-eqz p3, :cond_24

    .line 432
    .line 433
    invoke-static {p5}, Lp52/b2;->CC(Ljava/util/List;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    check-cast v1, Ll04/bb;

    .line 438
    .line 439
    invoke-static {v0, p3, v1, v2}, Le58/c8;->S(Ll04/d6;Ll04/bb;Ll04/bb;Ljava/lang/String;)Ljava/util/List;

    .line 440
    .line 441
    .line 442
    move-result-object v7

    .line 443
    goto :goto_4

    .line 444
    :cond_24
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 445
    .line 446
    .line 447
    move-result-object v7

    .line 448
    :goto_4
    const/4 v0, 0x0

    .line 449
    if-eqz p4, :cond_25

    .line 450
    .line 451
    iget-object v0, p4, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 452
    .line 453
    :cond_25
    instance-of v1, v0, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 454
    .line 455
    nop

    .line 456
    if-nez v1, :cond_26

    .line 457
    .line 458
    const/4 v0, 0x0

    .line 459
    goto :goto_5

    .line 460
    :cond_26
    check-cast v0, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 461
    .line 462
    :goto_5
    if-eqz v0, :cond_28

    .line 463
    .line 464
    iget-object v5, v0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    .line 465
    .line 466
    if-eqz v5, :cond_28

    .line 467
    .line 468
    iget v0, p4, Ll04/bb;->B:I

    .line 469
    .line 470
    new-instance v1, Ll04/bf;

    .line 471
    .line 472
    invoke-direct {v1, v0}, Ll04/bf;-><init>(I)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {p1, v1}, Le58/c6;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    check-cast v0, Ljava/lang/Boolean;

    .line 480
    .line 481
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 482
    .line 483
    .line 484
    move-result v0

    .line 485
    if-eqz v0, :cond_27

    .line 486
    .line 487
    new-instance v1, Ll04/dc;

    .line 488
    .line 489
    iget v2, p4, Ll04/bb;->B:I

    .line 490
    .line 491
    new-instance v3, Lcom/anthropic/claude/chat/navigation/Chat;

    .line 492
    .line 493
    move-object/from16 v0, p6

    .line 494
    .line 495
    invoke-virtual {v0, v5}, Le58/c6;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    check-cast v0, Ld98/b50;

    .line 500
    .line 501
    invoke-direct {v3, v0}, Lcom/anthropic/claude/chat/navigation/Chat;-><init>(Ld98/b50;)V

    .line 502
    .line 503
    .line 504
    const/4 v5, 0x1

    .line 505
    const/16 v6, 0xc

    .line 506
    .line 507
    invoke-direct/range {v1 .. v6}, Ll04/dc;-><init>(ILcom/anthropic/router/model/Destination;Ll04/d0;ZI)V

    .line 508
    .line 509
    .line 510
    goto :goto_6

    .line 511
    :cond_27
    new-instance v1, Ll04/db;

    .line 512
    .line 513
    iget-object v0, p4, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 514
    .line 515
    invoke-direct {v1, v0}, Ll04/db;-><init>(Lcom/anthropic/router/model/Destination;)V

    .line 516
    .line 517
    .line 518
    :goto_6
    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    invoke-static {v0, v7}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 523
    .line 524
    .line 525
    move-result-object v0

    .line 526
    return-object v0

    .line 527
    :cond_28
    return-object v7
.end method

.method public static final Q(Ll04/cp;I)I
    .locals 3

    new-instance v2, Ll04/bf;

    invoke-direct {v2, p1}, Ll04/bf;-><init>(I)V

    invoke-virtual {p0, p1}, Ll04/cp;->W(I)Ll04/fq;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v1, v0, Ll04/fq;->B:Ljava/lang/String;

    :cond_0
    const/4 v0, 0x0

    if-eqz v1, :cond_1

    const-string v0, "incognitoChatApart"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_1
    if-eqz v0, :cond_2

    const/4 v2, 0x0

    :cond_2
    if-eqz v2, :cond_3

    iget v0, v2, Ll04/bf;->CF:I

    return v0

    :cond_3
    const-string v0, "chats"

    invoke-virtual {p0, v0}, Ll04/cp;->V(Ljava/lang/String;)Ll04/fq;

    move-result-object p0

    const/4 v1, 0x0

    if-eqz p0, :cond_4

    iget-object v0, p0, Ll04/fq;->H:Ljava/util/ArrayList;

    if-eqz v0, :cond_4

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/bb;

    if-eqz v0, :cond_4

    iget v0, v0, Ll04/bb;->B:I

    new-instance v1, Ll04/bf;

    invoke-direct {v1, v0}, Ll04/bf;-><init>(I)V

    :cond_4
    if-eqz v1, :cond_5

    iget v0, v1, Ll04/bf;->CF:I

    return v0

    :cond_5
    return p1
.end method

.method public static final R(Lh70/x;Lg74/b0;)Ljava/lang/Boolean;
    .locals 2

    if-nez p1, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    invoke-virtual {p0, p1}, Lh53/l;->N(Lg74/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh70/b2;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lh70/b2;->K1:Ljava/lang/String;

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lh70/b2;->B40()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    :cond_1
    const/4 v1, 0x0

    :cond_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public static final S(Ld98/b50;Lg74/b0;ZLh9/m;)Ld98/mm;
    .locals 7

    sget-object v0, Lg17/b;->B:Lh9/b0;

    check-cast p3, Lh9/bf;

    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg16/b2;

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll01/bd;

    iget-object v0, v0, Ll01/bd;->B:Ll39/f;

    invoke-interface {v0}, Ll39/f;->D()Ll58/n;

    move-result-object v3

    invoke-virtual {p3, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {p3, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {p3, p2}, Lh9/bf;->M(Z)Z

    move-result v2

    or-int/2addr v2, v0

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    const/4 v6, 0x4

    if-nez v2, :cond_0

    sget-object v2, Lh9/l;->B:Lh9/bs;

    if-ne v0, v2, :cond_1

    :cond_0
    new-instance v0, Ld38/bb;

    move-object v2, p0

    move-object v4, p1

    move v5, p2

    invoke-direct/range {v0 .. v6}, Ld38/bb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-virtual {p3, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v0, Lp69/g;

    const-class v1, Ld98/mm;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v2

    invoke-static {v2}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    move-object v4, v0

    move-object v5, p3

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v0

    check-cast v0, Ld98/mm;

    return-object v0
.end method
