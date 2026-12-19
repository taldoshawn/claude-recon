.class public abstract Lcom/anthropic/claude/chat/bottomsheet/k;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;ZLe00/bg;Le4/f2;Lh14/fw;Lh9/m;I)V
    .locals 24

    move-object/from16 v8, p6

    check-cast v8, Lh9/bf;

    const v0, 0x36e0316e

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p7

    move-object/from16 v3, p0

    invoke-static {v8, v3, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p1

    invoke-static {v8, v5, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v6, p3

    invoke-static {v8, v6, v1, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v7, p4

    invoke-static {v8, v7, v1, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v12, p5

    invoke-static {v8, v12, v1, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v10

    invoke-static {v8, v10}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v11, Lj6/s;->CF:Lj6/s;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v11, v0}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    sget-object v1, Le4/q;->D:Le4/j;

    sget-object v2, Lj6/c;->K1:Lj6/k;

    const/4 v13, 0x0

    invoke-static {v1, v2, v8, v13}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    iget-object v0, v3, Ld98/mm;->X3:Ld98/bh9;

    invoke-virtual {v0}, Ld98/bh9;->H()Lf04/b0;

    move-result-object v3

    if-nez v3, :cond_0

    const/4 v3, 0x0

    :cond_0
    sget-object v0, Lm4/cm;->H:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lo6/d;

    if-eqz v3, :cond_3

    const v0, 0x3cc2acd9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v3}, Ld72/pf;->BQ(Lf04/b0;)Lf04/bs;

    move-result-object v0

    iget-object v0, v0, Lf04/bs;->N:Ld89/fc;

    check-cast v0, Ld89/lf;

    iget-object v0, v0, Ld89/lf;->X:Lp93/d1;

    const/4 v1, 0x3

    invoke-static {v0, v8, v13, v1}, Lh9/j;->V(Lp93/cz;Lh9/m;II)Lh9/c6;

    move-result-object v4

    invoke-interface {v4}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ld89/lg;

    invoke-static/range {p1 .. p1}, Le19/cg;->R(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)Z

    move-result v0

    xor-int/lit8 v16, v0, 0x1

    const/16 v0, 0x800

    invoke-static {v10, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld98/zr;

    const/16 v2, 0x12

    invoke-direct {v1, v6, v9, v2}, Ld98/zr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v11, v0}, Lm1/x;->V(Lj6/w;Lp69/g;)Lj6/w;

    move-result-object v17

    const/16 v0, 0x804

    invoke-static {v10, v0}, Lg51/r;->D(II)Z

    move-result v3

    and-int/lit8 v0, v10, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_1

    and-int/lit8 v0, v10, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    or-int/2addr v1, v3

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int v6, v1, v0

    new-instance v0, Ld71/rk;

    move-object/from16 v1, p3

    move-object/from16 v2, p0

    move-object v3, v5

    const/16 v5, 0x1b

    invoke-direct/range {v0 .. v5}, Ld71/rk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lp69/b;

    shl-int/lit8 v21, v10, 0x6

    const v0, 0xe000

    and-int v21, v0, v21

    move/from16 v18, p2

    move-object/from16 v20, v8

    const/16 v19, 0x0

    const/16 v22, 0x20

    invoke-static/range {v14 .. v22}, Ld72/pf;->BC(Ld89/lg;Lp69/b;ZLj6/w;ZZLh9/m;II)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_3
    const v1, 0x3ccc8206

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    iget-object v0, v6, Le00/bg;->B:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo6/h;

    if-nez v0, :cond_4

    const v0, 0x3ccc8205

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    :goto_0
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_4
    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    iget v0, v0, Lo6/h;->CF:F

    shr-int/lit8 v1, v10, 0x6

    and-int/lit8 v1, v1, 0x70

    invoke-static {v0, v6, v8, v1}, Lcom/anthropic/claude/chat/bottomsheet/k;->C(FLe00/bg;Lh9/m;I)V

    goto :goto_0

    :goto_1
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_2
    iget v0, v12, Lh14/fw;->C:F

    new-instance v3, Lo6/h;

    invoke-direct {v3, v0}, Lo6/h;-><init>(F)V

    const/4 v0, 0x0

    if-eqz p4, :cond_5

    invoke-interface {v7, v9}, Le4/f2;->B(Lo6/d;)I

    move-result v0

    :cond_5
    invoke-interface {v9, v0}, Lo6/d;->D1(I)F

    move-result v0

    invoke-static {v0, v3}, Lh0/ct;->N(FLo6/h;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, Lo6/h;

    iget v0, v0, Lo6/h;->CF:F

    const/4 v1, 0x1

    invoke-static {v11, v0, v8, v1}, Lh0/ct;->B6(Lj6/s;FLh9/bf;Z)V

    goto :goto_3

    :cond_6
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v23, Ld62/f;

    move/from16 p6, p7

    const/16 p7, 0x9

    invoke-direct/range {v23 .. v31}, Ld62/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v23

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method

.method public static final C(FLe00/bg;Lh9/m;I)V
    .locals 9

    check-cast p2, Lh9/bf;

    const v0, -0x4d6fe2fe

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->B(Ljava/lang/Object;FII)I

    move-result v0

    invoke-static {p2, p1, p3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v7

    invoke-static {p2, v7}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p2}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v3

    sget-object v0, Lm4/cm;->X:Lh9/b0;

    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lm4/dt;

    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    sget-object v6, Lh9/l;->B:Lh9/bs;

    if-ne v5, v6, :cond_0

    invoke-static {p2}, Ld54/ss;->R(Lh9/bf;)Lk61/cp;

    move-result-object v5

    :cond_0
    check-cast v5, Lk61/cp;

    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v6, :cond_1

    invoke-static {p2}, Le8/l;->B0(Lh9/bf;)Lk1/b2;

    move-result-object v2

    :cond_1
    check-cast v2, Lk1/b2;

    const/16 v0, 0x20

    invoke-static {v7, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {p2, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int v8, v0, v1

    new-instance v0, Ld51/b9;

    move-object v1, p1

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld51/b9;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p2, v8, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {p2, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    sget-object v0, Lj6/s;->CF:Lj6/s;

    invoke-static {v0, v5}, Lk61/cn;->B(Lj6/w;Lk61/cp;)Lj6/w;

    move-result-object v0

    invoke-static {v0, v2}, Lk1/d;->H(Lj6/w;Lk1/b2;)Lj6/w;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-static {v0, v1, v2}, Ld5/t;->T(Lj6/w;Le2/s;I)Lj6/w;

    move-result-object v0

    and-int/lit8 v1, v7, 0xe

    invoke-static {v0, p0, p2, v1}, Ld72/pf;->B9(Lj6/w;FLh9/m;I)V

    goto :goto_0

    :cond_2
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v1, Ld64/cj;

    invoke-direct {v1, p0, p1, p3}, Ld64/cj;-><init>(FLe00/bg;I)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method

.method public static final D(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;ZLe00/bg;Li9/d;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p5, Lh9/bf;

    .line 2
    .line 3
    const v0, -0xaa64dd1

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
    move v7, p6

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p5, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v7, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v7, 0x4

    .line 22
    :cond_0
    or-int/2addr v7, p6

    .line 23
    :cond_1
    and-int/lit8 v0, p6, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_4

    .line 26
    .line 27
    and-int/lit8 v0, p6, 0x40

    .line 28
    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p5, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {p5, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    :goto_0
    const/16 v1, 0x10

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    const/16 v1, 0x20

    .line 45
    .line 46
    :cond_3
    or-int/2addr v7, v1

    .line 47
    :cond_4
    and-int/lit16 v0, p6, 0x180

    .line 48
    .line 49
    if-nez v0, :cond_6

    .line 50
    .line 51
    invoke-virtual {p5, p2}, Lh9/bf;->M(Z)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    const/16 v1, 0x80

    .line 56
    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    const/16 v1, 0x100

    .line 60
    .line 61
    :cond_5
    or-int/2addr v7, v1

    .line 62
    :cond_6
    and-int/lit16 v0, p6, 0xc00

    .line 63
    .line 64
    if-nez v0, :cond_8

    .line 65
    .line 66
    invoke-virtual {p5, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    const/16 v1, 0x400

    .line 71
    .line 72
    if-eqz v0, :cond_7

    .line 73
    .line 74
    const/16 v1, 0x800

    .line 75
    .line 76
    :cond_7
    or-int/2addr v7, v1

    .line 77
    :cond_8
    and-int/lit16 v0, p6, 0x6000

    .line 78
    .line 79
    if-nez v0, :cond_a

    .line 80
    .line 81
    invoke-virtual {p5, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    const/16 v1, 0x2000

    .line 86
    .line 87
    if-eqz v0, :cond_9

    .line 88
    .line 89
    const/16 v1, 0x4000

    .line 90
    .line 91
    :cond_9
    or-int/2addr v7, v1

    .line 92
    :cond_a
    and-int/lit16 v0, v7, 0x2493

    .line 93
    .line 94
    const/4 v1, 0x0

    .line 95
    const/16 v2, 0x2492

    .line 96
    .line 97
    if-eq v0, v2, :cond_b

    .line 98
    .line 99
    const/4 v1, 0x1

    .line 100
    :cond_b
    and-int/lit8 v0, v7, 0x1

    .line 101
    .line 102
    invoke-virtual {p5, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_16

    .line 107
    .line 108
    invoke-static {p1}, Lcom/anthropic/claude/chat/bottomsheet/bp;->F(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    const/4 v1, 0x0

    .line 113
    const/4 v2, 0x2

    .line 114
    if-eq v0, v2, :cond_c

    .line 115
    .line 116
    instance-of v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceWidgetMessage;

    .line 117
    .line 118
    if-nez v0, :cond_c

    .line 119
    .line 120
    const v0, -0x4ef6423b

    .line 121
    .line 122
    .line 123
    invoke-virtual {p5, v0}, Lh9/bf;->CD(I)V

    .line 124
    .line 125
    .line 126
    shr-int/lit8 v0, v7, 0xc

    .line 127
    .line 128
    and-int/lit8 v0, v0, 0xe

    .line 129
    .line 130
    invoke-static {v0, p4, p5, v1}, Ld37/b5;->H(ILi9/d;Lh9/bf;Z)Lh9/ct;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    if-eqz v3, :cond_17

    .line 135
    .line 136
    new-instance v8, Le00/bf;

    .line 137
    .line 138
    move p5, p6

    .line 139
    const/4 p6, 0x0

    .line 140
    invoke-direct/range {v8 .. v15}, Le00/bf;-><init>(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;ZLe00/bg;Li9/d;IB)V

    .line 141
    .line 142
    .line 143
    :goto_1
    iput-object v8, v3, Lh9/ct;->F:Lp69/j;

    .line 144
    .line 145
    return-void

    .line 146
    :cond_c
    const v0, -0x4ef60dad

    .line 147
    .line 148
    .line 149
    invoke-virtual {p5, v0}, Lh9/bf;->CD(I)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p5, v1}, Lh9/bf;->Z(Z)V

    .line 153
    .line 154
    .line 155
    invoke-static {p5}, Lk67/bc_;->P(Lh9/m;)Z

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    sget-object v0, Lh11/b1;->D:Lh9/b7;

    .line 160
    .line 161
    invoke-virtual {p5, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    check-cast v5, Le4/f2;

    .line 166
    .line 167
    and-int/lit8 v0, v7, 0xe

    .line 168
    .line 169
    const/4 v1, 0x4

    .line 170
    const/4 v3, 0x0

    .line 171
    if-ne v0, v1, :cond_d

    .line 172
    .line 173
    const/4 v3, 0x1

    .line 174
    :cond_d
    and-int/lit8 v0, v7, 0x70

    .line 175
    .line 176
    const/16 v1, 0x20

    .line 177
    .line 178
    if-eq v0, v1, :cond_e

    .line 179
    .line 180
    and-int/lit8 v0, v7, 0x40

    .line 181
    .line 182
    const/4 v1, 0x0

    .line 183
    if-eqz v0, :cond_f

    .line 184
    .line 185
    invoke-virtual {p5, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_f

    .line 190
    .line 191
    :cond_e
    const/4 v1, 0x1

    .line 192
    :cond_f
    or-int/2addr v1, v3

    .line 193
    and-int/lit16 v0, v7, 0x380

    .line 194
    .line 195
    const/4 v2, 0x0

    .line 196
    const/16 v3, 0x100

    .line 197
    .line 198
    if-ne v0, v3, :cond_10

    .line 199
    .line 200
    const/4 v2, 0x1

    .line 201
    :cond_10
    or-int/2addr v1, v2

    .line 202
    and-int/lit16 v0, v7, 0x1c00

    .line 203
    .line 204
    const/4 v2, 0x0

    .line 205
    const/16 v3, 0x800

    .line 206
    .line 207
    if-ne v0, v3, :cond_11

    .line 208
    .line 209
    const/4 v2, 0x1

    .line 210
    :cond_11
    or-int/2addr v1, v2

    .line 211
    invoke-virtual {p5, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    or-int/2addr v0, v1

    .line 216
    invoke-virtual {p5}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    if-nez v0, :cond_12

    .line 221
    .line 222
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 223
    .line 224
    if-ne v3, v0, :cond_13

    .line 225
    .line 226
    :cond_12
    new-instance v0, Ld44/dq;

    .line 227
    .line 228
    move-object v1, p0

    .line 229
    move-object v2, p1

    .line 230
    move v3, p2

    .line 231
    move-object v4, p3

    .line 232
    const/16 v6, 0x8

    .line 233
    .line 234
    invoke-direct/range {v0 .. v6}, Ld44/dq;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;B)V

    .line 235
    .line 236
    .line 237
    new-instance v3, Li9/d;

    .line 238
    .line 239
    const/4 v1, 0x1

    .line 240
    const v2, -0x6ea6d502

    .line 241
    .line 242
    .line 243
    invoke-direct {v3, v2, v0, v1}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p5, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    :cond_13
    check-cast v3, Lp69/k;

    .line 250
    .line 251
    iget-object v0, p0, Ld98/mm;->X3:Ld98/bh9;

    .line 252
    .line 253
    invoke-virtual {v0}, Ld98/bh9;->H()Lf04/b0;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    sget-object v4, Lh14/hd;->B:Lh9/b7;

    .line 258
    .line 259
    if-nez v8, :cond_14

    .line 260
    .line 261
    if-nez v0, :cond_15

    .line 262
    .line 263
    iget-object v0, p3, Le00/bg;->B:Lh9/cj;

    .line 264
    .line 265
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    check-cast v0, Lo6/h;

    .line 270
    .line 271
    if-nez v0, :cond_15

    .line 272
    .line 273
    :cond_14
    const/4 v3, 0x0

    .line 274
    :cond_15
    invoke-virtual {v4, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    shr-int/lit8 v1, v7, 0x9

    .line 279
    .line 280
    and-int/lit8 v1, v1, 0x70

    .line 281
    .line 282
    or-int/lit8 v1, v1, 0x8

    .line 283
    .line 284
    invoke-static {v0, p4, p5, v1}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    .line 285
    .line 286
    .line 287
    goto :goto_2

    .line 288
    :cond_16
    invoke-virtual {p5}, Lh9/bf;->C4()V

    .line 289
    .line 290
    .line 291
    :goto_2
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    if-eqz v3, :cond_17

    .line 296
    .line 297
    new-instance v8, Le00/bf;

    .line 298
    .line 299
    move p5, p6

    .line 300
    const/4 p6, 0x1

    .line 301
    invoke-direct/range {v8 .. v15}, Le00/bf;-><init>(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;ZLe00/bg;Li9/d;IB)V

    .line 302
    .line 303
    .line 304
    goto/16 :goto_1

    .line 305
    .line 306
    :cond_17
    return-void
.end method
