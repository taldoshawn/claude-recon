.class public abstract Lcom/anthropic/claude/chat/bottomsheet/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lh35/c1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lh35/c1;

    new-instance v1, Ld98/cj1;

    const/16 v2, 0x17

    invoke-direct {v1, v2}, Ld98/cj1;-><init>(B)V

    const/4 v2, 0x0

    const/16 v3, 0xe

    invoke-direct {v0, v1, v2, v2, v3}, Lh35/c1;-><init>(Lp69/b;IZI)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/q;->B:Lh35/c1;

    return-void
.end method

.method public static final B(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;Ld98/bg6;Lp69/b;Lh9/m;I)V
    .locals 11

    invoke-static {p0}, Lcom/anthropic/claude/chat/bottomsheet/m;->C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;)Le00/c0;

    move-result-object v0

    new-instance v8, Ld77/cl;

    const/16 v1, 0x12

    invoke-direct {v8, v1}, Ld77/cl;-><init>(B)V

    and-int/lit16 v10, p4, 0x3f0

    move-object v1, p1

    move-object v2, p2

    move-object v9, p3

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 p0, 0x1f8

    invoke-static/range {v0 .. v11}, Lcom/anthropic/claude/chat/bottomsheet/q;->C(Le00/c0;Ld98/bg6;Lp69/b;Lj6/w;ZLj6/w;Lp69/g;Lp69/g;Lp69/k;Lh9/m;II)V

    return-void
.end method

.method public static final C(Le00/c0;Ld98/bg6;Lp69/b;Lj6/w;ZLj6/w;Lp69/g;Lp69/g;Lp69/k;Lh9/m;II)V
    .locals 30

    move-object/from16 v8, p9

    move-object/from16 v9, p0

    move-object/from16 v0, p1

    iget-object v12, v0, Ld98/bg6;->B:Lc09/b6;

    and-int/lit8 v0, p11, 0x8

    sget-object v29, Lj6/s;->CF:Lj6/s;

    if-eqz v0, :cond_0

    move-object/from16 p3, v29

    :cond_0
    and-int/lit8 v0, p11, 0x10

    const/4 v6, 0x1

    if-eqz v0, :cond_1

    const/4 v6, 0x0

    :cond_1
    and-int/lit8 v0, p11, 0x20

    if-eqz v0, :cond_2

    const/16 p4, 0x1

    :cond_2
    and-int/lit8 v0, p11, 0x40

    if-nez v0, :cond_3

    move-object/from16 v29, p5

    :cond_3
    move/from16 v3, p11

    and-int/lit16 v0, v3, 0x80

    const/4 v7, 0x0

    if-eqz v0, :cond_4

    new-instance v0, Ld99/c;

    const/16 v1, 0xe

    invoke-direct {v0, v1}, Ld99/c;-><init>(B)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p6

    check-cast p6, Lp69/g;

    :cond_4
    and-int/lit16 v0, v3, 0x100

    if-eqz v0, :cond_5

    new-instance v0, Ld99/c;

    const/16 v1, 0xf

    invoke-direct {v0, v1}, Ld99/c;-><init>(B)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p7

    check-cast p7, Lp69/g;

    :cond_5
    const-class v0, Le81/jh;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Le81/jh;

    iget-object v1, v9, Le00/c0;->JX:Lk26/bb;

    iget-object v0, v9, Le00/c0;->JZ:Lh34/w;

    sget-object v2, Lh34/w;->CF:Lh34/w;

    sget-object v13, Lh34/w;->CH:Lh34/w;

    if-ne v0, v13, :cond_6

    iget-object v0, v1, Lk26/bb;->B:Ljava/lang/String;

    if-eqz v0, :cond_6

    iget-object v3, v3, Le81/jh;->D:Le81/jg;

    iget-object v3, v3, Le81/jg;->C:Lj4/b4;

    invoke-static {v0}, Lk32/cp;->B(Ljava/lang/String;)Lk32/cp;

    move-result-object v0

    invoke-virtual {v3, v0}, Lj4/b4;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x1

    if-ne v0, v3, :cond_6

    iget-boolean v3, v9, Le00/c0;->K0:Z

    iget-object v4, v9, Le00/c0;->K1:Ljava/lang/String;

    iget-object v5, v9, Le00/c0;->K2:Ld73/h;

    new-instance v9, Le00/c0;

    move-object v0, v9

    invoke-direct/range {v0 .. v5}, Le00/c0;-><init>(Lk26/bb;Lh34/w;ZLjava/lang/String;Ld73/h;)V

    :cond_6
    iget-object v11, v9, Le00/c0;->JZ:Lh34/w;

    iget-object v10, v9, Le00/c0;->JX:Lk26/bb;

    iget-object v4, v9, Le00/c0;->K2:Ld73/h;

    iget-object v0, v12, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    check-cast v8, Lh9/bf;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v0, :cond_7

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v15, v0, :cond_9

    :cond_7
    iget-object v15, v10, Lk26/bb;->B:Ljava/lang/String;

    if-nez v4, :cond_8

    if-eqz v15, :cond_8

    new-instance v14, Ld98/br7;

    iget-object v0, v10, Lk26/bb;->C:Ljava/lang/String;

    move-object/from16 v16, v0

    iget-object v0, v10, Lk26/bb;->D:Ljava/lang/Long;

    move-object/from16 v17, v0

    iget-object v0, v10, Lk26/bb;->F:Ljava/lang/String;

    move-object/from16 v18, v0

    iget-object v0, v9, Le00/c0;->K1:Ljava/lang/String;

    move-object/from16 v20, v0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x1fd0

    invoke-direct/range {v14 .. v28}, Ld98/br7;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc84/cc;Lc84/cc;Ljava/lang/String;Lc84/c1;ZLjava/lang/String;I)V

    iget-object v0, v12, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v14, v0}, Ld98/br7;->B51(Ljava/lang/String;)Ld73/h;

    move-result-object v15

    goto :goto_0

    :cond_8
    const/4 v15, 0x0

    :goto_0
    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v15, Ld73/h;

    move-object v14, v15

    if-eq v11, v2, :cond_a

    const/4 v14, 0x0

    :cond_a
    if-eq v11, v13, :cond_b

    const/4 v15, 0x0

    :cond_b
    move-object/from16 v16, v14

    if-nez v14, :cond_d

    if-eqz v15, :cond_c

    move-object/from16 v0, p1

    iget-object v0, v0, Ld98/bg6;->G:Ld98/bg5;

    iget-object v0, v0, Ld98/bg5;->B:Lg21/k;

    sget-object v1, Ld98/dn;->C:Ld98/dn;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld98/dn;->W()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    move-object/from16 v16, v15

    if-nez v0, :cond_d

    :cond_c
    const/16 v16, 0x0

    :cond_d
    iget-object v0, v10, Lk26/bb;->B:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v0, :cond_f

    new-instance v1, Lk32/cp;

    invoke-direct {v1, v0}, Lk32/cp;-><init>(Ljava/lang/String;)V

    if-nez v14, :cond_e

    if-nez v15, :cond_e

    const/4 v1, 0x0

    :cond_e
    if-eqz v1, :cond_f

    iget-object v2, v1, Lk32/cp;->B:Ljava/lang/String;

    :cond_f
    if-nez v2, :cond_10

    const v0, -0x1457dd6a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/16 v26, 0x0

    goto :goto_1

    :cond_10
    const v0, -0x1457dd69

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v2, v8}, Lcom/anthropic/claude/chat/bottomsheet/q;->W(Ljava/lang/String;Lh9/m;)Lg92/t;

    move-result-object v26

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_1
    iget-object v3, v9, Le00/c0;->K2:Ld73/h;

    if-eqz v3, :cond_11

    if-ne v11, v13, :cond_12

    :cond_11
    const/4 v3, 0x0

    :cond_12
    if-nez v3, :cond_13

    const v0, -0x14568c88

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/16 v25, 0x0

    goto :goto_2

    :cond_13
    const v0, -0x14568c87

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lc70/ph;->K7:Lc70/ph;

    const/16 v1, 0x30

    invoke-static {v3, v0, v8, v1}, Lcom/anthropic/claude/chat/bottomsheet/q;->X(Ld73/h;Lc70/ph;Lh9/m;I)Lg92/t;

    move-result-object v25

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_2
    if-nez v25, :cond_14

    const/16 v25, 0x0

    if-eqz v26, :cond_14

    iget-object v0, v10, Lk26/bb;->C:Ljava/lang/String;

    invoke-static {v0, v11}, Lh34/mw;->D(Ljava/lang/String;Lh34/w;)Z

    move-result v0

    if-nez v0, :cond_14

    move-object/from16 v25, v26

    :cond_14
    iget-object v5, v10, Lk26/bb;->C:Ljava/lang/String;

    new-instance v0, Ld71/kx;

    move-object v11, v9

    move-object v9, v0

    move-object v12, v10

    move-object/from16 v10, p1

    move-object v13, v4

    move-object/from16 v17, p2

    move-object/from16 v18, p3

    move/from16 v19, v6

    move/from16 v20, p4

    move-object/from16 v21, v29

    move-object/from16 v22, p6

    move-object/from16 v23, p7

    move-object/from16 v24, p8

    invoke-direct/range {v9 .. v26}, Ld71/kx;-><init>(Ld98/bg6;Le00/c0;Lk26/bb;Ld73/h;Ld73/h;Ld73/h;Ld73/h;Lp69/b;Lj6/w;ZZLj6/w;Lp69/g;Lp69/g;Lp69/k;Lg92/t;Lg92/t;)V

    const v1, -0x175f0b6e

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    shr-int/lit8 v0, p10, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v9, v0, 0xc00

    move/from16 v0, p10

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v9, v0

    move-object v4, v10

    move-object/from16 v6, p2

    invoke-static/range {v4 .. v9}, Lcom/anthropic/claude/chat/bottomsheet/q;->M(Ld98/bg6;Ljava/lang/String;Lp69/b;Li9/d;Lh9/m;I)V

    return-void
.end method

