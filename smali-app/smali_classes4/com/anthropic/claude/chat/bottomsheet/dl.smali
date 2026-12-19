.class public abstract Lcom/anthropic/claude/chat/bottomsheet/dl;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ld98/mm;Le32/k0;Lp69/b;Lh9/bf;)V
    .locals 26

    .line 1
    const-class v0, Lg62/c;

    .line 2
    .line 3
    move-object/from16 v8, p3

    .line 4
    .line 5
    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v16

    .line 9
    check-cast v16, Lg62/c;

    .line 10
    .line 11
    invoke-virtual/range {p0 .. p0}, Ld98/mm;->T8()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v8, v3}, Lh9/bf;->M(Z)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    move-object/from16 v2, p2

    .line 24
    .line 25
    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    or-int/2addr v0, v1

    .line 30
    new-instance v1, Ld68/kr;

    .line 31
    .line 32
    const/4 v5, 0x4

    .line 33
    invoke-direct {v1, v3, v2, v5}, Ld68/kr;-><init>(ZLp69/b;B)V

    .line 34
    .line 35
    .line 36
    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lp69/j;

    .line 41
    .line 42
    invoke-static {v8, v4, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 43
    .line 44
    .line 45
    const/4 v13, 0x0

    .line 46
    if-eqz v3, :cond_3

    .line 47
    .line 48
    const v0, 0x1050f37e

    .line 49
    .line 50
    .line 51
    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lk51/bl;->B:Lh9/b7;

    .line 55
    .line 56
    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v10

    .line 60
    check-cast v10, Lk51/bk;

    .line 61
    .line 62
    invoke-static/range {p3 .. p3}, Lk51/l;->BG(Lh9/m;)Lp69/b;

    .line 63
    .line 64
    .line 65
    move-result-object v11

    .line 66
    move-object/from16 v9, p0

    .line 67
    .line 68
    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    move-object/from16 v2, p1

    .line 73
    .line 74
    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    or-int/2addr v0, v1

    .line 79
    new-instance v1, Ld98/p3;

    .line 80
    .line 81
    const/4 v3, 0x2

    .line 82
    invoke-direct {v1, v9, v2, v3}, Ld98/p3;-><init>(Ld98/mm;Le32/k0;B)V

    .line 83
    .line 84
    .line 85
    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v14

    .line 89
    check-cast v14, Lp69/b;

    .line 90
    .line 91
    iget-object v0, v9, Ld98/mm;->S5:Le98/x;

    .line 92
    .line 93
    const/4 v15, 0x0

    .line 94
    if-eqz v0, :cond_0

    .line 95
    .line 96
    const/4 v15, 0x1

    .line 97
    :cond_0
    iget-object v2, v9, Ld98/mm;->BB3:Le92/jx;

    .line 98
    .line 99
    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v12

    .line 103
    new-instance v0, Le00/h5;

    .line 104
    .line 105
    const-string v4, ""

    .line 106
    .line 107
    const-string v5, "fba88735a109"

    .line 108
    .line 109
    const/4 v1, 0x1

    .line 110
    const/4 v3, 0x0

    .line 111
    const/4 v6, 0x0

    .line 112
    const/4 v7, 0x3

    .line 113
    invoke-direct/range {v0 .. v7}, Le00/h5;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 114
    .line 115
    .line 116
    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v17

    .line 120
    check-cast v17, Lp70/m;

    .line 121
    .line 122
    check-cast v17, Lp69/g;

    .line 123
    .line 124
    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    or-int/2addr v0, v1

    .line 133
    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    or-int/2addr v0, v1

    .line 138
    new-instance v1, Le0/cv;

    .line 139
    .line 140
    const/16 v2, 0xd

    .line 141
    .line 142
    invoke-direct {v1, v10, v9, v11, v2}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 143
    .line 144
    .line 145
    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v18

    .line 149
    check-cast v18, Lp69/g;

    .line 150
    .line 151
    invoke-virtual/range {p0 .. p0}, Ld98/mm;->RX()Z

    .line 152
    .line 153
    .line 154
    move-result v19

    .line 155
    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v11

    .line 159
    new-instance v0, Le00/dz;

    .line 160
    .line 161
    const-string v4, ""

    .line 162
    .line 163
    const-string v5, "a20d40657c3b"

    .line 164
    .line 165
    move-object v2, v9

    .line 166
    const/4 v1, 0x2

    .line 167
    const/4 v6, 0x1

    .line 168
    const/4 v7, 0x2

    .line 169
    invoke-direct/range {v0 .. v7}, Le00/dz;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 170
    .line 171
    .line 172
    invoke-static {v8, v11, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v20

    .line 176
    check-cast v20, Lp70/m;

    .line 177
    .line 178
    check-cast v20, Lp69/j;

    .line 179
    .line 180
    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v11

    .line 184
    new-instance v0, Le00/fr;

    .line 185
    .line 186
    const-string v4, ""

    .line 187
    .line 188
    const-string v5, "e4674225423b"

    .line 189
    .line 190
    const/4 v1, 0x0

    .line 191
    const/4 v6, 0x0

    .line 192
    const/16 v7, 0xe

    .line 193
    .line 194
    invoke-direct/range {v0 .. v7}, Le00/fr;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 195
    .line 196
    .line 197
    invoke-static {v8, v11, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v21

    .line 201
    check-cast v21, Lp70/m;

    .line 202
    .line 203
    check-cast v21, Lp69/b;

    .line 204
    .line 205
    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    or-int/2addr v0, v1

    .line 214
    invoke-virtual/range {p3 .. p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    if-nez v0, :cond_1

    .line 219
    .line 220
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 221
    .line 222
    if-ne v3, v0, :cond_2

    .line 223
    .line 224
    :cond_1
    new-instance v3, Ld37/hz;

    .line 225
    .line 226
    const/16 v0, 0x1d

    .line 227
    .line 228
    invoke-direct {v3, v9, v10, v0}, Ld37/hz;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    :cond_2
    check-cast v3, Lp69/g;

    .line 235
    .line 236
    move-object/from16 v22, p2

    .line 237
    .line 238
    move-object/from16 v23, v3

    .line 239
    .line 240
    move-object/from16 v24, p3

    .line 241
    .line 242
    const/16 v25, 0x0

    .line 243
    .line 244
    invoke-static/range {v14 .. v25}, Ld72/ns;->G(Lp69/b;ZLg62/c;Lp69/g;Lp69/g;ZLp69/j;Lp69/b;Lp69/b;Lp69/g;Lh9/m;I)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :cond_3
    const v0, 0x1072b8bd

    .line 252
    .line 253
    .line 254
    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    .line 258
    .line 259
    .line 260
    return-void
.end method

.method public static final C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;Ld98/mm;Ll08/j;Lh9/bf;)V
    .locals 29

    move-object/from16 v9, p1

    iget-object v0, v9, Ld98/mm;->Q2:Le92/dl;

    move-object/from16 v22, v0

    iget-object v11, v9, Ld98/mm;->BB9:Le25/m;

    move-object/from16 v10, p0

    iget-object v3, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;->C:Lc84/r;

    sget-object v20, Lc84/r;->K1:Lc84/r;

    if-eqz v3, :cond_1

    iget-boolean v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;->D:Z

    if-eqz v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-nez v3, :cond_2

    :cond_1
    move-object/from16 v3, v20

    :cond_2
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v13, v11, Le25/m;->B:Lc09/b6;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/16 v1, 0xa

    if-eq v0, v1, :cond_3

    invoke-virtual {v11}, Le25/m;->D()Z

    move-result v3

    goto :goto_0

    :cond_3
    invoke-virtual {v11}, Le25/m;->B()Z

    move-result v3

    :goto_0
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    move-object/from16 v8, p3

    invoke-virtual {v8, v3}, Lh9/bf;->M(Z)Z

    move-result v0

    move-object/from16 v12, p2

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/db;

    invoke-direct {v1, v3, v12}, Lcom/anthropic/claude/chat/bottomsheet/db;-><init>(ZLl08/j;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v4, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    iget-object v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;->B:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-static {v9, v0, v8, v1}, Ld72/nh;->BZ(Ld98/mm;Ljava/lang/String;Lh9/m;I)Ld98/d07;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Lcom/anthropic/claude/chat/bottomsheet/dc;

    invoke-direct {v2, v0}, Lcom/anthropic/claude/chat/bottomsheet/dc;-><init>(Ld98/d07;)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/j;

    invoke-static {v8, v0, v1}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    iget-object v0, v9, Ld98/mm;->NH:Ld98/b50;

    iget-object v14, v0, Ld98/b50;->B:Lk26/g;

    instance-of v0, v14, Lk26/c;

    if-eqz v0, :cond_5

    invoke-virtual/range {p1 .. p1}, Ld98/mm;->QH()Lc84/j;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    iget-object v1, v0, Lc84/j;->B:Ljava/lang/String;

    :cond_4
    const/4 v14, 0x0

    if-eqz v1, :cond_5

    new-instance v14, Lk32/bp;

    invoke-direct {v14, v1}, Lk32/bp;-><init>(Ljava/lang/String;)V

    :cond_5
    invoke-virtual/range {v22 .. v22}, Le92/dl;->K()Z

    move-result v15

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v7

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/dd;

    const-string v5, "c1bebb4ca5f4"

    const-string v4, ""

    move-object v2, v12

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp70/m;

    check-cast v17, Lp69/b;

    move-object/from16 v18, p3

    const/16 v16, 0x0

    const/16 v19, 0x180

    invoke-static/range {v14 .. v19}, Ld72/nt;->F(Ljava/lang/Object;ZZLp69/b;Lh9/m;I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p3 .. p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    sget-object v4, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_6

    if-ne v7, v4, :cond_7

    :cond_6
    new-instance v0, Ld98/qg;

    const/16 v1, 0x1a

    invoke-direct {v0, v9, v1}, Ld98/qg;-><init>(Ld98/mm;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v7

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v7, Lh9/dq;

    iget-object v15, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;->B:Ljava/lang/String;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p3 .. p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-nez v0, :cond_8

    if-ne v14, v4, :cond_9

    :cond_8
    new-instance v14, Lcom/anthropic/claude/chat/bottomsheet/df;

    invoke-direct {v14, v11}, Lcom/anthropic/claude/chat/bottomsheet/df;-><init>(Le25/m;)V

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v14, Le25/j;

    iget-object v2, v9, Ld98/mm;->BB9:Le25/m;

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/dg;

    const-string v5, "b158b2eb58f7"

    const-string v4, ""

    const/4 v1, 0x1

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v8, v9, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp70/m;

    check-cast v17, Lp69/g;

    iget-object v0, v11, Le25/m;->P:Ld94/c3;

    invoke-virtual {v0}, Ld94/c3;->get()Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Le25/t;

    if-eqz v18, :cond_a

    iget-object v0, v13, Lc09/b6;->CL:Ljava/lang/Object;

    check-cast v0, Le92/f8;

    invoke-virtual {v0}, Le92/f8;->G()Lf60/db;

    move-result-object v0

    invoke-interface {v0}, Lf60/db;->M()Lf88/f1;

    move-result-object v0

    if-eqz v0, :cond_a

    iget-object v0, v0, Lf88/f1;->B2:Lf88/m3;

    if-eqz v0, :cond_a

    iget-boolean v0, v0, Lf88/m3;->H:Z

    if-eq v0, v1, :cond_b

    :cond_a
    const/16 v18, 0x0

    :cond_b
    invoke-virtual {v11}, Le25/m;->C()Ljava/util/Set;

    move-result-object v19

    iget-object v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;->C:Lc84/r;

    if-eqz v0, :cond_c

    move-object/from16 v20, v0

    :cond_c
    invoke-interface {v7}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v21

    invoke-virtual/range {v22 .. v22}, Le92/dl;->K()Z

    move-result v0

    xor-int/lit8 v22, v0, 0x1

    iget-boolean v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;->D:Z

    move/from16 v23, v0

    iget-object v0, v13, Lc09/b6;->CL:Ljava/lang/Object;

    check-cast v0, Le92/f8;

    sget-object v1, Lf88/dz;->KG:Lf88/dz;

    invoke-virtual {v0, v1}, Le92/f8;->B(Lf88/dz;)Z

    move-result v24

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld45/cr;

    const/16 v2, 0x16

    invoke-direct {v1, v12, v2}, Ld45/cr;-><init>(Ll08/j;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v25

    check-cast v25, Lp69/b;

    move-object/from16 v16, v14

    move-object/from16 v26, p3

    const/16 v27, 0x0

    const/16 v28, 0x0

    invoke-static/range {v15 .. v28}, Le25/h;->B(Ljava/lang/String;Le25/j;Lp69/g;Le25/t;Ljava/util/Set;Lc84/r;ZZZZLp69/b;Lh9/m;II)V

    return-void
.end method

.method public static final D(Ld98/mm;Ll08/j;Lp69/b;Lp69/b;Lh9/bf;)V
    .locals 29

    move-object/from16 v8, p4

    const v0, -0x418f2b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lj93/br;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v3, v9, :cond_0

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v22, 0x0

    if-eqz v0, :cond_d

    const v0, 0x32d1c728

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v14, Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage$Closed;

    new-instance v0, Le00/fr;

    const-string v4, ""

    const-string v5, "c1bebb4ca5f4"

    move-object/from16 v2, p1

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    const/16 v7, 0x10

    invoke-direct/range {v0 .. v7}, Le00/fr;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    const-class v1, Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v1

    sget-object v16, Lh14/g1;->G:Lh14/h9;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v9, :cond_1

    sget-object v12, Le00/bn;->CN:Le00/bn;

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v12, Lp69/g;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v9, :cond_2

    sget-object v13, Le00/bk;->CN:Le00/bk;

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v13, Lp69/b;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_3

    sget-object v3, Le00/bk;->CP:Le00/bk;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v3, Lp69/b;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v9, :cond_4

    new-instance v6, Ld98/bf4;

    const/4 v2, 0x6

    invoke-direct {v6, v14, v2}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v6, Lp69/b;

    move-object v5, v14

    move-object v7, v8

    const/4 v2, 0x1

    const/4 v4, 0x0

    invoke-static/range {v1 .. v7}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v11

    const v2, 0x7cdbfbe3

    invoke-virtual {v8, v2}, Lh9/bf;->CD(I)V

    const/16 v2, 0x8

    const/4 v3, 0x2

    invoke-static {v11, v15, v8, v2, v3}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    invoke-static {v1, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v2, :cond_5

    if-ne v10, v9, :cond_6

    :cond_5
    new-instance v10, Ld99/bc_;

    const/4 v2, 0x4

    invoke-direct {v10, v4, v11, v14, v2}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v10, Lp69/b;

    const v2, -0x28de18e5

    invoke-static {v2, v15, v8}, Le8/l;->M(IZLh9/bf;)Ljava/lang/Object;

    move-result-object v15

    const/4 v6, 0x0

    if-ne v15, v9, :cond_7

    invoke-static {v6, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v15

    :cond_7
    check-cast v15, Lh9/cf;

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v9, :cond_8

    invoke-static/range {v17 .. v17}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v2

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v2, Lh9/c6;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v5, v3

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v5, :cond_9

    if-ne v3, v9, :cond_a

    :cond_9
    new-instance v3, Ld37/b8;

    const/4 v5, 0x6

    invoke-direct {v3, v10, v5}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v3, Lp69/b;

    new-instance v25, Ld38/gf;

    move-object/from16 v5, v25

    const/16 v7, 0x13

    invoke-direct {v5, v10, v0, v7}, Ld38/gf;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v18, Lh14/gz;->CG:Lh14/gz;

    move-object v14, v11

    move-object/from16 v19, v12

    move-object v12, v2

    move-object/from16 v21, v13

    move-object v13, v1

    move-object/from16 v23, v4

    move-object/from16 v24, v3

    move-object/from16 v26, p4

    const/16 v20, 0x0

    const/16 v27, 0xe06

    const/16 v28, 0x0

    invoke-static/range {v12 .. v28}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p4 .. p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_b

    if-ne v12, v9, :cond_c

    :cond_b
    new-instance v12, Lh14/h3;

    move-object v0, v12

    move-object v1, v11

    move-object v3, v15

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v12, Lh14/h3;

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_d
    const v0, 0x32d44c39

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v12, 0x0

    :goto_0
    invoke-virtual/range {p0 .. p0}, Ld98/mm;->SB()Ld98/cc1;

    move-result-object v9

    sget-object v6, Lp51/b2;->B:Lp51/b2;

    const/4 v15, 0x0

    if-nez v9, :cond_f

    const/4 v0, 0x0

    if-eqz v12, :cond_e

    invoke-virtual {v12}, Lh14/h3;->G()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage;

    :cond_e
    sget-object v1, Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage$LocalDevices;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/LinkedComputerPage$LocalDevices;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    const v0, 0x32d7d48d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v2, p2

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/jg;

    invoke-direct {v1, v2, v15}, Le00/jg;-><init>(Lp69/b;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v6, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_1

    :cond_f
    const v0, 0x32db0e0c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v4, p0

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/m9;

    const/4 v2, 0x5

    invoke-direct {v1, v4, v2}, Ld98/m9;-><init>(Ld98/mm;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8}, Lf07/bs;->F(Lp69/g;Lh9/m;)V

    sget-object v0, Lj08/h;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj08/g;

    const-class v0, Le09/l;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le09/l;

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Ld98/dq8;

    const/16 v5, 0xe

    invoke-direct {v2, v0, v5}, Ld98/dq8;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp69/g;

    move-object/from16 v13, p1

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, p3

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int v7, v1, v0

    new-instance v0, Ld99/d;

    move-object v1, v13

    move-object v2, v4

    move-object/from16 v4, p3

    const/4 v5, 0x6

    invoke-direct/range {v0 .. v5}, Ld99/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lp69/j;

    if-nez v12, :cond_11

    const v0, 0x32e5bcd4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    if-nez v9, :cond_10

    invoke-static {v8, v15, v15, v15}, Lh0/ct;->B5(Lh9/bf;ZZZ)V

    return-void

    :cond_10
    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v12

    new-instance v0, Le00/fr;

    const-string v4, ""

    const-string v5, "c1bebb4ca5f4"

    move-object v2, v13

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    const/16 v7, 0xf

    invoke-direct/range {v0 .. v7}, Le00/fr;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp70/m;

    check-cast v3, Lp69/b;

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld72/jt;

    invoke-direct {v1, v11, v10, v6}, Ld72/jt;-><init>(Lp69/j;Lp69/g;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v9, v3, v0, v8, v15}, Ld72/pf;->Z(Ld98/cc1;Lp69/b;Lp69/g;Lh9/m;I)V

    invoke-static {v8, v15, v15, v15}, Lh0/ct;->B5(Lh9/bf;ZZZ)V

    return-void

    :cond_11
    const v0, 0x32e8734d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/dh;

    invoke-direct {v1, v12}, Lcom/anthropic/claude/chat/bottomsheet/dh;-><init>(Lh14/h3;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v6, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    new-instance v0, Lc27/b0;

    move-object v1, v9

    move-object v2, v10

    move-object v4, v3

    move-object/from16 v3, p0

    move-object v5, v12

    move-object v6, v11

    const/16 v7, 0xe

    invoke-direct/range {v0 .. v7}, Lc27/b0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object v9, v12

    move-object/from16 v20, v0

    move-object/from16 v21, p4

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x7fe

    invoke-static/range {v9 .. v24}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_1
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final F(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReplyFeedback;Ld98/mm;Ll08/j;Lh9/bf;)V
    .locals 10

    const-class v0, Lg07/b;

    invoke-static {v0, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg07/b;

    const-class v1, Lg67/h;

    invoke-static {v1, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg67/h;

    invoke-static {p1, v0, v1}, Ld74/bm;->CG(Ld98/mm;Lg07/b;Lg67/h;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v9, 0x0

    if-eqz v0, :cond_1

    const v0, 0x3604e632

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReplyFeedback;->B:Ljava/lang/String;

    invoke-static {p1, v0, p3, v1}, Ld72/nh;->BZ(Ld98/mm;Ljava/lang/String;Lh9/m;I)Ld98/d07;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    invoke-virtual {p3, v9}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_1
    const v0, -0x75681b1d

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, v1}, Lh9/bf;->Z(Z)V

    :goto_0
    if-eqz v1, :cond_2

    invoke-virtual {p1}, Ld98/mm;->R7()Z

    move-result v0

    const/4 v3, 0x1

    if-eqz v0, :cond_3

    :cond_2
    const/4 v3, 0x0

    :cond_3
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {p3, v3}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/dj;

    invoke-direct {v1, v3, p2}, Lcom/anthropic/claude/chat/bottomsheet/dj;-><init>(ZLl08/j;)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p3, v4, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    if-eqz v3, :cond_4

    const v0, 0x3604fdf2

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReplyFeedback;->B:Ljava/lang/String;

    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg16/b2;

    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p3, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le80/g;

    invoke-direct {v1, p1, p0, v3, v9}, Le80/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    const-class v0, Le80/d;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    move-object v4, p3

    const/4 v2, 0x0

    const/4 v5, 0x4

    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v8

    check-cast v8, Le80/d;

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/dk;

    const-string v6, "c1bebb4ca5f4"

    const-string v5, ""

    move-object v3, p2

    const/4 v4, 0x0

    const/4 v7, 0x1

    invoke-direct/range {v1 .. v7}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp70/m;

    check-cast v0, Lp69/b;

    invoke-static {v8, v0, p3, v9}, Ld74/bm;->B2(Le80/d;Lp69/b;Lh9/m;I)V

    :goto_1
    invoke-virtual {p3, v9}, Lh9/bf;->Z(Z)V

    return-void

    :cond_4
    const v0, -0x75637977

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    goto :goto_1
.end method

.method public static final G(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Share;Ll08/j;Lh9/bf;)V
    .locals 8

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Share;->B:Ljava/lang/String;

    iget v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Share;->C:I

    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    new-instance v3, Ld45/cr;

    const/16 v4, 0x15

    invoke-direct {v3, p1, v4}, Ld45/cr;-><init>(Ll08/j;B)V

    invoke-static {p2, v2, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    move-object v6, p2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/chat/share/d;->C(Ljava/lang/String;ILp69/b;Lj6/w;Le86/b3;Li10/d;Lh9/m;I)V

    return-void
.end method

.method public static final H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SshHelplines;Ld98/mm;Ll08/j;ZLh9/bf;)V
    .locals 11

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SshHelplines;->C:Lc89/b;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SshHelplines;->B:Ljava/lang/String;

    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SshHelplines;->D:Ljava/lang/String;

    invoke-virtual {p1}, Ld98/mm;->X4()Z

    move-result p1

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    const v3, -0x7eaa0ea8

    invoke-virtual {p4, v3}, Lh9/bf;->CD(I)V

    invoke-static {p4}, Ld73/l;->C4(Lh9/m;)Le82/b9;

    move-result-object v3

    invoke-virtual {p4, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    const v3, -0x569750c2

    invoke-virtual {p4, v3}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v2}, Lh9/bf;->Z(Z)V

    const/4 v3, 0x0

    :goto_0
    if-eqz p3, :cond_1

    sget-object v5, Lh14/gz;->CF:Lh14/gz;

    goto :goto_1

    :cond_1
    sget-object v5, Lh14/gz;->CG:Lh14/gz;

    :goto_1
    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    new-instance v6, Ld45/cr;

    const/16 v7, 0x17

    invoke-direct {v6, p2, v7}, Ld45/cr;-><init>(Ll08/j;B)V

    invoke-static {p4, v2, v6}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    move-object v8, p4

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/16 v10, 0xc0

    invoke-static/range {v0 .. v10}, Ld74/x;->Q(Lc89/b;Ljava/lang/String;Lp69/b;Le82/b9;Ljava/lang/String;Lh14/gz;ZLc68/b1;Lh9/m;II)V

    return-void
.end method
