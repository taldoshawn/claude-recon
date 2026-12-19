.class public abstract Lcom/anthropic/claude/chat/bottomsheet/dp;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ljava/util/ArrayList;ZZLh9/m;I)V
    .locals 12

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x15b2ada3

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    move/from16 v1, p4

    .line 10
    .line 11
    invoke-static {p3, p0, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {p3, p1, v1, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {p3, p2, v1, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {p3, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    sget-object v0, Le4/q;->D:Le4/j;

    .line 30
    .line 31
    sget-object v1, Lj6/c;->K1:Lj6/k;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-static {v0, v1, p3, v2}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sget-object v1, Lj6/s;->CF:Lj6/s;

    .line 39
    .line 40
    invoke-static {p3, v1, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    const/high16 v0, 0x40800000    # 4.0f

    .line 50
    .line 51
    const v3, -0x6fb9a0a9

    .line 52
    .line 53
    .line 54
    invoke-static {v0, v3, p3, p3, v1}, Ld54/ss;->S(FILh9/bf;Lh9/bf;Lj6/s;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 58
    .line 59
    .line 60
    move-result v11

    .line 61
    const/4 v10, 0x0

    .line 62
    :goto_0
    if-ge v10, v11, :cond_0

    .line 63
    .line 64
    invoke-virtual {p0, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    add-int/lit8 v10, v10, 0x1

    .line 69
    .line 70
    check-cast v0, Lc91/bg$b;

    .line 71
    .line 72
    new-instance v1, Ld93/t;

    .line 73
    .line 74
    const/4 v3, 0x2

    .line 75
    invoke-direct {v1, v0, p1, p2, v3}, Ld93/t;-><init>(Ljava/lang/Object;ZZB)V

    .line 76
    .line 77
    .line 78
    const v0, 0x740e6436

    .line 79
    .line 80
    .line 81
    invoke-static {v0, v1, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    sget-object v0, Le4/b7;->B:Le4/b7;

    .line 86
    .line 87
    move-object v7, p3

    .line 88
    const/4 v1, 0x1

    .line 89
    const/4 v3, 0x0

    .line 90
    const/4 v4, 0x0

    .line 91
    const/4 v5, 0x0

    .line 92
    const v8, 0x180036

    .line 93
    .line 94
    .line 95
    const/16 v9, 0x1e

    .line 96
    .line 97
    invoke-static/range {v0 .. v9}, Ld2/r;->L(Le4/b7;ZLj6/w;Ld2/cc;Ld2/cd;Ljava/lang/String;Lp69/k;Lh9/m;II)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    invoke-virtual {p3, v2}, Lh9/bf;->Z(Z)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_1
    const v0, -0x6fb3a511

    .line 106
    .line 107
    .line 108
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p3, v2}, Lh9/bf;->Z(Z)V

    .line 112
    .line 113
    .line 114
    :goto_1
    const/4 v0, 0x1

    .line 115
    invoke-virtual {p3, v0}, Lh9/bf;->Z(Z)V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_2
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 120
    .line 121
    .line 122
    :goto_2
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    if-eqz v0, :cond_3

    .line 127
    .line 128
    new-instance v11, Ld71/km;

    .line 129
    .line 130
    move/from16 p3, p4

    .line 131
    .line 132
    const/16 p4, 0x2

    .line 133
    .line 134
    invoke-direct/range {v11 .. v16}, Ld71/km;-><init>(Ljava/lang/Object;ZZIB)V

    .line 135
    .line 136
    .line 137
    iput-object v11, v0, Lh9/ct;->F:Lp69/j;

    .line 138
    .line 139
    :cond_3
    return-void
.end method

.method public static final C(Lc91/bg$b;ZZLh9/m;I)V
    .locals 30

    move-object/from16 v1, p0

    move/from16 v4, p4

    move-object/from16 v0, p3

    check-cast v0, Lh9/bf;

    const v2, 0x5e09bb6b

    invoke-virtual {v0, v2}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {v0, v1, v4, v4}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v2

    move/from16 v13, p1

    invoke-static {v0, v13, v4, v2}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v2

    move/from16 v14, p2

    invoke-static {v0, v14, v4, v2}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v2

    invoke-static {v0, v2}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v3

    if-eqz v3, :cond_1

    const/high16 v3, 0x3f800000    # 1.0f

    sget-object v5, Lj6/s;->CF:Lj6/s;

    invoke-static {v5, v3}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v3

    sget-object v6, Le4/q;->D:Le4/j;

    sget-object v7, Lj6/c;->K1:Lj6/k;

    const/4 v8, 0x0

    invoke-static {v6, v7, v0, v8}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v6

    invoke-static {v0, v3, v6}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    move-object v3, v5

    iget-object v5, v1, Lc91/bg$b;->B:Ljava/lang/String;

    sget-object v6, Lj93/b4;->B:Lj93/b3;

    invoke-static {v0}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v6

    iget-object v6, v6, Lj93/b9;->W:Lj93/b8;

    iget-object v6, v6, Lj93/b8;->B:Lj93/b7;

    iget-object v7, v6, Lj93/b7;->K:Ln4/bs;

    invoke-static {v0}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v6

    iget-object v6, v6, Lj93/x;->B:Lj93/s;

    invoke-interface {v6}, Lj93/s;->DR()J

    move-result-wide v8

    sget-object v6, Lm4/cm;->H:Lh9/b0;

    invoke-virtual {v0, v6}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lo6/d;

    invoke-interface {v6}, Lo6/d;->D7()F

    move-result v6

    const v10, 0x3fa66666    # 1.3f

    cmpg-float v6, v6, v10

    if-gtz v6, :cond_0

    const/4 v6, 0x5

    :goto_0
    move v10, v6

    goto :goto_1

    :cond_0
    const v6, 0x7fffffff

    goto :goto_0

    :goto_1
    shl-int/lit8 v2, v2, 0x12

    const/high16 v6, 0x1c00000

    and-int/2addr v6, v2

    const/high16 v11, 0x30000

    or-int/2addr v6, v11

    const/high16 v11, 0xe000000

    and-int/2addr v2, v11

    or-int v18, v6, v2

    const/16 v19, 0x0

    const/16 v20, 0x642

    const/4 v6, 0x0

    const/4 v11, 0x2

    const/4 v12, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-object/from16 v17, v0

    invoke-static/range {v5 .. v20}, Lh02/b5;->J(Ljava/lang/String;Lj6/w;Ln4/bs;JIILo5/m;ZZLp69/k;Lp69/l;Lh9/m;III)V

    const/high16 v2, 0x40800000    # 4.0f

    invoke-static {v3, v2}, Le4/dn;->K(Lj6/w;F)Lj6/w;

    move-result-object v2

    invoke-static {v2, v0}, Le4/q;->F(Lj6/w;Lh9/m;)V

    iget v2, v1, Lc91/bg$b;->D:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const v5, 0x7f120176

    invoke-static {v5, v2, v3, v0}, Lg35/f;->P(II[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v2

    iget-object v2, v2, Lj93/b9;->W:Lj93/b8;

    iget-object v2, v2, Lj93/b8;->B:Lj93/b7;

    iget-object v2, v2, Lj93/b7;->R:Ln4/bs;

    invoke-static {v0}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v3

    iget-wide v7, v3, Lj93/x;->X:J

    const/16 v28, 0x0

    const v29, 0x1fffa

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v27, 0x0

    move-object/from16 v26, v0

    move-object/from16 v25, v2

    invoke-static/range {v5 .. v29}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_1
    invoke-virtual {v0}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v0}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v6

    if-eqz v6, :cond_2

    new-instance v0, Ld71/km;

    const/4 v5, 0x3

    move/from16 v2, p1

    move/from16 v3, p2

    invoke-direct/range {v0 .. v5}, Ld71/km;-><init>(Ljava/lang/Object;ZZIB)V

    iput-object v0, v6, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final D(Ljava/lang/String;Lc91/bg;ZLjava/lang/String;Lp69/g;Lp69/g;Lp69/g;Lp69/j;Lp69/b;Lh9/m;I)V
    .locals 31

    move-object/from16 v8, p9

    check-cast v8, Lh9/bf;

    const v0, 0x1385c799

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v3, p10

    invoke-static {v8, v0, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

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

    move-object/from16 v14, p8

    invoke-static {v8, v14, v3, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v29

    move/from16 v0, v29

    invoke-static {v8, v0}, Lg51/d;->J7(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_e

    const-class v1, Lc68/b1;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc68/b1;

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    new-instance v3, Ld51/cq;

    const/4 v0, 0x3

    invoke-direct {v3, v1, v0}, Ld51/cq;-><init>(Lc68/b1;B)V

    invoke-static {v8, v2, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    const/4 v0, 0x0

    invoke-static {v1, v8, v0}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    sget-object v6, Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$Dismissed;

    const-class v1, Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v12, v9, :cond_0

    sget-object v12, Le00/bn;->JX:Le00/bn;

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v12, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v9, :cond_1

    sget-object v13, Le00/bk;->K0:Le00/bk;

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v13, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_2

    sget-object v4, Le00/bk;->K1:Le00/bk;

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v4, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    const/16 v15, 0x8

    if-ne v7, v9, :cond_3

    new-instance v7, Ld98/bf4;

    invoke-direct {v7, v6, v15}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v11

    const v1, -0x55ed73f8

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const/4 v7, 0x2

    invoke-static {v11, v0, v8, v15, v7}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    invoke-static {v2, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v1, :cond_4

    if-ne v10, v9, :cond_5

    :cond_4
    new-instance v10, Ld99/bc_;

    const/4 v1, 0x6

    invoke-direct {v10, v5, v11, v6, v1}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v10, Lp69/b;

    const v1, -0x1a17b4e2

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-static {v11, v2, v10, v8, v15}, Lg04/b;->H(Ll08/j;Ljava/lang/String;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v9, :cond_6

    invoke-static {v0, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v15

    :cond_6
    check-cast v15, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_7

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v3, Lh9/c6;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_8

    if-ne v4, v9, :cond_9

    :cond_8
    new-instance v4, Ld37/b8;

    const/16 v1, 0x9

    invoke-direct {v4, v10, v1}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v4, Lp69/b;

    new-instance v25, Ld99/bd;

    move-object/from16 v1, v25

    invoke-direct {v1, v10, v14, v7}, Ld99/bd;-><init>(Lp69/b;Lp69/b;B)V

    sget-object v16, Lh14/h9;->CH:Lh14/h9;

    sget-object v18, Lh14/gz;->CG:Lh14/gz;

    move-object v14, v11

    move-object/from16 v19, v12

    move-object v12, v3

    move-object/from16 v21, v13

    move-object v13, v2

    move-object/from16 v23, v5

    move-object/from16 v24, v4

    move-object/from16 v26, v8

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x6e06

    const/16 v28, 0x0

    invoke-static/range {v12 .. v28}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v1, :cond_a

    if-ne v12, v9, :cond_b

    :cond_a
    new-instance v12, Lh14/h3;

    move-object v1, v12

    move-object v2, v11

    move-object v4, v15

    move-object v6, v10

    invoke-direct/range {v1 .. v6}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v12, Lh14/h3;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Lcom/anthropic/claude/chat/bottomsheet/dn;

    invoke-direct {v2, v12}, Lcom/anthropic/claude/chat/bottomsheet/dn;-><init>(Lh14/h3;)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    invoke-static {v1, v8, v0}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    move/from16 v2, v29

    const/4 v1, 0x4

    invoke-static {v2, v1}, Lg51/r;->D(II)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v1, :cond_c

    if-ne v15, v9, :cond_d

    :cond_c
    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v15

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v15, Lh9/c6;

    sget-object v0, Lh14/g1;->B:Lh14/g1;

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->BK()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    move-wide v6, v4

    const/16 v9, 0x6000

    const/16 v10, 0xe

    invoke-static/range {v2 .. v10}, Lh14/g1;->G(JJJLh9/m;II)Lh14/f7;

    move-result-object v0

    new-instance v9, Ld72/bb;

    move-object/from16 v10, p1

    move-object/from16 v11, p4

    move-object/from16 v13, p3

    move/from16 v14, p2

    move-object/from16 v16, p5

    move-object/from16 v17, p6

    move-object/from16 v18, p7

    invoke-direct/range {v9 .. v18}, Ld72/bb;-><init>(Lc91/bg;Lp69/g;Lh14/h3;Ljava/lang/String;ZLh9/c6;Lp69/g;Lp69/g;Lp69/j;)V

    move-object v14, v12

    move-object/from16 v16, v0

    move-object/from16 v25, v9

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v27, 0x0

    const/16 v29, 0x7fa

    invoke-static/range {v14 .. v29}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_0

    :cond_e
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_f

    new-instance v30, Ld68/fw;

    move/from16 p9, p10

    invoke-direct/range {v30 .. v40}, Ld68/fw;-><init>(Ljava/lang/String;Lc91/bg;ZLjava/lang/String;Lp69/g;Lp69/g;Lp69/g;Lp69/j;Lp69/b;I)V

    move-object/from16 v1, v30

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_f
    return-void
.end method

.method public static final F(Lc91/bg;Ljava/lang/String;Lp69/b;Lh14/fw;ZLj6/w;Lh9/m;I)V
    .locals 39

    move-object/from16 v8, p6

    check-cast v8, Lh9/bf;

    const v0, -0x2a9b71a2

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p7

    move-object/from16 v11, p0

    invoke-static {v8, v11, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p3

    invoke-static {v8, v6, v1, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p4

    invoke-static {v8, v2, v1, v0}, Lg51/d;->CC(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v2, p5

    const/4 v10, 0x0

    invoke-static {v8, v2, v1, v10, v0}, Lg51/d;->D5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v12

    invoke-static {v8, v12}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_d

    const/4 v0, 0x1

    invoke-static {v10, v8, v10, v0}, Ld5/t;->B0(ILh9/m;II)Ld5/dl;

    move-result-object v1

    iget-object v3, v11, Lc91/bg;->H:Lc91/b9;

    sget-object v0, Lc91/b9;->CJ:Lc91/b9;

    if-eq v3, v0, :cond_0

    iget v0, v11, Lc91/bg;->D:I

    const/16 v37, 0x0

    if-lez v0, :cond_1

    :cond_0
    const/16 v37, 0x1

    :cond_1
    sget-object v0, Lc91/b9;->CM:Lc91/b9;

    sget-object v4, Lc91/b9;->CL:Lc91/b9;

    if-eq v3, v0, :cond_2

    const/4 v7, 0x0

    if-ne v3, v4, :cond_3

    :cond_2
    const/4 v7, 0x1

    :cond_3
    iget-boolean v0, v11, Lc91/bg;->C:Z

    const/4 v9, 0x0

    if-nez v0, :cond_4

    const/4 v9, 0x3

    if-eq v3, v4, :cond_4

    const/4 v9, 0x2

    if-nez v37, :cond_4

    const/4 v9, 0x1

    :cond_4
    move-object v0, v2

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xe

    invoke-static/range {v0 .. v5}, Ld5/t;->B7(Lj6/w;Ld5/dl;ZLe0/cz;ZI)Lj6/w;

    move-result-object v0

    invoke-static {v0, v6}, Lh14/dv;->BG(Lj6/w;Lh14/fw;)Lj6/w;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v10, v1}, Ld2/r;->W(Lj6/w;Ld3/bf;I)Lj6/w;

    move-result-object v0

    sget-object v1, Le4/q;->D:Le4/j;

    sget-object v5, Lj6/c;->K1:Lj6/k;

    invoke-static {v1, v5, v8, v10}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    const/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    if-eqz p1, :cond_5

    const v0, 0x16a87b28

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v32, v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v14, v0, Lj93/x;->X:J

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v1

    const/high16 v5, 0x41800000    # 16.0f

    const/4 v6, 0x7

    invoke-static/range {v1 .. v6}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v13

    shr-int/lit8 v0, v12, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit8 v34, v0, 0x30

    move-object/from16 v12, p1

    move-object/from16 v33, v8

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const-wide/16 v21, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v35, 0x0

    const v36, 0x1fff8

    invoke-static/range {v12 .. v36}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_5
    const v0, 0x16acf18e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    :goto_0
    if-nez v37, :cond_6

    const/4 v14, 0x1

    if-eqz v7, :cond_7

    :cond_6
    const/4 v14, 0x0

    :cond_7
    const/4 v0, 0x1

    const/4 v1, 0x1

    if-eq v9, v0, :cond_8

    const/4 v0, 0x0

    :cond_8
    invoke-static {v0, v8}, Lcom/anthropic/claude/chat/bottomsheet/dp;->L(ZLh9/m;)Le95/c;

    move-result-object v19

    new-instance v0, Le00/kk;

    move/from16 v2, v37

    move/from16 v5, p4

    invoke-direct {v0, v9, v2, v7, v5}, Le00/kk;-><init>(IZZZ)V

    const v2, -0xe4988c4

    invoke-static {v2, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v12

    move-object/from16 v24, v8

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x36

    const/16 v26, 0x0

    const/16 v27, 0xf78

    invoke-static/range {v12 .. v27}, Ld72/nw;->T(Li9/d;ZZLj6/w;Lp69/b;Ljava/lang/String;ZLb24/b4;FFLe4/cz;Lp69/j;Lh9/m;III)V

    if-eqz v37, :cond_a

    const v0, 0x16bb037d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    xor-int/lit8 v14, v7, 0x1

    const/4 v0, 0x1

    const/4 v2, 0x2

    if-eq v9, v2, :cond_9

    const/4 v0, 0x0

    :cond_9
    invoke-static {v0, v8}, Lcom/anthropic/claude/chat/bottomsheet/dp;->L(ZLh9/m;)Le95/c;

    move-result-object v19

    new-instance v0, Ld71/hl;

    const/4 v2, 0x4

    invoke-direct {v0, v9, v11, v5, v2}, Ld71/hl;-><init>(ILjava/lang/Object;ZB)V

    const v2, -0x70ae6df2

    invoke-static {v2, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v12

    new-instance v2, Le00/kg;

    move-object v3, v11

    move v4, v9

    move-object/from16 v6, p2

    invoke-direct/range {v2 .. v7}, Le00/kg;-><init>(Lc91/bg;IZLp69/b;Z)V

    const v0, 0x445824b6

    invoke-static {v0, v2, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v23

    const/4 v13, 0x1

    const/16 v26, 0x30

    const/16 v27, 0x778

    invoke-static/range {v12 .. v27}, Ld72/nw;->T(Li9/d;ZZLj6/w;Lp69/b;Ljava/lang/String;ZLb24/b4;FFLe4/cz;Lp69/j;Lh9/m;III)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_a
    const v0, 0x16d4c0ce

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    :goto_1
    if-eqz v7, :cond_c

    const v0, 0x16d5d08a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x1

    const/4 v2, 0x3

    if-eq v9, v2, :cond_b

    const/4 v0, 0x0

    :cond_b
    invoke-static {v0, v8}, Lcom/anthropic/claude/chat/bottomsheet/dp;->L(ZLh9/m;)Le95/c;

    move-result-object v16

    new-instance v0, Ld50/d9;

    const/16 v2, 0x9

    invoke-direct {v0, v9, v5, v2}, Ld50/d9;-><init>(IZB)V

    const v2, 0x5d7117cf

    invoke-static {v2, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v9

    move-object/from16 v21, v8

    const/4 v11, 0x1

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x1b6

    const/16 v23, 0x0

    const/16 v24, 0xf78

    invoke-static/range {v9 .. v24}, Ld72/nw;->T(Li9/d;ZZLj6/w;Lp69/b;Ljava/lang/String;ZLb24/b4;FFLe4/cz;Lp69/j;Lh9/m;III)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_c
    const v0, 0x16e2398e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    :goto_2
    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_d
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_e

    new-instance v38, Ld62/f;

    move/from16 p6, p7

    const/16 p7, 0xb

    invoke-direct/range {v38 .. v46}, Ld62/f;-><init>(Lg51/c;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZLj6/w;IB)V

    move-object/from16 v1, v38

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_e
    return-void
.end method

.method public static final G(Lc91/bg;ZZLp69/b;Lh9/m;I)V
    .locals 12

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, 0x568173d7

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    invoke-static {v8, p0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p1, v1, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {v8, p2, v1, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {v8, p3, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v11

    invoke-static {v8, v11}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Le4/q;->D:Le4/j;

    sget-object v1, Lj6/c;->K1:Lj6/k;

    const/4 v3, 0x0

    invoke-static {v0, v1, v8, v3}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v0

    sget-object v1, Lj6/s;->CF:Lj6/s;

    invoke-static {v8, v1, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    iget-object v0, p0, Lc91/bg;->K:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/lit8 v2, v0, 0x1

    new-instance v0, Le00/kf;

    invoke-direct {v0, p0, v3}, Le00/kf;-><init>(Ljava/lang/Object;B)V

    const v1, 0x6fb58c49

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    sget-object v1, Le4/b7;->B:Le4/b7;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const v9, 0x180006

    const/16 v10, 0x1e

    invoke-static/range {v1 .. v10}, Ld2/r;->L(Le4/b7;ZLj6/w;Ld2/cc;Ld2/cd;Ljava/lang/String;Lp69/k;Lh9/m;II)V

    if-eqz p3, :cond_0

    const v0, 0x6ef20b9c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v11, 0x9

    and-int/lit8 v0, v0, 0xe

    invoke-static {p3, v8, v0}, Lcom/anthropic/claude/chat/bottomsheet/dp;->K(Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    const v0, 0x6ef30ea1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_0
    iget-object v0, p0, Lc91/bg;->L:Ljava/util/List;

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p4

    :cond_1
    :goto_1
    invoke-interface/range {p4 .. p4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface/range {p4 .. p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    move-object v0, v11

    check-cast v0, Lc91/bg$b;

    iget v2, v0, Lc91/bg$b;->D:I

    if-lez v2, :cond_1

    iget-object v0, v0, Lc91/bg$b;->B:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_1

    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    xor-int/lit8 v2, v0, 0x1

    new-instance v0, Ld93/t;

    const/4 v11, 0x1

    invoke-direct {v0, v7, p1, p2, v11}, Ld93/t;-><init>(Ljava/lang/Object;ZZB)V

    const v3, -0x1b17f58e

    invoke-static {v3, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    const/4 v3, 0x0

    invoke-static/range {v1 .. v10}, Ld2/r;->L(Le4/b7;ZLj6/w;Ld2/cc;Ld2/cd;Ljava/lang/String;Lp69/k;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_3
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v11, Le00/kg;

    move/from16 p4, p5

    invoke-direct/range {v11 .. v16}, Le00/kg;-><init>(Lc91/bg;ZZLp69/b;I)V

    iput-object v11, v0, Lh9/ct;->F:Lp69/j;

    :cond_4
    return-void
.end method

.method public static final H(FIILh9/m;Ljava/lang/String;Ljava/lang/String;)V
    .locals 36

    move-object/from16 v8, p3

    check-cast v8, Lh9/bf;

    const v0, 0x1996f2fc

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p4

    move/from16 v1, p2

    invoke-static {v8, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p5

    invoke-static {v8, v5, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v6, p1

    invoke-static {v8, v6, v1, v0}, Lg51/d;->B8(Ljava/lang/Object;III)I

    move-result v0

    move/from16 v2, p0

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BQ(Ljava/lang/Object;FII)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v10, Lk09/nj;

    const/4 v4, 0x0

    invoke-direct {v10, v5, v4}, Lk09/nj;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v9, Lj6/s;->CF:Lj6/s;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v9, v7}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    new-instance v1, Ld50/v;

    const/16 v2, 0x13

    invoke-direct {v1, v2}, Ld50/v;-><init>(B)V

    invoke-static {v8, v4, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    const/4 v5, 0x1

    invoke-static {v0, v5, v1}, Ln1/x;->C(Lj6/w;ZLp69/g;)Lj6/w;

    move-result-object v0

    sget-object v1, Lj6/c;->JZ:Lj6/l;

    sget-object v2, Le4/q;->B:Le4/k;

    const/16 v11, 0x30

    invoke-static {v2, v1, v8, v11}, Le4/dc;->B(Le4/l;Lj6/f;Lh9/m;I)Le4/df;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    move-object/from16 v22, v8

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    move-wide v14, v12

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/high16 v19, 0x41800000    # 16.0f

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/high16 v23, 0x180000

    const/16 v24, 0x1be

    invoke-static/range {v10 .. v24}, Lj77/ck;->BB(Lk09/nk;Lj6/w;JJJFFLk3/c1;ZLh9/m;II)V

    const/high16 v1, 0x41000000    # 8.0f

    invoke-static {v9, v1}, Le4/dn;->B2(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-static {v0, v8}, Le4/q;->F(Lj6/w;Lh9/m;)V

    const/4 v0, 0x4

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_0

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v10, v0, :cond_1

    :cond_0
    const-string v0, "www."

    move-object/from16 v2, p4

    invoke-static {v2, v0}, Lp79/x;->DF(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v10, Ljava/lang/String;

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v30, v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v12, v0, Lj93/x;->X:J

    new-instance v11, Le4/cj;

    invoke-direct {v11, v7, v5}, Le4/cj;-><init>(FZ)V

    move-object/from16 v31, v8

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const-wide/16 v19, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const v34, 0x1fff8

    invoke-static/range {v10 .. v34}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const v2, 0x7f120176

    invoke-static {v2, v6, v0, v8}, Lg35/f;->P(II[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v3

    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v30, v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v12, v0, Lj93/x;->X:J

    const/4 v0, 0x2

    invoke-static {v9, v1, v4, v0}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    invoke-static {v0, v3}, Lk56/cr;->B4(Lj6/w;Ljava/lang/String;)Lj6/w;

    move-result-object v11

    invoke-static/range {v10 .. v34}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    const/high16 v2, 0x42be0000    # 95.0f

    invoke-static {v9, v2}, Le4/dn;->B2(Lj6/w;F)Lj6/w;

    move-result-object v0

    sget-object v1, Lj6/c;->CF:Lj6/m;

    invoke-static {v1, v4}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    int-to-float v0, v6

    div-float v0, v0, p0

    mul-float/2addr v0, v2

    add-float/2addr v0, v4

    invoke-static {v9, v0}, Le4/dn;->B2(Lj6/w;F)Lj6/w;

    move-result-object v0

    const/high16 v1, 0x40c00000    # 6.0f

    invoke-static {v0, v1}, Le4/dn;->K(Lj6/w;F)Lj6/w;

    move-result-object v0

    const/high16 v1, 0x40400000    # 3.0f

    invoke-static {v1}, Lf3/n;->C(F)Lf3/l;

    move-result-object v1

    invoke-static {v0, v1}, Lk0/l;->D(Lj6/w;Lk3/c1;)Lj6/w;

    move-result-object v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-wide v1, v1, Lj93/x;->DH:J

    sget-object v3, Lk3/k;->C:Lk3/bw;

    invoke-static {v0, v1, v2, v3}, Ld5/t;->K(Lj6/w;JLk3/c1;)Lj6/w;

    move-result-object v0

    invoke-static {v0, v8, v4}, Le4/z;->B(Lj6/w;Lh9/m;I)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_2
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v35, Le00/kh;

    move-object/from16 p3, p4

    move-object/from16 p4, p5

    invoke-direct/range {v35 .. v40}, Le00/kh;-><init>(FIILjava/lang/String;Ljava/lang/String;)V

    move-object/from16 v1, v35

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method

.method public static final J(Lc91/bg;Lh9/m;I)V
    .locals 36

    move-object/from16 v8, p1

    check-cast v8, Lh9/bf;

    const v0, -0x4638eb5b

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v6, p2

    move-object/from16 v10, p0

    invoke-static {v8, v10, v6, v6}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v9, Lj6/s;->CF:Lj6/s;

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v9, v4}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-wide v1, v1, Lj93/x;->DH:J

    const/high16 v3, 0x41400000    # 12.0f

    invoke-static {v3}, Lf3/n;->C(F)Lf3/l;

    move-result-object v3

    invoke-static {v0, v4, v1, v2, v3}, Ld5/t;->M(Lj6/w;FJLk3/c1;)Lj6/w;

    move-result-object v0

    const/high16 v1, 0x41800000    # 16.0f

    invoke-static {v0, v1}, Le4/q;->B6(Lj6/w;F)Lj6/w;

    move-result-object v0

    sget-object v1, Le4/q;->D:Le4/j;

    sget-object v2, Lj6/c;->K1:Lj6/k;

    const/4 v7, 0x0

    invoke-static {v1, v2, v8, v7}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    const v0, 0x7f141d04

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v31, v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v13, v0, Lj93/x;->X:J

    move-object/from16 v32, v8

    const/4 v12, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const v35, 0x1fffa

    invoke-static/range {v11 .. v35}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    const/high16 v2, 0x41000000    # 8.0f

    invoke-static {v9, v2}, Le4/dn;->K(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-static {v0, v8}, Le4/q;->F(Lj6/w;Lh9/m;)V

    iget-object v0, v10, Lc91/bg;->K:Ljava/util/List;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_0

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_1

    :cond_0
    iget-object v0, v10, Lc91/bg;->K:Ljava/util/List;

    new-instance v1, Le00/km;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-static {v0, v1}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x4

    invoke-static {v0, v1}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_5

    const v0, -0x1ccd59c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v3}, Lp52/b2;->C1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc91/cp;

    iget v0, v0, Lc91/cp;->D:I

    int-to-float v5, v0

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    const/4 v3, 0x0

    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v17, v3, 0x1

    if-ltz v3, :cond_3

    check-cast v4, Lc91/cp;

    if-lez v3, :cond_2

    const v0, 0x74fde0f1

    invoke-static {v2, v0, v8, v8, v9}, Ld54/ss;->S(FILh9/bf;Lh9/bf;Lj6/s;)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_2
    const v0, 0x74ff0d41

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_1
    new-instance v0, Ld71/p5;

    invoke-direct {v0, v4, v5, v1}, Ld71/p5;-><init>(Ljava/lang/Object;FB)V

    const v3, -0x2f5cd4a7

    invoke-static {v3, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v31

    sget-object v25, Le4/b7;->B:Le4/b7;

    const/16 v26, 0x1

    const v33, 0x180036

    const/16 v34, 0x1e

    invoke-static/range {v25 .. v34}, Ld2/r;->L(Le4/b7;ZLj6/w;Ld2/cc;Ld2/cd;Ljava/lang/String;Lp69/k;Lh9/m;II)V

    move/from16 v3, v17

    goto :goto_0

    :cond_3
    invoke-static {}, Lp52/v;->B3()V

    throw v7

    :cond_4
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_5
    const v0, -0x1c42b0d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_2
    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_6
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v1, Le00/fs;

    const/4 v2, 0x3

    invoke-direct {v1, v10, v6, v2}, Le00/fs;-><init>(Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method

.method public static final K(Lp69/b;Lh9/m;I)V
    .locals 13

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x58d3784c

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p0, p2, p2}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v12, 0x0

    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 25
    .line 26
    if-ne v2, v0, :cond_0

    .line 27
    .line 28
    invoke-static {p1}, Ld37/b5;->D(Lh9/bf;)Le2/t;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :cond_0
    check-cast v2, Le2/s;

    .line 33
    .line 34
    const/high16 v0, 0x41400000    # 12.0f

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-static {v12, v0, v1}, Le4/q;->C(FFI)Le4/d3;

    .line 38
    .line 39
    .line 40
    move-result-object v10

    .line 41
    sget-object v0, Lj6/s;->CF:Lj6/s;

    .line 42
    .line 43
    const/high16 v1, 0x3f800000    # 1.0f

    .line 44
    .line 45
    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    .line 46
    .line 47
    .line 48
    move-result-object v11

    .line 49
    sget-object v1, Lj93/b4;->B:Lj93/b3;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    sget-object v1, Lj93/b3;->G:Lf3/l;

    .line 55
    .line 56
    move-object v5, p1

    .line 57
    const/4 v3, 0x0

    .line 58
    const/4 v4, 0x0

    .line 59
    const/16 v6, 0x186

    .line 60
    .line 61
    const/16 v7, 0xc

    .line 62
    .line 63
    invoke-static/range {v0 .. v7}, Lk51/cx;->D(Lj6/w;Lk3/c1;Le2/r;ZZLh9/m;II)Lj6/w;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    new-instance v6, Ln1/r;

    .line 68
    .line 69
    invoke-direct {v6, v12}, Ln1/r;-><init>(I)V

    .line 70
    .line 71
    .line 72
    move-object v7, v2

    .line 73
    move-object v8, p0

    .line 74
    const/4 v5, 0x0

    .line 75
    const/4 v9, 0x3

    .line 76
    invoke-static/range {v3 .. v9}, Lk56/cr;->N(Lj6/w;ZLjava/lang/String;Ln1/r;Le2/s;Lp69/b;I)Lj6/w;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    move-object v0, v11

    .line 81
    const/high16 v3, 0x40800000    # 4.0f

    .line 82
    .line 83
    const/4 v6, 0x0

    .line 84
    const/16 v7, 0x38

    .line 85
    .line 86
    invoke-static/range {v0 .. v7}, Lk56/cr;->BN(Lj6/w;Lk3/c1;Lj6/w;FFFFI)Lj6/w;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    sget-object v0, Le00/h3;->B:Li9/d;

    .line 91
    .line 92
    if-nez v0, :cond_1

    .line 93
    .line 94
    new-instance v2, Le00/h1;

    .line 95
    .line 96
    const/4 v0, 0x7

    .line 97
    invoke-direct {v2, v0}, Le00/h1;-><init>(B)V

    .line 98
    .line 99
    .line 100
    new-instance v0, Li9/d;

    .line 101
    .line 102
    const v3, 0x2bc4ac34

    .line 103
    .line 104
    .line 105
    invoke-direct {v0, v3, v2, v12}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Le00/h3;->B:Li9/d;

    .line 109
    .line 110
    :cond_1
    sget-object v8, Le00/h3;->C:Li9/d;

    .line 111
    .line 112
    if-nez v8, :cond_2

    .line 113
    .line 114
    new-instance v2, Le00/h1;

    .line 115
    .line 116
    const/16 v3, 0x8

    .line 117
    .line 118
    invoke-direct {v2, v3}, Le00/h1;-><init>(B)V

    .line 119
    .line 120
    .line 121
    new-instance v8, Li9/d;

    .line 122
    .line 123
    const v3, 0x794e063c

    .line 124
    .line 125
    .line 126
    invoke-direct {v8, v3, v2, v12}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    .line 127
    .line 128
    .line 129
    sput-object v8, Le00/h3;->C:Li9/d;

    .line 130
    .line 131
    :cond_2
    move-object v3, v10

    .line 132
    move-object v9, p1

    .line 133
    const/high16 v2, 0x42400000    # 48.0f

    .line 134
    .line 135
    const/4 v7, 0x0

    .line 136
    const v10, 0x6000c06

    .line 137
    .line 138
    .line 139
    const/16 v11, 0xf0

    .line 140
    .line 141
    invoke-static/range {v0 .. v11}, Lf07/bv;->F(Lp69/j;Lj6/w;FLe4/cz;Lp69/j;Lj6/f;FLh01/b3;Li9/d;Lh9/m;II)V

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_3
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 146
    .line 147
    .line 148
    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    if-eqz v0, :cond_4

    .line 153
    .line 154
    new-instance v1, Ld37/v;

    .line 155
    .line 156
    const/16 v2, 0x11

    .line 157
    .line 158
    invoke-direct {v1, p0, v12, p2, v2}, Ld37/v;-><init>(Lp69/b;ZIB)V

    .line 159
    .line 160
    .line 161
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 162
    .line 163
    :cond_4
    return-void
.end method

.method public static final L(ZLh9/m;)Le95/c;
    .locals 7

    const/4 v6, 0x0

    if-eqz p0, :cond_0

    check-cast p1, Lh9/bf;

    const v0, 0x63f857f6

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Le95/c;

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static {p1}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-wide v2, v1, Lj93/x;->CV:J

    const/16 v1, 0xa

    const-wide/16 v4, 0x0

    invoke-direct/range {v0 .. v5}, Le95/c;-><init>(IJJ)V

    invoke-virtual {p1, v6}, Lh9/bf;->Z(Z)V

    return-object v0

    :cond_0
    check-cast p1, Lh9/bf;

    const v0, 0x63fae0a9

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Le95/c;

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static {p1}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-wide v2, v1, Lj93/x;->D4:J

    invoke-static {p1}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-wide v4, v1, Lj93/x;->DH:J

    const/4 v1, 0x6

    invoke-direct/range {v0 .. v5}, Le95/c;-><init>(IJJ)V

    invoke-virtual {p1, v6}, Lh9/bf;->Z(Z)V

    return-object v0
.end method
