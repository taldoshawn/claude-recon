.class public final Lcom/anthropic/voiceclient/VoiceCall;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field public CG:J

.field public final CH:Lcom/anthropic/voiceclient/VoicePlayout;

.field public volatile CJ:Z


# direct methods
.method public constructor <init>(J)V
    .locals 1

    .line 120
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 121
    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v0, p0, Lcom/anthropic/voiceclient/VoiceCall;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 122
    iput-wide p1, p0, Lcom/anthropic/voiceclient/VoiceCall;->CG:J

    const/4 v0, 0x0

    .line 123
    iput-object v0, p0, Lcom/anthropic/voiceclient/VoiceCall;->CH:Lcom/anthropic/voiceclient/VoicePlayout;

    return-void
.end method

.method public constructor <init>(Ll37/z;)V
    .locals 29

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v2, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-direct {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    iput-object v2, v0, Lcom/anthropic/voiceclient/VoiceCall;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    sget-boolean v2, Ll37/n;->B:Z

    if-eqz v2, :cond_1

    iget-wide v4, v1, Ll37/z;->B:J

    iget v6, v1, Ll37/z;->C:I

    iget v7, v1, Ll37/z;->D:I

    iget v8, v1, Ll37/z;->F:I

    iget v9, v1, Ll37/z;->G:I

    iget-boolean v10, v1, Ll37/z;->H:Z

    iget v11, v1, Ll37/z;->J:I

    iget v12, v1, Ll37/z;->K:I

    iget-boolean v13, v1, Ll37/z;->L:Z

    iget-boolean v2, v1, Ll37/z;->M:Z

    iget-boolean v14, v1, Ll37/z;->N:Z

    iget v15, v1, Ll37/z;->P:I

    const/16 v28, 0x0

    iget v3, v1, Ll37/z;->Q:I

    move/from16 v22, v2

    iget v2, v1, Ll37/z;->R:I

    move/from16 v26, v2

    iget-boolean v2, v1, Ll37/z;->S:Z

    move/from16 v23, v14

    const/16 v14, 0x1f4

    move/from16 v24, v15

    const/4 v15, 0x6

    const/16 v16, 0x1

    const/16 v17, 0x1

    const/16 v18, 0x1f4

    const/16 v19, 0x1

    const/16 v20, 0x1

    const/16 v21, 0x1

    move/from16 v27, v2

    move/from16 v25, v3

    invoke-static/range {v4 .. v27}, Lcom/anthropic/voiceclient/VoiceCall;->nativeCreate(JIIIIZIIZIIZIIZZZZZIIIZ)J

    move-result-wide v2

    iput-wide v2, v0, Lcom/anthropic/voiceclient/VoiceCall;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v4, v2, v4

    if-eqz v4, :cond_0

    new-instance v4, Lcom/anthropic/voiceclient/VoicePlayout;

    invoke-static {v2, v3}, Lcom/anthropic/voiceclient/VoiceCall;->nativePlayout(J)J

    move-result-wide v2

    iget-boolean v1, v1, Ll37/z;->N:Z

    invoke-direct {v4, v2, v3, v1}, Lcom/anthropic/voiceclient/VoicePlayout;-><init>(JZ)V

    iput-object v4, v0, Lcom/anthropic/voiceclient/VoiceCall;->CH:Lcom/anthropic/voiceclient/VoicePlayout;

    return-void

    :cond_0
    const-string v0, "no jitter buffer could be made"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    throw v28

    :cond_1
    const/16 v28, 0x0

    const-string v0, "libvoiceclient is not available in this process"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    throw v28
.end method

.method public static bridge synthetic B(J[J)Ljava/lang/String;
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/anthropic/voiceclient/VoiceCall;->nativeConnectReport(J[J)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static bridge synthetic B4(IJ)Ljava/lang/String;
    .locals 0

    invoke-static {p1, p2, p0}, Lcom/anthropic/voiceclient/VoiceCall;->nativeTakeOffer(JI)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static B5()Lcom/anthropic/voiceclient/VoiceCall;
    .locals 3

    sget-boolean v0, Ll37/n;->B:Z

    if-eqz v0, :cond_0

    new-instance v0, Lcom/anthropic/voiceclient/VoiceCall;

    invoke-static {}, Lcom/anthropic/voiceclient/VoiceCall;->nativeCreateHandingPacketsUp()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Lcom/anthropic/voiceclient/VoiceCall;-><init>(J)V

    return-object v0

    :cond_0
    const-string v0, "libvoiceclient is not available in this process"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public static B9(JI[ILl37/q;J)J
    .locals 111

    .line 1
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-object/from16 v9, p4

    .line 5
    .line 6
    iget-boolean v0, v9, Ll37/q;->B:Z

    .line 7
    .line 8
    move/from16 v95, v0

    .line 9
    .line 10
    iget v0, v9, Ll37/q;->C:I

    .line 11
    .line 12
    move/from16 v96, v0

    .line 13
    .line 14
    iget v0, v9, Ll37/q;->D:I

    .line 15
    .line 16
    move/from16 v97, v0

    .line 17
    .line 18
    iget v0, v9, Ll37/q;->F:I

    .line 19
    .line 20
    move/from16 v98, v0

    .line 21
    .line 22
    iget-boolean v0, v9, Ll37/q;->G:Z

    .line 23
    .line 24
    move/from16 v99, v0

    .line 25
    .line 26
    iget v0, v9, Ll37/q;->H:I

    .line 27
    .line 28
    move/from16 v100, v0

    .line 29
    .line 30
    iget v0, v9, Ll37/q;->J:I

    .line 31
    .line 32
    move/from16 v101, v0

    .line 33
    .line 34
    iget-short v0, v9, Ll37/q;->K:S

    .line 35
    .line 36
    move/from16 v102, v0

    .line 37
    .line 38
    iget-boolean v0, v9, Ll37/q;->M:Z

    .line 39
    .line 40
    move/from16 v103, v0

    .line 41
    .line 42
    iget v0, v9, Ll37/q;->N:I

    .line 43
    .line 44
    move/from16 v104, v0

    .line 45
    .line 46
    iget v0, v9, Ll37/q;->P:I

    .line 47
    .line 48
    move/from16 v105, v0

    .line 49
    .line 50
    iget-boolean v0, v9, Ll37/q;->Q:Z

    .line 51
    .line 52
    move/from16 v106, v0

    .line 53
    .line 54
    iget v0, v9, Ll37/q;->R:I

    .line 55
    .line 56
    move/from16 v107, v0

    .line 57
    .line 58
    iget v0, v9, Ll37/q;->S:I

    .line 59
    .line 60
    move/from16 v108, v0

    .line 61
    .line 62
    iget-object v8, v9, Ll37/q;->T:Ll37/t;

    .line 63
    .line 64
    const/16 v23, 0x0

    .line 65
    .line 66
    if-eqz v8, :cond_0

    .line 67
    .line 68
    iget v0, v8, Ll37/t;->B:I

    .line 69
    .line 70
    move/from16 v110, v0

    .line 71
    .line 72
    iget v1, v8, Ll37/t;->C:I

    .line 73
    .line 74
    iget v2, v8, Ll37/t;->D:I

    .line 75
    .line 76
    iget v3, v8, Ll37/t;->F:I

    .line 77
    .line 78
    iget v4, v8, Ll37/t;->G:I

    .line 79
    .line 80
    iget v5, v8, Ll37/t;->H:I

    .line 81
    .line 82
    iget v6, v8, Ll37/t;->J:I

    .line 83
    .line 84
    iget v7, v8, Ll37/t;->K:I

    .line 85
    .line 86
    iget v0, v8, Ll37/t;->L:I

    .line 87
    .line 88
    move/from16 v109, v0

    .line 89
    .line 90
    iget v9, v8, Ll37/t;->M:I

    .line 91
    .line 92
    iget v10, v8, Ll37/t;->N:I

    .line 93
    .line 94
    iget v11, v8, Ll37/t;->P:I

    .line 95
    .line 96
    iget v12, v8, Ll37/t;->Q:I

    .line 97
    .line 98
    iget v13, v8, Ll37/t;->R:I

    .line 99
    .line 100
    iget v14, v8, Ll37/t;->S:I

    .line 101
    .line 102
    iget v15, v8, Ll37/t;->T:I

    .line 103
    .line 104
    iget v0, v8, Ll37/t;->V:I

    .line 105
    .line 106
    move/from16 v16, v0

    .line 107
    .line 108
    iget v0, v8, Ll37/t;->W:I

    .line 109
    .line 110
    move/from16 v17, v0

    .line 111
    .line 112
    iget v0, v8, Ll37/t;->X:I

    .line 113
    .line 114
    move/from16 v18, v0

    .line 115
    .line 116
    iget v0, v8, Ll37/t;->Z:I

    .line 117
    .line 118
    move/from16 v19, v0

    .line 119
    .line 120
    iget v0, v8, Ll37/t;->B0:I

    .line 121
    .line 122
    move/from16 v20, v0

    .line 123
    .line 124
    iget v0, v8, Ll37/t;->B1:I

    .line 125
    .line 126
    move/from16 v21, v0

    .line 127
    .line 128
    iget v0, v8, Ll37/t;->B2:I

    .line 129
    .line 130
    move/from16 v22, v0

    .line 131
    .line 132
    iget v0, v8, Ll37/t;->B3:I

    .line 133
    .line 134
    move/from16 v23, v0

    .line 135
    .line 136
    iget v0, v8, Ll37/t;->B4:I

    .line 137
    .line 138
    move/from16 v24, v0

    .line 139
    .line 140
    iget v0, v8, Ll37/t;->B5:I

    .line 141
    .line 142
    move/from16 v25, v0

    .line 143
    .line 144
    iget v0, v8, Ll37/t;->B6:I

    .line 145
    .line 146
    move/from16 v26, v0

    .line 147
    .line 148
    iget v0, v8, Ll37/t;->B7:I

    .line 149
    .line 150
    move/from16 v27, v0

    .line 151
    .line 152
    iget v0, v8, Ll37/t;->B8:I

    .line 153
    .line 154
    move/from16 v28, v0

    .line 155
    .line 156
    iget v0, v8, Ll37/t;->B9:I

    .line 157
    .line 158
    move/from16 v29, v0

    .line 159
    .line 160
    iget v0, v8, Ll37/t;->BB:I

    .line 161
    .line 162
    move/from16 v30, v0

    .line 163
    .line 164
    iget v0, v8, Ll37/t;->BC:I

    .line 165
    .line 166
    move/from16 v31, v0

    .line 167
    .line 168
    iget v0, v8, Ll37/t;->BD:I

    .line 169
    .line 170
    move/from16 v32, v0

    .line 171
    .line 172
    iget v0, v8, Ll37/t;->BF:I

    .line 173
    .line 174
    move/from16 v33, v0

    .line 175
    .line 176
    iget v0, v8, Ll37/t;->BG:I

    .line 177
    .line 178
    move/from16 v34, v0

    .line 179
    .line 180
    iget v0, v8, Ll37/t;->BH:I

    .line 181
    .line 182
    move/from16 v35, v0

    .line 183
    .line 184
    iget v0, v8, Ll37/t;->BJ:I

    .line 185
    .line 186
    move/from16 v36, v0

    .line 187
    .line 188
    iget v0, v8, Ll37/t;->BK:I

    .line 189
    .line 190
    move/from16 v37, v0

    .line 191
    .line 192
    iget v0, v8, Ll37/t;->BL:I

    .line 193
    .line 194
    move/from16 v38, v0

    .line 195
    .line 196
    iget v0, v8, Ll37/t;->BM:I

    .line 197
    .line 198
    move/from16 v39, v0

    .line 199
    .line 200
    iget v0, v8, Ll37/t;->BN:I

    .line 201
    .line 202
    move/from16 v40, v0

    .line 203
    .line 204
    iget v0, v8, Ll37/t;->BP:I

    .line 205
    .line 206
    move/from16 v41, v0

    .line 207
    .line 208
    iget v0, v8, Ll37/t;->BQ:I

    .line 209
    .line 210
    move/from16 v42, v0

    .line 211
    .line 212
    iget v0, v8, Ll37/t;->BR:I

    .line 213
    .line 214
    move/from16 v43, v0

    .line 215
    .line 216
    iget v0, v8, Ll37/t;->BS:I

    .line 217
    .line 218
    move/from16 v44, v0

    .line 219
    .line 220
    iget v0, v8, Ll37/t;->BT:I

    .line 221
    .line 222
    move/from16 v45, v0

    .line 223
    .line 224
    iget v0, v8, Ll37/t;->BV:I

    .line 225
    .line 226
    move/from16 v46, v0

    .line 227
    .line 228
    iget v0, v8, Ll37/t;->BW:I

    .line 229
    .line 230
    move/from16 v47, v0

    .line 231
    .line 232
    iget v0, v8, Ll37/t;->BX:I

    .line 233
    .line 234
    move/from16 v48, v0

    .line 235
    .line 236
    iget v0, v8, Ll37/t;->BZ:I

    .line 237
    .line 238
    move/from16 v49, v0

    .line 239
    .line 240
    iget v0, v8, Ll37/t;->C0:I

    .line 241
    .line 242
    move/from16 v50, v0

    .line 243
    .line 244
    iget v0, v8, Ll37/t;->C1:I

    .line 245
    .line 246
    move/from16 v51, v0

    .line 247
    .line 248
    iget v0, v8, Ll37/t;->C2:I

    .line 249
    .line 250
    move/from16 v52, v0

    .line 251
    .line 252
    iget v0, v8, Ll37/t;->C3:I

    .line 253
    .line 254
    move/from16 v53, v0

    .line 255
    .line 256
    iget v0, v8, Ll37/t;->C5:I

    .line 257
    .line 258
    move/from16 v54, v0

    .line 259
    .line 260
    iget v0, v8, Ll37/t;->C6:I

    .line 261
    .line 262
    move/from16 v55, v0

    .line 263
    .line 264
    iget v0, v8, Ll37/t;->C7:I

    .line 265
    .line 266
    move/from16 v56, v0

    .line 267
    .line 268
    iget v0, v8, Ll37/t;->C8:I

    .line 269
    .line 270
    move/from16 v57, v0

    .line 271
    .line 272
    iget v0, v8, Ll37/t;->C9:I

    .line 273
    .line 274
    move/from16 v58, v0

    .line 275
    .line 276
    iget v0, v8, Ll37/t;->CB:I

    .line 277
    .line 278
    move/from16 v59, v0

    .line 279
    .line 280
    iget v0, v8, Ll37/t;->CC:I

    .line 281
    .line 282
    move/from16 v60, v0

    .line 283
    .line 284
    iget v0, v8, Ll37/t;->CD:I

    .line 285
    .line 286
    move/from16 v61, v0

    .line 287
    .line 288
    iget v0, v8, Ll37/t;->CF:I

    .line 289
    .line 290
    move/from16 v62, v0

    .line 291
    .line 292
    iget v0, v8, Ll37/t;->CG:I

    .line 293
    .line 294
    move/from16 v63, v0

    .line 295
    .line 296
    iget v0, v8, Ll37/t;->CH:I

    .line 297
    .line 298
    move/from16 v64, v0

    .line 299
    .line 300
    iget v0, v8, Ll37/t;->CJ:I

    .line 301
    .line 302
    move/from16 v65, v0

    .line 303
    .line 304
    iget v0, v8, Ll37/t;->CK:I

    .line 305
    .line 306
    move/from16 v66, v0

    .line 307
    .line 308
    iget v0, v8, Ll37/t;->CL:I

    .line 309
    .line 310
    move/from16 v67, v0

    .line 311
    .line 312
    iget v0, v8, Ll37/t;->CM:I

    .line 313
    .line 314
    move/from16 v68, v0

    .line 315
    .line 316
    iget v0, v8, Ll37/t;->CN:I

    .line 317
    .line 318
    move/from16 v69, v0

    .line 319
    .line 320
    iget v0, v8, Ll37/t;->CP:I

    .line 321
    .line 322
    move/from16 v70, v0

    .line 323
    .line 324
    iget v0, v8, Ll37/t;->CQ:I

    .line 325
    .line 326
    move/from16 v71, v0

    .line 327
    .line 328
    iget v0, v8, Ll37/t;->CR:I

    .line 329
    .line 330
    move/from16 v72, v0

    .line 331
    .line 332
    iget v0, v8, Ll37/t;->CS:I

    .line 333
    .line 334
    move/from16 v73, v0

    .line 335
    .line 336
    iget v0, v8, Ll37/t;->CT:I

    .line 337
    .line 338
    move/from16 v74, v0

    .line 339
    .line 340
    iget v0, v8, Ll37/t;->CV:I

    .line 341
    .line 342
    move/from16 v75, v0

    .line 343
    .line 344
    iget v0, v8, Ll37/t;->CW:I

    .line 345
    .line 346
    move/from16 v76, v0

    .line 347
    .line 348
    iget v0, v8, Ll37/t;->CX:I

    .line 349
    .line 350
    move/from16 v77, v0

    .line 351
    .line 352
    iget v0, v8, Ll37/t;->CZ:I

    .line 353
    .line 354
    move/from16 v78, v0

    .line 355
    .line 356
    iget v0, v8, Ll37/t;->D0:I

    .line 357
    .line 358
    move/from16 v79, v0

    .line 359
    .line 360
    iget v0, v8, Ll37/t;->D1:I

    .line 361
    .line 362
    move/from16 v80, v0

    .line 363
    .line 364
    iget v0, v8, Ll37/t;->D2:I

    .line 365
    .line 366
    move/from16 v81, v0

    .line 367
    .line 368
    iget v0, v8, Ll37/t;->D3:I

    .line 369
    .line 370
    move/from16 v82, v0

    .line 371
    .line 372
    iget v0, v8, Ll37/t;->D4:I

    .line 373
    .line 374
    move/from16 v83, v0

    .line 375
    .line 376
    iget v0, v8, Ll37/t;->D5:I

    .line 377
    .line 378
    move/from16 v84, v0

    .line 379
    .line 380
    iget v0, v8, Ll37/t;->D6:I

    .line 381
    .line 382
    move/from16 v85, v0

    .line 383
    .line 384
    iget v0, v8, Ll37/t;->D7:I

    .line 385
    .line 386
    move/from16 v86, v0

    .line 387
    .line 388
    iget v0, v8, Ll37/t;->D8:I

    .line 389
    .line 390
    move/from16 v87, v0

    .line 391
    .line 392
    iget v0, v8, Ll37/t;->D9:I

    .line 393
    .line 394
    move/from16 v88, v0

    .line 395
    .line 396
    iget v0, v8, Ll37/t;->DB:I

    .line 397
    .line 398
    move/from16 v89, v0

    .line 399
    .line 400
    iget v0, v8, Ll37/t;->DC:I

    .line 401
    .line 402
    move/from16 v90, v0

    .line 403
    .line 404
    iget v0, v8, Ll37/t;->DD:I

    .line 405
    .line 406
    move/from16 v91, v0

    .line 407
    .line 408
    iget v0, v8, Ll37/t;->DF:I

    .line 409
    .line 410
    move/from16 v92, v0

    .line 411
    .line 412
    iget v0, v8, Ll37/t;->DG:I

    .line 413
    .line 414
    move/from16 v93, v0

    .line 415
    .line 416
    iget v0, v8, Ll37/t;->DH:I

    .line 417
    .line 418
    move/from16 v8, v109

    .line 419
    .line 420
    move/from16 v94, v0

    .line 421
    .line 422
    move/from16 v0, v110

    .line 423
    .line 424
    filled-new-array/range {v0 .. v94}, [I

    .line 425
    .line 426
    .line 427
    move-result-object v23

    .line 428
    :cond_0
    move-object/from16 v9, p4

    .line 429
    .line 430
    iget-object v8, v9, Ll37/q;->V:Ll37/r;

    .line 431
    .line 432
    const/16 v24, 0x0

    .line 433
    .line 434
    if-eqz v8, :cond_1

    .line 435
    .line 436
    iget v0, v8, Ll37/r;->B:I

    .line 437
    .line 438
    iget v1, v8, Ll37/r;->C:I

    .line 439
    .line 440
    iget v2, v8, Ll37/r;->D:I

    .line 441
    .line 442
    iget v3, v8, Ll37/r;->F:I

    .line 443
    .line 444
    iget v4, v8, Ll37/r;->G:I

    .line 445
    .line 446
    iget v5, v8, Ll37/r;->H:I

    .line 447
    .line 448
    iget v6, v8, Ll37/r;->J:I

    .line 449
    .line 450
    iget v7, v8, Ll37/r;->K:I

    .line 451
    .line 452
    iget v8, v8, Ll37/r;->L:I

    .line 453
    .line 454
    filled-new-array/range {v0 .. v8}, [I

    .line 455
    .line 456
    .line 457
    move-result-object v24

    .line 458
    :cond_1
    iget-boolean v0, v9, Ll37/q;->W:Z

    .line 459
    .line 460
    move/from16 v25, v0

    .line 461
    .line 462
    iget v0, v9, Ll37/q;->X:I

    .line 463
    .line 464
    move/from16 v26, v0

    .line 465
    .line 466
    iget-boolean v0, v9, Ll37/q;->Z:Z

    .line 467
    .line 468
    move/from16 v27, v0

    .line 469
    .line 470
    iget-boolean v0, v9, Ll37/q;->B0:Z

    .line 471
    .line 472
    move/from16 v28, v0

    .line 473
    .line 474
    iget-boolean v0, v9, Ll37/q;->B2:Z

    .line 475
    .line 476
    move/from16 v31, v0

    .line 477
    .line 478
    const-string v2, "0.0.0.0"

    .line 479
    .line 480
    move-wide/from16 v0, p0

    .line 481
    .line 482
    move/from16 v4, p2

    .line 483
    .line 484
    move-object/from16 v5, p3

    .line 485
    .line 486
    move/from16 v7, v95

    .line 487
    .line 488
    move/from16 v8, v96

    .line 489
    .line 490
    move/from16 v9, v97

    .line 491
    .line 492
    move/from16 v10, v98

    .line 493
    .line 494
    move/from16 v11, v99

    .line 495
    .line 496
    move/from16 v12, v100

    .line 497
    .line 498
    move/from16 v13, v101

    .line 499
    .line 500
    move/from16 v14, v102

    .line 501
    .line 502
    move/from16 v17, v103

    .line 503
    .line 504
    move/from16 v18, v104

    .line 505
    .line 506
    move/from16 v19, v105

    .line 507
    .line 508
    move/from16 v20, v106

    .line 509
    .line 510
    move/from16 v21, v107

    .line 511
    .line 512
    move/from16 v22, v108

    .line 513
    .line 514
    move-wide/from16 v29, p5

    .line 515
    .line 516
    const/16 v3, 0x1f40

    .line 517
    .line 518
    const/16 v6, 0x28

    .line 519
    .line 520
    const/4 v15, 0x0

    .line 521
    const/16 v16, 0x1

    .line 522
    .line 523
    invoke-static/range {v0 .. v31}, Lcom/anthropic/voiceclient/VoiceCall;->nativePrepare(JLjava/lang/String;II[IIZIIIIIIIZZZIIZII[I[IZIZZJZ)J

    .line 524
    .line 525
    .line 526
    move-result-wide v0

    .line 527
    return-wide v0
.end method

.method public static bridge synthetic F(JI[B)I
    .locals 1

    const/16 v0, 0x14

    invoke-static {p0, p1, p2, p3, v0}, Lcom/anthropic/voiceclient/VoiceCall;->nativeReceivePacket(JI[BI)I

    move-result p0

    return p0
.end method

.method public static bridge synthetic J(JI[BI)Z
    .locals 6

    const/4 v4, 0x0

    move-wide v0, p0

    move v2, p2

    move-object v3, p3

    move v5, p4

    invoke-static/range {v0 .. v5}, Lcom/anthropic/voiceclient/VoiceCall;->nativeSendPacket(JI[BII)Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic S(JILjava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/anthropic/voiceclient/VoiceCall;->nativeSetAnswer(JILjava/lang/String;)V

    return-void
.end method

.method public static bridge synthetic W(IIIJ)I
    .locals 6

    const/4 v5, 0x0

    move v2, p0

    move v3, p1

    move v4, p2

    move-wide v0, p3

    invoke-static/range {v0 .. v5}, Lcom/anthropic/voiceclient/VoiceCall;->nativeSwitchTo(JIIII)I

    move-result p0

    return p0
.end method

.method private static native nativeConnectReport(J[J)Ljava/lang/String;
.end method

.method private static native nativeCreate(JIIIIZIIZIIZIIZZZZZIIIZ)J
.end method

.method private static native nativeCreateHandingPacketsUp()J
.end method

.method private static native nativeDestroy(J)V
.end method

.method private static native nativePlayout(J)J
.end method

.method private static native nativePrepare(JLjava/lang/String;II[IIZIIIIIIIZZZIIZII[I[IZIZZJZ)J
.end method

.method private static native nativeReceivePacket(JI[BI)I
.end method

.method private static native nativeSay(JII)I
.end method

.method private static native nativeSendPacket(JI[BII)Z
.end method

.method private static native nativeSendsFrom(JJ)V
.end method

.method private static native nativeSetAnswer(JILjava/lang/String;)V
.end method

.method private static native nativeSetNetworks(J[J[I)V
.end method

.method private static native nativeSwitchTo(JIIII)I
.end method

.method private static native nativeTakeEvent(J[J)Z
.end method

.method private static native nativeTakeOffer(JI)Ljava/lang/String;
.end method


# virtual methods
.method public final BC(III)I
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCall;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCall;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-eqz v2, :cond_0

    invoke-static {v0, v1, p1, p2}, Lcom/anthropic/voiceclient/VoiceCall;->nativeSay(JII)I

    move-result p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return p3

    :catchall_0
    move-exception v0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final BG(Lcom/anthropic/voiceclient/VoiceCapture;)V
    .locals 7

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCall;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v4, p0, Lcom/anthropic/voiceclient/VoiceCall;->CG:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-wide/16 v1, 0x0

    cmp-long v0, v4, v1

    if-nez v0, :cond_0

    :goto_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-void

    :cond_0
    if-nez p1, :cond_1

    :try_start_1
    invoke-static {v4, v5, v1, v2}, Lcom/anthropic/voiceclient/VoiceCall;->nativeSendsFrom(JJ)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    iget-object v6, p1, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v6}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget-wide v0, p1, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    invoke-static {v4, v5, v0, v1}, Lcom/anthropic/voiceclient/VoiceCall;->nativeSendsFrom(JJ)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    invoke-virtual {v6}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {v6}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final BH([J[I[I)V
    .locals 7

    array-length v0, p1

    array-length v1, p2

    if-ne v0, v1, :cond_2

    array-length v0, p1

    array-length v1, p3

    if-ne v0, v1, :cond_2

    array-length v0, p1

    mul-int/lit8 v0, v0, 0x2

    new-array v4, v0, [I

    const/4 v3, 0x0

    :goto_0
    array-length v0, p1

    if-ge v3, v0, :cond_0

    mul-int/lit8 v0, v3, 0x2

    aget v1, p2, v3

    aput v1, v4, v0

    add-int/lit8 v0, v0, 0x1

    aget v1, p3, v3

    aput v1, v4, v0

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCall;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCall;->CG:J

    const-wide/16 v5, 0x0

    cmp-long v2, v0, v5

    if-eqz v2, :cond_1

    invoke-static {v0, v1, p1, v4}, Lcom/anthropic/voiceclient/VoiceCall;->nativeSetNetworks(J[J[I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-void

    :goto_2
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0

    :cond_2
    const-string v0, "handles, kinds and flags must have the same length"

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    return-void
.end method

.method public final BM([J)Z
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCall;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v4, p0, Lcom/anthropic/voiceclient/VoiceCall;->CG:J

    const-wide/16 v0, 0x0

    cmp-long v0, v4, v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    array-length v0, p1

    const/16 v2, 0xd

    if-lt v0, v2, :cond_0

    invoke-static {v4, v5, p1}, Lcom/anthropic/voiceclient/VoiceCall;->nativeTakeEvent(J[J)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return v1

    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final close()V
    .locals 6

    const/16 v0, 0xd

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1, v1}, Lcom/anthropic/voiceclient/VoiceCall;->BC(III)I

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCall;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    :try_start_0
    iget-wide v4, p0, Lcom/anthropic/voiceclient/VoiceCall;->CG:J

    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lcom/anthropic/voiceclient/VoiceCall;->CG:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    cmp-long v0, v4, v1

    if-eqz v0, :cond_0

    invoke-static {v4, v5}, Lcom/anthropic/voiceclient/VoiceCall;->nativeDestroy(J)V

    :cond_0
    iget-object p0, p0, Lcom/anthropic/voiceclient/VoiceCall;->CH:Lcom/anthropic/voiceclient/VoicePlayout;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/voiceclient/VoicePlayout;->close()V

    :cond_1
    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    throw v0
.end method
