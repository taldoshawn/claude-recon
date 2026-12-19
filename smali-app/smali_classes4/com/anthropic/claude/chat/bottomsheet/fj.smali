.class public final Lcom/anthropic/claude/chat/bottomsheet/fj;
.super Lp60/l;
.source "SourceFile"

# interfaces
.implements Lp69/k;


# instance fields
.field public CF:B

.field public synthetic CG:[B

.field public synthetic CH:Ljava/lang/String;

.field public final synthetic CJ:Le32/k0;

.field public final synthetic CK:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;

.field public final synthetic CL:Lc84/cs;

.field public final synthetic CM:Le00/dm;

.field public final synthetic CN:Lg35/j;


# direct methods
.method public constructor <init>(Le32/k0;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;Lc84/cs;Le00/dm;Lg35/j;Lp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CJ:Le32/k0;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CK:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CL:Lc84/cs;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CM:Le00/dm;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CN:Lg35/j;

    const/4 v0, 0x3

    invoke-direct {p0, v0, p6}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, [B

    check-cast p2, Ljava/lang/String;

    check-cast p3, Lp58/f;

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/fj;

    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CM:Le00/dm;

    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CN:Lg35/j;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CJ:Le32/k0;

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CK:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CL:Lc84/cs;

    move-object v6, p3

    invoke-direct/range {v0 .. v6}, Lcom/anthropic/claude/chat/bottomsheet/fj;-><init>(Le32/k0;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;Lc84/cs;Le00/dm;Lg35/j;Lp58/f;)V

    iput-object p1, v0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CG:[B

    iput-object p2, v0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CH:Ljava/lang/String;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-virtual {v0, v1}, Lcom/anthropic/claude/chat/bottomsheet/fj;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v9, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CG:[B

    .line 2
    .line 3
    iget-object v10, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CH:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-byte v0, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CF:B

    .line 9
    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v11, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    if-eq v0, v11, :cond_12

    .line 15
    .line 16
    goto/16 :goto_7

    .line 17
    .line 18
    :cond_0
    iget-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CK:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;

    .line 19
    .line 20
    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;->D:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CJ:Le32/k0;

    .line 23
    .line 24
    invoke-static {v2, v0}, Lcom/anthropic/claude/chat/bottomsheet/fl;->S(Le32/k0;Ljava/lang/String;)Le32/bn;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v3, 0x0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v3, v0, Le32/bn;->B:Le38/bq;

    .line 32
    .line 33
    :cond_1
    instance-of v0, v3, Le38/bh;

    .line 34
    .line 35
    nop

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    check-cast v3, Le38/bh;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    const/4 v3, 0x0

    .line 42
    :goto_0
    if-nez v3, :cond_f

    .line 43
    .line 44
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CL:Lc84/cs;

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    iget-object v4, v0, Lc84/cs;->B:Ljava/lang/String;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iget-object v4, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;->F:Ljava/lang/String;

    .line 52
    .line 53
    :goto_1
    const/4 v3, 0x0

    .line 54
    if-eqz v4, :cond_8

    .line 55
    .line 56
    invoke-virtual {v2}, Le32/k0;->TG()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    :cond_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    const/4 v3, 0x0

    .line 69
    if-eqz v0, :cond_8

    .line 70
    .line 71
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Le32/bn;

    .line 76
    .line 77
    iget-object v3, v0, Le32/bn;->B:Le38/bq;

    .line 78
    .line 79
    instance-of v0, v3, Le38/bg;

    .line 80
    .line 81
    if-eqz v0, :cond_5

    .line 82
    .line 83
    check-cast v3, Le38/bg;

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_5
    const/4 v3, 0x0

    .line 87
    :goto_2
    if-eqz v3, :cond_6

    .line 88
    .line 89
    iget-object v0, v3, Le38/bg;->C:Lc84/cs;

    .line 90
    .line 91
    iget-object v0, v0, Lc84/cs;->B:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_7

    .line 98
    .line 99
    :cond_6
    const/4 v3, 0x0

    .line 100
    :cond_7
    if-eqz v3, :cond_4

    .line 101
    .line 102
    :cond_8
    if-nez v3, :cond_f

    .line 103
    .line 104
    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;->B:Le00/dm;

    .line 105
    .line 106
    instance-of v1, v0, Le00/dj;

    .line 107
    .line 108
    if-eqz v1, :cond_9

    .line 109
    .line 110
    check-cast v0, Le00/dj;

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_9
    const/4 v0, 0x0

    .line 114
    :goto_3
    const/4 v3, 0x0

    .line 115
    if-eqz v0, :cond_f

    .line 116
    .line 117
    iget-object v5, v0, Le00/dj;->B:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v2}, Le32/k0;->TG()Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    :cond_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    const/4 v3, 0x0

    .line 132
    if-eqz v0, :cond_f

    .line 133
    .line 134
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    check-cast v0, Le32/bn;

    .line 139
    .line 140
    iget-object v3, v0, Le32/bn;->B:Le38/bq;

    .line 141
    .line 142
    instance-of v0, v3, Le38/bf;

    .line 143
    .line 144
    if-eqz v0, :cond_b

    .line 145
    .line 146
    check-cast v3, Le38/bf;

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_b
    const/4 v3, 0x0

    .line 150
    :goto_4
    if-eqz v3, :cond_d

    .line 151
    .line 152
    invoke-virtual {v3}, Le38/bf;->D6()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-nez v0, :cond_c

    .line 157
    .line 158
    const/4 v0, 0x0

    .line 159
    :cond_c
    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-nez v0, :cond_e

    .line 164
    .line 165
    :cond_d
    const/4 v3, 0x0

    .line 166
    :cond_e
    if-eqz v3, :cond_a

    .line 167
    .line 168
    :cond_f
    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;->B:Le00/dm;

    .line 169
    .line 170
    instance-of v1, v0, Le00/dj;

    .line 171
    .line 172
    if-eqz v1, :cond_10

    .line 173
    .line 174
    check-cast v0, Le00/dj;

    .line 175
    .line 176
    goto :goto_5

    .line 177
    :cond_10
    const/4 v0, 0x0

    .line 178
    :goto_5
    if-eqz v0, :cond_11

    .line 179
    .line 180
    iget-object v0, v0, Le00/dj;->B:Ljava/lang/String;

    .line 181
    .line 182
    invoke-virtual {v2, v0}, Le32/k0;->QQ(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    :cond_11
    sget-object v8, Lp59/b;->CF:Lp59/b;

    .line 186
    .line 187
    if-eqz v3, :cond_13

    .line 188
    .line 189
    iput-object v7, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CG:[B

    .line 190
    .line 191
    iput-object v7, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CH:Ljava/lang/String;

    .line 192
    .line 193
    iput-byte v11, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CF:B

    .line 194
    .line 195
    iget-object v0, v2, Le32/k0;->RX:Le37/c0;

    .line 196
    .line 197
    invoke-virtual {v0, v7}, Le37/c0;->K(Le37/bz;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2}, Le32/k0;->RN()Le32/c9;

    .line 201
    .line 202
    .line 203
    move-result-object v11

    .line 204
    invoke-interface {v3}, Le38/bq;->B17()Lp82/c;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-virtual {v2}, Le32/k0;->S0()Le32/h0;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    iget-object v12, v0, Le32/h0;->C:Ljava/lang/String;

    .line 213
    .line 214
    new-instance v13, Ld98/hc;

    .line 215
    .line 216
    const/16 v0, 0x8

    .line 217
    .line 218
    invoke-direct {v13, v2, v0}, Ld98/hc;-><init>(Le32/k0;B)V

    .line 219
    .line 220
    .line 221
    new-instance v0, Le00/dz;

    .line 222
    .line 223
    const-string v4, ""

    .line 224
    .line 225
    const-string v5, "a0ce1bbe0cb1"

    .line 226
    .line 227
    const/4 v1, 0x2

    .line 228
    const/4 v3, 0x0

    .line 229
    const/4 v6, 0x0

    .line 230
    const/16 v7, 0x13

    .line 231
    .line 232
    invoke-direct/range {v0 .. v7}, Le00/dz;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 236
    .line 237
    .line 238
    new-instance v7, Ld47/w;

    .line 239
    .line 240
    const/4 v1, 0x4

    .line 241
    invoke-direct {v7, v11, p0, v1}, Ld47/w;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 242
    .line 243
    .line 244
    move-object v1, p1

    .line 245
    move-object v2, v9

    .line 246
    move-object v3, v10

    .line 247
    move-object v4, v12

    .line 248
    move-object v5, v13

    .line 249
    move-object v6, v0

    .line 250
    move-object v0, v11

    .line 251
    invoke-virtual/range {v0 .. v7}, Le32/c9;->BG(Lp82/c;[BLjava/lang/String;Ljava/lang/String;Ld98/hc;Le00/dz;Ld47/w;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    if-eq p1, v8, :cond_15

    .line 256
    .line 257
    :cond_12
    check-cast p1, Ljava/lang/Boolean;

    .line 258
    .line 259
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-nez v0, :cond_17

    .line 264
    .line 265
    new-instance v0, Lh51/b3;

    .line 266
    .line 267
    const/4 v1, 0x0

    .line 268
    invoke-direct {v0, v1}, Lh51/b3;-><init>(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    return-object v0

    .line 272
    :cond_13
    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;->D:Ljava/lang/String;

    .line 273
    .line 274
    if-eqz v0, :cond_14

    .line 275
    .line 276
    sget-object v4, Lc70/dj;->CG:Lc70/dj;

    .line 277
    .line 278
    goto :goto_6

    .line 279
    :cond_14
    sget-object v4, Lc70/dj;->CH:Lc70/dj;

    .line 280
    .line 281
    :goto_6
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CM:Le00/dm;

    .line 282
    .line 283
    invoke-interface {v0}, Le00/dm;->getFileName()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    iget-boolean v5, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;->G:Z

    .line 288
    .line 289
    iput-object v7, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CG:[B

    .line 290
    .line 291
    iput-object v7, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CH:Ljava/lang/String;

    .line 292
    .line 293
    const/4 v0, 0x2

    .line 294
    iput-byte v0, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CF:B

    .line 295
    .line 296
    new-instance v6, Ld55/cq;

    .line 297
    .line 298
    invoke-direct {v6, v2, p0, v11}, Ld55/cq;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 299
    .line 300
    .line 301
    move-object v0, v2

    .line 302
    move-object v1, v9

    .line 303
    move-object v2, v10

    .line 304
    invoke-virtual/range {v0 .. v6}, Le32/k0;->P3([BLjava/lang/String;Ljava/lang/String;Lc70/dj;ZLd55/cq;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    if-ne p1, v8, :cond_16

    .line 309
    .line 310
    :cond_15
    return-object v8

    .line 311
    :cond_16
    :goto_7
    check-cast p1, Le32/n7;

    .line 312
    .line 313
    sget-object v0, Le32/n4;->CH:Le32/n4;

    .line 314
    .line 315
    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    if-eqz v0, :cond_18

    .line 320
    .line 321
    :cond_17
    sget-object v0, Lh51/b2;->CH:Lh51/b2;

    .line 322
    .line 323
    return-object v0

    .line 324
    :cond_18
    instance-of v0, p1, Le32/n5;

    .line 325
    .line 326
    if-eqz v0, :cond_19

    .line 327
    .line 328
    new-instance v3, Lh51/b3;

    .line 329
    .line 330
    check-cast p1, Le32/n5;

    .line 331
    .line 332
    iget v0, p1, Le32/n5;->B:I

    .line 333
    .line 334
    new-instance v1, Ljava/lang/Integer;

    .line 335
    .line 336
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 337
    .line 338
    .line 339
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/fj;->CN:Lg35/j;

    .line 344
    .line 345
    check-cast v1, Lg35/b;

    .line 346
    .line 347
    const v2, 0x7f140b6d

    .line 348
    .line 349
    .line 350
    invoke-virtual {v1, v2, v0}, Lg35/b;->D(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    invoke-direct {v3, v0}, Lh51/b3;-><init>(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    return-object v3

    .line 358
    :cond_19
    sget-object v0, Le32/n6;->CH:Le32/n6;

    .line 359
    .line 360
    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    if-eqz v0, :cond_1a

    .line 365
    .line 366
    new-instance v0, Lh51/b3;

    .line 367
    .line 368
    invoke-direct {v0, v7}, Lh51/b3;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    return-object v0

    .line 372
    :cond_1a
    invoke-static {}, Lo80/k;->X()V

    .line 373
    .line 374
    .line 375
    return-object v7
.end method
