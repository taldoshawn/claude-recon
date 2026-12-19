.class public abstract Lcom/anthropic/claude/chat/bottomsheet/options/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Le62/m;Le62/f;Le73/r;Lp69/b;Lp69/b;Lp69/k;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lg12/s;Lp69/b;Ld98/b15;Lp69/b;Lp69/b;Ld98/q8;Ld98/hk;Ljava/lang/String;Ld2/bt;Lp69/g;Lp69/g;Le32/k0;Le32/t;Lh14/h3;Lp69/b;Lf52/g;Lp69/b;Ld37/bn;Lp69/g;Lp69/g;Li9/d;Lj6/w;Le04/d;Lh9/m;IIII)V
    .locals 53

    move-object/from16 v8, p33

    check-cast v8, Lh9/bf;

    const v0, 0x66b444fe

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p34, 0x6

    move/from16 v3, p34

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p34

    :cond_1
    and-int/lit8 v0, p34, 0x30

    if-nez v0, :cond_3

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    move/from16 v4, p34

    and-int/lit16 v0, v4, 0x180

    if-nez v0, :cond_5

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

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
    const/high16 v12, 0x30000

    and-int v0, p34, v12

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
    const/high16 v4, 0x180000

    and-int v0, p34, v4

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
    const/high16 v5, 0xc00000

    and-int v0, p34, v5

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
    const/high16 v6, 0x6000000

    and-int v0, p34, v6

    if-nez v0, :cond_11

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_10

    const/high16 v1, 0x4000000

    :cond_10
    or-int/2addr v3, v1

    :cond_11
    const/high16 v11, 0x30000000

    and-int v0, p34, v11

    if-nez v0, :cond_13

    move-object/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_12

    const/high16 v1, 0x20000000

    :cond_12
    or-int/2addr v3, v1

    :cond_13
    and-int/lit8 v0, p35, 0x6

    move/from16 v7, p35

    if-nez v0, :cond_15

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v7, 0x2

    if-eqz v0, :cond_14

    const/4 v7, 0x4

    :cond_14
    or-int v7, p35, v7

    :cond_15
    and-int/lit8 v0, p35, 0x30

    if-nez v0, :cond_17

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_16

    const/16 v1, 0x20

    :cond_16
    or-int/2addr v7, v1

    :cond_17
    move/from16 v9, p35

    and-int/lit16 v0, v9, 0x180

    if-nez v0, :cond_19

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_18

    const/16 v1, 0x100

    :cond_18
    or-int/2addr v7, v1

    :cond_19
    and-int/lit16 v0, v9, 0xc00

    if-nez v0, :cond_1b

    move-object/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_1a

    const/16 v1, 0x800

    :cond_1a
    or-int/2addr v7, v1

    :cond_1b
    and-int/lit16 v0, v9, 0x6000

    if-nez v0, :cond_1d

    move-object/from16 v0, p14

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_1c

    const/16 v1, 0x4000

    :cond_1c
    or-int/2addr v7, v1

    :cond_1d
    and-int v0, p35, v12

    if-nez v0, :cond_1f

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_1e

    const/high16 v1, 0x20000

    :cond_1e
    or-int/2addr v7, v1

    :cond_1f
    and-int v0, p35, v4

    if-nez v0, :cond_21

    move-object/from16 v0, p16

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_20

    const/high16 v1, 0x100000

    :cond_20
    or-int/2addr v7, v1

    :cond_21
    and-int v0, p35, v5

    if-nez v0, :cond_23

    move-object/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_22

    const/high16 v1, 0x800000

    :cond_22
    or-int/2addr v7, v1

    :cond_23
    and-int v0, p35, v6

    if-nez v0, :cond_25

    move-object/from16 v0, p18

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_24

    const/high16 v1, 0x4000000

    :cond_24
    or-int/2addr v7, v1

    :cond_25
    and-int v0, p35, v11

    if-nez v0, :cond_27

    move-object/from16 v0, p19

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_26

    const/high16 v1, 0x20000000

    :cond_26
    or-int/2addr v7, v1

    :cond_27
    and-int/lit8 v0, p36, 0x6

    move/from16 v10, p36

    if-nez v0, :cond_29

    move-object/from16 v0, p20

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v10, 0x2

    if-eqz v0, :cond_28

    const/4 v10, 0x4

    :cond_28
    or-int v10, p36, v10

    :cond_29
    and-int/lit8 v0, p36, 0x30

    move-object/from16 v15, p21

    if-nez v0, :cond_2c

    and-int/lit8 v0, p36, 0x40

    if-nez v0, :cond_2a

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2a
    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x10

    if-eqz v0, :cond_2b

    const/16 v1, 0x20

    :cond_2b
    or-int/2addr v10, v1

    :cond_2c
    move/from16 v13, p36

    and-int/lit16 v0, v13, 0x180

    if-nez v0, :cond_2f

    and-int/lit16 v0, v13, 0x200

    move-object/from16 v1, p22

    if-nez v0, :cond_2d

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_2d
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/16 v1, 0x80

    if-eqz v0, :cond_2e

    const/16 v1, 0x100

    :cond_2e
    or-int/2addr v10, v1

    :cond_2f
    and-int/lit16 v0, v13, 0xc00

    move-object/from16 v9, p23

    if-nez v0, :cond_32

    and-int/lit16 v0, v13, 0x1000

    if-nez v0, :cond_30

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_2

    :cond_30
    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_2
    const/16 v1, 0x400

    if-eqz v0, :cond_31

    const/16 v1, 0x800

    :cond_31
    or-int/2addr v10, v1

    :cond_32
    and-int/lit16 v0, v13, 0x6000

    if-nez v0, :cond_34

    move-object/from16 v0, p24

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_33

    const/16 v1, 0x4000

    :cond_33
    or-int/2addr v10, v1

    :cond_34
    and-int v0, p36, v12

    if-nez v0, :cond_37

    const/high16 v0, 0x40000

    and-int/2addr v0, v13

    move-object/from16 v1, p25

    if-nez v0, :cond_35

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_3

    :cond_35
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_3
    const/high16 v1, 0x10000

    if-eqz v0, :cond_36

    const/high16 v1, 0x20000

    :cond_36
    or-int/2addr v10, v1

    :cond_37
    and-int v0, p36, v4

    if-nez v0, :cond_39

    move-object/from16 v0, p26

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_38

    const/high16 v1, 0x100000

    :cond_38
    or-int/2addr v10, v1

    :cond_39
    and-int v0, p36, v5

    if-nez v0, :cond_3b

    move-object/from16 v0, p27

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_3a

    const/high16 v1, 0x800000

    :cond_3a
    or-int/2addr v10, v1

    :cond_3b
    and-int v0, p36, v6

    if-nez v0, :cond_3d

    move-object/from16 v0, p28

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_3c

    const/high16 v1, 0x4000000

    :cond_3c
    or-int/2addr v10, v1

    :cond_3d
    and-int v0, p36, v11

    if-nez v0, :cond_3f

    move-object/from16 v0, p29

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_3e

    const/high16 v1, 0x20000000

    :cond_3e
    or-int/2addr v10, v1

    :cond_3f
    and-int/lit8 v0, p37, 0x6

    move/from16 v1, p37

    if-nez v0, :cond_41

    move-object/from16 v0, p30

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_40

    const/4 v1, 0x4

    :cond_40
    or-int v1, p37, v1

    :cond_41
    or-int/lit8 v11, v1, 0x30

    move/from16 v0, p37

    and-int/lit16 v0, v0, 0x180

    if-nez v0, :cond_42

    or-int/lit16 v11, v1, 0xb0

    :cond_42
    const v1, 0x12492493

    and-int v0, v3, v1

    const v2, 0x12492492

    if-ne v0, v2, :cond_43

    and-int v0, v7, v1

    if-ne v0, v2, :cond_43

    and-int v0, v10, v1

    if-ne v0, v2, :cond_43

    and-int/lit16 v0, v11, 0x93

    const/4 v1, 0x0

    const/16 v2, 0x92

    if-eq v0, v2, :cond_44

    :cond_43
    const/4 v1, 0x1

    :cond_44
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_57

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p34, 0x1

    if-eqz v0, :cond_45

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_45

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int/lit16 v0, v11, -0x381

    move/from16 v51, v0

    goto :goto_4

    :cond_45
    new-instance v0, Ld72/kq;

    const-class v2, Le62/m;

    const-string v3, "listsChatOnlyConnectors"

    const-string v4, "getListsChatOnlyConnectors()Z"

    move-object/from16 v1, p0

    const/4 v5, 0x0

    const/16 v6, 0xf

    invoke-direct/range {v0 .. v6}, Ld72/kq;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v0, v8}, Le04/b5;->B(Lp70/x;Lh9/m;)Le04/d;

    move-result-object p32

    and-int/lit16 v0, v11, -0x381

    move/from16 v51, v0

    sget-object p31, Lj6/s;->CF:Lj6/s;

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B0()V

    sget-object v0, Lg74/p;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    move-object/from16 v14, p32

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v3, v0

    and-int/lit16 v11, v10, 0x1c00

    const/16 v2, 0x800

    if-eq v11, v2, :cond_46

    and-int/lit16 v0, v10, 0x1000

    const/4 v1, 0x0

    if-eqz v0, :cond_47

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_47

    :cond_46
    const/4 v1, 0x1

    :cond_47
    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    sget-object v12, Lh9/l;->B:Lh9/bs;

    if-nez v1, :cond_48

    if-ne v13, v12, :cond_49

    :cond_48
    new-instance v13, Ld98/tt;

    const/16 v0, 0xb

    invoke-direct {v13, v14, v6, v9, v0}, Ld98/tt;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_49
    check-cast v13, Lp69/g;

    const-class v0, Le04/b4;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Le04/b4;

    and-int/lit8 v0, v10, 0x70

    const/16 v4, 0x20

    if-eq v0, v4, :cond_4a

    and-int/lit8 v0, v10, 0x40

    const/4 v3, 0x0

    if-eqz v0, :cond_4b

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4b

    :cond_4a
    const/4 v3, 0x1

    :cond_4b
    if-eq v11, v2, :cond_4c

    and-int/lit16 v0, v10, 0x1000

    const/4 v1, 0x0

    if-eqz v0, :cond_4d

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4d

    :cond_4c
    const/4 v1, 0x1

    :cond_4d
    or-int/2addr v1, v3

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    and-int/lit8 v1, v7, 0x70

    const/4 v2, 0x1

    if-eq v1, v4, :cond_4e

    const/4 v2, 0x0

    :cond_4e
    or-int/2addr v2, v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v2, :cond_4f

    if-ne v0, v12, :cond_50

    :cond_4f
    new-instance v0, Ld2/bt;

    move-object v1, v15

    move-object v2, v9

    move-object v3, v14

    move-object/from16 v4, p11

    const/16 v5, 0x1a

    invoke-direct/range {v0 .. v5}, Ld2/bt;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_50
    check-cast v0, Lp69/j;

    invoke-static {v8}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    move-result-object v1

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_51

    if-ne v3, v12, :cond_52

    :cond_51
    const-class v2, Li87/d;

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li87/d;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_52
    check-cast v3, Li87/d;

    invoke-static {v8}, Lb0/c;->C4(Lh9/m;)Le09/k;

    move-result-object v35

    const-class v1, Le09/l;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v34

    check-cast v34, Le09/l;

    sget-object v1, Lj93/cq;->B:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iget-object v5, v14, Le04/d;->K2:Lp92/k;

    invoke-virtual {v8, v4}, Lh9/bf;->M(Z)Z

    move-result v7

    const/16 v1, 0x800

    const/4 v2, 0x1

    if-eq v11, v1, :cond_54

    and-int/lit16 v1, v10, 0x1000

    if-eqz v1, :cond_53

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_54

    :cond_53
    const/4 v2, 0x0

    :cond_54
    or-int/2addr v2, v7

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v2, :cond_55

    if-ne v11, v12, :cond_56

    :cond_55
    new-instance v11, Lb7/b1;

    const/16 v1, 0x9

    invoke-direct {v11, v4, v9, v1}, Lb7/b1;-><init>(ZLjava/lang/Object;B)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_56
    check-cast v11, Lp69/g;

    new-instance v12, Le04/r;

    move-object v14, v9

    move-object/from16 v15, p0

    move-object/from16 v16, p14

    move-object/from16 v17, p2

    move-object/from16 v18, p30

    move-object/from16 v19, p27

    move-object/from16 v20, p1

    move-object/from16 v21, p29

    move-object/from16 v22, v3

    move-object/from16 v23, p11

    move-object/from16 v25, v0

    move-object/from16 v26, p12

    move-object/from16 v27, p10

    move-object/from16 v28, p21

    move-object/from16 v29, p3

    move-object/from16 v30, p16

    move-object/from16 v31, p15

    move-object/from16 v32, p6

    move-object/from16 v33, p8

    move-object/from16 v36, p25

    move-object/from16 v37, v13

    move-object/from16 v13, p32

    move-object/from16 v38, p7

    move-object/from16 v39, p17

    move-object/from16 v40, p13

    move-object/from16 v41, p18

    move-object/from16 v42, p19

    move-object/from16 v43, p20

    move-object/from16 v44, p22

    move-object/from16 v45, p26

    move-object/from16 v46, p28

    move-object/from16 v47, v6

    move-object/from16 v48, p4

    move-object/from16 v49, p5

    move-object/from16 v50, p9

    invoke-direct/range {v12 .. v50}, Le04/r;-><init>(Le04/d;Lh14/h3;Le62/m;Lp69/b;Le73/r;Li9/d;Ld37/bn;Le62/f;Lp69/g;Li87/d;Lp69/b;Le04/b4;Lp69/j;Ld98/b15;Lg12/s;Le32/k0;Lp69/b;Ld98/hk;Ld98/q8;Lp69/b;Lp69/b;Le09/l;Le09/k;Lf52/g;Lp69/g;Lp69/b;Ljava/lang/String;Lp69/b;Ld2/bt;Lp69/g;Lp69/g;Le32/t;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Lp69/k;Lp69/j;)V

    shr-int/lit8 v0, v10, 0x9

    and-int/lit8 v0, v0, 0xe

    and-int/lit8 v1, v51, 0x70

    or-int/2addr v0, v1

    shl-int/lit8 v1, v10, 0x6

    const/high16 v2, 0x380000

    and-int/2addr v1, v2

    or-int v22, v0, v1

    move-object/from16 v10, p31

    move-object/from16 v15, p24

    move-object/from16 v16, v5

    move-object/from16 v17, v11

    move-object/from16 v20, v12

    move-object/from16 v21, v8

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x63c

    invoke-static/range {v9 .. v24}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_5

    :cond_57
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_5
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_58

    new-instance v52, Le04/t;

    move/from16 p33, p34

    move/from16 p34, p35

    move/from16 p35, p36

    move/from16 p36, p37

    invoke-direct/range {v52 .. v89}, Le04/t;-><init>(Le62/m;Le62/f;Le73/r;Lp69/b;Lp69/b;Lp69/k;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lg12/s;Lp69/b;Ld98/b15;Lp69/b;Lp69/b;Ld98/q8;Ld98/hk;Ljava/lang/String;Ld2/bt;Lp69/g;Lp69/g;Le32/k0;Le32/t;Lh14/h3;Lp69/b;Lf52/g;Lp69/b;Ld37/bn;Lp69/g;Lp69/g;Li9/d;Lj6/w;Le04/d;IIII)V

    move-object/from16 v1, v52

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_58
    return-void
