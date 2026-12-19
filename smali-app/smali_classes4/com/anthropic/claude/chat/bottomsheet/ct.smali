.class public final Lcom/anthropic/claude/chat/bottomsheet/ct;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/m;


# instance fields
.field public final synthetic CF:Ld98/mm;


# direct methods
.method public constructor <init>(Ld98/mm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ct;->CF:Ld98/mm;

    return-void
.end method


# virtual methods
.method public final X5(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lk32/fm;

    .line 2
    .line 3
    iget-object v4, p1, Lk32/fm;->B:Ljava/lang/String;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/String;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    check-cast p4, Lh9/m;

    .line 14
    .line 15
    check-cast p5, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p5}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v7

    .line 21
    check-cast p4, Lh9/bf;

    .line 22
    .line 23
    const v0, 0x55b8f97

    .line 24
    .line 25
    .line 26
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ct;->CF:Ld98/mm;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    sget-object v8, Lh9/bs;->CL:Lh9/bs;

    .line 35
    .line 36
    sget-object v9, Lh9/l;->B:Lh9/bs;

    .line 37
    .line 38
    const v0, -0x3d7fcfd8

    .line 39
    .line 40
    .line 41
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Ld98/mm;->XB:Le89/gj;

    .line 45
    .line 46
    iget-object v6, v0, Le89/gj;->C:Le89/t;

    .line 47
    .line 48
    if-nez v6, :cond_1

    .line 49
    .line 50
    :cond_0
    const/4 v0, 0x0

    .line 51
    invoke-virtual {p4, v0}, Lh9/bf;->Z(Z)V

    .line 52
    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    goto/16 :goto_4

    .line 56
    .line 57
    :cond_1
    and-int/lit8 v0, v7, 0xe

    .line 58
    .line 59
    xor-int/lit8 v5, v0, 0x6

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    const/4 v2, 0x4

    .line 63
    if-le v5, v2, :cond_2

    .line 64
    .line 65
    invoke-virtual {p4, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_3

    .line 70
    .line 71
    :cond_2
    and-int/lit8 v0, v7, 0x6

    .line 72
    .line 73
    if-eq v0, v2, :cond_3

    .line 74
    .line 75
    const/4 v1, 0x0

    .line 76
    :cond_3
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    if-nez v1, :cond_4

    .line 81
    .line 82
    if-ne v3, v9, :cond_5

    .line 83
    .line 84
    :cond_4
    new-instance v0, Ld98/jh;

    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    invoke-direct {v0, p0, v4, v1}, Ld98/jh;-><init>(Ld98/mm;Ljava/lang/String;B)V

    .line 88
    .line 89
    .line 90
    sget-object v1, Lh9/dl;->B:Lf75/q;

    .line 91
    .line 92
    new-instance v3, Lh9/b3;

    .line 93
    .line 94
    invoke-direct {v3, v8, v0}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_5
    check-cast v3, Lh9/dq;

    .line 101
    .line 102
    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Lp51/k;

    .line 107
    .line 108
    if-nez v0, :cond_6

    .line 109
    .line 110
    const v0, 0x436c42b8

    .line 111
    .line 112
    .line 113
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 114
    .line 115
    .line 116
    :goto_0
    const/4 p3, 0x0

    .line 117
    invoke-virtual {p4, p3}, Lh9/bf;->Z(Z)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_6
    const v1, 0x436c42b9

    .line 122
    .line 123
    .line 124
    invoke-virtual {p4, v1}, Lh9/bf;->CD(I)V

    .line 125
    .line 126
    .line 127
    iget-object v0, v0, Lp51/k;->CF:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v0, Lf88/q;

    .line 130
    .line 131
    iget-object p3, v0, Lf88/q;->B:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {p4, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result p5

    .line 137
    const/4 v1, 0x1

    .line 138
    if-le v5, v2, :cond_7

    .line 139
    .line 140
    invoke-virtual {p4, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-nez v0, :cond_8

    .line 145
    .line 146
    :cond_7
    and-int/lit8 v0, v7, 0x6

    .line 147
    .line 148
    if-eq v0, v2, :cond_8

    .line 149
    .line 150
    const/4 v1, 0x0

    .line 151
    :cond_8
    or-int/2addr v1, p5

    .line 152
    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    or-int/2addr v0, v1

    .line 157
    new-instance v1, Ld71/ql;

    .line 158
    .line 159
    const/16 v2, 0x19

    .line 160
    .line 161
    invoke-direct {v1, p0, v4, p3, v2}, Ld71/ql;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 162
    .line 163
    .line 164
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    check-cast v0, Lp69/b;

    .line 169
    .line 170
    invoke-static {v0, p4}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    .line 171
    .line 172
    .line 173
    goto :goto_0

    .line 174
    :goto_1
    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    check-cast v0, Lp51/k;

    .line 179
    .line 180
    if-eqz v0, :cond_9

    .line 181
    .line 182
    iget-object v0, v0, Lp51/k;->CF:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v0, Lf88/q;

    .line 185
    .line 186
    iget-object v4, v0, Lf88/q;->B:Ljava/lang/String;

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_9
    iget-object v0, p0, Ld98/mm;->XG:Ljava/util/LinkedHashMap;

    .line 190
    .line 191
    new-instance v1, Lk32/fm;

    .line 192
    .line 193
    invoke-direct {v1, v4}, Lk32/fm;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Lf88/q;

    .line 201
    .line 202
    const/4 v4, 0x0

    .line 203
    if-eqz v0, :cond_a

    .line 204
    .line 205
    iget-object v4, v0, Lf88/q;->B:Ljava/lang/String;

    .line 206
    .line 207
    :cond_a
    if-nez v4, :cond_c

    .line 208
    .line 209
    if-nez p2, :cond_b

    .line 210
    .line 211
    const/4 p2, 0x0

    .line 212
    :cond_b
    move-object v4, p2

    .line 213
    if-eqz p2, :cond_0

    .line 214
    .line 215
    :cond_c
    :goto_2
    invoke-virtual {p4, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    const/4 v2, 0x1

    .line 224
    if-nez v0, :cond_d

    .line 225
    .line 226
    if-ne v5, v9, :cond_e

    .line 227
    .line 228
    :cond_d
    new-instance v0, Ld98/jh;

    .line 229
    .line 230
    invoke-direct {v0, p0, v4, v2}, Ld98/jh;-><init>(Ld98/mm;Ljava/lang/String;B)V

    .line 231
    .line 232
    .line 233
    sget-object v1, Lh9/dl;->B:Lf75/q;

    .line 234
    .line 235
    new-instance v5, Lh9/b3;

    .line 236
    .line 237
    invoke-direct {v5, v8, v0}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p4, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    :cond_e
    check-cast v5, Lh9/dq;

    .line 244
    .line 245
    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    check-cast v0, Lp51/k;

    .line 250
    .line 251
    if-eqz v0, :cond_f

    .line 252
    .line 253
    iget-object v0, v0, Lp51/k;->CG:Ljava/lang/Object;

    .line 254
    .line 255
    check-cast v0, Ljava/lang/Boolean;

    .line 256
    .line 257
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    const/4 p0, 0x1

    .line 262
    if-eq v0, v2, :cond_10

    .line 263
    .line 264
    :cond_f
    const/4 p0, 0x0

    .line 265
    :cond_10
    new-instance v2, Le89/r;

    .line 266
    .line 267
    invoke-interface {v5}, Lh9/dq;->getValue()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    check-cast v1, Ljava/util/List;

    .line 272
    .line 273
    and-int/lit16 v7, v7, 0x380

    .line 274
    .line 275
    check-cast v6, Lf41/t;

    .line 276
    .line 277
    const v0, -0x1d87f2f

    .line 278
    .line 279
    .line 280
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 281
    .line 282
    .line 283
    sget-object v3, Lf41/cn;->D:Li9/d;

    .line 284
    .line 285
    if-nez v3, :cond_11

    .line 286
    .line 287
    new-instance v0, Ld48/bh;

    .line 288
    .line 289
    const/16 v3, 0x12

    .line 290
    .line 291
    invoke-direct {v0, v3}, Ld48/bh;-><init>(B)V

    .line 292
    .line 293
    .line 294
    new-instance v3, Li9/d;

    .line 295
    .line 296
    const v5, 0x14c545ee

    .line 297
    .line 298
    .line 299
    invoke-direct {v3, v5, v0, p3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    .line 300
    .line 301
    .line 302
    sput-object v3, Lf41/cn;->D:Li9/d;

    .line 303
    .line 304
    :cond_11
    iget-object v0, v6, Lf41/t;->CF:Lf41/j3;

    .line 305
    .line 306
    iget-object v5, v0, Lf41/j3;->CG:Lf41/l0;

    .line 307
    .line 308
    iget-object v5, v5, Lf41/l0;->B:Ljava/lang/String;

    .line 309
    .line 310
    const/4 v8, 0x0

    .line 311
    if-eqz v5, :cond_12

    .line 312
    .line 313
    iget-object v0, v0, Lf41/j3;->CH:Lf33/p;

    .line 314
    .line 315
    invoke-virtual {v0, v5, v4}, Lf33/p;->B(Ljava/lang/String;Ljava/lang/String;)Lf33/n;

    .line 316
    .line 317
    .line 318
    move-result-object v8

    .line 319
    :cond_12
    if-nez v8, :cond_13

    .line 320
    .line 321
    const v0, 0x370f7e3b

    .line 322
    .line 323
    .line 324
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {p4, p3}, Lh9/bf;->Z(Z)V

    .line 328
    .line 329
    .line 330
    const/4 v0, 0x0

    .line 331
    goto :goto_3

    .line 332
    :cond_13
    const v0, 0x370f7e3c

    .line 333
    .line 334
    .line 335
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 336
    .line 337
    .line 338
    iget-object v5, v6, Lf41/t;->CF:Lf41/j3;

    .line 339
    .line 340
    iget-object v0, v6, Lf41/t;->CG:Lf41/l9;

    .line 341
    .line 342
    iget-object v6, v5, Lf41/j3;->CG:Lf41/l0;

    .line 343
    .line 344
    iget-object v9, v6, Lf41/l0;->B:Ljava/lang/String;

    .line 345
    .line 346
    invoke-virtual {v0}, Lf41/l9;->D()Lj18/d59;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    invoke-static {v0}, Lf16/cm;->BZ(Lj18/d59;)Z

    .line 351
    .line 352
    .line 353
    move-result p2

    .line 354
    invoke-virtual {p4, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    invoke-virtual {p4, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v6

    .line 362
    or-int/2addr v0, v6

    .line 363
    invoke-virtual {p4, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v6

    .line 367
    or-int/2addr v0, v6

    .line 368
    new-instance v6, Lf36/z0;

    .line 369
    .line 370
    const/16 p3, 0x16

    .line 371
    .line 372
    invoke-direct {v6, v5, v4, v8, p3}, Lf36/z0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 373
    .line 374
    .line 375
    invoke-static {p4, v0, v6}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object p3

    .line 379
    check-cast p3, Lp69/b;

    .line 380
    .line 381
    shl-int/lit8 v0, v7, 0x3

    .line 382
    .line 383
    and-int/lit16 p5, v0, 0x1f80

    .line 384
    .line 385
    invoke-static/range {v8 .. v15}, Lf04/f0;->BK(Lf33/n;Ljava/lang/String;ZZZLp69/b;Lh9/m;I)Li9/d;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    const/4 v4, 0x0

    .line 390
    invoke-virtual {p4, v4}, Lh9/bf;->Z(Z)V

    .line 391
    .line 392
    .line 393
    :goto_3
    new-instance v4, Lb59/bl;

    .line 394
    .line 395
    invoke-direct {v4, v3, v0}, Lb59/bl;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    const/4 p3, 0x0

    .line 399
    invoke-virtual {p4, p3}, Lh9/bf;->Z(Z)V

    .line 400
    .line 401
    .line 402
    invoke-direct {v2, p0, v1, v4}, Le89/r;-><init>(ZLjava/util/List;Lb59/bl;)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {p4, p3}, Lh9/bf;->Z(Z)V

    .line 406
    .line 407
    .line 408
    :goto_4
    const/4 v0, 0x0

    .line 409
    invoke-virtual {p4, v0}, Lh9/bf;->Z(Z)V

    .line 410
    .line 411
    .line 412
    return-object v2
.end method
