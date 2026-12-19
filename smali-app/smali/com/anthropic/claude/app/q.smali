.class public abstract Lcom/anthropic/claude/app/q;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ljava/lang/String;Le92/fn;ZLh9/m;II)V
    .locals 10

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x1cd473cb

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p4, 0x6

    .line 10
    .line 11
    move v3, p4

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    new-instance v0, Lk32/f5;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lk32/f5;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p3, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v3, 0x2

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    const/4 v3, 0x4

    .line 30
    :cond_1
    or-int/2addr v3, p4

    .line 31
    :cond_2
    and-int/lit8 v0, p4, 0x30

    .line 32
    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    or-int/lit8 v3, v3, 0x10

    .line 36
    .line 37
    :cond_3
    and-int/lit8 v5, p5, 0x4

    .line 38
    .line 39
    if-eqz v5, :cond_4

    .line 40
    .line 41
    or-int/lit16 v3, v3, 0x180

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_4
    and-int/lit16 v0, p4, 0x180

    .line 45
    .line 46
    if-nez v0, :cond_6

    .line 47
    .line 48
    invoke-virtual {p3, p2}, Lh9/bf;->M(Z)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    const/16 v1, 0x80

    .line 53
    .line 54
    if-eqz v0, :cond_5

    .line 55
    .line 56
    const/16 v1, 0x100

    .line 57
    .line 58
    :cond_5
    or-int/2addr v3, v1

    .line 59
    :cond_6
    :goto_0
    and-int/lit16 v0, v3, 0x93

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    const/16 v2, 0x92

    .line 63
    .line 64
    if-ne v0, v2, :cond_7

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    :cond_7
    and-int/lit8 v0, v3, 0x1

    .line 68
    .line 69
    invoke-virtual {p3, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_14

    .line 74
    .line 75
    invoke-virtual {p3}, Lh9/bf;->C6()V

    .line 76
    .line 77
    .line 78
    and-int/lit8 v0, p4, 0x1

    .line 79
    .line 80
    const/4 v6, 0x0

    .line 81
    if-eqz v0, :cond_8

    .line 82
    .line 83
    invoke-virtual {p3}, Lh9/bf;->BC()Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_8

    .line 88
    .line 89
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 90
    .line 91
    .line 92
    and-int/lit8 v4, v3, -0x71

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_8
    invoke-static {p3}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const-class v1, Le92/fn;

    .line 100
    .line 101
    invoke-virtual {v0, v1, v6}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    check-cast p1, Le92/fn;

    .line 106
    .line 107
    and-int/lit8 v4, v3, -0x71

    .line 108
    .line 109
    if-eqz v5, :cond_9

    .line 110
    .line 111
    const/4 p2, 0x0

    .line 112
    :cond_9
    :goto_1
    invoke-virtual {p3}, Lh9/bf;->B0()V

    .line 113
    .line 114
    .line 115
    if-nez p0, :cond_a

    .line 116
    .line 117
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    if-eqz v0, :cond_15

    .line 122
    .line 123
    new-instance v9, Ld37/dm;

    .line 124
    .line 125
    move p3, p4

    .line 126
    move p4, p5

    .line 127
    const/4 p5, 0x0

    .line 128
    invoke-direct/range {v9 .. v15}, Ld37/dm;-><init>(Ljava/lang/String;Le92/fn;ZIIB)V

    .line 129
    .line 130
    .line 131
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 132
    .line 133
    return-void

    .line 134
    :cond_a
    new-instance v0, Lk32/f5;

    .line 135
    .line 136
    invoke-direct {v0, p0}, Lk32/f5;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p3, p1, v0}, Lh9/bf;->BK(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const v1, 0x3986d59c

    .line 144
    .line 145
    .line 146
    invoke-virtual {p3, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    sget-object v5, Lh9/l;->B:Lh9/bs;

    .line 154
    .line 155
    const/4 v7, 0x1

    .line 156
    if-ne v3, v5, :cond_c

    .line 157
    .line 158
    if-eqz p1, :cond_b

    .line 159
    .line 160
    iget-object v0, p1, Le92/fn;->B:Le92/cj;

    .line 161
    .line 162
    iget-object v3, v0, Le92/cj;->H:Lp93/d1;

    .line 163
    .line 164
    new-instance v1, Le89/f6;

    .line 165
    .line 166
    const/16 v2, 0x1d

    .line 167
    .line 168
    invoke-direct {v1, v0, v2}, Le89/f6;-><init>(Ljava/lang/Object;B)V

    .line 169
    .line 170
    .line 171
    invoke-static {v1}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    new-instance v2, Ld44/bl;

    .line 176
    .line 177
    invoke-direct {v2, v0, p0, v6, v7}, Ld44/bl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    .line 178
    .line 179
    .line 180
    new-instance v0, Ld54/lp;

    .line 181
    .line 182
    const/4 v8, 0x3

    .line 183
    invoke-direct {v0, v3, v1, v2, v8}, Ld54/lp;-><init>(Lp93/p;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 184
    .line 185
    .line 186
    invoke-static {v0}, Lp93/v;->B0(Lp93/p;)Lp93/p;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    goto :goto_2

    .line 191
    :cond_b
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 192
    .line 193
    new-instance v3, Lc13/p;

    .line 194
    .line 195
    const/16 v1, 0x11

    .line 196
    .line 197
    invoke-direct {v3, v0, v1}, Lc13/p;-><init>(Ljava/lang/Object;B)V

    .line 198
    .line 199
    .line 200
    :goto_2
    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_c
    check-cast v3, Lp93/p;

    .line 204
    .line 205
    if-eqz p1, :cond_d

    .line 206
    .line 207
    invoke-virtual {p1, p0}, Le92/fn;->B(Ljava/lang/String;)Z

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    const/4 v1, 0x1

    .line 212
    if-eq v0, v7, :cond_e

    .line 213
    .line 214
    :cond_d
    const/4 v1, 0x0

    .line 215
    :cond_e
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    const/4 v7, 0x6

    .line 220
    invoke-static {v3, v0, p3, v6, v7}, Lh9/j;->T(Lp93/p;Ljava/lang/Object;Lh9/m;II)Lh9/c6;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Ljava/lang/Boolean;

    .line 229
    .line 230
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-nez v0, :cond_13

    .line 235
    .line 236
    const v0, -0x8a91d86

    .line 237
    .line 238
    .line 239
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 240
    .line 241
    .line 242
    invoke-static {p3, v6}, Lk56/q;->D(Lh9/m;I)V

    .line 243
    .line 244
    .line 245
    if-nez p2, :cond_12

    .line 246
    .line 247
    const v0, 0x3986f69b

    .line 248
    .line 249
    .line 250
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    and-int/lit8 v1, v4, 0xe

    .line 258
    .line 259
    const/4 v2, 0x1

    .line 260
    const/4 v3, 0x4

    .line 261
    if-eq v1, v3, :cond_f

    .line 262
    .line 263
    const/4 v2, 0x0

    .line 264
    :cond_f
    or-int/2addr v0, v2

    .line 265
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    if-nez v0, :cond_10

    .line 270
    .line 271
    if-ne v3, v5, :cond_11

    .line 272
    .line 273
    :cond_10
    new-instance v3, Lc67/bn;

    .line 274
    .line 275
    invoke-direct {v3, p1, p0, v7}, Lc67/bn;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    :cond_11
    check-cast v3, Lp69/j;

    .line 282
    .line 283
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 284
    .line 285
    invoke-static {p3, v0, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 286
    .line 287
    .line 288
    :goto_3
    invoke-virtual {p3, v6}, Lh9/bf;->Z(Z)V

    .line 289
    .line 290
    .line 291
    goto :goto_4

    .line 292
    :cond_12
    const v0, -0x8a76f09

    .line 293
    .line 294
    .line 295
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 296
    .line 297
    .line 298
    goto :goto_3

    .line 299
    :goto_4
    invoke-virtual {p3, v6}, Lh9/bf;->Z(Z)V

    .line 300
    .line 301
    .line 302
    goto :goto_5

    .line 303
    :cond_13
    const v0, -0x8a74849

    .line 304
    .line 305
    .line 306
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {p3, v6}, Lh9/bf;->Z(Z)V

    .line 310
    .line 311
    .line 312
    :goto_5
    invoke-virtual {p3, v6}, Lh9/bf;->Z(Z)V

    .line 313
    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_14
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 317
    .line 318
    .line 319
    :goto_6
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    if-eqz v0, :cond_15

    .line 324
    .line 325
    new-instance v9, Ld37/dm;

    .line 326
    .line 327
    move p3, p4

    .line 328
    move p4, p5

    .line 329
    const/4 p5, 0x1

    .line 330
    invoke-direct/range {v9 .. v15}, Ld37/dm;-><init>(Ljava/lang/String;Le92/fn;ZIIB)V

    .line 331
    .line 332
    .line 333
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 334
    .line 335
    :cond_15
    return-void
.end method

.method public static final C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;
    .locals 10

    .line 1
    sget-object v0, Lg59/bd;->K:Lg59/bd;

    .line 2
    .line 3
    iget-boolean v4, v0, Lg59/bd;->G:Z

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    if-nez v4, :cond_3

    .line 21
    .line 22
    invoke-static {}, Lk56/q;->B9()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-eqz v5, :cond_1

    .line 27
    .line 28
    if-nez p2, :cond_0

    .line 29
    .line 30
    if-eqz p3, :cond_1

    .line 31
    .line 32
    :cond_0
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 33
    .line 34
    new-array v0, v2, [Lg59/b2;

    .line 35
    .line 36
    const-string v1, "Log"

    .line 37
    .line 38
    const-string v2, "feedback report left out chat and session ids because a screen that calls KeepOutOfAppFeedback is showing"

    .line 39
    .line 40
    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    const/4 v3, 0x0

    .line 44
    if-eqz v5, :cond_4

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    new-instance v0, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 48
    .line 49
    const-string v1, "feedback report left out chat and session ids: feedbackSheetFor ran off the main thread"

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const/4 v1, 0x5

    .line 55
    invoke-static {v0, v2, v2, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    .line 56
    .line 57
    .line 58
    :cond_3
    :goto_0
    const/4 v3, 0x1

    .line 59
    :cond_4
    const/4 v0, 0x0

    .line 60
    if-eqz p2, :cond_5

    .line 61
    .line 62
    new-instance v0, Lk32/bp;

    .line 63
    .line 64
    invoke-direct {v0, p2}, Lk32/bp;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :cond_5
    if-eqz v3, :cond_6

    .line 68
    .line 69
    const/4 v0, 0x0

    .line 70
    :cond_6
    const/4 v8, 0x0

    .line 71
    if-eqz v0, :cond_7

    .line 72
    .line 73
    iget-object v8, v0, Lk32/bp;->B:Ljava/lang/String;

    .line 74
    .line 75
    :cond_7
    const/4 v0, 0x0

    .line 76
    if-eqz p3, :cond_8

    .line 77
    .line 78
    new-instance v0, Lk32/f5;

    .line 79
    .line 80
    invoke-direct {v0, p3}, Lk32/f5;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :cond_8
    if-eqz v3, :cond_9

    .line 84
    .line 85
    const/4 v0, 0x0

    .line 86
    :cond_9
    const/4 v9, 0x0

    .line 87
    if-eqz v0, :cond_a

    .line 88
    .line 89
    iget-object v9, v0, Lk32/f5;->B:Ljava/lang/String;

    .line 90
    .line 91
    :cond_a
    if-eqz v4, :cond_b

    .line 92
    .line 93
    const/4 p0, 0x0

    .line 94
    :cond_b
    if-nez p1, :cond_c

    .line 95
    .line 96
    const/4 p4, 0x0

    .line 97
    :cond_c
    if-nez p4, :cond_d

    .line 98
    .line 99
    sget-object p4, Lp52/b9;->CF:Lp52/b9;

    .line 100
    .line 101
    :cond_d
    if-nez v3, :cond_e

    .line 102
    .line 103
    sget-object v0, Lk56/n;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 104
    .line 105
    invoke-static {}, Lk56/n;->F()Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    const/4 p3, 0x1

    .line 110
    if-eqz v0, :cond_f

    .line 111
    .line 112
    :cond_e
    const/4 p3, 0x0

    .line 113
    :cond_f
    new-instance v6, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    .line 114
    .line 115
    move-object v7, p1

    .line 116
    move-object p1, p4

    .line 117
    const/4 p2, 0x0

    .line 118
    const/4 p4, 0x0

    .line 119
    invoke-direct/range {v6 .. v14}, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;)V

    .line 120
    .line 121
    .line 122
    return-object v6
.end method