.end method

.method public static final C(Lp69/b;Lp69/b;ZLh9/m;I)V
    .locals 30

    move-object/from16 v6, p3

    check-cast v6, Lh9/bf;

    const v0, -0x5f90252

    invoke-virtual {v6, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v0, p2

    move/from16 v1, p4

    invoke-static {v6, v0, v1, v1}, Lg51/d;->G(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v3, p0

    invoke-static {v6, v3, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v4, p1

    invoke-static {v6, v4, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v6, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    new-array v0, v2, [Ljava/lang/Object;

    new-instance v1, Le00/fw;

    const/16 v5, 0x8

    invoke-direct {v1, v5}, Le00/fw;-><init>(B)V

    invoke-static {v6, v1}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    const/16 v5, 0x30

    invoke-static {v0, v1, v6, v5}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lh9/c6;

    sget-object v0, Lj6/c;->CF:Lj6/m;

    invoke-static {v0, v2}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v0

    sget-object v1, Lj6/s;->CF:Lj6/s;

    invoke-static {v6, v1, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v9, v0, Lg98/c;->C:Lg98/d;

    const v0, 0x7f140bee

    invoke-static {v0, v6}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v10

    if-eqz p2, :cond_0

    const v0, -0x22d31b45

    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v6, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/ds6;

    const/16 v5, 0x1a

    invoke-direct {v1, v7, v5}, Ld98/ds6;-><init>(Lh9/c6;B)V

    invoke-static {v6, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Lp69/b;

    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    const v0, -0x22d23ea3

    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    move-object/from16 v20, p0

    :goto_0
    sget-object v8, Lh14/f4;->B:Lh14/f4;

    move-object/from16 v21, v6

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x180

    const/16 v24, 0x7fc

    invoke-virtual/range {v8 .. v24}, Lh14/f4;->F(Lg98/d;Ljava/lang/String;Lj6/w;Lh0/f4;ZLjava/lang/String;Ljava/lang/String;Lk3/b1;Lp69/b;Ljava/lang/String;Lp69/j;Lp69/b;Lh9/m;III)V

    invoke-interface {v7}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    invoke-virtual {v6, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/ds6;

    const/16 v2, 0x1b

    invoke-direct {v1, v7, v2}, Ld98/ds6;-><init>(Lh9/c6;B)V

    invoke-static {v6, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lp69/b;

    new-instance v10, Ld44/dn;

    const/4 v0, 0x3

    invoke-direct {v10, v3, v4, v0}, Ld44/dn;-><init>(Lp69/b;Lp69/b;B)V

    move-object/from16 v24, v6

    const-wide/16 v12, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const v27, 0x1fff8

    invoke-static/range {v8 .. v27}, Lh03/bw;->B(ZLp69/b;Lp69/j;Lh03/b9;JLk3/c1;Ld5/b5;Lk51/fj;Ljava/lang/String;FZZZLj6/w;Lp69/k;Lh9/m;III)V

    const/4 v0, 0x1

    invoke-virtual {v6, v0}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_1
    invoke-virtual {v6}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v6}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v28, Le04/v;

    move/from16 v29, p2

    move/from16 p2, p4

    const/16 p3, 0x0

    invoke-direct/range {v28 .. v33}, Le04/v;-><init>(ZLp69/b;Lp69/b;IB)V

    move-object/from16 v1, v28

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method
