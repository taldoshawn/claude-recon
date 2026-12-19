.class public abstract Lcom/anthropic/claude/app/main/loggedin/m;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Li9/d;Lh9/m;I)V
    .locals 7

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x48c8cefb

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p0, p2, p2}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v6, 0x0

    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    const-class v0, Ld48/b4;

    .line 21
    .line 22
    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Ld48/b4;

    .line 27
    .line 28
    sget-object v0, Lh11/cd;->B:Lh9/b7;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    const v0, -0x39d0e95a

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    .line 46
    .line 47
    .line 48
    const/4 v0, 0x1

    .line 49
    invoke-static {v6, p1, v0}, Lk67/bc_;->BN(ZLh9/m;I)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p1, v6}, Lh9/bf;->Z(Z)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const v0, -0x4c3d11

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v6}, Lh9/bf;->Z(Z)V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    :goto_0
    if-eqz v0, :cond_1

    .line 68
    .line 69
    iget-object v0, v3, Ld48/b4;->B:Lg21/k;

    .line 70
    .line 71
    sget-object v1, Lg21/g;->C:Lg21/g;

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lg21/g;->K()Lg21/n;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    const/4 v1, 0x1

    .line 85
    if-nez v0, :cond_2

    .line 86
    .line 87
    :cond_1
    const/4 v1, 0x0

    .line 88
    :cond_2
    new-instance v0, Ld48/c3;

    .line 89
    .line 90
    invoke-direct {v0, v1, p0, v6}, Ld48/c3;-><init>(ZLi9/d;B)V

    .line 91
    .line 92
    .line 93
    const v1, -0x8f4971d

    .line 94
    .line 95
    .line 96
    invoke-static {v1, v0, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    move-object v3, p1

    .line 101
    const/4 v0, 0x0

    .line 102
    const/4 v1, 0x0

    .line 103
    const/16 v4, 0x180

    .line 104
    .line 105
    const/4 v5, 0x3

    .line 106
    invoke-static/range {v0 .. v5}, Lj93/d8;->B(ZLj93/b9;Lp69/j;Lh9/m;II)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_3
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 111
    .line 112
    .line 113
    :goto_1
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    if-eqz v0, :cond_4

    .line 118
    .line 119
    new-instance v1, Ld48/c4;

    .line 120
    .line 121
    invoke-direct {v1, p0, p2, v6}, Ld48/c4;-><init>(Li9/d;IB)V

    .line 122
    .line 123
    .line 124
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 125
    .line 126
    :cond_4
    return-void
.end method

.method public static final C(ZLh9/m;I)V
    .locals 9

    check-cast p1, Lh9/bf;

    const v0, -0x7bd5743e

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move v1, p2

    if-nez v0, :cond_1

    invoke-virtual {p1, p0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v1, 0x4

    :cond_0
    or-int/2addr v1, p2

    :cond_1
    and-int/lit8 v0, v1, 0x3

    const/4 v2, 0x0

    const/4 v8, 0x2

    if-eq v0, v8, :cond_2

    const/4 v2, 0x1

    :cond_2
    and-int/lit8 v0, v1, 0x1

    invoke-virtual {p1, v2, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_a

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {p1}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v7, v0, Lj93/b8;->B:Lj93/b7;

    const-class v0, Lg12/j;

    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v5

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v6, Lh9/l;->B:Lh9/bs;

    if-ne v4, v6, :cond_3

    invoke-static {p1}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v4

    invoke-virtual {p1, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v4, Lp90/b8;

    invoke-virtual {p1, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/4 v2, 0x0

    if-nez v0, :cond_4

    if-ne v3, v6, :cond_6

    :cond_4
    iget-object v0, v7, Lj93/b7;->H:Ln4/bs;

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    if-nez p0, :cond_5

    new-instance v0, Ld48/c9;

    invoke-direct {v0, v3, v2}, Ld48/c9;-><init>(Ljava/util/List;B)V

    invoke-static {v4, v5, v2, v0, v8}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_5
    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v3, Ljava/util/List;

    if-eqz p0, :cond_9

    const v0, 0x23b6ca2c

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p1, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_7

    if-ne v4, v6, :cond_8

    :cond_7
    new-instance v4, Lc63/j;

    const/16 v0, 0x16

    invoke-direct {v4, v5, v3, v2, v0}, Lc63/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p1, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v4, Lp69/j;

    invoke-static {p1, v3, v4}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_0
    invoke-virtual {p1, v2}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_9
    const v0, 0x53239120

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :cond_a
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v1, Ld45/v;

    invoke-direct {v1, p0, p2, v8}, Ld45/v;-><init>(ZIB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_b
    return-void
.end method

.method public static final D(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg66/b4;Ll08/j;Lh9/m;I)V
    .locals 7

    check-cast p3, Lh9/bf;

    const v0, -0x672d163

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p3, p0, p4, p4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p1, p4, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p2, p4, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p3, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v4, p1, Lg66/b4;->B:Ljava/lang/String;

    and-int/lit16 v0, v3, 0x380

    const/16 v1, 0x100

    if-eq v0, v1, :cond_0

    and-int/lit16 v0, v3, 0x200

    const/4 v5, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v5, 0x1

    :cond_1
    and-int/lit8 v0, v3, 0xe

    const/4 v1, 0x4

    if-eq v0, v1, :cond_2

    and-int/lit8 v0, v3, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {p3, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    or-int/2addr v5, v1

    and-int/lit8 v0, v3, 0x70

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-eq v0, v2, :cond_5

    and-int/lit8 v0, v3, 0x40

    if-eqz v0, :cond_4

    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    const/4 v1, 0x0

    :cond_5
    or-int/2addr v1, v5

    new-instance v0, Lcom/anthropic/claude/app/main/loggedin/c;

    invoke-direct {v0, p2, p0, p1}, Lcom/anthropic/claude/app/main/loggedin/c;-><init>(Ll08/j;Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg66/b4;)V

    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p3, v4, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_0

    :cond_6
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v6, Lb00/q;

    move p3, p4

    const/4 p4, 0x5

    invoke-direct/range {v6 .. v11}, Lb00/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v6, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method

.method public static final F(Lp69/b;Ld48/b7;Li14/f;Lcom/anthropic/claude/logout/c;Lg62/c;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p5, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x3b78b768

    .line 4
    .line 5
    .line 6
    invoke-virtual {p5, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p6, 0x6

    .line 10
    .line 11
    move v3, p6

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p5, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v3, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    :cond_0
    or-int/2addr v3, p6

    .line 23
    :cond_1
    and-int/lit8 v0, p6, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_4

    .line 26
    .line 27
    and-int/lit8 v0, p6, 0x40

    .line 28
    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p5, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {p5, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    :goto_0
    const/16 v1, 0x10

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    const/16 v1, 0x20

    .line 45
    .line 46
    :cond_3
    or-int/2addr v3, v1

    .line 47
    :cond_4
    and-int/lit16 v0, p6, 0x180

    .line 48
    .line 49
    if-nez v0, :cond_5

    .line 50
    .line 51
    or-int/lit16 v3, v3, 0x80

    .line 52
    .line 53
    :cond_5
    and-int/lit16 v0, p6, 0xc00

    .line 54
    .line 55
    if-nez v0, :cond_6

    .line 56
    .line 57
    or-int/lit16 v3, v3, 0x400

    .line 58
    .line 59
    :cond_6
    and-int/lit16 v0, p6, 0x6000

    .line 60
    .line 61
    if-nez v0, :cond_7

    .line 62
    .line 63
    or-int/lit16 v3, v3, 0x2000

    .line 64
    .line 65
    :cond_7
    and-int/lit16 v0, v3, 0x2493

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    const/16 v2, 0x2492

    .line 69
    .line 70
    if-eq v0, v2, :cond_8

    .line 71
    .line 72
    const/4 v1, 0x1

    .line 73
    :cond_8
    and-int/lit8 v0, v3, 0x1

    .line 74
    .line 75
    invoke-virtual {p5, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_12

    .line 80
    .line 81
    invoke-virtual {p5}, Lh9/bf;->C6()V

    .line 82
    .line 83
    .line 84
    and-int/lit8 v0, p6, 0x1

    .line 85
    .line 86
    const v5, -0xff81

    .line 87
    .line 88
    .line 89
    if-eqz v0, :cond_9

    .line 90
    .line 91
    invoke-virtual {p5}, Lh9/bf;->BC()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_9

    .line 96
    .line 97
    invoke-virtual {p5}, Lh9/bf;->C4()V

    .line 98
    .line 99
    .line 100
    and-int/2addr v5, v3

    .line 101
    goto :goto_1

    .line 102
    :cond_9
    const-class v0, Li14/f;

    .line 103
    .line 104
    invoke-static {v0, p5}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    check-cast p2, Li14/f;

    .line 109
    .line 110
    const-class v0, Lcom/anthropic/claude/logout/c;

    .line 111
    .line 112
    invoke-static {v0, p5}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p3

    .line 116
    check-cast p3, Lcom/anthropic/claude/logout/c;

    .line 117
    .line 118
    const-class v0, Lg62/c;

    .line 119
    .line 120
    invoke-static {v0, p5}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p4

    .line 124
    check-cast p4, Lg62/c;

    .line 125
    .line 126
    and-int/2addr v5, v3

    .line 127
    :goto_1
    invoke-virtual {p5}, Lh9/bf;->B0()V

    .line 128
    .line 129
    .line 130
    invoke-static {p0, p5}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-virtual {p5, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    and-int/lit8 v6, v5, 0x70

    .line 139
    .line 140
    const/16 v2, 0x20

    .line 141
    .line 142
    if-eq v6, v2, :cond_a

    .line 143
    .line 144
    and-int/lit8 v0, v5, 0x40

    .line 145
    .line 146
    const/4 v1, 0x0

    .line 147
    if-eqz v0, :cond_b

    .line 148
    .line 149
    invoke-virtual {p5, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_b

    .line 154
    .line 155
    :cond_a
    const/4 v1, 0x1

    .line 156
    :cond_b
    or-int/2addr v1, v3

    .line 157
    invoke-virtual {p5}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    sget-object v7, Lh9/l;->B:Lh9/bs;

    .line 162
    .line 163
    if-nez v1, :cond_c

    .line 164
    .line 165
    if-ne v3, v7, :cond_d

    .line 166
    .line 167
    :cond_c
    new-instance v3, Lb7/b2;

    .line 168
    .line 169
    const/16 v0, 0x1a

    .line 170
    .line 171
    invoke-direct {v3, p1, v4, v0}, Lb7/b2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p5, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    :cond_d
    check-cast v3, Lp69/g;

    .line 178
    .line 179
    invoke-static {p1, v3, p5}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p5, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-eq v6, v2, :cond_e

    .line 187
    .line 188
    and-int/lit8 v0, v5, 0x40

    .line 189
    .line 190
    const/4 v1, 0x0

    .line 191
    if-eqz v0, :cond_f

    .line 192
    .line 193
    invoke-virtual {p5, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_f

    .line 198
    .line 199
    :cond_e
    const/4 v1, 0x1

    .line 200
    :cond_f
    or-int/2addr v1, v3

    .line 201
    invoke-virtual {p5, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    or-int/2addr v0, v1

    .line 206
    invoke-virtual {p5, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    or-int/2addr v0, v1

    .line 211
    invoke-virtual {p5, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    or-int/2addr v1, v0

    .line 216
    invoke-virtual {p5}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    if-nez v1, :cond_10

    .line 221
    .line 222
    if-ne v0, v7, :cond_11

    .line 223
    .line 224
    :cond_10
    new-instance v0, Ld48/cd;

    .line 225
    .line 226
    move-object v1, p2

    .line 227
    move-object v2, p1

    .line 228
    move-object v3, p4

    .line 229
    move-object v5, p3

    .line 230
    const/4 v6, 0x0

    .line 231
    const/4 v7, 0x0

    .line 232
    invoke-direct/range {v0 .. v7}, Ld48/cd;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p5, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    :cond_11
    check-cast v0, Lp69/j;

    .line 239
    .line 240
    invoke-static {p5, p2, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 241
    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_12
    invoke-virtual {p5}, Lh9/bf;->C4()V

    .line 245
    .line 246
    .line 247
    :goto_2
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    if-eqz v0, :cond_13

    .line 252
    .line 253
    new-instance v7, Lb00/h;

    .line 254
    .line 255
    move v8, p6

    .line 256
    const/4 p5, 0x7

    .line 257
    invoke-direct/range {v7 .. v14}, Lb00/h;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 258
    .line 259
    .line 260
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 261
    .line 262
    :cond_13
    return-void
.end method

.method public static final G(Ljava/lang/String;Lc67/p;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lp69/b;Lj6/w;Lh9/m;II)V
    .locals 33

    move-object/from16 v8, p11

    check-cast v8, Lh9/bf;

    const v0, 0x4f6d5147

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p12, 0x6

    move/from16 v3, p12

    move-object/from16 v7, p0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    new-instance v0, Lk32/dg;

    invoke-direct {v0, v7}, Lk32/dg;-><init>(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_1

    const/4 v3, 0x4

    :cond_1
    or-int v3, v3, p12

    :cond_2
    and-int/lit8 v0, p12, 0x30

    if-nez v0, :cond_4

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v3, v1

    :cond_4
    move/from16 v4, p12

    and-int/lit16 v0, v4, 0x180

    move-object/from16 v11, p2

    if-nez v0, :cond_6

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_5

    const/16 v1, 0x100

    :cond_5
    or-int/2addr v3, v1

    :cond_6
    and-int/lit16 v0, v4, 0xc00

    if-nez v0, :cond_8

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_7

    const/16 v1, 0x800

    :cond_7
    or-int/2addr v3, v1

    :cond_8
    and-int/lit16 v0, v4, 0x6000

    if-nez v0, :cond_a

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_9

    const/16 v1, 0x4000

    :cond_9
    or-int/2addr v3, v1

    :cond_a
    const/high16 v0, 0x30000

    and-int/2addr v0, v4

    if-nez v0, :cond_c

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_b

    const/high16 v1, 0x20000

    :cond_b
    or-int/2addr v3, v1

    :cond_c
    const/high16 v0, 0x180000

    and-int/2addr v0, v4

    if-nez v0, :cond_e

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_d

    const/high16 v1, 0x100000

    :cond_d
    or-int/2addr v3, v1

    :cond_e
    const/high16 v0, 0xc00000

    and-int/2addr v0, v4

    if-nez v0, :cond_10

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_f

    const/high16 v1, 0x800000

    :cond_f
    or-int/2addr v3, v1

    :cond_10
    const/high16 v0, 0x6000000

    and-int/2addr v0, v4

    if-nez v0, :cond_12

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_11

    const/high16 v1, 0x4000000

    :cond_11
    or-int/2addr v3, v1

    :cond_12
    const/high16 v0, 0x30000000

    and-int/2addr v0, v4

    if-nez v0, :cond_14

    move-object/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_13

    const/high16 v1, 0x20000000

    :cond_13
    or-int/2addr v3, v1

    :cond_14
    and-int/lit8 v0, p13, 0x6

    move/from16 v1, p13

    if-nez v0, :cond_16

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_15

    const/4 v1, 0x4

    :cond_15
    or-int v1, p13, v1

    :cond_16
    const v0, 0x12492493

    and-int/2addr v0, v3

    const v2, 0x12492492

    if-ne v0, v2, :cond_17

    and-int/lit8 v0, v1, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_18

    :cond_17
    const/4 v1, 0x1

    :cond_18
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_2a

    const-class v0, Ld48/b7;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ld48/b7;

    const-class v0, Lj63/bb;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lj63/bb;

    const-class v0, Lg69/j;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg69/j;

    const-class v0, Lk32/c;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/c;

    iget-object v0, v0, Lk32/c;->B:Ljava/lang/String;

    move-object/from16 v21, v0

    const-class v0, Lg53/m;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Lg53/m;

    const-class v0, Lg67/h;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lg67/h;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v24

    sget-object v9, Lh9/l;->B:Lh9/bs;

    move-object/from16 v0, v24

    if-ne v0, v9, :cond_19

    new-instance v24, Ld48/bm;

    invoke-direct/range {v24 .. v24}, Ld48/bm;-><init>()V

    move-object/from16 v0, v24

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_19
    check-cast v24, Ld48/bm;

    const-class v0, Ld45/r;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ld45/r;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v9, :cond_1d

    const/4 v1, 0x0

    if-eqz p0, :cond_1c

    new-instance v0, Lk32/dg;

    invoke-direct {v0, v7}, Lk32/dg;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lk32/dg;->B:Ljava/lang/String;

    iget-object v1, v5, Ld45/r;->D:Ld45/q;

    if-eqz v1, :cond_1b

    iget-object v1, v1, Ld45/q;->F:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    if-eqz v1, :cond_1b

    iget-object v2, v1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;->B:Ljava/lang/String;

    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a

    const/4 v1, 0x0

    :cond_1a
    if-eqz v1, :cond_1b

    iget-object v0, v5, Ld45/r;->D:Ld45/q;

    if-eqz v0, :cond_1c

    invoke-virtual {v0}, Ld45/q;->B()V

    goto :goto_0

    :cond_1b
    const/4 v1, 0x0

    :cond_1c
    :goto_0
    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1d
    check-cast v1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_1f

    const/4 v0, 0x1

    if-nez v1, :cond_1e

    const/4 v0, 0x0

    :cond_1e
    invoke-static {v0, v8}, Ld37/b5;->G(ZLh9/bf;)Lh9/cj;

    move-result-object v7

    :cond_1f
    check-cast v7, Lh9/c6;

    and-int/lit16 v0, v3, 0x380

    const/4 v2, 0x1

    const/16 v5, 0x100

    if-eq v0, v5, :cond_20

    const/4 v2, 0x0

    :cond_20
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v2, :cond_21

    if-ne v10, v9, :cond_22

    :cond_21
    new-instance v10, Ld48/c2;

    const/4 v0, 0x0

    invoke-direct {v10, v7, v11, v0}, Ld48/c2;-><init>(Lh9/c6;Lp69/b;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_22
    check-cast v10, Lp69/b;

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    and-int/lit8 v2, v3, 0xe

    const/4 v5, 0x1

    const/4 v11, 0x4

    if-eq v2, v11, :cond_23

    const/4 v5, 0x0

    :cond_23
    or-int/2addr v0, v5

    and-int/lit8 v2, v3, 0x70

    const/4 v3, 0x1

    const/16 v5, 0x20

    if-eq v2, v5, :cond_24

    const/4 v3, 0x0

    :cond_24
    or-int/2addr v3, v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v3, :cond_25

    if-ne v0, v9, :cond_26

    :cond_25
    new-instance v0, Ld3/br;

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    const/4 v5, 0x6

    invoke-direct/range {v0 .. v5}, Ld3/br;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_26
    check-cast v0, Lp69/b;

    const-class v1, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v9, :cond_27

    sget-object v13, Ld48/ch;->CG:Ld48/ch;

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_27
    check-cast v13, Lp69/b;

    move-object/from16 v16, v0

    move-object/from16 v17, v8

    const/4 v12, 0x1

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-static/range {v11 .. v17}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v11

    const/4 v1, 0x3

    invoke-static {v11, v14, v8, v14, v1}, Li36/bj;->V(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_28

    if-ne v12, v9, :cond_29

    :cond_28
    new-instance v12, Lcom/anthropic/claude/app/main/loggedin/d;

    invoke-direct {v12, v11, v6}, Lcom/anthropic/claude/app/main/loggedin/d;-><init>(Ll08/j;Ld48/b7;)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_29
    check-cast v12, Lp69/b;

    move-object v13, v6

    const/16 v16, 0x0

    const/16 v18, 0x40

    invoke-static/range {v12 .. v18}, Lcom/anthropic/claude/app/main/loggedin/m;->F(Lp69/b;Ld48/b7;Li14/f;Lcom/anthropic/claude/logout/c;Lg62/c;Lh9/m;I)V

    new-instance v13, Ld48/c8;

    move-object v14, v4

    move-object v15, v11

    move-object/from16 v16, v20

    move-object/from16 v17, v21

    move-object/from16 v18, v6

    move-object/from16 v20, p5

    move-object/from16 v21, v10

    move-object/from16 v23, p8

    move-object/from16 v25, p3

    move-object/from16 v26, p4

    move-object/from16 v27, p10

    move-object/from16 v28, v7

    move-object/from16 v29, p6

    move-object/from16 v30, p7

    move-object/from16 v31, p9

    invoke-direct/range {v13 .. v31}, Ld48/c8;-><init>(Lg69/j;Ll08/j;Lg53/m;Ljava/lang/String;Ld48/b7;Lg67/h;Lp69/b;Lp69/b;Lj63/bb;Lp69/g;Ld48/bm;Lp69/b;Lp69/b;Lj6/w;Lh9/c6;Lp69/b;Lp69/b;Lp69/b;)V

    const v0, -0xad799fe

    invoke-static {v0, v13, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    move-object v4, v11

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v9, 0xc00

    const/4 v10, 0x6

    invoke-static/range {v4 .. v10}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    goto :goto_1

    :cond_2a
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2b

    new-instance v32, Ld37/ct;

    move/from16 p11, p12

    move/from16 p12, p13

    invoke-direct/range {v32 .. v45}, Ld37/ct;-><init>(Ljava/lang/String;Lc67/p;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lp69/b;Lj6/w;II)V

    move-object/from16 v1, v32

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2b
    return-void
.end method

.method public static final H(Lc67/p;Lp69/g;Lp69/b;Lj6/w;Lg66/bg;Lh80/c3;Lcom/anthropic/claude/logout/c;Ld48/df;Lg21/k;Li36/b7;Ld38/dm;Ld51/cz;Lg33/n;Lg56/b9;Lg67/w;Lc68/b1;Ld51/h;Lh9/m;II)V
    .locals 28

    move-object/from16 v8, p17

    move-object/from16 v10, p4

    check-cast v8, Lh9/bf;

    const v0, -0x10ea5fca

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p18, 0x6

    move/from16 v3, p18

    if-nez v0, :cond_1

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p18

    :cond_1
    and-int/lit8 v0, p18, 0x30

    if-nez v0, :cond_3

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    move/from16 v4, p18

    and-int/lit16 v0, v4, 0x180

    if-nez v0, :cond_5

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v3, v1

    :cond_5
    and-int/lit16 v0, v4, 0xc00

    if-nez v0, :cond_7

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_6

    const/16 v1, 0x800

    :cond_6
    or-int/2addr v3, v1

    :cond_7
    and-int/lit16 v0, v4, 0x6000

    if-nez v0, :cond_8

    or-int/lit16 v3, v3, 0x2000

    :cond_8
    const/high16 v7, 0x30000

    and-int v0, p18, v7

    const/high16 v5, 0x10000

    if-nez v0, :cond_9

    or-int/2addr v3, v5

    :cond_9
    const/high16 v9, 0x180000

    and-int v0, p18, v9

    const/high16 v6, 0x80000

    if-nez v0, :cond_a

    or-int/2addr v3, v6

    :cond_a
    const/high16 v0, 0xc00000

    and-int/2addr v0, v4

    if-nez v0, :cond_b

    const/high16 v0, 0x400000

    or-int/2addr v3, v0

    :cond_b
    const/high16 v0, 0x6000000

    and-int/2addr v0, v4

    if-nez v0, :cond_c

    const/high16 v0, 0x2000000

    or-int/2addr v3, v0

    :cond_c
    const/high16 v0, 0x30000000

    and-int/2addr v0, v4

    if-nez v0, :cond_d

    const/high16 v0, 0x10000000

    or-int/2addr v3, v0

    :cond_d
    and-int/lit8 v0, p19, 0x6

    move/from16 v4, p19

    if-nez v0, :cond_e

    or-int/lit8 v4, p19, 0x2

    :cond_e
    and-int/lit8 v0, p19, 0x30

    if-nez v0, :cond_f

    or-int/lit8 v4, v4, 0x10

    :cond_f
    move/from16 v11, p19

    and-int/lit16 v0, v11, 0x180

    if-nez v0, :cond_10

    or-int/lit16 v4, v4, 0x80

    :cond_10
    and-int/lit16 v0, v11, 0xc00

    if-nez v0, :cond_11

    or-int/lit16 v4, v4, 0x400

    :cond_11
    and-int/lit16 v0, v11, 0x6000

    if-nez v0, :cond_12

    or-int/lit16 v4, v4, 0x2000

    :cond_12
    and-int v0, v7, p19

    if-nez v0, :cond_13

    or-int/2addr v4, v5

    :cond_13
    and-int v0, p19, v9

    if-nez v0, :cond_14

    or-int/2addr v4, v6

    :cond_14
    const v0, 0x12492493

    and-int/2addr v0, v3

    const v1, 0x12492492

    if-ne v0, v1, :cond_15

    const v0, 0x92493

    and-int/2addr v4, v0

    const/4 v0, 0x0

    const v1, 0x92492

    if-eq v4, v1, :cond_16

    :cond_15
    const/4 v0, 0x1

    :cond_16
    and-int/lit8 v1, v3, 0x1

    invoke-virtual {v8, v0, v1}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_26

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p18, 0x1

    if-eqz v0, :cond_17

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_17

    invoke-virtual {v8}, Lh9/bf;->C4()V

    goto :goto_0

    :cond_17
    const-class v0, Lg66/bg;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lg66/bg;

    const-class v0, Lh80/c3;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Lh80/c3;

    const-class v0, Lcom/anthropic/claude/logout/c;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p6

    check-cast p6, Lcom/anthropic/claude/logout/c;

    const-class v0, Ld48/df;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p7

    check-cast p7, Ld48/df;

    const-class v0, Lg21/k;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p8

    check-cast p8, Lg21/k;

    const-class v0, Li36/b7;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p9

    check-cast p9, Li36/b7;

    const-class v0, Ld38/dm;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p10

    check-cast p10, Ld38/dm;

    const-class v0, Ld51/cz;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p11

    check-cast p11, Ld51/cz;

    const-class v0, Lg33/n;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p12

    check-cast p12, Lg33/n;

    const-class v0, Lg56/b9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p13

    check-cast p13, Lg56/b9;

    const-class v0, Lg67/w;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p14

    check-cast p14, Lg67/w;

    const-class v0, Lc68/b1;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p15

    check-cast p15, Lc68/b1;

    const-class v0, Ld51/h;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p16

    check-cast p16, Ld51/h;

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B0()V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v12, v9, :cond_18

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v12

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_18
    check-cast v12, Lp90/b8;

    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg16/b2;

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_19

    if-ne v11, v9, :cond_1a

    :cond_19
    new-instance v11, Ld37/d;

    const/4 v0, 0x2

    invoke-direct {v11, v3, v0}, Ld37/d;-><init>(Lg16/b2;B)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1a
    check-cast v11, Lp69/g;

    iget-object v0, v10, Lg66/bg;->D:Ljava/lang/String;

    iget-object v1, v10, Lg66/bg;->F:Ljava/lang/String;

    move-object/from16 v7, p11

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v2

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_1b

    if-ne v13, v9, :cond_1c

    :cond_1b
    new-instance v0, Ld37/m;

    move-object/from16 v1, p12

    move-object/from16 v2, p13

    move-object v3, v10

    move-object/from16 v4, p14

    move-object/from16 v5, p15

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Ld37/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v13, Ld51/d1;

    invoke-direct {v13, v7, v0}, Ld51/d1;-><init>(Ld51/cz;Ld37/m;)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1c
    check-cast v13, Ld51/cz;

    move-object/from16 v15, p8

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, p15

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, p16

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-nez v0, :cond_1d

    if-ne v14, v9, :cond_1e

    :cond_1d
    new-instance v14, Ld37/cw;

    move-object/from16 v16, v10

    move-object/from16 v17, p15

    move-object/from16 v18, p11

    move-object/from16 v19, v11

    move-object/from16 v20, v12

    move-object/from16 v21, p16

    const/16 v22, 0x1

    invoke-direct/range {v14 .. v22}, Ld37/cw;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1e
    check-cast v14, Lp69/b;

    const-class v0, Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_1f

    sget-object v4, Ld48/ch;->CH:Ld48/ch;

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1f
    check-cast v4, Lp69/b;

    move-object v7, v14

    const/4 v3, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v11

    const/4 v7, 0x0

    const/4 v14, 0x3

    invoke-static {v11, v5, v8, v5, v14}, Li36/bj;->V(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_20

    if-ne v3, v9, :cond_21

    :cond_20
    new-instance v3, Lb00/j;

    const/16 v0, 0xe

    invoke-direct {v3, v11, v10, v15, v0}, Lb00/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_21
    check-cast v3, Lp69/g;

    const-class v0, Ld48/p;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    move-object v4, v8

    const/4 v2, 0x0

    const/4 v5, 0x4

    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    invoke-static {v11}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$ClaudeApp;->INSTANCE:Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$ClaudeApp;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v5, v0, 0x1

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    move-object/from16 v6, p10

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v5}, Lh9/bf;->M(Z)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_22

    if-ne v3, v9, :cond_23

    :cond_22
    new-instance v3, Lb7/b1;

    const/4 v0, 0x2

    invoke-direct {v3, v6, v5, v0}, Lb7/b1;-><init>(Ljava/lang/Object;ZB)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_23
    check-cast v3, Lp69/g;

    const/4 v5, 0x0

    const/4 v6, 0x2

    invoke-static/range {v1 .. v6}, Lh47/d;->Q(Ljava/lang/Object;Lz9/b4;Lp69/g;Lh9/m;II)V

    invoke-static {v7, v7, v8, v7}, Lcom/anthropic/claude/app/main/loggedin/m;->N(Ld38/cl;Lg12/j;Lh9/m;I)V

    new-array v3, v7, [Ljava/lang/Object;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_24

    new-instance v0, Ld37/db;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, Ld37/db;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_24
    check-cast v0, Lp69/b;

    const/16 v1, 0x30

    invoke-static {v3, v0, v8, v1}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lh9/c6;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_25

    new-instance v0, Ld48/bw;

    invoke-direct {v0, v7}, Ld48/bw;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_25
    check-cast v0, Lp69/l;

    invoke-static {v7, v0, v14}, Ll43/s;->G(Lp69/g;Lp69/l;I)Ll43/q;

    move-result-object v2

    new-instance v0, Ld48/bx;

    move-object/from16 v14, p5

    move-object v15, v12

    move-object v12, v0

    move-object/from16 v16, p3

    move-object/from16 v17, p9

    move-object/from16 v19, v10

    move-object/from16 v20, p8

    move-object/from16 v21, p0

    move-object/from16 v22, p6

    move-object/from16 v23, p1

    move-object/from16 v24, v13

    move-object v13, v11

    move-object/from16 v25, p7

    move-object/from16 v26, p2

    invoke-direct/range {v12 .. v26}, Ld48/bx;-><init>(Ll08/j;Lh80/c3;Lp90/b8;Lj6/w;Li36/b7;Lh9/c6;Lg66/bg;Lg21/k;Lc67/p;Lcom/anthropic/claude/logout/c;Lp69/g;Ld51/cz;Ld48/df;Lp69/b;)V

    const v1, -0x17ad1095

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v3

    move-object v0, v11

    const/4 v1, 0x0

    const/16 v5, 0xc00

    invoke-static/range {v0 .. v6}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    goto :goto_1

    :cond_26
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_27

    new-instance v27, Ld98/bl6;

    move-object/from16 p4, v10

    move/from16 p17, p18

    move/from16 p18, p19

    invoke-direct/range {v27 .. v46}, Ld98/bl6;-><init>(Lc67/p;Lp69/g;Lp69/b;Lj6/w;Lg66/bg;Lh80/c3;Lcom/anthropic/claude/logout/c;Ld48/df;Lg21/k;Li36/b7;Ld38/dm;Ld51/cz;Lg33/n;Lg56/b9;Lg67/w;Lc68/b1;Ld51/h;II)V

    move-object/from16 v1, v27

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_27
    return-void
.end method

.method public static final J(Lg12/j;Lh9/m;I)V
    .locals 7

    check-cast p1, Lh9/bf;

    const v0, 0x4dbbae13    # 3.9359344E8f

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move v1, p2

    if-nez v0, :cond_0

    or-int/lit8 v1, p2, 0x2

    :cond_0
    and-int/lit8 v0, v1, 0x3

    const/4 v2, 0x0

    const/4 v6, 0x2

    if-eq v0, v6, :cond_1

    const/4 v2, 0x1

    :cond_1
    and-int/lit8 v0, v1, 0x1

    invoke-virtual {p1, v2, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p1}, Lh9/bf;->C6()V

    and-int/lit8 v0, p2, 0x1

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p1}, Lh9/bf;->C4()V

    goto :goto_0

    :cond_2
    const-class v0, Lg12/j;

    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lg12/j;

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B0()V

    const v0, -0x32777eb4

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    invoke-static {p1}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    move-result-object v4

    invoke-virtual {p1, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v5, Lh9/l;->B:Lh9/bs;

    const/4 v2, 0x0

    if-nez v0, :cond_3

    if-ne v3, v5, :cond_4

    :cond_3
    const-class v0, Ld38/f4;

    invoke-virtual {v4, v0, v2}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ld38/f4;

    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v3, Ld38/f4;

    invoke-virtual {p1, v2}, Lh9/bf;->Z(Z)V

    invoke-virtual {p1, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_5

    if-ne v4, v5, :cond_6

    :cond_5
    new-instance v4, Lc63/j;

    const/16 v0, 0x17

    invoke-direct {v4, v3, p0, v2, v0}, Lc63/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p1, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v4, Lp69/j;

    invoke-static {p1, v3, v4}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_1

    :cond_7
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v1, Ld37/c;

    invoke-direct {v1, p0, p2, v6}, Ld37/c;-><init>(Lg12/j;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_8
    return-void
.end method

.method public static final K(Li9/d;Lh9/m;I)V
    .locals 48

    move-object/from16 v8, p1

    check-cast v8, Lh9/bf;

    const v0, 0x3cbc438f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move/from16 v1, p2

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v1, 0x4

    :cond_0
    or-int v1, p2, v1

    :cond_1
    and-int/lit8 v0, v1, 0x3

    const/4 v2, 0x0

    const/4 v3, 0x2

    if-eq v0, v3, :cond_2

    const/4 v2, 0x1

    :cond_2
    and-int/lit8 v0, v1, 0x1

    invoke-virtual {v8, v2, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_49

    const-class v0, Ld48/b4;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ld48/b4;

    const-class v0, Lg21/k;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lg21/k;

    const-class v0, Lc68/b1;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lc68/b1;

    const-class v0, Ld48/x;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v47

    check-cast v47, Ld48/x;

    const-class v0, Lf86/k;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lf86/k;

    const-class v0, Lg20/b;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg20/b;

    sget-object v1, Ld01/c;->KS:Ld01/c;

    invoke-virtual {v0, v1}, Lg20/b;->B(Ld01/c;)Z

    move-result v0

    const/4 v13, 0x0

    if-nez v0, :cond_3

    const v0, -0x1462b17

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x1

    invoke-static {v13, v0, v13, v8}, Lk56/q;->C(IIZLh9/m;)V

    :goto_0
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_3
    const v0, -0x277ed62d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg16/b2;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v10, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_4

    if-ne v3, v10, :cond_5

    :cond_4
    const-class v0, Lj58/b;

    invoke-virtual {v4, v0, v13}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj58/b;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v3, Lj58/b;

    const/4 v6, 0x0

    if-eqz v3, :cond_9

    check-cast v3, Lj22/v;

    iget-object v7, v3, Lj22/v;->B:Lj22/s;

    iget-object v0, v7, Lj22/s;->B:Lg21/k;

    sget-object v1, Lj20/bd;->C:Lj20/bd;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lj20/bd;->X()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_6
    const/4 v6, 0x1

    goto :goto_2

    :cond_7
    invoke-virtual {v3}, Lj22/v;->B()Lj22/r;

    move-result-object v0

    if-eqz v0, :cond_8

    iget v6, v0, Lj22/r;->CG:I

    if-nez v6, :cond_9

    :cond_8
    iget-object v0, v7, Lj22/s;->C:Ld37/h1;

    invoke-virtual {v0}, Ld37/h1;->C()Z

    move-result v0

    const/4 v6, 0x2

    if-eqz v0, :cond_6

    :cond_9
    :goto_2
    sget-object v0, Lk56/h7;->F:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lk56/h5;

    sget-object v0, Lj93/cq;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    if-eqz v7, :cond_a

    const v0, -0x2778525f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    const/16 v34, 0x0

    goto :goto_5

    :cond_a
    const v0, -0x145f0d2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_b

    if-ne v3, v10, :cond_c

    :cond_b
    new-instance v0, Lb76/bg;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Lb76/bg;-><init>(B)V

    new-instance v1, Lb66/f;

    const/16 v2, 0x12

    invoke-direct {v1, v9, v2}, Lb66/f;-><init>(Ljava/lang/Object;B)V

    new-instance v3, Lj3/n;

    invoke-direct {v3, v0, v1}, Lj3/n;-><init>(Lp69/j;Lp69/g;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v3, Lj3/m;

    new-instance v12, Lp70/b2;

    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    const-string v0, "expressiveTopBar"

    const v1, 0x43ae6dd2

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v0

    new-instance v1, Ld47/bh;

    const/16 v2, 0xf

    invoke-direct {v1, v9, v12, v2}, Ld47/bh;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0, v3, v1, v8, v13}, Lj3/b;->G([Ljava/lang/Object;Lj3/m;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v34

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    if-eqz v34, :cond_e

    const v0, 0x43ae7f69

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_d

    iget-boolean v0, v12, Lp70/b2;->CF:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x6

    invoke-static {v0, v8, v1}, Lcom/anthropic/claude/app/main/loggedin/m;->C(ZLh9/m;I)V

    :goto_3
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_e
    const v0, 0x32223c30

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_3

    :goto_4
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_5
    invoke-virtual {v5}, Lf86/k;->F()Z

    move-result v0

    sget-object v20, Lk34/b;->JX:Lk34/b;

    sget-object v12, Lk34/b;->JZ:Lk34/b;

    move-object v2, v12

    if-nez v0, :cond_f

    move-object/from16 v2, v20

    :cond_f
    sget-object v1, Lj93/d8;->F:Lh9/b7;

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v3

    if-eqz v6, :cond_11

    iget-object v0, v3, Lj93/b9;->J:Lj93/cx;

    iget v0, v0, Lj93/cx;->B:I

    move-object/from16 v16, v3

    if-eq v0, v6, :cond_10

    const/4 v0, 0x2

    invoke-virtual {v3, v6, v0}, Lj93/b9;->G(II)Lj93/b9;

    move-result-object v16

    :cond_10
    if-eqz v16, :cond_11

    move-object/from16 v3, v16

    :cond_11
    invoke-virtual {v1, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v16

    sget-object v0, Lk34/c;->B:Lh9/b7;

    invoke-virtual {v0, v2}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v17

    sget-object v0, Lk34/c;->C:Lh9/b0;

    invoke-virtual {v0, v2}, Lh9/b0;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v18

    sget-object v0, Lk34/c;->D:Lh9/b0;

    invoke-virtual {v5}, Lf86/k;->G()Z

    move-result v1

    move-object v2, v12

    if-nez v1, :cond_12

    move-object/from16 v2, v20

    :cond_12
    invoke-virtual {v0, v2}, Lh9/b0;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v19

    sget-object v3, Lk34/c;->F:Lh9/b0;

    invoke-virtual {v5}, Lf86/k;->G()Z

    move-result v0

    if-eqz v0, :cond_13

    iget-object v0, v5, Lf86/k;->B:Lg21/k;

    sget-object v1, Lf86/c;->C:Lf86/c;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf86/c;->S()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    if-nez v0, :cond_13

    invoke-virtual {v5}, Lf86/k;->F()Z

    move-result v0

    if-nez v0, :cond_14

    :cond_13
    move-object/from16 v12, v20

    :cond_14
    invoke-virtual {v3, v12}, Lh9/b0;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v20

    sget-object v5, Lh01/bl;->C:Lh9/b7;

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_15

    if-ne v3, v10, :cond_16

    :cond_15
    new-instance v3, Ld48/c6;

    invoke-direct {v3, v14, v13}, Ld48/c6;-><init>(Lc68/b1;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_16
    check-cast v3, Lp69/g;

    invoke-virtual {v5, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v21

    sget-object v3, Lk56/hf;->B:Lh9/b7;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_17

    if-ne v1, v10, :cond_18

    :cond_17
    const-class v0, Ld54/ld;

    invoke-virtual {v4, v0, v13}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld54/ld;

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_18
    check-cast v1, Ld54/ld;

    invoke-virtual {v3, v1}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v22

    sget-object v5, Lk61/bv;->B:Lh9/b7;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_19

    if-ne v3, v10, :cond_1a

    :cond_19
    const-class v0, Lj21/d;

    invoke-virtual {v4, v0, v13}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj21/d;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1a
    check-cast v3, Lj21/d;

    const/4 v2, 0x0

    if-eqz v3, :cond_1b

    iget-object v0, v3, Lj21/d;->B:Li41/m;

    invoke-virtual {v0}, Li41/m;->B5()Z

    move-result v0

    if-eqz v0, :cond_1b

    iget-object v0, v3, Lj21/d;->C:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj21/b;

    iget-object v0, v0, Lj21/b;->D:Lb06/f;

    sget-object v1, Lj21/b;->G:[Lp77/h;

    aget-object v1, v1, v13

    invoke-virtual {v0}, Lb06/f;->B9()Z

    move-result v0

    if-eqz v0, :cond_1b

    const/4 v2, 0x1

    :cond_1b
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v5, v0}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v23

    sget-object v0, Lg92/b2;->B:Lh9/b7;

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v4}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v24

    sget-object v0, Lh16/bf;->B:Lh9/b7;

    invoke-virtual {v0, v4}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v25

    sget-object v0, Lk51/gc;->D:Lh9/b7;

    invoke-virtual {v0, v4}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v26

    sget-object v5, Lh14/h0;->B:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_1c

    if-ne v3, v10, :cond_1d

    :cond_1c
    new-instance v3, Ld48/b3;

    const/16 v0, 0x10

    invoke-direct {v3, v9, v0}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1d
    check-cast v3, Lp69/b;

    invoke-virtual {v5, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v27

    sget-object v5, Lg92/h;->D:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/16 v12, 0x11

    if-nez v0, :cond_1e

    if-ne v3, v10, :cond_1f

    :cond_1e
    new-instance v3, Ld48/b3;

    invoke-direct {v3, v9, v12}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1f
    check-cast v3, Lp69/b;

    invoke-virtual {v5, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v28

    sget-object v5, Lk67/g8;->C:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_20

    if-ne v3, v10, :cond_21

    :cond_20
    new-instance v3, Ld48/b3;

    const/16 v0, 0x12

    invoke-direct {v3, v9, v0}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_21
    check-cast v3, Lp69/b;

    invoke-virtual {v5, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v29

    sget-object v5, Li05/db;->B:Lh9/b7;

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_22

    if-ne v3, v10, :cond_23

    :cond_22
    new-instance v3, Li05/d9;

    invoke-direct {v3, v11}, Li05/d9;-><init>(Lg21/k;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_23
    check-cast v3, Li05/d9;

    invoke-virtual {v5, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v30

    sget-object v5, Lh01/bw;->C:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v7}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_24

    if-ne v3, v10, :cond_25

    :cond_24
    new-instance v3, Ld48/c7;

    invoke-direct {v3, v7, v9, v13}, Ld48/c7;-><init>(ZLd48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_25
    check-cast v3, Lp69/b;

    invoke-virtual {v5, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v31

    sget-object v0, Lk56/fq;->C:Lh9/b7;

    invoke-virtual {v0, v4}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v32

    sget-object v0, Lh11/cd;->B:Lh9/b7;

    invoke-static/range {v34 .. v34}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v33

    sget-object v0, Lj93/br;->D:Lh9/b7;

    invoke-static/range {v34 .. v34}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v34

    iget-object v0, v9, Ld48/b4;->B:Lg21/k;

    sget-object v1, Ld47/b3;->C:Ld47/b3;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld47/b3;->B3()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_2e

    const v0, -0x144fe33

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, 0x6ff64fc

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const-class v0, Lc72/bb;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc72/bb;

    invoke-static {v8}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_26

    if-ne v3, v10, :cond_2a

    :cond_26
    new-instance v0, Ld48/cr;

    invoke-direct {v0, v12}, Ld48/cr;-><init>(B)V

    invoke-static {v5, v0}, Lp78/t;->BZ(Ljava/lang/Object;Lp69/g;)Lp78/r;

    move-result-object v0

    invoke-interface {v0}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object v35

    :cond_27
    invoke-interface/range {v35 .. v35}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v5, 0x0

    if-eqz v0, :cond_28

    invoke-interface/range {v35 .. v35}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v0, v5

    check-cast v0, Lg16/b2;

    check-cast v0, Lg16/b4;

    iget-object v0, v0, Lg16/b4;->M:Lg16/b5;

    sget-object v1, Lg16/b9;->H:Lg16/b9;

    if-ne v0, v1, :cond_27

    :cond_28
    check-cast v5, Lg16/b2;

    const/4 v3, 0x0

    if-eqz v5, :cond_29

    const-class v0, Lg66/bg;

    invoke-virtual {v5, v0, v13}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg66/bg;

    :cond_29
    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2a
    check-cast v3, Lg66/bg;

    if-nez v3, :cond_2b

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_2b
    sget-object v0, Lb00/b1;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz9/b4;

    invoke-interface {v0}, Lz9/b4;->getLifecycle()Lz9/x;

    move-result-object v0

    invoke-static {v0, v8}, Lf81/b9;->W(Lz9/x;Lh9/m;)Lh9/c6;

    move-result-object v5

    invoke-static {v8}, Lk67/bc_;->BF(Lh9/m;)Lp69/b;

    move-result-object v11

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_2c

    if-ne v4, v10, :cond_2d

    :cond_2c
    new-instance v4, Ld48/d6;

    new-instance v0, Lc72/b3;

    iget-object v1, v3, Lg66/bg;->D:Ljava/lang/String;

    iget-object v2, v3, Lg66/bg;->F:Ljava/lang/String;

    invoke-direct {v0, v1, v2}, Lc72/b3;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v4, v6, v0, v5, v11}, Ld48/d6;-><init>(Lc72/bb;Lc72/b3;Lh9/c6;Lp69/b;)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2d
    check-cast v4, Ld48/d6;

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_6
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_7

    :cond_2e
    const v0, -0x275a3fd2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_7
    sget-object v0, Lg32/s;->D:Lh9/b7;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v10, :cond_2f

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2f
    check-cast v5, Lp90/b8;

    sget-object v6, Lg32/s;->D:Lh9/b7;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_30

    if-ne v3, v10, :cond_32

    :cond_30
    const/4 v3, 0x0

    if-eqz v4, :cond_31

    new-instance v3, Lg32/n;

    new-instance v0, Lg12/s;

    invoke-direct {v0, v4, v5}, Lg12/s;-><init>(Ld48/d6;Lp90/b8;)V

    invoke-direct {v3, v0}, Lg32/n;-><init>(Lg12/s;)V

    :cond_31
    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_32
    check-cast v3, Lg32/n;

    invoke-virtual {v6, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v35

    sget-object v4, Lg86/dm;->B:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_33

    if-ne v3, v10, :cond_34

    :cond_33
    new-instance v3, Ld48/b3;

    const/16 v0, 0x13

    invoke-direct {v3, v9, v0}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_34
    check-cast v3, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v36

    sget-object v4, Lg87/h;->C:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_35

    if-ne v3, v10, :cond_36

    :cond_35
    new-instance v3, Ld48/b3;

    const/16 v0, 0x14

    invoke-direct {v3, v9, v0}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_36
    check-cast v3, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v37

    sget-object v4, Lg87/h;->B:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_37

    if-ne v3, v10, :cond_38

    :cond_37
    new-instance v3, Ld48/b3;

    const/16 v0, 0x15

    invoke-direct {v3, v9, v0}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_38
    check-cast v3, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v38

    sget-object v4, Lh01/bl;->B:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/16 v12, 0xe

    if-nez v0, :cond_39

    if-ne v3, v10, :cond_3a

    :cond_39
    new-instance v3, Ld47/bh;

    invoke-direct {v3, v9, v15, v12}, Ld47/bh;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3a
    check-cast v3, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v39

    sget-object v4, Lk56/jf;->B:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v7}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_3b

    if-ne v3, v10, :cond_3c

    :cond_3b
    new-instance v3, Ld48/c7;

    const/4 v0, 0x1

    invoke-direct {v3, v7, v9, v0}, Ld48/c7;-><init>(ZLd48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3c
    check-cast v3, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v40

    sget-object v4, Lk49/d;->B:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_3d

    if-ne v3, v10, :cond_3e

    :cond_3d
    new-instance v3, Ld48/b3;

    const/16 v0, 0xa

    invoke-direct {v3, v9, v0}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3e
    check-cast v3, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v41

    sget-object v7, Lk56/jf;->C:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    const/4 v5, 0x0

    if-nez v0, :cond_3f

    if-ne v11, v10, :cond_40

    :cond_3f
    new-instance v11, Lc68/j;

    new-instance v0, Ld48/b3;

    const/16 v1, 0xb

    invoke-direct {v0, v9, v1}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v1

    const-class v2, Lp51/h;

    const-string v3, "value"

    const-string v4, "getValue()Ljava/lang/Object;"

    move-object v0, v11

    const/4 v6, 0x5

    invoke-direct/range {v0 .. v6}, Lc68/j;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_40
    check-cast v11, Lp77/f;

    invoke-virtual {v7, v11}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v42

    sget-object v7, Lg87/l;->B:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_41

    if-ne v11, v10, :cond_42

    :cond_41
    new-instance v11, Lc68/j;

    new-instance v0, Ld48/b3;

    const/16 v1, 0xc

    invoke-direct {v0, v9, v1}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v1

    const-class v2, Lp51/h;

    const-string v3, "value"

    const-string v4, "getValue()Ljava/lang/Object;"

    move-object v0, v11

    const/4 v6, 0x6

    invoke-direct/range {v0 .. v6}, Lc68/j;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_42
    check-cast v11, Lp77/f;

    invoke-virtual {v7, v11}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v43

    sget-object v4, Lh01/bw;->B:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_43

    if-ne v3, v10, :cond_44

    :cond_43
    new-instance v3, Ld48/b3;

    const/16 v0, 0xd

    invoke-direct {v3, v9, v0}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_44
    check-cast v3, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v44

    sget-object v4, Lk56/pq;->B:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_45

    if-ne v3, v10, :cond_46

    :cond_45
    new-instance v3, Ld48/b3;

    invoke-direct {v3, v9, v12}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_46
    check-cast v3, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v45

    sget-object v4, Lk63/d7;->B:Lh9/b7;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_47

    if-ne v3, v10, :cond_48

    :cond_47
    new-instance v3, Ld48/b3;

    const/16 v0, 0xf

    invoke-direct {v3, v9, v0}, Ld48/b3;-><init>(Ld48/b4;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_48
    check-cast v3, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v46

    filled-new-array/range {v16 .. v46}, [Lh9/cs;

    move-result-object v0

    new-instance v1, Ld48/bp;

    move-object/from16 v2, v47

    move-object/from16 v3, p0

    const/4 v4, 0x2

    invoke-direct {v1, v2, v3, v4}, Ld48/bp;-><init>(Ld48/x;Li9/d;B)V

    const v2, 0x698df84f

    invoke-static {v2, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x30

    invoke-static {v0, v1, v8, v2}, Lh9/j;->D([Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_8

    :cond_49
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_8
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4a

    new-instance v1, Ld2/f1;

    move/from16 v2, p2

    move-object/from16 v4, p0

    const/4 v3, 0x3

    invoke-direct {v1, v4, v2, v3}, Ld2/f1;-><init>(Li9/d;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4a
    return-void
.end method

.method public static final L(Li9/d;Lh9/m;I)V
    .locals 3

    check-cast p1, Lh9/bf;

    const v0, 0x23ce5fe1

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p1, p0, p2, p2}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    new-instance v0, Ld48/c5;

    invoke-direct {v0, p0, v2}, Ld48/c5;-><init>(Li9/d;B)V

    const v1, 0x51dcd520

    invoke-static {v1, v0, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/4 v1, 0x6

    invoke-static {v0, p1, v1}, Lcom/anthropic/claude/app/main/loggedin/m;->K(Li9/d;Lh9/m;I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Ld48/c4;

    invoke-direct {v1, p0, p2, v2}, Ld48/c4;-><init>(Li9/d;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final M(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;Lg66/b4;Ll08/j;Lh9/m;I)V
    .locals 7

    check-cast p3, Lh9/bf;

    const v0, -0x46da8e93

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p3, p0, p4, p4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p1, p4, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p2, p4, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p3, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_7

    const/4 v4, 0x0

    if-eqz p1, :cond_0

    iget-object v4, p1, Lg66/b4;->B:Ljava/lang/String;

    :cond_0
    and-int/lit16 v0, v3, 0x380

    const/16 v1, 0x100

    if-eq v0, v1, :cond_1

    and-int/lit16 v0, v3, 0x200

    const/4 v5, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    const/4 v5, 0x1

    :cond_2
    and-int/lit8 v0, v3, 0xe

    const/4 v1, 0x4

    if-eq v0, v1, :cond_3

    and-int/lit8 v0, v3, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {p3, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    const/4 v1, 0x1

    :cond_4
    or-int/2addr v5, v1

    and-int/lit8 v0, v3, 0x70

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-eq v0, v2, :cond_6

    and-int/lit8 v0, v3, 0x40

    if-eqz v0, :cond_5

    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    :cond_5
    const/4 v1, 0x0

    :cond_6
    or-int/2addr v1, v5

    new-instance v0, Lcom/anthropic/claude/app/main/loggedin/l;

    invoke-direct {v0, p2, p0, p1}, Lcom/anthropic/claude/app/main/loggedin/l;-><init>(Ll08/j;Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;Lg66/b4;)V

    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p3, v4, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_0

    :cond_7
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v6, Lb00/q;

    move p3, p4

    const/4 p4, 0x4

    invoke-direct/range {v6 .. v11}, Lb00/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v6, v0, Lh9/ct;->F:Lp69/j;

    :cond_8
    return-void
.end method

.method public static final N(Ld38/cl;Lg12/j;Lh9/m;I)V
    .locals 6

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x76cf5c00

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p3, 0x6

    .line 10
    .line 11
    move v3, p3

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    or-int/lit8 v3, p3, 0x2

    .line 15
    .line 16
    :cond_0
    and-int/lit8 v0, p3, 0x30

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    or-int/lit8 v3, v3, 0x10

    .line 21
    .line 22
    :cond_1
    and-int/lit8 v0, v3, 0x13

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    const/16 v2, 0x12

    .line 26
    .line 27
    if-eq v0, v2, :cond_2

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    :cond_2
    and-int/lit8 v0, v3, 0x1

    .line 31
    .line 32
    invoke-virtual {p2, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_6

    .line 37
    .line 38
    invoke-virtual {p2}, Lh9/bf;->C6()V

    .line 39
    .line 40
    .line 41
    and-int/lit8 v0, p3, 0x1

    .line 42
    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {p2}, Lh9/bf;->BC()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_3

    .line 50
    .line 51
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const-class v0, Ld38/cl;

    .line 56
    .line 57
    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Ld38/cl;

    .line 62
    .line 63
    const-class v0, Lg12/j;

    .line 64
    .line 65
    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Lg12/j;

    .line 70
    .line 71
    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B0()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    or-int/2addr v0, v1

    .line 83
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    if-nez v0, :cond_4

    .line 88
    .line 89
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 90
    .line 91
    if-ne v3, v0, :cond_5

    .line 92
    .line 93
    :cond_4
    new-instance v3, Lb7/b2;

    .line 94
    .line 95
    const/16 v0, 0x1b

    .line 96
    .line 97
    invoke-direct {v3, p0, p1, v0}, Lb7/b2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_5
    check-cast v3, Lp69/g;

    .line 104
    .line 105
    const-class v0, Ld48/bn;

    .line 106
    .line 107
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    move-object v4, p2

    .line 120
    const/4 v2, 0x0

    .line 121
    const/4 v5, 0x4

    .line 122
    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_6
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 127
    .line 128
    .line 129
    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-eqz v0, :cond_7

    .line 134
    .line 135
    new-instance v1, Ld3/cw;

    .line 136
    .line 137
    const/16 v2, 0xb

    .line 138
    .line 139
    invoke-direct {v1, p0, p1, p3, v2}, Ld3/cw;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 140
    .line 141
    .line 142
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 143
    .line 144
    :cond_7
    return-void
.end method

.method public static final P(Ld38/ff;Lh9/m;I)V
    .locals 4

    check-cast p1, Lh9/bf;

    const v0, 0x7236b012

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move v1, p2

    if-nez v0, :cond_0

    or-int/lit8 v1, p2, 0x2

    :cond_0
    and-int/lit8 v0, v1, 0x3

    const/4 v2, 0x0

    const/4 v3, 0x2

    if-eq v0, v3, :cond_1

    const/4 v2, 0x1

    :cond_1
    and-int/lit8 v0, v1, 0x1

    invoke-virtual {p1, v2, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Lh9/bf;->C6()V

    and-int/lit8 v0, p2, 0x1

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p1}, Lh9/bf;->C4()V

    goto :goto_0

    :cond_2
    const-class v0, Ld38/ff;

    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ld38/ff;

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B0()V

    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_3

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_4

    :cond_3
    new-instance v3, Lc73/b;

    const/4 v0, 0x0

    const/16 v1, 0xd

    invoke-direct {v3, p0, v0, v1}, Lc73/b;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v3, Lp69/j;

    invoke-static {p1, p0, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_1

    :cond_5
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v1, Ld3/bm;

    const/4 v2, 0x7

    invoke-direct {v1, p0, p2, v2}, Ld3/bm;-><init>(Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_6
    return-void
.end method

.method public static final Q(Lh9/m;I)V
    .locals 5

    check-cast p0, Lh9/bf;

    const v0, -0x3e23c5b

    invoke-virtual {p0, v0}, Lh9/bf;->CG(I)Lh9/m;

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    :cond_0
    and-int/lit8 v1, p1, 0x1

    invoke-virtual {p0, v0, v1}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p0}, Lg17/b;->B(Lh9/m;)Lg16/b2;

    move-result-object v4

    invoke-virtual {p0, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p0}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_1

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_2

    :cond_1
    new-instance v3, Ld37/bt;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {v3, v4, v1, v0}, Ld37/bt;-><init>(Lg16/b2;Lp58/f;B)V

    invoke-virtual {p0, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v3, Lp69/j;

    invoke-static {p0, v4, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p0}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v1, Lb7/b7;

    const/16 v2, 0x9

    invoke-direct {v1, p1, v2}, Lb7/b7;-><init>(IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4
    return-void
.end method

.method public static final R(Lg66/bg;Lp69/g;Li9/d;Lh9/m;I)V
    .locals 11

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x4ede50eb

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p4, 0x6

    .line 10
    .line 11
    move v8, p4

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v8, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v8, 0x4

    .line 22
    :cond_0
    or-int/2addr v8, p4

    .line 23
    :cond_1
    and-int/lit8 v0, p4, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/16 v1, 0x10

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    :cond_2
    or-int/2addr v8, v1

    .line 38
    :cond_3
    and-int/lit16 v0, p4, 0x180

    .line 39
    .line 40
    if-nez v0, :cond_5

    .line 41
    .line 42
    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/16 v1, 0x80

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    const/16 v1, 0x100

    .line 51
    .line 52
    :cond_4
    or-int/2addr v8, v1

    .line 53
    :cond_5
    and-int/lit16 v0, v8, 0x93

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    const/16 v2, 0x92

    .line 57
    .line 58
    if-eq v0, v2, :cond_6

    .line 59
    .line 60
    const/4 v1, 0x1

    .line 61
    :cond_6
    and-int/lit8 v0, v8, 0x1

    .line 62
    .line 63
    invoke-virtual {p3, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_a

    .line 68
    .line 69
    const-class v0, Lg56/b9;

    .line 70
    .line 71
    invoke-static {v0, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    check-cast v2, Lg56/b9;

    .line 76
    .line 77
    const-class v0, Lg67/bv;

    .line 78
    .line 79
    invoke-static {v0, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    check-cast v5, Lg67/bv;

    .line 84
    .line 85
    const-class v0, Lg67/h;

    .line 86
    .line 87
    invoke-static {v0, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Lg67/h;

    .line 92
    .line 93
    const-class v0, Lg33/n;

    .line 94
    .line 95
    invoke-static {v0, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Lg33/n;

    .line 100
    .line 101
    iget-object v0, p0, Lg66/bg;->D:Ljava/lang/String;

    .line 102
    .line 103
    new-instance v9, Lk32/c;

    .line 104
    .line 105
    invoke-direct {v9, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p3, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    invoke-virtual {p3, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    or-int/2addr v0, v3

    .line 117
    and-int/lit8 v3, v8, 0xe

    .line 118
    .line 119
    const/4 v6, 0x0

    .line 120
    const/4 v7, 0x4

    .line 121
    if-ne v3, v7, :cond_7

    .line 122
    .line 123
    const/4 v6, 0x1

    .line 124
    :cond_7
    or-int/2addr v0, v6

    .line 125
    invoke-virtual {p3, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    or-int/2addr v0, v3

    .line 130
    invoke-virtual {p3, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    or-int/2addr v3, v0

    .line 135
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const/4 v7, 0x0

    .line 140
    if-nez v3, :cond_8

    .line 141
    .line 142
    sget-object v3, Lh9/l;->B:Lh9/bs;

    .line 143
    .line 144
    if-ne v0, v3, :cond_9

    .line 145
    .line 146
    :cond_8
    new-instance v0, Ld48/cl;

    .line 147
    .line 148
    move-object v3, p0

    .line 149
    const/4 v6, 0x0

    .line 150
    invoke-direct/range {v0 .. v7}, Ld48/cl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p3, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    :cond_9
    check-cast v0, Lp69/j;

    .line 157
    .line 158
    invoke-static {v2, v9, v0, p3}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    .line 159
    .line 160
    .line 161
    new-instance v9, Lg53/q;

    .line 162
    .line 163
    iget-object v0, p0, Lg66/bg;->D:Ljava/lang/String;

    .line 164
    .line 165
    iget-object v3, p0, Lg66/bg;->F:Ljava/lang/String;

    .line 166
    .line 167
    invoke-direct {v9, v0, v3}, Lg53/q;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    new-instance v0, Ld48/bs;

    .line 171
    .line 172
    move-object v3, v4

    .line 173
    move-object v4, v2

    .line 174
    move-object v2, p1

    .line 175
    move-object v5, v1

    .line 176
    move-object v1, p0

    .line 177
    move-object v6, p2

    .line 178
    invoke-direct/range {v0 .. v7}, Ld48/bs;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 179
    .line 180
    .line 181
    const v2, 0x5b1a5650

    .line 182
    .line 183
    .line 184
    invoke-static {v2, v0, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    shl-int/lit8 v0, v8, 0x3

    .line 189
    .line 190
    and-int/lit8 v0, v0, 0x70

    .line 191
    .line 192
    or-int/lit16 v6, v0, 0x6000

    .line 193
    .line 194
    move-object v0, v9

    .line 195
    move-object v5, p3

    .line 196
    const/4 v2, 0x0

    .line 197
    const/4 v3, 0x0

    .line 198
    const/16 v7, 0xc

    .line 199
    .line 200
    invoke-static/range {v0 .. v7}, Lg53/t;->G(Lg53/q;Lg66/bg;Lg53/m;Ljava/lang/Object;Lp69/k;Lh9/m;II)V

    .line 201
    .line 202
    .line 203
    goto :goto_0

    .line 204
    :cond_a
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 205
    .line 206
    .line 207
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    if-eqz v0, :cond_b

    .line 212
    .line 213
    new-instance v7, Lb00/k;

    .line 214
    .line 215
    move v9, p4

    .line 216
    move-object v10, p0

    .line 217
    move-object p0, p2

    .line 218
    const/16 v8, 0x8

    .line 219
    .line 220
    invoke-direct/range {v7 .. v12}, Lb00/k;-><init>(BILjava/lang/Object;Ljava/lang/Object;Lp69/g;)V

    .line 221
    .line 222
    .line 223
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 224
    .line 225
    :cond_b
    return-void
.end method

.method public static final S(Ljava/lang/String;Ljava/lang/String;Lg69/j;Lg53/m;)Lg66/b4;
    .locals 10

    new-instance v0, Lk32/dg;

    invoke-direct {v0, p0}, Lk32/dg;-><init>(Ljava/lang/String;)V

    new-instance v5, Lg66/b4;

    iget-object v1, p2, Lg66/b5;->B:Lg73/b;

    invoke-virtual {v1}, Lg73/b;->B()Lp82/c;

    move-result-object v1

    invoke-virtual {v1}, Lp82/c;->D()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v5, v0, v1, v2}, Lg66/b4;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p2, Lg66/b5;->D:Lh9/cj;

    invoke-virtual {v0, v5}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p2}, Lg69/j;->F()V

    iget-object v6, p3, Lg53/m;->V:Lo88/f;

    monitor-enter v6

    :try_start_0
    iget-object v0, p3, Lg53/m;->Q:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lg53/q;

    if-eqz v1, :cond_0

    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_1
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v3, 0x0

    :cond_2
    :goto_1
    if-ge v3, v9, :cond_3

    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v3, v3, 0x1

    move-object v8, v7

    check-cast v8, Lg53/q;

    iget-object v0, v8, Lg53/q;->CF:Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, v8, Lg53/q;->CG:Ljava/lang/String;

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result p0

    const/4 v3, 0x0

    :goto_2
    if-ge v3, p0, :cond_4

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v3, v3, 0x1

    check-cast v0, Lg53/q;

    invoke-virtual {p3, v0}, Lg53/m;->W(Lg53/r;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :cond_4
    monitor-exit v6

    return-object v5

    :goto_3
    monitor-exit v6

    throw v0
.end method

.method public static final T(Lc67/p;Lp69/b;Lg66/bg;Ld37/f9;Lg53/m;Lc67/p;)I
    .locals 3

    invoke-interface {p1}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {p0}, Lc67/p;->F()Z

    move-result v1

    if-nez v1, :cond_5

    const/4 v2, 0x1

    if-eqz p5, :cond_0

    invoke-virtual {p5}, Lc67/p;->F()Z

    move-result v1

    if-eq v1, v2, :cond_5

    :cond_0
    if-nez v0, :cond_5

    invoke-static {p2, p3}, Lcom/anthropic/claude/app/main/loggedin/p;->C(Lg66/bg;Ld37/f9;)Z

    move-result p3

    if-eqz p3, :cond_1

    return v2

    :cond_1
    iget-object v0, p2, Lg66/bg;->D:Ljava/lang/String;

    iget-object p2, p2, Lg66/bg;->F:Ljava/lang/String;

    invoke-virtual {p4, v0, p2}, Lg53/m;->B0(Ljava/lang/String;Ljava/lang/String;)Ljava/util/LinkedHashSet;

    move-result-object p4

    invoke-interface {p4}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, Lc67/p;->CP:Lc67/p;

    if-ne p0, v0, :cond_2

    const/4 v0, 0x3

    return v0

    :cond_2
    if-nez p5, :cond_3

    invoke-virtual {p0}, Lc67/p;->B()Z

    move-result p0

    if-eqz p0, :cond_4

    goto :goto_0

    :cond_3
    invoke-virtual {p5}, Lc67/p;->D()Z

    move-result v0

    if-eqz v0, :cond_4

    :goto_0
    const/4 v0, 0x5

    return v0

    :cond_4
    const/4 v0, 0x4

    return v0

    :cond_5
    const/4 v0, 0x2

    return v0
.end method
