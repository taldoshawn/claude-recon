.class public abstract Lcom/anthropic/claude/code/remote/devices/f;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lj6/w;Lk3/c1;Lh9/m;I)V
    .locals 7

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x15d85be

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p1, p3, p3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {p2, p0, p3, v1, v0}, Lg51/d;->B5(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-static {p2, v3}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {p2}, Lcom/anthropic/claude/ui/utils/motion/c;->B(Lh9/m;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    xor-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    invoke-static {v0, p2, v1}, Lh02/bb;->B(ZLh9/m;I)Lh02/bc_;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/high16 v1, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {p0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const/high16 v2, 0x42900000    # 72.0f

    .line 41
    .line 42
    invoke-static {v1, v2}, Le4/dn;->K(Lj6/w;F)Lj6/w;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    shl-int/lit8 v2, v3, 0x9

    .line 47
    .line 48
    and-int/lit16 v5, v2, 0x1c00

    .line 49
    .line 50
    move-object v3, p1

    .line 51
    move-object v4, p2

    .line 52
    const/4 v2, 0x0

    .line 53
    const/4 v6, 0x4

    .line 54
    invoke-static/range {v0 .. v6}, Lh02/r;->C(Lh9/c5;Lj6/w;FLk3/c1;Lh9/m;II)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 59
    .line 60
    .line 61
    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    new-instance v1, Lf19/hm;

    .line 68
    .line 69
    const/16 v2, 0xa

    .line 70
    .line 71
    invoke-direct {v1, p1, p0, p3, v2}, Lf19/hm;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 72
    .line 73
    .line 74
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 75
    .line 76
    :cond_1
    return-void
.end method

.method public static final C(Lj18/tl;Lf20/c6;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lp69/g;Li9/d;Lh14/fw;Lj6/w;Le6/b8;ZLh9/c6;Lh9/m;II)V
    .locals 30

    move-object/from16 v8, p13

    check-cast v8, Lh9/bf;

    const v0, 0x54fec7ca

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v4, p14

    invoke-static {v8, v0, v4, v4}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p1

    invoke-static {v8, v10, v4, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p6

    invoke-static {v8, v3, v4, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v4, v0}, Lg51/d;->F9(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p9

    const/16 v2, 0x200

    invoke-static {v8, v1, v4, v2, v0}, Lg51/d;->G3(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v9

    and-int/lit8 v0, p15, 0x6

    move/from16 v11, p15

    if-nez v0, :cond_1

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v11, 0x2

    if-eqz v0, :cond_0

    const/4 v11, 0x4

    :cond_0
    or-int v11, v11, p15

    :cond_1
    and-int/lit8 v0, p15, 0x30

    if-nez v0, :cond_3

    move/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v11, v1

    :cond_3
    move/from16 v0, p15

    and-int/lit16 v0, v0, 0x180

    if-nez v0, :cond_5

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v11, v1

    :cond_5
    const v0, 0x12492493

    and-int/2addr v0, v9

    const v1, 0x12492492

    if-ne v0, v1, :cond_6

    and-int/lit16 v0, v11, 0x93

    const/4 v1, 0x0

    const/16 v2, 0x92

    if-eq v0, v2, :cond_7

    :cond_6
    const/4 v1, 0x1

    :cond_7
    and-int/lit8 v0, v9, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_15

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p14, 0x1

    sget-object v18, Lj6/s;->CF:Lj6/s;

    if-eqz v0, :cond_8

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_8

    invoke-virtual {v8}, Lh9/bf;->C4()V

    goto :goto_0

    :cond_8
    move-object/from16 p9, v18

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B0()V

    const v0, 0x7f1406d2

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v28

    const/high16 v0, 0x100000

    invoke-static {v9, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf20/c8;

    const/4 v7, 0x0

    invoke-direct {v1, v3, v7}, Lf20/c8;-><init>(Lp69/g;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v25

    check-cast v25, Lp69/g;

    instance-of v0, v10, Lf20/c5;

    if-eqz v0, :cond_9

    move-object v0, v10

    check-cast v0, Lf20/c5;

    iget-object v12, v0, Lf20/c5;->B:Ljava/util/List;

    goto :goto_1

    :cond_9
    instance-of v0, v10, Lf20/c4;

    if-eqz v0, :cond_a

    move-object v0, v10

    check-cast v0, Lf20/c4;

    iget-object v12, v0, Lf20/c4;->B:Ljava/util/List;

    goto :goto_1

    :cond_a
    sget-object v0, Lf20/c2;->CH:Lf20/c2;

    invoke-virtual {v10, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    sget-object v0, Lf20/c3;->CH:Lf20/c3;

    invoke-virtual {v10, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_b
    const/4 v12, 0x0

    :goto_1
    const v0, 0x7f1405cf

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    instance-of v0, v10, Lf20/c4;

    move/from16 v17, v0

    if-eqz v0, :cond_e

    const v0, -0x2d091a5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v3

    const v0, 0x7f141301

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v5

    move-object v15, v10

    check-cast v15, Lf20/c4;

    iget-boolean v0, v15, Lf20/c4;->C:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v16

    and-int/lit8 v0, v9, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_c

    and-int/lit8 v0, v9, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_d

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    :cond_c
    const/4 v1, 0x1

    :cond_d
    const/16 v0, 0x100

    invoke-static {v11, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int v14, v0, v1

    new-instance v0, Ld48/cm;

    move-object v1, v10

    move-object/from16 v2, p12

    move-object v4, v13

    const/16 v6, 0x10

    invoke-direct/range {v0 .. v6}, Ld48/cm;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v14, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    move-object/from16 v1, v16

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    iget-boolean v0, v15, Lf20/c4;->C:Z

    and-int/lit16 v1, v9, 0x380

    move-object/from16 v2, p2

    invoke-static {v0, v13, v2, v8, v1}, Lk61/w;->B2(ZLjava/lang/String;Lp69/b;Lh9/m;I)Lp69/b;

    move-result-object v22

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_e
    const v0, -0x2c53f63

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    move-object/from16 v22, p2

    :goto_2
    invoke-static {v8}, Lk51/c0;->K(Lh9/m;)Lk51/bz;

    move-result-object v4

    move-object/from16 v5, v18

    if-eqz v17, :cond_f

    const v0, 0x106d6646

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x6

    invoke-static {v5, v4, v8, v0}, Lk51/c0;->L(Lj6/w;Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v23

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_f
    const v0, 0x106d6a72

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    move-object/from16 v23, v18

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_10

    invoke-static {v8}, Ld37/b5;->D(Lh9/bf;)Le2/t;

    move-result-object v3

    :cond_10
    check-cast v3, Le2/s;

    new-instance v0, Lc26/b5;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, Lc26/b5;-><init>(B)V

    move-object/from16 v1, p4

    invoke-static {v5, v3, v0, v1}, Lk56/b;->D(Lj6/w;Le2/s;Lp69/b;Lp69/b;)Lj6/w;

    move-result-object v0

    new-array v1, v7, [Lk51/bz;

    invoke-static {v0, v4, v1, v8, v7}, Lk51/c0;->D(Lj6/w;Lk51/bz;[Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v17

    move-object/from16 v1, p8

    iget v0, v1, Lh14/fw;->D:F

    iget v1, v1, Lh14/fw;->C:F

    const/4 v2, 0x5

    invoke-static {v7, v0, v7, v1, v2}, Le4/q;->D(FFFFI)Le4/d3;

    move-result-object v2

    move-object/from16 v0, p9

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v3

    if-eqz v12, :cond_11

    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_12

    :cond_11
    const/4 v1, 0x0

    :cond_12
    invoke-static {v3, v1, v8, v7}, Lh01/bm;->B9(Lj6/w;ZLh9/m;I)Lj6/w;

    move-result-object v0

    const/16 v4, 0x20

    invoke-static {v11, v4}, Lg51/r;->D(II)Z

    move-result v1

    const/high16 v3, 0x4000000

    invoke-static {v9, v3}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v1, v3

    move-object/from16 v3, v17

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    move-object/from16 v3, p0

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v3, v1

    const/16 v1, 0x4000

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v3, v1

    and-int/lit8 v1, v9, 0x70

    if-eq v1, v4, :cond_13

    and-int/lit8 v1, v9, 0x40

    const/4 v4, 0x0

    if-eqz v1, :cond_14

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_14

    :cond_13
    const/4 v4, 0x1

    :cond_14
    or-int/2addr v3, v4

    const/16 v1, 0x100

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v1, v3

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    move-object/from16 v3, v22

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    move-object/from16 v3, v23

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    const/16 v3, 0x800

    invoke-static {v9, v3}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v1, v3

    move-object/from16 v3, v25

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    const/high16 v3, 0x820000

    invoke-static {v9, v3}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v1, v3

    move-object/from16 v3, v28

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    new-instance v3, Lf20/c9;

    move-object v14, v10

    move-object v15, v12

    move-object v12, v3

    move-object/from16 v16, p8

    move-object/from16 v18, p0

    move-object/from16 v19, p4

    move-object/from16 v20, p2

    move-object/from16 v21, v13

    move/from16 v13, p11

    move-object/from16 v24, p3

    move-object/from16 v26, p5

    move-object/from16 v27, p7

    invoke-direct/range {v12 .. v28}, Lf20/c9;-><init>(ZLf20/c6;Ljava/util/List;Lh14/fw;Lj6/w;Lj18/tl;Lp69/b;Lp69/b;Ljava/lang/String;Lp69/b;Lj6/w;Lp69/g;Lp69/g;Lp69/g;Li9/d;Ljava/lang/String;)V

    invoke-static {v8, v1, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    shl-int/lit8 v1, v11, 0x3

    and-int/lit8 v9, v1, 0x70

    move-object/from16 v1, p10

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v10, 0x78

    invoke-static/range {v0 .. v10}, Lh14/dv;->F(Lj6/w;Le6/b8;Le4/cz;Le4/p;Lj6/d;IILp69/g;Lh9/m;II)V

    goto :goto_4

    :cond_15
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_16

    new-instance v29, Ld64/cl;

    move/from16 p13, p14

    move/from16 p14, p15

    invoke-direct/range {v29 .. v44}, Ld64/cl;-><init>(Lj18/tl;Lf20/c6;Lp69/b;Lp69/g;Lp69/b;Lp69/g;Lp69/g;Li9/d;Lh14/fw;Lj6/w;Le6/b8;ZLh9/c6;II)V

    move-object/from16 v1, v29

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_16
    return-void
.end method

.method public static final D(Lf20/bf;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;ZZLp69/b;Lp69/g;Lp69/g;Lp69/g;Lp69/b;Ld71/h7;Lp69/j;Lp69/b;Li9/d;Lp69/g;Lp69/g;ZLh9/m;II)V
    .locals 37

    move-object/from16 v8, p19

    check-cast v8, Lh9/bf;

    const v0, -0x463abdef

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v3, p20

    invoke-static {v8, v0, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->CV(Ljava/lang/Object;ZII)I

    move-result v0

    move/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->DC(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v3, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v32

    move-object/from16 v0, p10

    move/from16 v4, p21

    invoke-static {v8, v0, v4, v4}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p11

    invoke-static {v8, v1, v4, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p12

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p13

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p14

    invoke-static {v8, v3, v4, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p15

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p16

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v31

    const/high16 v0, 0xc00000

    and-int/2addr v0, v4

    if-nez v0, :cond_1

    move-object/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_0

    const/high16 v1, 0x800000

    :cond_0
    or-int v31, v31, v1

    :cond_1
    const/high16 v0, 0x6000000

    and-int/2addr v0, v4

    if-nez v0, :cond_3

    move/from16 v0, p18

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_2

    const/high16 v1, 0x4000000

    :cond_2
    or-int v31, v31, v1

    :cond_3
    const v0, 0x12492493

    and-int v0, v32, v0

    const v1, 0x12492492

    if-ne v0, v1, :cond_4

    const v0, 0x2492493

    and-int v0, v0, v31

    const/4 v1, 0x0

    const v2, 0x2492492

    if-eq v0, v2, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    and-int/lit8 v0, v32, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p19, p20

    if-eqz v0, :cond_19

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    sget-object v9, Lh9/l;->B:Lh9/bs;

    const/4 v5, 0x0

    if-ne v13, v9, :cond_6

    invoke-static {v5}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v13

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v13, Lh9/c6;

    sget-object v6, Lcom/anthropic/claude/code/remote/devices/DeviceSessionsSheetDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/code/remote/devices/DeviceSessionsSheetDestination$Dismissed;

    new-instance v1, Ld37/bf;

    const/16 v0, 0x1b

    invoke-direct {v1, v3, v13, v0}, Ld37/bf;-><init>(Lp69/b;Lh9/c6;B)V

    const-class v0, Lcom/anthropic/claude/code/remote/devices/DeviceSessionsSheetDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v9, :cond_7

    sget-object v12, Lf20/s;->CH:Lf20/s;

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v12, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v9, :cond_8

    sget-object v15, Lf20/t;->CJ:Lf20/t;

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v15, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_9

    sget-object v0, Lf20/t;->CK:Lf20/t;

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v0, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_a

    new-instance v7, Ld98/bf4;

    const/16 v0, 0x12

    invoke-direct {v7, v6, v0}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v4, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v11

    const v0, -0x7dc13de3

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x2

    const/4 v7, 0x0

    const/16 v14, 0x8

    invoke-static {v11, v5, v8, v14, v0}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    invoke-static {v2, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_b

    if-ne v10, v9, :cond_c

    :cond_b
    new-instance v10, Ld99/bc_;

    const/16 v0, 0xc

    invoke-direct {v10, v4, v11, v6, v0}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v10, Lp69/b;

    const v0, -0x1a17b4e2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v11, v2, v10, v8, v14}, Lg04/b;->H(Ll08/j;Ljava/lang/String;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v0, v17

    if-ne v0, v9, :cond_d

    invoke-static {v5, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v17

    :cond_d
    check-cast v17, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_e

    invoke-static {v5}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v14

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e
    check-cast v14, Lh9/c6;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/16 v5, 0x14

    if-nez v0, :cond_f

    if-ne v3, v9, :cond_10

    :cond_f
    new-instance v3, Ld37/b8;

    invoke-direct {v3, v10, v5}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_10
    check-cast v3, Lp69/b;

    new-instance v27, Le58/c1;

    move-object/from16 v0, v27

    invoke-direct {v0, v10, v1, v5}, Le58/c1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v18, Lh14/h9;->CF:Lh14/h9;

    sget-object v20, Lh14/gz;->CG:Lh14/gz;

    move-object/from16 v16, v11

    move-object/from16 v21, v12

    move-object/from16 v23, v15

    move-object v15, v2

    move-object/from16 v25, v4

    move-object/from16 v26, v3

    move-object/from16 v28, v8

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v29, 0x6e06

    const/16 v30, 0x0

    invoke-static/range {v14 .. v30}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_11

    if-ne v12, v9, :cond_12

    :cond_11
    new-instance v12, Lh14/h3;

    move-object v0, v12

    move-object v1, v11

    move-object v2, v14

    move-object/from16 v3, v17

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_12
    check-cast v12, Lh14/h3;

    sget-object v0, Lj93/br;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lp69/b;

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move/from16 v2, v31

    const/16 v1, 0x20

    invoke-static {v2, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v10, Lf16/bh8;

    move-object v14, v13

    move-object/from16 v13, p11

    const/16 v15, 0x13

    invoke-direct/range {v10 .. v15}, Lf16/bh8;-><init>(Lp69/b;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v10}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v9, :cond_13

    const/4 v0, -0x2

    const/4 v1, 0x6

    invoke-static {v0, v7, v7, v1}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object v10

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_13
    check-cast v10, Lp92/p;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le50/k;

    const/16 v2, 0xa

    invoke-direct {v1, v10, v2}, Le50/k;-><init>(Lp92/p;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Lp69/g;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/code/remote/devices/d;

    invoke-direct {v1, v12}, Lcom/anthropic/claude/code/remote/devices/d;-><init>(Lh14/h3;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_15

    invoke-static/range {p0 .. p1}, Lf20/bl;->C0(Lf20/bf;Ljava/lang/String;)Lj18/tl;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_14

    iget-object v1, v0, Lj18/tl;->C:Ljava/lang/String;

    :cond_14
    invoke-static {v1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_15
    check-cast v3, Lh9/c6;

    move/from16 v1, v32

    const/high16 v0, 0x100000

    invoke-static {v1, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_16

    if-ne v4, v9, :cond_17

    :cond_16
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_17
    check-cast v4, Lh9/c6;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    move-object/from16 v1, p0

    invoke-static {v1, v0}, Lf20/bl;->C0(Lf20/bf;Ljava/lang/String;)Lj18/tl;

    move-result-object v14

    if-nez v14, :cond_18

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1a

    new-instance v36, Lf20/cc;

    move/from16 p20, p21

    const/16 p21, 0x0

    invoke-direct/range {v36 .. v58}, Lf20/cc;-><init>(Lf20/bf;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;ZZLp69/b;Lp69/g;Lp69/g;Lp69/g;Lp69/b;Ld71/h7;Lp69/j;Lp69/b;Li9/d;Lp69/g;Lp69/g;ZIIB)V

    move-object/from16 v1, v36

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_18
    new-instance v13, Lf20/cd;

    move-object/from16 v15, p8

    move-object/from16 v16, p17

    move-object/from16 v17, v12

    move-object/from16 v18, p0

    move-object/from16 v19, p12

    move-object/from16 v20, p10

    move-object/from16 v22, p2

    move-object/from16 v23, p9

    move-object/from16 v24, p16

    move-object/from16 v25, p13

    move-object/from16 v27, p3

    move/from16 v28, p5

    move/from16 v29, p6

    move/from16 v30, p18

    move-object/from16 v31, p7

    move-object/from16 v32, p15

    move-object/from16 v33, v4

    move-object/from16 v34, v3

    move-object/from16 v35, p4

    invoke-direct/range {v13 .. v35}, Lf20/cd;-><init>(Lj18/tl;Lp69/g;Lp69/g;Lh14/h3;Lf20/bf;Ld71/h7;Lp69/g;Lp69/b;Ljava/util/Map;Lp69/g;Lp69/g;Lp69/j;Lp69/g;Ljava/util/List;ZZZLp69/b;Li9/d;Lh9/c6;Lh9/c6;Ljava/util/Map;)V

    move-object v9, v12

    move-object/from16 v16, v10

    move-object/from16 v20, v13

    move-object/from16 v21, v8

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x77e

    invoke-static/range {v9 .. v24}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_0

    :cond_19
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1a

    new-instance v36, Lf20/cc;

    move/from16 p20, p21

    const/16 p21, 0x1

    invoke-direct/range {v36 .. v58}, Lf20/cc;-><init>(Lf20/bf;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;ZZLp69/b;Lp69/g;Lp69/g;Lp69/g;Lp69/b;Ld71/h7;Lp69/j;Lp69/b;Li9/d;Lp69/g;Lp69/g;ZIIB)V

    move-object/from16 v1, v36

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1a
    return-void
.end method

.method public static final F(Lj18/tl;Lp69/b;Lj6/w;ZLh9/m;II)V
    .locals 9

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x282d9e7c

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p4, p0, p5, p5}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p4, p1, p5, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p4, p2, p5, p6, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p4, p3, p5, p6, v0}, Lg51/d;->C6(Ljava/lang/Object;ZIII)I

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
    if-eqz v0, :cond_2

    .line 30
    .line 31
    and-int/lit8 v0, p6, 0x4

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    sget-object p2, Lj6/s;->CF:Lj6/s;

    .line 36
    .line 37
    :cond_0
    invoke-static {p0}, Lj18/tn;->L(Lj18/tl;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    xor-int/lit8 v7, v0, 0x1

    .line 42
    .line 43
    const v0, 0x7f1404e0

    .line 44
    .line 45
    .line 46
    invoke-static {v0, p4}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v8

    .line 50
    const/4 v0, 0x1

    .line 51
    if-eqz p3, :cond_1

    .line 52
    .line 53
    const v1, 0x2cc04010

    .line 54
    .line 55
    .line 56
    invoke-virtual {p4, v1}, Lh9/bf;->CD(I)V

    .line 57
    .line 58
    .line 59
    const/4 v1, 0x6

    .line 60
    invoke-static {v0, p4, v1}, Lf20/dc;->F(ILh9/m;I)Lh13/p;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    :goto_0
    const/4 v4, 0x0

    .line 65
    invoke-virtual {p4, v4}, Lh9/bf;->Z(Z)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    const v1, 0x2cc0492a

    .line 70
    .line 71
    .line 72
    invoke-virtual {p4, v1}, Lh9/bf;->CD(I)V

    .line 73
    .line 74
    .line 75
    const/16 v1, 0x36

    .line 76
    .line 77
    invoke-static {v0, p4, v1}, Lh12/c;->N(ILh9/m;I)Lh13/p;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    goto :goto_0

    .line 82
    :goto_1
    invoke-static {p2, v0, v4}, Lh13/t;->G(Lj6/w;Lh13/p;F)Lj6/w;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const/4 v1, 0x3

    .line 87
    invoke-static {v0, v4, p4, v4, v1}, Lh13/t;->J(Lj6/w;Le2/r;Lh9/m;II)Lj6/w;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    const v1, 0x7f14048a

    .line 92
    .line 93
    .line 94
    invoke-static {v1, p4}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    new-instance v3, Ln1/r;

    .line 99
    .line 100
    invoke-direct {v3, v4}, Ln1/r;-><init>(I)V

    .line 101
    .line 102
    .line 103
    move-object v5, p1

    .line 104
    const/4 v1, 0x0

    .line 105
    const/16 v6, 0x9

    .line 106
    .line 107
    invoke-static/range {v0 .. v6}, Lk56/cr;->N(Lj6/w;ZLjava/lang/String;Ln1/r;Le2/s;Lp69/b;I)Lj6/w;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {p4, v7}, Lh9/bf;->M(Z)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    invoke-virtual {p4, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    or-int/2addr v0, v1

    .line 120
    new-instance v1, Ld56/b3;

    .line 121
    .line 122
    const/16 v2, 0xd

    .line 123
    .line 124
    invoke-direct {v1, v7, v8, v2}, Ld56/b3;-><init>(ZLjava/lang/String;B)V

    .line 125
    .line 126
    .line 127
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Lp69/g;

    .line 132
    .line 133
    invoke-static {v3, v4, v0}, Ln1/x;->C(Lj6/w;ZLp69/g;)Lj6/w;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    new-instance v1, Lf19/f4;

    .line 138
    .line 139
    invoke-direct {v1, p3, p0, v7}, Lf19/f4;-><init>(ZLj18/tl;Z)V

    .line 140
    .line 141
    .line 142
    const v2, 0x4fdb1997    # 7.3517747E9f

    .line 143
    .line 144
    .line 145
    invoke-static {v2, v1, p4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    const/16 v2, 0x30

    .line 150
    .line 151
    invoke-static {v2, v4, p4, v1, v0}, Lh12/r;->N(IILh9/m;Li9/d;Lj6/w;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_2
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 156
    .line 157
    .line 158
    :goto_2
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    if-eqz v0, :cond_3

    .line 163
    .line 164
    new-instance v8, Ld37/ht;

    .line 165
    .line 166
    move p4, p5

    .line 167
    move p5, p6

    .line 168
    invoke-direct/range {v8 .. v14}, Ld37/ht;-><init>(Lj18/tl;Lp69/b;Lj6/w;ZII)V

    .line 169
    .line 170
    .line 171
    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    .line 172
    .line 173
    :cond_3
    return-void
.end method

.method public static final G(Lf20/bw;Lp69/g;Lp69/b;Lj6/w;Le4/cz;Lh9/m;I)V
    .locals 29

    move-object/from16 v2, p5

    sget-object v4, Lj6/s;->CF:Lj6/s;

    check-cast v2, Lh9/bf;

    const v0, 0x1547f13d

    invoke-virtual {v2, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p6

    move-object/from16 v9, p0

    invoke-static {v2, v9, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p1

    invoke-static {v2, v6, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p2

    invoke-static {v2, v14, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p3

    const/16 v3, 0x8

    invoke-static {v2, v5, v1, v3, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v7, p4

    invoke-static {v2, v7, v1, v3, v0}, Lg51/d;->CH(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v2, v3}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v2}, Lh9/bf;->C6()V

    and-int/lit8 v0, p6, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v2}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v2}, Lh9/bf;->C4()V

    goto :goto_0

    :cond_0
    move-object/from16 p3, v4

    :goto_0
    invoke-virtual {v2}, Lh9/bf;->B0()V

    new-instance v5, Le4/m;

    new-instance v0, Lf62/bs;

    const/16 v15, 0x9

    invoke-direct {v0, v15}, Lf62/bs;-><init>(B)V

    const/4 v1, 0x1

    const/high16 v10, 0x41000000    # 8.0f

    invoke-direct {v5, v10, v1, v0}, Le4/m;-><init>(FZLe4/n;)V

    move-object/from16 v0, p3

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v0, v8}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-static {v0, v7}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v0

    const/4 v7, 0x0

    invoke-static {v0, v7, v10, v1}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    sget-object v1, Lj6/c;->K1:Lj6/k;

    const/4 v10, 0x6

    invoke-static {v5, v1, v2, v10}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v2, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    const v0, 0x7f1417c9

    invoke-static {v0, v2}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v10

    sget-object v5, Lf20/bs;->CH:Lf20/bs;

    invoke-virtual {v9, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v12, v0, 0x1

    invoke-static {v4, v8}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v11

    sget-object v13, Lf20/bl;->T:Li9/d;

    if-nez v13, :cond_1

    new-instance v0, Lf19/h7;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, Lf19/h7;-><init>(B)V

    new-instance v13, Li9/d;

    const v1, 0x663b105

    invoke-direct {v13, v1, v0, v7}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v13, Lf20/bl;->T:Li9/d;

    :cond_1
    const/16 v0, 0x104

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    const/16 v1, 0x20

    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf19/gv;

    invoke-direct {v1, v9, v14, v6, v15}, Lf19/gv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lp69/b;

    move-object/from16 v24, v2

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v25, 0xc30

    const/16 v26, 0x0

    const/16 v27, 0x1ff0

    invoke-static/range {v10 .. v27}, Lg86/w;->C(Ljava/lang/String;Lj6/w;ZLp69/j;Lg86/bt;Lg86/b8;Ljava/lang/String;Lp69/b;Lj6/w;ILjava/lang/String;Ljava/lang/String;Lo1/c;Lp69/b;Lh9/m;III)V

    invoke-virtual {v9, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const v0, -0x350fee24    # -7866606.0f

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    const v0, 0x7f140480

    invoke-static {v0, v2}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v3

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v2}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v23, v0

    invoke-static {v2}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->BQ()J

    move-result-wide v5

    invoke-static {v4, v8}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v4

    new-instance v15, Lo5/m;

    const/4 v0, 0x3

    invoke-direct {v15, v0}, Lo5/m;-><init>(I)V

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-wide v12, v8

    const-wide/16 v16, 0x0

    const/16 v25, 0x30

    const v27, 0x1fbf8

    invoke-static/range {v3 .. v27}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    invoke-virtual {v2, v7}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_2
    const v0, -0x350b19e5    # -8024845.5f

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v2, v7}, Lh9/bf;->Z(Z)V

    :goto_1
    const/4 v0, 0x1

    invoke-virtual {v2, v0}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_3
    invoke-virtual {v2}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v28, Lf13/bw;

    move/from16 p5, p6

    const/16 p6, 0x11

    invoke-direct/range {v28 .. v35}, Lf13/bw;-><init>(Ljava/lang/Object;Lp69/g;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v28

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4
    return-void
.end method

.method public static final H(ZZLp69/b;Lj6/w;Li9/d;Lh9/m;I)V
    .locals 11

    move-object/from16 v8, p5

    move/from16 p5, p6

    check-cast v8, Lh9/bf;

    const v0, 0x4122f1e7

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p6

    invoke-static {v8, p0, v1, v1}, Lg51/d;->G(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {v8, p1, v1, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {v8, p2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    const/4 v10, 0x0

    invoke-static {v8, p3, v1, v10, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {v8, p4, v1, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v9

    invoke-static {v8, v9}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    invoke-static {v10, v8, v0}, Lh01/bs;->C7(Lh17/d;Lh9/m;I)Lh17/m;

    move-result-object p6

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v6, v0, :cond_0

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v6

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v6, Lp90/b8;

    const v0, 0x7f1406d0

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v3

    const/16 v0, 0x24

    invoke-static {v9, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/16 v1, 0x100

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int v7, v0, v1

    new-instance v0, Ld71/p7;

    move v1, p0

    move v2, p1

    move-object v4, p2

    const/4 v5, 0x3

    invoke-direct/range {v0 .. v5}, Ld71/p7;-><init>(ZZLjava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    sget-object v1, Lj6/s;->CF:Lj6/s;

    invoke-static {v1, v10, v0}, Ln1/x;->C(Lj6/w;ZLp69/g;)Lj6/w;

    move-result-object v7

    const/high16 v0, 0x3f800000    # 1.0f

    if-eqz p0, :cond_1

    const/high16 v0, 0x3f000000    # 0.5f

    :cond_1
    invoke-static {p3, v0}, Lk0/l;->C(Lj6/w;F)Lj6/w;

    move-result-object v10

    new-instance v0, Ld52/c;

    move-object v1, v6

    move-object/from16 v2, p6

    move v3, p0

    const/16 v5, 0x15

    invoke-direct/range {v0 .. v5}, Ld52/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;B)V

    const v1, -0x11a1a732

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    new-instance v0, Ld71/m1;

    const/4 v2, 0x3

    invoke-direct {v0, p4, v7, v2}, Ld71/m1;-><init>(Li9/d;Lj6/w;B)V

    const v2, -0x22aa3354

    invoke-static {v2, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    shl-int/lit8 v0, v9, 0x6

    and-int/lit16 v9, v0, 0x1c00

    const v0, 0xc00030

    or-int/2addr v9, v0

    move-object/from16 v0, p6

    move-object v2, v10

    move v3, p1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v10, 0x70

    invoke-static/range {v0 .. v10}, Lh01/bs;->H(Lh17/m;Li9/d;Lj6/w;ZZLp69/b;Lh17/b;Li9/d;Lh9/m;II)V

    goto :goto_0

    :cond_2
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v10, Ld72/lg;

    const/16 p6, 0x8

    invoke-direct/range {v10 .. v17}, Ld72/lg;-><init>(ZZLp69/b;Lj6/w;Ljava/lang/Object;IB)V

    iput-object v10, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method
