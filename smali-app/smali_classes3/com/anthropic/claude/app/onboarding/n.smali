.class public abstract Lcom/anthropic/claude/app/onboarding/n;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lp69/b;Lc67/p;Lj6/w;Lp69/g;Lp69/g;Ld51/cz;ZLp69/b;Lh9/m;I)V
    .locals 19

    move-object/from16 v8, p8

    check-cast v8, Lh9/bf;

    const v0, -0x18135aa9

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v4, p9

    invoke-static {v8, v0, v4, v4}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    and-int/lit8 v0, p9, 0x30

    if-nez v0, :cond_1

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_0

    const/16 v1, 0x20

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    move-object/from16 v12, p2

    const/4 v6, 0x0

    invoke-static {v8, v12, v4, v6, v3}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v4, v6, v0}, Lg51/d;->HH(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v14, p4

    invoke-static {v8, v14, v4, v6, v0}, Lg51/d;->GL(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v15, p5

    invoke-static {v8, v15, v4, v6, v0}, Lg51/d;->HP(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move/from16 v13, p6

    invoke-static {v8, v13, v4, v6, v0}, Lg51/d;->DN(Ljava/lang/Object;ZIII)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v4, v6, v0}, Lg51/d;->GW(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v10

    invoke-static {v8, v10}, Lg51/d;->JB(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p8, p9

    if-eqz v0, :cond_d

    shr-int/lit8 v16, v10, 0x3

    sget-object v11, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v11}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg16/b2;

    and-int/lit8 v0, v16, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-le v0, v2, :cond_2

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    and-int/lit8 v0, v16, 0x6

    if-eq v0, v2, :cond_3

    const/4 v1, 0x0

    :cond_3
    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Ld51/p;

    move-object/from16 v4, p1

    const/4 v2, 0x1

    invoke-direct {v1, v4, v3, v2}, Ld51/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    const-class v0, Lcom/anthropic/claude/app/onboarding/f;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v4

    const/4 v9, 0x4

    invoke-static/range {v4 .. v9}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v9

    check-cast v9, Lcom/anthropic/claude/app/onboarding/f;

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld51/bd;

    invoke-direct {v1, v9, v6}, Ld51/bd;-><init>(Lcom/anthropic/claude/app/onboarding/f;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v9, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll01/bd;

    iget-object v0, v0, Ll01/bd;->B:Ll39/f;

    invoke-interface {v0}, Ll39/f;->D()Ll58/n;

    move-result-object v3

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld51/p;

    const/4 v4, 0x2

    invoke-direct {v1, v9, v3, v4}, Ld51/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v9, v3, v0, v8}, Lh9/j;->H(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    sget-object v3, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_4

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v1, v0, :cond_6

    :cond_4
    if-eqz p6, :cond_5

    iput-boolean v2, v9, Lcom/anthropic/claude/app/onboarding/f;->LX:Z

    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->LN:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iput-boolean v2, v9, Lcom/anthropic/claude/app/onboarding/f;->M0:Z

    iput-boolean v2, v9, Lcom/anthropic/claude/app/onboarding/f;->LS:Z

    :cond_5
    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld51/b4;

    const/4 v7, 0x6

    invoke-direct {v1, v9, v7}, Ld51/b4;-><init>(Lcom/anthropic/claude/app/onboarding/f;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget v1, Lcom/anthropic/claude/app/onboarding/f;->MC:I

    invoke-static {v8, v9, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    move-object/from16 v0, p7

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v4

    if-eqz p6, :cond_7

    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->M2:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    const v0, -0x60a68ff4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld51/cn;

    invoke-direct {v1, v4, v6}, Ld51/cn;-><init>(Lh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v3, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_0
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_7
    const v0, 0x4bd5586b    # 2.7963606E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    const/high16 v17, 0x70000

    and-int v0, v10, v17

    const/high16 v1, 0x20000

    if-eq v0, v1, :cond_8

    const/high16 v0, 0x40000

    and-int/2addr v0, v10

    const/4 v1, 0x0

    if-eqz v0, :cond_9

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    :cond_8
    const/4 v1, 0x1

    :cond_9
    or-int/2addr v1, v3

    new-instance v0, Ld50/bq;

    invoke-direct {v0, v9, v15, v7}, Ld50/bq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-static {v14, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v0

    iget-object v1, v9, Lcom/anthropic/claude/app/onboarding/f;->KC:Lp92/k;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    new-instance v3, Ld51/cp;

    invoke-direct {v3, v0, v6, v6}, Ld51/cp;-><init>(Lh9/c6;Lp58/f;B)V

    invoke-static {v8, v2, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v1, v0, v8, v6}, Li3/b;->K(Lp92/p;Lp69/j;Lh9/m;I)V

    shr-int/lit8 v0, v10, 0xf

    and-int/lit8 v0, v0, 0x70

    or-int/lit8 v16, v0, 0x8

    invoke-virtual {v8, v11}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg16/b2;

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v4, v0

    and-int/lit8 v0, v16, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-le v0, v2, :cond_a

    invoke-virtual {v8, v13}, Lh9/bf;->M(Z)Z

    move-result v0

    if-nez v0, :cond_b

    :cond_a
    and-int/lit8 v0, v16, 0x30

    if-eq v0, v2, :cond_b

    const/4 v1, 0x0

    :cond_b
    or-int/2addr v1, v4

    new-instance v0, Ld03/b0;

    const/4 v2, 0x3

    invoke-direct {v0, v3, v9, v13, v2}, Ld03/b0;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    const-class v0, Lcom/anthropic/claude/app/onboarding/b;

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

    move-result-object v2

    check-cast v2, Lcom/anthropic/claude/app/onboarding/b;

    if-eqz p6, :cond_c

    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->M4:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_c

    const v0, 0x4bdbe4b8    # 2.8821872E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld51/cj;

    invoke-direct {v0, v12, v6}, Ld51/cj;-><init>(Lj6/w;B)V

    const v1, 0x4006c3ef

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    invoke-static {v0, v8, v7}, Lio/sentry/config/b;->R(Li9/d;Lh9/m;I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v18, Ld51/ck;

    const/16 p9, 0x0

    invoke-direct/range {v18 .. v28}, Ld51/ck;-><init>(Lp69/b;Lc67/p;Lj6/w;Lp69/g;Lp69/g;Ld51/cz;ZLp69/b;IB)V

    :goto_2
    move-object/from16 v0, v18

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_c
    const v0, 0x4bdd1c4b    # 2.8981398E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    xor-int/lit8 v4, p6, 0x1

    and-int/lit8 v0, v10, 0xe

    or-int/lit8 v0, v0, 0x40

    sget-object v1, Lcom/anthropic/claude/app/onboarding/b;->K5:Ljava/util/Set;

    and-int/lit16 v1, v10, 0x1c00

    or-int/2addr v0, v1

    shl-int/lit8 v1, v10, 0x9

    and-int v1, v1, v17

    or-int v7, v0, v1

    move-object/from16 v0, p0

    move-object v1, v9

    move-object/from16 v3, p3

    move-object v5, v12

    move-object v6, v8

    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/app/onboarding/n;->C(Lp69/b;Lcom/anthropic/claude/app/onboarding/f;Lcom/anthropic/claude/app/onboarding/b;Lp69/g;ZLj6/w;Lh9/m;I)V

    goto :goto_3

    :cond_d
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v18, Ld51/ck;

    const/16 p9, 0x1

    invoke-direct/range {v18 .. v28}, Ld51/ck;-><init>(Lp69/b;Lc67/p;Lj6/w;Lp69/g;Lp69/g;Ld51/cz;ZLp69/b;IB)V

    goto :goto_2

    :cond_e
    return-void
.end method

.method public static final C(Lp69/b;Lcom/anthropic/claude/app/onboarding/f;Lcom/anthropic/claude/app/onboarding/b;Lp69/g;ZLj6/w;Lh9/m;I)V
    .locals 8

    .line 1
    check-cast p6, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x44effced

    .line 4
    .line 5
    .line 6
    invoke-virtual {p6, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p6, p0, p7, p7}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p6, p1, p7, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p6, p2, p7, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p6, p3, p7, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p6, p4, p7, v0}, Lg51/d;->CC(Ljava/lang/Object;ZII)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v7, 0x0

    .line 30
    invoke-static {p6, p5, p7, v7, v0}, Lg51/d;->D5(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    invoke-static {p6, v3}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_7

    .line 39
    .line 40
    const-class v0, Lc68/b1;

    .line 41
    .line 42
    invoke-static {v0, p6}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Lc68/b1;

    .line 47
    .line 48
    invoke-virtual {p6, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    new-instance v1, Ld51/cq;

    .line 53
    .line 54
    invoke-direct {v1, v4, v7}, Ld51/cq;-><init>(Lc68/b1;B)V

    .line 55
    .line 56
    .line 57
    invoke-static {p6, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Lp69/g;

    .line 62
    .line 63
    invoke-static {v0, p6, v7}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p6, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    and-int/lit8 v5, v3, 0x70

    .line 71
    .line 72
    const/16 v0, 0x20

    .line 73
    .line 74
    if-eq v5, v0, :cond_0

    .line 75
    .line 76
    and-int/lit8 v0, v3, 0x40

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    if-eqz v0, :cond_1

    .line 80
    .line 81
    invoke-virtual {p6, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    :cond_0
    const/4 v1, 0x1

    .line 88
    :cond_1
    or-int/2addr v1, v6

    .line 89
    new-instance v0, Ld50/dq;

    .line 90
    .line 91
    const/4 v2, 0x1

    .line 92
    invoke-direct {v0, v4, p1, v2}, Ld50/dq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 93
    .line 94
    .line 95
    invoke-static {p6, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Lp69/g;

    .line 100
    .line 101
    invoke-static {v0, p6}, Lf07/bs;->F(Lp69/g;Lh9/m;)V

    .line 102
    .line 103
    .line 104
    if-nez p3, :cond_2

    .line 105
    .line 106
    const v0, 0x53b241d4

    .line 107
    .line 108
    .line 109
    invoke-virtual {p6, v0}, Lh9/bf;->CD(I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p6, v7}, Lh9/bf;->Z(Z)V

    .line 113
    .line 114
    .line 115
    const/4 v6, 0x0

    .line 116
    goto :goto_0

    .line 117
    :cond_2
    const v0, 0x53b241d5

    .line 118
    .line 119
    .line 120
    invoke-virtual {p6, v0}, Lh9/bf;->CD(I)V

    .line 121
    .line 122
    .line 123
    invoke-static {p3, p6}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    invoke-virtual {p6, v7}, Lh9/bf;->Z(Z)V

    .line 128
    .line 129
    .line 130
    :goto_0
    invoke-virtual {p2}, Lcom/anthropic/claude/app/onboarding/b;->B()Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_6

    .line 139
    .line 140
    const v0, 0x53b393af

    .line 141
    .line 142
    .line 143
    invoke-virtual {p6, v0}, Lh9/bf;->CD(I)V

    .line 144
    .line 145
    .line 146
    const/16 v0, 0x20

    .line 147
    .line 148
    if-eq v5, v0, :cond_3

    .line 149
    .line 150
    and-int/lit8 v0, v3, 0x40

    .line 151
    .line 152
    const/4 v1, 0x0

    .line 153
    if-eqz v0, :cond_4

    .line 154
    .line 155
    invoke-virtual {p6, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_4

    .line 160
    .line 161
    :cond_3
    const/4 v1, 0x1

    .line 162
    :cond_4
    const/4 v0, 0x4

    .line 163
    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    or-int/2addr v0, v1

    .line 168
    new-instance v1, Lc67/t;

    .line 169
    .line 170
    const/16 v3, 0xf

    .line 171
    .line 172
    invoke-direct {v1, p1, p0, v3}, Lc67/t;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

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
    sget-object v1, Lp51/b2;->B:Lp51/b2;

    .line 182
    .line 183
    invoke-static {p6, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 184
    .line 185
    .line 186
    iget-boolean v0, p1, Lcom/anthropic/claude/app/onboarding/f;->M0:Z

    .line 187
    .line 188
    if-eqz v0, :cond_5

    .line 189
    .line 190
    const v0, -0x371b0d30    # -468886.5f

    .line 191
    .line 192
    .line 193
    invoke-virtual {p6, v0}, Lh9/bf;->CD(I)V

    .line 194
    .line 195
    .line 196
    new-instance v0, Ld37/fn;

    .line 197
    .line 198
    invoke-direct {v0, p1, p0, p5, v2}, Ld37/fn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 199
    .line 200
    .line 201
    const v1, -0x158a1b4f

    .line 202
    .line 203
    .line 204
    invoke-static {v1, v0, p6}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    const/4 v1, 0x6

    .line 209
    invoke-static {v0, p6, v1}, Lio/sentry/config/b;->R(Li9/d;Lh9/m;I)V

    .line 210
    .line 211
    .line 212
    :goto_1
    invoke-virtual {p6, v7}, Lh9/bf;->Z(Z)V

    .line 213
    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_5
    const v0, 0x53bb52f5

    .line 217
    .line 218
    .line 219
    invoke-virtual {p6, v0}, Lh9/bf;->CD(I)V

    .line 220
    .line 221
    .line 222
    goto :goto_1

    .line 223
    :goto_2
    invoke-virtual {p6, v7}, Lh9/bf;->Z(Z)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p6}, Lh9/bf;->B5()Lh9/ct;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    if-eqz v3, :cond_8

    .line 231
    .line 232
    new-instance v7, Ld51/cl;

    .line 233
    .line 234
    move p6, p7

    .line 235
    const/4 p7, 0x0

    .line 236
    invoke-direct/range {v7 .. v15}, Ld51/cl;-><init>(Lp69/b;Lcom/anthropic/claude/app/onboarding/f;Lcom/anthropic/claude/app/onboarding/b;Lp69/g;ZLj6/w;IB)V

    .line 237
    .line 238
    .line 239
    :goto_3
    iput-object v7, v3, Lh9/ct;->F:Lp69/j;

    .line 240
    .line 241
    return-void

    .line 242
    :cond_6
    const v0, 0x53bba455

    .line 243
    .line 244
    .line 245
    invoke-virtual {p6, v0}, Lh9/bf;->CD(I)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p6, v7}, Lh9/bf;->Z(Z)V

    .line 249
    .line 250
    .line 251
    new-instance v0, Ld51/cm;

    .line 252
    .line 253
    move-object v1, p2

    .line 254
    move-object v2, p1

    .line 255
    move-object v3, p0

    .line 256
    move-object v4, p5

    .line 257
    move v5, p4

    .line 258
    invoke-direct/range {v0 .. v7}, Ld51/cm;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;B)V

    .line 259
    .line 260
    .line 261
    const v1, -0x5bb31319

    .line 262
    .line 263
    .line 264
    invoke-static {v1, v0, p6}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    const/4 v1, 0x6

    .line 269
    invoke-static {v0, p6, v1}, Lio/sentry/config/b;->R(Li9/d;Lh9/m;I)V

    .line 270
    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_7
    invoke-virtual {p6}, Lh9/bf;->C4()V

    .line 274
    .line 275
    .line 276
    :goto_4
    invoke-virtual {p6}, Lh9/bf;->B5()Lh9/ct;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    if-eqz v3, :cond_8

    .line 281
    .line 282
    new-instance v7, Ld51/cl;

    .line 283
    .line 284
    move p6, p7

    .line 285
    const/4 p7, 0x1

    .line 286
    invoke-direct/range {v7 .. v15}, Ld51/cl;-><init>(Lp69/b;Lcom/anthropic/claude/app/onboarding/f;Lcom/anthropic/claude/app/onboarding/b;Lp69/g;ZLj6/w;IB)V

    .line 287
    .line 288
    .line 289
    goto :goto_3

    .line 290
    :cond_8
    return-void
.end method

.method public static final D(Lj6/w;ZLp69/b;Lh9/m;I)V
    .locals 29

    move-object/from16 v8, p3

    check-cast v8, Lh9/bf;

    const v0, 0x1a9b511

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v0, p1

    move/from16 v1, p4

    invoke-static {v8, v0, v1, v1}, Lg51/d;->G(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v6, p2

    invoke-static {v8, v6, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v7, p0

    invoke-static {v8, v7, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v5

    invoke-static {v8, v5}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 v1, p1

    move-object v2, v6

    move-object v3, v7

    move/from16 v4, p4

    if-eqz v0, :cond_1

    const/4 v9, 0x0

    if-nez p1, :cond_0

    const v0, -0x7bf876da

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v5, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v7, v8, v0}, Lcom/anthropic/claude/app/onboarding/n;->F(Lj6/w;Lh9/m;I)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v6

    if-eqz v6, :cond_2

    new-instance v0, Ld50/dt;

    const/4 v5, 0x1

    invoke-direct/range {v0 .. v5}, Ld50/dt;-><init>(ZLp69/b;Lj6/w;IB)V

    :goto_0
    iput-object v0, v6, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    const v0, -0x7bf7d56f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    new-instance v0, Ld51/br;

    const/4 v7, 0x1

    invoke-direct {v0, v6, v7}, Ld51/br;-><init>(Lp69/b;B)V

    const v6, -0x30401569

    invoke-static {v6, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v24

    shr-int/lit8 v0, v5, 0x6

    and-int/lit8 v26, v0, 0xe

    move-object v9, v3

    move-object/from16 v25, v8

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v27, 0xc00

    const/16 v28, 0x1ffe

    invoke-static/range {v9 .. v28}, Lh11/b1;->C(Lj6/w;Ljava/lang/String;Lp69/j;Lp69/j;Lp69/j;Lp69/j;IJJZLe4/f2;FLjava/lang/Boolean;Li9/d;Lh9/m;III)V

    goto :goto_1

    :cond_1
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v6

    if-eqz v6, :cond_2

    new-instance v0, Ld50/dt;

    const/4 v5, 0x2

    invoke-direct/range {v0 .. v5}, Ld50/dt;-><init>(ZLp69/b;Lj6/w;IB)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public static final F(Lj6/w;Lh9/m;I)V
    .locals 20

    move-object/from16 v0, p0

    move/from16 v1, p2

    move-object/from16 v2, p1

    check-cast v2, Lh9/bf;

    const v3, 0x5e4da387

    invoke-virtual {v2, v3}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {v2, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v2, v3}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v4

    if-eqz v4, :cond_0

    const v4, 0x7f1412e2

    invoke-static {v4, v2}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ld51/bx;

    const/4 v6, 0x1

    invoke-direct {v5, v4, v6}, Ld51/bx;-><init>(Ljava/lang/String;B)V

    const v4, 0x57dcbf0d

    invoke-static {v4, v5, v2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v15

    and-int/lit8 v17, v3, 0xe

    const/16 v18, 0xc00

    const/16 v19, 0x1ffe

    const/4 v1, 0x0

    move-object/from16 v16, v2

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const-wide/16 v7, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v0 .. v19}, Lh11/b1;->C(Lj6/w;Ljava/lang/String;Lp69/j;Lp69/j;Lp69/j;Lp69/j;IJJZLe4/f2;FLjava/lang/Boolean;Li9/d;Lh9/m;III)V

    goto :goto_0

    :cond_0
    move-object/from16 v16, v2

    invoke-virtual/range {v16 .. v16}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual/range {v16 .. v16}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v1

    if-eqz v1, :cond_1

    new-instance v2, Ld51/cc;

    const/4 v3, 0x0

    move/from16 v4, p2

    invoke-direct {v2, v0, v4, v3}, Ld51/cc;-><init>(Lj6/w;IB)V

    iput-object v2, v1, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method
