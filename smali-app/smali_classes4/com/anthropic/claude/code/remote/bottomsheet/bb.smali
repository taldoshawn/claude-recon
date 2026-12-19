.class public abstract Lcom/anthropic/claude/code/remote/bottomsheet/bb;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ljava/lang/String;Lj6/w;Lo5/m;Lh9/m;II)V
    .locals 31

    move-object/from16 v4, p3

    check-cast v4, Lh9/bf;

    const v0, 0x1b4dd27f

    invoke-virtual {v4, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v1, p4

    invoke-static {v4, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p5

    move-object/from16 v3, p1

    invoke-static {v4, v3, v1, v2, v0}, Lg51/d;->B5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v3, p2

    invoke-static {v4, v3, v1, v2, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v4, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_0

    sget-object p1, Lj6/s;->CF:Lj6/s;

    :cond_0
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_1

    const/16 p2, 0x0

    :cond_1
    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v4}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v25, v0

    invoke-static {v4}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->BQ()J

    move-result-wide v7

    and-int/lit8 v27, v3, 0x7e

    shr-int/lit8 v0, v3, 0x6

    and-int/lit8 v28, v0, 0xe

    move-object/from16 v5, p0

    move-object/from16 v6, p1

    move-object/from16 v17, p2

    move-object/from16 v26, v4

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    move-wide v14, v10

    const/16 v16, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const v29, 0x1fbf8

    invoke-static/range {v5 .. v29}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    goto :goto_0

    :cond_2
    invoke-virtual {v4}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v4}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v30, Le86/l;

    move/from16 p3, p4

    move/from16 p4, p5

    const/16 p5, 0x1

    invoke-direct/range {v30 .. v36}, Le86/l;-><init>(Ljava/lang/String;Lj6/w;Lo5/m;IIB)V

    move-object/from16 v1, v30

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method

.method public static final C(Lf33/ct5;Ljava/lang/String;Lp69/g;ZLp69/b;Lh14/fw;Lj6/w;Le6/b8;Lk51/bz;Lh9/m;I)V
    .locals 20

    move-object/from16 v8, p9

    check-cast v8, Lh9/bf;

    const v0, 0xc5d4478

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p10

    move-object/from16 v10, p0

    invoke-static {v8, v10, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v12, p2

    invoke-static {v8, v12, v3, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v4, p6

    const/4 v15, 0x0

    invoke-static {v8, v4, v3, v15, v0}, Lg51/d;->DM(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v15, v0}, Lg51/d;->DZ(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v11, p8

    invoke-static {v8, v11, v3, v15, v0}, Lg51/d;->FG(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->J7(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p10, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->C4()V

    :cond_0
    invoke-virtual {v8}, Lh9/bf;->B0()V

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v4, v13}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    sget-object v4, Lj6/c;->CF:Lj6/m;

    invoke-static {v4, v15}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    invoke-virtual/range {p5 .. p5}, Lh14/fw;->C()Le4/d3;

    move-result-object v5

    sget-object v7, Lj6/s;->CF:Lj6/s;

    const/4 v2, 0x1

    if-nez p0, :cond_1

    const v0, -0x5533b31b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v6, Lj6/c;->K2:Lj6/k;

    new-instance v4, Le4/m;

    new-instance v0, Lf62/bs;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Lf62/bs;-><init>(B)V

    const/high16 v1, 0x41800000    # 16.0f

    invoke-direct {v4, v1, v2, v0}, Le4/m;-><init>(FZLe4/n;)V

    shr-int/lit8 v0, v3, 0x15

    and-int/lit8 v0, v0, 0x70

    or-int/lit8 v0, v0, 0x6

    invoke-static {v7, v11, v8, v0}, Lk51/c0;->N(Lj6/w;Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v0

    invoke-static {v0, v13}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-static {v0, v5}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v0

    const/high16 v1, 0x42000000    # 32.0f

    invoke-static {v0, v15, v1, v2}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    const/16 v1, 0x36

    invoke-static {v4, v6, v8, v1}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    invoke-static/range {p1 .. p1}, Lk33/b1;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const v1, 0x7f1408c4

    invoke-static {v1, v0, v8}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v8}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Le77/dj;

    invoke-direct {v2, v9, v0}, Le77/dj;-><init>(Ljava/lang/String;Lk61/h;)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v9, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    sget-object v11, Lh02/s;->JX:Lh02/s;

    move-object/from16 v16, v8

    const/4 v10, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/16 v17, 0x30

    const/16 v18, 0x1d

    invoke-static/range {v10 .. v18}, Lh02/m;->B(Lj6/w;Lh02/s;JZZLh9/m;II)V

    new-instance v11, Lo5/m;

    const/4 v0, 0x3

    invoke-direct {v11, v0}, Lo5/m;-><init>(I)V

    move-object v12, v8

    const/4 v13, 0x0

    const/4 v14, 0x2

    invoke-static/range {v9 .. v14}, Lcom/anthropic/claude/code/remote/bottomsheet/bb;->B(Ljava/lang/String;Lj6/w;Lo5/m;Lh9/m;II)V

    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_3

    :cond_1
    sget-object v9, Lf33/ct3;->CH:Lf33/ct3;

    const/4 v6, 0x0

    if-ne v10, v9, :cond_2

    const v0, 0x4fd57594

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v3, 0x15

    and-int/lit8 v0, v0, 0x70

    or-int/lit8 v0, v0, 0x6

    invoke-static {v7, v11, v8, v0}, Lk51/c0;->N(Lj6/w;Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v0

    invoke-static {v4, v15}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    invoke-static/range {p1 .. p1}, Lk33/b1;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0, v8}, Lcom/anthropic/claude/code/remote/bottomsheet/bb;->D(Lf33/ct3;Ljava/lang/String;Lh9/m;)Ljava/lang/String;

    move-result-object v4

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x1c

    invoke-static/range {v4 .. v10}, Lf04/fx;->H(Ljava/lang/String;Le4/cz;Lp69/b;FLh9/m;II)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_3

    :cond_2
    instance-of v0, v10, Lf33/ct3;

    const/4 v2, 0x4

    if-eqz v0, :cond_5

    const v0, 0x4fd58d12

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v1, v10

    check-cast v1, Lf33/ct3;

    invoke-static/range {p1 .. p1}, Lk33/b1;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0, v8}, Lcom/anthropic/claude/code/remote/bottomsheet/bb;->D(Lf33/ct3;Ljava/lang/String;Lh9/m;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eq v1, v2, :cond_4

    const/4 v2, 0x5

    if-eq v1, v2, :cond_3

    sget-object v1, Ld27/z;->CH:Ld27/z;

    goto :goto_0

    :cond_3
    sget-object v1, Ld27/z;->CG:Ld27/z;

    goto :goto_0

    :cond_4
    sget-object v1, Ld27/z;->CF:Ld27/z;

    :goto_0
    shr-int/lit8 v2, v3, 0x3

    and-int/lit16 v7, v2, 0x1f80

    shr-int/lit8 v2, v3, 0xc

    const v3, 0xe000

    and-int/2addr v2, v3

    or-int/2addr v7, v2

    move/from16 v2, p3

    move-object/from16 v3, p4

    move-object v4, v11

    move-object v6, v8

    invoke-static/range {v0 .. v7}, Lf04/fx;->K(Ljava/lang/String;Ld27/z;ZLp69/b;Lk51/bz;Le4/cz;Lh9/m;I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_3

    :cond_5
    instance-of v0, v10, Lf33/ct4;

    if-eqz v0, :cond_8

    const v0, 0x4fd5a5fd

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v9, v10

    check-cast v9, Lf33/ct4;

    iget-object v0, v9, Lf33/ct4;->B:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_6

    iget-boolean v0, v9, Lf33/ct4;->C:Z

    if-nez v0, :cond_6

    const v0, -0x5520c0f0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, 0x7f1408bc

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v0

    shr-int/lit8 v1, v3, 0x15

    and-int/lit8 v1, v1, 0x70

    or-int/lit8 v1, v1, 0x6

    invoke-static {v7, v11, v8, v1}, Lk51/c0;->P(Lj6/w;Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v2

    move-object v1, v5

    move-object v3, v8

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lf04/fx;->G(Ljava/lang/String;Le4/cz;Lj6/w;Lh9/m;II)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_6
    const v0, -0x551ddd4c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v9, Lf33/ct4;->B:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    const v0, 0x4fd5c126

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    move-object v9, v7

    goto :goto_1

    :cond_7
    const v0, 0x4fd5c41a    # 7.1727974E9f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v3, 0x15

    and-int/lit8 v0, v0, 0x70

    or-int/lit8 v0, v0, 0x6

    invoke-static {v7, v11, v8, v0}, Lk51/c0;->L(Lj6/w;Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v9

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_1
    invoke-static {v7, v13}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-static {v3, v2}, Lg51/r;->D(II)Z

    move-result v1

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    const/16 v2, 0x100

    invoke-static {v3, v2}, Lg51/r;->D(II)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Lf19/hr;

    const/4 v7, 0x2

    invoke-direct {v2, v10, v9, v12, v7}, Lf19/hr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    shr-int/lit8 v1, v3, 0x12

    and-int/lit8 v1, v1, 0x70

    or-int/lit8 v9, v1, 0x6

    move-object/from16 v1, p7

    move-object v2, v5

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/16 v10, 0x78

    invoke-static/range {v0 .. v10}, Lh14/dv;->F(Lj6/w;Le6/b8;Le4/cz;Le4/p;Lj6/d;IILp69/g;Lh9/m;II)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_2
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_3
    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_8
    const v0, 0x4fd50e86

    invoke-static {v0, v15, v8}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_9
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_a

    new-instance v19, Ld68/fw;

    move/from16 p9, p10

    invoke-direct/range {v19 .. v29}, Ld68/fw;-><init>(Lf33/ct5;Ljava/lang/String;Lp69/g;ZLp69/b;Lh14/fw;Lj6/w;Le6/b8;Lk51/bz;I)V

    move-object/from16 v1, v19

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_a
    return-void
.end method

.method public static final D(Lf33/ct3;Ljava/lang/String;Lh9/m;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    const/4 v1, 0x0

    if-eqz p0, :cond_3

    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v0, 0x2

    if-eq p0, v0, :cond_1

    const/4 v0, 0x3

    if-eq p0, v0, :cond_0

    check-cast p2, Lh9/bf;

    const v0, -0x438591d3

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const v0, 0x7f1408bd

    invoke-static {v0, p1, p2}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v1}, Lh9/bf;->Z(Z)V

    return-object v0

    :cond_0
    check-cast p2, Lh9/bf;

    const v0, -0x4385b22c

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const v0, 0x7f1408be

    invoke-static {v0, p1, p2}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v1}, Lh9/bf;->Z(Z)V

    return-object v0

    :cond_1
    check-cast p2, Lh9/bf;

    const v0, -0x4385c04e

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const v0, 0x7f1408c1

    invoke-static {v0, p1, p2}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v1}, Lh9/bf;->Z(Z)V

    return-object v0

    :cond_2
    check-cast p2, Lh9/bf;

    const v0, -0x4385ce4f

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const v0, 0x7f1408c2

    invoke-static {v0, p1, p2}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v1}, Lh9/bf;->Z(Z)V

    return-object v0

    :cond_3
    check-cast p2, Lh9/bf;

    const v0, -0x4385dc10

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const v0, 0x7f1408bf

    invoke-static {v0, p1, p2}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v1}, Lh9/bf;->Z(Z)V

    return-object v0
.end method

.method public static final F(Lh14/h3;Lf33/v6;)V
    .locals 12

    invoke-virtual {p0}, Lh14/h3;->Q()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lf33/v6;->G()Lj18/tl;

    move-result-object v8

    sget-object v3, Lp52/b9;->CF:Lp52/b9;

    if-eqz v8, :cond_0

    invoke-static {v8}, Lj18/tn;->F(Lj18/tl;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_0

    iget-object v0, p1, Lf33/v6;->K:Lc68/b1;

    sget-object v1, Lc75/j;->RR:Lc75/j;

    invoke-interface {v0, v1}, Lc68/b1;->M(Lc75/j;)V

    new-instance v10, Lf33/ct2;

    new-instance v11, Lf33/qc;

    const/4 v0, 0x3

    invoke-direct {v11, p1, v8, v0}, Lf33/qc;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v0, Lf31/j8;

    iget-object v2, p1, Lf33/v6;->F:Lj11/w;

    const-string v4, ""

    const-string v5, "fc0e2503ef3b"

    const/4 v1, 0x1

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xe

    invoke-direct/range {v0 .. v7}, Lf31/j8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v1, Lf19/hr;

    const/16 v2, 0x1b

    invoke-direct {v1, p1, v8, v9, v2}, Lf19/hr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-direct {v10, v8, v11, v0, v1}, Lf33/ct2;-><init>(Lj18/tl;Lf33/qc;Lf31/j8;Lf19/hr;)V

    iget-object p1, p1, Lf33/v6;->B0:Lf33/ts;

    invoke-virtual {p1}, Lf33/ts;->B0()Ljava/util/List;

    move-result-object p1

    new-instance v0, Lp76/n;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    invoke-direct {v0, v3, v1, v2}, Lp76/l;-><init>(III)V

    new-instance v3, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Lp76/l;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    move-object v0, v4

    check-cast v0, Lp76/m;

    iget-boolean v0, v0, Lp76/m;->CH:Z

    if-eqz v0, :cond_0

    move-object v0, v4

    check-cast v0, Lp52/bh;

    invoke-virtual {v0}, Lp52/bh;->nextInt()I

    move-result v0

    new-instance v1, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$SubfolderSelection;

    invoke-static {p1, v0}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    invoke-direct {v1, v10, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$SubfolderSelection;-><init>(Lf33/ct2;Ljava/util/List;)V

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Lh14/h3;->X(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    return-void
.end method
