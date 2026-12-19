.class public abstract Lcom/anthropic/claude/chat/menu/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lc84/m;ZLp69/b;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Lp69/b;Lj6/w;Le50/v;ZLjava/lang/String;Lp69/g;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lp69/j;Lp69/g;Lp92/p;Lp69/j;ZLh9/m;IIII)V
    .locals 38

    move-object/from16 v8, p22

    check-cast v8, Lh9/bf;

    const v0, 0x8d6812a

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p23, 0x6

    move/from16 v3, p23

    move-object/from16 v14, p0

    if-nez v0, :cond_1

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p23

    :cond_1
    and-int/lit8 v0, p23, 0x30

    if-nez v0, :cond_3

    move/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    move/from16 v4, p23

    and-int/lit16 v0, v4, 0x180

    if-nez v0, :cond_5

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v3, v1

    :cond_5
    and-int/lit16 v0, v4, 0xc00

    if-nez v0, :cond_7

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_6

    const/16 v1, 0x800

    :cond_6
    or-int/2addr v3, v1

    :cond_7
    and-int/lit16 v0, v4, 0x6000

    if-nez v0, :cond_9

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_8

    const/16 v1, 0x4000

    :cond_8
    or-int/2addr v3, v1

    :cond_9
    const/high16 v17, 0x30000

    and-int v0, p23, v17

    if-nez v0, :cond_b

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_a

    const/high16 v1, 0x20000

    :cond_a
    or-int/2addr v3, v1

    :cond_b
    const/high16 v15, 0x180000

    and-int v0, p23, v15

    if-nez v0, :cond_d

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_c

    const/high16 v1, 0x100000

    :cond_c
    or-int/2addr v3, v1

    :cond_d
    const/high16 v19, 0xc00000

    and-int v0, p23, v19

    if-nez v0, :cond_f

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_e

    const/high16 v1, 0x800000

    :cond_e
    or-int/2addr v3, v1

    :cond_f
    const/high16 v13, 0x6000000

    or-int v12, v3, v13

    move/from16 v2, p26

    and-int/lit16 v4, v2, 0x200

    const/high16 v9, 0x30000000

    if-eqz v4, :cond_10

    const/high16 v12, 0x36000000

    or-int/2addr v12, v3

    goto :goto_0

    :cond_10
    and-int v0, p23, v9

    if-nez v0, :cond_13

    const/4 v0, -0x1

    if-eqz p9, :cond_11

    invoke-virtual/range {p9 .. p9}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    :cond_11
    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_12

    const/high16 v1, 0x20000000

    :cond_12
    or-int/2addr v12, v1

    :cond_13
    :goto_0
    and-int/lit16 v5, v2, 0x400

    if-eqz v5, :cond_14

    or-int/lit8 v10, p24, 0x6

    goto :goto_1

    :cond_14
    and-int/lit8 v0, p24, 0x6

    move/from16 v10, p24

    if-nez v0, :cond_16

    move/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/4 v10, 0x2

    if-eqz v0, :cond_15

    const/4 v10, 0x4

    :cond_15
    or-int v10, p24, v10

    :cond_16
    :goto_1
    and-int/lit16 v6, v2, 0x800

    if-eqz v6, :cond_17

    or-int/lit8 v10, v10, 0x30

    goto :goto_2

    :cond_17
    and-int/lit8 v0, p24, 0x30

    if-nez v0, :cond_19

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_18

    const/16 v1, 0x20

    :cond_18
    or-int/2addr v10, v1

    :cond_19
    :goto_2
    and-int/lit16 v7, v2, 0x1000

    move/from16 v3, p24

    if-eqz v7, :cond_1a

    or-int/lit16 v10, v10, 0x180

    goto :goto_3

    :cond_1a
    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_1c

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1b

    const/16 v1, 0x100

    :cond_1b
    or-int/2addr v10, v1

    :cond_1c
    :goto_3
    and-int/lit16 v11, v2, 0x2000

    if-eqz v11, :cond_1d

    or-int/lit16 v10, v10, 0xc00

    goto :goto_4

    :cond_1d
    and-int/lit16 v0, v3, 0xc00

    if-nez v0, :cond_1f

    move-object/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_1e

    const/16 v1, 0x800

    :cond_1e
    or-int/2addr v10, v1

    :cond_1f
    :goto_4
    and-int/lit16 v2, v2, 0x4000

    if-eqz v2, :cond_20

    or-int/lit16 v10, v10, 0x6000

    goto :goto_5

    :cond_20
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_22

    move-object/from16 v0, p14

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_21

    const/16 v1, 0x4000

    :cond_21
    or-int/2addr v10, v1

    :cond_22
    :goto_5
    and-int v0, p24, v17

    const v21, 0x8000

    if-nez v0, :cond_24

    and-int v0, p26, v21

    const/high16 v1, 0x10000

    if-nez v0, :cond_23

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_23

    const/high16 v1, 0x20000

    :cond_23
    or-int/2addr v10, v1

    :cond_24
    const/high16 v16, 0x10000

    and-int v16, p26, v16

    if-eqz v16, :cond_25

    or-int/2addr v10, v15

    goto :goto_6

    :cond_25
    and-int v0, p24, v15

    if-nez v0, :cond_27

    move-object/from16 v0, p16

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_26

    const/high16 v1, 0x100000

    :cond_26
    or-int/2addr v10, v1

    :cond_27
    :goto_6
    const/high16 v15, 0x20000

    and-int v18, p26, v15

    if-eqz v18, :cond_28

    or-int v10, v10, v19

    goto :goto_7

    :cond_28
    and-int v0, p24, v19

    if-nez v0, :cond_2a

    move-object/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_29

    const/high16 v1, 0x800000

    :cond_29
    or-int/2addr v10, v1

    :cond_2a
    :goto_7
    const/high16 v19, 0x40000

    and-int v19, p26, v19

    if-eqz v19, :cond_2b

    or-int/2addr v10, v13

    goto :goto_8

    :cond_2b
    and-int v0, p24, v13

    if-nez v0, :cond_2d

    move-object/from16 v0, p18

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_2c

    const/high16 v1, 0x4000000

    :cond_2c
    or-int/2addr v10, v1

    :cond_2d
    :goto_8
    and-int v0, p24, v9

    move-object/from16 v13, p19

    const/high16 v20, 0x40000000    # 2.0f

    if-nez v0, :cond_30

    and-int v0, p24, v20

    if-nez v0, :cond_2e

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_9

    :cond_2e
    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_9
    const/high16 v1, 0x10000000

    if-eqz v0, :cond_2f

    const/high16 v1, 0x20000000

    :cond_2f
    or-int/2addr v10, v1

    :cond_30
    const/high16 v1, 0x100000

    and-int v1, p26, v1

    if-eqz v1, :cond_31

    or-int/lit8 v3, p25, 0x6

    goto :goto_a

    :cond_31
    and-int/lit8 v0, p25, 0x6

    move/from16 v3, p25

    if-nez v0, :cond_33

    move-object/from16 v0, p20

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_32

    const/4 v3, 0x4

    :cond_32
    or-int v3, p25, v3

    :cond_33
    :goto_a
    const/high16 v23, 0x200000

    and-int v23, p26, v23

    if-eqz v23, :cond_34

    or-int/lit8 v3, v3, 0x30

    goto :goto_c

    :cond_34
    and-int/lit8 v9, p25, 0x30

    if-nez v9, :cond_36

    move/from16 v0, p21

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v9

    if-eqz v9, :cond_35

    const/16 v9, 0x20

    goto :goto_b

    :cond_35
    const/16 v9, 0x10

    :goto_b
    or-int/2addr v3, v9

    :cond_36
    :goto_c
    const v22, 0x12492493

    and-int v9, v12, v22

    const v0, 0x12492492

    if-ne v9, v0, :cond_37

    and-int v9, v10, v22

    if-ne v9, v0, :cond_37

    and-int/lit8 v3, v3, 0x13

    const/16 v0, 0x12

    const/4 v9, 0x0

    if-eq v3, v0, :cond_38

    :cond_37
    const/4 v9, 0x1

    :cond_38
    and-int/lit8 v3, v12, 0x1

    invoke-virtual {v8, v9, v3}, Lh9/bf;->C1(ZI)Z

    move-result v3

    move/from16 p22, p23

    if-eqz v3, :cond_60

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v3, p23, 0x1

    sget-object v9, Lh9/l;->B:Lh9/bs;

    const v22, -0x70001

    if-eqz v3, :cond_39

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v3

    if-nez v3, :cond_39

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int v0, p26, v21

    if-eqz v0, :cond_48

    and-int v10, v10, v22

    goto :goto_d

    :cond_39
    if-eqz v4, :cond_3a

    const/16 p9, 0x0

    :cond_3a
    if-eqz v5, :cond_3b

    const/16 p10, 0x1

    :cond_3b
    if-eqz v6, :cond_3c

    const-string p11, ""

    :cond_3c
    const/16 v3, 0x1c

    if-eqz v7, :cond_3e

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p12

    move-object/from16 v0, p12

    if-ne v0, v9, :cond_3d

    new-instance p12, Le38/dv;

    move-object/from16 v0, p12

    invoke-direct {v0, v3}, Le38/dv;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3d
    check-cast p12, Lp69/g;

    :cond_3e
    if-eqz v11, :cond_40

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p13

    move-object/from16 v0, p13

    if-ne v0, v9, :cond_3f

    new-instance p13, Le36/b0;

    move-object/from16 v0, p13

    const/16 v4, 0x1b

    invoke-direct {v0, v4}, Le36/b0;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3f
    check-cast p13, Lp69/b;

    :cond_40
    if-eqz v2, :cond_42

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p14

    move-object/from16 v0, p14

    if-ne v0, v9, :cond_41

    new-instance p14, Le36/b0;

    move-object/from16 v0, p14

    invoke-direct {v0, v3}, Le36/b0;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_41
    check-cast p14, Lp69/b;

    :cond_42
    and-int v3, p26, v21

    if-eqz v3, :cond_43

    and-int v10, v10, v22

    move-object/from16 p15, p7

    :cond_43
    if-eqz v16, :cond_44

    const/16 p16, 0x0

    :cond_44
    if-eqz v18, :cond_45

    const/16 p17, 0x0

    :cond_45
    if-eqz v19, :cond_46

    const/16 p18, 0x0

    :cond_46
    if-eqz v1, :cond_47

    const/16 p20, 0x0

    :cond_47
    sget-object p8, Lj6/s;->CF:Lj6/s;

    if-eqz v23, :cond_48

    const/16 p21, 0x1

    :cond_48
    :goto_d
    invoke-virtual {v8}, Lh9/bf;->B0()V

    if-nez p1, :cond_49

    const/4 v0, 0x0

    if-eqz p9, :cond_4a

    :cond_49
    const/4 v0, 0x1

    :cond_4a
    invoke-static {v0, v8}, Lk67/bc_;->BD(ZLh9/m;)Z

    move-result v0

    if-nez v0, :cond_4b

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_61

    new-instance v37, Le50/p;

    move/from16 p23, p24

    move/from16 p24, p25

    move/from16 p25, p26

    const/16 p26, 0x0

    invoke-direct/range {v37 .. v64}, Le50/p;-><init>(Lc84/m;ZLp69/b;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Lp69/b;Lj6/w;Le50/v;ZLjava/lang/String;Lp69/g;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lp69/j;Lp69/g;Lp92/p;Lp69/j;ZIIIIB)V

    :goto_e
    move-object/from16 v0, v37

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_4b
    sget-object v6, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Dismissed;

    const-class v0, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v14, Lc84/m;->B:Ljava/lang/String;

    move-object/from16 v2, p11

    invoke-static {v0, v2, v1}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_4c

    sget-object v4, Le50/s;->CF:Le50/s;

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4c
    check-cast v4, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_4d

    new-instance v7, Ld98/bf4;

    const/16 v0, 0xb

    invoke-direct {v7, v6, v0}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4d
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v11

    const/4 v2, 0x3

    const/4 v7, 0x0

    invoke-static {v11, v5, v8, v5, v2}, Li36/bj;->V(Ll08/j;Lp69/g;Lh9/m;II)V

    iget-object v0, v11, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v0, v0, Ll51/b;->B:Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    invoke-static {v0, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v16

    xor-int/lit8 v4, v16, 0x1

    if-nez p1, :cond_4e

    if-nez p9, :cond_4e

    if-eqz v16, :cond_4e

    const v0, 0x7a51f9d8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    :goto_f
    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    goto :goto_10

    :cond_4e
    const v0, 0x2d3c70df

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8, v5}, Lcom/anthropic/claude/chat/menu/c;->D(Lh9/m;I)V

    goto :goto_f

    :goto_10
    if-eqz p18, :cond_51

    const v0, 0x7a52a740

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p18

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_4f

    if-ne v3, v9, :cond_50

    :cond_4f
    new-instance v3, Ld71/f0;

    invoke-direct {v3, v4, v5, v2}, Ld71/f0;-><init>(ZLh9/c6;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_50
    check-cast v3, Lp69/g;

    invoke-static {v6, v3, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_11

    :cond_51
    const v0, 0x7a57b298    # 2.7999153E35f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    :goto_11
    const-class v0, Li73/c;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v25

    check-cast v25, Li73/c;

    const-class v0, Le81/f7;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Le81/f7;

    invoke-static {v8}, Ld72/nr;->C2(Lh9/m;)Le50/c0;

    move-result-object v1

    sget-object v0, Lk34/c;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk34/b;

    iget v5, v0, Lk34/b;->CN:I

    invoke-static {v8}, Lg35/k;->B(Lh9/m;)Lg35/j;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v36

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v0, v12, 0xe

    const/4 v2, 0x1

    const/4 v4, 0x4

    if-eq v0, v4, :cond_52

    const/4 v2, 0x0

    :cond_52
    or-int/2addr v3, v2

    const/high16 v0, 0x70000

    and-int/2addr v0, v10

    xor-int v0, v0, v17

    const/4 v2, 0x1

    if-le v0, v15, :cond_53

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_54

    :cond_53
    and-int v0, v10, v17

    if-eq v0, v15, :cond_54

    const/4 v2, 0x0

    :cond_54
    or-int/2addr v3, v2

    const/high16 v17, 0x70000000

    and-int v0, v10, v17

    const/high16 v15, 0x20000000

    if-eq v0, v15, :cond_55

    and-int v10, v10, v20

    const/4 v2, 0x0

    if-eqz v10, :cond_56

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_56

    :cond_55
    const/4 v2, 0x1

    :cond_56
    or-int/2addr v2, v3

    invoke-virtual {v8, v5}, Lh9/bf;->J(I)Z

    move-result v0

    or-int/2addr v2, v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v2, :cond_57

    if-ne v0, v9, :cond_58

    :cond_57
    new-instance v0, Ld44/fb;

    move-object v2, v14

    move-object/from16 v3, p15

    move-object v4, v13

    const/4 v6, 0x3

    invoke-direct/range {v0 .. v6}, Ld44/fb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_58
    check-cast v0, Lp69/b;

    iget-object v1, v14, Lc84/m;->K:Ljava/lang/String;

    const/16 v26, 0x1

    if-nez v1, :cond_59

    const/16 v26, 0x0

    :cond_59
    and-int v1, v12, v17

    const/4 v2, 0x1

    if-eq v1, v15, :cond_5a

    const/4 v2, 0x0

    :cond_5a
    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v2

    and-int/lit16 v2, v12, 0x380

    const/4 v3, 0x1

    const/16 v4, 0x100

    if-eq v2, v4, :cond_5b

    const/4 v3, 0x0

    :cond_5b
    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, p9

    if-nez v1, :cond_5c

    if-ne v3, v9, :cond_5d

    :cond_5c
    new-instance v3, Lcom/anthropic/claude/chat/menu/b;

    move-object/from16 v1, p2

    invoke-direct {v3, v4, v11, v1}, Lcom/anthropic/claude/chat/menu/b;-><init>(Le50/v;Ll08/j;Lp69/b;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5d
    check-cast v3, Lp69/j;

    invoke-static {v8, v4, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    if-eqz p1, :cond_5e

    const/4 v14, 0x1

    if-nez v16, :cond_5f

    :cond_5e
    const/4 v14, 0x0

    :cond_5f
    new-instance v16, Le50/q;

    move-object/from16 v17, p20

    move/from16 v18, p21

    move-object/from16 v19, p0

    move-object/from16 v20, p14

    move-object/from16 v21, p2

    move-object/from16 v22, p16

    move-object/from16 v23, p3

    move-object/from16 v24, v11

    move/from16 v27, p10

    move-object/from16 v28, p12

    move-object/from16 v29, v0

    move-object/from16 v30, p6

    move-object/from16 v31, p17

    move-object/from16 v32, p13

    move-object/from16 v34, p19

    move-object/from16 v35, p4

    invoke-direct/range {v16 .. v35}, Le50/q;-><init>(Lp69/j;ZLc84/m;Lp69/b;Lp69/b;Lp69/j;Lp69/b;Ll08/j;Li73/c;ZZLp69/g;Lp69/b;Lp69/b;Lp69/j;Lp69/b;Le81/f7;Lp92/p;Lp69/g;)V

    const/high16 v1, -0x3f000000    # -8.0f

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v3, v3

    const/16 v5, 0x20

    shl-long/2addr v1, v5

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    or-long v18, v1, v3

    shr-int/lit8 v1, v12, 0x3

    and-int/lit8 v1, v1, 0x70

    or-int/lit16 v1, v1, 0x6000

    move/from16 v31, v1

    shr-int/lit8 v1, v12, 0xc

    const v2, 0xe000

    and-int/2addr v1, v2

    or-int/lit16 v1, v1, 0xc00

    move-object/from16 v15, p2

    move-object/from16 v28, p8

    move-object/from16 v30, v8

    move/from16 v32, v1

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x1

    const/16 v29, 0x0

    const v33, 0x19fe8

    invoke-static/range {v14 .. v33}, Lh03/bw;->B(ZLp69/b;Lp69/j;Lh03/b9;JLk3/c1;Ld5/b5;Lk51/fj;Ljava/lang/String;FZZZLj6/w;Lp69/k;Lh9/m;III)V

    new-instance v9, Le50/r;

    move-object/from16 v10, p0

    move-object/from16 v12, p5

    move-object/from16 v13, p6

    move-object v14, v15

    move-object/from16 v15, p7

    move-object/from16 v16, p12

    move-object/from16 v17, p17

    move-object/from16 v18, v0

    move-object/from16 v19, p19

    move-object/from16 v20, v36

    invoke-direct/range {v9 .. v20}, Le50/r;-><init>(Lc84/m;Ll08/j;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lp69/j;Lp69/b;Lp92/p;Lh9/c6;)V

    const v0, 0x12e6baa3

    invoke-static {v0, v9, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    move-object v4, v11

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v9, 0xc00

    const/4 v10, 0x6

    invoke-static/range {v4 .. v10}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    goto :goto_12

    :cond_60
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_12
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_61

    new-instance v37, Le50/p;

    move/from16 p23, p24

    move/from16 p24, p25

    move/from16 p25, p26

    const/16 p26, 0x1

    invoke-direct/range {v37 .. v64}, Le50/p;-><init>(Lc84/m;ZLp69/b;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Lp69/b;Lj6/w;Le50/v;ZLjava/lang/String;Lp69/g;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lp69/j;Lp69/g;Lp92/p;Lp69/j;ZIIIIB)V

    goto/16 :goto_e

    :cond_61
    return-void
.end method

.method public static final C(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ll08/j;Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lh9/m;II)V
    .locals 27

    move-object/from16 v8, p13

    check-cast v8, Lh9/bf;

    const v0, 0x5bdf7a82

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v4, p14

    move-object/from16 v6, p0

    invoke-static {v8, v6, v4, v4}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p1

    invoke-static {v8, v10, v4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p2

    invoke-static {v8, v1, v4, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v3

    and-int/lit16 v0, v4, 0xc00

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p3, :cond_0

    new-instance v0, Lk32/dn;

    move-object/from16 v1, p3

    invoke-direct {v0, v1}, Lk32/dn;-><init>(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_1

    const/16 v1, 0x800

    :cond_1
    or-int/2addr v3, v1

    :cond_2
    move-object/from16 v0, p4

    invoke-static {v8, v0, v4, v3}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p5

    invoke-static {v8, v2, v4, v0}, Lg51/d;->HM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v9, p8

    invoke-static {v8, v9, v4, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v7, p9

    invoke-static {v8, v7, v4, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    move/from16 v1, p15

    move-object/from16 v12, p10

    invoke-static {v8, v12, v1, v1}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v15, p11

    invoke-static {v8, v15, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v13, p12

    invoke-static {v8, v13, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    const v0, 0x12492493

    and-int/2addr v0, v3

    const v1, 0x12492492

    if-ne v0, v1, :cond_3

    and-int/lit16 v0, v4, 0x93

    const/4 v1, 0x0

    const/16 v5, 0x92

    if-eq v0, v5, :cond_4

    :cond_3
    const/4 v1, 0x1

    :cond_4
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_a

    sget-object v5, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Dismissed;

    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v11, 0x0

    if-eqz v0, :cond_5

    const v0, 0x5b7a4cbe

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto/16 :goto_0

    :cond_5
    sget-object v0, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Rename;->INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Rename;

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    const v0, 0x5b7b4214

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0x7e

    invoke-static {v6, v10, v8, v0}, Le51/j;->Q(Ljava/lang/String;Ljava/lang/String;Lh9/m;I)Le51/g;

    move-result-object v0

    const/4 v1, 0x4

    invoke-static {v4, v1}, Lg51/r;->D(II)Z

    move-result v1

    const/high16 v2, 0x4000000

    invoke-static {v3, v2}, Lg51/r;->D(II)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Le00/gb;

    const/4 v4, 0x3

    invoke-direct {v2, v12, v9, v4}, Le00/gb;-><init>(Lp69/g;Lp69/b;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    shr-int/lit8 v2, v3, 0x12

    and-int/lit16 v9, v2, 0x380

    shr-int/lit8 v2, v3, 0x9

    and-int/lit16 v2, v2, 0x1c00

    or-int/2addr v9, v2

    move-object/from16 v2, p8

    move-object/from16 v3, p6

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v10, 0xf0

    invoke-static/range {v0 .. v10}, Le51/j;->G(Le51/g;Lp69/g;Lp69/b;Lp69/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto/16 :goto_0

    :cond_6
    sget-object v0, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Delete;->INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Delete;

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v14, 0x1

    if-eqz v0, :cond_8

    const v0, 0x5b81af04

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0xe

    const/4 v1, 0x2

    invoke-static {v6, v11, v8, v0, v1}, Le51/j;->M(Ljava/lang/String;ZLh9/m;II)Le51/b;

    move-result-object v5

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v7, v0, :cond_7

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    move-object v7, v10

    :cond_7
    check-cast v7, Ljava/lang/String;

    const/high16 v0, 0x4800000

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld45/c1;

    move-object/from16 v4, p7

    const/16 v2, 0xa

    invoke-direct {v1, v9, v4, v2}, Ld45/c1;-><init>(Lp69/b;Lp69/b;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    new-instance v0, Lk32/bp;

    invoke-direct {v0, v6}, Lk32/bp;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    invoke-virtual {v5}, Lk48/d;->M8()Z

    move-result v1

    const/16 v2, 0x30

    invoke-static {v0, v14, v1, v8, v2}, Le51/j;->N(Ljava/util/Set;ZZLh9/m;I)Ljava/lang/String;

    move-result-object v6

    shr-int/lit8 v0, v3, 0x3

    and-int/lit8 v0, v0, 0x70

    const/high16 v1, 0x30000

    or-int/2addr v0, v1

    shr-int/lit8 v1, v3, 0xf

    and-int/lit16 v9, v1, 0x1c00

    or-int/2addr v9, v0

    move-object v2, v5

    move/from16 v3, p2

    move-object/from16 v5, p8

    const/4 v10, 0x0

    invoke-static/range {v2 .. v10}, Le51/j;->C(Lk48/b;ZLp69/b;Lp69/b;Ljava/lang/String;Ljava/lang/String;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto/16 :goto_0

    :cond_8
    sget-object v0, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$ChangeProject;->INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$ChangeProject;

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    const v0, 0x5b8d4782

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v3, 0xc

    and-int/lit8 v0, v0, 0xe

    or-int/lit8 v0, v0, 0x30

    move-object/from16 v1, p4

    invoke-static {v1, v5, v8, v0}, Ll01/bn;->B(Ll08/j;Ljava/lang/Object;Lh9/m;I)V

    const-class v0, Li73/b;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Li73/b;

    new-instance v0, Lk32/bp;

    invoke-direct {v0, v6}, Lk32/bp;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v17

    const/high16 v0, 0x4000000

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    const/16 v1, 0x24

    invoke-static {v4, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld44/c;

    invoke-direct {v1, v9, v12, v15, v14}, Ld44/c;-><init>(Lp69/b;Lp69/g;Lp69/b;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lp69/b;

    const/4 v0, 0x4

    invoke-static {v4, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Le46/k;

    invoke-direct {v1, v12, v14}, Le46/k;-><init>(Lp69/g;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Lp69/b;

    const/16 v0, 0x100

    invoke-static {v4, v0}, Lg51/r;->D(II)Z

    move-result v0

    const/high16 v1, 0x24000000

    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le21/k;

    const/16 v2, 0xb

    invoke-direct {v1, v13, v9, v7, v2}, Le21/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lp69/g;

    invoke-static {v8}, Ll01/bn;->G(Lh9/m;)Lp69/b;

    move-result-object v23

    shr-int/lit8 v0, v3, 0x6

    and-int/lit8 v25, v0, 0x70

    shr-int/lit8 v0, v3, 0x9

    const/high16 v1, 0x70000

    and-int/2addr v0, v1

    or-int v25, v0, v25

    check-cast v16, Li87/v;

    move-object/from16 v18, p3

    move-object/from16 v22, p8

    move-object/from16 v24, v8

    invoke-virtual/range {v16 .. v25}, Li87/v;->B(Ljava/util/Set;Ljava/lang/String;Lp69/b;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_9
    const v0, -0x1e14d44b

    invoke-static {v0, v11, v8}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_a
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v26, Ld64/cl;

    move/from16 p13, p14

    move/from16 p14, p15

    invoke-direct/range {v26 .. v41}, Ld64/cl;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ll08/j;Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lp69/b;Lp69/g;II)V

    move-object/from16 v1, v26

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_b
    return-void
.end method

.method public static final D(Lh9/m;I)V
    .locals 4

    check-cast p0, Lh9/bf;

    const v0, -0x39e251de

    invoke-virtual {p0, v0}, Lh9/bf;->CG(I)Lh9/m;

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    :cond_0
    and-int/lit8 v1, p1, 0x1

    invoke-virtual {p0, v0, v1}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lm1/d0;->B:Lh9/b7;

    invoke-virtual {p0, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lm1/cz;

    invoke-virtual {p0, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/bw;

    const/4 v2, 0x2

    invoke-direct {v1, v3, v2}, Ld98/bw;-><init>(Lm1/cz;B)V

    invoke-static {p0, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v3, v0, p0}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p0}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Ld37/dr;

    const/16 v2, 0x18

    invoke-direct {v1, p1, v2}, Ld37/dr;-><init>(IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final F(Lc84/m;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lp69/b;Lp69/b;Lp69/g;Lp69/j;Lp92/p;ZLh9/m;I)Le50/b;
    .locals 28

    move-object/from16 v8, p11

    sget-object v6, Lh9/l;->B:Lh9/bs;

    invoke-static/range {p11 .. p11}, Lg35/k;->B(Lh9/m;)Lg35/j;

    move-result-object v15

    sget-object v0, Lg16/q;->C:Lg16/m;

    const/4 v11, 0x0

    if-nez v0, :cond_0

    move-object v0, v8

    check-cast v0, Lh9/bf;

    const v1, -0x3d2c6c1f

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v0, v11}, Lh9/bf;->Z(Z)V

    const/4 v4, 0x0

    goto :goto_0

    :cond_0
    move-object v9, v8

    check-cast v9, Lh9/bf;

    const v0, -0x33858e8c    # -6.5652176E7f

    invoke-virtual {v9, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v9, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg16/b2;

    invoke-virtual {v9, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v9}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_1

    if-ne v3, v6, :cond_2

    :cond_1
    new-instance v3, Ld43/k;

    const/4 v0, 0x7

    invoke-direct {v3, v4, v0}, Ld43/k;-><init>(Lg16/b2;B)V

    invoke-virtual {v9, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v3, Lp69/g;

    const-class v0, Le50/c1;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    move-object v4, v9

    const/4 v2, 0x0

    const/4 v5, 0x4

    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v0

    check-cast v0, Le50/c1;

    iget-object v4, v0, Le50/c1;->CG:Li73/c;

    invoke-virtual {v9, v11}, Lh9/bf;->Z(Z)V

    :goto_0
    move-object/from16 v12, p0

    const/4 v3, 0x0

    if-eqz v4, :cond_b

    iget-object v0, v12, Lc84/m;->K:Ljava/lang/String;

    const/4 v5, 0x1

    if-nez v0, :cond_3

    const/4 v5, 0x0

    :cond_3
    move-object v0, v4

    check-cast v0, Li88/d;

    iget-object v7, v0, Li88/d;->D:Li88/bv;

    if-eqz v5, :cond_4

    iget-object v0, v7, Li88/bv;->G:Lh9/b3;

    :goto_1
    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_2

    :cond_4
    iget-object v0, v0, Li88/d;->J:Lh9/b3;

    goto :goto_1

    :goto_2
    if-eqz v0, :cond_5

    sget-object v0, Lc84/bv;->CH:Lc84/bv;

    invoke-virtual {v12, v0}, Lc84/m;->D(Lc84/bv;)Z

    move-result v0

    const/4 v9, 0x1

    if-nez v0, :cond_6

    :cond_5
    const/4 v9, 0x0

    :cond_6
    new-instance v3, Le50/bz;

    if-eqz v9, :cond_7

    const/4 v10, 0x1

    if-nez v5, :cond_8

    :cond_7
    const/4 v10, 0x0

    :cond_8
    iget-object v0, v12, Lc84/m;->L:Lc84/db;

    if-eqz v0, :cond_9

    iget-object v0, v7, Li88/bv;->K:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_a

    :cond_9
    const/4 v1, 0x0

    :cond_a
    invoke-direct {v3, v4, v9, v10, v1}, Le50/bz;-><init>(Li73/c;ZZZ)V

    :cond_b
    and-int/lit8 v18, p12, 0xe

    invoke-static {v12, v8}, Lcom/anthropic/claude/chat/menu/c;->K(Lc84/m;Lh9/m;)Li85/bg;

    move-result-object v17

    iget-object v0, v12, Lc84/m;->Z:Lc84/bb;

    if-nez v0, :cond_c

    move-object v0, v8

    check-cast v0, Lh9/bf;

    const v1, -0x43cb3e18

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v0, v11}, Lh9/bf;->Z(Z)V

    const/16 v16, 0x0

    goto :goto_3

    :cond_c
    move-object v0, v8

    check-cast v0, Lh9/bf;

    const v1, -0x2338197b

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    invoke-static {v0}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    move-result-object v16

    invoke-virtual {v0, v11}, Lh9/bf;->Z(Z)V

    :goto_3
    if-eqz v3, :cond_d

    iget-boolean v0, v3, Le50/bz;->D:Z

    const/4 v1, 0x1

    if-ne v0, v1, :cond_d

    if-eqz p6, :cond_d

    move-object v0, v8

    check-cast v0, Lh9/bf;

    const v1, -0x23380b26

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    invoke-static {v0}, Ld72/nr;->C2(Lh9/m;)Le50/c0;

    move-result-object v20

    invoke-virtual {v0, v11}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_d
    move-object v0, v8

    check-cast v0, Lh9/bf;

    const v1, -0x43c8b6f8

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v0, v11}, Lh9/bf;->Z(Z)V

    const/16 v20, 0x0

    :goto_4
    sget-object v0, Lk34/c;->B:Lh9/b7;

    check-cast v8, Lh9/bf;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk34/b;

    iget v4, v0, Lk34/b;->CN:I

    sget-object v0, Le50/bt;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v13

    move-object v0, v13

    check-cast v0, Le50/bs;

    if-eqz p10, :cond_e

    const/4 v13, 0x0

    :cond_e
    check-cast v13, Le50/bs;

    xor-int/lit8 v0, v18, 0x6

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-le v0, v2, :cond_f

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    :cond_f
    and-int/lit8 v0, p12, 0x6

    if-eq v0, v2, :cond_10

    const/4 v1, 0x0

    :cond_10
    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v17

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v16

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v20

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v4}, Lh9/bf;->J(I)Z

    move-result v5

    or-int/2addr v5, v0

    and-int/lit8 v0, p12, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-le v0, v2, :cond_11

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    :cond_11
    and-int/lit8 v0, p12, 0x30

    if-eq v0, v2, :cond_12

    const/4 v1, 0x0

    :cond_12
    or-int/2addr v5, v1

    move/from16 v7, p12

    and-int/lit16 v0, v7, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/4 v1, 0x1

    const/16 v2, 0x100

    if-le v0, v2, :cond_13

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_14

    :cond_13
    and-int/lit16 v0, v7, 0x180

    if-eq v0, v2, :cond_14

    const/4 v1, 0x0

    :cond_14
    or-int/2addr v5, v1

    and-int/lit16 v0, v7, 0x1c00

    xor-int/lit16 v0, v0, 0xc00

    const/16 v2, 0x800

    if-le v0, v2, :cond_15

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16

    :cond_15
    and-int/lit16 v0, v7, 0xc00

    const/4 v1, 0x0

    if-ne v0, v2, :cond_17

    :cond_16
    const/4 v1, 0x1

    :cond_17
    or-int/2addr v5, v1

    const v0, 0xe000

    and-int/2addr v0, v7

    xor-int/lit16 v0, v0, 0x6000

    const/4 v1, 0x1

    const/16 v2, 0x4000

    if-le v0, v2, :cond_18

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    :cond_18
    and-int/lit16 v0, v7, 0x6000

    if-eq v0, v2, :cond_19

    const/4 v1, 0x0

    :cond_19
    or-int/2addr v5, v1

    const/high16 v0, 0x70000

    and-int/2addr v0, v7

    const/high16 v2, 0x30000

    xor-int/2addr v0, v2

    const/4 v1, 0x1

    const/high16 v7, 0x20000

    if-le v0, v7, :cond_1a

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b

    :cond_1a
    and-int v0, p12, v2

    if-eq v0, v7, :cond_1b

    const/4 v1, 0x0

    :cond_1b
    or-int/2addr v5, v1

    const/high16 v0, 0x380000

    and-int v0, p12, v0

    const/high16 v2, 0x180000

    xor-int/2addr v0, v2

    const/4 v1, 0x1

    const/high16 v7, 0x100000

    if-le v0, v7, :cond_1c

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    :cond_1c
    and-int v0, p12, v2

    if-eq v0, v7, :cond_1d

    const/4 v1, 0x0

    :cond_1d
    or-int/2addr v5, v1

    const/high16 v0, 0x1c00000

    and-int v0, p12, v0

    const/high16 v2, 0xc00000

    xor-int/2addr v0, v2

    const/4 v1, 0x1

    const/high16 v7, 0x800000

    if-le v0, v7, :cond_1e

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1f

    :cond_1e
    and-int v0, p12, v2

    if-eq v0, v7, :cond_1f

    const/4 v1, 0x0

    :cond_1f
    or-int/2addr v5, v1

    const/high16 v0, 0xe000000

    and-int v0, p12, v0

    const/high16 v2, 0x6000000

    xor-int/2addr v0, v2

    const/4 v1, 0x1

    const/high16 v7, 0x4000000

    if-le v0, v7, :cond_20

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_21

    :cond_20
    and-int v0, p12, v2

    if-eq v0, v7, :cond_21

    const/4 v1, 0x0

    :cond_21
    or-int/2addr v5, v1

    const/high16 v0, 0x70000000

    and-int v0, p12, v0

    const/high16 v2, 0x30000000

    xor-int/2addr v0, v2

    const/4 v1, 0x1

    const/high16 v7, 0x20000000

    if-le v0, v7, :cond_22

    move-object/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_23

    :cond_22
    and-int v0, p12, v2

    if-eq v0, v7, :cond_23

    const/4 v1, 0x0

    :cond_23
    or-int/2addr v1, v5

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    if-nez v1, :cond_24

    if-ne v9, v6, :cond_25

    :cond_24
    new-instance v9, Le50/b;

    new-instance v10, Le50/j;

    move-object v11, v12

    move-object/from16 v12, p8

    move-object/from16 v14, p4

    move-object/from16 v18, p5

    move-object/from16 v19, v3

    move-object/from16 v21, p6

    move-object/from16 v22, p7

    move-object/from16 v23, p2

    move-object/from16 v24, p9

    move-object/from16 v25, p1

    move/from16 v26, v4

    move-object/from16 v27, p3

    invoke-direct/range {v10 .. v27}, Le50/j;-><init>(Lc84/m;Lp69/j;Le50/bs;Lp69/j;Lg35/j;Lg16/b2;Li85/bg;Lp69/b;Le50/bz;Le50/c0;Lp69/b;Lp69/g;Lp69/b;Lp92/p;Lp69/b;ILp69/b;)V

    invoke-direct {v9, v10}, Le50/b;-><init>(Le50/j;)V

    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_25
    check-cast v9, Le50/b;

    return-object v9
.end method

.method public static final G(Lc84/m;)Z
    .locals 2

    iget-object v0, p0, Lc84/m;->X:Ljava/util/List;

    if-nez v0, :cond_0

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    :cond_0
    sget-object v1, Lc84/bv;->CG:Lc84/bv;

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0}, Lcom/anthropic/claude/chat/menu/c;->H(Lc84/m;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lc84/bv;->CH:Lc84/bv;

    invoke-virtual {p0, v0}, Lc84/m;->D(Lc84/bv;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lc84/m;->L:Lc84/db;

    if-nez v0, :cond_1

    iget-object v0, p0, Lc84/m;->Z:Lc84/bb;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public static final H(Lc84/m;)Z
    .locals 1

    sget-object v0, Lc84/bv;->CF:Lc84/bv;

    invoke-virtual {p0, v0}, Lc84/m;->D(Lc84/bv;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lc84/m;->J:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public static final J(Le81/f7;Lc84/bb;Ljava/lang/String;Lp92/p;)V
    .locals 8

    new-instance v4, Le50/k;

    const/4 v7, 0x0

    invoke-direct {v4, p3, v7}, Le50/k;-><init>(Lp92/p;B)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lc84/bb;->CG:Lc84/bb;

    const/4 v3, 0x1

    if-eq p1, v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    iget-object v6, p0, Le81/f7;->X:Lg12/z;

    new-instance v0, Le81/dm;

    move-object v1, p0

    move-object v2, p2

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Le81/dm;-><init>(Le81/f7;Ljava/lang/String;ZLe50/k;Lc84/bb;)V

    const/4 v1, 0x3

    invoke-static {v6, v7, v7, v0, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public static final K(Lc84/m;Lh9/m;)Li85/bg;
    .locals 4

    sget-object v0, Li73/k;->B:Lh9/b7;

    check-cast p1, Lh9/bf;

    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li85/bg;

    const/4 v2, 0x0

    if-eqz v3, :cond_1

    iget-object v0, p0, Lc84/m;->K:Ljava/lang/String;

    if-nez v0, :cond_1

    sget-object v0, Lc84/bv;->CH:Lc84/bv;

    invoke-virtual {p0, v0}, Lc84/m;->D(Lc84/bv;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p0, p0, Lc84/m;->B:Ljava/lang/String;

    iget-object v0, v3, Li85/bg;->CL:Lg21/k;

    sget-object v1, Li72/b;->C:Li72/b;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Li72/b;->L()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, v3, Li85/bg;->CM:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li88/h;

    invoke-virtual {v0}, Li88/h;->D()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, v3, Li85/bg;->CG:Lg16/b2;

    const-class v1, Lf16/f0;

    invoke-virtual {v0, v1, v2}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf16/f0;

    invoke-virtual {v0}, Lf16/f0;->C()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0}, Lk32/cm;->H(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    :cond_0
    if-eqz v0, :cond_1

    return-object v3

    :cond_1
    return-object v2
.end method
