.class public final Lcom/anthropic/voice/internal/audio/aec/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Ll32/t;

.field public final B0:Lp93/cd;

.field public volatile B1:F

.field public volatile B2:J

.field public volatile B3:J

.field public volatile B4:J

.field public volatile B5:J

.field public volatile B6:J

.field public volatile B7:Z

.field public volatile B8:Ll13/dn;

.field public final B9:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public volatile BB:Z

.field public BC:J

.field public BD:J

.field public BF:J

.field public final BG:Lp52/s;

.field public BH:J

.field public BJ:J

.field public final BK:Ljava/util/concurrent/atomic/AtomicInteger;

.field public BL:I

.field public BM:J

.field public final BN:Lp92/k;

.field public final BP:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public volatile BQ:Z

.field public BR:Ljava/lang/Long;

.field public final C:Ll13/l;

.field public final D:I

.field public final F:Lp69/b;

.field public final G:Lp69/g;

.field public final H:Lp69/b;

.field public final J:Lp69/b;

.field public final K:Lp90/b4;

.field public final L:Lp90/b4;

.field public final M:Lp90/b4;

.field public final N:J

.field public final P:J

.field public volatile Q:Ll13/db;

.field public final R:Lp93/d1;

.field public final S:Lp93/cf;

.field public final T:Lp93/d1;

.field public final V:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final W:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final X:Lp93/cf;

.field public final Z:Lp93/cl;


