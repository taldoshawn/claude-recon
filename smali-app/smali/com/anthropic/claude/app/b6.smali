.class public abstract Lcom/anthropic/claude/app/b6;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ljava/lang/Object;Lp69/b;Lp69/g;Lp69/g;Li33/bl;Lg29/d;Lh9/m;I)V
    .locals 8

    .line 1
    check-cast p6, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x8c9dc58

    .line 4
    .line 5
    .line 6
    invoke-virtual {p6, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p7, 0x6

    .line 10
    .line 11
    move v3, p7

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p6, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v3, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    :cond_0
    or-int/2addr v3, p7

    .line 23
    :cond_1
    and-int/lit8 v0, p7, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p6, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/16 v1, 0x10

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    :cond_2
    or-int/2addr v3, v1

    .line 38
    :cond_3
    and-int/lit16 v0, p7, 0x180

    .line 39
    .line 40
    if-nez v0, :cond_5

    .line 41
    .line 42
    invoke-virtual {p6, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/16 v1, 0x80

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    const/16 v1, 0x100

    .line 51
    .line 52
    :cond_4
    or-int/2addr v3, v1

    .line 53
    :cond_5
    and-int/lit16 v0, p7, 0xc00

    .line 54
    .line 55
    if-nez v0, :cond_7

    .line 56
    .line 57
    invoke-virtual {p6, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    const/16 v1, 0x400

    .line 62
    .line 63
    if-eqz v0, :cond_6

    .line 64
    .line 65
    const/16 v1, 0x800

    .line 66
    .line 67
    :cond_6
    or-int/2addr v3, v1

    .line 68
    :cond_7
    and-int/lit16 v0, p7, 0x6000

    .line 69
    .line 70
    const v2, 0x8000

    .line 71
    .line 72
    .line 73
    if-nez v0, :cond_a

    .line 74
    .line 75
    and-int v0, p7, v2

    .line 76
    .line 77
    if-nez v0, :cond_8

    .line 78
    .line 79
    invoke-virtual {p6, p4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    goto :goto_0

    .line 84
    :cond_8
    invoke-virtual {p6, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    :goto_0
    const/16 v1, 0x2000

    .line 89
    .line 90
    if-eqz v0, :cond_9

    .line 91
    .line 92
    const/16 v1, 0x4000

    .line 93
    .line 94
    :cond_9
    or-int/2addr v3, v1

    .line 95
    :cond_a
    const/high16 v0, 0x30000

    .line 96
    .line 97
    and-int/2addr v0, p7

    .line 98
    const/high16 v5, 0x40000

    .line 99
    .line 100
    if-nez v0, :cond_d

    .line 101
    .line 102
    and-int v0, p7, v5

    .line 103
    .line 104
    if-nez v0, :cond_b

    .line 105
    .line 106
    invoke-virtual {p6, p5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    goto :goto_1

    .line 111
    :cond_b
    invoke-virtual {p6, p5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    :goto_1
    const/high16 v1, 0x10000

    .line 116
    .line 117
    if-eqz v0, :cond_c

    .line 118
    .line 119
    const/high16 v1, 0x20000

    .line 120
    .line 121
    :cond_c
    or-int/2addr v3, v1

    .line 122
    :cond_d
    const v0, 0x12493

    .line 123
    .line 124
    .line 125
    and-int/2addr v0, v3

    .line 126
    const/4 v1, 0x0

    .line 127
    const v4, 0x12492

    .line 128
    .line 129
    .line 130
    if-eq v0, v4, :cond_e

    .line 131
    .line 132
    const/4 v1, 0x1

    .line 133
    :cond_e
    and-int/lit8 v0, v3, 0x1

    .line 134
    .line 135
    invoke-virtual {p6, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_1a

    .line 140
    .line 141
    sget-object v0, Lk67/ds;->B:Lh9/b7;

    .line 142
    .line 143
    invoke-virtual {p6, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    check-cast v6, Lk67/dr;

    .line 148
    .line 149
    invoke-virtual {p6, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    const v0, 0xe000

    .line 154
    .line 155
    .line 156
    and-int/2addr v0, v3

    .line 157
    const/16 v1, 0x4000

    .line 158
    .line 159
    if-eq v0, v1, :cond_f

    .line 160
    .line 161
    and-int v0, v3, v2

    .line 162
    .line 163
    const/4 v1, 0x0

    .line 164
    if-eqz v0, :cond_10

    .line 165
    .line 166
    invoke-virtual {p6, p4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_10

    .line 171
    .line 172
    :cond_f
    const/4 v1, 0x1

    .line 173
    :cond_10
    or-int/2addr v4, v1

    .line 174
    const/high16 v0, 0x70000

    .line 175
    .line 176
    and-int/2addr v0, v3

    .line 177
    const/4 v1, 0x1

    .line 178
    const/high16 v2, 0x20000

    .line 179
    .line 180
    if-eq v0, v2, :cond_12

    .line 181
    .line 182
    and-int/2addr v3, v5

    .line 183
    if-eqz v3, :cond_11

    .line 184
    .line 185
    invoke-virtual {p6, p5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_12

    .line 190
    .line 191
    :cond_11
    const/4 v1, 0x0

    .line 192
    :cond_12
    or-int/2addr v1, v4

    .line 193
    invoke-virtual {p6, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    or-int/2addr v1, v0

    .line 198
    invoke-virtual {p6}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    sget-object v7, Lh9/l;->B:Lh9/bs;

    .line 203
    .line 204
    if-nez v1, :cond_13

    .line 205
    .line 206
    if-ne v0, v7, :cond_14

    .line 207
    .line 208
    :cond_13
    new-instance v0, Ld37/kz;

    .line 209
    .line 210
    move-object v1, p1

    .line 211
    move-object v2, p2

    .line 212
    move-object v3, p3

    .line 213
    move-object v4, p4

    .line 214
    move-object v5, p5

    .line 215
    invoke-direct/range {v0 .. v6}, Ld37/kz;-><init>(Lp69/b;Lp69/g;Lp69/g;Li33/bl;Lg29/d;Lk67/dr;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p6, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    :cond_14
    check-cast v0, Ld37/kz;

    .line 222
    .line 223
    invoke-virtual {p6, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    invoke-virtual {p6}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    const/4 v6, 0x0

    .line 232
    if-nez v1, :cond_15

    .line 233
    .line 234
    if-ne v3, v7, :cond_16

    .line 235
    .line 236
    :cond_15
    new-instance v3, Lc62/bb;

    .line 237
    .line 238
    const/4 v1, 0x6

    .line 239
    invoke-direct {v3, v0, v6, v1}, Lc62/bb;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p6, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    :cond_16
    check-cast v3, Lp69/j;

    .line 246
    .line 247
    invoke-static {p6, v0, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 248
    .line 249
    .line 250
    sget-object v1, Lg74/p;->B:Lh9/b7;

    .line 251
    .line 252
    invoke-virtual {p6, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v4

    .line 256
    check-cast v4, Lg74/b1;

    .line 257
    .line 258
    if-eqz v4, :cond_19

    .line 259
    .line 260
    const v1, -0x4534ae7e

    .line 261
    .line 262
    .line 263
    invoke-virtual {p6, v1}, Lh9/bf;->CD(I)V

    .line 264
    .line 265
    .line 266
    const-class v1, Ld54/gg;

    .line 267
    .line 268
    invoke-static {v1, p6}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v5

    .line 272
    check-cast v5, Ld54/gg;

    .line 273
    .line 274
    invoke-virtual {p6, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    invoke-virtual {p6, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    or-int/2addr v1, v2

    .line 283
    invoke-virtual {p6, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    or-int/2addr v1, v2

    .line 288
    invoke-virtual {p6}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    if-nez v1, :cond_17

    .line 293
    .line 294
    if-ne v3, v7, :cond_18

    .line 295
    .line 296
    :cond_17
    new-instance v3, Lb00/j;

    .line 297
    .line 298
    const/16 v1, 0xa

    .line 299
    .line 300
    invoke-direct {v3, v5, v4, v0, v1}, Lb00/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {p6, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    :cond_18
    check-cast v3, Lp69/g;

    .line 307
    .line 308
    invoke-static {v5, v4, v0, v3, p6}, Lh9/j;->G(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p6, v6}, Lh9/bf;->Z(Z)V

    .line 312
    .line 313
    .line 314
    goto :goto_2

    .line 315
    :cond_19
    const v0, -0x4530cf76

    .line 316
    .line 317
    .line 318
    invoke-virtual {p6, v0}, Lh9/bf;->CD(I)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {p6, v6}, Lh9/bf;->Z(Z)V

    .line 322
    .line 323
    .line 324
    goto :goto_2

    .line 325
    :cond_1a
    invoke-virtual {p6}, Lh9/bf;->C4()V

    .line 326
    .line 327
    .line 328
    :goto_2
    invoke-virtual {p6}, Lh9/bf;->B5()Lh9/ct;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    if-eqz v0, :cond_1b

    .line 333
    .line 334
    new-instance v5, Ld37/kq;

    .line 335
    .line 336
    check-cast p0, Ll04/b6;

    .line 337
    .line 338
    move v7, p7

    .line 339
    const/4 v6, 0x0

    .line 340
    invoke-direct/range {v5 .. v13}, Ld37/kq;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    iput-object v5, v0, Lh9/ct;->F:Lp69/j;

    .line 344
    .line 345
    :cond_1b
    return-void
.end method
