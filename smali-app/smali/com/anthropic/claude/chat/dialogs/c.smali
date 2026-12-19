.class public abstract Lcom/anthropic/claude/chat/dialogs/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ld98/b50;Ld98/mm;Ll08/j;Lp69/b;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/g;Le92/fr;Lp69/j;Lp69/g;ZLp69/g;Lp69/g;Ld63/c;Lh9/m;III)V
    .locals 28

    move-object/from16 v8, p17

    check-cast v8, Lh9/bf;

    const v0, -0x620c6e47

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p18, 0x6

    move/from16 v3, p18

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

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

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    move/from16 v4, p18

    and-int/lit16 v0, v4, 0x180

    move-object/from16 v11, p2

    if-nez v0, :cond_6

    and-int/lit16 v0, v4, 0x200

    if-nez v0, :cond_4

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_4
    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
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
    const/high16 v12, 0x30000

    and-int v0, p18, v12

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
    const/high16 v5, 0x180000

    and-int v0, p18, v5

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
    and-int/lit8 v0, p19, 0x6

    move/from16 v4, p19

    if-nez v0, :cond_16

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v4, 0x2

    if-eqz v0, :cond_15

    const/4 v4, 0x4

    :cond_15
    or-int v4, p19, v4

    :cond_16
    move/from16 v9, p20

    and-int/lit16 v6, v9, 0x800

    if-eqz v6, :cond_17

    or-int/lit8 v4, v4, 0x30

    goto :goto_1

    :cond_17
    and-int/lit8 v0, p19, 0x30

    if-nez v0, :cond_19

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_18

    const/16 v1, 0x20

    :cond_18
    or-int/2addr v4, v1

    :cond_19
    :goto_1
    and-int/lit16 v7, v9, 0x1000

    move/from16 v10, p19

    if-eqz v7, :cond_1a

    or-int/lit16 v4, v4, 0x180

    goto :goto_2

    :cond_1a
    and-int/lit16 v0, v10, 0x180

    if-nez v0, :cond_1c

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1b

    const/16 v1, 0x100

    :cond_1b
    or-int/2addr v4, v1

    :cond_1c
    :goto_2
    and-int/lit16 v9, v9, 0x2000

    if-eqz v9, :cond_1d

    or-int/lit16 v4, v4, 0xc00

    goto :goto_3

    :cond_1d
    and-int/lit16 v0, v10, 0xc00

    if-nez v0, :cond_1f

    move/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_1e

    const/16 v1, 0x800

    :cond_1e
    or-int/2addr v4, v1

    :cond_1f
    :goto_3
    and-int/lit16 v0, v10, 0x6000

    if-nez v0, :cond_21

    move-object/from16 v0, p14

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_20

    const/16 v1, 0x4000

    :cond_20
    or-int/2addr v4, v1

    :cond_21
    const v10, 0x8000

    and-int v10, p20, v10

    if-eqz v10, :cond_22

    or-int/2addr v4, v12

    goto :goto_4

    :cond_22
    and-int v0, p19, v12

    if-nez v0, :cond_24

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_23

    const/high16 v1, 0x20000

    :cond_23
    or-int/2addr v4, v1

    :cond_24
    :goto_4
    and-int v0, p19, v5

    if-nez v0, :cond_25

    const/high16 v0, 0x80000

    or-int/2addr v4, v0

    :cond_25
    const v0, 0x12492493

    and-int/2addr v0, v3

    const v1, 0x12492492

    if-ne v0, v1, :cond_26

    const v0, 0x92493

    and-int/2addr v4, v0

    const/4 v0, 0x0

    const v1, 0x92492

    if-eq v4, v1, :cond_27

    :cond_26
    const/4 v0, 0x1

    :cond_27
    and-int/lit8 v1, v3, 0x1

    invoke-virtual {v8, v0, v1}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p17, p18

    if-eqz v0, :cond_34

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p18, 0x1

    sget-object v5, Lh9/l;->B:Lh9/bs;

    if-eqz v0, :cond_28

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_28

    invoke-virtual {v8}, Lh9/bf;->C4()V

    goto :goto_5

    :cond_28
    if-eqz v6, :cond_2a

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p11

    move-object/from16 v0, p11

    if-ne v0, v5, :cond_29

    new-instance p11, Le19/w;

    move-object/from16 v0, p11

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Le19/w;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_29
    check-cast p11, Lp69/j;

    :cond_2a
    if-eqz v7, :cond_2b

    const/16 p12, 0x0

    :cond_2b
    if-eqz v9, :cond_2c

    const/16 p13, 0x0

    :cond_2c
    if-eqz v10, :cond_2e

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p15

    move-object/from16 v0, p15

    if-ne v0, v5, :cond_2d

    new-instance p15, Le22/c;

    move-object/from16 v0, p15

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Le22/c;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2d
    check-cast p15, Lp69/g;

    :cond_2e
    const-class v0, Ld63/c;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p16

    check-cast p16, Ld63/c;

    :goto_5
    invoke-virtual {v8}, Lh9/bf;->B0()V

    and-int/lit16 v0, v3, 0x380

    const/4 v1, 0x1

    const/16 v2, 0x100

    if-eq v0, v2, :cond_30

    and-int/lit16 v0, v3, 0x200

    if-eqz v0, :cond_2f

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_30

    :cond_2f
    const/4 v1, 0x0

    :cond_30
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_31

    if-ne v4, v5, :cond_32

    :cond_31
    new-instance v4, Ld47/bx;

    const/16 v0, 0xc

    invoke-direct {v4, v11, v0}, Ld47/bx;-><init>(Ll08/j;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_32
    check-cast v4, Lp69/b;

    shr-int/lit8 v0, v3, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v11, v4, v8}, Lk67/bc_;->N(Ljava/lang/Object;Lp69/b;Lh9/m;)Z

    move-result v1

    if-nez v1, :cond_33

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_35

    new-instance v27, Le23/g;

    move/from16 p18, p19

    move/from16 p19, p20

    const/16 p20, 0x0

    invoke-direct/range {v27 .. v48}, Le23/g;-><init>(Ld98/b50;Ld98/mm;Ll08/j;Lp69/b;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/g;Le92/fr;Lp69/j;Lp69/g;ZLp69/g;Lp69/g;Ld63/c;IIIB)V

    :goto_6
    move-object/from16 v0, v27

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_33
    new-instance v9, Le23/h;

    move-object/from16 v10, p1

    move-object/from16 v11, p0

    move-object/from16 v12, p2

    move-object/from16 v13, p3

    move-object/from16 v14, p10

    move-object/from16 v15, p8

    move-object/from16 v16, p11

    move-object/from16 v17, p9

    move-object/from16 v18, p12

    move-object/from16 v19, p4

    move-object/from16 v20, p6

    move-object/from16 v21, p5

    move-object/from16 v22, p7

    move-object/from16 v23, p15

    move-object/from16 v24, p16

    move/from16 v25, p13

    move-object/from16 v26, p14

    invoke-direct/range {v9 .. v26}, Le23/h;-><init>(Ld98/mm;Ld98/b50;Ll08/j;Lp69/b;Le92/fr;Lp69/g;Lp69/j;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Ld63/c;ZLp69/g;)V

    const v1, -0x79b2483c

    invoke-static {v1, v9, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    or-int/lit16 v9, v0, 0xc00

    move-object v4, v12

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v10, 0x6

    invoke-static/range {v4 .. v10}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    goto :goto_7

    :cond_34
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_7
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_35

    new-instance v27, Le23/g;

    move/from16 p18, p19

    move/from16 p19, p20

    const/16 p20, 0x1

    invoke-direct/range {v27 .. v48}, Le23/g;-><init>(Ld98/b50;Ld98/mm;Ll08/j;Lp69/b;Lp69/b;Lp69/g;Lp69/g;Lp69/b;Lp69/g;Lp69/g;Le92/fr;Lp69/j;Lp69/g;ZLp69/g;Lp69/g;Ld63/c;IIIB)V

    goto :goto_6

    :cond_35
    return-void
.end method

.method public static final C(Ld98/mm;Lp69/b;Lh9/m;I)V
    .locals 12

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x3bbbfd42

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p0, p3, p3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p2, p1, p3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    invoke-static {p2, v8}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_6

    .line 22
    .line 23
    iget-object v5, p0, Ld98/mm;->ZT:Le92/jw;

    .line 24
    .line 25
    sget-object v6, Lp51/b2;->B:Lp51/b2;

    .line 26
    .line 27
    const/16 v2, 0x20

    .line 28
    .line 29
    const/4 v11, 0x0

    .line 30
    if-nez v5, :cond_0

    .line 31
    .line 32
    const v0, 0x59874ae6

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 36
    .line 37
    .line 38
    invoke-static {v8, v2}, Lg51/r;->D(II)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    new-instance v1, Le00/jg;

    .line 43
    .line 44
    const/4 v2, 0x3

    .line 45
    invoke-direct {v1, p1, v2}, Le00/jg;-><init>(Lp69/b;B)V

    .line 46
    .line 47
    .line 48
    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lp69/j;

    .line 53
    .line 54
    invoke-static {v6, v0, p2, v11}, Ld26/g;->D(Lp51/b2;Lp69/j;Lh9/bf;Z)Lh9/ct;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-eqz v3, :cond_7

    .line 59
    .line 60
    new-instance v0, Le23/f;

    .line 61
    .line 62
    invoke-direct {v0, p0, p1, p3, v11}, Le23/f;-><init>(Ld98/mm;Lp69/b;IB)V

    .line 63
    .line 64
    .line 65
    :goto_0
    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    .line 66
    .line 67
    return-void

    .line 68
    :cond_0
    const v0, 0x598914e0

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, v11}, Lh9/bf;->Z(Z)V

    .line 75
    .line 76
    .line 77
    iget-object v0, v5, Le92/jw;->B:Ld37/bp;

    .line 78
    .line 79
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0, p2, v1}, Ld37/bp;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    check-cast v3, Le89/pd;

    .line 88
    .line 89
    const/4 v7, 0x4

    .line 90
    invoke-static {v8, v7}, Lg51/r;->D(II)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-nez v0, :cond_1

    .line 99
    .line 100
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 101
    .line 102
    if-ne v4, v0, :cond_4

    .line 103
    .line 104
    :cond_1
    invoke-virtual {v3}, Le89/pd;->B40()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    iget-object v1, v5, Le92/jw;->G:Lh9/cj;

    .line 109
    .line 110
    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Ljava/lang/Boolean;

    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_2

    .line 121
    .line 122
    const/4 v1, 0x0

    .line 123
    if-eqz v0, :cond_3

    .line 124
    .line 125
    :cond_2
    const/4 v1, 0x1

    .line 126
    :cond_3
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-virtual {p2, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_4
    check-cast v4, Ljava/lang/Boolean;

    .line 134
    .line 135
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_5

    .line 140
    .line 141
    const v0, 0x598d8d55

    .line 142
    .line 143
    .line 144
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Ld98/mm;->NH:Ld98/b50;

    .line 148
    .line 149
    iget-object v4, v0, Ld98/b50;->B:Lk26/g;

    .line 150
    .line 151
    invoke-virtual {v3}, Le89/pd;->B40()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    invoke-virtual {p2, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    new-instance v1, Le00/dz;

    .line 160
    .line 161
    const/4 v7, 0x6

    .line 162
    invoke-direct {v1, v5, v7}, Le00/dz;-><init>(Ljava/lang/Object;B)V

    .line 163
    .line 164
    .line 165
    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Lp70/m;

    .line 170
    .line 171
    check-cast v0, Lp69/j;

    .line 172
    .line 173
    invoke-static {v4, v6, v0, p2}, Le51/j;->P(Ljava/lang/Object;Ljava/lang/String;Lp69/j;Lh9/m;)Le51/g;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-static {v8, v2}, Lg51/r;->D(II)Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    new-instance v2, Ld55/lg;

    .line 182
    .line 183
    const/16 v4, 0x16

    .line 184
    .line 185
    invoke-direct {v2, p1, v4}, Ld55/lg;-><init>(Lp69/b;B)V

    .line 186
    .line 187
    .line 188
    invoke-static {p2, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    check-cast v1, Lp69/g;

    .line 193
    .line 194
    invoke-virtual {v3}, Le89/pd;->getTitle()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    invoke-virtual {v3}, Le89/pd;->B38()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    invoke-virtual {v3}, Le89/pd;->B39()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v6

    .line 206
    invoke-virtual {v3}, Le89/pd;->B41()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    shl-int/lit8 v2, v8, 0x3

    .line 211
    .line 212
    and-int/lit16 v9, v2, 0x380

    .line 213
    .line 214
    move-object v2, p1

    .line 215
    move-object v8, p2

    .line 216
    const/4 v3, 0x0

    .line 217
    const/16 v10, 0x8

    .line 218
    .line 219
    invoke-static/range {v0 .. v10}, Le51/j;->G(Le51/g;Lp69/g;Lp69/b;Lp69/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lh9/m;II)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p2, v11}, Lh9/bf;->Z(Z)V

    .line 223
    .line 224
    .line 225
    goto :goto_1

    .line 226
    :cond_5
    const v0, 0x599657bd

    .line 227
    .line 228
    .line 229
    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    .line 230
    .line 231
    .line 232
    invoke-static {v8, v2}, Lg51/r;->D(II)Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    new-instance v1, Le00/jg;

    .line 237
    .line 238
    invoke-direct {v1, p1, v7}, Le00/jg;-><init>(Lp69/b;B)V

    .line 239
    .line 240
    .line 241
    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    check-cast v0, Lp69/j;

    .line 246
    .line 247
    invoke-static {p2, v6, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p2, v11}, Lh9/bf;->Z(Z)V

    .line 251
    .line 252
    .line 253
    goto :goto_1

    .line 254
    :cond_6
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 255
    .line 256
    .line 257
    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    if-eqz v3, :cond_7

    .line 262
    .line 263
    new-instance v0, Le23/f;

    .line 264
    .line 265
    const/4 v1, 0x1

    .line 266
    invoke-direct {v0, p0, p1, p3, v1}, Le23/f;-><init>(Ld98/mm;Lp69/b;IB)V

    .line 267
    .line 268
    .line 269
    goto/16 :goto_0

    .line 270
    .line 271
    :cond_7
    return-void
.end method

.method public static final D(Ll08/j;)V
    .locals 4

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog;

    sget-object v1, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$Dismissed;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    new-instance v1, Le19/cd;

    const/4 v3, 0x2

    invoke-direct {v1, v0, v3}, Le19/cd;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Le23/n;

    invoke-direct {v0, v2}, Le23/n;-><init>(B)V

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void
.end method