# direct methods
.method public constructor <init>(Ll32/t;Ll13/l;ILp69/b;Lp69/g;Lp69/b;Lp69/b;Lp90/b4;Lp90/b4;Lp90/b4;JJ)V
    .locals 78

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    move-object/from16 v0, p1

    .line 5
    .line 6
    move-object/from16 v8, p0

    .line 7
    .line 8
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    .line 9
    .line 10
    move-object/from16 v0, p2

    .line 11
    .line 12
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->C:Ll13/l;

    .line 13
    .line 14
    move/from16 v0, p3

    .line 15
    .line 16
    iput v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->D:I

    .line 17
    .line 18
    move-object/from16 v0, p4

    .line 19
    .line 20
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->F:Lp69/b;

    .line 21
    .line 22
    move-object/from16 v0, p5

    .line 23
    .line 24
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->G:Lp69/g;

    .line 25
    .line 26
    move-object/from16 v0, p6

    .line 27
    .line 28
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->H:Lp69/b;

    .line 29
    .line 30
    move-object/from16 v0, p7

    .line 31
    .line 32
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->J:Lp69/b;

    .line 33
    .line 34
    move-object/from16 v0, p8

    .line 35
    .line 36
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->K:Lp90/b4;

    .line 37
    .line 38
    move-object/from16 v0, p9

    .line 39
    .line 40
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->L:Lp90/b4;

    .line 41
    .line 42
    move-object/from16 v0, p10

    .line 43
    .line 44
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->M:Lp90/b4;

    .line 45
    .line 46
    move-wide/from16 v6, p11

    .line 47
    .line 48
    iput-wide v6, v8, Lcom/anthropic/voice/internal/audio/aec/c;->N:J

    .line 49
    .line 50
    move-wide/from16 v0, p13

    .line 51
    .line 52
    iput-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->P:J

    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    invoke-static {v2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->R:Lp93/d1;

    .line 60
    .line 61
    invoke-static {v0}, Lp93/v;->G(Lp93/cc;)Lp93/cf;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->S:Lp93/cf;

    .line 66
    .line 67
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    iput-object v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->T:Lp93/d1;

    .line 74
    .line 75
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 76
    .line 77
    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 78
    .line 79
    .line 80
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->V:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 81
    .line 82
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 83
    .line 84
    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 85
    .line 86
    .line 87
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->W:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 88
    .line 89
    invoke-static {v3}, Lp93/v;->G(Lp93/cc;)Lp93/cf;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->X:Lp93/cf;

    .line 94
    .line 95
    const/4 v0, 0x2

    .line 96
    const/4 v1, 0x1

    .line 97
    invoke-static {v2, v1, v0, v1}, Lp93/v;->C(IIII)Lp93/cl;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->Z:Lp93/cl;

    .line 102
    .line 103
    invoke-static {v0}, Lp93/v;->F(Lp93/cb;)Lp93/cd;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B0:Lp93/cd;

    .line 108
    .line 109
    new-instance v9, Ll13/dn;

    .line 110
    .line 111
    const-wide/16 v10, 0x0

    .line 112
    .line 113
    move-wide v12, v10

    .line 114
    move-wide v14, v10

    .line 115
    const/16 v16, 0x0

    .line 116
    .line 117
    const-wide/16 v17, 0x0

    .line 118
    .line 119
    const-wide/16 v19, 0x0

    .line 120
    .line 121
    const-wide/16 v21, 0x0

    .line 122
    .line 123
    const-wide/16 v23, 0x0

    .line 124
    .line 125
    const-wide/16 v25, 0x0

    .line 126
    .line 127
    const-wide/16 v27, 0x0

    .line 128
    .line 129
    const-wide/16 v29, 0x0

    .line 130
    .line 131
    const-wide/16 v31, 0x0

    .line 132
    .line 133
    const-wide/16 v33, 0x0

    .line 134
    .line 135
    const/16 v35, 0x0

    .line 136
    .line 137
    const-wide/16 v36, 0x0

    .line 138
    .line 139
    const-wide/16 v38, 0x0

    .line 140
    .line 141
    const-wide/16 v40, 0x0

    .line 142
    .line 143
    const-wide/16 v42, 0x0

    .line 144
    .line 145
    const-wide/16 v44, 0x0

    .line 146
    .line 147
    const-wide/16 v46, 0x0

    .line 148
    .line 149
    const-wide/16 v48, 0x0

    .line 150
    .line 151
    const/16 v50, 0x0

    .line 152
    .line 153
    const-wide/16 v51, 0x0

    .line 154
    .line 155
    const-wide/16 v53, 0x0

    .line 156
    .line 157
    const-wide/16 v55, 0x0

    .line 158
    .line 159
    const-wide/16 v57, 0x0

    .line 160
    .line 161
    const-wide/16 v59, 0x0

    .line 162
    .line 163
    const-wide/16 v61, 0x0

    .line 164
    .line 165
    const-wide/16 v63, 0x0

    .line 166
    .line 167
    const-wide/16 v65, 0x0

    .line 168
    .line 169
    const-wide/16 v67, 0x0

    .line 170
    .line 171
    const/16 v69, 0x0

    .line 172
    .line 173
    const/16 v70, 0x0

    .line 174
    .line 175
    const/16 v71, 0x0

    .line 176
    .line 177
    const-wide/16 v72, 0x0

    .line 178
    .line 179
    const-wide/16 v74, 0x0

    .line 180
    .line 181
    const/16 v76, -0x1

    .line 182
    .line 183
    const/16 v77, 0x1f

    .line 184
    .line 185
    invoke-direct/range {v9 .. v77}, Ll13/dn;-><init>(DDDIJJJJJJJJJIJJJJJJJLl35/bm;JJJJJJJJJLjava/lang/Long;ZIDJII)V

    .line 186
    .line 187
    .line 188
    iput-object v9, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B8:Ll13/dn;

    .line 189
    .line 190
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 191
    .line 192
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 193
    .line 194
    .line 195
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B9:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 196
    .line 197
    const-wide v0, 0x7fffffffffffffffL

    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    iput-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BD:J

    .line 203
    .line 204
    const-wide/high16 v3, -0x8000000000000000L

    .line 205
    .line 206
    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BF:J

    .line 207
    .line 208
    new-instance v0, Lp52/s;

    .line 209
    .line 210
    invoke-direct {v0}, Lp52/s;-><init>()V

    .line 211
    .line 212
    .line 213
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BG:Lp52/s;

    .line 214
    .line 215
    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BH:J

    .line 216
    .line 217
    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BJ:J

    .line 218
    .line 219
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 220
    .line 221
    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 222
    .line 223
    .line 224
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BK:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 225
    .line 226
    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BM:J

    .line 227
    .line 228
    const/4 v0, -0x1

    .line 229
    const/4 v1, 0x6

    .line 230
    invoke-static {v0, v2, v2, v1}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BN:Lp92/k;

    .line 235
    .line 236
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 237
    .line 238
    invoke-direct {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 239
    .line 240
    .line 241
    iput-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BP:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 242
    .line 243
    const-wide/16 v0, 0x64

    .line 244
    .line 245
    cmp-long v0, v0, p11

    .line 246
    .line 247
    if-gtz v0, :cond_1

    .line 248
    .line 249
    const-wide/16 v0, 0xc9

    .line 250
    .line 251
    cmp-long v0, p11, v0

    .line 252
    .line 253
    if-gez v0, :cond_1

    .line 254
    .line 255
    const-wide/16 v4, 0xc8

    .line 256
    .line 257
    sub-long/2addr v4, v6

    .line 258
    cmp-long v0, v10, p13

    .line 259
    .line 260
    if-gtz v0, :cond_0

    .line 261
    .line 262
    cmp-long v0, p13, v4

    .line 263
    .line 264
    if-gtz v0, :cond_0

    .line 265
    .line 266
    return-void

    .line 267
    :cond_0
    const-string v0, "native capture: pendingExtraMs = "

    .line 268
    .line 269
    const-string v1, ": with leaseMs = "

    .line 270
    .line 271
    move-wide/from16 v2, p13

    .line 272
    .line 273
    invoke-static {v2, v3, v0, v1}, Lh0/ct;->V(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    const-string v0, " it must be 0 to "

    .line 281
    .line 282
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    const-string v0, ", since the two together are at most 200 ms"

    .line 289
    .line 290
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 298
    .line 299
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    throw v1

    .line 307
    :cond_1
    const-string v0, "native capture: Android\'s answer that the microphone is not blocked cannot be trusted for "

    .line 308
    .line 309
    const-string v1, " ms: only 100 to 200 ms are allowed"

    .line 310
    .line 311
    invoke-static {v6, v7, v0, v1}, Ld98/fq;->K(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-static {v0}, Lp99/d;->B5(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    throw v2
.end method


# virtual methods
.method public final B(Ljava/lang/Long;Lp58/f;)Ljava/lang/Long;
    .locals 24

    const/4 v2, 0x0

    :goto_0
    move-object/from16 v8, p0

    const/4 v7, 0x0

    const/4 v13, 0x2

    const/4 v14, 0x1

    if-ge v2, v13, :cond_19

    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->W:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    const-wide/high16 v15, -0x8000000000000000L

    if-eqz v0, :cond_0

    iput-wide v15, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BJ:J

    invoke-virtual {v8, v7}, Lcom/anthropic/voice/internal/audio/aec/c;->F(Ljava/lang/Long;)Z

    return-object v7

    :cond_0
    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BK:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    iget v1, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BL:I

    if-eq v0, v1, :cond_1

    invoke-virtual {v8, v7}, Lcom/anthropic/voice/internal/audio/aec/c;->F(Ljava/lang/Long;)Z

    :cond_1
    iget-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BJ:J

    iget-wide v5, v8, Lcom/anthropic/voice/internal/audio/aec/c;->P:J

    const-wide/16 v0, 0x0

    cmp-long v0, v5, v0

    const-wide/32 v18, 0xf4240

    if-eqz v0, :cond_2

    cmp-long v0, v3, v15

    if-eqz v0, :cond_2

    iput-wide v15, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BJ:J

    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BK:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    iget v1, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BL:I

    if-ne v0, v1, :cond_2

    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->J:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-wide v9, v8, Lcom/anthropic/voice/internal/audio/aec/c;->N:J

    mul-long v11, v9, v18

    add-long/2addr v11, v3

    cmp-long v0, v0, v11

    if-gez v0, :cond_2

    add-long/2addr v5, v9

    mul-long v5, v5, v18

    add-long/2addr v5, v3

    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    invoke-virtual {v0, v3, v4, v5, v6}, Ll32/t;->B(JJ)I

    move-result v0

    if-ne v0, v14, :cond_3

    :cond_2
    const/4 v0, 0x0

    goto :goto_1

    :cond_3
    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BM:J

    if-eq v0, v13, :cond_4

    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BH:J

    :cond_4
    invoke-virtual {v8, v3, v4, v5, v6}, Lcom/anthropic/voice/internal/audio/aec/c;->M(JJ)V

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    :goto_1
    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    new-instance p1, Ljava/lang/Long;

    move-object/from16 v3, p1

    invoke-direct {v3, v0, v1}, Ljava/lang/Long;-><init>(J)V

    :cond_5
    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BK:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v13

    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->J:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->F:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll13/bn;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_6

    const/4 v10, 0x0

    if-ne v0, v14, :cond_7

    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_2

    :cond_6
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :cond_7
    :goto_2
    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->J:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v11

    sub-long v20, v11, v3

    div-long v5, v20, v18

    iget-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B3:J

    invoke-static {v0, v1, v5, v6}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    iput-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B3:J

    const-wide/16 v0, 0x32

    cmp-long v0, v5, v0

    const-wide/16 v22, 0x1

    if-ltz v0, :cond_8

    iget-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B4:J

    add-long v0, v0, v22

    iput-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B4:J

    :cond_8
    const-wide/16 v0, 0x64

    cmp-long v0, v5, v0

    if-ltz v0, :cond_9

    iget-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B5:J

    add-long v0, v0, v22

    iput-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B5:J

    :cond_9
    iget-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BH:J

    iget-wide v5, v8, Lcom/anthropic/voice/internal/audio/aec/c;->N:J

    mul-long v5, v5, v18

    add-long/2addr v5, v0

    cmp-long v0, v0, v15

    if-eqz v0, :cond_a

    cmp-long v0, v3, v5

    if-gez v0, :cond_a

    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->J:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, v5

    if-ltz v0, :cond_a

    iget-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B6:J

    add-long v0, v0, v22

    iput-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B6:J

    :cond_a
    iput-wide v15, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BH:J

    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v10, v14}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const-wide v11, 0x7fffffffffffffffL

    if-nez v0, :cond_f

    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    invoke-virtual {v0}, Ll32/t;->D()V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v10, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v17

    iget-object v9, v8, Lcom/anthropic/voice/internal/audio/aec/c;->Q:Ll13/db;

    if-eqz v9, :cond_e

    iget-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BF:J

    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BR:Ljava/lang/Long;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v3, v0

    if-eqz v0, :cond_e

    :cond_b
    cmp-long v0, v3, v15

    if-nez v0, :cond_c

    if-eqz v17, :cond_e

    :cond_c
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    iput-object v1, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BR:Ljava/lang/Long;

    if-nez v0, :cond_d

    const-wide/16 v0, 0x7d0

    goto :goto_3

    :cond_d
    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->J:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    sub-long/2addr v0, v3

    div-long v0, v0, v18

    :goto_3
    iget-boolean v2, v9, Ll13/db;->CJ:Z

    if-nez v2, :cond_e

    const-wide/16 v2, 0x9

    add-long/2addr v0, v2

    const-wide/16 v2, 0xa

    :try_start_0
    div-long/2addr v0, v2

    const-wide/16 v2, 0x0

    const-wide/32 v4, 0x7fffffff

    invoke-static/range {v0 .. v5}, Lp76/v;->M(JJJ)J

    move-result-wide v0

    long-to-int v0, v0

    iget-object v1, v9, Ll13/db;->CF:Ll32/p;

    invoke-virtual {v1, v0}, Ll32/p;->BM(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v0

    const/4 v1, 0x1

    iput-boolean v1, v9, Ll13/db;->CJ:Z

    invoke-static {v0}, Ll13/db;->B(Ljava/lang/Throwable;)V

    :cond_e
    :goto_4
    iput-wide v15, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BM:J

    iput-wide v11, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BD:J

    invoke-virtual {v8, v10}, Lcom/anthropic/voice/internal/audio/aec/c;->D(Ljava/lang/Boolean;)V

    return-object v7

    :cond_f
    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->W:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    if-eqz v0, :cond_10

    invoke-virtual {v8, v7}, Lcom/anthropic/voice/internal/audio/aec/c;->F(Ljava/lang/Long;)Z

    return-object v7

    :cond_10
    invoke-interface/range {p2 .. p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    iget-wide v5, v8, Lcom/anthropic/voice/internal/audio/aec/c;->N:J

    mul-long v5, v5, v18

    iget-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->P:J

    mul-long v0, v0, v18

    sub-long v9, v5, v20

    const-wide/32 v15, 0x2faf080

    cmp-long v9, v9, v15

    if-gez v9, :cond_11

    add-long/2addr v0, v5

    cmp-long v9, v20, v0

    if-gez v9, :cond_11

    move-wide v5, v0

    :cond_11
    add-long/2addr v5, v3

    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, v5, v6}, Ljava/lang/Long;-><init>(J)V

    invoke-virtual {v8, v0}, Lcom/anthropic/voice/internal/audio/aec/c;->F(Ljava/lang/Long;)Z

    move-result v17

    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    invoke-virtual {v0, v3, v4, v5, v6}, Ll32/t;->B(JJ)I

    move-result v9

    const/4 v0, 0x1

    if-eq v9, v0, :cond_18

    if-eqz p1, :cond_12

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object v2, v8, Lcom/anthropic/voice/internal/audio/aec/c;->J:Lp69/b;

    invoke-interface {v2}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v15

    cmp-long v0, v15, v0

    if-lez v0, :cond_12

    iget-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B2:J

    add-long v0, v0, v22

    iput-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B2:J

    :cond_12
    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BF:J

    invoke-virtual {v8, v3, v4, v5, v6}, Lcom/anthropic/voice/internal/audio/aec/c;->M(JJ)V

    iget-wide v15, v8, Lcom/anthropic/voice/internal/audio/aec/c;->N:J

    mul-long v15, v15, v18

    add-long v0, v15, v3

    cmp-long v0, v5, v0

    if-nez v0, :cond_13

    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BJ:J

    iput v13, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BL:I

    goto :goto_5

    :cond_13
    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BM:J

    iput v13, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BL:I

    const/4 v0, 0x2

    if-eq v9, v0, :cond_14

    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BH:J

    cmp-long v0, v20, v15

    if-ltz v0, :cond_14

    iget-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B6:J

    add-long v0, v0, v22

    iput-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B6:J

    :cond_14
    :goto_5
    const/4 v0, 0x4

    if-ne v9, v0, :cond_15

    iput-wide v11, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BD:J

    invoke-virtual {v8, v14}, Lcom/anthropic/voice/internal/audio/aec/c;->D(Ljava/lang/Boolean;)V

    goto :goto_6

    :cond_15
    iget-wide v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BD:J

    cmp-long v0, v0, v11

    if-nez v0, :cond_16

    iput-wide v3, v8, Lcom/anthropic/voice/internal/audio/aec/c;->BD:J

    :cond_16
    :goto_6
    if-eqz v17, :cond_17

    return-object v7

    :cond_17
    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, v5, v6}, Ljava/lang/Long;-><init>(J)V

    return-object v0

    :cond_18
    add-int/2addr v2, v0

    const/16 p1, 0x0

    goto/16 :goto_0

    :cond_19
    iget-object v0, v8, Lcom/anthropic/voice/internal/audio/aec/c;->B9:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v14}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-object v7
.end method

.method public final C()V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BP:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object p0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BN:Lp92/k;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    invoke-interface {p0, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final D(Ljava/lang/Boolean;)V
    .locals 6

    iget-object v2, p0, Lcom/anthropic/voice/internal/audio/aec/c;->Q:Ll13/db;

    const/4 v5, 0x1

    if-eqz v2, :cond_7

    iget-boolean v0, v2, Ll13/db;->K2:Z

    if-nez v0, :cond_1

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    if-eqz p1, :cond_1

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iput-boolean v5, v2, Ll13/db;->K2:Z

    goto :goto_0

    :cond_0
    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_1
    :goto_0
    iget-object v3, v2, Ll13/db;->CP:Ll28/m;

    monitor-enter v3

    :try_start_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v1, 0x0

    if-nez p1, :cond_3

    iget-boolean v0, v2, Ll13/db;->K2:Z

    if-eqz v0, :cond_3

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_2
    :goto_1
    const/4 v1, 0x1

    :cond_3
    iput-boolean v1, v2, Ll13/db;->JX:Z

    if-nez v1, :cond_4

    iget-boolean v0, v2, Ll13/db;->JZ:Z

    const/4 v4, 0x0

    if-eqz v0, :cond_5

    :cond_4
    const/4 v4, 0x1

    :cond_5
    iget-boolean v0, v2, Ll13/db;->K0:Z

    if-eq v4, v0, :cond_6

    iget-boolean v0, v2, Ll13/db;->K1:Z

    if-nez v0, :cond_6

    iget-boolean v0, v2, Ll13/db;->CJ:Z

    if-nez v0, :cond_6

    iput-boolean v4, v2, Ll13/db;->K0:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v0, v2, Ll13/db;->CF:Ll32/p;

    invoke-virtual {v0, v4}, Ll32/p;->N(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    :try_start_2
    iput-boolean v5, v2, Ll13/db;->CJ:Z

    iget-object v1, v2, Ll13/db;->CL:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_6
    :goto_2
    monitor-exit v3

    goto :goto_4

    :goto_3
    monitor-exit v3

    throw v0

    :cond_7
    :goto_4
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->R:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    iput-boolean v5, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BB:Z

    :cond_8
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->R:Lp93/d1;

    invoke-virtual {v0, p1}, Lp93/d1;->Q(Ljava/lang/Object;)V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BC:J

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B9:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_9
    iget-object p0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->T:Lp93/d1;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v1, 0x0

    invoke-virtual {p0, v1, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method public final F(Ljava/lang/Long;)Z
    .locals 12

    iget-wide v5, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BM:J

    const-wide/high16 v1, -0x8000000000000000L

    cmp-long v0, v5, v1

    if-eqz v0, :cond_4

    iput-wide v1, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BM:J

    iget-wide v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->P:J

    iget-wide v2, p0, Lcom/anthropic/voice/internal/audio/aec/c;->N:J

    add-long/2addr v0, v2

    const-wide/32 v10, 0xf4240

    mul-long/2addr v0, v10

    add-long v8, v0, v5

    iget-object v7, p0, Lcom/anthropic/voice/internal/audio/aec/c;->J:Lp69/b;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    :goto_0
    invoke-static {v8, v9, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v3

    goto :goto_1

    :cond_0
    mul-long/2addr v2, v10

    add-long/2addr v2, v5

    invoke-interface {v7}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    const-wide/32 v10, 0x1e8480

    add-long/2addr v0, v10

    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    goto :goto_0

    :goto_1
    cmp-long v0, v3, v8

    if-eqz v0, :cond_4

    invoke-interface {v7}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    cmp-long v0, v3, v0

    iget-object v10, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    if-lez v0, :cond_5

    invoke-virtual {v10, v5, v6, v3, v4}, Ll32/t;->B(JJ)I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-interface {v7}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, v3

    if-gez v0, :cond_5

    :cond_1
    invoke-virtual {p0, v5, v6, v3, v4}, Lcom/anthropic/voice/internal/audio/aec/c;->M(JJ)V

    iget-object p0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BG:Lp52/s;

    invoke-virtual {p0}, Lp52/s;->B()I

    move-result v0

    invoke-virtual {p0, v0}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p1

    :cond_2
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v7, -0x1

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll13/bs;

    iget-wide v0, v0, Ll13/bs;->B:J

    cmp-long v0, v0, v5

    if-gez v0, :cond_2

    invoke-interface {p1}, Ljava/util/ListIterator;->nextIndex()I

    move-result v7

    :cond_3
    if-ltz v7, :cond_4

    invoke-virtual {p0, v7}, Lp52/s;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll13/bs;

    iget-wide v0, v0, Ll13/bs;->C:J

    cmp-long v0, v0, v3

    if-lez v0, :cond_4

    new-instance v0, Ll13/bs;

    invoke-virtual {p0, v7}, Lp52/s;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll13/bs;

    iget-wide v1, v1, Ll13/bs;->B:J

    invoke-direct {v0, v1, v2, v3, v4}, Ll13/bs;-><init>(JJ)V

    invoke-virtual {p0, v7, v0}, Lp52/s;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_4
    const/4 v0, 0x0

    return v0

    :cond_5
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->W:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    const/4 v3, 0x1

    if-nez v0, :cond_6

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BK:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    iget v1, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BL:I

    if-ne v0, v1, :cond_6

    const/4 v3, 0x0

    :cond_6
    if-nez v3, :cond_7

    invoke-interface {v7}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    cmp-long v0, v8, v0

    if-lez v0, :cond_7

    invoke-virtual {v10}, Ll32/t;->D()V

    const-wide v0, 0x7fffffffffffffffL

    iput-wide v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BD:J

    :cond_7
    return v3
.end method

.method public final G(Lcom/anthropic/voice/internal/audio/aec/b;Lk88/db;)Ljava/lang/Object;
    .locals 12

    iget-object v3, p2, Lk88/db;->CG:Ljava/lang/Object;

    sget-object v6, Lp59/b;->CF:Lp59/b;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lk88/db;->CH:Z

    const/4 v9, 0x1

    if-eqz v0, :cond_0

    iget-object p1, p2, Lk88/db;->CJ:Ljava/lang/Object;

    check-cast p1, Lp69/b;

    goto :goto_1

    :cond_0
    :goto_0
    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->BB(Lp58/k;)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    invoke-virtual {v0}, Ll32/t;->F()Ll13/dn;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-interface {p1}, Lp69/b;->invoke()Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_1
    iget-wide v1, v0, Ll13/dn;->G:J

    const-wide/16 v3, 0x0

    cmp-long v3, v1, v3

    if-lez v3, :cond_3

    iget-wide v3, v0, Ll13/dn;->H:J

    cmp-long v0, v1, v3

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->H:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Lp69/b;->invoke()Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_2
    iget-object p0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->C:Ll13/l;

    invoke-static {p0}, Lj78/bj;->C2(Ll13/dp;)V

    new-instance v0, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "native voice I/O stopped while capturing"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    const/4 v2, 0x4

    invoke-direct {v0, v1, v9, v2}, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;-><init>(Ljava/lang/IllegalStateException;ZI)V

    throw v0

    :cond_3
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    iput-object p1, p2, Lk88/db;->CJ:Ljava/lang/Object;

    iput-boolean v9, p2, Lk88/db;->CH:Z

    new-instance v1, Ll31/b2;

    const/4 v2, 0x2

    invoke-direct {v1, v0, p2, v2}, Ll31/b2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    const/16 v2, 0x64

    invoke-virtual {v0, v2, v1}, Ll32/t;->C(ILl31/b2;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v6, :cond_4

    return-object v6

    :cond_4
    :goto_1
    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v4

    and-int/lit8 v0, v4, 0x4

    if-eqz v0, :cond_5

    invoke-interface {p1}, Lp69/b;->invoke()Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_5
    iget-object v3, p0, Lcom/anthropic/voice/internal/audio/aec/c;->Q:Ll13/db;

    if-eqz v3, :cond_8

    iget-object v0, v3, Ll13/db;->CL:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    if-eqz v0, :cond_6

    invoke-static {v0}, Ll13/db;->B(Ljava/lang/Throwable;)V

    :cond_6
    iget-object v5, v3, Ll13/db;->K3:Ll28/m;

    monitor-enter v5

    :try_start_0
    iget-boolean v0, v3, Ll13/db;->K5:Z

    if-eqz v0, :cond_7

    iget-object v0, v3, Ll13/db;->CH:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-wide v7, v3, Ll13/db;->K4:J

    const-wide/16 v10, 0x1f4

    add-long/2addr v7, v10

    cmp-long v0, v0, v7

    if-ltz v0, :cond_7

    iput-boolean v2, v3, Ll13/db;->K5:Z

    iget-boolean v0, v3, Ll13/db;->CJ:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v0, :cond_7

    :try_start_1
    iget-object v0, v3, Ll13/db;->CF:Ll32/p;

    invoke-virtual {v0, v2}, Ll32/p;->Z(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    :try_start_2
    iput-boolean v9, v3, Ll13/db;->CJ:Z

    invoke-static {v0}, Ll13/db;->B(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_7
    :goto_2
    monitor-exit v5

    goto :goto_3

    :catchall_1
    move-exception v0

    monitor-exit v5

    throw v0

    :cond_8
    :goto_3
    and-int/lit8 v0, v4, 0x8

    if-eqz v0, :cond_9

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B9:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/audio/aec/c;->C()V

    :cond_9
    and-int/lit8 v0, v4, 0x10

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BN:Lp92/k;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-interface {v0, v1}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    :cond_a
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final H(Ljava/lang/String;Ll13/c1;Lp69/g;Lk01/t;)Ljava/lang/Object;
    .locals 6

    iget-object v3, p4, Lk01/t;->CG:Ljava/lang/Object;

    iget-boolean v0, p4, Lk01/t;->CH:Z

    if-eqz v0, :cond_0

    iget-object p2, p4, Lk01/t;->CK:Ljava/lang/Object;

    check-cast p2, Ll13/c1;

    iget-object p1, p4, Lk01/t;->CJ:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    goto :goto_1

    :catch_1
    move-exception v3

    goto :goto_3

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iput-object p1, p4, Lk01/t;->CJ:Ljava/lang/Object;

    iput-object p2, p4, Lk01/t;->CK:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p4, Lk01/t;->CH:Z

    invoke-interface {p3, p4}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :goto_1
    :try_start_2
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/audio/aec/c;->P()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    invoke-static {v3, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_2
    new-instance v4, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;

    new-instance v5, Ljava/lang/IllegalStateException;

    invoke-static {v3}, Lc68/p;->N(Ljava/lang/Exception;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "native capture: the loop that "

    const-string v2, " threw "

    invoke-static {v1, p1, v2, v0}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v5, v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Ll15/g;

    invoke-direct {v0, p2, v3}, Ll15/g;-><init>(Ll15/h;Ljava/lang/Exception;)V

    invoke-direct {v4, v5, v0}, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;-><init>(Ljava/lang/Exception;Ll15/g;)V

    throw v4

    :goto_3
    :try_start_3
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/audio/aec/c;->P()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception v0

    invoke-static {v3, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_4
    throw v3

    :catch_2
    move-exception v0

    throw v0
.end method

.method public final J(Ll13/bt;)Ljava/lang/Object;
    .locals 32

    move-object/from16 v2, p1

    iget-object v9, v2, Ll13/bt;->JX:Ljava/lang/Object;

    iget-byte v5, v2, Ll13/bt;->K0:B

    sget-object v16, Lp51/b2;->B:Lp51/b2;

    move-object/from16 v10, p0

    iget-object v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->J:Lp69/b;

    move-object/from16 v18, v0

    iget-object v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    move-object/from16 v17, v0

    sget-object v19, Lp59/b;->CF:Lp59/b;

    const/4 v11, 0x1

    const-wide/32 v27, 0x2faf080

    if-eqz v5, :cond_1

    iget v12, v2, Ll13/bt;->CP:I

    iget-wide v3, v2, Ll13/bt;->CL:J

    if-eq v5, v11, :cond_0

    iget v13, v2, Ll13/bt;->CN:I

    iget-wide v0, v2, Ll13/bt;->CK:J

    move-wide/from16 v20, v0

    iget-wide v0, v2, Ll13/bt;->CJ:J

    move-wide/from16 v29, v0

    iget-wide v14, v2, Ll13/bt;->CH:J

    iget-wide v7, v2, Ll13/bt;->CG:J

    iget-wide v0, v2, Ll13/bt;->CF:J

    move-wide/from16 v25, v0

    iget-object v0, v2, Ll13/bt;->CM:Ljava/lang/Long;

    move-object/from16 v24, v0

    :try_start_0
    invoke-static {v9}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_6

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :cond_0
    iget v13, v2, Ll13/bt;->CN:I

    iget-wide v0, v2, Ll13/bt;->CK:J

    move-wide/from16 v25, v0

    iget-wide v0, v2, Ll13/bt;->CJ:J

    move-wide/from16 v29, v0

    iget-wide v14, v2, Ll13/bt;->CH:J

    iget-wide v7, v2, Ll13/bt;->CG:J

    :try_start_1
    invoke-static {v9}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_1

    :cond_1
    invoke-static {v9}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_2
    invoke-virtual {v0}, Ll32/t;->F()Ll13/dn;

    move-result-object v0

    if-eqz v0, :cond_15

    iget-wide v0, v0, Ll13/dn;->T:J

    move-wide/from16 v20, v0

    invoke-interface/range {v18 .. v18}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    const-wide/16 v0, 0x0

    iput-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BC:J

    const-wide v0, 0x7fffffffffffffffL

    iput-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BD:J

    const-wide/high16 v0, -0x8000000000000000L

    iput-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BJ:J

    iput-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BM:J

    iput-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BH:J

    const-wide/32 v0, 0x30a32c0

    sub-long v29, v7, v0

    move-wide v14, v7

    const/16 v24, 0x0

    :goto_0
    invoke-interface/range {p1 .. p1}, Lp58/f;->getContext()Lp58/k;

    move-result-object v3

    invoke-static {v3}, Lp90/b9;->BB(Lp58/k;)Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-virtual/range {v17 .. v17}, Ll32/t;->F()Ll13/dn;

    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v3, :cond_2

    invoke-virtual/range {v17 .. v17}, Ll32/t;->D()V

    return-object v16

    :cond_2
    :try_start_3
    iget-wide v0, v3, Ll13/dn;->T:J

    move-wide/from16 v25, v0

    invoke-virtual {v10, v3}, Lcom/anthropic/voice/internal/audio/aec/c;->L(Ll13/dn;)V

    iget-object v3, v10, Lcom/anthropic/voice/internal/audio/aec/c;->W:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v3

    const/4 v13, 0x0

    if-eqz v3, :cond_3

    const/4 v13, 0x1

    :cond_3
    invoke-interface/range {v18 .. v18}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    iget-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BC:J

    sub-long v14, v3, v14

    const-wide/32 v5, 0x1dcd6500

    invoke-static {v14, v15, v5, v6}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v14

    add-long/2addr v0, v14

    iput-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BC:J

    cmp-long v0, v25, v20

    const/4 v12, 0x0

    if-lez v0, :cond_4

    const/4 v12, 0x1

    :cond_4
    if-eqz v12, :cond_5

    move-wide/from16 v29, v3

    :cond_5
    move-wide v14, v3

    const/4 v9, 0x0

    if-nez v12, :cond_6

    sub-long v0, v3, v29

    cmp-long v0, v0, v27

    if-gez v0, :cond_a

    :cond_6
    if-nez v13, :cond_a

    iput-object v9, v2, Ll13/bt;->CM:Ljava/lang/Long;

    move-wide/from16 v0, v20

    iput-wide v0, v2, Ll13/bt;->CF:J

    iput-wide v7, v2, Ll13/bt;->CG:J

    iput-wide v3, v2, Ll13/bt;->CH:J

    move-wide/from16 v0, v29

    iput-wide v0, v2, Ll13/bt;->CJ:J

    move-wide/from16 v0, v25

    iput-wide v0, v2, Ll13/bt;->CK:J

    iput v13, v2, Ll13/bt;->CN:I

    iput-wide v3, v2, Ll13/bt;->CL:J

    iput v12, v2, Ll13/bt;->CP:I

    iput-byte v11, v2, Ll13/bt;->K0:B

    move-object/from16 v0, v24

    invoke-virtual {v10, v0, v2}, Lcom/anthropic/voice/internal/audio/aec/c;->B(Ljava/lang/Long;Lp58/f;)Ljava/lang/Long;

    move-result-object v9

    move-object/from16 v0, v19

    if-eq v9, v0, :cond_f

    :goto_1
    move-object/from16 v24, v9

    check-cast v24, Ljava/lang/Long;

    iget-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BC:J

    const-wide v20, 0xb2d05e00L

    cmp-long v0, v0, v20

    if-lez v0, :cond_d

    const-string v5, "native capture: the microphone delivers, but for 3 s Android\'s answer on whether it is blocked could not be confirmed: "

    iget-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BF:J

    sub-long v3, v3, v20

    cmp-long v0, v0, v3

    const/4 v6, 0x0

    if-gez v0, :cond_7

    const/4 v6, 0x1

    :cond_7
    new-instance v7, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;

    if-eqz v6, :cond_8

    new-instance v3, Ljava/lang/IllegalStateException;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "the pipeline accepted none"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    goto :goto_2

    :cond_8
    new-instance v3, Lcom/anthropic/voice/internal/audio/aec/AnswerNeverConfirmed;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "frames too far apart, answers too slow, or the pipeline\'s thread too far behind"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :goto_2
    new-instance v4, Ll15/g;

    if-eqz v6, :cond_9

    sget-object v0, Ll13/c1;->CH:Ll13/c1;

    goto :goto_3

    :cond_9
    sget-object v0, Ll13/c1;->CJ:Ll13/c1;

    :goto_3
    const/4 v1, 0x0

    invoke-direct {v4, v0, v1}, Ll15/g;-><init>(Ll15/h;Ljava/lang/String;)V

    invoke-direct {v7, v3, v4}, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;-><init>(Ljava/lang/Exception;Ll15/g;)V

    throw v7

    :cond_a
    const-wide/high16 v0, -0x8000000000000000L

    iput-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BJ:J

    invoke-virtual {v10, v9}, Lcom/anthropic/voice/internal/audio/aec/c;->F(Ljava/lang/Long;)Z

    iput-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BH:J

    if-nez v13, :cond_b

    sub-long v0, v3, v29

    cmp-long v0, v0, v5

    if-lez v0, :cond_c

    :cond_b
    const-wide/16 v0, 0x0

    iput-wide v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BC:J

    :cond_c
    const/16 v24, 0x0

    :cond_d
    add-long v5, v7, v27

    invoke-interface/range {v18 .. v18}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-static {v5, v6, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v7

    move-wide/from16 v20, v25

    :goto_4
    invoke-interface/range {v18 .. v18}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    sub-long v0, v7, v0

    const-wide/32 v5, 0xf4240

    div-long v22, v0, v5

    move-object/from16 v0, v24

    iput-object v0, v2, Ll13/bt;->CM:Ljava/lang/Long;

    move-wide/from16 v0, v25

    iput-wide v0, v2, Ll13/bt;->CF:J

    iput-wide v7, v2, Ll13/bt;->CG:J

    iput-wide v14, v2, Ll13/bt;->CH:J

    move-wide/from16 v0, v29

    iput-wide v0, v2, Ll13/bt;->CJ:J

    move-wide/from16 v0, v20

    iput-wide v0, v2, Ll13/bt;->CK:J

    iput v13, v2, Ll13/bt;->CN:I

    iput-wide v3, v2, Ll13/bt;->CL:J

    iput v12, v2, Ll13/bt;->CP:I

    const/4 v5, 0x2

    iput-byte v5, v2, Ll13/bt;->K0:B

    const-wide/16 v0, 0x0

    cmp-long v9, v22, v0

    if-lez v9, :cond_e

    new-instance v9, Lp99/h;

    invoke-interface/range {p1 .. p1}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-direct {v9, v0}, Lp99/h;-><init>(Lp58/k;)V

    iget-object v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BN:Lp92/k;

    invoke-virtual {v0}, Lp92/k;->H()Lg12/s;

    move-result-object v31

    new-instance v1, Lj10/hd;

    const/16 v0, 0xd

    const/4 v6, 0x0

    invoke-direct {v1, v0, v5, v6}, Lj10/hd;-><init>(BILp58/f;)V

    move-object/from16 v0, v31

    invoke-virtual {v9, v0, v1}, Lp99/h;->J(Lg12/s;Lp69/j;)V

    new-instance v0, Lj49/g0;

    const/16 v1, 0xb

    invoke-direct {v0, v1, v11, v6}, Lj49/g0;-><init>(BILp58/f;)V

    move-wide/from16 v5, v22

    invoke-static {v9, v5, v6, v0}, Lp99/k;->B(Lp99/h;JLp69/g;)V

    invoke-static {v9, v2}, Lp99/h;->F(Lp99/h;Lp58/f;)Ljava/lang/Object;

    move-result-object v9

    goto :goto_5

    :cond_e
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_5
    move-object/from16 v0, v19

    if-ne v9, v0, :cond_10

    :cond_f
    return-object v19

    :cond_10
    :goto_6
    :try_start_4
    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_11

    iget-object v0, v10, Lcom/anthropic/voice/internal/audio/aec/c;->BP:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface/range {v18 .. v18}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    :cond_11
    move-wide/from16 v20, v25

    goto/16 :goto_0

    :cond_12
    invoke-virtual/range {v17 .. v17}, Ll32/t;->F()Ll13/dn;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-nez v0, :cond_13

    invoke-virtual/range {v17 .. v17}, Ll32/t;->D()V

    return-object v16

    :cond_13
    :try_start_5
    invoke-virtual {v10, v0}, Lcom/anthropic/voice/internal/audio/aec/c;->L(Ll13/dn;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto/16 :goto_4

    :cond_14
    invoke-virtual/range {v17 .. v17}, Ll32/t;->D()V

    return-object v16

    :cond_15
    invoke-virtual/range {v17 .. v17}, Ll32/t;->D()V

    return-object v16

    :goto_7
    invoke-virtual/range {v17 .. v17}, Ll32/t;->D()V

    throw v0
.end method

.method public final K(IILl13/bv;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v8, Lp51/b2;->B:Lp51/b2;

    .line 2
    .line 3
    iget-object v4, p3, Ll13/bv;->CL:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object v9, Lp59/b;->CF:Lp59/b;

    .line 6
    .line 7
    iget-boolean v0, p3, Ll13/bv;->CN:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-wide v5, p3, Ll13/bv;->CH:J

    .line 12
    .line 13
    iget p2, p3, Ll13/bv;->CG:I

    .line 14
    .line 15
    iget p1, p3, Ll13/bv;->CF:I

    .line 16
    .line 17
    iget-object v3, p3, Ll13/bv;->CK:Ll13/dn;

    .line 18
    .line 19
    iget-object v7, p3, Ll13/bv;->CJ:Ll13/dn;

    .line 20
    .line 21
    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :catchall_0
    move-exception v4

    .line 26
    goto/16 :goto_3

    .line 27
    .line 28
    :cond_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    int-to-long v0, p2

    .line 32
    const-wide/16 v2, 0x3e8

    .line 33
    .line 34
    mul-long/2addr v0, v2

    .line 35
    iget v2, p0, Lcom/anthropic/voice/internal/audio/aec/c;->D:I

    .line 36
    .line 37
    int-to-long v2, v2

    .line 38
    div-long/2addr v0, v2

    .line 39
    const-wide/16 v2, 0xa

    .line 40
    .line 41
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    .line 46
    .line 47
    invoke-virtual {v0}, Ll32/t;->F()Ll13/dn;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    move-object v7, v3

    .line 52
    if-nez v3, :cond_1

    .line 53
    .line 54
    return-object v8

    .line 55
    :cond_1
    :goto_0
    :try_start_1
    invoke-interface {p3}, Lp58/f;->getContext()Lp58/k;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Lp90/b9;->BB(Lp58/k;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_9

    .line 64
    .line 65
    iput-object v7, p3, Ll13/bv;->CJ:Ll13/dn;

    .line 66
    .line 67
    iput-object v3, p3, Ll13/bv;->CK:Ll13/dn;

    .line 68
    .line 69
    iput p1, p3, Ll13/bv;->CF:I

    .line 70
    .line 71
    iput p2, p3, Ll13/bv;->CG:I

    .line 72
    .line 73
    iput-wide v5, p3, Ll13/bv;->CH:J

    .line 74
    .line 75
    const/4 v0, 0x1

    .line 76
    iput-boolean v0, p3, Ll13/bv;->CN:Z

    .line 77
    .line 78
    invoke-static {v5, v6, p3}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    if-ne v0, v9, :cond_2

    .line 83
    .line 84
    return-object v9

    .line 85
    :cond_2
    :goto_1
    :try_start_2
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    .line 86
    .line 87
    invoke-virtual {v0}, Ll32/t;->F()Ll13/dn;

    .line 88
    .line 89
    .line 90
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 91
    if-nez v4, :cond_4

    .line 92
    .line 93
    iget v4, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B1:F

    .line 94
    .line 95
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    .line 96
    .line 97
    invoke-virtual {v0}, Ll32/t;->F()Ll13/dn;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    if-nez v0, :cond_3

    .line 102
    .line 103
    :goto_2
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B8:Ll13/dn;

    .line 104
    .line 105
    :cond_3
    invoke-virtual {v0, v3}, Ll13/dn;->B39(Ll13/dn;)F

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    invoke-static {v4, v0}, Ljava/lang/Math;->max(FF)F

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iput v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B1:F

    .line 114
    .line 115
    return-object v8

    .line 116
    :cond_4
    :try_start_3
    iget-wide v0, v4, Ll13/dn;->BJ:J

    .line 117
    .line 118
    iget-wide v10, v7, Ll13/dn;->BJ:J

    .line 119
    .line 120
    cmp-long v0, v0, v10

    .line 121
    .line 122
    if-eqz v0, :cond_5

    .line 123
    .line 124
    iget-boolean v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BB:Z

    .line 125
    .line 126
    if-eqz v0, :cond_6

    .line 127
    .line 128
    :cond_5
    const/4 v0, 0x0

    .line 129
    iput-boolean v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BB:Z

    .line 130
    .line 131
    move-object v3, v4

    .line 132
    :cond_6
    iget-wide v0, v4, Ll13/dn;->BJ:J

    .line 133
    .line 134
    iget-wide v10, v7, Ll13/dn;->BJ:J

    .line 135
    .line 136
    cmp-long v0, v0, v10

    .line 137
    .line 138
    if-lez v0, :cond_7

    .line 139
    .line 140
    iget-object v10, p0, Lcom/anthropic/voice/internal/audio/aec/c;->Z:Lp93/cl;

    .line 141
    .line 142
    invoke-virtual {v4, v7}, Ll13/dn;->B39(Ll13/dn;)F

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    new-instance v1, Ljava/lang/Float;

    .line 147
    .line 148
    invoke-direct {v1, v0}, Ljava/lang/Float;-><init>(F)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v10, v1}, Lp93/cl;->C(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    :cond_7
    iget-wide v0, v4, Ll13/dn;->BJ:J

    .line 155
    .line 156
    iget-wide v10, v3, Ll13/dn;->BJ:J

    .line 157
    .line 158
    sub-long/2addr v0, v10

    .line 159
    int-to-long v10, p1

    .line 160
    cmp-long v0, v0, v10

    .line 161
    .line 162
    if-ltz v0, :cond_8

    .line 163
    .line 164
    iget v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B1:F

    .line 165
    .line 166
    invoke-virtual {v4, v3}, Ll13/dn;->B39(Ll13/dn;)F

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    iput v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B1:F
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 175
    .line 176
    move-object v3, v4

    .line 177
    :cond_8
    move-object v7, v4

    .line 178
    goto :goto_0

    .line 179
    :cond_9
    iget v4, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B1:F

    .line 180
    .line 181
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    .line 182
    .line 183
    invoke-virtual {v0}, Ll32/t;->F()Ll13/dn;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    if-nez v0, :cond_3

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :goto_3
    iget v5, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B1:F

    .line 191
    .line 192
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    .line 193
    .line 194
    invoke-virtual {v0}, Ll32/t;->F()Ll13/dn;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    if-nez v0, :cond_a

    .line 199
    .line 200
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B8:Ll13/dn;

    .line 201
    .line 202
    :cond_a
    invoke-virtual {v0, v3}, Ll13/dn;->B39(Ll13/dn;)F

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    invoke-static {v5, v0}, Ljava/lang/Math;->max(FF)F

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    iput v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B1:F

    .line 211
    .line 212
    throw v4
.end method

.method public final L(Ll13/dn;)V
    .locals 7

    iget-wide v3, p1, Ll13/dn;->M:J

    iget-wide v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BD:J

    cmp-long v0, v3, v0

    if-ltz v0, :cond_4

    iget-wide v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BF:J

    cmp-long v0, v0, v3

    if-lez v0, :cond_0

    const-wide/16 v0, 0x1

    add-long/2addr v3, v0

    goto :goto_0

    :cond_0
    const-wide v3, 0x7fffffffffffffffL

    :goto_0
    iput-wide v3, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BD:J

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BG:Lp52/s;

    invoke-virtual {v0}, Lp52/s;->B()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/util/AbstractList;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v4

    :cond_1
    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    invoke-interface {v4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ll13/bs;

    iget-wide v0, v0, Ll13/bs;->B:J

    iget-wide v5, p1, Ll13/dn;->M:J

    cmp-long v0, v0, v5

    if-nez v0, :cond_1

    :cond_2
    check-cast v3, Ll13/bs;

    if-eqz v3, :cond_3

    iget-wide v0, v3, Ll13/bs;->C:J

    iget-wide v2, v3, Ll13/bs;->B:J

    sub-long/2addr v0, v2

    goto :goto_1

    :cond_3
    iget-wide v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->N:J

    const-wide/32 v2, 0xf4240

    mul-long/2addr v0, v2

    :goto_1
    iget-wide v2, p1, Ll13/dn;->N:J

    iget-wide v4, p1, Ll13/dn;->M:J

    sub-long/2addr v2, v4

    cmp-long v0, v2, v0

    if-gez v0, :cond_4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/audio/aec/c;->D(Ljava/lang/Boolean;)V

    :cond_4
    return-void
.end method

.method public final M(JJ)V
    .locals 4

    new-instance v0, Lg91/b;

    const/16 v1, 0x1b

    invoke-direct {v0, p1, p2, v1}, Lg91/b;-><init>(JB)V

    iget-object p0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->BG:Lp52/s;

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Lp52/b7;->BG(Ljava/util/List;Lp69/g;Z)Z

    new-instance v0, Ll13/bs;

    invoke-direct {v0, p1, p2, p3, p4}, Ll13/bs;-><init>(JJ)V

    invoke-virtual {p0, v0}, Lp52/s;->addLast(Ljava/lang/Object;)V

    iget v0, p0, Lp52/s;->CH:I

    int-to-long v0, v0

    const-wide/16 v2, 0x4

    cmp-long v0, v0, v2

    if-lez v0, :cond_0

    invoke-virtual {p0}, Lp52/s;->removeFirst()Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public final N(IILl13/b8;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p3, Ll13/b8;->CG:Ljava/lang/Object;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    iget-boolean v1, p3, Ll13/b8;->CH:Z

    const/4 v4, 0x0

    if-eqz v1, :cond_0

    :try_start_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/voice/internal/audio/aec/NativeCaptureControl$RequestedEnd; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v3

    goto :goto_2

    :cond_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->V:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x1

    invoke-virtual {v0, v4, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_2

    iput v4, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B1:F

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->T:Lp93/d1;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v4, v1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B9:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    new-instance v1, Lk87/bj;

    const/16 v5, 0x11

    invoke-direct {v1, p0, v5}, Lk87/bj;-><init>(Ljava/lang/Object;B)V

    iget-object v0, v0, Ll32/t;->H:Ll19/qc;

    iput-object v1, v0, Ll19/qc;->Q:Lk87/bj;

    new-instance v0, Ll13/c0;

    invoke-direct {v0, p0, p1, p2}, Ll13/c0;-><init>(Lcom/anthropic/voice/internal/audio/aec/c;II)V

    iput-boolean v2, p3, Ll13/b8;->CH:Z

    invoke-static {v0, p3}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p3
    :try_end_1
    .catch Lcom/anthropic/voice/internal/audio/aec/NativeCaptureControl$RequestedEnd; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p3, v3, :cond_1

    return-object v3

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    iget-object v0, v0, Ll32/t;->H:Ll19/qc;

    iput-object v4, v0, Ll19/qc;->Q:Lk87/bj;

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->R:Lp93/d1;

    invoke-virtual {v0, v4}, Lp93/d1;->Q(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->T:Lp93/d1;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v4, v1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object p0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->V:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    goto :goto_1

    :catch_0
    :try_start_2
    invoke-interface {p3}, Lp58/f;->getContext()Lp58/k;

    move-result-object p3

    invoke-static {p3}, Lp90/b9;->X(Lp58/k;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :goto_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :goto_2
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    iget-object v0, v0, Ll32/t;->H:Ll19/qc;

    iput-object v4, v0, Ll19/qc;->Q:Lk87/bj;

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->R:Lp93/d1;

    invoke-virtual {v0, v4}, Lp93/d1;->Q(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->T:Lp93/d1;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v4, v1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object p0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->V:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    throw v3

    :cond_2
    new-instance v3, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "the capture is already being collected"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    new-instance v1, Ll15/g;

    sget-object v2, Ll13/c1;->CG:Ll13/c1;

    invoke-direct {v1, v2, v4}, Ll15/g;-><init>(Ll15/h;Ljava/lang/String;)V

    invoke-direct {v3, v0, v1}, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;-><init>(Ljava/lang/Exception;Ll15/g;)V

    throw v3
.end method

.method public final P()V
    .locals 3

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B7:Z

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->W:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    :try_start_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    invoke-virtual {v0}, Ll32/t;->D()V

    iget-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    invoke-virtual {v0}, Ll32/t;->F()Ll13/dn;

    move-result-object v0

    if-eqz v0, :cond_0

    iput-object v0, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B8:Ll13/dn;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    iget-object v2, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    iget-object v0, v2, Ll32/t;->B:Ll32/f;

    iget-object v1, v0, Ll32/f;->B:Lcom/anthropic/voiceclient/VoiceCapture;

    invoke-virtual {v1}, Lcom/anthropic/voiceclient/VoiceCapture;->close()V

    iget-object v0, v0, Ll32/f;->C:Ll32/d;

    if-eqz v0, :cond_1

    :goto_0
    iget-object v0, v0, Ll32/d;->B:Lcom/anthropic/voiceclient/VoiceCall;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/anthropic/voiceclient/VoiceCall;->BG(Lcom/anthropic/voiceclient/VoiceCapture;)V

    :cond_1
    iget-object v0, v2, Ll32/t;->D:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    return-void

    :catchall_0
    iget-object v2, p0, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    iget-object v0, v2, Ll32/t;->B:Ll32/f;

    iget-object v1, v0, Ll32/f;->B:Lcom/anthropic/voiceclient/VoiceCapture;

    invoke-virtual {v1}, Lcom/anthropic/voiceclient/VoiceCapture;->close()V

    iget-object v0, v0, Ll32/f;->C:Ll32/d;

    if-eqz v0, :cond_1

    goto :goto_0
.end method

.method public final Q(Lj83/qb;)Ljava/lang/Object;
    .locals 21

    .line 1
    sget-object v16, Lp51/b2;->B:Lp51/b2;

    .line 2
    .line 3
    move-object/from16 v11, p1

    .line 4
    .line 5
    iget-object v0, v11, Lj83/qb;->CG:Ljava/lang/Object;

    .line 6
    .line 7
    sget-object v18, Lp59/b;->CF:Lp59/b;

    .line 8
    .line 9
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-byte v0, v11, Lj83/qb;->CH:B

    .line 13
    .line 14
    move-object/from16 v9, p0

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    const/4 v14, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    if-eq v0, v5, :cond_1

    .line 21
    .line 22
    iget-object v10, v11, Lj83/qb;->CJ:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v10, Ll13/dn;

    .line 25
    .line 26
    goto/16 :goto_9

    .line 27
    .line 28
    :cond_0
    iget-object v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->T:Lp93/d1;

    .line 29
    .line 30
    new-instance v1, Lk61/ck;

    .line 31
    .line 32
    const/16 v2, 0x1d

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    invoke-direct {v1, v2, v3, v14}, Lk61/ck;-><init>(BILp58/f;)V

    .line 36
    .line 37
    .line 38
    iput-byte v5, v11, Lj83/qb;->CH:B

    .line 39
    .line 40
    invoke-static {v0, v1, v11}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    move-object/from16 v1, v18

    .line 45
    .line 46
    if-eq v0, v1, :cond_12

    .line 47
    .line 48
    :cond_1
    iget-object v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    .line 49
    .line 50
    invoke-virtual {v0}, Ll32/t;->F()Ll13/dn;

    .line 51
    .line 52
    .line 53
    move-result-object v12

    .line 54
    if-eqz v12, :cond_15

    .line 55
    .line 56
    :goto_0
    invoke-interface/range {p1 .. p1}, Lp58/f;->getContext()Lp58/k;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Lp90/b9;->BB(Lp58/k;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_15

    .line 65
    .line 66
    iget-object v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->B9:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 67
    .line 68
    invoke-virtual {v0, v14}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 69
    .line 70
    .line 71
    move-result v17

    .line 72
    iget-object v8, v9, Lcom/anthropic/voice/internal/audio/aec/c;->Q:Ll13/db;

    .line 73
    .line 74
    const/4 v5, 0x1

    .line 75
    const/4 v6, 0x0

    .line 76
    const-wide/16 v19, 0x0

    .line 77
    .line 78
    if-eqz v8, :cond_3

    .line 79
    .line 80
    iget-boolean v0, v8, Ll13/db;->CJ:Z

    .line 81
    .line 82
    if-nez v0, :cond_3

    .line 83
    .line 84
    :try_start_0
    iget-object v0, v8, Ll13/db;->CF:Ll32/p;

    .line 85
    .line 86
    iget-object v0, v0, Ll32/p;->CG:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, Lk07/fk;

    .line 89
    .line 90
    iget-object v3, v0, Lk07/fk;->CF:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v3, Ll37/h;

    .line 93
    .line 94
    iget-object v4, v3, Ll37/h;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 95
    .line 96
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 101
    .line 102
    .line 103
    :try_start_1
    iget-wide v0, v3, Ll37/h;->CG:J

    .line 104
    .line 105
    cmp-long v2, v0, v19

    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    if-eqz v2, :cond_2

    .line 109
    .line 110
    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceCapture;->W(J)I

    .line 111
    .line 112
    .line 113
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 114
    :cond_2
    :try_start_2
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 119
    .line 120
    .line 121
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    goto :goto_2

    .line 126
    :catchall_0
    move-exception v0

    .line 127
    goto :goto_1

    .line 128
    :catchall_1
    move-exception v0

    .line 129
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 134
    .line 135
    .line 136
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 137
    :catchall_2
    move-exception v0

    .line 138
    :goto_1
    iput-boolean v5, v8, Ll13/db;->CJ:Z

    .line 139
    .line 140
    invoke-static {v0}, Ll13/db;->B(Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    :cond_3
    :goto_2
    iget-object v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->C:Ll13/l;

    .line 144
    .line 145
    invoke-virtual {v0}, Ll13/l;->F()Ll13/cv;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    if-nez v17, :cond_4

    .line 150
    .line 151
    iget-boolean v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->BQ:Z

    .line 152
    .line 153
    if-nez v0, :cond_4

    .line 154
    .line 155
    iget-object v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->B9:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_4

    .line 162
    .line 163
    iget-object v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->R:Lp93/d1;

    .line 164
    .line 165
    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 170
    .line 171
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    const/4 v3, 0x0

    .line 176
    if-nez v0, :cond_5

    .line 177
    .line 178
    :cond_4
    const/4 v3, 0x1

    .line 179
    :cond_5
    move-object v13, v7

    .line 180
    if-eqz v3, :cond_6

    .line 181
    .line 182
    invoke-static {v7}, Lj77/fg;->C9(Ll13/cv;)Ll13/cv;

    .line 183
    .line 184
    .line 185
    move-result-object v13

    .line 186
    :cond_6
    iget-object v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->R:Lp93/d1;

    .line 187
    .line 188
    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 193
    .line 194
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-nez v0, :cond_7

    .line 199
    .line 200
    iget-object v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->B9:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 201
    .line 202
    invoke-virtual {v0, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 203
    .line 204
    .line 205
    :cond_7
    iget-object v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->B:Ll32/t;

    .line 206
    .line 207
    invoke-virtual {v0}, Ll32/t;->F()Ll13/dn;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    if-eqz v10, :cond_15

    .line 212
    .line 213
    iput-object v10, v9, Lcom/anthropic/voice/internal/audio/aec/c;->B8:Ll13/dn;

    .line 214
    .line 215
    move-object v1, v13

    .line 216
    if-eqz v3, :cond_8

    .line 217
    .line 218
    invoke-static {v13}, Lj77/fg;->CB(Ll13/cv;)Ll13/cv;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    :cond_8
    move-object v2, v10

    .line 223
    if-eqz v3, :cond_9

    .line 224
    .line 225
    const/4 v0, -0x8

    .line 226
    const-wide/16 v2, 0x0

    .line 227
    .line 228
    invoke-static {v10, v2, v3, v14, v0}, Ll13/dn;->B38(Ll13/dn;JLl35/bm;I)Ll13/dn;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    :cond_9
    new-instance v0, Lk51/kf;

    .line 233
    .line 234
    move-object v3, v9

    .line 235
    move-object v4, v10

    .line 236
    const/16 v5, 0xc

    .line 237
    .line 238
    invoke-direct/range {v0 .. v5}, Lk51/kf;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 239
    .line 240
    .line 241
    invoke-static {v9, v0}, Lj77/cc;->C9(Ljava/lang/Object;Lp69/b;)V

    .line 242
    .line 243
    .line 244
    iget-object v0, v9, Lcom/anthropic/voice/internal/audio/aec/c;->G:Lp69/g;

    .line 245
    .line 246
    invoke-interface {v0, v13}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    if-eqz v8, :cond_e

    .line 250
    .line 251
    if-eqz v6, :cond_e

    .line 252
    .line 253
    new-instance v4, Ll15/bd;

    .line 254
    .line 255
    iget v0, v7, Ll13/cv;->K:I

    .line 256
    .line 257
    iget v1, v7, Ll13/cv;->L:I

    .line 258
    .line 259
    invoke-direct {v4, v0, v1}, Ll15/bd;-><init>(II)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 263
    .line 264
    .line 265
    move-result v7

    .line 266
    iget-boolean v0, v8, Ll13/db;->CJ:Z

    .line 267
    .line 268
    if-nez v0, :cond_e

    .line 269
    .line 270
    :try_start_3
    iget-object v0, v8, Ll13/db;->CM:Ljava/lang/Integer;

    .line 271
    .line 272
    if-eqz v0, :cond_a

    .line 273
    .line 274
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    if-ne v7, v0, :cond_a

    .line 279
    .line 280
    iget-object v0, v8, Ll13/db;->CN:Ll15/bd;

    .line 281
    .line 282
    invoke-virtual {v4, v0}, Lg51/c;->equals(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 286
    if-nez v0, :cond_e

    .line 287
    .line 288
    goto :goto_3

    .line 289
    :catchall_3
    move-exception v0

    .line 290
    goto :goto_7

    .line 291
    :cond_a
    :goto_3
    :try_start_4
    iget-object v0, v8, Ll13/db;->CG:Lp69/g;

    .line 292
    .line 293
    invoke-interface {v0, v4}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    check-cast v3, Ljava/lang/Boolean;

    .line 298
    .line 299
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 300
    .line 301
    .line 302
    goto :goto_4

    .line 303
    :catchall_4
    move-exception v0

    .line 304
    :try_start_5
    new-instance v3, Lp51/l;

    .line 305
    .line 306
    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    .line 307
    .line 308
    .line 309
    :goto_4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 310
    .line 311
    instance-of v1, v3, Lp51/l;

    .line 312
    .line 313
    if-eqz v1, :cond_b

    .line 314
    .line 315
    move-object v3, v0

    .line 316
    :cond_b
    check-cast v3, Ljava/lang/Boolean;

    .line 317
    .line 318
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 319
    .line 320
    .line 321
    move-result v13

    .line 322
    iget-object v3, v8, Ll13/db;->CF:Ll32/p;

    .line 323
    .line 324
    iget-object v0, v8, Ll13/db;->CN:Ll15/bd;

    .line 325
    .line 326
    const/4 v15, 0x0

    .line 327
    if-eqz v0, :cond_c

    .line 328
    .line 329
    invoke-virtual {v0, v4}, Lg51/c;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-nez v0, :cond_c

    .line 334
    .line 335
    const/4 v15, 0x1

    .line 336
    :cond_c
    iget-object v0, v3, Ll32/p;->CG:Ljava/lang/Object;

    .line 337
    .line 338
    check-cast v0, Lk07/fk;

    .line 339
    .line 340
    iget-object v3, v0, Lk07/fk;->CF:Ljava/lang/Object;

    .line 341
    .line 342
    check-cast v3, Ll37/h;

    .line 343
    .line 344
    iget-object v5, v3, Ll37/h;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 345
    .line 346
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 351
    .line 352
    .line 353
    :try_start_6
    iget-wide v0, v3, Ll37/h;->CG:J

    .line 354
    .line 355
    cmp-long v2, v0, v19

    .line 356
    .line 357
    const/4 v3, 0x0

    .line 358
    if-eqz v2, :cond_d

    .line 359
    .line 360
    invoke-static {v13, v7, v0, v1, v15}, Lcom/anthropic/voiceclient/VoiceCapture;->S(IIJZ)Z

    .line 361
    .line 362
    .line 363
    move-result v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 364
    if-eqz v0, :cond_d

    .line 365
    .line 366
    const/4 v3, 0x1

    .line 367
    goto :goto_5

    .line 368
    :catchall_5
    move-exception v0

    .line 369
    goto :goto_6

    .line 370
    :cond_d
    :goto_5
    :try_start_7
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 375
    .line 376
    .line 377
    if-eqz v3, :cond_e

    .line 378
    .line 379
    iput-object v6, v8, Ll13/db;->CM:Ljava/lang/Integer;

    .line 380
    .line 381
    iput-object v4, v8, Ll13/db;->CN:Ll15/bd;

    .line 382
    .line 383
    goto :goto_8

    .line 384
    :catchall_6
    move-exception v0

    .line 385
    goto :goto_7

    .line 386
    :goto_6
    invoke-virtual {v5}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    .line 391
    .line 392
    .line 393
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 394
    :goto_7
    const/4 v1, 0x1

    .line 395
    iput-boolean v1, v8, Ll13/db;->CJ:Z

    .line 396
    .line 397
    invoke-static {v0}, Ll13/db;->B(Ljava/lang/Throwable;)V

    .line 398
    .line 399
    .line 400
    :cond_e
    :goto_8
    iget v0, v10, Ll13/dn;->BG:I

    .line 401
    .line 402
    if-nez v0, :cond_14

    .line 403
    .line 404
    iget-wide v5, v10, Ll13/dn;->T:J

    .line 405
    .line 406
    iget-wide v0, v12, Ll13/dn;->T:J

    .line 407
    .line 408
    sub-long/2addr v5, v0

    .line 409
    iget-object v0, v10, Ll13/dn;->B2:Ll35/bm;

    .line 410
    .line 411
    const-wide/16 v3, 0x0

    .line 412
    .line 413
    if-eqz v0, :cond_f

    .line 414
    .line 415
    iget-wide v3, v0, Ll35/bm;->D:J

    .line 416
    .line 417
    :cond_f
    iget-object v0, v12, Ll13/dn;->B2:Ll35/bm;

    .line 418
    .line 419
    const-wide/16 v1, 0x0

    .line 420
    .line 421
    if-eqz v0, :cond_10

    .line 422
    .line 423
    iget-wide v1, v0, Ll35/bm;->D:J

    .line 424
    .line 425
    :cond_10
    sub-long/2addr v3, v1

    .line 426
    sub-long/2addr v5, v3

    .line 427
    const-wide/16 v0, 0x50

    .line 428
    .line 429
    cmp-long v0, v5, v0

    .line 430
    .line 431
    if-ltz v0, :cond_11

    .line 432
    .line 433
    iget-wide v0, v10, Ll13/dn;->B6:J

    .line 434
    .line 435
    iget-wide v2, v12, Ll13/dn;->B6:J

    .line 436
    .line 437
    cmp-long v0, v0, v2

    .line 438
    .line 439
    if-nez v0, :cond_11

    .line 440
    .line 441
    new-instance v3, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;

    .line 442
    .line 443
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 444
    .line 445
    const-string v1, "native capture: frames are processed and no packet is encoded"

    .line 446
    .line 447
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    new-instance v1, Ll15/g;

    .line 451
    .line 452
    sget-object v2, Ll13/c1;->CL:Ll13/c1;

    .line 453
    .line 454
    invoke-direct {v1, v2, v14}, Ll15/g;-><init>(Ll15/h;Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    invoke-direct {v3, v0, v1}, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;-><init>(Ljava/lang/Exception;Ll15/g;)V

    .line 458
    .line 459
    .line 460
    throw v3

    .line 461
    :cond_11
    iput-object v10, v11, Lj83/qb;->CJ:Ljava/lang/Object;

    .line 462
    .line 463
    const/4 v0, 0x2

    .line 464
    iput-byte v0, v11, Lj83/qb;->CH:B

    .line 465
    .line 466
    const-wide/16 v0, 0x3e8

    .line 467
    .line 468
    invoke-static {v0, v1, v11}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    move-object/from16 v1, v18

    .line 473
    .line 474
    if-ne v0, v1, :cond_13

    .line 475
    .line 476
    :cond_12
    return-object v18

    .line 477
    :cond_13
    :goto_9
    move-object v12, v10

    .line 478
    goto/16 :goto_0

    .line 479
    .line 480
    :cond_14
    new-instance v3, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;

    .line 481
    .line 482
    new-instance v4, Ljava/lang/IllegalStateException;

    .line 483
    .line 484
    const-string v1, "native capture: libopus error "

    .line 485
    .line 486
    invoke-static {v1, v0}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    invoke-direct {v4, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    new-instance v0, Ll15/g;

    .line 494
    .line 495
    sget-object v1, Ll13/c1;->CK:Ll13/c1;

    .line 496
    .line 497
    invoke-direct {v0, v1, v14}, Ll15/g;-><init>(Ll15/h;Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    invoke-direct {v3, v4, v0}, Lcom/anthropic/voice/internal/audio/input/MicrophoneAudioException;-><init>(Ljava/lang/Exception;Ll15/g;)V

    .line 501
    .line 502
    .line 503
    throw v3

    .line 504
    :cond_15
    return-object v16
.end method
