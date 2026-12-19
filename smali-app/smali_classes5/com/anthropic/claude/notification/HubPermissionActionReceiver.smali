.class public final Lcom/anthropic/claude/notification/HubPermissionActionReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic CK:I


# instance fields
.field public final CF:Lp69/j;

.field public final CG:Lp51/h;

.field public final CH:Lp51/h;

.field public final CJ:Lp51/h;


# direct methods
.method public constructor <init>()V
    .locals 8

    .line 64
    new-instance v0, Lh34/kf;

    .line 65
    sget-object v2, Lcom/anthropic/claude/notification/HubPermissionActionWorker;->K3:Li34/j;

    const-string v4, ""

    const-string v5, "17cbd25b5866"

    const/4 v1, 0x2

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x13

    invoke-direct/range {v0 .. v7}, Lh34/kf;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 66
    invoke-direct {p0, v0}, Lcom/anthropic/claude/notification/HubPermissionActionReceiver;-><init>(Lp69/j;)V

    return-void
.end method

.method public constructor <init>(Lp69/j;)V
    .locals 3

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/notification/HubPermissionActionReceiver;->CF:Lp69/j;

    new-instance v0, Lh45/h;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, Lh45/h;-><init>(Lg16/p;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/notification/HubPermissionActionReceiver;->CG:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0xb

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/notification/HubPermissionActionReceiver;->CH:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0xc

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/notification/HubPermissionActionReceiver;->CJ:Lp51/h;

    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;Landroid/content/Intent;Ld59/m;)V
    .locals 31

    .line 1
    invoke-virtual/range {p2 .. p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    if-eqz v3, :cond_1a

    .line 6
    .line 7
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const v1, -0x48e0ff45

    .line 12
    .line 13
    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    const v1, 0x70d254ca

    .line 17
    .line 18
    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    const v1, 0x7502d21e

    .line 22
    .line 23
    .line 24
    if-ne v0, v1, :cond_1a

    .line 25
    .line 26
    const-string v0, "com.anthropic.claude.action.HUB_PERMISSION_APPROVE"

    .line 27
    .line 28
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v10, 0x1

    .line 33
    if-eqz v0, :cond_1a

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const-string v0, "com.anthropic.claude.action.HUB_PERMISSION_DENY_WITH_COMMENT"

    .line 37
    .line 38
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const/4 v10, 0x3

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    goto/16 :goto_6

    .line 46
    .line 47
    :cond_1
    const-string v0, "com.anthropic.claude.action.HUB_PERMISSION_DENY"

    .line 48
    .line 49
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    const/4 v10, 0x2

    .line 54
    if-eqz v0, :cond_1a

    .line 55
    .line 56
    :cond_2
    :goto_0
    invoke-static {v10}, Lh75/kt;->K(I)Z

    .line 57
    .line 58
    .line 59
    move-result v29

    .line 60
    move-object/from16 v11, p0

    .line 61
    .line 62
    iget-object v8, v11, Lcom/anthropic/claude/notification/HubPermissionActionReceiver;->CG:Lp51/h;

    .line 63
    .line 64
    invoke-interface {v8}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v12

    .line 68
    check-cast v12, Lc68/b1;

    .line 69
    .line 70
    new-instance v0, Lc70/kw;

    .line 71
    .line 72
    sget-object v1, Lg39/t;->B:Ljava/util/Set;

    .line 73
    .line 74
    const-string v1, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    .line 75
    .line 76
    move-object/from16 v9, p2

    .line 77
    .line 78
    invoke-static {v9, v1}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-static {v1}, Lg39/t;->C(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    if-nez v1, :cond_3

    .line 87
    .line 88
    const-string v1, ""

    .line 89
    .line 90
    :cond_3
    const-string v2, "com.anthropic.claude.intent.extra.FEATURE_CATEGORY"

    .line 91
    .line 92
    invoke-static {v9, v2}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-static {v2}, Lg39/t;->C(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    const/4 v3, 0x1

    .line 101
    if-eq v10, v3, :cond_6

    .line 102
    .line 103
    const/4 v3, 0x2

    .line 104
    if-eq v10, v3, :cond_5

    .line 105
    .line 106
    const/4 v3, 0x3

    .line 107
    if-ne v10, v3, :cond_4

    .line 108
    .line 109
    const-string v3, "HUB_DENY_WITH_COMMENT"

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_4
    const/4 v0, 0x0

    .line 113
    throw v0

    .line 114
    :cond_5
    const-string v3, "HUB_DENY"

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_6
    const-string v3, "HUB_APPROVE"

    .line 118
    .line 119
    :goto_1
    const/4 v4, 0x0

    .line 120
    const/4 v5, 0x0

    .line 121
    const/4 v6, 0x3

    .line 122
    const/16 v7, 0x1f0

    .line 123
    .line 124
    invoke-direct/range {v0 .. v7}, Lc70/kw;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    .line 125
    .line 126
    .line 127
    invoke-static {v12, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    .line 128
    .line 129
    .line 130
    const-string v0, "com.anthropic.claude.intent.extra.NOTIFICATION_ID"

    .line 131
    .line 132
    invoke-static {v9, v0, v4}, Lg28/c;->H(Landroid/content/Intent;Ljava/lang/String;I)I

    .line 133
    .line 134
    .line 135
    move-result v30

    .line 136
    invoke-interface {v8}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Lc68/b1;

    .line 141
    .line 142
    new-instance v1, Li04/b;

    .line 143
    .line 144
    const-string v5, ""

    .line 145
    .line 146
    const-string v6, "30bafcf6a06b"

    .line 147
    .line 148
    move-object/from16 v3, p1

    .line 149
    .line 150
    const/4 v2, 0x0

    .line 151
    const/4 v7, 0x1

    .line 152
    const/16 v8, 0xc

    .line 153
    .line 154
    invoke-direct/range {v1 .. v8}, Li04/b;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 155
    .line 156
    .line 157
    new-instance v3, Lg02/c2;

    .line 158
    .line 159
    const/4 v2, 0x7

    .line 160
    invoke-direct {v3, v9, v10, v11, v2}, Lg02/c2;-><init>(Ljava/lang/Object;ILjava/lang/Object;B)V

    .line 161
    .line 162
    .line 163
    invoke-static {v10}, Lh75/kt;->D(I)Z

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    move-object/from16 v12, p1

    .line 168
    .line 169
    if-nez v2, :cond_7

    .line 170
    .line 171
    invoke-static {v10}, Lh75/kt;->K(I)Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-eqz v2, :cond_9

    .line 176
    .line 177
    :cond_7
    invoke-virtual {v1}, Li04/b;->invoke()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    check-cast v1, Ljava/lang/Boolean;

    .line 182
    .line 183
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    if-eqz v1, :cond_9

    .line 188
    .line 189
    :cond_8
    const/4 v8, 0x0

    .line 190
    goto/16 :goto_4

    .line 191
    .line 192
    :cond_9
    invoke-virtual {v3}, Lg02/c2;->invoke()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    check-cast v3, Li34/k;

    .line 197
    .line 198
    if-eqz v3, :cond_15

    .line 199
    .line 200
    invoke-static {v10}, Lh75/kt;->D(I)Z

    .line 201
    .line 202
    .line 203
    move-result v19

    .line 204
    iget-object v1, v3, Li34/k;->J:Ljava/lang/String;

    .line 205
    .line 206
    move-object/from16 v20, v1

    .line 207
    .line 208
    if-nez v29, :cond_a

    .line 209
    .line 210
    const/16 v20, 0x0

    .line 211
    .line 212
    :cond_a
    iget-object v14, v3, Li34/k;->B:Ljava/lang/String;

    .line 213
    .line 214
    iget-object v15, v3, Li34/k;->C:Ljava/lang/String;

    .line 215
    .line 216
    iget-object v1, v3, Li34/k;->D:Ljava/lang/String;

    .line 217
    .line 218
    move-object/from16 v16, v1

    .line 219
    .line 220
    iget-object v1, v3, Li34/k;->F:Ljava/lang/String;

    .line 221
    .line 222
    move-object/from16 v17, v1

    .line 223
    .line 224
    iget-object v1, v3, Li34/k;->G:Ljava/lang/String;

    .line 225
    .line 226
    move-object/from16 v18, v1

    .line 227
    .line 228
    iget-object v1, v3, Li34/k;->K:Ljava/lang/String;

    .line 229
    .line 230
    move-object/from16 v21, v1

    .line 231
    .line 232
    iget-object v1, v3, Li34/k;->L:Ljava/lang/String;

    .line 233
    .line 234
    move-object/from16 v22, v1

    .line 235
    .line 236
    iget-boolean v1, v3, Li34/k;->M:Z

    .line 237
    .line 238
    move/from16 v23, v1

    .line 239
    .line 240
    iget-boolean v1, v3, Li34/k;->N:Z

    .line 241
    .line 242
    move/from16 v24, v1

    .line 243
    .line 244
    iget-boolean v1, v3, Li34/k;->P:Z

    .line 245
    .line 246
    move/from16 v25, v1

    .line 247
    .line 248
    iget-boolean v1, v3, Li34/k;->Q:Z

    .line 249
    .line 250
    move/from16 v26, v1

    .line 251
    .line 252
    iget-object v1, v3, Li34/k;->R:Ljava/lang/String;

    .line 253
    .line 254
    move-object/from16 v27, v1

    .line 255
    .line 256
    iget-object v1, v3, Li34/k;->S:Ljava/lang/Long;

    .line 257
    .line 258
    move-object/from16 v28, v1

    .line 259
    .line 260
    new-instance v8, Li34/k;

    .line 261
    .line 262
    move-object v13, v8

    .line 263
    invoke-direct/range {v13 .. v28}, Li34/k;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/Long;)V

    .line 264
    .line 265
    .line 266
    invoke-static {v10}, Lh75/kt;->D(I)Z

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    if-nez v1, :cond_b

    .line 271
    .line 272
    invoke-static {v10}, Lh75/kt;->K(I)Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-eqz v1, :cond_e

    .line 277
    .line 278
    :cond_b
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->ordinal()I

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    if-eqz v1, :cond_c

    .line 283
    .line 284
    const/4 v2, 0x0

    .line 285
    if-eq v1, v7, :cond_d

    .line 286
    .line 287
    const/4 v3, 0x2

    .line 288
    if-eq v1, v3, :cond_d

    .line 289
    .line 290
    const/4 v2, 0x1

    .line 291
    goto :goto_2

    .line 292
    :cond_c
    iget-object v1, v11, Lcom/anthropic/claude/notification/HubPermissionActionReceiver;->CJ:Lp51/h;

    .line 293
    .line 294
    invoke-interface {v1}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    check-cast v1, Ld59/b6;

    .line 299
    .line 300
    check-cast v1, Ld47/cp;

    .line 301
    .line 302
    iget-object v1, v1, Ld47/cp;->B:Ld59/p;

    .line 303
    .line 304
    invoke-virtual {v1}, Ld59/p;->C()Z

    .line 305
    .line 306
    .line 307
    move-result v2

    .line 308
    :cond_d
    :goto_2
    if-nez v2, :cond_8

    .line 309
    .line 310
    :cond_e
    :try_start_0
    iget-object v1, v11, Lcom/anthropic/claude/notification/HubPermissionActionReceiver;->CF:Lp69/j;

    .line 311
    .line 312
    invoke-interface {v1, v12, v8}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 313
    .line 314
    .line 315
    iget-boolean v1, v8, Li34/k;->H:Z

    .line 316
    .line 317
    const/4 v3, 0x0

    .line 318
    if-nez v1, :cond_11

    .line 319
    .line 320
    iget-object v1, v8, Li34/k;->J:Ljava/lang/String;

    .line 321
    .line 322
    if-eqz v1, :cond_10

    .line 323
    .line 324
    invoke-static {v1}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v4

    .line 332
    if-eqz v4, :cond_10

    .line 333
    .line 334
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    if-gtz v1, :cond_f

    .line 339
    .line 340
    const/4 v4, 0x0

    .line 341
    :cond_f
    if-eqz v4, :cond_10

    .line 342
    .line 343
    new-instance v3, Lf88/j5;

    .line 344
    .line 345
    invoke-direct {v3, v4}, Lf88/j5;-><init>(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    goto :goto_3

    .line 349
    :cond_10
    sget-object v3, Lf88/j5;->JX:Lf88/j5;

    .line 350
    .line 351
    :cond_11
    :goto_3
    iget-object v14, v8, Li34/k;->B:Ljava/lang/String;

    .line 352
    .line 353
    iget-object v15, v8, Li34/k;->F:Ljava/lang/String;

    .line 354
    .line 355
    const/16 v19, 0x6

    .line 356
    .line 357
    if-nez v3, :cond_12

    .line 358
    .line 359
    const/16 v19, 0x2

    .line 360
    .line 361
    :cond_12
    const/4 v1, 0x0

    .line 362
    if-eqz v3, :cond_13

    .line 363
    .line 364
    iget-object v1, v3, Lf88/j5;->B:Ljava/lang/String;

    .line 365
    .line 366
    :cond_13
    const/4 v2, 0x0

    .line 367
    if-eqz v1, :cond_14

    .line 368
    .line 369
    const/4 v2, 0x1

    .line 370
    :cond_14
    iget-object v1, v8, Li34/k;->D:Ljava/lang/String;

    .line 371
    .line 372
    move-object/from16 v22, v1

    .line 373
    .line 374
    new-instance v13, Lc70/d5;

    .line 375
    .line 376
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 377
    .line 378
    .line 379
    move-result-object v23

    .line 380
    sget-object v16, Lc70/m2;->CJ:Lc70/m2;

    .line 381
    .line 382
    const/16 v17, 0x0

    .line 383
    .line 384
    const/16 v18, 0x1

    .line 385
    .line 386
    const/16 v20, 0x3

    .line 387
    .line 388
    const/16 v21, 0x0

    .line 389
    .line 390
    const/16 v24, 0x0

    .line 391
    .line 392
    const/16 v25, 0x0

    .line 393
    .line 394
    const/16 v26, 0x0

    .line 395
    .line 396
    const/16 v27, 0x1c88

    .line 397
    .line 398
    invoke-direct/range {v13 .. v27}, Lc70/d5;-><init>(Ljava/lang/String;Ljava/lang/String;Lc70/m2;Ljava/lang/Boolean;IIILc70/sm;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;I)V

    .line 399
    .line 400
    .line 401
    invoke-static {v0, v13}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    .line 402
    .line 403
    .line 404
    goto :goto_4

    .line 405
    :catch_0
    move-exception v0

    .line 406
    :try_start_1
    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 407
    .line 408
    const-string v1, "HubPermissionActionReceiver: enqueue failed"

    .line 409
    .line 410
    invoke-direct {v3, v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 411
    .line 412
    .line 413
    sget-object v0, Lg59/z;->CG:Lg59/z;

    .line 414
    .line 415
    const/4 v1, 0x6

    .line 416
    invoke-static {v3, v0, v4, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 417
    .line 418
    .line 419
    :catchall_0
    :cond_15
    const/4 v8, 0x0

    .line 420
    :goto_4
    if-nez v8, :cond_18

    .line 421
    .line 422
    if-eqz v29, :cond_1a

    .line 423
    .line 424
    const-string v0, "com.anthropic.claude.intent.extra.CHAT_ID"

    .line 425
    .line 426
    invoke-static {v9, v0}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v4

    .line 430
    const-string v0, "com.anthropic.claude.intent.extra.HUB_ELICITATION_ID"

    .line 431
    .line 432
    invoke-static {v9, v0}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v3

    .line 436
    if-nez v3, :cond_16

    .line 437
    .line 438
    const/4 v3, 0x0

    .line 439
    :cond_16
    const-string v0, "com.anthropic.claude.intent.extra.HUB_ASK_NONCE"

    .line 440
    .line 441
    invoke-static {v9, v0}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    if-eqz v4, :cond_17

    .line 446
    .line 447
    if-eqz v3, :cond_17

    .line 448
    .line 449
    if-eqz v0, :cond_17

    .line 450
    .line 451
    invoke-static {v12, v4, v3, v0}, Lg41/f;->D(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 452
    .line 453
    .line 454
    move-result v0

    .line 455
    if-eqz v0, :cond_1a

    .line 456
    .line 457
    :cond_17
    :try_start_2
    sget-object v0, Lg42/bd;->B:Ljava/lang/Object;

    .line 458
    .line 459
    move/from16 v0, v30

    .line 460
    .line 461
    invoke-static {v12, v0}, Lg42/bd;->N(Landroid/content/Context;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 462
    .line 463
    .line 464
    return-void

    .line 465
    :cond_18
    sget-object v2, Lg41/f;->B:Lg41/f;

    .line 466
    .line 467
    new-instance v0, Ld51/t;

    .line 468
    .line 469
    const/4 v1, 0x4

    .line 470
    const/4 v3, 0x0

    .line 471
    const/4 v6, 0x0

    .line 472
    if-eqz v29, :cond_19

    .line 473
    .line 474
    const-string v4, ""

    .line 475
    .line 476
    const-string v5, "11f47f8bd9e9"

    .line 477
    .line 478
    const/16 v7, 0xe

    .line 479
    .line 480
    invoke-direct/range {v0 .. v7}, Ld51/t;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 481
    .line 482
    .line 483
    goto :goto_5

    .line 484
    :cond_19
    const-string v4, ""

    .line 485
    .line 486
    const-string v5, "18391de9e2e0"

    .line 487
    .line 488
    const/16 v7, 0xf

    .line 489
    .line 490
    invoke-direct/range {v0 .. v7}, Ld51/t;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 491
    .line 492
    .line 493
    :goto_5
    :try_start_3
    iget-object v3, v8, Li34/k;->B:Ljava/lang/String;

    .line 494
    .line 495
    iget-object v1, v8, Li34/k;->F:Ljava/lang/String;

    .line 496
    .line 497
    new-instance v2, Lk32/cj;

    .line 498
    .line 499
    invoke-direct {v2, v1}, Lk32/cj;-><init>(Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    iget-object v1, v8, Li34/k;->G:Ljava/lang/String;

    .line 503
    .line 504
    invoke-interface {v0, v12, v3, v2, v1}, Lp69/l;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 505
    .line 506
    .line 507
    :catchall_1
    :cond_1a
    :goto_6
    return-void
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    sget-object v0, Ld59/m;->CF:Ld59/m;

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/notification/HubPermissionActionReceiver;->B(Landroid/content/Context;Landroid/content/Intent;Ld59/m;)V

    return-void
.end method
