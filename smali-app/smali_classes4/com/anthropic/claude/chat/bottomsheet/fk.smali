.class public final Lcom/anthropic/claude/chat/bottomsheet/fk;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Lp90/bf;

.field public CK:I

.field public CL:I

.field public CM:B

.field public final synthetic CN:Lp69/b;

.field public final synthetic CP:Le32/k0;

.field public final synthetic JX:Ljava/lang/String;

.field public final synthetic JZ:Lc84/cs;

.field public final synthetic K0:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;


# direct methods
.method public constructor <init>(Lp69/b;Le32/k0;Ljava/lang/String;Lc84/cs;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CN:Lp69/b;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CP:Le32/k0;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->JX:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->JZ:Lc84/cs;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->K0:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v9, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v9, Lh9/cq;

    .line 4
    .line 5
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-byte v0, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CM:B

    .line 9
    .line 10
    iget-object v7, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CP:Le32/k0;

    .line 11
    .line 12
    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->JZ:Lc84/cs;

    .line 13
    .line 14
    sget-object v6, Lp59/b;->CF:Lp59/b;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    const/4 v8, 0x1

    .line 18
    const/4 v10, 0x3

    .line 19
    const/4 v11, 0x0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    if-eq v0, v8, :cond_2

    .line 23
    .line 24
    if-eq v0, v2, :cond_0

    .line 25
    .line 26
    iget v8, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CL:I

    .line 27
    .line 28
    iget v3, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CK:I

    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_0
    iget v3, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CK:I

    .line 32
    .line 33
    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CJ:Lp90/bf;

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CN:Lp69/b;

    .line 37
    .line 38
    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Ld98/dh2;

    .line 43
    .line 44
    const/4 v3, 0x7

    .line 45
    invoke-direct {v1, v3, v2, v11}, Ld98/dh2;-><init>(BILp58/f;)V

    .line 46
    .line 47
    .line 48
    iput-object v9, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 49
    .line 50
    iput-byte v8, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CM:B

    .line 51
    .line 52
    invoke-static {v0, v1, p0}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eq v0, v6, :cond_a

    .line 57
    .line 58
    :cond_2
    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->JX:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v7, v4}, Lcom/anthropic/claude/chat/bottomsheet/fl;->S(Le32/k0;Ljava/lang/String;)Le32/bn;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    iget-object v0, v0, Le32/bn;->B:Le38/bq;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const/4 v0, 0x0

    .line 70
    :goto_0
    instance-of v1, v0, Le38/bj;

    .line 71
    .line 72
    nop

    .line 73
    if-eqz v1, :cond_4

    .line 74
    .line 75
    check-cast v0, Le38/bj;

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    const/4 v0, 0x0

    .line 79
    :goto_1
    const/4 v3, 0x0

    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    invoke-interface {v0}, Le38/bj;->Q6()Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-ne v0, v8, :cond_5

    .line 87
    .line 88
    const/4 v3, 0x1

    .line 89
    :cond_5
    new-instance v0, Le00/m0;

    .line 90
    .line 91
    invoke-direct {v0, v7, v4, v11}, Le00/m0;-><init>(Le32/k0;Ljava/lang/String;B)V

    .line 92
    .line 93
    .line 94
    invoke-static {v9, v11, v11, v0, v10}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-eqz v5, :cond_6

    .line 99
    .line 100
    new-instance v0, Ld37/k6;

    .line 101
    .line 102
    const/4 v1, 0x5

    .line 103
    invoke-direct {v0, v4, v1}, Ld37/k6;-><init>(Lp90/bf;B)V

    .line 104
    .line 105
    .line 106
    iput-object v9, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 107
    .line 108
    iput-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CJ:Lp90/bf;

    .line 109
    .line 110
    iput v3, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CK:I

    .line 111
    .line 112
    iput-byte v2, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CM:B

    .line 113
    .line 114
    const-wide/16 v1, 0x1f4

    .line 115
    .line 116
    invoke-static {v1, v2, v0, p0}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-eq p1, v6, :cond_a

    .line 121
    .line 122
    :goto_2
    if-eqz p1, :cond_7

    .line 123
    .line 124
    :cond_6
    const/4 v8, 0x0

    .line 125
    :cond_7
    if-eqz v8, :cond_9

    .line 126
    .line 127
    :cond_8
    const/4 v10, 0x0

    .line 128
    goto :goto_4

    .line 129
    :cond_9
    iput-object v9, p0, Lg51/g;->CH:Ljava/lang/Object;

    .line 130
    .line 131
    iput-object v11, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CJ:Lp90/bf;

    .line 132
    .line 133
    iput v3, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CK:I

    .line 134
    .line 135
    iput v8, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CL:I

    .line 136
    .line 137
    iput-byte v10, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->CM:B

    .line 138
    .line 139
    invoke-interface {v4, p0}, Lp90/bd;->B(Lp58/f;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    if-ne p1, v6, :cond_b

    .line 144
    .line 145
    :cond_a
    return-object v6

    .line 146
    :cond_b
    :goto_3
    check-cast p1, Lg25/v;

    .line 147
    .line 148
    if-eqz p1, :cond_8

    .line 149
    .line 150
    iget-object v10, p1, Lg25/v;->B:Ljava/lang/String;

    .line 151
    .line 152
    :goto_4
    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->K0:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;

    .line 153
    .line 154
    const/4 v2, 0x0

    .line 155
    if-eqz v10, :cond_d

    .line 156
    .line 157
    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;

    .line 158
    .line 159
    new-instance v1, Le00/dj;

    .line 160
    .line 161
    invoke-direct {v1, v10}, Le00/dj;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    const/4 v5, 0x0

    .line 165
    if-eqz v3, :cond_c

    .line 166
    .line 167
    const/4 v5, 0x1

    .line 168
    :cond_c
    iget-object v6, v4, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->C:Ljava/lang/String;

    .line 169
    .line 170
    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->JX:Ljava/lang/String;

    .line 171
    .line 172
    const/4 v4, 0x0

    .line 173
    const/16 v7, 0xa

    .line 174
    .line 175
    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;-><init>(Le00/dm;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V

    .line 176
    .line 177
    .line 178
    goto :goto_5

    .line 179
    :cond_d
    const/4 v0, 0x0

    .line 180
    if-eqz v5, :cond_e

    .line 181
    .line 182
    iget-boolean v1, v4, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->G:Z

    .line 183
    .line 184
    if-eqz v1, :cond_e

    .line 185
    .line 186
    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;

    .line 187
    .line 188
    new-instance v1, Le00/dg;

    .line 189
    .line 190
    invoke-static {v5}, Ld98/zv;->BX(Lc84/cs;)Ld98/br7;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-virtual {v7}, Le32/k0;->S0()Le32/h0;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    iget-object v4, v4, Le32/h0;->C:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {v3, v4}, Ld98/br7;->B51(Ljava/lang/String;)Ld73/h;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    invoke-direct {v1, v3}, Le00/dg;-><init>(Ld73/h;)V

    .line 205
    .line 206
    .line 207
    iget-object v4, v5, Lc84/cs;->B:Ljava/lang/String;

    .line 208
    .line 209
    invoke-static {v5}, Lb96/b;->V(Lc84/cs;)Lc84/cc;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    iget-object v6, v3, Lc84/cc;->G:Ljava/lang/String;

    .line 214
    .line 215
    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/fk;->JX:Ljava/lang/String;

    .line 216
    .line 217
    const/4 v5, 0x0

    .line 218
    const/16 v7, 0x12

    .line 219
    .line 220
    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;-><init>(Le00/dm;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V

    .line 221
    .line 222
    .line 223
    :cond_e
    :goto_5
    new-instance v3, Lcom/anthropic/claude/chat/bottomsheet/d3;

    .line 224
    .line 225
    const/4 v1, 0x0

    .line 226
    if-eqz v8, :cond_f

    .line 227
    .line 228
    const/4 v1, 0x1

    .line 229
    :cond_f
    if-nez v10, :cond_10

    .line 230
    .line 231
    const/4 v2, 0x1

    .line 232
    :cond_10
    invoke-direct {v3, v0, v1, v2}, Lcom/anthropic/claude/chat/bottomsheet/d3;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;ZZ)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v9, v3}, Lh9/cq;->setValue(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 239
    .line 240
    return-object v0
.end method
