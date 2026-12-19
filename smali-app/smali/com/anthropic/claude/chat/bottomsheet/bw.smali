.class public abstract Lcom/anthropic/claude/chat/bottomsheet/bw;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceFeedback;Ll08/j;Ld98/dq5;ZLh9/m;I)V
    .locals 8

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x73cd8c33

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
    invoke-static {p4, p1, p5, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p4, p2, p5, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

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
    if-eqz v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceFeedback;->B38()Ld89/lq;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    and-int/lit8 v1, v3, 0x70

    .line 36
    .line 37
    const/16 v2, 0x20

    .line 38
    .line 39
    if-eq v1, v2, :cond_0

    .line 40
    .line 41
    and-int/lit8 v1, v3, 0x40

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    :cond_0
    const/4 v2, 0x1

    .line 53
    :cond_1
    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/bt;

    .line 54
    .line 55
    invoke-direct {v1, p1}, Lcom/anthropic/claude/chat/bottomsheet/bt;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p4, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Lp70/m;

    .line 63
    .line 64
    check-cast v4, Lp69/b;

    .line 65
    .line 66
    sget-byte v1, Ld89/lq;->JZ:B

    .line 67
    .line 68
    or-int/lit16 v1, v1, 0xc40

    .line 69
    .line 70
    shr-int/lit8 v2, v3, 0x3

    .line 71
    .line 72
    and-int/lit8 v3, v2, 0x70

    .line 73
    .line 74
    or-int/2addr v1, v3

    .line 75
    and-int/lit16 v6, v2, 0x380

    .line 76
    .line 77
    or-int/2addr v6, v1

    .line 78
    move-object v1, p2

    .line 79
    move v2, p3

    .line 80
    move-object v5, p4

    .line 81
    const/4 v3, 0x1

    .line 82
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/chat/bottomsheet/bw;->G(Ld89/lq;Ld98/dq5;ZZLp69/b;Lh9/m;I)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 87
    .line 88
    .line 89
    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-eqz v0, :cond_3

    .line 94
    .line 95
    new-instance v7, Ld62/bf;

    .line 96
    .line 97
    move p4, p5

    .line 98
    const/16 p5, 0xa

    .line 99
    .line 100
    invoke-direct/range {v7 .. v13}, Ld62/bf;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZIB)V

    .line 101
    .line 102
    .line 103
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 104
    .line 105
    :cond_3
    return-void
.end method

