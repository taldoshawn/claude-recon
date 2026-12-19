.class public final Lcom/anthropic/claude/design/draganddrop/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Lp90/b8;

.field public final C:Lm06/d;

.field public final D:Le32/dc;

.field public final F:Lp92/k;

.field public G:Lp90/cx;


# direct methods
.method public constructor <init>(Lp90/b8;Lm06/d;Le32/dc;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/design/draganddrop/c;->B:Lp90/b8;

    iput-object p2, p0, Lcom/anthropic/claude/design/draganddrop/c;->C:Lm06/d;

    iput-object p3, p0, Lcom/anthropic/claude/design/draganddrop/c;->D:Le32/dc;

    const v0, 0x7fffffff

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {v0, v1, v1, v2}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/design/draganddrop/c;->F:Lp92/k;

    return-void
.end method

.method public static F(Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;Lg59/m;)V
    .locals 4

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-static {}, Lg25/bv;->B()J

    move-result-wide v0

    sget-object v2, Lp80/m;->CK:Lp80/m;

    invoke-static {v0, v1, v2}, Lp80/j;->B6(JLp80/m;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v3, Lg59/b2;

    const-string v1, "limit_s"

    invoke-direct {v3, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "source"

    invoke-virtual {p0}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->H()Lg92/c;

    move-result-object p0

    invoke-static {v0, p0}, Lg04/b;->BF(Ljava/lang/String;Ljava/lang/Enum;)Lg59/b2;

    move-result-object v0

    const-string v1, "question"

    invoke-static {v1, p1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object p1

    filled-new-array {v3, v0, p1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    const-string v2, "ContentReceiver: provider did not answer in time"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final B(Lg92/c6;Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;Lf66/b;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v3, p3, Lf66/b;->CL:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-byte v1, p3, Lf66/b;->CH:B

    .line 7
    .line 8
    sget-object v8, Lg25/br;->CH:Lg25/br;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/anthropic/claude/design/draganddrop/c;->C:Lm06/d;

    .line 11
    .line 12
    sget-object v7, Lp59/b;->CF:Lp59/b;

    .line 13
    .line 14
    const/4 v9, 0x0

    .line 15
    const/16 v10, 0xe

    .line 16
    .line 17
    const/4 v11, 0x1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    if-eq v1, v11, :cond_0

    .line 21
    .line 22
    iget-object v6, p3, Lf66/b;->CK:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v6, Ljava/lang/String;

    .line 25
    .line 26
    iget-object p2, p3, Lf66/b;->CG:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p2, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;

    .line 29
    .line 30
    iget-object p1, p3, Lf66/b;->CJ:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p1, Lg92/c6;

    .line 33
    .line 34
    goto/16 :goto_1

    .line 35
    .line 36
    :cond_0
    iget-object p2, p3, Lf66/b;->CG:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p2, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;

    .line 39
    .line 40
    iget-object p1, p3, Lf66/b;->CJ:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lg92/c6;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p1}, Lg92/c6;->B39()Landroid/net/Uri;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iput-object p1, p3, Lf66/b;->CJ:Ljava/lang/Object;

    .line 50
    .line 51
    iput-object p2, p3, Lf66/b;->CG:Ljava/lang/Object;

    .line 52
    .line 53
    iput-byte v11, p3, Lf66/b;->CH:B

    .line 54
    .line 55
    new-instance v4, Lf92/gt;

    .line 56
    .line 57
    invoke-direct {v4, v0, v1, v10}, Lf92/gt;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 58
    .line 59
    .line 60
    new-instance v3, Lg00/c2;

    .line 61
    .line 62
    const/16 v2, 0x8

    .line 63
    .line 64
    invoke-direct {v3, v2}, Lg00/c2;-><init>(B)V

    .line 65
    .line 66
    .line 67
    new-instance v5, Ld38/d9;

    .line 68
    .line 69
    invoke-direct {v5, v0, p3, v10}, Ld38/d9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 70
    .line 71
    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-virtual/range {v0 .. v5}, Lm06/d;->Z(Landroid/net/Uri;Ljava/lang/Object;Lp69/b;Lp69/b;Ld38/d9;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    if-eq v3, v7, :cond_5

    .line 78
    .line 79
    :goto_0
    check-cast v3, Lg25/bs;

    .line 80
    .line 81
    instance-of v1, v3, Lg25/bq;

    .line 82
    .line 83
    if-eqz v1, :cond_d

    .line 84
    .line 85
    check-cast v3, Lg25/bq;

    .line 86
    .line 87
    invoke-virtual {v3}, Lg25/bq;->B38()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    check-cast v6, Ljava/lang/String;

    .line 92
    .line 93
    if-nez v6, :cond_2

    .line 94
    .line 95
    invoke-virtual {p2}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->B()Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    const/4 v6, 0x0

    .line 100
    if-eqz v1, :cond_2

    .line 101
    .line 102
    const-string v6, "vnd.android.document/directory"

    .line 103
    .line 104
    :cond_2
    invoke-virtual {p1}, Lg92/c6;->B38()Ljava/lang/CharSequence;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {p2}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->J()Ld69/ft;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    if-eqz v1, :cond_9

    .line 113
    .line 114
    invoke-virtual {v3}, Ld69/ft;->G()Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_9

    .line 119
    .line 120
    sget-object v1, Lg92/h;->B:Lh9/b7;

    .line 121
    .line 122
    if-eqz v6, :cond_3

    .line 123
    .line 124
    const-string v1, "image/"

    .line 125
    .line 126
    invoke-static {v6, v1, v11}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-eq v1, v11, :cond_9

    .line 131
    .line 132
    :cond_3
    if-eqz v6, :cond_4

    .line 133
    .line 134
    invoke-virtual {v3}, Ld69/ft;->D()Lp69/g;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-interface {v1, v6}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    check-cast v1, Ljava/lang/Boolean;

    .line 143
    .line 144
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-eqz v1, :cond_9

    .line 149
    .line 150
    :cond_4
    invoke-virtual {p1}, Lg92/c6;->B39()Landroid/net/Uri;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    iput-object p1, p3, Lf66/b;->CJ:Ljava/lang/Object;

    .line 155
    .line 156
    iput-object p2, p3, Lf66/b;->CG:Ljava/lang/Object;

    .line 157
    .line 158
    iput-object v6, p3, Lf66/b;->CK:Ljava/lang/Object;

    .line 159
    .line 160
    const/4 v2, 0x2

    .line 161
    iput-byte v2, p3, Lf66/b;->CH:B

    .line 162
    .line 163
    new-instance v5, Landroid/os/CancellationSignal;

    .line 164
    .line 165
    invoke-direct {v5}, Landroid/os/CancellationSignal;-><init>()V

    .line 166
    .line 167
    .line 168
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 169
    .line 170
    new-instance v3, Lf93/d;

    .line 171
    .line 172
    invoke-direct {v3, v5, v9, v10}, Lf93/d;-><init>(Ljava/lang/Object;ZB)V

    .line 173
    .line 174
    .line 175
    new-instance v4, Lg25/bt;

    .line 176
    .line 177
    invoke-direct {v4, v0, v1, v5, v9}, Lg25/bt;-><init>(Lm06/d;Landroid/net/Uri;Landroid/os/CancellationSignal;B)V

    .line 178
    .line 179
    .line 180
    new-instance v5, Ld38/d9;

    .line 181
    .line 182
    invoke-direct {v5, v0, p3, v10}, Ld38/d9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 183
    .line 184
    .line 185
    invoke-virtual/range {v0 .. v5}, Lm06/d;->Z(Landroid/net/Uri;Ljava/lang/Object;Lp69/b;Lp69/b;Ld38/d9;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    if-ne v3, v7, :cond_6

    .line 190
    .line 191
    :cond_5
    return-object v7

    .line 192
    :cond_6
    :goto_1
    check-cast v3, Lg25/bs;

    .line 193
    .line 194
    instance-of v0, v3, Lg25/bq;

    .line 195
    .line 196
    if-eqz v0, :cond_7

    .line 197
    .line 198
    check-cast v3, Lg25/bq;

    .line 199
    .line 200
    invoke-virtual {v3}, Lg25/bq;->B38()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    check-cast v0, Ljava/lang/Boolean;

    .line 205
    .line 206
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    goto :goto_2

    .line 211
    :cond_7
    invoke-static {v3, v8}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_8

    .line 216
    .line 217
    new-instance v0, Lg59/m;

    .line 218
    .line 219
    const-string v1, "file"

    .line 220
    .line 221
    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-static {p2, v0}, Lcom/anthropic/claude/design/draganddrop/c;->F(Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;Lg59/m;)V

    .line 225
    .line 226
    .line 227
    const/4 v0, 0x0

    .line 228
    :goto_2
    const/4 v1, 0x1

    .line 229
    if-eqz v0, :cond_9

    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_8
    invoke-static {}, Lo80/k;->X()V

    .line 233
    .line 234
    .line 235
    return-object v9

    .line 236
    :cond_9
    const/4 v1, 0x0

    .line 237
    :goto_3
    invoke-virtual {p1}, Lg92/c6;->B39()Landroid/net/Uri;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {p1}, Lg92/c6;->B38()Ljava/lang/CharSequence;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {p2}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->J()Ld69/ft;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    invoke-static {v0, v2, v6, v1, v3}, Lg92/c4;->B(Landroid/net/Uri;Ljava/lang/CharSequence;Ljava/lang/String;ZLd69/ft;)Lg92/ch;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    instance-of v1, v0, Lg92/cf;

    .line 254
    .line 255
    if-eqz v1, :cond_a

    .line 256
    .line 257
    check-cast v0, Lg92/cf;

    .line 258
    .line 259
    return-object v0

    .line 260
    :cond_a
    sget-object v1, Lg92/cc;->CH:Lg92/cc;

    .line 261
    .line 262
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v0

    .line 266
    if-eqz v0, :cond_c

    .line 267
    .line 268
    invoke-virtual {p1}, Lg92/c6;->B38()Ljava/lang/CharSequence;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {p2}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->J()Ld69/ft;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    if-eqz v0, :cond_b

    .line 277
    .line 278
    invoke-virtual {v1}, Ld69/ft;->G()Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    if-eqz v1, :cond_b

    .line 283
    .line 284
    new-instance v1, Lg92/cg;

    .line 285
    .line 286
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-direct {v1, v0}, Lg92/cg;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    return-object v1

    .line 294
    :cond_b
    sget-object v0, Lg92/cd;->CH:Lg92/cd;

    .line 295
    .line 296
    return-object v0

    .line 297
    :cond_c
    invoke-static {}, Lo80/k;->X()V

    .line 298
    .line 299
    .line 300
    return-object v9

    .line 301
    :cond_d
    invoke-static {v3, v8}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    if-eqz v0, :cond_f

    .line 306
    .line 307
    new-instance v0, Lg59/m;

    .line 308
    .line 309
    const-string v1, "type"

    .line 310
    .line 311
    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    invoke-static {p2, v0}, Lcom/anthropic/claude/design/draganddrop/c;->F(Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;Lg59/m;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {p1}, Lg92/c6;->B38()Ljava/lang/CharSequence;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    if-eqz v0, :cond_e

    .line 322
    .line 323
    invoke-virtual {p2}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->J()Ld69/ft;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    invoke-virtual {v0}, Ld69/ft;->G()Z

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    if-eqz v0, :cond_e

    .line 332
    .line 333
    new-instance v0, Lg92/cg;

    .line 334
    .line 335
    invoke-virtual {p1}, Lg92/c6;->B38()Ljava/lang/CharSequence;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-direct {v0, v1}, Lg92/cg;-><init>(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    return-object v0

    .line 347
    :cond_e
    sget-object v0, Lg92/c9;->CH:Lg92/c9;

    .line 348
    .line 349
    return-object v0

    .line 350
    :cond_f
    invoke-static {}, Lo80/k;->X()V

    .line 351
    .line 352
    .line 353
    return-object v9
.end method

.method public final C(Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;Ljava/util/List;)V
    .locals 12

    if-eqz p2, :cond_0

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_16

    :cond_0
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_16

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg92/cf;

    sget-object v9, Lg92/c7;->CH:Lg92/c7;

    invoke-static {v0, v9}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->G()Lf80/m;

    move-result-object v0

    invoke-virtual {v0}, Lf80/m;->D()Lp69/b;

    move-result-object v0

    check-cast v0, Lf44/pw;

    invoke-virtual {v0}, Lf44/pw;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v7, p0, Lcom/anthropic/claude/design/draganddrop/c;->D:Le32/dc;

    if-nez v0, :cond_2

    sget-object v0, Lg92/c4;->C:Lk42/g;

    invoke-virtual {v7, v0}, Le32/dc;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_2
    invoke-virtual {p1}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->G()Lf80/m;

    move-result-object v0

    invoke-virtual {v0}, Lf80/m;->L()Lp69/b;

    move-result-object v0

    check-cast v0, Lf44/pw;

    invoke-virtual {v0}, Lf44/pw;->invoke()Ljava/lang/Object;

    move-result-object v0

    const/4 v10, 0x0

    if-eqz v0, :cond_3

    const/4 v10, 0x1

    :cond_3
    invoke-virtual {p1}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->G()Lf80/m;

    move-result-object v0

    invoke-virtual {v0}, Lf80/m;->M()Lp69/b;

    move-result-object v0

    check-cast v0, Lg90/n;

    invoke-virtual {v0}, Lg90/n;->invoke()Ljava/lang/Object;

    move-result-object v0

    const/4 v8, 0x0

    if-eqz v0, :cond_4

    const/4 v8, 0x1

    :cond_4
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v11

    const/4 v4, 0x0

    const/4 p2, 0x0

    :cond_5
    :goto_0
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg92/cf;

    invoke-static {v3, v9}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    sget-object v0, Lg92/c9;->CH:Lg92/c9;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 p2, 0x1

    goto :goto_0

    :cond_6
    sget-object v0, Lg92/cd;->CH:Lg92/cd;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    instance-of v0, v3, Lg92/cg;

    if-eqz v0, :cond_8

    check-cast v3, Lg92/cg;

    invoke-virtual {v3}, Lg92/cg;->getText()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_7

    if-eqz v8, :cond_7

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_7
    const/4 v4, 0x1

    goto :goto_0

    :cond_8
    instance-of v0, v3, Lg92/cb;

    if-eqz v0, :cond_a

    check-cast v3, Lg92/cb;

    if-eqz v10, :cond_9

    invoke-virtual {v3}, Lg92/cb;->B38()Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_9
    invoke-virtual {v3}, Lg92/cb;->getText()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_7

    if-eqz v8, :cond_7

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_a
    instance-of v0, v3, Lg92/c8;

    if-eqz v0, :cond_c

    if-eqz v10, :cond_b

    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_b
    check-cast v3, Lg92/c8;

    invoke-virtual {v3}, Lg92/c8;->getText()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_7

    if-eqz v8, :cond_7

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_c
    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_d
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    if-lez v0, :cond_e

    invoke-virtual {p1}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->F()Lp69/g;

    move-result-object v0

    if-eqz v0, :cond_e

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_e
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v8, :cond_10

    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    add-int/lit8 v3, v3, 0x1

    check-cast v6, Lg92/c8;

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "source"

    invoke-virtual {p1}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->H()Lg92/c;

    move-result-object v1

    invoke-static {v0, v1}, Lg04/b;->BF(Ljava/lang/String;Ljava/lang/Enum;)Lg59/b2;

    move-result-object v9

    invoke-virtual {v6}, Lg92/c8;->getText()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_f

    const/4 v1, 0x1

    :cond_f
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "has_text"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v9, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    const-string v2, "ContentReceiver took a file"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    goto :goto_1

    :cond_10
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_14

    :cond_11
    invoke-virtual {p1}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->D()Lp69/k;

    move-result-object v8

    if-eqz v8, :cond_14

    new-instance v6, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v5, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v3, 0x0

    :goto_2
    if-ge v3, v9, :cond_12

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v3, v3, 0x1

    check-cast v0, Landroid/net/Uri;

    invoke-static {v0}, Lf07/bv;->C9(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lg25/v;

    invoke-direct {v1, v0}, Lg25/v;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_12
    new-instance v5, Ljava/util/ArrayList;

    invoke-static {p0, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v3, 0x0

    :goto_3
    if-ge v3, v9, :cond_13

    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v3, v3, 0x1

    check-cast v0, Lg92/c8;

    invoke-virtual {v0}, Lg92/c8;->B38()Landroid/net/Uri;

    move-result-object v0

    invoke-static {v0}, Lf07/bv;->C9(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lg25/v;

    invoke-direct {v1, v0}, Lg25/v;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_13
    invoke-virtual {p1}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->H()Lg92/c;

    move-result-object p1

    invoke-interface {v8, v6, v5, p1}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_14
    if-eqz p2, :cond_15

    sget-object v0, Lg92/c4;->B:Lk42/g;

    invoke-virtual {v7, v0}, Le32/dc;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_15
    if-eqz v4, :cond_16

    sget-object v0, Lg92/c4;->C:Lk42/g;

    invoke-virtual {v7, v0}, Le32/dc;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_16
    return-void
.end method

.method public final D(Ld71/kb;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p1

    iget-object v5, v1, Ld71/kb;->JX:Ljava/lang/Object;

    iget-byte v4, v1, Ld71/kb;->CJ:B

    const-string v14, "Log"

    const-string v15, "ContentReceiver: screen left with received items not handed over"

    const-string v17, "items"

    move-object/from16 v2, p0

    iget-object v12, v2, Lcom/anthropic/claude/design/draganddrop/c;->F:Lp92/k;

    sget-object v13, Lp59/b;->CF:Lp59/b;

    if-eqz v4, :cond_1

    iget v3, v1, Ld71/kb;->CG:I

    const/4 v0, 0x1

    if-eq v4, v0, :cond_0

    iget-object v6, v1, Ld71/kb;->CP:Ljava/lang/Object;

    check-cast v6, Ljava/util/Collection;

    check-cast v6, Ljava/util/Collection;

    iget-object v9, v1, Ld71/kb;->K0:Ljava/lang/Object;

    check-cast v9, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;

    iget-object v10, v1, Ld71/kb;->CN:Ljava/lang/Object;

    check-cast v10, Lcom/anthropic/claude/design/draganddrop/c;

    iget-object v8, v1, Ld71/kb;->CM:Ljava/lang/Object;

    check-cast v8, Ljava/util/Iterator;

    iget-object v11, v1, Ld71/kb;->CL:Ljava/lang/Object;

    check-cast v11, Ljava/util/Collection;

    check-cast v11, Ljava/util/Collection;

    iget-object v7, v1, Ld71/kb;->CH:Ljava/lang/Object;

    check-cast v7, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;

    iget-object v4, v1, Ld71/kb;->CK:Ljava/lang/Object;

    check-cast v4, Lp92/q;

    :try_start_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3

    :catchall_0
    move-exception v16

    goto/16 :goto_7

    :cond_0
    iget-object v4, v1, Ld71/kb;->CK:Ljava/lang/Object;

    check-cast v4, Lp92/q;

    :try_start_1
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :cond_1
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_2
    new-instance v4, Lp92/b;

    invoke-direct {v4, v12}, Lp92/b;-><init>(Lp92/k;)V

    :goto_0
    iput-object v4, v1, Ld71/kb;->CK:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-object v0, v1, Ld71/kb;->CH:Ljava/lang/Object;

    iput-object v0, v1, Ld71/kb;->CL:Ljava/lang/Object;

    iput-object v0, v1, Ld71/kb;->CM:Ljava/lang/Object;

    iput-object v0, v1, Ld71/kb;->CN:Ljava/lang/Object;

    iput-object v0, v1, Ld71/kb;->K0:Ljava/lang/Object;

    iput-object v0, v1, Ld71/kb;->CP:Ljava/lang/Object;

    iput v0, v1, Ld71/kb;->CG:I

    const/4 v0, 0x1

    iput-byte v0, v1, Ld71/kb;->CJ:B

    check-cast v4, Lp92/b;

    invoke-virtual {v4, v1}, Lp92/b;->B(Lp58/f;)Ljava/lang/Object;

    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    const/4 v3, 0x0

    if-eq v5, v13, :cond_2

    :goto_1
    :try_start_3
    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    check-cast v4, Lp92/b;

    invoke-virtual {v4}, Lp92/b;->D()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;

    invoke-virtual {v7}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->C()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-virtual {v7}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->C()Ljava/util/List;

    move-result-object v5

    new-instance v6, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v5, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v5, Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    move-object v9, v7

    move-object v10, v2

    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lg92/c3;

    invoke-static/range {v16 .. v16}, Lg86/d2;->Q(Lg92/c3;)I

    move-result v0

    const/4 v5, -0x1

    if-eq v0, v5, :cond_5

    move-object v11, v6

    if-eqz v0, :cond_4

    check-cast v16, Lg92/c1;

    invoke-virtual/range {v16 .. v16}, Lg92/c1;->B()Lg92/c6;

    move-result-object v16

    iput-object v4, v1, Ld71/kb;->CK:Ljava/lang/Object;

    iput-object v7, v1, Ld71/kb;->CH:Ljava/lang/Object;

    move-object v0, v6

    check-cast v0, Ljava/util/Collection;

    iput-object v0, v1, Ld71/kb;->CL:Ljava/lang/Object;

    iput-object v8, v1, Ld71/kb;->CM:Ljava/lang/Object;

    iput-object v10, v1, Ld71/kb;->CN:Ljava/lang/Object;

    iput-object v9, v1, Ld71/kb;->K0:Ljava/lang/Object;

    move-object v0, v6

    check-cast v0, Ljava/util/Collection;

    iput-object v0, v1, Ld71/kb;->CP:Ljava/lang/Object;

    iput v3, v1, Ld71/kb;->CG:I

    const/4 v0, 0x2

    iput-byte v0, v1, Ld71/kb;->CJ:B

    new-instance v0, Lf66/b;

    const/16 v5, 0xd

    invoke-direct {v0, v2, v1, v5}, Lf66/b;-><init>(Ljava/lang/Object;Lp58/f;B)V

    move-object/from16 v5, v16

    invoke-virtual {v2, v5, v7, v0}, Lcom/anthropic/claude/design/draganddrop/c;->B(Lg92/c6;Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;Lf66/b;)Ljava/lang/Object;

    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-ne v5, v13, :cond_3

    :cond_2
    return-object v13

    :cond_3
    :goto_3
    :try_start_4
    check-cast v5, Lg92/cf;

    goto :goto_4

    :cond_4
    check-cast v16, Lg92/c2;

    invoke-virtual/range {v16 .. v16}, Lg92/c2;->B()Lg92/cf;

    move-result-object v5

    :goto_4
    invoke-interface {v6, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object v6, v11

    goto :goto_2

    :cond_5
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_6
    check-cast v6, Ljava/util/List;

    invoke-virtual {v10, v9, v6}, Lcom/anthropic/claude/design/draganddrop/c;->C(Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;Ljava/util/List;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto/16 :goto_0

    :cond_7
    :goto_5
    invoke-virtual {v12}, Lp92/k;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->C()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/2addr v3, v0

    goto :goto_5

    :cond_8
    if-lez v3, :cond_9

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v3}, Ljava/lang/Integer;-><init>(I)V

    new-instance v1, Lg59/b2;

    move-object/from16 v2, v17

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lg59/b2;

    move-result-object v0

    invoke-static {v15, v0, v14}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    :cond_9
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :goto_6
    const/4 v3, 0x0

    goto :goto_7

    :catchall_1
    move-exception v16

    goto :goto_6

    :goto_7
    invoke-virtual {v12}, Lp92/k;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Lcom/anthropic/claude/design/draganddrop/ReceivedContentLookup$Clip;->C()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/2addr v3, v0

    goto :goto_7

    :cond_a
    if-lez v3, :cond_b

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v3}, Ljava/lang/Integer;-><init>(I)V

    new-instance v1, Lg59/b2;

    move-object/from16 v2, v17

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lg59/b2;

    move-result-object v0

    invoke-static {v15, v0, v14}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    :cond_b
    throw v16
.end method
