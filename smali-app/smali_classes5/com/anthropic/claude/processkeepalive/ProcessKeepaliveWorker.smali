.class public final Lcom/anthropic/claude/processkeepalive/ProcessKeepaliveWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld62/w;

    check-cast p1, Lb70/j;

    const/16 v1, 0xe

    invoke-direct {v0, p0, p1, v1}, Ld62/w;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/processkeepalive/ProcessKeepaliveWorker;->L(Ld62/w;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Ld62/w;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    .line 2
    .line 3
    iget-object v10, v0, Landroidx/work/WorkerParameters;->C:Lc08/h;

    .line 4
    .line 5
    iget v8, v0, Landroidx/work/WorkerParameters;->F:I

    .line 6
    .line 7
    iget-object v5, p1, Ld62/w;->CH:Ljava/lang/Object;

    .line 8
    .line 9
    iget-boolean v3, p1, Ld62/w;->CJ:Z

    .line 10
    .line 11
    const-string v11, "ProcessKeepaliveWorker: stopped before cap, not by the app"

    .line 12
    .line 13
    const-string v6, "Log"

    .line 14
    .line 15
    const-string v12, "held_ms"

    .line 16
    .line 17
    const-string v13, "stop_reason"

    .line 18
    .line 19
    const-string v9, "attempt"

    .line 20
    .line 21
    iget-object v7, p0, Lc08/b0;->CH:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    iget-wide v3, p1, Ld62/w;->CG:J

    .line 26
    .line 27
    :try_start_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v10

    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    const-string v0, "enqueuing_process_start"

    .line 38
    .line 39
    const-wide/16 v1, -0x1

    .line 40
    .line 41
    invoke-virtual {v10, v0, v1, v2}, Lc08/h;->F(Ljava/lang/String;J)J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    invoke-static {}, Landroid/os/Process;->getStartElapsedRealtime()J

    .line 46
    .line 47
    .line 48
    move-result-wide v2

    .line 49
    cmp-long v0, v0, v2

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    new-array v0, v0, [Lg59/b2;

    .line 57
    .line 58
    const-string v1, "ProcessKeepaliveWorker: process restarted since enqueue, bailing"

    .line 59
    .line 60
    invoke-static {v1, v0, v6}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lc08/z;->C()Lc08/x;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    return-object v0

    .line 68
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 69
    .line 70
    .line 71
    move-result-wide v3

    .line 72
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 73
    .line 74
    new-instance v0, Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-direct {v0, v8}, Ljava/lang/Integer;-><init>(I)V

    .line 77
    .line 78
    .line 79
    new-instance v1, Lg59/b2;

    .line 80
    .line 81
    invoke-direct {v1, v9, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    filled-new-array {v1}, [Lg59/b2;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const-string v1, "ProcessKeepaliveWorker: holding"

    .line 89
    .line 90
    invoke-static {v1, v0, v6}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :try_start_1
    const-string v0, "releases_at_enqueue"

    .line 94
    .line 95
    const/4 v1, -0x1

    .line 96
    invoke-virtual {v10, v0, v1}, Lc08/h;->D(Ljava/lang/String;I)I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    sget-wide v1, Li71/r;->B:J

    .line 101
    .line 102
    new-instance v5, Li71/s;

    .line 103
    .line 104
    invoke-direct {v5, v0}, Li71/s;-><init>(I)V

    .line 105
    .line 106
    .line 107
    iput-wide v3, p1, Ld62/w;->CG:J

    .line 108
    .line 109
    const/4 v0, 0x1

    .line 110
    iput-boolean v0, p1, Ld62/w;->CJ:Z

    .line 111
    .line 112
    invoke-static {v1, v2, v5, p1}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 116
    sget-object v0, Lp59/b;->CF:Lp59/b;

    .line 117
    .line 118
    if-ne v5, v0, :cond_2

    .line 119
    .line 120
    return-object v0

    .line 121
    :cond_2
    :goto_0
    :try_start_2
    check-cast v5, Ljava/lang/Integer;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 122
    .line 123
    invoke-virtual {p0}, Lc08/b0;->F()Z

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    if-eqz p0, :cond_3

    .line 128
    .line 129
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 130
    .line 131
    const/16 v1, 0x1f

    .line 132
    .line 133
    if-lt v0, v1, :cond_3

    .line 134
    .line 135
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    const/4 v1, 0x1

    .line 140
    if-eq v0, v1, :cond_3

    .line 141
    .line 142
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 143
    .line 144
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    new-instance v1, Ljava/lang/Integer;

    .line 149
    .line 150
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 151
    .line 152
    .line 153
    new-instance v5, Lg59/b2;

    .line 154
    .line 155
    invoke-direct {v5, v13, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    new-instance v0, Ljava/lang/Integer;

    .line 159
    .line 160
    invoke-direct {v0, v8}, Ljava/lang/Integer;-><init>(I)V

    .line 161
    .line 162
    .line 163
    new-instance v7, Lg59/b2;

    .line 164
    .line 165
    invoke-direct {v7, v9, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 169
    .line 170
    .line 171
    move-result-wide v0

    .line 172
    sub-long/2addr v0, v3

    .line 173
    new-instance v2, Ljava/lang/Long;

    .line 174
    .line 175
    invoke-direct {v2, v0, v1}, Ljava/lang/Long;-><init>(J)V

    .line 176
    .line 177
    .line 178
    new-instance v0, Lg59/b2;

    .line 179
    .line 180
    invoke-direct {v0, v12, v2}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    filled-new-array {v5, v7, v0}, [Lg59/b2;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-static {v11, v0, v6}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    :cond_3
    invoke-static {}, Lc08/z;->C()Lc08/x;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    return-object v0

    .line 195
    :goto_1
    invoke-virtual {p0}, Lc08/b0;->F()Z

    .line 196
    .line 197
    .line 198
    move-result p0

    .line 199
    if-eqz p0, :cond_4

    .line 200
    .line 201
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 202
    .line 203
    const/16 v1, 0x1f

    .line 204
    .line 205
    if-lt v0, v1, :cond_4

    .line 206
    .line 207
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    const/4 v1, 0x1

    .line 212
    if-eq v0, v1, :cond_4

    .line 213
    .line 214
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 215
    .line 216
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    new-instance v1, Ljava/lang/Integer;

    .line 221
    .line 222
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 223
    .line 224
    .line 225
    new-instance v5, Lg59/b2;

    .line 226
    .line 227
    invoke-direct {v5, v13, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    new-instance v0, Ljava/lang/Integer;

    .line 231
    .line 232
    invoke-direct {v0, v8}, Ljava/lang/Integer;-><init>(I)V

    .line 233
    .line 234
    .line 235
    new-instance v7, Lg59/b2;

    .line 236
    .line 237
    invoke-direct {v7, v9, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 241
    .line 242
    .line 243
    move-result-wide v0

    .line 244
    sub-long/2addr v0, v3

    .line 245
    new-instance v2, Ljava/lang/Long;

    .line 246
    .line 247
    invoke-direct {v2, v0, v1}, Ljava/lang/Long;-><init>(J)V

    .line 248
    .line 249
    .line 250
    new-instance v0, Lg59/b2;

    .line 251
    .line 252
    invoke-direct {v0, v12, v2}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    filled-new-array {v5, v7, v0}, [Lg59/b2;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-static {v11, v0, v6}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    :cond_4
    throw v10
.end method