.method public static final C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Ll08/j;Ld98/bh9;Lp69/k;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x6ef3c012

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
    if-eqz v0, :cond_f

    .line 30
    .line 31
    invoke-virtual {p2}, Ld98/bh9;->H()Lf04/b0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    :cond_0
    and-int/lit8 v7, v6, 0x70

    .line 39
    .line 40
    const/16 v9, 0x20

    .line 41
    .line 42
    if-eq v7, v9, :cond_1

    .line 43
    .line 44
    and-int/lit8 v1, v6, 0x40

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    :cond_1
    const/4 v2, 0x1

    .line 56
    :cond_2
    new-instance v1, Ld98/c56;

    .line 57
    .line 58
    const/16 v3, 0x1a

    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    invoke-direct {v1, p1, v8, v3}, Ld98/c56;-><init>(Ljava/lang/Object;ZB)V

    .line 62
    .line 63
    .line 64
    invoke-static {p4, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Lp70/m;

    .line 69
    .line 70
    check-cast v3, Lp69/b;

    .line 71
    .line 72
    move-object v4, p4

    .line 73
    const/4 v1, 0x1

    .line 74
    const/4 v2, 0x0

    .line 75
    const/16 v5, 0x1b0

    .line 76
    .line 77
    invoke-static/range {v0 .. v5}, Ld72/nt;->F(Ljava/lang/Object;ZZLp69/b;Lh9/m;I)V

    .line 78
    .line 79
    .line 80
    if-nez v0, :cond_3

    .line 81
    .line 82
    const v0, 0x608d63f6

    .line 83
    .line 84
    .line 85
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 86
    .line 87
    .line 88
    :goto_0
    invoke-virtual {p4, v8}, Lh9/bf;->Z(Z)V

    .line 89
    .line 90
    .line 91
    goto/16 :goto_4

    .line 92
    .line 93
    :cond_3
    sget-object v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings;

    .line 94
    .line 95
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_9

    .line 100
    .line 101
    const v1, 0x608f2f07

    .line 102
    .line 103
    .line 104
    invoke-virtual {p4, v1}, Lh9/bf;->CD(I)V

    .line 105
    .line 106
    .line 107
    invoke-static {v0}, Ld72/pf;->BQ(Lf04/b0;)Lf04/bs;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Lf04/bs;->G()Ld89/fc;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v0, Ld89/lf;

    .line 116
    .line 117
    invoke-virtual {v0}, Ld89/lf;->D()Lp93/d1;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-static {p4}, Lk61/b9;->B(Lh9/m;)Lk61/b8;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    if-eq v7, v9, :cond_4

    .line 126
    .line 127
    and-int/lit8 v2, v6, 0x40

    .line 128
    .line 129
    const/4 v3, 0x0

    .line 130
    if-eqz v2, :cond_5

    .line 131
    .line 132
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-eqz v2, :cond_5

    .line 137
    .line 138
    :cond_4
    const/4 v3, 0x1

    .line 139
    :cond_5
    new-instance v2, Ld98/c56;

    .line 140
    .line 141
    const/16 v5, 0x1b

    .line 142
    .line 143
    invoke-direct {v2, p1, v8, v5}, Ld98/c56;-><init>(Ljava/lang/Object;ZB)V

    .line 144
    .line 145
    .line 146
    invoke-static {p4, v3, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    check-cast v2, Lp70/m;

    .line 151
    .line 152
    check-cast v2, Lp69/b;

    .line 153
    .line 154
    if-nez p3, :cond_6

    .line 155
    .line 156
    const v3, 0x6092ae26

    .line 157
    .line 158
    .line 159
    invoke-virtual {p4, v3}, Lh9/bf;->CD(I)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p4, v8}, Lh9/bf;->Z(Z)V

    .line 163
    .line 164
    .line 165
    const/4 v3, 0x0

    .line 166
    goto :goto_1

    .line 167
    :cond_6
    const v3, 0x6092ae27

    .line 168
    .line 169
    .line 170
    invoke-virtual {p4, v3}, Lh9/bf;->CD(I)V

    .line 171
    .line 172
    .line 173
    const/4 v5, 0x1

    .line 174
    if-eq v7, v9, :cond_8

    .line 175
    .line 176
    and-int/lit8 v3, v6, 0x40

    .line 177
    .line 178
    if-eqz v3, :cond_7

    .line 179
    .line 180
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    if-nez v3, :cond_8

    .line 185
    .line 186
    :cond_7
    const/4 v5, 0x0

    .line 187
    :cond_8
    new-instance v3, Ld45/cr;

    .line 188
    .line 189
    const/16 v6, 0xf

    .line 190
    .line 191
    invoke-direct {v3, p1, v6}, Ld45/cr;-><init>(Ll08/j;B)V

    .line 192
    .line 193
    .line 194
    invoke-static {p4, v5, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    check-cast v3, Lp69/b;

    .line 199
    .line 200
    invoke-virtual {p4, v8}, Lh9/bf;->Z(Z)V

    .line 201
    .line 202
    .line 203
    :goto_1
    const/4 v5, 0x0

    .line 204
    invoke-static/range {v0 .. v5}, Ld72/pf;->S(Lp93/cz;Lk61/b8;Lp69/b;Lp69/b;Lh9/m;I)V

    .line 205
    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_9
    const v0, 0x6094b67e

    .line 209
    .line 210
    .line 211
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 212
    .line 213
    .line 214
    if-eq v7, v9, :cond_a

    .line 215
    .line 216
    and-int/lit8 v0, v6, 0x40

    .line 217
    .line 218
    const/4 v1, 0x0

    .line 219
    if-eqz v0, :cond_b

    .line 220
    .line 221
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_b

    .line 226
    .line 227
    :cond_a
    const/4 v1, 0x1

    .line 228
    :cond_b
    new-instance v0, Ld45/cr;

    .line 229
    .line 230
    const/16 v2, 0x10

    .line 231
    .line 232
    invoke-direct {v0, p1, v2}, Ld45/cr;-><init>(Ll08/j;B)V

    .line 233
    .line 234
    .line 235
    invoke-static {p4, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    check-cast v0, Lp69/b;

    .line 240
    .line 241
    const-string v1, "voice-privacy-page"

    .line 242
    .line 243
    const/4 v2, 0x6

    .line 244
    invoke-static {v1, v0, p4, v2}, Lf07/bv;->B(Ljava/lang/String;Lp69/b;Lh9/m;I)V

    .line 245
    .line 246
    .line 247
    sget-object v0, Lj6/s;->CF:Lj6/s;

    .line 248
    .line 249
    const/high16 v1, 0x3f800000    # 1.0f

    .line 250
    .line 251
    invoke-static {v0, v1}, Le4/dn;->F(Lj6/w;F)Lj6/w;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    sget-object v1, Lj6/c;->CF:Lj6/m;

    .line 256
    .line 257
    invoke-static {v1, v8}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-static {p4, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    .line 262
    .line 263
    .line 264
    if-nez p3, :cond_c

    .line 265
    .line 266
    const v0, 0x23bd07d2

    .line 267
    .line 268
    .line 269
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 270
    .line 271
    .line 272
    :goto_2
    invoke-virtual {p4, v8}, Lh9/bf;->Z(Z)V

    .line 273
    .line 274
    .line 275
    goto :goto_3

    .line 276
    :cond_c
    const v0, -0x7275c5f1

    .line 277
    .line 278
    .line 279
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 280
    .line 281
    .line 282
    if-eq v7, v9, :cond_d

    .line 283
    .line 284
    and-int/lit8 v0, v6, 0x40

    .line 285
    .line 286
    const/4 v1, 0x0

    .line 287
    if-eqz v0, :cond_e

    .line 288
    .line 289
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_e

    .line 294
    .line 295
    :cond_d
    const/4 v1, 0x1

    .line 296
    :cond_e
    new-instance v0, Ld45/cr;

    .line 297
    .line 298
    const/16 v2, 0x11

    .line 299
    .line 300
    invoke-direct {v0, p1, v2}, Ld45/cr;-><init>(Ll08/j;B)V

    .line 301
    .line 302
    .line 303
    invoke-static {p4, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    check-cast v0, Lp69/b;

    .line 308
    .line 309
    shr-int/lit8 v1, v6, 0x6

    .line 310
    .line 311
    and-int/lit8 v1, v1, 0x70

    .line 312
    .line 313
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-interface {p3, v0, p4, v1}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    goto :goto_2

    .line 321
    :goto_3
    const/4 v0, 0x1

    .line 322
    invoke-virtual {p4, v0}, Lh9/bf;->Z(Z)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {p4, v8}, Lh9/bf;->Z(Z)V

    .line 326
    .line 327
    .line 328
    goto :goto_4

    .line 329
    :cond_f
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 330
    .line 331
    .line 332
    :goto_4
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    if-eqz v0, :cond_10

    .line 337
    .line 338
    new-instance v9, Ld79/bg;

    .line 339
    .line 340
    move p4, p5

    .line 341
    const/16 p5, 0x13

    .line 342
    .line 343
    invoke-direct/range {v9 .. v15}, Ld79/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 344
    .line 345
    .line 346
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 347
    .line 348
    :cond_10
    return-void
.end method

.method public static final D(Le92/m1;Lh9/m;I)V
    .locals 12

    iget-object v7, p0, Le92/m1;->K:Lh9/cj;

    check-cast p1, Lh9/bf;

    const v0, 0x4dcaefb3    # 4.2558832E8f

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move v3, p2

    if-nez v0, :cond_1

    invoke-virtual {p1, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int/2addr v3, p2

    :cond_1
    and-int/lit8 v0, v3, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_2

    const/4 v1, 0x1

    :cond_2
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {p1, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    const/4 v9, 0x1

    if-eqz v0, :cond_e

    invoke-virtual {v7}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Le92/m0;

    const/4 v10, 0x0

    if-nez v4, :cond_3

    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_f

    new-instance v0, Le00/f6;

    invoke-direct {v0, p0, p2, v10}, Le00/f6;-><init>(Le92/m1;IB)V

    :goto_0
    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_3
    const v0, 0x6cddb53

    invoke-virtual {p1, v0, v4}, Lh9/bf;->C8(ILjava/lang/Object;)V

    iget-object v0, v4, Le92/m0;->B:Ld89/lq;

    iget-object v0, v0, Ld89/lq;->D:Ljava/lang/String;

    invoke-static {v0}, Lk32/fv;->B(Ljava/lang/String;)Lk32/fv;

    move-result-object v8

    and-int/lit8 v5, v3, 0xe

    const/4 v0, 0x0

    const/4 v11, 0x4

    if-ne v5, v11, :cond_4

    const/4 v0, 0x1

    :cond_4
    invoke-virtual {p1, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v6, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_5

    if-ne v3, v6, :cond_6

    :cond_5
    new-instance v3, Ld50/dq;

    const/16 v0, 0xf

    invoke-direct {v3, p0, v4, v0}, Ld50/dq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v3, Lp69/g;

    invoke-static {v8, v3, p1, v10}, Lf07/bs;->D(Ljava/lang/Object;Lp69/g;Lh9/m;I)V

    iget-object v0, v4, Le92/m0;->C:Ld89/mn;

    invoke-virtual {v7}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le92/m0;

    const/4 v1, 0x0

    if-eqz v2, :cond_7

    iget-object v3, p0, Le92/m1;->D:Ld98/hj;

    iget-object v2, v2, Le92/m0;->B:Ld89/lq;

    invoke-virtual {v3, v2}, Ld98/hj;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    xor-int/2addr v2, v9

    if-ne v2, v9, :cond_7

    const/4 v1, 0x1

    :cond_7
    const/4 v2, 0x0

    if-ne v5, v11, :cond_8

    const/4 v2, 0x1

    :cond_8
    invoke-virtual {p1, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v3, v2

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v3, :cond_9

    if-ne v2, v6, :cond_a

    :cond_9
    new-instance v2, Le00/f7;

    invoke-direct {v2, p0, v4, v10}, Le00/f7;-><init>(Le92/m1;Le92/m0;B)V

    invoke-virtual {p1, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v2, Lp69/b;

    const/4 v3, 0x0

    if-ne v5, v11, :cond_b

    const/4 v3, 0x1

    :cond_b
    invoke-virtual {p1, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v5, v3

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v5, :cond_c

    if-ne v3, v6, :cond_d

    :cond_c
    new-instance v3, Le00/f7;

    invoke-direct {v3, p0, v4, v9}, Le00/f7;-><init>(Le92/m1;Le92/m0;B)V

    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v3, Lp69/b;

    move-object v4, p1

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Ld89/mr;->G(Ld89/mn;ZLp69/b;Lp69/b;Lh9/m;I)V

    invoke-virtual {p1, v10}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_e
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_f

    new-instance v0, Le00/f6;

    invoke-direct {v0, p0, p2, v9}, Le00/f6;-><init>(Le92/m1;IB)V

    goto/16 :goto_0

    :cond_f
    return-void
.end method

.method public static final F(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceWidgetMessage;Ll08/j;Ld98/bh9;Lh14/gz;Lh9/m;I)V
    .locals 13

    move-object/from16 v12, p4

    check-cast v12, Lh9/bf;

    const v0, 0x561c69db

    invoke-virtual {v12, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    invoke-static {v12, p0, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v12, p1, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v12, p2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v10

    and-int/lit16 v0, v1, 0xc00

    if-nez v0, :cond_1

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v12, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_0

    const/16 v1, 0x800

    :cond_0
    or-int/2addr v10, v1

    :cond_1
    invoke-static {v12, v10}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_9

    iget-object v0, p2, Ld98/bh9;->CV:Lf04/fw;

    invoke-virtual {v0}, Lf04/fw;->F()Lf04/fk;

    move-result-object v9

    if-eqz v9, :cond_2

    iget-object v0, v9, Lf04/fk;->B:Lp82/c;

    invoke-virtual {v0}, Lp82/c;->D()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceWidgetMessage;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    const/4 v9, 0x0

    :cond_3
    const/4 v2, 0x0

    if-eqz v9, :cond_8

    const v0, -0x2b74e00f

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceWidgetMessage;->B:Ljava/lang/String;

    const/16 v11, 0x100

    invoke-static {v10, v11}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v12, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/bv;

    invoke-direct {v1, p2, v9}, Lcom/anthropic/claude/chat/bottomsheet/bv;-><init>(Ld98/bh9;Lf04/fk;)V

    invoke-static {v12, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v3, v0, v12, v2}, Lf07/bs;->D(Ljava/lang/Object;Lp69/g;Lh9/m;I)V

    iget-object v6, v9, Lf04/fk;->C:Ljava/lang/String;

    iget-object v7, v9, Lf04/fk;->F:Ljava/lang/String;

    iget-object v0, v9, Lf04/fk;->G:Ld79/bs;

    const/4 v8, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ld79/bs;->CD()Le32/c9;

    move-result-object v0

    invoke-virtual {v0}, Le32/c9;->W()Ljava/util/List;

    move-result-object v8

    :cond_4
    if-nez v8, :cond_5

    sget-object v8, Lp52/b9;->CF:Lp52/b9;

    :cond_5
    invoke-virtual {v9}, Lf04/fk;->B()Z

    move-result p4

    iget-object v0, v9, Lf04/fk;->B:Lp82/c;

    sget-object v1, Ll01/n;->C:Lh9/b7;

    invoke-virtual {v12, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    move-object v3, v12

    const/4 v4, 0x0

    const/4 v5, 0x4

    invoke-static/range {v0 .. v5}, Lk67/fq;->BW(Ljava/lang/Object;ZZLh9/m;II)Z

    move-result v5

    invoke-static {v10, v11}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v12, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le00/f8;

    invoke-direct {v1, p2, v9, v2}, Le00/f8;-><init>(Ld98/bh9;Lf04/fk;B)V

    invoke-static {v12, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/b;

    invoke-static {v10, v11}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v12, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le00/f8;

    const/4 v2, 0x1

    invoke-direct {v1, p2, v9, v2}, Le00/f8;-><init>(Ld98/bh9;Lf04/fk;B)V

    invoke-static {v12, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    and-int/lit8 v0, v10, 0x70

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-eq v0, v2, :cond_7

    and-int/lit8 v0, v10, 0x40

    if-eqz v0, :cond_6

    invoke-virtual {v12, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_6
    const/4 v1, 0x0

    :cond_7
    new-instance v0, Ld56/br;

    const/4 v2, 0x4

    invoke-direct {v0, p1, v2}, Ld56/br;-><init>(Ll08/j;B)V

    invoke-static {v12, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lp69/g;

    shl-int/lit8 v11, v10, 0xc

    const/high16 v0, 0x1c00000

    and-int/2addr v11, v0

    move-object v1, v6

    move-object v2, v7

    move-object v6, v3

    move-object v3, v8

    move-object v7, v4

    move/from16 v4, p4

    move-object/from16 v8, p3

    move-object v10, v12

    invoke-static/range {v1 .. v11}, Lf04/fs;->P(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLp69/b;Lp69/b;Lh14/gz;Lp69/g;Lh9/m;I)V

    const/4 v0, 0x0

    invoke-virtual {v12, v0}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_8
    const v0, -0x2b5fe7f9

    invoke-virtual {v12, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v12, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_9
    invoke-virtual {v12}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v12}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_a

    new-instance v12, Ld79/bg;

    move/from16 p4, p5

    const/16 p5, 0x14

    invoke-direct/range {v12 .. v18}, Ld79/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v12, v0, Lh9/ct;->F:Lp69/j;

    :cond_a
    return-void
.end method

.method public static final G(Ld89/lq;Ld98/dq5;ZZLp69/b;Lh9/m;I)V
    .locals 7

    .line 1
    check-cast p5, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x1574e210

    .line 4
    .line 5
    .line 6
    invoke-virtual {p5, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p5, p0, p6, p6}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p5, p1, p6, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p5, p2, p6, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p5, p3, p6, v0}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p5, p4, p6, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-static {p5, v3}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_4

    .line 34
    .line 35
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/16 v1, 0x4100

    .line 40
    .line 41
    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    new-instance v2, Ld68/kr;

    .line 46
    .line 47
    const/4 v4, 0x3

    .line 48
    invoke-direct {v2, p2, p4, v4}, Ld68/kr;-><init>(ZLp69/b;B)V

    .line 49
    .line 50
    .line 51
    invoke-static {p5, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Lp69/j;

    .line 56
    .line 57
    invoke-static {p5, v0, v1}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 58
    .line 59
    .line 60
    and-int/lit8 v0, v3, 0x70

    .line 61
    .line 62
    const/16 v1, 0x20

    .line 63
    .line 64
    if-eq v0, v1, :cond_0

    .line 65
    .line 66
    and-int/lit8 v0, v3, 0x40

    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    invoke-virtual {p5, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    :cond_0
    const/4 v4, 0x1

    .line 78
    :cond_1
    and-int/lit8 v0, v3, 0xe

    .line 79
    .line 80
    const/4 v1, 0x1

    .line 81
    const/4 v2, 0x4

    .line 82
    if-eq v0, v2, :cond_3

    .line 83
    .line 84
    and-int/lit8 v0, v3, 0x8

    .line 85
    .line 86
    if-eqz v0, :cond_2

    .line 87
    .line 88
    invoke-virtual {p5, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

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
    or-int/2addr v1, v4

    .line 96
    const/16 v0, 0x4000

    .line 97
    .line 98
    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    or-int/2addr v0, v1

    .line 103
    new-instance v1, Ld77/c4;

    .line 104
    .line 105
    const/16 v2, 0x1a

    .line 106
    .line 107
    invoke-direct {v1, p1, p0, p4, v2}, Ld77/c4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 108
    .line 109
    .line 110
    invoke-static {p5, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Lp69/j;

    .line 115
    .line 116
    shr-int/lit8 v1, v3, 0x9

    .line 117
    .line 118
    and-int/lit8 v5, v1, 0x70

    .line 119
    .line 120
    and-int/lit16 v1, v3, 0x1c00

    .line 121
    .line 122
    or-int/2addr v5, v1

    .line 123
    move-object v1, p4

    .line 124
    move v3, p3

    .line 125
    move-object v4, p5

    .line 126
    const/4 v2, 0x0

    .line 127
    invoke-static/range {v0 .. v5}, Ld72/rz;->B8(Lp69/j;Lp69/b;ZZLh9/m;I)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_4
    invoke-virtual {p5}, Lh9/bf;->C4()V

    .line 132
    .line 133
    .line 134
    :goto_0
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    if-eqz v0, :cond_5

    .line 139
    .line 140
    new-instance v6, Ld72/lg;

    .line 141
    .line 142
    move p5, p6

    .line 143
    const/4 p6, 0x3

    .line 144
    invoke-direct/range {v6 .. v13}, Ld72/lg;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZZLjava/lang/Object;IB)V

    .line 145
    .line 146
    .line 147
    iput-object v6, v0, Lh9/ct;->F:Lp69/j;

    .line 148
    .line 149
    :cond_5
    return-void
.end method
