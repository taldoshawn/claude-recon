.class public final Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic CK:I


# instance fields
.field public final CF:Lp51/h;

.field public final CG:Lp51/h;

.field public final CH:Lp51/h;

.field public final CJ:Lp51/h;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    new-instance v0, Lf24/d;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->CF:Lp51/h;

    new-instance v0, Lf24/d;

    invoke-direct {v0, p0, v1}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->CG:Lp51/h;

    new-instance v0, Lf24/d;

    const/4 v2, 0x2

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->CH:Lp51/h;

    new-instance v0, Lf24/d;

    const/4 v2, 0x3

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->CJ:Lp51/h;

    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;Landroid/content/Intent;Ld59/m;)V
    .locals 33

    .line 1
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    if-eqz v3, :cond_23

    .line 6
    .line 7
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v10, 0x3

    .line 12
    sparse-switch v0, :sswitch_data_0

    .line 13
    .line 14
    .line 15
    goto/16 :goto_7

    .line 16
    .line 17
    :sswitch_0
    const-string v0, "com.anthropic.claude.action.CCR_PERMISSION_APPROVE"

    .line 18
    .line 19
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v10, 0x1

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    goto/16 :goto_7

    .line 27
    .line 28
    :sswitch_1
    const-string v0, "com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT"

    .line 29
    .line 30
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    goto/16 :goto_7

    .line 37
    .line 38
    :sswitch_2
    const-string v0, "com.anthropic.claude.action.CCR_PERMISSION_DENY"

    .line 39
    .line 40
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/4 v10, 0x2

    .line 45
    if-nez v0, :cond_0

    .line 46
    .line 47
    goto/16 :goto_7

    .line 48
    .line 49
    :sswitch_3
    const-string v0, "com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT_AND_PROMPT_TAP"

    .line 50
    .line 51
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_23

    .line 56
    .line 57
    :cond_0
    invoke-static/range {p2 .. p2}, Lf07/l;->BH(Landroid/content/Intent;)Lf24/c;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    new-instance v11, Le98/bn;

    .line 62
    .line 63
    move-object/from16 v9, p0

    .line 64
    .line 65
    iget-object v1, v9, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->CF:Lp51/h;

    .line 66
    .line 67
    move-object/from16 v31, v1

    .line 68
    .line 69
    iget-object v0, v9, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->CG:Lp51/h;

    .line 70
    .line 71
    iget-object v2, v9, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->CJ:Lp51/h;

    .line 72
    .line 73
    move-object/from16 v16, v2

    .line 74
    .line 75
    iget-object v3, v9, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->CH:Lp51/h;

    .line 76
    .line 77
    move-object/from16 v17, v3

    .line 78
    .line 79
    invoke-direct {v11, v1, v0, v2, v3}, Le98/bn;-><init>(Lp51/h;Lp51/h;Lp51/h;Lp51/h;)V

    .line 80
    .line 81
    .line 82
    iget-object v0, v11, Le98/bn;->CG:Ljava/lang/Object;

    .line 83
    .line 84
    move-object/from16 v30, v0

    .line 85
    .line 86
    check-cast v30, Lp51/h;

    .line 87
    .line 88
    new-instance v0, Lf20/dp;

    .line 89
    .line 90
    const-string v4, ""

    .line 91
    .line 92
    const-string v5, "30bafcf6a06b"

    .line 93
    .line 94
    move-object/from16 v2, p1

    .line 95
    .line 96
    const/4 v1, 0x0

    .line 97
    const/4 v3, 0x0

    .line 98
    const/4 v6, 0x1

    .line 99
    const/4 v7, 0x3

    .line 100
    invoke-direct/range {v0 .. v7}, Lf20/dp;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 101
    .line 102
    .line 103
    new-instance v12, Lb13/c4;

    .line 104
    .line 105
    iget v13, v8, Lf24/c;->L:I

    .line 106
    .line 107
    move-object v15, v2

    .line 108
    invoke-direct {v12, v9, v2, v13}, Lb13/c4;-><init>(Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;Landroid/content/Context;I)V

    .line 109
    .line 110
    .line 111
    new-instance v4, Le71/d8;

    .line 112
    .line 113
    const/4 v7, 0x2

    .line 114
    invoke-direct {v4, v2, v7}, Le71/d8;-><init>(Landroid/content/Context;B)V

    .line 115
    .line 116
    .line 117
    const-string v14, "CCRPermissionActionReceiver: missing extras: "

    .line 118
    .line 119
    invoke-static {v10}, Lf16/rj;->F(I)Z

    .line 120
    .line 121
    .line 122
    move-result v32

    .line 123
    invoke-static {v10}, Lf16/rj;->D(I)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-nez v2, :cond_1

    .line 128
    .line 129
    invoke-static {v10}, Lf16/rj;->F(I)Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_3

    .line 134
    .line 135
    :cond_1
    invoke-virtual {v0}, Lf20/dp;->invoke()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Ljava/lang/Boolean;

    .line 140
    .line 141
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_3

    .line 146
    .line 147
    invoke-static {v10}, Lf16/rj;->F(I)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_2

    .line 152
    .line 153
    :try_start_0
    iget-object v0, v8, Lf24/c;->C:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v12, v0}, Lb13/c4;->BG(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 156
    .line 157
    .line 158
    :catchall_0
    :cond_2
    const/4 v0, 0x7

    .line 159
    invoke-virtual {v11, v10, v8, v0}, Le98/bn;->BP(ILf24/c;I)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_3
    iget-object v5, v8, Lf24/c;->B:Ljava/lang/String;

    .line 164
    .line 165
    if-eqz v5, :cond_4

    .line 166
    .line 167
    iget-object v6, v8, Lf24/c;->C:Ljava/lang/String;

    .line 168
    .line 169
    if-eqz v6, :cond_4

    .line 170
    .line 171
    iget-object v0, v8, Lf24/c;->D:Ljava/lang/String;

    .line 172
    .line 173
    if-eqz v0, :cond_4

    .line 174
    .line 175
    iget-object v2, v8, Lf24/c;->F:Ljava/lang/String;

    .line 176
    .line 177
    if-eqz v2, :cond_4

    .line 178
    .line 179
    new-instance v9, Lf24/b;

    .line 180
    .line 181
    invoke-direct {v9, v5, v6, v0, v2}, Lf24/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    goto :goto_0

    .line 185
    :cond_4
    const/4 v9, 0x0

    .line 186
    :goto_0
    sget-object v6, Lg59/z;->CG:Lg59/z;

    .line 187
    .line 188
    if-nez v9, :cond_9

    .line 189
    .line 190
    :try_start_1
    iget-object v0, v8, Lf24/c;->C:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v12, v0}, Lb13/c4;->BG(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 193
    .line 194
    .line 195
    :catchall_1
    :try_start_2
    new-instance v7, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 196
    .line 197
    const-string v4, "session"

    .line 198
    .line 199
    iget-object v0, v8, Lf24/c;->B:Ljava/lang/String;

    .line 200
    .line 201
    if-eqz v0, :cond_5

    .line 202
    .line 203
    const/4 v4, 0x0

    .line 204
    :cond_5
    const-string v5, "request"

    .line 205
    .line 206
    iget-object v0, v8, Lf24/c;->C:Ljava/lang/String;

    .line 207
    .line 208
    if-eqz v0, :cond_6

    .line 209
    .line 210
    const/4 v5, 0x0

    .line 211
    :cond_6
    const-string v9, "account"

    .line 212
    .line 213
    iget-object v0, v8, Lf24/c;->D:Ljava/lang/String;

    .line 214
    .line 215
    if-eqz v0, :cond_7

    .line 216
    .line 217
    const/4 v9, 0x0

    .line 218
    :cond_7
    const-string v0, "organization"

    .line 219
    .line 220
    iget-object v2, v8, Lf24/c;->F:Ljava/lang/String;

    .line 221
    .line 222
    if-eqz v2, :cond_8

    .line 223
    .line 224
    const/4 v0, 0x0

    .line 225
    :cond_8
    filled-new-array {v4, v5, v9, v0}, [Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    const/4 v2, 0x0

    .line 234
    const/4 v4, 0x0

    .line 235
    const/16 v5, 0x3f

    .line 236
    .line 237
    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v14, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-direct {v7, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    const/4 v0, 0x6

    .line 249
    invoke-static {v7, v6, v1, v0}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 250
    .line 251
    .line 252
    :catchall_2
    const/4 v0, 0x5

    .line 253
    invoke-virtual {v11, v10, v8, v0}, Le98/bn;->BP(ILf24/c;I)V

    .line 254
    .line 255
    .line 256
    goto/16 :goto_7

    .line 257
    .line 258
    :cond_9
    iget-object v14, v8, Lf24/c;->P:Lg42/h;

    .line 259
    .line 260
    if-nez v14, :cond_b

    .line 261
    .line 262
    :cond_a
    const/4 v3, 0x0

    .line 263
    goto :goto_1

    .line 264
    :cond_b
    invoke-interface/range {v17 .. v17}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    check-cast v0, Lg62/c;

    .line 269
    .line 270
    invoke-interface {v0}, Lg62/c;->F()Lp80/n;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    iget-wide v0, v0, Lp80/n;->CF:J

    .line 275
    .line 276
    iget-wide v2, v14, Lg42/h;->C:J

    .line 277
    .line 278
    cmp-long v0, v0, v2

    .line 279
    .line 280
    const/16 v3, 0xc

    .line 281
    .line 282
    if-gez v0, :cond_c

    .line 283
    .line 284
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    const/16 v3, 0xd

    .line 289
    .line 290
    if-eq v0, v7, :cond_a

    .line 291
    .line 292
    :cond_c
    :goto_1
    if-eqz v3, :cond_e

    .line 293
    .line 294
    invoke-static {v10}, Lf16/rj;->F(I)Z

    .line 295
    .line 296
    .line 297
    move-result v0

    .line 298
    if-eqz v0, :cond_d

    .line 299
    .line 300
    :try_start_3
    iget-object v0, v8, Lf24/c;->C:Ljava/lang/String;

    .line 301
    .line 302
    invoke-virtual {v12, v0}, Lb13/c4;->BG(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 303
    .line 304
    .line 305
    :catchall_3
    :cond_d
    invoke-virtual {v11, v10, v8, v3}, Le98/bn;->BP(ILf24/c;I)V

    .line 306
    .line 307
    .line 308
    return-void

    .line 309
    :cond_e
    new-instance v0, Lf16/c69;

    .line 310
    .line 311
    const/16 v1, 0x13

    .line 312
    .line 313
    invoke-direct {v0, v11, v9, v1}, Lf16/c69;-><init>(Ljava/lang/Object;Lg51/c;B)V

    .line 314
    .line 315
    .line 316
    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    .line 317
    .line 318
    .line 319
    move-result-object v17

    .line 320
    invoke-static {v10}, Lf16/rj;->D(I)Z

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    if-nez v0, :cond_f

    .line 325
    .line 326
    invoke-static {v10}, Lf16/rj;->F(I)Z

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    if-eqz v0, :cond_14

    .line 331
    .line 332
    :cond_f
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    if-eqz v0, :cond_10

    .line 337
    .line 338
    const/4 v1, 0x0

    .line 339
    const/4 v2, 0x1

    .line 340
    if-eq v0, v2, :cond_11

    .line 341
    .line 342
    if-eq v0, v7, :cond_11

    .line 343
    .line 344
    const/4 v1, 0x1

    .line 345
    goto :goto_2

    .line 346
    :cond_10
    invoke-virtual/range {v17 .. v17}, Lp51/p;->getValue()Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    check-cast v0, Ljava/lang/Boolean;

    .line 351
    .line 352
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    :cond_11
    :goto_2
    if-eqz v1, :cond_14

    .line 357
    .line 358
    invoke-virtual/range {v17 .. v17}, Lp51/p;->getValue()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    check-cast v0, Ljava/lang/Boolean;

    .line 363
    .line 364
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    const/16 v3, 0xb

    .line 369
    .line 370
    if-nez v0, :cond_12

    .line 371
    .line 372
    const/4 v3, 0x5

    .line 373
    :cond_12
    invoke-static {v10}, Lf16/rj;->F(I)Z

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    if-eqz v0, :cond_13

    .line 378
    .line 379
    :try_start_4
    iget-object v0, v8, Lf24/c;->C:Ljava/lang/String;

    .line 380
    .line 381
    invoke-virtual {v12, v0}, Lb13/c4;->BG(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 382
    .line 383
    .line 384
    :catchall_4
    :cond_13
    invoke-virtual {v11, v10, v8, v3}, Le98/bn;->BP(ILf24/c;I)V

    .line 385
    .line 386
    .line 387
    return-void

    .line 388
    :cond_14
    invoke-static {v10}, Lf16/rj;->D(I)Z

    .line 389
    .line 390
    .line 391
    move-result v0

    .line 392
    if-eqz v0, :cond_15

    .line 393
    .line 394
    if-nez v14, :cond_15

    .line 395
    .line 396
    iget-object v0, v8, Lf24/c;->H:Ljava/lang/String;

    .line 397
    .line 398
    invoke-static {v0}, Lg42/r;->B(Ljava/lang/String;)Z

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    if-nez v0, :cond_15

    .line 403
    .line 404
    const/16 v0, 0xa

    .line 405
    .line 406
    invoke-virtual {v11, v10, v8, v0}, Le98/bn;->BP(ILf24/c;I)V

    .line 407
    .line 408
    .line 409
    return-void

    .line 410
    :cond_15
    if-eqz v32, :cond_17

    .line 411
    .line 412
    const-string v0, "ccr_comment"

    .line 413
    .line 414
    move-object/from16 v1, p2

    .line 415
    .line 416
    invoke-static {v1, v0}, Lg28/c;->N(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    const/16 v23, 0x0

    .line 421
    .line 422
    if-eqz v0, :cond_16

    .line 423
    .line 424
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v23

    .line 428
    :cond_16
    if-eqz v23, :cond_17

    .line 429
    .line 430
    invoke-static/range {v23 .. v23}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    .line 431
    .line 432
    .line 433
    move-result v0

    .line 434
    if-eqz v0, :cond_18

    .line 435
    .line 436
    :cond_17
    const/16 v23, 0x0

    .line 437
    .line 438
    :cond_18
    const/4 v3, 0x0

    .line 439
    if-nez v14, :cond_19

    .line 440
    .line 441
    invoke-interface/range {v16 .. v16}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    check-cast v0, Lg53/m;

    .line 446
    .line 447
    iget-object v1, v9, Lf24/b;->D:Ljava/lang/String;

    .line 448
    .line 449
    iget-object v2, v9, Lf24/b;->F:Ljava/lang/String;

    .line 450
    .line 451
    invoke-virtual {v0, v1, v2}, Lg53/m;->BB(Ljava/lang/String;Ljava/lang/String;)Z

    .line 452
    .line 453
    .line 454
    move-result v0

    .line 455
    if-eqz v0, :cond_19

    .line 456
    .line 457
    const/4 v3, 0x1

    .line 458
    :cond_19
    :try_start_5
    iget-object v0, v9, Lf24/b;->B:Ljava/lang/String;

    .line 459
    .line 460
    move-object/from16 v17, v0

    .line 461
    .line 462
    iget-object v0, v9, Lf24/b;->C:Ljava/lang/String;

    .line 463
    .line 464
    move-object/from16 v18, v0

    .line 465
    .line 466
    iget-object v0, v8, Lf24/c;->G:Ljava/lang/String;

    .line 467
    .line 468
    move-object/from16 v19, v0

    .line 469
    .line 470
    if-nez v0, :cond_1a

    .line 471
    .line 472
    const-string v19, ""
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 473
    .line 474
    goto :goto_3

    .line 475
    :catch_0
    move-exception v3

    .line 476
    goto/16 :goto_6

    .line 477
    .line 478
    :cond_1a
    :goto_3
    :try_start_6
    iget-object v0, v9, Lf24/b;->D:Ljava/lang/String;

    .line 479
    .line 480
    move-object/from16 v20, v0

    .line 481
    .line 482
    iget-object v0, v9, Lf24/b;->F:Ljava/lang/String;

    .line 483
    .line 484
    move-object/from16 v21, v0

    .line 485
    .line 486
    invoke-static {v10}, Lf16/rj;->D(I)Z

    .line 487
    .line 488
    .line 489
    move-result v22

    .line 490
    iget-object v0, v8, Lf24/c;->H:Ljava/lang/String;

    .line 491
    .line 492
    move-object/from16 v24, v0

    .line 493
    .line 494
    iget-object v0, v8, Lf24/c;->J:Ljava/lang/String;

    .line 495
    .line 496
    move-object/from16 v25, v0

    .line 497
    .line 498
    iget-object v0, v8, Lf24/c;->K:Ljava/lang/String;

    .line 499
    .line 500
    move-object/from16 v26, v0

    .line 501
    .line 502
    iget-object v0, v8, Lf24/c;->N:Ljava/lang/String;

    .line 503
    .line 504
    move-object/from16 v27, v0

    .line 505
    .line 506
    const/16 v28, 0x0

    .line 507
    .line 508
    if-eqz v14, :cond_1b

    .line 509
    .line 510
    new-instance v28, Lf24/n;

    .line 511
    .line 512
    iget-object v0, v14, Lg42/h;->B:Ljava/lang/String;

    .line 513
    .line 514
    iget v1, v8, Lf24/c;->L:I

    .line 515
    .line 516
    move-object/from16 v2, v28

    .line 517
    .line 518
    invoke-direct {v2, v0, v1}, Lf24/n;-><init>(Ljava/lang/String;I)V

    .line 519
    .line 520
    .line 521
    :cond_1b
    iget v0, v8, Lf24/c;->L:I

    .line 522
    .line 523
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 524
    .line 525
    .line 526
    move-result-object v29

    .line 527
    if-nez v3, :cond_1c

    .line 528
    .line 529
    const/16 v29, 0x0

    .line 530
    .line 531
    :cond_1c
    new-instance v16, Lf24/l;

    .line 532
    .line 533
    invoke-direct/range {v16 .. v29}, Lf24/l;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lf24/n;Ljava/lang/Integer;)V

    .line 534
    .line 535
    .line 536
    move-object/from16 v0, v16

    .line 537
    .line 538
    invoke-virtual {v4, v0}, Le71/d8;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 539
    .line 540
    .line 541
    if-nez v14, :cond_1d

    .line 542
    .line 543
    if-nez v3, :cond_1d

    .line 544
    .line 545
    if-nez v32, :cond_1d

    .line 546
    .line 547
    iget-object v0, v9, Lf24/b;->C:Ljava/lang/String;

    .line 548
    .line 549
    sget-object v1, Lg42/bd;->B:Ljava/lang/Object;

    .line 550
    .line 551
    invoke-static {v15, v13, v0}, Lg42/bd;->K(Landroid/content/Context;ILjava/lang/String;)Lg42/br;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    if-eqz v0, :cond_1f

    .line 556
    .line 557
    invoke-interface/range {v31 .. v31}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v1

    .line 561
    check-cast v1, Lc68/b1;

    .line 562
    .line 563
    iget-object v2, v0, Lg42/br;->B:Ljava/lang/String;

    .line 564
    .line 565
    iget-object v0, v0, Lg42/br;->C:Ljava/lang/String;

    .line 566
    .line 567
    invoke-static {v1, v2, v0}, Lj82/g;->BW(Lc68/b1;Ljava/lang/String;Ljava/lang/String;)V

    .line 568
    .line 569
    .line 570
    goto :goto_4

    .line 571
    :cond_1d
    :try_start_7
    iget-object v3, v9, Lf24/b;->C:Ljava/lang/String;

    .line 572
    .line 573
    const/4 v0, 0x0

    .line 574
    if-nez v14, :cond_1e

    .line 575
    .line 576
    const/4 v0, 0x1

    .line 577
    :cond_1e
    sget-object v1, Lg42/bd;->B:Ljava/lang/Object;

    .line 578
    .line 579
    new-instance v1, Lf33/tv;

    .line 580
    .line 581
    const/16 v2, 0x14

    .line 582
    .line 583
    invoke-direct {v1, v2, v0}, Lf33/tv;-><init>(BZ)V

    .line 584
    .line 585
    .line 586
    invoke-static {v15, v13, v3, v1}, Lg42/bd;->B2(Landroid/content/Context;ILjava/lang/String;Lp69/g;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 587
    .line 588
    .line 589
    :catchall_5
    :cond_1f
    :goto_4
    invoke-interface/range {v30 .. v30}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v11

    .line 593
    check-cast v11, Lc68/b1;

    .line 594
    .line 595
    new-instance v0, Lc70/fl;

    .line 596
    .line 597
    iget-object v1, v9, Lf24/b;->F:Ljava/lang/String;

    .line 598
    .line 599
    iget-object v2, v9, Lf24/b;->D:Ljava/lang/String;

    .line 600
    .line 601
    iget-object v3, v9, Lf24/b;->B:Ljava/lang/String;

    .line 602
    .line 603
    invoke-static {v10}, Lf16/rj;->D(I)Z

    .line 604
    .line 605
    .line 606
    move-result v6

    .line 607
    iget-object v4, v8, Lf24/c;->J:Ljava/lang/String;

    .line 608
    .line 609
    iget-object v5, v8, Lf24/c;->K:Ljava/lang/String;

    .line 610
    .line 611
    invoke-direct/range {v0 .. v6}, Lc70/fl;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 612
    .line 613
    .line 614
    invoke-static {v11, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    .line 615
    .line 616
    .line 617
    invoke-interface/range {v30 .. v30}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v11

    .line 621
    check-cast v11, Lc68/b1;

    .line 622
    .line 623
    new-instance v1, Lc70/kw;

    .line 624
    .line 625
    iget-object v2, v9, Lf24/b;->F:Ljava/lang/String;

    .line 626
    .line 627
    iget-object v3, v8, Lf24/c;->M:Ljava/lang/String;

    .line 628
    .line 629
    const/4 v0, 0x1

    .line 630
    if-eq v10, v0, :cond_22

    .line 631
    .line 632
    if-eq v10, v7, :cond_21

    .line 633
    .line 634
    const/4 v0, 0x3

    .line 635
    if-ne v10, v0, :cond_20

    .line 636
    .line 637
    const-string v4, "CCR_DENY_WITH_COMMENT"

    .line 638
    .line 639
    goto :goto_5

    .line 640
    :cond_20
    const/4 v0, 0x0

    .line 641
    throw v0

    .line 642
    :cond_21
    const-string v4, "CCR_DENY"

    .line 643
    .line 644
    goto :goto_5

    .line 645
    :cond_22
    const-string v4, "CCR_APPROVE"

    .line 646
    .line 647
    :goto_5
    iget-object v5, v8, Lf24/c;->K:Ljava/lang/String;

    .line 648
    .line 649
    const/4 v6, 0x0

    .line 650
    const/4 v7, 0x3

    .line 651
    const/16 v8, 0x1e0

    .line 652
    .line 653
    invoke-direct/range {v1 .. v8}, Lc70/kw;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    .line 654
    .line 655
    .line 656
    invoke-static {v11, v1}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    .line 657
    .line 658
    .line 659
    goto :goto_7

    .line 660
    :goto_6
    :try_start_8
    iget-object v0, v9, Lf24/b;->C:Ljava/lang/String;

    .line 661
    .line 662
    invoke-virtual {v12, v0}, Lb13/c4;->BG(Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 663
    .line 664
    .line 665
    :catchall_6
    :try_start_9
    new-instance v0, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 666
    .line 667
    const-string v1, "CCRPermissionActionReceiver: enqueue failed"

    .line 668
    .line 669
    invoke-direct {v0, v1, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 670
    .line 671
    .line 672
    const/4 v1, 0x6

    .line 673
    const/4 v2, 0x0

    .line 674
    invoke-static {v0, v6, v2, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 675
    .line 676
    .line 677
    :catchall_7
    const/16 v0, 0x8

    .line 678
    .line 679
    invoke-virtual {v11, v10, v8, v0}, Le98/bn;->BP(ILf24/c;I)V

    .line 680
    .line 681
    .line 682
    :cond_23
    :goto_7
    return-void

    .line 683
    :sswitch_data_0
    .sparse-switch
        -0x3d48029e -> :sswitch_3
        -0x14d8ee28 -> :sswitch_2
        0x5a4dbacd -> :sswitch_1
        0x6bc24fe1 -> :sswitch_0
    .end sparse-switch
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    sget-object v0, Ld59/m;->CF:Ld59/m;

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->B(Landroid/content/Context;Landroid/content/Intent;Ld59/m;)V

    return-void
.end method
