.class public final synthetic Lcom/anthropic/claude/artifact/frame/ui/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/k;


# instance fields
.field public final synthetic CF:Lh14/h3;

.field public final synthetic CG:Ld64/dm;

.field public final synthetic CH:Lcom/anthropic/claude/artifact/frame/ui/q;

.field public final synthetic CJ:Ld69/fq;

.field public final synthetic CK:Ld69/g1;


# direct methods
.method public synthetic constructor <init>(Lh14/h3;Ld64/dm;Lcom/anthropic/claude/artifact/frame/ui/q;Ld69/fq;Ld69/g1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/ui/g;->CF:Lh14/h3;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/frame/ui/g;->CG:Ld64/dm;

    iput-object p3, p0, Lcom/anthropic/claude/artifact/frame/ui/g;->CH:Lcom/anthropic/claude/artifact/frame/ui/q;

    iput-object p4, p0, Lcom/anthropic/claude/artifact/frame/ui/g;->CJ:Ld69/fq;

    iput-object p5, p0, Lcom/anthropic/claude/artifact/frame/ui/g;->CK:Ld69/g1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    .line 2
    .line 3
    check-cast p2, Lh9/m;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    check-cast p2, Lh9/bf;

    .line 12
    .line 13
    const v0, 0x3a08d44e

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lcom/anthropic/claude/artifact/frame/ui/g;->CF:Lh14/h3;

    .line 20
    .line 21
    invoke-virtual {p2, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    and-int/lit8 v0, v3, 0xe

    .line 26
    .line 27
    xor-int/lit8 v0, v0, 0x6

    .line 28
    .line 29
    const/4 v5, 0x4

    .line 30
    if-le v0, v5, :cond_0

    .line 31
    .line 32
    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    :cond_0
    and-int/lit8 v0, v3, 0x6

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    if-ne v0, v5, :cond_2

    .line 42
    .line 43
    :cond_1
    const/4 v1, 0x1

    .line 44
    :cond_2
    or-int/2addr v1, v4

    .line 45
    new-instance v0, Lcom/anthropic/claude/artifact/frame/ui/c;

    .line 46
    .line 47
    invoke-direct {v0, v2, p1}, Lcom/anthropic/claude/artifact/frame/ui/c;-><init>(Lh14/h3;Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;)V

    .line 48
    .line 49
    .line 50
    invoke-static {p2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v10

    .line 54
    check-cast v10, Lp69/b;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/anthropic/claude/artifact/frame/ui/g;->CG:Ld64/dm;

    .line 57
    .line 58
    invoke-virtual {p2, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {p2, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    or-int/2addr v1, v3

    .line 67
    new-instance v3, Ld55/h2;

    .line 68
    .line 69
    const/16 v4, 0x18

    .line 70
    .line 71
    invoke-direct {v3, v0, v2, v4}, Ld55/h2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 72
    .line 73
    .line 74
    invoke-static {p2, v1, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v11

    .line 78
    check-cast v11, Lp69/g;

    .line 79
    .line 80
    sget-object v4, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;

    .line 81
    .line 82
    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    iget-object v3, p0, Lcom/anthropic/claude/artifact/frame/ui/g;->CH:Lcom/anthropic/claude/artifact/frame/ui/q;

    .line 87
    .line 88
    iget-object v9, p0, Lcom/anthropic/claude/artifact/frame/ui/g;->CJ:Ld69/fq;

    .line 89
    .line 90
    const/4 v6, 0x0

    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    const v0, -0x24dacde6

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    invoke-virtual {p2, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    or-int/2addr v0, v1

    .line 108
    new-instance v1, Ld50/dq;

    .line 109
    .line 110
    const/4 v5, 0x5

    .line 111
    invoke-direct {v1, v3, v9, v5}, Ld50/dq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 112
    .line 113
    .line 114
    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Lp69/g;

    .line 119
    .line 120
    invoke-static {v0, p2, v6}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    .line 121
    .line 122
    .line 123
    :goto_0
    invoke-virtual {p2, v6}, Lh9/bf;->Z(Z)V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_3
    const v0, -0x767dd18c

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :goto_1
    sget-object v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;

    .line 135
    .line 136
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_4

    .line 141
    .line 142
    const v0, -0x767c8f71

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2, v6}, Lh9/bf;->Z(Z)V

    .line 149
    .line 150
    .line 151
    const/4 v0, 0x0

    .line 152
    goto :goto_2

    .line 153
    :cond_4
    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_5

    .line 158
    .line 159
    const v0, -0x24dab1bf

    .line 160
    .line 161
    .line 162
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p2, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v8

    .line 169
    new-instance v0, Ld62/v;

    .line 170
    .line 171
    const-string v4, ""

    .line 172
    .line 173
    const-string v5, "a9d556a77c5a"

    .line 174
    .line 175
    const/4 v1, 0x0

    .line 176
    const/4 v3, 0x0

    .line 177
    const/16 v7, 0x16

    .line 178
    .line 179
    invoke-direct/range {v0 .. v7}, Ld62/v;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 180
    .line 181
    .line 182
    invoke-static {p2, v8, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    check-cast v0, Lp70/m;

    .line 187
    .line 188
    check-cast v0, Lp69/b;

    .line 189
    .line 190
    iget-object v10, p0, Lcom/anthropic/claude/artifact/frame/ui/g;->CK:Ld69/g1;

    .line 191
    .line 192
    move-object p0, v0

    .line 193
    const/4 p1, 0x0

    .line 194
    const/16 p3, 0x10

    .line 195
    .line 196
    invoke-static/range {v9 .. v15}, Lcom/anthropic/claude/artifact/frame/ui/p;->K(Ld69/fq;Ld69/g1;Lp69/g;Lp69/b;Ljava/lang/String;Lh9/m;I)Lh14/d9;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {p2, v6}, Lh9/bf;->Z(Z)V

    .line 201
    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_5
    instance-of v0, p1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactCommentDraft;

    .line 205
    .line 206
    if-eqz v0, :cond_6

    .line 207
    .line 208
    const v0, -0x24da9ebe

    .line 209
    .line 210
    .line 211
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 212
    .line 213
    .line 214
    check-cast p1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactCommentDraft;

    .line 215
    .line 216
    iget-object v8, p1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactCommentDraft;->B:Ld64/bk;

    .line 217
    .line 218
    invoke-virtual {p2, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    new-instance v1, Ld64/dx;

    .line 223
    .line 224
    const/16 v2, 0x8

    .line 225
    .line 226
    invoke-direct {v1, v3, v2}, Ld64/dx;-><init>(Ljava/lang/Object;B)V

    .line 227
    .line 228
    .line 229
    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v11

    .line 233
    check-cast v11, Lp69/b;

    .line 234
    .line 235
    move-object p0, p2

    .line 236
    const/4 p1, 0x0

    .line 237
    invoke-static/range {v8 .. v13}, Lcom/anthropic/claude/artifact/frame/ui/p;->J(Ld64/bk;Ld69/fq;Lp69/b;Lp69/b;Lh9/m;I)Lh14/fz;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {p2, v6}, Lh9/bf;->Z(Z)V

    .line 242
    .line 243
    .line 244
    :goto_2
    invoke-virtual {p2, v6}, Lh9/bf;->Z(Z)V

    .line 245
    .line 246
    .line 247
    return-object v0

    .line 248
    :cond_6
    const v0, -0x24dac210

    .line 249
    .line 250
    .line 251
    invoke-static {v0, v6, p2}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    throw v0
.end method
