.class public final Lcom/anthropic/claude/conversation/channel/d;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CH:B

.field public final synthetic CJ:Lf84/x;

.field public final synthetic CK:Lf84/cs;

.field public final synthetic CL:Lp70/b2;

.field public final synthetic CM:Lcom/anthropic/claude/conversation/channel/f;


# direct methods
.method public constructor <init>(Lf84/x;Lf84/cs;Lp70/b2;Lcom/anthropic/claude/conversation/channel/f;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/conversation/channel/d;->CJ:Lf84/x;

    iput-object p2, p0, Lcom/anthropic/claude/conversation/channel/d;->CK:Lf84/cs;

    iput-object p3, p0, Lcom/anthropic/claude/conversation/channel/d;->CL:Lp70/b2;

    iput-object p4, p0, Lcom/anthropic/claude/conversation/channel/d;->CM:Lcom/anthropic/claude/conversation/channel/f;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    move-object/from16 v11, p0

    .line 5
    .line 6
    iget-byte v0, v11, Lcom/anthropic/claude/conversation/channel/d;->CH:B

    .line 7
    .line 8
    iget-object v4, v11, Lcom/anthropic/claude/conversation/channel/d;->CM:Lcom/anthropic/claude/conversation/channel/f;

    .line 9
    .line 10
    iget-object v5, v11, Lcom/anthropic/claude/conversation/channel/d;->CJ:Lf84/x;

    .line 11
    .line 12
    sget-object v8, Lp59/b;->CF:Lp59/b;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    if-eq v0, v1, :cond_17

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    if-eq v0, v1, :cond_19

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_0
    iget-object v0, v5, Lf84/x;->C:Ljava/util/Map;

    .line 24
    .line 25
    if-eqz v0, :cond_1e

    .line 26
    .line 27
    const-string v1, "questions"

    .line 28
    .line 29
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v18

    .line 33
    check-cast v18, Lq14/n;

    .line 34
    .line 35
    if-eqz v18, :cond_1e

    .line 36
    .line 37
    iget-object v0, v11, Lcom/anthropic/claude/conversation/channel/d;->CK:Lf84/cs;

    .line 38
    .line 39
    iget-object v1, v0, Lf84/cs;->CG:Lf88/gl;

    .line 40
    .line 41
    iget-object v14, v0, Lf84/cs;->CH:Ljava/util/Map;

    .line 42
    .line 43
    sget-object v0, Lf84/l;->B:Ljava/util/Set;

    .line 44
    .line 45
    iget-object v0, v1, Lf88/gl;->F:Ljava/util/List;

    .line 46
    .line 47
    new-instance v6, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v16

    .line 56
    :cond_1
    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    move-object v1, v0

    .line 67
    check-cast v1, Lf88/g9;

    .line 68
    .line 69
    iget-object v1, v1, Lf88/g9;->B:Ljava/lang/String;

    .line 70
    .line 71
    invoke-interface {v14, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 82
    .line 83
    const/16 v0, 0xa

    .line 84
    .line 85
    invoke-static {v6, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-static {v0}, Lp52/bl;->B7(I)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    const/16 v1, 0x10

    .line 94
    .line 95
    if-ge v0, v1, :cond_3

    .line 96
    .line 97
    move v0, v1

    .line 98
    :cond_3
    invoke-direct {v7, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    const/4 v9, 0x0

    .line 106
    :goto_1
    if-ge v9, v1, :cond_d

    .line 107
    .line 108
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v15

    .line 112
    add-int/lit8 v9, v9, 0x1

    .line 113
    .line 114
    move-object v12, v15

    .line 115
    check-cast v12, Lf88/g9;

    .line 116
    .line 117
    iget-object v0, v12, Lf88/g9;->B:Ljava/lang/String;

    .line 118
    .line 119
    invoke-static {v14, v0}, Lp52/bk;->B9(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    check-cast v13, Lf88/l7;

    .line 124
    .line 125
    iget-object v0, v13, Lf88/l7;->B:Ljava/util/List;

    .line 126
    .line 127
    new-instance v10, Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 133
    .line 134
    .line 135
    move-result-object v16

    .line 136
    :cond_4
    :goto_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_8

    .line 141
    .line 142
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    check-cast v2, Ljava/lang/String;

    .line 147
    .line 148
    iget-object v0, v12, Lf88/g9;->D:Lf88/gf;

    .line 149
    .line 150
    invoke-interface {v0}, Lf88/gf;->N()Ljava/util/List;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 155
    .line 156
    .line 157
    move-result-object v17

    .line 158
    :cond_5
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    const/4 v3, 0x0

    .line 163
    if-eqz v0, :cond_6

    .line 164
    .line 165
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    move-object v0, v3

    .line 170
    check-cast v0, Lf88/gh;

    .line 171
    .line 172
    iget-object v0, v0, Lf88/gh;->B:Ljava/lang/String;

    .line 173
    .line 174
    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_5

    .line 179
    .line 180
    :cond_6
    check-cast v3, Lf88/gh;

    .line 181
    .line 182
    const/4 v0, 0x0

    .line 183
    if-eqz v3, :cond_7

    .line 184
    .line 185
    iget-object v0, v3, Lf88/gh;->C:Ljava/lang/String;

    .line 186
    .line 187
    :cond_7
    if-eqz v0, :cond_4

    .line 188
    .line 189
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_8
    iget-object v0, v13, Lf88/l7;->C:Ljava/lang/String;

    .line 194
    .line 195
    if-eqz v0, :cond_9

    .line 196
    .line 197
    invoke-static {v0}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    if-eqz v3, :cond_9

    .line 206
    .line 207
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    if-gtz v0, :cond_a

    .line 212
    .line 213
    :cond_9
    const/4 v3, 0x0

    .line 214
    :cond_a
    iget-object v0, v12, Lf88/g9;->D:Lf88/gf;

    .line 215
    .line 216
    instance-of v0, v0, Lf88/gc;

    .line 217
    .line 218
    if-eqz v0, :cond_b

    .line 219
    .line 220
    invoke-static {v3}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-static {v10, v0}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    goto :goto_3

    .line 229
    :cond_b
    invoke-static {v10}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    check-cast v0, Ljava/lang/String;

    .line 234
    .line 235
    if-eqz v0, :cond_c

    .line 236
    .line 237
    move-object v3, v0

    .line 238
    :cond_c
    invoke-static {v3}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    :goto_3
    invoke-interface {v7, v15, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    goto/16 :goto_1

    .line 246
    .line 247
    :cond_d
    invoke-virtual {v7}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    check-cast v3, Ljava/lang/Iterable;

    .line 252
    .line 253
    instance-of v0, v3, Ljava/util/Collection;

    .line 254
    .line 255
    if-eqz v0, :cond_e

    .line 256
    .line 257
    move-object v0, v3

    .line 258
    check-cast v0, Ljava/util/Collection;

    .line 259
    .line 260
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    if-nez v0, :cond_16

    .line 265
    .line 266
    :cond_e
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 267
    .line 268
    .line 269
    move-result-object v16

    .line 270
    :cond_f
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-eqz v0, :cond_16

    .line 275
    .line 276
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    check-cast v0, Ljava/util/List;

    .line 281
    .line 282
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-nez v0, :cond_f

    .line 287
    .line 288
    invoke-virtual {v7}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    check-cast v3, Ljava/lang/Iterable;

    .line 293
    .line 294
    const/16 v14, 0xa

    .line 295
    .line 296
    invoke-static {v3, v14}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    invoke-static {v0}, Lp52/bl;->B7(I)I

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    const/16 v1, 0x10

    .line 305
    .line 306
    if-ge v0, v1, :cond_10

    .line 307
    .line 308
    move v0, v1

    .line 309
    :cond_10
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 310
    .line 311
    invoke-direct {v6, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 315
    .line 316
    .line 317
    move-result-object v17

    .line 318
    :goto_4
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    if-eqz v0, :cond_15

    .line 323
    .line 324
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    check-cast v0, Ljava/util/Map$Entry;

    .line 329
    .line 330
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    check-cast v1, Lf88/g9;

    .line 335
    .line 336
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    check-cast v3, Ljava/util/List;

    .line 341
    .line 342
    iget-object v9, v1, Lf88/g9;->C:Ljava/lang/String;

    .line 343
    .line 344
    iget-object v0, v1, Lf88/g9;->D:Lf88/gf;

    .line 345
    .line 346
    instance-of v0, v0, Lf88/gc;

    .line 347
    .line 348
    const-string v16, "[No preference]"

    .line 349
    .line 350
    if-eqz v0, :cond_13

    .line 351
    .line 352
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    if-eqz v0, :cond_11

    .line 357
    .line 358
    invoke-static/range {v16 .. v16}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    :cond_11
    new-instance v7, Ljava/util/ArrayList;

    .line 363
    .line 364
    invoke-static {v3, v14}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    invoke-direct {v7, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 369
    .line 370
    .line 371
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 372
    .line 373
    .line 374
    move-result-object v16

    .line 375
    :goto_5
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    if-eqz v0, :cond_12

    .line 380
    .line 381
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    check-cast v0, Ljava/lang/String;

    .line 386
    .line 387
    invoke-static {v0}, Lq14/p;->D(Ljava/lang/String;)Lq14/b9;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    goto :goto_5

    .line 395
    :cond_12
    new-instance v0, Lq14/f;

    .line 396
    .line 397
    invoke-direct {v0, v7}, Lq14/f;-><init>(Ljava/util/List;)V

    .line 398
    .line 399
    .line 400
    goto :goto_6

    .line 401
    :cond_13
    invoke-static {v3}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    check-cast v0, Ljava/lang/String;

    .line 406
    .line 407
    if-eqz v0, :cond_14

    .line 408
    .line 409
    move-object/from16 v16, v0

    .line 410
    .line 411
    :cond_14
    invoke-static/range {v16 .. v16}, Lq14/p;->D(Ljava/lang/String;)Lq14/b9;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    :goto_6
    invoke-interface {v6, v9, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    goto :goto_4

    .line 419
    :cond_15
    move-object/from16 v0, v18

    .line 420
    .line 421
    invoke-static {v0, v6}, Lj18/c1;->C(Lq14/n;Ljava/util/Map;)Ljava/util/Map;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    goto :goto_7

    .line 426
    :cond_16
    const/4 v0, 0x0

    .line 427
    :goto_7
    if-nez v0, :cond_1b

    .line 428
    .line 429
    iget-object v0, v11, Lcom/anthropic/claude/conversation/channel/d;->CL:Lp70/b2;

    .line 430
    .line 431
    const/4 v1, 0x1

    .line 432
    iput-boolean v1, v0, Lp70/b2;->CF:Z

    .line 433
    .line 434
    iput-byte v1, v11, Lcom/anthropic/claude/conversation/channel/d;->CH:B

    .line 435
    .line 436
    new-instance v0, Lf84/ck;

    .line 437
    .line 438
    invoke-direct {v0, v4, v11, v1}, Lf84/ck;-><init>(Lcom/anthropic/claude/conversation/channel/f;Lp58/f;B)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v4, v5, v0}, Lcom/anthropic/claude/conversation/channel/f;->CT(Lf84/x;Lf84/ck;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object p1

    .line 445
    move-object/from16 v0, p1

    .line 446
    .line 447
    if-eq v0, v8, :cond_1c

    .line 448
    .line 449
    :cond_17
    check-cast p1, Ljava/lang/Boolean;

    .line 450
    .line 451
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 452
    .line 453
    .line 454
    move-result v0

    .line 455
    if-eqz v0, :cond_1a

    .line 456
    .line 457
    iget-object v0, v4, Lcom/anthropic/claude/conversation/channel/f;->CL:Lf84/c5;

    .line 458
    .line 459
    iget-object v4, v5, Lf84/x;->B:Lf84/z;

    .line 460
    .line 461
    iget-object v1, v4, Lf84/z;->B:Ljava/lang/String;

    .line 462
    .line 463
    iget-object v2, v4, Lf84/z;->C:Ljava/lang/String;

    .line 464
    .line 465
    iget-object v3, v4, Lf84/z;->D:Ljava/lang/String;

    .line 466
    .line 467
    iget-object v4, v4, Lf84/z;->F:Ljava/lang/String;

    .line 468
    .line 469
    invoke-static {v4}, Lk27/b;->D(Ljava/lang/String;)Z

    .line 470
    .line 471
    .line 472
    move-result v5

    .line 473
    if-eqz v5, :cond_18

    .line 474
    .line 475
    const/4 v4, 0x0

    .line 476
    :cond_18
    const/4 v5, 0x2

    .line 477
    iput-byte v5, v11, Lcom/anthropic/claude/conversation/channel/d;->CH:B

    .line 478
    .line 479
    move-object v6, v11

    .line 480
    const/4 v5, 0x0

    .line 481
    invoke-interface/range {v0 .. v6}, Lf84/c5;->G(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object p1

    .line 485
    move-object/from16 v0, p1

    .line 486
    .line 487
    if-eq v0, v8, :cond_1c

    .line 488
    .line 489
    :cond_19
    check-cast p1, Ld27/g;

    .line 490
    .line 491
    return-object p1

    .line 492
    :cond_1a
    const/4 v0, 0x0

    .line 493
    return-object v0

    .line 494
    :cond_1b
    new-instance v3, Lf84/cj;

    .line 495
    .line 496
    const/4 v1, 0x0

    .line 497
    invoke-direct {v3, v5, v1}, Lf84/cj;-><init>(Lf84/x;B)V

    .line 498
    .line 499
    .line 500
    new-instance v1, Lf41/kp;

    .line 501
    .line 502
    const/16 v2, 0x16

    .line 503
    .line 504
    invoke-direct {v1, v4, v5, v0, v2}, Lf41/kp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 505
    .line 506
    .line 507
    const/4 v0, 0x3

    .line 508
    iput-byte v0, v11, Lcom/anthropic/claude/conversation/channel/d;->CH:B

    .line 509
    .line 510
    new-instance v0, Lf44/jz;

    .line 511
    .line 512
    const/16 v2, 0x8

    .line 513
    .line 514
    invoke-direct {v0, v4, v11, v2}, Lf44/jz;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v4, v5, v3, v1, v0}, Lcom/anthropic/claude/conversation/channel/f;->DN(Lf84/x;Lp69/g;Lp69/j;Lf44/jz;)Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v0

    .line 521
    if-ne v0, v8, :cond_1d

    .line 522
    .line 523
    :cond_1c
    return-object v8

    .line 524
    :cond_1d
    return-object v0

    .line 525
    :cond_1e
    new-instance v0, Ld27/c;

    .line 526
    .line 527
    new-instance v1, Lcom/anthropic/claude/conversation/channel/NotTheRequestDrawn;

    .line 528
    .line 529
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 530
    .line 531
    .line 532
    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    .line 533
    .line 534
    .line 535
    return-object v0
.end method
