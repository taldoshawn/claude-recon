.class public abstract Lcom/anthropic/claude/chat/bottomsheet/b2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ll08/j;ZZLh9/m;II)V
    .locals 7

    check-cast p3, Lh9/bf;

    const v0, 0x464e85cb

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p3, p0, p4, p4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p1, p4, p5, v0}, Lg51/d;->B6(Ljava/lang/Object;ZIII)I

    move-result v0

    invoke-static {p3, p2, p4, p5, v0}, Lg51/d;->BP(Ljava/lang/Object;ZIII)I

    move-result v3

    invoke-static {p3, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_7

    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_1

    const/4 p2, 0x1

    :cond_1
    invoke-static {p3}, Lf89/t;->BD(Lh9/m;)Z

    move-result v4

    invoke-static {p0}, Lj77/ck;->CM(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    instance-of v5, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    if-eqz p2, :cond_3

    sget-object v0, Ll07/j;->F:Lh9/b7;

    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    if-eqz p1, :cond_3

    :cond_2
    if-eqz v4, :cond_3

    const/4 v4, 0x1

    if-nez v5, :cond_4

    :cond_3
    const/4 v4, 0x0

    :cond_4
    and-int/lit8 v0, v3, 0xe

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-eq v0, v2, :cond_6

    and-int/lit8 v0, v3, 0x8

    if-eqz v0, :cond_5

    invoke-virtual {p3, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    :cond_5
    const/4 v1, 0x0

    :cond_6
    new-instance v0, Ld45/cr;

    const/16 v2, 0xc

    invoke-direct {v0, p0, v2}, Ld45/cr;-><init>(Ll08/j;B)V

    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    const/4 v1, 0x0

    invoke-static {v0, v4, p3, v1, v1}, Lf93/h;->B(Lp69/b;ZLh9/m;II)V

    goto :goto_0

    :cond_7
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v6, Le00/cw;

    move p3, p4

    move p4, p5

    const/4 p5, 0x0

    invoke-direct/range {v6 .. v12}, Le00/cw;-><init>(Ljava/lang/Object;ZZIIB)V

    iput-object v6, v0, Lh9/ct;->F:Lp69/j;

    :cond_8
    return-void
.end method

.method public static final C(Ld98/bg6;Lp69/b;Ld77/c7;Le00/bb;Ll08/j;Ll08/j;Ll08/j;Lp69/b;Lh99/f;ZZLe92/hm;ZLp69/b;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lp69/j;ZLp69/j;Lp69/g;Lp70/x;Lk65/b;Lp69/b;Lp69/b;ZLb76/v;Lp69/b;Lp69/j;Lp69/b;Lp69/b;Lp69/j;Lp69/b;Lp69/g;Lp69/g;Lh9/m;IIII)V
    .locals 84

    move-object/from16 v8, p36

    check-cast v8, Lh9/bf;

    const v0, -0x6ea434bb

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p37, 0x6

    move-object/from16 v10, p0

    move/from16 v12, p37

    if-nez v0, :cond_1

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v12, 0x2

    if-eqz v0, :cond_0

    const/4 v12, 0x4

    :cond_0
    or-int v12, p37, v12

    :cond_1
    and-int/lit8 v0, p37, 0x30

    if-nez v0, :cond_3

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v12, v1

    :cond_3
    move/from16 v3, p37

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_5

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v12, v1

    :cond_5
    and-int/lit16 v0, v3, 0xc00

    move-object/from16 v5, p3

    if-nez v0, :cond_7

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_6

    const/16 v1, 0x800

    :cond_6
    or-int/2addr v12, v1

    :cond_7
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_a

    const v0, 0x8000

    and-int/2addr v0, v3

    move-object/from16 v1, p4

    if-nez v0, :cond_8

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_8
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x2000

    if-eqz v0, :cond_9

    const/16 v1, 0x4000

    :cond_9
    or-int/2addr v12, v1

    :cond_a
    const/high16 v4, 0x30000

    and-int v0, p37, v4

    const/high16 v17, 0x40000

    if-nez v0, :cond_d

    and-int v0, p37, v17

    move-object/from16 v3, p5

    if-nez v0, :cond_b

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_b
    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/high16 v1, 0x10000

    if-eqz v0, :cond_c

    const/high16 v1, 0x20000

    :cond_c
    or-int/2addr v12, v1

    :cond_d
    const/high16 v3, 0x180000

    and-int v0, p37, v3

    if-nez v0, :cond_10

    const/high16 v0, 0x200000

    and-int v0, p37, v0

    move-object/from16 v1, p6

    if-nez v0, :cond_e

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_2

    :cond_e
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_2
    const/high16 v1, 0x80000

    if-eqz v0, :cond_f

    const/high16 v1, 0x100000

    :cond_f
    or-int/2addr v12, v1

    :cond_10
    const/high16 v6, 0xc00000

    and-int v0, p37, v6

    if-nez v0, :cond_12

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_11

    const/high16 v1, 0x800000

    :cond_11
    or-int/2addr v12, v1

    :cond_12
    const/high16 v7, 0x6000000

    and-int v0, p37, v7

    if-nez v0, :cond_15

    const/high16 v0, 0x8000000

    and-int v0, p37, v0

    move-object/from16 v1, p8

    if-nez v0, :cond_13

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_3

    :cond_13
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_3
    const/high16 v1, 0x2000000

    if-eqz v0, :cond_14

    const/high16 v1, 0x4000000

    :cond_14
    or-int/2addr v12, v1

    :cond_15
    const/high16 v9, 0x30000000

    and-int v0, p37, v9

    if-nez v0, :cond_17

    move/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_16

    const/high16 v1, 0x20000000

    :cond_16
    or-int/2addr v12, v1

    :cond_17
    and-int/lit8 v0, p38, 0x6

    move/from16 v15, p38

    if-nez v0, :cond_19

    move/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/4 v15, 0x2

    if-eqz v0, :cond_18

    const/4 v15, 0x4

    :cond_18
    or-int v15, p38, v15

    :cond_19
    and-int/lit8 v0, p38, 0x30

    if-nez v0, :cond_1b

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_1a

    const/16 v1, 0x20

    :cond_1a
    or-int/2addr v15, v1

    :cond_1b
    move/from16 v11, p38

    and-int/lit16 v0, v11, 0x180

    if-nez v0, :cond_1d

    move/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1c

    const/16 v1, 0x100

    :cond_1c
    or-int/2addr v15, v1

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
    or-int/2addr v15, v1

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
    or-int/2addr v15, v1

    :cond_21
    and-int v0, p38, v4

    if-nez v0, :cond_23

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_22

    const/high16 v1, 0x20000

    :cond_22
    or-int/2addr v15, v1

    :cond_23
    and-int v0, p38, v3

    if-nez v0, :cond_25

    move-object/from16 v0, p16

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_24

    const/high16 v1, 0x100000

    :cond_24
    or-int/2addr v15, v1

    :cond_25
    and-int v0, p38, v6

    if-nez v0, :cond_27

    move-object/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_26

    const/high16 v1, 0x800000

    :cond_26
    or-int/2addr v15, v1

    :cond_27
    and-int v0, p38, v7

    if-nez v0, :cond_29

    move-object/from16 v0, p18

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_28

    const/high16 v1, 0x4000000

    :cond_28
    or-int/2addr v15, v1

    :cond_29
    and-int v0, p38, v9

    if-nez v0, :cond_2b

    move/from16 v0, p19

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_2a

    const/high16 v1, 0x20000000

    :cond_2a
    or-int/2addr v15, v1

    :cond_2b
    and-int/lit8 v0, p39, 0x6

    move/from16 v11, p39

    if-nez v0, :cond_2d

    move-object/from16 v0, p20

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v11, 0x2

    if-eqz v0, :cond_2c

    const/4 v11, 0x4

    :cond_2c
    or-int v11, p39, v11

    :cond_2d
    and-int/lit8 v0, p39, 0x30

    if-nez v0, :cond_2f

    move-object/from16 v0, p21

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2e

    const/16 v1, 0x20

    :cond_2e
    or-int/2addr v11, v1

    :cond_2f
    move/from16 v13, p39

    and-int/lit16 v0, v13, 0x180

    if-nez v0, :cond_31

    move-object/from16 v0, p22

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_30

    const/16 v1, 0x100

    :cond_30
    or-int/2addr v11, v1

    :cond_31
    and-int/lit16 v0, v13, 0xc00

    if-nez v0, :cond_33

    move-object/from16 v0, p23

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_32

    const/16 v1, 0x800

    :cond_32
    or-int/2addr v11, v1

    :cond_33
    and-int/lit16 v0, v13, 0x6000

    if-nez v0, :cond_35

    move-object/from16 v0, p24

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_34

    const/16 v1, 0x4000

    :cond_34
    or-int/2addr v11, v1

    :cond_35
    and-int v0, p39, v4

    if-nez v0, :cond_37

    move-object/from16 v0, p25

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_36

    const/high16 v1, 0x20000

    :cond_36
    or-int/2addr v11, v1

    :cond_37
    and-int v0, p39, v3

    if-nez v0, :cond_39

    move/from16 v0, p26

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_38

    const/high16 v1, 0x100000

    :cond_38
    or-int/2addr v11, v1

    :cond_39
    and-int v0, p39, v6

    if-nez v0, :cond_3b

    move-object/from16 v0, p27

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_3a

    const/high16 v1, 0x800000

    :cond_3a
    or-int/2addr v11, v1

    :cond_3b
    and-int v0, p39, v7

    if-nez v0, :cond_3d

    move-object/from16 v0, p28

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_3c

    const/high16 v1, 0x4000000

    :cond_3c
    or-int/2addr v11, v1

    :cond_3d
    and-int v0, p39, v9

    if-nez v0, :cond_3f

    move-object/from16 v0, p29

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_3e

    const/high16 v1, 0x20000000

    :cond_3e
    or-int/2addr v11, v1

    :cond_3f
    and-int/lit8 v0, p40, 0x6

    move/from16 v57, p40

    if-nez v0, :cond_41

    move-object/from16 v0, p30

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_40

    const/4 v1, 0x4

    :cond_40
    or-int v57, p40, v1

    :cond_41
    and-int/lit8 v0, p40, 0x30

    if-nez v0, :cond_43

    move-object/from16 v0, p31

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_42

    const/16 v1, 0x20

    :cond_42
    or-int v57, v57, v1

    :cond_43
    move/from16 v3, p40

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_45

    move-object/from16 v0, p32

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_44

    const/16 v1, 0x100

    :cond_44
    or-int v57, v57, v1

    :cond_45
    and-int/lit16 v0, v3, 0xc00

    if-nez v0, :cond_47

    move-object/from16 v0, p33

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_46

    const/16 v1, 0x800

    :cond_46
    or-int v57, v57, v1

    :cond_47
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_49

    move-object/from16 v0, p34

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_48

    const/16 v1, 0x4000

    :cond_48
    or-int v57, v57, v1

    :cond_49
    and-int v0, p40, v4

    if-nez v0, :cond_4b

    move-object/from16 v0, p35

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_4a

    const/high16 v1, 0x20000

    :cond_4a
    or-int v57, v57, v1

    :cond_4b
    const v1, 0x12492493

    and-int v0, v12, v1

    const v2, 0x12492492

    if-ne v0, v2, :cond_4c

    and-int v0, v15, v1

    if-ne v0, v2, :cond_4c

    and-int v0, v11, v1

    if-ne v0, v2, :cond_4c

    const v0, 0x12493

    and-int v0, v57, v0

    const/4 v1, 0x0

    const v2, 0x12492

    if-eq v0, v2, :cond_4d

    :cond_4c
    const/4 v1, 0x1

    :cond_4d
    and-int/lit8 v0, v12, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_a3

    const-class v0, Lc68/b1;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v39

    check-cast v39, Lc68/b1;

    sget-object v0, Ld98/gs;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_a2

    const v0, 0x44581f19

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v13, 0x0

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    invoke-static/range {p5 .. p5}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$Closed;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v16

    new-array v4, v13, [Ljava/lang/Object;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v3, v9, :cond_4e

    new-instance v3, Ld98/vj;

    const/16 v0, 0x17

    invoke-direct {v3, v0}, Ld98/vj;-><init>(B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4e
    check-cast v3, Lp69/b;

    const/16 v6, 0x30

    invoke-static {v4, v3, v8, v6}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v45

    check-cast v45, Lh9/c6;

    sget-object v0, Lk65/b3;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lk65/b9;

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->C(Lh9/m;)Lh0/fx;

    move-result-object v0

    invoke-interface {v0}, Lh0/fx;->D()Ld3/ck;

    move-result-object v25

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    const/16 v59, 0x0

    if-ne v14, v9, :cond_4f

    invoke-static {v13}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v14

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4f
    check-cast v14, Lh9/c6;

    invoke-interface/range {v45 .. v45}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_50

    const/4 v2, 0x1

    if-eqz v16, :cond_51

    :cond_50
    const/4 v2, 0x0

    :cond_51
    const-string v0, "chat.artifact_sheet.scrim"

    sget-object v34, Lj6/s;->CF:Lj6/s;

    move-object/from16 v1, v34

    invoke-static {v1, v0}, Landroidx/compose/ui/platform/b;->B(Lj6/w;Ljava/lang/String;)Lj6/w;

    move-result-object v0

    invoke-static {v0, v5}, Lk68/h;->H(Lj6/w;Ljava/lang/Object;)Lj6/w;

    move-result-object v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_52

    new-instance v0, Le00/ck;

    const/4 v4, 0x3

    invoke-direct {v0, v14, v4}, Le00/ck;-><init>(Lh9/c6;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_52
    check-cast v0, Lp69/b;

    invoke-static {v3, v0, v8, v6, v13}, Lh11/bl;->B(Lj6/w;Lp69/b;Lh9/m;II)Lj6/w;

    move-result-object v5

    invoke-interface {v14}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lk65/w;

    if-nez v4, :cond_53

    const v0, -0x766e35d9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto :goto_4

    :cond_53
    const v0, -0x766e35d8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_54

    if-ne v3, v9, :cond_55

    :cond_54
    new-instance v3, Le00/d1;

    invoke-direct {v3, v4, v13}, Le00/d1;-><init>(Lk65/w;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_55
    check-cast v3, Lp69/g;

    invoke-static {v1, v3}, Lk3/k;->S(Lj6/w;Lp69/g;)Lj6/w;

    move-result-object v0

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_4
    if-nez v0, :cond_56

    move-object v0, v1

    :cond_56
    invoke-interface {v5, v0}, Lj6/w;->TS(Lj6/w;)Lj6/w;

    move-result-object v0

    move-object v3, v8

    const/4 v1, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x4

    invoke-static/range {v0 .. v5}, Lf89/t;->J(Lj6/w;Lp69/b;ZLh9/m;II)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v30

    move-object/from16 v0, v30

    if-ne v0, v9, :cond_57

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v30

    move-object/from16 v0, v30

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_57
    check-cast v30, Lh9/c6;

    invoke-static {v8}, Lcom/anthropic/claude/chat/bottomsheet/bh;->G(Lh9/m;)Lp69/g;

    move-result-object v40

    iget-object v0, v10, Ld98/bg6;->B:Lc09/b6;

    iget-object v0, v0, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, v10, Ld98/bg6;->C:Lk26/s;

    invoke-static {v0, v1}, Lh47/d;->BK(Ljava/lang/String;Lk26/s;)Ljava/lang/String;

    move-result-object v2

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll01/bd;

    invoke-static {v0}, Ld98/cz;->B0(Ll01/bd;)Ld98/b96;

    move-result-object v0

    iget-object v3, v0, Ld98/b96;->C:Ld98/b15;

    const-string v1, "chat.artifact_sheet"

    move-object v5, v8

    const/4 v6, 0x6

    const/16 v7, 0x8

    invoke-static/range {v1 .. v7}, Lf81/b9;->C5(Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp92/k;Lh9/m;II)Ld77/d;

    move-result-object v56

    shr-int/lit8 v0, v12, 0xf

    and-int/lit8 v58, v0, 0xe

    shl-int/lit8 v0, v12, 0x3

    and-int/lit8 v3, v0, 0x70

    or-int v3, v58, v3

    const v0, 0x2d880553

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v43

    move-object/from16 v0, v43

    if-ne v0, v9, :cond_58

    new-instance v43, Le00/hm;

    invoke-direct/range {v43 .. v43}, Le00/hm;-><init>()V

    move-object/from16 v0, v43

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_58
    check-cast v43, Le00/hm;

    and-int/lit8 v0, v3, 0x7e

    move-object/from16 v1, v43

    move-object/from16 v3, p5

    invoke-static {v3, v10, v1, v8, v0}, Lcom/anthropic/claude/chat/bottomsheet/d7;->B(Ll08/j;Ld98/bg6;Le00/hm;Lh9/m;I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    move-object/from16 v0, p17

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v2

    move-object/from16 v0, p18

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v51

    invoke-static/range {p19 .. p19}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v48

    const/high16 v0, 0x70000

    and-int/2addr v0, v12

    const/high16 v1, 0x20000

    if-eq v0, v1, :cond_59

    and-int v0, v12, v17

    const/4 v1, 0x0

    if-eqz v0, :cond_5a

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5a

    :cond_59
    const/4 v1, 0x1

    :cond_5a
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v22

    if-nez v1, :cond_5b

    move-object/from16 v0, v22

    if-ne v0, v9, :cond_5c

    :cond_5b
    new-instance v22, Ld98/b12;

    move-object/from16 v0, v22

    move-object v1, v3

    move-object v3, v14

    const/16 v5, 0x14

    invoke-direct/range {v0 .. v5}, Ld98/b12;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5c
    check-cast v22, Lp69/b;

    and-int/lit8 v82, v12, 0xe

    move/from16 v1, v82

    const/4 v0, 0x1

    const/4 v4, 0x4

    if-eq v1, v4, :cond_5d

    const/4 v0, 0x0

    :cond_5d
    move-object/from16 v3, v22

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v50

    if-nez v0, :cond_5e

    move-object/from16 v0, v50

    if-ne v0, v9, :cond_5f

    :cond_5e
    new-instance v50, Ld98/bb5;

    move-object/from16 v0, v50

    const/16 v1, 0x12

    invoke-direct {v0, v10, v3, v1}, Ld98/bb5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5f
    check-cast v50, Lp69/b;

    invoke-static {v8}, Lk65/bm;->F(Lh9/m;)Lk65/bs;

    move-result-object v18

    move-object/from16 v0, p16

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v10

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v27

    move-object/from16 v0, v27

    if-ne v0, v9, :cond_60

    new-instance v0, Le00/ck;

    invoke-direct {v0, v10, v4}, Le00/ck;-><init>(Lh9/c6;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v27

    move-object/from16 v0, v27

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_60
    check-cast v27, Lh9/dq;

    invoke-static/range {p5 .. p5}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v47

    if-nez v0, :cond_61

    move-object/from16 v0, v47

    if-ne v0, v9, :cond_62

    :cond_61
    invoke-static {v8}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v47

    :cond_62
    check-cast v47, Lm3/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v77

    move-object/from16 v0, v77

    if-ne v0, v9, :cond_63

    new-instance v77, Lk51/bp;

    invoke-direct/range {v77 .. v77}, Lk51/bp;-><init>()V

    move-object/from16 v0, v77

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_63
    check-cast v77, Lk51/bp;

    invoke-static/range {p5 .. p5}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    const v1, -0x5665144c

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v9, :cond_64

    new-instance v1, Lc26/b5;

    const/16 v0, 0xd

    invoke-direct {v1, v0}, Lc26/b5;-><init>(B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_64
    check-cast v1, Lp69/b;

    move-object/from16 v3, v47

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_65

    if-ne v2, v9, :cond_66

    :cond_65
    new-instance v2, Ld98/b15;

    const/16 v0, 0x13

    invoke-direct {v2, v3, v0}, Ld98/b15;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_66
    check-cast v2, Lp69/b;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_67

    if-ne v4, v9, :cond_68

    :cond_67
    new-instance v4, Le00/ck;

    invoke-direct {v4, v10, v13}, Le00/ck;-><init>(Lh9/c6;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_68
    check-cast v4, Lp69/b;

    and-int/lit8 v0, v15, 0xe

    or-int/lit8 v6, v0, 0x30

    move/from16 v0, p10

    move-object v5, v8

    const/4 v3, 0x0

    invoke-static/range {v0 .. v7}, Lk51/l;->BL(ZLp69/b;Lp69/b;ZLp69/b;Lh9/m;II)Lk51/bg;

    move-result-object v31

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    invoke-static/range {p5 .. p5}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination;

    const/high16 v1, 0x380000

    and-int/2addr v1, v11

    const/4 v2, 0x1

    const/high16 v3, 0x100000

    if-eq v1, v3, :cond_69

    const/4 v2, 0x0

    :cond_69
    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v12, Le92/g;->CJ:Le92/g;

    if-nez v0, :cond_6a

    if-ne v3, v9, :cond_6d

    :cond_6a
    if-nez p26, :cond_6b

    if-nez v16, :cond_6b

    invoke-virtual/range {p27 .. p27}, Lb76/v;->BC()Le92/g;

    move-result-object v0

    const/4 v1, 0x1

    if-eq v0, v12, :cond_6c

    :cond_6b
    const/4 v1, 0x0

    :cond_6c
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6d
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const v1, -0x1f603aed

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    if-nez v0, :cond_6e

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto/16 :goto_5

    :cond_6e
    invoke-static {v8}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_6f

    invoke-virtual {v1}, Lk61/h;->BD()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6f
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_70

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_70
    sget-object v0, Lm4/cm;->X:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v5

    invoke-static {v8}, Lk51/l;->C1(Lh9/m;)Lp69/b;

    move-result-object v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_71

    invoke-static {v8}, Ld54/ss;->R(Lh9/bf;)Lk61/cp;

    move-result-object v3

    :cond_71
    check-cast v3, Lk61/cp;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v9, :cond_72

    invoke-static {v8}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v2

    :cond_72
    check-cast v2, Lm3/cf;

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v0, v6

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v6, v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v6, :cond_73

    if-ne v0, v9, :cond_74

    :cond_73
    new-instance v0, Ld98/gg;

    invoke-direct/range {v0 .. v5}, Ld98/gg;-><init>(Lk61/h;Lm3/cf;Lk61/cp;Lp69/b;Lh9/c6;)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_74
    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_75

    move-object/from16 v0, v34

    invoke-static {v0, v3}, Lk61/cn;->B(Lj6/w;Lk61/cp;)Lj6/w;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/d6;

    invoke-direct {v1, v2}, Lcom/anthropic/claude/chat/bottomsheet/d6;-><init>(Lm3/cf;)V

    invoke-interface {v0, v1}, Lj6/w;->TS(Lj6/w;)Lj6/w;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_75
    move-object/from16 v34, v0

    check-cast v34, Lj6/w;

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_5
    if-nez p10, :cond_76

    const/4 v0, 0x1

    if-eqz p12, :cond_77

    :cond_76
    const/4 v0, 0x0

    :cond_77
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v23

    new-instance v15, Le00/cl;

    move/from16 v16, p10

    move/from16 v17, p12

    move-object/from16 v19, p5

    move-object/from16 v20, p23

    move-object/from16 v21, p0

    move-object/from16 v26, p21

    move-object/from16 v28, p24

    move-object/from16 v29, v14

    move-object/from16 v32, p13

    move/from16 v33, p9

    move-object/from16 v35, p3

    move-object/from16 v36, p16

    move-object/from16 v37, p20

    move-object/from16 v38, p15

    move-object/from16 v41, p1

    move-object/from16 v42, p2

    move-object/from16 v44, v77

    move-object/from16 v46, p25

    move-object/from16 v49, p4

    move-object/from16 v52, p7

    move-object/from16 v53, p6

    move-object/from16 v54, p14

    move-object/from16 v55, p8

    invoke-direct/range {v15 .. v56}, Le00/cl;-><init>(ZZLk65/bs;Ll08/j;Lk65/b;Ld98/bg6;Lp69/b;Lh9/c6;Lk65/b9;Ld3/bf;Lp69/g;Lh9/dq;Lp69/b;Lh9/c6;Lh9/c6;Lk51/bg;Lp69/b;ZLj6/w;Le00/bb;Lp69/b;Lp69/j;Lp69/g;Lc68/b1;Lp69/g;Lp69/b;Ld77/c7;Le00/hm;Lk51/bp;Lh9/c6;Lp69/b;Lm3/cf;Lh9/c6;Ll08/j;Lp69/b;Lh9/c6;Lp69/b;Ll08/j;Lp69/b;Lh99/f;Ld77/d;)V

    const v0, -0x6c0906f5

    invoke-static {v0, v15, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v79

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v0, v16

    if-ne v0, v9, :cond_78

    new-instance v16, Le92/fm;

    invoke-direct/range {v16 .. v16}, Le92/fm;-><init>()V

    move-object/from16 v0, v16

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_78
    check-cast v16, Le92/fm;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    and-int/lit8 v3, v57, 0xe

    const/4 v1, 0x1

    const/4 v4, 0x4

    if-eq v3, v4, :cond_79

    const/4 v1, 0x0

    :cond_79
    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v66

    move-object/from16 v2, p30

    if-nez v0, :cond_7a

    move-object/from16 v0, v66

    if-ne v0, v9, :cond_7b

    :cond_7a
    new-instance v66, Ld48/c2;

    move-object/from16 v0, v66

    const/4 v1, 0x1

    invoke-direct {v0, v10, v2, v1}, Ld48/c2;-><init>(Lh9/c6;Lp69/b;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7b
    check-cast v66, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_7c

    new-instance v14, Ld98/c56;

    const-string v18, ""

    const-string v19, "1071dabfe6ef"

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0xc

    invoke-direct/range {v14 .. v21}, Ld98/c56;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7c
    check-cast v14, Lp70/m;

    check-cast v14, Lp69/b;

    and-int/lit8 v0, v57, 0x70

    const/4 v1, 0x1

    const/16 v5, 0x20

    if-eq v0, v5, :cond_7d

    const/4 v1, 0x0

    :cond_7d
    const/4 v0, 0x1

    if-eq v3, v4, :cond_7e

    const/4 v0, 0x0

    :cond_7e
    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_7f

    if-ne v5, v9, :cond_80

    :cond_7f
    new-instance v5, Ld98/b12;

    move-object/from16 v0, v27

    move-object/from16 v1, p31

    const/16 v3, 0x13

    invoke-direct {v5, v1, v2, v0, v3}, Ld98/b12;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lh9/dq;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_80
    check-cast v5, Lp69/b;

    shr-int/lit8 v0, v11, 0x12

    and-int/lit8 v1, v0, 0x70

    or-int v1, v58, v1

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v0, v1

    shr-int/lit8 v17, v11, 0x9

    move/from16 v1, v17

    and-int/lit16 v2, v1, 0x1c00

    or-int v20, v0, v2

    move-object/from16 v0, p27

    iget-object v15, v0, Lb76/v;->CF:Ljava/lang/Object;

    check-cast v15, Lh9/cf;

    if-eqz p26, :cond_81

    invoke-static/range {p5 .. p5}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    const/4 v7, 0x1

    if-nez v0, :cond_82

    :cond_81
    const/4 v7, 0x0

    :cond_82
    const/4 v0, 0x0

    if-eqz v7, :cond_84

    const v1, 0x64f84edc

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    sget-object v1, Lh14/h8;->B:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    invoke-interface {v1}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_83

    const/4 v0, 0x1

    :cond_83
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_84
    const v1, 0x3a119179

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_6
    if-eqz v7, :cond_85

    invoke-interface/range {p28 .. p28}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/16 v18, 0x1

    if-nez v1, :cond_86

    :cond_85
    const/16 v18, 0x0

    :cond_86
    invoke-virtual/range {p27 .. p27}, Lb76/v;->BC()Le92/g;

    move-result-object v10

    if-eqz v7, :cond_87

    if-ne v10, v12, :cond_87

    invoke-interface {v14}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v14, 0x1

    if-nez v1, :cond_88

    :cond_87
    const/4 v14, 0x0

    :cond_88
    move-object/from16 v1, p5

    iget-object v1, v1, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll51/b;

    iget-object v1, v1, Ll51/b;->B:Ll39/b;

    iget-object v4, v1, Ll39/b;->D:Ljava/lang/String;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/4 v2, 0x1

    if-ne v3, v9, :cond_89

    new-array v3, v2, [Ljava/lang/Object;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_89
    check-cast v3, [Ljava/lang/Object;

    aget-object v1, v3, v13

    if-eqz v1, :cond_8a

    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v6, 0x0

    if-eqz v1, :cond_8b

    :cond_8a
    const/4 v6, 0x1

    :cond_8b
    if-eqz v7, :cond_8c

    if-eqz v6, :cond_8c

    invoke-interface {v5}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v6, 0x1

    if-nez v1, :cond_8d

    :cond_8c
    const/4 v6, 0x0

    :cond_8d
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v9, :cond_8e

    new-array v5, v2, [Z

    aput-boolean v13, v5, v13

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8e
    check-cast v5, [Z

    aget-boolean v1, v5, v13

    if-eqz v1, :cond_8f

    const/4 v13, 0x1

    if-eqz v6, :cond_90

    :cond_8f
    const/4 v13, 0x0

    :cond_90
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v9, :cond_91

    new-array v1, v2, [I

    invoke-virtual {v15}, Lh9/cf;->N()I

    move-result v19

    aput v19, v1, v59

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_91
    check-cast v1, [I

    invoke-virtual {v15}, Lh9/cf;->N()I

    move-result v15

    aget v2, v1, v59

    if-eq v15, v2, :cond_92

    const/4 v2, 0x1

    goto :goto_7

    :cond_92
    const/4 v2, 0x0

    :goto_7
    if-nez v13, :cond_93

    const/4 v15, 0x0

    if-eqz v2, :cond_94

    :cond_93
    const/4 v15, 0x1

    :cond_94
    if-ne v10, v12, :cond_95

    const/4 v13, 0x1

    if-eqz v15, :cond_96

    :cond_95
    const/4 v13, 0x0

    :cond_96
    if-nez v7, :cond_97

    sget-object v10, Le92/g;->CF:Le92/g;

    goto :goto_8

    :cond_97
    sget-object v7, Le92/g;->CH:Le92/g;

    if-eqz v6, :cond_98

    if-eq v10, v7, :cond_9b

    if-eq v10, v12, :cond_9b

    :cond_98
    if-eqz v13, :cond_9a

    if-eqz v14, :cond_9a

    :cond_99
    move-object v10, v12

    goto :goto_8

    :cond_9a
    move-object v10, v7

    if-nez v0, :cond_9b

    if-nez v13, :cond_99

    if-eqz v18, :cond_99

    sget-object v10, Le92/g;->CG:Le92/g;

    :cond_9b
    :goto_8
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v7

    and-int/lit8 v0, v20, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v2, 0x1

    const/16 v12, 0x20

    if-le v0, v12, :cond_9c

    move-object/from16 v0, p27

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9d

    :cond_9c
    and-int/lit8 v0, v20, 0x30

    if-eq v0, v12, :cond_9d

    const/4 v2, 0x0

    :cond_9d
    or-int/2addr v2, v7

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v2

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8, v6}, Lh9/bf;->M(Z)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    invoke-virtual {v8, v2}, Lh9/bf;->J(I)Z

    move-result v2

    or-int/2addr v2, v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v2, :cond_9e

    if-ne v0, v9, :cond_9f

    :cond_9e
    new-instance v0, Le00/cs;

    move-object/from16 v2, p27

    move-object v7, v10

    invoke-direct/range {v0 .. v7}, Le00/cs;-><init>([ILb76/v;[Ljava/lang/Object;Ljava/lang/String;[ZZLe92/g;)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9f
    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-static/range {p5 .. p5}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    if-eqz v1, :cond_a0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    goto :goto_9

    :cond_a0
    const/4 v0, 0x0

    :goto_9
    const/4 v5, 0x0

    if-eqz v0, :cond_a1

    iget-object v5, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    :cond_a1
    new-instance v44, Le00/cx;

    move-object/from16 v46, v45

    move/from16 v45, p26

    move-object/from16 v47, v10

    move-object/from16 v49, p5

    move-object/from16 v51, p0

    move-object/from16 v52, p4

    move-object/from16 v54, p7

    move-object/from16 v57, p29

    move-object/from16 v58, p17

    move-object/from16 v59, v50

    move-object/from16 v50, p27

    move-object/from16 v60, p18

    move-object/from16 v61, p20

    move-object/from16 v62, p21

    move-object/from16 v63, v40

    move-object/from16 v64, p14

    move-object/from16 v65, p15

    move-object/from16 v67, p32

    move-object/from16 v68, p33

    move-object/from16 v69, p34

    move-object/from16 v70, p35

    move-object/from16 v71, p31

    move-object/from16 v72, v16

    move-object/from16 v73, v39

    move/from16 v74, p10

    move-object/from16 v75, v22

    move-object/from16 v76, p11

    move/from16 v78, p12

    move-object/from16 v80, v48

    move-object/from16 v48, p13

    move-object/from16 v81, v30

    invoke-direct/range {v44 .. v81}, Le00/cx;-><init>(ZLh9/c6;Le92/g;Lp69/b;Ll08/j;Lb76/v;Ld98/bg6;Ll08/j;Ll08/j;Lp69/b;Lh99/f;Ld77/d;Lp69/j;Lp69/g;Lp69/b;Lp69/j;Lp69/j;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lp69/j;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Le92/fm;Lc68/b1;ZLp69/b;Le92/hm;Lk51/bp;ZLi9/d;Lh9/c6;Lh9/c6;)V

    move-object/from16 v0, v44

    const v1, 0x789065db

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    move/from16 v0, v82

    or-int/lit16 v9, v0, 0xc00

    and-int/lit16 v0, v11, 0x380

    or-int/2addr v9, v0

    move-object/from16 v4, p0

    move-object/from16 v6, p22

    invoke-static/range {v4 .. v9}, Le00/bc_;->B(Ld98/bg6;Ld77/m;Lp70/x;Li9/d;Lh9/m;I)V

    sget-object v0, Lh14/g1;->B:Lh14/g1;

    invoke-static {v8}, Lh14/g1;->L(Lh9/m;)J

    move-result-wide v0

    and-int/lit8 v2, v17, 0xe

    move-object/from16 v3, p23

    invoke-static {v3, v0, v1, v8, v2}, Lk65/bm;->B(Lk65/b;JLh9/m;I)V

    goto :goto_a

    :cond_a2
    invoke-static {}, Lo80/k;->T()V

    return-void

    :cond_a3
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_a
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_a4

    new-instance v83, Le00/d0;

    move/from16 p36, p37

    move/from16 p37, p38

    move/from16 p38, p39

    move/from16 p39, p40

    invoke-direct/range {v83 .. v123}, Le00/d0;-><init>(Ld98/bg6;Lp69/b;Ld77/c7;Le00/bb;Ll08/j;Ll08/j;Ll08/j;Lp69/b;Lh99/f;ZZLe92/hm;ZLp69/b;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lp69/j;ZLp69/j;Lp69/g;Lp70/x;Lk65/b;Lp69/b;Lp69/b;ZLb76/v;Lp69/b;Lp69/j;Lp69/b;Lp69/b;Lp69/j;Lp69/b;Lp69/g;Lp69/g;IIII)V

    move-object/from16 v1, v83

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_a4
    return-void
.end method

.method public static final D(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;Ld77/h;Ld98/bg6;Ll08/j;Lm3/cf;ZLh9/m;I)V
    .locals 11

    move-object/from16 v8, p6

    iget-object v6, p2, Ld98/bg6;->D:Le64/w;

    check-cast v8, Lh9/bf;

    const v0, -0x988ceca

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p7

    invoke-static {v8, p0, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p1, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p3, v1, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p4, v1, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p5

    invoke-static {v8, v2, v1, v0}, Lg51/d;->CV(Ljava/lang/Object;ZII)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-virtual {p1}, Ld77/h;->PF()Ld77/m;

    move-result-object v5

    instance-of v0, v5, Ld77/m$b;

    const/4 v4, 0x0

    if-eqz v0, :cond_0

    move-object v4, v5

    check-cast v4, Ld77/m$b;

    :cond_0
    invoke-virtual {p1}, Ld77/h;->P2()Ld73/b;

    move-result-object v9

    if-nez v9, :cond_1

    const/4 v9, 0x0

    if-eqz v4, :cond_1

    iget-object v0, v6, Le64/w;->K9:Ld77/dt;

    invoke-virtual {v4}, Ld77/m$b;->F()Ld73/h;

    move-result-object v1

    invoke-virtual {v0, v1}, Ld77/dt;->T(Ld73/h;)Lq41/bf;

    move-result-object v9

    :cond_1
    const/4 v0, 0x0

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ld77/m$b;->H()Ld77/dw;

    move-result-object v0

    :cond_2
    sget-object v1, Ld77/dw;->CG:Ld77/dw;

    if-eq v0, v1, :cond_3

    iget-object v0, v6, Le64/w;->K0:Ld98/jb;

    invoke-virtual {v0}, Ld98/jb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v6, v5}, Le64/w;->S(Ld77/m;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p2, v5}, Ld98/bg6;->D(Ld77/m;)Z

    move-result v0

    const/4 v10, 0x1

    if-eqz v0, :cond_4

    :cond_3
    const/4 v10, 0x0

    :cond_4
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    instance-of v0, v0, Ld77/m$b;

    if-nez v0, :cond_5

    iget-object v0, p2, Ld98/bg6;->N:Ld98/j3;

    invoke-virtual {v0}, Ld98/j3;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/16 p6, 0x1

    if-nez v0, :cond_6

    :cond_5
    const/16 p6, 0x0

    :cond_6
    const v0, 0xe000

    and-int/2addr v0, v3

    const/16 v1, 0x4000

    if-eq v0, v1, :cond_7

    const v0, 0x8000

    and-int/2addr v0, v3

    const/4 v4, 0x0

    if-eqz v0, :cond_8

    invoke-virtual {v8, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    :cond_7
    const/4 v4, 0x1

    :cond_8
    and-int/lit16 v0, v3, 0x1c00

    const/16 v1, 0x800

    if-eq v0, v1, :cond_9

    and-int/lit16 v0, v3, 0x1000

    const/4 v1, 0x0

    if-eqz v0, :cond_a

    invoke-virtual {v8, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_9
    const/4 v1, 0x1

    :cond_a
    or-int/2addr v4, v1

    and-int/lit8 v0, v3, 0xe

    const/4 v1, 0x4

    if-eq v0, v1, :cond_b

    and-int/lit8 v0, v3, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_c

    invoke-virtual {v8, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    :cond_b
    const/4 v1, 0x1

    :cond_c
    or-int/2addr v1, v4

    const v0, 0x20020

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int v7, v1, v0

    new-instance v0, Ld54/wt;

    move-object v1, p4

    move-object v2, p3

    move-object v3, p0

    move-object v4, p1

    move/from16 v5, p5

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld54/wt;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/b;

    move-object v4, v9

    move v5, v10

    move/from16 v6, p6

    const/4 v9, 0x0

    invoke-static/range {v4 .. v9}, Ld72/nt;->F(Ljava/lang/Object;ZZLp69/b;Lh9/m;I)V

    goto :goto_0

    :cond_d
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_e

    new-instance v10, Ld62/f;

    move/from16 p6, p7

    const/16 p7, 0xa

    invoke-direct/range {v10 .. v18}, Ld62/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZIB)V

    iput-object v10, v0, Lh9/ct;->F:Lp69/j;

    :cond_e
    return-void
.end method

.method public static final F(Ld2/bh;Lk65/w;ZLp69/b;Lh9/m;I)V
    .locals 8

    check-cast p4, Lh9/bf;

    const v0, 0x43b3c830

    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p4, p0, p5, p5}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p1, p5, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p2, p5, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {p4, p3, p5, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p4, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p0}, Ld2/bh;->C()Ld3/d5;

    move-result-object v0

    iget-object v0, v0, Ld3/d5;->D:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Ld2/bx;->CG:Ld2/bx;

    const/4 v2, 0x0

    if-eq v0, v1, :cond_0

    const/4 v2, 0x1

    :cond_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {p4, v2}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v6, 0x20

    invoke-static {v3, v6}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld98/fb;

    const/4 v5, 0x1

    invoke-direct {v1, v2, p1, v5}, Ld98/fb;-><init>(ZLjava/lang/Object;B)V

    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p1, v4, v0, p4}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    const/16 v0, 0x120

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld71/jt;

    invoke-direct {v1, p2, p1, v5}, Ld71/jt;-><init>(ZLk65/w;B)V

    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, p4}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v5, Lh9/l;->B:Lh9/bs;

    if-ne v4, v5, :cond_1

    invoke-static {p4}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v4

    invoke-virtual {p4, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v4, Lp90/b8;

    invoke-static {v3, v6}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/4 v6, 0x0

    if-nez v0, :cond_2

    if-ne v3, v5, :cond_3

    :cond_2
    new-instance v0, Le00/cz;

    invoke-direct {v0, p1, v6}, Le00/cz;-><init>(Lk65/w;B)V

    new-instance v1, Ld98/df5;

    const/16 v2, 0xe

    invoke-direct {v1, v4, p1, v2}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v2, Ld98/df5;

    const/16 v3, 0xf

    invoke-direct {v2, p1, p3, v3}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v3, 0x7

    invoke-static {v6, v0, v1, v2, v3}, Lk28/b;->B(ZLp69/g;Lp69/b;Lp69/b;I)Ll54/c;

    move-result-object v3

    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v3, Ll54/b;

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {p4, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll01/bd;

    iget-object v0, v0, Ll01/bd;->B:Ll39/f;

    invoke-interface {v0}, Ll39/f;->F()Ll54/g;

    move-result-object v4

    if-eqz p2, :cond_4

    const v0, -0x69867d8b

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld98/zr;

    const/16 v2, 0x19

    invoke-direct {v1, v4, v3, v2}, Ld98/zr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v4, v3, v0, p4}, Lh9/j;->H(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {p4, v6}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_4
    const v0, -0x6984302e

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v6}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_5
    invoke-virtual {p4}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v7, Ld62/bf;

    move p4, p5

    const/16 p5, 0x8

    invoke-direct/range {v7 .. v13}, Ld62/bf;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;IB)V

    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    :cond_6
    return-void
.end method

.method public static final G(Lp69/b;Lh9/m;I)V
    .locals 5

    check-cast p1, Lh9/bf;

    const v0, -0x5a16d2f

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    const-string v4, "artifact_preview_screen_view"

    invoke-static {p1, v4, p2, p2}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, p0, p2, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, v0}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ll01/bd;

    iget-object v0, v3, Ll01/bd;->C:Ljava/util/HashMap;

    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    if-nez v0, :cond_1

    iget-object v0, v3, Ll01/bd;->B:Ll39/f;

    invoke-interface {v0}, Ll39/f;->getLifecycle()Ll56/f;

    move-result-object v0

    new-instance v1, Le00/d2;

    invoke-direct {v1, v0, p0}, Le00/d2;-><init>(Ll56/f;Lp69/b;)V

    invoke-interface {v0, v1}, Ll56/f;->G(Ll56/c;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v1, v3, Ll01/bd;->C:Ljava/util/HashMap;

    invoke-virtual {v1, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :cond_1
    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Ld37/v;

    const/4 v2, 0x0

    const/16 v3, 0x10

    invoke-direct {v1, p0, v2, p2, v3}, Ld37/v;-><init>(Lp69/b;ZIB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static H(ZZLd37/kl;Lp69/g;Lp69/g;Ld70/t;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p5, Ld70/t;->CJ:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p5, Ld70/t;->CK:B

    sget-object v3, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v4, 0x1

    if-eqz v0, :cond_1

    iget-boolean p1, p5, Ld70/t;->CH:Z

    if-eq v0, v4, :cond_0

    if-ne v0, v2, :cond_4

    iget-boolean p0, p5, Ld70/t;->CG:Z

    iget-object p4, p5, Ld70/t;->CM:Ljava/lang/Object;

    check-cast p4, Lp69/g;

    goto :goto_1

    :cond_0
    iget-boolean p0, p5, Ld70/t;->CG:Z

    iget-object p4, p5, Ld70/t;->CM:Ljava/lang/Object;

    check-cast p4, Lp69/g;

    iget-object p3, p5, Ld70/t;->CL:Ljava/lang/Object;

    check-cast p3, Lp69/g;

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_2

    const-string v0, "sheet_open"

    return-object v0

    :cond_2
    if-eqz p0, :cond_5

    iput-object p3, p5, Ld70/t;->CL:Ljava/lang/Object;

    iput-object p4, p5, Ld70/t;->CM:Ljava/lang/Object;

    iput-boolean p0, p5, Ld70/t;->CG:Z

    iput-boolean p1, p5, Ld70/t;->CH:Z

    iput-byte v4, p5, Ld70/t;->CK:B

    invoke-virtual {p2, p5}, Lg51/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-eq p2, v3, :cond_3

    :goto_0
    iput-object v1, p5, Ld70/t;->CL:Ljava/lang/Object;

    iput-object p4, p5, Ld70/t;->CM:Ljava/lang/Object;

    iput-boolean p0, p5, Ld70/t;->CG:Z

    iput-boolean p1, p5, Ld70/t;->CH:Z

    iput-byte v2, p5, Ld70/t;->CK:B

    invoke-interface {p3, p5}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_3

    :goto_1
    iput-object v1, p5, Ld70/t;->CL:Ljava/lang/Object;

    iput-object v1, p5, Ld70/t;->CM:Ljava/lang/Object;

    iput-boolean p0, p5, Ld70/t;->CG:Z

    iput-boolean p1, p5, Ld70/t;->CH:Z

    const/4 v0, 0x3

    iput-byte v0, p5, Ld70/t;->CK:B

    invoke-interface {p4, p5}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_4

    :cond_3
    return-object v3

    :cond_4
    const-string v0, "has_artifacts"

    return-object v0

    :cond_5
    return-object v1
.end method

.method public static final J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;Ld77/h;Ll08/j;Lp69/j;Lp69/b;Ld98/bg6;Ll08/j;Lm3/cf;Z)V
    .locals 8

    move-object v2, p1

    move-object v5, p6

    move-object p6, p2

    move/from16 p2, p8

    iget-object v7, p5, Ld98/bg6;->D:Le64/w;

    iget-object p5, p5, Ld98/bg6;->F:Lp92/b2;

    invoke-static {p6}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 p1, 0x0

    if-nez v0, :cond_0

    iget-object p7, p7, Lm3/cf;->B:Ljava/lang/Object;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p7, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x1

    :cond_0
    if-eqz p1, :cond_1

    invoke-static {p6}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$Closed;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {v2}, Ld77/h;->PN()Ld77/c0;

    move-result-object v0

    invoke-virtual {v0}, Ld77/c0;->B()Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p3, p0, v0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld98/bw2;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v1, 0x2

    if-ne v0, v1, :cond_13

    invoke-virtual {v2}, Ld77/h;->PF()Ld77/m;

    move-result-object p1

    invoke-virtual {v7, p1}, Le64/w;->C(Ld77/m;)Lk42/t;

    move-result-object v0

    invoke-interface {p5, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_3

    :cond_2
    invoke-virtual {v2}, Ld77/h;->PF()Ld77/m;

    move-result-object v4

    iget-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->C:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    invoke-virtual {v2}, Ld77/h;->PJ()Lc70/pk;

    move-result-object v3

    if-nez v3, :cond_3

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->D:Lc70/pk;

    :cond_3
    invoke-interface {p4}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {v2}, Ld77/h;->PS()Z

    move-result p8

    invoke-virtual {v2}, Ld77/h;->PR()Z

    move-result p7

    instance-of v0, v4, Ld77/m$b;

    move p4, v0

    const/4 v0, 0x0

    if-eqz p4, :cond_4

    move-object v0, v4

    check-cast v0, Ld77/m$b;

    :cond_4
    const/4 v2, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ld77/m$b;->H()Ld77/dw;

    move-result-object v2

    :cond_5
    if-eqz v2, :cond_6

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_11

    :cond_6
    if-eqz p4, :cond_10

    move-object v5, v4

    check-cast v5, Ld77/m$b;

    iget-object v0, v7, Le64/w;->K9:Ld77/dt;

    invoke-virtual {v5}, Ld77/m$b;->F()Ld73/h;

    move-result-object v2

    iget-object v0, v0, Ld77/dt;->R:Lj4/b1;

    invoke-virtual {v0, v2}, Lj4/b1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Ld77/dc;

    if-eqz v0, :cond_10

    if-nez v3, :cond_9

    invoke-virtual {v5}, Ld77/m$b;->F()Ld73/h;

    move-result-object v0

    invoke-static {v0}, Ld79/c6;->W(Ld73/h;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_8

    if-eqz v0, :cond_7

    sget-object v3, Lc70/pk;->CM:Lc70/pk;

    goto :goto_0

    :cond_7
    sget-object v3, Lc70/pk;->CH:Lc70/pk;

    goto :goto_0

    :cond_8
    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_9
    :goto_0
    if-nez p1, :cond_13

    if-eqz p8, :cond_f

    invoke-virtual {v5}, Ld77/m$b;->F()Ld73/h;

    move-result-object v2

    const/4 v4, 0x0

    if-nez p7, :cond_a

    invoke-virtual {v5}, Ld77/m$b;->F()Ld73/h;

    move-result-object v0

    invoke-interface {v0}, Ld73/h;->getFileName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lh34/hr;->B(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 v4, 0x1

    :cond_a
    iget-object v0, v7, Le64/w;->K9:Ld77/dt;

    iget-object v0, v0, Ld77/dt;->R:Lj4/b1;

    invoke-virtual {v0, v2}, Lj4/b1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ld77/dc;

    if-eqz v1, :cond_b

    check-cast v0, Ld77/dc;

    goto :goto_1

    :cond_b
    const/4 v0, 0x0

    :goto_1
    const v5, 0x7f141180

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ld77/dc;->B38()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_c

    const v5, 0x7f141189

    :cond_c
    new-instance p1, Ld50/b7;

    move-object v0, p1

    move-object v1, v7

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Ld50/b7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZIB)V

    new-instance v0, Le64/j;

    move v6, v5

    move-object v5, p1

    invoke-direct/range {v0 .. v6}, Le64/j;-><init>(Le64/w;Ld73/h;Lc70/pk;ZLd50/b7;I)V

    invoke-virtual {v7}, Le64/w;->M()Lh34/fw;

    move-result-object v3

    instance-of v1, v3, Le64/z;

    if-eqz v1, :cond_d

    check-cast v3, Le64/z;

    goto :goto_2

    :cond_d
    const/4 v3, 0x0

    :goto_2
    iget-object v1, v7, Le64/w;->KG:Lh34/k1;

    check-cast v1, Lh34/kq;

    iget-object v1, v1, Lh34/kq;->BH:Lh34/k4;

    if-nez v1, :cond_e

    if-eqz v3, :cond_e

    iget-object v1, v7, Le64/w;->CG:Lp90/b8;

    new-instance v2, Le54/cr;

    const/16 v4, 0xa

    invoke-direct {v2, v3, v0, p1, v4}, Le54/cr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x0

    const/4 v3, 0x3

    invoke-static {v1, v0, v0, v2, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    goto :goto_3

    :cond_e
    invoke-virtual {v0}, Le64/j;->invoke()Ljava/lang/Object;

    goto :goto_3

    :cond_f
    invoke-virtual {v7, v4}, Le64/w;->C(Ld77/m;)Lk42/t;

    move-result-object v0

    invoke-interface {p5, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_10
    invoke-virtual {v7, v4}, Le64/w;->C(Ld77/m;)Lk42/t;

    move-result-object v0

    invoke-interface {p5, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_11
    if-eqz v6, :cond_12

    invoke-virtual {v7, v4}, Le64/w;->C(Ld77/m;)Lk42/t;

    move-result-object v0

    invoke-interface {p5, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_12
    if-nez p1, :cond_13

    if-eqz v1, :cond_13

    if-eqz p3, :cond_13

    new-instance v0, Ld51/q;

    invoke-direct {v0, p3, v2}, Ld51/q;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Ld98/cr;

    const/4 v2, 0x3

    invoke-direct {v1, v2}, Ld98/cr;-><init>(B)V

    invoke-virtual {v5, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    :cond_13
    :goto_3
    new-instance v0, Lb7/h;

    const/16 v2, 0xc

    invoke-direct {v0, p0, p2, v2}, Lb7/h;-><init>(Ljava/lang/Object;ZB)V

    new-instance v1, Ld81/q;

    const/16 v2, 0x16

    invoke-direct {v1, v2}, Ld81/q;-><init>(B)V

    invoke-virtual {p6, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void
.end method

.method public static final K(Ld98/bg6;Ld77/m$b;Ld77/h;Lh9/bf;)Lp69/g;
    .locals 6

    const/4 v3, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ld77/m$b;->F()Ld73/h;

    move-result-object v3

    :cond_0
    iget-object v0, p0, Ld98/bg6;->M:Ld98/j3;

    invoke-virtual {v0}, Ld98/j3;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p3, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {p3, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/4 v2, 0x1

    if-nez v0, :cond_1

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_5

    :cond_1
    const/4 v0, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ld77/m$b;->F()Ld73/h;

    move-result-object v0

    :cond_2
    if-eqz v0, :cond_3

    iget-object v1, p0, Ld98/bg6;->D:Le64/w;

    invoke-virtual {v1, v0}, Le64/w;->B6(Ld73/h;)Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_4

    :cond_3
    new-instance v3, Le00/c5;

    invoke-direct {v3, p0, v2}, Le00/c5;-><init>(Ld98/bg6;B)V

    :cond_4
    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v3, Lp69/g;

    invoke-virtual {p3, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le0/cv;

    const/16 v4, 0x8

    invoke-direct {v1, p2, p0, p1, v4}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/g;

    const/4 v0, 0x0

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Ld77/m$b;->H()Ld77/dw;

    move-result-object v0

    :cond_6
    const/4 v5, 0x0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eq v0, v2, :cond_9

    :cond_7
    const v0, -0x63f1e20a

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    if-nez v3, :cond_8

    const v0, -0x63f1e20b

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, v5}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto :goto_0

    :cond_8
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p3, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le0/cv;

    const/16 v2, 0x9

    invoke-direct {v1, p2, p0, v3, v2}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-virtual {p3, v5}, Lh9/bf;->Z(Z)V

    :goto_0
    invoke-virtual {p3, v5}, Lh9/bf;->Z(Z)V

    return-object v0

    :cond_9
    const v0, -0x2c83b5ff

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, v5}, Lh9/bf;->Z(Z)V

    return-object v4
.end method

.method public static final L(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;Ld98/bg6;ZZLp69/j;Lp69/g;Lc68/b1;Ll08/j;Lp69/b;Lp69/g;ZLh9/bf;II)Ld77/h;
    .locals 28

    move-object/from16 v10, p1

    iget-object v14, v10, Ld98/bg6;->D:Le64/w;

    move/from16 v0, p13

    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_0

    const/16 p10, 0x0

    :cond_0
    and-int/lit8 v16, p12, 0xe

    and-int/lit8 v15, p12, 0x70

    move-object/from16 v11, p0

    iget-object v3, v11, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    iget-object v0, v10, Ld98/bg6;->B:Lc09/b6;

    iget-object v4, v0, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v6, v10, Ld98/bg6;->J:Lc70/sm;

    iget-object v7, v11, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->G:Lc70/cp;

    move-object v5, v14

    move-object/from16 v8, p11

    const/4 v9, 0x0

    invoke-static/range {v3 .. v9}, Ld77/k;->B(Ld77/m;Ljava/lang/String;Ld77/j;Lc70/sm;Lc70/cp;Lh9/m;I)Ld77/h;

    move-result-object v9

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/t;

    invoke-virtual {v9}, Ld77/h;->PN()Ld77/c0;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/anthropic/claude/chat/bottomsheet/t;-><init>(Ljava/lang/Object;)V

    const/4 v6, 0x0

    invoke-static {v0, v8, v6}, Lk67/gj;->B(Lp69/b;Lh9/m;I)V

    invoke-virtual {v9}, Ld77/h;->PF()Ld77/m;

    move-result-object v12

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll01/bd;

    invoke-static {v0}, Ld98/bb9;->K(Ll01/bd;)Lh9/c6;

    move-result-object v3

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {v14, v12}, Le64/w;->R(Ld77/m;)Z

    move-result v0

    if-eqz v0, :cond_1

    const v0, -0x4348d883

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/ds6;

    const/16 v2, 0x8

    invoke-direct {v1, v3, v2}, Ld98/ds6;-><init>(Lh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    :goto_0
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_1
    const v0, -0x25d18eee

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    xor-int/lit8 v13, v15, 0x30

    const/4 v1, 0x1

    const/16 v7, 0x20

    if-le v13, v7, :cond_2

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    and-int/lit8 v0, p12, 0x30

    if-eq v0, v7, :cond_3

    const/4 v1, 0x0

    :cond_3
    or-int/2addr v1, v3

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/v;

    invoke-direct {v0, v12, v10}, Lcom/anthropic/claude/chat/bottomsheet/v;-><init>(Ld77/m;Ld98/bg6;)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v12, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    instance-of v0, v12, Ld77/m$b;

    move/from16 v27, v0

    const/4 v0, 0x0

    if-eqz v27, :cond_4

    move-object v0, v12

    check-cast v0, Ld77/m$b;

    :cond_4
    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ld77/m$b;->F()Ld73/h;

    move-result-object v0

    if-eqz v0, :cond_5

    if-nez p2, :cond_6

    :cond_5
    const/4 v0, 0x0

    :cond_6
    invoke-static {v10, v0, v8, v15}, Lcom/anthropic/claude/chat/bottomsheet/bh;->D(Ld98/bg6;Ld73/h;Lh9/m;I)V

    xor-int/lit8 v15, v16, 0x6

    const/4 v2, 0x4

    const/4 v3, 0x1

    if-le v15, v2, :cond_7

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    :cond_7
    and-int/lit8 v0, p12, 0x6

    if-eq v0, v2, :cond_8

    const/4 v3, 0x0

    :cond_8
    if-le v13, v7, :cond_9

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    :cond_9
    and-int/lit8 v0, p12, 0x30

    const/4 v1, 0x0

    if-ne v0, v7, :cond_b

    :cond_a
    const/4 v1, 0x1

    :cond_b
    or-int/2addr v1, v3

    invoke-virtual/range {p11 .. p11}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_c

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_d

    :cond_c
    new-instance v3, Lcom/anthropic/claude/chat/bottomsheet/b1;

    invoke-direct {v3, v11, v10}, Lcom/anthropic/claude/chat/bottomsheet/b1;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;Ld98/bg6;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v3, Lp69/b;

    invoke-static {v3, v8}, Ld72/nv;->BQ(Lp69/b;Lh9/bf;)Lb09/t;

    move-result-object v21

    move-object/from16 v0, p8

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v24

    move-object/from16 v0, p9

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v26

    iget-object v0, v11, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    invoke-static/range {p2 .. p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static/range {p3 .. p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-static/range {p10 .. p10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    move-object v4, v9

    move-object/from16 v5, v21

    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    move-result-object v4

    const/4 v1, 0x4

    const/4 v3, 0x1

    if-le v15, v1, :cond_e

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    :cond_e
    and-int/lit8 v0, p12, 0x6

    if-eq v0, v1, :cond_f

    const/4 v3, 0x0

    :cond_f
    const/4 v1, 0x1

    if-le v13, v7, :cond_10

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    :cond_10
    and-int/lit8 v0, p12, 0x30

    if-eq v0, v7, :cond_11

    const/4 v1, 0x0

    :cond_11
    or-int/2addr v1, v3

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    move-object/from16 v1, v24

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v3, v0

    const/high16 v0, 0x1c00000

    and-int v0, v0, p12

    const/high16 v2, 0xc00000

    xor-int/2addr v0, v2

    const/4 v1, 0x1

    const/high16 v5, 0x800000

    if-le v0, v5, :cond_12

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    :cond_12
    and-int v0, p12, v2

    if-eq v0, v5, :cond_13

    const/4 v1, 0x0

    :cond_13
    or-int/2addr v3, v1

    move-object/from16 v0, v26

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v3, v0

    move/from16 v13, p12

    and-int/lit16 v0, v13, 0x1c00

    xor-int/lit16 v0, v0, 0xc00

    const/4 v1, 0x1

    const/16 v2, 0x800

    if-le v0, v2, :cond_14

    move/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    if-nez v0, :cond_15

    :cond_14
    and-int/lit16 v0, v13, 0xc00

    if-eq v0, v2, :cond_15

    const/4 v1, 0x0

    :cond_15
    or-int/2addr v1, v3

    move/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    or-int/2addr v0, v1

    move-object/from16 v1, v21

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v7, v0

    and-int/lit16 v0, v13, 0x380

    xor-int/lit16 v3, v0, 0x180

    move/from16 v5, p2

    const/16 v2, 0x100

    if-le v3, v2, :cond_16

    invoke-virtual {v8, v5}, Lh9/bf;->M(Z)Z

    move-result v0

    if-nez v0, :cond_17

    :cond_16
    and-int/lit16 v0, v13, 0x180

    const/4 v1, 0x0

    if-ne v0, v2, :cond_18

    :cond_17
    const/4 v1, 0x1

    :cond_18
    or-int/2addr v1, v7

    new-instance v16, Lcom/anthropic/claude/chat/bottomsheet/x;

    move-object/from16 v17, p0

    move/from16 v18, p3

    move/from16 v19, p10

    move-object/from16 v20, p1

    move/from16 v22, p2

    move-object/from16 v23, v9

    move-object/from16 v25, p7

    invoke-direct/range {v16 .. v26}, Lcom/anthropic/claude/chat/bottomsheet/x;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;ZZLd98/bg6;Lb09/t;ZLd77/h;Lh9/c6;Ll08/j;Lh9/c6;)V

    move-object/from16 v0, v16

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v4, v0, v8}, Lh9/j;->Q([Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    const v0, 0xe000

    and-int/2addr v0, v13

    xor-int/lit16 v0, v0, 0x6000

    move-object/from16 v7, p4

    const/16 v1, 0x4000

    if-le v0, v1, :cond_19

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a

    :cond_19
    and-int/lit16 v0, v13, 0x6000

    if-ne v0, v1, :cond_1b

    :cond_1a
    const/4 v1, 0x1

    goto :goto_2

    :cond_1b
    const/4 v1, 0x0

    :goto_2
    or-int/2addr v4, v1

    const/4 v1, 0x4

    if-le v15, v1, :cond_1c

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    :cond_1c
    and-int/lit8 v0, p12, 0x6

    if-ne v0, v1, :cond_1e

    :cond_1d
    const/4 v1, 0x1

    goto :goto_3

    :cond_1e
    const/4 v1, 0x0

    :goto_3
    or-int/2addr v1, v4

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/b0;

    invoke-direct {v0, v9, v7, v11}, Lcom/anthropic/claude/chat/bottomsheet/b0;-><init>(Ld77/h;Lp69/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v9, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    if-nez p2, :cond_1f

    if-eqz p3, :cond_22

    :cond_1f
    invoke-virtual {v9}, Ld77/h;->PL()I

    move-result v0

    if-lez v0, :cond_22

    iget-object v0, v14, Le64/w;->K0:Ld98/jb;

    invoke-virtual {v0}, Ld98/jb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_22

    invoke-virtual {v14, v12}, Le64/w;->S(Ld77/m;)Z

    move-result v0

    if-nez v0, :cond_22

    const v0, -0x259c875a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    const/4 v1, 0x1

    if-le v3, v2, :cond_20

    invoke-virtual {v8, v5}, Lh9/bf;->M(Z)Z

    move-result v0

    if-nez v0, :cond_21

    :cond_20
    and-int/lit16 v0, v13, 0x180

    if-eq v0, v2, :cond_21

    const/4 v1, 0x0

    :cond_21
    or-int/2addr v1, v4

    new-instance v0, Lb72/g;

    const/16 v2, 0x12

    invoke-direct {v0, v9, v5, v2}, Lb72/g;-><init>(Ljava/lang/Object;ZB)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_22
    const v0, -0x259b6a0e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    :goto_4
    if-eqz p2, :cond_25

    iget-object v0, v11, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    instance-of v0, v0, Ld77/m$c;

    if-eqz v0, :cond_25

    const v0, -0x2599f706

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/high16 v0, 0x70000

    and-int/2addr v0, v13

    const/high16 v2, 0x30000

    xor-int/2addr v0, v2

    move-object/from16 v3, p5

    const/4 v1, 0x1

    const/high16 v4, 0x20000

    if-le v0, v4, :cond_23

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_24

    :cond_23
    and-int v0, v2, p12

    if-eq v0, v4, :cond_24

    const/4 v1, 0x0

    :cond_24
    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Ld98/zr;

    const/16 v2, 0x1a

    invoke-direct {v1, v3, v9, v2}, Ld98/zr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v9, v0, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_25
    const v0, -0x2597444e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    :goto_5
    const/high16 v0, 0x380000

    and-int/2addr v0, v13

    const/high16 v2, 0x180000

    xor-int/2addr v0, v2

    move-object/from16 v3, p6

    const/4 v1, 0x1

    const/high16 v4, 0x100000

    if-le v0, v4, :cond_26

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_27

    :cond_26
    and-int v0, p12, v2

    if-eq v0, v4, :cond_27

    const/4 v1, 0x0

    :cond_27
    new-instance v0, Ld54/l5;

    const/4 v2, 0x5

    invoke-direct {v0, v3, v2}, Ld54/l5;-><init>(Lc68/b1;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    const/4 v1, 0x6

    invoke-static {v0, v8, v1}, Lcom/anthropic/claude/chat/bottomsheet/b2;->G(Lp69/b;Lh9/m;I)V

    if-eqz v27, :cond_28

    check-cast v12, Ld77/m$b;

    goto :goto_6

    :cond_28
    const/4 v12, 0x0

    :goto_6
    if-eqz v12, :cond_29

    invoke-virtual {v12}, Ld77/m$b;->D()Ld77/d2;

    move-result-object v16

    if-nez v16, :cond_2a

    :cond_29
    invoke-virtual {v9}, Ld77/h;->PH()Ld77/d2;

    move-result-object v16

    :cond_2a
    if-nez v16, :cond_2b

    const v0, -0x259019bd

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    return-object v9

    :cond_2b
    const v0, -0x259019bc

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v10, v6, v6}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    move-result-object v0

    invoke-virtual/range {v16 .. v16}, Ld77/d2;->B38()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {v16 .. v16}, Ld77/d2;->B39()Ljava/lang/String;

    move-result-object v2

    move-object v4, v8

    const/4 v3, 0x0

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lh35/b7;->S(Le81/h3;Ljava/lang/String;Ljava/lang/String;Lc68/b1;Lh9/m;I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    return-object v9
.end method
