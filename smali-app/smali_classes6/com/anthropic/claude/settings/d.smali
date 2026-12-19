.class public abstract Lcom/anthropic/claude/settings/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

.field public static final C:Lj82/fw;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

    invoke-direct {v0}, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;-><init>()V

    sput-object v0, Lcom/anthropic/claude/settings/d;->B:Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

    new-instance v3, Lj82/fw;

    new-instance v5, Lh50/d;

    const/16 v0, 0xd

    invoke-direct {v5, v0}, Lh50/d;-><init>(B)V

    new-instance v4, Lp51/k;

    new-instance v0, Lh50/d;

    const/16 v1, 0xe

    invoke-direct {v0, v1}, Lh50/d;-><init>(B)V

    new-instance v1, Lh50/d;

    const/16 v2, 0xf

    invoke-direct {v1, v2}, Lh50/d;-><init>(B)V

    invoke-direct {v4, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lp51/q;

    iget-object v0, v4, Lp51/k;->CF:Ljava/lang/Object;

    iget-object v1, v4, Lp51/k;->CG:Ljava/lang/Object;

    invoke-direct {v6, v0, v1, v1}, Lp51/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v5, v3, Lj82/fw;->CF:Ljava/lang/Object;

    iput-object v4, v3, Lj82/fw;->CG:Ljava/lang/Object;

    iput-object v6, v3, Lj82/fw;->CH:Ljava/lang/Object;

    sput-object v3, Lcom/anthropic/claude/settings/d;->C:Lj82/fw;

    return-void
.end method

.method public static final B(Lh2/bs;Lh1/d;Lk41/c;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/j;Lp69/b;Lp69/g;Lj20/c3;Lj20/c0;Lp69/l;Lp69/k;ZLp69/k;Ljava/util/List;ZLl03/c;Lj20/c;Lp69/b;Lp69/b;Lh9/m;IIII)V
    .locals 61

    move-object/from16 v8, p22

    move-object/from16 v12, p21

    check-cast v8, Lh9/bf;

    const v0, 0x1f3bee5f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p23, 0x6

    move/from16 v4, p23

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v4, 0x2

    if-eqz v0, :cond_0

    const/4 v4, 0x4

    :cond_0
    or-int v4, v4, p23

    :cond_1
    and-int/lit8 v0, p23, 0x30

    if-nez v0, :cond_4

    and-int/lit8 v0, p26, 0x2

    if-nez v0, :cond_2

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x20

    if-nez v0, :cond_3

    :cond_2
    const/16 v1, 0x10

    :cond_3
    or-int/2addr v4, v1

    :cond_4
    move/from16 v3, p23

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_7

    and-int/lit16 v0, v3, 0x200

    move-object/from16 v1, p2

    if-nez v0, :cond_5

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_5
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x80

    if-eqz v0, :cond_6

    const/16 v1, 0x100

    :cond_6
    or-int/2addr v4, v1

    :cond_7
    and-int/lit16 v0, v3, 0xc00

    if-nez v0, :cond_9

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_8

    const/16 v1, 0x800

    :cond_8
    or-int/2addr v4, v1

    :cond_9
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_b

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_a

    const/16 v1, 0x4000

    :cond_a
    or-int/2addr v4, v1

    :cond_b
    const/high16 v14, 0x30000

    and-int v0, p23, v14

    if-nez v0, :cond_d

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_c

    const/high16 v1, 0x20000

    :cond_c
    or-int/2addr v4, v1

    :cond_d
    const/high16 v15, 0x180000

    and-int v0, p23, v15

    if-nez v0, :cond_f

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_e

    const/high16 v1, 0x100000

    :cond_e
    or-int/2addr v4, v1

    :cond_f
    const/high16 v9, 0xc00000

    and-int v0, p23, v9

    if-nez v0, :cond_11

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_10

    const/high16 v1, 0x800000

    :cond_10
    or-int/2addr v4, v1

    :cond_11
    const/high16 v6, 0x6000000

    and-int v0, p23, v6

    if-nez v0, :cond_13

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_12

    const/high16 v1, 0x4000000

    :cond_12
    or-int/2addr v4, v1

    :cond_13
    const/high16 v5, 0x30000000

    and-int v0, p23, v5

    if-nez v0, :cond_15

    move-object/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_14

    const/high16 v1, 0x20000000

    :cond_14
    or-int/2addr v4, v1

    :cond_15
    move/from16 v11, p26

    and-int/lit16 v7, v11, 0x400

    if-eqz v7, :cond_16

    or-int/lit8 v3, p24, 0x6

    goto :goto_2

    :cond_16
    and-int/lit8 v0, p24, 0x6

    move/from16 v3, p24

    if-nez v0, :cond_19

    and-int/lit8 v0, p24, 0x8

    move-object/from16 v1, p10

    if-nez v0, :cond_17

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_17
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/4 v3, 0x2

    if-eqz v0, :cond_18

    const/4 v3, 0x4

    :cond_18
    or-int v3, p24, v3

    :cond_19
    :goto_2
    and-int/lit16 v10, v11, 0x800

    if-eqz v10, :cond_1a

    or-int/lit8 v3, v3, 0x30

    goto :goto_4

    :cond_1a
    and-int/lit8 v0, p24, 0x30

    if-nez v0, :cond_1d

    and-int/lit8 v0, p24, 0x40

    move-object/from16 v1, p11

    if-nez v0, :cond_1b

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_3

    :cond_1b
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_3
    const/16 v1, 0x10

    if-eqz v0, :cond_1c

    const/16 v1, 0x20

    :cond_1c
    or-int/2addr v3, v1

    :cond_1d
    :goto_4
    move/from16 v13, p24

    and-int/lit16 v0, v13, 0x180

    if-nez v0, :cond_1f

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1e

    const/16 v1, 0x100

    :cond_1e
    or-int/2addr v3, v1

    :cond_1f
    and-int/lit16 v0, v13, 0xc00

    if-nez v0, :cond_21

    move-object/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_20

    const/16 v1, 0x800

    :cond_20
    or-int/2addr v3, v1

    :cond_21
    and-int/lit16 v11, v11, 0x4000

    if-eqz v11, :cond_22

    or-int/lit16 v3, v3, 0x6000

    goto :goto_5

    :cond_22
    and-int/lit16 v0, v13, 0x6000

    if-nez v0, :cond_24

    move/from16 v0, p14

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_23

    const/16 v1, 0x4000

    :cond_23
    or-int/2addr v3, v1

    :cond_24
    :goto_5
    const v13, 0x8000

    and-int v13, p26, v13

    if-eqz v13, :cond_25

    or-int/2addr v3, v14

    goto :goto_6

    :cond_25
    and-int v0, p24, v14

    if-nez v0, :cond_27

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_26

    const/high16 v1, 0x20000

    :cond_26
    or-int/2addr v3, v1

    :cond_27
    :goto_6
    const/high16 v14, 0x10000

    and-int v14, p26, v14

    const/high16 v17, 0x200000

    if-eqz v14, :cond_28

    or-int/2addr v3, v15

    goto :goto_8

    :cond_28
    and-int v0, p24, v15

    if-nez v0, :cond_2b

    and-int v0, p24, v17

    move-object/from16 v1, p16

    if-nez v0, :cond_29

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_7

    :cond_29
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_7
    const/high16 v1, 0x80000

    if-eqz v0, :cond_2a

    const/high16 v1, 0x100000

    :cond_2a
    or-int/2addr v3, v1

    :cond_2b
    :goto_8
    and-int v0, p24, v9

    const/high16 v16, 0x20000

    if-nez v0, :cond_2d

    and-int v0, p26, v16

    const/high16 v1, 0x400000

    if-nez v0, :cond_2c

    move/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    if-eqz v0, :cond_2c

    const/high16 v1, 0x800000

    :cond_2c
    or-int/2addr v3, v1

    :cond_2d
    const/high16 v15, 0x40000

    and-int v15, p26, v15

    if-eqz v15, :cond_2e

    or-int/2addr v3, v6

    goto :goto_9

    :cond_2e
    and-int v0, p24, v6

    if-nez v0, :cond_30

    move-object/from16 v0, p18

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_2f

    const/high16 v1, 0x4000000

    :cond_2f
    or-int/2addr v3, v1

    :cond_30
    :goto_9
    const/high16 v2, 0x80000

    and-int v2, p26, v2

    if-eqz v2, :cond_31

    or-int/2addr v3, v5

    goto :goto_a

    :cond_31
    and-int v0, p24, v5

    if-nez v0, :cond_33

    move-object/from16 v0, p19

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_32

    const/high16 v1, 0x20000000

    :cond_32
    or-int/2addr v3, v1

    :cond_33
    :goto_a
    const/high16 v1, 0x100000

    and-int v1, p26, v1

    if-eqz v1, :cond_34

    or-int/lit8 v5, p25, 0x6

    goto :goto_b

    :cond_34
    and-int/lit8 v0, p25, 0x6

    move/from16 v5, p25

    if-nez v0, :cond_36

    move-object/from16 v0, p20

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v5, 0x2

    if-eqz v0, :cond_35

    const/4 v5, 0x4

    :cond_35
    or-int v5, p25, v5

    :cond_36
    :goto_b
    and-int v17, p26, v17

    if-eqz v17, :cond_37

    or-int/lit8 v5, v5, 0x30

    goto :goto_c

    :cond_37
    and-int/lit8 v6, p25, 0x30

    if-nez v6, :cond_39

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v6

    const/16 v9, 0x10

    if-eqz v6, :cond_38

    const/16 v9, 0x20

    :cond_38
    or-int/2addr v5, v9

    :cond_39
    :goto_c
    const v9, 0x12492493

    and-int v6, v4, v9

    const v0, 0x12492492

    if-ne v6, v0, :cond_3a

    and-int v6, v3, v9

    if-ne v6, v0, :cond_3a

    and-int/lit8 v5, v5, 0x13

    const/16 v0, 0x12

    const/4 v6, 0x0

    if-eq v5, v0, :cond_3b

    :cond_3a
    const/4 v6, 0x1

    :cond_3b
    and-int/lit8 v4, v4, 0x1

    invoke-virtual {v8, v6, v4}, Lh9/bf;->C1(ZI)Z

    move-result v4

    if-eqz v4, :cond_89

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v4, p23, 0x1

    sget-object v22, Lp52/b9;->CF:Lp52/b9;

    sget-object v9, Lh9/l;->B:Lh9/bs;

    const v5, -0x1c00001

    if-eqz v4, :cond_3c

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v4

    if-nez v4, :cond_3c

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int v0, p26, v16

    if-eqz v0, :cond_49

    and-int/2addr v3, v5

    goto :goto_d

    :cond_3c
    and-int/lit8 v4, p26, 0x2

    if-eqz v4, :cond_3d

    invoke-static {v8}, Lk26/h;->L(Lh9/m;)Lh1/d;

    move-result-object p1

    :cond_3d
    if-eqz v7, :cond_3e

    const/16 p10, 0x0

    :cond_3e
    if-eqz v10, :cond_3f

    const/16 p11, 0x0

    :cond_3f
    if-eqz v11, :cond_40

    const/16 p14, 0x0

    :cond_40
    if-eqz v13, :cond_41

    const/16 p15, 0x0

    :cond_41
    if-eqz v14, :cond_42

    move-object/from16 p16, v22

    :cond_42
    and-int v4, p26, v16

    if-eqz v4, :cond_43

    and-int/2addr v3, v5

    const/16 p17, 0x0

    :cond_43
    if-eqz v15, :cond_44

    const/16 p18, 0x0

    :cond_44
    if-eqz v2, :cond_45

    const/16 p19, 0x0

    :cond_45
    if-eqz v1, :cond_47

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p20

    move-object/from16 v0, p20

    if-ne v0, v9, :cond_46

    new-instance p20, Ld37/db;

    move-object/from16 v0, p20

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, Ld37/db;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_46
    check-cast p20, Lp69/b;

    :cond_47
    if-eqz v17, :cond_49

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v9, :cond_48

    new-instance v12, Lj18/hj;

    const/16 v0, 0x10

    invoke-direct {v12, v0}, Lj18/hj;-><init>(B)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_48
    check-cast v12, Lp69/b;

    :cond_49
    :goto_d
    invoke-virtual {v8}, Lh9/bf;->B0()V

    invoke-static/range {p0 .. p0}, Lcom/anthropic/claude/settings/d;->J(Lh2/bs;)Ll05/c;

    move-result-object v14

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ll01/bd;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_4a

    if-ne v10, v9, :cond_4b

    :cond_4a
    invoke-static {v13, v14}, Lcom/anthropic/claude/settings/h;->K(Ll01/bd;Ll05/c;)Ll06/b;

    move-result-object v10

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4b
    check-cast v10, Ll06/b;

    sget-object v0, Ll01/t;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v32

    check-cast v32, Ll01/s;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v5, v32

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_4c

    if-ne v4, v9, :cond_4d

    :cond_4c
    new-instance v4, Lj03/n;

    const/16 v0, 0xc

    invoke-direct {v4, v10, v5, v0}, Lj03/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4d
    check-cast v4, Lp69/b;

    invoke-static {v4, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    iget-object v0, v10, Ll06/b;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ll05/b;

    const/4 v6, 0x0

    new-array v4, v6, [Ljava/lang/Object;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_4e

    new-instance v0, Lj18/hj;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, Lj18/hj;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4e
    check-cast v0, Lp69/b;

    const/16 v1, 0x30

    invoke-static {v4, v0, v8, v1}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v35

    check-cast v35, Lh9/c6;

    invoke-static {v8}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v16

    invoke-static {v14}, Lj77/z;->B9(Ll05/c;)Z

    move-result v0

    if-eqz v0, :cond_4f

    iget-object v0, v11, Ll05/b;->K1:Ll05/c;

    invoke-static {v0}, Lj77/z;->B9(Ll05/c;)Z

    move-result v0

    if-nez v0, :cond_4f

    const v0, 0x3ffc12d5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lk51/gc;->F(Lh9/m;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_e

    :cond_4f
    const v0, -0x4079b360

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    :goto_e
    if-eqz v0, :cond_50

    invoke-virtual/range {v16 .. v16}, Lk61/h;->BD()Z

    move-result v0

    const/4 v5, 0x1

    if-eqz v0, :cond_51

    :cond_50
    const/4 v5, 0x0

    :cond_51
    iget-object v0, v11, Ll05/b;->K1:Ll05/c;

    iget-object v1, v11, Ll05/b;->K1:Ll05/c;

    move-object/from16 v17, v1

    iget-object v1, v11, Ll05/b;->JX:Ljava/util/List;

    move-object/from16 v16, v1

    iget-object v1, v11, Ll05/b;->JZ:Ljava/util/List;

    move-object/from16 v21, v1

    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    invoke-virtual {v8, v1}, Lh9/bf;->J(I)Z

    move-result v1

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_52

    if-ne v4, v9, :cond_5b

    :cond_52
    sget-object v4, Lcom/anthropic/claude/settings/h;->B:Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    if-eqz v5, :cond_59

    invoke-interface/range {v35 .. v35}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Ljava/util/List;

    iget-object v1, v10, Ll06/b;->CG:Lh9/cj;

    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll05/b;

    iget-object v15, v1, Ll05/b;->JZ:Ljava/util/List;

    invoke-static {v15}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ll39/b;

    if-eqz v5, :cond_59

    iget-object v1, v5, Ll39/b;->B:Ljava/lang/Object;

    instance-of v7, v1, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    if-eqz v7, :cond_53

    check-cast v1, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    goto :goto_f

    :cond_53
    const/4 v1, 0x0

    :goto_f
    if-eqz v1, :cond_54

    iget-boolean v1, v1, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;->B:Z

    const/4 v0, 0x1

    if-ne v1, v0, :cond_54

    iget-object v1, v5, Ll39/b;->D:Ljava/lang/String;

    move-object/from16 v0, v20

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_55

    :cond_54
    const/4 v5, 0x0

    :cond_55
    if-eqz v5, :cond_59

    iget-object v1, v5, Ll39/b;->C:Ljava/lang/Object;

    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    move-result v18

    const/4 v7, 0x0

    if-nez v18, :cond_57

    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_56
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_57

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v2, v0, Ll39/b;->B:Ljava/lang/Object;

    iget-object v0, v5, Ll39/b;->B:Ljava/lang/Object;

    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_56

    add-int/lit8 v7, v7, 0x1

    if-gez v7, :cond_56

    invoke-static {}, Lp52/v;->B2()V

    throw v6

    :cond_57
    const/4 v5, 0x1

    if-gt v7, v5, :cond_59

    check-cast v1, Ll01/bd;

    iget-object v0, v1, Ll01/bd;->B:Ll39/f;

    invoke-interface {v0}, Ll39/f;->B()Ll55/b;

    move-result-object v0

    sget-object v2, Lj20/m;->CH:Lj20/m;

    invoke-virtual {v0, v2}, Ll55/b;->C(Ljava/lang/Object;)Ll55/c;

    move-result-object v0

    if-eqz v0, :cond_59

    invoke-static {v1}, Ll01/bt;->D(Ll01/bd;)Z

    move-result v0

    if-nez v0, :cond_59

    iget-object v0, v1, Ll01/bd;->B:Ll39/f;

    invoke-interface {v0}, Ll39/f;->B()Ll55/b;

    move-result-object v0

    sget-object v1, Lj20/n;->CH:Lj20/n;

    invoke-virtual {v0, v1}, Ll55/b;->C(Ljava/lang/Object;)Ll55/c;

    move-result-object v0

    if-eqz v0, :cond_5a

    invoke-static {v15, v5}, Lp52/b2;->C4(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    const/4 v1, 0x0

    if-eqz v0, :cond_58

    iget-object v1, v0, Ll39/b;->D:Ljava/lang/String;

    :cond_58
    move-object/from16 v0, v20

    invoke-static {v0, v1}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5a

    :cond_59
    const/4 v4, 0x0

    :cond_5a
    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5b
    check-cast v4, Lcom/anthropic/claude/settings/SettingsAppScreen;

    invoke-static {v14}, Lj77/z;->B9(Ll05/c;)Z

    move-result v0

    if-nez v0, :cond_5c

    invoke-static/range {v17 .. v17}, Lj77/z;->B9(Ll05/c;)Z

    move-result v0

    if-eqz v0, :cond_5c

    invoke-interface/range {v21 .. v21}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5c

    const/4 v0, 0x7

    invoke-static {v11, v6, v6, v14, v0}, Ll05/b;->B38(Ll05/b;Ljava/util/List;Ljava/util/ArrayList;Ll05/c;I)Ll05/b;

    move-result-object v11

    goto :goto_11

    :cond_5c
    if-eqz v4, :cond_5f

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {v21 .. v21}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_5d
    :goto_10
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5e

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ll39/b;

    iget-object v1, v1, Ll39/b;->B:Ljava/lang/Object;

    invoke-static {v1, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5d

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_5e
    const/16 v0, 0xd

    invoke-static {v11, v6, v5, v6, v0}, Ll05/b;->B38(Ll05/b;Ljava/util/List;Ljava/util/ArrayList;Ll05/c;I)Ll05/b;

    move-result-object v11

    :cond_5f
    :goto_11
    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v0, :cond_60

    if-ne v15, v9, :cond_61

    :cond_60
    new-instance v0, Ll39/b;

    sget-object v1, Lcom/anthropic/claude/settings/d;->B:Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

    const-string v2, "list beside"

    invoke-direct {v0, v1, v2, v13}, Ll39/b;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v15

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_61
    check-cast v15, Ljava/util/List;

    invoke-interface/range {v16 .. v16}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_62

    invoke-static {v14}, Lj77/z;->B9(Ll05/c;)Z

    move-result v0

    if-nez v0, :cond_62

    const/16 v0, 0xe

    invoke-static {v11, v15, v6, v6, v0}, Ll05/b;->B38(Ll05/b;Ljava/util/List;Ljava/util/ArrayList;Ll05/c;I)Ll05/b;

    move-result-object v11

    :cond_62
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_63

    invoke-static {v6}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v7

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_63
    check-cast v7, Lh9/c6;

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v2, v35

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_64

    if-ne v5, v9, :cond_65

    :cond_64
    new-instance v5, Lj20/b7;

    invoke-direct {v5, v11, v7, v2, v6}, Lj20/b7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_65
    check-cast v5, Lp69/b;

    invoke-static {v5, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    invoke-virtual {v8, v1}, Lh9/bf;->J(I)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_66

    if-ne v5, v9, :cond_67

    :cond_66
    new-instance v5, Li98/dq;

    const/16 v0, 0x9

    invoke-direct {v5, v10, v14, v4, v0}, Li98/dq;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_67
    check-cast v5, Lp69/j;

    move-object/from16 v0, v17

    invoke-static {v10, v14, v0, v5, v8}, Lh9/j;->N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    const/4 v5, 0x0

    if-eqz p18, :cond_68

    move-object/from16 v0, p18

    iget-object v5, v0, Ll03/c;->F:Ld89/fk;

    :cond_68
    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_69

    if-ne v4, v9, :cond_6a

    :cond_69
    new-instance v4, Lh35/n;

    const/16 v0, 0xb

    invoke-direct {v4, v10, v5, v6, v0}, Lh35/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6a
    check-cast v4, Lp69/j;

    invoke-static {v10, v5, v4, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    if-nez p19, :cond_6b

    const v0, 0x3ffd30e7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v10, v8, v6}, Li36/bj;->G(Ll06/b;Lh9/m;I)V

    :goto_12
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_13

    :cond_6b
    const v0, -0x40567ddd

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_12

    :goto_13
    new-instance v5, Ljava/util/ArrayList;

    move-object/from16 v1, v21

    const/16 v0, 0xa

    invoke-static {v1, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {v21 .. v21}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_14
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6c

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen;

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_14

    :cond_6c
    invoke-interface/range {v16 .. v16}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_71

    const v0, 0x3ffd462f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lcom/anthropic/claude/settings/h;->B:Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    invoke-static {v5}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/core/logging/UntrackedDestination;

    const/4 v4, 0x0

    if-eqz v0, :cond_6f

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v17

    :cond_6d
    invoke-interface/range {v17 .. v17}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_6e

    invoke-interface/range {v17 .. v17}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen;

    instance-of v0, v0, Lcom/anthropic/claude/core/logging/UntrackedDestination;

    if-nez v0, :cond_6d

    :cond_6e
    check-cast v4, Lcom/anthropic/claude/settings/SettingsAppScreen;

    if-nez v4, :cond_6f

    sget-object v4, Lcom/anthropic/claude/settings/SettingsAppScreen$CapabilitiesScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CapabilitiesScreen;

    :cond_6f
    if-nez v4, :cond_70

    const v0, -0x4054804e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_15

    :cond_70
    const v0, -0x4054804d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x2

    invoke-static {v4, v6, v8, v6, v0}, Li36/bj;->D(Lg32/j;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    :goto_15
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_16

    :cond_71
    const v0, -0x4053cc1d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_15

    :goto_16
    shr-int/lit8 v17, v3, 0x1b

    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg16/b2;

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v4

    and-int/lit8 v0, v17, 0xe

    xor-int/lit8 v0, v0, 0x6

    move-object/from16 v5, p19

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-le v0, v2, :cond_72

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_73

    :cond_72
    and-int/lit8 v0, v17, 0x6

    if-eq v0, v2, :cond_73

    const/4 v1, 0x0

    :cond_73
    or-int/2addr v1, v4

    new-instance v0, Lj10/d;

    const/16 v2, 0x10

    invoke-direct {v0, v3, v5, v2}, Lj10/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    const-class v0, Lj20/c7;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    move-object v4, v8

    const/4 v2, 0x0

    const/4 v5, 0x4

    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v39

    check-cast v39, Lj20/c7;

    if-nez p19, :cond_74

    const v0, 0x3ffd8954

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const-class v0, Lcom/anthropic/claude/connector/auth/c;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/connector/auth/c;

    const-class v1, Lk12/v;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk12/v;

    iget-object v1, v1, Lk12/v;->S:Lp92/k;

    invoke-static {v0, v1, v8}, Lf52/bc_;->C(Lcom/anthropic/claude/connector/auth/c;Lp92/p;Lh9/m;)Lf52/g;

    move-result-object v48

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_17

    :cond_74
    const v0, -0x404b0802

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    const/16 v48, 0x0

    :goto_17
    invoke-interface/range {v16 .. v16}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_75

    move-object/from16 v15, v16

    :cond_75
    invoke-static {v15}, Lp52/b2;->CC(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ll39/b;

    const-class v0, Lg73/b;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lg73/b;

    iget-object v0, v3, Ll39/b;->C:Ljava/lang/Object;

    check-cast v0, Ll01/bd;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v0, :cond_76

    if-ne v15, v9, :cond_82

    :cond_76
    iget-object v0, v3, Ll39/b;->B:Ljava/lang/Object;

    instance-of v1, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

    if-eqz v1, :cond_77

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

    goto :goto_18

    :cond_77
    const/4 v0, 0x0

    :goto_18
    if-eqz v0, :cond_78

    iget-boolean v0, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;->B:Z

    const/4 v1, 0x1

    const/4 v7, 0x1

    if-eq v0, v1, :cond_79

    :cond_78
    const/4 v7, 0x0

    :cond_79
    iget-object v0, v3, Ll39/b;->C:Ljava/lang/Object;

    check-cast v0, Ll01/bd;

    iget-object v0, v0, Ll01/bd;->B:Ll39/f;

    move-object/from16 v19, v0

    invoke-interface {v0}, Ll39/f;->B()Ll55/b;

    move-result-object v15

    const-string v4, "SettingsListLayers"

    invoke-virtual {v15, v4}, Ll55/b;->C(Ljava/lang/Object;)Ll55/c;

    move-result-object v3

    const-class v17, Lj20/v;

    if-nez v3, :cond_80

    invoke-interface {v0}, Ll39/f;->D()Ll58/n;

    move-result-object v0

    invoke-static/range {v17 .. v17}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v1

    invoke-static {v0, v4, v1}, Ll01/b;->H(Ll58/n;Ljava/lang/String;Lq09/d;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj20/v;

    if-eqz v3, :cond_7e

    iget-object v7, v3, Lj20/v;->F:Ljava/lang/String;

    if-nez v7, :cond_7a

    invoke-virtual/range {v16 .. v16}, Lg73/b;->B()Lp82/c;

    move-result-object v0

    invoke-virtual {v0}, Lp82/c;->D()Ljava/lang/String;

    move-result-object v7

    :cond_7a
    iget-boolean v1, v3, Lj20/v;->B:Z

    iget-boolean v0, v3, Lj20/v;->C:Z

    iget-object v2, v3, Lj20/v;->D:Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz v2, :cond_7d

    sget-object v3, Li68/g;->CL:Lp61/c;

    invoke-virtual {v3}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_7b
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    const/4 v3, 0x0

    if-eqz v18, :cond_7c

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v18, v3

    check-cast v18, Li68/g;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7b

    :cond_7c
    check-cast v3, Li68/g;

    :cond_7d
    new-instance v2, Lj20/bh;

    invoke-direct {v2, v7, v1, v0, v3}, Lj20/bh;-><init>(Ljava/lang/String;ZZLi68/g;)V

    goto :goto_19

    :cond_7e
    invoke-virtual/range {v16 .. v16}, Lg73/b;->B()Lp82/c;

    move-result-object v0

    invoke-virtual {v0}, Lp82/c;->D()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v7, :cond_7f

    sget-object v1, Li68/g;->CJ:Li68/g;

    :cond_7f
    new-instance v2, Lj20/bh;

    invoke-direct {v2, v0, v6, v6, v1}, Lj20/bh;-><init>(Ljava/lang/String;ZZLi68/g;)V

    :goto_19
    new-instance v3, Lj20/bj;

    invoke-direct {v3, v2}, Lj20/bj;-><init>(Lj20/bh;)V

    invoke-virtual {v15, v4, v3}, Ll55/b;->D(Ljava/lang/Object;Ll55/c;)V

    :cond_80
    check-cast v3, Lj20/bj;

    iget-object v15, v3, Lj20/bj;->CF:Lj20/bh;

    invoke-interface/range {v19 .. v19}, Ll39/f;->D()Ll58/n;

    move-result-object v0

    invoke-interface {v0, v4}, Ll58/n;->F(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_81

    invoke-interface/range {v19 .. v19}, Ll39/f;->D()Ll58/n;

    move-result-object v0

    invoke-static/range {v17 .. v17}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v1

    new-instance v2, Lj20/b1;

    const/4 v3, 0x1

    invoke-direct {v2, v15, v3}, Lj20/b1;-><init>(Lj20/bh;B)V

    invoke-interface {v0, v4, v1, v2}, Ll58/n;->D(Ljava/lang/String;Lq09/j;Lp69/b;)V

    :cond_81
    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_82
    check-cast v15, Lj20/bh;

    invoke-static {v12, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v34

    iget-object v0, v13, Ll01/bd;->B:Ll39/f;

    invoke-interface {v0}, Ll39/f;->F()Ll54/g;

    move-result-object v31

    sget-object v0, Lg06/z;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lp69/g;

    iget-object v0, v11, Ll05/b;->K1:Ll05/c;

    invoke-static {v0}, Lj77/z;->B9(Ll05/c;)Z

    move-result v0

    if-nez v0, :cond_83

    invoke-static {v14}, Lj77/z;->B9(Ll05/c;)Z

    move-result v0

    const/4 v13, 0x1

    if-eqz v0, :cond_84

    :cond_83
    const/4 v13, 0x0

    :cond_84
    invoke-static {v10}, Lcom/anthropic/claude/settings/h;->C(Ll06/b;)Z

    move-result v27

    sget-object v0, Lj42/b6;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v46

    check-cast v46, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_85

    invoke-static {v8}, Ld54/ss;->R(Lh9/bf;)Lk61/cp;

    move-result-object v7

    :cond_85
    check-cast v7, Lk61/cp;

    if-eqz v13, :cond_86

    iget-object v0, v11, Ll05/b;->JZ:Ljava/util/List;

    new-instance v22, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    move-object/from16 v3, v22

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_1a
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_86

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->C:Ljava/lang/Object;

    check-cast v0, Ll01/bd;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1a

    :cond_86
    invoke-static {v8}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v2

    sget-object v0, Lm4/cm;->M:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Ll4/c;

    sget-object v0, Lm4/cm;->X:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v25

    check-cast v25, Lm4/dt;

    sget-object v0, Lk58/v;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    invoke-static {v8}, Lk51/l;->C1(Lh9/m;)Lp69/b;

    move-result-object v24

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v9, :cond_87

    invoke-static {v8}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v1

    :cond_87
    check-cast v1, Lm3/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_88

    invoke-static {v8}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v4

    :cond_88
    check-cast v4, Lm3/cf;

    invoke-static/range {v22 .. v22}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ll01/bd;

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v0, v9

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v0, v9

    move-object/from16 v6, v22

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v0, v9

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v0, v9

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v0, v9

    move-object/from16 v6, v23

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v0, v9

    move-object/from16 v6, v24

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v0, v9

    move-object/from16 v6, v25

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v0, v9

    new-instance v16, Ld37/gb;

    move-object/from16 v17, v1

    move-object/from16 v18, v4

    move-object/from16 v19, v2

    move-object/from16 v20, v5

    move-object/from16 v21, v22

    move-object/from16 v22, v7

    const/16 v26, 0xa

    invoke-direct/range {v16 .. v26}, Ld37/gb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v4, v16

    invoke-static {v8, v0, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v5, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-static {v5, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v4

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int v6, v0, v5

    new-instance v0, Li55/f;

    const/16 v5, 0x14

    invoke-direct/range {v0 .. v5}, Li55/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v40

    check-cast v40, Lp69/j;

    new-instance v22, Lj20/b8;

    move-object/from16 v23, p18

    move-object/from16 v24, p1

    move-object/from16 v25, v11

    move/from16 v26, v13

    move-object/from16 v28, v7

    move-object/from16 v29, v10

    move-object/from16 v30, p20

    move-object/from16 v36, p0

    move/from16 v37, p17

    move-object/from16 v38, v15

    move-object/from16 v41, p2

    move-object/from16 v42, p3

    move-object/from16 v43, p5

    move-object/from16 v44, p16

    move-object/from16 v45, p19

    move-object/from16 v47, v14

    move-object/from16 v49, p4

    move-object/from16 v50, p6

    move-object/from16 v51, p7

    move-object/from16 v52, p8

    move-object/from16 v53, p9

    move-object/from16 v54, p10

    move-object/from16 v55, p11

    move-object/from16 v56, p12

    move-object/from16 v57, p13

    move/from16 v58, p14

    move-object/from16 v59, p15

    invoke-direct/range {v22 .. v59}, Lj20/b8;-><init>(Ll03/c;Lh1/d;Ll05/b;ZZLk61/cp;Ll06/b;Lp69/b;Ll54/g;Ll01/s;Lp69/g;Lh9/c6;Lh9/c6;Lh2/bs;ZLj20/bh;Lj20/c7;Lp69/j;Lk41/c;Lp69/g;Lp69/b;Ljava/util/List;Lj20/c;Lp69/b;Ll05/c;Lf52/g;Lp69/g;Lp69/g;Lp69/j;Lp69/b;Lp69/g;Lj20/c3;Lj20/c0;Lp69/l;Lp69/k;ZLp69/k;)V

    move-object/from16 v0, v22

    const v1, 0x8a15768

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v1, 0x30

    invoke-static {v13, v0, v8, v1}, Lcom/anthropic/claude/settings/d;->G(ZLi9/d;Lh9/m;I)V

    goto :goto_1b

    :cond_89
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1b
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_8a

    new-instance v60, Le00/fv;

    move-object/from16 p21, v12

    move/from16 p22, p23

    move/from16 p23, p24

    move/from16 p24, p25

    move/from16 p25, p26

    invoke-direct/range {v60 .. v86}, Le00/fv;-><init>(Lh2/bs;Lh1/d;Lk41/c;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/j;Lp69/b;Lp69/g;Lj20/c3;Lj20/c0;Lp69/l;Lp69/k;ZLp69/k;Ljava/util/List;ZLl03/c;Lj20/c;Lp69/b;Lp69/b;IIII)V

    move-object/from16 v1, v60

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_8a
    return-void
.end method

.method public static final C(Ll06/b;Lh9/c6;Lp69/b;Lh9/c6;Ll01/s;)V
    .locals 5

    iget-object v0, p0, Ll06/b;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll05/b;

    iget-object v1, v0, Ll05/b;->JX:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    iget-object v0, v0, Ll05/b;->JZ:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ne v0, v2, :cond_0

    invoke-interface {p1}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    return-void

    :cond_0
    invoke-static {p0}, Lcom/anthropic/claude/settings/d;->D(Ll06/b;)Lp51/q;

    move-result-object p1

    invoke-interface {p3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-static {p0, v0, p2}, Lcom/anthropic/claude/settings/h;->N(Ll06/b;Ljava/util/List;Lp69/b;)Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 p2, v0, 0x1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, p2, :cond_1

    new-instance v0, Ll04/b4;

    invoke-direct {v0, v2}, Ll04/b4;-><init>(B)V

    new-instance v1, Ll04/fl;

    const/4 v4, 0x2

    invoke-direct {v1, v4}, Ll04/fl;-><init>(B)V

    invoke-virtual {p0, v0, v1}, Ll06/b;->H(Lp69/j;Lp69/g;)V

    add-int/2addr v3, v2

    goto :goto_0

    :cond_1
    invoke-static {p0}, Lcom/anthropic/claude/settings/d;->D(Ll06/b;)Lp51/q;

    move-result-object p0

    invoke-virtual {p0, p1}, Lp51/q;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    if-eqz p4, :cond_2

    invoke-virtual {p4}, Ll01/s;->B()V

    :cond_2
    return-void
.end method

.method public static final D(Ll06/b;)Lp51/q;
    .locals 7

    iget-object p0, p0, Ll06/b;->CG:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ll05/b;

    iget-object v0, p0, Ll05/b;->JX:Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->D:Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, Ll05/b;->JZ:Ljava/util/List;

    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v0, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->D:Ljava/lang/String;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, Ll05/b;->K0:Ljava/util/List;

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v0, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v5, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->D:Ljava/lang/String;

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    new-instance v0, Lp51/q;

    invoke-direct {v0, v3, v4, v5}, Lp51/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final F(Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Lp69/b;Lp69/g;Lf52/g;Lp69/g;Lp69/g;Lp69/j;Lp69/b;Lp69/g;Lj20/c3;Lj20/c0;Lp69/l;Lp69/k;ZLp69/k;Lj20/c7;Lp69/b;ZLjava/util/List;Lh9/m;II)V
    .locals 26

    move-object/from16 v8, p20

    check-cast v8, Lh9/bf;

    const v0, 0x6f701095

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p21, 0x6

    move-object/from16 v3, p0

    move/from16 v11, p21

    if-nez v0, :cond_2

    and-int/lit8 v0, p21, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/4 v11, 0x2

    if-eqz v0, :cond_1

    const/4 v11, 0x4

    :cond_1
    or-int v11, p21, v11

    :cond_2
    and-int/lit8 v0, p21, 0x30

    move-object/from16 v10, p1

    if-nez v0, :cond_4

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v11, v1

    :cond_4
    move/from16 v4, p21

    and-int/lit16 v0, v4, 0x180

    move-object/from16 v12, p2

    if-nez v0, :cond_6

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int/2addr v11, v1

    :cond_6
    and-int/lit16 v0, v4, 0xc00

    if-nez v0, :cond_8

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_7

    const/16 v1, 0x800

    :cond_7
    or-int/2addr v11, v1

    :cond_8
    and-int/lit16 v0, v4, 0x6000

    if-nez v0, :cond_b

    const v0, 0x8000

    and-int/2addr v0, v4

    move-object/from16 v1, p4

    if-nez v0, :cond_9

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_9
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/16 v1, 0x2000

    if-eqz v0, :cond_a

    const/16 v1, 0x4000

    :cond_a
    or-int/2addr v11, v1

    :cond_b
    const/high16 v4, 0x30000

    and-int v0, p21, v4

    if-nez v0, :cond_d

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_c

    const/high16 v1, 0x20000

    :cond_c
    or-int/2addr v11, v1

    :cond_d
    const/high16 v21, 0x180000

    and-int v0, p21, v21

    if-nez v0, :cond_f

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_e

    const/high16 v1, 0x100000

    :cond_e
    or-int/2addr v11, v1

    :cond_f
    const/high16 v5, 0xc00000

    and-int v0, p21, v5

    if-nez v0, :cond_11

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_10

    const/high16 v1, 0x800000

    :cond_10
    or-int/2addr v11, v1

    :cond_11
    const/high16 v6, 0x6000000

    and-int v0, p21, v6

    if-nez v0, :cond_13

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_12

    const/high16 v1, 0x4000000

    :cond_12
    or-int/2addr v11, v1

    :cond_13
    const/high16 v7, 0x30000000

    and-int v0, p21, v7

    if-nez v0, :cond_15

    move-object/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_14

    const/high16 v1, 0x20000000

    :cond_14
    or-int/2addr v11, v1

    :cond_15
    and-int/lit8 v0, p22, 0x6

    move/from16 v14, p22

    if-nez v0, :cond_18

    and-int/lit8 v0, p22, 0x8

    move-object/from16 v1, p10

    if-nez v0, :cond_16

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_2

    :cond_16
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_2
    const/4 v14, 0x2

    if-eqz v0, :cond_17

    const/4 v14, 0x4

    :cond_17
    or-int v14, p22, v14

    :cond_18
    and-int/lit8 v0, p22, 0x30

    if-nez v0, :cond_1b

    and-int/lit8 v0, p22, 0x40

    move-object/from16 v1, p11

    if-nez v0, :cond_19

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_3

    :cond_19
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_3
    const/16 v1, 0x10

    if-eqz v0, :cond_1a

    const/16 v1, 0x20

    :cond_1a
    or-int/2addr v14, v1

    :cond_1b
    move/from16 v9, p22

    and-int/lit16 v0, v9, 0x180

    if-nez v0, :cond_1d

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1c

    const/16 v1, 0x100

    :cond_1c
    or-int/2addr v14, v1

    :cond_1d
    and-int/lit16 v0, v9, 0xc00

    if-nez v0, :cond_1f

    move-object/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_1e

    const/16 v1, 0x800

    :cond_1e
    or-int/2addr v14, v1

    :cond_1f
    and-int/lit16 v0, v9, 0x6000

    if-nez v0, :cond_21

    move/from16 v0, p14

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_20

    const/16 v1, 0x4000

    :cond_20
    or-int/2addr v14, v1

    :cond_21
    and-int v0, p22, v4

    if-nez v0, :cond_23

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_22

    const/high16 v1, 0x20000

    :cond_22
    or-int/2addr v14, v1

    :cond_23
    and-int v0, p22, v21

    move-object/from16 v4, p16

    if-nez v0, :cond_25

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_24

    const/high16 v1, 0x100000

    :cond_24
    or-int/2addr v14, v1

    :cond_25
    and-int v0, p22, v5

    if-nez v0, :cond_27

    move-object/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_26

    const/high16 v1, 0x800000

    :cond_26
    or-int/2addr v14, v1

    :cond_27
    and-int v0, p22, v6

    if-nez v0, :cond_29

    move/from16 v0, p18

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_28

    const/high16 v1, 0x4000000

    :cond_28
    or-int/2addr v14, v1

    :cond_29
    and-int v0, p22, v7

    move-object/from16 v2, p19

    if-nez v0, :cond_2c

    const/high16 v0, 0x40000000    # 2.0f

    and-int/2addr v0, v9

    if-nez v0, :cond_2a

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_4

    :cond_2a
    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_4
    const/high16 v1, 0x10000000

    if-eqz v0, :cond_2b

    const/high16 v1, 0x20000000

    :cond_2b
    or-int/2addr v14, v1

    :cond_2c
    const v1, 0x12492493

    and-int v0, v11, v1

    const v5, 0x12492492

    if-ne v0, v5, :cond_2d

    and-int v0, v14, v1

    const/4 v1, 0x0

    if-eq v0, v5, :cond_2e

    :cond_2d
    const/4 v1, 0x1

    :cond_2e
    and-int/lit8 v0, v11, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p20, p21

    if-eqz v0, :cond_ab

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-nez p18, :cond_33

    instance-of v1, v3, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    if-nez v1, :cond_2f

    instance-of v1, v3, Lcom/anthropic/claude/settings/SettingsAppScreen$PrivacyScreen;

    if-nez v1, :cond_2f

    instance-of v1, v3, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;

    if-eqz v1, :cond_33

    :cond_2f
    const v1, 0x222db2e5

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    and-int/lit16 v1, v11, 0x380

    const/4 v2, 0x1

    const/16 v3, 0x100

    if-eq v1, v3, :cond_30

    const/4 v2, 0x0

    :cond_30
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_31

    if-ne v3, v9, :cond_32

    :cond_31
    new-instance v3, Lh43/b9;

    const/16 v1, 0xe

    invoke-direct {v3, v12, v1}, Lh43/b9;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_32
    check-cast v3, Lp69/j;

    invoke-static {v8, v0, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_ac

    new-instance v25, Lj20/b2;

    move/from16 p21, p22

    const/16 p22, 0x0

    invoke-direct/range {v25 .. v48}, Lj20/b2;-><init>(Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Lp69/b;Lp69/g;Lf52/g;Lp69/g;Lp69/g;Lp69/j;Lp69/b;Lp69/g;Lj20/c3;Lj20/c0;Lp69/l;Lp69/k;ZLp69/k;Lj20/c7;Lp69/b;ZLjava/util/List;IIB)V

    move-object/from16 v1, v25

    invoke-virtual {v0, v1}, Lh9/ct;->J(Lp69/j;)V

    return-void

    :cond_33
    const v1, 0x222e490d

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    invoke-static/range {p0 .. p0}, Lj18/bf5;->H(Lcom/anthropic/claude/settings/SettingsAppScreen;)I

    move-result v20

    const-string v19, "Required value was null."

    move-object/from16 v18, v8

    const/16 v1, 0x8

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v13, 0x0

    const/16 v15, 0x20

    const/16 v16, 0x0

    const/16 v17, 0x0

    const v22, 0xe000

    const/high16 v23, 0x70000

    const/high16 v24, 0x200000

    packed-switch v20, :pswitch_data_0

    const v0, 0x53af2443

    invoke-static {v0, v8}, Ld98/fq;->R(ILh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :pswitch_0
    const v0, 0x230e4b2d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v3, v12, v8, v0}, Li93/b5;->F(Lj6/w;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_1
    const v0, 0x230c58c1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v3, v12, v8, v0}, Lj56/b6;->H(Lj6/w;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_2
    const v0, 0x230a50a8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    const/4 v1, 0x2

    invoke-static {v3, v12, v8, v0, v1}, Lj77/b0;->B5(Lj6/w;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_3
    const v0, 0x2303abc6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;

    iget-boolean v0, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;->B:Z

    if-eqz v0, :cond_34

    sget-object v3, Lk73/f2;->CH:Lk73/f2;

    goto :goto_5

    :cond_34
    sget-object v3, Lk73/f6;->CH:Lk73/f6;

    :goto_5
    and-int/lit8 v0, v11, 0x70

    const/4 v1, 0x1

    if-eq v0, v15, :cond_35

    const/4 v1, 0x0

    :cond_35
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v1, :cond_36

    if-ne v13, v9, :cond_37

    :cond_36
    new-instance v13, Lj20/b5;

    const/4 v0, 0x7

    invoke-direct {v13, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_37
    check-cast v13, Lp69/b;

    shl-int/lit8 v0, v11, 0x3

    and-int/lit8 v0, v0, 0x70

    and-int/lit16 v1, v11, 0x380

    or-int/2addr v0, v1

    shr-int/lit8 v1, v11, 0x6

    and-int/lit16 v1, v1, 0x1c00

    or-int v19, v0, v1

    move-object v9, v3

    move-object/from16 v10, p0

    move-object v11, v12

    move-object/from16 v12, p5

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v20, 0x1e0

    invoke-static/range {v9 .. v20}, Lk73/gd;->S(Lk73/f4;Lg32/j;Lp69/b;Lp69/g;Lp69/b;Lj6/w;ZLp69/j;Lp69/l;Lh9/m;II)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_4
    const v0, 0x22ff5080

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$McpServerToolsScreen;

    iget-object v3, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$McpServerToolsScreen;->B:Ljava/lang/String;

    and-int/lit8 v0, v11, 0x70

    const/4 v1, 0x1

    if-eq v0, v15, :cond_38

    const/4 v1, 0x0

    :cond_38
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v1, :cond_39

    if-ne v5, v9, :cond_3a

    :cond_39
    new-instance v5, Lcom/anthropic/claude/settings/c;

    invoke-direct {v5, v10}, Lcom/anthropic/claude/settings/c;-><init>(Lp69/g;)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3a
    check-cast v5, Lp69/g;

    shr-int/lit8 v0, v11, 0x3

    and-int/lit8 v9, v0, 0x70

    move-object v4, v12

    invoke-static/range {v3 .. v9}, Li90/h;->J(Ljava/lang/String;Lp69/b;Lp69/g;Lj6/w;Lj41/d;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_5
    const v0, 0x22fce749

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    shr-int/lit8 v1, v11, 0xf

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    move-object/from16 v1, p6

    invoke-static {v12, v1, v3, v8, v0}, Li90/h;->T(Lp69/b;Lp69/g;Lj6/w;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_6
    const v1, 0x22f904dd

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    if-eqz p15, :cond_3b

    const v0, 0x53b58352

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    shr-int/lit8 v1, v14, 0xc

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v1, p15

    invoke-interface {v1, v12, v8, v0}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_6
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_7

    :cond_3b
    const v1, 0x53b587b6

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    and-int/lit16 v1, v11, 0x380

    const/4 v2, 0x1

    const/16 v3, 0x100

    if-eq v1, v3, :cond_3c

    const/4 v2, 0x0

    :cond_3c
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_3d

    if-ne v3, v9, :cond_3e

    :cond_3d
    new-instance v3, Ld98/p5;

    const/4 v1, 0x5

    invoke-direct {v3, v12, v5, v1}, Ld98/p5;-><init>(Lp69/b;Lp58/f;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3e
    check-cast v3, Lp69/j;

    invoke-static {v8, v0, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_6

    :goto_7
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_7
    const v0, 0x53b55d0e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v11, 0x70

    const/4 v1, 0x1

    if-eq v0, v15, :cond_3f

    const/4 v1, 0x0

    :cond_3f
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_40

    if-ne v3, v9, :cond_41

    :cond_40
    new-instance v3, Lj20/b5;

    const/4 v0, 0x6

    invoke-direct {v3, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_41
    check-cast v3, Lp69/b;

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v12, v3, v5, v8, v0}, Li94/cs;->N(Lp69/b;Lp69/b;Lj26/d;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_8
    const v0, 0x53b54df7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v14, 0x12

    and-int/lit8 v0, v0, 0xe

    shr-int/lit8 v1, v11, 0x3

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    shl-int/lit8 v1, v11, 0x3

    and-int/lit16 v1, v1, 0x380

    or-int/2addr v0, v1

    invoke-static {v4, v12, v10, v8, v0}, Li94/ch;->D(Lj20/c7;Lp69/b;Lp69/g;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_9
    const v0, 0x53b53b19

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AppearanceScreen;

    iget-boolean v0, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AppearanceScreen;->B:Z

    shr-int/lit8 v1, v14, 0x12

    and-int/lit8 v1, v1, 0xe

    shr-int/lit8 v2, v11, 0x3

    and-int/lit8 v2, v2, 0x70

    or-int/2addr v1, v2

    invoke-static {v4, v12, v0, v8, v1}, Li93/b7;->D(Lj20/c7;Lp69/b;ZLh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_a
    const v0, 0x53b52e47

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v14, 0x1b

    and-int/lit8 v0, v0, 0xe

    shr-int/lit8 v1, v11, 0x3

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    invoke-static {v2, v12, v8, v0}, Lcom/anthropic/claude/settings/j;->Q(Ljava/util/List;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_b
    const v0, 0x22eed32c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v12, v3, v3, v8, v0}, Li93/m;->F(Lp69/b;Lj6/w;Lj28/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_c
    const v0, 0x22e80236

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const-class v0, Lg14/b;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg14/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v0, 0x22ebd104

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v11, 0x70

    const/4 v1, 0x1

    if-eq v0, v15, :cond_42

    const/4 v1, 0x0

    :cond_42
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v1, :cond_43

    if-ne v5, v9, :cond_44

    :cond_43
    new-instance v5, Lj20/b5;

    const/4 v0, 0x5

    invoke-direct {v5, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_44
    check-cast v5, Lp69/b;

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v9, v0, 0xe

    move-object v4, v12

    invoke-static/range {v4 .. v9}, Li90/l;->D(Lp69/b;Lp69/b;Lj6/w;Lj52/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_d
    const v0, 0x22e5b24e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v11, 0x70

    const/4 v1, 0x1

    if-eq v0, v15, :cond_45

    const/4 v1, 0x0

    :cond_45
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_46

    if-ne v3, v9, :cond_47

    :cond_46
    new-instance v3, Lj20/b5;

    const/4 v0, 0x4

    invoke-direct {v3, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_47
    check-cast v3, Lp69/b;

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    and-int/lit16 v1, v14, 0x380

    or-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v1, p12

    invoke-interface {v1, v12, v3, v8, v0}, Lp69/l;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_e
    const v0, 0x22e3d649

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v12, v8, v0}, Li93/p;->B8(Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_f
    const v0, 0x53b4b784

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v3, v12, v8, v0}, Li94/c2;->F(Lj6/w;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_10
    const v0, 0x22d36419

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v3, v11, 0x70

    const/4 v0, 0x1

    if-eq v3, v15, :cond_48

    const/4 v0, 0x0

    :cond_48
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_49

    if-ne v7, v9, :cond_4a

    :cond_49
    new-instance v7, Lj20/b5;

    const/4 v0, 0x1

    invoke-direct {v7, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4a
    check-cast v7, Lp69/b;

    sget-object v5, Lj20/c1;->JX:Lj20/c1;

    iget-object v0, v4, Lj20/c7;->K3:Lj20/bk;

    invoke-virtual {v0, v5}, Lj20/bk;->F(Lj20/c1;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v4, v0}, Lj20/c7;->P3(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v0

    sget-object v1, Lj20/c1;->JZ:Lj20/c1;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4e

    const v0, 0x22da3056

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x1

    if-eq v3, v15, :cond_4b

    const/4 v0, 0x0

    :cond_4b
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_4c

    if-ne v6, v9, :cond_4d

    :cond_4c
    new-instance v6, Lj20/b5;

    const/4 v0, 0x2

    invoke-direct {v6, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4d
    check-cast v6, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_8

    :cond_4e
    const v0, 0x22db1a68

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_8
    iget-object v0, v4, Lj20/c7;->K3:Lj20/bk;

    invoke-virtual {v0, v5}, Lj20/bk;->F(Lj20/c1;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v4, v0}, Lj20/c7;->P3(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v0

    sget-object v1, Lj20/c1;->K0:Lj20/c1;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_52

    const v0, 0x22dcd122

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x1

    if-eq v3, v15, :cond_4f

    const/4 v0, 0x0

    :cond_4f
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_50

    if-ne v3, v9, :cond_51

    :cond_50
    new-instance v3, Lj20/b5;

    const/4 v0, 0x3

    invoke-direct {v3, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_51
    check-cast v3, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_9

    :cond_52
    const v0, 0x22dd8e28

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v3, 0x0

    :goto_9
    iget-object v0, v4, Lj20/c7;->CK:Lf33/c49;

    if-eqz v0, :cond_53

    invoke-virtual/range {p16 .. p16}, Lj20/c7;->P1()Z

    move-result v0

    if-eqz v0, :cond_53

    const v0, 0x53b49cf0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Li90/l;->B1(Lh9/m;)Lj46/b4;

    move-result-object v17

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_a

    :cond_53
    const v0, 0x22df7e28

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_a
    iget-object v0, v4, Lj20/c7;->CK:Lf33/c49;

    if-eqz v0, :cond_54

    const v0, 0x53b4a947

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Li93/m;->BG(Lh9/m;)Lj46/bf;

    move-result-object v18

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_b

    :cond_54
    const v0, 0x22e0dae8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v18, 0x0

    :goto_b
    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    shr-int/lit8 v1, v11, 0x15

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    shl-int/lit8 v1, v14, 0x3

    and-int v2, v1, v22

    or-int/2addr v0, v2

    and-int v1, v1, v23

    or-int v20, v0, v1

    move-object v9, v12

    move-object/from16 v10, p8

    move-object v11, v7

    move-object/from16 v13, p13

    move/from16 v14, p14

    move-object v15, v6

    move-object/from16 v16, v3

    move-object/from16 v19, v8

    const/4 v12, 0x0

    const/16 v21, 0x8

    invoke-static/range {v9 .. v21}, Li93/h;->S(Lp69/b;Lp69/b;Lp69/b;Lj6/w;Lp69/k;ZLp69/b;Lp69/b;Lj46/b4;Lj46/bf;Lh9/m;II)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_11
    const v0, 0x22cf22fb

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lj20/c1;->K2:Lj20/c1;

    iget-object v1, v4, Lj20/c7;->K3:Lj20/bk;

    invoke-virtual {v1, v0}, Lj20/bk;->F(Lj20/c1;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v4, v0}, Lj20/c7;->P3(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v4

    and-int/lit8 v0, v11, 0x70

    const/4 v1, 0x1

    if-eq v0, v15, :cond_55

    const/4 v1, 0x0

    :cond_55
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_56

    if-ne v3, v9, :cond_57

    :cond_56
    new-instance v3, Lh39/t;

    const/16 v0, 0x11

    invoke-direct {v3, v10, v0}, Lh39/t;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_57
    check-cast v3, Lp69/g;

    shr-int/lit8 v0, v11, 0x3

    and-int/lit8 v0, v0, 0x70

    invoke-static {v4, v12, v3, v8, v0}, Li93/b3;->H(Ljava/util/ArrayList;Lp69/b;Lp69/g;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_12
    const v0, 0x22cb5544

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const-class v0, Li33/bl;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Li33/bl;

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_58

    if-ne v3, v9, :cond_59

    :cond_58
    new-instance v3, Li02/hn;

    const/16 v0, 0x16

    invoke-direct {v3, v4, v0}, Li02/hn;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_59
    check-cast v3, Lp69/j;

    sget-object v0, Li33/bl;->BF:Ljava/util/Set;

    invoke-static {v8, v4, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v12, v5, v8, v0}, Li93/x;->B4(Lp69/b;Lj55/p;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_13
    const v0, 0x22c3c003

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;

    iget-object v0, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;->B:Lj20/t;

    and-int/lit8 v3, v11, 0x70

    const/4 v4, 0x1

    if-eq v3, v15, :cond_5a

    const/4 v4, 0x0

    :cond_5a
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v4, :cond_5b

    if-ne v2, v9, :cond_5c

    :cond_5b
    new-instance v2, Li74/bh;

    const/16 v1, 0x1c

    invoke-direct {v2, v10, v1}, Li74/bh;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5c
    check-cast v2, Lp69/b;

    const/4 v4, 0x1

    if-eq v3, v15, :cond_5d

    const/4 v4, 0x0

    :cond_5d
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v4, :cond_5e

    if-ne v3, v9, :cond_5f

    :cond_5e
    new-instance v3, Li74/bh;

    const/16 v1, 0x1d

    invoke-direct {v3, v10, v1}, Li74/bh;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5f
    check-cast v3, Lp69/b;

    shr-int/lit8 v4, v11, 0x3

    and-int/lit8 v4, v4, 0x70

    shr-int/lit8 v5, v11, 0xf

    and-int v5, v5, v22

    or-int/2addr v4, v5

    const/high16 v1, 0x40000

    or-int/2addr v4, v1

    shl-int/lit8 v5, v14, 0xf

    and-int v6, v5, v23

    or-int/2addr v4, v6

    or-int v4, v4, v24

    const/high16 v1, 0x380000

    and-int/2addr v5, v1

    or-int v9, v4, v5

    move-object v1, v12

    move-object/from16 v4, p9

    move-object/from16 v5, p10

    move-object/from16 v6, p11

    invoke-static/range {v0 .. v9}, Lj49/gx;->J(Lj20/t;Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lj20/c3;Lj20/c0;Lj6/w;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_14
    const v0, 0x22c1c045

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v12, v3, v8, v0}, Li93/m;->H(Lp69/b;Lj43/g;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_15
    const v0, 0x22bee32b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$LicenseTextScreen;

    iget-object v3, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$LicenseTextScreen;->B:Ljava/lang/String;

    invoke-static {v8}, Li94/c2;->BM(Lh9/m;)Lj39/k;

    move-result-object v5

    shr-int/lit8 v0, v11, 0x3

    and-int/lit8 v9, v0, 0x70

    move-object v4, v12

    invoke-static/range {v3 .. v9}, Lj39/c;->C(Ljava/lang/String;Lp69/b;Lj39/k;Lj6/w;Lc68/b1;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_16
    const v0, 0x22ba9f44

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v11, 0x70

    const/4 v1, 0x1

    if-eq v0, v15, :cond_60

    const/4 v1, 0x0

    :cond_60
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_61

    if-ne v4, v9, :cond_62

    :cond_61
    new-instance v4, Lh39/t;

    const/16 v0, 0x10

    invoke-direct {v4, v10, v0}, Lh39/t;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_62
    check-cast v4, Lp69/g;

    invoke-static {v8}, Li94/c2;->BM(Lh9/m;)Lj39/k;

    move-result-object v5

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v9, v0, 0xe

    move-object v3, v12

    invoke-static/range {v3 .. v9}, Li94/bw;->K(Lp69/b;Lp69/g;Lj39/k;Lj6/w;Lc68/b1;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_17
    const v0, 0x22b8e3f1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v21, v0, 0xe

    move-object v9, v12

    move-object/from16 v20, v8

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x3ffe

    invoke-static/range {v9 .. v23}, Lj29/b1;->F(Lp69/b;Lj6/w;Ljava/lang/String;Lj29/l;Ljava/lang/String;Lp69/b;Lp69/b;ZLp69/l;Lc68/b1;Lj29/w;Lh9/m;III)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_18
    const v0, 0x22b65eff

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Li94/bw;->BK(Lh9/m;)Lj45/k;

    move-result-object v0

    shr-int/lit8 v1, v11, 0x3

    and-int/lit8 v1, v1, 0x70

    invoke-static {v0, v12, v3, v8, v1}, Li93/bm;->C(Lj45/k;Lp69/b;Lj6/w;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_19
    const v0, 0x22b1d919

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Li94/bw;->BK(Lh9/m;)Lj45/k;

    move-result-object v0

    iget-object v1, v0, Lj45/k;->CP:Lh9/b3;

    invoke-virtual {v1}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj45/h;

    iget-object v0, v0, Lj45/k;->CM:Lp92/k;

    and-int/lit16 v2, v11, 0x380

    invoke-static {v1, v0, v12, v8, v2}, Li93/c4;->D(Lj45/h;Lp92/p;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_1a
    const v0, 0x22accb17

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Li94/bw;->BK(Lh9/m;)Lj45/k;

    move-result-object v10

    iget-object v0, v10, Lj45/k;->CN:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj45/h;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_63

    if-ne v2, v9, :cond_64

    :cond_63
    new-instance v2, Lj20/b4;

    const/4 v0, 0x2

    invoke-direct {v2, v10, v0}, Lj20/b4;-><init>(Lj45/k;B)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_64
    check-cast v2, Lp69/g;

    shl-int/lit8 v0, v11, 0x3

    and-int/lit16 v9, v0, 0x1c00

    move-object v4, v12

    const/16 v10, 0x74

    invoke-static/range {v1 .. v10}, Li94/bt;->J(Lj45/h;Lp69/g;Lp69/g;Lp69/b;Lj6/w;Lp69/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_1b
    const v0, 0x22a0e367

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Li94/bw;->BK(Lh9/m;)Lj45/k;

    move-result-object v7

    invoke-static {v8}, Lj77/f7;->BT(Lh9/m;)Lj96/z;

    move-result-object v10

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x1

    if-nez v0, :cond_65

    if-ne v3, v9, :cond_66

    :cond_65
    new-instance v3, Le15/k;

    invoke-direct {v3, v10, v4}, Le15/k;-><init>(Lj96/z;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_66
    check-cast v3, Lp69/g;

    invoke-static {v10, v3, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    iget-object v0, v7, Lj45/k;->JX:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj45/h;

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_67

    if-ne v2, v9, :cond_68

    :cond_67
    new-instance v2, Lj20/b4;

    invoke-direct {v2, v7, v5}, Lj20/b4;-><init>(Lj45/k;B)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_68
    check-cast v2, Lp69/g;

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_69

    if-ne v3, v9, :cond_6a

    :cond_69
    new-instance v3, Lj20/b4;

    invoke-direct {v3, v7, v4}, Lj20/b4;-><init>(Lj45/k;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6a
    check-cast v3, Lp69/g;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_6b

    if-ne v7, v9, :cond_6c

    :cond_6b
    new-instance v7, Le15/k;

    const/4 v0, 0x2

    invoke-direct {v7, v10, v0}, Le15/k;-><init>(Lj96/z;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6c
    check-cast v7, Lp69/g;

    shl-int/lit8 v0, v11, 0x3

    and-int/lit16 v9, v0, 0x1c00

    move-object v4, v12

    const/16 v10, 0x30

    invoke-static/range {v1 .. v10}, Li94/bt;->J(Lj45/h;Lp69/g;Lp69/g;Lp69/b;Lj6/w;Lp69/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_1c
    const v0, 0x53b289f5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryNames;

    iget-object v3, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryNames;->B:Ld08/r;

    iget-object v4, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryNames;->C:Ljava/util/List;

    and-int/lit16 v9, v11, 0x380

    move-object v5, v12

    invoke-static/range {v3 .. v9}, Lf07/b3;->F(Ld08/r;Ljava/util/List;Lp69/b;Lj6/w;Lc68/b1;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_1d
    const v0, 0x229586f9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lf07/l;->BS(Lh9/m;)Lf53/c8;

    move-result-object v7

    invoke-static {v7, v8, v1}, Lcom/anthropic/claude/settings/d;->H(Lf53/c8;Lh9/m;I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetailById;

    iget-object v1, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetailById;->B:Ljava/lang/String;

    if-eqz p4, :cond_73

    and-int/lit8 v4, v11, 0x70

    const/4 v0, 0x1

    if-eq v4, v15, :cond_6d

    const/4 v0, 0x0

    :cond_6d
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_6e

    if-ne v3, v9, :cond_6f

    :cond_6e
    new-instance v3, Lh39/t;

    const/16 v0, 0xf

    invoke-direct {v3, v10, v0}, Lh39/t;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6f
    check-cast v3, Lp69/g;

    const/4 v0, 0x1

    if-eq v4, v15, :cond_70

    const/4 v0, 0x0

    :cond_70
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_71

    if-ne v4, v9, :cond_72

    :cond_71
    new-instance v4, Ld71/dm;

    const/16 v0, 0x12

    invoke-direct {v4, v10, v0}, Ld71/dm;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_72
    check-cast v4, Lp69/j;

    shl-int/lit8 v0, v11, 0x6

    and-int v0, v0, v22

    or-int v9, v0, v24

    move-object/from16 v2, p4

    move-object v5, v12

    invoke-static/range {v1 .. v9}, Lf53/bg;->M(Ljava/lang/String;Lf52/g;Lp69/g;Lp69/j;Lp69/b;Lj6/w;Lf53/c8;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :cond_73
    invoke-static/range {v19 .. v19}, Lp99/d;->B3(Ljava/lang/String;)V

    return-void

    :pswitch_1e
    const v0, 0x228beb51

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lf07/l;->BS(Lh9/m;)Lf53/c8;

    move-result-object v7

    invoke-static {v7, v8, v1}, Lcom/anthropic/claude/settings/d;->H(Lf53/c8;Lh9/m;I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetail;

    iget-object v1, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetail;->B:Ld08/x;

    if-eqz p4, :cond_7a

    and-int/lit8 v4, v11, 0x70

    const/4 v0, 0x1

    if-eq v4, v15, :cond_74

    const/4 v0, 0x0

    :cond_74
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_75

    if-ne v3, v9, :cond_76

    :cond_75
    new-instance v3, Lh39/t;

    const/16 v0, 0xe

    invoke-direct {v3, v10, v0}, Lh39/t;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_76
    check-cast v3, Lp69/g;

    const/4 v0, 0x1

    if-eq v4, v15, :cond_77

    const/4 v0, 0x0

    :cond_77
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_78

    if-ne v4, v9, :cond_79

    :cond_78
    new-instance v4, Ld71/dm;

    const/16 v0, 0x11

    invoke-direct {v4, v10, v0}, Ld71/dm;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_79
    check-cast v4, Lp69/j;

    shl-int/lit8 v0, v11, 0x6

    and-int v0, v0, v22

    or-int v9, v0, v24

    move-object/from16 v2, p4

    move-object v5, v12

    invoke-static/range {v1 .. v9}, Lf53/bg;->L(Ld08/x;Lf52/g;Lp69/g;Lp69/j;Lp69/b;Lj6/w;Lf53/c8;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :cond_7a
    invoke-static/range {v19 .. v19}, Lp99/d;->B3(Ljava/lang/String;)V

    return-void

    :pswitch_1f
    const v0, 0x2285bd97

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lf07/l;->BS(Lh9/m;)Lf53/c8;

    move-result-object v7

    invoke-static {v7, v8, v1}, Lcom/anthropic/claude/settings/d;->H(Lf53/c8;Lh9/m;I)V

    and-int/lit8 v0, v11, 0x70

    const/4 v1, 0x1

    if-eq v0, v15, :cond_7b

    const/4 v1, 0x0

    :cond_7b
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_7c

    if-ne v4, v9, :cond_7d

    :cond_7c
    new-instance v4, Lh39/t;

    const/16 v0, 0xd

    invoke-direct {v4, v10, v0}, Lh39/t;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7d
    check-cast v4, Lp69/g;

    shr-int/lit8 v0, v11, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/lit16 v9, v0, 0x1000

    move-object v5, v12

    invoke-static/range {v4 .. v9}, Lf07/t;->P(Lp69/g;Lp69/b;Lj6/w;Lf53/c8;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_20
    const v0, 0x22828ff6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectDirectoryEntryWebScreen;

    iget-object v0, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectDirectoryEntryWebScreen;->B:Lf51/f;

    if-eqz p4, :cond_7e

    and-int/lit16 v1, v11, 0x380

    move-object/from16 v2, p4

    invoke-static {v0, v2, v12, v8, v1}, Li93/p;->G(Lf51/f;Lf52/g;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :cond_7e
    invoke-static/range {v19 .. v19}, Lp99/d;->B3(Ljava/lang/String;)V

    return-void

    :pswitch_21
    const v0, 0x227ede19

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;

    iget-object v4, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;->B:Lf52/b8;

    iget-object v5, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;->JX:Ljava/lang/String;

    if-eqz p4, :cond_7f

    shl-int/lit8 v0, v11, 0x3

    and-int/lit16 v9, v0, 0x1c00

    move-object/from16 v6, p4

    move-object v7, v12

    invoke-static/range {v4 .. v9}, Li93/p;->B(Lf52/b8;Ljava/lang/String;Lf52/g;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :cond_7f
    invoke-static/range {v19 .. v19}, Lp99/d;->B3(Ljava/lang/String;)V

    return-void

    :pswitch_22
    const v0, 0x2270b48d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Li94/bw;->BK(Lh9/m;)Lj45/k;

    move-result-object v0

    if-eqz p4, :cond_8a

    invoke-virtual {v0}, Lj45/k;->NZ()Z

    move-result v1

    if-eqz v1, :cond_80

    const v1, 0x53b16c08

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    new-instance v1, Lj20/b3;

    invoke-direct {v1, v0, v10, v3}, Lj20/b3;-><init>(Lj45/k;Lp69/g;B)V

    const v0, -0x1c44621f

    invoke-static {v0, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_c

    :cond_80
    const v0, 0x227d6828

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_c
    and-int/lit8 v5, v11, 0x70

    const/4 v0, 0x1

    if-eq v5, v15, :cond_81

    const/4 v0, 0x0

    :cond_81
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_82

    if-ne v3, v9, :cond_83

    :cond_82
    new-instance v3, Lcom/anthropic/claude/settings/b;

    invoke-direct {v3, v10}, Lcom/anthropic/claude/settings/b;-><init>(Lp69/g;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_83
    check-cast v3, Lp69/g;

    const/4 v0, 0x1

    if-eq v5, v15, :cond_84

    const/4 v0, 0x0

    :cond_84
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_85

    if-ne v4, v9, :cond_86

    :cond_85
    new-instance v4, Li74/bh;

    const/16 v0, 0x1a

    invoke-direct {v4, v10, v0}, Li74/bh;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_86
    check-cast v4, Lp69/b;

    const/4 v0, 0x1

    if-eq v5, v15, :cond_87

    const/4 v0, 0x0

    :cond_87
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_88

    if-ne v12, v9, :cond_89

    :cond_88
    new-instance v12, Li74/bh;

    const/16 v0, 0x1b

    invoke-direct {v12, v10, v0}, Li74/bh;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_89
    check-cast v12, Lp69/b;

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v19, v0, 0xe

    or-int v19, v19, v21

    move-object/from16 v9, p2

    move-object v10, v3

    move-object v11, v4

    move-object/from16 v13, p4

    const/4 v14, 0x0

    const/4 v15, 0x1

    invoke-static/range {v9 .. v19}, Li93/h;->D(Lp69/b;Lp69/g;Lp69/b;Lp69/b;Lf52/g;Lj6/w;ZLp69/k;Lp69/k;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :cond_8a
    invoke-static/range {v19 .. v19}, Lp99/d;->B3(Ljava/lang/String;)V

    return-void

    :pswitch_23
    const v0, 0x226ba365

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFileDetailScreen;

    iget-object v1, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFileDetailScreen;->B:Ljava/lang/String;

    and-int/lit8 v0, v11, 0x70

    const/4 v2, 0x1

    if-eq v0, v15, :cond_8b

    const/4 v2, 0x0

    :cond_8b
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_8c

    if-ne v4, v9, :cond_8d

    :cond_8c
    new-instance v4, Lh39/t;

    const/16 v0, 0xc

    invoke-direct {v4, v10, v0}, Lh39/t;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8d
    check-cast v4, Lp69/g;

    shr-int/lit8 v0, v11, 0x3

    and-int/lit8 v9, v0, 0x70

    and-int/lit16 v0, v11, 0x380

    or-int/2addr v9, v0

    move-object v2, v12

    move-object v3, v12

    const/16 v10, 0x70

    invoke-static/range {v1 .. v10}, Li93/p;->T(Ljava/lang/String;Lp69/b;Lp69/b;Lp69/g;Lj6/w;Lj25/bz;Lc68/b1;Lh9/m;II)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_24
    const v0, 0x2266a1fb

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;

    iget-object v1, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;->B:Lc70/pf;

    iget-object v2, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;->JX:Ljava/lang/String;

    and-int/lit8 v0, v11, 0x70

    const/4 v3, 0x1

    if-eq v0, v15, :cond_8e

    const/4 v3, 0x0

    :cond_8e
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_8f

    if-ne v4, v9, :cond_90

    :cond_8f
    new-instance v4, Lh39/t;

    const/16 v0, 0xb

    invoke-direct {v4, v10, v0}, Lh39/t;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_90
    check-cast v4, Lp69/g;

    and-int/lit16 v9, v11, 0x380

    move-object v3, v12

    const/16 v10, 0x70

    invoke-static/range {v1 .. v10}, Lj25/cr;->D(Lc70/pf;Ljava/lang/String;Lp69/b;Lp69/g;Lj6/w;Lj25/cq;Lc68/b1;Lh9/m;II)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_25
    const v0, 0x225a1674

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lj24/bh;->P(Lh9/m;)Z

    move-result v0

    if-eqz v0, :cond_91

    const v0, 0x225c132b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lj24/d3;->BW(Lh9/m;)Li97/ph;

    move-result-object v6

    invoke-static {v8}, Lj24/d3;->BT(Lh9/m;)Li97/l4;

    move-result-object v7

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v9, v0, 0xe

    move-object v3, v12

    const/4 v4, 0x0

    invoke-static/range {v3 .. v9}, Lj24/bh;->H(Lp69/b;Lj6/w;Li97/mb;Li97/ph;Li97/l4;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_d

    :cond_91
    const v0, 0x225fab7b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lj24/d3;->BW(Lh9/m;)Li97/ph;

    move-result-object v12

    invoke-static {v8}, Lj24/d3;->BT(Lh9/m;)Li97/l4;

    move-result-object v14

    invoke-static {v8}, Lj24/d3;->BX(Lh9/m;)Li97/wb;

    move-result-object v15

    invoke-static {v8}, Li93/p;->BR(Lh9/m;)Li97/gf;

    move-result-object v16

    invoke-static {v8}, Lj24/d3;->BV(Lh9/m;)Li97/nh;

    move-result-object v17

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v19, v0, 0xe

    move-object/from16 v9, p2

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v9 .. v19}, Lj24/d3;->B8(Lp69/b;Lj6/w;Li97/q7;Li97/ph;ILi97/l4;Li97/wb;Li97/gf;Li97/nh;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_d
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_26
    const v0, 0x22539a9f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lj24/d3;->BW(Lh9/m;)Li97/ph;

    move-result-object v12

    invoke-static {v8}, Lj24/d3;->BT(Lh9/m;)Li97/l4;

    move-result-object v14

    invoke-static {v8}, Lj24/d3;->BX(Lh9/m;)Li97/wb;

    move-result-object v15

    invoke-static {v8}, Li93/p;->BR(Lh9/m;)Li97/gf;

    move-result-object v16

    invoke-static {v8}, Lj24/d3;->BV(Lh9/m;)Li97/nh;

    move-result-object v17

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v19, v0, 0xe

    move-object/from16 v9, p2

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v9 .. v19}, Lj24/d3;->B8(Lp69/b;Lj6/w;Li97/q7;Li97/ph;ILi97/l4;Li97/wb;Li97/gf;Li97/nh;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_27
    const v0, 0x2251a94a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v3, v12, v8, v0}, Lj24/q;->C(Lj6/w;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_28
    const v0, 0x224bde9e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v4, v11, 0x70

    const/4 v0, 0x1

    if-eq v4, v15, :cond_92

    const/4 v0, 0x0

    :cond_92
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_93

    if-ne v2, v9, :cond_94

    :cond_93
    new-instance v2, Lj20/b5;

    const/16 v0, 0xc

    invoke-direct {v2, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_94
    check-cast v2, Lp69/b;

    const/4 v0, 0x1

    if-eq v4, v15, :cond_95

    const/4 v0, 0x0

    :cond_95
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_96

    if-ne v4, v9, :cond_97

    :cond_96
    new-instance v4, Li74/bh;

    const/16 v0, 0x19

    invoke-direct {v4, v10, v0}, Li74/bh;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_97
    check-cast v4, Lp69/b;

    invoke-virtual/range {p16 .. p16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static/range {p19 .. p19}, Lj20/c7;->NZ(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v7

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v9, v0, 0xe

    move-object v1, v12

    invoke-static/range {v1 .. v9}, Li94/c2;->G(Lp69/b;Lp69/b;Lj24/t;Lp69/b;Lj6/w;Lj24/d;Ljava/util/List;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_29
    const v0, 0x2248106b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit16 v0, v11, 0x1c00

    const/4 v1, 0x1

    const/16 v2, 0x800

    if-eq v0, v2, :cond_98

    const/4 v1, 0x0

    :cond_98
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_99

    if-ne v4, v9, :cond_9a

    :cond_99
    new-instance v4, Lj20/b5;

    move-object/from16 v0, p3

    const/16 v1, 0xb

    invoke-direct {v4, v0, v1}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9a
    check-cast v4, Lp69/b;

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v9, v0, 0xe

    move-object v3, v12

    invoke-static/range {v3 .. v9}, Lj23/b3;->M(Lp69/b;Lp69/b;Lj6/w;Lc68/b1;Lj23/m;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_2a
    const v0, 0x223f410c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;

    iget-boolean v1, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;->B:Z

    iget-boolean v2, v0, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;->C:Z

    iget-object v0, v4, Lj20/c7;->CK:Lf33/c49;

    if-eqz v0, :cond_9b

    const v0, 0x53af8d8e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x6

    invoke-static {v3, v8, v4, v0}, Li94/b;->B3(ZLh9/m;II)Lj25/f7;

    move-result-object v3

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_e

    :cond_9b
    const v0, 0x224311e8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_e
    and-int/lit8 v0, v11, 0x70

    const/4 v5, 0x1

    if-eq v0, v15, :cond_9c

    const/4 v5, 0x0

    :cond_9c
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_9d

    if-ne v6, v9, :cond_9e

    :cond_9d
    new-instance v6, Lj20/b5;

    const/16 v0, 0xa

    invoke-direct {v6, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9e
    check-cast v6, Lp69/b;

    shl-int/lit8 v0, v11, 0x3

    and-int/lit16 v0, v0, 0x1c00

    or-int/lit16 v9, v0, 0x200

    shr-int/lit8 v0, v11, 0x9

    and-int v0, v0, v22

    or-int/2addr v9, v0

    move-object v4, v12

    move-object/from16 v5, p7

    invoke-static/range {v1 .. v9}, Li93/b5;->BF(ZZLj25/f7;Lp69/b;Lp69/j;Lp69/b;Lj47/b8;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_11

    :pswitch_2b
    const v0, 0x2231e464

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ll01/bd;

    invoke-static {v8}, Lj24/bh;->P(Lh9/m;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_a2

    const v0, 0x223663a1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v11, 0x70

    const/4 v1, 0x1

    if-eq v0, v15, :cond_9f

    const/4 v1, 0x0

    :cond_9f
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v1, :cond_a0

    if-ne v13, v9, :cond_a1

    :cond_a0
    new-instance v13, Lj20/b5;

    invoke-direct {v13, v10, v3}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a1
    check-cast v13, Lp69/b;

    :goto_f
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_10

    :cond_a2
    const v0, 0x22372468

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_f

    :goto_10
    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_a3

    if-ne v5, v9, :cond_a4

    :cond_a3
    new-instance v4, Lj20/b6;

    invoke-direct {v4, v12, v3}, Lj20/b6;-><init>(Ll01/bd;B)V

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/4 v1, 0x0

    const/16 v5, 0x1f

    invoke-static/range {v0 .. v5}, Lk56/cr;->CC(Lj6/w;Lp69/b;Lp69/g;Lp69/g;Lp69/g;I)Lj6/w;

    move-result-object v0

    new-instance v1, Lj20/b6;

    const/4 v2, 0x1

    invoke-direct {v1, v12, v2}, Lj20/b6;-><init>(Ll01/bd;B)V

    invoke-static {v0, v1}, Lk1/d;->N(Lj6/w;Lp69/g;)Lj6/w;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a4
    check-cast v5, Lj6/w;

    and-int/lit8 v3, v11, 0x70

    const/4 v0, 0x1

    if-eq v3, v15, :cond_a5

    const/4 v0, 0x0

    :cond_a5
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_a6

    if-ne v2, v9, :cond_a7

    :cond_a6
    new-instance v2, Lj20/b5;

    const/16 v0, 0x8

    invoke-direct {v2, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a7
    check-cast v2, Lp69/b;

    const/4 v0, 0x1

    if-eq v3, v15, :cond_a8

    const/4 v0, 0x0

    :cond_a8
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_a9

    if-ne v3, v9, :cond_aa

    :cond_a9
    new-instance v3, Lj20/b5;

    const/16 v0, 0x9

    invoke-direct {v3, v10, v0}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_aa
    check-cast v3, Lp69/b;

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v9, v0, 0xe

    shr-int/lit8 v0, v14, 0xc

    and-int/lit16 v0, v0, 0x1c00

    or-int/2addr v9, v0

    move-object/from16 v1, p2

    move-object/from16 v4, p17

    move-object v6, v13

    invoke-static/range {v1 .. v9}, Li93/c4;->P(Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lj6/w;Lp69/b;Lj47/b8;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_11

    :pswitch_2c
    const v0, 0x53aefd99

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_11

    :cond_ab
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_11
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_ac

    new-instance v25, Lj20/b2;

    move/from16 p21, p22

    const/16 p22, 0x1

    invoke-direct/range {v25 .. v48}, Lj20/b2;-><init>(Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Lp69/b;Lp69/g;Lf52/g;Lp69/g;Lp69/g;Lp69/j;Lp69/b;Lp69/g;Lj20/c3;Lj20/c0;Lp69/l;Lp69/k;ZLp69/k;Lj20/c7;Lp69/b;ZLjava/util/List;IIB)V

    move-object/from16 v1, v25

    invoke-virtual {v0, v1}, Lh9/ct;->J(Lp69/j;)V

    :cond_ac
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final G(ZLi9/d;Lh9/m;I)V
    .locals 4

    check-cast p2, Lh9/bf;

    const v0, -0x7728936a

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p3, 0x6

    move v3, p3

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int/2addr v3, p3

    :cond_1
    and-int/lit8 v0, p3, 0x30

    if-nez v0, :cond_3

    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    and-int/lit8 v0, v3, 0x13

    const/4 v1, 0x0

    const/16 v2, 0x12

    if-eq v0, v2, :cond_4

    const/4 v1, 0x1

    :cond_4
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {p2, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v3, Lg82/c4;->B:Lh9/b7;

    if-eqz p0, :cond_5

    const v0, 0x65277771

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x1

    :goto_0
    const/4 v1, 0x0

    invoke-virtual {p2, v1}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_5
    const v0, -0x4f5149c3

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p2, v3}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_0

    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v3, v0}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    new-instance v1, Ld48/c3;

    const/16 v2, 0xd

    invoke-direct {v1, p0, p1, v2}, Ld48/c3;-><init>(ZLi9/d;B)V

    const v2, -0x7088402a

    invoke-static {v2, v1, p2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x38

    invoke-static {v0, v1, p2, v2}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_2

    :cond_6
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v1, Ld54/fz;

    const/16 v2, 0xf

    invoke-direct {v1, p0, p1, p3, v2}, Ld54/fz;-><init>(ZLi9/d;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method

.method public static final H(Lf53/c8;Lh9/m;I)V
    .locals 6

    check-cast p1, Lh9/bf;

    const v0, 0x175ba81e

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move v3, p2

    if-nez v0, :cond_2

    and-int/lit8 v0, p2, 0x8

    if-nez v0, :cond_0

    invoke-virtual {p1, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/4 v3, 0x2

    if-eqz v0, :cond_1

    const/4 v3, 0x4

    :cond_1
    or-int/2addr v3, p2

    :cond_2
    and-int/lit8 v0, v3, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_3

    const/4 v1, 0x1

    :cond_3
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {p1, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_8

    const-class v0, Lk12/v;

    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lk12/v;

    invoke-virtual {p1, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    and-int/lit8 v0, v3, 0xe

    const/4 v1, 0x4

    if-eq v0, v1, :cond_4

    and-int/lit8 v0, v3, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    or-int/2addr v1, v5

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_6

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_7

    :cond_6
    new-instance v3, Li79/bm;

    const/16 v0, 0x18

    invoke-direct {v3, v4, p0, v0}, Li79/bm;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v3, Lp69/g;

    const/4 v0, 0x0

    invoke-static {v0, v3, p1, v0, v2}, Ll01/m;->F(Ll56/d;Lp69/g;Lh9/m;II)V

    goto :goto_1

    :cond_8
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_9

    new-instance v1, Lf53/c9;

    invoke-direct {v1, p0, p2, v2}, Lf53/c9;-><init>(Lf53/c8;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_9
    return-void
.end method

.method public static final J(Lh2/bs;)Ll05/c;
    .locals 2

    iget v0, p0, Lh2/bs;->B:I

    const/4 v1, 0x1

    if-le v0, v1, :cond_0

    sget-object v0, Ll05/c;->CG:Ll05/c;

    return-object v0

    :cond_0
    sget-object v0, Ll05/c;->CF:Ll05/c;

    return-object v0
.end method
