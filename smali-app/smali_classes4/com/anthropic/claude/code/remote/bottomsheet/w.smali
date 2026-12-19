.class public abstract Lcom/anthropic/claude/code/remote/bottomsheet/w;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lf19/dj;ZLp69/g;Lp69/b;Lh9/m;I)V
    .locals 32

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, -0x5a503760

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move-object/from16 v9, p0

    invoke-static {v8, v9, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v14, p2

    invoke-static {v8, v14, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v19

    move/from16 v0, v19

    invoke-static {v8, v0}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {v8}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    move-result-object v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    sget-object v11, Lh9/l;->B:Lh9/bs;

    if-ne v12, v11, :cond_0

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v12

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v12, Lp90/b8;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    const/4 v3, 0x0

    const/4 v6, 0x0

    if-ne v10, v11, :cond_1

    new-instance v10, Lf33/pc;

    const-class v0, Lc68/b1;

    invoke-virtual {v4, v0, v3}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lc68/b1;

    new-instance v0, Lf16/dd1;

    const-class v1, Lf33/dg7;

    invoke-virtual {v4, v1, v3}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf33/dg7;

    const-string v4, ""

    const-string v5, "cd4325daaa6c"

    const/4 v1, 0x2

    const/16 v7, 0xe

    invoke-direct/range {v0 .. v7}, Lf16/dd1;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v1, Le46/l;

    const/16 v2, 0x1d

    invoke-direct {v1, v14, v2}, Le46/l;-><init>(Lp69/g;B)V

    invoke-direct {v10, v12, v13, v0, v1}, Lf33/pc;-><init>(Lp90/b8;Lc68/b1;Lp69/j;Lp69/g;)V

    iget-object v0, v9, Lf19/dj;->B:Ljava/util/List;

    iget v1, v9, Lf19/dj;->C:I

    iget-object v2, v9, Lf19/dj;->D:Ljava/lang/String;

    invoke-virtual {v10, v2, v0, v1}, Lf33/pc;->G(Ljava/lang/String;Ljava/util/List;I)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v10, Lf33/pc;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v11, :cond_3

    iget-object v0, v9, Lf19/dj;->B:Ljava/util/List;

    new-instance v4, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/x8;

    iget-object v1, v9, Lf19/dj;->D:Ljava/lang/String;

    iget-object v0, v0, Lj18/x8;->JZ:Ljava/lang/String;

    invoke-static {v1, v0, v4}, Ld98/fq;->B1(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V

    goto :goto_0

    :cond_2
    invoke-static {v4}, Lf36/jx;->C9(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v12

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v12, Ljava/util/List;

    iget-object v13, v9, Lf19/dj;->B:Ljava/util/List;

    iget v14, v9, Lf19/dj;->C:I

    invoke-virtual {v10}, Lf33/pc;->C()Lg35/h;

    move-result-object v16

    const/4 v0, 0x3

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    new-instance v1, Lf19/hs;

    sget-object v15, Lc70/pr;->CJ:Lc70/pr;

    invoke-direct {v1, v10, v15, v3}, Lf19/hs;-><init>(Lf33/pc;Lc70/pr;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/g;

    new-instance v0, Lf19/c9;

    const-string v4, ""

    const-string v5, "808d03fb7325"

    move-object v2, v10

    const/4 v1, 0x0

    const/16 v7, 0x12

    invoke-direct/range {v0 .. v7}, Lf19/c9;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v3, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp70/m;

    check-cast v18, Lp69/b;

    new-instance v0, Ld37/db;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, Ld37/db;-><init>(B)V

    invoke-static {v8, v3, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Lp69/b;

    new-instance v0, Lf09/b;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lf09/b;-><init>(B)V

    invoke-static {v8, v3, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lp69/j;

    iget-object v0, v9, Lf19/dj;->D:Ljava/lang/String;

    move-object/from16 v23, v0

    new-instance v24, Ld71/d7;

    move-object/from16 v0, v24

    move/from16 v2, p1

    const/16 v1, 0x11

    invoke-direct {v0, v12, v9, v2, v1}, Ld71/d7;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    iget-object v2, v9, Lf19/dj;->B:Ljava/util/List;

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v9

    new-instance v0, Lf19/cl;

    const-string v4, ""

    const-string v5, "90894e57d45a"

    const/4 v1, 0x1

    const/4 v6, 0x1

    const/16 v7, 0x8

    invoke-direct/range {v0 .. v7}, Lf19/cl;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v9, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp70/m;

    check-cast v5, Lp69/g;

    move/from16 v0, v19

    and-int/lit16 v9, v0, 0x380

    move-object v4, v12

    move-object/from16 v6, p2

    const/4 v7, 0x0

    const/16 v10, 0x18

    invoke-static/range {v4 .. v10}, Lf36/jx;->CJ(Ljava/util/List;Lp69/g;Lp69/g;Lp69/g;Lh9/m;II)Lf36/rm;

    move-result-object v25

    shl-int/lit8 v0, v19, 0x9

    const/high16 v1, 0x380000

    and-int/2addr v0, v1

    const/high16 v28, 0x6c00000

    or-int v28, v0, v28

    move-object/from16 v19, p3

    move-object/from16 v27, v8

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v29, 0x0

    const v30, 0x13a00

    invoke-static/range {v13 .. v30}, Lf36/rh;->B4(Ljava/util/List;ILc70/pr;Lg35/h;Lp69/g;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lp69/g;Ljava/lang/String;Lp69/k;Lf36/rm;Lp93/p;Lh9/m;III)V

    goto :goto_1

    :cond_4
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v31, Lf16/d3;

    move/from16 p4, p5

    const/16 p5, 0xc

    invoke-direct/range {v31 .. v37}, Lf16/d3;-><init>(Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v31

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final C(Lf16/p6;Lp69/b;Lp69/j;ZLjava/util/List;Li9/d;Lh9/m;II)V
    .locals 8

    .line 1
    check-cast p6, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x67aacf92

    .line 4
    .line 5
    .line 6
    invoke-virtual {p6, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p6, p0, p7, p7}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p6, p1, p7, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p6, p2, p7, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    move/from16 v1, p8

    .line 22
    .line 23
    invoke-static {p6, p3, p7, v1, v0}, Lg51/d;->C6(Ljava/lang/Object;ZIII)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {p6, p4, p7, v1, v0}, Lg51/d;->HK(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {p6, p5, p7, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-static {p6, v3}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    invoke-virtual {p6}, Lh9/bf;->C6()V

    .line 42
    .line 43
    .line 44
    and-int/lit8 v0, p7, 0x1

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    invoke-virtual {p6}, Lh9/bf;->BC()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_0

    .line 53
    .line 54
    invoke-virtual {p6}, Lh9/bf;->C4()V

    .line 55
    .line 56
    .line 57
    and-int/lit8 v0, p8, 0x10

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    :goto_0
    const v0, -0xe001

    .line 62
    .line 63
    .line 64
    and-int/2addr v3, v0

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    and-int/lit8 v0, p8, 0x8

    .line 67
    .line 68
    if-eqz v0, :cond_1

    .line 69
    .line 70
    const/4 p3, 0x1

    .line 71
    :cond_1
    and-int/lit8 v0, p8, 0x10

    .line 72
    .line 73
    if-eqz v0, :cond_3

    .line 74
    .line 75
    invoke-virtual {p6}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p4

    .line 79
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 80
    .line 81
    if-ne p4, v0, :cond_2

    .line 82
    .line 83
    new-instance p4, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p6, p4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    check-cast p4, Ljava/util/List;

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    :goto_1
    invoke-virtual {p6}, Lh9/bf;->B0()V

    .line 95
    .line 96
    .line 97
    invoke-static {p6}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    const/16 v1, 0x104

    .line 102
    .line 103
    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    invoke-virtual {p6, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    or-int/2addr v1, v2

    .line 112
    new-instance v2, Lf19/hr;

    .line 113
    .line 114
    const/4 v4, 0x0

    .line 115
    invoke-direct {v2, p0, p2, v0, v4}, Lf19/hr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 116
    .line 117
    .line 118
    invoke-static {p6, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Lp69/g;

    .line 123
    .line 124
    new-instance v0, Ld37/hs;

    .line 125
    .line 126
    const/16 v2, 0xd

    .line 127
    .line 128
    invoke-direct {v0, p3, p0, v2}, Ld37/hs;-><init>(ZLjava/lang/Object;B)V

    .line 129
    .line 130
    .line 131
    shl-int/lit8 v2, v3, 0x3

    .line 132
    .line 133
    and-int/lit16 v2, v2, 0x380

    .line 134
    .line 135
    shr-int/lit8 v3, v3, 0x3

    .line 136
    .line 137
    and-int/lit16 v4, v3, 0x1c00

    .line 138
    .line 139
    or-int/2addr v2, v4

    .line 140
    const v4, 0xe000

    .line 141
    .line 142
    .line 143
    and-int/2addr v3, v4

    .line 144
    or-int v6, v2, v3

    .line 145
    .line 146
    move-object v2, p1

    .line 147
    move-object v3, p4

    .line 148
    move-object v4, p5

    .line 149
    move-object v5, p6

    .line 150
    const/4 v7, 0x0

    .line 151
    invoke-static/range {v0 .. v7}, Lh23/b2;->F(Lp69/j;Lp69/g;Lp69/b;Ljava/util/List;Li9/d;Lh9/m;II)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_4
    invoke-virtual {p6}, Lh9/bf;->C4()V

    .line 156
    .line 157
    .line 158
    :goto_2
    invoke-virtual {p6}, Lh9/bf;->B5()Lh9/ct;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    if-eqz v0, :cond_5

    .line 163
    .line 164
    new-instance v7, Ld64/cn;

    .line 165
    .line 166
    move p6, p7

    .line 167
    move/from16 p7, p8

    .line 168
    .line 169
    const/16 p8, 0x8

    .line 170
    .line 171
    invoke-direct/range {v7 .. v16}, Ld64/cn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;Lp69/j;IIB)V

    .line 172
    .line 173
    .line 174
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 175
    .line 176
    :cond_5
    return-void
.end method

.method public static final D(Ljava/lang/String;Ljava/lang/String;Lc70/pt;Lh35/cc;Lf19/j3;Li9/d;Lh9/m;I)V
    .locals 26

    move-object/from16 v8, p6

    check-cast v8, Lh9/bf;

    const v0, -0x32a5daec    # -2.2874144E8f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v5, p0

    move/from16 v7, p7

    invoke-static {v8, v5, v7, v7}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p1

    invoke-static {v8, v6, v7, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    and-int/lit16 v0, v7, 0x180

    if-nez v0, :cond_1

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_0

    const/16 v1, 0x100

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    move-object/from16 v4, p3

    invoke-static {v8, v4, v7, v3}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p4

    invoke-static {v8, v3, v7, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v7, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v9

    invoke-static {v8, v9}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_8

    and-int/lit16 v0, v9, 0x1c00

    const/16 v1, 0x800

    if-eq v0, v1, :cond_2

    and-int/lit16 v0, v9, 0x1000

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-nez v1, :cond_4

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v14, v0, :cond_5

    :cond_4
    new-instance v14, Lf36/bj;

    invoke-direct {v14, v4}, Lf36/bj;-><init>(Lh35/cc;)V

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v14, Lf36/bj;

    const v0, 0xe000

    and-int/2addr v0, v9

    const/4 v1, 0x1

    const v2, 0x8000

    const/16 v4, 0x4000

    if-eq v0, v4, :cond_7

    and-int v0, v9, v2

    if-eqz v0, :cond_6

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_6
    const/4 v1, 0x0

    :cond_7
    new-instance v0, Lf19/hv;

    const/4 v7, 0x0

    invoke-direct {v0, v3, v7}, Lf19/hv;-><init>(Lf19/j3;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lp69/j;

    shr-int/lit8 v0, v9, 0x3

    and-int/lit8 v0, v0, 0xe

    shl-int/lit8 v1, v9, 0x3

    and-int/lit8 v4, v1, 0x70

    or-int/2addr v0, v4

    and-int/lit16 v1, v9, 0x380

    or-int/2addr v0, v1

    or-int v21, v0, v2

    sget-object v13, Lc70/pr;->CJ:Lc70/pr;

    move-object v10, v6

    move-object v11, v5

    move-object/from16 v12, p2

    move-object/from16 v20, v8

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x3c0

    invoke-static/range {v10 .. v22}, Lf36/rh;->D6(Ljava/lang/String;Ljava/lang/String;Lc70/pt;Lc70/pr;Lf36/bl;Lp69/j;Lh34/fx;Lg21/k;Lg36/r;Lg66/bg;Lh9/m;II)Lf36/bp;

    move-result-object v3

    iget-object v0, v3, Lf36/bp;->C:Lp69/b;

    invoke-static {v0, v8, v7}, Lh34/h2;->B(Lp69/b;Lh9/m;I)Lp69/b;

    move-result-object v16

    new-instance v0, Lf19/c2;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Lf19/c2;-><init>(B)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lp69/b;

    new-instance v14, Ld72/l2;

    const/16 v0, 0xa

    invoke-direct {v14, v6, v5, v0}, Ld72/l2;-><init>(Ljava/lang/String;Ljava/lang/String;B)V

    iget-object v15, v3, Lf36/bp;->B:Lh35/c2;

    iget-object v0, v3, Lf36/bp;->D:Lh35/c1;

    move-object/from16 v17, v0

    shr-int/lit8 v0, v9, 0xc

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0xd80

    or-int/2addr v0, v4

    shl-int/lit8 v1, v9, 0x9

    const/high16 v2, 0xe000000

    and-int/2addr v1, v2

    or-int v20, v1, v0

    move-object/from16 v10, p4

    move-object/from16 v18, p5

    move-object/from16 v19, v8

    const/4 v13, 0x0

    const/16 v21, 0x0

    invoke-static/range {v10 .. v21}, Lcom/anthropic/claude/code/remote/bottomsheet/x;->J(Lf19/j3;Ljava/lang/String;Lp69/b;Lh35/b8;Lp69/j;Lh35/c2;Lp69/b;Lh35/c1;Li9/d;Lh9/m;II)V

    goto :goto_0

    :cond_8
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_9

    new-instance v23, Lf04/fr;

    move/from16 v25, p7

    const/16 v24, 0xd

    invoke-direct/range {v23 .. v31}, Lf04/fr;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v23

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_9
    return-void
.end method

.method public static final F(Lf33/c62;Lf33/c61;Lh35/cc;Lp69/g;Lh9/m;I)V
    .locals 30

    move-object/from16 v8, p4

    sget-object v27, Lp51/b2;->B:Lp51/b2;

    check-cast v8, Lh9/bf;

    const v0, -0x791021f0

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v1, p5

    invoke-static {v8, v0, v1, v1}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v9, p1

    invoke-static {v8, v9, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v15, p3

    invoke-static {v8, v15, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v28

    move/from16 v2, v28

    invoke-static {v8, v2}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p4, p5

    if-eqz v0, :cond_18

    sget-object v26, Lc70/pr;->CJ:Lc70/pr;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    sget-object v10, Lh9/l;->B:Lh9/bs;

    if-ne v14, v10, :cond_0

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v14

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v14, Lh9/c6;

    const/16 v0, 0x800

    invoke-static {v2, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_1

    if-ne v12, v10, :cond_2

    :cond_1
    new-instance v12, Ld54/s4;

    const/16 v0, 0xd

    invoke-direct {v12, v15, v14, v0}, Ld54/s4;-><init>(Lp69/g;Lh9/c6;B)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v12, Lp69/b;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    const/4 v11, 0x0

    if-nez v0, :cond_3

    if-ne v5, v10, :cond_6

    :cond_3
    new-instance v0, Lh35/bn;

    new-instance v1, Lh35/bg;

    sget-object v2, Lf19/j8;->C:Lf19/j8;

    iget-object v2, v2, Lk67/gf;->B:Lh39/b0;

    iget-object v2, v2, Lh39/b0;->CF:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const-string v3, "alone"

    invoke-direct {v1, v2, v3}, Lh35/bg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v4, Lf19/ct;

    const/16 v2, 0x18

    invoke-direct {v4, v2}, Lf19/ct;-><init>(B)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x74

    invoke-direct/range {v0 .. v6}, Lh35/bn;-><init>(Lh35/bg;Lh35/g;Lp69/b;Lp69/g;Lh35/c3;I)V

    new-instance v5, Lf19/j3;

    new-instance v18, Lh0/jh;

    invoke-direct/range {v18 .. v18}, Lh0/jh;-><init>()V

    new-instance v20, Lf19/c2;

    move-object/from16 v1, v20

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Lf19/c2;-><init>(B)V

    new-instance v21, Lf19/ct;

    move-object/from16 v1, v21

    const/16 v2, 0x19

    invoke-direct {v1, v2}, Lf19/ct;-><init>(B)V

    sget-object v22, Lf04/fh;->B:Li9/d;

    if-nez v22, :cond_4

    new-instance v1, Lf19/g;

    const/16 v2, 0x14

    invoke-direct {v1, v2}, Lf19/g;-><init>(B)V

    new-instance v22, Li9/d;

    move-object/from16 v2, v22

    const v3, -0x207d25ca

    invoke-direct {v2, v3, v1, v11}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v22, Lf04/fh;->B:Li9/d;

    :cond_4
    sget-object v23, Lf04/fh;->C:Li9/d;

    if-nez v23, :cond_5

    new-instance v1, Lf19/g;

    const/16 v2, 0x15

    invoke-direct {v1, v2}, Lf19/g;-><init>(B)V

    new-instance v23, Li9/d;

    move-object/from16 v2, v23

    const v3, -0x166692c9

    invoke-direct {v2, v3, v1, v11}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v23, Lf04/fh;->C:Li9/d;

    :cond_5
    new-instance v24, Lf36/np;

    invoke-direct/range {v24 .. v24}, Lf36/np;-><init>()V

    move-object/from16 v16, v5

    move-object/from16 v17, v0

    move-object/from16 v19, v12

    const/16 v25, 0x0

    invoke-direct/range {v16 .. v25}, Lf19/j3;-><init>(Lh35/bn;Lh0/jh;Lp69/b;Lp69/b;Lp69/g;Li9/d;Li9/d;Lf36/np;Z)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v5, Lf19/j3;

    sget-object v0, Lk43/b;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp92/p;

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Le50/k;

    const/4 v3, 0x7

    invoke-direct {v2, v0, v3}, Le50/k;-><init>(Lp92/p;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lp69/g;

    const-class v0, Lg37/j;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lg37/j;

    const-class v0, Lg66/bg;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg66/bg;

    iget-object v1, v0, Lg66/bg;->F:Ljava/lang/String;

    if-eqz p1, :cond_17

    instance-of v0, v9, Lf33/c59;

    const/16 v4, 0x1a

    const/16 v20, 0x0

    if-eqz v0, :cond_9

    const v0, -0x3c4de449

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v10, :cond_7

    new-instance v9, Lj10/b;

    move-object/from16 v0, p1

    check-cast v0, Lf33/c59;

    iget-object v13, v0, Lf33/c59;->B:Ljava/lang/String;

    iget-object v14, v0, Lf33/c59;->D:Ljava/lang/Long;

    iget-object v1, v0, Lf33/c59;->F:Ljava/lang/String;

    move-object/from16 v16, v1

    iget-object v0, v0, Lf33/c59;->C:Ljava/lang/String;

    move-object v12, v9

    move-object/from16 v17, v0

    const/4 v15, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x3c0

    invoke-direct/range {v12 .. v22}, Lj10/b;-><init>(Ljava/lang/String;Ljava/lang/Long;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;ZI)V

    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v9, Lj10/b;

    new-instance v2, Lf33/c50;

    move-object/from16 v0, p1

    check-cast v0, Lf33/c59;

    iget-object v0, v0, Lf33/c59;->C:Ljava/lang/String;

    invoke-direct {v2, v9, v0, v11}, Lf33/c50;-><init>(Lj10/b;Ljava/lang/String;Z)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v10, :cond_8

    new-instance v3, Lf36/pj;

    invoke-direct {v3}, Lf36/pj;-><init>()V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v3, Lf36/pj;

    new-instance v0, Ld37/db;

    invoke-direct {v0, v4}, Ld37/db;-><init>(B)V

    invoke-static {v8, v11, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/b;

    move/from16 v0, v28

    and-int/lit16 v9, v0, 0x380

    const v0, 0x30230

    or-int/2addr v9, v0

    move-object/from16 v4, p2

    move-object/from16 v6, v26

    invoke-static/range {v2 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/x;->C(Lf33/c50;Lf36/pj;Lh35/cc;Lf19/j3;Lc70/pr;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto/16 :goto_2

    :cond_9
    instance-of v0, v9, Lf33/c54;

    move-object v6, v5

    move-object/from16 v16, v26

    const v19, 0x31180

    if-eqz v0, :cond_a

    const v0, -0x758eb625

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v0, v9

    check-cast v0, Lf33/c54;

    iget-object v2, v0, Lf33/c54;->B:Ljava/lang/String;

    iget-object v3, v0, Lf33/c54;->C:Ljava/lang/String;

    sget-object v4, Lc70/pt;->CH:Lc70/pt;

    new-instance v12, Lf16/cn8;

    move-object v13, v7

    move-object v15, v9

    move-object/from16 v17, v14

    move-object v14, v1

    const/16 v18, 0xb

    invoke-direct/range {v12 .. v18}, Lf16/cn8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v0, 0x6ddec213

    invoke-static {v0, v12, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    shl-int/lit8 v0, v28, 0x3

    and-int/lit16 v9, v0, 0x1c00

    or-int v9, v19, v9

    move-object/from16 v5, p2

    invoke-static/range {v2 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/w;->D(Ljava/lang/String;Ljava/lang/String;Lc70/pt;Lh35/cc;Lf19/j3;Li9/d;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto/16 :goto_2

    :cond_a
    instance-of v0, v9, Lf33/c60;

    if-eqz v0, :cond_b

    const v0, -0x758e8436

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v0, v9

    check-cast v0, Lf33/c60;

    iget-object v2, v0, Lf33/c60;->B:Ljava/lang/String;

    iget-object v3, v0, Lf33/c60;->C:Ljava/lang/String;

    sget-object v4, Lc70/pt;->CN:Lc70/pt;

    new-instance v0, Lf16/bm2;

    const/16 v1, 0x17

    invoke-direct {v0, v9, v1}, Lf16/bm2;-><init>(Ljava/lang/Object;B)V

    const v1, 0x7edd9632

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    shl-int/lit8 v0, v28, 0x3

    and-int/lit16 v9, v0, 0x1c00

    or-int v9, v19, v9

    move-object/from16 v5, p2

    invoke-static/range {v2 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/w;->D(Ljava/lang/String;Ljava/lang/String;Lc70/pt;Lh35/cc;Lf19/j3;Li9/d;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto/16 :goto_2

    :cond_b
    instance-of v0, v9, Lf33/c55;

    if-eqz v0, :cond_c

    const v0, -0x758e5f92

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v0, v9

    check-cast v0, Lf33/c55;

    iget-object v2, v0, Lf33/c55;->B:Ljava/lang/String;

    iget-object v3, v0, Lf33/c55;->C:Ljava/lang/String;

    sget-object v4, Lc70/pt;->CK:Lc70/pt;

    new-instance v12, Lf16/j4;

    move-object v13, v7

    move-object v14, v1

    move-object v15, v9

    const/16 v17, 0xc

    invoke-direct/range {v12 .. v17}, Lf16/j4;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v0, -0x702395af

    invoke-static {v0, v12, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    shl-int/lit8 v0, v28, 0x3

    and-int/lit16 v9, v0, 0x1c00

    or-int v9, v19, v9

    move-object/from16 v5, p2

    invoke-static/range {v2 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/w;->D(Ljava/lang/String;Ljava/lang/String;Lc70/pt;Lh35/cc;Lf19/j3;Li9/d;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto/16 :goto_2

    :cond_c
    instance-of v0, v9, Lf33/c56;

    if-eqz v0, :cond_d

    const v0, -0x758e2c63

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v4, Lf16/bk7;

    move-object v0, v9

    check-cast v0, Lf33/c56;

    iget-object v1, v0, Lf33/c56;->B:Ljava/lang/String;

    iget-object v2, v0, Lf33/c56;->C:Ljava/lang/String;

    iget-object v0, v0, Lf33/c56;->D:Ljava/lang/Long;

    invoke-direct {v4, v0, v1, v2}, Lf16/bk7;-><init>(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v5, v26

    move-object v6, v12

    const/4 v7, 0x0

    const/4 v9, 0x0

    invoke-static/range {v4 .. v9}, Lf36/rh;->V(Lf16/bk7;Lc70/pr;Lp69/b;Lg66/bg;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto/16 :goto_2

    :cond_d
    instance-of v0, v9, Lf33/c57;

    if-eqz v0, :cond_f

    const v0, -0x758e18f7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v10, :cond_e

    move-object/from16 v0, p1

    check-cast v0, Lf33/c57;

    iget-object v0, v0, Lf33/c57;->B:Lf16/cn2;

    invoke-virtual {v0}, Lf16/cn2;->B()Lf16/bk8;

    move-result-object v9

    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e
    check-cast v9, Lf16/bk8;

    new-instance v0, Ld37/db;

    invoke-direct {v0, v4}, Ld37/db;-><init>(B)V

    invoke-static {v8, v11, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp69/b;

    const/4 v0, 0x3

    invoke-static {v11, v11, v0}, Le4/q;->C(FFI)Le4/d3;

    move-result-object v15

    new-instance v0, Lf09/b;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lf09/b;-><init>(B)V

    invoke-static {v8, v11, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/j;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le86/cp;

    const/4 v2, 0x2

    invoke-direct {v1, v13, v2}, Le86/cp;-><init>(Lp69/g;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lp69/j;

    shl-int/lit8 v0, v28, 0x15

    const/high16 v1, 0x70000000

    and-int/2addr v0, v1

    const v22, 0x46d80db6

    or-int v22, v22, v0

    move-object/from16 v13, v26

    move-object v14, v12

    move-object/from16 v18, p2

    move-object/from16 v21, v8

    const/4 v12, 0x0

    const/16 v16, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x800

    invoke-static/range {v9 .. v24}, Lf36/rh;->B9(Lf16/bk8;Lp69/b;Ljava/lang/String;Ljava/lang/String;Lc70/pr;Lp69/b;Le4/cz;Lp69/g;Lp69/j;Lh35/cc;Lp69/j;Lj6/w;Lh9/m;III)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto/16 :goto_2

    :cond_f
    instance-of v0, v9, Lf33/c58;

    move/from16 v2, v28

    move-object/from16 v14, p0

    if-eqz v0, :cond_12

    const v0, -0x3c303569

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v10, :cond_10

    sget-object v0, Lj16/x;->F:Lp79/v;

    iget-object v3, v14, Lf33/c62;->B:Ljava/lang/String;

    move-object v0, v9

    check-cast v0, Lf33/c58;

    iget-object v4, v0, Lf33/c58;->B:Ljava/lang/String;

    iget-object v0, v0, Lf33/c58;->C:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "/file"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v4, v0}, Li94/bw;->BB(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lj16/x;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_10
    check-cast v3, Lj16/x;

    if-nez v3, :cond_11

    const v0, -0x3c2e9c7a

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x800

    invoke-static {v2, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld43/d;

    const/4 v2, 0x4

    invoke-direct {v1, v15, v2}, Ld43/d;-><init>(Lp69/g;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    move-object/from16 v1, v27

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_19

    new-instance v29, Lf19/ht;

    const/16 p5, 0x0

    invoke-direct/range {v29 .. v35}, Lf19/ht;-><init>(Lf33/c62;Lf33/c61;Lh35/cc;Lp69/g;IB)V

    :goto_0
    move-object/from16 v0, v29

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_11
    const v0, -0x758dee30

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    invoke-static {v3, v12, v8, v11}, Lf36/vw;->BH(Lj16/x;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto/16 :goto_2

    :cond_12
    const v0, -0x3c2c3d12

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const-class v0, Lf19/cv;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf19/cv;

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v4

    and-int/lit8 v0, v28, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_13

    and-int/lit8 v0, v28, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_14

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    :cond_13
    const/4 v1, 0x1

    :cond_14
    or-int/2addr v1, v4

    new-instance v0, Lf16/bj2;

    const/16 v4, 0x18

    invoke-direct {v0, v3, v9, v4}, Lf16/bj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    const-class v0, Lf19/k7;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v4

    const/4 v6, 0x0

    const/4 v9, 0x4

    invoke-static/range {v4 .. v9}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v0

    check-cast v0, Lf19/k7;

    iget-object v4, v0, Lf19/k7;->CF:Lf19/dj;

    if-nez v4, :cond_15

    const v0, -0x3c2a3ae8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x800

    invoke-static {v2, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf11/c6;

    const/16 v2, 0x1c

    invoke-direct {v1, v15, v13, v2}, Lf11/c6;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    move-object/from16 v1, v27

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_19

    new-instance v29, Lf19/ht;

    const/16 p5, 0x1

    invoke-direct/range {v29 .. v35}, Lf19/ht;-><init>(Lf33/c62;Lf33/c61;Lh35/cc;Lp69/g;IB)V

    goto/16 :goto_0

    :cond_15
    const v0, -0x758dc739

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    iget-object v0, v14, Lf33/c62;->D:Ljava/lang/String;

    if-nez v0, :cond_16

    const v0, -0x3c2771e9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto :goto_1

    :cond_16
    const v1, -0x758da8d6

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const-class v1, Lf34/d0;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf34/d0;

    invoke-virtual {v1, v0}, Lf34/d0;->BG(Ljava/lang/String;)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    :goto_1
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v5, v0, 0x1

    move-object v6, v13

    move-object v7, v12

    const/4 v9, 0x0

    invoke-static/range {v4 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/w;->B(Lf19/dj;ZLp69/g;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_17
    const v0, -0x758ee367

    invoke-static {v0, v11, v8}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_18
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_19

    new-instance v29, Lf19/ht;

    const/16 p5, 0x2

    invoke-direct/range {v29 .. v35}, Lf19/ht;-><init>(Lf33/c62;Lf33/c61;Lh35/cc;Lp69/g;IB)V

    goto/16 :goto_0

    :cond_19
    return-void
.end method

.method public static final G(Lf33/c61;Lg21/k;)Z
    .locals 2

    if-eqz p0, :cond_2

    instance-of v0, p0, Lf33/c60;

    if-eqz v0, :cond_0

    sget-object v0, Lf16/xz;->C:Lf16/xz;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf16/xz;->P()Lg21/n;

    move-result-object v0

    invoke-static {p1, v0}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result p1

    return p1

    :cond_0
    instance-of v0, p0, Lf33/c55;

    if-eqz v0, :cond_2

    check-cast p0, Lf33/c55;

    iget-object v0, p0, Lf33/c55;->D:Lh34/hl;

    iget-object v0, v0, Lh34/hl;->CF:Lh34/hn;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    sget-object v0, Lg25/w;->C:Lg25/w;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lg25/w;->L()Lg21/n;

    move-result-object v0

    invoke-static {p1, v0}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v1

    :cond_1
    if-nez v1, :cond_2

    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public static final H(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;)Lf33/c61;
    .locals 5

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    check-cast p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;->B:Lj10/b;

    iget-object v3, v0, Lj10/b;->G:Ljava/lang/String;

    if-eqz v3, :cond_4

    new-instance v1, Lf33/c59;

    invoke-virtual {v0}, Lj10/b;->getFileName()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentText;->B:Lj10/b;

    iget-object v4, v2, Lj10/b;->C:Ljava/lang/Long;

    iget-object v2, v2, Lj10/b;->F:Ljava/lang/String;

    invoke-direct {v1, v4, v0, v3, v2}, Lf33/c59;-><init>(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :cond_0
    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;

    if-eqz v0, :cond_1

    check-cast p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;->JX:Lj10/b;

    iget-object v1, v0, Lj10/b;->G:Ljava/lang/String;

    if-eqz v1, :cond_4

    new-instance v2, Lf33/c54;

    invoke-virtual {v0}, Lj10/b;->getFileName()Ljava/lang/String;

    move-result-object v3

    iget-object v0, v0, Lj10/b;->F:Ljava/lang/String;

    iget-object v4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;->JZ:Lc70/q5;

    invoke-direct {v2, v3, v1, v0, v4}, Lf33/c54;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc70/q5;)V

    return-object v2

    :cond_1
    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;

    if-eqz v0, :cond_2

    new-instance v3, Lf33/c60;

    check-cast p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;->B:Lj10/b;

    invoke-virtual {v0}, Lj10/b;->getFileName()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;->C:Ljava/lang/String;

    iget-boolean v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentWebPage;->D:Z

    invoke-direct {v3, v0, v1, v2}, Lf33/c60;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    return-object v3

    :cond_2
    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;

    if-eqz v0, :cond_3

    new-instance v3, Lf33/c55;

    check-cast p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;->JX:Lj10/b;

    invoke-virtual {v0}, Lj10/b;->getFileName()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;->JZ:Ljava/lang/String;

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentOffice;->K0:Lh34/hl;

    invoke-direct {v3, v0, v1, v2}, Lf33/c55;-><init>(Ljava/lang/String;Ljava/lang/String;Lh34/hl;)V

    return-object v3

    :cond_3
    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentPdf;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentPdf;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_5

    :cond_4
    return-object v2

    :cond_5
    invoke-static {}, Lo80/k;->X()V

    return-object v2
.end method

.method public static final J(Lh34/df;Lf19/j6;Lf73/j;)Lf19/hw;
    .locals 1

    new-instance v0, Lf19/hw;

    invoke-direct {v0, p0, p1, p2}, Lf19/hw;-><init>(Lh34/df;Lh34/h6;Lf73/j;)V

    return-object v0
.end method
