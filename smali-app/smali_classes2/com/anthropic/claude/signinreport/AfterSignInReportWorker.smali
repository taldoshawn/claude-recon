.class public final Lcom/anthropic/claude/signinreport/AfterSignInReportWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# static fields
.field public static final CN:Lg16/v;


# instance fields
.field public final CM:Lg53/m;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lj65/h;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, Lj65/h;-><init>(B)V

    new-instance v1, Lg16/v;

    invoke-direct {v1, v0}, Lg16/v;-><init>(Lp69/g;)V

    sput-object v1, Lcom/anthropic/claude/signinreport/AfterSignInReportWorker;->CN:Lg16/v;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lg53/m;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/signinreport/AfterSignInReportWorker;->CM:Lg53/m;

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld54/ll;

    check-cast p1, Lb70/j;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p1, v1}, Ld54/ll;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/signinreport/AfterSignInReportWorker;->L(Ld54/ll;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Ld54/ll;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v4, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    .line 2
    .line 3
    iget-object v9, v4, Landroidx/work/WorkerParameters;->C:Lc08/h;

    .line 4
    .line 5
    iget-object v5, p1, Ld54/ll;->CJ:Ljava/lang/Object;

    .line 6
    .line 7
    iget-byte v0, p1, Ld54/ll;->CK:B

    .line 8
    .line 9
    sget-object v11, Lp59/b;->CF:Lp59/b;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    const/4 v8, 0x6

    .line 13
    const/4 v12, 0x0

    .line 14
    const/4 v13, 0x2

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget v10, p1, Ld54/ll;->CH:I

    .line 18
    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    if-eq v0, v13, :cond_0

    .line 22
    .line 23
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_4

    .line 27
    .line 28
    :cond_0
    iget v6, p1, Ld54/ll;->CG:I

    .line 29
    .line 30
    iget-object v3, p1, Ld54/ll;->CL:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v3, Ljava/lang/String;

    .line 33
    .line 34
    :try_start_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    goto/16 :goto_2

    .line 38
    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    iget v6, p1, Ld54/ll;->CG:I

    .line 42
    .line 43
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const-string v0, "account"

    .line 51
    .line 52
    invoke-virtual {v9, v0}, Lc08/h;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-nez v2, :cond_3

    .line 57
    .line 58
    new-instance v0, Lc08/v;

    .line 59
    .line 60
    invoke-direct {v0}, Lc08/v;-><init>()V

    .line 61
    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_3
    const-string v0, "organization"

    .line 65
    .line 66
    invoke-virtual {v9, v0}, Lc08/h;->G(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    if-nez v3, :cond_4

    .line 71
    .line 72
    new-instance v0, Lc08/v;

    .line 73
    .line 74
    invoke-direct {v0}, Lc08/v;-><init>()V

    .line 75
    .line 76
    .line 77
    return-object v0

    .line 78
    :cond_4
    iget v0, v4, Landroidx/work/WorkerParameters;->F:I

    .line 79
    .line 80
    add-int/lit8 v6, v0, 0x1

    .line 81
    .line 82
    const/16 v0, 0xd

    .line 83
    .line 84
    const/4 v10, 0x0

    .line 85
    if-ge v6, v0, :cond_5

    .line 86
    .line 87
    const/4 v10, 0x1

    .line 88
    :cond_5
    iput v6, p1, Ld54/ll;->CG:I

    .line 89
    .line 90
    iput v10, p1, Ld54/ll;->CH:I

    .line 91
    .line 92
    iput-byte v1, p1, Ld54/ll;->CK:B

    .line 93
    .line 94
    new-instance v5, Ld37/bh;

    .line 95
    .line 96
    sget-object v0, Ld38/gv;->B:Ld38/gv;

    .line 97
    .line 98
    const/16 v1, 0x16

    .line 99
    .line 100
    invoke-direct {v5, v0, p1, v1}, Ld37/bh;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 101
    .line 102
    .line 103
    iget-object v1, p0, Lcom/anthropic/claude/signinreport/AfterSignInReportWorker;->CM:Lg53/m;

    .line 104
    .line 105
    const/4 v4, 0x1

    .line 106
    invoke-virtual/range {v0 .. v5}, Ld38/gv;->K(Lg53/m;Ljava/lang/String;Ljava/lang/String;ZLd37/bh;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    if-eq v5, v11, :cond_8

    .line 111
    .line 112
    :goto_0
    check-cast v5, Ld38/d1;

    .line 113
    .line 114
    instance-of v0, v5, Ld38/d0;

    .line 115
    .line 116
    if-eqz v0, :cond_a

    .line 117
    .line 118
    check-cast v5, Ld38/d0;

    .line 119
    .line 120
    iget-object v0, v5, Ld38/d0;->CF:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v0, Lg53/f;

    .line 123
    .line 124
    iget-object v4, v0, Lg53/f;->B:Lg16/b2;

    .line 125
    .line 126
    const-string v3, "AfterSignInReportWorker"

    .line 127
    .line 128
    :try_start_1
    const-class v0, Lg12/j;

    .line 129
    .line 130
    invoke-virtual {v4, v0, v12}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, Lg12/j;

    .line 135
    .line 136
    invoke-interface {v0}, Lg12/j;->B()Lp90/b4;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    new-instance v5, Li34/n;

    .line 141
    .line 142
    invoke-direct {v5, v4, v8}, Li34/n;-><init>(Lg16/b2;B)V

    .line 143
    .line 144
    .line 145
    iput-object v3, p1, Ld54/ll;->CL:Ljava/lang/Object;

    .line 146
    .line 147
    iput v6, p1, Ld54/ll;->CG:I

    .line 148
    .line 149
    iput v10, p1, Ld54/ll;->CH:I

    .line 150
    .line 151
    iput-byte v13, p1, Ld54/ll;->CK:B

    .line 152
    .line 153
    invoke-static {v7, v5, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v5
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 157
    if-ne v5, v11, :cond_7

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :catchall_1
    move-exception v0

    .line 161
    :goto_1
    if-eqz v3, :cond_6

    .line 162
    .line 163
    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 164
    .line 165
    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    const-string v2, ": DI lookup failed: "

    .line 170
    .line 171
    invoke-static {v3, v2, v0}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    sget-object v0, Lg59/z;->CG:Lg59/z;

    .line 179
    .line 180
    invoke-static {v1, v0, v12, v8}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    .line 181
    .line 182
    .line 183
    :cond_6
    const/4 v5, 0x0

    .line 184
    :cond_7
    :goto_2
    check-cast v5, Lh76/d;

    .line 185
    .line 186
    if-eqz v5, :cond_b

    .line 187
    .line 188
    const-string v0, "queued_at"

    .line 189
    .line 190
    const-wide/16 v1, 0x0

    .line 191
    .line 192
    invoke-virtual {v9, v0, v1, v2}, Lc08/h;->F(Ljava/lang/String;J)J

    .line 193
    .line 194
    .line 195
    move-result-wide v7

    .line 196
    const-string v0, "sign_in_sent_token"

    .line 197
    .line 198
    invoke-virtual {v9, v0}, Lc08/h;->B(Ljava/lang/String;)Z

    .line 199
    .line 200
    .line 201
    move-result v9

    .line 202
    iput-object v12, p1, Ld54/ll;->CL:Ljava/lang/Object;

    .line 203
    .line 204
    iput v6, p1, Ld54/ll;->CG:I

    .line 205
    .line 206
    iput v10, p1, Ld54/ll;->CH:I

    .line 207
    .line 208
    const/4 v0, 0x3

    .line 209
    iput-byte v0, p1, Ld54/ll;->CK:B

    .line 210
    .line 211
    new-instance v10, Lh76/b;

    .line 212
    .line 213
    invoke-direct {v10, v5, p1}, Lh76/b;-><init>(Lh76/d;Lp58/f;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual/range {v5 .. v10}, Lh76/d;->B(IJZLh76/b;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    if-ne v5, v11, :cond_9

    .line 221
    .line 222
    :cond_8
    :goto_3
    return-object v11

    .line 223
    :cond_9
    :goto_4
    check-cast v5, Ljava/lang/Boolean;

    .line 224
    .line 225
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 226
    .line 227
    .line 228
    move-result v10

    .line 229
    goto :goto_5

    .line 230
    :catch_0
    move-exception v0

    .line 231
    throw v0

    .line 232
    :cond_a
    sget-object v0, Ld38/cx;->CH:Ld38/cx;

    .line 233
    .line 234
    invoke-static {v5, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-nez v0, :cond_b

    .line 239
    .line 240
    sget-object v0, Ld38/cv;->CH:Ld38/cv;

    .line 241
    .line 242
    invoke-static {v5, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-nez v0, :cond_b

    .line 247
    .line 248
    instance-of v0, v5, Ld38/cq;

    .line 249
    .line 250
    if-nez v0, :cond_b

    .line 251
    .line 252
    sget-object v0, Ld38/cr;->CH:Ld38/cr;

    .line 253
    .line 254
    invoke-static {v5, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    const/4 v10, 0x0

    .line 259
    if-nez v0, :cond_b

    .line 260
    .line 261
    sget-object v0, Ld38/cw;->CH:Ld38/cw;

    .line 262
    .line 263
    invoke-static {v5, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    if-nez v0, :cond_b

    .line 268
    .line 269
    sget-object v0, Ld38/ct;->CH:Ld38/ct;

    .line 270
    .line 271
    invoke-static {v5, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-nez v0, :cond_b

    .line 276
    .line 277
    instance-of v0, v5, Ld38/cs;

    .line 278
    .line 279
    if-nez v0, :cond_b

    .line 280
    .line 281
    invoke-static {}, Lo80/k;->X()V

    .line 282
    .line 283
    .line 284
    return-object v12

    .line 285
    :cond_b
    :goto_5
    if-eqz v10, :cond_c

    .line 286
    .line 287
    new-instance v0, Lc08/w;

    .line 288
    .line 289
    invoke-direct {v0}, Lc08/w;-><init>()V

    .line 290
    .line 291
    .line 292
    goto :goto_6

    .line 293
    :cond_c
    invoke-static {}, Lc08/z;->C()Lc08/x;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    :goto_6
    return-object v0
.end method
