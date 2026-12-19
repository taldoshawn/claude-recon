.class public abstract Lcom/anthropic/claude/chat/bottomsheet/model/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Le56/b3;Lp69/b;Ljava/util/Set;Ljava/util/Set;Lp69/j;Lp69/g;Li9/d;Lh9/m;I)V
    .locals 25

    move-object/from16 v8, p7

    check-cast v8, Lh9/bf;

    const v0, 0x125d58d2

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p8, 0x6

    move/from16 v12, p8

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v12, 0x2

    if-eqz v0, :cond_0

    const/4 v12, 0x4

    :cond_0
    or-int v12, v12, p8

    :cond_1
    and-int/lit8 v0, p8, 0x30

    if-nez v0, :cond_3

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v12, v1

    :cond_3
    move/from16 v5, p8

    and-int/lit16 v0, v5, 0x180

    move-object/from16 v3, p2

    if-nez v0, :cond_6

    and-int/lit16 v0, v5, 0x200

    if-nez v0, :cond_4

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_4
    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int/2addr v12, v1

    :cond_6
    and-int/lit16 v0, v5, 0xc00

    move-object/from16 v4, p3

    if-nez v0, :cond_9

    and-int/lit16 v0, v5, 0x1000

    if-nez v0, :cond_7

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_7
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/16 v1, 0x400

    if-eqz v0, :cond_8

    const/16 v1, 0x800

    :cond_8
    or-int/2addr v12, v1

    :cond_9
    and-int/lit16 v0, v5, 0x6000

    move-object/from16 v6, p4

    if-nez v0, :cond_b

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_a

    const/16 v1, 0x4000

    :cond_a
    or-int/2addr v12, v1

    :cond_b
    const/high16 v0, 0x30000

    and-int/2addr v0, v5

    move-object/from16 v7, p5

    if-nez v0, :cond_d

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_c

    const/high16 v1, 0x20000

    :cond_c
    or-int/2addr v12, v1

    :cond_d
    const/high16 v0, 0x180000

    and-int/2addr v0, v5

    move-object/from16 v5, p6

    if-nez v0, :cond_f

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_e

    const/high16 v1, 0x100000

    :cond_e
    or-int/2addr v12, v1

    :cond_f
    const v0, 0x92493

    and-int/2addr v0, v12

    const/4 v1, 0x0

    const v2, 0x92492

    if-eq v0, v2, :cond_10

    const/4 v1, 0x1

    :cond_10
    and-int/lit8 v0, v12, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_1e

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v10, v9, :cond_11

    const/4 v0, 0x0

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v10

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11
    check-cast v10, Lh9/c6;

    invoke-static {v3, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v16

    invoke-static {v4, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v17

    invoke-static {v6, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v18

    shr-int/lit8 v21, v12, 0xf

    invoke-static {v7, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v19

    and-int/lit8 v3, v12, 0xe

    const/4 v0, 0x0

    const/4 v7, 0x4

    if-ne v3, v7, :cond_12

    const/4 v0, 0x1

    :cond_12
    and-int/lit8 v4, v12, 0x70

    const/4 v1, 0x0

    const/16 v6, 0x20

    if-ne v4, v6, :cond_13

    const/4 v1, 0x1

    :cond_13
    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_14

    if-ne v11, v9, :cond_15

    :cond_14
    new-instance v11, Le02/k;

    move-object v13, v11

    move-object/from16 v14, p0

    move-object/from16 v15, p1

    move-object/from16 v20, v10

    invoke-direct/range {v13 .. v20}, Le02/k;-><init>(Le56/b3;Lp69/b;Lh9/c6;Lh9/c6;Lh9/c6;Lh9/c6;Lh9/c6;)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_15
    check-cast v11, Lp69/j;

    and-int/lit8 v0, v21, 0x70

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v5, v11, v8, v0}, Li9/d;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v10}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le02/c;

    const/4 v13, 0x0

    if-nez v2, :cond_16

    const v0, 0x1cf0684e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_16
    const v0, 0x1cf0684f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v2}, Le02/c;->B()Ld14/h;

    move-result-object v11

    const/4 v0, 0x0

    if-ne v3, v7, :cond_17

    const/4 v0, 0x1

    :cond_17
    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const v1, 0xe000

    and-int/2addr v1, v12

    const/4 v3, 0x0

    const/16 v5, 0x4000

    if-ne v1, v5, :cond_18

    const/4 v3, 0x1

    :cond_18
    or-int/2addr v0, v3

    const/4 v1, 0x0

    if-ne v4, v6, :cond_19

    const/4 v1, 0x1

    :cond_19
    or-int/2addr v0, v1

    const/high16 v1, 0x70000

    and-int/2addr v1, v12

    const/4 v3, 0x0

    const/high16 v4, 0x20000

    if-ne v1, v4, :cond_1a

    const/4 v3, 0x1

    :cond_1a
    or-int/2addr v3, v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v3, :cond_1b

    if-ne v0, v9, :cond_1c

    :cond_1b
    new-instance v0, Ld44/fh;

    move-object/from16 v1, p0

    move-object/from16 v3, p4

    move-object/from16 v4, p1

    move-object/from16 v5, p5

    move-object v6, v10

    const/16 v7, 0xc

    invoke-direct/range {v0 .. v7}, Ld44/fh;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1c
    check-cast v0, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_1d

    new-instance v7, Ld98/ds6;

    const/16 v1, 0x17

    invoke-direct {v7, v10, v1}, Ld98/ds6;-><init>(Lh9/c6;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1d
    check-cast v7, Lp69/b;

    shr-int/lit8 v1, v12, 0x3

    and-int/lit8 v1, v1, 0x70

    or-int/lit16 v9, v1, 0xc00

    move-object v4, v11

    move-object/from16 v5, p2

    move-object v6, v0

    invoke-static/range {v4 .. v9}, Lcom/anthropic/claude/chat/bottomsheet/model/b;->C(Ld14/h;Ljava/util/Set;Lp69/g;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_1e
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1f

    new-instance v22, Ld2/bb;

    move/from16 v24, p8

    const/16 v23, 0x10

    invoke-direct/range {v22 .. v31}, Ld2/bb;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v22

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1f
    return-void
.end method

.method public static final C(Ld14/h;Ljava/util/Set;Lp69/g;Lp69/b;Lh9/m;I)V
    .locals 11

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x626d3628

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    move/from16 v1, p5

    .line 10
    .line 11
    invoke-static {p4, p0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {p4, p1, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {p4, p2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {p4, p3, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 24
    .line 25
    .line 26
    move-result v9

    .line 27
    invoke-static {p4, v9}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    iget-object v5, p0, Ld14/h;->D:Ld14/b;

    .line 34
    .line 35
    if-eqz v5, :cond_0

    .line 36
    .line 37
    iget-object v0, v5, Ld14/b;->B:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    iget-object v0, v5, Ld14/b;->C:Ld14/f;

    .line 46
    .line 47
    invoke-interface {p1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_1

    .line 52
    .line 53
    :cond_0
    const/4 v5, 0x0

    .line 54
    :cond_1
    iget-object v8, p0, Ld14/h;->B:Ljava/lang/String;

    .line 55
    .line 56
    if-nez v8, :cond_2

    .line 57
    .line 58
    const-string v8, ""

    .line 59
    .line 60
    :cond_2
    iget-object v10, p0, Ld14/h;->C:Ljava/lang/String;

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    const/4 v4, 0x0

    .line 64
    const/16 v6, 0xe

    .line 65
    .line 66
    if-nez v5, :cond_3

    .line 67
    .line 68
    const v0, 0x316b245

    .line 69
    .line 70
    .line 71
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 72
    .line 73
    .line 74
    new-instance v0, Lg90/r;

    .line 75
    .line 76
    const v1, 0x7f1412c1

    .line 77
    .line 78
    .line 79
    invoke-static {v1, p4}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    move-object v5, p3

    .line 84
    const/4 v2, 0x0

    .line 85
    invoke-direct/range {v0 .. v6}, Lg90/r;-><init>(Ljava/lang/String;Lg90/q;ZZLp69/b;I)V

    .line 86
    .line 87
    .line 88
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {p4, v3}, Lh9/bf;->Z(Z)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    const v0, 0x3189857

    .line 97
    .line 98
    .line 99
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 100
    .line 101
    .line 102
    iget-object v1, v5, Ld14/b;->B:Ljava/lang/String;

    .line 103
    .line 104
    const/16 v0, 0x100

    .line 105
    .line 106
    invoke-static {v9, v0}, Lg51/r;->D(II)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    invoke-virtual {p4, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    or-int/2addr v0, v7

    .line 115
    new-instance v7, Le00/fm;

    .line 116
    .line 117
    const/16 v2, 0xb

    .line 118
    .line 119
    invoke-direct {v7, p2, v5, v2}, Le00/fm;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 120
    .line 121
    .line 122
    invoke-static {p4, v0, v7}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    check-cast v5, Lp69/b;

    .line 127
    .line 128
    new-instance v0, Lg90/r;

    .line 129
    .line 130
    const/4 v2, 0x0

    .line 131
    invoke-direct/range {v0 .. v6}, Lg90/r;-><init>(Ljava/lang/String;Lg90/q;ZZLp69/b;I)V

    .line 132
    .line 133
    .line 134
    new-instance v1, Lg90/r;

    .line 135
    .line 136
    const v2, 0x7f1412b5

    .line 137
    .line 138
    .line 139
    invoke-static {v2, p4}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    sget-object v3, Lg90/q;->CK:Lg90/q;

    .line 144
    .line 145
    move-object v6, p3

    .line 146
    const/4 v5, 0x0

    .line 147
    const/16 v7, 0xc

    .line 148
    .line 149
    invoke-direct/range {v1 .. v7}, Lg90/r;-><init>(Ljava/lang/String;Lg90/q;ZZLp69/b;I)V

    .line 150
    .line 151
    .line 152
    filled-new-array {v0, v1}, [Lg90/r;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {p4, v4}, Lh9/bf;->Z(Z)V

    .line 161
    .line 162
    .line 163
    :goto_0
    shr-int/lit8 v0, v9, 0x9

    .line 164
    .line 165
    and-int/lit8 v9, v0, 0xe

    .line 166
    .line 167
    move-object v0, p3

    .line 168
    move-object v1, v8

    .line 169
    move-object v4, v10

    .line 170
    move-object v8, p4

    .line 171
    const/4 v3, 0x0

    .line 172
    const/4 v5, 0x0

    .line 173
    const/4 v6, 0x0

    .line 174
    const/4 v7, 0x0

    .line 175
    const/16 v10, 0xe8

    .line 176
    .line 177
    invoke-static/range {v0 .. v10}, Lg90/d2;->D(Lp69/b;Ljava/lang/String;Ljava/util/List;Lj6/w;Ljava/lang/String;IZLp69/j;Lh9/m;II)V

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_4
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 182
    .line 183
    .line 184
    :goto_1
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    if-eqz v0, :cond_5

    .line 189
    .line 190
    new-instance v10, Ld79/bg;

    .line 191
    .line 192
    move/from16 p4, p5

    .line 193
    .line 194
    const/16 p5, 0x15

    .line 195
    .line 196
    invoke-direct/range {v10 .. v16}, Ld79/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/b;IB)V

    .line 197
    .line 198
    .line 199
    iput-object v10, v0, Lh9/ct;->F:Lp69/j;

    .line 200
    .line 201
    :cond_5
    return-void
.end method

.method public static final D(Lp69/g;Lh14/h3;Lp69/b;Ljava/util/Set;Ljava/util/Set;Lp69/j;Lj6/w;Lp69/l;Lp69/g;ZLp69/b;Lp69/b;Lp69/g;Lp69/k;Lh9/m;III)V
    .locals 31

    move-object/from16 v8, p14

    check-cast v8, Lh9/bf;

    const v0, -0x3580e9e9

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p15, 0x6

    move/from16 v12, p15

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v12, 0x2

    if-eqz v0, :cond_0

    const/4 v12, 0x4

    :cond_0
    or-int v12, v12, p15

    :cond_1
    and-int/lit8 v0, p15, 0x30

    move-object/from16 v13, p1

    if-nez v0, :cond_4

    and-int/lit8 v0, p15, 0x40

    if-nez v0, :cond_2

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v12, v1

    :cond_4
    move/from16 v3, p15

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_6

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int/2addr v12, v1

    :cond_6
    and-int/lit16 v0, v3, 0xc00

    if-nez v0, :cond_9

    and-int/lit16 v0, v3, 0x1000

    move-object/from16 v1, p3

    if-nez v0, :cond_7

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_7
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/16 v1, 0x400

    if-eqz v0, :cond_8

    const/16 v1, 0x800

    :cond_8
    or-int/2addr v12, v1

    :cond_9
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_c

    const v0, 0x8000

    and-int/2addr v0, v3

    move-object/from16 v1, p4

    if-nez v0, :cond_a

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_2

    :cond_a
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_2
    const/16 v1, 0x2000

    if-eqz v0, :cond_b

    const/16 v1, 0x4000

    :cond_b
    or-int/2addr v12, v1

    :cond_c
    const/high16 v0, 0x30000

    and-int/2addr v0, v3

    if-nez v0, :cond_e

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_d

    const/high16 v1, 0x20000

    :cond_d
    or-int/2addr v12, v1

    :cond_e
    const/high16 v0, 0x180000

    or-int/2addr v12, v0

    const/high16 v0, 0xc00000

    and-int/2addr v0, v3

    move/from16 v15, p17

    if-nez v0, :cond_11

    and-int/lit16 v0, v15, 0x80

    if-nez v0, :cond_f

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x800000

    if-nez v0, :cond_10

    :cond_f
    const/high16 v1, 0x400000

    :cond_10
    or-int/2addr v12, v1

    :cond_11
    and-int/lit16 v3, v15, 0x100

    const/high16 v14, 0x6000000

    if-eqz v3, :cond_12

    or-int/2addr v12, v14

    goto :goto_3

    :cond_12
    and-int v0, p15, v14

    if-nez v0, :cond_14

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_13

    const/high16 v1, 0x4000000

    :cond_13
    or-int/2addr v12, v1

    :cond_14
    :goto_3
    and-int/lit16 v4, v15, 0x200

    const/high16 v0, 0x30000000

    if-eqz v4, :cond_15

    or-int/2addr v12, v0

    goto :goto_4

    :cond_15
    and-int v0, p15, v0

    if-nez v0, :cond_17

    move/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_16

    const/high16 v1, 0x20000000

    :cond_16
    or-int/2addr v12, v1

    :cond_17
    :goto_4
    and-int/lit16 v5, v15, 0x400

    if-eqz v5, :cond_18

    or-int/lit8 v9, p16, 0x6

    goto :goto_5

    :cond_18
    and-int/lit8 v0, p16, 0x6

    move/from16 v9, p16

    if-nez v0, :cond_1a

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v9, 0x2

    if-eqz v0, :cond_19

    const/4 v9, 0x4

    :cond_19
    or-int v9, p16, v9

    :cond_1a
    :goto_5
    and-int/lit16 v6, v15, 0x800

    if-eqz v6, :cond_1b

    or-int/lit8 v9, v9, 0x30

    goto :goto_6

    :cond_1b
    and-int/lit8 v0, p16, 0x30

    if-nez v0, :cond_1d

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_1c

    const/16 v1, 0x20

    :cond_1c
    or-int/2addr v9, v1

    :cond_1d
    :goto_6
    and-int/lit16 v7, v15, 0x1000

    move/from16 v10, p16

    if-eqz v7, :cond_1e

    or-int/lit16 v9, v9, 0x180

    goto :goto_7

    :cond_1e
    and-int/lit16 v0, v10, 0x180

    if-nez v0, :cond_20

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1f

    const/16 v1, 0x100

    :cond_1f
    or-int/2addr v9, v1

    :cond_20
    :goto_7
    and-int/lit16 v11, v15, 0x2000

    if-eqz v11, :cond_21

    or-int/lit16 v9, v9, 0xc00

    goto :goto_8

    :cond_21
    and-int/lit16 v0, v10, 0xc00

    if-nez v0, :cond_23

    move-object/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_22

    const/16 v1, 0x800

    :cond_22
    or-int/2addr v9, v1

    :cond_23
    :goto_8
    const v0, 0x12492493

    and-int/2addr v0, v12

    const v1, 0x12492492

    if-ne v0, v1, :cond_24

    and-int/lit16 v0, v9, 0x493

    const/4 v1, 0x0

    const/16 v2, 0x492

    if-eq v0, v2, :cond_25

    :cond_24
    const/4 v1, 0x1

    :cond_25
    and-int/lit8 v0, v12, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_36

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p15, 0x1

    sget-object v10, Lh9/l;->B:Lh9/bs;

    const v1, -0x1c00001

    if-eqz v0, :cond_26

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_26

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int/lit16 v0, v15, 0x80

    if-eqz v0, :cond_30

    and-int/2addr v12, v1

    goto :goto_9

    :cond_26
    and-int/lit16 v0, v15, 0x80

    if-eqz v0, :cond_27

    and-int/2addr v12, v1

    sget-object p7, Le02/l;->CF:Le02/l;

    :cond_27
    if-eqz v3, :cond_29

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p8

    move-object/from16 v0, p8

    if-ne v0, v10, :cond_28

    sget-object p8, Le02/m;->CF:Le02/m;

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_28
    check-cast p8, Lp69/g;

    :cond_29
    if-eqz v4, :cond_2a

    const/16 p9, 0x0

    :cond_2a
    if-eqz v5, :cond_2b

    const/16 p10, 0x0

    :cond_2b
    if-eqz v6, :cond_2d

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p11

    move-object/from16 v0, p11

    if-ne v0, v10, :cond_2c

    new-instance p11, Ld37/db;

    move-object/from16 v0, p11

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, Ld37/db;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2c
    check-cast p11, Lp69/b;

    :cond_2d
    if-eqz v7, :cond_2f

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p12

    move-object/from16 v0, p12

    if-ne v0, v10, :cond_2e

    new-instance p12, Le00/cq;

    move-object/from16 v0, p12

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Le00/cq;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2e
    check-cast p12, Lp69/g;

    :cond_2f
    sget-object p6, Lj6/s;->CF:Lj6/s;

    if-eqz v11, :cond_30

    const/16 p13, 0x0

    :cond_30
    :goto_9
    invoke-virtual {v8}, Lh9/bf;->B0()V

    and-int/lit8 v0, v12, 0x70

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-eq v0, v2, :cond_32

    and-int/lit8 v0, v12, 0x40

    if-eqz v0, :cond_31

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_32

    :cond_31
    const/4 v1, 0x0

    :cond_32
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v1, :cond_33

    if-ne v0, v10, :cond_34

    :cond_33
    new-instance v0, Le00/fr;

    const-string v4, ""

    const-string v5, "a9d556a77c5a"

    move-object v2, v13

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x16

    invoke-direct/range {v0 .. v7}, Le00/fr;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_34
    check-cast v0, Lp70/m;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v10, :cond_35

    new-instance v11, Le00/cq;

    const/4 v1, 0x4

    invoke-direct {v11, v1}, Le00/cq;-><init>(B)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_35
    check-cast v11, Lp69/g;

    new-instance v16, Le02/g;

    move-object/from16 v17, p0

    move-object/from16 v18, p1

    move-object/from16 v19, p13

    move-object/from16 v20, p2

    move-object/from16 v21, v0

    move-object/from16 v22, p3

    move-object/from16 v23, p4

    move-object/from16 v24, p5

    move-object/from16 v25, p12

    move-object/from16 v26, p11

    move-object/from16 v27, p7

    move-object/from16 v28, p8

    move/from16 v29, p9

    invoke-direct/range {v16 .. v29}, Le02/g;-><init>(Lp69/g;Lh14/h3;Lp69/k;Lp69/b;Lp70/m;Ljava/util/Set;Ljava/util/Set;Lp69/j;Lp69/g;Lp69/b;Lp69/l;Lp69/g;Z)V

    shr-int/lit8 v0, v12, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/2addr v0, v14

    shr-int/lit8 v1, v12, 0xf

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    shl-int/lit8 v1, v9, 0x12

    const/high16 v2, 0x380000

    and-int/2addr v1, v2

    or-int v22, v0, v1

    move-object v9, v13

    move-object/from16 v10, p6

    move-object/from16 v15, p10

    move-object/from16 v17, v11

    move-object/from16 v20, v16

    move-object/from16 v21, v8

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x6bc

    invoke-static/range {v9 .. v24}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_a

    :cond_36
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_a
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_37

    new-instance v30, Le02/h;

    move/from16 p14, p15

    move/from16 p15, p16

    move/from16 p16, p17

    invoke-direct/range {v30 .. v47}, Le02/h;-><init>(Lp69/g;Lh14/h3;Lp69/b;Ljava/util/Set;Ljava/util/Set;Lp69/j;Lj6/w;Lp69/l;Lp69/g;ZLp69/b;Lp69/b;Lp69/g;Lp69/k;III)V

    move-object/from16 v1, v30

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_37
    return-void
.end method

.method public static final F(Lp69/g;Lh14/h3;Li9/d;Lh9/m;I)V
    .locals 9

    check-cast p3, Lh9/bf;

    const v0, 0x166329b6

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p4, 0x6

    move v3, p4

    if-nez v0, :cond_1

    invoke-virtual {p3, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int/2addr v3, p4

    :cond_1
    and-int/lit8 v0, p4, 0x30

    if-nez v0, :cond_4

    and-int/lit8 v0, p4, 0x40

    if-nez v0, :cond_2

    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v3, v1

    :cond_4
    and-int/lit16 v0, p4, 0x180

    if-nez v0, :cond_6

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int/2addr v3, v1

    :cond_6
    and-int/lit16 v0, v3, 0x93

    const/4 v1, 0x0

    const/16 v2, 0x92

    if-eq v0, v2, :cond_7

    const/4 v1, 0x1

    :cond_7
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {p3, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-virtual {p1}, Lh14/h3;->M()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination;

    move-object v0, v4

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination;

    invoke-static {v0}, Ld98/zs;->B7(Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination;)I

    move-result v0

    sget-object v5, Lh9/l;->B:Lh9/bs;

    sget-object v6, Lp51/b2;->B:Lp51/b2;

    const/4 v2, 0x0

    const/16 v7, 0x20

    if-eqz v0, :cond_c

    const v0, 0x3dbf5b52

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0x70

    if-eq v0, v7, :cond_8

    and-int/lit8 v0, v3, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_9

    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    :cond_8
    const/4 v1, 0x1

    :cond_9
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_a

    if-ne v3, v5, :cond_b

    :cond_a
    new-instance v3, Le00/bm;

    const/4 v0, 0x1

    invoke-direct {v3, p1, v0}, Le00/bm;-><init>(Lh14/h3;B)V

    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v3, Lp69/j;

    invoke-static {v6, v3, p3, v2}, Ld26/g;->D(Lp51/b2;Lp69/j;Lh9/bf;Z)Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_13

    new-instance v8, Le02/f;

    move p3, p4

    const/4 p4, 0x0

    invoke-direct/range {v8 .. v13}, Le02/f;-><init>(Lp69/g;Lh14/h3;Li9/d;IB)V

    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_c
    const v0, 0xa3fc1da

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, v2}, Lh9/bf;->Z(Z)V

    check-cast v4, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;

    invoke-virtual {v4}, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;->C()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p0, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Le56/b3;

    if-nez v4, :cond_11

    const v0, 0x3dc3d389

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0x70

    const/4 v1, 0x1

    if-eq v0, v7, :cond_e

    and-int/lit8 v0, v3, 0x40

    if-eqz v0, :cond_d

    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    :cond_d
    const/4 v1, 0x0

    :cond_e
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_f

    if-ne v3, v5, :cond_10

    :cond_f
    new-instance v3, Le00/bm;

    const/4 v0, 0x2

    invoke-direct {v3, p1, v0}, Le00/bm;-><init>(Lh14/h3;B)V

    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_10
    check-cast v3, Lp69/j;

    invoke-static {v6, v3, p3, v2}, Ld26/g;->D(Lp51/b2;Lp69/j;Lh9/bf;Z)Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_13

    new-instance v8, Le02/f;

    move p3, p4

    const/4 p4, 0x1

    invoke-direct/range {v8 .. v13}, Le02/f;-><init>(Lp69/g;Lh14/h3;Li9/d;IB)V

    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_11
    const v0, 0x3dc6376c

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, v2}, Lh9/bf;->Z(Z)V

    shr-int/lit8 v0, v3, 0x3

    and-int/lit8 v0, v0, 0x70

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p2, v4, p3, v0}, Li9/d;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_12
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_13

    new-instance v8, Le02/f;

    move p3, p4

    const/4 p4, 0x2

    invoke-direct/range {v8 .. v13}, Le02/f;-><init>(Lp69/g;Lh14/h3;Li9/d;IB)V

    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    :cond_13
    return-void
.end method

.method public static final G(Ljava/lang/String;)Lc70/s;
    .locals 3

    new-instance v0, Lc70/s;

    const-string v1, "model_picker"

    const/16 v2, 0x1c

    invoke-direct {v0, v1, p0, v2}, Lc70/s;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    return-object v0
.end method

.method public static final H(Ljava/lang/String;Lp69/g;Lh14/h3;ZLi9/d;)Lh14/d9;
    .locals 13

    new-instance v0, Lh14/d9;

    new-instance v1, Le00/c1;

    move-object/from16 v2, p4

    const/16 v3, 0x10

    invoke-direct {v1, p1, p2, v2, v3}, Le00/c1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v2, Li9/d;

    const v3, 0x599ff146

    const/4 v4, 0x1

    invoke-direct {v2, v3, v1, v4}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    move-object v1, p0

    move/from16 v8, p3

    move-object/from16 p3, v2

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 p0, 0x0

    const/4 p1, 0x0

    const/4 p2, 0x1

    const p4, 0x1ff7e

    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    return-object v0
.end method
