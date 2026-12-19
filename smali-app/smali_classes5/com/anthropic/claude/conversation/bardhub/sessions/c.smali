.class public final Lcom/anthropic/claude/conversation/bardhub/sessions/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf60/hq;


# static fields
.field public static final J:Ljava/util/Set;


# instance fields
.field public final B:Lf11/l;

.field public final C:Lf62/c0;

.field public final D:Lf62/c0;

.field public final F:Lp58/k;

.field public final G:Lq00/k;

.field public final H:Lq00/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, ""

    const-string v1, "application/octet-stream"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->J:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Lf11/l;Lf62/c0;Lf62/c0;Lp90/b4;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->B:Lf11/l;

    iput-object p2, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->C:Lf62/c0;

    iput-object p3, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->D:Lf62/c0;

    iput-object p4, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->F:Lp58/k;

    sget v0, Lq00/l;->B:I

    new-instance v0, Lq00/k;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lq00/j;-><init>(I)V

    iput-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->G:Lq00/k;

    new-instance v0, Lq00/k;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lq00/j;-><init>(I)V

    iput-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->H:Lq00/k;

    return-void
.end method

.method public static B([BLjava/lang/String;)Lf60/hp;
    .locals 3

    const/4 v2, 0x0

    aget-byte v0, p0, v2

    const/16 v1, 0x3c

    if-eq v0, v1, :cond_0

    const-string v0, "image/svg"

    invoke-static {p1, v0, v2}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lf60/hn;

    invoke-direct {v0, p0, p1}, Lf60/hn;-><init>([BLjava/lang/String;)V

    return-object v0

    :cond_0
    new-instance v0, Lg59/m;

    const-string v1, "not a bitmap"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->C(Lg59/m;Li28/b;)V

    sget-object v0, Lf60/hl;->CH:Lf60/hl;

    return-object v0
.end method

.method public static C(Lg59/m;Li28/b;)V
    .locals 2

    const-string v0, "outcome"

    invoke-static {v0, p0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object v0, p1, Li28/b;->CF:Ljava/lang/String;

    :cond_0
    const/4 v1, 0x0

    if-eqz v0, :cond_1

    new-instance v1, Lg59/m;

    invoke-direct {v1, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_1
    const-string v0, "code"

    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {p0, v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "session image read"

    invoke-static {v1, v0}, Lf60/b1;->D(Ljava/lang/String;[Lg59/b2;)V

    return-void
.end method

.method public static D(Ljava/lang/Exception;Ljava/lang/String;)V
    .locals 7

    invoke-static {p0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v2, "session image read failed: "

    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    const-string v2, "code"

    invoke-static {v2, p1}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "session-image-read-failed"

    filled-new-array {v2, p1, p0}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    sget-object v3, Lg59/z;->CG:Lg59/z;

    const/4 v2, 0x0

    const/16 v6, 0x12

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    return-void
.end method

.method public static F(Lf78/b2;Lf88/jm;Ld98/n9;)Ljava/lang/Object;
    .locals 3

    iget-object v2, p2, Ld98/n9;->CG:Ljava/lang/Object;

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Ld98/n9;->CH:Z

    if-nez v0, :cond_0

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    const/4 v0, 0x1

    iput-boolean v0, p2, Ld98/n9;->CH:Z

    invoke-static {p0, p1, p2}, Lf04/fs;->Z(Lf78/b2;Lf88/jm;Lp58/f;)Ljava/lang/Enum;

    move-result-object v2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v2, v0, :cond_0

    return-object v0

    :cond_0
    sget-object v0, Lf78/bm;->CF:Lf78/bm;

    const/4 v1, 0x0

    if-ne v2, v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final G(Ljava/lang/String;Lf88/mz;ZLe37/b1;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v3, p4, Le37/b1;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    iget-byte v5, p4, Le37/b1;->CL:B

    .line 4
    .line 5
    sget-object v7, Lp59/b;->CF:Lp59/b;

    .line 6
    .line 7
    const/4 v1, 0x5

    .line 8
    const/4 v8, 0x0

    .line 9
    const/4 v9, 0x0

    .line 10
    const/4 v10, 0x1

    .line 11
    if-eqz v5, :cond_5

    .line 12
    .line 13
    if-eq v5, v10, :cond_4

    .line 14
    .line 15
    const/4 v0, 0x2

    .line 16
    if-eq v5, v0, :cond_3

    .line 17
    .line 18
    const/4 v0, 0x3

    .line 19
    if-eq v5, v0, :cond_2

    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    if-eq v5, v0, :cond_1

    .line 23
    .line 24
    iget-boolean p3, p4, Le37/b1;->CH:Z

    .line 25
    .line 26
    iget-object v4, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v4, Lq00/k;

    .line 29
    .line 30
    if-eq v5, v1, :cond_0

    .line 31
    .line 32
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    goto/16 :goto_5

    .line 36
    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto/16 :goto_6

    .line 39
    .line 40
    :cond_0
    iget-object p2, p4, Le37/b1;->CM:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p2, Lf88/mz;

    .line 43
    .line 44
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_4

    .line 48
    .line 49
    :cond_1
    iget-object v0, p4, Le37/b1;->CN:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lf60/hp;

    .line 52
    .line 53
    iget-object v0, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lf78/b2;

    .line 56
    .line 57
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-object v3

    .line 61
    :cond_2
    iget-boolean p3, p4, Le37/b1;->CH:Z

    .line 62
    .line 63
    iget-object v5, p4, Le37/b1;->CN:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v5, Lf60/hp;

    .line 66
    .line 67
    iget-object v0, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, Lf78/b2;

    .line 70
    .line 71
    iget-object p2, p4, Le37/b1;->CM:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p2, Lf88/mz;

    .line 74
    .line 75
    iget-object p1, p4, Le37/b1;->CP:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_2

    .line 83
    .line 84
    :cond_3
    iget-boolean p3, p4, Le37/b1;->CH:Z

    .line 85
    .line 86
    iget-object v4, p4, Le37/b1;->CN:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v4, Lq00/k;

    .line 89
    .line 90
    iget-object v6, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v6, Lf78/b2;

    .line 93
    .line 94
    iget-object p2, p4, Le37/b1;->CM:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p2, Lf88/mz;

    .line 97
    .line 98
    iget-object p1, p4, Le37/b1;->CP:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast p1, Ljava/lang/String;

    .line 101
    .line 102
    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :catchall_1
    move-exception v0

    .line 107
    goto/16 :goto_3

    .line 108
    .line 109
    :cond_4
    iget-boolean p3, p4, Le37/b1;->CH:Z

    .line 110
    .line 111
    iget-object v4, p4, Le37/b1;->CN:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v4, Lq00/k;

    .line 114
    .line 115
    iget-object v6, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v6, Lf78/b2;

    .line 118
    .line 119
    iget-object p2, p4, Le37/b1;->CM:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast p2, Lf88/mz;

    .line 122
    .line 123
    iget-object p1, p4, Le37/b1;->CP:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast p1, Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_5
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    if-eqz p2, :cond_c

    .line 135
    .line 136
    instance-of v0, p2, Lf88/mx;

    .line 137
    .line 138
    if-eqz v0, :cond_9

    .line 139
    .line 140
    const/4 v6, 0x0

    .line 141
    if-eqz p3, :cond_6

    .line 142
    .line 143
    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->D:Lf62/c0;

    .line 144
    .line 145
    invoke-virtual {v0}, Lf62/c0;->invoke()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    check-cast v0, Lf78/b2;

    .line 150
    .line 151
    new-instance v1, Lk26/f;

    .line 152
    .line 153
    sget-object v2, Lk26/bk;->CG:Lk26/bk;

    .line 154
    .line 155
    invoke-direct {v1, p1, v2}, Lk26/f;-><init>(Ljava/lang/String;Lk26/bk;)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v0, v1}, Lf78/b2;->C(Lk26/g;)Lf78/b2;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    :cond_6
    iput-object p1, p4, Le37/b1;->CP:Ljava/lang/Object;

    .line 163
    .line 164
    iput-object p2, p4, Le37/b1;->CM:Ljava/lang/Object;

    .line 165
    .line 166
    iput-object v6, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 167
    .line 168
    iget-object v4, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->G:Lq00/k;

    .line 169
    .line 170
    iput-object v4, p4, Le37/b1;->CN:Ljava/lang/Object;

    .line 171
    .line 172
    iput-boolean p3, p4, Le37/b1;->CH:Z

    .line 173
    .line 174
    iput-byte v10, p4, Le37/b1;->CL:B

    .line 175
    .line 176
    invoke-virtual {v4, p4}, Lq00/j;->C(Lp58/f;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-eq v0, v7, :cond_a

    .line 181
    .line 182
    :goto_0
    :try_start_2
    sget-object v5, Lp90/cr;->CG:Lp90/cr;

    .line 183
    .line 184
    new-instance v3, Lf74/l;

    .line 185
    .line 186
    invoke-direct {v3, p0, p1, p2, v10}, Lf74/l;-><init>(Lcom/anthropic/claude/conversation/bardhub/sessions/c;Ljava/lang/String;Lf88/mz;B)V

    .line 187
    .line 188
    .line 189
    iput-object p1, p4, Le37/b1;->CP:Ljava/lang/Object;

    .line 190
    .line 191
    iput-object p2, p4, Le37/b1;->CM:Ljava/lang/Object;

    .line 192
    .line 193
    iput-object v6, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 194
    .line 195
    iput-object v4, p4, Le37/b1;->CN:Ljava/lang/Object;

    .line 196
    .line 197
    iput-boolean p3, p4, Le37/b1;->CH:Z

    .line 198
    .line 199
    const/4 v0, 0x2

    .line 200
    iput-byte v0, p4, Le37/b1;->CL:B

    .line 201
    .line 202
    invoke-static {v5, v3, p4}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 206
    if-eq v3, v7, :cond_a

    .line 207
    .line 208
    :goto_1
    move-object v5, v3

    .line 209
    :try_start_3
    check-cast v5, Lf60/hp;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 210
    .line 211
    invoke-virtual {v4}, Lq00/j;->G()V

    .line 212
    .line 213
    .line 214
    instance-of v0, v5, Lf60/hm;

    .line 215
    .line 216
    if-eqz v0, :cond_8

    .line 217
    .line 218
    if-eqz v6, :cond_7

    .line 219
    .line 220
    move-object v0, v5

    .line 221
    check-cast v0, Lf60/hm;

    .line 222
    .line 223
    iget-object v3, v0, Lf60/hm;->B:Lf88/jm;

    .line 224
    .line 225
    iput-object p1, p4, Le37/b1;->CP:Ljava/lang/Object;

    .line 226
    .line 227
    iput-object p2, p4, Le37/b1;->CM:Ljava/lang/Object;

    .line 228
    .line 229
    iput-object v8, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 230
    .line 231
    iput-object v5, p4, Le37/b1;->CN:Ljava/lang/Object;

    .line 232
    .line 233
    iput-boolean p3, p4, Le37/b1;->CH:Z

    .line 234
    .line 235
    const/4 v0, 0x3

    .line 236
    iput-byte v0, p4, Le37/b1;->CL:B

    .line 237
    .line 238
    new-instance v0, Ld98/n9;

    .line 239
    .line 240
    const/16 v1, 0x1a

    .line 241
    .line 242
    invoke-direct {v0, p0, p4, v1}, Ld98/n9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 243
    .line 244
    .line 245
    invoke-static {v6, v3, v0}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->F(Lf78/b2;Lf88/jm;Ld98/n9;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    if-eq v3, v7, :cond_a

    .line 250
    .line 251
    :goto_2
    check-cast v3, Ljava/lang/Boolean;

    .line 252
    .line 253
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-ne v0, v10, :cond_7

    .line 258
    .line 259
    const/4 v8, 0x1

    .line 260
    :cond_7
    if-eqz v8, :cond_8

    .line 261
    .line 262
    iput-object v9, p4, Le37/b1;->CP:Ljava/lang/Object;

    .line 263
    .line 264
    iput-object v9, p4, Le37/b1;->CM:Ljava/lang/Object;

    .line 265
    .line 266
    iput-object v9, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 267
    .line 268
    iput-object v9, p4, Le37/b1;->CN:Ljava/lang/Object;

    .line 269
    .line 270
    iput-boolean p3, p4, Le37/b1;->CH:Z

    .line 271
    .line 272
    const/4 v0, 0x4

    .line 273
    iput-byte v0, p4, Le37/b1;->CL:B

    .line 274
    .line 275
    invoke-virtual {p0, p1, p2, v9, p4}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->H(Ljava/lang/String;Lf88/mz;ZLp58/f;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    if-eq p0, v7, :cond_a

    .line 280
    .line 281
    return-object p0

    .line 282
    :cond_8
    return-object v5

    .line 283
    :catchall_2
    move-exception v0

    .line 284
    :goto_3
    invoke-virtual {v4}, Lq00/j;->G()V

    .line 285
    .line 286
    .line 287
    throw v0

    .line 288
    :cond_9
    iput-object v8, p4, Le37/b1;->CP:Ljava/lang/Object;

    .line 289
    .line 290
    iput-object p2, p4, Le37/b1;->CM:Ljava/lang/Object;

    .line 291
    .line 292
    iget-object v4, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->H:Lq00/k;

    .line 293
    .line 294
    iput-object v4, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 295
    .line 296
    iput-boolean p3, p4, Le37/b1;->CH:Z

    .line 297
    .line 298
    iput-byte v1, p4, Le37/b1;->CL:B

    .line 299
    .line 300
    invoke-virtual {v4, p4}, Lq00/j;->C(Lp58/f;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    if-eq v0, v7, :cond_a

    .line 305
    .line 306
    :goto_4
    :try_start_4
    iget-object v5, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->F:Lp58/k;

    .line 307
    .line 308
    new-instance v3, Lf52/b0;

    .line 309
    .line 310
    const/16 v0, 0x11

    .line 311
    .line 312
    invoke-direct {v3, p0, p2, v0}, Lf52/b0;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 313
    .line 314
    .line 315
    iput-object v8, p4, Le37/b1;->CP:Ljava/lang/Object;

    .line 316
    .line 317
    iput-object v8, p4, Le37/b1;->CM:Ljava/lang/Object;

    .line 318
    .line 319
    iput-object v4, p4, Le37/b1;->CJ:Ljava/lang/Object;

    .line 320
    .line 321
    iput-boolean p3, p4, Le37/b1;->CH:Z

    .line 322
    .line 323
    const/4 v0, 0x6

    .line 324
    iput-byte v0, p4, Le37/b1;->CL:B

    .line 325
    .line 326
    invoke-static {v5, v3, p4}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 330
    if-ne v3, v7, :cond_b

    .line 331
    .line 332
    :cond_a
    return-object v7

    .line 333
    :cond_b
    :goto_5
    :try_start_5
    check-cast v3, Lf60/hp;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 334
    .line 335
    invoke-virtual {v4}, Lq00/j;->G()V

    .line 336
    .line 337
    .line 338
    return-object v3

    .line 339
    :catchall_3
    move-exception v0

    .line 340
    :goto_6
    invoke-virtual {v4}, Lq00/j;->G()V

    .line 341
    .line 342
    .line 343
    throw v0

    .line 344
    :cond_c
    invoke-static {}, Lo80/k;->X()V

    .line 345
    .line 346
    .line 347
    return-object v8
.end method

.method public final H(Ljava/lang/String;Lf88/mz;ZLp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Le37/b1;

    const/16 v1, 0x8

    invoke-direct {v0, p0, p4, v1}, Le37/b1;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->G(Ljava/lang/String;Lf88/mz;ZLe37/b1;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final J(Ljava/lang/String;Lc84/fg;Lf74/m;)Ljava/lang/Object;
    .locals 10

    iget-object v3, p3, Lf74/m;->CG:Ljava/lang/Object;

    iget-boolean v0, p3, Lf74/m;->CJ:Z

    const-string v7, "none"

    sget-object v6, Lf60/hk;->CH:Lf60/hk;

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/bardhub/BardError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v4

    goto :goto_2

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    new-instance v8, Lc61/cr6;

    invoke-static {p1}, Lj77/z;->C1(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    new-instance v0, Lc61/d80;

    iget-wide v1, p2, Lc84/fg;->B:J

    iget v3, p2, Lc84/fg;->C:I

    iget-object v4, p2, Lc84/fg;->D:Ljava/lang/Integer;

    sget-object v5, Lq41/p;->CJ:Lq41/p;

    invoke-direct/range {v0 .. v5}, Lc61/d80;-><init>(JILjava/lang/Integer;Lq41/p;)V

    const/4 v1, 0x0

    const v2, 0xffee

    invoke-direct {v8, v9, v0, v1, v2}, Lc61/cr6;-><init>(Ljava/lang/String;Lc61/d80;Ljava/lang/String;I)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->B:Lf11/l;

    new-instance v0, Lk32/f5;

    invoke-direct {v0, p1}, Lk32/f5;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lf11/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld85/d;

    const/4 v1, 0x1

    iput-boolean v1, p3, Lf74/m;->CJ:Z

    invoke-interface {v0, v8, p3}, Ld85/d;->S(Lc61/cr6;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Lcom/anthropic/claude/bardhub/BardError; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v3, Lc61/cs0;

    iget-object v3, v3, Lc61/cs0;->CM:Lc61/d78;

    if-eqz v3, :cond_2

    iget-object v0, v3, Lc61/d78;->CJ:Lq41/p;

    invoke-virtual {v0}, Lq41/p;->L()I

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lq41/p;->B2()[B

    move-result-object v0

    iget-object v1, v3, Lc61/d78;->CK:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->B([BLjava/lang/String;)Lf60/hp;

    move-result-object v0
    :try_end_2
    .catch Lcom/anthropic/claude/bardhub/BardError; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object v0

    :cond_2
    :try_start_3
    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/sessions/HubSessionImageReader$NoPictureInAnswer;

    invoke-direct {v0}, Lcom/anthropic/claude/conversation/bardhub/sessions/HubSessionImageReader$NoPictureInAnswer;-><init>()V

    const-string v1, "empty"

    invoke-static {v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->D(Ljava/lang/Exception;Ljava/lang/String;)V
    :try_end_3
    .catch Lcom/anthropic/claude/bardhub/BardError; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    return-object v6

    :goto_1
    invoke-static {v0, v7}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->D(Ljava/lang/Exception;Ljava/lang/String;)V

    goto/16 :goto_3

    :catch_2
    move-exception v0

    throw v0

    :goto_2
    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {v4}, Lf70/v;->H(Ljava/lang/Throwable;)Li28/b;

    move-result-object v3

    sget-object v0, Lf88/jl;->CF:Lf88/jl;

    invoke-static {v4, v0}, Lf04/fs;->BZ(Ljava/lang/Throwable;Lf88/jl;)Lf88/jm;

    move-result-object v0

    const-string v5, "refused"

    if-eqz v0, :cond_3

    new-instance v6, Lf60/hm;

    invoke-direct {v6, v0}, Lf60/hm;-><init>(Lf88/jm;)V

    new-instance v0, Lg59/m;

    invoke-direct {v0, v5}, Lg59/m;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v3}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->C(Lg59/m;Li28/b;)V

    goto :goto_3

    :cond_3
    invoke-static {v4}, Lg59/q;->J(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_9

    sget-object v0, Li28/b;->CN:Li28/b;

    if-eq v3, v0, :cond_9

    sget-object v0, Li28/b;->K1:Li28/b;

    if-eq v3, v0, :cond_9

    sget-object v0, Li28/b;->CK:Li28/b;

    if-eq v3, v0, :cond_9

    instance-of v8, v4, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    sget-object v9, Li28/b;->CL:Li28/b;

    if-eqz v8, :cond_4

    if-ne v3, v9, :cond_4

    invoke-static {v4}, Lf70/v;->BF(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "cowork_session_not_enabled"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, Lg59/m;

    invoke-direct {v0, v5}, Lg59/m;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v3}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->C(Lg59/m;Li28/b;)V

    goto :goto_3

    :cond_4
    if-eqz v8, :cond_5

    if-ne v3, v9, :cond_5

    new-instance v0, Lg59/m;

    const-string v1, "not found"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v3}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->C(Lg59/m;Li28/b;)V

    sget-object v6, Lf60/hl;->CH:Lf60/hl;

    goto :goto_3

    :cond_5
    if-eqz v8, :cond_7

    sget-object v0, Li28/b;->CM:Li28/b;

    if-eq v3, v0, :cond_6

    sget-object v0, Li28/b;->CP:Li28/b;

    if-eq v3, v0, :cond_6

    invoke-static {v4}, Lf70/v;->BM(Ljava/lang/Throwable;)Lf60/hr;

    move-result-object v0

    if-eqz v0, :cond_7

    :cond_6
    new-instance v0, Lg59/m;

    invoke-direct {v0, v5}, Lg59/m;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v3}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->C(Lg59/m;Li28/b;)V

    goto :goto_3

    :cond_7
    if-eqz v3, :cond_8

    iget-object v7, v3, Li28/b;->CF:Ljava/lang/String;

    :cond_8
    invoke-static {v4, v7}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->D(Ljava/lang/Exception;Ljava/lang/String;)V

    :cond_9
    :goto_3
    return-object v6
.end method

.method public final K(Ljava/lang/String;Lf74/m;)Ljava/lang/Object;
    .locals 10

    iget-object v3, p2, Lf74/m;->CG:Ljava/lang/Object;

    iget-boolean v0, p2, Lf74/m;->CJ:Z

    sget-object v7, Lf60/hk;->CH:Lf60/hk;

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->C:Lf62/c0;

    invoke-virtual {v0}, Lf62/c0;->invoke()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Li22/k;

    sget-object v0, Li22/bh;->CF:Li22/bh;

    const-string v1, "issued/session-picture"

    new-instance v3, Li22/m;

    invoke-direct {v3, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    iput-object p1, v3, Li22/m;->D:Ljava/lang/String;

    const/4 v1, 0x1

    iput-boolean v1, v3, Li22/m;->Q:Z

    iput-boolean v1, v3, Li22/m;->P:Z

    invoke-virtual {v3}, Li22/m;->C()Li22/n;

    move-result-object v9

    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/sessions/b;

    const-string v4, ""

    const-string v5, "d7193697f432"

    move-object v2, p0

    const/4 v3, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    iput-boolean v1, p2, Lf74/m;->CJ:Z

    invoke-virtual {v8, v9, v0, p2}, Li22/k;->G(Li22/n;Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v3, Ld27/g;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    instance-of v0, v3, Ld27/f;

    if-eqz v0, :cond_2

    check-cast v3, Ld27/f;

    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Lf60/hp;

    return-object v0

    :cond_2
    instance-of v0, v3, Ld27/b;

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    move-object v0, v3

    check-cast v0, Ld27/b;

    iget v0, v0, Ld27/b;->CF:I

    const/16 v1, 0x194

    if-ne v0, v1, :cond_3

    new-instance v0, Lg59/m;

    const-string v1, "not found"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->C(Lg59/m;Li28/b;)V

    sget-object v0, Lf60/hl;->CH:Lf60/hl;

    return-object v0

    :cond_3
    instance-of v0, v3, Ld27/d;

    if-eqz v0, :cond_4

    return-object v7

    :cond_4
    invoke-static {}, Lo80/k;->X()V

    return-object v2

    :goto_1
    const-string v1, "link"

    invoke-static {v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sessions/c;->D(Ljava/lang/Exception;Ljava/lang/String;)V

    return-object v7

    :catch_1
    move-exception v0

    throw v0
.end method
