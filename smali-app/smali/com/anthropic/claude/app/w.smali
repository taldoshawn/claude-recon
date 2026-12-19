.class public abstract Lcom/anthropic/claude/app/w;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ld37/n;Lh9/m;I)V
    .locals 12

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, -0xbe1fe57

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p2, 0x6

    .line 10
    .line 11
    move v1, p2

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    and-int/lit8 v0, p2, 0x8

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    :goto_0
    const/4 v1, 0x2

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v1, 0x4

    .line 31
    :cond_1
    or-int/2addr v1, p2

    .line 32
    :cond_2
    and-int/lit8 v0, v1, 0x3

    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    const/4 v10, 0x2

    .line 36
    if-eq v0, v10, :cond_3

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    :cond_3
    and-int/lit8 v0, v1, 0x1

    .line 40
    .line 41
    invoke-virtual {p1, v2, v0}, Lh9/bf;->C1(ZI)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_b

    .line 46
    .line 47
    invoke-virtual {p0}, Ld37/n;->D()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v11, 0x0

    .line 52
    if-nez v0, :cond_4

    .line 53
    .line 54
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-eqz v3, :cond_c

    .line 59
    .line 60
    new-instance v0, Ld37/hq;

    .line 61
    .line 62
    invoke-direct {v0, p0, p2, v11}, Ld37/hq;-><init>(Ld37/n;IB)V

    .line 63
    .line 64
    .line 65
    :goto_1
    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    .line 66
    .line 67
    return-void

    .line 68
    :cond_4
    const-class v0, Ld37/hk;

    .line 69
    .line 70
    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    check-cast v5, Ld37/hk;

    .line 75
    .line 76
    iget-object v0, v5, Ld37/hk;->R:Lh9/cf;

    .line 77
    .line 78
    invoke-virtual {v0}, Lh9/cf;->N()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-lez v0, :cond_5

    .line 83
    .line 84
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    if-eqz v3, :cond_c

    .line 89
    .line 90
    new-instance v0, Ld37/hq;

    .line 91
    .line 92
    const/4 v1, 0x1

    .line 93
    invoke-direct {v0, p0, p2, v1}, Ld37/hq;-><init>(Ld37/n;IB)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_5
    const-class v0, Lg29/d;

    .line 98
    .line 99
    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    check-cast v6, Lg29/d;

    .line 104
    .line 105
    invoke-static {p1}, Ld5/t;->Z(Lh9/m;)Z

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    sget-object v8, Lh9/l;->B:Lh9/bs;

    .line 114
    .line 115
    if-ne v3, v8, :cond_6

    .line 116
    .line 117
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 118
    .line 119
    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :cond_6
    check-cast v3, Lh9/c6;

    .line 127
    .line 128
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    invoke-virtual {p1, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    invoke-virtual {p1, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    or-int/2addr v0, v1

    .line 141
    invoke-virtual {p1, v7}, Lh9/bf;->M(Z)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    or-int/2addr v0, v1

    .line 146
    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    if-nez v0, :cond_7

    .line 151
    .line 152
    if-ne v4, v8, :cond_8

    .line 153
    .line 154
    :cond_7
    new-instance v4, Ld37/hw;

    .line 155
    .line 156
    invoke-direct {v4, v6, v5, v7, v3}, Ld37/hw;-><init>(Lg29/d;Ld37/hk;ZLh9/c6;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    :cond_8
    check-cast v4, Lp69/j;

    .line 163
    .line 164
    invoke-static {p1, v9, v4}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 165
    .line 166
    .line 167
    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    check-cast v0, Ljava/lang/Boolean;

    .line 172
    .line 173
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_a

    .line 178
    .line 179
    const v0, 0x64a47daf

    .line 180
    .line 181
    .line 182
    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    if-ne v0, v8, :cond_9

    .line 190
    .line 191
    new-instance v0, Ld37/r;

    .line 192
    .line 193
    const/4 v1, 0x5

    .line 194
    invoke-direct {v0, v3, v1}, Ld37/r;-><init>(Lh9/c6;B)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    :cond_9
    check-cast v0, Lp69/b;

    .line 201
    .line 202
    move-object v4, p1

    .line 203
    const/4 v1, 0x1

    .line 204
    const/4 v2, 0x0

    .line 205
    const/4 v3, 0x0

    .line 206
    const/16 v5, 0x36

    .line 207
    .line 208
    const/16 v6, 0xc

    .line 209
    .line 210
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/app/w;->F(Lp69/b;ZLd37/n;Ld37/hk;Lh9/m;II)V

    .line 211
    .line 212
    .line 213
    :goto_2
    invoke-virtual {p1, v11}, Lh9/bf;->Z(Z)V

    .line 214
    .line 215
    .line 216
    goto :goto_3

    .line 217
    :cond_a
    const v0, 0x2fec3ef9

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    .line 221
    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_b
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 225
    .line 226
    .line 227
    :goto_3
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    if-eqz v3, :cond_c

    .line 232
    .line 233
    new-instance v0, Ld37/hq;

    .line 234
    .line 235
    invoke-direct {v0, p0, p2, v10}, Ld37/hq;-><init>(Ld37/n;IB)V

    .line 236
    .line 237
    .line 238
    goto/16 :goto_1

    .line 239
    .line 240
    :cond_c
    return-void
.end method

.method public static final C(ILh9/m;Ljava/util/List;Lp69/b;Lp69/g;)V
    .locals 36

    move-object/from16 v8, p1

    check-cast v8, Lh9/bf;

    const v0, 0x37ce8276

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v2, p2

    move/from16 v11, p0

    invoke-static {v8, v2, v11, v11}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v11, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v12, p4

    invoke-static {v8, v12, v11, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v13

    invoke-static {v8, v13}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_1

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Ld37/h2;

    invoke-virtual {v0}, Ld37/h2;->B39()Ljava/lang/String;

    move-result-object v0

    const-string v1, "close"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v4, Ld37/h2;

    and-int/lit8 v0, v13, 0xe

    const/4 v1, 0x4

    if-eq v0, v1, :cond_2

    and-int/lit8 v0, v13, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    sget-object v5, Lh9/l;->B:Lh9/bs;

    if-nez v1, :cond_4

    if-ne v9, v5, :cond_7

    :cond_4
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_5
    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ld37/h2;

    invoke-virtual {v1}, Ld37/h2;->B39()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_5

    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_6
    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v9, Ljava/util/List;

    move-object v3, v4

    if-nez v4, :cond_a

    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_8
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_9

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ld37/h2;

    invoke-virtual {v0}, Ld37/h2;->B39()Ljava/lang/String;

    move-result-object v0

    const-string v1, "back"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    :cond_9
    check-cast v3, Ld37/h2;

    :cond_a
    const/4 v7, 0x0

    if-eqz v3, :cond_b

    const v0, 0x7e37f555    # 6.113064E37f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x100

    invoke-static {v13, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld37/hm;

    invoke-direct {v1, v12, v3, v7}, Ld37/hm;-><init>(Lp69/g;Ld37/h2;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    const-string v1, "rippling-garden-close"

    const/4 v2, 0x6

    invoke-static {v1, v0, v8, v2}, Lf07/bv;->B(Ljava/lang/String;Lp69/b;Lh9/m;I)V

    :goto_1
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_b
    const v0, 0x48c7a1cc    # 408846.38f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_1

    :goto_2
    sget-object v3, Lj6/s;->CF:Lj6/s;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v3, v2}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    const/high16 v1, 0x42800000    # 64.0f

    invoke-static {v0, v1}, Le4/dn;->K(Lj6/w;F)Lj6/w;

    move-result-object v0

    const/high16 v1, 0x41400000    # 12.0f

    const/4 v6, 0x2

    invoke-static {v0, v1, v7, v6}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v6

    new-instance v0, Le4/m;

    new-instance v1, Lf62/bs;

    const/16 v10, 0x9

    invoke-direct {v1, v10}, Lf62/bs;-><init>(B)V

    const/high16 v10, 0x41000000    # 8.0f

    const/4 v14, 0x1

    invoke-direct {v0, v10, v14, v1}, Le4/m;-><init>(FZLe4/n;)V

    sget-object v1, Lj6/c;->JZ:Lj6/l;

    const/16 v10, 0x36

    invoke-static {v0, v1, v8, v10}, Le4/dc;->B(Le4/l;Lj6/f;Lh9/m;I)Le4/df;

    move-result-object v0

    invoke-static {v8, v6, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    sget-object v14, Lg98/d;->F:Lg98/c;

    iget-object v15, v14, Lg98/c;->Q:Lg98/d;

    const v0, 0x7f1412b4

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v16

    invoke-static {v8}, Lf07/t;->CF(Lh9/m;)Z

    move-result v17

    shl-int/lit8 v0, v13, 0x6

    and-int/lit16 v0, v0, 0x1c00

    move-object/from16 v18, p3

    move-object/from16 v21, v8

    move/from16 v22, v0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x30

    invoke-static/range {v15 .. v23}, Lg86/cl;->L(Lg98/d;Ljava/lang/String;ZLp69/b;Lj6/w;ZLh9/m;II)V

    new-instance v0, Le4/cj;

    const/4 v6, 0x1

    invoke-direct {v0, v2, v6}, Le4/cj;-><init>(FZ)V

    invoke-static {v0, v8}, Le4/q;->F(Lj6/w;Lh9/m;)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_c

    if-ne v10, v5, :cond_d

    :cond_c
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v10

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v10, Lh9/c6;

    invoke-static {v8}, Lk51/b4;->BD(Lh9/m;)Lk51/fj;

    move-result-object v24

    invoke-interface {v10}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    move-object/from16 v1, v24

    invoke-virtual {v1, v0, v8, v7}, Lk51/fj;->C(ZLh9/m;I)Lj6/w;

    move-result-object v0

    sget-object v1, Lj6/c;->CF:Lj6/m;

    invoke-static {v1, v7}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    iget-object v15, v14, Lg98/c;->DL:Lg98/d;

    const v0, 0x7f1412bf

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v16

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/lit8 v17, v0, 0x1

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld37/hn;

    invoke-direct {v1, v9, v10, v7}, Ld37/hn;-><init>(Ljava/util/List;Lh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/b;

    const/16 v22, 0x0

    invoke-static/range {v15 .. v23}, Lg86/cl;->L(Lg98/d;Ljava/lang/String;ZLp69/b;Lj6/w;ZLh9/m;II)V

    invoke-interface {v10}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v16

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld37/c9;

    const/4 v2, 0x4

    invoke-direct {v1, v10, v2}, Ld37/c9;-><init>(Lh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/b;

    new-instance v18, Lb63/k;

    move-object/from16 v0, v18

    invoke-direct {v0, v9, v12, v2}, Lb63/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v0, Ld2/w;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Ld2/w;-><init>(B)V

    invoke-static {v8, v0}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v3, v0}, Lg90/d2;->BB(Lj6/w;Lp69/g;)Lj6/w;

    move-result-object v30

    move-object/from16 v32, v8

    const-wide/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const v35, 0x1bf78

    invoke-static/range {v16 .. v35}, Lh03/bw;->B(ZLp69/b;Lp69/j;Lh03/b9;JLk3/c1;Ld5/b5;Lk51/fj;Ljava/lang/String;FZZZLj6/w;Lp69/k;Lh9/m;III)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    if-eqz v4, :cond_e

    const v0, 0xd4309c0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v2, v14, Lg98/c;->LB:Lg98/d;

    const v0, 0x7f1412b6

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v3

    const/16 v0, 0x100

    invoke-static {v13, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld37/hm;

    invoke-direct {v1, v12, v4, v6}, Ld37/hm;-><init>(Lp69/g;Ld37/h2;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    const/4 v4, 0x1

    const/4 v6, 0x0

    const/16 v9, 0x180

    const/16 v10, 0x30

    invoke-static/range {v2 .. v10}, Lg86/cl;->L(Lg98/d;Ljava/lang/String;ZLp69/b;Lj6/w;ZLh9/m;II)V

    :goto_3
    invoke-virtual/range {v32 .. v33}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_e
    const v0, -0x64dfdab8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_3

    :goto_4
    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_f
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_5
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_10

    new-instance v1, Ld37/hp;

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    invoke-direct {v1, v2, v3, v12, v11}, Ld37/hp;-><init>(Ljava/util/List;Lp69/b;Lp69/g;I)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_10
    return-void
.end method

.method public static final D(Lk3/b1;Lk3/bd;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x4d02522c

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
    invoke-static {p2, p1, p3, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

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
    if-eqz v0, :cond_2

    .line 22
    .line 23
    sget-object v0, Lj6/s;->CF:Lj6/s;

    .line 24
    .line 25
    const/high16 v1, 0x3f800000    # 1.0f

    .line 26
    .line 27
    invoke-static {v0, v1}, Le4/dn;->F(Lj6/w;F)Lj6/w;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v5, 0x0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    iget-wide v1, p0, Lk3/b1;->B:J

    .line 35
    .line 36
    sget-object v4, Lk3/k;->C:Lk3/bw;

    .line 37
    .line 38
    invoke-static {v0, v1, v2, v4}, Ld5/t;->K(Lj6/w;JLk3/c1;)Lj6/w;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-nez p1, :cond_0

    .line 43
    .line 44
    const v0, -0x15b663a0

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 48
    .line 49
    .line 50
    invoke-static {v2, p2}, Le4/q;->F(Lj6/w;Lh9/m;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, v5}, Lh9/bf;->Z(Z)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    const v0, -0x15b6611b

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 61
    .line 62
    .line 63
    sget-object v4, Lm1/b0;->CG:Lm1/z;

    .line 64
    .line 65
    shr-int/lit8 v0, v3, 0x3

    .line 66
    .line 67
    and-int/lit8 v0, v0, 0xe

    .line 68
    .line 69
    or-int/lit16 v7, v0, 0x6030

    .line 70
    .line 71
    move-object v0, p1

    .line 72
    move-object v6, p2

    .line 73
    const/4 v1, 0x0

    .line 74
    const/4 v3, 0x0

    .line 75
    const/16 v8, 0xe8

    .line 76
    .line 77
    invoke-static/range {v0 .. v8}, Ld5/t;->H(Lk3/bd;Ljava/lang/String;Lj6/w;Lj6/g;Lm1/b1;Lk3/b2;Lh9/m;II)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2, v5}, Lh9/bf;->Z(Z)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    if-eqz v3, :cond_3

    .line 89
    .line 90
    new-instance v0, Ld37/hv;

    .line 91
    .line 92
    invoke-direct {v0, p0, p1, p3, v5}, Ld37/hv;-><init>(Lk3/b1;Lk3/bd;IB)V

    .line 93
    .line 94
    .line 95
    :goto_0
    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    .line 96
    .line 97
    return-void

    .line 98
    :cond_2
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 99
    .line 100
    .line 101
    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    if-eqz v3, :cond_3

    .line 106
    .line 107
    new-instance v0, Ld37/hv;

    .line 108
    .line 109
    const/4 v1, 0x1

    .line 110
    invoke-direct {v0, p0, p1, p3, v1}, Ld37/hv;-><init>(Lk3/b1;Lk3/bd;IB)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    return-void
.end method

.method public static final F(Lp69/b;ZLd37/n;Ld37/hk;Lh9/m;II)V
    .locals 33

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, -0x54ecfc34

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move-object/from16 v10, p0

    invoke-static {v8, v10, v1, v1}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p6

    move/from16 v3, p1

    invoke-static {v8, v3, v1, v2, v0}, Lg51/d;->B6(Ljava/lang/Object;ZIII)I

    move-result v0

    move-object/from16 v3, p2

    invoke-static {v8, v3, v1, v2, v0}, Lg51/d;->HC(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v3, p3

    invoke-static {v8, v3, v1, v2, v0}, Lg51/d;->HG(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    and-int/lit16 v9, v3, -0x1f81

    goto :goto_1

    :cond_0
    and-int/lit8 v0, p6, 0x2

    if-eqz v0, :cond_1

    const/16 p1, 0x0

    :cond_1
    const-class v0, Ld37/n;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ld37/n;

    const-class v0, Ld37/hk;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ld37/hk;

    goto :goto_0

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B0()V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v5, Lh9/l;->B:Lh9/bs;

    move-object/from16 v14, p3

    if-ne v3, v5, :cond_2

    new-instance v3, Ld37/h9;

    xor-int/lit8 v0, p1, 0x1

    invoke-direct {v3, v14, v0}, Ld37/h9;-><init>(Ld37/hk;Z)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v3, Ld37/h9;

    invoke-virtual {v3}, Ld37/h9;->B()Ld37/h8;

    move-result-object v3

    invoke-static {v8}, Ld5/t;->Z(Lh9/m;)Z

    move-result v6

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v6}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lb72/g;

    const/4 v11, 0x2

    invoke-direct {v1, v3, v6, v11}, Lb72/g;-><init>(Ljava/lang/Object;ZB)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-virtual/range {p2 .. p2}, Ld37/n;->D()Ljava/lang/String;

    move-result-object v18

    const/4 v2, 0x0

    if-eqz v18, :cond_3

    if-nez p1, :cond_3

    const v0, 0x326189f7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/high16 v0, 0x43f00000    # 480.0f

    invoke-static {v0, v8}, Lk67/bc_;->BQ(FLh9/m;)Z

    move-result v0

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_3
    const v0, 0x19cfb9be

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    :goto_2
    if-eqz v0, :cond_4

    const v0, 0x3261935f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8, v2}, Lb06/l;->F(Lh9/m;I)V

    :goto_3
    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_4
    const v0, 0x19d11fd6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_3

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v5, :cond_5

    invoke-static {v8}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v4

    :cond_5
    check-cast v4, Lm3/cf;

    if-eqz p1, :cond_6

    const v0, 0x19d2d631    # 2.1800002E-23f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    const/4 v7, 0x0

    goto :goto_5

    :cond_6
    const v0, 0x3261a579

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld37/hr;

    invoke-direct {v1, v4, v2}, Ld37/hr;-><init>(Lm3/cf;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8}, Lb4/b;->B8(Lp69/g;Lh9/m;)Lp69/j;

    move-result-object v7

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    :goto_5
    iget-object v12, v14, Ld37/hk;->L:Ljava/lang/String;

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lb63/b;

    const/16 v13, 0x13

    invoke-direct {v1, v3, v13}, Lb63/b;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lp69/g;

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v0, :cond_7

    if-ne v15, v5, :cond_8

    :cond_7
    new-instance v15, Ld37/hz;

    invoke-direct {v15, v3, v7, v2}, Ld37/hz;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v15, Lp69/g;

    new-instance v0, Lc27/b2;

    invoke-direct {v0, v4, v3, v10, v11}, Lc27/b2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x2ec5e22e

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v16

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lb70/b4;

    const/4 v4, 0x6

    invoke-direct {v1, v3, v4}, Lb70/b4;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp70/m;

    check-cast v17, Lp69/b;

    new-instance v0, Ld37/hs;

    invoke-direct {v0, v6, v14, v2}, Ld37/hs;-><init>(ZLjava/lang/Object;B)V

    const v1, 0x3478f446

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v20

    invoke-virtual {v3}, Ld37/h8;->C()Lh43/bv;

    move-result-object v21

    invoke-virtual/range {p2 .. p2}, Ld37/n;->C()Z

    move-result v0

    if-nez v0, :cond_9

    const/16 v21, 0x0

    :cond_9
    shl-int/lit8 v0, v9, 0x9

    and-int/lit16 v0, v0, 0x1c00

    const/high16 v29, 0x36c30000

    or-int v29, v0, v29

    and-int/lit8 v0, v9, 0x70

    or-int/lit8 v30, v0, 0x8

    move-object/from16 v11, v18

    move-object v14, v10

    move/from16 v22, p1

    move-object/from16 v28, v8

    const/16 v18, 0x1

    const/16 v19, 0x1

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const v31, 0x1f000

    invoke-static/range {v11 .. v31}, Lh45/b3;->M(Ljava/lang/String;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/g;Lp69/k;Lp69/b;ZZLp69/j;Lh43/bv;ZLp25/f;Lg37/j;Ld57/b3;Lg30/h;Lj59/bf;Lh9/m;III)V

    goto :goto_6

    :cond_a
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_6
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v32, Ld37/ht;

    move/from16 p4, p5

    move/from16 p5, p6

    const/16 p6, 0x0

    invoke-direct/range {v32 .. v39}, Ld37/ht;-><init>(Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;IIB)V

    move-object/from16 v1, v32

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_b
    return-void
.end method

.method public static final G(Ljava/lang/String;)Ljava/util/List;
    .locals 7

    .line 1
    :try_start_0
    sget-object v0, Lq18/h;->B:Lb64/q;

    .line 2
    .line 3
    invoke-static {v0}, Lh47/d;->BJ(Lb64/q;)Lq14/w;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    new-instance v0, Lq13/g;

    .line 8
    .line 9
    invoke-static {}, Lc00/h;->B2()Lg51/n;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v0, v1, v2}, Lq13/g;-><init>(Lq09/d;B)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v3, v0, p0}, Lq14/c;->B(Lq09/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    new-instance v3, Lp51/l;

    .line 26
    .line 27
    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    instance-of v0, v3, Lp51/l;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    sget-object v3, Lp52/b9;->CF:Lp52/b9;

    .line 35
    .line 36
    :cond_0
    check-cast v3, Ljava/lang/Iterable;

    .line 37
    .line 38
    new-instance p0, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    :cond_1
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Ld37/h2;

    .line 58
    .line 59
    invoke-virtual {v0}, Ld37/h2;->getTitle()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1}, Lk33/b1;->BH(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const/4 v2, 0x0

    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    const/16 v2, 0x28

    .line 71
    .line 72
    invoke-static {v1, v2}, Lk67/bc_;->BM(Ljava/lang/String;I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-static {v0, v1}, Ld37/h2;->B38(Ld37/h2;Ljava/lang/String;)Ld37/h2;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    :cond_2
    if-eqz v2, :cond_1

    .line 81
    .line 82
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    new-instance v5, Ljava/util/HashSet;

    .line 87
    .line 88
    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 89
    .line 90
    .line 91
    new-instance v4, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    const/4 v3, 0x0

    .line 101
    :cond_4
    :goto_2
    if-ge v3, v6, :cond_5

    .line 102
    .line 103
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    add-int/lit8 v3, v3, 0x1

    .line 108
    .line 109
    move-object v1, v0

    .line 110
    check-cast v1, Ld37/h2;

    .line 111
    .line 112
    invoke-virtual {v1}, Ld37/h2;->getId()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v5, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_4

    .line 121
    .line 122
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_5
    const/16 v0, 0x8

    .line 127
    .line 128
    invoke-static {v4, v0}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    return-object v0
.end method
