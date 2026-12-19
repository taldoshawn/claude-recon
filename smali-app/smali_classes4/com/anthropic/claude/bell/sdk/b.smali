.class public final synthetic Lcom/anthropic/claude/bell/sdk/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lf80/m;

.field public final synthetic CG:Lf15/dh;

.field public final synthetic CH:Ld89/fk;

.field public final synthetic CJ:Ll09/ck;

.field public final synthetic CK:Ld92/bg;

.field public final synthetic CL:Ld92/br;


# direct methods
.method public synthetic constructor <init>(Lf80/m;Lf15/dh;Ld89/fk;Ll09/ck;Ld92/bg;Ld92/br;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/bell/sdk/b;->CF:Lf80/m;

    iput-object p2, p0, Lcom/anthropic/claude/bell/sdk/b;->CG:Lf15/dh;

    iput-object p3, p0, Lcom/anthropic/claude/bell/sdk/b;->CH:Ld89/fk;

    iput-object p4, p0, Lcom/anthropic/claude/bell/sdk/b;->CJ:Ll09/ck;

    iput-object p5, p0, Lcom/anthropic/claude/bell/sdk/b;->CK:Ld92/bg;

    iput-object p6, p0, Lcom/anthropic/claude/bell/sdk/b;->CL:Ld92/br;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v8, p0, Lcom/anthropic/claude/bell/sdk/b;->CF:Lf80/m;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/anthropic/claude/bell/sdk/b;->CG:Lf15/dh;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/anthropic/claude/bell/sdk/b;->CH:Ld89/fk;

    .line 6
    .line 7
    iget-object v6, p0, Lcom/anthropic/claude/bell/sdk/b;->CJ:Ll09/ck;

    .line 8
    .line 9
    iget-object v7, p0, Lcom/anthropic/claude/bell/sdk/b;->CK:Ld92/bg;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/anthropic/claude/bell/sdk/b;->CL:Ld92/br;

    .line 12
    .line 13
    check-cast p1, Ll09/cx;

    .line 14
    .line 15
    sget-object v9, Lp51/b2;->B:Lp51/b2;

    .line 16
    .line 17
    sget-object v5, Lp80/m;->CJ:Lp80/m;

    .line 18
    .line 19
    iput-object v8, p1, Ll09/cx;->BN:Lf80/m;

    .line 20
    .line 21
    iput-object v3, p1, Ll09/cx;->BL:Lf15/dh;

    .line 22
    .line 23
    iput-object v4, p1, Ll09/cx;->BM:Ld89/fk;

    .line 24
    .line 25
    iput-object v6, p1, Ll09/cx;->BC:Ll09/ck;

    .line 26
    .line 27
    iget-object v0, v7, Ld92/bg;->C:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v0, p1, Ll09/cx;->BD:Ljava/lang/String;

    .line 30
    .line 31
    new-instance v0, Ld92/b7;

    .line 32
    .line 33
    const/4 v11, 0x0

    .line 34
    invoke-direct {v0, p0, v11}, Ld92/b7;-><init>(Ljava/lang/Object;B)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p1, Ll09/cx;->BF:Ld92/b7;

    .line 38
    .line 39
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 40
    .line 41
    iget-object v0, v0, Ld92/b0;->DF:Ljava/lang/Long;

    .line 42
    .line 43
    iget-boolean v1, p0, Ld92/br;->LQ:Z

    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    :cond_0
    iput-object v0, p1, Ll09/cx;->BG:Ljava/lang/Long;

    .line 49
    .line 50
    iget-object v0, p0, Ld92/br;->LP:Lk63/cl;

    .line 51
    .line 52
    iput-object v0, p1, Ll09/cx;->BH:Lk63/cl;

    .line 53
    .line 54
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 55
    .line 56
    iget-boolean v0, v0, Ld92/b0;->DG:Z

    .line 57
    .line 58
    iput-boolean v0, p1, Ll09/cx;->B1:Z

    .line 59
    .line 60
    iget-object v0, p0, Ld92/br;->CF:Ld89/n8;

    .line 61
    .line 62
    invoke-interface {v0}, Ld89/n8;->C()Lj84/b52;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const/4 v1, 0x1

    .line 67
    if-nez v0, :cond_1

    .line 68
    .line 69
    const/4 v1, 0x0

    .line 70
    :cond_1
    iput-boolean v1, p1, Ll09/cx;->BK:Z

    .line 71
    .line 72
    iget-object v0, p0, Ld92/br;->CF:Ld89/n8;

    .line 73
    .line 74
    if-eqz v0, :cond_35

    .line 75
    .line 76
    instance-of v0, v0, Ld89/x;

    .line 77
    .line 78
    const/4 v10, 0x1

    .line 79
    if-eqz v0, :cond_11

    .line 80
    .line 81
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 82
    .line 83
    iget-object v4, v0, Ld92/b0;->D2:Ld89/g0;

    .line 84
    .line 85
    const/4 v6, 0x0

    .line 86
    if-eqz v4, :cond_6

    .line 87
    .line 88
    new-instance v6, Ll09/fz;

    .line 89
    .line 90
    iget v0, v4, Ld89/g0;->JX:I

    .line 91
    .line 92
    invoke-static {v0}, Ld2/fn;->X(I)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    if-eq v0, v10, :cond_2

    .line 99
    .line 100
    sget-object v3, Ll09/jm;->CH:Ll09/jm;

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_2
    sget-object v3, Ll09/jm;->CG:Ll09/jm;

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_3
    sget-object v3, Ll09/jm;->CF:Ll09/jm;

    .line 107
    .line 108
    :goto_0
    iget v0, v4, Ld89/g0;->JZ:I

    .line 109
    .line 110
    const/4 v1, 0x0

    .line 111
    if-eqz v0, :cond_5

    .line 112
    .line 113
    invoke-static {v0}, Ld2/fn;->X(I)I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_4

    .line 118
    .line 119
    sget-object v1, Ll09/cn;->CG:Ll09/cn;

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    sget-object v1, Ll09/cn;->CF:Ll09/cn;

    .line 123
    .line 124
    :cond_5
    :goto_1
    invoke-direct {v6, v3, v1}, Ll09/fz;-><init>(Ll09/jm;Ll09/cn;)V

    .line 125
    .line 126
    .line 127
    :cond_6
    iput-object v6, p1, Ll09/cx;->P:Ll09/fz;

    .line 128
    .line 129
    sget-object v0, Ld92/br;->P1:Lb23/b3;

    .line 130
    .line 131
    iget-boolean v1, p0, Ld92/br;->L9:Z

    .line 132
    .line 133
    if-nez v1, :cond_7

    .line 134
    .line 135
    const/4 v0, 0x0

    .line 136
    :cond_7
    iput-object v0, p1, Ll09/cx;->BJ:Lb23/b3;

    .line 137
    .line 138
    iget-object v0, p0, Ld92/br;->CF:Ld89/n8;

    .line 139
    .line 140
    invoke-interface {v0}, Ld89/n8;->B()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    iput-object v0, p1, Ll09/cx;->B:Ljava/lang/String;

    .line 145
    .line 146
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 147
    .line 148
    iget-object v0, v0, Ld92/b0;->B:Ljava/lang/String;

    .line 149
    .line 150
    iput-object v0, p1, Ll09/cx;->C:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {p0}, Ld92/br;->BL()Ld92/b5;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iget-object v0, v0, Ld92/b5;->B:Ljava/lang/String;

    .line 157
    .line 158
    if-nez v0, :cond_8

    .line 159
    .line 160
    const/4 v0, 0x0

    .line 161
    :cond_8
    iput-object v0, p1, Ll09/cx;->D:Ljava/lang/String;

    .line 162
    .line 163
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 164
    .line 165
    iget-object v6, v0, Ld92/b0;->D:Ld92/c4;

    .line 166
    .line 167
    invoke-virtual {p0}, Ld92/br;->BL()Ld92/b5;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    iget-object v0, v0, Ld92/b5;->B:Ljava/lang/String;

    .line 172
    .line 173
    const/4 v3, 0x0

    .line 174
    if-eqz v0, :cond_9

    .line 175
    .line 176
    new-instance v3, Lk32/d7;

    .line 177
    .line 178
    invoke-direct {v3, v0}, Lk32/d7;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    :cond_9
    invoke-virtual {p0}, Ld92/br;->BL()Ld92/b5;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    iget-object v0, v0, Ld92/b5;->C:Ljava/lang/String;

    .line 186
    .line 187
    const/4 v4, 0x0

    .line 188
    if-eqz v0, :cond_a

    .line 189
    .line 190
    new-instance v4, Lk32/ff;

    .line 191
    .line 192
    invoke-direct {v4, v0}, Lk32/ff;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    :cond_a
    invoke-virtual {p0}, Ld92/br;->BL()Ld92/b5;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    iget-object v0, v0, Ld92/b5;->D:Ljava/lang/String;

    .line 200
    .line 201
    const/4 v1, 0x0

    .line 202
    if-eqz v0, :cond_b

    .line 203
    .line 204
    new-instance v1, Lk32/fh;

    .line 205
    .line 206
    invoke-direct {v1, v0}, Lk32/fh;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    :cond_b
    invoke-virtual {v6, v3, v4, v1}, Ld92/c4;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    check-cast v3, Ld90/d;

    .line 214
    .line 215
    invoke-interface {v3}, Ld90/d;->NR()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    if-nez v0, :cond_c

    .line 220
    .line 221
    const/4 v0, 0x0

    .line 222
    :cond_c
    iput-object v0, p1, Ll09/cx;->F:Ljava/lang/String;

    .line 223
    .line 224
    invoke-interface {v3}, Ld90/d;->G9()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    if-nez v0, :cond_d

    .line 229
    .line 230
    const/4 v0, 0x0

    .line 231
    :cond_d
    iput-object v0, p1, Ll09/cx;->G:Ljava/lang/String;

    .line 232
    .line 233
    iget-object v3, p0, Ld92/br;->CF:Ld89/n8;

    .line 234
    .line 235
    check-cast v3, Ld89/x;

    .line 236
    .line 237
    iget-boolean v0, v3, Ld89/x;->D:Z

    .line 238
    .line 239
    iput-boolean v0, p1, Ll09/cx;->N:Z

    .line 240
    .line 241
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 242
    .line 243
    iget-boolean v0, v0, Ld92/b0;->CQ:Z

    .line 244
    .line 245
    const/4 v1, 0x2

    .line 246
    if-nez v0, :cond_e

    .line 247
    .line 248
    const/4 v1, 0x1

    .line 249
    :cond_e
    iput v1, p1, Ll09/cx;->BP:I

    .line 250
    .line 251
    iget-object v0, v7, Ld92/bg;->X:Lb63/q;

    .line 252
    .line 253
    if-eqz v0, :cond_f

    .line 254
    .line 255
    iget-object v0, v0, Lb63/q;->K:Ljava/lang/Object;

    .line 256
    .line 257
    check-cast v0, Ld37/hg;

    .line 258
    .line 259
    goto :goto_2

    .line 260
    :cond_f
    const/4 v0, 0x0

    .line 261
    :goto_2
    iget-object v1, v3, Ld89/x;->P:Lj84/b52;

    .line 262
    .line 263
    if-eqz v1, :cond_10

    .line 264
    .line 265
    const/4 v0, 0x0

    .line 266
    :cond_10
    iput-object v0, p1, Ll09/cx;->BR:Ld37/hg;

    .line 267
    .line 268
    goto :goto_3

    .line 269
    :cond_11
    iget-object v0, v7, Ld92/bg;->X:Lb63/q;

    .line 270
    .line 271
    const/4 v1, 0x0

    .line 272
    if-eqz v0, :cond_12

    .line 273
    .line 274
    iget-object v1, v0, Lb63/q;->K:Ljava/lang/Object;

    .line 275
    .line 276
    check-cast v1, Ld37/hg;

    .line 277
    .line 278
    :cond_12
    iput-object v1, p1, Ll09/cx;->BR:Ld37/hg;

    .line 279
    .line 280
    invoke-virtual {p0}, Ld92/br;->BL()Ld92/b5;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    iget-object v0, v0, Ld92/b5;->B:Ljava/lang/String;

    .line 285
    .line 286
    if-eqz v0, :cond_15

    .line 287
    .line 288
    iput-object v0, p1, Ll09/cx;->D:Ljava/lang/String;

    .line 289
    .line 290
    iget-object v1, p0, Ld92/br;->CL:Ld92/b0;

    .line 291
    .line 292
    iget-object v1, v1, Ld92/b0;->D:Ld92/c4;

    .line 293
    .line 294
    new-instance v2, Lk32/d7;

    .line 295
    .line 296
    invoke-direct {v2, v0}, Lk32/d7;-><init>(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v1, v2, v11, v11}, Ld92/c4;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    check-cast v3, Ld90/d;

    .line 304
    .line 305
    invoke-interface {v3}, Ld90/d;->NR()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    if-nez v0, :cond_13

    .line 310
    .line 311
    const/4 v0, 0x0

    .line 312
    :cond_13
    iput-object v0, p1, Ll09/cx;->F:Ljava/lang/String;

    .line 313
    .line 314
    invoke-interface {v3}, Ld90/d;->G9()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    if-nez v0, :cond_14

    .line 319
    .line 320
    const/4 v0, 0x0

    .line 321
    :cond_14
    iput-object v0, p1, Ll09/cx;->G:Ljava/lang/String;

    .line 322
    .line 323
    :cond_15
    :goto_3
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 324
    .line 325
    iget-object v0, v0, Ld92/b0;->L:Ld92/c1;

    .line 326
    .line 327
    invoke-virtual {v0}, Ld92/c1;->invoke()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    check-cast v0, Ljava/lang/String;

    .line 332
    .line 333
    iput-object v0, p1, Ll09/cx;->J:Ljava/lang/String;

    .line 334
    .line 335
    iget-boolean v0, v7, Ld92/bg;->D:Z

    .line 336
    .line 337
    if-eqz v0, :cond_16

    .line 338
    .line 339
    sget-object v0, Ll09/b;->CG:Ll09/b;

    .line 340
    .line 341
    goto :goto_4

    .line 342
    :cond_16
    sget-object v0, Ll09/b;->CF:Ll09/b;

    .line 343
    .line 344
    :goto_4
    iput-object v0, p1, Ll09/cx;->K:Ll09/b;

    .line 345
    .line 346
    invoke-virtual {p0}, Ld92/br;->C4()Z

    .line 347
    .line 348
    .line 349
    move-result v0

    .line 350
    if-eqz v0, :cond_17

    .line 351
    .line 352
    sget-object v0, Ll09/hq;->CG:Ll09/hq;

    .line 353
    .line 354
    goto :goto_5

    .line 355
    :cond_17
    sget-object v0, Ll09/hq;->CF:Ll09/hq;

    .line 356
    .line 357
    :goto_5
    iput-object v0, p1, Ll09/cx;->L:Ll09/hq;

    .line 358
    .line 359
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 360
    .line 361
    iget-object v0, v0, Ld92/b0;->R:Ld89/s;

    .line 362
    .line 363
    invoke-virtual {v0}, Ld89/s;->invoke()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    check-cast v0, Ljava/lang/Boolean;

    .line 368
    .line 369
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    iput-boolean v0, p1, Ll09/cx;->M:Z

    .line 374
    .line 375
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 376
    .line 377
    iget-object v0, v0, Ld92/b0;->B1:Ld89/s;

    .line 378
    .line 379
    invoke-virtual {v0}, Ld89/s;->invoke()Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    check-cast v0, Lp80/j;

    .line 384
    .line 385
    iget-wide v0, v0, Lp80/j;->CF:J

    .line 386
    .line 387
    iput-wide v0, p1, Ll09/cx;->S:J

    .line 388
    .line 389
    iget-object v0, p0, Ld92/br;->CF:Ld89/n8;

    .line 390
    .line 391
    invoke-interface {v0}, Ld89/n8;->D()Lj19/p;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    if-eqz v0, :cond_18

    .line 396
    .line 397
    iget-object v0, v0, Lj19/p;->C:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v0, p1, Ll09/cx;->H:Ljava/lang/String;

    .line 400
    .line 401
    :cond_18
    sget-wide v0, Lp80/j;->CH:J

    .line 402
    .line 403
    iput-wide v0, p1, Ll09/cx;->B3:J

    .line 404
    .line 405
    new-instance v0, Lp80/j;

    .line 406
    .line 407
    const-wide/16 v12, 0x0

    .line 408
    .line 409
    invoke-direct {v0, v12, v13}, Lp80/j;-><init>(J)V

    .line 410
    .line 411
    .line 412
    iput-object v0, p1, Ll09/cx;->B4:Lp80/j;

    .line 413
    .line 414
    iget-object v0, p0, Ld92/br;->CF:Ld89/n8;

    .line 415
    .line 416
    if-eqz v0, :cond_34

    .line 417
    .line 418
    instance-of v0, v0, Ld89/x;

    .line 419
    .line 420
    if-eqz v0, :cond_1a

    .line 421
    .line 422
    invoke-virtual {p0}, Ld92/br;->BC()Ll09/ln;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    if-nez v0, :cond_19

    .line 427
    .line 428
    iget-object v0, p0, Ld92/br;->LF:Lp51/p;

    .line 429
    .line 430
    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    check-cast v0, Ll09/ln;

    .line 435
    .line 436
    :cond_19
    if-eqz v0, :cond_1b

    .line 437
    .line 438
    iput-object v0, p1, Ll09/cx;->B8:Ll09/ln;

    .line 439
    .line 440
    goto :goto_6

    .line 441
    :cond_1a
    invoke-virtual {p0}, Ld92/br;->BC()Ll09/ln;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    if-eqz v0, :cond_33

    .line 446
    .line 447
    iput-object v0, p1, Ll09/cx;->B8:Ll09/ln;

    .line 448
    .line 449
    :cond_1b
    :goto_6
    iget-object v0, p0, Ld92/br;->CF:Ld89/n8;

    .line 450
    .line 451
    invoke-interface {v0}, Ld89/n8;->C()Lj84/b52;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    if-eqz v0, :cond_1c

    .line 456
    .line 457
    invoke-virtual {p0}, Ld92/br;->BC()Ll09/ln;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    if-nez v0, :cond_1c

    .line 462
    .line 463
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 464
    .line 465
    new-array v0, v11, [Lg59/b2;

    .line 466
    .line 467
    const-string v1, "Log"

    .line 468
    .line 469
    const-string v2, "Voice SDK adapter: no call made: a call with a VoiceCallHost needs a media leg, and there is none to be had"

    .line 470
    .line 471
    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    invoke-static {v2}, Lp99/d;->Q(Ljava/lang/String;)V

    .line 475
    .line 476
    .line 477
    return-object v11

    .line 478
    :cond_1c
    iget-boolean v0, v7, Ld92/bg;->D:Z

    .line 479
    .line 480
    if-nez v0, :cond_23

    .line 481
    .line 482
    invoke-virtual {p0}, Ld92/br;->BC()Ll09/ln;

    .line 483
    .line 484
    .line 485
    move-result-object v0

    .line 486
    if-eqz v0, :cond_23

    .line 487
    .line 488
    iget-object v0, p0, Ld92/br;->L5:Ld92/b1;

    .line 489
    .line 490
    iget-object v0, v0, Ld92/b1;->CG:Ljava/lang/Object;

    .line 491
    .line 492
    check-cast v0, Lp51/p;

    .line 493
    .line 494
    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v3

    .line 498
    check-cast v3, Ld89/jf;

    .line 499
    .line 500
    if-eqz v3, :cond_23

    .line 501
    .line 502
    invoke-virtual {p0}, Ld92/br;->X()Z

    .line 503
    .line 504
    .line 505
    move-result v0

    .line 506
    if-eqz v0, :cond_1d

    .line 507
    .line 508
    iget v0, v3, Ld89/jf;->K0:I

    .line 509
    .line 510
    if-nez v0, :cond_1d

    .line 511
    .line 512
    iget-object v0, p0, Ld92/br;->CF:Ld89/n8;

    .line 513
    .line 514
    invoke-interface {v0}, Ld89/n8;->C()Lj84/b52;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    if-nez v0, :cond_1d

    .line 519
    .line 520
    const/4 v3, 0x0

    .line 521
    :cond_1d
    if-eqz v3, :cond_23

    .line 522
    .line 523
    invoke-virtual {p0}, Ld92/br;->X()Z

    .line 524
    .line 525
    .line 526
    move-result v0

    .line 527
    if-nez v0, :cond_1e

    .line 528
    .line 529
    iget v0, v3, Ld89/jf;->JX:I

    .line 530
    .line 531
    invoke-static {v0, v5}, Lp80/l;->W(ILp80/m;)J

    .line 532
    .line 533
    .line 534
    move-result-wide v0

    .line 535
    iput-wide v0, p1, Ll09/cx;->V:J

    .line 536
    .line 537
    :cond_1e
    iget-object v0, v3, Ld89/jf;->JZ:Ljava/lang/Integer;

    .line 538
    .line 539
    if-eqz v0, :cond_1f

    .line 540
    .line 541
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 542
    .line 543
    .line 544
    move-result v0

    .line 545
    int-to-float v0, v0

    .line 546
    const/high16 v1, 0x42c80000    # 100.0f

    .line 547
    .line 548
    div-float/2addr v0, v1

    .line 549
    iput v0, p1, Ll09/cx;->W:F

    .line 550
    .line 551
    :cond_1f
    iget-object v6, v8, Lf80/m;->CG:Ljava/lang/Object;

    .line 552
    .line 553
    check-cast v6, Lh43/bb;

    .line 554
    .line 555
    iget-object v0, p0, Ld92/br;->CF:Ld89/n8;

    .line 556
    .line 557
    invoke-interface {v0}, Ld89/n8;->C()Lj84/b52;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    if-eqz v0, :cond_20

    .line 562
    .line 563
    new-instance v4, Ll09/jb;

    .line 564
    .line 565
    iget v0, v3, Ld89/jf;->JX:I

    .line 566
    .line 567
    invoke-static {v0, v5}, Lp80/l;->W(ILp80/m;)J

    .line 568
    .line 569
    .line 570
    move-result-wide v0

    .line 571
    invoke-direct {v4, v0, v1, v10, v10}, Ll09/jb;-><init>(JZZ)V

    .line 572
    .line 573
    .line 574
    goto :goto_7

    .line 575
    :cond_20
    iget v0, v3, Ld89/jf;->K0:I

    .line 576
    .line 577
    const/4 v4, 0x0

    .line 578
    if-eqz v0, :cond_22

    .line 579
    .line 580
    invoke-static {v0}, Ld2/fn;->X(I)I

    .line 581
    .line 582
    .line 583
    move-result v0

    .line 584
    iget v1, v3, Ld89/jf;->JX:I

    .line 585
    .line 586
    const/4 v3, 0x4

    .line 587
    if-eqz v0, :cond_21

    .line 588
    .line 589
    new-instance v4, Ll09/jb;

    .line 590
    .line 591
    invoke-static {v1, v5}, Lp80/l;->W(ILp80/m;)J

    .line 592
    .line 593
    .line 594
    move-result-wide v0

    .line 595
    invoke-direct {v4, v0, v1, v3}, Ll09/jb;-><init>(JI)V

    .line 596
    .line 597
    .line 598
    goto :goto_7

    .line 599
    :cond_21
    new-instance v4, Ll09/jb;

    .line 600
    .line 601
    invoke-static {v1, v5}, Lp80/l;->W(ILp80/m;)J

    .line 602
    .line 603
    .line 604
    move-result-wide v0

    .line 605
    new-instance v2, Lp80/j;

    .line 606
    .line 607
    invoke-direct {v2, v0, v1}, Lp80/j;-><init>(J)V

    .line 608
    .line 609
    .line 610
    sget-object v0, Lp80/m;->CK:Lp80/m;

    .line 611
    .line 612
    invoke-static {v3, v0}, Lp80/l;->W(ILp80/m;)J

    .line 613
    .line 614
    .line 615
    move-result-wide v0

    .line 616
    invoke-static {v2, v0, v1}, Ld37/b5;->B6(Lp80/j;J)Ljava/lang/Comparable;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    check-cast v0, Lp80/j;

    .line 621
    .line 622
    iget-wide v0, v0, Lp80/j;->CF:J

    .line 623
    .line 624
    const/4 v2, 0x6

    .line 625
    invoke-direct {v4, v0, v1, v2}, Ll09/jb;-><init>(JI)V

    .line 626
    .line 627
    .line 628
    :cond_22
    :goto_7
    iput-object v4, v6, Lh43/bb;->J:Ljava/lang/Object;

    .line 629
    .line 630
    :cond_23
    iget-object v0, p0, Ld92/br;->LG:Lp51/p;

    .line 631
    .line 632
    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-result-object v0

    .line 636
    check-cast v0, Ll13/q;

    .line 637
    .line 638
    if-nez v0, :cond_24

    .line 639
    .line 640
    iget-object v0, p0, Ld92/br;->LH:Lp51/p;

    .line 641
    .line 642
    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v0

    .line 646
    check-cast v0, Ll13/t;

    .line 647
    .line 648
    :cond_24
    if-eqz v0, :cond_25

    .line 649
    .line 650
    iput-object v0, p1, Ll09/cx;->B7:Ll09/n;

    .line 651
    .line 652
    :cond_25
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 653
    .line 654
    iget-object v0, v0, Ld92/b0;->C2:Ll15/d;

    .line 655
    .line 656
    if-eqz v0, :cond_26

    .line 657
    .line 658
    iput-object v0, p1, Ll09/cx;->B6:Ll15/d;

    .line 659
    .line 660
    :cond_26
    iget-object v0, p0, Ld92/br;->CF:Ld89/n8;

    .line 661
    .line 662
    invoke-interface {v0}, Ld89/n8;->C()Lj84/b52;

    .line 663
    .line 664
    .line 665
    move-result-object v0

    .line 666
    if-eqz v0, :cond_27

    .line 667
    .line 668
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 669
    .line 670
    iget-object v0, v0, Ld92/b0;->C2:Ll15/d;

    .line 671
    .line 672
    const/4 v1, 0x1

    .line 673
    if-eqz v0, :cond_28

    .line 674
    .line 675
    :cond_27
    const/4 v1, 0x0

    .line 676
    :cond_28
    iput-boolean v1, p1, Ll09/cx;->B2:Z

    .line 677
    .line 678
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 679
    .line 680
    iget-object v4, v0, Ld92/b0;->C5:Ljava/lang/Integer;

    .line 681
    .line 682
    iget-wide v0, v0, Ld92/b0;->C4:J

    .line 683
    .line 684
    invoke-static {v0, v1, v12, v13}, Lp80/j;->J(JJ)I

    .line 685
    .line 686
    .line 687
    move-result v0

    .line 688
    if-gtz v0, :cond_29

    .line 689
    .line 690
    if-nez v4, :cond_29

    .line 691
    .line 692
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 693
    .line 694
    iget-object v0, v0, Ld92/b0;->C6:Ljava/lang/Integer;

    .line 695
    .line 696
    if-eqz v0, :cond_2a

    .line 697
    .line 698
    :cond_29
    new-instance v3, Ld94/bh;

    .line 699
    .line 700
    invoke-direct {v3}, Ld94/bh;-><init>()V

    .line 701
    .line 702
    .line 703
    iget-object v0, p0, Ld92/br;->CL:Ld92/b0;

    .line 704
    .line 705
    iget-wide v1, v0, Ld92/b0;->C4:J

    .line 706
    .line 707
    iput-wide v1, v3, Ld94/bh;->B:J

    .line 708
    .line 709
    iput-object v4, v3, Ld94/bh;->C:Ljava/lang/Object;

    .line 710
    .line 711
    iget-object v0, v0, Ld92/b0;->C6:Ljava/lang/Integer;

    .line 712
    .line 713
    iput-object v0, v3, Ld94/bh;->D:Ljava/lang/Object;

    .line 714
    .line 715
    new-instance v0, Ld92/b8;

    .line 716
    .line 717
    invoke-direct {v0, p0, v10}, Ld92/b8;-><init>(Ld92/br;B)V

    .line 718
    .line 719
    .line 720
    iput-object v0, v3, Ld94/bh;->F:Ljava/lang/Object;

    .line 721
    .line 722
    new-instance v0, Ll17/f;

    .line 723
    .line 724
    invoke-direct {v0, v3}, Ll17/f;-><init>(Ld94/bh;)V

    .line 725
    .line 726
    .line 727
    iput-object v0, p1, Ll09/cx;->B9:Ll17/f;

    .line 728
    .line 729
    :cond_2a
    sget-object v0, Ll09/f1;->CF:Ll09/f1;

    .line 730
    .line 731
    iget-boolean v1, p0, Ld92/br;->L7:Z

    .line 732
    .line 733
    if-nez v1, :cond_2b

    .line 734
    .line 735
    const/4 v0, 0x0

    .line 736
    :cond_2b
    sget-object v1, Ll09/f1;->CG:Ll09/f1;

    .line 737
    .line 738
    iget-object v4, p0, Ld92/br;->CL:Ld92/b0;

    .line 739
    .line 740
    iget-boolean v2, v4, Ld92/b0;->Q:Z

    .line 741
    .line 742
    if-nez v2, :cond_2c

    .line 743
    .line 744
    const/4 v1, 0x0

    .line 745
    :cond_2c
    sget-object v2, Ll09/f1;->CH:Ll09/f1;

    .line 746
    .line 747
    iget-boolean v3, p0, Ld92/br;->L8:Z

    .line 748
    .line 749
    if-nez v3, :cond_2d

    .line 750
    .line 751
    const/4 v2, 0x0

    .line 752
    :cond_2d
    sget-object v3, Ll09/f1;->CJ:Ll09/f1;

    .line 753
    .line 754
    iget-boolean v4, v4, Ld92/b0;->CR:Z

    .line 755
    .line 756
    if-nez v4, :cond_2e

    .line 757
    .line 758
    const/4 v3, 0x0

    .line 759
    :cond_2e
    sget-object v4, Ll09/f1;->CK:Ll09/f1;

    .line 760
    .line 761
    iget-boolean v5, p0, Ld92/br;->L9:Z

    .line 762
    .line 763
    if-nez v5, :cond_2f

    .line 764
    .line 765
    const/4 v4, 0x0

    .line 766
    :cond_2f
    sget-object v5, Ll09/f1;->CM:Ll09/f1;

    .line 767
    .line 768
    invoke-virtual {p0}, Ld92/br;->BF()Z

    .line 769
    .line 770
    .line 771
    move-result v6

    .line 772
    if-nez v6, :cond_30

    .line 773
    .line 774
    const/4 v5, 0x0

    .line 775
    :cond_30
    sget-object v6, Ll09/f1;->CL:Ll09/f1;

    .line 776
    .line 777
    iget-object v7, v7, Ld92/bg;->X:Lb63/q;

    .line 778
    .line 779
    if-eqz v7, :cond_31

    .line 780
    .line 781
    iget-boolean v7, p0, Ld92/br;->L6:Z

    .line 782
    .line 783
    if-nez v7, :cond_32

    .line 784
    .line 785
    :cond_31
    const/4 v6, 0x0

    .line 786
    :cond_32
    filled-new-array/range {v0 .. v6}, [Ll09/f1;

    .line 787
    .line 788
    .line 789
    move-result-object v0

    .line 790
    invoke-static {v0}, Lp52/bs;->BD([Ljava/lang/Object;)Ljava/util/Set;

    .line 791
    .line 792
    .line 793
    move-result-object v0

    .line 794
    new-instance v1, Ll10/b;

    .line 795
    .line 796
    invoke-static {v0}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    invoke-direct {v1, v0}, Ll10/b;-><init>(Ljava/util/Set;)V

    .line 801
    .line 802
    .line 803
    iput-object v1, p1, Ll09/cx;->B5:Ll10/b;

    .line 804
    .line 805
    return-object v9

    .line 806
    :cond_33
    new-instance v0, Lcom/anthropic/claude/bell/sdk/NoMediaLegForACodeSession;

    .line 807
    .line 808
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 809
    .line 810
    .line 811
    throw v0

    .line 812
    :cond_34
    invoke-static {}, Lo80/k;->X()V

    .line 813
    .line 814
    .line 815
    return-object v11

    .line 816
    :cond_35
    invoke-static {}, Lo80/k;->X()V

    .line 817
    .line 818
    .line 819
    return-object v11
.end method
