.class public final Lcom/anthropic/claude/app/onboarding/c;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Lp92/p;

.field public CK:Lc72/bf;

.field public CL:Ld51/d;

.field public CM:Ljava/lang/String;

.field public CN:Ld27/g;

.field public CP:Ld27/g;

.field public JX:I

.field public JZ:B

.field public final synthetic K0:Lcom/anthropic/claude/app/onboarding/f;

.field public final synthetic K1:Lcom/anthropic/claude/app/onboarding/OnboardingPage;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/app/onboarding/f;Lcom/anthropic/claude/app/onboarding/OnboardingPage;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/onboarding/c;->K0:Lcom/anthropic/claude/app/onboarding/f;

    iput-object p2, p0, Lcom/anthropic/claude/app/onboarding/c;->K1:Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v9, p0, Lcom/anthropic/claude/app/onboarding/c;->K1:Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    .line 2
    .line 3
    iget-object v10, p0, Lcom/anthropic/claude/app/onboarding/c;->K0:Lcom/anthropic/claude/app/onboarding/f;

    .line 4
    .line 5
    iget-object v2, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lp90/b8;

    .line 8
    .line 9
    sget-object v12, Lp59/b;->CF:Lp59/b;

    .line 10
    .line 11
    iget-byte v0, p0, Lcom/anthropic/claude/app/onboarding/c;->JZ:B

    .line 12
    .line 13
    const/4 v13, 0x0

    .line 14
    packed-switch v0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    iget-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 18
    .line 19
    :try_start_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto/16 :goto_c

    .line 23
    .line 24
    :catchall_0
    move-exception v4

    .line 25
    goto/16 :goto_e

    .line 26
    .line 27
    :pswitch_0
    iget v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 28
    .line 29
    iget-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 30
    .line 31
    :try_start_1
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 32
    .line 33
    .line 34
    goto/16 :goto_b

    .line 35
    .line 36
    :catchall_1
    move-exception v4

    .line 37
    goto/16 :goto_e

    .line 38
    .line 39
    :pswitch_1
    iget v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 40
    .line 41
    iget-object v6, p0, Lcom/anthropic/claude/app/onboarding/c;->CM:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 44
    .line 45
    :try_start_2
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 46
    .line 47
    .line 48
    goto/16 :goto_a

    .line 49
    .line 50
    :catchall_2
    move-exception v4

    .line 51
    goto/16 :goto_e

    .line 52
    .line 53
    :pswitch_2
    iget v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 54
    .line 55
    iget-object v8, p0, Lcom/anthropic/claude/app/onboarding/c;->CP:Ld27/g;

    .line 56
    .line 57
    iget-object v7, p0, Lcom/anthropic/claude/app/onboarding/c;->CN:Ld27/g;

    .line 58
    .line 59
    iget-object v6, p0, Lcom/anthropic/claude/app/onboarding/c;->CM:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v4, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 62
    .line 63
    iget-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 64
    .line 65
    :try_start_3
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 66
    .line 67
    .line 68
    goto/16 :goto_9

    .line 69
    .line 70
    :catchall_3
    move-exception v4

    .line 71
    goto/16 :goto_e

    .line 72
    .line 73
    :pswitch_3
    iget v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 74
    .line 75
    iget-object v7, p0, Lcom/anthropic/claude/app/onboarding/c;->CN:Ld27/g;

    .line 76
    .line 77
    iget-object v6, p0, Lcom/anthropic/claude/app/onboarding/c;->CM:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v4, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 80
    .line 81
    iget-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 82
    .line 83
    :try_start_4
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 84
    .line 85
    .line 86
    goto/16 :goto_8

    .line 87
    .line 88
    :catchall_4
    move-exception v4

    .line 89
    goto/16 :goto_e

    .line 90
    .line 91
    :pswitch_4
    iget v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 92
    .line 93
    iget-object v0, p0, Lcom/anthropic/claude/app/onboarding/c;->CN:Ld27/g;

    .line 94
    .line 95
    check-cast v0, Lc78/g9;

    .line 96
    .line 97
    iget-object v6, p0, Lcom/anthropic/claude/app/onboarding/c;->CM:Ljava/lang/String;

    .line 98
    .line 99
    iget-object v4, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 100
    .line 101
    iget-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 102
    .line 103
    :try_start_5
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 104
    .line 105
    .line 106
    goto/16 :goto_7

    .line 107
    .line 108
    :catchall_5
    move-exception v4

    .line 109
    goto/16 :goto_e

    .line 110
    .line 111
    :pswitch_5
    iget v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 112
    .line 113
    iget-object v6, p0, Lcom/anthropic/claude/app/onboarding/c;->CL:Ld51/d;

    .line 114
    .line 115
    iget-object v4, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 116
    .line 117
    iget-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 118
    .line 119
    :try_start_6
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 120
    .line 121
    .line 122
    goto/16 :goto_6

    .line 123
    .line 124
    :pswitch_6
    iget-object v4, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 125
    .line 126
    iget-object v11, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 127
    .line 128
    move-object v3, v11

    .line 129
    :try_start_7
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_0
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 130
    .line 131
    .line 132
    goto/16 :goto_3

    .line 133
    .line 134
    :catch_0
    move-exception v0

    .line 135
    goto/16 :goto_d

    .line 136
    .line 137
    :pswitch_7
    iget-object v11, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 138
    .line 139
    :try_start_8
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :catchall_6
    move-exception v3

    .line 144
    goto :goto_2

    .line 145
    :pswitch_8
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-static {}, Li3/b;->J()Lp92/k;

    .line 149
    .line 150
    .line 151
    move-result-object v11

    .line 152
    iget-boolean v0, v10, Lcom/anthropic/claude/app/onboarding/f;->LP:Z

    .line 153
    .line 154
    if-eqz v0, :cond_4

    .line 155
    .line 156
    :try_start_9
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    .line 157
    .line 158
    invoke-static {v9, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_0

    .line 163
    .line 164
    iput-object v13, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 165
    .line 166
    iput-object v11, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 167
    .line 168
    const/4 v0, 0x1

    .line 169
    iput-byte v0, p0, Lcom/anthropic/claude/app/onboarding/c;->JZ:B

    .line 170
    .line 171
    new-instance v0, Lc67/bp;

    .line 172
    .line 173
    const/16 v1, 0xb

    .line 174
    .line 175
    invoke-direct {v0, v10, p0, v1}, Lc67/bp;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v10, v11, v0}, Lcom/anthropic/claude/app/onboarding/f;->PM(Lp92/k;Lc67/bp;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 182
    if-eq p1, v12, :cond_22

    .line 183
    .line 184
    :goto_0
    :try_start_a
    check-cast p1, Ljava/lang/Boolean;

    .line 185
    .line 186
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 187
    .line 188
    .line 189
    move-result v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 190
    const/4 v3, 0x0

    .line 191
    if-eqz v0, :cond_1

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :catchall_7
    move-exception v3

    .line 195
    goto :goto_2

    .line 196
    :cond_0
    :goto_1
    const/4 v3, 0x1

    .line 197
    :cond_1
    invoke-interface {v11}, Lp92/p;->L()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    check-cast v0, Lk42/t;

    .line 206
    .line 207
    if-eqz v0, :cond_2

    .line 208
    .line 209
    invoke-virtual {v10, v9, v0}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    .line 210
    .line 211
    .line 212
    :cond_2
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    return-object v0

    .line 217
    :goto_2
    invoke-interface {v11}, Lp92/p;->L()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    check-cast v0, Lk42/t;

    .line 226
    .line 227
    if-eqz v0, :cond_3

    .line 228
    .line 229
    invoke-virtual {v10, v9, v0}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    .line 230
    .line 231
    .line 232
    :cond_3
    throw v3

    .line 233
    :cond_4
    iget-object v0, v10, Lcom/anthropic/claude/app/onboarding/f;->K0:Lc72/bb;

    .line 234
    .line 235
    sget-object v1, Lc72/h;->JZ:Lc72/h;

    .line 236
    .line 237
    const/4 v3, 0x0

    .line 238
    const/4 v4, 0x0

    .line 239
    const/4 v5, 0x0

    .line 240
    const/4 v6, 0x0

    .line 241
    const/4 v7, 0x0

    .line 242
    const/16 v8, 0x1fc

    .line 243
    .line 244
    invoke-static/range {v0 .. v8}, Lc72/bb;->K(Lc72/bb;Lc72/h;Lp90/b8;Ljava/lang/String;Lc72/s;Lp80/z;Lp80/t;Lp69/b;I)Lc72/bf;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    move-object v3, v11

    .line 249
    :try_start_b
    iget-object v5, v10, Lcom/anthropic/claude/app/onboarding/f;->LQ:Ld51/h;

    .line 250
    .line 251
    if-eqz v5, :cond_5

    .line 252
    .line 253
    iput-object v13, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 254
    .line 255
    iput-object v11, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 256
    .line 257
    iput-object v4, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 258
    .line 259
    const/4 v0, 0x2

    .line 260
    iput-byte v0, p0, Lcom/anthropic/claude/app/onboarding/c;->JZ:B

    .line 261
    .line 262
    new-instance v0, Ld51/g;

    .line 263
    .line 264
    invoke-direct {v0, v5, p0, v13}, Ld51/g;-><init>(Ld51/h;Lp58/f;B)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v5, v0}, Ld51/h;->B(Ld51/g;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p1
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_1
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_2
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 271
    if-eq p1, v12, :cond_22

    .line 272
    .line 273
    :goto_3
    move-object v6, p1

    .line 274
    :try_start_c
    check-cast v6, Ld51/d;
    :try_end_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_0
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_2
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 275
    .line 276
    goto :goto_4

    .line 277
    :catchall_8
    move-exception v4

    .line 278
    goto/16 :goto_e

    .line 279
    .line 280
    :catch_1
    move-exception v0

    .line 281
    goto/16 :goto_d

    .line 282
    .line 283
    :cond_5
    :goto_4
    if-nez v6, :cond_8

    .line 284
    .line 285
    :try_start_d
    invoke-virtual {v4}, Lc72/bf;->F()Z

    .line 286
    .line 287
    .line 288
    invoke-virtual {v10}, Lcom/anthropic/claude/app/onboarding/f;->PF()V

    .line 289
    .line 290
    .line 291
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 292
    .line 293
    invoke-interface {v11}, Lp92/p;->L()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    check-cast v3, Lk42/t;

    .line 302
    .line 303
    if-eqz v3, :cond_7

    .line 304
    .line 305
    if-nez v9, :cond_6

    .line 306
    .line 307
    new-instance v9, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    .line 308
    .line 309
    invoke-direct {v9, v13}, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;-><init>(Z)V

    .line 310
    .line 311
    .line 312
    :cond_6
    invoke-virtual {v10, v9, v3}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    .line 313
    .line 314
    .line 315
    :cond_7
    return-object v4

    .line 316
    :cond_8
    :try_start_e
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;

    .line 317
    .line 318
    invoke-static {v9, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    if-eqz v0, :cond_9

    .line 323
    .line 324
    invoke-virtual {v10}, Lcom/anthropic/claude/app/onboarding/f;->PB()Z

    .line 325
    .line 326
    .line 327
    move-result v5

    .line 328
    goto :goto_5

    .line 329
    :cond_9
    invoke-virtual {v10}, Lcom/anthropic/claude/app/onboarding/f;->PH()Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    if-nez v0, :cond_a

    .line 334
    .line 335
    iget-boolean v0, v10, Lcom/anthropic/claude/app/onboarding/f;->KK:Z

    .line 336
    .line 337
    const/4 v5, 0x1

    .line 338
    if-eqz v0, :cond_b

    .line 339
    .line 340
    :cond_a
    const/4 v5, 0x0

    .line 341
    :cond_b
    :goto_5
    if-eqz v5, :cond_e

    .line 342
    .line 343
    iput-object v13, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 344
    .line 345
    iput-object v11, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 346
    .line 347
    iput-object v4, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 348
    .line 349
    iput-object v6, p0, Lcom/anthropic/claude/app/onboarding/c;->CL:Ld51/d;

    .line 350
    .line 351
    iput v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 352
    .line 353
    const/4 v0, 0x3

    .line 354
    iput-byte v0, p0, Lcom/anthropic/claude/app/onboarding/c;->JZ:B

    .line 355
    .line 356
    new-instance v0, Ld38/gr;

    .line 357
    .line 358
    const/4 v1, 0x1

    .line 359
    invoke-direct {v0, v10, p0, v1}, Ld38/gr;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v10, v11, v0}, Lcom/anthropic/claude/app/onboarding/f;->PS(Lp92/p;Ld38/gr;)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object p1

    .line 366
    if-eq p1, v12, :cond_22

    .line 367
    .line 368
    :goto_6
    check-cast p1, Ld27/g;

    .line 369
    .line 370
    instance-of v0, p1, Ld27/d;

    .line 371
    .line 372
    if-eqz v0, :cond_e

    .line 373
    .line 374
    new-instance v0, Lc72/bv;

    .line 375
    .line 376
    check-cast p1, Ld27/d;

    .line 377
    .line 378
    invoke-direct {v0, p1}, Lc72/bv;-><init>(Ld27/d;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v4, v0}, Lc72/bf;->C(Lc72/c2;)V

    .line 382
    .line 383
    .line 384
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 385
    .line 386
    invoke-interface {v3}, Lp92/p;->L()Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object v3

    .line 394
    check-cast v3, Lk42/t;

    .line 395
    .line 396
    if-eqz v3, :cond_d

    .line 397
    .line 398
    if-nez v9, :cond_c

    .line 399
    .line 400
    new-instance v9, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    .line 401
    .line 402
    invoke-direct {v9, v13}, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;-><init>(Z)V

    .line 403
    .line 404
    .line 405
    :cond_c
    invoke-virtual {v10, v9, v3}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    .line 406
    .line 407
    .line 408
    :cond_d
    return-object v4

    .line 409
    :cond_e
    :try_start_f
    iget-object v6, v6, Ld51/d;->B:Ljava/lang/String;

    .line 410
    .line 411
    if-eqz v6, :cond_f

    .line 412
    .line 413
    invoke-static {v6}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    if-eqz v0, :cond_10

    .line 418
    .line 419
    :cond_f
    const/4 v6, 0x0

    .line 420
    :cond_10
    new-instance v8, Lc78/g9;

    .line 421
    .line 422
    const/4 v0, 0x5

    .line 423
    invoke-direct {v8, v13, v6, v13, v0}, Lc78/g9;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;I)V

    .line 424
    .line 425
    .line 426
    new-instance v0, Lc78/g9;

    .line 427
    .line 428
    const/4 v1, 0x7

    .line 429
    invoke-direct {v0, v13, v13, v13, v1}, Lc78/g9;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;I)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v8, v0}, Lg51/c;->equals(Ljava/lang/Object;)Z

    .line 433
    .line 434
    .line 435
    move-result v0

    .line 436
    if-eqz v0, :cond_11

    .line 437
    .line 438
    const/4 v8, 0x0

    .line 439
    :cond_11
    const/4 v7, 0x0

    .line 440
    if-eqz v8, :cond_12

    .line 441
    .line 442
    const-string v0, "onboarding account PUT"

    .line 443
    .line 444
    new-instance v7, Lg59/m;

    .line 445
    .line 446
    invoke-direct {v7, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    new-instance v11, Ld51/b3;

    .line 450
    .line 451
    invoke-direct {v11, v10, v8, v13}, Ld51/b3;-><init>(Lcom/anthropic/claude/app/onboarding/f;Lc78/g9;B)V

    .line 452
    .line 453
    .line 454
    iput-object v13, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 455
    .line 456
    iput-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 457
    .line 458
    iput-object v4, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 459
    .line 460
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CL:Ld51/d;

    .line 461
    .line 462
    iput-object v6, p0, Lcom/anthropic/claude/app/onboarding/c;->CM:Ljava/lang/String;

    .line 463
    .line 464
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CN:Ld27/g;

    .line 465
    .line 466
    iput v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 467
    .line 468
    const/4 v0, 0x4

    .line 469
    iput-byte v0, p0, Lcom/anthropic/claude/app/onboarding/c;->JZ:B

    .line 470
    .line 471
    invoke-static {v7, v11, p0}, Li45/c;->BH(Lg59/m;Lp69/g;Lp58/f;)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object p1

    .line 475
    if-eq p1, v12, :cond_22

    .line 476
    .line 477
    :goto_7
    move-object v7, p1

    .line 478
    check-cast v7, Ld27/g;

    .line 479
    .line 480
    :cond_12
    instance-of v0, v7, Ld27/d;

    .line 481
    .line 482
    nop

    .line 483
    if-eqz v0, :cond_15

    .line 484
    .line 485
    new-instance v0, Lc72/bv;

    .line 486
    .line 487
    move-object v1, v7

    .line 488
    check-cast v1, Ld27/d;

    .line 489
    .line 490
    invoke-direct {v0, v1}, Lc72/bv;-><init>(Ld27/d;)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {v4, v0}, Lc72/bf;->C(Lc72/c2;)V

    .line 494
    .line 495
    .line 496
    invoke-static {v7, v3}, Lcom/anthropic/claude/ui/components/snackbar/b;->B(Ld27/g;Lp92/p;)V

    .line 497
    .line 498
    .line 499
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 500
    .line 501
    invoke-interface {v3}, Lp92/p;->L()Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v3

    .line 509
    check-cast v3, Lk42/t;

    .line 510
    .line 511
    if-eqz v3, :cond_14

    .line 512
    .line 513
    if-nez v9, :cond_13

    .line 514
    .line 515
    new-instance v9, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    .line 516
    .line 517
    invoke-direct {v9, v13}, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;-><init>(Z)V

    .line 518
    .line 519
    .line 520
    :cond_13
    invoke-virtual {v10, v9, v3}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    .line 521
    .line 522
    .line 523
    :cond_14
    return-object v4

    .line 524
    :cond_15
    :try_start_10
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    .line 525
    .line 526
    invoke-static {v9, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    const/4 v8, 0x0

    .line 531
    if-eqz v0, :cond_16

    .line 532
    .line 533
    move-object v8, v7

    .line 534
    if-nez v7, :cond_16

    .line 535
    .line 536
    const-string v0, "onboarding account GET"

    .line 537
    .line 538
    new-instance v8, Lg59/m;

    .line 539
    .line 540
    invoke-direct {v8, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 541
    .line 542
    .line 543
    new-instance v11, Ld51/b2;

    .line 544
    .line 545
    const/4 v0, 0x1

    .line 546
    invoke-direct {v11, v10, v0}, Ld51/b2;-><init>(Lcom/anthropic/claude/app/onboarding/f;B)V

    .line 547
    .line 548
    .line 549
    iput-object v13, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 550
    .line 551
    iput-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 552
    .line 553
    iput-object v4, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 554
    .line 555
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CL:Ld51/d;

    .line 556
    .line 557
    iput-object v6, p0, Lcom/anthropic/claude/app/onboarding/c;->CM:Ljava/lang/String;

    .line 558
    .line 559
    iput-object v7, p0, Lcom/anthropic/claude/app/onboarding/c;->CN:Ld27/g;

    .line 560
    .line 561
    iput v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 562
    .line 563
    const/4 v0, 0x5

    .line 564
    iput-byte v0, p0, Lcom/anthropic/claude/app/onboarding/c;->JZ:B

    .line 565
    .line 566
    invoke-static {v8, v11, p0}, Li45/c;->BH(Lg59/m;Lp69/g;Lp58/f;)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object p1

    .line 570
    if-eq p1, v12, :cond_22

    .line 571
    .line 572
    :goto_8
    move-object v8, p1

    .line 573
    check-cast v8, Ld27/g;

    .line 574
    .line 575
    :cond_16
    instance-of v0, v8, Ld27/d;

    .line 576
    .line 577
    nop

    .line 578
    if-eqz v0, :cond_19

    .line 579
    .line 580
    new-instance v0, Lc72/bv;

    .line 581
    .line 582
    move-object v1, v8

    .line 583
    check-cast v1, Ld27/d;

    .line 584
    .line 585
    invoke-direct {v0, v1}, Lc72/bv;-><init>(Ld27/d;)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {v4, v0}, Lc72/bf;->C(Lc72/c2;)V

    .line 589
    .line 590
    .line 591
    invoke-static {v8, v3}, Lcom/anthropic/claude/ui/components/snackbar/b;->B(Ld27/g;Lp92/p;)V

    .line 592
    .line 593
    .line 594
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    .line 595
    .line 596
    invoke-interface {v3}, Lp92/p;->L()Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object v3

    .line 604
    check-cast v3, Lk42/t;

    .line 605
    .line 606
    if-eqz v3, :cond_18

    .line 607
    .line 608
    if-nez v9, :cond_17

    .line 609
    .line 610
    new-instance v9, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    .line 611
    .line 612
    invoke-direct {v9, v13}, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;-><init>(Z)V

    .line 613
    .line 614
    .line 615
    :cond_17
    invoke-virtual {v10, v9, v3}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    .line 616
    .line 617
    .line 618
    :cond_18
    return-object v4

    .line 619
    :cond_19
    :try_start_11
    const-string v0, "onboarding settings PATCH"

    .line 620
    .line 621
    new-instance v11, Lg59/m;

    .line 622
    .line 623
    invoke-direct {v11, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    new-instance v13, Ld51/b2;

    .line 627
    .line 628
    const/4 v0, 0x0

    .line 629
    invoke-direct {v13, v10, v0}, Ld51/b2;-><init>(Lcom/anthropic/claude/app/onboarding/f;B)V

    .line 630
    .line 631
    .line 632
    iput-object v0, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 633
    .line 634
    iput-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 635
    .line 636
    iput-object v4, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 637
    .line 638
    iput-object v0, p0, Lcom/anthropic/claude/app/onboarding/c;->CL:Ld51/d;

    .line 639
    .line 640
    iput-object v6, p0, Lcom/anthropic/claude/app/onboarding/c;->CM:Ljava/lang/String;

    .line 641
    .line 642
    iput-object v7, p0, Lcom/anthropic/claude/app/onboarding/c;->CN:Ld27/g;

    .line 643
    .line 644
    iput-object v8, p0, Lcom/anthropic/claude/app/onboarding/c;->CP:Ld27/g;

    .line 645
    .line 646
    iput v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 647
    .line 648
    const/4 v0, 0x6

    .line 649
    iput-byte v0, p0, Lcom/anthropic/claude/app/onboarding/c;->JZ:B

    .line 650
    .line 651
    invoke-static {v11, v13, p0}, Li45/c;->BH(Lg59/m;Lp69/g;Lp58/f;)Ljava/lang/Object;

    .line 652
    .line 653
    .line 654
    move-result-object p1

    .line 655
    if-eq p1, v12, :cond_22

    .line 656
    .line 657
    :goto_9
    check-cast p1, Ld27/g;

    .line 658
    .line 659
    instance-of v0, p1, Ld27/d;

    .line 660
    .line 661
    if-eqz v0, :cond_1c

    .line 662
    .line 663
    new-instance v0, Lc72/bv;

    .line 664
    .line 665
    move-object v1, p1

    .line 666
    check-cast v1, Ld27/d;

    .line 667
    .line 668
    invoke-direct {v0, v1}, Lc72/bv;-><init>(Ld27/d;)V

    .line 669
    .line 670
    .line 671
    invoke-virtual {v4, v0}, Lc72/bf;->C(Lc72/c2;)V

    .line 672
    .line 673
    .line 674
    invoke-static {p1, v3}, Lcom/anthropic/claude/ui/components/snackbar/b;->B(Ld27/g;Lp92/p;)V

    .line 675
    .line 676
    .line 677
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    .line 678
    .line 679
    invoke-interface {v3}, Lp92/p;->L()Ljava/lang/Object;

    .line 680
    .line 681
    .line 682
    move-result-object v0

    .line 683
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v3

    .line 687
    check-cast v3, Lk42/t;

    .line 688
    .line 689
    if-eqz v3, :cond_1b

    .line 690
    .line 691
    if-nez v9, :cond_1a

    .line 692
    .line 693
    new-instance v9, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    .line 694
    .line 695
    const/4 v0, 0x0

    .line 696
    invoke-direct {v9, v0}, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;-><init>(Z)V

    .line 697
    .line 698
    .line 699
    :cond_1a
    invoke-virtual {v10, v9, v3}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    .line 700
    .line 701
    .line 702
    :cond_1b
    return-object v4

    .line 703
    :cond_1c
    :try_start_12
    sget-object v0, Lc72/c1;->CH:Lc72/c1;

    .line 704
    .line 705
    invoke-virtual {v4, v0}, Lc72/bf;->C(Lc72/c2;)V

    .line 706
    .line 707
    .line 708
    iget-object v13, v10, Lcom/anthropic/claude/app/onboarding/f;->CL:Lc68/b1;

    .line 709
    .line 710
    iget-object v0, v10, Lcom/anthropic/claude/app/onboarding/f;->K1:Lc68/bs;

    .line 711
    .line 712
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 713
    .line 714
    .line 715
    new-instance v4, Lc70/nd;

    .line 716
    .line 717
    const/16 v0, 0x1d

    .line 718
    .line 719
    invoke-direct {v4, v0}, Lc70/nd;-><init>(B)V

    .line 720
    .line 721
    .line 722
    new-instance v11, Lc68/b9;

    .line 723
    .line 724
    iget-object v0, v10, Lcom/anthropic/claude/app/onboarding/f;->CP:Lg66/bg;

    .line 725
    .line 726
    iget-object v1, v0, Lg66/bg;->D:Ljava/lang/String;

    .line 727
    .line 728
    iget-object v0, v0, Lg66/bg;->F:Ljava/lang/String;

    .line 729
    .line 730
    invoke-direct {v11, v1, v0}, Lc68/b9;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 731
    .line 732
    .line 733
    iget-object v0, v10, Lcom/anthropic/claude/app/onboarding/f;->K4:Ld51/bc_;

    .line 734
    .line 735
    invoke-interface {v13, v4, v11, v0}, Lc68/b1;->G(Lc70/nd;Lc68/b9;Lp69/g;)V

    .line 736
    .line 737
    .line 738
    const/4 v1, 0x1

    .line 739
    iput-boolean v1, v10, Lcom/anthropic/claude/app/onboarding/f;->LP:Z

    .line 740
    .line 741
    if-eqz v8, :cond_1d

    .line 742
    .line 743
    invoke-static {v8}, Ld27/n;->Z(Ld27/g;)Ljava/lang/Object;

    .line 744
    .line 745
    .line 746
    move-result-object v4

    .line 747
    check-cast v4, Lc78/j;

    .line 748
    .line 749
    if-nez v4, :cond_1f

    .line 750
    .line 751
    :cond_1d
    const/4 v4, 0x0

    .line 752
    if-eqz v7, :cond_1e

    .line 753
    .line 754
    invoke-static {v7}, Ld27/n;->Z(Ld27/g;)Ljava/lang/Object;

    .line 755
    .line 756
    .line 757
    move-result-object v4

    .line 758
    check-cast v4, Lc78/j;

    .line 759
    .line 760
    :cond_1e
    if-nez v4, :cond_1f

    .line 761
    .line 762
    iget-object v0, v10, Lcom/anthropic/claude/app/onboarding/f;->CH:Lg67/h;

    .line 763
    .line 764
    invoke-virtual {v0}, Lg67/h;->K()Lc78/j;

    .line 765
    .line 766
    .line 767
    move-result-object v4

    .line 768
    :cond_1f
    iget-object v0, v10, Lcom/anthropic/claude/app/onboarding/f;->CH:Lg67/h;

    .line 769
    .line 770
    iget-object v0, v0, Lg67/h;->C:Lg67/bq;

    .line 771
    .line 772
    iput-boolean v1, v0, Lg67/bq;->B:Z

    .line 773
    .line 774
    if-eqz v7, :cond_20

    .line 775
    .line 776
    invoke-static {v7}, Ld27/n;->Z(Ld27/g;)Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v7

    .line 780
    check-cast v7, Lc78/j;

    .line 781
    .line 782
    if-eqz v7, :cond_20

    .line 783
    .line 784
    iget-object v0, v10, Lcom/anthropic/claude/app/onboarding/f;->CH:Lg67/h;

    .line 785
    .line 786
    invoke-virtual {v0, v7}, Lg67/h;->T(Lc78/j;)V

    .line 787
    .line 788
    .line 789
    :cond_20
    iget-object v8, v10, Lcom/anthropic/claude/app/onboarding/f;->CN:Lg67/v;

    .line 790
    .line 791
    new-instance v7, Ld51/x;

    .line 792
    .line 793
    invoke-direct {v7, v4, v1}, Ld51/x;-><init>(Lc78/j;B)V

    .line 794
    .line 795
    .line 796
    const/4 v13, 0x0

    .line 797
    iput-object v13, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 798
    .line 799
    iput-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 800
    .line 801
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 802
    .line 803
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CL:Ld51/d;

    .line 804
    .line 805
    iput-object v6, p0, Lcom/anthropic/claude/app/onboarding/c;->CM:Ljava/lang/String;

    .line 806
    .line 807
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CN:Ld27/g;

    .line 808
    .line 809
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CP:Ld27/g;

    .line 810
    .line 811
    iput v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 812
    .line 813
    const/4 v0, 0x7

    .line 814
    iput-byte v0, p0, Lcom/anthropic/claude/app/onboarding/c;->JZ:B

    .line 815
    .line 816
    invoke-virtual {v8, v7, p0}, Lg67/v;->C(Lp69/g;Lp58/f;)Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    move-result-object v0

    .line 820
    if-eq v0, v12, :cond_22

    .line 821
    .line 822
    :goto_a
    if-eqz v6, :cond_21

    .line 823
    .line 824
    iget-object v0, v10, Lcom/anthropic/claude/app/onboarding/f;->K8:Lh68/b;

    .line 825
    .line 826
    invoke-virtual {v0, v13}, Lh68/b;->B(Lp80/j;)V

    .line 827
    .line 828
    .line 829
    :cond_21
    iget-object v4, v10, Lcom/anthropic/claude/app/onboarding/f;->CK:Lg68/k;

    .line 830
    .line 831
    iput-object v13, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 832
    .line 833
    iput-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 834
    .line 835
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 836
    .line 837
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CL:Ld51/d;

    .line 838
    .line 839
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CM:Ljava/lang/String;

    .line 840
    .line 841
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CN:Ld27/g;

    .line 842
    .line 843
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CP:Ld27/g;

    .line 844
    .line 845
    iput v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 846
    .line 847
    const/16 v0, 0x8

    .line 848
    .line 849
    iput-byte v0, p0, Lcom/anthropic/claude/app/onboarding/c;->JZ:B

    .line 850
    .line 851
    invoke-virtual {v4, p0}, Lg68/k;->F(Lp58/f;)Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    move-result-object p1

    .line 855
    if-eq p1, v12, :cond_22

    .line 856
    .line 857
    :goto_b
    instance-of v0, p1, Ld27/d;

    .line 858
    .line 859
    if-eqz v0, :cond_23

    .line 860
    .line 861
    iget-object v4, v10, Lcom/anthropic/claude/app/onboarding/f;->CK:Lg68/k;

    .line 862
    .line 863
    iput-object v13, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 864
    .line 865
    iput-object v3, p0, Lcom/anthropic/claude/app/onboarding/c;->CJ:Lp92/p;

    .line 866
    .line 867
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CK:Lc72/bf;

    .line 868
    .line 869
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CL:Ld51/d;

    .line 870
    .line 871
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CM:Ljava/lang/String;

    .line 872
    .line 873
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CN:Ld27/g;

    .line 874
    .line 875
    iput-object v13, p0, Lcom/anthropic/claude/app/onboarding/c;->CP:Ld27/g;

    .line 876
    .line 877
    iput v5, p0, Lcom/anthropic/claude/app/onboarding/c;->JX:I

    .line 878
    .line 879
    const/16 v0, 0x9

    .line 880
    .line 881
    iput-byte v0, p0, Lcom/anthropic/claude/app/onboarding/c;->JZ:B

    .line 882
    .line 883
    invoke-virtual {v4, p0}, Lg68/k;->F(Lp58/f;)Ljava/lang/Object;

    .line 884
    .line 885
    .line 886
    move-result-object p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 887
    if-ne p0, v12, :cond_23

    .line 888
    .line 889
    :cond_22
    return-object v12

    .line 890
    :cond_23
    :goto_c
    invoke-interface {v3}, Lp92/p;->L()Ljava/lang/Object;

    .line 891
    .line 892
    .line 893
    move-result-object v0

    .line 894
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 895
    .line 896
    .line 897
    move-result-object v3

    .line 898
    check-cast v3, Lk42/t;

    .line 899
    .line 900
    if-eqz v3, :cond_25

    .line 901
    .line 902
    if-nez v9, :cond_24

    .line 903
    .line 904
    new-instance v9, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    .line 905
    .line 906
    invoke-direct {v9, v13}, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;-><init>(Z)V

    .line 907
    .line 908
    .line 909
    :cond_24
    invoke-virtual {v10, v9, v3}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    .line 910
    .line 911
    .line 912
    :cond_25
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 913
    .line 914
    return-object v0

    .line 915
    :catch_2
    :try_start_13
    invoke-virtual {v4}, Lc72/bf;->F()Z

    .line 916
    .line 917
    .line 918
    new-instance v0, Lk42/r;

    .line 919
    .line 920
    const/4 v1, 0x1

    .line 921
    const/4 v2, 0x2

    .line 922
    invoke-direct {v0, v2, v1, v13}, Lk42/r;-><init>(IZZ)V

    .line 923
    .line 924
    .line 925
    invoke-interface {v11, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    .line 926
    .line 927
    .line 928
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    .line 929
    .line 930
    invoke-interface {v11}, Lp92/p;->L()Ljava/lang/Object;

    .line 931
    .line 932
    .line 933
    move-result-object v0

    .line 934
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 935
    .line 936
    .line 937
    move-result-object v3

    .line 938
    check-cast v3, Lk42/t;

    .line 939
    .line 940
    if-eqz v3, :cond_27

    .line 941
    .line 942
    if-nez v9, :cond_26

    .line 943
    .line 944
    new-instance v9, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    .line 945
    .line 946
    invoke-direct {v9, v13}, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;-><init>(Z)V

    .line 947
    .line 948
    .line 949
    :cond_26
    invoke-virtual {v10, v9, v3}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    .line 950
    .line 951
    .line 952
    :cond_27
    return-object v4

    .line 953
    :goto_d
    :try_start_14
    throw v0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_0

    .line 954
    :goto_e
    invoke-interface {v3}, Lp92/p;->L()Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    move-result-object v0

    .line 958
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    .line 959
    .line 960
    .line 961
    move-result-object v3

    .line 962
    check-cast v3, Lk42/t;

    .line 963
    .line 964
    if-eqz v3, :cond_29

    .line 965
    .line 966
    if-nez v9, :cond_28

    .line 967
    .line 968
    new-instance v9, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;

    .line 969
    .line 970
    const/4 v0, 0x0

    .line 971
    invoke-direct {v9, v0}, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Subscription;-><init>(Z)V

    .line 972
    .line 973
    .line 974
    :cond_28
    invoke-virtual {v10, v9, v3}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    .line 975
    .line 976
    .line 977
    :cond_29
    throw v4

    .line 978
    nop

    .line 979
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
