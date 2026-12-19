.class public abstract Lcom/anthropic/claude/code/remote/bottomsheet/v;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;Lf33/v6;Lh14/h3;Lf16/bz9;Lf34/nj;Lcom/anthropic/claude/code/remote/stores/b;Le6/b8;Lp69/b;Lp69/j;Lf19/g3;Lh9/m;II)Lh14/d9;
    .locals 45

    move-object/from16 v8, p10

    move-object/from16 v10, p0

    sget-object v28, Lj6/s;->CF:Lj6/s;

    sget-object v3, Lp51/b2;->B:Lp51/b2;

    sget-object v11, Lh9/l;->B:Lh9/bs;

    move/from16 v4, p12

    and-int/lit16 v0, v4, 0x100

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    new-instance v0, Lf19/g;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, Lf19/g;-><init>(B)V

    invoke-static {v8, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p8

    check-cast p8, Lp69/j;

    :cond_0
    and-int/lit16 v0, v4, 0x200

    if-eqz v0, :cond_1

    const/16 p9, 0x0

    :cond_1
    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$Closed;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$Closed;

    invoke-virtual {v10, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v5, 0x0

    if-eqz v0, :cond_2

    check-cast v8, Lh9/bf;

    const v0, -0x78881448

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    return-object v2

    :cond_2
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$RepositorySelection;

    move-object/from16 v7, p6

    move-object/from16 v9, p1

    move-object/from16 v22, p6

    const/high16 v6, 0x100000

    const/4 v12, 0x0

    const/4 v13, 0x4

    const/16 v14, 0x20

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/high16 v18, 0x180000

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x1

    const/high16 v25, 0x380000

    if-eqz v0, :cond_e

    check-cast v8, Lh9/bf;

    const v0, -0x7885b2ef

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int v0, p11, v25

    xor-int v0, v0, v18

    const/4 v1, 0x1

    if-le v0, v6, :cond_3

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    and-int v0, p11, v18

    if-eq v0, v6, :cond_4

    const/4 v1, 0x0

    :cond_4
    new-instance v0, Ld98/z7;

    const/4 v4, 0x2

    invoke-direct {v0, v7, v4}, Ld98/z7;-><init>(Le6/b8;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v3, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_5

    iget-object v0, v9, Lf33/v6;->B0:Lf33/ts;

    invoke-virtual {v0}, Lf33/ts;->Q()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    and-int/lit8 v0, p11, 0x70

    xor-int/lit8 v3, v0, 0x30

    const/4 v1, 0x1

    if-le v3, v14, :cond_6

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_6
    and-int/lit8 v0, p11, 0x30

    if-eq v0, v14, :cond_7

    const/4 v1, 0x0

    :cond_7
    new-instance v0, Lf16/br7;

    invoke-direct {v0, v9, v4}, Lf16/br7;-><init>(Lf33/v6;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    const/4 v6, 0x1

    if-le v3, v14, :cond_8

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    :cond_8
    and-int/lit8 v0, p11, 0x30

    if-eq v0, v14, :cond_9

    const/4 v6, 0x0

    :cond_9
    and-int/lit8 v0, p11, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    if-le v0, v13, :cond_a

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    :cond_a
    and-int/lit8 v0, p11, 0x6

    if-eq v0, v13, :cond_b

    const/4 v1, 0x0

    :cond_b
    or-int/2addr v1, v6

    new-instance v0, Le71/ck;

    const/16 v3, 0xf

    invoke-direct {v0, v9, v10, v5, v3}, Le71/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v4, v0, v8, v2}, Lf07/bv;->M(Lp69/b;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v11, :cond_c

    new-instance v3, Lf19/gk;

    invoke-direct {v3}, Lf19/gk;-><init>()V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v3, Lf19/gk;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_d

    iget-object v0, v9, Lf33/v6;->L:Lf16/fz;

    iget-object v0, v0, Lf16/fz;->B:Lg21/k;

    sget-object v1, Lf16/cw;->C:Lf16/cw;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf16/cw;->F7()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p9

    invoke-static {v8}, Lk51/c0;->K(Lh9/m;)Lk51/bz;

    move-result-object p8

    const v0, 0x7f140eff

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v4

    new-instance v13, Lg82/s;

    iget-object v0, v9, Lf33/v6;->B0:Lf33/ts;

    invoke-virtual {v0}, Lf33/ts;->R()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v1, v0, v8}, Lf08/b;->CD(Lf34/nj;ILh9/m;)Ljava/lang/String;

    move-result-object v0

    new-array v1, v2, [Lk51/bz;

    move-object/from16 v5, p8

    move-object/from16 v9, v28

    const/4 v6, 0x6

    invoke-static {v9, v5, v1, v8, v6}, Lk51/c0;->D(Lj6/w;Lk51/bz;[Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v1

    const/16 v5, 0xc

    invoke-direct {v13, v5, v2, v1, v0}, Lg82/s;-><init>(ILi9/d;Lj6/w;Ljava/lang/String;)V

    new-instance v9, Lh14/d9;

    new-instance v0, Lf19/ft;

    invoke-direct {v0, v3, v7, v2}, Lf19/ft;-><init>(Lf19/gk;Le6/b8;B)V

    const v1, -0x399d0a3

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v23

    new-instance p0, Ld72/bb;

    move-object/from16 p5, p4

    move-object/from16 p4, p3

    move-object/from16 p3, v10

    move-object/from16 p7, v3

    const/16 p10, 0x8

    invoke-direct/range {p0 .. p10}, Ld72/bb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    move-object/from16 v0, p0

    const v1, 0x2fb8c067

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v25

    move-object v10, v4

    const/4 v11, 0x0

    const/4 v14, 0x0

    const/16 v18, 0x1

    const v26, 0xbe76

    invoke-direct/range {v9 .. v26}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    return-object v9

    :cond_e
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryPicker;

    const/4 v4, 0x3

    if-eqz v0, :cond_1e

    check-cast v8, Lh9/bf;

    const v0, -0x7856e03a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryPicker;

    invoke-interface {v10}, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryPicker;->D5()Lf33/z1;

    move-result-object v12

    and-int v0, p11, v25

    xor-int v0, v0, v18

    const/4 v1, 0x1

    if-le v0, v6, :cond_f

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    :cond_f
    and-int v0, p11, v18

    if-eq v0, v6, :cond_10

    const/4 v1, 0x0

    :cond_10
    new-instance v0, Ld98/z7;

    invoke-direct {v0, v7, v4}, Ld98/z7;-><init>(Le6/b8;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v3, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    const/4 v10, 0x1

    if-ne v0, v11, :cond_13

    invoke-static {}, Lj4/k;->B()Lj4/l;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_11

    invoke-virtual {v3}, Lj4/l;->G()Lp69/g;

    move-result-object v4

    :cond_11
    invoke-static {v3}, Lj4/k;->C(Lj4/l;)Lj4/l;

    move-result-object v6

    :try_start_0
    iget-object v0, v9, Lf33/v6;->B4:Ld89/fb;

    iget-object v5, v0, Ld89/fb;->CF:Ljava/lang/Object;

    check-cast v5, Lf34/nj;

    invoke-virtual {v5}, Lf34/nj;->L()Z

    move-result v0

    if-nez v0, :cond_12

    invoke-virtual {v5}, Lf34/nj;->K()Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_12

    iget-object v0, v9, Lf33/v6;->B:Lp90/b8;

    new-instance v1, Lf16/br9;

    const/4 v5, 0x5

    invoke-direct {v1, v9, v5}, Lf16/br9;-><init>(Lf33/v6;B)V

    invoke-static {v0, v2, v13, v1, v10}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_12
    invoke-static {v3, v6, v4}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    iget-object v0, v9, Lf33/v6;->B0:Lf33/ts;

    invoke-virtual {v0}, Lf33/ts;->Q()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v3, v6, v4}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    throw v0

    :cond_13
    :goto_0
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    and-int/lit8 v0, p11, 0x70

    xor-int/lit8 v4, v0, 0x30

    const/4 v1, 0x1

    if-le v4, v14, :cond_14

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    :cond_14
    and-int/lit8 v0, p11, 0x30

    if-eq v0, v14, :cond_15

    const/4 v1, 0x0

    :cond_15
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_16

    if-ne v3, v11, :cond_17

    :cond_16
    new-instance v3, Lf16/br7;

    invoke-direct {v3, v9, v13}, Lf16/br7;-><init>(Lf33/v6;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_17
    check-cast v3, Lp69/b;

    const/4 v1, 0x1

    if-le v4, v14, :cond_18

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    :cond_18
    and-int/lit8 v0, p11, 0x30

    if-eq v0, v14, :cond_19

    const/4 v1, 0x0

    :cond_19
    invoke-virtual {v12}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_1a

    if-ne v4, v11, :cond_1b

    :cond_1a
    new-instance v4, Le71/ck;

    const/16 v0, 0x10

    invoke-direct {v4, v9, v12, v5, v0}, Le71/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1b
    check-cast v4, Lp69/b;

    invoke-static {v3, v4, v8, v2}, Lf07/bv;->M(Lp69/b;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v11, :cond_1c

    new-instance v3, Lf19/gk;

    invoke-direct {v3}, Lf19/gk;-><init>()V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1c
    check-cast v3, Lf19/gk;

    invoke-static {v8}, Lk51/c0;->K(Lh9/m;)Lk51/bz;

    move-result-object v19

    const v0, 0x7f140891

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v6

    new-instance v5, Lg82/s;

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v0

    new-array v1, v2, [Lk51/bz;

    move-object/from16 v4, v19

    move-object/from16 v11, v28

    const/4 v9, 0x6

    invoke-static {v11, v4, v1, v8, v9}, Lk51/c0;->D(Lj6/w;Lk51/bz;[Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v1

    const/16 v4, 0xc

    invoke-direct {v5, v4, v2, v1, v0}, Lg82/s;-><init>(ILi9/d;Lj6/w;Ljava/lang/String;)V

    new-instance v9, Lh14/d9;

    sget-object v4, Lf04/f0;->B:Li9/d;

    if-nez v4, :cond_1d

    new-instance v0, Lf19/g;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, Lf19/g;-><init>(B)V

    new-instance v4, Li9/d;

    const v1, -0x7d69eddc

    invoke-direct {v4, v1, v0, v2}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v4, Lf04/f0;->B:Li9/d;

    :cond_1d
    new-instance v0, Lf19/ft;

    invoke-direct {v0, v3, v7, v10}, Lf19/ft;-><init>(Lf19/gk;Le6/b8;B)V

    const v1, 0x45745c5e

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v23

    new-instance v10, Ld51/cf;

    move-object/from16 v11, p1

    move-object/from16 v13, p3

    move-object/from16 v14, p4

    move-object/from16 v15, p8

    move-object/from16 v16, p2

    move-object/from16 v17, p6

    move-object/from16 v18, v3

    const/16 v20, 0xc

    invoke-direct/range {v10 .. v20}, Ld51/cf;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v0, 0x78c6ed68

    invoke-static {v0, v10, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v25

    move-object v10, v6

    move-object v13, v5

    move-object v14, v4

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x1

    const/16 v19, 0x0

    const/16 v20, 0x0

    const v26, 0xbe66

    invoke-direct/range {v9 .. v26}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    return-object v9

    :cond_1e
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EnvironmentSelection;

    move-object/from16 v3, p5

    move/from16 v13, p11

    const/16 v7, 0x100

    const/16 v18, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const v34, 0x3fa66666    # 1.3f

    if-eqz v0, :cond_37

    check-cast v8, Lh9/bf;

    const v0, -0x781f69fc

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_1f

    iget-object v0, v9, Lf33/v6;->L:Lf16/fz;

    iget-object v0, v0, Lf16/fz;->B:Lg21/k;

    sget-object v1, Lf16/cw;->C:Lf16/cw;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf16/cw;->BM()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1f
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    const/16 p0, 0x0

    if-eqz p4, :cond_20

    iget-object v0, v9, Lf33/v6;->B7:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lf33/ws;

    :cond_20
    invoke-static {v8}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_21

    if-ne v2, v11, :cond_22

    :cond_21
    const-class v1, Lf19/dp;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v5}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_36

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_22
    if-nez v2, :cond_35

    iget-object v0, v9, Lf33/v6;->L:Lf16/fz;

    invoke-virtual {v0}, Lf16/fz;->BC()Z

    move-result v0

    move-object/from16 v1, p0

    invoke-static {v3, v0, v1}, Lf19/fg;->B0(Lcom/anthropic/claude/code/remote/stores/b;ZLf33/ws;)I

    move-result v38

    invoke-static {v5, v5, v8, v5, v4}, Le6/bc_;->B(IILh9/m;II)Le6/b8;

    move-result-object v26

    move-object v3, v8

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x3

    invoke-static/range {v0 .. v5}, Lg3/l;->L(Ljava/lang/String;JLh9/m;II)Lg3/w;

    move-result-object v40

    invoke-static {v8}, Lk51/c0;->K(Lh9/m;)Lk51/bz;

    move-result-object p6

    sget-object v0, Lj93/br;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    const/high16 v0, 0x70000000

    and-int/2addr v0, v13

    const/high16 v1, 0x30000000

    xor-int/2addr v0, v1

    const/4 v3, 0x1

    const/high16 v4, 0x20000000

    if-le v0, v4, :cond_23

    move-object/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_24

    :cond_23
    and-int v0, p11, v1

    if-eq v0, v4, :cond_24

    const/4 v3, 0x0

    :cond_24
    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v3, v0

    and-int/lit16 v0, v13, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/4 v1, 0x1

    if-le v0, v7, :cond_25

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_26

    :cond_25
    and-int/lit16 v0, v13, 0x180

    if-eq v0, v7, :cond_26

    const/4 v1, 0x0

    :cond_26
    or-int/2addr v3, v1

    and-int/lit8 v0, p11, 0xe

    xor-int/lit8 v6, v0, 0x6

    const/4 v1, 0x1

    const/4 v13, 0x4

    if-le v6, v13, :cond_27

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_28

    :cond_27
    and-int/lit8 v0, p11, 0x6

    if-eq v0, v13, :cond_28

    const/4 v1, 0x0

    :cond_28
    or-int/2addr v3, v1

    const/high16 v0, 0x1c00000

    and-int v0, v0, p11

    const/high16 v4, 0xc00000

    xor-int/2addr v0, v4

    const/4 v1, 0x1

    const/high16 v5, 0x800000

    if-le v0, v5, :cond_29

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2a

    :cond_29
    and-int v0, p11, v4

    if-eq v0, v5, :cond_2a

    const/4 v1, 0x0

    :cond_2a
    or-int v7, v3, v1

    new-instance v0, Lf19/fv;

    move-object/from16 v1, p9

    move-object/from16 v3, p2

    move-object v4, v10

    move-object/from16 v5, p7

    invoke-direct/range {v0 .. v5}, Lf19/fv;-><init>(Lf19/g3;Lp69/b;Lh14/h3;Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;Lp69/b;)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v39

    check-cast v39, Lp69/b;

    invoke-virtual/range {p5 .. p5}, Lcom/anthropic/claude/code/remote/stores/b;->BH()Z

    move-result v0

    if-nez v0, :cond_2b

    const/16 v39, 0x0

    :cond_2b
    new-instance v0, Lf19/ct;

    const/16 v11, 0xc

    invoke-direct {v0, v11}, Lf19/ct;-><init>(B)V

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    const-class v0, Lf19/g2;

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

    move-result-object v3

    check-cast v3, Lf19/g2;

    and-int/lit8 v0, p11, 0x70

    xor-int/lit8 v4, v0, 0x30

    const/4 v1, 0x1

    if-le v4, v14, :cond_2c

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2d

    :cond_2c
    and-int/lit8 v0, p11, 0x30

    if-eq v0, v14, :cond_2d

    const/4 v1, 0x0

    :cond_2d
    new-instance v0, Lf16/br7;

    const/16 v2, 0x9

    invoke-direct {v0, v9, v2}, Lf16/br7;-><init>(Lf33/v6;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v7

    const/4 v1, 0x1

    if-le v4, v14, :cond_2e

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2f

    :cond_2e
    and-int/lit8 v0, p11, 0x30

    if-eq v0, v14, :cond_2f

    const/4 v1, 0x0

    :cond_2f
    or-int/2addr v7, v1

    const/4 v1, 0x1

    if-le v6, v13, :cond_30

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_31

    :cond_30
    and-int/lit8 v0, p11, 0x6

    if-eq v0, v13, :cond_31

    const/4 v1, 0x0

    :cond_31
    or-int/2addr v1, v7

    new-instance v0, Lf16/df4;

    const/16 v2, 0x17

    invoke-direct {v0, v3, v9, v10, v2}, Lf16/df4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    shr-int/lit8 v1, p11, 0xf

    and-int/lit8 v1, v1, 0xe

    move-object/from16 v2, p5

    invoke-static {v2, v5, v0, v8, v1}, Lf19/fg;->L(Lcom/anthropic/claude/code/remote/stores/b;Lp69/b;Lp69/b;Lh9/m;I)V

    const v0, 0x7f1407ca

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v4

    const v0, 0x7f140dd6

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v41

    const v0, 0x7f1405c3

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v42

    sget-object v0, Lm4/cm;->V:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lm4/dm;

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Ld52/ck;

    const/4 v3, 0x5

    invoke-direct {v2, v0, v3}, Ld52/ck;-><init>(Lm4/dm;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lp69/b;

    new-instance v5, Lg82/s;

    new-array v0, v12, [Lk51/bz;

    move-object/from16 v1, p6

    move-object/from16 v6, v28

    const/4 v3, 0x6

    invoke-static {v6, v1, v0, v8, v3}, Lk51/c0;->D(Lj6/w;Lk51/bz;[Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v0

    invoke-direct {v5, v11, v12, v0, v4}, Lg82/s;-><init>(ILi9/d;Lj6/w;Ljava/lang/String;)V

    new-instance v9, Lg82/l;

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v10, v0, Lg98/c;->FV:Lg98/d;

    move-object/from16 v11, v42

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v25, 0x7ffc

    invoke-direct/range {v9 .. v25}, Lg82/l;-><init>(Lg98/d;Ljava/lang/String;Lj6/w;ZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp69/j;Ljava/lang/Object;Lp69/k;Lp69/b;I)V

    const/4 v3, 0x0

    if-nez p4, :cond_32

    sget-object v3, Lf04/f0;->C:Li9/d;

    if-nez v3, :cond_32

    new-instance v0, Lf19/g;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lf19/g;-><init>(B)V

    new-instance v3, Li9/d;

    const v1, -0x2e6370dd

    invoke-direct {v3, v1, v0, v12}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v3, Lf04/f0;->C:Li9/d;

    :cond_32
    sget-object v0, Lm4/cm;->H:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo6/d;

    invoke-interface {v0}, Lo6/d;->D7()F

    move-result v0

    cmpl-float v0, v0, v34

    const/16 v19, 0x1

    if-gtz v0, :cond_33

    const/16 v19, 0x0

    :cond_33
    move/from16 v0, v38

    move-object/from16 v23, v26

    const/4 v1, 0x4

    if-eq v0, v1, :cond_34

    const/16 v23, 0x0

    :cond_34
    new-instance v10, Lh14/d9;

    new-instance v37, Le36/df;

    move-object/from16 v43, v24

    move-object/from16 v44, p5

    invoke-direct/range {v37 .. v46}, Le36/df;-><init>(ILp69/b;Lg3/w;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lcom/anthropic/claude/code/remote/stores/b;Lf33/ws;Lf33/v6;)V

    move-object/from16 v0, v37

    const v1, -0x65d5df0

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v25

    new-instance v13, Lf19/fp;

    move/from16 v14, v38

    move-object/from16 v15, v40

    move-object/from16 v16, v26

    move-object/from16 v17, v41

    move-object/from16 v18, v39

    invoke-direct/range {v13 .. v18}, Lf19/fp;-><init>(ILg3/w;Le6/b8;Ljava/lang/String;Lp69/b;)V

    const v0, -0x717d76a1

    invoke-static {v0, v13, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v24

    new-instance v42, Le71/dk;

    move-object/from16 v43, p1

    move-object/from16 p1, v26

    move-object/from16 p3, v39

    move-object/from16 p5, p0

    move/from16 p0, v38

    move-object/from16 p7, v40

    invoke-direct/range {v42 .. v52}, Le71/dk;-><init>(Lf33/v6;Lcom/anthropic/claude/code/remote/stores/b;ILe6/b8;Lh14/h3;Lp69/b;ZLf33/ws;Lk51/bz;Lg3/w;)V

    move-object/from16 v0, v42

    const v1, -0x3e2ae597

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v26

    move-object v11, v4

    move-object v14, v5

    move-object v15, v3

    move-object/from16 v16, v9

    move-object/from16 v17, v25

    move/from16 v25, p4

    const/4 v13, 0x0

    const/16 v18, 0x0

    const v27, 0xbe06

    invoke-direct/range {v10 .. v27}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    return-object v10

    :cond_35
    invoke-static {}, Lo80/k;->T()V

    return-object v5

    :cond_36
    invoke-static {}, Lo80/k;->T()V

    return-object v5

    :cond_37
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;

    move-object v2, v10

    move-object/from16 v5, p2

    if-eqz v0, :cond_3a

    check-cast v8, Lh9/bf;

    const v0, -0x3568ca8b    # -4954810.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v4, v10

    check-cast v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;

    iget-object v3, v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;->B:Ljava/lang/String;

    and-int/lit8 v9, p11, 0xe

    xor-int/lit8 v0, v9, 0x6

    const/4 v1, 0x1

    const/4 v13, 0x4

    if-le v0, v13, :cond_38

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_39

    :cond_38
    and-int/lit8 v0, p11, 0x6

    if-eq v0, v13, :cond_39

    const/4 v1, 0x0

    :cond_39
    new-instance v0, Lf19/fq;

    invoke-direct {v0, v10, v12}, Lf19/fq;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/g;

    new-instance v7, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkAccess;

    invoke-direct {v7, v4}, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkAccess;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;)V

    shr-int/lit8 v0, p11, 0x9

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v9, v0

    shl-int/lit8 v0, p11, 0x3

    and-int/lit16 v0, v0, 0x1c00

    or-int/2addr v9, v0

    move-object/from16 v4, p5

    invoke-static/range {v2 .. v9}, Lf25/br;->W(Ljava/lang/Object;Ljava/lang/String;Lf34/b3;Lh14/h3;Lp69/g;Ljava/lang/Object;Lh9/m;I)Lh14/d9;

    move-result-object v10

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    return-object v10

    :cond_3a
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkSecrets;

    move-object v6, v3

    if-eqz v0, :cond_3d

    check-cast v8, Lh9/bf;

    const v0, -0x3568a868    # -4959180.0f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v4, v10

    check-cast v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkSecrets;

    iget-object v2, v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkSecrets;->C:Ljava/lang/String;

    and-int/lit8 v0, p11, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    const/4 v13, 0x4

    if-le v0, v13, :cond_3b

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3c

    :cond_3b
    and-int/lit8 v0, p11, 0x6

    if-eq v0, v13, :cond_3c

    const/4 v1, 0x0

    :cond_3c
    new-instance v0, Lf19/fq;

    const/4 v3, 0x1

    invoke-direct {v0, v10, v3}, Lf19/fq;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    iget-object v4, v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkSecrets;->B:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;

    iget-object v5, v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;->B:Ljava/lang/String;

    const v9, 0x7000e

    and-int v9, v9, p11

    shl-int/lit8 v0, p11, 0xc

    and-int v0, v0, v25

    or-int/2addr v9, v0

    move-object v1, v10

    move-object/from16 v7, p2

    invoke-static/range {v1 .. v9}, Lf25/c9;->L(Ljava/lang/Object;Ljava/lang/String;Lp69/g;Ljava/lang/Object;Ljava/lang/String;Lf34/b3;Lh14/h3;Lh9/m;I)Lh14/d9;

    move-result-object v10

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    return-object v10

    :cond_3d
    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$CreateCloudEnvironment;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$CreateCloudEnvironment;

    invoke-virtual {v10, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v1, p9

    if-eqz v0, :cond_4a

    check-cast v8, Lh9/bf;

    const v0, -0x77a852d1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v9, 0x0

    if-eqz p9, :cond_3e

    iget-object v9, v1, Lf19/g3;->B:Lf25/l;

    :cond_3e
    const/4 v2, 0x0

    if-nez v9, :cond_3f

    const v0, -0x77a852d2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto/16 :goto_1

    :cond_3f
    const v0, -0x356886cd    # -4963481.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkAccess;

    invoke-direct {v4, v12}, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkAccess;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;)V

    const/high16 v0, 0x70000

    and-int/2addr v0, v13

    const/high16 v5, 0x30000

    xor-int/2addr v0, v5

    const/4 v1, 0x1

    const/high16 v6, 0x20000

    if-le v0, v6, :cond_40

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_41

    :cond_40
    and-int v0, p11, v5

    if-eq v0, v6, :cond_41

    const/4 v1, 0x0

    :cond_41
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_42

    if-ne v3, v11, :cond_43

    :cond_42
    new-instance v3, Lf16/cb5;

    move-object/from16 v0, p5

    const/4 v1, 0x1

    invoke-direct {v3, v0, v1}, Lf16/cb5;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_43
    check-cast v3, Lf34/v;

    sget-object v18, Lc70/kq;->CH:Lc70/kq;

    and-int/lit16 v5, v13, 0x380

    xor-int/lit16 v0, v5, 0x180

    move-object/from16 v14, p2

    const/4 v12, 0x1

    if-le v0, v7, :cond_44

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_45

    :cond_44
    and-int/lit16 v0, v13, 0x180

    if-eq v0, v7, :cond_45

    const/4 v12, 0x0

    :cond_45
    and-int/lit8 v6, p11, 0xe

    xor-int/lit8 v0, v6, 0x6

    const/4 v1, 0x1

    const/4 v13, 0x4

    if-le v0, v13, :cond_46

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_47

    :cond_46
    and-int/lit8 v0, p11, 0x6

    if-eq v0, v13, :cond_47

    const/4 v1, 0x0

    :cond_47
    or-int/2addr v1, v12

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v1, :cond_48

    if-ne v15, v11, :cond_49

    :cond_48
    new-instance v15, Lf19/fr;

    invoke-direct {v15, v14, v10, v2}, Lf19/fr;-><init>(Lh14/h3;Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;B)V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_49
    check-cast v15, Lp69/g;

    move-object/from16 v0, p9

    iget-object v0, v0, Lf19/g3;->C:Lf19/c1;

    invoke-virtual {v0}, Lf19/c1;->invoke()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lp69/b;

    or-int/lit16 v0, v6, 0x6000

    or-int v19, v0, v5

    move-object v11, v4

    move-object v12, v14

    move-object v13, v3

    move-object/from16 v14, v18

    move-object/from16 v18, v8

    const/16 v20, 0x180

    invoke-virtual/range {v9 .. v20}, Lf25/l;->C(Ljava/lang/Object;Ljava/lang/Object;Lh14/h3;Lf34/v;Lc70/kq;Lp69/g;Lp69/b;ZLh9/m;II)Lh14/d9;

    move-result-object v0

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    :goto_1
    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    return-object v0

    :cond_4a
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkAccess;

    if-eqz v0, :cond_4e

    check-cast v8, Lh9/bf;

    const v0, -0x779ebe4e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkAccess;

    iget-object v4, v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkAccess;->B:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;

    move-object v7, v5

    if-nez v4, :cond_4d

    const v0, -0x779d9f50

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v5, 0x0

    if-eqz p9, :cond_4b

    iget-object v5, v1, Lf19/g3;->B:Lf25/l;

    :cond_4b
    if-nez v5, :cond_4c

    const v0, -0x779d9f51

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto :goto_2

    :cond_4c
    const v0, -0x35682e6e    # -4974793.0f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v9, p11, 0xe

    shr-int/lit8 v0, p11, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/2addr v9, v0

    move-object v6, v10

    const/4 v10, 0x4

    invoke-virtual/range {v5 .. v10}, Lf25/l;->F(Ljava/lang/Object;Lh14/h3;Lh9/m;II)Lh14/d9;

    move-result-object v0

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_2
    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_4d
    const v0, -0x356825ed    # -4975881.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v5, v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;->B:Ljava/lang/String;

    and-int/lit8 v0, p11, 0xe

    shr-int/lit8 v1, p11, 0x6

    and-int/lit16 v1, v1, 0x1c00

    or-int/2addr v0, v1

    shl-int/lit8 v1, p11, 0x6

    const v3, 0xe000

    and-int/2addr v1, v3

    or-int v9, v0, v1

    move-object v3, v10

    invoke-static/range {v3 .. v9}, Lf25/br;->V(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Lf34/b3;Lh14/h3;Lh9/m;I)Lh14/d9;

    move-result-object v0

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_3
    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    return-object v0

    :cond_4e
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$RemoteControlSetup;

    move-object v1, v9

    const/4 v6, 0x0

    const/16 v24, 0x0

    if-eqz v0, :cond_51

    check-cast v8, Lh9/bf;

    const v0, -0x7798da15

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v11, :cond_4f

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$RemoteControlSetup;

    iget-object v0, v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$RemoteControlSetup;->B:Ljava/lang/String;

    iget-object v2, v9, Lf33/v6;->L:Lf16/fz;

    invoke-static {v2, v0, v12}, Lf04/dp;->C7(Lf16/fz;Ljava/lang/String;Z)Lf33/br2;

    move-result-object v2

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4f
    check-cast v2, Lf33/br2;

    sget-object v0, Lm4/cm;->H:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo6/d;

    invoke-interface {v0}, Lo6/d;->D7()F

    move-result v0

    cmpl-float v0, v0, v34

    const/4 v3, 0x1

    if-gtz v0, :cond_50

    const/4 v3, 0x0

    :cond_50
    new-instance v9, Lh14/d9;

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$RemoteControlSetup;

    iget-object v0, v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$RemoteControlSetup;->B:Ljava/lang/String;

    invoke-static {v2, v0}, Lf20/bl;->C7(Lf33/br2;Ljava/lang/String;)I

    move-result v0

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v2, v3}, Lf33/br2;->B11(Z)Z

    move-result v18

    new-instance v0, Lf16/cn8;

    move-object/from16 v3, p5

    move-object v4, v10

    const/16 v6, 0x9

    invoke-direct/range {v0 .. v6}, Lf16/cn8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x2f1bfb6e

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v25

    move-object v10, v7

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const v26, 0x3fe7e

    invoke-direct/range {v9 .. v26}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    return-object v9

    :cond_51
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$PairedActiveSessions;

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    if-eqz v0, :cond_5c

    check-cast v8, Lh9/bf;

    const v0, -0x77745795

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p5 .. p5}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_52
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v15, 0x0

    if-eqz v0, :cond_53

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    move-object v0, v15

    check-cast v0, Lj18/tl;

    iget-object v0, v0, Lj18/tl;->C:Ljava/lang/String;

    move-object v1, v10

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$PairedActiveSessions;

    iget-object v1, v1, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$PairedActiveSessions;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_52

    :cond_53
    check-cast v15, Lj18/tl;

    invoke-virtual/range {p5 .. p5}, Lcom/anthropic/claude/code/remote/stores/b;->B4()Ljava/util/Map;

    move-result-object v0

    move-object v1, v10

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$PairedActiveSessions;

    iget-object v1, v1, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$PairedActiveSessions;->B:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_54

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    :cond_54
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const v2, 0x7f120065

    invoke-static {v2, v0, v1, v8}, Lg35/f;->P(II[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v4

    if-nez v15, :cond_55

    const v0, -0x776ff832

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    const/4 v3, 0x0

    goto :goto_4

    :cond_55
    const v0, -0x3566b56d    # -5023049.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, 0x7f1406d2

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v15, v0}, Lj18/tn;->Q(Lj18/tl;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_4
    if-eqz v15, :cond_56

    move-object/from16 v0, p5

    invoke-virtual {v0, v15}, Lcom/anthropic/claude/code/remote/stores/b;->BN(Lj18/tl;)Z

    move-result v0

    const/16 v18, 0x1

    if-nez v0, :cond_57

    :cond_56
    const/16 v18, 0x0

    :cond_57
    iget-object v0, v9, Lf33/v6;->L:Lf16/fz;

    invoke-virtual {v0}, Lf16/fz;->W()Z

    move-result v17

    new-instance v19, Lh14/d9;

    if-eqz v15, :cond_58

    invoke-static {v15}, Lj18/tn;->P(Lj18/tl;)Ljava/lang/String;

    move-result-object v20

    :cond_58
    if-nez v20, :cond_59

    const v0, -0x35668f60    # -5027920.0f

    const v1, 0x7f1406ce

    invoke-static {v8, v0, v1, v8, v12}, Ld37/b5;->Q(Lh9/bf;IILh9/bf;Z)Ljava/lang/String;

    move-result-object v20

    goto :goto_5

    :cond_59
    const v0, -0x356692e3    # -5027470.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_5
    new-instance v0, Ld72/l2;

    const/16 v1, 0x9

    invoke-direct {v0, v3, v4, v1}, Ld72/l2;-><init>(Ljava/lang/String;Ljava/lang/String;B)V

    const v1, -0x7e06b2d5

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v24

    sget-object v0, Lm4/cm;->H:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo6/d;

    invoke-interface {v0}, Lo6/d;->D7()F

    move-result v0

    cmpl-float v0, v0, v34

    if-lez v0, :cond_5a

    if-eqz v18, :cond_5a

    const/16 v28, 0x1

    if-nez v17, :cond_5b

    :cond_5a
    const/16 v28, 0x0

    :cond_5b
    new-instance v11, Ld72/b8;

    move-object v12, v9

    move-object/from16 v13, p5

    move-object v14, v10

    move-object/from16 v16, p2

    invoke-direct/range {v11 .. v18}, Ld72/b8;-><init>(Lf33/v6;Lcom/anthropic/claude/code/remote/stores/b;Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;Lj18/tl;Lh14/h3;ZZ)V

    const v0, 0x782a286f

    invoke-static {v0, v11, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v35

    move/from16 v34, v17

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const v36, 0x1fe6e

    invoke-direct/range {v19 .. v36}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    return-object v19

    :cond_5c
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$SubfolderSelection;

    move-object v3, v5

    if-eqz v0, :cond_61

    check-cast v8, Lh9/bf;

    const v0, -0x356544ad    # -5070249.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$SubfolderSelection;

    iget-object v5, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$SubfolderSelection;->B:Lf33/ct2;

    iget-object v1, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$SubfolderSelection;->C:Ljava/util/List;

    iget-object v0, v5, Lf33/ct2;->G:Lj4/b1;

    invoke-virtual {v0, v1}, Lj4/b1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf33/ct5;

    iget-object v0, v5, Lf33/ct2;->B:Lj18/tl;

    invoke-static {v0}, Lj18/tn;->P(Lj18/tl;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v1}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    if-nez v7, :cond_5d

    invoke-static {v0}, Lj18/tn;->D(Lj18/tl;)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_5d

    move-object v7, v14

    :cond_5d
    invoke-static {v12, v12, v8, v12, v4}, Le6/bc_;->B(IILh9/m;II)Le6/b8;

    move-result-object v16

    invoke-static {v8}, Lk51/c0;->K(Lh9/m;)Lk51/bz;

    move-result-object v17

    new-instance v26, Lg82/s;

    sget-object v0, Lj6/s;->CF:Lj6/s;

    new-array v4, v12, [Lk51/bz;

    move-object/from16 v9, v17

    const/4 v11, 0x6

    invoke-static {v0, v9, v4, v8, v11}, Lk51/c0;->D(Lj6/w;Lk51/bz;[Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v0

    move-object/from16 v4, v26

    const/16 v9, 0xc

    invoke-direct {v4, v9, v12, v0, v7}, Lg82/s;-><init>(ILi9/d;Lj6/w;Ljava/lang/String;)V

    sget-object v0, Lm4/cm;->H:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo6/d;

    invoke-interface {v0}, Lo6/d;->D7()F

    move-result v0

    cmpl-float v0, v0, v34

    const/16 v28, 0x1

    if-gtz v0, :cond_5e

    const/16 v28, 0x0

    :cond_5e
    instance-of v0, v2, Lf33/ct4;

    if-eqz v0, :cond_5f

    move-object v0, v2

    check-cast v0, Lf33/ct4;

    iget-object v0, v0, Lf33/ct4;->B:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    move-object/from16 v22, v16

    if-eqz v0, :cond_60

    :cond_5f
    const/16 v22, 0x0

    :cond_60
    new-instance v27, Lh14/d9;

    new-instance v0, Ld71/h7;

    move-object v4, v10

    const/16 v6, 0x8

    invoke-direct/range {v0 .. v6}, Ld71/h7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v3, 0x42e865e

    invoke-static {v3, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    new-instance v9, Ld71/dk;

    move-object v11, v5

    move-object v12, v1

    move-object v13, v2

    move-object/from16 v15, p2

    const/16 v18, 0xb

    invoke-direct/range {v9 .. v18}, Ld71/dk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x7332159b

    invoke-static {v1, v9, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v25

    move-object/from16 v9, v27

    move-object v10, v7

    move-object/from16 v13, v26

    move-object/from16 v16, v0

    move/from16 v18, v28

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const v26, 0x3be36

    invoke-direct/range {v9 .. v26}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    return-object v27

    :cond_61
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchSelection;

    if-eqz v0, :cond_74

    check-cast v8, Lh9/bf;

    const v0, -0x773ffa81

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v9, Lf33/v6;->G:Lf34/p;

    move-object/from16 v33, v0

    invoke-static {v12, v12, v8, v12, v4}, Le6/bc_;->B(IILh9/m;II)Le6/b8;

    move-result-object v5

    move-object v4, v10

    check-cast v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchSelection;

    iget-object v0, v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchSelection;->B:Ljava/lang/String;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_62

    if-ne v12, v11, :cond_63

    :cond_62
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v12

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_63
    check-cast v12, Lh9/c6;

    iget-object v0, v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchSelection;->B:Ljava/lang/String;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v0, :cond_64

    if-ne v15, v11, :cond_65

    :cond_64
    new-instance v15, Lg3/w;

    const/4 v0, 0x3

    invoke-direct {v15, v6, v0}, Lg3/w;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_65
    check-cast v15, Lg3/w;

    iget-object v0, v9, Lf33/v6;->B0:Lf33/ts;

    invoke-virtual {v0}, Lf33/ts;->R()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_66
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/16 v43, 0x0

    if-eqz v0, :cond_67

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v43

    move-object/from16 v0, v43

    check-cast v0, Lf16/d12;

    iget-object v0, v0, Lf16/d12;->B:Lj18/w5;

    invoke-static {v0}, Lf16/c56;->C4(Lj18/w5;)Ljava/lang/String;

    move-result-object v0

    iget-object v6, v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchSelection;->B:Ljava/lang/String;

    invoke-static {v0, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_66

    :cond_67
    check-cast v43, Lf16/d12;

    iget-object v4, v4, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchSelection;->B:Ljava/lang/String;

    move-object/from16 v16, v4

    iget-object v0, v9, Lf33/v6;->B0:Lf33/ts;

    invoke-virtual {v0, v4}, Lf33/ts;->F(Ljava/lang/String;)Lj18/bp2;

    move-result-object v17

    and-int/lit8 v0, p11, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v4, 0x1

    if-le v0, v14, :cond_68

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_69

    :cond_68
    and-int/lit8 v0, p11, 0x30

    if-eq v0, v14, :cond_69

    const/4 v4, 0x0

    :cond_69
    and-int/lit8 v0, p11, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v6, 0x1

    const/4 v14, 0x4

    if-le v0, v14, :cond_6a

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6b

    :cond_6a
    and-int/lit8 v0, p11, 0x6

    if-eq v0, v14, :cond_6b

    const/4 v6, 0x0

    :cond_6b
    or-int/2addr v4, v6

    and-int/lit16 v0, v13, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/4 v6, 0x1

    if-le v0, v7, :cond_6c

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6d

    :cond_6c
    and-int/lit16 v0, v13, 0x180

    if-eq v0, v7, :cond_6d

    const/4 v6, 0x0

    :cond_6d
    or-int/2addr v4, v6

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v4

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    move-object/from16 v4, v33

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v4, v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v4, :cond_6e

    if-ne v0, v11, :cond_6f

    :cond_6e
    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/t;

    move-object v4, v15

    move-object v6, v12

    move-object/from16 v7, v33

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/code/remote/bottomsheet/t;-><init>(Lf33/v6;Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;Lh14/h3;Lg3/w;Le6/b8;Lh9/c6;Lf34/p;)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6f
    check-cast v0, Lp69/j;

    move-object/from16 v1, v17

    move-object/from16 v2, v16

    invoke-static {v2, v1, v0, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-static {v8}, Lk51/c0;->K(Lh9/m;)Lk51/bz;

    move-result-object p5

    const v0, 0x7f1403e4

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v4, Lg82/s;

    const/4 v2, 0x0

    new-array v0, v2, [Lk51/bz;

    move-object/from16 v1, p5

    move-object/from16 v3, v28

    const/4 v6, 0x6

    invoke-static {v3, v1, v0, v8, v6}, Lk51/c0;->D(Lj6/w;Lk51/bz;[Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v0

    const/16 v1, 0xc

    invoke-direct {v4, v1, v2, v0, v13}, Lg82/s;-><init>(ILi9/d;Lj6/w;Ljava/lang/String;)V

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v0, v0, Lg98/c;->JB:Lg98/d;

    move-object/from16 v17, v0

    invoke-interface {v12}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const v1, 0x7f1407c5

    if-eqz v0, :cond_70

    const v1, 0x7f1412f5

    :cond_70
    invoke-static {v1, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v18

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_71

    if-ne v3, v11, :cond_72

    :cond_71
    new-instance v3, Lf19/c1;

    const/4 v0, 0x7

    invoke-direct {v3, v12, v0}, Lf19/c1;-><init>(Lh9/c6;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_72
    check-cast v3, Lp69/b;

    new-instance v16, Lg82/l;

    move-object/from16 v31, v3

    const/16 v28, 0x0

    const/16 v32, 0x7ffc

    invoke-direct/range {v16 .. v32}, Lg82/l;-><init>(Lg98/d;Ljava/lang/String;Lj6/w;ZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp69/j;Ljava/lang/Object;Lp69/k;Lp69/b;I)V

    sget-object v0, Lm4/cm;->H:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo6/d;

    invoke-interface {v0}, Lo6/d;->D7()F

    move-result v0

    cmpl-float v0, v0, v34

    const/16 v21, 0x1

    if-gtz v0, :cond_73

    const/16 v21, 0x0

    :cond_73
    new-instance v42, Ld51/cf;

    move-object/from16 v44, p1

    move-object/from16 p1, v33

    move-object/from16 p3, v5

    move-object/from16 p4, v15

    move-object/from16 p6, v12

    invoke-direct/range {v42 .. v51}, Ld51/cf;-><init>(Lf16/d12;Lf33/v6;Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;Lf34/p;Lh14/h3;Le6/b8;Lg3/w;Lk51/bz;Lh9/c6;)V

    move-object/from16 v0, v42

    const v1, -0x30a7b8a0

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    new-instance v12, Lh14/d9;

    move-object/from16 v18, v16

    move-object/from16 v16, v4

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const v29, 0x3fe56

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    return-object v12

    :cond_74
    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchRepoSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchRepoSelection;

    invoke-static {v10, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v13, 0x0

    if-eqz v0, :cond_75

    check-cast v8, Lh9/bf;

    const v0, -0x35634abe    # -5135009.0f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v10, Lh14/d9;

    const v0, 0x7f1403e4

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v11

    new-instance v0, Lf19/fs;

    invoke-direct {v0, v9, v5, v12}, Lf19/fs;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x18667461

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v26

    const/4 v14, 0x0

    const v27, 0x3ff7e

    invoke-direct/range {v10 .. v27}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    return-object v10

    :cond_75
    instance-of v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$ConnectGitHub;

    if-eqz v0, :cond_82

    check-cast v8, Lh9/bf;

    const v0, -0x76fa68a4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, p11, 0x70

    xor-int/lit8 v4, v0, 0x30

    const/4 v2, 0x1

    if-le v4, v14, :cond_76

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_77

    :cond_76
    and-int/lit8 v0, p11, 0x30

    if-eq v0, v14, :cond_77

    const/4 v2, 0x0

    :cond_77
    new-instance v0, Lf16/br7;

    const/4 v5, 0x3

    invoke-direct {v0, v9, v5}, Lf16/br7;-><init>(Lf33/v6;B)V

    invoke-static {v8, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    const/4 v6, 0x1

    if-le v4, v14, :cond_78

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_79

    :cond_78
    and-int/lit8 v0, p11, 0x30

    if-eq v0, v14, :cond_79

    const/4 v6, 0x0

    :cond_79
    and-int/lit8 v0, p11, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v2, 0x1

    const/4 v14, 0x4

    if-le v0, v14, :cond_7a

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7b

    :cond_7a
    and-int/lit8 v0, p11, 0x6

    if-eq v0, v14, :cond_7b

    const/4 v2, 0x0

    :cond_7b
    or-int/2addr v2, v6

    new-instance v0, Lf19/bg;

    const/16 v4, 0xe

    invoke-direct {v0, v9, v10, v4}, Lf19/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v5, v0, v8, v12}, Lf07/bv;->M(Lp69/b;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_7c

    if-ne v2, v11, :cond_81

    :cond_7c
    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$ConnectGitHub;

    iget-object v0, v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$ConnectGitHub;->JX:Lf33/z1;

    sget-object v2, Lf33/z1;->CH:Lf33/z1;

    if-ne v0, v2, :cond_7f

    iget-object v0, v9, Lf33/v6;->L:Lf16/fz;

    invoke-virtual {v0}, Lf16/fz;->J()Z

    move-result v0

    if-eqz v0, :cond_7d

    iget-object v4, v9, Lf33/v6;->B2:Lf33/vf;

    invoke-virtual {v4}, Lf33/vf;->P()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_7d

    iget-object v0, v4, Lf33/vf;->F:Lf16/br7;

    invoke-virtual {v0}, Lf16/br7;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_7d

    invoke-virtual {v4}, Lf33/vf;->J()Z

    move-result v0

    if-eqz v0, :cond_7d

    iget-object v0, v4, Lf33/vf;->D:Lf16/br7;

    invoke-virtual {v0}, Lf16/br7;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7e

    invoke-virtual {v4}, Lf33/vf;->H()Z

    move-result v0

    if-nez v0, :cond_7e

    :cond_7d
    const/4 v2, 0x0

    :cond_7e
    const/4 v0, 0x1

    if-nez v2, :cond_80

    :cond_7f
    const/4 v0, 0x0

    :cond_80
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_81
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    new-instance v9, Lh14/d9;

    const v0, 0x7f140410

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v7

    new-instance v0, Ld44/dq;

    move-object/from16 v4, p3

    move-object v5, v10

    const/16 v6, 0x15

    invoke-direct/range {v0 .. v6}, Ld44/dq;-><init>(Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x6174a162

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v25

    move-object v10, v7

    const/4 v11, 0x0

    const/4 v14, 0x0

    const v26, 0x3fffe

    invoke-direct/range {v9 .. v26}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    return-object v9

    :cond_82
    check-cast v8, Lh9/bf;

    const v0, -0x356f5aff    # -4739712.5f

    invoke-static {v0, v8}, Ld98/fq;->R(ILh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0
.end method

.method public static final C(Lh14/h3;Lp69/b;Lp69/b;Lh9/m;II)Lf19/g3;
    .locals 6

    and-int/lit8 v0, p5, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x3

    if-eqz v0, :cond_0

    new-instance v0, Lf19/c2;

    invoke-direct {v0, v2}, Lf19/c2;-><init>(B)V

    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lp69/b;

    :cond_0
    and-int/lit8 v0, p5, 0x4

    const/4 v5, 0x4

    if-eqz v0, :cond_1

    new-instance v0, Lf19/c2;

    invoke-direct {v0, v5}, Lf19/c2;-><init>(B)V

    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lp69/b;

    :cond_1
    and-int/lit8 v0, p4, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    const/4 v3, 0x1

    if-le v0, v1, :cond_2

    move-object v0, p3

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    and-int/lit8 v0, p4, 0x30

    if-eq v0, v1, :cond_3

    const/4 v3, 0x0

    :cond_3
    and-int/lit8 v4, p4, 0xe

    xor-int/lit8 v0, v4, 0x6

    const/4 v1, 0x1

    if-le v0, v5, :cond_4

    move-object v0, p3

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    and-int/lit8 v0, p4, 0x6

    if-eq v0, v5, :cond_5

    const/4 v1, 0x0

    :cond_5
    or-int/2addr v1, v3

    new-instance v0, Le04/s;

    invoke-direct {v0, p1, p0, v2}, Le04/s;-><init>(Lp69/b;Lh14/h3;B)V

    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    move-object v0, p0

    move-object v3, p3

    const/4 v1, 0x0

    const/4 v5, 0x6

    invoke-static/range {v0 .. v5}, Lf25/br;->B0(Lh14/h3;Lc68/b1;Lp69/b;Lh9/m;II)Lf25/l;

    move-result-object p0

    invoke-static {p2, p3}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v4

    check-cast p3, Lh9/bf;

    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_6

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_7

    :cond_6
    new-instance v3, Lf19/g3;

    new-instance v0, Lf19/c1;

    const/16 v1, 0x8

    invoke-direct {v0, v4, v1}, Lf19/c1;-><init>(Lh9/c6;B)V

    invoke-direct {v3, p0, v0}, Lf19/g3;-><init>(Lf25/l;Lf19/c1;)V

    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v3, Lf19/g3;

    return-object v3
.end method
