.class public abstract Lcom/anthropic/claude/code/remote/bottomsheet/n;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lj18/d04;Lf16/p6;ZLp69/g;Lp69/b;Li9/d;Lh9/m;I)V
    .locals 45

    move-object/from16 v8, p6

    check-cast v8, Lh9/bf;

    const v0, -0x9adc179

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p7

    move-object/from16 v9, p0

    invoke-static {v8, v9, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p1

    invoke-static {v8, v6, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v11, p3

    invoke-static {v8, v11, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v7, p4

    invoke-static {v8, v7, v1, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p5

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v10

    invoke-static {v8, v10}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_a

    sget v2, Lf16/w3;->K:F

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xd

    invoke-static/range {v0 .. v5}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v1

    sget-object v2, Lj6/c;->CF:Lj6/m;

    const/4 v13, 0x0

    invoke-static {v2, v3}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v2

    invoke-static {v8, v1, v2}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    instance-of v1, v9, Lj18/dv3;

    if-eqz v1, :cond_0

    const v0, 0x7910767a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    and-int/lit8 v0, v10, 0xe

    or-int/lit16 v0, v0, 0x1b0

    shr-int/lit8 v1, v10, 0x6

    and-int/lit16 v1, v1, 0x1c00

    or-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    move-object/from16 v4, p5

    move-object/from16 v5, p0

    move-object v7, v6

    invoke-virtual/range {v4 .. v9}, Li9/d;->X5(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    goto/16 :goto_2

    :cond_0
    instance-of v1, v9, Lj18/lz;

    const/4 v2, 0x4

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    if-eqz v1, :cond_3

    const v1, 0x79107f2f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    move-object/from16 v16, p0

    check-cast v16, Lj18/lz;

    const/16 v1, 0x800

    invoke-static {v10, v1}, Lg51/r;->D(II)Z

    move-result v3

    and-int/lit8 v6, v10, 0xe

    if-eq v6, v2, :cond_1

    and-int/lit8 v1, v10, 0x8

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_1
    const/4 v2, 0x1

    :cond_2
    or-int/2addr v2, v3

    new-instance v1, Lf16/qr;

    const/4 v3, 0x3

    invoke-direct {v1, v11, v9, v3}, Lf16/qr;-><init>(Lp69/g;Lj18/d04;B)V

    invoke-static {v8, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/b;

    const/16 v1, 0x4000

    invoke-static {v10, v1}, Lg51/r;->D(II)Z

    move-result v1

    new-instance v2, Le50/bd;

    const/16 v3, 0xf

    invoke-direct {v2, v7, v3}, Le50/bd;-><init>(Lp69/b;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lp69/g;

    const/high16 v1, 0x41000000    # 8.0f

    const/4 v2, 0x0

    move v3, v1

    const/16 v5, 0xa

    invoke-static/range {v0 .. v5}, Lk56/cr;->BL(Lj6/w;FFFFI)Lj6/w;

    move-result-object v20

    shl-int/lit8 v0, v10, 0x3

    and-int/lit16 v0, v0, 0x380

    or-int v30, v0, v6

    and-int/lit16 v0, v10, 0x380

    move-object/from16 v18, p1

    move/from16 v28, p2

    move-object/from16 v29, v8

    move/from16 v31, v0

    const/16 v32, 0xfe0

    invoke-static/range {v16 .. v32}, Lf16/w3;->C8(Lj18/lz;Lp69/b;Lf16/p6;Lp69/g;Lj6/w;Ljava/lang/Boolean;ZLjava/util/List;Ljava/util/List;Lp69/j;Lf36/z9;Lf36/wk;ZLh9/m;III)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    goto/16 :goto_2

    :cond_3
    instance-of v0, v9, Lj18/b01;

    if-eqz v0, :cond_9

    const v0, 0x7910b022

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v3, v9

    check-cast v3, Lj18/b01;

    invoke-static {v3}, Li90/l;->N(Lj18/b01;)I

    move-result v0

    const/16 v1, 0x20

    const/4 v4, 0x2

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v28, 0x0

    if-ne v0, v4, :cond_6

    const v0, -0x56fa074f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v10, v1}, Lg51/r;->D(II)Z

    move-result v5

    and-int/lit8 v4, v10, 0xe

    if-eq v4, v2, :cond_4

    and-int/lit8 v0, v10, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    or-int/2addr v1, v5

    new-instance v0, Lf19/bd;

    invoke-direct {v0, v6, v9, v13}, Lf19/bd;-><init>(Lf16/p6;Lj18/d04;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp69/g;

    invoke-virtual/range {p1 .. p1}, Lf16/p6;->BB0()Z

    move-result v19

    const/high16 v27, 0x30000

    or-int v27, v4, v27

    move-object v9, v3

    move-object/from16 v26, v8

    const/4 v11, 0x0

    const/4 v12, 0x0

    const v29, 0x7fbdc

    invoke-static/range {v9 .. v29}, Lf36/ff;->B(Lj18/b01;Lp69/g;Lj6/w;Lp69/j;Lp69/g;FLp69/g;ZZLf36/z9;ZZIZLf36/wr;Lf36/wk;ZLh9/m;III)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_6
    const v0, -0x56f74137

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v10, v1}, Lg51/r;->D(II)Z

    move-result v5

    and-int/lit8 v4, v10, 0xe

    if-eq v4, v2, :cond_8

    and-int/lit8 v0, v10, 0x8

    if-eqz v0, :cond_7

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    :cond_7
    const/4 v0, 0x0

    goto :goto_0

    :cond_8
    const/4 v0, 0x1

    :goto_0
    or-int/2addr v0, v5

    new-instance v1, Lf19/bd;

    const/4 v2, 0x1

    invoke-direct {v1, v6, v9, v2}, Lf19/bd;-><init>(Lf16/p6;Lj18/d04;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp69/g;

    new-instance v0, Lb76/bg;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Lb76/bg;-><init>(B)V

    invoke-static {v8, v13, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lp69/j;

    new-instance v0, Lf16/cz3;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, Lf16/cz3;-><init>(B)V

    invoke-static {v8, v13, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lp69/g;

    iget-boolean v0, v3, Lj18/b01;->LK:Z

    move/from16 v37, v0

    const v40, 0xc00d80

    or-int v40, v4, v40

    move-object v9, v3

    move-object/from16 v39, v8

    const/16 v19, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const v43, 0x2fffff70

    invoke-static/range {v9 .. v43}, Lf36/ff;->F(Lj18/b01;Lp69/g;Lp69/j;Lp69/g;Lj6/w;Lp69/j;Lj6/d;FLf36/gf;ZZLf36/d9;Lp69/j;Lf36/d8;Lk51/ct;Ljava/util/List;Lg97/b;Lp69/j;Lf36/g4;Lp69/b;ZZLk3/b1;Lp69/k;ZLn4/l;ZIZLj6/w;Lh9/m;IIII)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_1
    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_9
    const v0, 0x7910e8a5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_2
    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_a
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v44, Lf19/bf;

    move/from16 p6, p7

    const/16 p7, 0x0

    invoke-direct/range {v44 .. v52}, Lf19/bf;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v44

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_b
    return-void
.end method

.method public static final B0(Lf16/p6;Lh9/m;I)V
    .locals 11

    check-cast p1, Lh9/bf;

    const v0, -0x39343ef

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p1, p0, p2, p2}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p1, v3}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v8, p0, Lf16/p6;->BB3:Le98/bn;

    invoke-virtual {p0}, Lf16/p6;->ZX()Z

    move-result v0

    const/4 v6, 0x0

    if-eqz v0, :cond_0

    const v0, -0x6bd1ef82

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p0}, Lf16/p6;->W6()Z

    move-result v9

    const/4 v0, 0x4

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v10

    new-instance v0, Lf16/df8;

    const-string v4, ""

    const-string v5, "aa726e6cccfb"

    move-object v2, p0

    const/4 v1, 0x1

    const/4 v3, 0x0

    const/16 v7, 0x1b

    invoke-direct/range {v0 .. v7}, Lf16/df8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {p1, v10, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp70/m;

    check-cast v0, Lp69/g;

    new-instance v1, Lf36/hj;

    invoke-direct {v1, v9, v0}, Lf36/hj;-><init>(ZLp69/g;)V

    invoke-virtual {p1, v6}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    const v0, -0xe6ac7f4

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p1, v6}, Lh9/bf;->Z(Z)V

    const/4 v1, 0x0

    :goto_0
    const/16 v0, 0x8

    invoke-static {v8, v6, v1, p1, v0}, Lf36/lq;->J(Le98/bn;Lj6/w;Lf36/hj;Lh9/m;I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Lf16/pg;

    const/16 v2, 0x12

    invoke-direct {v1, p0, p2, v2}, Lf16/pg;-><init>(Lf16/p6;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final B1(Lj18/b38;Ljava/lang/String;Lj18/ns;Lh14/fw;Lh9/m;I)V
    .locals 11

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x514a6fd8

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    move/from16 v4, p5

    .line 10
    .line 11
    invoke-static {p4, p0, v4, v4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {p4, p1, v4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    and-int/lit16 v0, v4, 0x180

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    const/4 v0, -0x1

    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    :cond_0
    invoke-virtual {p4, v0}, Lh9/bf;->J(I)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/16 v1, 0x80

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const/16 v1, 0x100

    .line 39
    .line 40
    :cond_1
    or-int/2addr v3, v1

    .line 41
    :cond_2
    invoke-static {p4, p3, v4, v3}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-static {p4, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    sget-object v0, Lj6/s;->CF:Lj6/s;

    .line 52
    .line 53
    const/high16 v1, 0x3f800000    # 1.0f

    .line 54
    .line 55
    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p3}, Lh14/fw;->C()Le4/d3;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v0, v1}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget-object v1, Le4/q;->D:Le4/j;

    .line 68
    .line 69
    sget-object v2, Lj6/c;->K1:Lj6/k;

    .line 70
    .line 71
    const/4 v4, 0x0

    .line 72
    invoke-static {v1, v2, p4, v4}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-static {p4, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    .line 77
    .line 78
    .line 79
    and-int/lit8 v0, v3, 0xe

    .line 80
    .line 81
    invoke-static {p0, p4, v0}, Lf36/vw;->CT(Lj18/b37;Lh9/m;I)Ln4/l;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    new-instance v1, Lf16/cs1;

    .line 86
    .line 87
    const/16 v2, 0x9

    .line 88
    .line 89
    invoke-direct {v1, p2, p1, v2}, Lf16/cs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 90
    .line 91
    .line 92
    const v2, 0x650dfc0f

    .line 93
    .line 94
    .line 95
    invoke-static {v2, v1, p4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    move-object v8, p4

    .line 100
    const/4 v1, 0x0

    .line 101
    const-wide/16 v2, 0x0

    .line 102
    .line 103
    const/4 v5, 0x0

    .line 104
    const/4 v6, 0x0

    .line 105
    const/high16 v9, 0x180000

    .line 106
    .line 107
    const/16 v10, 0x3e

    .line 108
    .line 109
    invoke-static/range {v0 .. v10}, Lf44/qp;->J(Ln4/l;Lj6/w;JZLp69/b;ZLi9/d;Lh9/m;II)V

    .line 110
    .line 111
    .line 112
    const/4 v0, 0x1

    .line 113
    invoke-virtual {p4, v0}, Lh9/bf;->Z(Z)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_3
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 118
    .line 119
    .line 120
    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    if-eqz v0, :cond_4

    .line 125
    .line 126
    new-instance v10, Le91/c;

    .line 127
    .line 128
    move/from16 p4, p5

    .line 129
    .line 130
    const/16 p5, 0x1c

    .line 131
    .line 132
    invoke-direct/range {v10 .. v16}, Le91/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 133
    .line 134
    .line 135
    iput-object v10, v0, Lh9/ct;->F:Lp69/j;

    .line 136
    .line 137
    :cond_4
    return-void
.end method

.method public static final B2(Lj18/b38;Ljava/lang/String;ZLp69/j;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x58ab0dad

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p4, p0, p5, p5}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p4, p1, p5, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p4, p2, p5, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p4, p3, p5, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-static {p4, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    and-int/lit8 v1, v3, 0xe

    .line 32
    .line 33
    invoke-static {p0, p4, v1}, Lf36/vw;->CV(Lj18/b38;Lh9/m;I)Ln4/l;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    sget-object v0, Lg98/d;->F:Lg98/c;

    .line 38
    .line 39
    iget-object v0, v0, Lg98/c;->C5:Lg98/d;

    .line 40
    .line 41
    const/16 v2, 0x800

    .line 42
    .line 43
    invoke-static {v3, v2}, Lg51/r;->D(II)Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    const/4 v2, 0x4

    .line 48
    if-eq v1, v2, :cond_0

    .line 49
    .line 50
    and-int/lit8 v1, v3, 0x8

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    :cond_0
    const/4 v2, 0x1

    .line 62
    :cond_1
    or-int/2addr v2, v5

    .line 63
    const/16 v1, 0x20

    .line 64
    .line 65
    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    or-int/2addr v1, v2

    .line 70
    new-instance v2, Lf16/df4;

    .line 71
    .line 72
    const/16 v5, 0xd

    .line 73
    .line 74
    invoke-direct {v2, p3, p0, p1, v5}, Lf16/df4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 75
    .line 76
    .line 77
    invoke-static {p4, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Lp69/b;

    .line 82
    .line 83
    new-instance v1, Lf16/qk;

    .line 84
    .line 85
    const/16 v5, 0x16

    .line 86
    .line 87
    invoke-direct {v1, p0, v4, v5}, Lf16/qk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 88
    .line 89
    .line 90
    const v4, 0x255653d5

    .line 91
    .line 92
    .line 93
    invoke-static {v4, v1, p4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    shr-int/lit8 v1, v3, 0x3

    .line 98
    .line 99
    and-int/lit8 v1, v1, 0x70

    .line 100
    .line 101
    or-int/lit16 v6, v1, 0x6000

    .line 102
    .line 103
    move v1, p2

    .line 104
    move-object v5, p4

    .line 105
    const/4 v3, 0x0

    .line 106
    const/16 v7, 0x8

    .line 107
    .line 108
    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->B5(Lg98/d;ZLp69/b;Ljava/lang/String;Li9/d;Lh9/m;II)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_2
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 113
    .line 114
    .line 115
    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    if-eqz v0, :cond_3

    .line 120
    .line 121
    new-instance v8, Lf16/d3;

    .line 122
    .line 123
    move p4, p5

    .line 124
    const/16 p5, 0x9

    .line 125
    .line 126
    invoke-direct/range {v8 .. v14}, Lf16/d3;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;IB)V

    .line 127
    .line 128
    .line 129
    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    .line 130
    .line 131
    :cond_3
    return-void
.end method

.method public static final B3(Ljava/lang/String;Lh14/fw;Lh9/m;I)V
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p3

    move-object/from16 v3, p2

    check-cast v3, Lh9/bf;

    const v4, -0x27afe117

    invoke-virtual {v3, v4}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {v3, v0, v2, v2}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    invoke-static {v3, v1, v2, v4}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    invoke-static {v3, v4}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_1

    sget-object v4, Lj6/s;->CF:Lj6/s;

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v4, v5}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v4

    invoke-virtual {v1}, Lh14/fw;->C()Le4/d3;

    move-result-object v5

    invoke-static {v4, v5}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v6

    invoke-static {v3}, Lg90/bg;->G(Lh9/m;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/high16 v4, 0x41a00000    # 20.0f

    :goto_0
    move v10, v4

    goto :goto_1

    :cond_0
    const/4 v4, 0x0

    goto :goto_0

    :goto_1
    const/4 v11, 0x7

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v6 .. v11}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v4

    new-instance v5, Lf16/pp;

    const/16 v6, 0xf

    invoke-direct {v5, v0, v6}, Lf16/pp;-><init>(Ljava/lang/String;B)V

    const v6, -0x3ce91b94

    invoke-static {v6, v5, v3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    const/16 v20, 0x6000

    const/16 v21, 0x3ffe

    move-object/from16 v18, v3

    move-object v3, v4

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v19, 0x0

    invoke-static/range {v3 .. v21}, Lk63/d0;->F(Lj6/w;Lg8/c4;Lm4/cg;Lm4/dl;Lk63/l;ZLp69/b;ZZLp69/b;ZLe0/fl;Lp69/b;ZLp69/j;Lh9/m;III)V

    goto :goto_2

    :cond_1
    move-object/from16 v18, v3

    invoke-virtual/range {v18 .. v18}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual/range {v18 .. v18}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_2

    new-instance v4, Ld64/bp;

    const/4 v5, 0x2

    invoke-direct {v4, v0, v1, v2, v5}, Ld64/bp;-><init>(Ljava/lang/String;Lh14/fw;IB)V

    iput-object v4, v3, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final B4(Ljava/lang/String;Lh14/fw;Lf44/lk;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x1ad4dfd8

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p0, p4, p4}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p3, p1, p4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p3, p2, p4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-static {p3, v4}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    const/4 v6, 0x0

    .line 28
    if-nez p2, :cond_0

    .line 29
    .line 30
    const v0, 0x46e3cfcc

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3, v6}, Lh9/bf;->Z(Z)V

    .line 37
    .line 38
    .line 39
    move-object v0, p0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const v0, -0x6a69a76d

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 45
    .line 46
    .line 47
    new-instance v0, Lf19/g;

    .line 48
    .line 49
    const/4 v1, 0x2

    .line 50
    invoke-direct {v0, v1}, Lf19/g;-><init>(B)V

    .line 51
    .line 52
    .line 53
    invoke-static {p3, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Lp69/j;

    .line 58
    .line 59
    shl-int/lit8 v0, v4, 0x3

    .line 60
    .line 61
    and-int/lit8 v1, v0, 0x70

    .line 62
    .line 63
    or-int/lit16 v5, v1, 0x186

    .line 64
    .line 65
    and-int/lit16 v0, v0, 0x1c00

    .line 66
    .line 67
    or-int/2addr v5, v0

    .line 68
    const-string v1, "thought"

    .line 69
    .line 70
    move-object v0, p2

    .line 71
    move-object v2, p0

    .line 72
    move-object v4, p3

    .line 73
    invoke-virtual/range {v0 .. v5}, Lf44/lk;->C(Ljava/lang/String;Ljava/lang/Object;Lp69/j;Lh9/m;I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Ljava/lang/String;

    .line 78
    .line 79
    if-nez v0, :cond_1

    .line 80
    .line 81
    const v0, -0x6a68e7fa

    .line 82
    .line 83
    .line 84
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 85
    .line 86
    .line 87
    invoke-static {p3, v6}, Lf44/fp;->BN(Lh9/m;I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p3, v6}, Lh9/bf;->Z(Z)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p3, v6}, Lh9/bf;->Z(Z)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    if-eqz v0, :cond_3

    .line 101
    .line 102
    new-instance v8, Lf19/s;

    .line 103
    .line 104
    move p3, p4

    .line 105
    const/4 p4, 0x0

    .line 106
    invoke-direct/range {v8 .. v13}, Lf19/s;-><init>(Ljava/lang/String;Lh14/fw;Lf44/lk;IB)V

    .line 107
    .line 108
    .line 109
    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    .line 110
    .line 111
    return-void

    .line 112
    :cond_1
    const v1, 0x46e3d14f

    .line 113
    .line 114
    .line 115
    invoke-static {p3, v1, v6, v6}, Lh0/ct;->B4(Lh9/bf;IZZ)V

    .line 116
    .line 117
    .line 118
    :goto_0
    sget-object v1, Lh95/c;->F:Lp17/p;

    .line 119
    .line 120
    sget-object v2, Lj6/s;->CF:Lj6/s;

    .line 121
    .line 122
    const/high16 v3, 0x3f800000    # 1.0f

    .line 123
    .line 124
    invoke-static {v2, v3}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {p1}, Lh14/fw;->C()Le4/d3;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-static {v2, v3}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    move-object v5, p3

    .line 137
    const/4 v3, 0x0

    .line 138
    const/4 v4, 0x0

    .line 139
    const/16 v7, 0x18

    .line 140
    .line 141
    invoke-static/range {v0 .. v7}, Lh02/bn;->G(Ljava/lang/String;Lp17/p;Lj6/w;Lp23/c6;Lh95/b4;Lh9/m;II)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_2
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 146
    .line 147
    .line 148
    :goto_1
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    if-eqz v0, :cond_3

    .line 153
    .line 154
    new-instance v8, Lf19/s;

    .line 155
    .line 156
    move p3, p4

    .line 157
    const/4 p4, 0x1

    .line 158
    invoke-direct/range {v8 .. v13}, Lf19/s;-><init>(Ljava/lang/String;Lh14/fw;Lf44/lk;IB)V

    .line 159
    .line 160
    .line 161
    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    .line 162
    .line 163
    :cond_3
    return-void
.end method

.method public static final B5(Lg98/d;ZLp69/b;Ljava/lang/String;Li9/d;Lh9/m;II)V
    .locals 22

    move-object/from16 v8, p5

    check-cast v8, Lh9/bf;

    const v0, 0x1c3f61ce

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v1, p6

    invoke-static {v8, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    move/from16 v3, p7

    invoke-static {v8, v2, v1, v3, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v2, p4

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v20

    move/from16 v0, v20

    invoke-static {v8, v0}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_5

    and-int/lit8 v0, p7, 0x8

    if-eqz v0, :cond_0

    const/16 p3, 0x0

    :cond_0
    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v1, v0, Lj93/x;->DG:J

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v5, v0, :cond_1

    invoke-static {v8}, Ld37/b5;->D(Lh9/bf;)Le2/t;

    move-result-object v5

    :cond_1
    check-cast v5, Le2/s;

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v18, Lj93/b3;->G:Lf3/l;

    move-object/from16 v4, v18

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v9, 0x30

    const/16 v10, 0x1c

    invoke-static/range {v4 .. v10}, Lk51/cx;->J(Lk3/c1;Le2/r;ZZLh9/m;II)Lk51/ct;

    move-result-object v19

    sget-object v9, Lj6/s;->CF:Lj6/s;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v9, v3}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v7

    move-object v0, v9

    const/4 v4, 0x0

    const/4 v13, 0x0

    if-eqz p2, :cond_2

    move-object/from16 v0, v19

    iget-object v10, v0, Lk51/ct;->C:Lj6/w;

    new-instance v15, Ln1/r;

    invoke-direct {v15, v6}, Ln1/r;-><init>(I)V

    move-object v11, v5

    move-object/from16 v16, p2

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/16 v17, 0xc

    invoke-static/range {v10 .. v17}, Lk56/cr;->L(Lj6/w;Le2/s;Ld5/cc;ZLjava/lang/String;Ln1/r;Lp69/b;I)Lj6/w;

    move-result-object v0

    :cond_2
    invoke-interface {v7, v0}, Lj6/w;->TS(Lj6/w;)Lj6/w;

    move-result-object v0

    sget-object v7, Lj6/c;->CF:Lj6/m;

    invoke-static {v7, v6}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v7

    invoke-static {v8, v0, v7}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    sget-object v0, Lj6/c;->JX:Lj6/l;

    sget-object v7, Le4/q;->B:Le4/k;

    const/16 v6, 0x30

    invoke-static {v7, v0, v8, v6}, Le4/dc;->B(Le4/l;Lj6/f;Lh9/m;I)Le4/df;

    move-result-object v0

    invoke-static {v8, v9, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    sget-object v0, Lj6/c;->K2:Lj6/k;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/high16 v12, 0x41400000    # 12.0f

    const/16 v14, 0xb

    invoke-static/range {v9 .. v14}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v10

    sget-object v12, Le4/q;->D:Le4/j;

    invoke-static {v12, v0, v8, v6}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v0

    invoke-static {v8, v10, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    and-int/lit8 v0, v20, 0xe

    shr-int/lit8 v10, v20, 0x6

    and-int/lit8 v10, v10, 0x70

    or-int/2addr v0, v10

    move-object/from16 v6, p3

    move-object/from16 v10, p0

    invoke-static {v10, v6, v4, v8, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->B6(Lg98/d;Ljava/lang/String;Lc26/v;Lh9/m;I)V

    const/4 v6, 0x1

    if-nez p1, :cond_3

    const v0, -0x4f5f8a83

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/high16 v0, 0x40800000    # 4.0f

    invoke-static {v9, v4, v0, v6}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    const/high16 v10, 0x41800000    # 16.0f

    invoke-static {v0, v3, v10}, Le4/dn;->Z(Lj6/w;FF)Lj6/w;

    move-result-object v0

    sget-object v10, Lk3/k;->C:Lk3/bw;

    invoke-static {v0, v1, v2, v10}, Ld5/t;->K(Lj6/w;JLk3/c1;)Lj6/w;

    move-result-object v0

    invoke-static {v0, v8, v4}, Le4/z;->B(Lj6/w;Lh9/m;I)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_3
    const v0, -0x4f5b732c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    :goto_0
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    sget-object v1, Lj6/c;->JZ:Lj6/l;

    sget-object v2, Le4/dh;->B:Le4/dh;

    invoke-virtual {v2, v9, v3, v6}, Le4/dh;->C(Lj6/w;FZ)Lj6/w;

    move-result-object v10

    const/4 v12, 0x0

    const/high16 v14, 0x41c00000    # 24.0f

    const/4 v15, 0x7

    invoke-static/range {v10 .. v15}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v0

    shr-int/lit8 v3, v20, 0x3

    and-int/lit16 v3, v3, 0x1c00

    or-int/lit16 v3, v3, 0x180

    const/16 v10, 0x30

    invoke-static {v7, v1, v8, v10}, Le4/dc;->B(Le4/l;Lj6/f;Lh9/m;I)Le4/df;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    shr-int/lit8 v0, v3, 0x6

    and-int/lit8 v0, v0, 0x70

    or-int/lit8 v0, v0, 0x6

    move-object/from16 v1, p4

    invoke-static {v0, v1, v2, v8, v6}, Le8/l;->B4(ILi9/d;Le4/dh;Lh9/bf;Z)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    if-eqz p2, :cond_4

    const v0, -0x69474e91

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Le4/b3;->B:Le4/b3;

    invoke-virtual {v0, v9}, Le4/b3;->C(Lj6/w;)Lj6/w;

    move-result-object v10

    invoke-static/range {v10 .. v15}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v9

    const/high16 v10, 0x40800000    # 4.0f

    move v12, v10

    const/16 v14, 0xa

    invoke-static/range {v9 .. v14}, Lk56/cr;->BL(Lj6/w;FFFFI)Lj6/w;

    move-result-object v0

    move-object/from16 v1, v18

    invoke-static {v0, v1}, Lk0/l;->D(Lj6/w;Lk3/c1;)Lj6/w;

    move-result-object v0

    move-object/from16 v1, v19

    iget-object v1, v1, Lk51/ct;->B:Lj6/w;

    invoke-interface {v0, v1}, Lj6/w;->TS(Lj6/w;)Lj6/w;

    move-result-object v0

    sget-object v1, Ld5/c7;->B:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld5/cc;

    invoke-static {v0, v5, v1}, Ld5/c7;->B(Lj6/w;Le2/r;Ld5/cc;)Lj6/w;

    move-result-object v0

    invoke-static {v0, v8, v4}, Le4/z;->B(Lj6/w;Lh9/m;I)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_4
    const v0, -0x69410ba6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    :goto_1
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_5
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v21, Le29/c1;

    move/from16 p5, p6

    move/from16 p6, p7

    const/16 p7, 0x5

    invoke-direct/range {v21 .. v29}, Le29/c1;-><init>(Ljava/lang/Object;ZLp51/d;Ljava/lang/Object;Ljava/lang/Object;IIB)V

    move-object/from16 v1, v21

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_6
    return-void
.end method

.method public static final B6(Lg98/d;Ljava/lang/String;Lc26/v;Lh9/m;I)V
    .locals 30

    move-object/from16 v8, p3

    check-cast v8, Lh9/bf;

    const v0, 0x3c63797f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v1, p4

    invoke-static {v8, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    const/4 v3, 0x4

    invoke-static {v8, v2, v1, v3, v0}, Lg51/d;->HC(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p4, 0x1

    sget-object v4, Lh9/l;->B:Lh9/bs;

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int/lit16 v9, v3, -0x381

    goto :goto_0

    :cond_0
    sget-object v5, Lg16/b1;->J:Lg16/b0;

    invoke-static {v8}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    move-result-object v6

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p2

    if-nez v0, :cond_1

    move-object/from16 v0, p2

    if-ne v0, v4, :cond_2

    :cond_1
    const-class v0, Lc26/v;

    invoke-virtual {v6, v0, v5}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc26/v;

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast p2, Lc26/v;

    and-int/lit16 v9, v3, -0x381

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B0()V

    const/16 v1, 0x20

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_3

    if-ne v10, v4, :cond_4

    :cond_3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v10

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v10, Lh9/c6;

    sget-object v0, Lj93/br;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v21

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    const/4 v3, 0x0

    if-nez v0, :cond_5

    if-ne v11, v4, :cond_6

    :cond_5
    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v11

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v11, Lh9/c6;

    invoke-interface {v11}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc29/k;

    invoke-interface {v11}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc29/k;

    sget-object v2, Lc29/k;->CF:Lc29/k;

    const/4 v4, 0x1

    if-eq v0, v2, :cond_7

    const/4 v4, 0x0

    :cond_7
    sget-object v0, Lj6/s;->CF:Lj6/s;

    move-object v6, v8

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/16 v7, 0x16

    invoke-static/range {v0 .. v7}, Lk56/f6;->D(Lj6/w;Ljava/lang/Object;Ljava/lang/Boolean;Lj6/g;ZZLh9/m;I)Lj6/w;

    move-result-object v1

    sget-object v2, Lj6/c;->CK:Lj6/m;

    invoke-static {v2, v3}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v2

    invoke-static {v8, v1, v2}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    const/4 v14, 0x0

    if-eqz p1, :cond_9

    invoke-interface {v10}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_9

    if-eqz v21, :cond_8

    invoke-interface {v11}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc29/k;

    if-eqz v1, :cond_9

    :cond_8
    const v1, -0x27e74797

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_9
    const v1, -0x27eb40e6

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-object v1, v1, Lj93/x;->B:Lj93/s;

    invoke-interface {v1}, Lj93/s;->BQ()J

    move-result-wide v16

    and-int/lit8 v1, v9, 0xe

    or-int/lit16 v1, v1, 0xc30

    move/from16 v19, v1

    sget-object v15, Lg98/l;->CJ:Lg98/l;

    move-object/from16 v12, p0

    move-object/from16 v18, v8

    const/4 v13, 0x0

    const/16 v20, 0x4

    invoke-static/range {v12 .. v20}, Lg98/j;->D(Lg98/d;Ljava/lang/String;Lj6/w;Lg98/l;JLh9/m;II)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_1
    if-eqz p1, :cond_a

    invoke-interface {v10}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_a

    const v1, -0x27e5f59e

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    sget-object v20, Lm1/b0;->CH:Lm1/z;

    const/high16 v1, 0x41a00000    # 20.0f

    invoke-static {v0, v1}, Le4/dn;->W(Lj6/w;F)Lj6/w;

    move-result-object v12

    move/from16 v2, v21

    invoke-virtual {v8, v2}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld71/f0;

    const/4 v4, 0x5

    invoke-direct {v1, v2, v11, v4}, Ld71/f0;-><init>(ZLh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/g;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/hd;

    const/16 v2, 0x1c

    invoke-direct {v1, v10, v2}, Lf16/hd;-><init>(Lh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/g;

    shr-int/lit8 v0, v9, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0x1b0

    move-object/from16 v10, p1

    move-object/from16 v13, p2

    move-object/from16 v25, v8

    move/from16 v26, v0

    const/4 v11, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v27, 0x30

    const v28, 0xf4f0

    invoke-static/range {v10 .. v28}, Lk40/b5;->D(Ljava/lang/Object;Ljava/lang/String;Lj6/w;Lc26/v;Lk9/d;Lk9/d;Lk9/d;Lp69/g;Lp69/g;Lj6/g;Lm1/b1;FLk3/b2;IZLh9/m;III)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_a
    const v0, -0x27e01317

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_2
    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_b
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_c

    new-instance v29, Lf15/kt;

    move/from16 p3, p4

    const/16 p4, 0x1d

    invoke-direct/range {v29 .. v34}, Lf15/kt;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v29

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_c
    return-void
.end method

.method public static final B7(Lj18/dv3;Lf16/p6;Lf36/b7;Lh14/fw;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/k;Lh9/c6;Lf44/lk;Lh9/m;II)V
    .locals 20

    move-object/from16 v8, p11

    sget-object v7, Lh9/bs;->CL:Lh9/bs;

    move-object/from16 v10, p0

    iget-object v11, v10, Lj18/dv3;->CF:Ljava/lang/String;

    check-cast v8, Lh9/bf;

    const v0, -0x16fb0f81

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p12

    invoke-static {v8, v10, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p1

    invoke-static {v8, v14, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    const/4 v15, 0x0

    invoke-static {v8, v1, v3, v15, v0}, Lg51/d;->H0(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v3, v15, v0}, Lg51/d;->G3(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v12

    and-int/lit8 v0, p13, 0x6

    move/from16 v6, p13

    if-nez v0, :cond_1

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v6, 0x2

    if-eqz v0, :cond_0

    const/4 v6, 0x4

    :cond_0
    or-int v6, p13, v6

    :cond_1
    const v0, 0x12492493

    and-int/2addr v0, v12

    const v1, 0x12492492

    if-ne v0, v1, :cond_2

    and-int/lit8 v0, v6, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    and-int/lit8 v0, v12, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p11, p12

    if-eqz v0, :cond_17

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v3, v9, :cond_4

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v3, Lp90/b8;

    const-class v0, Lg12/j;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg12/j;

    const/high16 v0, 0x800000

    invoke-static {v12, v0}, Lg51/r;->D(II)Z

    move-result v0

    const/4 v1, 0x4

    invoke-static {v6, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_5

    if-ne v13, v9, :cond_7

    :cond_5
    const/4 v13, 0x0

    if-eqz p7, :cond_6

    new-instance v13, Lf16/c98;

    move-object v0, v13

    move-object/from16 v1, p10

    move-object/from16 v2, p7

    const/4 v5, 0x4

    invoke-direct/range {v0 .. v5}, Lf16/c98;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    :cond_6
    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v13, Lp69/g;

    if-nez p10, :cond_8

    const v0, -0x4a1a145a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v2, 0x0

    goto :goto_1

    :cond_8
    const v0, -0x4a1a1459

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x20

    invoke-static {v12, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_9

    if-ne v3, v9, :cond_a

    :cond_9
    new-instance v0, Lf19/b9;

    invoke-direct {v0, v14, v10, v15}, Lf19/b9;-><init>(Lf16/p6;Lj18/dv3;B)V

    sget-object v1, Lh9/dl;->B:Lf75/q;

    new-instance v3, Lh9/b3;

    invoke-direct {v3, v7, v0}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v3, Lh9/dq;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    new-instance v0, Lf19/g;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lf19/g;-><init>(B)V

    invoke-static {v8, v15, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    shl-int/lit8 v0, v6, 0x9

    and-int/lit16 v0, v0, 0x1c00

    or-int/lit16 v5, v0, 0x186

    const-string v1, "messages"

    move-object/from16 v0, p10

    move-object v4, v8

    invoke-virtual/range {v0 .. v5}, Lf44/lk;->C(Ljava/lang/String;Ljava/lang/Object;Lp69/j;Lh9/m;I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-nez v2, :cond_b

    const v0, -0x9e2f1c2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8, v15}, Lf44/fp;->BN(Lh9/m;I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_18

    new-instance v19, Lf19/bb;

    move/from16 p12, p13

    const/16 p13, 0x0

    invoke-direct/range {v19 .. v33}, Lf19/bb;-><init>(Lj18/dv3;Lf16/p6;Lf36/b7;Lh14/fw;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/k;Lh9/c6;Lf44/lk;IIB)V

    :goto_0
    move-object/from16 v0, v19

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_b
    const v0, -0x10d5cf6c

    invoke-static {v8, v0, v15, v15}, Lh0/ct;->B4(Lh9/bf;IZZ)V

    :goto_1
    new-instance v0, Ld93/h;

    move-object v1, v14

    move-object/from16 v3, p2

    move-object/from16 v4, p4

    move-object/from16 v5, p10

    invoke-direct/range {v0 .. v5}, Ld93/h;-><init>(Lf16/p6;Ljava/util/List;Lf36/b7;Lp69/g;Lf44/lk;)V

    const v2, -0x1efe0047

    invoke-static {v2, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v5

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_c

    sget-object v3, Lf19/cg;->CF:Lf19/cg;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v3, Lp70/m;

    check-cast v3, Lp69/j;

    shr-int/lit8 v0, v12, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0x180

    shl-int/lit8 v2, v12, 0x3

    and-int/lit8 v2, v2, 0x70

    or-int/2addr v0, v2

    invoke-static {v14, v10, v3, v8, v0}, Lf16/cq3;->CM(Lf16/p6;Ljava/lang/Object;Lp69/j;Lh9/m;I)Lj18/ch;

    move-result-object v4

    const/16 v0, 0x20

    invoke-static {v12, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/4 v11, 0x1

    if-nez v0, :cond_d

    if-ne v3, v9, :cond_e

    :cond_d
    new-instance v0, Lf19/b9;

    invoke-direct {v0, v14, v10, v11}, Lf19/b9;-><init>(Lf16/p6;Lj18/dv3;B)V

    sget-object v2, Lh9/dl;->B:Lf75/q;

    new-instance v3, Lh9/b3;

    invoke-direct {v3, v7, v0}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e
    check-cast v3, Lh9/dq;

    if-eqz v4, :cond_f

    iget-boolean v0, v4, Lj18/ch;->KS:Z

    if-eq v0, v11, :cond_12

    :cond_f
    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_10

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_13

    :cond_10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_11
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_13

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/d04;

    instance-of v2, v0, Lj18/b01;

    if-eqz v2, :cond_11

    check-cast v0, Lj18/b01;

    iget-boolean v0, v0, Lj18/b01;->LK:Z

    if-eqz v0, :cond_11

    :cond_12
    const/4 v0, 0x1

    goto :goto_2

    :cond_13
    const/4 v0, 0x0

    :goto_2
    invoke-static {v0, v8}, Lk67/bc_;->BD(ZLh9/m;)Z

    move-result v16

    new-instance v18, Lf19/b;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    if-eqz v4, :cond_14

    iget-boolean v0, v4, Lj18/ch;->KT:Z

    const/4 v7, 0x1

    if-eq v0, v11, :cond_15

    :cond_14
    const/4 v7, 0x0

    :cond_15
    new-instance v0, Lf16/cn8;

    move-object/from16 v2, p10

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    invoke-direct/range {v0 .. v5}, Lf16/cn8;-><init>(Lf16/p6;Lf44/lk;Lp69/g;Lp69/b;Li9/d;)V

    const v1, 0x23c58d9a

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    move-object/from16 v1, v18

    invoke-direct {v1, v6, v7, v0}, Lf19/b;-><init>(Ljava/util/List;ZLp69/k;)V

    if-nez v16, :cond_16

    const/16 v18, 0x0

    :cond_16
    sget-object v0, Lf36/b3;->C:Lh9/b7;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    sget-object v1, Lf36/ff;->C:Lh9/b7;

    invoke-virtual {v1, v13}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v1

    filled-new-array {v0, v1}, [Lh9/cs;

    move-result-object v0

    new-instance v9, Ld54/bp9;

    move-object/from16 v11, p9

    move-object v12, v14

    move-object v13, v10

    move-object/from16 v14, p3

    move-object v15, v5

    move-object/from16 v16, p8

    move-object/from16 v17, p10

    const/16 v10, 0xf

    invoke-direct/range {v9 .. v18}, Ld54/bp9;-><init>(BLh9/c6;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    const v1, -0x43850c41

    invoke-static {v1, v9, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x30

    invoke-static {v0, v1, v8, v2}, Lh9/j;->D([Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_3

    :cond_17
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_18

    new-instance v19, Lf19/bb;

    move/from16 p12, p13

    const/16 p13, 0x1

    invoke-direct/range {v19 .. v33}, Lf19/bb;-><init>(Lj18/dv3;Lf16/p6;Lf36/b7;Lh14/fw;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/k;Lh9/c6;Lf44/lk;IIB)V

    goto/16 :goto_0

    :cond_18
    return-void
.end method

.method public static final B8(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;Lf16/p6;Lh14/fw;Lp69/j;Ljava/lang/Boolean;Lf19/dk;Lh9/m;I)V
    .locals 25

    move-object/from16 v8, p6

    check-cast v8, Lh9/bf;

    const v0, 0x63e222c1

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p7

    move-object/from16 v10, p0

    invoke-static {v8, v10, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p4

    invoke-static {v8, v2, v1, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v7, p5

    const/4 v2, 0x0

    invoke-static {v8, v7, v1, v2, v0}, Lg51/d;->HP(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v9

    invoke-static {v8, v9}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p6, p7

    if-eqz v0, :cond_e

    const-class v0, Lh95/b9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lh95/b9;

    const-class v0, Lg12/j;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lg12/j;

    iget-object v14, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;->JX:Lf16/b95;

    iget-object v13, v14, Lf16/b95;->B:Ljava/lang/String;

    iget-object v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;->JZ:Lf16/dt2;

    sget-object v1, Lf16/dt2;->CG:Lf16/dt2;

    if-ne v0, v1, :cond_0

    const v0, -0x774d592d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lf16/b93;->B:Ljava/util/List;

    new-instance v0, Lf36/n8;

    invoke-static {v13}, Lf16/dp7;->Q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lf36/n8;-><init>(Ljava/lang/String;)V

    and-int/lit16 v1, v9, 0x380

    or-int/lit8 v19, v1, 0x30

    move-object v9, v0

    move-object/from16 v11, p2

    move-object/from16 v18, v8

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x1f8

    invoke-static/range {v9 .. v20}, Lf36/jx;->BF(Lf36/nd;Lp69/b;Lh14/fw;Lj6/w;Lk67/cb;Lp69/k;Ljava/lang/Boolean;Ljava/lang/String;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_f

    new-instance v24, Lf19/bh;

    const/16 p7, 0x0

    invoke-direct/range {v24 .. v32}, Lf19/bh;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;Lf16/p6;Lh14/fw;Lp69/j;Ljava/lang/Boolean;Lf19/dk;IB)V

    move-object/from16 v1, v24

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    const v0, -0x774acbff

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    invoke-static {v8}, Lj77/w;->BL(Lh9/m;)Lp69/g;

    move-result-object v22

    invoke-static {v8}, Lg35/k;->B(Lh9/m;)Lg35/j;

    move-result-object v21

    invoke-static {v8}, Lf36/jx;->C3(Lh9/m;)Lf36/mp;

    move-result-object v15

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v5, Lh9/l;->B:Lh9/bs;

    if-ne v3, v5, :cond_1

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v3, Lh9/c6;

    and-int/lit8 v6, v9, 0xe

    const/4 v11, 0x4

    if-eq v6, v11, :cond_2

    and-int/lit8 v0, v9, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_4

    if-ne v4, v5, :cond_7

    :cond_4
    const/4 v0, 0x0

    if-eqz p5, :cond_5

    iget-object v0, v7, Lf19/dk;->CF:Lf36/pj;

    invoke-virtual {v0}, Lf36/pj;->B()Lf36/nd;

    move-result-object v0

    :cond_5
    const/4 v1, 0x1

    if-nez v0, :cond_6

    const/4 v1, 0x0

    :cond_6
    invoke-static {v1, v8}, Ld37/b5;->G(ZLh9/bf;)Lh9/cj;

    move-result-object v4

    :cond_7
    check-cast v4, Lh9/c6;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_8

    const v0, -0xc1b076e

    const v1, 0x7f140830

    invoke-static {v8, v0, v1, v8, v2}, Ld37/b5;->Q(Lh9/bf;IILh9/bf;Z)Ljava/lang/String;

    move-result-object v23

    goto :goto_0

    :cond_8
    const v0, -0x77449e84

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    const/16 v23, 0x0

    :goto_0
    if-eq v6, v11, :cond_9

    and-int/lit8 v0, v9, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_a

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_9
    const/4 v1, 0x1

    :cond_a
    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    const/16 v1, 0x20

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v18

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v19

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/16 v1, 0x800

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v21

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v22

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_b

    if-ne v10, v5, :cond_c

    :cond_b
    new-instance v10, Lcom/anthropic/claude/code/remote/bottomsheet/h;

    move-object/from16 v11, p0

    move-object/from16 v12, p1

    move-object/from16 v16, v4

    move-object/from16 v17, v3

    move-object/from16 v20, p3

    invoke-direct/range {v10 .. v22}, Lcom/anthropic/claude/code/remote/bottomsheet/h;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;Lf16/p6;Ljava/lang/String;Lf16/b95;Lf36/mp;Lh9/c6;Lh9/c6;Lh95/b9;Lg12/j;Lp69/j;Lg35/j;Lp69/g;)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v10, Lf36/n0;

    move-object v3, v10

    move-object/from16 v4, p2

    move-object/from16 v6, p4

    const/4 v5, 0x0

    const/high16 v11, 0x70000

    if-nez p5, :cond_d

    const v0, -0x7734713a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit16 v0, v9, 0x380

    shl-int/lit8 v1, v9, 0x3

    and-int/2addr v1, v11

    or-int v9, v0, v1

    move-object v2, v13

    move-object/from16 v7, v23

    invoke-static/range {v2 .. v9}, Lf36/jx;->BD(Ljava/lang/Object;Lf36/n0;Lh14/fw;Lj6/w;Ljava/lang/Boolean;Ljava/lang/String;Lh9/m;I)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_f

    new-instance v24, Lf19/bh;

    const/16 p7, 0x1

    invoke-direct/range {v24 .. v32}, Lf19/bh;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;Lf16/p6;Lh14/fw;Lp69/j;Ljava/lang/Boolean;Lf19/dk;IB)V

    move-object/from16 v1, v24

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_d
    const v0, -0x77322b5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    iget-object v2, v7, Lf19/dk;->CF:Lf36/pj;

    and-int/lit16 v0, v9, 0x380

    shl-int/lit8 v1, v9, 0x3

    and-int/2addr v1, v11

    or-int v9, v0, v1

    move-object/from16 v7, v23

    const/16 v10, 0x18

    invoke-static/range {v2 .. v10}, Lf36/jx;->BB(Lf36/pj;Lf36/n0;Lh14/fw;Lj6/w;Ljava/lang/Boolean;Ljava/lang/String;Lh9/m;II)V

    goto :goto_1

    :cond_e
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_f

    new-instance v24, Lf19/bh;

    const/16 p7, 0x2

    invoke-direct/range {v24 .. v32}, Lf19/bh;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;Lf16/p6;Lh14/fw;Lp69/j;Ljava/lang/Boolean;Lf19/dk;IB)V

    move-object/from16 v1, v24

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_f
    return-void
.end method

.method public static final B9(Lj18/dv3;Lf16/p6;ZLh9/m;)Li9/d;
    .locals 9

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x1ddb2e5d

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lh9/l;->B:Lh9/bs;

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    sget-object v0, Lf19/cj;->CF:Lf19/cj;

    .line 18
    .line 19
    invoke-virtual {p3, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    check-cast v0, Lp70/m;

    .line 23
    .line 24
    check-cast v0, Lp69/j;

    .line 25
    .line 26
    const/16 v1, 0x180

    .line 27
    .line 28
    invoke-static {p1, p0, v0, p3, v1}, Lf16/cq3;->CM(Lf16/p6;Ljava/lang/Object;Lp69/j;Lh9/m;I)Lj18/ch;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const/4 v7, 0x0

    .line 33
    if-eqz v3, :cond_6

    .line 34
    .line 35
    iget-boolean v0, v3, Lj18/ch;->KS:Z

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Lf16/p6;->BC8()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    :cond_1
    const/4 v3, 0x0

    .line 46
    :cond_2
    if-eqz v3, :cond_6

    .line 47
    .line 48
    iget-object v1, v3, Lj18/ch;->JX:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p1}, Lf16/p6;->ZD()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const/4 v0, 0x0

    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    iget-object v0, p1, Lf16/p6;->MR:Lf33/p;

    .line 58
    .line 59
    invoke-virtual {v0, v2, v1}, Lf33/p;->B(Ljava/lang/String;Ljava/lang/String;)Lf33/n;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :cond_3
    if-nez v0, :cond_4

    .line 64
    .line 65
    invoke-virtual {p3, v7}, Lh9/bf;->Z(Z)V

    .line 66
    .line 67
    .line 68
    return-object v7

    .line 69
    :cond_4
    invoke-virtual {p1}, Lf16/p6;->ZD()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-object v4, v3, Lj18/ch;->K3:Lj18/cn;

    .line 74
    .line 75
    sget-object v5, Lj18/cn;->CF:Lj18/cn;

    .line 76
    .line 77
    const/4 v2, 0x1

    .line 78
    if-eq v4, v5, :cond_5

    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    :cond_5
    invoke-virtual {p1}, Lf16/p6;->ZM()Lj18/d59;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-static {v4}, Lf16/cm;->BZ(Lj18/d59;)Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    invoke-virtual {p3, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    or-int/2addr v5, v6

    .line 98
    invoke-virtual {p3, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    or-int/2addr v5, v6

    .line 103
    new-instance v6, Lf16/df4;

    .line 104
    .line 105
    const/4 v8, 0x7

    .line 106
    invoke-direct {v6, p1, v3, v0, v8}, Lf16/df4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 107
    .line 108
    .line 109
    invoke-static {p3, v5, v6}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    check-cast v5, Lp69/b;

    .line 114
    .line 115
    move v3, p2

    .line 116
    move-object v6, p3

    .line 117
    invoke-static/range {v0 .. v7}, Lf04/f0;->BK(Lf33/n;Ljava/lang/String;ZZZLp69/b;Lh9/m;I)Li9/d;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {p3, v7}, Lh9/bf;->Z(Z)V

    .line 122
    .line 123
    .line 124
    return-object v0

    .line 125
    :cond_6
    invoke-virtual {p3, v7}, Lh9/bf;->Z(Z)V

    .line 126
    .line 127
    .line 128
    return-object v7
.end method

.method public static final BB(Lj18/lz;Ljava/util/List;ZLjava/util/Map;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lh9/m;)Lh14/d9;
    .locals 12

    .line 1
    iget-object v6, p0, Lj18/lz;->K1:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p0}, Lf16/dq6;->W(Lj18/lz;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    :cond_0
    const/4 v4, 0x0

    .line 16
    :cond_1
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    if-nez v4, :cond_3

    .line 20
    .line 21
    move-object/from16 v8, p8

    .line 22
    .line 23
    check-cast v8, Lh9/bf;

    .line 24
    .line 25
    const v0, 0x3bb692cb

    .line 26
    .line 27
    .line 28
    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    .line 29
    .line 30
    .line 31
    invoke-static {v6, p1, v8}, Lf36/b02;->DQ(Ljava/util/List;Ljava/util/List;Lh9/m;)Ljava/util/ArrayList;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v8}, Lf36/b02;->DR(Lh9/m;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v4, Lf36/x5;

    .line 40
    .line 41
    const/16 v5, 0xf

    .line 42
    .line 43
    invoke-direct {v4, v5}, Lf36/x5;-><init>(B)V

    .line 44
    .line 45
    .line 46
    invoke-static {v8, v2, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Lp69/g;

    .line 51
    .line 52
    const/16 v5, 0x1e

    .line 53
    .line 54
    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-static {v4}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    const v0, 0x7f1403f5

    .line 65
    .line 66
    .line 67
    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    :cond_2
    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    move-object/from16 v0, p8

    .line 76
    .line 77
    check-cast v0, Lh9/bf;

    .line 78
    .line 79
    const v1, 0x2b375ffc

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v2}, Lh9/bf;->Z(Z)V

    .line 86
    .line 87
    .line 88
    :goto_0
    invoke-virtual {p0}, Lj18/lz;->B39()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    move-object/from16 v1, p8

    .line 93
    .line 94
    invoke-static {v0, v1}, Lf36/b02;->D0(ILh9/m;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {v4, v0}, Le8/l;->B8(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast p8, Lh9/bf;

    .line 103
    .line 104
    invoke-virtual/range {p8 .. p8}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sget-object v4, Lh9/l;->B:Lh9/bs;

    .line 109
    .line 110
    move-object/from16 v8, p8

    .line 111
    .line 112
    if-ne v0, v4, :cond_7

    .line 113
    .line 114
    if-eqz v6, :cond_4

    .line 115
    .line 116
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_6

    .line 121
    .line 122
    :cond_4
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_6

    .line 131
    .line 132
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Lj18/dv3;

    .line 137
    .line 138
    iget-object v5, v0, Lj18/dv3;->CL:Lj18/dv2;

    .line 139
    .line 140
    sget-object v6, Lj18/dv2;->CF:Lj18/dv2;

    .line 141
    .line 142
    if-eq v5, v6, :cond_5

    .line 143
    .line 144
    invoke-static {v0}, Lf16/dp7;->H(Lj18/dv3;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    if-eqz v0, :cond_5

    .line 149
    .line 150
    const/4 v7, 0x1

    .line 151
    :cond_6
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    :cond_7
    check-cast v0, Ljava/lang/Boolean;

    .line 159
    .line 160
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    new-instance v9, Ld51/bz;

    .line 165
    .line 166
    move-object v10, p0

    .line 167
    move-object v11, p1

    .line 168
    move-object/from16 p0, p7

    .line 169
    .line 170
    move p1, p2

    .line 171
    move-object p2, p3

    .line 172
    move-object/from16 p3, p6

    .line 173
    .line 174
    const/16 p6, 0x6

    .line 175
    .line 176
    invoke-direct/range {v9 .. v18}, Ld51/bz;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 177
    .line 178
    .line 179
    const v0, 0x1830b56d

    .line 180
    .line 181
    .line 182
    invoke-static {v0, v9, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 183
    .line 184
    .line 185
    move-result-object p4

    .line 186
    new-instance v0, Lh14/d9;

    .line 187
    .line 188
    move v9, v4

    .line 189
    const/4 v4, 0x0

    .line 190
    const/4 v5, 0x0

    .line 191
    const/4 v6, 0x0

    .line 192
    const/4 v7, 0x0

    .line 193
    const/4 v8, 0x0

    .line 194
    const/4 v10, 0x0

    .line 195
    const/4 v11, 0x0

    .line 196
    const/4 p0, 0x0

    .line 197
    const/4 p1, 0x0

    .line 198
    const/4 p2, 0x0

    .line 199
    const/4 p3, 0x0

    .line 200
    const p5, 0x3fe7e

    .line 201
    .line 202
    .line 203
    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    .line 204
    .line 205
    .line 206
    return-object v0
.end method

.method public static final BC(Lg32/j;Lh14/h3;Lf16/p6;Lf19/dk;Lp90/b8;Lh9/m;II)Lh14/d9;
    .locals 31

    move-object/from16 v8, p5

    move-object/from16 v10, p3

    and-int/lit8 v0, p7, 0x8

    const/4 v3, 0x1

    if-eqz v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    and-int/lit8 v0, p7, 0x10

    if-eqz v0, :cond_1

    const/4 v10, 0x0

    :cond_1
    and-int/lit8 v0, p7, 0x20

    if-eqz v0, :cond_2

    const/16 p4, 0x0

    :cond_2
    move-object/from16 v7, p2

    iget-object v0, v7, Lf16/p6;->B54:Lf33/nq;

    invoke-virtual {v0}, Lf33/nq;->S()Lf33/nw;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    iget-object v1, v0, Lf33/nw;->B:Lj18/bp2;

    :cond_3
    invoke-virtual/range {p2 .. p2}, Lf16/p6;->ZM()Lj18/d59;

    move-result-object v0

    invoke-static {v1, v0}, Lf33/lm;->B(Lj18/bp2;Lj18/d59;)Lj18/bp2;

    move-result-object v12

    const/4 v6, 0x0

    if-nez v12, :cond_8

    check-cast v8, Lh9/bf;

    const v0, -0x23e125f2    # -1.788512E17f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, p6, 0x70

    xor-int/lit8 v0, v0, 0x30

    move-object/from16 v4, p1

    const/16 v1, 0x20

    const/4 v3, 0x1

    if-le v0, v1, :cond_4

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    and-int/lit8 v0, p6, 0x30

    if-eq v0, v1, :cond_5

    const/4 v3, 0x0

    :cond_5
    and-int/lit8 v0, p6, 0xe

    xor-int/lit8 v0, v0, 0x6

    move-object/from16 v5, p0

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-le v0, v2, :cond_6

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_6
    and-int/lit8 v0, p6, 0x6

    if-eq v0, v2, :cond_7

    const/4 v1, 0x0

    :cond_7
    or-int/2addr v1, v3

    new-instance v0, Lf19/c8;

    const/4 v2, 0x1

    invoke-direct {v0, v4, v5, v2}, Lf19/c8;-><init>(Lh14/h3;Lg32/j;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    return-object v6

    :cond_8
    check-cast v8, Lh9/bf;

    const v0, -0x23dc1109

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v9, v7, Lf16/p6;->BB1:Lf34/p;

    const/4 v1, 0x3

    if-eqz v10, :cond_9

    const v0, -0x1281dc6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v10, Lf19/dk;->CN:Lk67/cb;

    const/16 v2, 0x8

    const/4 v4, 0x2

    invoke-static {v0, v6, v8, v2, v4}, Lk67/cd;->G(Lk67/cb;ILh9/m;II)Lk67/cg;

    move-result-object v0

    iget-object v4, v0, Lk67/cg;->C:Le6/b8;

    :goto_0
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_9
    const v0, -0x1281c73

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v6, v6, v8, v6, v1}, Le6/bc_;->B(IILh9/m;II)Le6/b8;

    move-result-object v4

    goto :goto_0

    :goto_1
    const/4 v11, 0x0

    if-eqz v10, :cond_a

    iget-object v11, v10, Lf19/dk;->CK:Lh9/cj;

    :cond_a
    sget-object v5, Lh9/l;->B:Lh9/bs;

    if-nez v11, :cond_c

    const v0, -0x23d9c656

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v5, :cond_b

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v11

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v11, Lh9/c6;

    :goto_2
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_c
    const v0, -0x128122b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_2

    :goto_3
    const/4 v13, 0x0

    if-eqz v10, :cond_d

    iget-object v13, v10, Lf19/dk;->CL:Lg3/w;

    :cond_d
    if-nez v13, :cond_f

    const v0, -0x23d7a491

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v5, :cond_e

    new-instance v13, Lg3/w;

    invoke-direct {v13, v6, v1}, Lg3/w;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e
    check-cast v13, Lg3/w;

    :goto_4
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_f
    const v0, -0x127ffb7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_4

    :goto_5
    move/from16 v14, p6

    const/16 v2, 0x100

    if-eqz v3, :cond_12

    const v0, -0x23d69668

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit16 v0, v14, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/4 v1, 0x1

    if-le v0, v2, :cond_10

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    :cond_10
    and-int/lit16 v0, v14, 0x180

    if-eq v0, v2, :cond_11

    const/4 v1, 0x0

    :cond_11
    new-instance v0, Lf16/tp;

    const/16 v2, 0x9

    invoke-direct {v0, v7, v2}, Lf16/tp;-><init>(Lf16/p6;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    const-string v1, "code.diff_base_picker_viewed"

    const/4 v2, 0x6

    invoke-static {v1, v0, v8, v2}, Ll01/b;->C(Ljava/lang/String;Lp69/g;Lh9/m;I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_12
    const v0, -0x23d26926

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit16 v0, v14, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/4 v1, 0x1

    if-le v0, v2, :cond_13

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_14

    :cond_13
    and-int/lit16 v0, v14, 0x180

    if-eq v0, v2, :cond_14

    const/4 v1, 0x0

    :cond_14
    new-instance v0, Lf16/tp;

    const/16 v2, 0xa

    invoke-direct {v0, v7, v2}, Lf16/tp;-><init>(Lf16/p6;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8}, Lf07/bs;->F(Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    :goto_6
    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v3, v0

    const/high16 v0, 0x70000

    and-int/2addr v0, v14

    const/high16 v2, 0x30000

    xor-int/2addr v0, v2

    move-object/from16 v7, p4

    const/4 v1, 0x1

    const/high16 v15, 0x20000

    if-le v0, v15, :cond_15

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16

    :cond_15
    and-int v0, p6, v2

    if-eq v0, v15, :cond_16

    const/4 v1, 0x0

    :cond_16
    or-int/2addr v1, v3

    new-instance v0, Lf16/p4;

    const/16 v2, 0x14

    invoke-direct {v0, v9, v12, v7, v2}, Lf16/p4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v12, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    if-nez v10, :cond_17

    const v0, -0x23c8fdcf

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/ls;

    const/16 v2, 0x16

    invoke-direct {v1, v9, v2}, Lf16/ls;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v12, v0, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_7

    :cond_17
    const v0, -0x23c581b6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v5, :cond_18

    invoke-static {v8}, Ld37/b5;->M(Lh9/bf;)Ljava/lang/Object;

    move-result-object v3

    :cond_18
    const v0, 0xe000

    and-int/2addr v0, v14

    xor-int/lit16 v0, v0, 0x6000

    const/4 v1, 0x1

    const/16 v2, 0x4000

    if-le v0, v2, :cond_19

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a

    :cond_19
    and-int/lit16 v0, v14, 0x6000

    if-eq v0, v2, :cond_1a

    const/4 v1, 0x0

    :cond_1a
    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf16/t1;

    const/16 v2, 0x17

    invoke-direct {v1, v10, v3, v9, v2}, Lf16/t1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v10, v0, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    :goto_7
    const v0, 0x7f1403e4

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v3

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v15, v0, Lg98/c;->JB:Lg98/d;

    invoke-interface {v11}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const v1, 0x7f1407c5

    if-eqz v0, :cond_1b

    const v1, 0x7f1412f5

    :cond_1b
    invoke-static {v1, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v16

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/cr8;

    const/16 v2, 0x19

    invoke-direct {v1, v11, v2}, Lf16/cr8;-><init>(Lh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Lp69/b;

    new-instance v14, Lg82/l;

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v30, 0x7ffc

    invoke-direct/range {v14 .. v30}, Lg82/l;-><init>(Lg98/d;Ljava/lang/String;Lj6/w;ZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp69/j;Ljava/lang/Object;Lp69/k;Lp69/b;I)V

    new-instance v15, Ld98/x7;

    move-object/from16 v16, v9

    move-object/from16 v17, v12

    move-object/from16 v18, p2

    move-object/from16 v19, v10

    move-object/from16 v20, p4

    move-object/from16 v21, p1

    move-object/from16 v22, p0

    move-object/from16 v23, v4

    move-object/from16 v24, v13

    move-object/from16 v25, v11

    invoke-direct/range {v15 .. v25}, Ld98/x7;-><init>(Lf34/p;Lj18/bp2;Lf16/p6;Lf19/dk;Lp90/b8;Lh14/h3;Lg32/j;Le6/b8;Lg3/w;Lh9/c6;)V

    const v0, 0x67c22317

    invoke-static {v0, v15, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v29

    new-instance v13, Lh14/d9;

    move-object/from16 v19, v14

    move-object v14, v3

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const v30, 0x3ff5e

    invoke-direct/range {v13 .. v30}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    return-object v13
.end method

.method public static final BD(Lg32/j;Lh14/h3;Lf16/p6;Lh9/m;I)Lh14/d9;
    .locals 14

    move-object/from16 v0, p3

    move-object/from16 v1, p2

    iget-object v1, v1, Lf16/p6;->BB0:Lf33/lx;

    invoke-virtual {v1}, Lf33/lx;->C()Lf33/lp;

    move-result-object v12

    const/4 v4, 0x0

    if-eqz v12, :cond_0

    iget-object v1, v12, Lf33/lp;->D:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    check-cast v0, Lh9/bf;

    const v1, 0x76680d9

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    new-instance v1, Lh14/d9;

    const v2, 0x7f1404fc

    invoke-static {v2, v0}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v2

    new-instance v10, Lf16/j4;

    move-object/from16 v11, p2

    move-object v13, p1

    const/4 p1, 0x5

    invoke-direct/range {v10 .. v15}, Lf16/j4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v3, 0x7f228a38

    invoke-static {v3, v10, v0}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object p3

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 p0, 0x0

    const/4 p1, 0x0

    const/16 p2, 0x0

    const p4, 0x3ff7e

    invoke-direct/range {v1 .. v18}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v0, v4}, Lh9/bf;->Z(Z)V

    return-object v1

    :cond_0
    check-cast v0, Lh9/bf;

    const v1, 0x763011e

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    and-int/lit8 v1, p4, 0x70

    xor-int/lit8 v1, v1, 0x30

    const/16 v2, 0x20

    const/4 v3, 0x1

    if-le v1, v2, :cond_1

    invoke-virtual {v0, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    :cond_1
    and-int/lit8 v1, p4, 0x30

    if-eq v1, v2, :cond_2

    const/4 v3, 0x0

    :cond_2
    and-int/lit8 v1, p4, 0xe

    xor-int/lit8 v1, v1, 0x6

    const/4 v2, 0x1

    const/4 v5, 0x4

    if-le v1, v5, :cond_3

    invoke-virtual {v0, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    :cond_3
    and-int/lit8 v1, p4, 0x6

    if-eq v1, v5, :cond_4

    const/4 v2, 0x0

    :cond_4
    or-int/2addr v2, v3

    new-instance v1, Lf19/c8;

    const/4 v3, 0x2

    invoke-direct {v1, p1, p0, v3}, Lf19/c8;-><init>(Lh14/h3;Lg32/j;B)V

    invoke-static {v0, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/j;

    sget-object v2, Lp51/b2;->B:Lp51/b2;

    invoke-static {v0, v2, v1}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v0, v4}, Lh9/bf;->Z(Z)V

    return-object v4
.end method

.method public static final BF(Lf16/p6;Lp69/b;Lh9/m;)Li9/d;
    .locals 4

    check-cast p2, Lh9/bf;

    const v0, -0x146c9f6c

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    iget-object v0, p0, Lf16/p6;->VT:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    return-object v2

    :cond_0
    const/4 v3, 0x0

    if-eqz p1, :cond_1

    invoke-static {p0}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BJ(Lf16/p6;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lf16/p6;->XD()I

    move-result v3

    :cond_1
    invoke-static {p0}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BK(Lf16/p6;)Lf34/fq;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v1, p0, Lf16/p6;->BB0:Lf33/lx;

    invoke-virtual {v1}, Lf33/lx;->M()Z

    move-result v1

    invoke-virtual {p0, v0, v1}, Lf16/p6;->QN(Lf34/fq;Z)Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    :cond_2
    const/4 v1, 0x0

    :cond_3
    if-nez v3, :cond_4

    if-nez v1, :cond_4

    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    return-object v2

    :cond_4
    new-instance v0, Lf19/w;

    invoke-direct {v0, v1, v3, p0, p1}, Lf19/w;-><init>(ZILf16/p6;Lp69/b;)V

    const v1, -0x13d60322

    invoke-static {v1, v0, p2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    return-object v0
.end method

.method public static final BG(Lf16/p6;Lh14/h3;Lp69/b;)Lcom/anthropic/claude/code/remote/bottomsheet/j;
    .locals 1

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/j;

    invoke-direct {v0, p0, p1, p2}, Lcom/anthropic/claude/code/remote/bottomsheet/j;-><init>(Lf16/p6;Lh14/h3;Lp69/b;)V

    return-object v0
.end method

.method public static final BH(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;Lj10/b;Ljava/lang/String;Lf16/p6;Lh14/h3;Lp69/b;Li9/d;Lh9/m;I)Lh14/d9;
    .locals 9

    and-int/lit8 v0, p8, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v2, 0x4

    if-le v0, v2, :cond_0

    move-object/from16 v0, p7

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p8, 0x6

    const/4 v1, 0x0

    if-ne v0, v2, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    move-object/from16 v3, p7

    check-cast v3, Lh9/bf;

    invoke-virtual {v3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v8

    if-nez v1, :cond_3

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v8, v0, :cond_4

    :cond_3
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3, v8}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v8, Ljava/util/List;

    invoke-virtual {p1}, Lj10/b;->getFileName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lk33/h;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v3, Lcom/anthropic/claude/code/remote/bottomsheet/l;

    invoke-direct {v3, p1, p2}, Lcom/anthropic/claude/code/remote/bottomsheet/l;-><init>(Lj10/b;Ljava/lang/String;)V

    const/4 v4, 0x0

    if-eqz p2, :cond_5

    new-instance v4, Lcom/anthropic/claude/code/remote/bottomsheet/m;

    move-object v5, p3

    move-object v6, p4

    move-object v7, p0

    move-object p0, p2

    move-object p2, p5

    invoke-direct/range {v4 .. v11}, Lcom/anthropic/claude/code/remote/bottomsheet/m;-><init>(Lf16/p6;Lh14/h3;Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;Ljava/util/List;Ljava/lang/String;Lj10/b;Lp69/b;)V

    :cond_5
    new-instance v0, Lh14/d9;

    new-instance v2, Ld71/q8;

    const/4 v5, 0x2

    invoke-direct {v2, v8, p6, v5}, Ld71/q8;-><init>(Ljava/util/List;Li9/d;B)V

    move-object/from16 v5, p7

    const v6, 0x7d0ed356

    invoke-static {v6, v2, v5}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object p7

    move-object v6, v4

    move-object v4, v3

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 p0, 0x1

    const/4 p1, 0x0

    const/4 p2, 0x0

    const/4 p3, 0x0

    const/4 p4, 0x0

    const/4 p5, 0x0

    const/4 p6, 0x0

    const p8, 0x3fe56

    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    return-object v0
.end method

.method public static final BJ(Lf16/p6;)Z
    .locals 1

    invoke-virtual {p0}, Lf16/p6;->BD8()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lf16/p6;->B80()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lf16/p6;->B85()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final BK(Lf16/p6;)Lf34/fq;
    .locals 3

    iget-object v2, p0, Lf16/p6;->BB0:Lf33/lx;

    invoke-virtual {v2}, Lf33/lx;->J()Lf34/fr;

    move-result-object v0

    instance-of v1, v0, Lf34/fq;

    if-eqz v1, :cond_0

    check-cast v0, Lf34/fq;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    iget-object p0, p0, Lf16/p6;->B54:Lf33/nq;

    invoke-virtual {p0}, Lf33/nq;->R()Lf34/fq;

    move-result-object v0

    invoke-virtual {v2}, Lf33/lx;->M()Z

    move-result v1

    if-eqz v1, :cond_1

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0

    :cond_2
    return-object v0
.end method

.method public static final BL(Lf19/cs;)Ljava/lang/String;
    .locals 3

    instance-of v0, p0, Lf19/cr;

    if-eqz v0, :cond_0

    check-cast p0, Lf19/cr;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_2

    iget-object v0, p0, Lf19/cr;->B:Lf16/dr0;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Lf16/dr0;->GS()Lj18/dv3;

    move-result-object v2

    if-eqz v2, :cond_2

    iget-object v0, v2, Lj18/dv3;->CL:Lj18/dv2;

    sget-object v1, Lj18/dv2;->CF:Lj18/dv2;

    if-ne v0, v1, :cond_1

    const/4 v2, 0x0

    :cond_1
    if-eqz v2, :cond_2

    invoke-static {v2}, Lf16/dp7;->H(Lj18/dv3;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final BM(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;)I
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskList;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$RenderedRead;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewThinking;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$NextStepRecordDetail;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PlanView;

    if-nez v0, :cond_2

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundTasksDetail;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundTasksDetail;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundWorkflow;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundShellOutput;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewCode;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ChannelMessage;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ChannelEvents;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SelectText;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$FullMessage;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SideChat;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$InitChecklist;

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WaitingMessages;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WaitingMessages;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Closed;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Closed;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PermissionModeSelection;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOptions;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOptions;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$LaunchOption;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Connectors;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Connectors;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Tags;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Tags;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TagValues;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectory;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectory;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryDetail;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryDetailById;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryNames;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorAccountKind;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ModelSelection;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$EffortSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$EffortSelection;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BuyCredits;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ShareSession;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ShareSession;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffBaseSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffBaseSelection;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffCommitSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffCommitSelection;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentPdf;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentPdf;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ScheduleTaskDetails;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionPullRequests;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionPullRequests;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionArtifacts;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionArtifacts;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionDetails;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionDetails;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionStatus;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionStatus;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionRepositories;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionRepositories;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionDebugDetails;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionDebugDetails;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x3

    return v0

    :cond_1
    const/4 v0, 0x2

    return v0

    :cond_2
    const/4 v0, 0x1

    return v0
.end method

.method public static final BN(Lf16/p6;Lf36/lf;)Lf19/dc;
    .locals 3

    new-instance v2, Lf19/dc;

    iget-boolean v0, p0, Lf16/p6;->BB4:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    iget-object v0, p0, Lf16/p6;->BB5:Lf36/lf;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    new-instance v0, Lf19/b1;

    invoke-direct {v0, p1, p0}, Lf19/b1;-><init>(Lf36/lf;Lf16/p6;)V

    invoke-direct {v2, v1, v0}, Lf19/dc;-><init>(ZLf19/b1;)V

    return-object v2
.end method

.method public static final BP(Lf16/b95;Lf16/p6;Lh14/h3;)V
    .locals 3

    iget-object v0, p0, Lf16/b95;->B:Ljava/lang/String;

    invoke-static {v0}, Lf16/b93;->D(Ljava/lang/String;)Lf16/dt3;

    move-result-object v2

    sget-object v0, Lf16/dt1;->CH:Lf16/dt1;

    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    instance-of v0, v2, Lf16/dt2;

    if-eqz v0, :cond_2

    new-instance v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;

    check-cast v2, Lf16/dt2;

    invoke-direct {v1, p0, v2}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;-><init>(Lf16/b95;Lf16/dt2;)V

    :cond_0
    if-eqz v1, :cond_1

    invoke-virtual {p2, v1}, Lh14/h3;->X(Ljava/lang/Object;)V

    return-void

    :cond_1
    invoke-virtual {p1}, Lf16/p6;->QV()V

    iget-object v0, p1, Lf16/p6;->BF3:Ll88/cr;

    invoke-virtual {v0, p0}, Ll88/cr;->CT(Lf16/b95;)V

    iget-object p1, p1, Lf16/p6;->BF2:Lf33/pc;

    invoke-virtual {p1}, Lf33/pc;->J()V

    return-void

    :cond_2
    invoke-static {}, Lo80/k;->X()V

    return-void
.end method

.method public static final BQ(Lf16/p6;Lh14/h3;ZLh9/bf;I)Ljava/util/List;
    .locals 11

    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_0

    const/4 p2, 0x1

    :cond_0
    invoke-static {p0, p3}, Lf36/vw;->CH(Lf16/p6;Lh9/m;)I

    move-result v0

    const/4 v1, 0x2

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v9, 0x0

    if-ne v0, v1, :cond_2

    const v0, 0x2c882b99

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p0}, Lf16/p6;->W1()Lj18/b45;

    move-result-object v3

    if-nez v3, :cond_1

    iget-object v0, p0, Lf16/p6;->BB7:Lf33/xs;

    invoke-virtual {v0}, Lf33/xs;->G()Lj18/b45;

    move-result-object v3

    :cond_1
    invoke-virtual {p0}, Lf16/p6;->B86()Z

    move-result v0

    invoke-virtual {p0}, Lf16/p6;->BC0()Z

    move-result v1

    invoke-static {v3, v0, v1}, Lf07/bs;->BL(Lj18/b45;ZZ)Lg98/d;

    move-result-object v1

    const v0, 0x7f1408a0

    invoke-static {v0, p3}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Lf16/p6;->B86()Z

    move-result v0

    invoke-static {v3, v0}, Lf07/bs;->B2(Lj18/b45;Z)I

    move-result v0

    invoke-static {v0, p3}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0}, Lf16/p6;->BD0()Z

    move-result v8

    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v3, Le00/g1;

    const/16 v7, 0x1a

    invoke-direct {v3, p1, v7}, Le00/g1;-><init>(Lh14/h3;B)V

    invoke-static {p3, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    new-instance p4, Le33/p;

    move-object v0, p4

    const/4 v7, 0x0

    const/16 v10, 0x77b8

    invoke-direct/range {v0 .. v10}, Le33/p;-><init>(Lg98/d;Ljava/lang/String;Lp69/b;Li9/d;Ljava/lang/String;Ljava/lang/String;ZZLp69/b;I)V

    invoke-virtual {p3, v4}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_2
    const v0, 0x2c9091fb

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, v4}, Lh9/bf;->Z(Z)V

    const/4 p4, 0x0

    :goto_0
    const v0, 0x5af8296d

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    iget-object v3, p0, Lf16/p6;->PH:Le73/r;

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {p3, p2}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {p3, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le93/t;

    invoke-direct {v1, p2, v3}, Le93/t;-><init>(ZLe73/r;)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v3, v5, v0, p3}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-virtual {v3}, Le73/r;->F()Z

    move-result v0

    const/4 v8, 0x0

    if-nez v0, :cond_3

    invoke-virtual {p3, v4}, Lh9/bf;->Z(Z)V

    const/4 p2, 0x0

    goto :goto_1

    :cond_3
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v1, v0, Lg98/c;->LK:Lg98/d;

    const v0, 0x7f140d09

    invoke-static {v0, p3}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, p3}, Ld75/j;->B2(Le73/r;Lh9/m;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3}, Le73/r;->J()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/lit8 v7, v0, 0x1

    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v3, Le00/g1;

    const/16 v10, 0x19

    invoke-direct {v3, p1, v10}, Le00/g1;-><init>(Lh14/h3;B)V

    invoke-static {p3, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    new-instance p2, Le33/p;

    move-object v0, p2

    const/16 v10, 0x7bb8

    invoke-direct/range {v0 .. v10}, Le33/p;-><init>(Lg98/d;Ljava/lang/String;Lp69/b;Li9/d;Ljava/lang/String;Ljava/lang/String;ZZLp69/b;I)V

    invoke-virtual {p3, v4}, Lh9/bf;->Z(Z)V

    :goto_1
    iget-object p0, p0, Lf16/p6;->Z5:Lf33/v0;

    invoke-virtual {p0}, Lf33/v0;->C()Lf33/pl;

    move-result-object v3

    if-nez v3, :cond_4

    const v0, -0xf00ea19

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, v4}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto :goto_4

    :cond_4
    const v0, -0xf00ea18

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v3, Lf33/pl;->D:Lj18/xq;

    invoke-static {v0}, Lf07/b3;->BB(Lj18/xq;)Lg98/d;

    move-result-object v1

    iget-object v2, v3, Lf33/pl;->B:Ljava/lang/String;

    iget-object v0, v3, Lf33/pl;->C:Ljava/lang/String;

    if-nez v0, :cond_5

    const v0, -0x103d652f

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    :goto_2
    invoke-virtual {p3, v9}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_5
    const v4, -0x103d652e

    invoke-virtual {p3, v4}, Lh9/bf;->CD(I)V

    new-instance v4, Lf16/pp;

    const/16 v5, 0x12

    invoke-direct {v4, v0, v5}, Lf16/pp;-><init>(Ljava/lang/String;B)V

    const v0, -0x6f4581fa

    invoke-static {v0, v4, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v4

    goto :goto_2

    :goto_3
    iget-object v5, v3, Lf33/pl;->F:Ljava/lang/String;

    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v3, Le00/g1;

    const/16 v7, 0x17

    invoke-direct {v3, p1, v7}, Le00/g1;-><init>(Lh14/h3;B)V

    invoke-static {p3, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    new-instance v0, Le33/p;

    const/4 v7, 0x0

    const/16 v10, 0x7f98

    invoke-direct/range {v0 .. v10}, Le33/p;-><init>(Lg98/d;Ljava/lang/String;Lp69/b;Li9/d;Ljava/lang/String;Ljava/lang/String;ZZLp69/b;I)V

    invoke-virtual {p3, v9}, Lh9/bf;->Z(Z)V

    :goto_4
    filled-new-array {p4, p2, v0}, [Le33/p;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public static final BR(Ljava/lang/String;Lj18/b38;Ljava/lang/String;Lj18/ns;Lp69/g;Lh9/m;)Lh14/d9;
    .locals 12

    .line 1
    new-instance v0, Lh14/d9;

    .line 2
    .line 3
    move-object/from16 v3, p5

    .line 4
    .line 5
    const v1, 0x7f140768

    .line 6
    .line 7
    .line 8
    invoke-static {v1, v3}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v6, Lg82/n;

    .line 13
    .line 14
    new-instance v2, Lf16/pp;

    .line 15
    .line 16
    const/16 v4, 0x10

    .line 17
    .line 18
    invoke-direct {v2, p2, v4}, Lf16/pp;-><init>(Ljava/lang/String;B)V

    .line 19
    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-direct {v6, v2, v4}, Lg82/n;-><init>(Lp69/j;Lp69/k;)V

    .line 23
    .line 24
    .line 25
    new-instance v10, Lf16/cn8;

    .line 26
    .line 27
    move-object v11, p0

    .line 28
    move-object/from16 p0, p4

    .line 29
    .line 30
    invoke-direct/range {v10 .. v15}, Lf16/cn8;-><init>(Ljava/lang/String;Lp69/g;Lj18/b38;Ljava/lang/String;Lj18/ns;)V

    .line 31
    .line 32
    .line 33
    const v2, 0x5afa1691

    .line 34
    .line 35
    .line 36
    invoke-static {v2, v10, v3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    const/4 v2, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x0

    .line 46
    const/4 v10, 0x0

    .line 47
    const/4 v11, 0x0

    .line 48
    const/4 p0, 0x0

    .line 49
    const/4 p1, 0x0

    .line 50
    const/4 p2, 0x0

    .line 51
    const/4 p3, 0x0

    .line 52
    const p5, 0x3ffde

    .line 53
    .line 54
    .line 55
    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    .line 56
    .line 57
    .line 58
    return-object v0
.end method

.method public static final BS(Lf33/c51;Lh9/c6;Lh9/m;)Lh14/d9;
    .locals 15

    .line 1
    new-instance v0, Lh14/d9;

    .line 2
    .line 3
    iget-object v1, p0, Lf33/c51;->C:Ljava/lang/String;

    .line 4
    .line 5
    new-instance v2, Lf16/qk;

    .line 6
    .line 7
    move-object/from16 v3, p1

    .line 8
    .line 9
    const/16 v4, 0x14

    .line 10
    .line 11
    invoke-direct {v2, p0, v3, v4}, Lf16/qk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 12
    .line 13
    .line 14
    move-object/from16 v3, p2

    .line 15
    .line 16
    const v4, 0x7ee0da6b

    .line 17
    .line 18
    .line 19
    invoke-static {v4, v2, v3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v11, 0x0

    .line 33
    const/4 v12, 0x0

    .line 34
    const/4 v13, 0x0

    .line 35
    const/4 v14, 0x0

    .line 36
    const/4 p0, 0x0

    .line 37
    const p2, 0x3ff7e

    .line 38
    .line 39
    .line 40
    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public static final BT(Lj18/ch;Lj18/dv3;Lf16/p6;Lh9/m;)Lh14/d9;
    .locals 14

    move-object/from16 v8, p3

    iget-object v3, p0, Lj18/ch;->JX:Ljava/lang/String;

    check-cast v8, Lh9/bf;

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v6, Lh9/l;->B:Lh9/bs;

    const/4 v11, 0x0

    if-nez v0, :cond_0

    if-ne v4, v6, :cond_1

    :cond_0
    invoke-static {v11, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v4

    :cond_1
    check-cast v4, Lh9/cf;

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_2

    if-ne v5, v6, :cond_3

    :cond_2
    new-instance v5, Lf44/lk;

    invoke-direct {v5}, Lf44/lk;-><init>()V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v5, Lf44/lk;

    iget-object v0, p0, Lj18/ch;->K3:Lj18/cn;

    sget-object v1, Lj18/cn;->CF:Lj18/cn;

    move-object/from16 v10, p2

    if-ne v0, v1, :cond_4

    const v0, 0x7470a21f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v4}, Lh9/cf;->N()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v8, v3, v0}, Lh9/bf;->BK(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const v1, 0x4e142773    # 6.2140333E8f

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf16/vc;

    const/16 v2, 0xa

    invoke-direct {v1, v10, p0, v2}, Lf16/vc;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v11}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_4
    const v0, 0x7472b76b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v6, p0, Lj18/ch;->KK:Ljava/lang/String;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf11/c6;

    const/16 v2, 0x19

    invoke-direct {v1, v10, p0, v2}, Lf11/c6;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v3, v6, v0, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_0
    invoke-static {p1, v8, v11}, Lf16/cq3;->BN(Lj18/dv3;Lh9/m;I)Ljava/lang/String;

    move-result-object v7

    new-instance v0, Lf15/r0;

    const/16 v1, 0x15

    invoke-direct {v0, p0, v1}, Lf15/r0;-><init>(Ljava/lang/Object;B)V

    const v1, -0x6859fd1b

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v9

    invoke-virtual {v5}, Lf44/lk;->F()Li9/d;

    move-result-object v3

    iget-object v0, v10, Lf16/p6;->X2:Lf16/dl6;

    invoke-virtual {v0}, Lf16/dl6;->B()Z

    move-result v0

    if-nez v0, :cond_5

    const/4 v3, 0x0

    :cond_5
    const/4 v10, 0x0

    if-eqz v3, :cond_6

    new-instance v10, Lg82/m;

    const/4 v0, 0x3

    invoke-direct {v10, v0, v11, v3}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    :cond_6
    new-instance v0, Lf16/cn8;

    move-object v1, p0

    move-object v2, p1

    move-object/from16 v3, p2

    const/4 v6, 0x3

    invoke-direct/range {v0 .. v6}, Lf16/cn8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x1eb5a9df

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object p2

    new-instance v0, Lh14/d9;

    move-object v1, v7

    move-object v5, v9

    move-object v6, v10

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 p0, 0x0

    const/4 p1, 0x0

    const p3, 0x3ff4e

    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    return-object v0
.end method

.method public static BV(Lj18/dv3;Lj18/dv3;Lj18/ch;I)Li9/d;
    .locals 4

    and-int/lit8 v0, p3, 0x1

    if-eqz v0, :cond_0

    move-object p1, p0

    :cond_0
    and-int/lit8 v0, p3, 0x2

    if-eqz v0, :cond_1

    const/4 p2, 0x0

    :cond_1
    iget-object v0, p0, Lj18/dv3;->CL:Lj18/dv2;

    sget-object v1, Lj18/dv2;->CG:Lj18/dv2;

    if-ne v0, v1, :cond_2

    invoke-static {p1}, Lf16/dq6;->V(Lj18/dv3;)I

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    const/4 v2, 0x1

    if-eqz p2, :cond_4

    iget-boolean v0, p2, Lj18/ch;->KD:Z

    if-ne v0, v2, :cond_4

    iget-object v0, p2, Lj18/ch;->K3:Lj18/cn;

    invoke-virtual {v0}, Lj18/cn;->B()Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    const/4 v0, 0x0

    return-object v0

    :cond_4
    new-instance v0, Lf16/cs1;

    const/16 v1, 0x8

    invoke-direct {v0, p2, p0, v1}, Lf16/cs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v1, Li9/d;

    const v3, -0x2c58056a

    invoke-direct {v1, v3, v0, v2}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    return-object v1
.end method

.method public static final BW(Lj18/dv3;Li9/d;Lf16/p6;Li9/d;Ljava/util/List;Li9/d;Lh9/m;I)Lh14/d9;
    .locals 10

    and-int/lit8 v0, p7, 0x8

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 v0, p7, 0x10

    if-eqz v0, :cond_1

    invoke-static {p0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p4

    :cond_1
    iget-object v0, p0, Lj18/dv3;->CF:Ljava/lang/String;

    move-object/from16 v9, p6

    const/4 v2, 0x0

    invoke-static {p0, v9, v2}, Lf16/cq3;->BN(Lj18/dv3;Lh9/m;I)Ljava/lang/String;

    move-result-object p0

    iget-object v1, p2, Lf16/p6;->X2:Lf16/dl6;

    invoke-virtual {v1}, Lf16/dl6;->B()Z

    move-result v1

    invoke-static {v0, p0, v1, v9, v2}, Lf44/ll;->BW(Ljava/lang/String;Ljava/lang/String;ZLh9/m;I)Lf16/db4;

    move-result-object v4

    iget-object v7, v4, Lf16/db4;->CG:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v0, v4, Lf16/db4;->CH:Ljava/lang/Object;

    check-cast v0, Lp69/j;

    const/4 v6, 0x0

    if-eqz v0, :cond_2

    new-instance v6, Lg82/m;

    const/4 v1, 0x3

    invoke-direct {v6, v1, v2, v0}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    :cond_2
    move-object v3, v9

    check-cast v3, Lh9/bf;

    if-nez p3, :cond_3

    const v0, 0x2f4d7659

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    const/4 v8, 0x0

    :goto_0
    invoke-virtual {v3, v2}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_3
    const v0, 0x2f4d765a

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld98/bm0;

    const/4 v1, 0x4

    invoke-direct {v0, p3, v1}, Ld98/bm0;-><init>(Lp69/k;B)V

    const v1, -0x79fb9d65

    invoke-static {v1, v0, v3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v8

    goto :goto_0

    :goto_1
    new-instance v0, Lf16/j4;

    move-object v1, p4

    move-object v2, p2

    move-object v3, p5

    const/4 v5, 0x6

    invoke-direct/range {v0 .. v5}, Lf16/j4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x177aa723

    invoke-static {v1, v0, v9}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object p6

    new-instance v0, Lh14/d9;

    move-object v1, v7

    move-object v5, p1

    move-object p4, v8

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 p0, 0x0

    const/4 p1, 0x0

    const/4 p2, 0x0

    const/4 p3, 0x0

    const/4 p5, 0x0

    const p7, 0x2ff4e

    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    return-object v0
.end method

.method public static BX(Lh14/d9;Lf33/m5;Lp69/b;ZI)Lh14/d9;
    .locals 11

    and-int/lit8 v0, p4, 0x2

    if-eqz v0, :cond_0

    new-instance p2, Lc26/b5;

    const/16 v0, 0xd

    invoke-direct {p2, v0}, Lc26/b5;-><init>(B)V

    :cond_0
    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    new-instance v8, Ld52/c;

    move-object v9, p1

    move-object v10, p2

    move p1, p3

    const/16 p2, 0x10

    invoke-direct/range {v8 .. v13}, Ld52/c;-><init>(Ljava/lang/Object;Lp69/b;Ljava/lang/Object;ZB)V

    new-instance v9, Li9/d;

    const v0, -0x4f281ca4

    const/4 v1, 0x1

    invoke-direct {v9, v0, v8, v1}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    move-object v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const v10, 0x3ffff

    invoke-static/range {v0 .. v10}, Lh14/d9;->B(Lh14/d9;Ljava/lang/String;Lg82/p;Lg82/p;Li9/d;ZZLp69/b;ZLp69/k;I)Lh14/d9;

    move-result-object v0

    return-object v0
.end method

.method public static final BZ(Lh14/d9;)Lh14/d9;
    .locals 11

    new-instance v0, Le00/lb;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Le00/lb;-><init>(Lh14/d9;B)V

    new-instance v9, Li9/d;

    const v2, 0x51642e92

    invoke-direct {v9, v2, v0, v1}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    move-object v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const v10, 0x3ffff

    invoke-static/range {v0 .. v10}, Lh14/d9;->B(Lh14/d9;Ljava/lang/String;Lg82/p;Lg82/p;Li9/d;ZZLp69/b;ZLp69/k;I)Lh14/d9;

    move-result-object v0

    return-object v0
.end method

.method public static final C(IILe32/t;Ljava/util/List;ZLh9/m;I)V
    .locals 9

    .line 1
    check-cast p5, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x46875b03

    .line 4
    .line 5
    .line 6
    invoke-virtual {p5, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p5, p0, p6, p6}, Lg51/d;->C(Ljava/lang/Object;III)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p5, p1, p6, v0}, Lg51/d;->S(Ljava/lang/Object;III)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p5, p2, p6, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-static {p5, p3, p6, v2, v0}, Lg51/d;->HH(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-static {p5, v1, p6, v2, v0}, Lg51/d;->CP(Ljava/lang/Object;ZIII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {p5, p4, p6, v2, v0}, Lg51/d;->D6(Ljava/lang/Object;ZIII)I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    invoke-static {p5, v5}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    if-lt p0, p1, :cond_0

    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    :cond_0
    if-eqz v0, :cond_1

    .line 46
    .line 47
    const v1, 0x7e8db909

    .line 48
    .line 49
    .line 50
    invoke-virtual {p5, v1}, Lh9/bf;->CD(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p5, v2}, Lh9/bf;->Z(Z)V

    .line 54
    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const v1, 0x7e8e484a

    .line 59
    .line 60
    .line 61
    invoke-virtual {p5, v1}, Lh9/bf;->CD(I)V

    .line 62
    .line 63
    .line 64
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const v3, 0x7f140b6d

    .line 73
    .line 74
    .line 75
    invoke-static {v3, v1, p5}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {p5, v2}, Lh9/bf;->Z(Z)V

    .line 80
    .line 81
    .line 82
    :goto_0
    iget-object v2, p2, Le32/t;->D:Lp69/b;

    .line 83
    .line 84
    iget-object v3, p2, Le32/t;->C:Lp69/b;

    .line 85
    .line 86
    iget-object v4, p2, Le32/t;->B:Lp69/b;

    .line 87
    .line 88
    shl-int/lit8 v8, v5, 0x6

    .line 89
    .line 90
    const/high16 v5, 0x1ff0000

    .line 91
    .line 92
    and-int/2addr v8, v5

    .line 93
    move-object v5, p3

    .line 94
    move v6, p4

    .line 95
    move-object v7, p5

    .line 96
    invoke-static/range {v0 .. v8}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->D(ZLjava/lang/String;Lp69/b;Lp69/b;Lp69/b;Ljava/util/List;ZLh9/m;I)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    invoke-virtual {p5}, Lh9/bf;->C4()V

    .line 101
    .line 102
    .line 103
    :goto_1
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_3

    .line 108
    .line 109
    new-instance v8, Lf19/b0;

    .line 110
    .line 111
    move p5, p6

    .line 112
    invoke-direct/range {v8 .. v14}, Lf19/b0;-><init>(IILe32/t;Ljava/util/List;ZI)V

    .line 113
    .line 114
    .line 115
    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    .line 116
    .line 117
    :cond_3
    return-void
.end method

.method public static final C0(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;Lf16/p6;Lf19/dk;Li9/d;Lh9/m;I)Lh14/d9;
    .locals 12

    .line 1
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;->JX:Lf16/b95;

    .line 2
    .line 3
    and-int/lit8 v0, p5, 0x4

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    const/4 v4, 0x0

    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    iget-object v4, p2, Lf19/dk;->CG:Lh9/cj;

    .line 12
    .line 13
    :cond_1
    sget-object v8, Lh9/l;->B:Lh9/bs;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v4, :cond_4

    .line 17
    .line 18
    move-object/from16 v5, p4

    .line 19
    .line 20
    check-cast v5, Lh9/bf;

    .line 21
    .line 22
    const v0, 0x2880df5e

    .line 23
    .line 24
    .line 25
    invoke-virtual {v5, v0}, Lh9/bf;->CD(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v5, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {v5}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    if-ne v4, v8, :cond_3

    .line 39
    .line 40
    :cond_2
    invoke-static {v2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v5, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_3
    check-cast v4, Lh9/c6;

    .line 48
    .line 49
    invoke-virtual {v5, v2}, Lh9/bf;->Z(Z)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    move-object/from16 v0, p4

    .line 54
    .line 55
    check-cast v0, Lh9/bf;

    .line 56
    .line 57
    const v1, -0x59883d0a

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v2}, Lh9/bf;->Z(Z)V

    .line 64
    .line 65
    .line 66
    :goto_0
    const/4 v5, 0x0

    .line 67
    if-eqz p2, :cond_5

    .line 68
    .line 69
    iget-object v5, p2, Lf19/dk;->CH:Lh9/cj;

    .line 70
    .line 71
    :cond_5
    if-nez v5, :cond_8

    .line 72
    .line 73
    move-object/from16 v6, p4

    .line 74
    .line 75
    check-cast v6, Lh9/bf;

    .line 76
    .line 77
    const v0, 0x288285dd

    .line 78
    .line 79
    .line 80
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v6, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    invoke-virtual {v6}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    if-nez v0, :cond_6

    .line 92
    .line 93
    if-ne v5, v8, :cond_7

    .line 94
    .line 95
    :cond_6
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 96
    .line 97
    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v6, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_7
    check-cast v5, Lh9/c6;

    .line 105
    .line 106
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_8
    move-object/from16 v0, p4

    .line 111
    .line 112
    check-cast v0, Lh9/bf;

    .line 113
    .line 114
    const v1, -0x59883004

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v2}, Lh9/bf;->Z(Z)V

    .line 121
    .line 122
    .line 123
    :goto_1
    const/4 v7, 0x0

    .line 124
    if-eqz p2, :cond_9

    .line 125
    .line 126
    iget-object v7, p2, Lf19/dk;->CJ:Lh9/cj;

    .line 127
    .line 128
    :cond_9
    if-nez v7, :cond_c

    .line 129
    .line 130
    move-object/from16 v6, p4

    .line 131
    .line 132
    check-cast v6, Lh9/bf;

    .line 133
    .line 134
    const v0, 0x288437dd

    .line 135
    .line 136
    .line 137
    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v6, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    invoke-virtual {v6}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    if-nez v0, :cond_a

    .line 149
    .line 150
    if-ne v7, v8, :cond_b

    .line 151
    .line 152
    :cond_a
    invoke-static {v2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    invoke-virtual {v6, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    :cond_b
    check-cast v7, Lh9/c6;

    .line 160
    .line 161
    invoke-virtual {v6, v2}, Lh9/bf;->Z(Z)V

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_c
    move-object/from16 v0, p4

    .line 166
    .line 167
    check-cast v0, Lh9/bf;

    .line 168
    .line 169
    const v1, -0x59882223

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v2}, Lh9/bf;->Z(Z)V

    .line 176
    .line 177
    .line 178
    :goto_2
    iget-object v0, v3, Lf16/b95;->B:Ljava/lang/String;

    .line 179
    .line 180
    invoke-static {v0}, Lf16/dp7;->Q(Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    iget-object v6, v3, Lf16/b95;->B:Ljava/lang/String;

    .line 185
    .line 186
    iget-object v0, v3, Lf16/b95;->C:Lj18/bl1;

    .line 187
    .line 188
    sget-object v1, Lj18/bl1;->JX:Lj18/bl1;

    .line 189
    .line 190
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-nez v0, :cond_d

    .line 195
    .line 196
    const/4 v6, 0x0

    .line 197
    :cond_d
    move-object/from16 v3, p4

    .line 198
    .line 199
    check-cast v3, Lh9/bf;

    .line 200
    .line 201
    if-nez v6, :cond_e

    .line 202
    .line 203
    const v0, 0x2887c88b

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v3, v2}, Lh9/bf;->Z(Z)V

    .line 210
    .line 211
    .line 212
    const/4 v9, 0x0

    .line 213
    goto :goto_3

    .line 214
    :cond_e
    const v0, 0x2887c88c

    .line 215
    .line 216
    .line 217
    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    .line 218
    .line 219
    .line 220
    new-instance v0, Lf16/pp;

    .line 221
    .line 222
    const/16 v1, 0x14

    .line 223
    .line 224
    invoke-direct {v0, v6, v1}, Lf16/pp;-><init>(Ljava/lang/String;B)V

    .line 225
    .line 226
    .line 227
    const v1, 0x3b494fbc

    .line 228
    .line 229
    .line 230
    invoke-static {v1, v0, v3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    invoke-virtual {v3, v2}, Lh9/bf;->Z(Z)V

    .line 235
    .line 236
    .line 237
    :goto_3
    new-instance v10, Lg82/n;

    .line 238
    .line 239
    new-instance v0, Lf16/db3;

    .line 240
    .line 241
    const/16 v1, 0x8

    .line 242
    .line 243
    invoke-direct {v0, v4, v7, v5, v1}, Lf16/db3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 244
    .line 245
    .line 246
    invoke-direct {v10, v0, v2}, Lg82/n;-><init>(Lp69/j;Lp69/k;)V

    .line 247
    .line 248
    .line 249
    new-instance v0, Ld55/g0;

    .line 250
    .line 251
    move-object v1, p3

    .line 252
    move-object v2, p1

    .line 253
    move-object v3, p0

    .line 254
    move-object v6, p2

    .line 255
    const/16 v8, 0x10

    .line 256
    .line 257
    invoke-direct/range {v0 .. v8}, Ld55/g0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 258
    .line 259
    .line 260
    move-object/from16 v1, p4

    .line 261
    .line 262
    const v2, 0x4820fac3

    .line 263
    .line 264
    .line 265
    invoke-static {v2, v0, v1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 266
    .line 267
    .line 268
    move-result-object p4

    .line 269
    new-instance v0, Lh14/d9;

    .line 270
    .line 271
    move-object v1, v11

    .line 272
    move-object v5, v9

    .line 273
    move-object v6, v10

    .line 274
    const/4 v2, 0x0

    .line 275
    const/4 v3, 0x0

    .line 276
    const/4 v4, 0x0

    .line 277
    const/4 v7, 0x0

    .line 278
    const/4 v8, 0x0

    .line 279
    const/4 v9, 0x1

    .line 280
    const/4 v10, 0x0

    .line 281
    const/4 v11, 0x0

    .line 282
    const/4 p0, 0x0

    .line 283
    const/4 p1, 0x0

    .line 284
    const/4 p2, 0x0

    .line 285
    const/4 p3, 0x0

    .line 286
    const p5, 0x3fe4e

    .line 287
    .line 288
    .line 289
    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    .line 290
    .line 291
    .line 292
    return-object v0
.end method

.method public static final D(ZLjava/lang/String;Lp69/b;Lp69/b;Lp69/b;Ljava/util/List;ZLh9/m;I)V
    .locals 26

    move-object/from16 v8, p7

    check-cast v8, Lh9/bf;

    const v0, -0x20394fc1

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v0, p0

    move/from16 v4, p8

    invoke-static {v8, v0, v4, v4}, Lg51/d;->G(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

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

    invoke-static {v8, v1, v4, v0}, Lg51/d;->HM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {v8, v2, v4, v3, v0}, Lg51/d;->DN(Ljava/lang/Object;ZIII)I

    move-result v0

    move/from16 v1, p6

    invoke-static {v8, v1, v4, v3, v0}, Lg51/d;->F5(Ljava/lang/Object;ZIII)I

    move-result v6

    invoke-static {v8, v6}, Lg51/d;->JB(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_7

    sget-object v0, Lh13/t;->F:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v18

    sget v0, Lh12/c;->H:F

    new-instance v4, Le4/m;

    new-instance v1, Lf62/bs;

    const/16 v5, 0x9

    invoke-direct {v1, v5}, Lf62/bs;-><init>(B)V

    invoke-direct {v4, v0, v2, v1}, Le4/m;-><init>(FZLe4/n;)V

    const/high16 v13, 0x41800000    # 16.0f

    if-eqz v18, :cond_0

    const/4 v13, 0x0

    :cond_0
    sget-object v9, Lj6/s;->CF:Lj6/s;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x7

    invoke-static/range {v9 .. v14}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v0

    sget-object v1, Lj6/c;->K1:Lj6/k;

    invoke-static {v4, v1, v8, v3}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    if-nez p6, :cond_1

    const v0, -0x7bad0dc7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    goto/16 :goto_1

    :cond_1
    move-object/from16 v21, v8

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    if-eqz v18, :cond_2

    const v0, -0x7bad0a26

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, 0x7f14276a

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v10

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v13, v0, Lg98/c;->F0:Lg98/d;

    shr-int/lit8 v0, v6, 0x9

    and-int/lit8 v22, v0, 0x70

    shl-int/lit8 v0, v6, 0xf

    const/high16 v1, 0x70000

    and-int/2addr v0, v1

    or-int v22, v0, v22

    move-object/from16 v11, p4

    move/from16 v15, p0

    const/4 v14, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x1fd4

    invoke-static/range {v10 .. v24}, Lh03/c1;->D(Ljava/lang/String;Lp69/b;Lj6/w;Lg98/d;Ljava/lang/Boolean;ZLh0/fp;Lk3/c1;Le4/cz;IILh9/m;III)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    goto/16 :goto_1

    :cond_2
    const v0, 0x60f63e5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v4, Le4/m;

    new-instance v0, Lf62/bs;

    invoke-direct {v0, v5}, Lf62/bs;-><init>(B)V

    const/high16 v1, 0x41400000    # 12.0f

    invoke-direct {v4, v1, v2, v0}, Le4/m;-><init>(FZLe4/n;)V

    invoke-interface/range {p5 .. p5}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/high16 v1, 0x41800000    # 16.0f

    if-nez v0, :cond_3

    sget v1, Lh12/c;->B:F

    :cond_3
    const/4 v0, 0x2

    invoke-static {v9, v1, v3, v0}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v0, v7}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    sget-object v1, Lj6/c;->JX:Lj6/l;

    const/4 v5, 0x6

    invoke-static {v4, v1, v8, v5}, Le4/dc;->B(Le4/l;Lj6/f;Lh9/m;I)Le4/df;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    sget-object v10, Le4/dh;->B:Le4/dh;

    move/from16 v13, p0

    const-wide/16 v18, 0x0

    const/16 v23, 0x1e0

    if-eqz p2, :cond_4

    const v0, 0x1ac3f1a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v0, v0, Lg98/c;->BK:Lg98/d;

    invoke-static {v0, v8, v3}, Lg98/w;->B(Lg98/d;Lh9/m;I)Lk9/d;

    move-result-object v11

    const v0, 0x7f142768

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v9, v7, v2}, Le4/dh;->C(Lj6/w;FZ)Lj6/w;

    move-result-object v15

    shl-int/lit8 v0, v6, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v22, v0, 0x8

    shl-int/lit8 v0, v6, 0x3

    and-int/lit16 v0, v0, 0x1c00

    or-int v22, v22, v0

    move-object/from16 v14, p2

    invoke-static/range {v11 .. v23}, Lg86/cl;->C(Lk9/d;Ljava/lang/String;ZLp69/b;Lj6/w;Lg86/c;Le4/cz;JFLh9/m;II)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_4
    const v0, 0x1b119a5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_0
    sget-object v4, Lg98/d;->F:Lg98/c;

    iget-object v0, v4, Lg98/c;->G0:Lg98/d;

    invoke-static {v0, v8, v3}, Lg98/w;->B(Lg98/d;Lh9/m;I)Lk9/d;

    move-result-object v11

    const v0, 0x7f14276b

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v9, v7, v2}, Le4/dh;->C(Lj6/w;FZ)Lj6/w;

    move-result-object v15

    shl-int/lit8 v0, v6, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v5, v0, 0x8

    and-int/lit16 v0, v6, 0x1c00

    or-int v22, v5, v0

    move-object/from16 v14, p3

    invoke-static/range {v11 .. v23}, Lg86/cl;->C(Lk9/d;Ljava/lang/String;ZLp69/b;Lj6/w;Lg86/c;Le4/cz;JFLh9/m;II)V

    iget-object v0, v4, Lg98/c;->F0:Lg98/d;

    invoke-static {v0, v8, v3}, Lg98/w;->B(Lg98/d;Lh9/m;I)Lk9/d;

    move-result-object v11

    const v0, 0x7f142769

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v9, v7, v2}, Le4/dh;->C(Lj6/w;FZ)Lj6/w;

    move-result-object v15

    shr-int/lit8 v0, v6, 0x3

    and-int/lit16 v0, v0, 0x1c00

    or-int v22, v5, v0

    move-object/from16 v14, p4

    invoke-static/range {v11 .. v23}, Lg86/cl;->C(Lk9/d;Ljava/lang/String;ZLp69/b;Lj6/w;Lg86/c;Le4/cz;JFLh9/m;II)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_1
    if-nez p1, :cond_5

    const v0, 0x623d07a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_5
    const v0, 0x623d07b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget v0, Lh12/c;->B:F

    const/4 v1, 0x2

    invoke-static {v9, v0, v3, v1}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    move-object/from16 v1, p1

    invoke-static {v0, v1, v8, v3}, Ld75/j;->F(Lj6/w;Ljava/lang/String;Lh9/m;I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_2
    invoke-interface/range {p5 .. p5}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6

    const v0, 0x62794fe

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld98/cj2;

    move-object/from16 v4, p5

    const/4 v1, 0x6

    invoke-direct {v0, v4, v1}, Ld98/cj2;-><init>(Ljava/util/List;B)V

    const v1, 0x6a8a4e29

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v9

    const/16 v6, 0x180

    const/4 v7, 0x3

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v6 .. v11}, Lh12/r;->C(IILh9/m;Li9/d;Lj6/w;Z)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_6
    const v0, 0x62de6ed

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_3
    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_7
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v25, Ld52/cc;

    move/from16 p7, p8

    invoke-direct/range {v25 .. v33}, Ld52/cc;-><init>(ZLjava/lang/String;Lp69/b;Lp69/b;Lp69/b;Ljava/util/List;ZI)V

    move-object/from16 v1, v25

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_8
    return-void
.end method

.method public static final F(Lj10/b5;Ljava/lang/String;Lp80/n;ZLp69/b;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p5, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x5a68b79b

    .line 4
    .line 5
    .line 6
    invoke-virtual {p5, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p6, 0x6

    .line 10
    .line 11
    move v1, p6

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p5, v0}, Lh9/bf;->J(I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x2

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    :cond_0
    or-int/2addr v1, p6

    .line 27
    :cond_1
    invoke-static {p5, p1, p6, v1}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {p5, p2, p6, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-static {p5, p3, p6, v0}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-static {p5, p4, p6, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-static {p5, v3}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    if-eq v0, v1, :cond_2

    .line 57
    .line 58
    sget-object v0, Lg98/d;->F:Lg98/c;

    .line 59
    .line 60
    iget-object v0, v0, Lg98/c;->HB:Lg98/d;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    sget-object v0, Lg98/d;->F:Lg98/c;

    .line 64
    .line 65
    iget-object v0, v0, Lg98/c;->CB:Lg98/d;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    sget-object v0, Lg98/d;->F:Lg98/c;

    .line 69
    .line 70
    iget-object v0, v0, Lg98/c;->PH:Lg98/d;

    .line 71
    .line 72
    :goto_0
    new-instance v1, Le58/p;

    .line 73
    .line 74
    const/16 v2, 0x1d

    .line 75
    .line 76
    invoke-direct {v1, p0, p1, p2, v2}, Le58/p;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;B)V

    .line 77
    .line 78
    .line 79
    const v2, 0x9cad51d

    .line 80
    .line 81
    .line 82
    invoke-static {v2, v1, p5}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    shr-int/lit8 v1, v3, 0x6

    .line 87
    .line 88
    and-int/lit8 v2, v1, 0x70

    .line 89
    .line 90
    or-int/lit16 v6, v2, 0x6000

    .line 91
    .line 92
    and-int/lit16 v1, v1, 0x380

    .line 93
    .line 94
    or-int/2addr v6, v1

    .line 95
    move v1, p3

    .line 96
    move-object v2, p4

    .line 97
    move-object v5, p5

    .line 98
    const/4 v3, 0x0

    .line 99
    const/16 v7, 0x8

    .line 100
    .line 101
    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->B5(Lg98/d;ZLp69/b;Ljava/lang/String;Li9/d;Lh9/m;II)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_4
    invoke-virtual {p5}, Lh9/bf;->C4()V

    .line 106
    .line 107
    .line 108
    :goto_1
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_5

    .line 113
    .line 114
    new-instance v8, Lf16/bl1;

    .line 115
    .line 116
    move p5, p6

    .line 117
    const/16 p6, 0x8

    .line 118
    .line 119
    invoke-direct/range {v8 .. v15}, Lf16/bl1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;IB)V

    .line 120
    .line 121
    .line 122
    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    .line 123
    .line 124
    :cond_5
    return-void
.end method

.method public static final G(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZLh9/m;II)V
    .locals 7

    move-object v2, p0

    move/from16 p0, p9

    check-cast p7, Lh9/bf;

    const v0, -0x963ca59

    invoke-virtual {p7, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p7, v2, p8, p8}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p7, p1, p8, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p7, p2, p8, v0}, Lg51/d;->B7(Ljava/lang/Object;FII)I

    move-result v0

    invoke-static {p7, p3, p8, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p7, p4, p8, p0, v0}, Lg51/d;->CP(Ljava/lang/Object;ZIII)I

    move-result v0

    invoke-static {p7, p5, p8, p0, v0}, Lg51/d;->D6(Ljava/lang/Object;ZIII)I

    move-result v0

    invoke-static {p7, p6, p8, p0, v0}, Lg51/d;->DN(Ljava/lang/Object;ZIII)I

    move-result v0

    invoke-static {p7, v0}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    and-int/lit8 v0, p9, 0x10

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    and-int/lit8 v0, p9, 0x20

    if-eqz v0, :cond_1

    const/4 p5, 0x0

    :cond_1
    and-int/lit8 v0, p9, 0x40

    if-eqz v0, :cond_2

    const/4 p6, 0x0

    :cond_2
    const/high16 v3, 0x41000000    # 8.0f

    add-float v0, v3, p2

    const/4 v1, 0x0

    add-float/2addr v0, v1

    new-instance v4, Le4/d3;

    const/high16 v5, 0x41800000    # 16.0f

    invoke-direct {v4, v5, v3, v5, v0}, Le4/d3;-><init>(FFFF)V

    if-nez p6, :cond_3

    const v0, -0x3f9a655e

    invoke-virtual {p7, v0}, Lh9/bf;->CD(I)V

    invoke-static {p7}, Lk39/d;->B3(Lh9/m;)V

    :goto_0
    invoke-virtual {p7, v1}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_3
    const v0, 0x4c4dbe73    # 5.393454E7f

    invoke-virtual {p7, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    const v0, 0x4c4ef41b    # 5.4251628E7f

    invoke-virtual {p7, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p7, v1}, Lh9/bf;->Z(Z)V

    invoke-static {p7}, Lk39/d;->P(Lh9/m;)Lh9/cs;

    move-result-object p9

    new-instance v0, Ld72/k1;

    move v1, p5

    move-object v3, p1

    move v5, p4

    const/4 v6, 0x4

    invoke-direct/range {v0 .. v6}, Ld72/k1;-><init>(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    const v1, -0x7f3c1719

    invoke-static {v1, v0, p7}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    move-object/from16 v3, p9

    const/16 v1, 0x38

    invoke-static {v3, v0, p7, v1}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_2

    :cond_4
    invoke-virtual {p7}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {p7}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v6, Lf19/v;

    move p7, p8

    move p8, p0

    move-object p0, v2

    invoke-direct/range {v6 .. v15}, Lf19/v;-><init>(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;ZZZII)V

    iput-object v6, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final H(Lf19/k;Lf16/p6;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lp69/b;Lf52/g;Ljava/util/Set;Lp69/g;Lp69/k;Lf34/nj;Lcom/anthropic/claude/code/remote/stores/b;Lp69/j;Lp69/g;Lp69/b;Le32/t;Lp69/g;Lf16/bz9;Lp69/j;Lp69/g;Lh9/m;II)V
    .locals 51

    move-object/from16 v8, p18

    check-cast v8, Lh9/bf;

    const v0, 0x44335a10

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p19

    move-object/from16 v11, p0

    invoke-static {v8, v11, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p1

    invoke-static {v8, v10, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v3, v0}, Lg51/d;->F9(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v3, v0}, Lg51/d;->FS(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v12

    and-int/lit8 v0, p20, 0x6

    move/from16 v1, p20

    if-nez v0, :cond_1

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v1, 0x4

    :cond_0
    or-int v1, p20, v1

    :cond_1
    move-object/from16 v0, p11

    move/from16 v2, p20

    invoke-static {v8, v0, v2, v1}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p12

    invoke-static {v8, v1, v2, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p13

    invoke-static {v8, v1, v2, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p14

    invoke-static {v8, v1, v2, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p15

    invoke-static {v8, v1, v2, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    const/high16 v0, 0x180000

    and-int/2addr v0, v2

    if-nez v0, :cond_3

    move-object/from16 v0, p16

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_2

    const/high16 v1, 0x100000

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    const/high16 v0, 0xc00000

    and-int/2addr v0, v2

    if-nez v0, :cond_5

    move-object/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_4

    const/high16 v1, 0x800000

    :cond_4
    or-int/2addr v3, v1

    :cond_5
    const v0, 0x12492493

    and-int/2addr v0, v12

    const v1, 0x12492492

    if-ne v0, v1, :cond_6

    const v0, 0x492493

    and-int/2addr v0, v3

    const/4 v1, 0x0

    const v2, 0x492492

    if-eq v0, v2, :cond_7

    :cond_6
    const/4 v1, 0x1

    :cond_7
    and-int/lit8 v0, v12, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_12

    iget-object v9, v11, Lf19/k;->B:Lh14/h3;

    and-int/lit8 v16, v12, 0xe

    or-int/lit8 v15, v16, 0x8

    invoke-virtual {v11, v8, v15}, Lf19/k;->B(Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v34

    sget-object v4, Lh9/l;->B:Lh9/bs;

    move-object/from16 v0, v34

    if-ne v0, v4, :cond_8

    new-instance v34, Lf19/h8;

    invoke-direct/range {v34 .. v34}, Lf19/h8;-><init>()V

    move-object/from16 v0, v34

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v34, Lf19/h8;

    sget-object v0, Lj3/k;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v47

    check-cast v47, Lj3/h;

    sget-object v0, Li62/cv;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v41

    check-cast v41, Li62/cs;

    move-object/from16 v0, v41

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v6, 0x20

    invoke-static {v12, v6}, Lg51/r;->D(II)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    const/high16 v1, 0x800000

    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    move-result v2

    or-int/2addr v2, v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v2, :cond_9

    if-ne v0, v4, :cond_a

    :cond_9
    new-instance v0, Lf16/c98;

    move-object/from16 v1, v41

    move-object v2, v10

    move-object v3, v9

    move-object/from16 v4, p17

    const/4 v5, 0x5

    invoke-direct/range {v0 .. v5}, Lf16/c98;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v0, Lp69/g;

    const/4 v1, 0x0

    if-nez v41, :cond_b

    const v2, -0x6bf9e20f

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    const/4 v13, 0x0

    goto :goto_0

    :cond_b
    const v2, -0x6bf9e20e

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    const/4 v2, 0x1

    invoke-static {v1, v8, v2}, Lh01/bk;->CG(Ljava/lang/String;Lh9/m;I)Li63/b;

    move-result-object v13

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    :goto_0
    if-eqz v13, :cond_c

    const v2, -0x6bf6b600

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    invoke-static {v12, v6}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    new-instance v3, Lcom/anthropic/claude/code/remote/bottomsheet/d;

    invoke-direct {v3, v9, v10, v13}, Lcom/anthropic/claude/code/remote/bottomsheet/d;-><init>(Lh14/h3;Lf16/p6;Li63/b;)V

    invoke-static {v8, v2, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/j;

    invoke-static {v9, v13, v10, v2, v8}, Lh9/j;->N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_c
    const v2, -0x6bf0d0ee

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    :goto_1
    new-array v4, v1, [Ljava/lang/Object;

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    new-instance v3, Le04/m;

    const/4 v5, 0x6

    invoke-direct {v3, v9, v5}, Le04/m;-><init>(Lh14/h3;B)V

    invoke-static {v8, v2, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    new-instance v2, Lf16/cz3;

    const/16 v5, 0x1d

    invoke-direct {v2, v5}, Lf16/cz3;-><init>(B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/g;

    new-instance v5, Lj3/n;

    invoke-direct {v5, v3, v2}, Lj3/n;-><init>(Lp69/j;Lp69/g;)V

    new-instance v2, Lf19/c2;

    invoke-direct {v2, v1}, Lf19/c2;-><init>(B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    const/16 v3, 0x180

    invoke-static {v4, v5, v2, v8, v3}, Lj3/b;->G([Ljava/lang/Object;Lj3/m;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh9/c6;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc70/vh;

    if-nez v4, :cond_d

    const v2, -0x6bea7496

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_d
    const v2, -0x6bea7495

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v2, v5

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v2, v5

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    invoke-virtual {v8, v5}, Lh9/bf;->J(I)Z

    move-result v5

    or-int/2addr v2, v5

    new-instance v5, Lcom/anthropic/claude/code/remote/bottomsheet/f;

    invoke-direct {v5, v3, v9, v13, v4}, Lcom/anthropic/claude/code/remote/bottomsheet/f;-><init>(Lh9/c6;Lh14/h3;Li63/b;Lc70/vh;)V

    invoke-static {v8, v2, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/g;

    invoke-static {v2, v8, v1}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    :goto_2
    const/4 v2, 0x3

    invoke-static {v1, v1, v8, v1, v2}, Le6/bc_;->B(IILh9/m;II)Le6/b8;

    move-result-object v27

    move-object v2, v9

    move-object v5, v8

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x6

    invoke-static/range {v2 .. v7}, Lcom/anthropic/claude/code/remote/bottomsheet/v;->C(Lh14/h3;Lp69/b;Lp69/b;Lh9/m;II)Lf19/g3;

    move-result-object v30

    sget-object v2, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v2}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg16/b2;

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    new-instance v5, Ld43/k;

    const/16 v6, 0xa

    invoke-direct {v5, v2, v6}, Ld43/k;-><init>(Lg16/b2;B)V

    invoke-static {v8, v3, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/g;

    const-class v2, Lf19/cz;

    invoke-static {v2}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v3

    invoke-static {v3}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v2

    move-object v6, v8

    const/4 v7, 0x4

    invoke-static/range {v2 .. v7}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v14

    check-cast v14, Lf19/cz;

    const-class v2, Lf51/c;

    invoke-static {v2, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf51/c;

    sget-object v2, Lg74/p;->C:Lh9/b7;

    invoke-virtual {v8, v2}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v2, v5

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v2, v5

    new-instance v5, Lf16/t1;

    invoke-direct {v5, v3, v4, v9}, Lf16/t1;-><init>(Lf51/c;Lp69/b;Lh14/h3;)V

    invoke-static {v8, v2, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lp69/g;

    invoke-virtual {v9}, Lh14/h3;->Q()Z

    move-result v2

    const/16 v6, 0x20

    if-eqz v2, :cond_e

    const v2, -0x6bdc4023

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    invoke-static {v12, v6}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v2, v3

    new-instance v3, Lf16/cn4;

    const/16 v4, 0xc

    invoke-direct {v3, v14, v10, v4}, Lf16/cn4;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v2, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/j;

    invoke-static {v8, v14, v2}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_e
    const v2, -0x6bda10ce

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    :goto_3
    shr-int/lit8 v49, v12, 0x3

    and-int/lit8 v2, v49, 0x70

    shl-int/lit8 v3, v12, 0x3

    and-int/lit16 v3, v3, 0x380

    or-int/2addr v2, v3

    move-object/from16 v1, p2

    invoke-static {v9, v1, v10, v8, v2}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->T(Lh14/h3;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf16/p6;Lh9/m;I)V

    iget-object v2, v10, Lf16/p6;->B99:Lf33/m5;

    invoke-static {v11, v2, v8, v15}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->Q(Lf19/k;Lf33/m5;Lh9/m;I)V

    invoke-static {v12, v6}, Lg51/r;->D(II)Z

    move-result v2

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    const/16 v1, 0x100

    invoke-static {v12, v1}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int v15, v2, v3

    new-instance v2, Lf14/r;

    move-object v3, v10

    move-object v4, v9

    move-object/from16 v5, p2

    move-object v6, v14

    const/16 v7, 0x15

    invoke-direct/range {v2 .. v7}, Lf14/r;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v15, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/j;

    invoke-static {v8, v10, v2}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    sget-object v2, Lj93/br;->C:Lh9/b7;

    invoke-virtual {v8, v2}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    move/from16 v2, v16

    const/4 v1, 0x4

    if-eq v2, v1, :cond_f

    and-int/lit8 v2, v12, 0x8

    const/4 v4, 0x0

    if-eqz v2, :cond_10

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    :cond_f
    const/4 v4, 0x1

    :cond_10
    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v2, v4

    new-instance v4, Lf16/df4;

    const/4 v1, 0x6

    invoke-direct {v4, v3, v9, v11, v1}, Lf16/df4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v2, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    iget-object v3, v11, Lf19/k;->F:Lh14/j5;

    const/16 v1, 0x20

    invoke-static {v12, v1}, Lg51/r;->D(II)Z

    move-result v2

    new-instance v5, Lf16/tx;

    const/16 v1, 0x11

    invoke-direct {v5, v10, v1}, Lf16/tx;-><init>(Lf16/p6;B)V

    invoke-static {v8, v2, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lp69/b;

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    new-instance v15, Lf16/dc6;

    const-string v19, ""

    const-string v20, "a9d556a77c5a"

    move-object/from16 v17, v9

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x1a

    invoke-direct/range {v15 .. v22}, Lf16/dc6;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v2, v15}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lp70/m;

    check-cast v24, Lp69/b;

    sget-object v22, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentPdf;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentPdf;

    move-object/from16 v20, v3

    move-object/from16 v21, v9

    move-object/from16 v25, v8

    const/16 v26, 0x30

    invoke-virtual/range {v20 .. v26}, Lh14/j5;->B(Lh14/h3;Ljava/lang/Object;Lp69/b;Lp69/b;Lh9/m;I)V

    move-object v2, v9

    move-object v5, v8

    const/4 v3, 0x0

    const/16 v6, 0x30

    const/4 v7, 0x0

    invoke-static/range {v2 .. v7}, Lf36/ct;->F(Lh14/h3;Lb01/c;Lp69/b;Lh9/m;II)Lf36/b7;

    move-result-object v37

    new-instance v21, Lf19/r;

    move-object/from16 v22, p1

    move-object/from16 v23, v9

    move-object/from16 v24, p15

    move-object/from16 v25, p8

    move-object/from16 v26, p9

    move-object/from16 v28, p12

    move-object/from16 v29, p10

    move-object/from16 v31, v14

    move-object/from16 v32, p4

    move-object/from16 v35, v13

    move-object/from16 v36, p11

    move-object/from16 v38, p13

    move-object/from16 v39, v0

    move-object/from16 v40, p14

    move-object/from16 v42, p16

    move-object/from16 v43, p5

    move-object/from16 v44, p6

    move-object/from16 v45, p7

    move-object/from16 v46, p0

    move-object/from16 v48, p2

    invoke-direct/range {v21 .. v48}, Lf19/r;-><init>(Lf16/p6;Lh14/h3;Lf16/bz9;Lf34/nj;Lcom/anthropic/claude/code/remote/stores/b;Le6/b8;Lp69/b;Lp69/j;Lf19/g3;Lf19/cz;Lf52/g;Lp69/g;Lf19/h8;Li63/b;Lp69/g;Lf36/b7;Le32/t;Lp69/g;Lp69/g;Li62/cs;Lp69/j;Ljava/util/Set;Lp69/g;Lp69/k;Lf19/k;Lj3/h;Lcom/anthropic/claude/code/remote/bottomsheet/q;)V

    sget-object v0, Lj93/cq;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    iget-object v0, v14, Lf19/cz;->CJ:Lp92/k;

    move-object/from16 v30, v0

    iget-object v0, v11, Lf19/k;->F:Lh14/j5;

    invoke-virtual {v0}, Lh14/j5;->G()Lh14/c9;

    move-result-object v0

    const/16 v32, 0x0

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Lh14/c9;->B()Lh14/j7;

    move-result-object v0

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Lh14/j7;->J()Lh0/jh;

    move-result-object v32

    :cond_11
    invoke-virtual {v8, v3}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lb7/h;

    const/16 v2, 0x1b

    invoke-direct {v1, v3, v9, v2}, Lb7/h;-><init>(ZLjava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v31

    check-cast v31, Lp69/g;

    new-instance v17, Lf16/j4;

    move-object/from16 v18, p0

    move-object/from16 v19, v9

    move-object/from16 v20, p1

    const/16 v22, 0x8

    invoke-direct/range {v17 .. v22}, Lf16/j4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v34, v17

    move-object/from16 v35, v8

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x47e

    invoke-static/range {v23 .. v38}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/g1;

    const/16 v2, 0x1c

    invoke-direct {v1, v9, v2}, Le00/g1;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lp69/b;

    new-instance v13, Lf19/bp;

    move-object/from16 v0, v21

    invoke-direct {v13, v0, v10, v9}, Lf19/bp;-><init>(Lf19/r;Lf16/p6;Lh14/h3;)V

    move/from16 v0, v49

    and-int/lit16 v15, v0, 0x38e

    move-object/from16 v12, p3

    move-object v14, v8

    invoke-static/range {v10 .. v15}, Lcom/anthropic/claude/code/remote/bottomsheet/b6;->C(Lf16/p6;Lp69/b;Lp69/b;Lf19/bp;Lh9/m;I)V

    goto :goto_4

    :cond_12
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_13

    new-instance v50, Lf19/bx;

    move/from16 p18, p19

    move/from16 p19, p20

    invoke-direct/range {v50 .. v70}, Lf19/bx;-><init>(Lf19/k;Lf16/p6;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lp69/b;Lf52/g;Ljava/util/Set;Lp69/g;Lp69/k;Lf34/nj;Lcom/anthropic/claude/code/remote/stores/b;Lp69/j;Lp69/g;Lp69/b;Le32/t;Lp69/g;Lf16/bz9;Lp69/j;Lp69/g;II)V

    move-object/from16 v1, v50

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_13
    return-void
.end method

.method public static final J(Lf16/p6;Lh14/h3;Lf16/bz9;Lf34/nj;Lcom/anthropic/claude/code/remote/stores/b;Le6/b8;Lp69/b;Lp69/j;Lf19/g3;Lf19/cz;Lf52/g;Lp69/g;Lf19/h8;Li63/b;Lp69/g;Lf36/b7;Le32/t;Lp69/g;Lp69/g;Li62/cs;Lp69/j;Ljava/util/Set;Lp69/g;Lp69/k;Lf19/k;Lj3/h;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lg32/j;Lp69/g;ZLh9/m;I)Lh14/d9;
    .locals 54

    move-object/from16 v8, p30

    move-object/from16 v10, p27

    sget-object v2, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionDetails;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionDetails;

    sget-object v30, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionArtifacts;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionArtifacts;

    sget-object v1, Lp52/b9;->CF:Lp52/b9;

    sget-object v0, Lh9/l;->B:Lh9/bs;

    check-cast v8, Lh9/bf;

    const v3, -0x231797f4

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    sget-object v7, Lp51/b2;->B:Lp51/b2;

    move-object/from16 v9, p0

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    new-instance v4, Lf16/lt;

    const/16 v5, 0xb

    invoke-direct {v4, v9, v5}, Lf16/lt;-><init>(Lf16/p6;B)V

    invoke-static {v8, v3, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    invoke-static {v8, v7, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    instance-of v3, v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;

    if-eqz v3, :cond_0

    const v0, 0x4966e2e7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;

    iget-object v0, v9, Lf16/p6;->Z4:Lf33/v6;

    move-object/from16 p0, v0

    and-int/lit8 p10, p31, 0xe

    move-object/from16 v53, v10

    move-object/from16 p9, v8

    const/16 p11, 0x0

    invoke-static/range {v53 .. v65}, Lcom/anthropic/claude/code/remote/bottomsheet/v;->B(Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;Lf33/v6;Lh14/h3;Lf16/bz9;Lf34/nj;Lcom/anthropic/claude/code/remote/stores/b;Le6/b8;Lp69/b;Lp69/j;Lf19/g3;Lh9/m;II)Lh14/d9;

    move-result-object v0

    invoke-virtual {v8}, Lh9/bf;->B4()V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    return-object v0

    :cond_0
    const v3, 0x496f1556    # 979285.4f

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    instance-of v3, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;

    if-eqz v3, :cond_ba

    move-object v11, v10

    check-cast v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;

    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Closed;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Closed;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/16 v33, 0x0

    if-eqz v3, :cond_1

    const v0, 0x49749091

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_1
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PermissionModeSelection;

    move-object/from16 v12, p1

    const/4 v4, 0x7

    const/4 v6, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x1

    if-eqz v3, :cond_5

    const v1, 0x4976a5de

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const v1, 0x7f1406e5

    invoke-static {v1, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    sget-object v17, Lf07/bb;->B:Li9/d;

    if-nez v17, :cond_2

    new-instance v1, Lf19/g;

    invoke-direct {v1, v4}, Lf19/g;-><init>(B)V

    new-instance v17, Li9/d;

    move-object/from16 v2, v17

    const v3, -0x723e842a

    invoke-direct {v2, v3, v1, v6}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v17, Lf07/bb;->B:Li9/d;

    :cond_2
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->WV()Lj18/b45;

    move-result-object v0

    sget-object v1, Lj18/b45;->CL:Lj18/b45;

    const/4 v2, 0x1

    if-eq v0, v1, :cond_3

    const/4 v2, 0x0

    :cond_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v21

    new-instance v0, Lf16/t3;

    move-object/from16 v1, p14

    invoke-direct {v0, v9, v12, v1}, Lf16/t3;-><init>(Lf16/p6;Lh14/h3;Lp69/g;)V

    const v1, 0x3b09bd1a

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    new-instance v33, Lh14/d9;

    move-object/from16 v12, v33

    const v29, 0x1feee

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_5
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;

    if-eqz v3, :cond_e

    const v1, 0x4993d7e5

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    move-object v3, v10

    check-cast v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;

    iget-object v4, v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;->B:Lj18/dv3;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_6

    sget-object v1, Lf19/c5;->CF:Lf19/c5;

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v1, Lp70/m;

    check-cast v1, Lp69/j;

    const/16 v5, 0x180

    invoke-static {v9, v4, v1, v8, v5}, Lf16/cq3;->CM(Lf16/p6;Ljava/lang/Object;Lp69/j;Lh9/m;I)Lj18/ch;

    move-result-object v1

    if-nez v1, :cond_7

    const v1, 0x4993e1f1

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_0

    :cond_7
    const v2, 0x4993e1f2    # 1211454.2f

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    iget-object v2, v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;->B:Lj18/dv3;

    invoke-static {v1, v2, v9, v8}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BT(Lj18/ch;Lj18/dv3;Lf16/p6;Lh9/m;)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_0
    if-nez v33, :cond_d

    const v1, 0x447034cf

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    iget-object v12, v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;->B:Lj18/dv3;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_8

    sget-object v1, Lf19/c6;->CF:Lf19/c6;

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v1, Lp70/m;

    check-cast v1, Lp69/j;

    invoke-static {v9, v12, v1, v8, v5}, Lf16/cq3;->CM(Lf16/p6;Ljava/lang/Object;Lp69/j;Lh9/m;I)Lj18/ch;

    move-result-object v1

    if-nez v1, :cond_a

    const v1, 0x44703ef8

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    iget-object v4, v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;->B:Lj18/dv3;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_9

    sget-object v1, Lf19/c7;->CF:Lf19/c7;

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v1, Lp70/m;

    check-cast v1, Lp69/j;

    invoke-static {v9, v4, v1, v8, v5}, Lf16/cq3;->CM(Lf16/p6;Ljava/lang/Object;Lp69/j;Lh9/m;I)Lj18/ch;

    move-result-object v1

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_2

    :cond_a
    const v0, 0x44703396

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_1

    :goto_2
    const/4 v0, 0x1

    invoke-static {v12, v6, v1, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BV(Lj18/dv3;Lj18/dv3;Lj18/ch;I)Li9/d;

    move-result-object v13

    iget-object v3, v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;->B:Lj18/dv3;

    const/4 v2, 0x1

    if-nez p29, :cond_c

    invoke-virtual/range {p1 .. p1}, Lh14/h3;->J()Lh14/g6;

    move-result-object v0

    iget-boolean v1, v0, Lh14/g6;->G:Z

    if-nez v1, :cond_c

    invoke-virtual {v0}, Lh14/g6;->F()Lh14/c1;

    iget-object v0, v0, Lh14/g6;->Q:Lh14/c1;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Lh14/c1;->F()Z

    move-result v0

    if-eqz v0, :cond_c

    :cond_b
    const/4 v2, 0x0

    :cond_c
    invoke-static {v3, v9, v2, v8}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->B9(Lj18/dv3;Lf16/p6;ZLh9/m;)Li9/d;

    move-result-object v15

    new-instance v0, Lf09/bx;

    move-object v1, v9

    move-object v2, v10

    move-object/from16 v3, p1

    move-object/from16 v4, p15

    move-object/from16 v5, p28

    move/from16 v6, p29

    const/4 v7, 0x2

    invoke-direct/range {v0 .. v7}, Lf09/bx;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    const v1, 0x509de56

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    move-object v14, v9

    move-object/from16 v18, v8

    const/16 v19, 0x10

    invoke-static/range {v12 .. v19}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BW(Lj18/dv3;Li9/d;Lf16/p6;Li9/d;Ljava/util/List;Li9/d;Lh9/m;I)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_3

    :cond_d
    const v0, 0x44701fbd

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_e
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;

    const/4 v6, 0x2

    if-eqz v3, :cond_10

    const v0, 0x4471b513

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v4, v10

    check-cast v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;

    iget-object v0, v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;->B:Lf16/dp8;

    invoke-virtual {v0}, Lf16/dp8;->GS()Lj18/dv3;

    move-result-object v2

    iget-object v0, v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;->B:Lf16/dp8;

    invoke-virtual {v0}, Lf16/dp8;->GS()Lj18/dv3;

    move-result-object v0

    iget-object v1, v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;->B:Lf16/dp8;

    invoke-virtual {v1}, Lf16/dp8;->HT()Lj18/dv3;

    move-result-object v1

    invoke-static {v0, v1, v14, v6}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BV(Lj18/dv3;Lj18/dv3;Lj18/ch;I)Li9/d;

    move-result-object v3

    iget-object v0, v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;->B:Lf16/dp8;

    invoke-virtual {v0}, Lf16/dp8;->GS()Lj18/dv3;

    move-result-object v0

    iget-object v0, v0, Lj18/dv3;->CL:Lj18/dv2;

    sget-object v1, Lj18/dv2;->CF:Lj18/dv2;

    if-ne v0, v1, :cond_f

    if-eqz p29, :cond_f

    const/4 v3, 0x0

    :cond_f
    iget-object v0, v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;->B:Lf16/dp8;

    invoke-virtual {v0}, Lf16/dp8;->MH()Ljava/util/List;

    move-result-object v6

    new-instance v0, Ld38/fb;

    const/16 v1, 0x17

    invoke-direct {v0, v10, v9, v1}, Ld38/fb;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x46ffc3b1

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    move-object v4, v9

    const/4 v5, 0x0

    const/16 v9, 0x8

    invoke-static/range {v2 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BW(Lj18/dv3;Li9/d;Lf16/p6;Li9/d;Ljava/util/List;Li9/d;Lh9/m;I)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_10
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;

    move-object v5, v12

    const/16 v17, 0x0

    const/16 v21, 0x0

    if-eqz v3, :cond_15

    const v0, 0x49d21281

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->ZN()Lf16/dh6;

    move-result-object v3

    iget-object v0, v3, Lf16/dh6;->JZ:Ljava/util/Map;

    move-object v6, v10

    check-cast v6, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;

    iget-object v1, v6, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;->D:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    const/4 v3, 0x0

    :cond_11
    const/4 v1, 0x0

    if-eqz v3, :cond_12

    iget-object v0, v6, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;->B:Ljava/lang/String;

    invoke-virtual {v3, v0}, Lf16/dh6;->B38(Ljava/lang/String;)Lf16/dh5;

    move-result-object v1

    :cond_12
    if-nez v1, :cond_13

    const v0, 0x49d59fcc    # 1750009.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/bm;

    const/4 v2, 0x4

    invoke-direct {v1, v12, v2}, Le00/bm;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v7, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_4

    :cond_13
    const v0, 0x49d7e31c    # 1768547.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v1, Lf16/dh5;->JX:Ljava/lang/String;

    const v2, 0x7f1408db

    invoke-static {v2, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, v9, Lf16/p6;->X2:Lf16/dl6;

    invoke-virtual {v3}, Lf16/dl6;->B()Z

    move-result v3

    invoke-static {v0, v2, v3, v8, v14}, Lf44/ll;->BW(Ljava/lang/String;Ljava/lang/String;ZLh9/m;I)Lf16/db4;

    move-result-object v3

    iget-object v13, v3, Lf16/db4;->CG:Ljava/lang/Object;

    check-cast v13, Ljava/lang/String;

    iget-object v0, v3, Lf16/db4;->CH:Ljava/lang/Object;

    check-cast v0, Lp69/j;

    if-eqz v0, :cond_14

    new-instance v18, Lg82/m;

    move-object/from16 v2, v18

    const/4 v4, 0x3

    invoke-direct {v2, v4, v14, v0}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    :cond_14
    new-instance v0, Lf16/cn8;

    move-object v2, v9

    move-object v4, v10

    const/4 v6, 0x6

    invoke-direct/range {v0 .. v6}, Lf16/cn8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x464f387

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    new-instance v33, Lh14/d9;

    move-object/from16 v12, v33

    const v29, 0x1ff5e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_15
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskList;

    if-eqz v3, :cond_17

    const v0, 0x44730062

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->ZN()Lf16/dh6;

    move-result-object v0

    iget-object v0, v0, Lf16/dh6;->JZ:Ljava/util/Map;

    move-object v1, v10

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskList;

    iget-object v1, v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskList;->C:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16

    const v0, 0x49ed46f8    # 1943775.0f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/bm;

    const/4 v2, 0x5

    invoke-direct {v1, v12, v2}, Le00/bm;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v7, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_5

    :cond_16
    const v0, 0x49ef8649

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    const v0, 0x7f1408de

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Lf19/bw;

    invoke-direct {v0, v9, v10, v12}, Lf19/bw;-><init>(Lf16/p6;Lg32/j;Lh14/h3;)V

    const v1, 0x776e5afa

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const v29, 0x1ff7e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_5
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_17
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;

    move-object/from16 v13, p9

    if-eqz v3, :cond_21

    const v1, 0x4473e940

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const v1, 0x4473f863

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    move-object v3, v10

    check-cast v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;

    iget-object v14, v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;->B:Lj18/lz;

    invoke-virtual {v14}, Lj18/lz;->G7()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1a

    iget-object v1, v9, Lf16/p6;->X2:Lf16/dl6;

    invoke-virtual {v1}, Lf16/dl6;->B()Z

    move-result v1

    if-eqz v1, :cond_1a

    const v1, -0x19cb705f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_18

    if-ne v2, v0, :cond_19

    :cond_18
    invoke-static {v14}, Lf19/l4;->G(Lj18/lz;)Lj18/lz;

    move-result-object v2

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_19
    move-object v14, v2

    check-cast v14, Lj18/lz;

    :goto_6
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_7

    :cond_1a
    const v0, 0x413b85fc

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_6

    :goto_7
    invoke-virtual {v8}, Lh9/bf;->B4()V

    iget-object v15, v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;->C:Ljava/util/List;

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->B85()Z

    move-result v0

    xor-int/lit8 v16, v0, 0x1

    iget-object v0, v9, Lf16/p6;->BQ7:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Ljava/util/Map;

    and-int/lit8 v0, p31, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x4

    const/4 v4, 0x1

    if-le v0, v1, :cond_1b

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1c

    :cond_1b
    and-int/lit8 v0, p31, 0x6

    if-eq v0, v1, :cond_1c

    const/4 v4, 0x0

    :cond_1c
    and-int/lit8 v0, p31, 0x70

    xor-int/lit8 v3, v0, 0x30

    move-object/from16 v5, p28

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-le v3, v2, :cond_1d

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1e

    :cond_1d
    and-int/lit8 v0, p31, 0x30

    if-eq v0, v2, :cond_1e

    const/4 v1, 0x0

    :cond_1e
    or-int/2addr v1, v4

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Lf16/t1;

    const/16 v4, 0x19

    invoke-direct {v1, v10, v5, v9, v4}, Lf16/t1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lf16/p6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/g;

    const/4 v1, 0x1

    if-le v3, v2, :cond_1f

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_20

    :cond_1f
    and-int/lit8 v0, p31, 0x30

    if-eq v0, v2, :cond_20

    const/4 v1, 0x0

    :cond_20
    new-instance v0, Le46/l;

    const/16 v2, 0x1c

    invoke-direct {v0, v5, v2}, Le46/l;-><init>(Lp69/g;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lp69/g;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/df8;

    const/16 v2, 0x10

    invoke-direct {v1, v13, v2}, Lf16/df8;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Lp70/m;

    check-cast v20, Lp69/g;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/df8;

    const/16 v2, 0x11

    invoke-direct {v1, v13, v2}, Lf16/df8;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lp70/m;

    check-cast v21, Lp69/g;

    move-object/from16 v22, v8

    invoke-static/range {v14 .. v22}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BB(Lj18/lz;Ljava/util/List;ZLjava/util/Map;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lh9/m;)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_21
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$InitChecklist;

    if-eqz v3, :cond_22

    const v0, 0x4a1a48ad    # 2527787.2f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-array v3, v14, [Ljava/lang/Object;

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$InitChecklist;

    iget-object v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$InitChecklist;->B:Lj12/f;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Lf16/tx;

    const/16 v4, 0x15

    invoke-direct {v2, v9, v4}, Lf16/tx;-><init>(Lf16/p6;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    invoke-static {v3, v0, v1, v8}, Lk58/dm;->L([Ljava/lang/Object;Ljava/lang/Object;Lp69/b;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj12/f;

    new-instance v33, Lh14/d9;

    invoke-static {v0, v8}, Lf36/vw;->D7(Lj12/f;Lh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v1, Lf16/bm2;

    const/16 v2, 0xb

    invoke-direct {v1, v0, v2}, Lf16/bm2;-><init>(Ljava/lang/Object;B)V

    const v0, 0x21fd9420

    invoke-static {v0, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const/16 v27, 0x0

    const v29, 0x3fffe

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_22
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WaitingMessages;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WaitingMessages;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_29

    const v2, 0x4a2391bf    # 2679919.8f

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    new-instance v3, Lf16/tp;

    invoke-direct {v3, v9, v4}, Lf16/tp;-><init>(Lf16/p6;B)V

    invoke-static {v8, v2, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/g;

    const-string v3, "code.waiting_messages_viewed"

    const/4 v5, 0x6

    invoke-static {v3, v2, v8, v5}, Ll01/b;->C(Ljava/lang/String;Lp69/g;Lh9/m;I)V

    invoke-static {v9, v8}, Lf16/ds1;->B2(Lf16/p6;Lh9/m;)Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_23

    const v2, 0x4474d9b5

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    new-instance v3, Le00/bm;

    invoke-direct {v3, v12, v5}, Le00/bm;-><init>(Lh14/h3;B)V

    invoke-static {v8, v2, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/j;

    invoke-static {v8, v7, v2}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_8
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_9

    :cond_23
    const v2, 0x4a26f6d6    # 2735541.5f

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    goto :goto_8

    :goto_9
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_24

    invoke-static {v8}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v3

    :cond_24
    check-cast v3, Lm3/cf;

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_25

    iput-object v4, v3, Lm3/cf;->B:Ljava/lang/Object;

    :cond_25
    iget-object v0, v3, Lm3/cf;->B:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_26

    move-object v1, v0

    :cond_26
    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v2, Le00/fc;

    const/16 v3, 0x17

    invoke-direct {v2, v12, v3}, Le00/fc;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v2, Le00/g1;

    const/16 v4, 0x16

    invoke-direct {v2, v12, v4}, Le00/g1;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v9, v3, v0, v8, v14}, Lf16/ds1;->T(Lf16/p6;Lp69/g;Lp69/b;Lh9/m;I)Lf36/bd1;

    move-result-object v3

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    invoke-static {v0, v8}, Lf36/bd7;->Q(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Ld72/kj;

    const/16 v2, 0xa

    invoke-direct {v0, v1, v2}, Ld72/kj;-><init>(Ljava/util/List;B)V

    const v2, -0x29a0db74

    invoke-static {v2, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v17

    iget-object v0, v3, Lf36/bd1;->B:Lp69/b;

    if-nez v0, :cond_27

    const v0, 0x4a324b45    # 2921169.2f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_a

    :cond_27
    const v2, 0x4a324b46    # 2921169.5f

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    new-instance v2, Le12/l;

    invoke-direct {v2, v0, v6}, Le12/l;-><init>(Lp69/b;B)V

    const v0, -0x6e75a789

    invoke-static {v0, v2, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v19

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_a
    new-instance v0, Lf16/qk;

    const/16 v2, 0x15

    invoke-direct {v0, v1, v3, v2}, Lf16/qk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v2, -0xd7dcb38

    invoke-static {v2, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    new-instance v33, Lh14/d9;

    move-object/from16 v12, v33

    const/16 v27, 0x0

    const v29, 0x3dfae

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_28

    const/16 v33, 0x0

    :cond_28
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_29
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOptions;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOptions;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const v29, 0x1fffe

    if-eqz v3, :cond_2a

    const v0, 0x44757318

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    const v0, 0x7f140890

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Le58/p;

    move-object/from16 v1, p16

    const/16 v2, 0x1c

    invoke-direct {v0, v9, v12, v1, v2}, Le58/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x19a43122

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_2a
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$LaunchOption;

    if-eqz v3, :cond_37

    const v0, 0x4a43c01e    # 3207175.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v0, p31, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    const/4 v13, 0x4

    if-le v0, v13, :cond_2b

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2c

    :cond_2b
    and-int/lit8 v0, p31, 0x6

    if-eq v0, v13, :cond_2c

    const/4 v1, 0x0

    :cond_2c
    or-int/2addr v1, v3

    new-instance v0, Lf19/x;

    const/4 v2, 0x3

    invoke-direct {v0, v12, v10, v2}, Lf19/x;-><init>(Lh14/h3;Lg32/j;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    iget-object v0, v9, Lf16/p6;->Z5:Lf33/v0;

    invoke-virtual {v0}, Lf33/v0;->C()Lf33/pl;

    move-result-object v4

    if-eqz v4, :cond_2f

    move-object v5, v10

    check-cast v5, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$LaunchOption;

    iget-object v0, v5, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$LaunchOption;->B:Ljava/lang/String;

    if-eqz v0, :cond_30

    iget-object v0, v4, Lf33/pl;->L:Ljava/util/List;

    if-eqz v0, :cond_2d

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2f

    :cond_2d
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_2e
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2f

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf33/pj;

    iget-object v0, v0, Lf33/pj;->B:Ljava/lang/String;

    iget-object v1, v5, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$LaunchOption;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2e

    goto :goto_b

    :cond_2f
    const/4 v4, 0x0

    :cond_30
    :goto_b
    if-nez v4, :cond_31

    const v0, 0x4475ecf0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p1 .. p1}, Lh14/h3;->G()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v10}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Le00/jg;

    const/16 v3, 0xa

    invoke-direct {v2, v6, v3}, Le00/jg;-><init>(Lp69/b;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/j;

    invoke-static {v8, v0, v1}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_c
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_d

    :cond_31
    const v0, 0x4a48b056    # 3288085.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_c

    :goto_d
    if-nez v4, :cond_32

    const v0, 0x4a499bfb    # 3303166.8f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_e

    :cond_32
    const v0, 0x4a499bfc    # 3303167.0f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v4, Lf33/pl;->L:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_33
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_34

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lf33/pj;

    iget-object v0, v0, Lf33/pj;->B:Ljava/lang/String;

    move-object v1, v10

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$LaunchOption;

    iget-object v1, v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$LaunchOption;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_33

    :cond_34
    check-cast v3, Lf33/pj;

    if-eqz v3, :cond_35

    iget-object v9, v3, Lf33/pj;->C:Ljava/lang/String;

    if-nez v9, :cond_36

    :cond_35
    iget-object v9, v4, Lf33/pl;->B:Ljava/lang/String;

    :cond_36
    new-instance v33, Lh14/d9;

    new-instance v16, Lf19/c4;

    move-object/from16 v0, v16

    invoke-direct {v0, v9, v4, v12, v14}, Lf19/c4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v0, Lf13/c2;

    move-object v1, v12

    move-object/from16 v2, p0

    move-object v5, v10

    const/4 v7, 0x1

    invoke-direct/range {v0 .. v7}, Lf13/c2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x4c488eb8    # 5.2574944E7f

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    move-object v13, v9

    const/16 v27, 0x0

    const v29, 0x3ff76

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_e
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_37
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Tags;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Tags;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_38

    const v0, 0x44768cf0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v9, Lf16/p6;->PH:Le73/r;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Le00/fc;

    const/16 v3, 0x16

    invoke-direct {v2, v12, v3}, Le00/fc;-><init>(Lh14/h3;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    invoke-static {v0, v1, v8}, Le93/q;->H(Le73/r;Lp69/g;Lh9/m;)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_38
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TagValues;

    if-eqz v3, :cond_3b

    const v0, 0x4476ab57

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v3, v9, Lf16/p6;->PH:Le73/r;

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TagValues;

    iget-object v4, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TagValues;->B:Ljava/lang/String;

    iget-object v5, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TagValues;->C:Ljava/lang/String;

    iget-object v6, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TagValues;->D:Ljava/lang/String;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v7

    and-int/lit8 v0, p31, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    const/4 v13, 0x4

    if-le v0, v13, :cond_39

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3a

    :cond_39
    and-int/lit8 v0, p31, 0x6

    if-eq v0, v13, :cond_3a

    const/4 v1, 0x0

    :cond_3a
    or-int/2addr v1, v7

    new-instance v0, Lf19/x;

    invoke-direct {v0, v12, v10, v13}, Lf19/x;-><init>(Lh14/h3;Lg32/j;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/b;

    invoke-static/range {v3 .. v8}, Le93/q;->G(Le73/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lh9/m;)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_3b
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Connectors;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Connectors;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const v4, 0x7f140ffb

    const/4 v6, 0x0

    const/16 v28, 0x0

    if-eqz v3, :cond_3c

    const v0, 0x4a6290a6    # 3712041.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, 0x7f141035

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v32

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v15, v0, Lg98/c;->C:Lg98/d;

    invoke-static {v4, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v16

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/g1;

    const/16 v2, 0x1b

    invoke-direct {v1, v12, v2}, Le00/g1;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Lp69/b;

    new-instance v14, Lg82/l;

    const/16 v27, 0x0

    const/16 v30, 0x7ffc

    invoke-direct/range {v14 .. v30}, Lg82/l;-><init>(Lg98/d;Ljava/lang/String;Lj6/w;ZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp69/j;Ljava/lang/Object;Lp69/k;Lp69/b;I)V

    new-instance v33, Lh14/d9;

    new-instance v0, Lf19/bp;

    move-object/from16 v1, p10

    invoke-direct {v0, v9, v13, v1, v6}, Lf19/bp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x2e4ef695

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v31

    move-object/from16 v15, v33

    move-object/from16 v16, v32

    move-object/from16 v21, v14

    const/16 v29, 0x0

    const/16 v30, 0x1

    const v32, 0x1ff5e

    invoke-direct/range {v15 .. v32}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_3c
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectory;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectory;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3d

    const v0, 0x4a7009c3    # 3932784.8f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v13, Lf19/cz;->CJ:Lp92/k;

    invoke-static {v0, v8, v14}, Lf07/l;->BT(Lp92/b2;Lh9/m;I)Lf53/c8;

    move-result-object v3

    new-instance v33, Lh14/d9;

    invoke-static {v4, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v18, Lg82/n;

    new-instance v0, Le04/k;

    const/4 v6, 0x1

    invoke-direct {v0, v3, v6}, Le04/k;-><init>(Lf53/c8;B)V

    move-object/from16 v1, v18

    invoke-direct {v1, v0}, Lg82/n;-><init>(Lp69/j;)V

    new-instance v0, Le04/l;

    invoke-direct {v0, v3, v12, v6}, Le04/l;-><init>(Lf53/c8;Lh14/h3;B)V

    const v1, -0x55ddbaea

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const v29, 0x1ff5e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_3d
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryDetail;

    if-eqz v3, :cond_40

    const v0, 0x4a7fda69    # 4191898.2f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryDetail;

    iget-object v2, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryDetail;->B:Ld08/x;

    iget-object v3, v13, Lf19/cz;->CJ:Lp92/k;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le04/m;

    const/4 v13, 0x4

    invoke-direct {v1, v12, v13}, Le04/m;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/j;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v4

    and-int/lit8 v0, p31, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    if-le v0, v13, :cond_3e

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3f

    :cond_3e
    and-int/lit8 v0, p31, 0x6

    if-eq v0, v13, :cond_3f

    const/4 v1, 0x0

    :cond_3f
    or-int/2addr v1, v4

    new-instance v0, Lf19/x;

    const/4 v4, 0x5

    invoke-direct {v0, v12, v10, v4}, Lf19/x;-><init>(Lh14/h3;Lg32/j;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/b;

    move-object/from16 v4, p10

    move-object/from16 v5, p11

    invoke-static/range {v2 .. v8}, Lf53/bg;->B4(Ld08/x;Lp92/k;Lf52/g;Lp69/g;Lp69/j;Lp69/b;Lh9/m;)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_40
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryDetailById;

    if-eqz v3, :cond_43

    const v0, 0x4a89fec8    # 4521828.0f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryDetailById;

    iget-object v1, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryDetailById;->B:Ljava/lang/String;

    iget-object v2, v13, Lf19/cz;->CJ:Lp92/k;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v3, Le04/m;

    const/4 v4, 0x5

    invoke-direct {v3, v12, v4}, Le04/m;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/j;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v0, p31, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v4, 0x1

    const/4 v13, 0x4

    if-le v0, v13, :cond_41

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_42

    :cond_41
    and-int/lit8 v0, p31, 0x6

    if-eq v0, v13, :cond_42

    const/4 v4, 0x0

    :cond_42
    or-int/2addr v3, v4

    new-instance v0, Lf19/x;

    const/4 v4, 0x6

    invoke-direct {v0, v12, v10, v4}, Lf19/x;-><init>(Lh14/h3;Lg32/j;B)V

    invoke-static {v8, v3, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/b;

    move-object/from16 v3, p10

    move-object/from16 v4, p11

    const v9, 0x30200

    invoke-static/range {v1 .. v9}, Lf07/t;->BT(Ljava/lang/String;Lp92/k;Lf52/g;Lp69/g;Lp69/j;ZLp69/b;Lh9/m;I)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_43
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryNames;

    if-eqz v3, :cond_44

    const v0, 0x44785def

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryNames;

    iget-object v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryNames;->B:Ld08/r;

    iget-object v1, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectoryNames;->C:Ljava/util/List;

    invoke-static {v0, v1, v8}, Lf07/b3;->Z(Ld08/r;Ljava/util/List;Lh9/m;)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_44
    instance-of v13, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorAccountKind;

    if-eqz v13, :cond_45

    const v0, 0x44786fc1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorAccountKind;

    iget-object v4, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorAccountKind;->B:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;

    and-int/lit8 v0, p31, 0xe

    or-int/lit16 v9, v0, 0x1008

    move-object v3, v10

    move-object/from16 v6, p10

    move-object/from16 v7, p11

    invoke-static/range {v3 .. v9}, Lf53/bg;->B1(Ljava/lang/Object;Ljava/lang/Object;Lh14/h3;Lf52/g;Lp69/g;Lh9/m;I)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_45
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ModelSelection;

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x1

    if-eqz v3, :cond_4c

    const v1, 0x4a9ab7ee    # 5069815.0f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lf07/l;->BR(Lh9/m;)Le40/k;

    move-result-object v22

    sget-object v1, Lj93/br;->B:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    invoke-interface {v1}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v24

    invoke-virtual/range {p1 .. p1}, Lh14/h3;->R()Z

    move-result v5

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->SF()Lf16/b01;

    move-result-object v1

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->DR()Ld12/bn;

    move-result-object v2

    invoke-static {v1, v2}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_46

    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_46
    check-cast v4, Lh9/c6;

    invoke-virtual {v8, v5}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le71/ck;

    const/16 v2, 0xe

    invoke-direct {v1, v5, v4, v3, v2}, Le71/ck;-><init>(ZLjava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    if-eqz v5, :cond_47

    invoke-interface {v4}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp51/k;

    :cond_47
    iget-object v4, v3, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v4, Lf16/b01;

    iget-object v0, v3, Lp51/k;->CG:Ljava/lang/Object;

    move-object/from16 v21, v0

    check-cast v21, Ld12/bn;

    iget-object v0, v4, Lf16/b01;->L:Lf33/dj5;

    move-object/from16 v18, v0

    move-object/from16 v19, v0

    if-eqz v24, :cond_48

    const/16 v18, 0x0

    :cond_48
    const v0, 0x7f1407cc

    if-eqz v24, :cond_49

    const v0, 0x7f14065b

    :cond_49
    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v34

    if-eqz v24, :cond_4a

    const/16 v42, 0x1

    if-nez v19, :cond_4b

    :cond_4a
    const/16 v42, 0x0

    :cond_4b
    new-instance v33, Lh14/d9;

    new-instance v12, Ld98/x6;

    move-object v13, v9

    move-object v14, v10

    move-object/from16 v15, p1

    move-object/from16 v16, p17

    move-object/from16 v17, v4

    move-object/from16 v20, p18

    move-object/from16 v23, p19

    const/16 v25, 0x2

    invoke-direct/range {v12 .. v25}, Ld98/x6;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    const v0, 0x1542cd9b

    invoke-static {v0, v12, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v49

    const v50, 0x1fe7e

    invoke-direct/range {v33 .. v50}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_4c
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$EffortSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$EffortSelection;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4e

    const v0, 0x447b1a65

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    const v0, 0x7f1407c8

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v34

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->SF()Lf16/b01;

    move-result-object v0

    iget-object v0, v0, Lf16/b01;->L:Lf33/dj5;

    if-eqz v0, :cond_4d

    const v0, 0x447b3aae

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lj93/br;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v42, v0, 0x1

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_f

    :cond_4d
    const v0, 0x4aec1fe7    # 7737331.5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v42, 0x0

    :goto_f
    new-instance v0, Lf19/bq;

    invoke-direct {v0, v9, v12, v14}, Lf19/bq;-><init>(Lf16/p6;Lh14/h3;B)V

    const v1, -0x4694734f

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v49

    const v50, 0x1fefe

    invoke-direct/range {v33 .. v50}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_4e
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ShareSession;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ShareSession;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_50

    const v0, 0x447bf9c6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->ZQ()Z

    move-result v0

    if-eqz v0, :cond_4f

    sget-object v0, Lf32/f;->CP:Lf32/f;

    goto :goto_10

    :cond_4f
    sget-object v0, Lf32/f;->CN:Lf32/f;

    :goto_10
    iget v0, v0, Lf32/f;->CF:I

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Lf16/qk;

    move-object/from16 v1, p20

    const/16 v2, 0x17

    invoke-direct {v0, v9, v1, v2}, Lf16/qk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x353edb32

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_50
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;

    const/16 v13, 0x1d

    if-eqz v3, :cond_5b

    const v1, 0x4b120b48    # 9571144.0f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_51

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_51
    check-cast v3, Lh9/c6;

    new-array v0, v14, [Ljava/lang/Object;

    new-instance v1, Lf16/c70;

    const/16 v2, 0x19

    invoke-direct {v1, v2}, Lf16/c70;-><init>(B)V

    invoke-static {v8, v1}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    const/16 v2, 0x30

    invoke-static {v0, v1, v8, v2}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lh9/c6;

    invoke-static {v4}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->K(Lh9/c6;)Z

    move-result v0

    if-nez v0, :cond_52

    invoke-static/range {p0 .. p0}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BJ(Lf16/p6;)Z

    move-result v0

    const/4 v5, 0x0

    if-eqz v0, :cond_53

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->S7()Lf44/hd;

    move-result-object v0

    if-eqz v0, :cond_53

    :cond_52
    const/4 v5, 0x1

    :cond_53
    invoke-virtual {v8, v5}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld98/cw6;

    const/4 v2, 0x7

    invoke-direct {v1, v5, v4, v2}, Ld98/cw6;-><init>(ZLh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->SS()Lf44/hj;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const v1, 0x7f140503

    if-eqz v0, :cond_54

    const v1, 0x7f1404e3

    :cond_54
    invoke-static {v1, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/g1;

    invoke-direct {v1, v12, v13}, Le00/g1;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v9, v12, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BG(Lf16/p6;Lh14/h3;Lp69/b;)Lcom/anthropic/claude/code/remote/bottomsheet/j;

    move-result-object v19

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf19/br;

    invoke-direct {v1, v12, v15}, Lf19/br;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v9, v0, v8}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BF(Lf16/p6;Lp69/b;Lh9/m;)Li9/d;

    move-result-object v20

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;

    iget-object v0, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;->B:Lf36/lf;

    if-nez v0, :cond_55

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_55

    if-nez v5, :cond_55

    iget-object v0, v9, Lf16/p6;->VR:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_56

    :cond_55
    const/16 v22, 0x1

    :cond_56
    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, v9, Lf16/p6;->VS:Lh9/cj;

    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/16 v23, 0x1

    if-ne v0, v1, :cond_57

    const/16 v23, 0x0

    :cond_57
    new-instance p18, Ld55/g0;

    move-object/from16 p19, p0

    move-object/from16 p20, p27

    move-object/from16 p24, p1

    move-object/from16 p25, v3

    const/16 p26, 0xf

    invoke-direct/range {p18 .. p26}, Ld55/g0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v0, p18

    const v1, 0x36d33845

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v29

    new-instance v33, Lh14/d9;

    move-object/from16 v13, v33

    const/16 v27, 0x0

    const v30, 0x3fc1e

    invoke-direct/range {v13 .. v30}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->SS()Lf44/hj;

    move-result-object v0

    sget-object v1, Lf44/hj;->CG:Lf44/hj;

    if-ne v0, v1, :cond_58

    new-instance v15, Le04/b1;

    const/4 v0, 0x4

    invoke-direct {v15, v14, v9, v0}, Le04/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    goto :goto_11

    :cond_58
    iget-object v0, v9, Lf16/p6;->BB0:Lf33/lx;

    invoke-virtual {v0}, Lf33/lx;->C()Lf33/lp;

    move-result-object v0

    if-eqz v0, :cond_59

    new-instance v15, Lcom/anthropic/claude/code/remote/bottomsheet/k;

    invoke-direct {v15, v9, v12, v14, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/k;-><init>(Lf16/p6;Lh14/h3;Ljava/lang/String;Lf33/lp;)V

    :cond_59
    :goto_11
    if-eqz v15, :cond_5a

    const/4 v14, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const v23, 0x7fff7

    invoke-static/range {v13 .. v23}, Lh14/d9;->B(Lh14/d9;Ljava/lang/String;Lg82/p;Lg82/p;Li9/d;ZZLp69/b;ZLp69/k;I)Lh14/d9;

    move-result-object v33

    :cond_5a
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_5b
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffBaseSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffBaseSelection;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5c

    const v0, 0x447dc3df

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v9, p31, 0xe

    move-object v3, v10

    move-object v4, v12

    move-object/from16 v5, p0

    const/4 v7, 0x0

    const/16 v10, 0x38

    invoke-static/range {v3 .. v10}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BC(Lg32/j;Lh14/h3;Lf16/p6;Lf19/dk;Lp90/b8;Lh9/m;II)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_5c
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffCommitSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffCommitSelection;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5d

    const v0, 0x447dd2fc

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, p31, 0xe

    invoke-static {v10, v12, v9, v8, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BD(Lg32/j;Lh14/h3;Lf16/p6;Lh9/m;I)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_5d
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;

    if-eqz v3, :cond_5e

    const v0, 0x447de196

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;

    new-instance v0, Ld38/dk;

    move-object/from16 v1, p24

    const/16 v2, 0x1c

    invoke-direct {v0, v1, v2}, Ld38/dk;-><init>(Ljava/lang/Object;B)V

    const v1, 0x6d5bb9bc

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    move-object v4, v10

    move-object v5, v9

    const/4 v9, 0x4

    invoke-static/range {v4 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->C0(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;Lf16/p6;Lf19/dk;Li9/d;Lh9/m;I)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_5e
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewCode;

    const/16 v21, 0x1

    if-eqz v3, :cond_68

    const v1, 0x4b41f769    # 1.2711785E7f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    filled-new-array/range {p27 .. p27}, [Ljava/lang/Object;

    move-result-object v1

    new-instance v2, Lf16/c70;

    const/16 v3, 0x1a

    invoke-direct {v2, v3}, Lf16/c70;-><init>(B)V

    invoke-static {v8, v2}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    const/16 v3, 0x30

    invoke-static {v1, v2, v8, v3}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lh9/c6;

    move-object v7, v10

    check-cast v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewCode;

    invoke-virtual {v7}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewCode;->B38()Z

    move-result v1

    if-eqz v1, :cond_5f

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->B88()Z

    move-result v2

    const/4 v1, 0x1

    if-nez v2, :cond_60

    :cond_5f
    const/4 v1, 0x0

    :cond_60
    if-eqz v1, :cond_61

    const v2, 0x447e1cc5

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    const/4 v2, 0x1

    invoke-static {v8, v14, v2}, Li45/c;->B2(Lh9/m;II)Ld78/m;

    move-result-object v5

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_12

    :cond_61
    const v2, 0x4b45f171    # 1.2972401E7f

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v5, 0x0

    :goto_12
    filled-new-array/range {p27 .. p27}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v8, v1}, Lh9/bf;->M(Z)Z

    move-result v3

    new-instance v9, Ld72/kh;

    const/4 v13, 0x6

    invoke-direct {v9, v13, v1}, Ld72/kh;-><init>(BZ)V

    invoke-static {v8, v3, v9}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    invoke-static {v2, v3, v8, v14}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh9/c6;

    iget-object v2, v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewCode;->C:Ljava/lang/String;

    const/4 v7, 0x0

    if-eqz v2, :cond_62

    invoke-static {v2}, Lg25/t;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    :cond_62
    if-nez v7, :cond_63

    const v2, 0x447e377a

    const v7, 0x7f140a55

    invoke-static {v8, v2, v7, v8}, Ld54/ss;->M(Lh9/bf;IILh9/bf;)Ljava/lang/String;

    move-result-object v7

    goto :goto_13

    :cond_63
    const v2, 0x447e3093

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_13
    sget-object v12, Ld71/qp;->B:Lh9/b7;

    and-int/lit8 v2, p31, 0xe

    xor-int/2addr v2, v13

    const/4 v9, 0x4

    const/4 v13, 0x1

    if-le v2, v9, :cond_64

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_65

    :cond_64
    and-int/lit8 v2, p31, 0x6

    if-eq v2, v9, :cond_65

    const/4 v13, 0x0

    :cond_65
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    if-nez v13, :cond_66

    if-ne v9, v0, :cond_67

    :cond_66
    new-instance v9, Ld71/qk;

    const/4 v0, 0x3

    invoke-direct {v9, v14, v0}, Ld71/qk;-><init>(Ld68/fx;I)V

    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_67
    check-cast v9, Ld71/qk;

    invoke-virtual {v12, v9}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v2

    new-instance v33, Lh14/d9;

    new-instance v16, Lg82/s;

    new-instance v0, Lf16/qk;

    const/16 v9, 0x18

    invoke-direct {v0, v2, v7, v9}, Lf16/qk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v9, 0x25b09556

    invoke-static {v9, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    move-object/from16 v9, v16

    const/4 v12, 0x6

    invoke-direct {v9, v12, v0, v14, v7}, Lg82/s;-><init>(ILi9/d;Lj6/w;Ljava/lang/String;)V

    new-instance v18, Lg82/n;

    new-instance v0, Lf19/bs;

    invoke-direct {v0, v1, v3, v10, v6}, Lf19/bs;-><init>(ZLh9/c6;Lg32/j;Lh9/c6;)V

    move-object/from16 v4, v18

    invoke-direct {v4, v0}, Lg82/n;-><init>(Lp69/j;)V

    new-instance v0, Ld72/s;

    move-object v4, v10

    invoke-direct/range {v0 .. v7}, Ld72/s;-><init>(ZLh9/cs;Lh9/c6;Lg32/j;Ld78/m;Lh9/c6;Ljava/lang/String;)V

    const v1, -0x5fa09c49

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    move-object v13, v7

    const/16 v27, 0x0

    const v29, 0x3fe56

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_68
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ChannelMessage;

    if-eqz v3, :cond_69

    const v0, 0x447f31db

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ChannelMessage;

    iget-object v13, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ChannelMessage;->B:Ljava/lang/String;

    new-instance v18, Lg82/n;

    new-instance v0, Lf19/bt;

    invoke-direct {v0, v10, v14}, Lf19/bt;-><init>(Lg32/j;B)V

    move-object/from16 v1, v18

    invoke-direct {v1, v0}, Lg82/n;-><init>(Lp69/j;)V

    new-instance v0, Lf19/bv;

    invoke-direct {v0, v10, v14}, Lf19/bv;-><init>(Lg32/j;B)V

    const v1, 0x1c32b238

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const/16 v21, 0x0

    const/16 v27, 0x0

    const v29, 0x3ff5e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_69
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$RenderedRead;

    if-eqz v3, :cond_6a

    const v0, 0x447f6ace

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$RenderedRead;

    iget-object v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$RenderedRead;->B:Lf33/c51;

    iget-object v1, v0, Lf33/c51;->B:Ljava/lang/String;

    iget-object v2, v0, Lf33/c51;->C:Ljava/lang/String;

    invoke-static {v1, v2, v8, v14}, Lf07/bb;->CP(Ljava/lang/String;Ljava/lang/String;Lh9/m;I)Lh9/c6;

    move-result-object v1

    invoke-static {v0, v1, v8}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BS(Lf33/c51;Lh9/c6;Lh9/m;)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_6a
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;

    if-eqz v3, :cond_6b

    const v0, 0x447f868d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;

    iget-object v3, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->JX:Ljava/lang/String;

    iget-object v4, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->JZ:Lj18/b38;

    iget-object v5, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->K0:Ljava/lang/String;

    iget-object v6, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->K1:Lj18/ns;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/df8;

    const/16 v2, 0x15

    invoke-direct {v1, v9, v2}, Lf16/df8;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp70/m;

    check-cast v7, Lp69/g;

    invoke-static/range {v3 .. v8}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BR(Ljava/lang/String;Lj18/b38;Ljava/lang/String;Lj18/ns;Lp69/g;Lh9/m;)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_6b
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ChannelEvents;

    if-eqz v3, :cond_6c

    const v0, 0x4b754dd6    # 1.6076246E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ChannelEvents;

    iget-object v3, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ChannelEvents;->B:Lj18/lx;

    new-instance v33, Lh14/d9;

    iget-object v0, v3, Lj18/lx;->K0:Lj10/b5;

    iget-object v1, v3, Lj18/lx;->K1:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-static {v0, v1, v8, v14}, Lf16/cm;->BG(Lj10/b5;ILh9/m;I)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Lf16/qk;

    const/16 v1, 0x19

    invoke-direct {v0, v3, v12, v1}, Lf16/qk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x47fdf1b0

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const/16 v21, 0x0

    const/16 v27, 0x0

    const v29, 0x3ff7e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_6c
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewThinking;

    const/4 v4, 0x3

    if-eqz v3, :cond_6e

    const v0, 0x4b8ac819    # 1.8190386E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewThinking;

    iget-object v0, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ViewThinking;->B:Ljava/lang/String;

    const v1, 0x7f1408e4

    invoke-static {v1, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, v9, Lf16/p6;->X2:Lf16/dl6;

    invoke-virtual {v2}, Lf16/dl6;->B()Z

    move-result v2

    invoke-static {v0, v1, v2, v8, v14}, Lf44/ll;->BW(Ljava/lang/String;Ljava/lang/String;ZLh9/m;I)Lf16/db4;

    move-result-object v3

    iget-object v13, v3, Lf16/db4;->CG:Ljava/lang/Object;

    check-cast v13, Ljava/lang/String;

    iget-object v0, v3, Lf16/db4;->CH:Ljava/lang/Object;

    check-cast v0, Lp69/j;

    if-eqz v0, :cond_6d

    new-instance v18, Lg82/m;

    move-object/from16 v1, v18

    invoke-direct {v1, v4, v14, v0}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    :cond_6d
    new-instance v0, Lf16/qk;

    const/16 v1, 0x1a

    invoke-direct {v0, v10, v3, v1}, Lf16/qk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x33d55cd1

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    new-instance v33, Lh14/d9;

    move-object/from16 v12, v33

    const/16 v21, 0x0

    const/16 v27, 0x0

    const v29, 0x3ffde

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_6e
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$NextStepRecordDetail;

    const/4 v6, 0x1

    const v29, 0x3fffe

    if-eqz v3, :cond_6f

    const v0, 0x4480b087

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    const v0, 0x7f140663

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Lf19/bv;

    invoke-direct {v0, v10, v6}, Lf19/bv;-><init>(Lg32/j;B)V

    const v1, -0x505754ae

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const/16 v21, 0x0

    const/16 v27, 0x0

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_6f
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SelectText;

    if-eqz v3, :cond_70

    const v0, 0x4480dc14

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    const v0, 0x7f140bc9

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Lf19/bv;

    const/4 v1, 0x2

    invoke-direct {v0, v10, v1}, Lf19/bv;-><init>(Lg32/j;B)V

    const v1, 0x2b7bf9d3

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const/16 v21, 0x0

    const/16 v27, 0x0

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_70
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$FullMessage;

    if-eqz v3, :cond_71

    const v0, 0x44810d92

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    const v0, 0x7f1405e0

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v18, Lg82/n;

    new-instance v0, Lf19/bt;

    invoke-direct {v0, v10, v6}, Lf19/bt;-><init>(Lg32/j;B)V

    move-object/from16 v1, v18

    invoke-direct {v1, v0}, Lg82/n;-><init>(Lp69/j;)V

    new-instance v0, Lf19/bv;

    invoke-direct {v0, v10, v4}, Lf19/bv;-><init>(Lg32/j;B)V

    const v1, -0x58b0b7ac

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const/16 v27, 0x0

    const v29, 0x3fe5e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_71
    instance-of v4, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;

    move-object v3, v9

    const v21, 0xc00008

    if-eqz v4, :cond_79

    const v1, 0x4ba8e9a6    # 2.2139724E7f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lf36/rh;->D7(Lh9/m;)Lp69/g;

    move-result-object v5

    move-object v7, v10

    check-cast v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;

    iget-object v1, v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;->B:Lj10/b;

    iget-object v4, v1, Lj10/b;->G:Ljava/lang/String;

    if-nez v4, :cond_72

    const/4 v4, 0x0

    :cond_72
    invoke-virtual {v1}, Lj10/b;->getFileName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    and-int/lit8 p5, p31, 0xe

    xor-int/lit8 v1, p5, 0x6

    const/4 v2, 0x1

    const/4 v13, 0x4

    if-le v1, v13, :cond_73

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_74

    :cond_73
    and-int/lit8 v1, p31, 0x6

    if-eq v1, v13, :cond_74

    const/4 v2, 0x0

    :cond_74
    or-int/2addr v2, v9

    new-instance v1, Lf19/bg;

    const/4 v9, 0x3

    invoke-direct {v1, v5, v10, v9}, Lf19/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    invoke-static {v4, v6, v1, v8}, Lf36/rh;->D4(Ljava/lang/String;Ljava/lang/String;Lp69/b;Lh9/m;)Lp69/b;

    move-result-object v4

    iget-object v1, v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;->B:Lj10/b;

    iget-object v1, v1, Lj10/b;->G:Ljava/lang/String;

    if-nez v1, :cond_75

    const v1, 0x4bacfd5a    # 2.26741E7f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/4 v6, 0x0

    goto :goto_14

    :cond_75
    const v2, 0x4bacfd5b    # 2.2674102E7f

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    iget-object v2, v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;->B:Lj10/b;

    invoke-virtual {v2}, Lj10/b;->getFileName()Ljava/lang/String;

    move-result-object v2

    sget-object v5, Lc70/pr;->CJ:Lc70/pr;

    invoke-static {v1, v2, v5, v8}, Lf36/rh;->D9(Ljava/lang/String;Ljava/lang/String;Lc70/pr;Lh9/m;)Lh35/c2;

    move-result-object v6

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_14
    iget-object v1, v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;->B:Lj10/b;

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v1, :cond_76

    if-ne v5, v0, :cond_77

    :cond_76
    new-instance v5, Lf36/bn;

    invoke-direct {v5}, Lf36/bn;-><init>()V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_77
    check-cast v5, Lf36/bn;

    move-object/from16 v51, p27

    check-cast v51, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;

    iget-object v9, v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;->B:Lj10/b;

    iget-object v0, v9, Lj10/b;->G:Ljava/lang/String;

    move-object/from16 v53, v0

    if-nez v0, :cond_78

    const/16 v53, 0x0

    :cond_78
    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/c69;

    const/16 v2, 0xb

    invoke-direct {v1, v5, v2}, Lf16/c69;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lp69/b;

    new-instance v0, Lf13/c2;

    move-object v1, v10

    move-object/from16 v2, p24

    const/4 v7, 0x2

    invoke-direct/range {v0 .. v7}, Lf13/c2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x52b20db8

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object p3

    or-int p5, v21, p5

    move-object/from16 v52, v9

    move-object/from16 p4, v8

    invoke-static/range {v51 .. v59}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BH(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;Lj10/b;Ljava/lang/String;Lf16/p6;Lh14/h3;Lp69/b;Li9/d;Lh9/m;I)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_79
    instance-of v6, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;

    move-object v4, v9

    const v28, 0xc30008

    if-eqz v6, :cond_7b

    const v0, 0x4bcb5810    # 2.6652704E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v1, v10

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;

    iget-object v2, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;->JX:Lj10/b;

    iget-object v3, v2, Lj10/b;->G:Ljava/lang/String;

    if-nez v3, :cond_7a

    const/4 v3, 0x0

    :cond_7a
    new-instance v0, Lf16/c70;

    const/16 v6, 0x1b

    invoke-direct {v0, v6}, Lf16/c70;-><init>(B)V

    invoke-static {v8, v0}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    new-instance v53, Lf16/j4;

    move-object/from16 p2, p27

    move-object/from16 p3, p25

    const/16 p4, 0x9

    invoke-direct/range {v53 .. v58}, Lf16/j4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v0, v53

    const v7, 0x292140c9

    invoke-static {v7, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    and-int/lit8 v9, p31, 0xe

    or-int v9, v28, v9

    invoke-static/range {v1 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BH(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;Lj10/b;Ljava/lang/String;Lf16/p6;Lh14/h3;Lp69/b;Li9/d;Lh9/m;I)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_7b
    instance-of v6, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;

    if-eqz v6, :cond_7e

    const v1, 0x4be4e9aa    # 3.0004052E7f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    move-object v3, v10

    check-cast v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;

    iget-object v1, v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;->B:Lj10/b;

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v1, :cond_7c

    if-ne v7, v0, :cond_7d

    :cond_7c
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v7

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7d
    check-cast v7, Lh9/c6;

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/cr8;

    invoke-direct {v1, v7, v13}, Lf16/cr8;-><init>(Lh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    move-object v1, v10

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;

    iget-object v2, v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;->B:Lj10/b;

    iget-object v3, v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;->C:Ljava/lang/String;

    new-instance v0, Lf16/qk;

    const/16 v9, 0x1b

    invoke-direct {v0, v10, v7, v9}, Lf16/qk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v7, -0x5b0b70b6

    invoke-static {v7, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    and-int/lit8 v9, p31, 0xe

    or-int v9, v21, v9

    invoke-static/range {v1 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BH(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;Lj10/b;Ljava/lang/String;Lf16/p6;Lh14/h3;Lp69/b;Li9/d;Lh9/m;I)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_7e
    instance-of v6, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;

    if-eqz v6, :cond_7f

    const v0, 0x4bf5558e    # 3.2156444E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v1, v10

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;

    move-object v0, v10

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;

    iget-object v2, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;->JX:Lj10/b;

    iget-object v3, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;->JZ:Ljava/lang/String;

    new-instance v0, Lf16/c70;

    const/16 v7, 0x1c

    invoke-direct {v0, v7}, Lf16/c70;-><init>(B)V

    invoke-static {v8, v0}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    new-instance v0, Lf16/qk;

    invoke-direct {v0, v10, v9, v7}, Lf16/qk;-><init>(Ljava/lang/Object;Lg06/t;B)V

    const v7, 0x20c7ddcb

    invoke-static {v7, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    and-int/lit8 v9, p31, 0xe

    or-int v9, v28, v9

    invoke-static/range {v1 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BH(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;Lj10/b;Ljava/lang/String;Lf16/p6;Lh14/h3;Lp69/b;Li9/d;Lh9/m;I)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_7f
    sget-object v5, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentPdf;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentPdf;

    invoke-static {v11, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_80

    const v0, 0x4c0a2151    # 3.6209988E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_80
    instance-of v5, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PlanView;

    const/16 v21, 0x0

    if-eqz v5, :cond_81

    const v0, 0x44847f79

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    const v0, 0x7f1406ee

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance p23, Ld52/c;

    move-object/from16 p25, p0

    move/from16 p26, p29

    const/16 p28, 0x11

    invoke-direct/range {p23 .. p28}, Ld52/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;B)V

    move-object/from16 v0, p23

    const v1, -0x49677011

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const/16 v27, 0x0

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_81
    sget-object v5, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundTasksDetail;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundTasksDetail;

    invoke-static {v11, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_82

    const v0, 0x4484dfee

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    const v0, 0x7f140a6f

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Lf19/bq;

    invoke-direct {v0, v9, v12, v6}, Lf19/bq;-><init>(Lf16/p6;Lh14/h3;B)V

    const v1, 0x326bde70

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const v29, 0x1ff7e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_82
    instance-of v5, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SideChat;

    if-eqz v5, :cond_86

    const v3, 0x4c389dee    # 4.8396216E7f

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    iget-object v1, v9, Lf16/p6;->BH0:Lf33/cd6;

    invoke-virtual {v1}, Lf33/cd6;->L()Lf33/cd8;

    move-result-object v2

    if-nez v2, :cond_83

    const v0, 0x4c389ded    # 4.8396212E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_15

    :cond_83
    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v3, Lf16/lt;

    const/16 v4, 0xd

    invoke-direct {v3, v9, v4}, Lf16/lt;-><init>(Lf16/p6;B)V

    invoke-static {v8, v1, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/j;

    invoke-static {v8, v7, v1}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    const-class v1, Lg74/n;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lg74/n;

    sget-object v1, Lg74/p;->B:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lg74/b1;

    iget-object v1, v9, Lf16/p6;->BH0:Lf33/cd6;

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SideChat;

    iget-object v3, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SideChat;->JX:Lc70/lt;

    iget-boolean v4, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SideChat;->JZ:Z

    const v5, 0x7f1423b8

    invoke-static {v5, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v5

    iget-object v6, v9, Lf16/p6;->B98:Lf15/fc;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v9, v7

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v9, :cond_84

    if-ne v7, v0, :cond_85

    :cond_84
    invoke-static {v12, v13}, Lg74/q;->J(Lg74/n;Lg74/b1;)Lc62/b7;

    move-result-object v7

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_85
    check-cast v7, Lp69/g;

    const/4 v9, 0x0

    invoke-static/range {v1 .. v9}, Lf07/x;->H6(Lf33/cd6;Lf33/cd8;Lc70/lt;ZLjava/lang/String;Lf15/fc;Lp69/g;Lh9/m;I)Ll88/cr;

    move-result-object v3

    new-instance v33, Lh14/d9;

    iget-object v13, v3, Ll88/cr;->CG:Ljava/lang/Object;

    check-cast v13, Ljava/lang/String;

    new-instance v16, Lg82/m;

    iget-object v0, v3, Ll88/cr;->CH:Ljava/lang/Object;

    check-cast v0, Li9/d;

    move-object/from16 v1, v16

    const/4 v4, 0x3

    invoke-direct {v1, v4, v14, v0}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    new-instance v18, Lg82/m;

    iget-object v0, v3, Ll88/cr;->CJ:Ljava/lang/Object;

    check-cast v0, Li9/d;

    move-object/from16 v1, v18

    invoke-direct {v1, v4, v14, v0}, Lg82/m;-><init>(ILjava/lang/Object;Lp69/j;)V

    iget-object v0, v3, Ll88/cr;->CM:Ljava/lang/Object;

    move-object/from16 v25, v0

    check-cast v25, Le6/b8;

    new-instance v0, Lf19/bz;

    invoke-direct {v0, v3, v14}, Lf19/bz;-><init>(Ll88/cr;B)V

    const v1, -0x7e14f0ba

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v26

    iget-object v0, v3, Ll88/cr;->CL:Ljava/lang/Object;

    move-object/from16 v28, v0

    check-cast v28, Li9/d;

    move-object/from16 v12, v33

    const/16 v27, 0x0

    const v29, 0x2bf56

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_15
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_86
    instance-of v5, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundWorkflow;

    const/16 v42, 0x0

    if-eqz v5, :cond_8c

    const v1, 0x4c4df190    # 5.398688E7f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    move-object v1, v10

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundWorkflow;

    iget-object v4, v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundWorkflow;->B:Ljava/lang/String;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_87

    sget-object v1, Lf19/cc;->CF:Lf19/cc;

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_87
    check-cast v1, Lp70/m;

    check-cast v1, Lp69/j;

    const/16 v0, 0x180

    invoke-static {v9, v4, v1, v8, v0}, Lf16/cq3;->CM(Lf16/p6;Ljava/lang/Object;Lp69/j;Lh9/m;I)Lj18/ch;

    move-result-object v1

    if-nez v1, :cond_8a

    const v0, 0x4c4f607a    # 5.43626E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v0, p31, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    const/4 v13, 0x4

    if-le v0, v13, :cond_88

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_89

    :cond_88
    and-int/lit8 v0, p31, 0x6

    if-eq v0, v13, :cond_89

    const/4 v1, 0x0

    :cond_89
    or-int/2addr v1, v3

    new-instance v0, Lf19/c8;

    invoke-direct {v0, v12, v10, v14}, Lf19/c8;-><init>(Lh14/h3;Lg32/j;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v7, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_16

    :cond_8a
    const v0, 0x4c520735    # 5.505762E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v9, Lf16/p6;->WZ:Lf33/bq;

    invoke-virtual {v0}, Lf33/bq;->L()Ljava/util/Set;

    move-result-object v0

    iget-object v2, v1, Lj18/ch;->JX:Ljava/lang/String;

    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    iget-object v0, v1, Lj18/ch;->K3:Lj18/cn;

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    new-instance v4, Lf16/c70;

    invoke-direct {v4, v13}, Lf16/c70;-><init>(B)V

    invoke-static {v8, v4}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    const/16 v5, 0x30

    invoke-static {v0, v4, v8, v5}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lh9/c6;

    const v0, 0x7f140a72

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v34

    iget-object v0, v9, Lf16/p6;->X0:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-static {v1, v0}, Lf36/rh;->D0(Lj18/ch;Z)Z

    move-result v0

    if-eqz v0, :cond_8b

    new-instance v39, Lg82/n;

    new-instance v0, Ld37/hs;

    const/16 v5, 0xc

    invoke-direct {v0, v4, v2, v5}, Ld37/hs;-><init>(Ljava/lang/Object;ZB)V

    move-object/from16 v5, v39

    invoke-direct {v5, v0}, Lg82/n;-><init>(Lp69/j;)V

    :cond_8b
    new-instance v33, Lh14/d9;

    new-instance v0, Ld52/c;

    const/16 v5, 0x12

    invoke-direct/range {v0 .. v5}, Ld52/c;-><init>(Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x7fe79316

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v49

    const v50, 0x1ff5e

    invoke-direct/range {v33 .. v50}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_16
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_8c
    instance-of v3, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundShellOutput;

    if-eqz v3, :cond_90

    const v1, 0x4c6ab84d    # 6.153042E7f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundShellOutput;

    iget-object v3, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BackgroundShellOutput;->B:Ljava/lang/String;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_8d

    sget-object v1, Lf19/cd;->CF:Lf19/cd;

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8d
    check-cast v1, Lp70/m;

    check-cast v1, Lp69/j;

    const/16 v0, 0x180

    invoke-static {v9, v3, v1, v8, v0}, Lf16/cq3;->CM(Lf16/p6;Ljava/lang/Object;Lp69/j;Lh9/m;I)Lj18/ch;

    move-result-object v3

    const/4 v1, 0x0

    if-eqz v3, :cond_8e

    iget-object v0, v3, Lj18/ch;->JZ:Ljava/lang/String;

    if-eqz v0, :cond_8e

    iget-object v1, v9, Lf16/p6;->X6:Lh9/b3;

    invoke-virtual {v1}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj18/dv3;

    :cond_8e
    if-eqz v3, :cond_8f

    if-eqz v1, :cond_8f

    const v0, 0x4c73a4bc    # 6.386968E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v3, v1, v9, v8}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BT(Lj18/ch;Lj18/dv3;Lf16/p6;Lh9/m;)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_17

    :cond_8f
    const v0, 0x4c71f4ac    # 6.3427248E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/bm;

    const/4 v2, 0x7

    invoke-direct {v1, v12, v2}, Le00/bm;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v7, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_17
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_90
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionDebugDetails;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionDebugDetails;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_92

    const v1, 0x4c771dce    # 6.4780088E7f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_91

    new-instance v0, Lf16/tx;

    const/16 v1, 0x14

    invoke-direct {v0, v9, v1}, Lf16/tx;-><init>(Lf16/p6;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_91
    check-cast v4, Lh9/dq;

    const-class v0, Lq14/c;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq14/c;

    const-class v0, Lg62/c;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg62/c;

    new-instance v18, Lg82/n;

    new-instance v0, Lf19/q;

    move-object/from16 v1, p12

    const/4 v5, 0x2

    invoke-direct/range {v0 .. v5}, Lf19/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v3, v18

    invoke-direct {v3, v0}, Lg82/n;-><init>(Lp69/j;)V

    new-instance v33, Lh14/d9;

    new-instance v0, Lf16/j4;

    move-object v3, v12

    const/16 v5, 0xa

    invoke-direct/range {v0 .. v5}, Lf16/j4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x21b91874

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    const-string v13, "Debug"

    move-object/from16 v12, v33

    const v29, 0x1ff5e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_92
    instance-of v5, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;

    move-object v3, v12

    if-eqz v5, :cond_9d

    const v1, 0x4c95759b    # 7.8359768E7f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    const/4 v13, 0x3

    if-ne v5, v0, :cond_98

    iget-object v1, v9, Lf16/p6;->QK:Lf33/jw;

    iget-object v1, v1, Lf33/jw;->K6:Lh9/b3;

    invoke-virtual {v1}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk73/b0;

    const/4 v7, 0x0

    if-eqz v1, :cond_93

    iget v1, v1, Lk73/b0;->JX:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    :cond_93
    invoke-virtual/range {p0 .. p0}, Lf16/p6;->S6()Lc70/kb;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eq v1, v6, :cond_95

    const/4 v2, 0x2

    if-eq v1, v2, :cond_94

    const/4 v6, 0x0

    if-ne v1, v13, :cond_96

    sget-object v6, Lc70/tn;->CJ:Lc70/tn;

    goto :goto_18

    :cond_94
    sget-object v6, Lc70/tn;->CH:Lc70/tn;

    goto :goto_18

    :cond_95
    sget-object v6, Lc70/tn;->CG:Lc70/tn;

    :cond_96
    :goto_18
    move-object v1, v10

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;

    iget-boolean v2, v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;->C:Z

    if-eqz v2, :cond_97

    new-instance v5, Lk73/f3;

    invoke-direct {v5, v7, v6}, Lk73/f3;-><init>(Ljava/lang/Integer;Lc70/tn;)V

    goto :goto_19

    :cond_97
    new-instance v5, Lk73/f5;

    iget-object v1, v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;->B:Lk73/fj;

    invoke-direct {v5, v1, v7, v6}, Lk73/f5;-><init>(Lk73/fj;Ljava/lang/Integer;Lc70/tn;)V

    :goto_19
    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_98
    check-cast v5, Lk73/f7;

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;

    iget-boolean v7, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;->C:Z

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v0, :cond_99

    const v0, 0x7fffffff

    const/4 v1, 0x6

    invoke-static {v0, v14, v14, v1}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object v2

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_99
    check-cast v2, Lp92/p;

    if-eqz v7, :cond_9a

    const v0, 0x44895ff9    # 1098.9991f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    move-object v6, v2

    goto :goto_1a

    :cond_9a
    const v0, 0x448964f3

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lk43/b;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp92/p;

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_1a
    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf19/br;

    const/4 v10, 0x1

    invoke-direct {v1, v12, v10}, Lf19/br;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v5, v6, v0, v8, v14}, Lj78/c0;->C2(Lk73/f7;Lp92/p;Lp69/b;Lh9/m;I)Lk73/bh;

    move-result-object v1

    if-eqz v7, :cond_9b

    const v0, 0x4ca61325    # 8.7071016E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v14, v8, v14, v10}, Ld5/t;->B0(ILh9/m;II)Ld5/dl;

    move-result-object v5

    new-instance v33, Lh14/d9;

    const v0, 0x7f14279d

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Lf16/cn8;

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Lf16/cn8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x494b1310    # 831793.0f

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    move-object/from16 v25, v5

    const/16 v27, 0x0

    const v29, 0x3bf76

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_1b

    :cond_9b
    const v0, 0x4cb8bf90    # 9.6861312E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v3, v9, Lf16/p6;->QK:Lf33/jw;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v2, Lf16/df8;

    const/16 v4, 0x19

    invoke-direct {v2, v9, v4}, Lf16/df8;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp70/m;

    check-cast v0, Lp69/g;

    invoke-static {v3, v0, v8}, Lf07/bv;->C0(Lf33/jf;Lp69/g;Lh9/m;)Lf19/gc;

    move-result-object v3

    invoke-virtual/range {p1 .. p1}, Lh14/h3;->J()Lh14/g6;

    move-result-object v0

    iget-boolean v4, v0, Lh14/g6;->G:Z

    invoke-static {v14, v8, v14, v10}, Ld5/t;->B0(ILh9/m;II)Ld5/dl;

    move-result-object v2

    const v0, 0x7f1427c5

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v34

    new-instance v39, Le04/b1;

    move-object/from16 v0, v39

    invoke-direct {v0, v1, v3, v13}, Le04/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    xor-int/lit8 v41, v4, 0x1

    move-object/from16 v46, v2

    if-nez v4, :cond_9c

    const/16 v46, 0x0

    :cond_9c
    new-instance v33, Lh14/d9;

    new-instance v0, Ld44/dq;

    move-object/from16 v5, p17

    move-object v7, v1

    move v1, v4

    move-object v4, v7

    const/16 v6, 0x14

    invoke-direct/range {v0 .. v6}, Ld44/dq;-><init>(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0xc9e8167

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v49

    const v50, 0x1bf5e

    invoke-direct/range {v33 .. v50}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_1b
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_9d
    instance-of v4, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BuyCredits;

    if-eqz v4, :cond_a0

    const v0, 0x4cd82fb2    # 1.13343888E8f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {p1 .. p1}, Lh14/h3;->M()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;

    if-nez p13, :cond_9e

    const v0, 0x4cda28c6    # 1.14378288E8f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_1d

    :cond_9e
    const v1, 0x4cda28c7    # 1.14378296E8f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    move-object v1, v10

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BuyCredits;

    iget-object v4, v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$BuyCredits;->JX:Lc70/vh;

    if-eqz v0, :cond_9f

    sget-object v5, Lh14/gl;->CF:Lh14/gl;

    goto :goto_1c

    :cond_9f
    sget-object v5, Lh14/gl;->CG:Lh14/gl;

    :goto_1c
    and-int/lit8 v9, p31, 0xe

    move-object/from16 v1, p19

    move-object v2, v10

    move-object/from16 v6, p13

    const/4 v7, 0x0

    const/16 v10, 0x20

    invoke-virtual/range {v1 .. v10}, Li62/cs;->C(Ljava/lang/Object;Lh14/h3;Lc70/vh;Lh14/gl;Li63/b;ZLh9/m;II)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_1d
    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_a0
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionStatus;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionStatus;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/16 v4, 0x8

    if-eqz v3, :cond_a1

    const v0, 0x448b47b7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    const v0, 0x7f1422a3

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Lf16/l3;

    invoke-direct {v0, v9, v4}, Lf16/l3;-><init>(Lf16/p6;B)V

    const v1, -0x6accfc09

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const v29, 0x1ff7e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_a1
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionRepositories;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionRepositories;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/16 v27, 0x0

    if-eqz v3, :cond_a3

    const v0, 0x4ce71110

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld38/fb;

    const/16 v1, 0x18

    invoke-direct {v0, v9, v12, v1}, Ld38/fb;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x23ba7021

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v19

    const v0, 0x7f140837

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->VJ()Z

    move-result v0

    if-nez v0, :cond_a2

    const/16 v19, 0x0

    :cond_a2
    new-instance v33, Lh14/d9;

    new-instance v0, Lf16/l3;

    const/16 v1, 0x9

    invoke-direct {v0, v9, v1}, Lf16/l3;-><init>(Lf16/p6;B)V

    const v1, 0x11065278

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const v29, 0x3ff3e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_a3
    sget-object v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionPullRequests;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$SessionPullRequests;

    invoke-static {v11, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    move-object/from16 v5, v30

    if-nez v3, :cond_a9

    invoke-static {v11, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a9

    invoke-static {v11, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a9

    instance-of v1, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ScheduleTaskDetails;

    if-eqz v1, :cond_a4

    const v0, 0x448d697d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v33, Lh14/d9;

    const v0, 0x7f1407b5

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v13

    new-instance v0, Lf19/bw;

    invoke-direct {v0, v10, v9, v12}, Lf19/bw;-><init>(Lg32/j;Lf16/p6;Lh14/h3;)V

    const v1, 0x3102600f

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_a4
    instance-of v1, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;

    if-eqz v1, :cond_a8

    const v1, 0x4d293f4a

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    check-cast v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;

    iget-object v1, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->C:Ljava/lang/String;

    iget-object v2, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->D:Ljava/lang/String;

    iget-object v3, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->B:Ljava/lang/String;

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v1, :cond_a5

    if-ne v12, v0, :cond_a6

    :cond_a5
    sget-object v0, Lh26/s;->B:Lp79/v;

    iget-object v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->C:Ljava/lang/String;

    iget-object v1, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->D:Ljava/lang/String;

    iget-object v2, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->B:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lh26/s;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh26/r;

    move-result-object v12

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a6
    check-cast v12, Lh26/r;

    new-instance v0, Ld58/t;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Ld58/t;-><init>(B)V

    invoke-static {v8, v0}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lp69/j;

    move-object/from16 v18, v8

    const/4 v13, 0x0

    const/16 v16, 0x3

    const/high16 v19, 0x30000

    const/16 v20, 0xce

    invoke-static/range {v12 .. v20}, Lf44/l0;->P(Lh26/r;Ljava/util/List;Lf44/hd;Lp69/j;ILp90/b8;Lh9/m;II)Lf44/k5;

    move-result-object v3

    new-instance v33, Lh14/d9;

    iget-object v13, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->B:Ljava/lang/String;

    iget-boolean v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->F:Z

    if-eqz v0, :cond_a7

    sget-object v17, Lf07/bb;->C:Li9/d;

    if-nez v17, :cond_a7

    new-instance v0, Lf19/g;

    invoke-direct {v0, v4}, Lf19/g;-><init>(B)V

    new-instance v17, Li9/d;

    move-object/from16 v1, v17

    const v2, 0x1721bb2f

    invoke-direct {v1, v2, v0, v14}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v17, Lf07/bb;->C:Li9/d;

    :cond_a7
    new-instance v0, Lf16/bm2;

    const/16 v1, 0xa

    invoke-direct {v0, v3, v1}, Lf16/bm2;-><init>(Ljava/lang/Object;B)V

    const v1, -0x532a5170

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    move-object/from16 v12, v33

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const v29, 0x3ff6e

    invoke-direct/range {v12 .. v29}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto/16 :goto_21

    :cond_a8
    const v0, 0x44700e17

    invoke-static {v0, v8}, Ld98/fq;->R(ILh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_a9
    const v0, 0x4cfeebd2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v10, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v18

    invoke-static {v10, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v17

    if-nez v18, :cond_aa

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->ZH()Ljava/util/List;

    move-result-object v1

    :cond_aa
    if-eqz v18, :cond_ab

    iget-object v0, v9, Lf16/p6;->R9:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/util/List;

    goto :goto_1e

    :cond_ab
    if-eqz v17, :cond_ac

    iget-object v0, v9, Lf16/p6;->R8:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/util/List;

    goto :goto_1e

    :cond_ac
    iget-object v0, v9, Lf16/p6;->RG:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/util/List;

    :goto_1e
    if-eqz v18, :cond_ae

    :cond_ad
    const/4 v3, 0x2

    goto :goto_1f

    :cond_ae
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface/range {v16 .. v16}, Ljava/util/List;->size()I

    move-result v2

    if-lez v0, :cond_af

    const/4 v3, 0x3

    if-gtz v2, :cond_b0

    :cond_af
    const/4 v3, 0x1

    if-gtz v0, :cond_b0

    const/4 v3, 0x0

    if-gtz v2, :cond_ad

    :cond_b0
    :goto_1f
    new-instance v33, Lh14/d9;

    if-eqz v17, :cond_b1

    const v0, 0x448cb16a

    const v2, 0x7f142250

    invoke-static {v8, v0, v2, v8}, Ld54/ss;->M(Lh9/bf;IILh9/bf;)Ljava/lang/String;

    move-result-object v34

    goto :goto_20

    :cond_b1
    const v0, 0x448cb9ef

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    if-nez v3, :cond_b2

    const/4 v3, 0x1

    :cond_b2
    invoke-static {v3}, Ld2/fn;->X(I)I

    move-result v0

    const v2, 0x7f14074a

    if-eqz v0, :cond_b3

    const v2, 0x7f14068b

    if-eq v0, v6, :cond_b3

    const v2, 0x7f140914

    :cond_b3
    invoke-static {v2, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v34

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_20
    new-instance v12, Ld51/bz;

    move-object v13, v9

    move-object/from16 v14, p24

    move-object v15, v1

    move-object/from16 v18, p26

    move-object/from16 v19, p1

    move-object/from16 v20, p15

    const/16 v21, 0x7

    invoke-direct/range {v12 .. v21}, Ld51/bz;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v0, -0x4ad0ee72

    invoke-static {v0, v12, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v49

    move/from16 v48, v17

    const v50, 0x1ff7e

    invoke-direct/range {v33 .. v50}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_21
    invoke-static {v11}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BM(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;)I

    move-result v0

    invoke-static {v0}, Ld2/fn;->X(I)I

    move-result v0

    if-eqz v0, :cond_b7

    const/4 v1, 0x1

    if-eq v0, v1, :cond_b5

    const/4 v1, 0x2

    if-ne v0, v1, :cond_b4

    const v0, 0x448e7e3c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    goto :goto_23

    :cond_b4
    const v0, 0x448e5ba4

    invoke-static {v0, v8}, Ld98/fq;->R(ILh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_b5
    const v0, 0x4d4020b7    # 2.01460592E8f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    if-eqz v33, :cond_b6

    invoke-static/range {v33 .. v33}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BZ(Lh14/d9;)Lh14/d9;

    move-result-object v33

    goto :goto_23

    :cond_b6
    const/16 v33, 0x0

    goto :goto_23

    :cond_b7
    const v0, 0x4d3eb3fb    # 1.9996664E8f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x0

    if-eqz v33, :cond_b8

    invoke-static/range {v33 .. v33}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BZ(Lh14/d9;)Lh14/d9;

    move-result-object v0

    :cond_b8
    if-nez v0, :cond_b9

    const v0, 0x4d3eb3fa    # 1.99966624E8f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->B4()V

    const/16 v33, 0x0

    goto :goto_22

    :cond_b9
    const v1, 0x448e68e7

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-static {v0, v8}, Lf44/lv;->CN(Lh14/d9;Lh9/m;)Lh14/d9;

    move-result-object v33

    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_22
    invoke-virtual {v8}, Lh9/bf;->B4()V

    :goto_23
    invoke-virtual {v8}, Lh9/bf;->B4()V

    return-object v33

    :cond_ba
    invoke-static/range {p27 .. p27}, Lg32/k;->B(Lg32/j;)Ljava/lang/String;

    move-result-object v10

    const-string v0, "The session screen\'s sheet has no page for "

    const-string v1, ": push only a PickerSheetDestination or a CodeRemoteBottomSheetDestination on its router"

    invoke-static {v0, v10, v1}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->L(Ljava/lang/Object;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public static final K(Lh9/c6;)Z
    .locals 1

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public static final L(Lj18/dv3;ZLf16/b96;ZLj18/dv3;Lf16/dm6;Ljava/lang/String;Lp69/b;Lh9/m;I)V
    .locals 10

    move-object/from16 v9, p8

    check-cast v9, Lh9/bf;

    const v0, 0x28be7f48

    invoke-virtual {v9, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p9

    invoke-static {v9, p0, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v9, p1, v3, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {v9, p2, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v9, p3, v3, v0}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v9, p4, v3, v1, v0}, Lg51/d;->CH(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {v9, p5, v3, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v9, v1, v3, v0}, Lg51/d;->DB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v9, v1, v3, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v7

    invoke-static {v9, v7}, Lg51/d;->JB(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v9}, Lh9/bf;->C6()V

    and-int/lit8 v0, p9, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v9}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v9}, Lh9/bf;->C4()V

    :cond_0
    invoke-virtual {v9}, Lh9/bf;->B0()V

    invoke-static {p0}, Lf16/dq6;->N(Lj18/dv3;)Lf16/dq5;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->KT:Lg98/d;

    goto :goto_0

    :pswitch_0
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->CF:Lg98/d;

    goto :goto_0

    :pswitch_1
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->LP:Lg98/d;

    goto :goto_0

    :pswitch_2
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->CF:Lg98/d;

    goto :goto_0

    :pswitch_3
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->FN:Lg98/d;

    goto :goto_0

    :pswitch_4
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->JB:Lg98/d;

    goto :goto_0

    :pswitch_5
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->JB:Lg98/d;

    goto :goto_0

    :pswitch_6
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->D1:Lg98/d;

    goto :goto_0

    :pswitch_7
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->DX:Lg98/d;

    goto :goto_0

    :pswitch_8
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->DN:Lg98/d;

    goto :goto_0

    :pswitch_9
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->DN:Lg98/d;

    goto :goto_0

    :pswitch_a
    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v8, v0, Lg98/c;->DT:Lg98/d;

    :goto_0
    new-instance v0, Ld44/dq;

    move-object v1, p0

    move-object v2, p4

    move-object v3, p5

    move v4, p3

    move-object v5, p2

    const/16 v6, 0x13

    invoke-direct/range {v0 .. v6}, Ld44/dq;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;B)V

    const v1, -0x71d350b6

    invoke-static {v1, v0, v9}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v4

    and-int/lit8 v0, v7, 0x70

    or-int/lit16 v0, v0, 0x6000

    shr-int/lit8 v1, v7, 0xf

    and-int/lit16 v1, v1, 0x380

    or-int/2addr v0, v1

    shr-int/lit8 v1, v7, 0x9

    and-int/lit16 v6, v1, 0x1c00

    or-int/2addr v6, v0

    move-object v0, v8

    move v1, p1

    move-object/from16 v2, p7

    move-object/from16 v3, p6

    move-object v5, v9

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->B5(Lg98/d;ZLp69/b;Ljava/lang/String;Li9/d;Lh9/m;II)V

    goto :goto_1

    :cond_1
    invoke-virtual {v9}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v9}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v9, Ld54/sp;

    move/from16 p8, p9

    invoke-direct/range {v9 .. v18}, Ld54/sp;-><init>(Lj18/dv3;ZLf16/b96;ZLj18/dv3;Lf16/dm6;Ljava/lang/String;Lp69/b;I)V

    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void

    :pswitch_data_0
    .packed-switch 0x0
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

.method public static final M(Lj18/dv3;Ljava/lang/String;Lj6/w;Lh9/m;I)V
    .locals 11

    invoke-static {p0}, Lf16/dp7;->M(Lj18/dv3;)Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-static {p1}, Lf16/dp7;->Q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_0
    const/4 v0, 0x1

    invoke-static {p1, v0}, Lk67/bc_;->BK(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0}, Lf16/dq6;->N(Lj18/dv3;)Lf16/dq5;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    packed-switch v1, :pswitch_data_0

    goto :goto_0

    :pswitch_0
    invoke-static {p0}, Lf16/dq6;->M(Lj18/dv3;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    :pswitch_1
    invoke-static {v0}, Lk67/fq;->BM(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-static {p0}, Lf16/dq6;->N(Lj18/dv3;)Lf16/dq5;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x0

    packed-switch v1, :pswitch_data_1

    goto :goto_1

    :pswitch_2
    invoke-static {p0}, Lf16/dq6;->M(Lj18/dv3;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_2

    :goto_1
    move-object v3, p3

    check-cast v3, Lh9/bf;

    const v1, -0x77899a86

    invoke-virtual {v3, v1}, Lh9/bf;->CD(I)V

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static {v3}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v1

    iget-object v1, v1, Lj93/b9;->W:Lj93/b8;

    iget-object v1, v1, Lj93/b8;->B:Lj93/b7;

    iget-object v8, v1, Lj93/b7;->N:Ln4/bs;

    invoke-virtual {v3, v2}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_2
    :pswitch_3
    move-object v3, p3

    check-cast v3, Lh9/bf;

    const v1, -0x778adb6c    # -7.3770003E-34f

    invoke-virtual {v3, v1}, Lh9/bf;->CD(I)V

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static {v3}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v1

    iget-object v1, v1, Lj93/b9;->W:Lj93/b8;

    iget-object v1, v1, Lj93/b8;->C:Le73/r;

    iget-object v8, v1, Le73/r;->K:Ljava/lang/Object;

    check-cast v8, Ln4/bs;

    invoke-virtual {v3, v2}, Lh9/bf;->Z(Z)V

    :goto_2
    invoke-static {p3}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-object v1, v1, Lj93/x;->B:Lj93/s;

    invoke-interface {v1}, Lj93/s;->BQ()J

    move-result-wide v3

    const/4 v1, 0x2

    if-eqz v5, :cond_3

    const/4 v1, 0x5

    :cond_3
    shl-int/lit8 v2, p4, 0x3

    and-int/lit16 p0, v2, 0x380

    const/high16 v2, 0x180000

    or-int/2addr p0, v2

    move-object v2, p2

    move-object v10, p3

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v9, 0x0

    const/16 p1, 0x130

    invoke-static/range {v0 .. v12}, Lh01/bv;->F(Ljava/lang/String;ILj6/w;JLo5/m;ZILn4/bs;Lp69/g;Lh9/m;II)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_3
    .end packed-switch
.end method

.method public static final N(ZLjava/lang/String;Lj6/w;ILh9/bf;I)V
    .locals 25

    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_0

    sget-object p2, Lj6/s;->CF:Lj6/s;

    :cond_0
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_1

    const/16 p3, 0x1

    :cond_1
    move-object/from16 v0, p1

    move/from16 v1, p3

    invoke-static {v0, v1}, Lk67/bc_;->BK(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static/range {p4 .. p4}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v1

    iget-object v1, v1, Lj93/b9;->W:Lj93/b8;

    iget-object v1, v1, Lj93/b8;->B:Lj93/b7;

    iget-object v1, v1, Lj93/b7;->N:Ln4/bs;

    move-object/from16 v4, p4

    move-object/from16 v20, v1

    if-eqz p0, :cond_2

    const v1, -0x37d0d6e8

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    invoke-static/range {p4 .. p4}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-object v1, v1, Lj93/x;->B:Lj93/s;

    invoke-interface {v1}, Lj93/s;->M()J

    move-result-wide v2

    :goto_0
    const/4 v1, 0x0

    invoke-virtual {v4, v1}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_2
    const v1, -0x37d0d287

    invoke-virtual {v4, v1}, Lh9/bf;->CD(I)V

    invoke-static/range {p4 .. p4}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-object v1, v1, Lj93/x;->B:Lj93/s;

    invoke-interface {v1}, Lj93/s;->DR()J

    move-result-wide v2

    goto :goto_0

    :goto_1
    move-object/from16 v1, p2

    move/from16 v17, p3

    move-object/from16 v21, p4

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-wide v9, v5

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-wide v13, v5

    const/4 v15, 0x2

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x180

    const v24, 0x1aff8

    invoke-static/range {v0 .. v24}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    return-void
.end method

.method public static final P(Le4/dg;Ljava/lang/String;Lj18/dv3;Lj18/dv3;Lf16/dm6;ZLf16/b96;ZLh9/bf;)V
    .locals 10

    move v4, p5

    sget-object v9, Lj6/s;->CF:Lj6/s;

    move-object/from16 v8, p8

    const/high16 v6, 0x3f800000    # 1.0f

    const/4 v7, 0x0

    if-eqz p1, :cond_0

    const v0, 0x8d9de4d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-interface {p0, v9, v6, v7}, Le4/dg;->C(Lj6/w;FZ)Lj6/w;

    move-result-object v6

    move/from16 v4, p7

    move-object v5, p1

    const/4 v9, 0x4

    invoke-static/range {v4 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->N(ZLjava/lang/String;Lj6/w;ILh9/bf;I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    return-void

    :cond_0
    const v0, 0x8dc8964

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {p2, v8}, Lf36/b02;->CK(Lj18/dv3;Lh9/m;)Ljava/lang/String;

    move-result-object v1

    invoke-static {p3}, Lf16/dq6;->G(Lj18/dv3;)Ljava/lang/String;

    move-result-object p5

    if-nez p5, :cond_2

    const v0, 0x8dd1df9    # 1.3308E-33f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    if-nez p4, :cond_1

    const v0, 0x8dd1df8    # 1.3307999E-33f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/4 p5, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {p4, p3, v8, v7}, Lf36/b02;->DS(Lf16/dm6;Lj18/dv3;Lh9/m;I)Ljava/lang/String;

    move-result-object p5

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_0
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_2
    const v0, 0x4a9bc1f4    # 5103866.0f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    invoke-static {p2}, Lf16/dq6;->V(Lj18/dv3;)I

    move-result p2

    if-nez p2, :cond_3

    const/4 v3, 0x0

    if-eqz v4, :cond_4

    invoke-static {p3}, Lf16/dq6;->N(Lj18/dv3;)Lf16/dq5;

    move-result-object v0

    sget-object v2, Lf16/dq5;->CJ:Lf16/dq5;

    if-eq v0, v2, :cond_3

    sget-object v2, Lf16/dq5;->CG:Lf16/dq5;

    if-eq v0, v2, :cond_3

    sget-object v2, Lf16/dq5;->CH:Lf16/dq5;

    if-ne v0, v2, :cond_4

    :cond_3
    const/4 v3, 0x1

    :cond_4
    invoke-virtual {p3}, Lj18/dv3;->C()Lj18/cx8;

    move-result-object p1

    if-eqz p1, :cond_6

    iget-object v0, p1, Lj18/cx8;->F:Ljava/lang/String;

    if-nez v0, :cond_5

    iget-object v0, p1, Lj18/cx8;->G:Ljava/lang/String;

    if-nez v0, :cond_5

    iget-object v0, p1, Lj18/cx8;->H:Ljava/lang/String;

    :cond_5
    if-nez v0, :cond_7

    :cond_6
    const/4 p1, 0x0

    :cond_7
    move/from16 v0, p7

    move-object v4, v8

    const/4 v2, 0x0

    const/4 p4, 0x1

    if-eqz p1, :cond_a

    const v3, 0x8e66404

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    invoke-interface {p0, v9, v6, p4}, Le4/dg;->C(Lj6/w;FZ)Lj6/w;

    move-result-object p0

    sget-object v3, Le4/q;->D:Le4/j;

    sget-object v5, Lj6/c;->K1:Lj6/k;

    invoke-static {v3, v5, v8, v7}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v3

    invoke-static {v8, p0, v3}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    iget-object v5, p1, Lj18/cx8;->F:Ljava/lang/String;

    const v3, 0x7fffffff

    if-nez v5, :cond_8

    const/4 v3, 0x1

    :cond_8
    const/4 v5, 0x2

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->N(ZLjava/lang/String;Lj6/w;ILh9/bf;I)V

    if-nez p5, :cond_9

    const v0, 0x71af8b2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x0

    :goto_2
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_9
    const v0, 0x71af8b3

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Lf16/cs1;

    const/16 v1, 0xb

    invoke-direct {v0, p5, p3, v1}, Lf16/cs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x557aadb3

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    goto :goto_2

    :goto_3
    iget-object v1, p1, Lj18/cx8;->H:Ljava/lang/String;

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xc

    invoke-static/range {v0 .. v6}, Lf44/lv;->B5(Lp69/j;Ljava/lang/String;Lj6/w;Lj6/d;Lh9/m;II)V

    invoke-virtual {v8, p4}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto/16 :goto_9

    :cond_a
    const/4 p2, 0x0

    if-eqz v3, :cond_c

    if-eqz p5, :cond_c

    invoke-static {p5}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_c

    const v3, 0x4a9c3c3b    # 5119517.5f

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    sget-object v3, Lm4/cm;->H:Lh9/b0;

    invoke-virtual {v8, v3}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lo6/d;

    invoke-interface {v3}, Lo6/d;->D7()F

    move-result v3

    const/high16 v5, 0x3fc00000    # 1.5f

    cmpl-float v3, v3, v5

    if-ltz v3, :cond_b

    const/4 p2, 0x1

    :cond_b
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_c
    const v3, 0x8eb4ffa

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_4
    move-object/from16 p1, p6

    const/4 v3, 0x0

    const/4 v5, 0x6

    if-eqz p2, :cond_f

    const p2, 0x8ecc193

    invoke-virtual {v8, p2}, Lh9/bf;->CD(I)V

    invoke-interface {p0, v9, v6, p4}, Le4/dg;->C(Lj6/w;FZ)Lj6/w;

    move-result-object p0

    invoke-virtual/range {p8 .. p8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    sget-object p2, Lh9/l;->B:Lh9/bs;

    if-ne v6, p2, :cond_d

    sget-object v6, Lf19/cf;->B:Lf19/cf;

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v6, Lm1/c7;

    invoke-static {v8, p0, v6}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->N(ZLjava/lang/String;Lj6/w;ILh9/bf;I)V

    const/16 v0, 0x30

    invoke-static {p3, p5, v9, v8, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->M(Lj18/dv3;Ljava/lang/String;Lj6/w;Lh9/m;I)V

    if-eqz p6, :cond_e

    const v0, 0x4262b239

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget p0, p1, Lf16/b96;->B:I

    iget p1, p1, Lf16/b96;->C:I

    move-object v0, v9

    const/high16 v1, 0x41000000    # 8.0f

    const/4 v4, 0x0

    const/16 v5, 0xe

    invoke-static/range {v0 .. v5}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object p2

    move-object p4, v8

    const/4 p3, 0x0

    const/16 p5, 0x180

    const/16 p6, 0x8

    invoke-static/range {p0 .. p6}, Lh04/d;->C(IILj6/w;Ln4/bs;Lh9/m;II)V

    :goto_5
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_e
    const v0, 0x9f54c1e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_5

    :goto_6
    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_9

    :cond_f
    const p2, 0x9000426

    invoke-virtual {v8, p2}, Lh9/bf;->CD(I)V

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->N(ZLjava/lang/String;Lj6/w;ILh9/bf;I)V

    const/high16 v1, 0x41000000    # 8.0f

    if-eqz p5, :cond_10

    invoke-static {p5}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_10

    const v0, 0x9012e48

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v9, v1}, Le4/dn;->W(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-static {v0, v8}, Le4/q;->F(Lj6/w;Lh9/m;)V

    invoke-interface {p0, v9, v6, v7}, Le4/dg;->C(Lj6/w;FZ)Lj6/w;

    move-result-object p0

    invoke-static {p3, p5, p0, v8, v7}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->M(Lj18/dv3;Ljava/lang/String;Lj6/w;Lh9/m;I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_7

    :cond_10
    const v0, 0x903651f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_7
    if-eqz p6, :cond_11

    const v0, 0x90420d1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v9, v1}, Le4/dn;->W(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-static {v0, v8}, Le4/q;->F(Lj6/w;Lh9/m;)V

    iget v0, p1, Lf16/b96;->B:I

    iget v1, p1, Lf16/b96;->C:I

    const/4 v5, 0x0

    const/16 v6, 0xc

    invoke-static/range {v0 .. v6}, Lh04/d;->C(IILj6/w;Ln4/bs;Lh9/m;II)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_8

    :cond_11
    const v0, 0x906adff

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_8
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_9
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final Q(Lf19/k;Lf33/m5;Lh9/m;I)V
    .locals 4

    check-cast p2, Lh9/bf;

    const v0, -0x6dab87af

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, p1, p3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p2, v3}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/c69;

    const/16 v2, 0xa

    invoke-direct {v1, p1, v2}, Lf16/c69;-><init>(Ljava/lang/Object;B)V

    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    shl-int/lit8 v1, v3, 0x3

    and-int/lit8 v1, v1, 0x70

    or-int/lit8 v1, v1, 0x40

    invoke-virtual {p0, v0, p2, v1}, Lf19/k;->C(Lp69/b;Lh9/m;I)V

    shr-int/lit8 v0, v3, 0x3

    and-int/lit8 v0, v0, 0xe

    invoke-static {p1, p2, v0}, Lf36/jx;->B2(Lf33/m5;Lh9/m;I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Lf16/db;

    const/16 v2, 0x1a

    invoke-direct {v1, p0, p1, p3, v2}, Lf16/db;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final R(Lf16/p6;Lf36/lf;Ljava/util/Set;Lp69/g;Lp69/k;Lp69/b;Lp69/g;Lp69/b;Lh14/fw;Lf19/df;ILh9/m;III)V
    .locals 41

    move-object/from16 v8, p11

    move-object/from16 v11, p9

    move-object/from16 v9, p0

    iget-object v10, v9, Lf16/p6;->BB0:Lf33/lx;

    iget-object v6, v9, Lf16/p6;->B54:Lf33/nq;

    move-object/from16 v33, v6

    check-cast v8, Lh9/bf;

    const v0, 0x21233850

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p12

    invoke-static {v8, v9, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v4, p1

    invoke-static {v8, v4, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v3, v0}, Lg51/d;->F9(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v5, p14

    invoke-static {v8, v11, v3, v5, v0}, Lg51/d;->G3(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v12

    and-int/lit16 v3, v5, 0x400

    if-eqz v3, :cond_0

    or-int/lit8 v16, p13, 0x6

    goto :goto_0

    :cond_0
    and-int/lit8 v0, p13, 0x6

    move/from16 v16, p13

    if-nez v0, :cond_3

    const/4 v0, -0x1

    if-eqz p10, :cond_1

    invoke-static/range {p10 .. p10}, Ld2/fn;->X(I)I

    move-result v0

    :cond_1
    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_2

    const/4 v1, 0x4

    :cond_2
    or-int v16, p13, v1

    :cond_3
    :goto_0
    const v0, 0x12492493

    and-int/2addr v0, v12

    const v1, 0x12492492

    if-ne v0, v1, :cond_4

    and-int/lit8 v0, v16, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    and-int/lit8 v0, v12, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_4c

    and-int/lit16 v0, v5, 0x200

    if-eqz v0, :cond_6

    const/4 v11, 0x0

    :cond_6
    if-eqz v3, :cond_7

    const/16 p10, 0x2

    :cond_7
    sget-object v14, Lh9/l;->B:Lh9/bs;

    const/16 v5, 0x20

    const/4 v15, 0x0

    if-nez v11, :cond_8

    const v0, 0x41a6d42f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v13, 0x0

    goto/16 :goto_2

    :cond_8
    const v0, 0x6536ee12

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x24

    invoke-static {v12, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf19/b1;

    invoke-direct {v1, v9, v4}, Lf19/b1;-><init>(Lf16/p6;Lf36/lf;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/b;

    shr-int/lit8 v18, v12, 0x18

    iget-object v0, v11, Lf19/df;->D:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    iget-object v13, v11, Lf19/df;->G:Lf19/dc;

    if-eqz v13, :cond_9

    iget-object v0, v11, Lf19/df;->F:Ljava/lang/Object;

    if-eq v0, v3, :cond_a

    :cond_9
    const/4 v13, 0x0

    :cond_a
    if-nez v13, :cond_d

    const v0, -0x31d31a4c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_b

    if-ne v13, v14, :cond_c

    :cond_b
    invoke-interface/range {v17 .. v17}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lf19/dc;

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v13, Lf19/dc;

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_d
    const v0, 0x6a69736

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_1
    and-int/lit8 v0, v18, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v1, 0x1

    if-le v0, v5, :cond_e

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    :cond_e
    and-int/lit8 v0, v18, 0x30

    if-eq v0, v5, :cond_f

    const/4 v1, 0x0

    :cond_f
    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf16/df4;

    const/16 v2, 0x12

    invoke-direct {v1, v11, v3, v13, v2}, Lf16/df4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_2
    if-nez v13, :cond_11

    const v0, 0x6536f6c0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v14, :cond_10

    invoke-static/range {p0 .. p1}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BN(Lf16/p6;Lf36/lf;)Lf19/dc;

    move-result-object v13

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_10
    check-cast v13, Lf19/dc;

    :goto_3
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_11
    const v0, 0x6536ed2f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_3

    :goto_4
    const/16 v35, 0x0

    if-eqz v11, :cond_12

    iget-object v0, v11, Lf19/df;->H:Lh9/cj;

    move-object/from16 v35, v0

    :cond_12
    if-nez v35, :cond_13

    const v0, 0x65372a6a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-array v0, v15, [Ljava/lang/Object;

    invoke-static {v12, v5}, Lg51/r;->D(II)Z

    move-result v1

    new-instance v2, Lf19/b3;

    invoke-direct {v2, v4, v15}, Lf19/b3;-><init>(Lf36/lf;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    invoke-static {v0, v1, v8, v15}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v35

    check-cast v35, Lh9/c6;

    :goto_5
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_13
    const v0, 0x65372706

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_5

    :goto_6
    if-eqz p1, :cond_14

    const v0, 0x653748df

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v2, v35

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/cr8;

    const/16 v3, 0x1b

    invoke-direct {v1, v2, v3}, Lf16/cr8;-><init>(Lh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    :goto_7
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_8

    :cond_14
    const v0, 0x41b28372

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_7

    :goto_8
    const/16 v32, 0x0

    if-eqz v11, :cond_15

    iget-object v0, v11, Lf19/df;->K:Lh9/cj;

    move-object/from16 v32, v0

    :cond_15
    if-nez v32, :cond_17

    const v0, 0x41b8a228

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v32

    move-object/from16 v0, v32

    if-ne v0, v14, :cond_16

    invoke-static {v15}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v32

    move-object/from16 v0, v32

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_16
    check-cast v32, Lh9/c6;

    :goto_9
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_a

    :cond_17
    const v0, 0x65377c80

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_9

    :goto_a
    invoke-virtual {v6}, Lf33/nq;->S()Lf33/nw;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->BM8()Lf33/z5;

    move-result-object v0

    instance-of v0, v0, Lf33/z2;

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    iget-object v0, v9, Lf16/p6;->Z4:Lf33/v6;

    iget-object v0, v0, Lf33/v6;->X:Lf33/bt4;

    iget-object v0, v0, Lf33/bt4;->F:Lj4/x;

    invoke-static {v0}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf16/d12;

    const/4 v5, 0x0

    if-eqz v0, :cond_18

    iget-object v5, v0, Lf16/d12;->B:Lj18/w5;

    :cond_18
    iget-object v0, v6, Lf33/nq;->BC:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf34/fr;

    instance-of v0, v0, Lf34/fn;

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    const/4 v0, 0x4

    invoke-static {v12, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/lt;

    const/16 v2, 0xe

    invoke-direct {v1, v9, v2}, Lf16/lt;-><init>(Lf16/p6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/j;

    invoke-static/range {v3 .. v8}, Lh9/j;->M(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-virtual {v10}, Lf33/lx;->M()Z

    move-result v37

    invoke-virtual {v10}, Lf33/lx;->J()Lf34/fr;

    move-result-object v7

    instance-of v0, v7, Lf34/fp;

    if-nez v0, :cond_19

    instance-of v0, v7, Lf34/fn;

    const/4 v4, 0x0

    if-eqz v0, :cond_1a

    :cond_19
    const/4 v4, 0x1

    :cond_1a
    invoke-virtual/range {v33 .. v33}, Lf33/nq;->R()Lf34/fq;

    move-result-object v28

    if-eqz v37, :cond_1b

    if-nez v4, :cond_1c

    :cond_1b
    const/16 v28, 0x0

    :cond_1c
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v14, :cond_1d

    invoke-static {v15}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v6

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1d
    check-cast v6, Lh9/c6;

    invoke-interface {v6}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf34/fm;

    if-eqz v0, :cond_1e

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->ST()Z

    move-result v0

    if-nez v0, :cond_1e

    const/16 v38, 0x1

    if-nez v4, :cond_1f

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->B05()Z

    move-result v0

    if-eqz v0, :cond_1f

    :cond_1e
    const/16 v38, 0x0

    :cond_1f
    invoke-interface {v6}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf34/fm;

    invoke-static/range {v38 .. v38}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v17

    move/from16 v5, v38

    invoke-virtual {v8, v5}, Lh9/bf;->M(Z)Z

    move-result v1

    new-instance v2, Ld54/bn4;

    const/16 v0, 0xd

    invoke-direct {v2, v5, v6, v0}, Ld54/bn4;-><init>(ZLh9/c6;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/j;

    move-object/from16 v0, v17

    invoke-static {v3, v0, v1, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    move-object/from16 v3, v28

    if-nez v28, :cond_22

    invoke-interface {v6}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf34/fm;

    if-eqz v38, :cond_20

    if-nez v4, :cond_21

    :cond_20
    const/4 v3, 0x0

    :cond_21
    if-nez v3, :cond_22

    move-object v3, v7

    :cond_22
    instance-of v0, v3, Lf34/fn;

    nop

    if-nez v0, :cond_34

    instance-of v0, v3, Lf34/fp;

    nop

    if-nez v0, :cond_34

    instance-of v0, v3, Lf34/ff;

    nop

    if-eqz v0, :cond_27

    const v0, 0x65388849

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    if-eqz v37, :cond_24

    invoke-virtual/range {v33 .. v33}, Lf33/nq;->N()Z

    move-result v0

    if-nez v0, :cond_23

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->ZM()Lj18/d59;

    move-result-object v0

    if-eqz v0, :cond_23

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->BG4()Z

    move-result v0

    if-nez v0, :cond_23

    sget-object v10, Lf36/m1;->CH:Lf36/m1;

    goto/16 :goto_10

    :cond_23
    sget-object v10, Lf36/lw;->CH:Lf36/lw;

    goto/16 :goto_10

    :cond_24
    invoke-virtual {v10}, Lf33/lx;->C()Lf33/lp;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_25

    iget-object v1, v0, Lf33/lp;->F:Lf44/gw;

    :cond_25
    if-eqz v1, :cond_26

    sget-object v10, Lf36/lz;->CH:Lf36/lz;

    goto/16 :goto_10

    :cond_26
    sget-object v10, Lf36/lx;->CH:Lf36/lx;

    goto/16 :goto_10

    :cond_27
    instance-of v4, v3, Lf34/fm;

    sget-object v10, Lf36/m5;->CH:Lf36/m5;

    if-eqz v4, :cond_28

    move-object v0, v3

    check-cast v0, Lf34/fm;

    iget-object v0, v0, Lf34/fm;->B:Lf34/fl;

    sget-object v1, Lf34/fk;->CH:Lf34/fk;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_28

    const v0, 0x6538d70b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_10

    :cond_28
    if-eqz v4, :cond_30

    const v0, 0x6538e31b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v3, Lf34/fm;

    iget-object v0, v3, Lf34/fm;->B:Lf34/fl;

    sget-object v1, Lf34/fh;->CH:Lf34/fh;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_29

    const v0, 0x6538f394

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lk42/k;->CH:Lk42/k;

    const/4 v1, 0x6

    invoke-static {v0, v8, v1}, Lj77/fg;->BB(Lk42/t;Lh9/m;I)Ln4/l;

    move-result-object v0

    iget-object v3, v0, Ln4/l;->CG:Ljava/lang/String;

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_f

    :cond_29
    sget-object v1, Lf34/fj;->CH:Lf34/fj;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2a

    const v0, 0x6538fbef

    const v1, 0x7f141227    # 1.9682E38f

    invoke-static {v8, v0, v1, v8, v15}, Ld37/b5;->Q(Lh9/bf;IILh9/bf;Z)Ljava/lang/String;

    move-result-object v3

    goto :goto_f

    :cond_2a
    const v0, 0x41e7f631

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v3}, Lf34/fm;->R()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_2d

    const v0, 0x653913ff

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, 0x7f140507

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {v33 .. v33}, Lf33/nq;->N()Z

    move-result v0

    if-eqz v0, :cond_2b

    iget-object v0, v9, Lf16/p6;->X9:Lf33/ds;

    invoke-virtual {v0}, Lf33/ds;->D()Z

    move-result v0

    if-nez v0, :cond_2c

    :cond_2b
    const/4 v3, 0x0

    :cond_2c
    :goto_b
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_c

    :cond_2d
    const v0, 0x65390748

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_b

    :goto_c
    if-nez v3, :cond_2f

    const v0, 0x65392656

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, 0x7f140506

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {v33 .. v33}, Lf33/nq;->N()Z

    move-result v0

    if-nez v0, :cond_2e

    invoke-virtual/range {v33 .. v33}, Lf33/nq;->T()Z

    move-result v0

    if-nez v0, :cond_2e

    const/4 v3, 0x0

    :cond_2e
    :goto_d
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_e

    :cond_2f
    const v0, 0x653907f1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_d

    :goto_e
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_f
    new-instance v10, Lf36/m2;

    invoke-direct {v10, v3}, Lf36/m2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_10

    :cond_30
    instance-of v4, v3, Lf34/fq;

    nop

    if-eqz v4, :cond_31

    move-object v0, v3

    check-cast v0, Lf34/fq;

    iget-boolean v0, v0, Lf34/fq;->K5:Z

    if-eqz v0, :cond_31

    const v0, 0x653938eb

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_10

    :cond_31
    if-eqz v4, :cond_32

    move-object v0, v3

    check-cast v0, Lf34/fq;

    iget-boolean v1, v0, Lf34/fq;->K4:Z

    if-eqz v1, :cond_32

    iget-object v0, v0, Lf34/fq;->JX:Lh26/r;

    iget-object v0, v0, Lh26/r;->B:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_32

    const v0, 0x653947f4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    sget-object v10, Lf36/m0;->CH:Lf36/m0;

    goto :goto_10

    :cond_32
    if-eqz v4, :cond_33

    const v0, 0x653952dc

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    new-instance v10, Lf36/m4;

    invoke-direct {v10, v3}, Lf36/m4;-><init>(Ljava/lang/Object;)V

    goto :goto_10

    :cond_33
    const v0, 0x65387187

    invoke-static {v0, v15, v8}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_34
    const v0, 0x653876d3

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->ST()Z

    move-result v0

    if-eqz v0, :cond_35

    sget-object v10, Lf36/lv;->CH:Lf36/lv;

    goto :goto_10

    :cond_35
    sget-object v10, Lf36/m3;->CH:Lf36/m3;

    :goto_10
    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v36

    if-nez v0, :cond_36

    move-object/from16 v0, v36

    if-ne v0, v14, :cond_37

    :cond_36
    invoke-static {v15}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v36

    move-object/from16 v0, v36

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_37
    check-cast v36, Lh9/c6;

    iget-object v0, v9, Lf16/p6;->BW2:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v17

    instance-of v0, v10, Lf36/m3;

    if-nez v0, :cond_38

    instance-of v0, v10, Lf36/lv;

    if-eqz v0, :cond_39

    :cond_38
    const/4 v1, 0x0

    goto :goto_11

    :cond_39
    instance-of v0, v10, Lf36/lw;

    sget-object v1, Lf33/m1;->CH:Lf33/m1;

    if-nez v0, :cond_3a

    instance-of v0, v10, Lf36/m1;

    if-nez v0, :cond_3a

    instance-of v0, v10, Lf36/lx;

    if-nez v0, :cond_3a

    instance-of v0, v10, Lf36/lz;

    if-nez v0, :cond_3a

    instance-of v0, v10, Lf36/m0;

    if-eqz v0, :cond_3c

    :cond_3a
    if-eqz v17, :cond_41

    :cond_3b
    const/4 v1, 0x0

    goto :goto_11

    :cond_3c
    instance-of v0, v10, Lf36/m2;

    if-nez v0, :cond_3d

    instance-of v0, v10, Lf36/m5;

    if-eqz v0, :cond_3e

    :cond_3d
    if-nez v17, :cond_3b

    sget-object v1, Lf33/m0;->CH:Lf33/m0;

    goto :goto_11

    :cond_3e
    move-object v0, v10

    check-cast v0, Lf36/m4;

    iget-object v0, v0, Lf36/m4;->B:Ljava/lang/Object;

    check-cast v0, Lf34/fq;

    iget-object v0, v0, Lf34/fq;->JX:Lh26/r;

    iget-object v0, v0, Lh26/r;->B:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3f

    if-eqz v17, :cond_40

    :cond_3f
    const/4 v1, 0x0

    :cond_40
    if-nez v1, :cond_41

    invoke-interface/range {v36 .. v36}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf33/lz;

    :cond_41
    :goto_11
    iget-object v0, v9, Lf16/p6;->B99:Lf33/m5;

    if-eqz v37, :cond_42

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->B05()Z

    move-result v2

    if-nez v2, :cond_42

    const/4 v1, 0x0

    :cond_42
    sget-object v2, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {v8, v2}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    shl-int/lit8 v3, v16, 0x9

    and-int/lit16 v5, v3, 0x1c00

    move/from16 v3, p10

    move-object v4, v8

    invoke-static/range {v0 .. v5}, Lf36/jx;->B4(Lf33/m5;Lf33/m2;Ljava/lang/Object;ILh9/m;I)V

    if-eqz v11, :cond_43

    instance-of v0, v10, Lf36/m4;

    if-nez v0, :cond_43

    iget-object v0, v11, Lf19/df;->P:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf19/dg;

    if-eqz v0, :cond_43

    iget-boolean v0, v0, Lf19/dg;->JZ:Z

    const/4 v1, 0x1

    if-ne v0, v1, :cond_43

    iget-object v0, v11, Lf19/df;->N:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf19/fj;

    if-eqz v0, :cond_43

    const v0, 0x653a4797

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/high16 v0, 0x20000000

    invoke-static {v12, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf19/b4;

    invoke-direct {v1, v11, v15}, Lf19/b4;-><init>(Lf19/df;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    :goto_12
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_13

    :cond_43
    const v0, 0x420f3db2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_12

    :goto_13
    iget-object v0, v9, Lf16/p6;->BF1:Lf33/ln;

    const v1, -0x4e2c62b9

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-static/range {p0 .. p0}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BJ(Lf16/p6;)Z

    move-result v1

    if-nez v1, :cond_44

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v3, 0x0

    goto/16 :goto_14

    :cond_44
    invoke-virtual {v0}, Lf33/ln;->C()Ljava/util/List;

    move-result-object v5

    invoke-virtual {v0}, Lf33/ln;->D()Lf44/hd;

    move-result-object v2

    const-class v0, Lj73/b9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lj73/b9;

    and-int/lit8 v0, v12, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    const/4 v3, 0x4

    if-le v0, v3, :cond_45

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_46

    :cond_45
    and-int/lit8 v0, v12, 0x6

    if-eq v0, v3, :cond_46

    const/4 v1, 0x0

    :cond_46
    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_47

    if-ne v3, v14, :cond_48

    :cond_47
    new-instance v3, Lf44/hf;

    new-instance v16, Lf16/df8;

    const-string v20, ""

    const-string v21, "b0b70e0a45c5"

    move-object/from16 v18, p0

    const/16 v17, 0x1

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x1d

    invoke-direct/range {v16 .. v23}, Lf16/df8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v19, Lf19/cl;

    const-string v23, ""

    const-string v24, "0ea7228fff0a"

    move-object/from16 v21, p0

    const/16 v20, 0x1

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-direct/range {v19 .. v26}, Lf19/cl;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v20, Lf19/cl;

    const-string v24, ""

    const-string v25, "5b4c67ea3cda"

    move-object/from16 v22, p0

    const/16 v21, 0x1

    const/16 v23, 0x0

    const/16 v27, 0x1

    invoke-direct/range {v20 .. v27}, Lf19/cl;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v22, Lf16/r7;

    move-object/from16 v0, v22

    const/4 v1, 0x1

    invoke-direct {v0, v9, v4, v1}, Lf16/r7;-><init>(Lf16/p6;Lj73/b9;B)V

    new-instance v23, Lc26/b5;

    move-object/from16 v0, v23

    const/16 v1, 0xd

    invoke-direct {v0, v1}, Lc26/b5;-><init>(B)V

    move-object/from16 v17, v5

    move-object/from16 v18, v16

    move-object/from16 v16, v3

    move-object/from16 v21, v20

    move-object/from16 v20, v2

    invoke-direct/range {v16 .. v23}, Lf44/hf;-><init>(Ljava/util/List;Lp69/g;Lp69/g;Lf44/hd;Lp69/g;Lp69/b;Lp69/b;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_48
    check-cast v3, Lf44/hf;

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_14
    const/4 v2, 0x4

    invoke-static {v12, v2}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/pf;

    const/16 v4, 0x16

    invoke-direct {v1, v9, v4}, Lf16/pf;-><init>(Lf16/p6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Lp69/g;

    new-instance v0, Lf16/ks;

    const/16 v1, 0x14

    invoke-direct {v0, v9, v1}, Lf16/ks;-><init>(Lf16/p6;B)V

    const v1, -0x31041b5e

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v30

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v12, v2}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf16/df4;

    const/16 v2, 0x9

    invoke-direct {v1, v7, v9, v6, v2}, Lf16/df4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v31

    check-cast v31, Lp69/b;

    invoke-virtual/range {v33 .. v33}, Lf33/nq;->T()Z

    move-result v0

    if-eqz v0, :cond_49

    const/16 v31, 0x0

    goto :goto_15

    :cond_49
    invoke-virtual/range {v33 .. v33}, Lf33/nq;->N()Z

    move-result v0

    if-eqz v0, :cond_4b

    move-object/from16 v6, v33

    iget-object v0, v6, Lf33/nq;->B1:Lf16/kt;

    invoke-virtual {v0}, Lf16/kt;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4a

    if-nez v0, :cond_4b

    iget-object v0, v6, Lf33/nq;->C4:Lp90/bf;

    if-eqz v0, :cond_4b

    invoke-virtual {v0}, Lp90/cm;->S()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_4b

    :cond_4a
    iget-object v0, v6, Lf33/nq;->N:Lf16/kt;

    invoke-virtual {v0}, Lf16/kt;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_4b

    const/16 v31, 0x0

    :cond_4b
    :goto_15
    iget-object v0, v9, Lf16/p6;->VT:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v33

    const v0, 0x20004

    invoke-static {v12, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/lc;

    move-object/from16 v4, p5

    const/16 v2, 0x8

    invoke-direct {v1, v4, v9, v2}, Lf16/lc;-><init>(Lp69/b;Lf16/p6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v34

    check-cast v34, Lp69/b;

    new-instance v0, Lf19/b5;

    move-object/from16 v14, p1

    move-object v15, v13

    move-object v13, v0

    move/from16 v16, v37

    move-object/from16 v17, p0

    move-object/from16 v18, v32

    move-object/from16 v19, p2

    move-object/from16 v20, p3

    move-object/from16 v21, p4

    move-object/from16 v22, p5

    move-object/from16 v23, p6

    move-object/from16 v24, v3

    move-object/from16 v25, v35

    move-object/from16 v26, v36

    move-object/from16 v27, v11

    invoke-direct/range {v13 .. v28}, Lf19/b5;-><init>(Lf36/lf;Lf19/dc;ZLf16/p6;Lh9/c6;Ljava/util/Set;Lp69/g;Lp69/k;Lp69/b;Lp69/g;Lf44/hf;Lh9/c6;Lh9/c6;Lf19/df;Lf34/fq;)V

    const v1, -0x276142e2

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v35

    shr-int/lit8 v0, v12, 0x15

    and-int/lit8 v0, v0, 0x70

    const/high16 v1, 0x180000

    or-int/2addr v0, v1

    shr-int/lit8 v1, v12, 0x9

    const v2, 0xe000

    and-int/2addr v1, v2

    or-int v37, v0, v1

    move-object/from16 v24, v10

    move-object/from16 v25, p8

    move-object/from16 v27, v3

    move-object/from16 v28, p7

    move/from16 v32, v38

    move-object/from16 v36, v8

    const/16 v26, 0x0

    const/16 v38, 0x30

    const/16 v39, 0x4

    invoke-static/range {v24 .. v39}, Lf36/lq;->L(Lf36/m7;Lh14/fw;Lj6/w;Lf44/hf;Lp69/b;Lp69/g;Lp69/j;Lp69/b;ZZLp69/b;Li9/d;Lh9/m;III)V

    goto :goto_16

    :cond_4c
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_16
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4d

    new-instance v40, Lf19/b2;

    move-object/from16 p9, v11

    move/from16 p11, p12

    move/from16 p12, p13

    move/from16 p13, p14

    invoke-direct/range {v40 .. v54}, Lf19/b2;-><init>(Lf16/p6;Lf36/lf;Ljava/util/Set;Lp69/g;Lp69/k;Lp69/b;Lp69/g;Lp69/b;Lh14/fw;Lf19/df;IIII)V

    move-object/from16 v1, v40

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4d
    return-void
.end method

.method public static final S(Lf34/fq;ZLf16/p6;Lf36/lf;Lp69/b;Ljava/lang/String;Lp69/g;Ljava/util/Set;Lp69/g;Lp69/k;Lp69/b;Lp69/g;Lf19/ds;Lf44/hf;Lh9/c6;Le4/c9;Lp69/g;Lf19/df;Lh9/m;II)V
    .locals 46

    move-object/from16 v8, p18

    sget-object v43, Lh9/l;->B:Lh9/bs;

    check-cast v8, Lh9/bf;

    const v0, 0xe54ae1d

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p19

    move-object/from16 v6, p0

    invoke-static {v8, v6, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v9, p2

    invoke-static {v8, v9, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v3, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v12

    move-object/from16 v0, p10

    move/from16 v1, p20

    invoke-static {v8, v0, v1, v1}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p11

    invoke-static {v8, v5, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p12

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p13

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p14

    invoke-static {v8, v2, v1, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p15

    invoke-static {v8, v2, v1, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v34

    const/high16 v0, 0x180000

    and-int/2addr v0, v1

    if-nez v0, :cond_1

    move-object/from16 v0, p16

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_0

    const/high16 v1, 0x100000

    :cond_0
    or-int v34, v34, v1

    :cond_1
    const/high16 v0, 0xc00000

    and-int v0, p20, v0

    if-nez v0, :cond_3

    move-object/from16 v0, p17

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_2

    const/high16 v1, 0x800000

    :cond_2
    or-int v34, v34, v1

    :cond_3
    const v0, 0x12492493

    and-int/2addr v0, v12

    const v1, 0x12492492

    if-ne v0, v1, :cond_4

    const v0, 0x492493

    and-int v0, v0, v34

    const/4 v1, 0x0

    const v2, 0x492492

    if-eq v0, v2, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    and-int/lit8 v0, v12, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_4e

    iget-object v3, v9, Lf16/p6;->KF:Lj10/fz;

    const-class v0, Lg12/j;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg12/j;

    sget-object v0, Lm4/cm;->J:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v40

    check-cast v40, Lk1/p;

    invoke-static {v5, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v41

    invoke-static/range {p1 .. p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v13, Lp51/k;

    invoke-direct {v13, v6, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v7, 0x100

    invoke-static {v12, v7}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/pf;

    const/16 v2, 0x17

    invoke-direct {v1, v9, v2}, Lf16/pf;-><init>(Lf16/p6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lp69/g;

    new-instance v0, Lf16/j4;

    move-object/from16 v1, p17

    move-object v2, v9

    const/4 v5, 0x7

    invoke-direct/range {v0 .. v5}, Lf16/j4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v16, v0

    move-object/from16 v17, v8

    const/4 v14, 0x1

    const/16 v18, 0x30

    invoke-static/range {v13 .. v18}, Lf36/jx;->CH(Ljava/lang/Object;ZLp69/g;Lp69/k;Lh9/m;I)Le98/bn;

    move-result-object v3

    iget-object v0, v3, Le98/bn;->CG:Ljava/lang/Object;

    move-object/from16 v26, v0

    check-cast v26, Lp51/k;

    move-object/from16 v0, v26

    iget-object v10, v0, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v10, Lf34/fq;

    iget-object v0, v0, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v36

    iget-object v4, v10, Lf34/fq;->JX:Lh26/r;

    move-object/from16 v38, v4

    iget-object v0, v3, Le98/bn;->CH:Ljava/lang/Object;

    move-object/from16 v35, v0

    check-cast v35, Lf44/k5;

    if-eqz v36, :cond_6

    invoke-virtual/range {p2 .. p2}, Lf16/p6;->B05()Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_6
    invoke-virtual {v10, v6}, Lg51/c;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/16 v16, 0x1

    if-nez v0, :cond_8

    :cond_7
    const/16 v16, 0x0

    :cond_8
    if-eqz p17, :cond_9

    const v0, -0x341c2e82    # -2.9860604E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v34, 0x15

    and-int/lit8 v0, v0, 0xe

    or-int/lit8 v18, v0, 0x40

    and-int/lit16 v0, v12, 0x380

    or-int v18, v18, v0

    move-object v13, v1

    move-object/from16 v14, v35

    move-object v15, v9

    invoke-static/range {v13 .. v18}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->W(Lf19/df;Lf44/k5;Lf16/p6;ZLh9/m;I)V

    :goto_0
    const/4 v11, 0x0

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_9
    const v0, -0x4f68adbb

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    move-object/from16 v5, v35

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v44

    move-object/from16 v14, v43

    if-nez v0, :cond_a

    move-object/from16 v0, v44

    if-ne v0, v14, :cond_d

    :cond_a
    iget-object v0, v5, Lf44/k5;->B:Lh26/r;

    iget-object v0, v0, Lh26/r;->B:Ljava/util/List;

    new-instance v44, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    move-object/from16 v2, v44

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_2
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh26/p;

    invoke-interface {v0}, Lh26/p;->PS()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_b

    const-string v0, ""

    :cond_b
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_c
    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v44, Ljava/util/List;

    shr-int/lit8 v23, v34, 0x12

    move-object/from16 v0, p16

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v13, v44

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le37/b9;

    const/16 v2, 0x16

    invoke-direct {v1, v10, v13, v3, v2}, Le37/b9;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v10, v13, v0, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    iget-object v0, v9, Lf16/p6;->VN:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v13, 0x0

    if-eqz v0, :cond_e

    if-eqz v36, :cond_e

    iget-object v0, v9, Lf16/p6;->ZG:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lf33/cj5;

    :cond_e
    invoke-static {v5, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v20

    iget-object v0, v9, Lf16/p6;->BB0:Lf33/lx;

    invoke-virtual {v0}, Lf33/lx;->J()Lf34/fr;

    move-result-object v0

    invoke-static {v0, v10}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v21

    const/4 v3, 0x0

    if-eqz v13, :cond_f

    iget-object v0, v13, Lf33/cj5;->B:Lj18/dv3;

    if-eqz v0, :cond_f

    iget-object v3, v0, Lj18/dv3;->CF:Ljava/lang/String;

    :cond_f
    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v12, v7}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v20

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v21

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v17, Lf14/r;

    move-object/from16 v18, v13

    move-object/from16 v19, p2

    const/16 v22, 0x16

    invoke-direct/range {v17 .. v22}, Lf14/r;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v1, v17

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v3, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    iget-boolean v0, v10, Lf34/fq;->K6:Z

    if-eqz v0, :cond_11

    iget-object v0, v9, Lf16/p6;->B54:Lf33/nq;

    invoke-virtual {v0}, Lf33/nq;->Q()Lf16/b92;

    move-result-object v0

    iget-object v3, v0, Lf16/b92;->B:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v13, :cond_10

    iget-object v0, v13, Lf33/cj5;->B:Lj18/dv3;

    if-eqz v0, :cond_10

    iget-object v1, v0, Lj18/dv3;->CF:Ljava/lang/String;

    :cond_10
    invoke-static {v3, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x1

    if-eqz v0, :cond_12

    :cond_11
    const/4 v3, 0x0

    :cond_12
    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v3}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v0, :cond_13

    if-ne v15, v14, :cond_21

    :cond_13
    if-eqz v13, :cond_20

    if-nez v3, :cond_20

    sget-object v0, Lf36/wd;->JX:Lf36/wd;

    iget-object v0, v13, Lf33/cj5;->B:Lj18/dv3;

    iget-object v0, v0, Lj18/dv3;->CF:Ljava/lang/String;

    iget-object v1, v13, Lf33/cj5;->C:Lf16/ck6;

    iget-object v1, v1, Lf16/ck6;->C:Ljava/util/List;

    iget-object v2, v4, Lh26/r;->B:Ljava/util/List;

    move-object/from16 v20, v2

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    const/4 v1, 0x0

    :goto_3
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1f

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v22, v1, 0x1

    if-ltz v1, :cond_1e

    check-cast v7, Lf16/ck4;

    sget-object v3, Lf36/wd;->JX:Lf36/wd;

    iget-object v15, v7, Lf16/ck4;->JX:Ljava/lang/String;

    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_1b

    invoke-interface/range {v20 .. v20}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_14
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v3, 0x0

    if-eqz v5, :cond_15

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, Lh26/p;

    invoke-interface {v5}, Lh26/p;->HV()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v15}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_14

    :cond_15
    check-cast v3, Lh26/p;

    if-eqz v3, :cond_16

    invoke-interface {v3}, Lh26/p;->HV()Ljava/lang/String;

    move-result-object v4

    goto :goto_6

    :cond_16
    invoke-interface/range {v20 .. v20}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    const/4 v5, 0x0

    const/16 v25, 0x0

    :cond_17
    :goto_4
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_1a

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v24, v19

    check-cast v24, Lh26/p;

    invoke-interface/range {v24 .. v24}, Lh26/p;->HV()Ljava/lang/String;

    move-result-object v24

    if-eqz v24, :cond_17

    const-string v3, "/"

    invoke-virtual {v3, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v2, v24

    invoke-static {v2, v3, v11}, Lp79/b5;->BW(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    const/4 v2, 0x1

    if-ne v3, v2, :cond_17

    move-object/from16 v25, v19

    if-eqz v5, :cond_19

    :cond_18
    const/16 v25, 0x0

    goto :goto_5

    :cond_19
    const/4 v5, 0x1

    goto :goto_4

    :cond_1a
    if-eqz v5, :cond_18

    :goto_5
    check-cast v25, Lh26/p;

    if-eqz v25, :cond_1b

    invoke-interface/range {v25 .. v25}, Lh26/p;->HV()Ljava/lang/String;

    move-result-object v4

    :cond_1b
    :goto_6
    const/4 v5, 0x0

    if-eqz v4, :cond_1c

    new-instance v5, Lf36/h;

    sget-object v3, Lf36/wd;->JX:Lf36/wd;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v15, "finding-"

    invoke-direct {v3, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v15, "-"

    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v5, v3, v1, v4, v7}, Lf36/h;-><init>(Ljava/lang/String;ILjava/lang/String;Lf16/ck4;)V

    :cond_1c
    if-eqz v5, :cond_1d

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1d
    move/from16 v1, v22

    goto/16 :goto_3

    :cond_1e
    invoke-static {}, Lp52/v;->B3()V

    throw v11

    :cond_1f
    new-instance v15, Lf36/wd;

    invoke-direct {v15, v6}, Lf36/wd;-><init>(Ljava/util/List;)V

    goto :goto_7

    :cond_20
    sget-object v15, Lf36/wd;->JX:Lf36/wd;

    :goto_7
    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_21
    check-cast v15, Lf36/wd;

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    const/high16 v0, 0x1c00000

    and-int/2addr v0, v12

    move-object/from16 v6, p7

    const/high16 v1, 0x800000

    if-eq v0, v1, :cond_22

    const/high16 v0, 0x1000000

    and-int/2addr v0, v12

    const/4 v1, 0x0

    if-eqz v0, :cond_23

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_23

    :cond_22
    const/4 v1, 0x1

    :cond_23
    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    const/16 v2, 0xa

    if-nez v1, :cond_24

    if-ne v4, v14, :cond_28

    :cond_24
    iget-object v0, v15, Lf36/wd;->B:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :cond_25
    :goto_8
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_26

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Lf36/h;

    iget-object v3, v3, Lf36/h;->B:Ljava/lang/String;

    invoke-interface {v6, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_25

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_26
    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v1, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v17

    const/4 v3, 0x0

    :goto_9
    move/from16 v0, v17

    if-ge v3, v0, :cond_27

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v3, v3, 0x1

    check-cast v0, Lf36/h;

    new-instance v6, Lf44/g8;

    iget-object v7, v0, Lf36/h;->B:Ljava/lang/String;

    iget-object v5, v0, Lf36/h;->D:Ljava/lang/String;

    iget-object v0, v0, Lf36/h;->F:Lf16/ck4;

    iget-object v0, v0, Lf16/ck4;->JZ:Ljava/lang/Integer;

    invoke-direct {v6, v0, v7, v5}, Lf44/g8;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_27
    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_28
    check-cast v4, Ljava/util/List;

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_29

    if-ne v6, v14, :cond_2c

    :cond_29
    iget-object v3, v15, Lf36/wd;->B:Ljava/util/List;

    invoke-static {v3, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, Lp52/bl;->B7(I)I

    move-result v0

    const/16 v1, 0x10

    if-ge v0, v1, :cond_2a

    move v0, v1

    :cond_2a
    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_a
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2b

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lf36/h;

    iget-object v1, v1, Lf36/h;->B:Ljava/lang/String;

    invoke-interface {v6, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    :cond_2b
    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2c
    check-cast v6, Ljava/util/Map;

    invoke-static/range {p2 .. p2}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BJ(Lf16/p6;)Z

    move-result v19

    const/16 v7, 0x100

    invoke-static {v12, v7}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v20

    if-nez v0, :cond_2d

    move-object/from16 v0, v20

    if-ne v0, v14, :cond_2e

    :cond_2d
    new-instance v0, Lf16/tx;

    const/16 v1, 0x12

    invoke-direct {v0, v9, v1}, Lf16/tx;-><init>(Lf16/p6;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v20

    move-object/from16 v0, v20

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2e
    check-cast v20, Lh9/dq;

    invoke-static {v12, v7}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v18

    const/16 v2, 0x13

    if-nez v0, :cond_2f

    move-object/from16 v0, v18

    if-ne v0, v14, :cond_30

    :cond_2f
    new-instance v0, Lf16/tx;

    invoke-direct {v0, v9, v2}, Lf16/tx;-><init>(Lf16/p6;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v18

    move-object/from16 v0, v18

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_30
    check-cast v18, Lh9/dq;

    move-object/from16 v5, v35

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v22

    if-nez v0, :cond_31

    move-object/from16 v0, v22

    if-ne v0, v14, :cond_32

    :cond_31
    new-instance v0, Lf19/bk;

    invoke-direct {v0, v5, v11}, Lf19/bk;-><init>(Lf44/k5;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v22

    move-object/from16 v0, v22

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_32
    check-cast v22, Lh9/dq;

    const/4 v3, 0x0

    if-nez v36, :cond_34

    iget-object v0, v10, Lf34/fq;->K2:Lf34/fd;

    if-eqz v0, :cond_33

    iget-object v3, v0, Lf34/fd;->C:Ljava/lang/String;

    if-nez v3, :cond_34

    :cond_33
    sget-object v3, Lf19/fh;->CH:Lf19/fh;

    :cond_34
    if-nez p17, :cond_35

    const v0, -0x4f073f16

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    const/4 v7, 0x0

    goto :goto_e

    :cond_35
    const v0, -0x34190209    # -3.027659E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v5, p17

    iget-object v7, v5, Lf19/df;->C:Le6/b8;

    if-eqz v7, :cond_36

    iget-object v0, v5, Lf19/df;->B:Ljava/lang/Object;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_37

    :cond_36
    const/4 v7, 0x0

    :cond_37
    if-nez v7, :cond_3a

    const v0, 0x7de80520

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_38

    if-ne v7, v14, :cond_39

    :cond_38
    new-instance v7, Le6/b8;

    const/4 v0, 0x3

    invoke-direct {v7, v11, v0, v11}, Le6/b8;-><init>(III)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_39
    check-cast v7, Le6/b8;

    :goto_b
    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_c

    :cond_3a
    const v0, 0x1493dae5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_b

    :goto_c
    and-int/lit8 v0, v23, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    if-le v0, v1, :cond_3b

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3c

    :cond_3b
    and-int/lit8 v0, v23, 0x30

    if-ne v0, v1, :cond_3d

    :cond_3c
    const/4 v1, 0x1

    goto :goto_d

    :cond_3d
    const/4 v1, 0x0

    :goto_d
    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf16/df4;

    invoke-direct {v1, v5, v3, v7, v2}, Lf16/df4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_e
    if-nez v7, :cond_3e

    const v0, -0x5919355b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, -0x3418fe3b    # -3.0278538E7f

    invoke-virtual {v8, v0, v3}, Lh9/bf;->C8(ILjava/lang/Object;)V

    const/4 v0, 0x3

    invoke-static {v11, v11, v8, v11, v0}, Le6/bc_;->B(IILh9/m;II)Le6/b8;

    move-result-object v7

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_f
    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_10

    :cond_3e
    const v0, -0x341902f4    # -3.027612E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_f

    :goto_10
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v37

    move-object/from16 v0, v37

    if-ne v0, v14, :cond_3f

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v37

    move-object/from16 v0, v37

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3f
    check-cast v37, Lh9/c6;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v30

    move-object/from16 v0, v30

    if-ne v0, v14, :cond_40

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v30

    move-object/from16 v0, v30

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_40
    check-cast v30, Lp90/b8;

    new-instance v33, Lp70/b7;

    invoke-direct/range {v33 .. v33}, Ljava/lang/Object;-><init>()V

    if-eqz v36, :cond_41

    invoke-static/range {p1 .. p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, Lp51/k;

    move-object/from16 v2, p0

    invoke-direct {v1, v2, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v0, v26

    invoke-virtual {v0, v1}, Lp51/k;->equals(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v42, p3

    if-nez v0, :cond_42

    :cond_41
    const/16 v42, 0x0

    :cond_42
    iget-object v0, v9, Lf16/p6;->VR:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-nez v3, :cond_43

    const v0, -0x4ef5df12

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    const/16 v39, 0x0

    goto :goto_11

    :cond_43
    const v0, -0x4ef5df11

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move/from16 v1, v34

    const/16 v0, 0x4000

    invoke-static {v1, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/cr8;

    move-object/from16 v2, p14

    const/16 v5, 0x1c

    invoke-direct {v1, v2, v5}, Lf16/cr8;-><init>(Lh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    const/16 v0, 0x100

    invoke-static {v12, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf16/l9;

    const/16 v2, 0xd

    invoke-direct {v1, v9, v3, v2}, Lf16/l9;-><init>(Lf16/p6;Ljava/lang/String;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    new-instance v39, Lf36/lb;

    move-object/from16 v1, v39

    invoke-direct {v1, v3, v5, v0}, Lf36/lb;-><init>(Ljava/lang/String;Lp69/b;Lp69/b;)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_11
    if-eqz v13, :cond_44

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_44

    iget-object v0, v9, Lf16/p6;->B54:Lf33/nq;

    invoke-virtual {v0}, Lf33/nq;->Q()Lf16/b92;

    move-result-object v0

    iget-object v0, v0, Lf16/b92;->B:Ljava/lang/String;

    iget-object v1, v13, Lf33/cj5;->B:Lj18/dv3;

    iget-object v1, v1, Lj18/dv3;->CF:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_44

    invoke-interface/range {v21 .. v21}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_44

    iget-object v0, v13, Lf33/cj5;->B:Lj18/dv3;

    iget-object v0, v0, Lj18/dv3;->CF:Ljava/lang/String;

    move-object/from16 v1, p5

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_44

    const v0, -0x4ee53e80

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v13, Lf33/cj5;->B:Lj18/dv3;

    iget-object v0, v0, Lj18/dv3;->CF:Ljava/lang/String;

    move-object/from16 v17, v0

    const/high16 v0, 0x100000

    invoke-static {v12, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/16 v1, 0x100

    invoke-static {v12, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int v21, v0, v1

    new-instance v0, Ld98/zj;

    move-object/from16 v1, p6

    move-object v2, v13

    move-object v3, v9

    const/4 v5, 0x6

    invoke-direct/range {v0 .. v5}, Ld98/zj;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move/from16 v1, v21

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    move-object/from16 v1, v17

    invoke-static {v1, v0, v8, v11}, Lf07/bs;->D(Ljava/lang/Object;Lp69/g;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_12

    :cond_44
    const v0, -0x4ee0f29b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_12
    if-eqz v13, :cond_45

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_45

    const v0, -0x3417b4c9    # -3.0447214E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v3, Lf44/hk;

    new-instance v17, Lf19/bl;

    move-object/from16 v21, v18

    move-object/from16 v18, v6

    move-object/from16 v23, p2

    move-object/from16 v24, v13

    move-object/from16 v25, p9

    move-object/from16 v26, p10

    move-object/from16 v27, v15

    move-object/from16 v28, p7

    move-object/from16 v29, p8

    move-object/from16 v31, v35

    move-object/from16 v32, v7

    invoke-direct/range {v17 .. v33}, Lf19/bl;-><init>(Ljava/util/Map;ZLh9/dq;Lh9/dq;Lh9/dq;Lf16/p6;Lf33/cj5;Lp69/k;Lp69/b;Lf36/wd;Ljava/util/Set;Lp69/g;Lp90/b8;Lf44/k5;Le6/b8;Lp70/b7;)V

    move-object/from16 v0, v17

    const v1, 0x70026c08

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    invoke-direct {v3, v0, v4}, Lf44/hk;-><init>(Li9/d;Ljava/util/List;)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_13

    :cond_45
    const v0, -0x4edff640

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    const/4 v3, 0x0

    :goto_13
    move-object/from16 v13, v33

    iput-object v3, v13, Lp70/b7;->CF:Ljava/lang/Object;

    invoke-static {v8}, Lh14/fv;->N(Lh9/m;)Lh14/g8;

    move-result-object v30

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->F(Lj6/w;F)Lj6/w;

    move-result-object v0

    sget-object v1, Le4/q;->D:Le4/j;

    sget-object v2, Lj6/c;->K1:Lj6/k;

    invoke-static {v1, v2, v8, v11}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    new-instance v0, Ld44/dj;

    move/from16 v1, v36

    move-object v2, v10

    move-object/from16 v3, v38

    move-object v4, v9

    move-object/from16 v5, v40

    const/16 v6, 0xe

    invoke-direct/range {v0 .. v6}, Ld44/dj;-><init>(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x7f07f85c

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    move-object/from16 v1, v30

    move-object/from16 v3, v22

    const/16 v2, 0x180

    invoke-static {v3, v1, v0, v8, v2}, Lf36/lq;->P(Lh9/dq;Lh14/g8;Li9/d;Lh9/m;I)V

    if-eqz v19, :cond_46

    const/4 v6, 0x1

    if-nez v36, :cond_47

    :cond_46
    const/4 v6, 0x0

    :cond_47
    const/4 v4, 0x0

    if-eqz p17, :cond_48

    move-object/from16 v0, p17

    iget-object v4, v0, Lf19/df;->J:Lh9/cj;

    :cond_48
    if-eqz v36, :cond_49

    if-eqz v16, :cond_4a

    :cond_49
    move-object/from16 v37, p14

    :cond_4a
    iget-object v5, v13, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v5, Lf44/hk;

    const/16 v2, 0x100

    invoke-static {v12, v2}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_4b

    if-ne v3, v14, :cond_4c

    :cond_4b
    new-instance v3, Lf16/t1;

    move-object/from16 v1, v41

    const/16 v0, 0x18

    invoke-direct {v3, v9, v10, v1, v0}, Lf16/t1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4c
    check-cast v3, Lp69/g;

    invoke-static {v12, v2}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf16/bj2;

    const/16 v13, 0x11

    invoke-direct {v1, v9, v10, v13}, Lf16/bj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lp69/g;

    invoke-static {v12, v2}, Lg51/r;->D(II)Z

    move-result v0

    move-object/from16 v13, v44

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf16/bj2;

    const/16 v2, 0x12

    invoke-direct {v1, v9, v13, v2}, Lf16/bj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lp69/g;

    iget-object v15, v9, Lf16/p6;->B99:Lf33/m5;

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v13, Lf16/df8;

    const-string v17, ""

    const-string v18, "2f2110c00b16"

    const/4 v14, 0x1

    const/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x1a

    invoke-direct/range {v13 .. v20}, Lf16/df8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v0, v13}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lp70/m;

    check-cast v24, Lp69/g;

    iget-object v15, v9, Lf16/p6;->B99:Lf33/m5;

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v13, Lf19/c9;

    const-string v17, ""

    const-string v18, "a68cf4f0722f"

    const/4 v14, 0x0

    const/16 v20, 0x2

    invoke-direct/range {v13 .. v20}, Lf19/c9;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v0, v13}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v25

    check-cast v25, Lp70/m;

    check-cast v25, Lp69/b;

    new-instance v0, Lf16/ks;

    const/16 v1, 0x16

    invoke-direct {v0, v9, v1}, Lf16/ks;-><init>(Lf16/p6;B)V

    const v1, -0x4ddf7a88

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v26

    invoke-static {v8}, Lf44/ll;->BK(Lh9/m;)I

    move-result v27

    invoke-virtual/range {p2 .. p2}, Lf16/p6;->SS()Lf44/hj;

    move-result-object v28

    iget-object v0, v9, Lf16/p6;->VW:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Lf44/j0;

    sget-object v31, Lf07/bb;->D:Li9/d;

    if-nez v31, :cond_4d

    new-instance v0, Lf16/b00;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Lf16/b00;-><init>(B)V

    new-instance v31, Li9/d;

    move-object/from16 v1, v31

    const v2, -0x4f0b6d62

    invoke-direct {v1, v2, v0, v11}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v31, Lf07/bb;->D:Li9/d;

    :cond_4d
    new-instance v0, Le4/cj;

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Le4/cj;-><init>(FZ)V

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v32

    shr-int/lit8 v0, v34, 0x9

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v0, v0, 0x8

    move/from16 v1, v34

    and-int/lit16 v1, v1, 0x1c00

    or-int/2addr v0, v1

    shl-int/lit8 v1, v34, 0x9

    const/high16 v9, 0x70000

    and-int/2addr v1, v9

    or-int/2addr v0, v1

    shl-int/lit8 v1, v12, 0xf

    const/high16 v9, 0x70000000

    and-int/2addr v1, v9

    or-int v34, v0, v1

    move-object/from16 v9, v35

    move-object v10, v7

    move-object/from16 v11, p15

    move-object/from16 v12, p13

    move v13, v6

    move-object/from16 v14, p12

    move-object v15, v4

    move-object/from16 v16, v37

    move-object/from16 v17, v42

    move-object/from16 v18, p4

    move-object/from16 v19, v39

    move-object/from16 v20, v5

    move-object/from16 v21, v3

    move-object/from16 v33, v8

    const/high16 v35, 0xc00000

    const/16 v36, 0x180

    invoke-static/range {v9 .. v36}, Lf36/jx;->B3(Lf44/k5;Le6/b8;Le4/c9;Lf44/hf;ZLp69/g;Lh9/c6;Lh9/c6;Lf36/lf;Lp69/b;Lf36/lb;Lf44/hk;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/b;Lp69/j;ILf44/hj;Lf44/j0;Lh14/g8;Lp69/k;Lj6/w;Lh9/m;III)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto :goto_14

    :cond_4e
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_14
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4f

    new-instance v45, Lf19/bj;

    move/from16 p18, p19

    move/from16 p19, p20

    invoke-direct/range {v45 .. v65}, Lf19/bj;-><init>(Lf34/fq;ZLf16/p6;Lf36/lf;Lp69/b;Ljava/lang/String;Lp69/g;Ljava/util/Set;Lp69/g;Lp69/k;Lp69/b;Lp69/g;Lf19/ds;Lf44/hf;Lh9/c6;Le4/c9;Lp69/g;Lf19/df;II)V

    move-object/from16 v1, v45

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4f
    return-void
.end method

.method public static final T(Lh14/h3;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf16/p6;Lh9/m;I)V
    .locals 5

    check-cast p3, Lh9/bf;

    const v0, 0x7a361d2f

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p3, p0, p4, p4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p1, p4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p2, p4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p3, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lh14/h3;->Q()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/anthropic/claude/code/remote/bottomsheet/q;->C()Lf19/d1;

    move-result-object v0

    sget-object v1, Lf19/d0;->CH:Lf19/d0;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const v0, -0x3adc5797

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x100

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/lt;

    const/16 v2, 0xf

    invoke-direct {v1, p2, v2}, Lf16/lt;-><init>(Lf16/p6;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p3, p2, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p3, v0}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_0
    const v0, -0x20adc18d

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :cond_1
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v4, Lf19/c0;

    move p3, p4

    const/4 p4, 0x0

    invoke-direct/range {v4 .. v9}, Lf19/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v4, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final V(Ljava/lang/String;Lh14/fw;Lh9/m;I)V
    .locals 33

    move-object/from16 v7, p2

    check-cast v7, Lh9/bf;

    const v0, 0x70f6cc3c

    invoke-virtual {v7, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v4, p0

    move/from16 v8, p3

    invoke-static {v7, v4, v8, v8}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p1

    invoke-static {v7, v5, v8, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v7, v3}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-static {v1, v7, v2}, Lk67/cd;->H(ILh9/m;I)Le6/b8;

    move-result-object v19

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v0, v6}, Le4/dn;->F(Lj6/w;F)Lj6/w;

    move-result-object v13

    invoke-virtual/range {p1 .. p1}, Lh14/fw;->C()Le4/d3;

    move-result-object v14

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v7}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->C:Le73/r;

    iget-object v0, v0, Le73/r;->F:Ljava/lang/Object;

    move-object v15, v0

    check-cast v15, Ln4/bs;

    invoke-static {v7}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->DR()J

    move-result-wide v16

    new-instance v0, Ld50/v;

    invoke-direct {v0, v2}, Ld50/v;-><init>(B)V

    invoke-static {v7, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lp69/g;

    and-int/lit8 v0, v3, 0xe

    or-int/lit16 v0, v0, 0x61b0

    move-object v9, v4

    move-object/from16 v28, v7

    move/from16 v29, v0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const v32, 0x3ffd08

    invoke-static/range {v9 .. v32}, Lh95/cn;->G(Ljava/lang/String;Lp24/b0;Lp69/g;Lj6/w;Lj6/w;Le4/cz;Ln4/bs;JLp25/bd;Le6/b8;Lp69/b;ZZZLk67/cb;Lp69/g;Lp69/j;ZLh9/m;IIII)V

    goto :goto_0

    :cond_0
    invoke-virtual {v7}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v7}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Ld64/bp;

    invoke-direct {v1, v4, v5, v8, v2}, Ld64/bp;-><init>(Ljava/lang/String;Lh14/fw;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final W(Lf19/df;Lf44/k5;Lf16/p6;ZLh9/m;I)V
    .locals 8

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x4bbef1e4

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p4, p0, p5, p5}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p4, p1, p5, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p4, p2, p5, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p4, p3, p5, v0}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-static {p4, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_5

    .line 30
    .line 31
    iget-object v0, p0, Lf19/df;->N:Lh9/cj;

    .line 32
    .line 33
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Lf19/fj;

    .line 38
    .line 39
    if-eqz v4, :cond_4

    .line 40
    .line 41
    iget-object v0, p0, Lf19/df;->P:Lh9/cj;

    .line 42
    .line 43
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lf19/dg;

    .line 48
    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    iget-boolean v0, v0, Lf19/dg;->JZ:Z

    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    if-eq v0, v1, :cond_1

    .line 55
    .line 56
    :cond_0
    const/4 v4, 0x0

    .line 57
    :cond_1
    if-eqz v4, :cond_4

    .line 58
    .line 59
    const/16 v0, 0x104

    .line 60
    .line 61
    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-virtual {p4, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    or-int/2addr v0, v1

    .line 70
    const/16 v1, 0x800

    .line 71
    .line 72
    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    or-int/2addr v5, v0

    .line 77
    and-int/lit8 v0, v3, 0x70

    .line 78
    .line 79
    const/4 v1, 0x1

    .line 80
    const/16 v2, 0x20

    .line 81
    .line 82
    if-eq v0, v2, :cond_3

    .line 83
    .line 84
    and-int/lit8 v0, v3, 0x40

    .line 85
    .line 86
    if-eqz v0, :cond_2

    .line 87
    .line 88
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_3

    .line 93
    .line 94
    :cond_2
    const/4 v1, 0x0

    .line 95
    :cond_3
    or-int v6, v5, v1

    .line 96
    .line 97
    new-instance v0, Lf14/r;

    .line 98
    .line 99
    move-object v1, p0

    .line 100
    move v2, p3

    .line 101
    move-object v3, p1

    .line 102
    move-object v5, p2

    .line 103
    invoke-direct/range {v0 .. v5}, Lf14/r;-><init>(Lf19/df;ZLf44/k5;Lf19/fj;Lf16/p6;)V

    .line 104
    .line 105
    .line 106
    invoke-static {p4, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Lp69/j;

    .line 111
    .line 112
    invoke-static {v4, p1, v0, p4}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_4
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    if-eqz v3, :cond_6

    .line 121
    .line 122
    new-instance v7, Lf19/bn;

    .line 123
    .line 124
    move p4, p5

    .line 125
    const/4 p5, 0x0

    .line 126
    invoke-direct/range {v7 .. v13}, Lf19/bn;-><init>(Lf19/df;Lf44/k5;Lf16/p6;ZIB)V

    .line 127
    .line 128
    .line 129
    :goto_0
    iput-object v7, v3, Lh9/ct;->F:Lp69/j;

    .line 130
    .line 131
    return-void

    .line 132
    :cond_5
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 133
    .line 134
    .line 135
    :goto_1
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    if-eqz v3, :cond_6

    .line 140
    .line 141
    new-instance v7, Lf19/bn;

    .line 142
    .line 143
    move p4, p5

    .line 144
    const/4 p5, 0x1

    .line 145
    invoke-direct/range {v7 .. v13}, Lf19/bn;-><init>(Lf19/df;Lf44/k5;Lf16/p6;ZIB)V

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_6
    return-void
.end method

.method public static final X(Lj18/x2;ZLh9/m;I)V
    .locals 8

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x5d1b3e1a

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p0, p3, p3}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p2, p1, p3, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-static {p2, v3}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    sget-object v0, Lg98/d;->F:Lg98/c;

    .line 24
    .line 25
    iget-object v0, v0, Lg98/c;->G3:Lg98/d;

    .line 26
    .line 27
    new-instance v1, Lf16/bm2;

    .line 28
    .line 29
    const/16 v2, 0x9

    .line 30
    .line 31
    invoke-direct {v1, p0, v2}, Lf16/bm2;-><init>(Ljava/lang/Object;B)V

    .line 32
    .line 33
    .line 34
    const v2, 0x194657d8    # 1.02541E-23f

    .line 35
    .line 36
    .line 37
    invoke-static {v2, v1, p2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    and-int/lit8 v1, v3, 0x70

    .line 42
    .line 43
    or-int/lit16 v6, v1, 0x6180

    .line 44
    .line 45
    move v1, p1

    .line 46
    move-object v5, p2

    .line 47
    const/4 v2, 0x0

    .line 48
    const/4 v3, 0x0

    .line 49
    const/16 v7, 0x8

    .line 50
    .line 51
    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->B5(Lg98/d;ZLp69/b;Ljava/lang/String;Li9/d;Lh9/m;II)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 56
    .line 57
    .line 58
    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    new-instance v1, Ld71/hl;

    .line 65
    .line 66
    const/16 v2, 0xd

    .line 67
    .line 68
    invoke-direct {v1, p0, p1, p3, v2}, Ld71/hl;-><init>(Ljava/lang/Object;ZIB)V

    .line 69
    .line 70
    .line 71
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 72
    .line 73
    :cond_1
    return-void
.end method

.method public static final Z(Ljava/lang/String;Lh14/fw;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x5cdb632

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p0, p3, p3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p2, p1, p3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    invoke-static {p2, v7}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    const v0, -0x5de3241c

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 30
    .line 31
    .line 32
    sget-object v0, Lg87/l;->B:Lh9/b7;

    .line 33
    .line 34
    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lp69/b;

    .line 39
    .line 40
    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    const v0, 0x36c72ce4

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 56
    .line 57
    .line 58
    invoke-static {p2}, Lh95/c6;->D(Lh9/m;)Lh95/b4;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const v0, -0x5de12611

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    .line 73
    .line 74
    .line 75
    const/4 v6, 0x0

    .line 76
    :goto_0
    sget-object v0, Lj6/s;->CF:Lj6/s;

    .line 77
    .line 78
    invoke-virtual {p1}, Lh14/fw;->C()Le4/d3;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {v0, v1}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iget v4, p1, Lh14/fw;->C:F

    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    const/4 v3, 0x0

    .line 90
    const/4 v5, 0x7

    .line 91
    invoke-static/range {v0 .. v5}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    and-int/lit8 v8, v7, 0xe

    .line 96
    .line 97
    move-object v3, p0

    .line 98
    move-object v7, p2

    .line 99
    const/4 v5, 0x0

    .line 100
    const/4 v9, 0x4

    .line 101
    invoke-static/range {v3 .. v9}, Lh95/c6;->B(Ljava/lang/String;Lj6/w;ZLh95/b4;Lh9/m;II)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_1
    const v0, -0x5dde97ac

    .line 109
    .line 110
    .line 111
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_2
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 119
    .line 120
    .line 121
    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-eqz v0, :cond_3

    .line 126
    .line 127
    new-instance v1, Ld64/bp;

    .line 128
    .line 129
    const/4 v2, 0x3

    .line 130
    invoke-direct {v1, p0, p1, p3, v2}, Ld64/bp;-><init>(Ljava/lang/String;Lh14/fw;IB)V

    .line 131
    .line 132
    .line 133
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 134
    .line 135
    :cond_3
    return-void
.end method
