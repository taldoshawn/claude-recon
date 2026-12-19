.class public abstract Lcom/anthropic/claude/chat/bottomsheet/f9;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ld98/mm;Ll08/j;Ld98/bb2;Lp69/k;Lp69/b;Lh9/bf;)V
    .locals 10

    iget-object v0, p0, Ld98/mm;->R6:Le64/w;

    iget-object v0, v0, Le64/w;->L2:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    invoke-static {v6}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Ld98/mm;->Q2:Le92/dl;

    invoke-virtual {v1}, Le92/dl;->K()Z

    move-result v1

    invoke-virtual {p0}, Ld98/mm;->R7()Z

    move-result v2

    move-object v3, p4

    move-object v4, p5

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Ld72/nt;->F(Ljava/lang/Object;ZZLp69/b;Lh9/m;I)V

    invoke-static {p0, p5}, Le54/d7;->H(Ld98/mm;Lh9/m;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p5, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p5, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p5, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p5, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int v8, v0, v1

    new-instance v0, Le00/cj;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    const/16 v5, 0xa

    invoke-direct/range {v0 .. v5}, Le00/cj;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p5, v8, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/g;

    new-instance v0, Le00/g3;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Le00/g3;-><init>(B)V

    const/4 v1, 0x0

    invoke-static {p5, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/g;

    sget-object v1, Ld98/gc;->CF:Ld98/gc;

    move-object v0, v6

    move-object v3, p4

    move-object p1, p5

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 p0, 0x0

    const/16 p2, 0x6030

    const/4 p3, 0x0

    const/16 p4, 0x760

    invoke-static/range {v0 .. v14}, Ld72/rz;->W(Ljava/util/List;Ld98/gc;Lp69/g;Lp69/b;Lp69/g;Lp69/g;ZLjava/lang/String;Lp69/b;Le00/jz;Lh0/jh;Lh9/m;III)V

    return-void
.end method

.method public static final C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;Ld98/mm;Ll08/j;Lh9/bf;)V
    .locals 8

    move-object v0, p2

    move-object v1, p1

    move-object v3, p3

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x4

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/chat/bottomsheet/bq;->F(Ll08/j;Ld98/mm;Lp69/b;Lh9/m;II)Lp69/g;

    move-result-object v3

    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/f2;

    invoke-direct {v1, p1, p0}, Lcom/anthropic/claude/chat/bottomsheet/f2;-><init>(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, p3, v2}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;->B:Ljava/util/List;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;->C:Ljava/util/List;

    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p3, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    new-instance v4, Le00/cc;

    const/16 v5, 0xd

    invoke-direct {v4, p1, v3, v5}, Le00/cc;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p3, v2, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/j;

    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    new-instance v4, Ld98/j4;

    const/16 v5, 0xa

    invoke-direct {v4, p1, v5}, Ld98/j4;-><init>(Ld98/mm;B)V

    invoke-static {p3, v3, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v4

    new-instance v5, Ld45/cr;

    const/16 v6, 0x19

    invoke-direct {v5, p2, v6}, Ld45/cr;-><init>(Ll08/j;B)V

    invoke-static {p3, v4, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    move-object v6, p3

    const/4 v5, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Lh02/g;->B1(Ljava/util/List;Ljava/util/List;Lp69/j;Lp69/g;Lp69/b;Lj6/w;Lh9/m;I)V

    return-void
.end method

.method public static final D(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewResearchDetails;Ld98/mm;Ll08/j;Lp90/b8;Lh9/bf;)V
    .locals 22

    .line 1
    sget-object v0, Lm4/cm;->F:Lh9/b0;

    .line 2
    .line 3
    move-object/from16 v8, p4

    .line 4
    .line 5
    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v13

    .line 9
    check-cast v13, Lm4/cg;

    .line 10
    .line 11
    move-object/from16 v5, p2

    .line 12
    .line 13
    move-object/from16 v6, p1

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v9, 0x0

    .line 17
    const/4 v10, 0x4

    .line 18
    invoke-static/range {v5 .. v10}, Lcom/anthropic/claude/chat/bottomsheet/bq;->F(Ll08/j;Ld98/mm;Lp69/b;Lh9/m;II)Lp69/g;

    .line 19
    .line 20
    .line 21
    move-result-object v16

    .line 22
    move-object v9, v6

    .line 23
    iget-object v0, v6, Ld98/mm;->W1:Le92/jc;

    .line 24
    .line 25
    move-object/from16 v11, p0

    .line 26
    .line 27
    iget-object v1, v11, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewResearchDetails;->B:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0}, Le92/jc;->C()Le92/jb;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v0, v0, Le92/jb;->G:Ljava/util/Map;

    .line 34
    .line 35
    new-instance v2, Lk32/dx;

    .line 36
    .line 37
    invoke-direct {v2, v1}, Lk32/dx;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v10

    .line 44
    check-cast v10, Le65/bq;

    .line 45
    .line 46
    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/f3;

    .line 51
    .line 52
    const-string v5, "c1bebb4ca5f4"

    .line 53
    .line 54
    const-string v4, ""

    .line 55
    .line 56
    move-object/from16 v2, p2

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    const/4 v3, 0x0

    .line 60
    const/4 v6, 0x1

    .line 61
    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lp70/m;

    .line 69
    .line 70
    check-cast v0, Lp69/b;

    .line 71
    .line 72
    invoke-static {v9, v10, v0, v8, v1}, Ld72/nh;->J(Ld98/mm;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    .line 73
    .line 74
    .line 75
    iget-object v7, v11, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewResearchDetails;->B:Ljava/lang/String;

    .line 76
    .line 77
    const/4 v12, 0x0

    .line 78
    if-eqz v10, :cond_0

    .line 79
    .line 80
    iget-object v12, v10, Le65/bq;->K0:Lc91/bg;

    .line 81
    .line 82
    :cond_0
    iget-object v0, v9, Ld98/mm;->B48:Lh9/b3;

    .line 83
    .line 84
    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Ljava/util/Set;

    .line 89
    .line 90
    iget-object v1, v11, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewResearchDetails;->B:Ljava/lang/String;

    .line 91
    .line 92
    new-instance v2, Lk32/dx;

    .line 93
    .line 94
    invoke-direct {v2, v1}, Lk32/dx;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v20

    .line 101
    const/4 v14, 0x0

    .line 102
    if-eqz v10, :cond_1

    .line 103
    .line 104
    iget-object v14, v10, Le65/bq;->K1:Ljava/lang/String;

    .line 105
    .line 106
    :cond_1
    iget-object v4, v11, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewResearchDetails;->B:Ljava/lang/String;

    .line 107
    .line 108
    iget-object v0, v9, Ld98/mm;->NH:Ld98/b50;

    .line 109
    .line 110
    iget-object v0, v0, Ld98/b50;->B:Lk26/g;

    .line 111
    .line 112
    instance-of v1, v0, Lk26/c;

    .line 113
    .line 114
    if-eqz v1, :cond_2

    .line 115
    .line 116
    check-cast v0, Lk26/c;

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_2
    const/4 v0, 0x0

    .line 120
    :goto_0
    const/4 v15, 0x0

    .line 121
    if-eqz v0, :cond_3

    .line 122
    .line 123
    new-instance v15, Ld37/km;

    .line 124
    .line 125
    const/16 v1, 0x13

    .line 126
    .line 127
    invoke-direct {v15, v9, v0, v4, v1}, Ld37/km;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 128
    .line 129
    .line 130
    :cond_3
    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    move-object/from16 v2, p3

    .line 135
    .line 136
    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    or-int/2addr v0, v1

    .line 141
    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    or-int/2addr v0, v1

    .line 146
    new-instance v1, Le00/gt;

    .line 147
    .line 148
    invoke-direct {v1, v13, v2, v9, v6}, Le00/gt;-><init>(Lm4/cg;Lp90/b8;Ld98/mm;B)V

    .line 149
    .line 150
    .line 151
    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v17

    .line 155
    check-cast v17, Lp69/g;

    .line 156
    .line 157
    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v9

    .line 161
    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/f4;

    .line 162
    .line 163
    const-string v5, "c600896e023c"

    .line 164
    .line 165
    const-string v4, ""

    .line 166
    .line 167
    move-object/from16 v2, p1

    .line 168
    .line 169
    const/4 v1, 0x2

    .line 170
    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 171
    .line 172
    .line 173
    invoke-static {v8, v9, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v18

    .line 177
    check-cast v18, Lp70/m;

    .line 178
    .line 179
    check-cast v18, Lp69/j;

    .line 180
    .line 181
    move-object/from16 v2, p2

    .line 182
    .line 183
    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    new-instance v1, Ld45/cr;

    .line 188
    .line 189
    const/16 v3, 0x18

    .line 190
    .line 191
    invoke-direct {v1, v2, v3}, Ld45/cr;-><init>(Ll08/j;B)V

    .line 192
    .line 193
    .line 194
    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v19

    .line 198
    check-cast v19, Lp69/b;

    .line 199
    .line 200
    move-object v11, v7

    .line 201
    move/from16 v13, v20

    .line 202
    .line 203
    move-object/from16 v20, p4

    .line 204
    .line 205
    const/16 v21, 0x0

    .line 206
    .line 207
    invoke-static/range {v11 .. v21}, Lcom/anthropic/claude/chat/bottomsheet/dp;->D(Ljava/lang/String;Lc91/bg;ZLjava/lang/String;Lp69/g;Lp69/g;Lp69/g;Lp69/j;Lp69/b;Lh9/m;I)V

    .line 208
    .line 209
    .line 210
    return-void
.end method

.method public static final F(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSkillInstructions;Ld98/mm;Ll08/j;Lh9/bf;)V
    .locals 9

    iget-object v0, p1, Ld98/mm;->W1:Le92/jc;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSkillInstructions;->B:Le65/c6;

    invoke-virtual {v0}, Le92/jc;->C()Le92/jb;

    move-result-object v0

    invoke-virtual {v0}, Le92/jb;->D()Ljava/util/Map;

    move-result-object v0

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Le65/bt;

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v8

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/f5;

    const-string v5, "c1bebb4ca5f4"

    const-string v4, ""

    move-object v2, p2

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {p3, v8, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp70/m;

    check-cast v0, Lp69/b;

    invoke-static {p1, v7, v0, p3, v1}, Ld72/nh;->J(Ld98/mm;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    if-eqz v7, :cond_0

    const v0, -0x2f0efb47

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSkillInstructions;->C:Ljava/lang/Integer;

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v8

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/f6;

    const-string v5, "c1bebb4ca5f4"

    const-string v4, ""

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {p3, v8, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp70/m;

    check-cast v0, Lp69/b;

    invoke-static {v7, p0, v0, p3, v1}, Le13/b;->C(Le65/bt;Ljava/lang/Integer;Lp69/b;Lh9/m;I)V

    invoke-virtual {p3, v1}, Lh9/bf;->Z(Z)V

    return-void

    :cond_0
    const v0, -0x2f0d0080

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, v1}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final G(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSources;Ld98/mm;Ll08/j;Lp69/b;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x6799ec0e

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 7
    .line 8
    .line 9
    shr-int/lit8 v0, p5, 0x6

    .line 10
    .line 11
    and-int/lit8 v4, v0, 0xe

    .line 12
    .line 13
    and-int/lit8 v6, p5, 0x70

    .line 14
    .line 15
    or-int/2addr v4, v6

    .line 16
    move-object v0, p2

    .line 17
    move-object v1, p1

    .line 18
    move-object v3, p4

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v5, 0x4

    .line 21
    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/chat/bottomsheet/bq;->F(Ll08/j;Ld98/mm;Lp69/b;Lh9/m;II)Lp69/g;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    iget-object v0, p1, Ld98/mm;->W1:Le92/jc;

    .line 26
    .line 27
    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewSources;->B:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0}, Le92/jc;->C()Le92/jb;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Le92/jb;->B()Ljava/util/Map;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lc85/b;

    .line 42
    .line 43
    shr-int/lit8 v1, p5, 0x3

    .line 44
    .line 45
    and-int/lit16 v1, v1, 0x38e

    .line 46
    .line 47
    invoke-static {p1, v0, p3, p4, v1}, Ld72/nh;->J(Ld98/mm;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    .line 48
    .line 49
    .line 50
    if-nez v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {p4, v2}, Lh9/bf;->Z(Z)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_0
    invoke-static {v0, p4}, Ld98/cz;->D2(Lc85/b;Lh9/m;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    xor-int/lit8 v3, v6, 0x30

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    const/16 v4, 0x20

    .line 64
    .line 65
    if-le v3, v4, :cond_1

    .line 66
    .line 67
    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_2

    .line 72
    .line 73
    :cond_1
    and-int/lit8 v0, p5, 0x30

    .line 74
    .line 75
    if-eq v0, v4, :cond_2

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    :cond_2
    invoke-virtual {p4, v8}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    or-int/2addr v0, v1

    .line 83
    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/f7;

    .line 84
    .line 85
    invoke-direct {v1, p1, v8}, Lcom/anthropic/claude/chat/bottomsheet/f7;-><init>(Ld98/mm;Ljava/util/List;)V

    .line 86
    .line 87
    .line 88
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Lp69/g;

    .line 93
    .line 94
    invoke-static {v0, p4, v2}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-static {v0, p4}, Lh02/g;->C2(ILh9/m;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    const/4 v1, 0x1

    .line 106
    if-le v3, v4, :cond_3

    .line 107
    .line 108
    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_4

    .line 113
    .line 114
    :cond_3
    and-int/lit8 v0, p5, 0x30

    .line 115
    .line 116
    if-eq v0, v4, :cond_4

    .line 117
    .line 118
    const/4 v1, 0x0

    .line 119
    :cond_4
    invoke-virtual {p4, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    or-int/2addr v0, v1

    .line 124
    new-instance v1, Le00/l1;

    .line 125
    .line 126
    invoke-direct {v1, p1, p2, v2}, Le00/l1;-><init>(Ld98/mm;Lp69/g;B)V

    .line 127
    .line 128
    .line 129
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    check-cast p0, Lp69/g;

    .line 134
    .line 135
    const/4 v1, 0x1

    .line 136
    if-le v3, v4, :cond_5

    .line 137
    .line 138
    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-nez v0, :cond_6

    .line 143
    .line 144
    :cond_5
    and-int/lit8 v0, p5, 0x30

    .line 145
    .line 146
    if-eq v0, v4, :cond_6

    .line 147
    .line 148
    const/4 v1, 0x0

    .line 149
    :cond_6
    new-instance v0, Ld98/j4;

    .line 150
    .line 151
    const/16 v3, 0x8

    .line 152
    .line 153
    invoke-direct {v0, p1, v3}, Ld98/j4;-><init>(Ld98/mm;B)V

    .line 154
    .line 155
    .line 156
    invoke-static {p4, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    check-cast p1, Lp69/g;

    .line 161
    .line 162
    shl-int/lit8 p5, p5, 0x3

    .line 163
    .line 164
    const v0, 0xe000

    .line 165
    .line 166
    .line 167
    and-int/2addr p5, v0

    .line 168
    move-object p2, p3

    .line 169
    const/4 p3, 0x0

    .line 170
    invoke-static/range {v7 .. v14}, Lh02/r;->L(Ljava/lang/String;Ljava/util/List;Lp69/g;Lp69/g;Lp69/b;Lj6/w;Lh9/m;I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p4, v2}, Lh9/bf;->Z(Z)V

    .line 174
    .line 175
    .line 176
    return-void
.end method

.method public static final H(Ld98/mm;)Le00/x;
    .locals 14

    new-instance v11, Le00/x;

    invoke-virtual {p0}, Ld98/mm;->S0()Lf88/c8;

    move-result-object v12

    invoke-virtual {p0}, Ld98/mm;->QP()Z

    move-result v13

    new-instance v0, Le00/dz;

    iget-object v2, p0, Ld98/mm;->BB3:Le92/jx;

    const-string v4, ""

    const-string v5, "e4755b940dc3"

    const/4 v1, 0x2

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x3

    invoke-direct/range {v0 .. v7}, Le00/dz;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    iget-object v1, p0, Ld98/mm;->W6:Le92/l4;

    invoke-virtual {v1}, Le92/l4;->F()Le32/p2;

    move-result-object v1

    invoke-static {v1}, Le32/k7;->V(Le32/p2;)Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v3, Le00/dz;

    const-string v7, ""

    const-string v8, "eb2eb4a73d23"

    move-object v5, p0

    const/4 v4, 0x2

    const/4 v9, 0x0

    const/4 v10, 0x4

    invoke-direct/range {v3 .. v10}, Le00/dz;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    :cond_0
    invoke-direct {v11, v12, v13, v0, v3}, Le00/x;-><init>(Lf88/c8;ZLe00/dz;Le00/dz;)V

    return-object v11
.end method
