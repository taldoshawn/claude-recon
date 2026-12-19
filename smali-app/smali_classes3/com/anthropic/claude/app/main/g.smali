.class public final Lcom/anthropic/claude/app/main/g;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Lg53/n;

.field public CJ:B

.field public final synthetic CK:Ll08/j;

.field public final synthetic CL:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

.field public final synthetic CM:Lg67/w;

.field public final synthetic CN:Lg56/b9;

.field public final synthetic CP:Lh80/b1;

.field public final synthetic JX:Ld45/g;

.field public final synthetic JZ:Ld48/x;

.field public final synthetic K0:Ld47/l;

.field public final synthetic K1:Lg53/m;

.field public final synthetic K2:Lg56/d;

.field public final synthetic K3:Ld38/g9;

.field public final synthetic K4:Lp69/g;

.field public final synthetic K5:Ljava/lang/Object;

.field public final synthetic K6:Lk64/n;


# direct methods
.method public constructor <init>(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lg67/w;Lg56/b9;Lh80/b1;Ld45/g;Ld48/x;Ld47/l;Lg53/m;Lg56/d;Ld38/g9;Lp69/g;Ljava/lang/Object;Lk64/n;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/app/main/g;->CK:Ll08/j;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/g;->CL:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/g;->CM:Lg67/w;

    iput-object p4, p0, Lcom/anthropic/claude/app/main/g;->CN:Lg56/b9;

    iput-object p5, p0, Lcom/anthropic/claude/app/main/g;->CP:Lh80/b1;

    iput-object p6, p0, Lcom/anthropic/claude/app/main/g;->JX:Ld45/g;

    iput-object p7, p0, Lcom/anthropic/claude/app/main/g;->JZ:Ld48/x;

    iput-object p8, p0, Lcom/anthropic/claude/app/main/g;->K0:Ld47/l;

    iput-object p9, p0, Lcom/anthropic/claude/app/main/g;->K1:Lg53/m;

    iput-object p10, p0, Lcom/anthropic/claude/app/main/g;->K2:Lg56/d;

    iput-object p11, p0, Lcom/anthropic/claude/app/main/g;->K3:Ld38/g9;

    iput-object p12, p0, Lcom/anthropic/claude/app/main/g;->K4:Lp69/g;

    iput-object p13, p0, Lcom/anthropic/claude/app/main/g;->K5:Ljava/lang/Object;

    iput-object p14, p0, Lcom/anthropic/claude/app/main/g;->K6:Lk64/n;

    const/4 v0, 0x2

    const/4 p1, 0x0

    invoke-direct {p0, v0, p1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    move-object/from16 v8, p0

    .line 5
    .line 6
    iget-byte v0, v8, Lcom/anthropic/claude/app/main/g;->CJ:B

    .line 7
    .line 8
    iget-object v11, v8, Lcom/anthropic/claude/app/main/g;->K1:Lg53/m;

    .line 9
    .line 10
    iget-object v12, v8, Lcom/anthropic/claude/app/main/g;->CK:Ll08/j;

    .line 11
    .line 12
    iget-object v9, v8, Lcom/anthropic/claude/app/main/g;->CL:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    .line 13
    .line 14
    sget-object v3, Lp59/b;->CF:Lp59/b;

    .line 15
    .line 16
    const/16 v2, 0xc

    .line 17
    .line 18
    const/4 v10, 0x1

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    if-eq v0, v10, :cond_1

    .line 22
    .line 23
    iget-object v10, v8, Lcom/anthropic/claude/app/main/g;->CH:Lg53/n;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iput-byte v10, v8, Lcom/anthropic/claude/app/main/g;->CJ:B

    .line 27
    .line 28
    new-instance v0, Lc67/bq;

    .line 29
    .line 30
    invoke-direct {v0, v8, v2}, Lc67/bq;-><init>(Lp58/f;B)V

    .line 31
    .line 32
    .line 33
    invoke-static {v12, v9, v0}, Lcom/anthropic/claude/app/main/h;->G(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens;Lc67/bq;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eq v0, v3, :cond_2

    .line 38
    .line 39
    :cond_1
    new-instance v10, Lg53/n;

    .line 40
    .line 41
    iget-object v0, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    .line 42
    .line 43
    invoke-direct {v10, v0}, Lg53/n;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v0, Lc09/b3;

    .line 47
    .line 48
    iget-object v1, v8, Lcom/anthropic/claude/app/main/g;->K5:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-direct {v0, v11, v10, v1, v2}, Lc09/b3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    new-instance v1, Ld37/cm;

    .line 58
    .line 59
    const/4 v2, 0x2

    .line 60
    const/16 v4, 0x9

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    invoke-direct {v1, v4, v2, v5}, Ld37/cm;-><init>(BILp58/f;)V

    .line 64
    .line 65
    .line 66
    iput-object v10, v8, Lcom/anthropic/claude/app/main/g;->CH:Lg53/n;

    .line 67
    .line 68
    iput-byte v2, v8, Lcom/anthropic/claude/app/main/g;->CJ:B

    .line 69
    .line 70
    invoke-static {v0, v1, v8}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-ne v0, v3, :cond_3

    .line 75
    .line 76
    :cond_2
    return-object v3

    .line 77
    :cond_3
    :goto_0
    iget-object v0, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->G:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v3, v8, Lcom/anthropic/claude/app/main/g;->CM:Lg67/w;

    .line 80
    .line 81
    invoke-virtual {v3, v0}, Lg66/b5;->D(Ljava/lang/String;)Lg66/b4;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sget-object v17, Lp51/b2;->B:Lp51/b2;

    .line 86
    .line 87
    if-nez v0, :cond_7

    .line 88
    .line 89
    iget-object v13, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    .line 90
    .line 91
    iget-object v0, v8, Lcom/anthropic/claude/app/main/g;->CN:Lg56/b9;

    .line 92
    .line 93
    invoke-virtual {v0}, Lg56/b9;->R()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v14

    .line 97
    invoke-virtual {v3}, Lg66/b5;->C()Lg66/b4;

    .line 98
    .line 99
    .line 100
    move-result-object v15

    .line 101
    invoke-virtual {v0}, Lg56/b9;->W()Ljava/util/LinkedHashSet;

    .line 102
    .line 103
    .line 104
    move-result-object v16

    .line 105
    new-instance v0, Lc38/q;

    .line 106
    .line 107
    iget-object v2, v8, Lcom/anthropic/claude/app/main/g;->CP:Lh80/b1;

    .line 108
    .line 109
    const-string v4, ""

    .line 110
    .line 111
    const-string v5, "22aef563e13c"

    .line 112
    .line 113
    const/4 v1, 0x1

    .line 114
    const/4 v3, 0x0

    .line 115
    const/4 v6, 0x0

    .line 116
    const/16 v7, 0x14

    .line 117
    .line 118
    invoke-direct/range {v0 .. v7}, Lc38/q;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 119
    .line 120
    .line 121
    move-object/from16 v1, v16

    .line 122
    .line 123
    invoke-static {v13, v14, v15, v1, v0}, Lcom/anthropic/claude/app/main/h;->M(Ljava/lang/String;Ljava/lang/String;Lg66/b4;Ljava/util/LinkedHashSet;Lp69/g;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v13

    .line 127
    iget-object v0, v8, Lcom/anthropic/claude/app/main/g;->JX:Ld45/g;

    .line 128
    .line 129
    invoke-virtual {v0}, Ld45/g;->B()V

    .line 130
    .line 131
    .line 132
    iget-object v0, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v2, v0}, Lh80/b1;->C(Ljava/lang/String;)Lg33/h;

    .line 135
    .line 136
    .line 137
    move-result-object v16

    .line 138
    const/4 v14, 0x0

    .line 139
    if-eqz v16, :cond_4

    .line 140
    .line 141
    invoke-static/range {v16 .. v16}, Lh45/b7;->B9(Lg33/h;)Lh75/lp;

    .line 142
    .line 143
    .line 144
    move-result-object v14

    .line 145
    :cond_4
    sget-object v19, Lk64/k;->CG:Lk64/k;

    .line 146
    .line 147
    iget-object v0, v8, Lcom/anthropic/claude/app/main/g;->K6:Lk64/n;

    .line 148
    .line 149
    move-object/from16 v18, v0

    .line 150
    .line 151
    iget-object v0, v8, Lcom/anthropic/claude/app/main/g;->JZ:Ld48/x;

    .line 152
    .line 153
    const/4 v5, 0x0

    .line 154
    const/16 v7, 0x1a

    .line 155
    .line 156
    if-eqz v16, :cond_5

    .line 157
    .line 158
    invoke-static/range {v16 .. v16}, Lf08/b;->BR(Lg33/h;)Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    const/4 v2, 0x1

    .line 163
    if-ne v1, v2, :cond_5

    .line 164
    .line 165
    invoke-static {v0, v13}, Lcom/anthropic/claude/app/main/h;->P(Ld48/x;Ljava/lang/String;)Lg35/h;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    if-eqz v1, :cond_5

    .line 170
    .line 171
    iget v2, v1, Lg35/h;->B:I

    .line 172
    .line 173
    invoke-interface/range {v18 .. v18}, Lk64/n;->F()Lk64/n;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    move-object/from16 v4, v19

    .line 178
    .line 179
    invoke-static/range {v1 .. v7}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    .line 180
    .line 181
    .line 182
    :cond_5
    iget-object v15, v8, Lcom/anthropic/claude/app/main/g;->K0:Ld47/l;

    .line 183
    .line 184
    const/4 v4, 0x4

    .line 185
    if-nez v13, :cond_8

    .line 186
    .line 187
    iget-object v1, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v15, v1}, Ld47/l;->B(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v11, v10}, Lg53/m;->D(Lg53/r;)V

    .line 196
    .line 197
    .line 198
    new-instance v1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;

    .line 199
    .line 200
    const/4 v2, 0x6

    .line 201
    invoke-direct {v1, v14, v3, v2}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;-><init>(Lh75/lp;Ljava/lang/String;I)V

    .line 202
    .line 203
    .line 204
    const/4 v10, 0x1

    .line 205
    new-array v2, v10, [Lcom/anthropic/claude/app/main/MainAppScreens;

    .line 206
    .line 207
    aput-object v1, v2, v3

    .line 208
    .line 209
    new-instance v1, Lc08/g;

    .line 210
    .line 211
    invoke-direct {v1, v2, v4}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    .line 212
    .line 213
    .line 214
    new-instance v2, Ld47/c;

    .line 215
    .line 216
    const/4 v4, 0x3

    .line 217
    invoke-direct {v2, v4}, Ld47/c;-><init>(B)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v12, v2, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    .line 221
    .line 222
    .line 223
    sget-object v1, Lh75/lp;->CH:Lh75/lp;

    .line 224
    .line 225
    if-ne v14, v1, :cond_7

    .line 226
    .line 227
    invoke-virtual {v0}, Ld48/x;->N()I

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-eqz v0, :cond_7

    .line 232
    .line 233
    invoke-interface/range {v18 .. v18}, Lk64/n;->F()Lk64/n;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    const v2, 0x7f14237f

    .line 238
    .line 239
    .line 240
    if-ne v0, v10, :cond_6

    .line 241
    .line 242
    const v2, 0x7f14235b

    .line 243
    .line 244
    .line 245
    :cond_6
    move-object/from16 v4, v19

    .line 246
    .line 247
    invoke-static/range {v1 .. v7}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    .line 248
    .line 249
    .line 250
    :cond_7
    return-object v17

    .line 251
    :cond_8
    iget-object v0, v8, Lcom/anthropic/claude/app/main/g;->K2:Lg56/d;

    .line 252
    .line 253
    iget-object v1, v8, Lcom/anthropic/claude/app/main/g;->K3:Ld38/g9;

    .line 254
    .line 255
    invoke-static {v0, v13, v1}, Lcom/anthropic/claude/app/main/h;->N(Lg56/d;Ljava/lang/String;Ld38/g9;)Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    new-instance v0, Ld47/g;

    .line 260
    .line 261
    iget-object v1, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    .line 262
    .line 263
    iget-object v2, v3, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C:Ljava/lang/String;

    .line 264
    .line 265
    invoke-direct {v0, v1, v14, v2}, Ld47/g;-><init>(Ljava/lang/String;Lh75/lp;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v15, v13, v0}, Ld47/l;->C(Ljava/lang/String;Ld47/k;)Lg66/b4;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {v11, v10}, Lg53/m;->D(Lg53/r;)V

    .line 273
    .line 274
    .line 275
    new-instance v1, Lk32/c;

    .line 276
    .line 277
    invoke-direct {v1, v13}, Lk32/c;-><init>(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    iget-object v2, v8, Lcom/anthropic/claude/app/main/g;->K4:Lp69/g;

    .line 281
    .line 282
    invoke-interface {v2, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v3, v0}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C(Lg66/b4;)V

    .line 286
    .line 287
    .line 288
    const/4 v0, 0x1

    .line 289
    new-array v0, v0, [Lcom/anthropic/claude/app/main/MainAppScreens;

    .line 290
    .line 291
    aput-object v3, v0, v6

    .line 292
    .line 293
    new-instance v1, Lc08/g;

    .line 294
    .line 295
    const/4 v2, 0x5

    .line 296
    invoke-direct {v1, v0, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    .line 297
    .line 298
    .line 299
    new-instance v0, Ld47/c;

    .line 300
    .line 301
    invoke-direct {v0, v4}, Ld47/c;-><init>(B)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v12, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    .line 305
    .line 306
    .line 307
    return-object v17
.end method