.method public static final D(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewDocument;Ld98/bg6;Lp69/b;Ld77/c4;Lh9/m;II)V
    .locals 9

    .line 1
    iget-object v4, p1, Ld98/bg6;->B:Lc09/b6;

    .line 2
    .line 3
    and-int/lit8 v0, p6, 0x8

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewDocument;->B:Lc84/cn;

    .line 9
    .line 10
    iget-object v1, v4, Lc09/b6;->CM:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/lang/String;

    .line 13
    .line 14
    check-cast p4, Lh9/bf;

    .line 15
    .line 16
    invoke-virtual {p4, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p4, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    or-int/2addr v0, v1

    .line 25
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 32
    .line 33
    if-ne v3, v0, :cond_2

    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewDocument;->B:Lc84/cn;

    .line 36
    .line 37
    iget-object v1, v4, Lc09/b6;->CM:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v0, v1}, Ld98/d82;->P(Lc84/cn;Ljava/lang/String;)Ld73/h;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    check-cast v3, Ld73/h;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewDocument;->B:Lc84/cn;

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    invoke-virtual {p1, v7, v7}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const/4 v4, 0x0

    .line 58
    if-eqz v3, :cond_3

    .line 59
    .line 60
    new-instance v4, Le00/c1;

    .line 61
    .line 62
    invoke-direct {v4, p1, v3, p0, v7}, Le00/c1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 63
    .line 64
    .line 65
    :cond_3
    new-instance v5, Lh36/c5;

    .line 66
    .line 67
    shr-int/lit8 v2, p5, 0x3

    .line 68
    .line 69
    and-int/lit8 v2, v2, 0xe

    .line 70
    .line 71
    invoke-static {p1, v3, p4, v2}, Ld74/bm;->CN(Ld98/bg6;Ld73/h;Lh9/m;I)Lh36/bz;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-direct {v5, p1}, Lh36/c5;-><init>(Lh36/bz;)V

    .line 76
    .line 77
    .line 78
    if-nez v3, :cond_4

    .line 79
    .line 80
    const v2, 0x773f908c

    .line 81
    .line 82
    .line 83
    invoke-virtual {p4, v2}, Lh9/bf;->CD(I)V

    .line 84
    .line 85
    .line 86
    const/4 v6, 0x0

    .line 87
    :goto_0
    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    const v2, 0x773f908d

    .line 92
    .line 93
    .line 94
    invoke-virtual {p4, v2}, Lh9/bf;->CD(I)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewDocument;->B:Lc84/cn;

    .line 98
    .line 99
    iget-object v2, p0, Lc84/cn;->B:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v2, p4}, Lcom/anthropic/claude/chat/bottomsheet/q;->W(Ljava/lang/String;Lh9/m;)Lg92/t;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    goto :goto_0

    .line 106
    :goto_1
    and-int/lit16 p0, p5, 0x380

    .line 107
    .line 108
    shl-int/lit8 v2, p5, 0xc

    .line 109
    .line 110
    const/high16 v3, 0x1c00000

    .line 111
    .line 112
    and-int/2addr v2, v3

    .line 113
    or-int/2addr p0, v2

    .line 114
    move-object v2, p2

    .line 115
    move-object v7, p3

    .line 116
    move-object v8, p4

    .line 117
    const/4 v3, 0x0

    .line 118
    invoke-static/range {v0 .. v9}, Lh36/b;->N(Lc84/cn;Le81/h5;Lp69/b;Lh36/b7;Lp69/k;Lh36/c7;Lg92/t;Lp69/j;Lh9/m;I)V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public static final F(Ljava/util/List;IZZLp69/g;Ld98/bg6;Lp69/b;Lp69/b;Lh34/g9;Lh9/m;I)V
    .locals 20

    move-object/from16 v15, p9

    check-cast v15, Lh9/bf;

    const v0, 0x5ef871c0

    invoke-virtual {v15, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p10, 0x6

    move-object/from16 v5, p0

    move/from16 v6, p10

    if-nez v0, :cond_2

    and-int/lit8 v0, p10, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v15, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v15, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/4 v6, 0x2

    if-eqz v0, :cond_1

    const/4 v6, 0x4

    :cond_1
    or-int v6, v6, p10

    :cond_2
    and-int/lit8 v0, p10, 0x30

    if-nez v0, :cond_4

    move/from16 v0, p1

    invoke-virtual {v15, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v6, v1

    :cond_4
    move/from16 v3, p10

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_6

    move/from16 v0, p2

    invoke-virtual {v15, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int/2addr v6, v1

    :cond_6
    and-int/lit16 v0, v3, 0xc00

    move/from16 v10, p3

    if-nez v0, :cond_8

    invoke-virtual {v15, v10}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_7

    const/16 v1, 0x800

    :cond_7
    or-int/2addr v6, v1

    :cond_8
    and-int/lit16 v0, v3, 0x6000

    move-object/from16 v11, p4

    if-nez v0, :cond_a

    invoke-virtual {v15, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_9

    const/16 v1, 0x4000

    :cond_9
    or-int/2addr v6, v1

    :cond_a
    const/high16 v0, 0x30000

    and-int/2addr v0, v3

    move-object/from16 v8, p5

    if-nez v0, :cond_c

    invoke-virtual {v15, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_b

    const/high16 v1, 0x20000

    :cond_b
    or-int/2addr v6, v1

    :cond_c
    const/high16 v0, 0x180000

    and-int/2addr v0, v3

    if-nez v0, :cond_e

    move-object/from16 v0, p6

    invoke-virtual {v15, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_d

    const/high16 v1, 0x100000

    :cond_d
    or-int/2addr v6, v1

    :cond_e
    const/high16 v0, 0xc00000

    and-int/2addr v0, v3

    if-nez v0, :cond_10

    move-object/from16 v0, p7

    invoke-virtual {v15, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_f

    const/high16 v1, 0x800000

    :cond_f
    or-int/2addr v6, v1

    :cond_10
    const/high16 v0, 0x6000000

    and-int/2addr v0, v3

    move-object/from16 v7, p8

    if-nez v0, :cond_13

    const/high16 v0, 0x8000000

    and-int/2addr v0, v3

    if-nez v0, :cond_11

    invoke-virtual {v15, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_11
    invoke-virtual {v15, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/high16 v1, 0x2000000

    if-eqz v0, :cond_12

    const/high16 v1, 0x4000000

    :cond_12
    or-int/2addr v6, v1

    :cond_13
    const v0, 0x2492493

    and-int/2addr v0, v6

    const/4 v1, 0x0

    const v2, 0x2492492

    if-eq v0, v2, :cond_14

    const/4 v1, 0x1

    :cond_14
    and-int/lit8 v0, v6, 0x1

    invoke-virtual {v15, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_21

    and-int/lit8 v3, v6, 0xe

    invoke-static {v5, v15}, Lcom/anthropic/claude/chat/bottomsheet/q;->S(Ljava/util/List;Lh9/m;)Ljava/util/LinkedHashMap;

    move-result-object v4

    const/4 v0, 0x4

    if-eq v3, v0, :cond_15

    and-int/lit8 v0, v6, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_16

    invoke-virtual {v15, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_16

    :cond_15
    const/4 v1, 0x1

    :cond_16
    invoke-virtual {v15, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v1, v0

    invoke-virtual {v15}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-nez v1, :cond_17

    if-ne v0, v9, :cond_19

    :cond_17
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v5, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_18

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;

    invoke-virtual {v4, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg92/t;

    invoke-static {v1, v2, v8}, Lcom/anthropic/claude/chat/bottomsheet/q;->P(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;Lg92/t;Ld98/bg6;)Lh35/ct;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_18
    invoke-virtual {v15, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_19
    check-cast v0, Ljava/util/List;

    shr-int/lit8 v1, v6, 0xc

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v1, v3

    shr-int/lit8 v2, v6, 0x12

    and-int/lit16 v2, v2, 0x380

    or-int/2addr v1, v2

    invoke-static {v5, v8, v7, v15, v1}, Lcom/anthropic/claude/chat/bottomsheet/q;->R(Ljava/util/List;Ld98/bg6;Lh34/g9;Lh9/m;I)Lb16/b9;

    move-result-object v7

    const/4 v2, 0x0

    invoke-virtual {v8, v2, v2}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    move-result-object v17

    invoke-virtual {v8, v10}, Ld98/bg6;->C(Z)Z

    move-result v3

    iget-object v4, v7, Lb16/b9;->CK:Ljava/lang/Object;

    check-cast v4, Lp69/g;

    move-object/from16 v5, p7

    if-nez p2, :cond_1a

    move-object/from16 v5, p6

    :cond_1a
    if-nez p4, :cond_1b

    const v1, -0x2e30a361

    invoke-virtual {v15, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v2}, Lh9/bf;->Z(Z)V

    const/4 v10, 0x0

    goto :goto_3

    :cond_1b
    const v1, -0x2e30a360

    invoke-virtual {v15, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v15, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v1, v8

    invoke-virtual {v15}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v1, :cond_1c

    if-ne v10, v9, :cond_1d

    :cond_1c
    new-instance v10, Ld98/zr;

    const/16 v1, 0x15

    invoke-direct {v10, v7, v11, v1}, Ld98/zr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v15, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1d
    check-cast v10, Lp69/g;

    invoke-virtual {v15, v2}, Lh9/bf;->Z(Z)V

    :goto_3
    iget-object v11, v7, Lb16/b9;->CG:Ljava/lang/Object;

    check-cast v11, Lp69/g;

    iget-boolean v12, v7, Lb16/b9;->CF:Z

    iget-object v13, v7, Lb16/b9;->CL:Ljava/lang/Object;

    check-cast v13, Lh0/jh;

    iget-object v14, v7, Lb16/b9;->CJ:Ljava/lang/Object;

    check-cast v14, Lp69/g;

    const/high16 v1, 0x70000

    and-int/2addr v1, v6

    const/4 v7, 0x0

    const/high16 v8, 0x20000

    if-ne v1, v8, :cond_1e

    const/4 v7, 0x1

    :cond_1e
    invoke-virtual {v15}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_1f

    if-ne v8, v9, :cond_20

    :cond_1f
    new-instance v8, Le00/c2;

    move-object/from16 v1, p5

    invoke-direct {v8, v1, v2}, Le00/c2;-><init>(Ld98/bg6;B)V

    invoke-virtual {v15, v8}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_20
    check-cast v8, Lp69/b;

    and-int/lit8 v1, v6, 0x70

    shr-int/lit8 v7, v6, 0x3

    const/high16 v2, 0x380000

    and-int/2addr v7, v2

    or-int/2addr v1, v7

    shl-int/lit8 v6, v6, 0x15

    const/high16 v2, 0x70000000

    and-int/2addr v6, v2

    or-int v16, v1, v6

    move/from16 v1, p1

    move-object/from16 v2, v17

    move-object/from16 v6, p7

    move/from16 v9, p2

    const/4 v7, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x80

    invoke-static/range {v0 .. v18}, Lh41/v;->M(Ljava/util/List;ILe81/h5;ZLp69/g;Lp69/b;Lp69/b;Lj6/w;Lp69/b;ZLp69/g;Lp69/g;ZLh0/jh;Lp69/g;Lh9/m;III)V

    goto :goto_4

    :cond_21
    invoke-virtual {v15}, Lh9/bf;->C4()V

    :goto_4
    invoke-virtual {v15}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_22

    new-instance v19, Ld72/k6;

    move/from16 p9, p10

    invoke-direct/range {v19 .. v29}, Ld72/k6;-><init>(Ljava/util/List;IZZLp69/g;Ld98/bg6;Lp69/b;Lp69/b;Lh34/g9;I)V

    move-object/from16 v1, v19

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_22
    return-void
.end method

.method public static final G(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;Ld98/bg6;Lp69/b;Lg37/j;Lp90/b8;Lh9/m;I)V
    .locals 14

    and-int/lit8 v0, p6, 0x7e

    move-object/from16 v7, p5

    invoke-static {p0, p1, v7, v0}, Lcom/anthropic/claude/chat/bottomsheet/q;->T(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;Ld98/bg6;Lh9/m;I)Lj81/bf;

    move-result-object v0

    iget-object v1, p1, Ld98/bg6;->G:Ld98/bg5;

    iget-object v1, v1, Ld98/bg5;->G:Lh35/bd;

    iget-boolean v4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;->D:Z

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;->B:Ld73/h;

    iget-object v3, p1, Ld98/bg6;->B:Lc09/b6;

    iget-object v3, v3, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v3, Lg66/bg;

    iget-object v3, v3, Lg66/bg;->F:Ljava/lang/String;

    invoke-interface {v2, v3}, Ld73/h;->HP(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;->B:Ld73/h;

    const-class v2, Lc68/b1;

    invoke-static {v2, v7}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc68/b1;

    const/4 v8, 0x0

    if-nez v4, :cond_0

    move-object v1, v7

    check-cast v1, Lh9/bf;

    const v2, -0x27458f9f

    invoke-virtual {v1, v2}, Lh9/bf;->CD(I)V

    invoke-virtual {v1, v8}, Lh9/bf;->Z(Z)V

    new-instance v6, Lh35/bm;

    invoke-direct {v6, v8}, Lh35/bm;-><init>(Lh35/g;)V

    goto :goto_0

    :cond_0
    move-object v11, v7

    check-cast v11, Lh9/bf;

    const v2, -0x27447f48

    invoke-virtual {v11, v2}, Lh9/bf;->CD(I)V

    new-instance v2, Lh35/bg;

    const-string v4, "chat"

    invoke-direct {v2, v4, v6}, Lh35/bg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v4, p1, Ld98/bg6;->J:Lc70/sm;

    invoke-virtual {v11, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    new-instance v7, Le00/c7;

    invoke-direct {v7, v5, v8}, Le00/c7;-><init>(Ld73/h;B)V

    invoke-static {v11, v6, v7}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    invoke-virtual {v11, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v6

    new-instance v7, Ld48/dd;

    const/4 v9, 0x5

    invoke-direct {v7, v3, v9}, Ld48/dd;-><init>(Lc68/b1;B)V

    invoke-static {v11, v6, v7}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/g;

    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v3, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    const v12, 0x30000188

    const/16 v13, 0x5c0

    invoke-static/range {v1 .. v13}, Lh35/b7;->BF(Lh35/bd;Lh35/bg;Ll07/f;Lc70/sm;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Ljava/lang/Boolean;Lh35/c3;Lh9/m;II)Lh35/bk;

    move-result-object v6

    invoke-virtual {v11, v8}, Lh9/bf;->Z(Z)V

    :goto_0
    const v8, 0xfffe

    and-int v8, p6, v8

    move-object v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object v5, v0

    move-object v0, p0

    move-object/from16 v7, p5

    invoke-static/range {v0 .. v8}, Lcom/anthropic/claude/chat/bottomsheet/q;->H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;Ld98/bg6;Lp69/b;Lg37/j;Lp90/b8;Lj81/bf;Lh35/bp;Lh9/m;I)V

    return-void
.end method

.method public static final H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;Ld98/bg6;Lp69/b;Lg37/j;Lp90/b8;Lj81/bf;Lh35/bp;Lh9/m;I)V
    .locals 11

    move-object v1, p3

    move-object v8, p4

    move-object v10, p2

    move-object/from16 p2, p7

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;->B:Ld73/h;

    const/4 v7, 0x0

    invoke-virtual {p1, v7, v7}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    move-result-object v6

    instance-of v0, v2, Ld73/b4;

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    move-object v3, v2

    check-cast v3, Ld73/b4;

    :cond_0
    const/4 v0, 0x0

    if-eqz v3, :cond_1

    iget-object v0, v3, Ld73/b4;->C:Ljava/lang/String;

    :cond_1
    const-string v3, "blob"

    const/16 v4, 0x180

    invoke-static {v6, v0, v3, p2, v4}, Lh36/b;->B5(Le81/h5;Ljava/lang/String;Ljava/lang/String;Lh9/m;I)V

    check-cast p2, Lh9/bf;

    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_2

    invoke-static {p2}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v3

    :cond_2
    check-cast v3, Lh0/jh;

    const v0, 0x7f14117f

    invoke-static {v0, p2}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 v0, p5

    iget-object v4, v0, Lj81/bf;->CH:Ljava/lang/Object;

    check-cast v4, Le00/lq;

    invoke-virtual {p2, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v5, Le00/c3;

    invoke-direct {v5, v4, v7}, Le00/c3;-><init>(Le00/lq;B)V

    invoke-static {p2, v0, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    shr-int/lit8 v5, p8, 0x3

    and-int/lit8 p4, v5, 0xe

    invoke-static {p1, v4, v0, p2, p4}, Ld74/bm;->B3(Ld98/bg6;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    invoke-interface {v2}, Ld73/h;->getFileName()Ljava/lang/String;

    move-result-object p7

    new-instance v0, Le00/c4;

    move-object/from16 v5, p5

    move-object v7, p0

    move-object p0, v3

    move-object v3, p1

    move-object/from16 p1, p6

    invoke-direct/range {v0 .. v12}, Le00/c4;-><init>(Lg37/j;Ld73/h;Ld98/bg6;Le00/lq;Lj81/bf;Le81/h3;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;Lp90/b8;Ljava/lang/String;Lp69/b;Lh0/jh;Lh35/bp;)V

    const v1, -0x6547c97d

    invoke-static {v1, v0, p2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v6

    or-int/lit16 v8, p4, 0xc00

    move/from16 v0, p8

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v8, v0

    move-object/from16 v4, p7

    move-object v5, v10

    move-object v7, p2

    invoke-static/range {v3 .. v8}, Lcom/anthropic/claude/chat/bottomsheet/q;->M(Ld98/bg6;Ljava/lang/String;Lp69/b;Li9/d;Lh9/m;I)V

    return-void
.end method

.method public static final J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewPdf;Ld98/bg6;Lp69/b;Lh9/m;I)V
    .locals 8

    new-instance v0, Le00/cg;

    iget-boolean v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewPdf;->B:Z

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewPdf;->C:Ld73/h;

    invoke-direct {v0, p0, v1}, Le00/cg;-><init>(Ld73/h;Z)V

    new-instance v2, Le00/cg;

    invoke-direct {v2, p0, v1}, Le00/cg;-><init>(Ld73/h;Z)V

    and-int/lit8 v1, p4, 0x70

    invoke-static {v2, p1, p3, v1}, Lcom/anthropic/claude/chat/bottomsheet/q;->V(Le00/cg;Ld98/bg6;Lh9/m;I)Lj81/bf;

    move-result-object v3

    and-int/lit16 v6, p4, 0x3f0

    move-object v1, p1

    move-object v2, p2

    move-object v5, p3

    const/4 v4, 0x0

    const/16 v7, 0x30

    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/chat/bottomsheet/q;->K(Le00/cg;Ld98/bg6;Lp69/b;Lj81/bf;Lh35/bp;Lh9/m;II)V

    return-void
.end method

.method public static final K(Le00/cg;Ld98/bg6;Lp69/b;Lj81/bf;Lh35/bp;Lh9/m;II)V
    .locals 17

    move-object/from16 v8, p5

    and-int/lit8 v0, p7, 0x10

    const/4 v15, 0x0

    if-eqz v0, :cond_0

    new-instance p4, Lh35/bm;

    move-object/from16 v0, p4

    invoke-direct {v0, v15}, Lh35/bm;-><init>(Lh35/g;)V

    :cond_0
    and-int/lit8 v0, p7, 0x20

    const/4 v6, 0x1

    if-eqz v0, :cond_1

    const/4 v6, 0x0

    :cond_1
    move-object/from16 v14, p1

    invoke-virtual {v14, v15, v15}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    move-result-object v3

    move-object/from16 v9, p0

    iget-object v0, v9, Le00/cg;->C:Ld73/h;

    instance-of v1, v0, Ld73/b4;

    if-eqz v1, :cond_2

    check-cast v0, Ld73/b4;

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_3

    iget-object v1, v0, Ld73/b4;->C:Ljava/lang/String;

    :cond_3
    const-string v0, "document"

    const/16 v2, 0x180

    invoke-static {v3, v1, v0, v8, v2}, Lh36/b;->B5(Le81/h5;Ljava/lang/String;Ljava/lang/String;Lh9/m;I)V

    check-cast v8, Lh9/bf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v7, Lh9/l;->B:Lh9/bs;

    if-ne v4, v7, :cond_4

    invoke-static {v8}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v4

    :cond_4
    check-cast v4, Lh0/jh;

    move-object/from16 v11, p3

    iget-object v10, v11, Lj81/bf;->CH:Ljava/lang/Object;

    check-cast v10, Le00/lq;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/c3;

    const/4 v2, 0x1

    invoke-direct {v1, v10, v2}, Le00/c3;-><init>(Le00/lq;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    shr-int/lit8 v1, p6, 0x3

    and-int/lit8 v1, v1, 0xe

    invoke-static {v14, v10, v0, v8, v1}, Ld74/bm;->B3(Ld98/bg6;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    const v0, 0x7f14117f

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v7, :cond_5

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v3, Lp90/b8;

    iget-object v0, v9, Le00/cg;->C:Ld73/h;

    iget-object v1, v14, Ld98/bg6;->B:Lc09/b6;

    iget-object v1, v1, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v1, Lg66/bg;

    iget-object v1, v1, Lg66/bg;->F:Ljava/lang/String;

    invoke-interface {v0, v1}, Ld73/h;->HP(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    iget-object v0, v9, Le00/cg;->C:Ld73/h;

    invoke-interface {v0}, Ld73/h;->getFileName()Ljava/lang/String;

    move-result-object v12

    iget-boolean v13, v9, Le00/cg;->B:Z

    and-int/lit8 v0, p6, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    const/4 v7, 0x1

    if-le v0, v1, :cond_6

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_6
    and-int/lit8 v0, p6, 0x30

    if-eq v0, v1, :cond_7

    const/4 v7, 0x0

    :cond_7
    and-int/lit8 v0, p6, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-le v0, v2, :cond_8

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    :cond_8
    and-int/lit8 v0, p6, 0x6

    if-eq v0, v2, :cond_9

    const/4 v1, 0x0

    :cond_9
    or-int/2addr v1, v7

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v7, v0

    const/high16 v0, 0x70000

    and-int v0, p6, v0

    const/high16 v2, 0x30000

    xor-int/2addr v0, v2

    const/4 v1, 0x1

    const/high16 v14, 0x20000

    if-le v0, v14, :cond_a

    invoke-virtual {v8, v6}, Lh9/bf;->M(Z)Z

    move-result v0

    if-nez v0, :cond_b

    :cond_a
    and-int v0, p6, v2

    if-eq v0, v14, :cond_b

    const/4 v1, 0x0

    :cond_b
    or-int v14, v7, v1

    new-instance v0, Ld54/wl;

    move-object/from16 v1, p1

    move-object v2, v9

    const/4 v7, 0x3

    invoke-direct/range {v0 .. v7}, Ld54/wl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-static {v8, v14, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    invoke-static {v10}, Ld74/bm;->CT(Le00/lq;)Lh35/c1;

    move-result-object v7

    iget-object v5, v11, Lj81/bf;->CG:Ljava/lang/Object;

    check-cast v5, Lh35/c2;

    iget-boolean v0, v9, Le00/cg;->B:Z

    if-eqz v0, :cond_c

    const v0, -0x2d1fbe1c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v9, Le00/cg;->C:Ld73/h;

    sget-object v1, Lc70/ph;->CN:Lc70/ph;

    const/16 v2, 0x30

    invoke-static {v0, v1, v8, v2}, Lcom/anthropic/claude/chat/bottomsheet/q;->X(Ld73/h;Lc70/ph;Lh9/m;I)Lg92/t;

    move-result-object v9

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_c
    const v0, -0x76d68547

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v9, 0x0

    :goto_1
    shl-int/lit8 v0, p6, 0x6

    const v1, 0xe000

    and-int/2addr v0, v1

    const/high16 v14, 0x180000

    or-int/2addr v14, v0

    shr-int/lit8 v0, p6, 0x9

    and-int/lit8 v15, v0, 0x70

    move-object/from16 v0, v16

    move-object v1, v12

    move v2, v13

    move-object v6, v4

    move-object/from16 v4, p2

    move-object/from16 v11, p4

    move-object v13, v8

    move-object v8, v5

    const/4 v5, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x1420

    invoke-static/range {v0 .. v16}, Lh01/bm;->V(Ljava/lang/String;Ljava/lang/String;ZLp69/b;Lp69/b;Ljava/lang/String;Lh0/jh;Lh35/c1;Lh35/c2;Lg92/t;Ljava/lang/Long;Lh35/bp;Ljava/lang/String;Lh9/m;III)V

    return-void
.end method

.method public static final L(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewReplyFiles;Lp69/g;Ld98/bg6;Lp69/b;Lp69/j;Lp69/g;Lh34/g9;Lh9/m;I)V
    .locals 23

    .line 1
    check-cast p7, Lh9/bf;

    .line 2
    .line 3
    move-object/from16 v2, p7

    .line 4
    .line 5
    const v0, -0xc26338a

    .line 6
    .line 7
    .line 8
    invoke-virtual {v2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 9
    .line 10
    .line 11
    move/from16 v3, p8

    .line 12
    .line 13
    move-object/from16 v12, p0

    .line 14
    .line 15
    invoke-static {v2, v12, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    move-object/from16 v11, p1

    .line 20
    .line 21
    invoke-static {v2, v11, v3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    move-object/from16 v13, p2

    .line 26
    .line 27
    invoke-static {v2, v13, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    move-object/from16 v1, p3

    .line 32
    .line 33
    invoke-static {v2, v1, v3, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    move-object/from16 v1, p4

    .line 38
    .line 39
    invoke-static {v2, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    move-object/from16 v1, p5

    .line 44
    .line 45
    invoke-static {v2, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    move-object/from16 v14, p6

    .line 50
    .line 51
    invoke-static {v2, v14, v3, v0}, Lg51/d;->HQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    invoke-static {v2, v8}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_f

    .line 60
    .line 61
    and-int/lit8 v6, v8, 0xe

    .line 62
    .line 63
    const/4 v0, 0x4

    .line 64
    if-eq v6, v0, :cond_0

    .line 65
    .line 66
    and-int/lit8 v0, v8, 0x8

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    invoke-virtual {v2, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    :cond_0
    const/4 v1, 0x1

    .line 78
    :cond_1
    invoke-virtual/range {p7 .. p7}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    sget-object v7, Lh9/l;->B:Lh9/bs;

    .line 83
    .line 84
    const/16 v15, 0xa

    .line 85
    .line 86
    if-nez v1, :cond_2

    .line 87
    .line 88
    if-ne v4, v7, :cond_6

    .line 89
    .line 90
    :cond_2
    iget-object v0, v12, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewReplyFiles;->B:Ljava/util/List;

    .line 91
    .line 92
    new-instance v3, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v16

    .line 101
    :cond_3
    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_4

    .line 106
    .line 107
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    instance-of v1, v0, Lcom/anthropic/claude/chat/bottomsheet/bk;

    .line 112
    .line 113
    if-eqz v1, :cond_3

    .line 114
    .line 115
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_4
    new-instance v4, Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-static {v3, v15}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 129
    .line 130
    .line 131
    move-result v9

    .line 132
    const/4 v5, 0x0

    .line 133
    :goto_1
    if-ge v5, v9, :cond_5

    .line 134
    .line 135
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    add-int/lit8 v5, v5, 0x1

    .line 140
    .line 141
    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/bk;

    .line 142
    .line 143
    iget-object v0, v0, Lcom/anthropic/claude/chat/bottomsheet/bk;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;

    .line 144
    .line 145
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_5
    invoke-virtual {v2, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_6
    check-cast v4, Ljava/util/List;

    .line 153
    .line 154
    invoke-static {v4, v2}, Lcom/anthropic/claude/chat/bottomsheet/q;->S(Ljava/util/List;Lh9/m;)Ljava/util/LinkedHashMap;

    .line 155
    .line 156
    .line 157
    move-result-object v10

    .line 158
    const/4 v0, 0x4

    .line 159
    if-eq v6, v0, :cond_7

    .line 160
    .line 161
    and-int/lit8 v0, v8, 0x8

    .line 162
    .line 163
    const/4 v1, 0x0

    .line 164
    if-eqz v0, :cond_8

    .line 165
    .line 166
    invoke-virtual {v2, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_8

    .line 171
    .line 172
    :cond_7
    const/4 v1, 0x1

    .line 173
    :cond_8
    invoke-virtual {v2, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    or-int/2addr v0, v1

    .line 178
    invoke-virtual/range {p7 .. p7}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v9

    .line 182
    if-nez v0, :cond_9

    .line 183
    .line 184
    if-ne v9, v7, :cond_d

    .line 185
    .line 186
    :cond_9
    iget-object v0, v12, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewReplyFiles;->B:Ljava/util/List;

    .line 187
    .line 188
    new-instance v9, Ljava/util/ArrayList;

    .line 189
    .line 190
    invoke-static {v0, v15}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    invoke-direct {v9, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 195
    .line 196
    .line 197
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 198
    .line 199
    .line 200
    move-result-object v16

    .line 201
    :goto_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-eqz v0, :cond_c

    .line 206
    .line 207
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    check-cast v3, Lcom/anthropic/claude/chat/bottomsheet/bl;

    .line 212
    .line 213
    if-eqz v3, :cond_b

    .line 214
    .line 215
    instance-of v0, v3, Lcom/anthropic/claude/chat/bottomsheet/bk;

    .line 216
    .line 217
    if-eqz v0, :cond_a

    .line 218
    .line 219
    new-instance v5, Lh35/cm;

    .line 220
    .line 221
    check-cast v3, Lcom/anthropic/claude/chat/bottomsheet/bk;

    .line 222
    .line 223
    iget-object v0, v3, Lcom/anthropic/claude/chat/bottomsheet/bk;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;

    .line 224
    .line 225
    invoke-virtual {v10, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    check-cast v1, Lg92/t;

    .line 230
    .line 231
    invoke-static {v0, v1, v13}, Lcom/anthropic/claude/chat/bottomsheet/q;->P(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;Lg92/t;Ld98/bg6;)Lh35/ct;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-direct {v5, v0}, Lh35/cm;-><init>(Lh35/ct;)V

    .line 236
    .line 237
    .line 238
    goto :goto_3

    .line 239
    :cond_a
    new-instance v5, Lh35/cl;

    .line 240
    .line 241
    check-cast v3, Lcom/anthropic/claude/chat/bottomsheet/bj;

    .line 242
    .line 243
    iget-object v0, v3, Lcom/anthropic/claude/chat/bottomsheet/bj;->B:Ld98/br7;

    .line 244
    .line 245
    invoke-virtual {v0}, Ld98/br7;->B45()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-direct {v5, v0}, Lh35/cl;-><init>(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    :goto_3
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    goto :goto_2

    .line 256
    :cond_b
    invoke-static {}, Lo80/k;->X()V

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    :cond_c
    invoke-virtual {v2, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :cond_d
    check-cast v9, Ljava/util/List;

    .line 264
    .line 265
    shr-int/lit8 v0, v8, 0x3

    .line 266
    .line 267
    and-int/lit8 v0, v0, 0x70

    .line 268
    .line 269
    shr-int/lit8 v1, v8, 0xc

    .line 270
    .line 271
    and-int/lit16 v1, v1, 0x380

    .line 272
    .line 273
    or-int/2addr v0, v1

    .line 274
    invoke-static {v4, v13, v14, v2, v0}, Lcom/anthropic/claude/chat/bottomsheet/q;->R(Ljava/util/List;Ld98/bg6;Lh34/g9;Lh9/m;I)Lb16/b9;

    .line 275
    .line 276
    .line 277
    move-result-object v10

    .line 278
    sget-object v0, Ld98/bw4;->B:Lh9/b7;

    .line 279
    .line 280
    invoke-virtual {v2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v16

    .line 284
    check-cast v16, Ld98/bw3;

    .line 285
    .line 286
    iget v1, v12, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewReplyFiles;->C:I

    .line 287
    .line 288
    const/4 v6, 0x0

    .line 289
    invoke-virtual {v13, v6, v6}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    .line 290
    .line 291
    .line 292
    move-result-object v19

    .line 293
    iget-object v3, v10, Lb16/b9;->CK:Ljava/lang/Object;

    .line 294
    .line 295
    check-cast v3, Lp69/g;

    .line 296
    .line 297
    if-nez p1, :cond_e

    .line 298
    .line 299
    const v0, 0x2e8b833d

    .line 300
    .line 301
    .line 302
    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v2, v6}, Lh9/bf;->Z(Z)V

    .line 306
    .line 307
    .line 308
    const/4 v5, 0x0

    .line 309
    goto :goto_4

    .line 310
    :cond_e
    const v0, 0x2e8b833e

    .line 311
    .line 312
    .line 313
    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v2, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    invoke-virtual {v2, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v5

    .line 324
    or-int/2addr v0, v5

    .line 325
    invoke-virtual {v2, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v5

    .line 329
    or-int/2addr v0, v5

    .line 330
    new-instance v5, Le0/cv;

    .line 331
    .line 332
    const/4 v7, 0x7

    .line 333
    invoke-direct {v5, v10, v11, v4, v7}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 334
    .line 335
    .line 336
    invoke-static {v2, v0, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v5

    .line 340
    check-cast v5, Lp69/g;

    .line 341
    .line 342
    invoke-virtual {v2, v6}, Lh9/bf;->Z(Z)V

    .line 343
    .line 344
    .line 345
    :goto_4
    iget-object v6, v10, Lb16/b9;->CG:Ljava/lang/Object;

    .line 346
    .line 347
    check-cast v6, Lp69/g;

    .line 348
    .line 349
    iget-boolean v7, v10, Lb16/b9;->CF:Z

    .line 350
    .line 351
    iget-object v4, v10, Lb16/b9;->CL:Ljava/lang/Object;

    .line 352
    .line 353
    check-cast v4, Lh0/jh;

    .line 354
    .line 355
    iget-object v10, v10, Lb16/b9;->CJ:Ljava/lang/Object;

    .line 356
    .line 357
    check-cast v10, Lp69/g;

    .line 358
    .line 359
    new-instance v11, Lc27/b0;

    .line 360
    .line 361
    move-object/from16 v14, p4

    .line 362
    .line 363
    move-object/from16 v15, p3

    .line 364
    .line 365
    move-object/from16 v17, p5

    .line 366
    .line 367
    const/16 v18, 0x9

    .line 368
    .line 369
    invoke-direct/range {v11 .. v18}, Lc27/b0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 370
    .line 371
    .line 372
    const v0, -0x2872f2a0

    .line 373
    .line 374
    .line 375
    invoke-static {v0, v11, v2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 376
    .line 377
    .line 378
    move-result-object v11

    .line 379
    shl-int/lit8 v13, v8, 0x3

    .line 380
    .line 381
    const v0, 0xe000

    .line 382
    .line 383
    .line 384
    and-int/2addr v13, v0

    .line 385
    move-object v0, v9

    .line 386
    move-object/from16 v2, v19

    .line 387
    .line 388
    move-object v8, v4

    .line 389
    move-object v4, v15

    .line 390
    move-object/from16 v12, p7

    .line 391
    .line 392
    const/4 v9, 0x0

    .line 393
    const/16 v14, 0x30

    .line 394
    .line 395
    const/16 v15, 0x200

    .line 396
    .line 397
    invoke-static/range {v0 .. v15}, Lh41/v;->C(Ljava/util/List;ILe81/h5;Lp69/g;Lp69/b;Lp69/g;Lp69/g;ZLh0/jh;Lj6/w;Lp69/g;Li9/d;Lh9/m;III)V

    .line 398
    .line 399
    .line 400
    goto :goto_5

    .line 401
    :cond_f
    invoke-virtual/range {p7 .. p7}, Lh9/bf;->C4()V

    .line 402
    .line 403
    .line 404
    :goto_5
    invoke-virtual/range {p7 .. p7}, Lh9/bf;->B5()Lh9/ct;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    if-eqz v0, :cond_10

    .line 409
    .line 410
    new-instance v20, Ld2/bb;

    .line 411
    .line 412
    move/from16 v22, p8

    .line 413
    .line 414
    const/16 v21, 0xd

    .line 415
    .line 416
    invoke-direct/range {v20 .. v29}, Ld2/bb;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    move-object/from16 v1, v20

    .line 420
    .line 421
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 422
    .line 423
    :cond_10
    return-void
.end method

.method public static final M(Ld98/bg6;Ljava/lang/String;Lp69/b;Li9/d;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x16e9e167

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
    invoke-static {p4, p1, p5, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p4, p2, p5, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p4, p3, p5, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    invoke-static {p4, v6}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const/4 v7, 0x4

    .line 32
    invoke-static {v6, v7}, Lg51/r;->D(II)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    new-instance v1, Le00/c5;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-direct {v1, p0, v2}, Le00/c5;-><init>(Ld98/bg6;B)V

    .line 40
    .line 41
    .line 42
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Lp69/g;

    .line 47
    .line 48
    const-class v0, Le00/cf;

    .line 49
    .line 50
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    move-object v4, p4

    .line 63
    const/4 v5, 0x4

    .line 64
    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Le00/cf;

    .line 69
    .line 70
    iget-object v5, v3, Le00/cf;->CG:Lp90/b0;

    .line 71
    .line 72
    invoke-static {p2, p4}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {p4, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    invoke-static {v6, v7}, Lg51/r;->D(II)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    or-int/2addr v0, v1

    .line 85
    invoke-virtual {p4, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    or-int/2addr v0, v1

    .line 90
    new-instance v1, Ld98/ch4;

    .line 91
    .line 92
    const/4 v2, 0x2

    .line 93
    invoke-direct {v1, v5, p0, v4, v2}, Ld98/ch4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 94
    .line 95
    .line 96
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Lp69/j;

    .line 101
    .line 102
    invoke-static {p4, v5, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    sget-object v1, Lh9/l;->B:Lh9/bs;

    .line 110
    .line 111
    if-ne v0, v1, :cond_0

    .line 112
    .line 113
    invoke-virtual {v5}, Lp90/cm;->S()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {p4, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_0
    check-cast v0, Ljava/lang/Boolean;

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_1

    .line 131
    .line 132
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    if-eqz v3, :cond_3

    .line 137
    .line 138
    new-instance v8, Le00/c6;

    .line 139
    .line 140
    move p4, p5

    .line 141
    const/4 p5, 0x0

    .line 142
    invoke-direct/range {v8 .. v14}, Le00/c6;-><init>(Ld98/bg6;Ljava/lang/String;Lp69/b;Li9/d;IB)V

    .line 143
    .line 144
    .line 145
    :goto_0
    iput-object v8, v3, Lh9/ct;->F:Lp69/j;

    .line 146
    .line 147
    return-void

    .line 148
    :cond_1
    iget-object v1, p0, Ld98/bg6;->B1:Ld98/ll;

    .line 149
    .line 150
    invoke-virtual {p4, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    new-instance v2, Ld54/j7;

    .line 155
    .line 156
    const/4 v4, 0x1

    .line 157
    invoke-direct {v2, v5, v4}, Ld54/j7;-><init>(Lp90/b0;B)V

    .line 158
    .line 159
    .line 160
    invoke-static {p4, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    check-cast v2, Lp69/b;

    .line 165
    .line 166
    iget-boolean v7, v3, Le00/cf;->CF:Z

    .line 167
    .line 168
    new-instance v0, Ld48/c;

    .line 169
    .line 170
    move-object v3, p1

    .line 171
    move-object v4, p3

    .line 172
    const/16 v6, 0x10

    .line 173
    .line 174
    invoke-direct/range {v0 .. v6}, Ld48/c;-><init>(Ljava/lang/Object;Lp69/b;Ljava/lang/Object;Lp51/d;Ljava/lang/Object;B)V

    .line 175
    .line 176
    .line 177
    const v1, -0x75160726

    .line 178
    .line 179
    .line 180
    invoke-static {v1, v0, p4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    const/16 v1, 0x30

    .line 185
    .line 186
    invoke-static {v7, v0, p4, v1}, Ld72/p1;->V(ZLi9/d;Lh9/m;I)V

    .line 187
    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_2
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 191
    .line 192
    .line 193
    :goto_1
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    if-eqz v3, :cond_3

    .line 198
    .line 199
    new-instance v8, Le00/c6;

    .line 200
    .line 201
    move p4, p5

    .line 202
    const/4 p5, 0x1

    .line 203
    invoke-direct/range {v8 .. v14}, Le00/c6;-><init>(Ld98/bg6;Ljava/lang/String;Lp69/b;Li9/d;IB)V

    .line 204
    .line 205
    .line 206
    goto :goto_0

    .line 207
    :cond_3
    return-void
.end method

.method public static final N(Ld98/br7;Ld73/h;Lh35/bl;Ld98/bg6;Lh35/c2;Lh35/c2;Lp69/b;Lh9/m;I)V
    .locals 33

    move-object/from16 v7, p7

    check-cast v7, Lh9/bf;

    const v0, 0x6f388a60

    invoke-virtual {v7, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p8

    move-object/from16 v6, p0

    invoke-static {v7, v6, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p1

    invoke-static {v7, v5, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v7, v1, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v8, p3

    invoke-static {v7, v8, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v7, v1, v3, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v7, v1, v3, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v7, v1, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v7, v3}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_5

    const/4 v0, 0x4

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v7}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    sget-object v4, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_0

    if-ne v9, v4, :cond_1

    :cond_0
    invoke-virtual/range {p0 .. p1}, Ld98/br7;->B38(Ld73/h;)Lk26/bb;

    move-result-object v9

    invoke-virtual {v7, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v9, Lk26/bb;

    invoke-virtual {v7, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v7}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_2

    if-ne v11, v4, :cond_3

    :cond_2
    invoke-static {v8, v9}, Ld98/dm;->F(Ld98/bg6;Lk26/bb;)Lh34/w;

    move-result-object v11

    invoke-virtual {v7, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v11, Lh34/w;

    iget-object v0, v8, Ld98/bg6;->M:Ld98/j3;

    invoke-virtual {v0}, Ld98/j3;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, v6, Ld98/br7;->H:Ljava/lang/String;

    invoke-virtual {v8, v0, v1}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    move-result-object v10

    new-instance v0, Ld98/cj1;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, Ld98/cj1;-><init>(B)V

    const/4 v2, 0x0

    invoke-static {v7, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lp69/b;

    iget-object v0, v8, Ld98/bg6;->G:Ld98/bg5;

    invoke-virtual {v0, v9}, Ld98/bg5;->B(Lk26/bb;)Ljava/lang/String;

    move-result-object v15

    new-instance v17, Lh36/c5;

    shr-int/lit8 v0, v3, 0x9

    and-int/lit8 v0, v0, 0xe

    and-int/lit8 v1, v3, 0x70

    or-int/2addr v0, v1

    invoke-static {v8, v5, v7, v0}, Ld74/bm;->CN(Ld98/bg6;Ld73/h;Lh9/m;I)Lh36/bz;

    move-result-object v0

    move-object/from16 v1, v17

    invoke-direct {v1, v0}, Lh36/c5;-><init>(Lh36/bz;)V

    sget-object v0, Lh34/w;->CH:Lh34/w;

    if-ne v11, v0, :cond_4

    const v0, -0x1b425c03

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v7, v2}, Lh9/bf;->Z(Z)V

    const/16 v22, 0x0

    goto :goto_0

    :cond_4
    const v0, -0x7cc011e5

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v3, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit8 v0, v0, 0x30

    sget-object v1, Lc70/ph;->K7:Lc70/ph;

    invoke-static {v5, v1, v7, v0}, Lcom/anthropic/claude/chat/bottomsheet/q;->X(Ld73/h;Lc70/ph;Lh9/m;I)Lg92/t;

    move-result-object v22

    invoke-virtual {v7, v2}, Lh9/bf;->Z(Z)V

    :goto_0
    shl-int/lit8 v0, v3, 0xf

    const/high16 v1, 0x1c00000

    and-int/2addr v1, v0

    or-int/lit16 v1, v1, 0xc00

    const/high16 v2, 0x70000000

    and-int/2addr v0, v2

    or-int v27, v1, v0

    shr-int/lit8 v0, v3, 0xf

    and-int/lit8 v28, v0, 0x7e

    move-object/from16 v16, p2

    move-object/from16 v18, p4

    move-object/from16 v19, p5

    move-object/from16 v20, p6

    move-object/from16 v26, v7

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const v29, 0x1d030

    invoke-static/range {v9 .. v29}, Lh36/b;->L(Lk26/bb;Le81/h5;Lh34/w;Lp69/b;Lj6/w;ZLjava/lang/String;Lh35/bp;Lh36/c7;Lh35/c2;Lh35/c2;Lp69/b;Lp69/k;Lg92/t;Lg92/t;Lp69/g;ZLh9/m;III)V

    goto :goto_1

    :cond_5
    invoke-virtual {v7}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v7}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v30, Ld2/bb;

    move/from16 v32, p8

    const/16 v31, 0xe

    invoke-direct/range {v30 .. v39}, Ld2/bb;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v30

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_6
    return-void
.end method

.method public static final P(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;Lg92/t;Ld98/bg6;)Lh35/ct;
    .locals 13

    iget-object v6, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->B:Lc84/cc;

    iget-object v7, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->C:Ljava/lang/String;

    iget-object v8, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->F:Ljava/lang/String;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    invoke-static {v0}, Ld72/nx;->C2(Le00/df;)Lp51/k;

    move-result-object v0

    const/4 v9, 0x0

    if-eqz v0, :cond_0

    const/4 v9, 0x1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    instance-of v1, v0, Le00/dd;

    if-eqz v1, :cond_1

    check-cast v0, Le00/dd;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xe

    if-eqz v0, :cond_2

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->B:Lc84/cc;

    iget-object v0, v0, Le00/dd;->B:Ld73/b5;

    iget-object v0, v0, Ld73/b5;->C:Ljava/lang/String;

    invoke-static {v0}, Lg25/b3;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0, v2}, Lh35/b7;->B9(Lc84/cc;Ljava/lang/String;Ljava/lang/Long;)Lc84/cc;

    move-result-object v11

    if-nez v11, :cond_3

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    invoke-static {v0}, Lcom/anthropic/claude/chat/bottomsheet/bp;->D(Le00/df;)Ld73/h;

    move-result-object v10

    const/4 v11, 0x0

    if-eqz v10, :cond_3

    new-instance v0, Lc84/cc;

    iget-object v1, p2, Ld98/bg6;->B:Lc09/b6;

    iget-object v1, v1, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v1, Lg66/bg;

    iget-object v1, v1, Lg66/bg;->F:Ljava/lang/String;

    invoke-interface {v10, v1}, Ld73/h;->HP(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct/range {v0 .. v5}, Lc84/cc;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;I)V

    invoke-interface {v10}, Ld73/h;->getFileName()Ljava/lang/String;

    move-result-object v1

    iget-object v10, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->G:Ljava/lang/Long;

    invoke-static {v0, v1, v10}, Lh35/b7;->B9(Lc84/cc;Ljava/lang/String;Ljava/lang/Long;)Lc84/cc;

    move-result-object v11

    :cond_3
    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    invoke-static {p0}, Lcom/anthropic/claude/chat/bottomsheet/bp;->D(Le00/df;)Ld73/h;

    move-result-object v10

    const/4 v0, 0x0

    if-eqz v10, :cond_5

    iget-object v1, p2, Ld98/bg6;->B:Lc09/b6;

    iget-object v1, v1, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v1, Lg66/bg;

    iget-object v1, v1, Lg66/bg;->F:Ljava/lang/String;

    sget v12, Ld98/bb9;->C:I

    instance-of v12, v10, Ld73/b4;

    if-nez v12, :cond_4

    sget-object v12, Ld03/b7;->B:Lp51/p;

    invoke-interface {v10, v1}, Ld73/h;->HP(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ld03/b7;->F(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v12, "organizations/{organization}/files/{file}/contents"

    invoke-static {v1, v12}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    const/4 v10, 0x0

    :cond_4
    if-eqz v10, :cond_5

    new-instance v0, Lc84/cc;

    iget-object p2, p2, Ld98/bg6;->B:Lc09/b6;

    iget-object v1, p2, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v1, Lg66/bg;

    iget-object v1, v1, Lg66/bg;->F:Ljava/lang/String;

    invoke-interface {v10, v1}, Ld73/h;->HP(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct/range {v0 .. v5}, Lc84/cc;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;I)V

    :cond_5
    new-instance v5, Lh35/ct;

    move-object v10, p1

    move-object v12, v0

    const/16 p0, 0x20

    invoke-direct/range {v5 .. v13}, Lh35/ct;-><init>(Lc84/cc;Ljava/lang/String;Ljava/lang/String;ZLg92/t;Lc84/cc;Lc84/cc;I)V

    return-object v5
.end method

.method public static final Q(Ld98/bg6;Lh34/g9;Lh0/jh;Lh9/m;I)Le00/ch;
    .locals 6

    check-cast p3, Lh9/bf;

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    sget-object v3, Lh9/l;->B:Lh9/bs;

    if-ne v1, v3, :cond_0

    invoke-static {p3}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v1

    invoke-virtual {p3, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v1, Lp90/b8;

    and-int/lit8 v0, p4, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v2, 0x4

    if-le v0, v2, :cond_1

    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    and-int/lit8 v0, p4, 0x6

    const/4 v4, 0x0

    if-ne v0, v2, :cond_3

    :cond_2
    const/4 v4, 0x1

    :cond_3
    and-int/lit8 v0, p4, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/16 v5, 0x20

    if-le v0, v5, :cond_4

    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    and-int/lit8 v0, p4, 0x30

    const/4 v2, 0x0

    if-ne v0, v5, :cond_6

    :cond_5
    const/4 v2, 0x1

    :cond_6
    or-int/2addr v4, v2

    and-int/lit16 v0, p4, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/16 v5, 0x100

    if-le v0, v5, :cond_7

    invoke-virtual {p3, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    :cond_7
    and-int/lit16 v0, p4, 0x180

    const/4 v2, 0x0

    if-ne v0, v5, :cond_9

    :cond_8
    const/4 v2, 0x1

    :cond_9
    or-int/2addr v2, v4

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v2, :cond_a

    if-ne v0, v3, :cond_b

    :cond_a
    new-instance v0, Le00/ch;

    new-instance v3, Le00/c2;

    const/4 v2, 0x1

    invoke-direct {v3, p0, v2}, Le00/c2;-><init>(Ld98/bg6;B)V

    new-instance v4, Le00/c2;

    const/4 v2, 0x2

    invoke-direct {v4, p0, v2}, Le00/c2;-><init>(Ld98/bg6;B)V

    move-object v2, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Le00/ch;-><init>(Lp90/b8;Lh34/g9;Le00/c2;Le00/c2;Lh0/jh;)V

    invoke-virtual {p3, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v0, Le00/ch;

    return-object v0
.end method

.method public static final R(Ljava/util/List;Ld98/bg6;Lh34/g9;Lh9/m;I)Lb16/b9;
    .locals 27

    move-object/from16 v8, p3

    and-int/lit8 v0, p4, 0xe

    xor-int/lit8 v25, v0, 0x6

    move/from16 v6, v25

    move-object/from16 v12, p0

    const/4 v10, 0x4

    if-le v6, v10, :cond_0

    move-object v0, v8

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p4, 0x6

    const/4 v1, 0x0

    if-ne v0, v10, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    check-cast v8, Lh9/bf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    sget-object v9, Lh9/l;->B:Lh9/bs;

    move-object/from16 v11, p1

    if-nez v1, :cond_3

    if-ne v13, v9, :cond_9

    :cond_3
    new-instance v13, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v12, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v13, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;

    iget-object v1, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    invoke-static {v1}, Lcom/anthropic/claude/chat/bottomsheet/bp;->D(Le00/df;)Ld73/h;

    move-result-object v1

    if-eqz v1, :cond_4

    iget-object v0, v11, Ld98/bg6;->B:Lc09/b6;

    iget-object v0, v0, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v0, Lg66/bg;

    iget-object v0, v0, Lg66/bg;->F:Ljava/lang/String;

    invoke-interface {v1, v0}, Ld73/h;->HP(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_2

    :cond_4
    iget-object v0, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->B:Lc84/cc;

    iget-object v3, v0, Lc84/cc;->B:Ljava/lang/String;

    const-string v0, "/"

    const/4 v2, 0x0

    invoke-static {v3, v0, v2}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    const-string v0, "//"

    invoke-static {v3, v0, v2}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    const/4 v4, 0x0

    if-nez v0, :cond_6

    :goto_1
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v0

    if-ge v4, v0, :cond_5

    invoke-virtual {v3, v4}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x5c

    if-eq v0, v1, :cond_6

    invoke-static {v0}, Ljava/lang/Character;->isISOControl(C)Z

    move-result v0

    if-nez v0, :cond_6

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_5
    invoke-static {v3}, Lk26/b8;->B(Ljava/lang/String;)V

    goto :goto_2

    :cond_6
    const/4 v3, 0x0

    :goto_2
    const/4 v0, 0x0

    if-eqz v3, :cond_7

    new-instance v0, Lk26/b8;

    invoke-direct {v0, v3}, Lk26/b8;-><init>(Ljava/lang/String;)V

    :cond_7
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_8
    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v13, Ljava/util/List;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_a

    invoke-static {v8}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v14

    :cond_a
    check-cast v14, Lh0/jh;

    shr-int/lit8 v0, p4, 0x3

    and-int/lit8 v26, v0, 0xe

    move/from16 v1, v26

    or-int/lit16 v1, v1, 0x180

    and-int/lit8 v0, v0, 0x70

    or-int/2addr v0, v1

    move-object/from16 v1, p2

    invoke-static {v11, v1, v14, v8, v0}, Lcom/anthropic/claude/chat/bottomsheet/q;->Q(Ld98/bg6;Lh34/g9;Lh0/jh;Lh9/m;I)Le00/ch;

    move-result-object v4

    and-int/lit8 v0, p4, 0x70

    xor-int/lit8 v5, v0, 0x30

    const/16 v7, 0x20

    if-le v5, v7, :cond_b

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    :cond_b
    and-int/lit8 v0, p4, 0x30

    const/4 v1, 0x0

    if-ne v0, v7, :cond_d

    :cond_c
    const/4 v1, 0x1

    :cond_d
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_e

    if-ne v3, v9, :cond_f

    :cond_e
    new-instance v3, Ld98/zr;

    const/16 v0, 0x17

    invoke-direct {v3, v11, v14, v0}, Ld98/zr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_f
    check-cast v3, Lp69/g;

    invoke-static {v11, v14, v3, v8}, Lh9/j;->H(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-static {v8}, Lh35/b7;->BN(Lh9/m;)Lh35/d5;

    move-result-object v15

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_10

    if-ne v3, v9, :cond_11

    :cond_10
    new-instance v3, Lc72/c9;

    const/16 v0, 0x10

    const/4 v1, 0x0

    invoke-direct {v3, v15, v14, v1, v0}, Lc72/c9;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11
    check-cast v3, Lp69/j;

    invoke-static {v15, v14, v3, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    if-le v6, v10, :cond_12

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    :cond_12
    and-int/lit8 v0, p4, 0x6

    const/4 v1, 0x0

    if-ne v0, v10, :cond_14

    :cond_13
    const/4 v1, 0x1

    :cond_14
    or-int/2addr v3, v1

    if-le v5, v7, :cond_15

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16

    :cond_15
    and-int/lit8 v0, p4, 0x30

    const/4 v1, 0x0

    if-ne v0, v7, :cond_17

    :cond_16
    const/4 v1, 0x1

    :cond_17
    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v1, :cond_18

    if-ne v10, v9, :cond_1f

    :cond_18
    new-instance v10, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v12, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v24

    :goto_3
    invoke-interface/range {v24 .. v24}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1e

    invoke-interface/range {v24 .. v24}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;

    iget-object v2, v11, Ld98/bg6;->D:Le64/w;

    iget-object v3, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    new-instance v16, Ld98/zk;

    const-string v20, ""

    const-string v21, "1ac82f1f332e"

    move-object/from16 v18, v15

    const/16 v17, 0x1

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x10

    invoke-direct/range {v16 .. v23}, Ld98/zk;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v3}, Ld72/nx;->C2(Le00/df;)Lp51/k;

    move-result-object v0

    if-nez v0, :cond_1a

    :cond_19
    const/4 v0, 0x0

    goto :goto_5

    :cond_1a
    iget-object v6, v0, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v6, Ld73/h;

    iget-object v0, v0, Lp51/k;->CG:Ljava/lang/Object;

    move-object/from16 v17, v0

    check-cast v17, Lc70/pk;

    if-eqz v3, :cond_1c

    instance-of v0, v3, Le00/db;

    if-nez v0, :cond_1b

    instance-of v0, v3, Le00/dc;

    if-eqz v0, :cond_1c

    :cond_1b
    instance-of v0, v6, Ld73/b5;

    goto :goto_4

    :cond_1c
    const/4 v0, 0x0

    :goto_4
    invoke-virtual {v2}, Le64/w;->N()Z

    move-result v3

    if-nez v3, :cond_1d

    if-nez v0, :cond_19

    :cond_1d
    new-instance v0, Le00/lq;

    move-object/from16 v1, v17

    move-object/from16 v3, v16

    invoke-direct {v0, v2, v6, v1, v3}, Le00/lq;-><init>(Le64/w;Ld73/h;Lc70/pk;Lp69/g;)V

    :goto_5
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_1e
    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1f
    check-cast v10, Ljava/util/List;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_20

    if-ne v3, v9, :cond_21

    :cond_20
    new-instance v3, Ld52/c6;

    const/16 v0, 0x9

    invoke-direct {v3, v10, v0}, Ld52/c6;-><init>(Ljava/util/List;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_21
    check-cast v3, Lp69/b;

    move/from16 v0, v26

    invoke-static {v11, v10, v3, v8, v0}, Ld74/bm;->B3(Ld98/bg6;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    if-eqz v13, :cond_22

    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_25

    :cond_22
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_23
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_25

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk26/b8;

    const/4 v1, 0x0

    if-eqz v0, :cond_24

    iget-object v1, v0, Lk26/b8;->B:Ljava/lang/String;

    :cond_24
    move-object v3, v4

    if-eqz v1, :cond_23

    goto :goto_6

    :cond_25
    const/4 v3, 0x0

    :goto_6
    if-nez v3, :cond_26

    const v0, 0xc306c56

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x0

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    const/4 v1, 0x0

    goto :goto_7

    :cond_26
    const v0, 0xc306c57

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v6, v0

    move/from16 v0, v25

    const/4 v2, 0x4

    if-le v0, v2, :cond_27

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_28

    :cond_27
    and-int/lit8 v0, p4, 0x6

    const/4 v1, 0x0

    if-ne v0, v2, :cond_29

    :cond_28
    const/4 v1, 0x1

    :cond_29
    or-int/2addr v6, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-nez v6, :cond_2a

    if-ne v1, v9, :cond_2b

    :cond_2a
    new-instance v1, Le0/cv;

    const/4 v0, 0x6

    invoke-direct {v1, v13, v3, v12, v0}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2b
    check-cast v1, Lp69/g;

    const/4 v0, 0x0

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    :goto_7
    iget-object v0, v4, Le00/ch;->H:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_2c

    if-ne v3, v9, :cond_2d

    :cond_2c
    new-instance v3, Ld98/df5;

    const/16 v0, 0xd

    invoke-direct {v3, v4, v15, v0}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2d
    check-cast v3, Lp69/b;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_2e

    if-ne v4, v9, :cond_2f

    :cond_2e
    new-instance v4, Ld06/v;

    const/4 v0, 0x5

    invoke-direct {v4, v10, v0}, Ld06/v;-><init>(Ljava/util/List;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2f
    check-cast v4, Lp69/g;

    if-le v5, v7, :cond_30

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_31

    :cond_30
    and-int/lit8 v0, p4, 0x30

    const/4 v5, 0x0

    if-ne v0, v7, :cond_32

    :cond_31
    const/4 v5, 0x1

    :cond_32
    move/from16 v0, v25

    const/4 v10, 0x4

    if-le v0, v10, :cond_33

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_34

    :cond_33
    and-int/lit8 v0, p4, 0x6

    const/4 v6, 0x0

    if-ne v0, v10, :cond_35

    :cond_34
    const/4 v6, 0x1

    :cond_35
    or-int/2addr v6, v5

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v6, :cond_36

    if-ne v5, v9, :cond_37

    :cond_36
    new-instance v5, Ld98/zr;

    const/16 v0, 0x18

    invoke-direct {v5, v11, v12, v0}, Ld98/zr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_37
    check-cast v5, Lp69/g;

    new-instance v0, Lb16/b9;

    move-object v6, v14

    invoke-direct/range {v0 .. v6}, Lb16/b9;-><init>(Lp69/g;ZLp69/b;Lp69/g;Lp69/g;Lh0/jh;)V

    return-object v0
.end method

.method public static final S(Ljava/util/List;Lh9/m;)Ljava/util/LinkedHashMap;
    .locals 10

    check-cast p1, Lh9/bf;

    const v0, -0x58f7f49

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    new-instance v5, Ljava/util/LinkedHashMap;

    const/16 v0, 0xa

    invoke-static {p0, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, Lp52/bl;->B7(I)I

    move-result v0

    const/16 v1, 0x10

    if-ge v0, v1, :cond_0

    move v0, v1

    :cond_0
    invoke-direct {v5, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v9, 0x0

    if-eqz v0, :cond_a

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v6, v7

    check-cast v6, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;

    iget-object v4, v6, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    const/4 v3, 0x0

    if-nez v4, :cond_1

    const v0, 0x6037f24b

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p1, v9}, Lh9/bf;->Z(Z)V

    goto/16 :goto_5

    :cond_1
    instance-of v0, v4, Le00/db;

    sget-object v8, Lh9/l;->B:Lh9/bs;

    const/4 v1, 0x2

    if-eqz v0, :cond_5

    const v0, 0x60324da6

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    iget-object v4, v6, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->F:Ljava/lang/String;

    if-nez v4, :cond_2

    const v0, 0x60324da5

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    :goto_1
    invoke-virtual {p1, v9}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_2
    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    new-instance v6, Lk32/cp;

    invoke-direct {v6, v4}, Lk32/cp;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_3

    if-ne v3, v8, :cond_4

    :cond_3
    new-instance v3, Ld98/lg;

    const/16 v0, 0x12

    invoke-direct {v3, v4, v0}, Ld98/lg;-><init>(Ljava/lang/String;B)V

    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v3, Lp69/g;

    invoke-static {v6, v9, v3, p1, v1}, Ld98/dh;->B(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;I)Lg92/t;

    move-result-object v3

    goto :goto_1

    :goto_2
    invoke-virtual {p1, v9}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_5
    instance-of v0, v4, Le00/dd;

    if-eqz v0, :cond_6

    const v0, -0x78c48009

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    check-cast v4, Le00/dd;

    iget-object v0, v4, Le00/dd;->B:Ld73/b5;

    sget-object v1, Lc70/ph;->KP:Lc70/ph;

    const/16 v2, 0x30

    invoke-static {v0, v1, p1, v2}, Lcom/anthropic/claude/chat/bottomsheet/q;->X(Ld73/h;Lc70/ph;Lh9/m;I)Lg92/t;

    move-result-object v3

    invoke-virtual {p1, v9}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_6
    const v0, 0x60366598

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    iget-object v4, v6, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->F:Ljava/lang/String;

    if-nez v4, :cond_7

    const v0, 0x60366597

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    :goto_3
    invoke-virtual {p1, v9}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_7
    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    new-instance v6, Lk32/cp;

    invoke-direct {v6, v4}, Lk32/cp;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_8

    if-ne v3, v8, :cond_9

    :cond_8
    new-instance v3, Ld98/lg;

    const/16 v0, 0x13

    invoke-direct {v3, v4, v0}, Ld98/lg;-><init>(Ljava/lang/String;B)V

    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v3, Lp69/g;

    invoke-static {v6, v9, v3, p1, v1}, Ld98/dh;->B(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;I)Lg92/t;

    move-result-object v3

    goto :goto_3

    :goto_4
    invoke-virtual {p1, v9}, Lh9/bf;->Z(Z)V

    :goto_5
    invoke-interface {v5, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    :cond_a
    invoke-virtual {p1, v9}, Lh9/bf;->Z(Z)V

    return-object v5
.end method

.method public static final T(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;Ld98/bg6;Lh9/m;I)Lj81/bf;
    .locals 10

    .line 1
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v5

    .line 5
    and-int/lit8 v0, p3, 0x70

    .line 6
    .line 7
    xor-int/lit8 v3, v0, 0x30

    .line 8
    .line 9
    const/16 v8, 0x20

    .line 10
    .line 11
    if-le v3, v8, :cond_0

    .line 12
    .line 13
    move-object v0, p2

    .line 14
    check-cast v0, Lh9/bf;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    :cond_0
    and-int/lit8 v0, p3, 0x30

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    if-ne v0, v8, :cond_2

    .line 26
    .line 27
    :cond_1
    const/4 v6, 0x1

    .line 28
    :cond_2
    and-int/lit8 v0, p3, 0xe

    .line 29
    .line 30
    xor-int/lit8 v4, v0, 0x6

    .line 31
    .line 32
    const/4 v9, 0x4

    .line 33
    if-le v4, v9, :cond_3

    .line 34
    .line 35
    move-object v0, p2

    .line 36
    check-cast v0, Lh9/bf;

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_4

    .line 43
    .line 44
    :cond_3
    and-int/lit8 v0, p3, 0x6

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    if-ne v0, v9, :cond_5

    .line 48
    .line 49
    :cond_4
    const/4 v1, 0x1

    .line 50
    :cond_5
    or-int/2addr v1, v6

    .line 51
    new-instance v0, Ld72/n3;

    .line 52
    .line 53
    const/16 v2, 0x1c

    .line 54
    .line 55
    invoke-direct {v0, p1, p0, v2}, Ld72/n3;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 56
    .line 57
    .line 58
    invoke-static {p2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lp69/j;

    .line 63
    .line 64
    invoke-static {v5, v0, p2}, Lh35/b7;->BM([Ljava/lang/Object;Lp69/j;Lh9/m;)Lh35/c2;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    invoke-static {p2}, Lh35/b7;->BN(Lh9/m;)Lh35/d5;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast p2, Lh9/bf;

    .line 73
    .line 74
    invoke-virtual {p2, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-le v4, v9, :cond_6

    .line 79
    .line 80
    invoke-virtual {p2, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_7

    .line 85
    .line 86
    :cond_6
    and-int/lit8 v0, p3, 0x6

    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    if-ne v0, v9, :cond_8

    .line 90
    .line 91
    :cond_7
    const/4 v1, 0x1

    .line 92
    :cond_8
    or-int/2addr v5, v1

    .line 93
    const/4 v1, 0x1

    .line 94
    if-le v3, v8, :cond_9

    .line 95
    .line 96
    invoke-virtual {p2, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_a

    .line 101
    .line 102
    :cond_9
    and-int/lit8 v0, p3, 0x30

    .line 103
    .line 104
    if-eq v0, v8, :cond_a

    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    :cond_a
    or-int/2addr v1, v5

    .line 108
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    if-nez v1, :cond_b

    .line 113
    .line 114
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 115
    .line 116
    if-ne v3, v0, :cond_c

    .line 117
    .line 118
    :cond_b
    iget-object p1, p1, Ld98/bg6;->D:Le64/w;

    .line 119
    .line 120
    iget-object v8, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;->B:Ld73/h;

    .line 121
    .line 122
    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewMedia;->C:Lc70/pk;

    .line 123
    .line 124
    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/p;

    .line 125
    .line 126
    const-string v5, "1ac82f1f332e"

    .line 127
    .line 128
    const-string v4, ""

    .line 129
    .line 130
    const/4 v1, 0x1

    .line 131
    const/4 v3, 0x0

    .line 132
    const/4 v6, 0x0

    .line 133
    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 134
    .line 135
    .line 136
    new-instance v3, Le00/lq;

    .line 137
    .line 138
    invoke-direct {v3, p1, v8, p0, v0}, Le00/lq;-><init>(Le64/w;Ld73/h;Lc70/pk;Lp69/g;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_c
    check-cast v3, Le00/lq;

    .line 145
    .line 146
    new-instance v0, Lj81/bf;

    .line 147
    .line 148
    const/16 v1, 0x18

    .line 149
    .line 150
    invoke-direct {v0, v7, v3, v1}, Lj81/bf;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 151
    .line 152
    .line 153
    return-object v0
.end method

.method public static final V(Le00/cg;Ld98/bg6;Lh9/m;I)Lj81/bf;
    .locals 10

    .line 1
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v5

    .line 5
    and-int/lit8 v0, p3, 0x70

    .line 6
    .line 7
    xor-int/lit8 v3, v0, 0x30

    .line 8
    .line 9
    const/16 v7, 0x20

    .line 10
    .line 11
    if-le v3, v7, :cond_0

    .line 12
    .line 13
    move-object v0, p2

    .line 14
    check-cast v0, Lh9/bf;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    :cond_0
    and-int/lit8 v0, p3, 0x30

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    if-ne v0, v7, :cond_2

    .line 26
    .line 27
    :cond_1
    const/4 v6, 0x1

    .line 28
    :cond_2
    and-int/lit8 v0, p3, 0xe

    .line 29
    .line 30
    xor-int/lit8 v4, v0, 0x6

    .line 31
    .line 32
    const/4 v9, 0x4

    .line 33
    if-le v4, v9, :cond_3

    .line 34
    .line 35
    move-object v0, p2

    .line 36
    check-cast v0, Lh9/bf;

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_4

    .line 43
    .line 44
    :cond_3
    and-int/lit8 v0, p3, 0x6

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    if-ne v0, v9, :cond_5

    .line 48
    .line 49
    :cond_4
    const/4 v1, 0x1

    .line 50
    :cond_5
    or-int/2addr v1, v6

    .line 51
    new-instance v0, Ld72/n3;

    .line 52
    .line 53
    const/16 v2, 0x1d

    .line 54
    .line 55
    invoke-direct {v0, p1, p0, v2}, Ld72/n3;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 56
    .line 57
    .line 58
    invoke-static {p2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lp69/j;

    .line 63
    .line 64
    invoke-static {v5, v0, p2}, Lh35/b7;->BM([Ljava/lang/Object;Lp69/j;Lh9/m;)Lh35/c2;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    invoke-static {p2}, Lh35/b7;->BN(Lh9/m;)Lh35/d5;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast p2, Lh9/bf;

    .line 73
    .line 74
    invoke-virtual {p2, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-le v4, v9, :cond_6

    .line 79
    .line 80
    invoke-virtual {p2, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_7

    .line 85
    .line 86
    :cond_6
    and-int/lit8 v0, p3, 0x6

    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    if-ne v0, v9, :cond_8

    .line 90
    .line 91
    :cond_7
    const/4 v1, 0x1

    .line 92
    :cond_8
    or-int/2addr v5, v1

    .line 93
    const/4 v1, 0x1

    .line 94
    if-le v3, v7, :cond_9

    .line 95
    .line 96
    invoke-virtual {p2, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_a

    .line 101
    .line 102
    :cond_9
    and-int/lit8 v0, p3, 0x30

    .line 103
    .line 104
    if-eq v0, v7, :cond_a

    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    :cond_a
    or-int/2addr v1, v5

    .line 108
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    if-nez v1, :cond_b

    .line 113
    .line 114
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 115
    .line 116
    if-ne v3, v0, :cond_c

    .line 117
    .line 118
    :cond_b
    iget-object p1, p1, Ld98/bg6;->D:Le64/w;

    .line 119
    .line 120
    iget-object p0, p0, Le00/cg;->C:Ld73/h;

    .line 121
    .line 122
    new-instance v0, Ld98/zk;

    .line 123
    .line 124
    const-string v4, ""

    .line 125
    .line 126
    const-string v5, "1ac82f1f332e"

    .line 127
    .line 128
    const/4 v1, 0x1

    .line 129
    const/4 v3, 0x0

    .line 130
    const/4 v6, 0x0

    .line 131
    const/16 v7, 0x11

    .line 132
    .line 133
    invoke-direct/range {v0 .. v7}, Ld98/zk;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 134
    .line 135
    .line 136
    invoke-static {p0}, Ld72/ns;->BQ(Ld73/h;)Lc70/pk;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    new-instance v3, Le00/lq;

    .line 141
    .line 142
    invoke-direct {v3, p1, p0, v1, v0}, Le00/lq;-><init>(Le64/w;Ld73/h;Lc70/pk;Lp69/g;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_c
    check-cast v3, Le00/lq;

    .line 149
    .line 150
    new-instance v0, Lj81/bf;

    .line 151
    .line 152
    const/16 v1, 0x18

    .line 153
    .line 154
    invoke-direct {v0, v8, v3, v1}, Lj81/bf;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 155
    .line 156
    .line 157
    return-object v0
.end method

.method public static final W(Ljava/lang/String;Lh9/m;)Lg92/t;
    .locals 4

    new-instance v3, Lk32/cp;

    invoke-direct {v3, p0}, Lk32/cp;-><init>(Ljava/lang/String;)V

    move-object v0, p1

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/lg;

    const/16 v2, 0x11

    invoke-direct {v1, p0, v2}, Ld98/lg;-><init>(Ljava/lang/String;B)V

    invoke-static {p1, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v3, v1, v0, p1, v2}, Ld98/dh;->B(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;I)Lg92/t;

    move-result-object v0

    return-object v0
.end method

.method public static final X(Ld73/h;Lc70/ph;Lh9/m;I)Lg92/t;
    .locals 5

    and-int/lit8 v0, p3, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x4

    if-le v0, v1, :cond_0

    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p3, 0x6

    const/4 v3, 0x0

    if-ne v0, v1, :cond_2

    :cond_1
    const/4 v3, 0x1

    :cond_2
    and-int/lit8 v0, p3, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v2, 0x1

    const/16 v4, 0x20

    if-le v0, v4, :cond_3

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    move-object v1, p2

    check-cast v1, Lh9/bf;

    invoke-virtual {v1, v0}, Lh9/bf;->J(I)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    and-int/lit8 v0, p3, 0x30

    if-eq v0, v4, :cond_4

    const/4 v2, 0x0

    :cond_4
    or-int/2addr v2, v3

    new-instance v0, Ld98/zr;

    const/16 v1, 0x16

    invoke-direct {v0, p0, p1, v1}, Ld98/zr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p2, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    const/4 v1, 0x0

    invoke-static {p0, p1, v0, p2, v1}, Ld98/dh;->B(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;I)Lg92/t;

    move-result-object v0

    return-object v0
.end method
