.class public abstract Lcom/anthropic/claude/app/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;Lp69/b;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x2690e57f

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p0, p3, p3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p2, p1, p3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    invoke-static {p2, v6}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_5

    .line 22
    .line 23
    sget-object v0, Lm4/bf;->C:Lh9/b0;

    .line 24
    .line 25
    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Landroid/content/Context;

    .line 30
    .line 31
    sget-object v0, Lk54/bd;->B:Lh9/b7;

    .line 32
    .line 33
    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Lk54/bc_;

    .line 38
    .line 39
    invoke-static {p2}, Lk54/l;->D(Lh9/m;)Lk54/k;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    iget-object v0, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->B:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v0}, Lk26/b8;->C(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v1, "/invites"

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    move-object v0, p0

    .line 56
    move-object v1, p1

    .line 57
    const/4 v9, 0x0

    .line 58
    if-eqz v2, :cond_0

    .line 59
    .line 60
    const v2, -0x8395965

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, v2}, Lh9/bf;->CD(I)V

    .line 64
    .line 65
    .line 66
    const-class v2, Lg37/j;

    .line 67
    .line 68
    invoke-static {v2, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Lg37/j;

    .line 73
    .line 74
    iget-object v3, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;->B:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {v2, v3}, Lf89/t;->BP(Lg37/j;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {p2, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-virtual {p2, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    or-int/2addr v2, v7

    .line 89
    invoke-virtual {p2, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    or-int/2addr v2, v7

    .line 94
    const/16 v7, 0x20

    .line 95
    .line 96
    invoke-static {v6, v7}, Lg51/r;->D(II)Z

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    or-int/2addr v2, v7

    .line 101
    new-instance v7, Lc18/t;

    .line 102
    .line 103
    invoke-direct {v7, v4, v3, v5, p1}, Lc18/t;-><init>(Landroid/content/Context;Ljava/lang/String;Lk54/bc_;Lp69/b;)V

    .line 104
    .line 105
    .line 106
    invoke-static {p2, v2, v7}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Lp69/b;

    .line 111
    .line 112
    and-int/lit8 v8, v6, 0x7e

    .line 113
    .line 114
    move-object v7, p2

    .line 115
    const/4 v3, 0x0

    .line 116
    const/4 v4, 0x0

    .line 117
    const/4 v5, 0x0

    .line 118
    const/4 v6, 0x0

    .line 119
    invoke-static/range {v0 .. v8}, Ld43/q;->B(Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;Lp69/b;Lp69/b;Lg37/j;Ld57/b3;Lg30/h;Ld37/n;Lh9/m;I)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p2, v9}, Lh9/bf;->Z(Z)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-eqz v0, :cond_6

    .line 130
    .line 131
    new-instance v1, Ld37/bc_;

    .line 132
    .line 133
    invoke-direct {v1, p0, p1, p3, v9}, Ld37/bc_;-><init>(Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;Lp69/b;IB)V

    .line 134
    .line 135
    .line 136
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 137
    .line 138
    return-void

    .line 139
    :cond_0
    const v2, -0x835f27d

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2, v2}, Lh9/bf;->CD(I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2, v9}, Lh9/bf;->Z(Z)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    invoke-virtual {p2, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    or-int v8, v2, v7

    .line 157
    .line 158
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    sget-object v7, Lh9/l;->B:Lh9/bs;

    .line 163
    .line 164
    if-nez v8, :cond_1

    .line 165
    .line 166
    if-ne v2, v7, :cond_2

    .line 167
    .line 168
    :cond_1
    new-instance v2, Lcom/anthropic/claude/app/b;

    .line 169
    .line 170
    invoke-direct {v2, v3, v4}, Lcom/anthropic/claude/app/b;-><init>(Lk54/k;Landroid/content/Context;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p2, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    :cond_2
    check-cast v2, Lp69/j;

    .line 177
    .line 178
    invoke-virtual {p2, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    invoke-virtual {p2, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v8

    .line 186
    or-int/2addr v8, v3

    .line 187
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    if-nez v8, :cond_3

    .line 192
    .line 193
    if-ne v3, v7, :cond_4

    .line 194
    .line 195
    :cond_3
    new-instance v3, Lcom/anthropic/claude/app/c;

    .line 196
    .line 197
    invoke-direct {v3, v4, v5}, Lcom/anthropic/claude/app/c;-><init>(Landroid/content/Context;Lk54/bc_;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_4
    check-cast v3, Lp69/j;

    .line 204
    .line 205
    and-int/lit8 v5, v6, 0x7e

    .line 206
    .line 207
    move-object v4, p2

    .line 208
    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/app/g;->B(Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;Lp69/b;Lp69/j;Lp69/j;Lh9/m;I)V

    .line 209
    .line 210
    .line 211
    goto :goto_0

    .line 212
    :cond_5
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 213
    .line 214
    .line 215
    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    if-eqz v0, :cond_6

    .line 220
    .line 221
    new-instance v1, Ld37/bc_;

    .line 222
    .line 223
    const/4 v2, 0x1

    .line 224
    invoke-direct {v1, p0, p1, p3, v2}, Ld37/bc_;-><init>(Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;Lp69/b;IB)V

    .line 225
    .line 226
    .line 227
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 228
    .line 229
    :cond_6
    return-void
.end method

.method public static final C(Landroid/content/Context;Landroid/net/Uri;Lk54/bc_;Lp69/b;)V
    .locals 4

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/n;->L(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_1

    invoke-virtual {v3}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v1, "no_universal_links"

    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :cond_1

    move-object p1, v0

    :cond_1
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-interface {p2, v0, v1}, Lk54/bc_;->F(Ljava/lang/String;Z)I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    new-instance v3, Lp70/b2;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ld37/bd;

    invoke-direct {v0, v3, v1}, Ld37/bd;-><init>(Lp70/b2;B)V

    const-string v1, "AuthenticatedWebScreen.browserButton"

    const/16 v2, 0x8

    invoke-static {p0, p1, v1, v0, v2}, Lk54/g;->P(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Ld37/bd;I)Z

    move-result p0

    if-eqz p0, :cond_3

    iget-boolean v0, v3, Lp70/b2;->CF:Z

    if-nez v0, :cond_2

    invoke-interface {p3}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_2
    return-void

    :cond_3
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p2, v0}, Lk54/bc_;->C(Ljava/lang/String;)V

    return-void
.end method
