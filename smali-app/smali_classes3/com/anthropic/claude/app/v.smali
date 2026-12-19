.class public abstract Lcom/anthropic/claude/app/v;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;Lp69/b;Lj6/w;Lh9/m;I)V
    .locals 11

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x4ea270b

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p0, p4, p4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p3, p1, p4, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v9, 0x0

    .line 18
    invoke-static {p3, p2, p4, v9, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    invoke-static {p3, v6}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_6

    .line 27
    .line 28
    sget-object v0, Lg17/b;->B:Lh9/b0;

    .line 29
    .line 30
    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Lg16/b2;

    .line 35
    .line 36
    invoke-virtual {p3, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    sget-object v8, Lh9/l;->B:Lh9/bs;

    .line 45
    .line 46
    if-nez v0, :cond_0

    .line 47
    .line 48
    if-ne v7, v8, :cond_1

    .line 49
    .line 50
    :cond_0
    const-class v0, Lj87/f;

    .line 51
    .line 52
    invoke-virtual {v3, v0, v9}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    check-cast v7, Lj87/f;

    .line 57
    .line 58
    invoke-virtual {p3, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    check-cast v7, Lj87/f;

    .line 62
    .line 63
    and-int/lit8 v0, v6, 0xe

    .line 64
    .line 65
    const/4 v1, 0x4

    .line 66
    if-eq v0, v1, :cond_2

    .line 67
    .line 68
    and-int/lit8 v0, v6, 0x8

    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    invoke-virtual {p3, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    :cond_2
    const/4 v1, 0x1

    .line 80
    :cond_3
    new-instance v0, Lb63/b;

    .line 81
    .line 82
    const/16 v2, 0x12

    .line 83
    .line 84
    invoke-direct {v0, p0, v2}, Lb63/b;-><init>(Ljava/lang/Object;B)V

    .line 85
    .line 86
    .line 87
    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, Lp69/g;

    .line 92
    .line 93
    const-class v0, Lcom/anthropic/claude/app/r;

    .line 94
    .line 95
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    move-object v4, p3

    .line 108
    const/4 v2, 0x0

    .line 109
    const/4 v5, 0x4

    .line 110
    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Lcom/anthropic/claude/app/r;

    .line 115
    .line 116
    iget-object v1, v0, Lcom/anthropic/claude/app/r;->CG:Lj87/d;

    .line 117
    .line 118
    if-eqz v7, :cond_5

    .line 119
    .line 120
    if-eqz v1, :cond_5

    .line 121
    .line 122
    const v0, -0x13649048

    .line 123
    .line 124
    .line 125
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 126
    .line 127
    .line 128
    const/high16 v4, 0x3f800000    # 1.0f

    .line 129
    .line 130
    invoke-static {p2, v4}, Le4/dn;->F(Lj6/w;F)Lj6/w;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    if-ne v0, v8, :cond_4

    .line 139
    .line 140
    sget-object v0, Lcom/anthropic/claude/app/t;->CF:Lcom/anthropic/claude/app/t;

    .line 141
    .line 142
    invoke-virtual {p3, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    :cond_4
    check-cast v0, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 146
    .line 147
    sget-object v2, Lp51/b2;->B:Lp51/b2;

    .line 148
    .line 149
    invoke-static {v3, v2, v0}, Ll8/bd;->C(Lj6/w;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lj6/w;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    sget-object v2, Lj6/c;->CF:Lj6/m;

    .line 154
    .line 155
    invoke-static {v2, v9}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-static {p3, v0, v2}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    .line 160
    .line 161
    .line 162
    iget-object v2, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ProvidedPage;->B:Ljava/lang/String;

    .line 163
    .line 164
    sget-object v0, Lj6/s;->CF:Lj6/s;

    .line 165
    .line 166
    invoke-static {v0, v4}, Le4/dn;->F(Lj6/w;F)Lj6/w;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    shl-int/lit8 v0, v6, 0x3

    .line 171
    .line 172
    and-int/lit16 v0, v0, 0x380

    .line 173
    .line 174
    or-int/lit16 v6, v0, 0xc00

    .line 175
    .line 176
    check-cast v7, Lj88/ch;

    .line 177
    .line 178
    move-object v0, v7

    .line 179
    move-object v3, p1

    .line 180
    move-object v5, p3

    .line 181
    invoke-virtual/range {v0 .. v6}, Lj88/ch;->B(Lj87/d;Ljava/lang/String;Lp69/b;Lj6/w;Lh9/m;I)V

    .line 182
    .line 183
    .line 184
    const/4 v0, 0x1

    .line 185
    invoke-virtual {p3, v0}, Lh9/bf;->Z(Z)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p3, v9}, Lh9/bf;->Z(Z)V

    .line 189
    .line 190
    .line 191
    goto :goto_0

    .line 192
    :cond_5
    const v0, -0x136589bc

    .line 193
    .line 194
    .line 195
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 196
    .line 197
    .line 198
    const/16 v0, 0x20

    .line 199
    .line 200
    invoke-static {v6, v0}, Lg51/r;->D(II)Z

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    new-instance v1, Lcom/anthropic/claude/app/s;

    .line 205
    .line 206
    invoke-direct {v1, p1}, Lcom/anthropic/claude/app/s;-><init>(Lp69/b;)V

    .line 207
    .line 208
    .line 209
    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    check-cast v0, Lp69/j;

    .line 214
    .line 215
    invoke-static {p3, p0, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p3, v9}, Lh9/bf;->Z(Z)V

    .line 219
    .line 220
    .line 221
    goto :goto_0

    .line 222
    :cond_6
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 223
    .line 224
    .line 225
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    if-eqz v0, :cond_7

    .line 230
    .line 231
    new-instance v10, Lb00/q;

    .line 232
    .line 233
    move p3, p4

    .line 234
    const/4 p4, 0x1

    .line 235
    invoke-direct/range {v10 .. v15}, Lb00/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 236
    .line 237
    .line 238
    iput-object v10, v0, Lh9/ct;->F:Lp69/j;

    .line 239
    .line 240
    :cond_7
    return-void
.end method
