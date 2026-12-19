.class public final Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic CM:I


# instance fields
.field public final CF:Lp51/h;

.field public final CG:Lp51/h;

.field public final CH:Lp51/h;

.field public final CJ:Lp51/h;

.field public final CK:Lp51/h;

.field public final CL:Lp51/h;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    new-instance v0, Lh45/h;

    const/16 v1, 0x14

    invoke-direct {v0, p0, v1}, Lh45/h;-><init>(Lg16/p;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CF:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0x15

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CG:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0x16

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CH:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0x17

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CJ:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0x18

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CK:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0x19

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CL:Lp51/h;

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 9

    .line 1
    const-string v7, "com.anthropic.claude.intent.extra.ACCOUNT_ID"

    .line 2
    .line 3
    invoke-static {p2, v7}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v8, 0x2

    .line 9
    if-eqz v3, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CH:Lp51/h;

    .line 12
    .line 13
    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lg33/m;

    .line 18
    .line 19
    check-cast v0, Lh80/b1;

    .line 20
    .line 21
    invoke-virtual {v0, v3}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-boolean v0, v0, Lh80/b0;->C:Z

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CG:Lp51/h;

    .line 30
    .line 31
    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lg56/g;

    .line 36
    .line 37
    check-cast v0, Lg56/b9;

    .line 38
    .line 39
    invoke-virtual {v0}, Lg56/b9;->W()Ljava/util/LinkedHashSet;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0, v3}, Lz7/d;->B6(Ljava/util/LinkedHashSet;Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const/4 v5, 0x0

    .line 48
    if-nez v0, :cond_1

    .line 49
    .line 50
    :cond_0
    const/4 v5, 0x1

    .line 51
    :cond_1
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    iget-object v0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CK:Lp51/h;

    .line 56
    .line 57
    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    check-cast v4, Lg12/b;

    .line 62
    .line 63
    iget-object v0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CL:Lp51/h;

    .line 64
    .line 65
    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Lg12/j;

    .line 70
    .line 71
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    new-instance v1, Lh34/km;

    .line 76
    .line 77
    invoke-direct {v1, v5, p1, v3, p0}, Lh34/km;-><init>(ZLandroid/content/Context;Ljava/lang/String;Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v4, v0, v2, v1, v8}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, Ld79/v;

    .line 85
    .line 86
    const/4 v3, 0x3

    .line 87
    invoke-direct {v1, v6, v3}, Ld79/v;-><init>(Landroid/content/BroadcastReceiver$PendingResult;B)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    .line 91
    .line 92
    .line 93
    :cond_2
    const-string v0, "com.anthropic.claude.intent.extra.OPEN_DRAWER_TAB"

    .line 94
    .line 95
    invoke-static {p2, v0}, Lg28/c;->R(Landroid/content/Intent;Ljava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-nez v0, :cond_10

    .line 100
    .line 101
    const-string v0, "EXTRA_SHORTCUT_TYPE"

    .line 102
    .line 103
    invoke-static {p2, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    const-string v0, "EXTRA_ALREADY_PINNED"

    .line 108
    .line 109
    invoke-static {p2, v0, v2}, Lg28/c;->D(Landroid/content/Intent;Ljava/lang/String;Z)Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    new-instance v3, Lp52/d;

    .line 114
    .line 115
    sget-object v0, Lh69/m;->CL:Lp61/c;

    .line 116
    .line 117
    invoke-direct {v3, v0, v2}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    .line 118
    .line 119
    .line 120
    :cond_3
    invoke-virtual {v3}, Lp52/d;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    const/4 v5, 0x0

    .line 125
    if-eqz v0, :cond_4

    .line 126
    .line 127
    invoke-virtual {v3}, Lp52/d;->next()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    move-object v0, v5

    .line 132
    check-cast v0, Lh69/m;

    .line 133
    .line 134
    iget-object v0, v0, Lh69/m;->CF:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_3

    .line 141
    .line 142
    :cond_4
    check-cast v5, Lh69/m;

    .line 143
    .line 144
    const/4 v3, 0x0

    .line 145
    const/4 v4, 0x0

    .line 146
    if-nez v5, :cond_7

    .line 147
    .line 148
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 149
    .line 150
    const/4 v0, 0x0

    .line 151
    if-eqz v6, :cond_5

    .line 152
    .line 153
    invoke-static {v6}, Lf93/h;->C6(Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    if-nez v0, :cond_5

    .line 158
    .line 159
    const-string v0, "<redacted>"

    .line 160
    .line 161
    :cond_5
    const/4 v1, 0x0

    .line 162
    if-eqz v0, :cond_6

    .line 163
    .line 164
    new-instance v1, Lg59/m;

    .line 165
    .line 166
    invoke-direct {v1, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    :cond_6
    const-string v0, "pin_type"

    .line 170
    .line 171
    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    filled-new-array {v0}, [Lg59/b2;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    sget-object v0, Lg59/z;->CG:Lg59/z;

    .line 180
    .line 181
    const-string v1, "Home-screen pin confirmed with unknown shortcut type"

    .line 182
    .line 183
    const/16 v5, 0x38

    .line 184
    .line 185
    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    .line 186
    .line 187
    .line 188
    new-instance v0, Lc70/cg;

    .line 189
    .line 190
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 191
    .line 192
    .line 193
    move-result-object v6

    .line 194
    const/4 v1, 0x0

    .line 195
    const/4 v2, 0x1

    .line 196
    const/16 v5, 0x16

    .line 197
    .line 198
    invoke-direct/range {v0 .. v6}, Lc70/cg;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;)V

    .line 199
    .line 200
    .line 201
    goto :goto_0

    .line 202
    :cond_7
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    const/16 v5, 0x14

    .line 207
    .line 208
    if-eqz v0, :cond_c

    .line 209
    .line 210
    const/4 v1, 0x1

    .line 211
    if-eq v0, v1, :cond_a

    .line 212
    .line 213
    if-ne v0, v8, :cond_10

    .line 214
    .line 215
    new-instance v0, Lc70/cg;

    .line 216
    .line 217
    invoke-static {p2}, Lf89/t;->BG(Landroid/content/Intent;)Lh57/c;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    if-eqz v1, :cond_8

    .line 222
    .line 223
    iget-object v3, v1, Lh57/c;->B:Ljava/lang/String;

    .line 224
    .line 225
    if-nez v3, :cond_9

    .line 226
    .line 227
    :cond_8
    const/4 v3, 0x0

    .line 228
    :cond_9
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    const/4 v1, 0x0

    .line 233
    const/4 v2, 0x4

    .line 234
    const/16 v5, 0x12

    .line 235
    .line 236
    invoke-direct/range {v0 .. v6}, Lc70/cg;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;)V

    .line 237
    .line 238
    .line 239
    goto :goto_0

    .line 240
    :cond_a
    invoke-static {p2}, Lf89/p;->CB(Landroid/content/Intent;)Lh56/d;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    new-instance v0, Lc70/cg;

    .line 245
    .line 246
    const/4 v1, 0x0

    .line 247
    if-eqz v2, :cond_b

    .line 248
    .line 249
    iget-object v1, v2, Lh56/d;->CF:Ljava/lang/String;

    .line 250
    .line 251
    :cond_b
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 252
    .line 253
    .line 254
    move-result-object v6

    .line 255
    const/4 v2, 0x3

    .line 256
    invoke-direct/range {v0 .. v6}, Lc70/cg;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;)V

    .line 257
    .line 258
    .line 259
    goto :goto_0

    .line 260
    :cond_c
    invoke-static {p2}, Lf89/p;->CB(Landroid/content/Intent;)Lh56/d;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    new-instance v0, Lc70/cg;

    .line 265
    .line 266
    const/4 v1, 0x0

    .line 267
    if-eqz v2, :cond_d

    .line 268
    .line 269
    iget-object v1, v2, Lh56/d;->CF:Ljava/lang/String;

    .line 270
    .line 271
    :cond_d
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 272
    .line 273
    .line 274
    move-result-object v6

    .line 275
    const/4 v2, 0x2

    .line 276
    invoke-direct/range {v0 .. v6}, Lc70/cg;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Boolean;)V

    .line 277
    .line 278
    .line 279
    :goto_0
    iget-object p0, p0, Lcom/anthropic/claude/shortcut/ShortcutPinnedReceiver;->CF:Lp51/h;

    .line 280
    .line 281
    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    check-cast v3, Lc68/b1;

    .line 286
    .line 287
    invoke-static {p2, v7}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    if-eqz v1, :cond_e

    .line 292
    .line 293
    const-string v2, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    .line 294
    .line 295
    invoke-static {p2, v2}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object p2

    .line 299
    const/4 v2, 0x0

    .line 300
    if-eqz p2, :cond_f

    .line 301
    .line 302
    new-instance v2, Lc68/b9;

    .line 303
    .line 304
    invoke-direct {v2, v1, p2}, Lc68/b9;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    goto :goto_1

    .line 308
    :cond_e
    sget-object v2, Lc68/bc_;->CH:Lc68/bc_;

    .line 309
    .line 310
    :cond_f
    :goto_1
    if-nez v2, :cond_11

    .line 311
    .line 312
    :cond_10
    return-void

    .line 313
    :cond_11
    invoke-interface {v3, v0, v2}, Lc68/b1;->L(Lc70/p;Lc68/bd;)V

    .line 314
    .line 315
    .line 316
    return-void
.end method
