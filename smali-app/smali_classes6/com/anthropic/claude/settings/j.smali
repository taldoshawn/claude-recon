.class public abstract Lcom/anthropic/claude/settings/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lh9/b7;

.field public static final C:Lh9/b7;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ld37/db;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, Ld37/db;-><init>(B)V

    new-instance v1, Lh9/b7;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, Lh9/b7;-><init>(Lp69/b;B)V

    sput-object v1, Lcom/anthropic/claude/settings/j;->B:Lh9/b7;

    new-instance v0, Lj18/hj;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, Lj18/hj;-><init>(B)V

    new-instance v1, Lh9/b7;

    invoke-direct {v1, v0, v2}, Lh9/b7;-><init>(Lp69/b;B)V

    sput-object v1, Lcom/anthropic/claude/settings/j;->C:Lh9/b7;

    return-void
.end method

.method public static final B(Lj20/c7;Lh9/m;I)V
    .locals 42

    move-object/from16 v8, p1

    check-cast v8, Lh9/bf;

    const v0, -0x26bb69bd

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move-object/from16 v2, p0

    move/from16 v3, p2

    if-nez v0, :cond_1

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p2

    :cond_1
    and-int/lit8 v0, v3, 0x3

    const/4 v1, 0x0

    const/4 v4, 0x2

    if-eq v0, v4, :cond_2

    const/4 v1, 0x1

    :cond_2
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v0, v0, Lg98/c;->FX:Lg98/d;

    const/4 v1, 0x0

    invoke-static {v0, v8, v1}, Lg98/w;->B(Lg98/d;Lh9/m;I)Lk9/d;

    move-result-object v9

    const v0, 0x7f14005f

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v10

    and-int/lit8 v0, v3, 0xe

    const/4 v3, 0x4

    if-ne v0, v3, :cond_3

    const/4 v1, 0x1

    :cond_3
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v1, :cond_4

    sget-object v1, Lh9/l;->B:Lh9/bs;

    if-ne v0, v1, :cond_5

    :cond_4
    new-instance v0, Lj01/b1;

    const-string v4, ""

    const-string v5, "0a0584874992"

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xa

    invoke-direct/range {v0 .. v7}, Lj01/b1;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v0, Lp70/m;

    check-cast v0, Lp69/b;

    sget-object v1, Lj6/s;->CF:Lj6/s;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v1, v3}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v12

    move-object v11, v0

    move-object/from16 v37, v8

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v38, 0xc08

    const/16 v39, 0x0

    const/16 v40, 0x0

    const v41, 0x7fffff0

    invoke-static/range {v9 .. v41}, Lh12/r;->L(Lk9/d;Ljava/lang/String;Lp69/b;Lj6/w;ZZLp69/j;Ljava/lang/String;ILjava/lang/String;Lk3/b1;ILh13/n;Le4/cz;JLp69/j;Lh01/b3;ZLp69/b;Lp69/k;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/l;Lp69/j;ZLh13/p;Lh9/m;IIII)V

    goto :goto_0

    :cond_6
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v1, Lj20/h;

    move/from16 v3, p2

    const/4 v4, 0x3

    invoke-direct {v1, v2, v3, v4}, Lj20/h;-><init>(Lj20/c7;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method

.method public static final C(ILi9/d;Lh9/m;I)V
    .locals 8

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x1cb28eef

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
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p2, p0}, Lh9/bf;->J(I)Z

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
    or-int/2addr v3, p3

    .line 23
    :cond_1
    and-int/lit8 v0, p3, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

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
    or-int/2addr v3, v1

    .line 38
    :cond_3
    and-int/lit8 v0, v3, 0x13

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    const/16 v2, 0x12

    .line 42
    .line 43
    if-eq v0, v2, :cond_4

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    :cond_4
    and-int/lit8 v0, v3, 0x1

    .line 47
    .line 48
    invoke-virtual {p2, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    const/4 v7, 0x0

    .line 53
    if-eqz v0, :cond_7

    .line 54
    .line 55
    sget-object v0, Le4/q;->D:Le4/j;

    .line 56
    .line 57
    sget-object v1, Lj6/c;->K1:Lj6/k;

    .line 58
    .line 59
    invoke-static {v0, v1, p2, v7}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sget-object v1, Lj6/s;->CF:Lj6/s;

    .line 64
    .line 65
    invoke-static {p2, v1, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p0, p2}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    const/high16 v0, 0x3f800000    # 1.0f

    .line 73
    .line 74
    invoke-static {v1, v0}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {p2}, Lcom/anthropic/claude/settings/j;->R(Lh9/m;)F

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    invoke-static {v0, v1}, Le4/dn;->K(Lj6/w;F)Lj6/w;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-virtual {p2, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    if-nez v0, :cond_5

    .line 95
    .line 96
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 97
    .line 98
    if-ne v4, v0, :cond_6

    .line 99
    .line 100
    :cond_5
    new-instance v4, Li98/b8;

    .line 101
    .line 102
    const/16 v0, 0x14

    .line 103
    .line 104
    invoke-direct {v4, v5, v0}, Li98/b8;-><init>(Ljava/lang/String;B)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :cond_6
    check-cast v4, Lp69/g;

    .line 111
    .line 112
    invoke-static {v6, v7, v4}, Ln1/x;->C(Lj6/w;ZLp69/g;)Lj6/w;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {v0, p2}, Le4/q;->F(Lj6/w;Lh9/m;)V

    .line 117
    .line 118
    .line 119
    shl-int/lit8 v0, v3, 0x3

    .line 120
    .line 121
    and-int/lit16 v0, v0, 0x380

    .line 122
    .line 123
    move-object v2, p2

    .line 124
    move-object v3, p1

    .line 125
    const/4 v1, 0x3

    .line 126
    const/4 v4, 0x0

    .line 127
    const/4 v5, 0x0

    .line 128
    invoke-static/range {v0 .. v5}, Lh12/r;->C(IILh9/m;Li9/d;Lj6/w;Z)V

    .line 129
    .line 130
    .line 131
    const/4 v0, 0x1

    .line 132
    invoke-virtual {p2, v0}, Lh9/bf;->Z(Z)V

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_7
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 137
    .line 138
    .line 139
    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-eqz v0, :cond_8

    .line 144
    .line 145
    new-instance v1, Lj20/c9;

    .line 146
    .line 147
    invoke-direct {v1, p0, p1, p3, v7}, Lj20/c9;-><init>(ILi9/d;IB)V

    .line 148
    .line 149
    .line 150
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 151
    .line 152
    :cond_8
    return-void
.end method

.method public static final D(Ljava/util/ArrayList;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Lh9/m;I)V
    .locals 11

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x2a1587cf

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
    move v3, p4

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    and-int/lit8 v0, p4, 0x8

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p3, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p3, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    :goto_0
    const/4 v3, 0x2

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    :cond_1
    or-int/2addr v3, p4

    .line 32
    :cond_2
    and-int/lit8 v0, p4, 0x30

    .line 33
    .line 34
    if-nez v0, :cond_5

    .line 35
    .line 36
    and-int/lit8 v0, p4, 0x40

    .line 37
    .line 38
    if-nez v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p3, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-virtual {p3, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    :goto_1
    const/16 v1, 0x10

    .line 50
    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    const/16 v1, 0x20

    .line 54
    .line 55
    :cond_4
    or-int/2addr v3, v1

    .line 56
    :cond_5
    and-int/lit16 v0, p4, 0x180

    .line 57
    .line 58
    if-nez v0, :cond_7

    .line 59
    .line 60
    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    const/16 v1, 0x80

    .line 65
    .line 66
    if-eqz v0, :cond_6

    .line 67
    .line 68
    const/16 v1, 0x100

    .line 69
    .line 70
    :cond_6
    or-int/2addr v3, v1

    .line 71
    :cond_7
    and-int/lit16 v0, v3, 0x93

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    const/16 v2, 0x92

    .line 75
    .line 76
    if-eq v0, v2, :cond_8

    .line 77
    .line 78
    const/4 v1, 0x1

    .line 79
    :cond_8
    and-int/lit8 v0, v3, 0x1

    .line 80
    .line 81
    invoke-virtual {p3, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_c

    .line 86
    .line 87
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    const/4 v9, 0x2

    .line 92
    if-nez v0, :cond_a

    .line 93
    .line 94
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    const/4 v4, 0x0

    .line 99
    :cond_9
    if-ge v4, v5, :cond_a

    .line 100
    .line 101
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    add-int/lit8 v4, v4, 0x1

    .line 106
    .line 107
    check-cast v0, Lj20/bg;

    .line 108
    .line 109
    iget v0, v0, Lj20/bg;->D:I

    .line 110
    .line 111
    if-ne v0, v9, :cond_9

    .line 112
    .line 113
    const v0, 0x52d48ec

    .line 114
    .line 115
    .line 116
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 117
    .line 118
    .line 119
    sget-object v0, Lj20/c1;->KC:Lj20/c1;

    .line 120
    .line 121
    and-int/lit8 v1, v3, 0x70

    .line 122
    .line 123
    or-int/lit8 v7, v1, 0x6

    .line 124
    .line 125
    and-int/lit16 v1, v3, 0x380

    .line 126
    .line 127
    or-int/2addr v7, v1

    .line 128
    move-object v1, p1

    .line 129
    move-object v2, p2

    .line 130
    move-object v6, p3

    .line 131
    const/4 v3, 0x0

    .line 132
    const/4 v4, 0x0

    .line 133
    const/4 v5, 0x0

    .line 134
    const/16 v8, 0x38

    .line 135
    .line 136
    invoke-static/range {v0 .. v8}, Lcom/anthropic/claude/settings/j;->L(Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Ljava/lang/String;Ljava/lang/String;Lcom/anthropic/claude/settings/SettingsAppScreen;Lh9/m;II)V

    .line 137
    .line 138
    .line 139
    :goto_2
    const/4 v4, 0x0

    .line 140
    invoke-virtual {p3, v4}, Lh9/bf;->Z(Z)V

    .line 141
    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_a
    const v0, -0x5f834def

    .line 145
    .line 146
    .line 147
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :goto_3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    const/4 v3, 0x0

    .line 156
    :goto_4
    if-ge v3, v1, :cond_d

    .line 157
    .line 158
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    add-int/lit8 v3, v3, 0x1

    .line 163
    .line 164
    check-cast v0, Lj20/bg;

    .line 165
    .line 166
    iget v2, v0, Lj20/bg;->D:I

    .line 167
    .line 168
    if-eq v2, v9, :cond_b

    .line 169
    .line 170
    const v2, 0x289ad1d4

    .line 171
    .line 172
    .line 173
    invoke-virtual {p3, v2}, Lh9/bf;->CD(I)V

    .line 174
    .line 175
    .line 176
    invoke-static {v0, p3, v4}, Lcom/anthropic/claude/settings/j;->F(Lj20/bg;Lh9/m;I)V

    .line 177
    .line 178
    .line 179
    :goto_5
    invoke-virtual {p3, v4}, Lh9/bf;->Z(Z)V

    .line 180
    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_b
    const v0, -0x15406e07

    .line 184
    .line 185
    .line 186
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 187
    .line 188
    .line 189
    goto :goto_5

    .line 190
    :cond_c
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 191
    .line 192
    .line 193
    :cond_d
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    if-eqz v0, :cond_e

    .line 198
    .line 199
    new-instance v10, Li63/c;

    .line 200
    .line 201
    move p3, p4

    .line 202
    const/16 p4, 0x19

    .line 203
    .line 204
    invoke-direct/range {v10 .. v15}, Li63/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 205
    .line 206
    .line 207
    iput-object v10, v0, Lh9/ct;->F:Lp69/j;

    .line 208
    .line 209
    :cond_e
    return-void
.end method

.method public static final F(Lj20/bg;Lh9/m;I)V
    .locals 40

    move-object/from16 v5, p1

    move-object/from16 v6, p0

    iget-object v3, v6, Lj20/bg;->C:Lg98/d;

    check-cast v5, Lh9/bf;

    const v0, 0x6e433130

    invoke-virtual {v5, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move/from16 v1, p2

    if-nez v0, :cond_2

    and-int/lit8 v0, p2, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v5, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v5, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/4 v1, 0x2

    if-eqz v0, :cond_1

    const/4 v1, 0x4

    :cond_1
    or-int v1, v1, p2

    :cond_2
    and-int/lit8 v0, v1, 0x3

    const/4 v2, 0x0

    const/4 v4, 0x2

    if-eq v0, v4, :cond_3

    const/4 v2, 0x1

    :cond_3
    and-int/lit8 v0, v1, 0x1

    invoke-virtual {v5, v2, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_4

    const v0, 0x5d411178

    invoke-virtual {v5, v0}, Lh9/bf;->CD(I)V

    const/4 v1, 0x0

    invoke-static {v3, v5, v1}, Lg98/w;->B(Lg98/d;Lh9/m;I)Lk9/d;

    move-result-object v7

    iget-object v8, v6, Lj20/bg;->B:Ljava/lang/String;

    iget-object v9, v6, Lj20/bg;->F:Lp69/b;

    const v0, 0x7f141849

    invoke-static {v0, v5}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v28

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v0, v2}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    const/4 v2, 0x3

    invoke-static {v0, v1, v2}, Lk51/ft;->G(Lj6/w;Lp69/b;I)Lj6/w;

    move-result-object v10

    move-object/from16 v35, v5

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v36, 0x8

    const/16 v37, 0x0

    const/16 v38, 0x0

    const v39, 0x7effff0

    invoke-static/range {v7 .. v39}, Lh12/r;->L(Lk9/d;Ljava/lang/String;Lp69/b;Lj6/w;ZZLp69/j;Ljava/lang/String;ILjava/lang/String;Lk3/b1;ILh13/n;Le4/cz;JLp69/j;Lh01/b3;ZLp69/b;Lp69/k;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/l;Lp69/j;ZLh13/p;Lh9/m;IIII)V

    invoke-virtual {v5, v1}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_4
    invoke-virtual {v5}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v5}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v1, Li79/cs;

    move/from16 v2, p2

    const/16 v3, 0xb

    invoke-direct {v1, v6, v2, v3}, Li79/cs;-><init>(Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final G(Ld5/dl;Lp69/b;Lj20/w;Ljava/lang/String;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, 0xe4cba74

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p5, 0x6

    .line 10
    .line 11
    move v4, p5

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p4, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v4, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v4, 0x4

    .line 22
    :cond_0
    or-int/2addr v4, p5

    .line 23
    :cond_1
    and-int/lit8 v0, p5, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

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
    or-int/2addr v4, v1

    .line 38
    :cond_3
    and-int/lit16 v0, p5, 0x180

    .line 39
    .line 40
    if-nez v0, :cond_5

    .line 41
    .line 42
    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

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
    or-int/2addr v4, v1

    .line 53
    :cond_5
    and-int/lit16 v0, p5, 0xc00

    .line 54
    .line 55
    if-nez v0, :cond_7

    .line 56
    .line 57
    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    const/16 v1, 0x400

    .line 62
    .line 63
    if-eqz v0, :cond_6

    .line 64
    .line 65
    const/16 v1, 0x800

    .line 66
    .line 67
    :cond_6
    or-int/2addr v4, v1

    .line 68
    :cond_7
    and-int/lit16 v0, v4, 0x493

    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    const/16 v2, 0x492

    .line 72
    .line 73
    if-eq v0, v2, :cond_8

    .line 74
    .line 75
    const/4 v1, 0x1

    .line 76
    :cond_8
    and-int/lit8 v0, v4, 0x1

    .line 77
    .line 78
    invoke-virtual {p4, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_11

    .line 83
    .line 84
    const/4 v1, 0x0

    .line 85
    new-array v5, v1, [Ljava/lang/Object;

    .line 86
    .line 87
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    sget-object v9, Lh9/l;->B:Lh9/bs;

    .line 92
    .line 93
    if-ne v3, v9, :cond_9

    .line 94
    .line 95
    new-instance v3, Lj18/hj;

    .line 96
    .line 97
    const/16 v0, 0x14

    .line 98
    .line 99
    invoke-direct {v3, v0}, Lj18/hj;-><init>(B)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_9
    check-cast v3, Lp69/b;

    .line 106
    .line 107
    const/16 v2, 0x30

    .line 108
    .line 109
    invoke-static {v5, v3, p4, v2}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    check-cast v7, Lh9/cf;

    .line 114
    .line 115
    new-array v3, v1, [Ljava/lang/Object;

    .line 116
    .line 117
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    if-ne v0, v9, :cond_a

    .line 122
    .line 123
    new-instance v0, Lj18/hj;

    .line 124
    .line 125
    const/16 v5, 0x15

    .line 126
    .line 127
    invoke-direct {v0, v5}, Lj18/hj;-><init>(B)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p4, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_a
    check-cast v0, Lp69/b;

    .line 134
    .line 135
    invoke-static {v3, v0, p4, v2}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    check-cast v5, Lh9/c6;

    .line 140
    .line 141
    new-array v3, v1, [Ljava/lang/Object;

    .line 142
    .line 143
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    if-ne v0, v9, :cond_b

    .line 148
    .line 149
    new-instance v0, Lj18/hj;

    .line 150
    .line 151
    const/16 v6, 0x16

    .line 152
    .line 153
    invoke-direct {v0, v6}, Lj18/hj;-><init>(B)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p4, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    :cond_b
    check-cast v0, Lp69/b;

    .line 160
    .line 161
    invoke-static {v3, v0, p4, v2}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    check-cast v6, Lh9/c6;

    .line 166
    .line 167
    new-array v3, v1, [Ljava/lang/Object;

    .line 168
    .line 169
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    if-ne v0, v9, :cond_c

    .line 174
    .line 175
    new-instance v0, Lj18/hj;

    .line 176
    .line 177
    const/16 v1, 0x17

    .line 178
    .line 179
    invoke-direct {v0, v1}, Lj18/hj;-><init>(B)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p4, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :cond_c
    check-cast v0, Lp69/b;

    .line 186
    .line 187
    invoke-static {v3, v0, p4, v2}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v8

    .line 191
    check-cast v8, Lh9/c6;

    .line 192
    .line 193
    invoke-static {p3, p4}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    and-int/lit8 v0, v4, 0x70

    .line 198
    .line 199
    const/4 v1, 0x0

    .line 200
    const/16 v2, 0x20

    .line 201
    .line 202
    if-ne v0, v2, :cond_d

    .line 203
    .line 204
    const/4 v1, 0x1

    .line 205
    :cond_d
    and-int/lit8 v0, v4, 0xe

    .line 206
    .line 207
    const/4 v2, 0x0

    .line 208
    const/4 v4, 0x4

    .line 209
    if-ne v0, v4, :cond_e

    .line 210
    .line 211
    const/4 v2, 0x1

    .line 212
    :cond_e
    or-int/2addr v1, v2

    .line 213
    invoke-virtual {p4, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    or-int/2addr v0, v1

    .line 218
    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    or-int/2addr v0, v1

    .line 223
    invoke-virtual {p4, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    or-int/2addr v0, v1

    .line 228
    invoke-virtual {p4, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    or-int/2addr v0, v1

    .line 233
    invoke-virtual {p4, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    or-int/2addr v0, v1

    .line 238
    invoke-virtual {p4, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    or-int/2addr v1, v0

    .line 243
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    if-nez v1, :cond_f

    .line 248
    .line 249
    if-ne v0, v9, :cond_10

    .line 250
    .line 251
    :cond_f
    new-instance v0, Ld68/kk;

    .line 252
    .line 253
    move-object v1, p1

    .line 254
    move-object v2, p0

    .line 255
    move-object v4, p2

    .line 256
    const/4 v9, 0x6

    .line 257
    invoke-direct/range {v0 .. v9}, Ld68/kk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p4, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :cond_10
    check-cast v0, Lp69/j;

    .line 264
    .line 265
    invoke-static {p4, p0, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 266
    .line 267
    .line 268
    goto :goto_0

    .line 269
    :cond_11
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 270
    .line 271
    .line 272
    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    if-eqz v0, :cond_12

    .line 277
    .line 278
    new-instance v9, Li64/n;

    .line 279
    .line 280
    move p4, p5

    .line 281
    const/16 p5, 0x12

    .line 282
    .line 283
    invoke-direct/range {v9 .. v15}, Li64/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 284
    .line 285
    .line 286
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 287
    .line 288
    :cond_12
    return-void
.end method

.method public static final H(Lj20/c7;Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x5f54f68c

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p5, 0x6

    .line 10
    .line 11
    move v6, p5

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p4, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v6, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v6, 0x4

    .line 22
    :cond_0
    or-int/2addr v6, p5

    .line 23
    :cond_1
    and-int/lit8 v0, p5, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p4, v0}, Lh9/bf;->J(I)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/16 v1, 0x10

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    const/16 v1, 0x20

    .line 40
    .line 41
    :cond_2
    or-int/2addr v6, v1

    .line 42
    :cond_3
    and-int/lit16 v0, p5, 0x180

    .line 43
    .line 44
    if-nez v0, :cond_6

    .line 45
    .line 46
    and-int/lit16 v0, p5, 0x200

    .line 47
    .line 48
    if-nez v0, :cond_4

    .line 49
    .line 50
    invoke-virtual {p4, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    goto :goto_0

    .line 55
    :cond_4
    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    :goto_0
    const/16 v1, 0x80

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    const/16 v1, 0x100

    .line 64
    .line 65
    :cond_5
    or-int/2addr v6, v1

    .line 66
    :cond_6
    and-int/lit16 v0, p5, 0xc00

    .line 67
    .line 68
    if-nez v0, :cond_8

    .line 69
    .line 70
    invoke-virtual {p4, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    const/16 v1, 0x400

    .line 75
    .line 76
    if-eqz v0, :cond_7

    .line 77
    .line 78
    const/16 v1, 0x800

    .line 79
    .line 80
    :cond_7
    or-int/2addr v6, v1

    .line 81
    :cond_8
    and-int/lit16 v0, v6, 0x493

    .line 82
    .line 83
    const/4 v1, 0x0

    .line 84
    const/16 v2, 0x492

    .line 85
    .line 86
    if-eq v0, v2, :cond_9

    .line 87
    .line 88
    const/4 v1, 0x1

    .line 89
    :cond_9
    and-int/lit8 v0, v6, 0x1

    .line 90
    .line 91
    invoke-virtual {p4, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_19

    .line 96
    .line 97
    sget-object v4, Lj20/c1;->CL:Lj20/c1;

    .line 98
    .line 99
    const/4 v9, 0x0

    .line 100
    if-ne p1, v4, :cond_d

    .line 101
    .line 102
    iget-object v0, p0, Lj20/c7;->CK:Lf33/c49;

    .line 103
    .line 104
    if-eqz v0, :cond_d

    .line 105
    .line 106
    iget-object v0, v0, Lf33/c49;->F:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v0, Lg66/bg;

    .line 109
    .line 110
    invoke-virtual {v0}, Lg66/bg;->N()Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_d

    .line 115
    .line 116
    const v0, -0x220e5977

    .line 117
    .line 118
    .line 119
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 120
    .line 121
    .line 122
    and-int/lit8 v0, v6, 0xe

    .line 123
    .line 124
    const/4 v1, 0x0

    .line 125
    const/4 v2, 0x4

    .line 126
    if-ne v0, v2, :cond_a

    .line 127
    .line 128
    const/4 v1, 0x1

    .line 129
    :cond_a
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    const/4 v2, 0x1

    .line 134
    if-nez v1, :cond_b

    .line 135
    .line 136
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 137
    .line 138
    if-ne v3, v0, :cond_c

    .line 139
    .line 140
    :cond_b
    new-instance v3, Lj20/l;

    .line 141
    .line 142
    invoke-direct {v3, p0, v2}, Lj20/l;-><init>(Lj20/c7;B)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_c
    check-cast v3, Lp69/g;

    .line 149
    .line 150
    invoke-static {v9, v3, p4, v9, v2}, Ll01/m;->C(Ll56/d;Lp69/g;Lh9/m;II)V

    .line 151
    .line 152
    .line 153
    :goto_1
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 154
    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_d
    const v0, -0x1fbbf06a

    .line 158
    .line 159
    .line 160
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 161
    .line 162
    .line 163
    goto :goto_1

    .line 164
    :goto_2
    const/4 v3, 0x0

    .line 165
    if-ne p1, v4, :cond_f

    .line 166
    .line 167
    iget-object v0, p0, Lj20/c7;->K2:Lp51/p;

    .line 168
    .line 169
    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Ljava/lang/Boolean;

    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_f

    .line 180
    .line 181
    const v0, -0x220e4194

    .line 182
    .line 183
    .line 184
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 185
    .line 186
    .line 187
    sget v0, Lh13/q;->B:F

    .line 188
    .line 189
    invoke-static {p4}, Lh13/q;->F(Lh9/m;)F

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    sget-object v1, Lj93/b4;->C:Lj93/bq;

    .line 194
    .line 195
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    const/high16 v1, 0x42400000    # 48.0f

    .line 199
    .line 200
    invoke-static {v0, v1}, Lo6/h;->D(FF)I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    if-ltz v0, :cond_e

    .line 205
    .line 206
    const/4 v3, 0x1

    .line 207
    :cond_e
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 208
    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_f
    const v0, -0x1fb9ec17

    .line 212
    .line 213
    .line 214
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 218
    .line 219
    .line 220
    :goto_3
    move-object v0, p1

    .line 221
    move-object v1, p2

    .line 222
    move-object v2, p3

    .line 223
    if-eqz v3, :cond_12

    .line 224
    .line 225
    const v3, -0x1fb8e94b

    .line 226
    .line 227
    .line 228
    invoke-virtual {p4, v3}, Lh9/bf;->CD(I)V

    .line 229
    .line 230
    .line 231
    shr-int/lit8 v3, v6, 0x3

    .line 232
    .line 233
    and-int/lit16 v5, v3, 0x3fe

    .line 234
    .line 235
    move-object v4, p4

    .line 236
    const/4 v3, 0x0

    .line 237
    const/16 v6, 0x8

    .line 238
    .line 239
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/settings/j;->T(Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Lcom/anthropic/claude/settings/SettingsAppScreen;Lh9/m;II)Lj20/r;

    .line 240
    .line 241
    .line 242
    move-result-object v5

    .line 243
    iget-object v0, p0, Lj20/c7;->K4:Lp51/p;

    .line 244
    .line 245
    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    check-cast v3, Lk73/h2;

    .line 250
    .line 251
    invoke-virtual {v3}, Lk73/h2;->D()Lc92/bt;

    .line 252
    .line 253
    .line 254
    move-result-object v4

    .line 255
    const/4 v8, 0x0

    .line 256
    if-eqz v4, :cond_11

    .line 257
    .line 258
    iget-object v0, v3, Lk73/h2;->B:Lk73/gl;

    .line 259
    .line 260
    invoke-virtual {v3}, Lk73/h2;->G()Lp80/n;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    sget-wide v6, Lk73/h2;->L:J

    .line 265
    .line 266
    invoke-virtual {v3}, Lk73/h2;->C()Ljava/util/List;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    invoke-virtual {v0, v1, v6, v7, v2}, Lk73/gl;->N(Lp80/n;JLjava/util/List;)Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-eqz v0, :cond_10

    .line 275
    .line 276
    const/4 v4, 0x0

    .line 277
    :cond_10
    if-eqz v4, :cond_11

    .line 278
    .line 279
    iget v0, v4, Lc92/bt;->D:I

    .line 280
    .line 281
    iget-object v1, v4, Lc92/bt;->F:Lc92/v;

    .line 282
    .line 283
    new-instance v8, Lk73/b0;

    .line 284
    .line 285
    const/16 v2, 0x64

    .line 286
    .line 287
    invoke-static {v0, v9, v2}, Lp76/v;->K(III)I

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    invoke-static {v1}, Lj77/f6;->C6(Lc92/v;)I

    .line 292
    .line 293
    .line 294
    move-result v1

    .line 295
    invoke-direct {v8, v0, v1}, Lk73/b0;-><init>(II)V

    .line 296
    .line 297
    .line 298
    :cond_11
    invoke-static {v5, v8, p4, v9}, Li93/x;->B5(Lj20/r;Lk73/b0;Lh9/m;I)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    if-eqz v0, :cond_1a

    .line 309
    .line 310
    new-instance v9, Lj20/cb;

    .line 311
    .line 312
    move p4, p5

    .line 313
    const/4 p5, 0x0

    .line 314
    invoke-direct/range {v9 .. v15}, Lj20/cb;-><init>(Lj20/c7;Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;IB)V

    .line 315
    .line 316
    .line 317
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 318
    .line 319
    return-void

    .line 320
    :cond_12
    const v3, -0x1fb7050a

    .line 321
    .line 322
    .line 323
    invoke-virtual {p4, v3}, Lh9/bf;->CD(I)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 327
    .line 328
    .line 329
    sget-object v3, Lj20/c1;->CK:Lj20/c1;

    .line 330
    .line 331
    const/4 v4, 0x0

    .line 332
    if-ne p1, v3, :cond_16

    .line 333
    .line 334
    const v8, -0x1fb5b2f2

    .line 335
    .line 336
    .line 337
    invoke-virtual {p4, v8}, Lh9/bf;->CD(I)V

    .line 338
    .line 339
    .line 340
    iget-object v3, p0, Lj20/c7;->CK:Lf33/c49;

    .line 341
    .line 342
    if-eqz v3, :cond_13

    .line 343
    .line 344
    iget-object v3, v3, Lf33/c49;->F:Ljava/lang/Object;

    .line 345
    .line 346
    check-cast v3, Lg66/bg;

    .line 347
    .line 348
    invoke-virtual {v3}, Lg66/bg;->G()Lc78/ds;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    invoke-static {v3}, Lc78/cf;->G(Lc78/ds;)Lc78/g1;

    .line 353
    .line 354
    .line 355
    move-result-object v5

    .line 356
    sget-object v7, Lc78/g1;->CG:Lc78/g1;

    .line 357
    .line 358
    if-ne v5, v7, :cond_14

    .line 359
    .line 360
    iget-object v5, v3, Lc78/ds;->H:Ljava/lang/String;

    .line 361
    .line 362
    if-nez v5, :cond_14

    .line 363
    .line 364
    :cond_13
    const/4 v3, 0x0

    .line 365
    :cond_14
    if-nez v3, :cond_15

    .line 366
    .line 367
    const v3, -0x1fb5b2f3

    .line 368
    .line 369
    .line 370
    invoke-virtual {p4, v3}, Lh9/bf;->CD(I)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 374
    .line 375
    .line 376
    goto :goto_4

    .line 377
    :cond_15
    invoke-virtual {p4, v8}, Lh9/bf;->CD(I)V

    .line 378
    .line 379
    .line 380
    invoke-static {v3}, Lc78/cf;->G(Lc78/ds;)Lc78/g1;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    iget-object v5, v3, Lc78/ds;->G:Lc78/fc;

    .line 385
    .line 386
    iget-object v3, v3, Lc78/ds;->H:Ljava/lang/String;

    .line 387
    .line 388
    invoke-static {v4, v5, v3, p4}, Li94/c2;->BX(Lc78/g1;Lc78/fc;Ljava/lang/String;Lh9/m;)Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 393
    .line 394
    .line 395
    :goto_4
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 396
    .line 397
    .line 398
    goto :goto_5

    .line 399
    :cond_16
    const v3, -0x1fb48cef

    .line 400
    .line 401
    .line 402
    invoke-virtual {p4, v3}, Lh9/bf;->CD(I)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 406
    .line 407
    .line 408
    :goto_5
    iget-object v3, p0, Lj20/c7;->K3:Lj20/bk;

    .line 409
    .line 410
    iget-object v3, v3, Lj20/bk;->CF:Lj20/bw;

    .line 411
    .line 412
    invoke-interface {v3, p1}, Lj20/bw;->B(Lj20/c1;)I

    .line 413
    .line 414
    .line 415
    move-result v3

    .line 416
    invoke-static {v3, p4}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v3

    .line 420
    iget-object v5, p0, Lj20/c7;->K3:Lj20/bk;

    .line 421
    .line 422
    invoke-virtual {v5, p1}, Lj20/bk;->F(Lj20/c1;)Ljava/util/ArrayList;

    .line 423
    .line 424
    .line 425
    move-result-object v5

    .line 426
    invoke-static {v5}, Lp52/b2;->D9(Ljava/util/List;)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v5

    .line 430
    move-object v7, v5

    .line 431
    check-cast v7, Lj20/c1;

    .line 432
    .line 433
    sget-object v7, Lj20/c1;->K2:Lj20/c1;

    .line 434
    .line 435
    if-eq p1, v7, :cond_17

    .line 436
    .line 437
    const/4 v5, 0x0

    .line 438
    :cond_17
    check-cast v5, Lj20/c1;

    .line 439
    .line 440
    if-nez v5, :cond_18

    .line 441
    .line 442
    move-object v5, p1

    .line 443
    :cond_18
    invoke-static {v5}, Lcom/anthropic/claude/settings/g;->B(Lj20/c1;)Lcom/anthropic/claude/settings/SettingsAppScreen;

    .line 444
    .line 445
    .line 446
    move-result-object v5

    .line 447
    shr-int/lit8 v6, v6, 0x3

    .line 448
    .line 449
    and-int/lit16 v7, v6, 0x3fe

    .line 450
    .line 451
    move-object v6, p4

    .line 452
    const/4 v8, 0x0

    .line 453
    invoke-static/range {v0 .. v8}, Lcom/anthropic/claude/settings/j;->L(Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Ljava/lang/String;Ljava/lang/String;Lcom/anthropic/claude/settings/SettingsAppScreen;Lh9/m;II)V

    .line 454
    .line 455
    .line 456
    goto :goto_6

    .line 457
    :cond_19
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 458
    .line 459
    .line 460
    :goto_6
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    if-eqz v0, :cond_1a

    .line 465
    .line 466
    new-instance v9, Lj20/cb;

    .line 467
    .line 468
    move p4, p5

    .line 469
    const/4 p5, 0x1

    .line 470
    invoke-direct/range {v9 .. v15}, Lj20/cb;-><init>(Lj20/c7;Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;IB)V

    .line 471
    .line 472
    .line 473
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 474
    .line 475
    :cond_1a
    return-void
.end method

.method public static final J(Lp69/b;Lh9/m;I)V
    .locals 54

    move-object/from16 v6, p1

    check-cast v6, Lh9/bf;

    const v0, -0x6a047f29

    invoke-virtual {v6, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move/from16 v3, p2

    move-object/from16 v4, p0

    if-nez v0, :cond_1

    invoke-virtual {v6, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, p2, v3

    :cond_1
    and-int/lit8 v0, v3, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_2

    const/4 v1, 0x1

    :cond_2
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v6, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v0, v0, Lg98/c;->GS:Lg98/d;

    invoke-static {v0, v6, v2}, Lg98/w;->B(Lg98/d;Lh9/m;I)Lk9/d;

    move-result-object v21

    const v0, 0x7f1412ff

    invoke-static {v0, v6}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v22

    sget v0, Lh13/q;->B:F

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v6}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->M()J

    move-result-wide v7

    move-object/from16 v19, v6

    const-wide/16 v9, 0x0

    move-wide v11, v9

    move-wide v13, v9

    move-wide v15, v9

    const-wide/16 v17, 0x0

    const/16 v20, 0x3e

    invoke-static/range {v7 .. v20}, Lh13/q;->B(JJJJJJLh9/m;I)Lh13/n;

    move-result-object v33

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v24

    shl-int/lit8 v0, v3, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit16 v0, v0, 0xc08

    move-object/from16 v23, p0

    move-object/from16 v49, v6

    move/from16 v50, v0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const v53, 0x7ffeff0

    invoke-static/range {v21 .. v53}, Lh12/r;->L(Lk9/d;Ljava/lang/String;Lp69/b;Lj6/w;ZZLp69/j;Ljava/lang/String;ILjava/lang/String;Lk3/b1;ILh13/n;Le4/cz;JLp69/j;Lh01/b3;ZLp69/b;Lp69/k;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/l;Lp69/j;ZLh13/p;Lh9/m;IIII)V

    goto :goto_0

    :cond_3
    invoke-virtual {v6}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v6}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v1, Lg45/t;

    move/from16 v3, p2

    const/16 v5, 0x15

    invoke-direct {v1, v4, v2, v3, v5}, Lg45/t;-><init>(Lp69/b;ZIB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4
    return-void
.end method

.method public static final K(Lj20/r;Ljava/lang/String;Lg98/d;Lp69/j;Lh01/b3;Lh9/m;II)V
    .locals 45

    move-object/from16 v7, p5

    move-object/from16 v5, p0

    iget-object v4, v5, Lj20/r;->B:Lj20/c1;

    check-cast v7, Lh9/bf;

    const v0, 0x178fa7b

    invoke-virtual {v7, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p6, 0x6

    move/from16 v3, p6

    if-nez v0, :cond_1

    invoke-virtual {v7, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p6

    :cond_1
    and-int/lit8 v0, p6, 0x30

    if-nez v0, :cond_4

    and-int/lit8 v0, p7, 0x2

    if-nez v0, :cond_2

    move-object/from16 v0, p1

    invoke-virtual {v7, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x20

    if-nez v0, :cond_3

    :cond_2
    const/16 v1, 0x10

    :cond_3
    or-int/2addr v3, v1

    :cond_4
    move/from16 v6, p6

    and-int/lit16 v0, v6, 0x180

    if-nez v0, :cond_7

    and-int/lit8 v0, p7, 0x4

    if-nez v0, :cond_5

    move-object/from16 v0, p2

    invoke-virtual {v7, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x100

    if-nez v0, :cond_6

    :cond_5
    const/16 v1, 0x80

    :cond_6
    or-int/2addr v3, v1

    :cond_7
    and-int/lit8 v15, p7, 0x8

    if-eqz v15, :cond_8

    or-int/lit16 v3, v3, 0xc00

    goto :goto_0

    :cond_8
    and-int/lit16 v0, v6, 0xc00

    if-nez v0, :cond_a

    move-object/from16 v0, p3

    invoke-virtual {v7, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_9

    const/16 v1, 0x800

    :cond_9
    or-int/2addr v3, v1

    :cond_a
    :goto_0
    and-int/lit8 v16, p7, 0x10

    if-eqz v16, :cond_b

    or-int/lit16 v3, v3, 0x6000

    goto :goto_1

    :cond_b
    and-int/lit16 v0, v6, 0x6000

    if-nez v0, :cond_d

    move-object/from16 v0, p4

    invoke-virtual {v7, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_c

    const/16 v1, 0x4000

    :cond_c
    or-int/2addr v3, v1

    :cond_d
    :goto_1
    and-int/lit16 v0, v3, 0x2493

    const/4 v1, 0x0

    const/16 v2, 0x2492

    if-eq v0, v2, :cond_e

    const/4 v1, 0x1

    :cond_e
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v7, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_16

    invoke-virtual {v7}, Lh9/bf;->C6()V

    and-int/lit8 v0, p6, 0x1

    if-eqz v0, :cond_10

    invoke-virtual {v7}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_10

    invoke-virtual {v7}, Lh9/bf;->C4()V

    and-int/lit8 v0, p7, 0x2

    if-eqz v0, :cond_f

    and-int/lit8 v3, v3, -0x71

    :cond_f
    and-int/lit8 v0, p7, 0x4

    if-eqz v0, :cond_14

    and-int/lit16 v3, v3, -0x381

    goto :goto_2

    :cond_10
    and-int/lit8 v0, p7, 0x2

    if-eqz v0, :cond_11

    iget v0, v4, Lj20/c1;->CG:I

    invoke-static {v0, v7}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object p1

    and-int/lit8 v3, v3, -0x71

    :cond_11
    and-int/lit8 v0, p7, 0x4

    if-eqz v0, :cond_12

    iget-object v0, v4, Lj20/c1;->CF:Lg98/d;

    move-object/from16 p2, v0

    and-int/lit16 v3, v3, -0x381

    :cond_12
    if-eqz v15, :cond_13

    const/16 p3, 0x0

    :cond_13
    if-eqz v16, :cond_14

    sget-object p4, Lh01/b2;->CH:Lh01/b2;

    :cond_14
    :goto_2
    invoke-virtual {v7}, Lh9/bf;->B0()V

    if-nez p2, :cond_15

    const v0, 0x5d69089f

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    const/4 v8, 0x0

    :goto_3
    const/4 v0, 0x0

    invoke-virtual {v7, v0}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_15
    const v0, -0x78db945e

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v3, 0x6

    and-int/lit8 v0, v0, 0xe

    move-object/from16 v1, p2

    invoke-static {v1, v7, v0}, Lg98/w;->B(Lg98/d;Lh9/m;I)Lk9/d;

    move-result-object v8

    goto :goto_3

    :goto_4
    iget-object v10, v5, Lj20/r;->D:Lp69/b;

    iget-boolean v13, v5, Lj20/r;->C:Z

    const v0, 0x7f141849

    invoke-static {v0, v7}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v29

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    iget-object v1, v5, Lj20/r;->F:Lj6/w;

    invoke-interface {v0, v1}, Lj6/w;->TS(Lj6/w;)Lj6/w;

    move-result-object v11

    and-int/lit8 v0, v3, 0x70

    or-int/lit8 v37, v0, 0x8

    shl-int/lit8 v38, v3, 0x6

    const/high16 v0, 0x3f0000

    and-int v38, v38, v0

    move-object/from16 v9, p1

    move-object/from16 v24, p3

    move-object/from16 v25, p4

    move-object/from16 v36, v7

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x1

    const/16 v35, 0x0

    const/high16 v39, 0x30000

    const v40, 0x5ee7fd0

    invoke-static/range {v8 .. v40}, Lh12/r;->L(Lk9/d;Ljava/lang/String;Lp69/b;Lj6/w;ZZLp69/j;Ljava/lang/String;ILjava/lang/String;Lk3/b1;ILh13/n;Le4/cz;JLp69/j;Lh01/b3;ZLp69/b;Lp69/k;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/l;Lp69/j;ZLh13/p;Lh9/m;IIII)V

    goto :goto_5

    :cond_16
    invoke-virtual {v7}, Lh9/bf;->C4()V

    :goto_5
    invoke-virtual {v7}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_17

    new-instance v41, Lh36/l;

    move/from16 v43, p6

    move/from16 v44, p7

    const/16 v42, 0x7

    invoke-direct/range {v41 .. v49}, Lh36/l;-><init>(BIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v41

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_17
    return-void
.end method

.method public static final L(Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Ljava/lang/String;Ljava/lang/String;Lcom/anthropic/claude/settings/SettingsAppScreen;Lh9/m;II)V
    .locals 8

    .line 1
    check-cast p6, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x678689f7

    .line 4
    .line 5
    .line 6
    invoke-virtual {p6, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p7, 0x6

    .line 10
    .line 11
    move v3, p7

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p6, v0}, Lh9/bf;->J(I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v3, 0x2

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    :cond_0
    or-int/2addr v3, p7

    .line 27
    :cond_1
    and-int/lit8 v0, p7, 0x30

    .line 28
    .line 29
    if-nez v0, :cond_4

    .line 30
    .line 31
    and-int/lit8 v0, p7, 0x40

    .line 32
    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {p6, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {p6, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    :goto_0
    const/16 v1, 0x10

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const/16 v1, 0x20

    .line 49
    .line 50
    :cond_3
    or-int/2addr v3, v1

    .line 51
    :cond_4
    and-int/lit16 v0, p7, 0x180

    .line 52
    .line 53
    if-nez v0, :cond_6

    .line 54
    .line 55
    invoke-virtual {p6, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/16 v1, 0x80

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    const/16 v1, 0x100

    .line 64
    .line 65
    :cond_5
    or-int/2addr v3, v1

    .line 66
    :cond_6
    and-int/lit16 v0, p7, 0xc00

    .line 67
    .line 68
    if-nez v0, :cond_9

    .line 69
    .line 70
    and-int/lit8 v0, p8, 0x8

    .line 71
    .line 72
    if-nez v0, :cond_7

    .line 73
    .line 74
    invoke-virtual {p6, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    const/16 v1, 0x800

    .line 79
    .line 80
    if-nez v0, :cond_8

    .line 81
    .line 82
    :cond_7
    const/16 v1, 0x400

    .line 83
    .line 84
    :cond_8
    or-int/2addr v3, v1

    .line 85
    :cond_9
    and-int/lit8 v4, p8, 0x10

    .line 86
    .line 87
    if-eqz v4, :cond_a

    .line 88
    .line 89
    or-int/lit16 v3, v3, 0x6000

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_a
    and-int/lit16 v0, p7, 0x6000

    .line 93
    .line 94
    if-nez v0, :cond_c

    .line 95
    .line 96
    invoke-virtual {p6, p4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    const/16 v1, 0x2000

    .line 101
    .line 102
    if-eqz v0, :cond_b

    .line 103
    .line 104
    const/16 v1, 0x4000

    .line 105
    .line 106
    :cond_b
    or-int/2addr v3, v1

    .line 107
    :cond_c
    :goto_1
    const/high16 v0, 0x30000

    .line 108
    .line 109
    and-int/2addr v0, p7

    .line 110
    if-nez v0, :cond_f

    .line 111
    .line 112
    and-int/lit8 v0, p8, 0x20

    .line 113
    .line 114
    const/high16 v1, 0x10000

    .line 115
    .line 116
    if-nez v0, :cond_e

    .line 117
    .line 118
    const/high16 v0, 0x40000

    .line 119
    .line 120
    and-int/2addr v0, p7

    .line 121
    if-nez v0, :cond_d

    .line 122
    .line 123
    invoke-virtual {p6, p5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    goto :goto_2

    .line 128
    :cond_d
    invoke-virtual {p6, p5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    :goto_2
    if-eqz v0, :cond_e

    .line 133
    .line 134
    const/high16 v1, 0x20000

    .line 135
    .line 136
    :cond_e
    or-int/2addr v3, v1

    .line 137
    :cond_f
    const v0, 0x12493

    .line 138
    .line 139
    .line 140
    and-int/2addr v0, v3

    .line 141
    const/4 v1, 0x0

    .line 142
    const v2, 0x12492

    .line 143
    .line 144
    .line 145
    if-eq v0, v2, :cond_10

    .line 146
    .line 147
    const/4 v1, 0x1

    .line 148
    :cond_10
    and-int/lit8 v0, v3, 0x1

    .line 149
    .line 150
    invoke-virtual {p6, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_17

    .line 155
    .line 156
    invoke-virtual {p6}, Lh9/bf;->C6()V

    .line 157
    .line 158
    .line 159
    and-int/lit8 v0, p7, 0x1

    .line 160
    .line 161
    const v1, -0x70001

    .line 162
    .line 163
    .line 164
    if-eqz v0, :cond_12

    .line 165
    .line 166
    invoke-virtual {p6}, Lh9/bf;->BC()Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-nez v0, :cond_12

    .line 171
    .line 172
    invoke-virtual {p6}, Lh9/bf;->C4()V

    .line 173
    .line 174
    .line 175
    and-int/lit8 v0, p8, 0x8

    .line 176
    .line 177
    if-eqz v0, :cond_11

    .line 178
    .line 179
    and-int/lit16 v3, v3, -0x1c01

    .line 180
    .line 181
    :cond_11
    and-int/lit8 v0, p8, 0x20

    .line 182
    .line 183
    if-eqz v0, :cond_15

    .line 184
    .line 185
    and-int/2addr v3, v1

    .line 186
    goto :goto_3

    .line 187
    :cond_12
    and-int/lit8 v0, p8, 0x8

    .line 188
    .line 189
    if-eqz v0, :cond_13

    .line 190
    .line 191
    iget v0, p0, Lj20/c1;->CG:I

    .line 192
    .line 193
    invoke-static {v0, p6}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p3

    .line 197
    and-int/lit16 v3, v3, -0x1c01

    .line 198
    .line 199
    :cond_13
    if-eqz v4, :cond_14

    .line 200
    .line 201
    const/4 p4, 0x0

    .line 202
    :cond_14
    and-int/lit8 v0, p8, 0x20

    .line 203
    .line 204
    if-eqz v0, :cond_15

    .line 205
    .line 206
    invoke-static {p0}, Lcom/anthropic/claude/settings/g;->B(Lj20/c1;)Lcom/anthropic/claude/settings/SettingsAppScreen;

    .line 207
    .line 208
    .line 209
    move-result-object p5

    .line 210
    and-int/2addr v3, v1

    .line 211
    :cond_15
    :goto_3
    invoke-virtual {p6}, Lh9/bf;->B0()V

    .line 212
    .line 213
    .line 214
    and-int/lit16 v5, v3, 0x3fe

    .line 215
    .line 216
    shr-int/lit8 v7, v3, 0x6

    .line 217
    .line 218
    and-int/lit16 v0, v7, 0x1c00

    .line 219
    .line 220
    or-int/2addr v5, v0

    .line 221
    move-object v0, p0

    .line 222
    move-object v1, p1

    .line 223
    move-object v2, p2

    .line 224
    move-object v3, p5

    .line 225
    move-object v4, p6

    .line 226
    const/4 v6, 0x0

    .line 227
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/settings/j;->T(Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Lcom/anthropic/claude/settings/SettingsAppScreen;Lh9/m;II)Lj20/r;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    if-nez p4, :cond_16

    .line 232
    .line 233
    const v1, -0x616bba30

    .line 234
    .line 235
    .line 236
    invoke-virtual {p6, v1}, Lh9/bf;->CD(I)V

    .line 237
    .line 238
    .line 239
    const/4 v3, 0x0

    .line 240
    :goto_4
    invoke-virtual {p6, v6}, Lh9/bf;->Z(Z)V

    .line 241
    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_16
    const v1, -0x616bba2f

    .line 245
    .line 246
    .line 247
    invoke-virtual {p6, v1}, Lh9/bf;->CD(I)V

    .line 248
    .line 249
    .line 250
    new-instance v1, Lh88/b8;

    .line 251
    .line 252
    const/16 v2, 0x1a

    .line 253
    .line 254
    invoke-direct {v1, p4, v2}, Lh88/b8;-><init>(Ljava/lang/String;B)V

    .line 255
    .line 256
    .line 257
    const v2, 0x67b7cff1

    .line 258
    .line 259
    .line 260
    invoke-static {v2, v1, p6}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    goto :goto_4

    .line 265
    :goto_5
    new-instance v4, Lh01/b1;

    .line 266
    .line 267
    const/4 v1, 0x2

    .line 268
    const/4 v2, 0x1

    .line 269
    invoke-direct {v4, v2, v1}, Lh01/b1;-><init>(II)V

    .line 270
    .line 271
    .line 272
    and-int/lit8 v1, v7, 0x70

    .line 273
    .line 274
    or-int/lit16 v6, v1, 0x6000

    .line 275
    .line 276
    move-object v1, p3

    .line 277
    move-object v5, p6

    .line 278
    const/4 v2, 0x0

    .line 279
    const/4 v7, 0x4

    .line 280
    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/settings/j;->K(Lj20/r;Ljava/lang/String;Lg98/d;Lp69/j;Lh01/b3;Lh9/m;II)V

    .line 281
    .line 282
    .line 283
    goto :goto_6

    .line 284
    :cond_17
    invoke-virtual {p6}, Lh9/bf;->C4()V

    .line 285
    .line 286
    .line 287
    :goto_6
    invoke-virtual {p6}, Lh9/bf;->B5()Lh9/ct;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    if-eqz v0, :cond_18

    .line 292
    .line 293
    new-instance v7, Lh01/v;

    .line 294
    .line 295
    move p6, p7

    .line 296
    move/from16 p7, p8

    .line 297
    .line 298
    invoke-direct/range {v7 .. v15}, Lh01/v;-><init>(Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Ljava/lang/String;Ljava/lang/String;Lcom/anthropic/claude/settings/SettingsAppScreen;II)V

    .line 299
    .line 300
    .line 301
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 302
    .line 303
    :cond_18
    return-void
.end method

.method public static final M(Lj20/c7;Ljava/util/List;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Ljava/util/List;Lh9/m;II)V
    .locals 8

    .line 1
    check-cast p5, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x7cff283b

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
    move v6, p6

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p5, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v6, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v6, 0x4

    .line 22
    :cond_0
    or-int/2addr v6, p6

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
    or-int/2addr v6, v1

    .line 47
    :cond_4
    and-int/lit16 v0, p6, 0x180

    .line 48
    .line 49
    if-nez v0, :cond_7

    .line 50
    .line 51
    and-int/lit16 v0, p6, 0x200

    .line 52
    .line 53
    if-nez v0, :cond_5

    .line 54
    .line 55
    invoke-virtual {p5, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    goto :goto_1

    .line 60
    :cond_5
    invoke-virtual {p5, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    :goto_1
    const/16 v1, 0x80

    .line 65
    .line 66
    if-eqz v0, :cond_6

    .line 67
    .line 68
    const/16 v1, 0x100

    .line 69
    .line 70
    :cond_6
    or-int/2addr v6, v1

    .line 71
    :cond_7
    and-int/lit16 v0, p6, 0xc00

    .line 72
    .line 73
    if-nez v0, :cond_9

    .line 74
    .line 75
    invoke-virtual {p5, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    const/16 v1, 0x400

    .line 80
    .line 81
    if-eqz v0, :cond_8

    .line 82
    .line 83
    const/16 v1, 0x800

    .line 84
    .line 85
    :cond_8
    or-int/2addr v6, v1

    .line 86
    :cond_9
    and-int/lit8 v3, p7, 0x10

    .line 87
    .line 88
    if-eqz v3, :cond_a

    .line 89
    .line 90
    or-int/lit16 v6, v6, 0x6000

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_a
    and-int/lit16 v0, p6, 0x6000

    .line 94
    .line 95
    if-nez v0, :cond_d

    .line 96
    .line 97
    const v0, 0x8000

    .line 98
    .line 99
    .line 100
    and-int/2addr v0, p6

    .line 101
    if-nez v0, :cond_b

    .line 102
    .line 103
    invoke-virtual {p5, p4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    goto :goto_2

    .line 108
    :cond_b
    invoke-virtual {p5, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    :goto_2
    const/16 v1, 0x2000

    .line 113
    .line 114
    if-eqz v0, :cond_c

    .line 115
    .line 116
    const/16 v1, 0x4000

    .line 117
    .line 118
    :cond_c
    or-int/2addr v6, v1

    .line 119
    :cond_d
    :goto_3
    and-int/lit16 v0, v6, 0x2493

    .line 120
    .line 121
    const/4 v1, 0x0

    .line 122
    const/16 v2, 0x2492

    .line 123
    .line 124
    if-eq v0, v2, :cond_e

    .line 125
    .line 126
    const/4 v1, 0x1

    .line 127
    :cond_e
    and-int/lit8 v0, v6, 0x1

    .line 128
    .line 129
    invoke-virtual {p5, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_13

    .line 134
    .line 135
    if-eqz v3, :cond_f

    .line 136
    .line 137
    sget-object p4, Lp52/b9;->CF:Lp52/b9;

    .line 138
    .line 139
    :cond_f
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_14

    .line 148
    .line 149
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    check-cast v1, Lj20/c1;

    .line 154
    .line 155
    const v0, -0x631ccf17

    .line 156
    .line 157
    .line 158
    invoke-virtual {p5, v0, v1}, Lh9/bf;->C8(ILjava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    and-int/lit16 v5, v6, 0x1f8e

    .line 162
    .line 163
    move-object v0, p0

    .line 164
    move-object v2, p2

    .line 165
    move-object v3, p3

    .line 166
    move-object v4, p5

    .line 167
    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/settings/j;->H(Lj20/c7;Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Lh9/m;I)V

    .line 168
    .line 169
    .line 170
    sget-object v0, Lj20/c1;->CJ:Lj20/c1;

    .line 171
    .line 172
    const/4 v3, 0x0

    .line 173
    if-ne v1, v0, :cond_12

    .line 174
    .line 175
    const v0, -0x7b347d

    .line 176
    .line 177
    .line 178
    invoke-virtual {p5, v0}, Lh9/bf;->CD(I)V

    .line 179
    .line 180
    .line 181
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    if-eqz v1, :cond_11

    .line 190
    .line 191
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    check-cast v1, Lj20/bg;

    .line 196
    .line 197
    iget v2, v1, Lj20/bg;->D:I

    .line 198
    .line 199
    const/4 v4, 0x4

    .line 200
    if-ne v2, v4, :cond_10

    .line 201
    .line 202
    const v2, 0x5084a33f

    .line 203
    .line 204
    .line 205
    invoke-virtual {p5, v2}, Lh9/bf;->CD(I)V

    .line 206
    .line 207
    .line 208
    invoke-static {v1, p5, v3}, Lcom/anthropic/claude/settings/j;->F(Lj20/bg;Lh9/m;I)V

    .line 209
    .line 210
    .line 211
    :goto_6
    invoke-virtual {p5, v3}, Lh9/bf;->Z(Z)V

    .line 212
    .line 213
    .line 214
    goto :goto_5

    .line 215
    :cond_10
    const v1, -0x3ff01212

    .line 216
    .line 217
    .line 218
    invoke-virtual {p5, v1}, Lh9/bf;->CD(I)V

    .line 219
    .line 220
    .line 221
    goto :goto_6

    .line 222
    :cond_11
    :goto_7
    invoke-virtual {p5, v3}, Lh9/bf;->Z(Z)V

    .line 223
    .line 224
    .line 225
    goto :goto_8

    .line 226
    :cond_12
    const v0, -0x7a1af2

    .line 227
    .line 228
    .line 229
    invoke-virtual {p5, v0}, Lh9/bf;->CD(I)V

    .line 230
    .line 231
    .line 232
    goto :goto_7

    .line 233
    :goto_8
    invoke-virtual {p5, v3}, Lh9/bf;->Z(Z)V

    .line 234
    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_13
    invoke-virtual {p5}, Lh9/bf;->C4()V

    .line 238
    .line 239
    .line 240
    :cond_14
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    if-eqz v0, :cond_15

    .line 245
    .line 246
    new-instance v4, Lh36/l;

    .line 247
    .line 248
    move v6, p6

    .line 249
    move v7, p7

    .line 250
    const/4 v5, 0x6

    .line 251
    invoke-direct/range {v4 .. v12}, Lh36/l;-><init>(BIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    iput-object v4, v0, Lh9/ct;->F:Lp69/j;

    .line 255
    .line 256
    :cond_15
    return-void
.end method

.method public static final N(Lj20/p;Li9/d;Lh9/m;I)V
    .locals 7

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x344a9f44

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
    if-nez v0, :cond_2

    .line 13
    .line 14
    and-int/lit8 v0, p3, 0x8

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p2, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p2, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    :goto_0
    const/4 v3, 0x2

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    :cond_1
    or-int/2addr v3, p3

    .line 32
    :cond_2
    and-int/lit8 v0, p3, 0x30

    .line 33
    .line 34
    if-nez v0, :cond_4

    .line 35
    .line 36
    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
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
    and-int/lit8 v0, v3, 0x13

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    const/16 v2, 0x12

    .line 51
    .line 52
    if-eq v0, v2, :cond_5

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    :cond_5
    and-int/lit8 v0, v3, 0x1

    .line 56
    .line 57
    invoke-virtual {p2, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_7

    .line 62
    .line 63
    sget-object v0, Lcom/anthropic/claude/settings/j;->C:Lh9/b7;

    .line 64
    .line 65
    invoke-virtual {v0, p0}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    sget-object v0, Lh13/t;->B:Lh9/b7;

    .line 70
    .line 71
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    sget-object v1, Lh9/l;->B:Lh9/bs;

    .line 78
    .line 79
    if-ne v3, v1, :cond_6

    .line 80
    .line 81
    new-instance v3, Lj18/bk1;

    .line 82
    .line 83
    const/16 v1, 0xe

    .line 84
    .line 85
    invoke-direct {v3, v1}, Lj18/bk1;-><init>(B)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_6
    check-cast v3, Lp69/g;

    .line 92
    .line 93
    sget-object v1, Lp51/b2;->B:Lp51/b2;

    .line 94
    .line 95
    move-object v4, p2

    .line 96
    const/16 v5, 0xdb0

    .line 97
    .line 98
    invoke-static/range {v0 .. v5}, Lk67/bc_;->B2(Lh9/cr;Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;I)Lh9/cs;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    filled-new-array {v6, v0}, [Lh9/cs;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    new-instance v1, Lh02/bj;

    .line 107
    .line 108
    const/16 v2, 0x16

    .line 109
    .line 110
    invoke-direct {v1, p1, v2}, Lh02/bj;-><init>(Li9/d;B)V

    .line 111
    .line 112
    .line 113
    const v2, -0x5e507d7c

    .line 114
    .line 115
    .line 116
    invoke-static {v2, v1, p2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    const/16 v2, 0x30

    .line 121
    .line 122
    invoke-static {v0, v1, p2, v2}, Lh9/j;->D([Lh9/cs;Lp69/j;Lh9/m;I)V

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_7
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
    if-eqz v0, :cond_8

    .line 134
    .line 135
    new-instance v1, Lj20/c8;

    .line 136
    .line 137
    const/4 v2, 0x0

    .line 138
    invoke-direct {v1, p0, p1, p3, v2}, Lj20/c8;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 139
    .line 140
    .line 141
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 142
    .line 143
    :cond_8
    return-void
.end method

.method public static final P(Lp69/g;Lk41/c;Lp69/b;Lp69/b;Lj20/c7;Lj20/bh;Lcom/anthropic/claude/settings/SettingsAppScreen;ZLjava/util/List;Lj20/c;Lh9/m;I)V
    .locals 29

    move-object/from16 v8, p10

    check-cast v8, Lh9/bf;

    const v0, 0x3dcddbdf

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p11, 0x6

    move/from16 v3, p11

    move-object/from16 v11, p0

    if-nez v0, :cond_1

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p11

    :cond_1
    and-int/lit8 v0, p11, 0x30

    move-object/from16 v13, p1

    if-nez v0, :cond_4

    and-int/lit8 v0, p11, 0x40

    if-nez v0, :cond_2

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v3, v1

    :cond_4
    move/from16 v4, p11

    and-int/lit16 v0, v4, 0x180

    if-nez v0, :cond_6

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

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

    move-object/from16 v12, p4

    if-nez v0, :cond_a

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_9

    const/16 v1, 0x4000

    :cond_9
    or-int/2addr v3, v1

    :cond_a
    const/high16 v27, 0x30000

    and-int v0, p11, v27

    if-nez v0, :cond_c

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_b

    const/high16 v1, 0x20000

    :cond_b
    or-int/2addr v3, v1

    :cond_c
    const/high16 v0, 0x180000

    and-int/2addr v0, v4

    if-nez v0, :cond_f

    const/high16 v0, 0x200000

    and-int/2addr v0, v4

    move-object/from16 v1, p6

    if-nez v0, :cond_d

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_d
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/high16 v1, 0x80000

    if-eqz v0, :cond_e

    const/high16 v1, 0x100000

    :cond_e
    or-int/2addr v3, v1

    :cond_f
    const/high16 v0, 0xc00000

    and-int/2addr v0, v4

    if-nez v0, :cond_11

    move/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_10

    const/high16 v1, 0x800000

    :cond_10
    or-int/2addr v3, v1

    :cond_11
    const/high16 v0, 0x6000000

    and-int/2addr v0, v4

    if-nez v0, :cond_14

    const/high16 v0, 0x8000000

    and-int/2addr v0, v4

    move-object/from16 v1, p8

    if-nez v0, :cond_12

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_2

    :cond_12
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_2
    const/high16 v1, 0x2000000

    if-eqz v0, :cond_13

    const/high16 v1, 0x4000000

    :cond_13
    or-int/2addr v3, v1

    :cond_14
    const/high16 v0, 0x30000000

    and-int/2addr v0, v4

    if-nez v0, :cond_17

    const/high16 v0, 0x40000000    # 2.0f

    and-int/2addr v0, v4

    move-object/from16 v1, p9

    if-nez v0, :cond_15

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_3

    :cond_15
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_3
    const/high16 v1, 0x10000000

    if-eqz v0, :cond_16

    const/high16 v1, 0x20000000

    :cond_16
    or-int/2addr v3, v1

    :cond_17
    const v0, 0x12492493

    and-int/2addr v0, v3

    const/4 v1, 0x0

    const v2, 0x12492492

    if-eq v0, v2, :cond_18

    const/4 v1, 0x1

    :cond_18
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_2d

    const-class v9, Lc68/b1;

    invoke-static {v9, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Lc68/b1;

    const/4 v14, 0x0

    const/4 v15, 0x1

    invoke-static {v14, v8, v14, v15}, Ld5/t;->B0(ILh9/m;II)Ld5/dl;

    move-result-object v2

    invoke-static {v8}, Lcom/anthropic/claude/ui/utils/motion/c;->B(Lh9/m;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    sget-object v4, Lh9/l;->B:Lh9/bs;

    if-ne v6, v4, :cond_1c

    const/4 v10, 0x0

    if-nez v0, :cond_1b

    if-nez p7, :cond_1b

    invoke-static {}, Lj4/k;->B()Lj4/l;

    move-result-object v5

    const/4 v6, 0x0

    if-eqz v5, :cond_19

    invoke-virtual {v5}, Lj4/l;->G()Lp69/g;

    move-result-object v6

    :cond_19
    invoke-static {v5}, Lj4/k;->C(Lj4/l;)Lj4/l;

    move-result-object v7

    :try_start_0
    iget-object v0, v13, Lk41/c;->C:Lh0/df;

    invoke-virtual {v0}, Lh0/df;->J()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1a

    iget-object v0, v2, Ld5/dl;->B:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_1a

    const/4 v1, 0x1

    :cond_1a
    invoke-static {v5, v7, v6}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    if-eqz v1, :cond_1b

    const/4 v10, 0x1

    goto :goto_4

    :catchall_0
    move-exception v0

    invoke-static {v5, v7, v6}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    throw v0

    :cond_1b
    :goto_4
    invoke-static {v10, v8}, Ld37/b5;->G(ZLh9/bf;)Lh9/cj;

    move-result-object v6

    :cond_1c
    check-cast v6, Lh9/c6;

    const v7, 0xe000

    and-int/2addr v7, v3

    const/4 v0, 0x0

    const/16 v13, 0x4000

    if-ne v7, v13, :cond_1d

    const/4 v0, 0x1

    :cond_1d
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    const/4 v10, 0x4

    if-nez v0, :cond_1e

    if-ne v5, v4, :cond_1f

    :cond_1e
    new-instance v5, Lj20/c4;

    invoke-direct {v5, v12, v10}, Lj20/c4;-><init>(Lj20/c7;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1f
    check-cast v5, Lp69/b;

    const-string v0, "settings list viewed"

    const/4 v1, 0x6

    invoke-static {v0, v5, v8, v1}, Ll01/m;->B(Ljava/lang/String;Lp69/b;Lh9/m;I)V

    const/4 v0, 0x0

    if-ne v7, v13, :cond_20

    const/4 v0, 0x1

    :cond_20
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_21

    if-ne v5, v4, :cond_22

    :cond_21
    new-instance v5, Lj20/cd;

    invoke-direct {v5, v12, v14}, Lj20/cd;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_22
    check-cast v5, Lp69/g;

    invoke-static {v5, v8, v14}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v4, :cond_23

    new-instance v5, Ld98/b77;

    invoke-direct {v5, v6, v15}, Ld98/b77;-><init>(Lh9/c6;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_23
    check-cast v5, Lp69/j;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v0, v5}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    const/4 v0, 0x0

    if-ne v7, v13, :cond_24

    const/4 v0, 0x1

    :cond_24
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_25

    if-ne v5, v4, :cond_26

    :cond_25
    new-instance v5, Lj20/l;

    const/4 v0, 0x2

    invoke-direct {v5, v12, v0}, Lj20/l;-><init>(Lj20/c7;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_26
    check-cast v5, Lp69/g;

    invoke-static {v5, v8, v14}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    const/4 v0, 0x0

    if-ne v7, v13, :cond_27

    const/4 v0, 0x1

    :cond_27
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_28

    if-ne v5, v4, :cond_29

    :cond_28
    new-instance v5, Lj20/l;

    const/4 v0, 0x3

    invoke-direct {v5, v12, v0}, Lj20/l;-><init>(Lj20/c7;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_29
    check-cast v5, Lp69/g;

    invoke-static {v5, v8, v14}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    const v0, 0x7f14269a

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v0

    and-int/lit8 v1, v3, 0xe

    const/4 v7, 0x0

    if-ne v1, v10, :cond_2a

    const/4 v7, 0x1

    :cond_2a
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v7, :cond_2b

    if-ne v5, v4, :cond_2c

    :cond_2b
    new-instance v5, Lj20/b5;

    const/16 v1, 0xd

    invoke-direct {v5, v11, v1}, Lj20/b5;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2c
    check-cast v5, Lp69/b;

    invoke-static {v9, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc68/b1;

    const-class v1, Li10/d;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Li10/d;

    const-class v1, Ld57/b3;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ld57/b3;

    new-instance v9, Lg82/l;

    sget-object v1, Lg98/d;->F:Lg98/c;

    iget-object v10, v1, Lg98/c;->G3:Lg98/d;

    const v1, 0x7f141483

    invoke-static {v1, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v11

    new-instance v21, Lj29/b0;

    move-object/from16 v1, v21

    invoke-direct {v1, v7, v12, v5, v4}, Lj29/b0;-><init>(Li10/d;Ld57/b3;Lp69/b;Lc68/b1;)V

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const v25, 0xf7fc

    invoke-direct/range {v9 .. v25}, Lg82/l;-><init>(Lg98/d;Ljava/lang/String;Lj6/w;ZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp69/j;Ljava/lang/Object;Lp69/k;Lp69/b;I)V

    new-instance v10, Ld98/x6;

    move-object v11, v2

    move-object/from16 v12, p6

    move/from16 v13, p7

    move-object/from16 v14, p9

    move-object/from16 v15, p5

    move-object/from16 v16, p4

    move-object/from16 v17, v26

    move-object/from16 v18, p2

    move-object/from16 v19, p8

    move-object/from16 v20, v6

    move-object/from16 v21, p0

    move-object/from16 v22, p3

    const/16 v23, 0x8

    invoke-direct/range {v10 .. v23}, Ld98/x6;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x56dfd1ed

    invoke-static {v1, v10, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v5

    sget-object v1, Lk41/c;->J:Lk41/c;

    and-int/lit8 v7, v3, 0x70

    or-int v7, v27, v7

    move-object/from16 v1, p1

    move-object v3, v9

    move-object v6, v8

    const/4 v2, 0x0

    const/4 v4, 0x0

    invoke-static/range {v0 .. v7}, Lj58/f;->D(Ljava/lang/String;Lk41/c;Lj6/w;Lg82/p;Lp69/j;Li9/d;Lh9/m;I)V

    goto :goto_5

    :cond_2d
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_5
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2e

    new-instance v28, Ld98/x1;

    move/from16 p10, p11

    invoke-direct/range {v28 .. v39}, Ld98/x1;-><init>(Lp69/g;Lk41/c;Lp69/b;Lp69/b;Lj20/c7;Lj20/bh;Lcom/anthropic/claude/settings/SettingsAppScreen;ZLjava/util/List;Lj20/c;I)V

    move-object/from16 v1, v28

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2e
    return-void
.end method

.method public static final Q(Ljava/util/List;Lp69/b;Lh9/m;I)V
    .locals 14

    move-object v1, p1

    move-object/from16 v12, p2

    move-object/from16 p2, p0

    check-cast v12, Lh9/bf;

    const v0, 0x2217a624

    invoke-virtual {v12, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p3, 0x6

    move/from16 v3, p3

    if-nez v0, :cond_2

    and-int/lit8 v0, p3, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v12, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v12, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/4 v3, 0x2

    if-eqz v0, :cond_1

    const/4 v3, 0x4

    :cond_1
    or-int v3, p3, v3

    :cond_2
    and-int/lit8 v0, p3, 0x30

    if-nez v0, :cond_4

    invoke-virtual {v12, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v2, 0x10

    if-eqz v0, :cond_3

    const/16 v2, 0x20

    :cond_3
    or-int/2addr v3, v2

    :cond_4
    and-int/lit8 v0, v3, 0x13

    const/4 v2, 0x0

    const/16 v5, 0x12

    if-eq v0, v5, :cond_5

    const/4 v2, 0x1

    :cond_5
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v12, v2, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_6

    const v0, 0x7f142631

    invoke-static {v0, v12}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ld98/cj2;

    const/16 v5, 0xe

    invoke-direct {v2, p0, v5}, Ld98/cj2;-><init>(Ljava/util/List;B)V

    const v4, -0x33d85861    # -4.3949692E7f

    invoke-static {v4, v2, v12}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v11

    and-int/lit8 v13, v3, 0x70

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 p0, 0x30

    const/16 p1, 0x7fc

    invoke-static/range {v0 .. v15}, Lj58/f;->F(Ljava/lang/String;Lp69/b;Lj6/w;Ljava/lang/String;Lg82/p;Lp69/j;Lp69/j;Le4/f2;Lj6/w;ZILi9/d;Lh9/m;III)V

    goto :goto_1

    :cond_6
    invoke-virtual {v12}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v12}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v2, Ld71/lb;

    move/from16 v3, p3

    move-object/from16 v5, p2

    const/4 v4, 0x1

    invoke-direct {v2, v5, v1, v3, v4}, Ld71/lb;-><init>(Ljava/util/List;Lp69/b;IB)V

    iput-object v2, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method

.method public static final R(Lh9/m;)F
    .locals 2

    invoke-static {}, Lj93/bh;->K()Lj93/b0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p0, Lh9/bf;

    const v0, 0x7b24932a

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lj93/br;->B:Lh9/b7;

    invoke-virtual {p0, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const v0, 0x7b2497a5

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lj93/cq;->B:Lh9/b7;

    invoke-virtual {p0, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p0, v1}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    const v0, -0x16919e30

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p0, v1}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0, v1}, Lh9/bf;->Z(Z)V

    if-eqz v0, :cond_1

    const/high16 v0, 0x41c00000    # 24.0f

    return v0

    :cond_1
    sget v0, Lh12/c;->H:F

    return v0
.end method

.method public static final S()Lh9/b7;
    .locals 1

    sget-object v0, Lcom/anthropic/claude/settings/j;->B:Lh9/b7;

    return-object v0
.end method

.method public static final T(Lj20/c1;Lcom/anthropic/claude/settings/SettingsAppScreen;Lp69/g;Lcom/anthropic/claude/settings/SettingsAppScreen;Lh9/m;II)Lj20/r;
    .locals 9

    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_0

    invoke-static {p0}, Lcom/anthropic/claude/settings/g;->B(Lj20/c1;)Lcom/anthropic/claude/settings/SettingsAppScreen;

    move-result-object p3

    :cond_0
    const/4 p6, 0x0

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    if-ne p1, v0, :cond_1

    const/4 p6, 0x1

    :cond_1
    check-cast p4, Lh9/bf;

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v6, Lh9/l;->B:Lh9/bs;

    if-ne v3, v6, :cond_2

    invoke-static {p4}, Le8/l;->K(Lh9/bf;)Lf1/d;

    move-result-object v3

    :cond_2
    check-cast v3, Lf1/d;

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    const/4 v7, 0x0

    if-ne v4, v6, :cond_3

    invoke-static {v7}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v4

    invoke-virtual {p4, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v4, Lh9/c6;

    sget-object v0, Lcom/anthropic/claude/settings/j;->C:Lh9/b7;

    invoke-virtual {p4, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj20/p;

    if-eqz p6, :cond_9

    const v0, -0x45294039

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    and-int/lit8 v0, p5, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v8, 0x4

    if-le v0, v8, :cond_4

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {p4, v0}, Lh9/bf;->J(I)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    and-int/lit8 v0, p5, 0x6

    const/4 v2, 0x0

    if-ne v0, v8, :cond_6

    :cond_5
    const/4 v2, 0x1

    :cond_6
    or-int/2addr v2, v5

    invoke-virtual {p4, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v2, v0

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v2, :cond_7

    if-ne v0, v6, :cond_8

    :cond_7
    new-instance v0, Lf94/b5;

    move-object v2, p0

    const/16 v5, 0xe

    invoke-direct/range {v0 .. v5}, Lf94/b5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p4, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v0, Lp69/j;

    sget-object v2, Lp51/b2;->B:Lp51/b2;

    invoke-static {p4, v2, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_9
    const v0, -0x4523dac9

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    :goto_0
    and-int/lit16 v0, p5, 0x1c00

    xor-int/lit16 v0, v0, 0xc00

    const/16 v5, 0x800

    if-le v0, v5, :cond_a

    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    :cond_a
    and-int/lit16 v0, p5, 0xc00

    const/4 v2, 0x0

    if-ne v0, v5, :cond_c

    :cond_b
    const/4 v2, 0x1

    :cond_c
    invoke-virtual {p4, p6}, Lh9/bf;->M(Z)Z

    move-result v0

    or-int/2addr v0, v2

    invoke-virtual {p4, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v5, v0

    and-int/lit16 v0, p5, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/4 v2, 0x1

    const/16 v7, 0x100

    if-le v0, v7, :cond_d

    invoke-virtual {p4, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    :cond_d
    and-int/lit16 v0, p5, 0x180

    if-eq v0, v7, :cond_e

    const/4 v2, 0x0

    :cond_e
    or-int/2addr v2, v5

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_f

    if-ne v5, v6, :cond_10

    :cond_f
    new-instance v5, Lj20/r;

    new-instance v7, Lh93/ck;

    move-object v8, v1

    move-object p1, p2

    move-object p2, p3

    const/16 p3, 0x1a

    invoke-direct/range {v7 .. v12}, Lh93/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v0, Lj6/s;->CF:Lj6/s;

    invoke-static {v0, v3}, Lf1/f;->C(Lj6/w;Lf1/d;)Lj6/w;

    move-result-object v0

    new-instance v2, Li53/q;

    const/16 v3, 0x16

    invoke-direct {v2, v4, v3}, Li53/q;-><init>(Lh9/c6;B)V

    invoke-static {v0, v2}, Lm1/x;->V(Lj6/w;Lp69/g;)Lj6/w;

    move-result-object v0

    iget-object v1, v1, Lj20/p;->C:Lk51/hp;

    invoke-static {v0, v1, p0}, Lk51/hs;->D(Lj6/w;Lk51/hp;Ljava/lang/Object;)Lj6/w;

    move-result-object v0

    invoke-direct {v5, p0, p6, v7, v0}, Lj20/r;-><init>(Lj20/c1;ZLp69/b;Lj6/w;)V

    invoke-virtual {p4, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_10
    check-cast v5, Lj20/r;

    return-object v5
.end method
