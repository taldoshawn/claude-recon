.class public abstract Lcom/anthropic/claude/code/remote/bottomsheet/r;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf16/p6;Ljava/util/Set;Lp69/g;Lp69/k;Lp93/p;Lp69/b;Lh9/m;I)V
    .locals 11

    move-object/from16 v8, p7

    check-cast v8, Lh9/bf;

    const v0, -0x2613cfb6

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p8

    invoke-static {v8, p0, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p1, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p2, v3, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p3, v3, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p4, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v4, p5

    invoke-static {v8, v4, v3, v0}, Lg51/d;->HM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p6

    const/4 v10, 0x0

    invoke-static {v8, v5, v3, v10, v0}, Lg51/d;->GS(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p7, p8

    if-eqz v0, :cond_a

    const/4 v7, 0x4

    invoke-static {v3, v7}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/ls;

    const/16 v2, 0x18

    invoke-direct {v1, p0, v2}, Lf16/ls;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {p0, v0, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->L:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh14/h3;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh14/h3;->Q()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/q;->M:Lh23/cm;

    invoke-virtual {v0}, Lh23/cm;->B()Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    const v0, -0x1b6e0f28

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    :goto_0
    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_2
    const v0, 0xfa18ff1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x24

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/p4;

    invoke-direct {v1, p0, p1}, Lf16/p4;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf16/p6;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, p0, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_0

    :goto_1
    const/high16 v0, 0x70000

    and-int/2addr v0, v3

    const/high16 v1, 0x20000

    if-eq v0, v1, :cond_3

    const/high16 v0, 0x40000

    and-int/2addr v0, v3

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    const/4 v1, 0x1

    :cond_4
    invoke-static {v3, v7}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Lf16/cn4;

    const/16 v2, 0xd

    invoke-direct {v1, v4, p0, v2}, Lf16/cn4;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p0, v4, v0, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/bottomsheet/q;->C()Lf19/d1;

    move-result-object v1

    instance-of v0, v1, Lcom/anthropic/claude/code/remote/bottomsheet/p;

    if-eqz v0, :cond_5

    check-cast v1, Lcom/anthropic/claude/code/remote/bottomsheet/p;

    goto :goto_2

    :cond_5
    const/4 v1, 0x0

    :goto_2
    if-nez v1, :cond_6

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v10, Lf19/d7;

    const/16 p8, 0x0

    invoke-direct/range {v10 .. v19}, Lf19/d7;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf16/p6;Ljava/util/Set;Lp69/g;Lp69/k;Lp93/p;Lp69/b;IB)V

    :goto_3
    iput-object v10, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_6
    invoke-static {v3, v7}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_7

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v4, v0, :cond_8

    :cond_7
    new-instance v0, Lf19/d2;

    const/4 v2, 0x2

    invoke-direct {v0, p0, v2}, Lf19/d2;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/q;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v4, Lh9/dq;

    invoke-interface {v4}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_9

    const v0, -0x1b6a4323

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v3, v7}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v2, Lf19/d8;

    invoke-direct {v2, p0, v10}, Lf19/d8;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v10, Lf19/d7;

    const/16 p8, 0x1

    invoke-direct/range {v10 .. v19}, Lf19/d7;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf16/p6;Ljava/util/Set;Lp69/g;Lp69/k;Lp93/p;Lp69/b;IB)V

    goto :goto_3

    :cond_9
    const v0, -0x1b670d08

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    sget-object v0, Lk51/bl;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lk51/bk;

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v2, 0x4000

    invoke-static {v3, v2}, Lg51/r;->D(II)Z

    move-result v2

    or-int/2addr v0, v2

    new-instance v2, Lf16/sc;

    const/4 v6, 0x1

    invoke-direct {v2, v4, p4, v6}, Lf16/sc;-><init>(Lk51/bk;Lp69/k;B)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/k;

    invoke-static {v5, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v5

    invoke-static {v3, v7}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    new-instance v2, Lf16/df4;

    const/16 v7, 0x11

    invoke-direct {v2, p0, v4, v5, v7}, Lf16/df4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/b;

    iget-object v0, v1, Lcom/anthropic/claude/code/remote/bottomsheet/p;->CG:Lf19/df;

    const v2, 0xfa260ff

    invoke-virtual {v8, v2, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    shl-int/lit8 v9, v3, 0x3

    const v0, 0xfff0

    and-int/2addr v9, v0

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-static/range {v1 .. v9}, Lcom/anthropic/claude/code/remote/bottomsheet/r;->F(Lcom/anthropic/claude/code/remote/bottomsheet/p;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf16/p6;Ljava/util/Set;Lp69/g;Lp69/k;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v10}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_a
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v10, Lf19/d7;

    const/16 p8, 0x2

    invoke-direct/range {v10 .. v19}, Lf19/d7;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf16/p6;Ljava/util/Set;Lp69/g;Lp69/k;Lp93/p;Lp69/b;IB)V

    goto/16 :goto_3

    :cond_b
    return-void
.end method

.method public static final C(Lh14/h3;Ll08/j;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf19/d3;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x1d412710

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p4, p0, p5, p5}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p4, p1, p5, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p4, p2, p5, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p4, p3, p5, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 22
    .line 23
    .line 24
    move-result v8

    .line 25
    invoke-static {p4, v8}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_5

    .line 30
    .line 31
    const/16 v0, 0x100

    .line 32
    .line 33
    invoke-static {v8, v0}, Lg51/r;->D(II)Z

    .line 34
    .line 35
    .line 36
    move-result v9

    .line 37
    new-instance v0, Lf19/c9;

    .line 38
    .line 39
    const-string v4, ""

    .line 40
    .line 41
    const-string v5, "faa960077b75"

    .line 42
    .line 43
    move-object v2, p2

    .line 44
    const/4 v1, 0x0

    .line 45
    const/4 v3, 0x0

    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v7, 0x6

    .line 48
    invoke-direct/range {v0 .. v7}, Lf19/c9;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 49
    .line 50
    .line 51
    invoke-static {p4, v9, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lp70/m;

    .line 56
    .line 57
    check-cast v0, Lp69/b;

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-static {v0, p4, v1}, Lk56/dl;->B(Lp69/b;Lh9/m;I)V

    .line 61
    .line 62
    .line 63
    sget-object v0, Ll07/j;->F:Lh9/b7;

    .line 64
    .line 65
    invoke-virtual {p4, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_0

    .line 76
    .line 77
    const v0, -0x2e6c37ff

    .line 78
    .line 79
    .line 80
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 81
    .line 82
    .line 83
    invoke-static {p4}, Lf89/t;->BD(Lh9/m;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    invoke-virtual {p4, v1}, Lh9/bf;->Z(Z)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_0
    const v0, 0x60e53cf4

    .line 92
    .line 93
    .line 94
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p4, v1}, Lh9/bf;->Z(Z)V

    .line 98
    .line 99
    .line 100
    const/4 v0, 0x0

    .line 101
    :goto_0
    if-eqz v0, :cond_1

    .line 102
    .line 103
    invoke-virtual {p0}, Lh14/h3;->P()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_1

    .line 108
    .line 109
    invoke-virtual {p0}, Lh14/h3;->Q()Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    const/4 v4, 0x1

    .line 114
    if-eqz v0, :cond_2

    .line 115
    .line 116
    :cond_1
    const/4 v4, 0x0

    .line 117
    :cond_2
    and-int/lit8 v0, v8, 0xe

    .line 118
    .line 119
    const/4 v1, 0x1

    .line 120
    const/4 v5, 0x4

    .line 121
    if-eq v0, v5, :cond_4

    .line 122
    .line 123
    and-int/lit8 v0, v8, 0x8

    .line 124
    .line 125
    if-eqz v0, :cond_3

    .line 126
    .line 127
    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-nez v0, :cond_4

    .line 132
    .line 133
    :cond_3
    const/4 v1, 0x0

    .line 134
    :cond_4
    new-instance v0, Lf19/br;

    .line 135
    .line 136
    const/4 v5, 0x2

    .line 137
    invoke-direct {v0, p0, v5}, Lf19/br;-><init>(Lh14/h3;B)V

    .line 138
    .line 139
    .line 140
    invoke-static {p4, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Lp69/b;

    .line 145
    .line 146
    invoke-static {v0, v4, p4, v3, v3}, Lf93/h;->B(Lp69/b;ZLh9/m;II)V

    .line 147
    .line 148
    .line 149
    new-instance v0, Ld68/gc;

    .line 150
    .line 151
    const/16 v1, 0x11

    .line 152
    .line 153
    invoke-direct {v0, p3, p2, p0, v1}, Ld68/gc;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 154
    .line 155
    .line 156
    const v1, -0x7b82cb6c

    .line 157
    .line 158
    .line 159
    invoke-static {v1, v0, p4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    shr-int/lit8 v0, v8, 0x3

    .line 164
    .line 165
    and-int/lit8 v0, v0, 0xe

    .line 166
    .line 167
    or-int/lit16 v6, v0, 0xc00

    .line 168
    .line 169
    move-object v1, p1

    .line 170
    move-object v5, p4

    .line 171
    invoke-static/range {v1 .. v7}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_5
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 176
    .line 177
    .line 178
    :goto_1
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    if-eqz v0, :cond_6

    .line 183
    .line 184
    new-instance v9, Lf19/d4;

    .line 185
    .line 186
    move p4, p5

    .line 187
    const/4 p5, 0x0

    .line 188
    invoke-direct/range {v9 .. v15}, Lf19/d4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 189
    .line 190
    .line 191
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 192
    .line 193
    :cond_6
    return-void
.end method

.method public static final D(Lf19/df;Lh14/h3;Ll08/j;Ll07/f;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf33/m5;Lf19/d3;Lh9/m;I)V
    .locals 7

    move v1, p8

    move-object v2, p7

    move-object v5, p6

    move-object v0, p1

    move-object p1, p2

    move-object p2, p3

    move-object p3, v0

    check-cast v2, Lh9/bf;

    const v0, 0x4fd054c

    invoke-virtual {v2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {v2, p0, p8, p8}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v2, p3, p8, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v2, p1, p8, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v2, p2, p8, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v2, p4, p8, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v2, p5, p8, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v2, p6, p8, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result p8

    invoke-static {v2, p8}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p1, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v4, v0, Ll51/b;->B:Ll39/b;

    invoke-virtual {v2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    sget-object v3, Lh9/l;->B:Lh9/bs;

    if-ne v6, v3, :cond_0

    invoke-static {v2}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v6

    :cond_0
    check-cast v6, Lm3/cf;

    invoke-virtual {v2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p7

    if-ne p7, v3, :cond_1

    const/4 v0, 0x1

    new-array p7, v0, [I

    invoke-virtual {v2, p7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast p7, [I

    invoke-virtual {v2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p6

    if-ne p6, v3, :cond_2

    invoke-static {v2}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object p6

    :cond_2
    check-cast p6, Lh0/jh;

    iget-object v0, p4, Lcom/anthropic/claude/code/remote/bottomsheet/q;->M:Lh23/cm;

    invoke-virtual {v0}, Lh23/cm;->B()Z

    move-result v0

    if-eqz v0, :cond_3

    const v0, -0x462ed98c

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x4000

    invoke-static {p8, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v3, Le76/x;

    const/16 p8, 0x13

    invoke-direct {v3, p4, p6, p8}, Le76/x;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v2, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v2, p6, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {v2, v0}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_3
    const v0, -0x7faad18a

    invoke-virtual {v2, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    new-instance v3, Ld98/f0;

    const/4 p8, 0x5

    invoke-direct/range {v3 .. v15}, Ld98/f0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v0, 0x5732baca

    invoke-static {v0, v3, v2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v3, 0x30

    invoke-static {v4, v0, v2, v3}, Ll01/b;->F(Ll39/b;Li9/d;Lh9/m;I)V

    goto :goto_2

    :cond_4
    invoke-virtual {v2}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v4, Le82/g;

    move v6, v1

    move-object p6, v5

    move-object v2, p1

    move-object p1, p3

    move-object p3, p2

    move-object p2, v2

    const/16 v5, 0xc

    invoke-direct/range {v4 .. v13}, Le82/g;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v4, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final F(Lcom/anthropic/claude/code/remote/bottomsheet/p;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf16/p6;Ljava/util/Set;Lp69/g;Lp69/k;Lp69/b;Lh9/m;I)V
    .locals 42

    move-object/from16 v8, p7

    check-cast v8, Lh9/bf;

    const v0, 0x70297242

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v1, p0

    move/from16 v3, p8

    invoke-static {v8, v1, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v13, p1

    invoke-static {v8, v13, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v8, v2, v3, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p4

    invoke-static {v8, v2, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p5

    invoke-static {v8, v2, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p6

    invoke-static {v8, v2, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v38

    move/from16 v2, v38

    invoke-static {v8, v2}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_19

    iget-object v3, v1, Lcom/anthropic/claude/code/remote/bottomsheet/p;->CG:Lf19/df;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v0, v9, :cond_0

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v0, Lp90/b8;

    iput-object v0, v3, Lf19/df;->V:Lp90/b8;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v9, :cond_1

    new-instance v15, Lf19/fk;

    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v15, Lf19/fk;

    sget-object v0, Lh14/h8;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_2

    new-instance v7, Lf36/np;

    invoke-direct {v7}, Lf36/np;-><init>()V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v7, Lf36/np;

    const/4 v0, 0x1

    const/4 v14, 0x0

    invoke-static {v14, v8, v0}, Lk67/bc_;->BN(ZLh9/m;I)Z

    move-result v16

    const/16 v3, 0x20

    invoke-static {v2, v3}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_3

    if-ne v1, v9, :cond_4

    :cond_3
    new-instance v0, Lf19/d2;

    invoke-direct {v0, v13, v14}, Lf19/d2;-><init>(Lcom/anthropic/claude/code/remote/bottomsheet/q;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v1

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v1, Lh9/dq;

    invoke-interface {v1}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v37

    iget-object v0, v13, Lcom/anthropic/claude/code/remote/bottomsheet/q;->M:Lh23/cm;

    move-object/from16 v36, v0

    sget-object v0, Lk58/f6;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk58/f5;

    invoke-static {v2, v3}, Lg51/r;->D(II)Z

    move-result v1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Lf19/bg;

    const/4 v3, 0x6

    invoke-direct {v2, v13, v0, v3}, Lf19/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lp69/b;

    invoke-virtual/range {v36 .. v36}, Lh23/cm;->B()Z

    move-result v0

    if-nez v0, :cond_5

    const/16 v33, 0x0

    :cond_5
    move/from16 v0, v37

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_6

    if-ne v11, v9, :cond_8

    :cond_6
    if-eqz v16, :cond_7

    if-nez v37, :cond_7

    sget-object v11, Lh14/gz;->CG:Lh14/gz;

    goto :goto_0

    :cond_7
    sget-object v11, Lh14/gz;->CF:Lh14/gz;

    :goto_0
    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v11, Lh14/gz;

    new-instance v0, Lf19/ct;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lf19/ct;-><init>(B)V

    invoke-static {v8, v14, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lp69/g;

    new-instance v16, Lf19/bg;

    move-object/from16 v1, v16

    const/4 v0, 0x7

    invoke-direct {v1, v13, v7, v0}, Lf19/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v25

    move-object/from16 v0, v25

    if-ne v0, v9, :cond_9

    sget-object v25, Lf19/m;->CJ:Lf19/m;

    move-object/from16 v0, v25

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v25, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_a

    sget-object v0, Lf19/m;->CK:Lf19/m;

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v0, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v9, :cond_b

    new-instance v5, Lf19/m;

    const/4 v0, 0x5

    invoke-direct {v5, v0}, Lf19/m;-><init>(B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v5, Lp69/b;

    const-string v0, "code.diff_beside.pages"

    sget-object v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Closed;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Closed;

    move-object v6, v8

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v12

    const v1, -0x166281db

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    iput-object v12, v15, Lf19/fk;->B:Ll08/j;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    move-object/from16 v3, v36

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Lf16/bj2;

    const/16 v4, 0x14

    invoke-direct {v2, v10, v3, v4}, Lf16/bj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    const/4 v2, 0x2

    const/16 v3, 0x8

    invoke-static {v12, v1, v8, v3, v2}, Li36/bj;->V(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    invoke-static {v0, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v1, :cond_c

    if-ne v10, v9, :cond_d

    :cond_c
    new-instance v10, Lf16/df;

    const/4 v1, 0x3

    invoke-direct {v10, v4, v12, v1}, Lf16/df;-><init>(Lh14/b4;Ll08/j;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v10, Lp69/b;

    const v1, -0x1a17b4e2

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const/16 v1, 0x38

    invoke-static {v12, v0, v10, v8, v1}, Lg04/b;->H(Ll08/j;Ljava/lang/String;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v1, v19

    if-ne v1, v9, :cond_e

    invoke-static {v14, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v19

    :cond_e
    check-cast v19, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v9, :cond_f

    invoke-static {v14}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v2

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_f
    check-cast v2, Lh9/c6;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_10

    if-ne v3, v9, :cond_11

    :cond_10
    new-instance v3, Ld37/b8;

    const/16 v1, 0x12

    invoke-direct {v3, v10, v1}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11
    check-cast v3, Lp69/b;

    new-instance v29, Le58/c1;

    move-object/from16 v1, v29

    move-object/from16 v6, v16

    const/16 v5, 0x11

    invoke-direct {v1, v10, v6, v5}, Le58/c1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v20, Lh14/h9;->CH:Lh14/h9;

    move-object/from16 v16, v2

    move-object/from16 v17, v0

    move-object/from16 v18, v12

    move-object/from16 v22, v11

    move-object/from16 v27, v4

    move-object/from16 v28, v3

    move-object/from16 v30, v8

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v26, 0x0

    const v31, 0xc06e36

    const/16 v32, 0x0

    invoke-static/range {v16 .. v32}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_12

    if-ne v11, v9, :cond_13

    :cond_12
    new-instance v11, Lh14/h3;

    move-object v0, v11

    move-object v1, v12

    move-object/from16 v3, v19

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_13
    check-cast v11, Lh14/h3;

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/fc;

    const/16 v2, 0x18

    invoke-direct {v1, v11, v2}, Le00/fc;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v11, v0, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    iget-object v0, v13, Lcom/anthropic/claude/code/remote/bottomsheet/q;->J:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Le00/bm;

    const/16 v3, 0x8

    invoke-direct {v2, v11, v3}, Le00/bm;-><init>(Lh14/h3;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/j;

    move-object/from16 v2, p0

    invoke-static {v2, v0, v1, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    new-instance v25, Le82/bd;

    move-object/from16 v26, p0

    move-object/from16 v27, v11

    move-object/from16 v28, v7

    move-object/from16 v29, p2

    move-object/from16 v30, p3

    move-object/from16 v31, p4

    move-object/from16 v32, p5

    move-object/from16 v34, p1

    const/16 v35, 0x2

    invoke-direct/range {v25 .. v35}, Le82/bd;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/b;Ljava/lang/Object;B)V

    sget-object v2, Lf19/db;->CH:Lf19/db;

    move-object/from16 v23, v2

    if-nez v37, :cond_14

    const/16 v23, 0x0

    :cond_14
    move-object/from16 v0, p2

    iget-object v0, v0, Lf16/p6;->VV:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v22

    new-instance v0, Lf16/c64;

    move-object/from16 v16, p2

    move-object/from16 v17, v11

    move-object/from16 v18, p0

    move-object/from16 v19, v7

    move-object/from16 v20, p1

    move-object/from16 v21, v15

    move-object v15, v0

    move-object/from16 v24, p6

    invoke-direct/range {v15 .. v25}, Lf16/c64;-><init>(Lf16/p6;Lh14/h3;Lcom/anthropic/claude/code/remote/bottomsheet/p;Lf36/np;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lf19/fk;ZLf19/db;Lp69/b;Le82/bd;)V

    const v1, -0x3f406fbb

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    if-eqz v22, :cond_18

    const v0, 0x677d146e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_15

    new-instance v3, Lh14/cd;

    invoke-direct {v3}, Lh14/cd;-><init>()V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_15
    check-cast v3, Lh14/cd;

    invoke-virtual/range {v36 .. v36}, Lh23/cm;->B()Z

    move-result v0

    if-nez v0, :cond_17

    if-eqz v23, :cond_16

    invoke-virtual {v3}, Lh14/cd;->B()Z

    move-result v0

    if-eqz v0, :cond_17

    :cond_16
    const v0, 0x678213c9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lh14/h8;->C:Lh9/b7;

    invoke-virtual {v0, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    new-instance v1, Ld48/c5;

    const/16 v2, 0x1a

    invoke-direct {v1, v7, v2}, Ld48/c5;-><init>(Li9/d;B)V

    const v2, -0x2f27045d

    invoke-static {v2, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x38

    invoke-static {v0, v1, v8, v2}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_17
    const v0, 0x67811be8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lh14/gw;->CG:Lh14/gw;

    const/16 v1, 0x36

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v7, v0, v8, v1}, Li9/d;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    :goto_1
    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_18
    const v0, 0x67840f69

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move/from16 v0, v38

    const/16 v1, 0x20

    invoke-static {v0, v1}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v11, Lf19/c9;

    const-string v15, ""

    const-string v16, "faa960077b75"

    const/4 v12, 0x0

    const/16 v17, 0x0

    const/16 v18, 0xb

    invoke-direct/range {v11 .. v18}, Lf19/c9;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v0, v11}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp70/m;

    check-cast v3, Lp69/b;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const v9, 0x30006

    const/16 v10, 0x1c

    invoke-static/range {v2 .. v10}, Lh14/h8;->B(Ljava/lang/Object;Lp69/b;Le92/hm;Lk51/bp;ZLp69/k;Lh9/m;II)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_19
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1a

    new-instance v39, Le82/g;

    move/from16 v41, p8

    const/16 v40, 0xb

    invoke-direct/range {v39 .. v48}, Le82/g;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v39

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1a
    return-void
.end method

.method public static final G(Lf16/p6;Lcom/anthropic/claude/code/remote/bottomsheet/q;Lh14/h3;Lc70/kl;Lf36/lf;)Z
    .locals 11

    iget-object v6, p0, Lf16/p6;->B54:Lf33/nq;

    invoke-virtual {p1}, Lcom/anthropic/claude/code/remote/bottomsheet/q;->C()Lf19/d1;

    move-result-object v0

    instance-of v7, v0, Lcom/anthropic/claude/code/remote/bottomsheet/p;

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-nez v7, :cond_9

    invoke-virtual {v6}, Lf33/nq;->B4()Lf34/fr;

    move-result-object v3

    instance-of v0, v3, Lf34/fq;

    if-eqz v0, :cond_0

    check-cast v3, Lf34/fq;

    iget v4, v3, Lf34/fq;->K1:I

    goto :goto_0

    :cond_0
    sget-object v0, Lf34/ff;->CH:Lf34/ff;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v6}, Lf33/nq;->N()Z

    move-result v0

    const/4 v4, 0x1

    if-eqz v0, :cond_3

    const/4 v4, 0x3

    goto :goto_0

    :cond_1
    sget-object v0, Lf34/fn;->CH:Lf34/fn;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, Lf34/fp;->CH:Lf34/fp;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    instance-of v0, v3, Lf34/fm;

    if-nez v0, :cond_2

    if-eqz v3, :cond_2

    invoke-static {}, Lo80/k;->X()V

    return v9

    :cond_2
    const/4 v4, 0x0

    :cond_3
    :goto_0
    iget-object v8, v6, Lf33/nq;->G:Lc68/b1;

    new-instance v0, Lc70/bp;

    iget-object v1, v6, Lf33/nq;->H:Lf16/lx;

    invoke-virtual {v1}, Lf16/lx;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lk32/f5;

    const/4 v1, 0x0

    if-eqz v2, :cond_4

    iget-object v1, v2, Lk32/f5;->B:Ljava/lang/String;

    :cond_4
    if-nez v1, :cond_5

    const/4 v1, 0x0

    :cond_5
    iget-object v2, v6, Lf33/nq;->J:Lf16/kt;

    iget-object v2, v2, Lf16/kt;->CG:Lf16/p6;

    invoke-virtual {v2}, Lf16/p6;->S6()Lc70/kb;

    move-result-object v3

    if-nez v4, :cond_6

    sget-object v4, Lc70/hv;->CG:Lc70/hv;

    goto :goto_1

    :cond_6
    invoke-static {v4}, Ld2/fn;->X(I)I

    move-result v2

    if-eqz v2, :cond_8

    if-eq v2, v10, :cond_7

    sget-object v4, Lc70/hv;->CK:Lc70/hv;

    goto :goto_1

    :cond_7
    sget-object v4, Lc70/hv;->CJ:Lc70/hv;

    goto :goto_1

    :cond_8
    sget-object v4, Lc70/hv;->CH:Lc70/hv;

    :goto_1
    move-object v2, p3

    const/16 v5, 0x9

    invoke-direct/range {v0 .. v5}, Lc70/bp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    iget-object p0, p0, Lf16/p6;->B99:Lf33/m5;

    iput-object p3, p0, Lf33/m5;->S:Lc70/kl;

    :cond_9
    invoke-virtual {v6, v7}, Lf33/nq;->K(Z)V

    new-instance v3, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;

    invoke-direct {v3, p4}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;-><init>(Lf36/lf;)V

    invoke-virtual {p1, v3, v9}, Lcom/anthropic/claude/code/remote/bottomsheet/q;->F(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;Z)Z

    move-result p1

    if-eqz p1, :cond_a

    return v10

    :cond_a
    iget-object v4, p2, Lh14/h3;->B:Ll08/j;

    iget-object v0, v4, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    invoke-virtual {p2}, Lh14/h3;->G()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg32/j;

    instance-of v0, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffView;

    if-eqz v0, :cond_b

    new-instance v0, Ld51/q;

    const/16 v1, 0x1a

    invoke-direct {v0, v3, v1}, Ld51/q;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Lh14/h2;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Lh14/h2;-><init>(B)V

    invoke-virtual {v4, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    goto :goto_2

    :cond_b
    invoke-virtual {p2, v3}, Lh14/h3;->X(Ljava/lang/Object;)V

    :goto_2
    return v9
.end method

.method public static final H(Lf19/k;Lf33/m5;Lp69/b;Lp69/b;Lh9/m;)Lcom/anthropic/claude/code/remote/bottomsheet/q;
    .locals 6

    sget-object v0, Lh14/h8;->B:Lh9/b7;

    check-cast p4, Lh9/bf;

    invoke-virtual {p4, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, p4}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v5

    invoke-static {p2, p4}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object p2

    invoke-static {p3, p4}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object p3

    invoke-virtual {p4, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v0

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v1, :cond_0

    sget-object v1, Lh9/l;->B:Lh9/bs;

    if-ne v0, v1, :cond_1

    :cond_0
    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/q;

    new-instance v3, Lf19/c1;

    const/4 v1, 0x2

    invoke-direct {v3, p2, v1}, Lf19/c1;-><init>(Lh9/c6;B)V

    new-instance v4, Lf19/c1;

    const/4 v1, 0x3

    invoke-direct {v4, v5, v1}, Lf19/c1;-><init>(Lh9/c6;B)V

    new-instance v5, Lf19/c1;

    const/4 v1, 0x4

    invoke-direct {v5, p3, v1}, Lf19/c1;-><init>(Lh9/c6;B)V

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/code/remote/bottomsheet/q;-><init>(Lf19/k;Lf33/m5;Lf19/c1;Lf19/c1;Lf19/c1;)V

    invoke-virtual {p4, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/q;

    return-object v0
.end method
