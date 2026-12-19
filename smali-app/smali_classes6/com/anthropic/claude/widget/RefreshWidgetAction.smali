.class public final Lcom/anthropic/claude/widget/RefreshWidgetAction;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/b;
.implements Lg16/p;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static C(Lu6/m;Lu5/h;Lk88/db;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v3, p2, Lk88/db;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    iget-boolean v1, p2, Lk88/db;->CH:Z

    .line 4
    .line 5
    sget-object v6, Lp51/b2;->B:Lp51/b2;

    .line 6
    .line 7
    sget-object v0, Lg59/z;->CG:Lg59/z;

    .line 8
    .line 9
    const/4 v10, 0x1

    .line 10
    const/4 v11, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v9, p2, Lk88/db;->CK:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v9, Lk88/fv;

    .line 16
    .line 17
    iget-object p1, p2, Lk88/db;->CJ:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Lu5/h;

    .line 20
    .line 21
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    goto/16 :goto_2

    .line 27
    .line 28
    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lg16/p;->J()Lg16/m;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lg16/m;->J()Lg16/b2;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-class v2, Lk88/fv;

    .line 40
    .line 41
    invoke-virtual {v1, v2, v11}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    check-cast v9, Lk88/fv;

    .line 46
    .line 47
    if-nez v9, :cond_1

    .line 48
    .line 49
    sget-object v1, Lg59/b1;->B:Lg59/b1;

    .line 50
    .line 51
    new-array v2, v11, [Lg59/b2;

    .line 52
    .line 53
    const-string v1, "Widget refresh tapped with no refresher bound"

    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    const/4 v4, 0x0

    .line 57
    const/16 v5, 0x38

    .line 58
    .line 59
    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    .line 60
    .line 61
    .line 62
    return-object v6

    .line 63
    :cond_1
    :try_start_1
    invoke-static {}, Lg16/p;->J()Lg16/m;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, Lg16/m;->J()Lg16/b2;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const-class v2, Lk88/c3;

    .line 72
    .line 73
    invoke-virtual {v1, v2, v11}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Lk88/c3;

    .line 78
    .line 79
    iput-object p1, p2, Lk88/db;->CJ:Ljava/lang/Object;

    .line 80
    .line 81
    iput-object v9, p2, Lk88/db;->CK:Ljava/lang/Object;

    .line 82
    .line 83
    iput-boolean v10, p2, Lk88/db;->CH:Z

    .line 84
    .line 85
    const-string v4, "widget_show_refreshing"

    .line 86
    .line 87
    const-string v5, "Failed to show a widget refreshing"

    .line 88
    .line 89
    new-instance v7, Lk88/n;

    .line 90
    .line 91
    const/4 v1, 0x3

    .line 92
    invoke-direct {v7, v3, p0, v1}, Lk88/n;-><init>(Lk88/c3;Lu6/m;B)V

    .line 93
    .line 94
    .line 95
    move-object v8, p2

    .line 96
    invoke-virtual/range {v3 .. v8}, Lk88/c3;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lp69/g;Lp58/f;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 100
    sget-object v2, Lp59/b;->CF:Lp59/b;

    .line 101
    .line 102
    if-eq v1, v2, :cond_2

    .line 103
    .line 104
    move-object v1, v6

    .line 105
    :cond_2
    if-ne v1, v2, :cond_3

    .line 106
    .line 107
    return-object v2

    .line 108
    :cond_3
    :goto_0
    check-cast v9, Lk88/fm;

    .line 109
    .line 110
    invoke-virtual {v9}, Lk88/fm;->C()V

    .line 111
    .line 112
    .line 113
    invoke-static {}, Lg16/p;->J()Lg16/m;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v1}, Lg16/m;->J()Lg16/b2;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const-class v2, Lc68/b1;

    .line 122
    .line 123
    invoke-virtual {v1, v2, v11}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    check-cast v3, Lc68/b1;

    .line 128
    .line 129
    const-class v1, Lg62/c;

    .line 130
    .line 131
    invoke-static {v1, v11}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    check-cast v1, Lg62/c;

    .line 136
    .line 137
    new-instance v4, Lj82/fw;

    .line 138
    .line 139
    new-instance v1, Lk84/b5;

    .line 140
    .line 141
    const/16 v2, 0x9

    .line 142
    .line 143
    invoke-direct {v1, p1, v2}, Lk84/b5;-><init>(Ljava/lang/Object;B)V

    .line 144
    .line 145
    .line 146
    new-instance v2, Lk88/kv;

    .line 147
    .line 148
    invoke-direct {v2, p1, v11}, Lk88/kv;-><init>(Lu5/h;B)V

    .line 149
    .line 150
    .line 151
    new-instance v5, Lk88/kv;

    .line 152
    .line 153
    invoke-direct {v5, p1, v10}, Lk88/kv;-><init>(Lu5/h;B)V

    .line 154
    .line 155
    .line 156
    invoke-direct {v4, v1, v2, v5}, Lj82/fw;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v4}, Lk88/f8;->B9(Lj82/fw;)Lc70/x2;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    const-string v1, "tapped"

    .line 164
    .line 165
    const-string v2, "widget_analytics"

    .line 166
    .line 167
    move-object v8, v0

    .line 168
    const/4 p0, 0x0

    .line 169
    if-nez v4, :cond_4

    .line 170
    .line 171
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    const-string v9, "Widget analytics failed (tapped): refresh tap carried no readable attribution"

    .line 180
    .line 181
    const/4 v10, 0x0

    .line 182
    const/4 v12, 0x0

    .line 183
    const/16 p1, 0xf8

    .line 184
    .line 185
    invoke-static/range {v7 .. v14}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    .line 186
    .line 187
    .line 188
    return-object v6

    .line 189
    :cond_4
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    :try_start_2
    invoke-static {v3, v4}, Lc68/m;->H(Lc68/b1;Lc70/p;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 198
    .line 199
    .line 200
    goto :goto_1

    .line 201
    :catch_0
    move-exception v10

    .line 202
    invoke-static {v10}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    const-string v2, "Widget analytics failed (tapped) ("

    .line 207
    .line 208
    const-string v3, ")"

    .line 209
    .line 210
    invoke-static {v2, v1, v3}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v9

    .line 214
    sget-object v12, Lp52/bb;->CF:Lp52/bb;

    .line 215
    .line 216
    const/16 p1, 0xa8

    .line 217
    .line 218
    invoke-static/range {v7 .. v14}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    .line 219
    .line 220
    .line 221
    :goto_1
    return-object v6

    .line 222
    :catch_1
    move-exception v0

    .line 223
    throw v0

    .line 224
    :catchall_1
    move-exception v0

    .line 225
    :goto_2
    check-cast v9, Lk88/fm;

    .line 226
    .line 227
    invoke-virtual {v9}, Lk88/fm;->C()V

    .line 228
    .line 229
    .line 230
    throw v0
.end method


# virtual methods
.method public final B(Landroid/content/Context;Lu6/m;Lu5/h;Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lk88/db;

    check-cast p4, Lp60/l;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p4, v1}, Lk88/db;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-static {p2, p3, v0}, Lcom/anthropic/claude/widget/RefreshWidgetAction;->C(Lu6/m;Lu5/h;Lk88/db;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
