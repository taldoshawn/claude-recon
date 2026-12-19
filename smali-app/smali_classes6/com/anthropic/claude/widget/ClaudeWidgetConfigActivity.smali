.class public final Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;
.super Lcom/anthropic/claude/ui/composeactivity/b;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic KJ:I


# instance fields
.field public final K5:Lp51/h;

.field public final K6:Lp51/h;

.field public final K7:Lp51/h;

.field public final K8:Lp51/h;

.field public final K9:Lp51/h;

.field public final KB:Lp51/h;

.field public final KC:Lp51/h;

.field public final KD:Lp51/h;

.field public final KF:Lp51/p;

.field public KG:Lk88/bd;

.field public KH:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lcom/anthropic/claude/ui/composeactivity/b;-><init>()V

    new-instance v0, Lk88/v;

    const/4 v1, 0x6

    invoke-direct {v0, p0, v1}, Lk88/v;-><init>(Lg16/p;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->K5:Lp51/h;

    new-instance v0, Lk88/v;

    const/4 v2, 0x7

    invoke-direct {v0, p0, v2}, Lk88/v;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->K6:Lp51/h;

    new-instance v0, Lk88/v;

    const/16 v2, 0x8

    invoke-direct {v0, p0, v2}, Lk88/v;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->K7:Lp51/h;

    new-instance v0, Lk88/v;

    const/16 v2, 0x9

    invoke-direct {v0, p0, v2}, Lk88/v;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->K8:Lp51/h;

    new-instance v0, Lk88/v;

    const/16 v2, 0xa

    invoke-direct {v0, p0, v2}, Lk88/v;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->K9:Lp51/h;

    new-instance v0, Lk88/v;

    const/16 v2, 0xb

    invoke-direct {v0, p0, v2}, Lk88/v;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->KB:Lp51/h;

    new-instance v0, Lk88/v;

    const/16 v2, 0xc

    invoke-direct {v0, p0, v2}, Lk88/v;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->KC:Lp51/h;

    new-instance v0, Lk88/v;

    const/16 v2, 0xd

    invoke-direct {v0, p0, v2}, Lk88/v;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->KD:Lp51/h;

    new-instance v0, Lk87/bj;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Lk87/bj;-><init>(Ljava/lang/Object;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->KF:Lp51/p;

    return-void
.end method


# virtual methods
.method public final K()V
    .locals 2

    .line 1
    const-class v0, Ld57/b3;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Ld57/b3;

    .line 9
    .line 10
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 14

    .line 1
    invoke-super {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lk56/n4;->P:Lk56/c2;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {p0, v2}, Lk56/c2;->J(Landroid/app/Activity;Z)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    const-string v0, "shown_seed"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    if-eqz v4, :cond_2

    .line 20
    .line 21
    const-string v0, "shown_seed_screen_key"

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    if-eqz v6, :cond_2

    .line 28
    .line 29
    sget-object v0, Lk88/fc;->CJ:Ljava/util/List;

    .line 30
    .line 31
    new-instance v5, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    array-length v7, v4

    .line 37
    const/4 v3, 0x0

    .line 38
    :goto_0
    if-ge v3, v7, :cond_1

    .line 39
    .line 40
    aget-object v0, v4, v3

    .line 41
    .line 42
    invoke-static {v0}, Lk88/c4;->J(Ljava/lang/String;)Lk88/fc;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    new-instance v1, Lk88/bd;

    .line 55
    .line 56
    invoke-direct {v1, v6, v5}, Lk88/bd;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    iput-object v1, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->KG:Lk88/bd;

    .line 60
    .line 61
    invoke-virtual {p0, v2}, Landroid/app/Activity;->setResult(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const/4 v13, 0x0

    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    const-string v1, "appWidgetId"

    .line 72
    .line 73
    invoke-static {v0, v1, v2}, Lg28/c;->H(Landroid/content/Intent;Ljava/lang/String;I)I

    .line 74
    .line 75
    .line 76
    move-result v13

    .line 77
    :cond_3
    if-nez v13, :cond_4

    .line 78
    .line 79
    :catch_0
    const/4 v8, 0x0

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    :try_start_0
    new-instance v0, Lu6/c6;

    .line 82
    .line 83
    invoke-direct {v0, p0}, Lu6/c6;-><init>(Landroid/content/Context;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v13}, Lu6/c6;->C(I)Lu6/m;

    .line 87
    .line 88
    .line 89
    move-result-object v8
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 90
    :goto_1
    if-nez v8, :cond_5

    .line 91
    .line 92
    sget-object v0, Lk56/n4;->P:Lk56/c2;

    .line 93
    .line 94
    invoke-static {p0}, Lk56/c2;->K(Landroid/app/Activity;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_5
    if-nez p1, :cond_6

    .line 102
    .line 103
    iget-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->KF:Lp51/p;

    .line 104
    .line 105
    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Lk88/f7;

    .line 110
    .line 111
    const-string v0, "widget_analytics"

    .line 112
    .line 113
    const-string v1, "config_viewed"

    .line 114
    .line 115
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    :try_start_1
    iget-object v1, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->K5:Lp51/h;

    .line 124
    .line 125
    invoke-interface {v1}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    check-cast v3, Lc68/b1;

    .line 130
    .line 131
    new-instance v1, Lc70/wv;

    .line 132
    .line 133
    const/4 v2, 0x2

    .line 134
    invoke-direct {v1, v2}, Lc70/wv;-><init>(B)V

    .line 135
    .line 136
    .line 137
    invoke-static {v3, v1}, Lc68/m;->H(Lc68/b1;Lc70/p;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 138
    .line 139
    .line 140
    goto :goto_4

    .line 141
    :catch_1
    move-exception v3

    .line 142
    goto :goto_2

    .line 143
    :catch_2
    move-exception v0

    .line 144
    goto :goto_3

    .line 145
    :goto_2
    invoke-static {v3}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    const-string v2, "Widget analytics failed (config_viewed) ("

    .line 150
    .line 151
    const-string v4, ")"

    .line 152
    .line 153
    invoke-static {v2, v1, v4}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    sget-object v1, Lg59/z;->CG:Lg59/z;

    .line 158
    .line 159
    sget-object v5, Lp52/bb;->CF:Lp52/bb;

    .line 160
    .line 161
    const/4 v4, 0x0

    .line 162
    const/4 v6, 0x0

    .line 163
    const/16 v7, 0xa8

    .line 164
    .line 165
    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    .line 166
    .line 167
    .line 168
    goto :goto_4

    .line 169
    :goto_3
    throw v0

    .line 170
    :cond_6
    :goto_4
    sget-object v0, Lk88/js;->CH:Lk88/h7;

    .line 171
    .line 172
    iget-object v1, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->K6:Lp51/h;

    .line 173
    .line 174
    invoke-interface {v1}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    check-cast v1, Lk88/d3;

    .line 179
    .line 180
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    sget-object v0, Lk90/b;->C:Lk90/b;

    .line 184
    .line 185
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    invoke-static {}, Lk90/b;->J()Lg21/h;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-static {v1, v0}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_7

    .line 197
    .line 198
    sget-object v9, Lk88/js;->CK:Lk88/js;

    .line 199
    .line 200
    goto :goto_5

    .line 201
    :cond_7
    sget-object v9, Lk88/js;->CJ:Lk88/js;

    .line 202
    .line 203
    :goto_5
    sget-object v0, Lk88/gd;->F:Lk88/gd;

    .line 204
    .line 205
    iget-object v0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->K7:Lp51/h;

    .line 206
    .line 207
    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    check-cast v0, Lk88/k3;

    .line 212
    .line 213
    invoke-static {v0}, Lk88/c4;->S(Lk88/k3;)Lk88/gd;

    .line 214
    .line 215
    .line 216
    move-result-object v10

    .line 217
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 225
    .line 226
    .line 227
    move-result v1

    .line 228
    const/4 v12, 0x4

    .line 229
    if-eqz v1, :cond_8

    .line 230
    .line 231
    const v1, 0x7f0c0009

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 235
    .line 236
    .line 237
    move-result v12

    .line 238
    :cond_8
    invoke-virtual {v9}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    iget-object v1, v10, Lk88/gd;->B:Ljava/util/Map;

    .line 243
    .line 244
    new-instance v3, Ljava/util/TreeMap;

    .line 245
    .line 246
    invoke-direct {v3, v1}, Ljava/util/TreeMap;-><init>(Ljava/util/Map;)V

    .line 247
    .line 248
    .line 249
    new-instance v1, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    const-string v0, ":"

    .line 258
    .line 259
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v11

    .line 269
    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    new-instance v6, Lk88/bj;

    .line 274
    .line 275
    move-object v7, p0

    .line 276
    invoke-direct/range {v6 .. v13}, Lk88/bj;-><init>(Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;Lu6/m;Lk88/js;Lk88/gd;Ljava/lang/String;II)V

    .line 277
    .line 278
    .line 279
    const/4 v1, 0x3

    .line 280
    const/4 v2, 0x0

    .line 281
    invoke-static {v0, v2, v2, v6, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 282
    .line 283
    .line 284
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 4

    invoke-super {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->onSaveInstanceState(Landroid/os/Bundle;)V

    iget-object p0, p0, Lcom/anthropic/claude/widget/ClaudeWidgetConfigActivity;->KG:Lk88/bd;

    if-eqz p0, :cond_1

    iget-object v0, p0, Lk88/bd;->C:Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk88/fc;

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    const-string v1, "shown_seed"

    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    const-string v0, "shown_seed_screen_key"

    iget-object v1, p0, Lk88/bd;->B:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method
