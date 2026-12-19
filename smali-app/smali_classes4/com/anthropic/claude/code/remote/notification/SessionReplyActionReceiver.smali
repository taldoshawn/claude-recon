.class public final Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic CN:I


# instance fields
.field public final CF:Lp51/h;

.field public final CG:Lp51/h;

.field public final CH:Lp51/h;

.field public final CJ:Lp51/h;

.field public final CK:Lp51/h;

.field public final CL:Lp51/h;

.field public final CM:Lp51/h;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    new-instance v0, Lf24/d;

    const/4 v1, 0x7

    invoke-direct {v0, p0, v1}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CF:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x8

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CG:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x9

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CH:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0xa

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CJ:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0xb

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CK:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0xc

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CL:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0xd

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CM:Lp51/h;

    return-void
.end method

.method public static final C(Landroid/content/Context;Lp70/b5;Landroid/os/Handler;Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;Landroid/content/Intent;Lf24/w;ZLd59/m;Landroid/content/BroadcastReceiver$PendingResult;)V
    .locals 7

    move-object v3, p2

    invoke-static {p0}, Lg14/g;->C(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p1, Lp70/b5;->CF:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p1, Lp70/b5;->CF:I

    const/16 v1, 0xf

    if-ge v0, v1, :cond_0

    new-instance v0, Lf24/s;

    move-object v1, p0

    move-object v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move p0, p6

    move-object p1, p7

    move-object p2, p8

    const/4 p3, 0x1

    invoke-direct/range {v0 .. v10}, Lf24/s;-><init>(Landroid/content/Context;Lp70/b5;Landroid/os/Handler;Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;Landroid/content/Intent;Lf24/w;ZLd59/m;Landroid/content/BroadcastReceiver$PendingResult;B)V

    const-wide/16 v1, 0x64

    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :cond_0
    move-object p2, p3

    move-object p3, p0

    invoke-virtual/range {p2 .. p8}, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->D(Landroid/content/Context;Landroid/content/Intent;Lf24/w;ZLd59/m;Landroid/content/BroadcastReceiver$PendingResult;)V

    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;Landroid/content/Intent;Ld59/m;)V
    .locals 12

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "com.anthropic.claude.action.SESSION_REPLY"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v9, "com.anthropic.claude.action.SESSION_QUESTION_REPLY"

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0, v9}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    const-string v0, "com.anthropic.claude.intent.extra.NOTIFICATION_ID"

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-static {p2, v0, v1}, Lg28/c;->H(Landroid/content/Intent;Ljava/lang/String;I)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const-string v0, "com.anthropic.claude.intent.extra.SESSION_ID"

    .line 34
    .line 35
    invoke-static {p2, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    :cond_1
    const-string v0, "com.anthropic.claude.intent.extra.ACCOUNT_ID"

    .line 43
    .line 44
    invoke-static {p2, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    :cond_2
    const-string v0, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    .line 52
    .line 53
    invoke-static {p2, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    if-nez v4, :cond_3

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    :cond_3
    const-string v0, "com.anthropic.claude.intent.extra.FEATURE_CATEGORY"

    .line 61
    .line 62
    invoke-static {p2, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    const-string v0, "com.anthropic.claude.intent.extra.CCR_NOTIF_TRACE_ID"

    .line 67
    .line 68
    invoke-static {p2, v0}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {v0, v9}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    const/4 v7, 0x0

    .line 81
    if-eqz v0, :cond_7

    .line 82
    .line 83
    sget-object v0, Lg42/v;->JX:Lq14/w;

    .line 84
    .line 85
    const-string v0, "com.anthropic.claude.intent.extra.CCR_REQUEST_ID"

    .line 86
    .line 87
    invoke-static {p2, v0}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v10

    .line 91
    const-string v0, "com.anthropic.claude.intent.extra.CCR_TOOL_USE_ID"

    .line 92
    .line 93
    invoke-static {p2, v0}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    const-string v0, "com.anthropic.claude.intent.extra.CCR_QUESTIONS"

    .line 98
    .line 99
    invoke-static {p2, v0}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    const/4 v0, 0x0

    .line 104
    if-eqz v7, :cond_6

    .line 105
    .line 106
    const/16 v0, 0x40

    .line 107
    .line 108
    invoke-static {v7, v0}, Lc92/bb;->K(Ljava/lang/String;I)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_4

    .line 113
    .line 114
    const/4 v0, 0x0

    .line 115
    goto :goto_1

    .line 116
    :cond_4
    :try_start_0
    sget-object v8, Lg42/v;->JX:Lq14/w;

    .line 117
    .line 118
    iget-object v0, v8, Lq14/c;->C:Lb64/q;

    .line 119
    .line 120
    sget-object v0, Lq14/f;->Companion:Lq14/d;

    .line 121
    .line 122
    invoke-virtual {v0}, Lq14/d;->serializer()Lq09/d;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    check-cast v0, Lq09/c;

    .line 127
    .line 128
    invoke-virtual {v8, v0, v7}, Lq14/c;->B(Lq09/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    goto :goto_0

    .line 133
    :catchall_0
    move-exception v7

    .line 134
    new-instance v0, Lp51/l;

    .line 135
    .line 136
    invoke-direct {v0, v7}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    :goto_0
    instance-of v7, v0, Lp51/l;

    .line 140
    .line 141
    if-eqz v7, :cond_5

    .line 142
    .line 143
    const/4 v0, 0x0

    .line 144
    :cond_5
    :goto_1
    check-cast v0, Lq14/f;

    .line 145
    .line 146
    :cond_6
    invoke-static {v10, v11, v0}, Lf07/b3;->B6(Ljava/lang/String;Ljava/lang/String;Lq14/f;)Lg42/v;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    :cond_7
    const-string v0, "com.anthropic.claude.intent.extra.COWORK_SESSION"

    .line 151
    .line 152
    const/4 v8, 0x0

    .line 153
    invoke-static {p2, v0, v8}, Lg28/c;->D(Landroid/content/Intent;Ljava/lang/String;Z)Z

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-static {v0, v9}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v9

    .line 165
    new-instance v0, Lf24/w;

    .line 166
    .line 167
    invoke-direct/range {v0 .. v9}, Lf24/w;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lg42/v;ZZ)V

    .line 168
    .line 169
    .line 170
    :try_start_1
    invoke-static {p2}, Lp4/bv;->D(Landroid/content/Intent;)I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    const/4 v2, 0x1

    .line 175
    if-eq v1, v2, :cond_8

    .line 176
    .line 177
    const/4 v2, 0x0

    .line 178
    :cond_8
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 179
    .line 180
    .line 181
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 182
    goto :goto_2

    .line 183
    :catchall_1
    move-exception v1

    .line 184
    new-instance v3, Lp51/l;

    .line 185
    .line 186
    invoke-direct {v3, v1}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    :goto_2
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 190
    .line 191
    instance-of v2, v3, Lp51/l;

    .line 192
    .line 193
    if-eqz v2, :cond_9

    .line 194
    .line 195
    move-object v3, v1

    .line 196
    :cond_9
    check-cast v3, Ljava/lang/Boolean;

    .line 197
    .line 198
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 199
    .line 200
    .line 201
    move-result v8

    .line 202
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    .line 203
    .line 204
    .line 205
    move-result-object v10

    .line 206
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 207
    .line 208
    move-object v6, p2

    .line 209
    move-object v7, v0

    .line 210
    move-object v9, p3

    .line 211
    const/16 v2, 0x1f

    .line 212
    .line 213
    if-lt v1, v2, :cond_a

    .line 214
    .line 215
    iget-object v1, v0, Lf24/w;->J:Lg42/v;

    .line 216
    .line 217
    if-eqz v1, :cond_a

    .line 218
    .line 219
    if-eqz v8, :cond_a

    .line 220
    .line 221
    invoke-static {p1}, Lg14/g;->C(Landroid/content/Context;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_a

    .line 226
    .line 227
    new-instance v4, Landroid/os/Handler;

    .line 228
    .line 229
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-direct {v4, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 234
    .line 235
    .line 236
    new-instance v3, Lp70/b5;

    .line 237
    .line 238
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 239
    .line 240
    .line 241
    new-instance v1, Lf24/s;

    .line 242
    .line 243
    move-object v2, p1

    .line 244
    move-object v5, p0

    .line 245
    const/4 v11, 0x0

    .line 246
    invoke-direct/range {v1 .. v11}, Lf24/s;-><init>(Landroid/content/Context;Lp70/b5;Landroid/os/Handler;Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;Landroid/content/Intent;Lf24/w;ZLd59/m;Landroid/content/BroadcastReceiver$PendingResult;B)V

    .line 247
    .line 248
    .line 249
    const-wide/16 v2, 0x64

    .line 250
    .line 251
    invoke-virtual {v4, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :cond_a
    move-object v4, p0

    .line 256
    move-object v5, p1

    .line 257
    invoke-virtual/range {v4 .. v10}, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->D(Landroid/content/Context;Landroid/content/Intent;Lf24/w;ZLd59/m;Landroid/content/BroadcastReceiver$PendingResult;)V

    .line 258
    .line 259
    .line 260
    return-void
.end method

.method public final D(Landroid/content/Context;Landroid/content/Intent;Lf24/w;ZLd59/m;Landroid/content/BroadcastReceiver$PendingResult;)V
    .locals 10

    move-object v9, p2

    move-object/from16 p2, p6

    move-object/from16 p6, p5

    move p5, p4

    new-instance v8, Lf15/fc;

    invoke-direct {v8, p0, p1, p3}, Lf15/fc;-><init>(Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;Landroid/content/Context;Lf24/w;)V

    :try_start_0
    new-instance p4, Lf15/fc;

    iget-object v3, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CF:Lp51/h;

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CJ:Lp51/h;

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CH:Lp51/h;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->CG:Lp51/h;

    invoke-direct {p4, v3, v0, v1, p0}, Lf15/fc;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lf20/dp;

    const-string v4, ""

    const-string v5, "30bafcf6a06b"

    move-object v2, p1

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x5

    invoke-direct/range {v0 .. v7}, Lf20/dp;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v7, Lf16/c69;

    const/16 v1, 0x14

    invoke-direct {v7, v9, v1}, Lf16/c69;-><init>(Ljava/lang/Object;B)V

    new-instance v9, Le71/d8;

    const/4 v1, 0x3

    invoke-direct {v9, p1, v1}, Le71/d8;-><init>(Landroid/content/Context;B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    new-instance p0, Le71/d8;

    const/4 v1, 0x4

    invoke-direct {p0, p1, v1}, Le71/d8;-><init>(Landroid/content/Context;B)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object v2, p4

    move-object v3, p3

    move v4, p5

    move-object/from16 v5, p6

    move-object v6, v0

    :try_start_2
    invoke-virtual/range {v2 .. v10}, Lf15/fc;->C(Lf24/w;ZLd59/m;Lf20/dp;Lf16/c69;Lf15/fc;Le71/d8;Le71/d8;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    new-instance v0, Lf16/c69;

    const/16 v2, 0x15

    invoke-direct {v0, p2, v2}, Lf16/c69;-><init>(Ljava/lang/Object;B)V

    :goto_0
    invoke-virtual {v8, v0}, Lf15/fc;->CP(Lp69/b;)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v3

    goto :goto_2

    :catchall_1
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v3

    goto :goto_2

    :catch_2
    move-exception v3

    goto :goto_2

    :goto_1
    new-instance v1, Lf16/c69;

    const/16 v3, 0x15

    invoke-direct {v1, p2, v3}, Lf16/c69;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v1}, Lf15/fc;->CP(Lp69/b;)V

    throw v0

    :goto_2
    :try_start_3
    sget-object v0, Lg42/bd;->B:Ljava/lang/Object;

    iget p3, p3, Lf24/w;->B:I

    invoke-static {p1, p3}, Lg42/bd;->N(Landroid/content/Context;I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    :try_start_4
    new-instance v0, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v1, "SessionReplyReceiver: unhandled"

    invoke-direct {v0, v1, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v1, 0x0

    const/4 v2, 0x7

    invoke-static {v0, v1, v1, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :catchall_3
    new-instance v0, Lf16/c69;

    const/16 v2, 0x15

    invoke-direct {v0, p2, v2}, Lf16/c69;-><init>(Ljava/lang/Object;B)V

    goto :goto_0
.end method

.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    sget-object v0, Ld59/m;->CF:Ld59/m;

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/code/remote/notification/SessionReplyActionReceiver;->B(Landroid/content/Context;Landroid/content/Intent;Ld59/m;)V

    return-void
.end method
