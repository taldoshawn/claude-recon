.class public abstract Lcom/anthropic/claude/chat/share/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Le86/b3;Li10/d;Lp69/b;Lj6/w;Lh9/m;I)V
    .locals 43

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, -0x47325cc

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move-object/from16 v14, p0

    invoke-static {v8, v14, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    const/4 v13, 0x0

    invoke-static {v8, v2, v1, v13, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_e

    iget-object v4, v14, Le86/b3;->KF:Le87/j;

    move-object/from16 v34, v4

    invoke-virtual/range {p0 .. p0}, Le86/b3;->P4()Lj65/j;

    move-result-object v0

    const/16 v32, 0x1

    if-nez v0, :cond_0

    const/16 v32, 0x0

    :cond_0
    sget-object v0, Lm4/cm;->F:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v37

    check-cast v37, Lm4/cg;

    sget-object v6, Lcom/anthropic/claude/chat/share/ChatShareDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/share/ChatShareDestination$Closed;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le86/b5;

    invoke-direct {v1, v4, v13}, Le86/b5;-><init>(Le87/j;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lp69/b;

    shr-int/lit8 v41, v3, 0x6

    const-class v0, Lcom/anthropic/claude/chat/share/ChatShareDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    sget-object v19, Lh14/g1;->G:Lh14/h9;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v12, v9, :cond_1

    sget-object v12, Le86/b8;->CG:Le86/b8;

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v12, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_2

    sget-object v0, Le86/b9;->CF:Le86/b9;

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v0, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_3

    new-instance v7, Ld98/bf4;

    const/16 v0, 0xc

    invoke-direct {v7, v6, v0}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v11

    const v0, 0x71e62ac6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x8

    const/4 v7, 0x2

    invoke-static {v11, v13, v8, v0, v7}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    invoke-static {v2, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_4

    if-ne v10, v9, :cond_5

    :cond_4
    new-instance v10, Ld99/bc_;

    const/16 v0, 0x9

    invoke-direct {v10, v4, v11, v6, v0}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v10, Lp69/b;

    const v0, -0x28de18e5

    invoke-static {v0, v13, v8}, Le8/l;->M(IZLh9/bf;)Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v0, v18

    if-ne v0, v9, :cond_6

    invoke-static {v13, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v18

    :cond_6
    check-cast v18, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v9, :cond_7

    invoke-static {v13}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v15

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v15, Lh9/c6;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_8

    if-ne v3, v9, :cond_9

    :cond_8
    new-instance v3, Ld37/b8;

    const/16 v0, 0xc

    invoke-direct {v3, v10, v0}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v3, Lp69/b;

    new-instance v28, Ld99/bd;

    move-object/from16 v0, v28

    move-object/from16 v5, p2

    const/4 v1, 0x5

    invoke-direct {v0, v10, v5, v1}, Ld99/bd;-><init>(Lp69/b;Lp69/b;B)V

    sget-object v21, Lh14/gz;->CG:Lh14/gz;

    move-object/from16 v16, v2

    move-object/from16 v17, v11

    move-object/from16 v22, v12

    move-object/from16 v26, v4

    move-object/from16 v27, v3

    move-object/from16 v29, v8

    const/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v30, 0xe06

    const/16 v31, 0x0

    invoke-static/range {v15 .. v31}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_a

    if-ne v12, v9, :cond_b

    :cond_a
    new-instance v12, Lh14/h3;

    move-object v0, v12

    move-object v1, v11

    move-object v2, v15

    move-object/from16 v3, v18

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v12, Lh14/h3;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/chat/share/b;

    invoke-direct {v1, v12}, Lcom/anthropic/claude/chat/share/b;-><init>(Lh14/h3;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    iget-object v0, v14, Le86/b3;->K8:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk42/t;

    if-nez v0, :cond_c

    const v0, 0x2c302817

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto :goto_0

    :cond_c
    const v1, 0x4bbf7d2a    # 2.5098836E7f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-static {v0, v8, v13}, Lj77/fg;->BB(Lk42/t;Lh9/m;I)Ln4/l;

    move-result-object v0

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_0
    const/16 v36, 0x0

    if-eqz v0, :cond_d

    iget-object v0, v0, Ln4/l;->CG:Ljava/lang/String;

    move-object/from16 v36, v0

    :cond_d
    new-array v0, v13, [Ljava/lang/Object;

    new-instance v1, Le85/h;

    invoke-direct {v1, v7}, Le85/h;-><init>(B)V

    invoke-static {v8, v13, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    const/16 v2, 0x30

    invoke-static {v0, v1, v8, v2}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v38

    check-cast v38, Lh9/c6;

    new-array v0, v13, [Ljava/lang/Object;

    new-instance v1, Le85/h;

    const/4 v3, 0x3

    invoke-direct {v1, v3}, Le85/h;-><init>(B)V

    invoke-static {v8, v13, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    invoke-static {v0, v1, v8, v2}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v39

    check-cast v39, Lh9/c6;

    iget-object v0, v14, Le86/b3;->K1:Lp92/k;

    move-object/from16 v16, v0

    new-instance v31, Ld72/bb;

    move-object/from16 v33, p0

    move-object/from16 v35, v12

    move-object/from16 v40, p1

    invoke-direct/range {v31 .. v40}, Ld72/bb;-><init>(ZLe86/b3;Le87/j;Lh14/h3;Ljava/lang/String;Lm4/cg;Lh9/c6;Lh9/c6;Li10/d;)V

    and-int/lit8 v22, v41, 0x70

    move-object v9, v12

    move-object/from16 v10, p3

    move-object/from16 v20, v31

    move-object/from16 v21, v8

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v24, 0x77c

    invoke-static/range {v9 .. v24}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_1

    :cond_e
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_f

    new-instance v42, Le86/b6;

    move/from16 p4, p5

    const/16 p5, 0x0

    invoke-direct/range {v42 .. v48}, Le86/b6;-><init>(Le86/b3;Li10/d;Lp69/b;Lj6/w;IB)V

    move-object/from16 v1, v42

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_f
    return-void
.end method

.method public static final C(Ljava/lang/String;ILp69/b;Lj6/w;Le86/b3;Li10/d;Lh9/m;I)V
    .locals 8

    .line 1
    check-cast p6, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x6087914e

    .line 4
    .line 5
    .line 6
    invoke-virtual {p6, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p6, p0, p7, p7}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p6, p1, p7, v0}, Lg51/d;->S(Ljava/lang/Object;III)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p6, p2, p7, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/16 v1, 0x38

    .line 22
    .line 23
    invoke-static {p6, p3, p7, v1, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {p6, p4, p7, v1, v0}, Lg51/d;->CH(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {p6, p5, p7, v1, v0}, Lg51/d;->HN(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    invoke-static {p6, v6}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_9

    .line 40
    .line 41
    invoke-virtual {p6}, Lh9/bf;->C6()V

    .line 42
    .line 43
    .line 44
    and-int/lit8 v0, p7, 0x1

    .line 45
    .line 46
    move-object v4, p6

    .line 47
    const v7, -0x7e001

    .line 48
    .line 49
    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {p6}, Lh9/bf;->BC()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_0

    .line 57
    .line 58
    invoke-virtual {p6}, Lh9/bf;->C4()V

    .line 59
    .line 60
    .line 61
    and-int/2addr v6, v7

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    sget-object v0, Lg17/b;->B:Lh9/b0;

    .line 64
    .line 65
    invoke-virtual {p6, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Lg16/b2;

    .line 70
    .line 71
    invoke-virtual {p6, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    and-int/lit8 v0, v6, 0xe

    .line 76
    .line 77
    xor-int/lit8 v0, v0, 0x6

    .line 78
    .line 79
    const/4 v2, 0x4

    .line 80
    if-le v0, v2, :cond_1

    .line 81
    .line 82
    invoke-virtual {p6, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_2

    .line 87
    .line 88
    :cond_1
    and-int/lit8 v0, v6, 0x6

    .line 89
    .line 90
    const/4 v1, 0x0

    .line 91
    if-ne v0, v2, :cond_3

    .line 92
    .line 93
    :cond_2
    const/4 v1, 0x1

    .line 94
    :cond_3
    or-int/2addr v5, v1

    .line 95
    and-int/lit8 v0, v6, 0x70

    .line 96
    .line 97
    xor-int/lit8 v0, v0, 0x30

    .line 98
    .line 99
    const/16 v2, 0x20

    .line 100
    .line 101
    if-le v0, v2, :cond_4

    .line 102
    .line 103
    invoke-virtual {p6, p1}, Lh9/bf;->J(I)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_5

    .line 108
    .line 109
    :cond_4
    and-int/lit8 v0, v6, 0x30

    .line 110
    .line 111
    const/4 v1, 0x0

    .line 112
    if-ne v0, v2, :cond_6

    .line 113
    .line 114
    :cond_5
    const/4 v1, 0x1

    .line 115
    :cond_6
    or-int/2addr v1, v5

    .line 116
    new-instance v0, Ld44/d;

    .line 117
    .line 118
    const/16 v2, 0xd

    .line 119
    .line 120
    invoke-direct {v0, v3, p0, p1, v2}, Ld44/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 121
    .line 122
    .line 123
    invoke-static {p6, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    check-cast v3, Lp69/g;

    .line 128
    .line 129
    const-class v0, Le86/b3;

    .line 130
    .line 131
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const/4 v2, 0x0

    .line 144
    const/4 v5, 0x4

    .line 145
    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    .line 146
    .line 147
    .line 148
    move-result-object p4

    .line 149
    check-cast p4, Le86/b3;

    .line 150
    .line 151
    const-class v0, Li10/d;

    .line 152
    .line 153
    invoke-static {v0, p6}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p5

    .line 157
    check-cast p5, Li10/d;

    .line 158
    .line 159
    and-int/2addr v6, v7

    .line 160
    sget-object p3, Lj6/s;->CF:Lj6/s;

    .line 161
    .line 162
    :goto_0
    invoke-virtual {p6}, Lh9/bf;->B0()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p6, p5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    new-instance v1, Ld52/p;

    .line 170
    .line 171
    const/4 v2, 0x1

    .line 172
    invoke-direct {v1, p5, v2}, Ld52/p;-><init>(Li10/d;B)V

    .line 173
    .line 174
    .line 175
    invoke-static {p6, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    check-cast v0, Lp69/j;

    .line 180
    .line 181
    invoke-static {p6, p5, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p6, p4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    new-instance v1, Le86/bb;

    .line 189
    .line 190
    const/4 v7, 0x0

    .line 191
    invoke-direct {v1, p4, v7}, Le86/bb;-><init>(Le86/b3;B)V

    .line 192
    .line 193
    .line 194
    invoke-static {p6, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, Lp69/g;

    .line 199
    .line 200
    invoke-static {v0, p6, v7}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p4}, Le86/b3;->P4()Lj65/j;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    if-eqz v0, :cond_7

    .line 208
    .line 209
    const v0, 0x402dc4be

    .line 210
    .line 211
    .line 212
    invoke-virtual {p6, v0}, Lh9/bf;->CD(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p6, p4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    new-instance v1, Le86/bb;

    .line 220
    .line 221
    invoke-direct {v1, p4, v2}, Le86/bb;-><init>(Le86/b3;B)V

    .line 222
    .line 223
    .line 224
    invoke-static {p6, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Lp69/g;

    .line 229
    .line 230
    invoke-static {v0, p6}, Lf07/bs;->F(Lp69/g;Lh9/m;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {p6, v7}, Lh9/bf;->Z(Z)V

    .line 234
    .line 235
    .line 236
    goto :goto_1

    .line 237
    :cond_7
    const v0, 0x402e8f74

    .line 238
    .line 239
    .line 240
    invoke-virtual {p6, v0}, Lh9/bf;->CD(I)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p6, v7}, Lh9/bf;->Z(Z)V

    .line 244
    .line 245
    .line 246
    :goto_1
    iget-boolean v5, p4, Le86/b3;->K3:Z

    .line 247
    .line 248
    move-object v0, p4

    .line 249
    move-object v1, p5

    .line 250
    move-object v2, p2

    .line 251
    move-object v3, p3

    .line 252
    if-eqz v5, :cond_8

    .line 253
    .line 254
    const v5, 0x402f19be

    .line 255
    .line 256
    .line 257
    invoke-virtual {p6, v5}, Lh9/bf;->CD(I)V

    .line 258
    .line 259
    .line 260
    and-int/lit16 v5, v6, 0x380

    .line 261
    .line 262
    or-int/lit8 v5, v5, 0x40

    .line 263
    .line 264
    and-int/lit16 v6, v6, 0x1c00

    .line 265
    .line 266
    or-int/2addr v5, v6

    .line 267
    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/chat/share/d;->B(Le86/b3;Li10/d;Lp69/b;Lj6/w;Lh9/m;I)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p6, v7}, Lh9/bf;->Z(Z)V

    .line 271
    .line 272
    .line 273
    goto :goto_2

    .line 274
    :cond_8
    const v5, 0x4030fa7c

    .line 275
    .line 276
    .line 277
    invoke-virtual {p6, v5}, Lh9/bf;->CD(I)V

    .line 278
    .line 279
    .line 280
    and-int/lit16 v5, v6, 0x380

    .line 281
    .line 282
    or-int/lit8 v5, v5, 0x40

    .line 283
    .line 284
    and-int/lit16 v6, v6, 0x1c00

    .line 285
    .line 286
    or-int/2addr v5, v6

    .line 287
    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/chat/share/d;->F(Le86/b3;Li10/d;Lp69/b;Lj6/w;Lh9/m;I)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {p6, v7}, Lh9/bf;->Z(Z)V

    .line 291
    .line 292
    .line 293
    goto :goto_2

    .line 294
    :cond_9
    invoke-virtual {p6}, Lh9/bf;->C4()V

    .line 295
    .line 296
    .line 297
    :goto_2
    invoke-virtual {p6}, Lh9/bf;->B5()Lh9/ct;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    if-eqz v0, :cond_a

    .line 302
    .line 303
    new-instance v7, Ld89/l7;

    .line 304
    .line 305
    move p6, p7

    .line 306
    const/4 p7, 0x4

    .line 307
    invoke-direct/range {v7 .. v15}, Ld89/l7;-><init>(Ljava/lang/String;ILp69/b;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 308
    .line 309
    .line 310
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 311
    .line 312
    :cond_a
    return-void
.end method

.method public static final D(ILj65/j;ZZZLjava/lang/String;Ljava/lang/String;Lp69/g;Lp69/b;Le4/cz;Lg94/t;Lp69/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lh9/m;II)V
    .locals 34

    move-object/from16 v8, p17

    check-cast v8, Lh9/bf;

    const v0, -0x35d8588

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p18, 0x6

    move/from16 v3, p18

    if-nez v0, :cond_1

    invoke-static/range {p0 .. p0}, Ld2/fn;->X(I)I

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

    if-nez v0, :cond_4

    const/4 v0, -0x1

    if-eqz p1, :cond_2

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    :cond_2
    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v3, v1

    :cond_4
    move/from16 v0, p2

    move/from16 v4, p18

    invoke-static {v8, v0, v4, v3}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    move/from16 v1, p3

    invoke-static {v8, v1, v4, v0}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    move-result v0

    move/from16 v1, p4

    invoke-static {v8, v1, v4, v0}, Lg51/d;->CC(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v5, p5

    invoke-static {v8, v5, v4, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p6

    invoke-static {v8, v6, v4, v0}, Lg51/d;->DB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v4, v0}, Lg51/d;->FS(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    move-object/from16 v0, p10

    move/from16 v1, p19

    invoke-static {v8, v0, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p11

    invoke-static {v8, v2, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p12

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v7, p13

    invoke-static {v8, v7, v1, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v9, p14

    invoke-static {v8, v9, v1, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    const/high16 v2, 0x30000

    and-int v0, p19, v2

    move-object/from16 v10, p15

    if-nez v0, :cond_6

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_5

    const/high16 v1, 0x20000

    :cond_5
    or-int/2addr v3, v1

    :cond_6
    const/high16 v0, 0x180000

    and-int v0, p19, v0

    if-nez v0, :cond_8

    move-object/from16 v0, p16

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_7

    const/high16 v1, 0x100000

    :cond_7
    or-int/2addr v3, v1

    :cond_8
    const v0, 0x12492493

    and-int/2addr v0, v4

    const v1, 0x12492492

    if-ne v0, v1, :cond_9

    const v0, 0x92493

    and-int/2addr v0, v3

    const/4 v1, 0x0

    const v11, 0x92492

    if-eq v0, v11, :cond_a

    :cond_9
    const/4 v1, 0x1

    :cond_a
    and-int/lit8 v0, v4, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_b

    new-instance v0, Le86/b7;

    const/4 v1, 0x0

    invoke-direct {v0, v5, v6, v10, v1}, Le86/b7;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;B)V

    const v1, -0x5e0450b7

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v16

    new-instance v0, Le52/cn;

    move/from16 v1, p0

    move-object/from16 v5, p1

    invoke-direct {v0, v1, v5, v7, v9}, Le52/cn;-><init>(ILj65/j;Ljava/lang/String;Ljava/lang/String;)V

    const v1, 0x2916fe10

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    and-int/lit8 v0, v4, 0xe

    or-int/2addr v0, v2

    and-int/lit8 v1, v4, 0x70

    or-int/2addr v0, v1

    and-int/lit16 v1, v3, 0x380

    or-int/2addr v0, v1

    shr-int/lit8 v5, v4, 0x3

    and-int/lit16 v1, v5, 0x1c00

    or-int/2addr v0, v1

    shr-int/lit8 v1, v4, 0x9

    const v6, 0xe000

    and-int/2addr v1, v6

    or-int/2addr v0, v1

    shr-int/lit8 v1, v4, 0x6

    const/high16 v2, 0x380000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0x1c00000

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    shl-int/lit8 v1, v4, 0x12

    const/high16 v2, 0x70000000

    and-int/2addr v1, v2

    or-int v30, v0, v1

    and-int/lit8 v0, v5, 0x70

    const/high16 v1, 0xc00000

    or-int/2addr v0, v1

    shr-int/lit8 v1, v3, 0xc

    and-int/lit16 v1, v1, 0x380

    or-int/2addr v0, v1

    or-int/lit16 v0, v0, 0x1000

    shl-int/lit8 v1, v3, 0x9

    and-int/lit16 v2, v1, 0x1c00

    or-int/2addr v0, v2

    and-int/2addr v1, v6

    or-int/2addr v0, v1

    shl-int/lit8 v1, v3, 0x6

    const/high16 v2, 0x70000

    and-int/2addr v1, v2

    or-int v31, v0, v1

    move/from16 v11, p0

    move-object/from16 v12, p1

    move-object/from16 v13, p12

    move/from16 v14, p4

    move-object/from16 v15, p7

    move-object/from16 v17, p8

    move-object/from16 v18, p9

    move/from16 v20, p3

    move/from16 v22, p2

    move-object/from16 v23, p16

    move-object/from16 v24, p10

    move-object/from16 v25, p11

    move-object/from16 v26, p13

    move-object/from16 v29, v8

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v27, 0x0

    const v32, 0x10500

    invoke-static/range {v11 .. v32}, Li90/h;->V(ILj65/j;Ljava/lang/String;ZLp69/g;Li9/d;Lp69/b;Le4/cz;Lj6/w;ZIZLjava/lang/String;Lg94/t;Lp69/b;Ljava/lang/String;ZLp69/j;Lh9/m;III)V

    goto :goto_0

    :cond_b
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_c

    new-instance v33, Le86/b4;

    move/from16 p17, p18

    move/from16 p18, p19

    invoke-direct/range {v33 .. v52}, Le86/b4;-><init>(ILj65/j;ZZZLjava/lang/String;Ljava/lang/String;Lp69/g;Lp69/b;Le4/cz;Lg94/t;Lp69/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V

    move-object/from16 v1, v33

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_c
    return-void
.end method

.method public static final F(Le86/b3;Li10/d;Lp69/b;Lj6/w;Lh9/m;I)V
    .locals 37

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, -0x407a7e7c

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move-object/from16 v5, p0

    invoke-static {v8, v5, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p1

    invoke-static {v8, v6, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p3

    const/4 v2, 0x0

    invoke-static {v8, v3, v1, v2, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v4

    invoke-static {v8, v4}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    and-int/lit16 v0, v4, 0x380

    move/from16 v23, v0

    sget-object v9, Lh14/h9;->CG:Lh14/h9;

    move-object/from16 v20, p2

    move-object/from16 v21, v8

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x6

    const/16 v24, 0xffe

    invoke-static/range {v9 .. v24}, Lf93/h;->C4(Lh14/h9;Lh14/gz;Lh14/f6;ZLjava/lang/Integer;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp90/b8;Lp69/b;Lp69/b;Lh9/m;III)Lh14/g6;

    move-result-object v9

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_0

    invoke-static {v8}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v3

    :cond_0
    check-cast v3, Lh0/jh;

    new-array v0, v2, [Ljava/lang/Object;

    new-instance v1, Le85/h;

    const/4 v7, 0x4

    invoke-direct {v1, v7}, Le85/h;-><init>(B)V

    invoke-static {v8, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    const/16 v2, 0x30

    invoke-static {v0, v1, v8, v2}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh9/c6;

    const v1, 0x7f140cc0

    invoke-static {v1, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v10

    sget-object v1, Lh14/g1;->B:Lh14/g1;

    invoke-static {v8}, Lh14/g1;->B0(Lh9/m;)Lh14/f7;

    move-result-object v12

    new-instance v1, Ld68/gc;

    const/16 v7, 0xc

    invoke-direct {v1, v5, v0, v6, v7}, Ld68/gc;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v0, -0x3ce067be

    invoke-static {v0, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v30

    shr-int/lit8 v0, v4, 0x3

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v32, v0, 0x8

    move-object/from16 v11, p3

    move-object/from16 v23, v3

    move-object/from16 v31, v8

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v33, 0x6000

    const/16 v34, 0x30

    const v35, 0x1fbff0

    invoke-static/range {v9 .. v35}, Lh14/dv;->B(Lh14/g6;Ljava/lang/String;Lj6/w;Lh14/f7;ZLp69/b;Lh14/hn;ILg82/p;Lp69/j;Lg82/p;Lg82/p;Lp69/l;Lp69/k;Lh0/jh;Ld5/dl;ZZZZFLi9/d;Lh9/m;IIII)V

    iget-object v0, v5, Le86/b3;->K1:Lp92/k;

    invoke-static {v0, v3, v8, v2}, Lf89/p;->D(Lp92/p;Lh0/jh;Lh9/m;I)V

    goto :goto_0

    :cond_1
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v36, Le86/b6;

    move/from16 p4, p5

    const/16 p5, 0x1

    invoke-direct/range {v36 .. v42}, Le86/b6;-><init>(Le86/b3;Li10/d;Lp69/b;Lj6/w;IB)V

    move-object/from16 v1, v36

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final G(Ljava/lang/String;Lh9/c6;Lh9/m;I)V
    .locals 4

    check-cast p2, Lh9/bf;

    const v0, 0x2514a839

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, p1, p3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, v0}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p2}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v3

    const/16 v1, 0x24

    invoke-static {v0, v1}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {p2, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld54/bl1;

    invoke-direct {v1, p0, p1, v3}, Ld54/bl1;-><init>(Ljava/lang/String;Lh9/c6;Lk61/h;)V

    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p0, v3, v0, p2}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Le19/c4;

    const/4 v2, 0x2

    invoke-direct {v1, p0, p1, p3, v2}, Le19/c4;-><init>(Ljava/lang/String;Lh9/c6;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method
