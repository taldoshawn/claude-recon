.class public abstract Lcom/anthropic/claude/project/knowledge/q;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(ZLp69/b;Li79/cp;Lp69/b;Lh9/m;I)V
    .locals 31

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, 0x35598c0d

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move/from16 v3, p0

    invoke-static {v8, v3, v1, v1}, Lg51/d;->G(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p3

    const/4 v13, 0x0

    invoke-static {v8, v14, v1, v13, v0}, Lg51/d;->GH(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v11

    invoke-static {v8, v11}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p4, p5

    if-eqz v0, :cond_5

    invoke-static {v3, v8}, Lk67/bc_;->BD(ZLh9/m;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v30, Li79/b6;

    const/16 p5, 0x0

    invoke-direct/range {v30 .. v36}, Li79/b6;-><init>(ZLp69/b;Li79/cp;Lp69/b;IB)V

    move-object/from16 v1, v30

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    sget-object v6, Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Dismissed;

    const-class v0, Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v0

    invoke-interface/range {p2 .. p2}, Li79/cp;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v3, Lh9/l;->B:Lh9/bs;

    if-ne v4, v3, :cond_1

    sget-object v4, Li79/b5;->CH:Li79/b5;

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v4, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v3, :cond_2

    new-instance v7, Ld98/bf4;

    const/16 v0, 0x1a

    invoke-direct {v7, v6, v0}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v9

    const/4 v0, 0x3

    invoke-static {v9, v13, v8, v13, v0}, Li36/bj;->V(Ll08/j;Lp69/g;Lh9/m;II)V

    if-eqz p0, :cond_3

    iget-object v0, v9, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v0, v0, Ll51/b;->B:Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    invoke-static {v0, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v10, 0x1

    if-nez v0, :cond_4

    :cond_3
    const/4 v10, 0x0

    :cond_4
    new-instance v12, Li75/cl;

    const/4 v0, 0x4

    invoke-direct {v12, v14, v9, v0}, Li75/cl;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/high16 v0, -0x3f000000    # -8.0f

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v0, v0

    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    const/16 v4, 0x20

    shl-long/2addr v0, v4

    const-wide v6, 0xffffffffL

    and-long/2addr v2, v6

    or-long v14, v0, v2

    and-int/lit8 v0, v11, 0x70

    or-int/lit16 v0, v0, 0x6000

    move-object/from16 v11, p1

    move-object/from16 v26, v8

    move/from16 v27, v0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v28, 0x0

    const v29, 0x1ffe8

    invoke-static/range {v10 .. v29}, Lh03/bw;->B(ZLp69/b;Lp69/j;Lh03/b9;JLk3/c1;Ld5/b5;Lk51/fj;Ljava/lang/String;FZZZLj6/w;Lp69/k;Lh9/m;III)V

    new-instance v0, Li50/cb;

    move-object/from16 v3, p2

    const/4 v1, 0x7

    invoke-direct {v0, v3, v9, v11, v1}, Li50/cb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x7495791a

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    move-object v4, v9

    const/4 v6, 0x0

    const/16 v9, 0xc00

    const/4 v10, 0x6

    invoke-static/range {v4 .. v10}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    goto :goto_0

    :cond_5
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v30, Li79/b6;

    const/16 p5, 0x1

    invoke-direct/range {v30 .. v36}, Li79/b6;-><init>(ZLp69/b;Li79/cp;Lp69/b;IB)V

    move-object/from16 v1, v30

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_6
    return-void
.end method

.method public static final C(Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination;Li79/cp;Lp69/b;Lh9/m;I)V
    .locals 11

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x47143264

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
    invoke-static {p3, p1, p4, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p3, p2, p4, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    invoke-static {p3, v6}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    sget-object v0, Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Dismissed;

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v8, 0x0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    const v0, 0x78af9384

    .line 37
    .line 38
    .line 39
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p3, v8}, Lh9/bf;->Z(Z)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    sget-object v0, Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Delete;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectDocMenuDialogDestination$Delete;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    const v0, 0x78b104f9

    .line 55
    .line 56
    .line 57
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 58
    .line 59
    .line 60
    instance-of v0, p1, Li79/cm;

    .line 61
    .line 62
    move-object v3, p2

    .line 63
    move-object v4, p2

    .line 64
    move-object v5, p3

    .line 65
    const v9, 0xe000

    .line 66
    .line 67
    .line 68
    if-eqz v0, :cond_1

    .line 69
    .line 70
    const v0, 0x78b1fdf1

    .line 71
    .line 72
    .line 73
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 74
    .line 75
    .line 76
    move-object v2, p1

    .line 77
    check-cast v2, Li79/cm;

    .line 78
    .line 79
    iget-object v0, v2, Li79/cm;->G:Ld21/b0;

    .line 80
    .line 81
    iget-object v1, v0, Ld21/b0;->B:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v0, v2, Li79/cm;->B:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v2, v2, Li79/cm;->C:Ljava/lang/String;

    .line 86
    .line 87
    shl-int/lit8 v7, v6, 0x3

    .line 88
    .line 89
    and-int/lit16 v7, v7, 0x1c00

    .line 90
    .line 91
    shl-int/lit8 v6, v6, 0x6

    .line 92
    .line 93
    and-int/2addr v6, v9

    .line 94
    or-int/2addr v6, v7

    .line 95
    invoke-static/range {v0 .. v6}, Lh02/b5;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/b;Lh9/m;I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p3, v8}, Lh9/bf;->Z(Z)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_1
    const v0, 0x78b8f3b7

    .line 103
    .line 104
    .line 105
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 106
    .line 107
    .line 108
    move-object v2, p1

    .line 109
    check-cast v2, Li79/cn;

    .line 110
    .line 111
    iget-object v0, v2, Li79/cn;->B:Ljava/lang/String;

    .line 112
    .line 113
    iget-object v1, v2, Li79/cn;->G:Lc84/cq;

    .line 114
    .line 115
    invoke-interface {v1}, Lc84/cq;->MB()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    iget-object v2, v2, Li79/cn;->C:Ljava/lang/String;

    .line 120
    .line 121
    shl-int/lit8 v7, v6, 0x3

    .line 122
    .line 123
    and-int/lit16 v7, v7, 0x1c00

    .line 124
    .line 125
    shl-int/lit8 v6, v6, 0x6

    .line 126
    .line 127
    and-int/2addr v6, v9

    .line 128
    or-int/2addr v6, v7

    .line 129
    invoke-static/range {v0 .. v6}, Lh02/b5;->D(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/b;Lh9/m;I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p3, v8}, Lh9/bf;->Z(Z)V

    .line 133
    .line 134
    .line 135
    :goto_0
    invoke-virtual {p3, v8}, Lh9/bf;->Z(Z)V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_2
    const v0, 0x2d2eef07

    .line 140
    .line 141
    .line 142
    invoke-static {v0, v8, p3}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    throw v0

    .line 147
    :cond_3
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 148
    .line 149
    .line 150
    :goto_1
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    if-eqz v0, :cond_4

    .line 155
    .line 156
    new-instance v10, Li63/c;

    .line 157
    .line 158
    move p3, p4

    .line 159
    const/16 p4, 0xc

    .line 160
    .line 161
    invoke-direct/range {v10 .. v15}, Li63/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 162
    .line 163
    .line 164
    iput-object v10, v0, Lh9/ct;->F:Lp69/j;

    .line 165
    .line 166
    :cond_4
    return-void
.end method
