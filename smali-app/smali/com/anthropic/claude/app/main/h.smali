.class public abstract Lcom/anthropic/claude/app/main/h;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lg66/b4;Ll08/j;Lg56/d;Ld45/g;ZLp69/b;Lp69/g;Lh9/m;I)V
    .locals 6

    move-object v2, p4

    move v4, p5

    move-object p5, p0

    check-cast p8, Lh9/bf;

    const v0, -0x7df0141b

    invoke-virtual {p8, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p8, p0, p9, p9}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p8, p1, p9, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p8, p2, p9, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p8, p3, p9, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p8, p4, p9, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p8, v4, p9, v0}, Lg51/d;->CV(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {p8, p6, p9, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p8, p7, p9, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p8, v3}, Lg51/d;->JB(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_a

    const-class v0, Ld38/g9;

    invoke-static {v0, p8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ld38/g9;

    iget-object v1, p1, Lg66/b4;->B:Ljava/lang/String;

    and-int/lit16 v0, v3, 0x380

    const/16 v5, 0x100

    if-eq v0, v5, :cond_0

    and-int/lit16 v0, v3, 0x200

    const/4 v5, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p8, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v5, 0x1

    :cond_1
    and-int/lit8 v0, v3, 0xe

    const/4 p0, 0x4

    if-eq v0, p0, :cond_2

    and-int/lit8 v0, v3, 0x8

    const/4 p0, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {p8, p5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    const/4 p0, 0x1

    :cond_3
    or-int/2addr v5, p0

    const/high16 v0, 0x120000

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v5, v0

    const v0, 0xe000

    and-int/2addr v0, v3

    const/16 p0, 0x4000

    if-eq v0, p0, :cond_4

    const v0, 0x8000

    and-int/2addr v0, v3

    const/4 p0, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {p8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    const/4 p0, 0x1

    :cond_5
    or-int/2addr v5, p0

    const/high16 v0, 0x800000

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v5, v0

    and-int/lit8 v0, v3, 0x70

    const/16 p0, 0x20

    if-eq v0, p0, :cond_6

    and-int/lit8 v0, v3, 0x40

    const/4 p0, 0x0

    if-eqz v0, :cond_7

    invoke-virtual {p8, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_6
    const/4 p0, 0x1

    :cond_7
    or-int/2addr v5, p0

    and-int/lit16 v0, v3, 0x1c00

    const/16 p0, 0x800

    if-eq v0, p0, :cond_8

    and-int/lit16 v0, v3, 0x1000

    const/4 v3, 0x0

    if-eqz v0, :cond_9

    invoke-virtual {p8, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    :cond_8
    const/4 v3, 0x1

    :cond_9
    or-int/2addr v3, v5

    invoke-virtual {p8, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v3

    new-instance v3, Lcom/anthropic/claude/app/main/b;

    move-object v5, v2

    move-object p0, p7

    invoke-direct/range {v3 .. v12}, Lcom/anthropic/claude/app/main/b;-><init>(ZLd45/g;Lp69/g;Lg66/b4;Ll08/j;Lg56/d;Ld38/g9;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lp69/b;)V

    invoke-static {p8, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_0

    :cond_a
    invoke-virtual {p8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v5, Ld44/dl;

    move-object p0, p5

    move-object p4, v2

    move p5, v4

    move p8, p9

    invoke-direct/range {v5 .. v14}, Ld44/dl;-><init>(Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lg66/b4;Ll08/j;Lg56/d;Ld45/g;ZLp69/b;Lp69/g;I)V

    iput-object v5, v0, Lh9/ct;->F:Lp69/j;

    :cond_b
    return-void
.end method

.method public static final C(Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Ll08/j;Lh75/lp;Lj6/w;Lh9/m;I)V
    .locals 6

    check-cast p4, Lh9/bf;

    const v0, 0x6bfebde5

    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p4, p0, p5, p5}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p1, p5, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    and-int/lit16 v0, p5, 0x180

    if-nez v0, :cond_2

    const/4 v0, -0x1

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    :cond_0
    invoke-virtual {p4, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1

    const/16 v1, 0x100

    :cond_1
    or-int/2addr v3, v1

    :cond_2
    const/4 v1, 0x0

    invoke-static {p4, p3, p5, v1, v3}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {p4, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_7

    shr-int/lit8 v0, v3, 0x9

    and-int/lit8 v0, v0, 0xe

    invoke-static {p3, v0, p4, v1}, Ld45/cf;->N(Lj6/w;ILh9/m;I)V

    and-int/lit8 v0, v3, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_3

    and-int/lit8 v0, v3, 0x40

    const/4 v4, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    const/4 v4, 0x1

    :cond_4
    and-int/lit8 v0, v3, 0xe

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-eq v0, v2, :cond_6

    and-int/lit8 v0, v3, 0x8

    if-eqz v0, :cond_5

    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    :cond_5
    const/4 v1, 0x0

    :cond_6
    or-int/2addr v1, v4

    const/16 v0, 0x100

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/app/main/c;

    invoke-direct {v1, p1, p0, p2}, Lcom/anthropic/claude/app/main/c;-><init>(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lh75/lp;)V

    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {p4, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_0

    :cond_7
    invoke-virtual {p4}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v5, Ld37/bg;

    move p4, p5

    const/4 p5, 0x5

    invoke-direct/range {v5 .. v11}, Ld37/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v5, v0, Lh9/ct;->F:Lp69/j;

    :cond_8
    return-void
.end method

.method public static final D(Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lg66/b4;Ll08/j;Lg56/d;Ld45/g;Lp69/g;Lj6/w;Lh9/m;I)V
    .locals 9

    move-object v4, p5

    move-object/from16 v8, p7

    check-cast v8, Lh9/bf;

    const v0, 0xf0298e3

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p8

    invoke-static {v8, p0, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p1, v3, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p2, v3, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p3, v3, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p4, v3, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, p5, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v8, p6, v3, v1, v0}, Lg51/d;->DM(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_b

    const-class v0, Ld38/g9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ld38/g9;

    shr-int/lit8 v0, v3, 0x12

    and-int/lit8 v0, v0, 0xe

    invoke-static {p6, v0, v8, v1}, Ld45/cf;->N(Lj6/w;ILh9/m;I)V

    const/4 p5, 0x0

    if-eqz p1, :cond_0

    iget-object p5, p1, Lg66/b4;->B:Ljava/lang/String;

    :cond_0
    and-int/lit16 v0, v3, 0x380

    const/16 v1, 0x100

    if-eq v0, v1, :cond_1

    and-int/lit16 v0, v3, 0x200

    const/4 v5, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v8, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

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

    invoke-virtual {v8, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    const/4 v1, 0x1

    :cond_4
    or-int/2addr v5, v1

    const v0, 0xe000

    and-int/2addr v0, v3

    const/16 v1, 0x4000

    if-eq v0, v1, :cond_5

    const v0, 0x8000

    and-int/2addr v0, v3

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    invoke-virtual {v8, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_5
    const/4 v1, 0x1

    :cond_6
    or-int/2addr v5, v1

    const/high16 v0, 0x20000

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v5, v0

    and-int/lit16 v0, v3, 0x1c00

    const/16 v1, 0x800

    if-eq v0, v1, :cond_7

    and-int/lit16 v0, v3, 0x1000

    const/4 v1, 0x0

    if-eqz v0, :cond_8

    invoke-virtual {v8, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    :cond_7
    const/4 v1, 0x1

    :cond_8
    or-int/2addr v5, v1

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v5, v0

    and-int/lit8 v0, v3, 0x70

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-eq v0, v2, :cond_a

    and-int/lit8 v0, v3, 0x40

    if-eqz v0, :cond_9

    invoke-virtual {v8, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    :cond_9
    const/4 v1, 0x0

    :cond_a
    or-int p7, v5, v1

    new-instance v0, Lcom/anthropic/claude/app/main/d;

    move-object v1, p2

    move-object v2, p0

    move-object v3, p4

    move-object v5, p3

    move-object v7, p1

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/app/main/d;-><init>(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Ld45/g;Lp69/g;Lg56/d;Ld38/g9;Lg66/b4;)V

    move/from16 v1, p7

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, p5, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_0

    :cond_b
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_c

    new-instance v5, Ld2/bb;

    move/from16 v7, p8

    move-object v8, p6

    move-object p5, v4

    const/4 v6, 0x2

    invoke-direct/range {v5 .. v14}, Ld2/bb;-><init>(BILj6/w;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v5, v0, Lh9/ct;->F:Lp69/j;

    :cond_c
    return-void
.end method

.method public static final F(Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;ZLl08/j;Lg67/w;Lg53/m;Ljava/lang/Object;Lg56/b9;Lg56/d;Lh80/b1;Ld45/g;Ld47/l;Lk64/n;Ld48/x;Lp69/b;Lp69/g;Lj6/w;Lh9/m;II)V
    .locals 25

    move-object/from16 v8, p16

    check-cast v8, Lh9/bf;

    const v0, -0x1632d02a

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v2, p0

    move/from16 v3, p17

    invoke-static {v8, v2, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v15, p3

    invoke-static {v8, v15, v3, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v13, p6

    invoke-static {v8, v13, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v7, p7

    invoke-static {v8, v7, v3, v0}, Lg51/d;->HT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p8

    invoke-static {v8, v14, v3, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v12, p9

    invoke-static {v8, v12, v3, v0}, Lg51/d;->J1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    move/from16 v1, p18

    move-object/from16 v9, p10

    invoke-static {v8, v9, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p11

    invoke-static {v8, v10, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v11, p12

    invoke-static {v8, v11, v1, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p13

    invoke-static {v8, v5, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v4, p14

    invoke-static {v8, v4, v1, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    const/high16 v0, 0x30000

    and-int/2addr v0, v1

    move-object/from16 v6, p15

    if-nez v0, :cond_1

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_0

    const/high16 v1, 0x20000

    :cond_0
    or-int/2addr v4, v1

    :cond_1
    const v0, 0x12492493

    and-int/2addr v0, v3

    const v1, 0x12492492

    if-ne v0, v1, :cond_2

    const v0, 0x12493

    and-int/2addr v0, v4

    const v1, 0x12492

    if-ne v0, v1, :cond_2

    const/4 v1, 0x0

    goto :goto_0

    :cond_2
    const/4 v1, 0x1

    :goto_0
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p16, p17

    if-eqz v0, :cond_16

    const-class v0, Ld38/g9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Ld38/g9;

    const/16 v0, 0x800

    invoke-static {v4, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/app/main/f;

    invoke-direct {v1, v5}, Lcom/anthropic/claude/app/main/f;-><init>(Lp69/b;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v5, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v5, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    shr-int/lit8 v0, v4, 0xf

    and-int/lit8 v0, v0, 0xe

    const/4 v1, 0x0

    invoke-static {v6, v0, v8, v1}, Ld45/cf;->N(Lj6/w;ILh9/m;I)V

    if-eqz p1, :cond_3

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_17

    new-instance v24, Ld47/b;

    move/from16 p17, p18

    const/16 p18, 0x0

    invoke-direct/range {v24 .. v43}, Ld47/b;-><init>(Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;ZLl08/j;Lg67/w;Lg53/m;Ljava/lang/Object;Lg56/b9;Lg56/d;Lh80/b1;Ld45/g;Ld47/l;Lk64/n;Ld48/x;Lp69/b;Lp69/g;Lj6/w;IIB)V

    move-object/from16 v1, v24

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_3
    and-int/lit16 v0, v3, 0x380

    const/16 v1, 0x100

    if-eq v0, v1, :cond_4

    and-int/lit16 v0, v3, 0x200

    const/4 v6, 0x0

    if-eqz v0, :cond_5

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    const/4 v6, 0x1

    :cond_5
    and-int/lit8 v0, v3, 0xe

    const/4 v1, 0x4

    if-eq v0, v1, :cond_6

    and-int/lit8 v0, v3, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_7

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_6
    const/4 v1, 0x1

    :cond_7
    or-int/2addr v6, v1

    const v0, 0xe000

    and-int/2addr v0, v3

    const/16 v2, 0x4000

    if-eq v0, v2, :cond_8

    const v0, 0x8000

    and-int/2addr v0, v3

    const/4 v1, 0x0

    if-eqz v0, :cond_9

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    :cond_8
    const/4 v1, 0x1

    :cond_9
    or-int/2addr v6, v1

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v6, v0

    and-int/lit16 v0, v3, 0x1c00

    const/16 v1, 0x800

    if-eq v0, v1, :cond_a

    and-int/lit16 v0, v3, 0x1000

    const/4 v1, 0x0

    if-eqz v0, :cond_b

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    :cond_a
    const/4 v1, 0x1

    :cond_b
    or-int/2addr v1, v6

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v6, v0

    const/high16 v0, 0x70000000

    and-int/2addr v0, v3

    const/high16 v1, 0x20000000

    if-eq v0, v1, :cond_c

    const/high16 v0, 0x40000000    # 2.0f

    and-int/2addr v0, v3

    const/4 v1, 0x0

    if-eqz v0, :cond_d

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    :cond_c
    const/4 v1, 0x1

    :cond_d
    or-int/2addr v6, v1

    and-int/lit16 v0, v4, 0x380

    const/16 v1, 0x100

    if-eq v0, v1, :cond_e

    and-int/lit16 v0, v4, 0x200

    const/4 v1, 0x0

    if-eqz v0, :cond_f

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    :cond_e
    const/4 v1, 0x1

    :cond_f
    or-int/2addr v6, v1

    and-int/lit8 v0, v4, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_10

    and-int/lit8 v0, v4, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_11

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    :cond_10
    const/4 v1, 0x1

    :cond_11
    or-int/2addr v6, v1

    and-int/lit8 v0, v4, 0xe

    const/4 v1, 0x4

    if-eq v0, v1, :cond_12

    and-int/lit8 v0, v4, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_13

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    :cond_12
    const/4 v1, 0x1

    :cond_13
    or-int/2addr v6, v1

    const/high16 v0, 0x1c00000

    and-int/2addr v0, v3

    const/4 v1, 0x1

    const/high16 v9, 0x800000

    if-eq v0, v9, :cond_15

    const/high16 v0, 0x1000000

    and-int/2addr v3, v0

    if-eqz v3, :cond_14

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    :cond_14
    const/4 v1, 0x0

    :cond_15
    or-int/2addr v1, v6

    move-object/from16 v0, v20

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-static {v4, v2}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v9, Lcom/anthropic/claude/app/main/g;

    move-object/from16 v10, p2

    move-object/from16 v11, p0

    move-object v12, v15

    move-object/from16 v15, p9

    move-object/from16 v16, p12

    move-object/from16 v17, p10

    move-object/from16 v18, p4

    move-object/from16 v19, p7

    move-object/from16 v21, p14

    move-object/from16 v22, p5

    move-object/from16 v23, p11

    invoke-direct/range {v9 .. v23}, Lcom/anthropic/claude/app/main/g;-><init>(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lg67/w;Lg56/b9;Lh80/b1;Ld45/g;Ld48/x;Ld47/l;Lg53/m;Lg56/d;Ld38/g9;Lp69/g;Ljava/lang/Object;Lk64/n;)V

    invoke-static {v8, v0, v9}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v5, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_1

    :cond_16
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_17

    new-instance v24, Ld47/b;

    move/from16 p17, p18

    const/16 p18, 0x1

    invoke-direct/range {v24 .. v43}, Ld47/b;-><init>(Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;ZLl08/j;Lg67/w;Lg53/m;Ljava/lang/Object;Lg56/b9;Lg56/d;Lh80/b1;Ld45/g;Ld47/l;Lk64/n;Ld48/x;Lp69/b;Lp69/g;Lj6/w;IIB)V

    move-object/from16 v1, v24

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_17
    return-void
.end method

.method public static G(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens;Lc67/bq;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p2, Lc67/bq;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lc67/bq;->CH:Z

    if-nez v0, :cond_0

    new-instance v0, Ld45/cr;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Ld45/cr;-><init>(Ll08/j;B)V

    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    move-result-object v0

    new-instance v1, Ld47/d;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Ld47/d;-><init>(Lcom/anthropic/claude/app/main/MainAppScreens;B)V

    const/4 v2, 0x1

    iput-boolean v2, p2, Lc67/bq;->CH:Z

    invoke-static {v0, v1, p2}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public static final H(Lg56/d;Ljava/lang/String;Ld38/g9;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p2, p1}, Ld38/g9;->F(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_0

    check-cast p0, Lg56/bb;

    invoke-virtual {p0, p1}, Lg56/bb;->B(Ljava/lang/String;)Lg56/c;

    move-result-object p1

    invoke-virtual {p1}, Lg56/c;->D()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    return-object p2
.end method

.method public static final J(Lg53/m;Ljava/lang/String;Ljava/lang/String;Lc78/j;)Lc78/ds;
    .locals 6

    iget-object v0, p3, Lc78/j;->B:Ljava/lang/String;

    invoke-virtual {p0, v0, p2}, Lg53/m;->BB(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    const/4 v5, 0x0

    if-nez v0, :cond_5

    iget-object v0, p3, Lc78/j;->B:Ljava/lang/String;

    sget-object v3, Lg16/b9;->H:Lg16/b9;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v1, "UserScope:"

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ":"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v4, p0, Lg53/m;->V:Lo88/f;

    monitor-enter v4

    :try_start_0
    iget-object v1, p0, Lg53/m;->B:Lg16/m;

    invoke-virtual {v1, v3, v0}, Lg16/m;->N(Lg16/b5;Ljava/lang/Object;)Lg16/b4;

    move-result-object v2

    if-nez v2, :cond_0

    const/4 v2, 0x0

    :cond_0
    const/4 v3, 0x0

    if-eqz v2, :cond_1

    new-instance v3, Lg53/f;

    invoke-direct {v3, v2}, Lg53/f;-><init>(Lg16/b2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit v4

    const/4 v0, 0x0

    if-eqz v3, :cond_2

    iget-object v0, v3, Lg53/f;->B:Lg16/b2;

    :cond_2
    if-nez v0, :cond_5

    iget-object v0, p3, Lc78/j;->B:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lg53/m;->B7(Ljava/lang/String;)Lg16/b2;

    move-result-object p0

    const/4 v2, 0x0

    if-eqz p0, :cond_3

    const-class v0, Lg67/h;

    invoke-virtual {p0, v0, v5}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg67/h;

    invoke-virtual {v0, p3}, Lg67/h;->B0(Lc78/j;)Ljava/util/ArrayList;

    move-result-object v2

    :cond_3
    if-nez v2, :cond_4

    sget-object v2, Lp52/b9;->CF:Lp52/b9;

    :cond_4
    invoke-static {p3, p1}, Lg66/b3;->B(Lc78/j;Ljava/lang/String;)Lc78/ds;

    move-result-object p1

    if-eqz p1, :cond_5

    iget-object v0, p1, Lc78/ds;->B:Ljava/lang/String;

    new-instance v1, Lk32/dg;

    invoke-direct {v1, v0}, Lk32/dg;-><init>(Ljava/lang/String;)V

    invoke-interface {v2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    return-object p1

    :catchall_0
    move-exception v0

    monitor-exit v4

    throw v0

    :cond_5
    return-object v5
.end method

.method public static K(Lg53/m;Ljava/lang/String;Ljava/lang/String;Ld47/f;)Ljava/lang/Object;
    .locals 6

    iget-object v3, p3, Ld47/f;->CH:Ljava/lang/Object;

    iget-byte v0, p3, Ld47/f;->CJ:B

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    iget-object p2, p3, Ld47/f;->CG:Ljava/lang/String;

    if-eq v0, v2, :cond_0

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    return-object v3

    :cond_0
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Lg53/m;->B7(Ljava/lang/String;)Lg16/b2;

    move-result-object p0

    if-eqz p0, :cond_4

    :try_start_1
    const-class v0, Lg12/j;

    invoke-virtual {p0, v0, v1}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->B()Lp90/b4;

    move-result-object v5

    new-instance v3, Ld38/g2;

    const/16 v0, 0x8

    invoke-direct {v3, p0, v0}, Ld38/g2;-><init>(Lg16/b2;B)V

    iput-object p2, p3, Ld47/f;->CG:Ljava/lang/String;

    iput-byte v2, p3, Ld47/f;->CJ:B

    invoke-static {v5, v3, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne v3, v4, :cond_2

    goto :goto_1

    :catchall_0
    const/4 v3, 0x0

    :cond_2
    :goto_0
    check-cast v3, Ld38/f8;

    if-eqz v3, :cond_4

    iput-object v1, p3, Ld47/f;->CG:Ljava/lang/String;

    const/4 v0, 0x2

    iput-byte v0, p3, Ld47/f;->CJ:B

    check-cast v3, Ld38/br;

    new-instance v0, Ld37/bh;

    const/16 v1, 0x12

    invoke-direct {v0, v3, p3, v1}, Ld37/bh;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v3, p2, v0}, Ld38/br;->R(Ljava/lang/String;Ld37/bh;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_3

    :goto_1
    return-object v4

    :cond_3
    return-object v0

    :catch_0
    move-exception v0

    throw v0

    :cond_4
    return-object v1
.end method

.method public static final L(Lk64/n;Lg56/d;Ljava/lang/String;Lh75/lp;)V
    .locals 7

    if-nez p3, :cond_0

    new-instance v0, Lg35/h;

    const v1, 0x7f1413b2

    invoke-direct {v0, v1}, Lg35/h;-><init>(I)V

    new-instance v3, Lp51/k;

    sget-object v1, Lk64/k;->CF:Lk64/k;

    invoke-direct {v3, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p3

    sget-object v4, Lk64/k;->CG:Lk64/k;

    if-eqz p3, :cond_2

    const/4 v0, 0x1

    if-eq p3, v0, :cond_1

    const/4 v0, 0x3

    if-eq p3, v0, :cond_2

    new-instance v0, Lg35/h;

    const v1, 0x7f141540

    invoke-direct {v0, v1}, Lg35/h;-><init>(I)V

    new-instance v3, Lp51/k;

    invoke-direct {v3, v0, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    new-instance v0, Lg35/h;

    const v1, 0x7f14153f

    invoke-direct {v0, v1}, Lg35/h;-><init>(I)V

    new-instance v3, Lp51/k;

    invoke-direct {v3, v0, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    new-instance v0, Lg35/h;

    const v1, 0x7f141541    # 1.968361E38f

    invoke-direct {v0, v1}, Lg35/h;-><init>(I)V

    new-instance v3, Lp51/k;

    invoke-direct {v3, v0, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_0
    iget-object v0, v3, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v0, Lg35/h;

    iget v1, v0, Lg35/h;->B:I

    iget-object v3, v3, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v3, Lk64/k;

    invoke-interface {p0}, Lk64/n;->F()Lk64/n;

    move-result-object v0

    check-cast p1, Lg56/bb;

    invoke-virtual {p1, p2}, Lg56/bb;->B(Ljava/lang/String;)Lg56/c;

    move-result-object v2

    invoke-virtual {v2}, Lg56/c;->B()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_3

    move-object p2, v2

    :cond_3
    invoke-static {p2}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x18

    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    return-void
.end method

.method public static final M(Ljava/lang/String;Ljava/lang/String;Lg66/b4;Ljava/util/LinkedHashSet;Lp69/g;)Ljava/lang/String;
    .locals 5

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_0
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p4, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {v3}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p3

    if-eqz p1, :cond_5

    new-instance v0, Lk32/c;

    invoke-direct {v0, p1}, Lk32/c;-><init>(Ljava/lang/String;)V

    invoke-interface {p4, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    new-instance v0, Lk32/c;

    invoke-direct {v0, p0}, Lk32/c;-><init>(Ljava/lang/String;)V

    invoke-static {p3, v0}, Lp52/bs;->B5(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    move-object v0, v3

    check-cast v0, Lk32/c;

    iget-object v4, v0, Lk32/c;->B:Ljava/lang/String;

    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lk32/c;

    iget-object v1, v1, Lk32/c;->B:Ljava/lang/String;

    invoke-virtual {v4, v1}, Ljava/lang/String;->compareTo(Ljava/lang/Object;)I

    move-result v2

    if-lez v2, :cond_3

    move-object v3, v0

    move-object v4, v1

    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_4
    check-cast v3, Lk32/c;

    const/4 p1, 0x0

    if-eqz v3, :cond_5

    iget-object p1, v3, Lk32/c;->B:Ljava/lang/String;

    :cond_5
    if-eqz p2, :cond_9

    iget-object v0, p2, Lg66/b4;->C:Ljava/lang/Object;

    check-cast v0, Lk32/c;

    iget-object v0, v0, Lk32/c;->B:Ljava/lang/String;

    new-instance v3, Lk32/c;

    invoke-direct {v3, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    iget-object v0, v3, Lk32/c;->B:Ljava/lang/String;

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    invoke-static {v0, p3}, Lz7/d;->B5(Ljava/lang/String;Ljava/util/Set;)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_6
    const/4 v3, 0x0

    :cond_7
    const/4 v0, 0x0

    if-eqz v3, :cond_8

    iget-object v0, v3, Lk32/c;->B:Ljava/lang/String;

    :cond_8
    if-eqz v0, :cond_9

    return-object v0

    :cond_9
    const/4 v1, 0x0

    if-eqz p1, :cond_b

    new-instance v3, Lk32/c;

    invoke-direct {v3, p1}, Lk32/c;-><init>(Ljava/lang/String;)V

    iget-object v0, v3, Lk32/c;->B:Ljava/lang/String;

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 v3, 0x0

    :cond_a
    if-eqz v3, :cond_b

    iget-object v1, v3, Lk32/c;->B:Ljava/lang/String;

    :cond_b
    if-nez v1, :cond_11

    if-eqz p2, :cond_10

    iget-object v0, p2, Lg66/b4;->C:Ljava/lang/Object;

    check-cast v0, Lk32/c;

    iget-object v0, v0, Lk32/c;->B:Ljava/lang/String;

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    const/4 p2, 0x0

    :cond_c
    if-eqz p2, :cond_10

    iget-object v0, p2, Lg66/b4;->D:Ljava/lang/Object;

    check-cast v0, Lk32/c;

    const/4 v1, 0x0

    if-eqz v0, :cond_d

    iget-object v1, v0, Lk32/c;->B:Ljava/lang/String;

    :cond_d
    if-eqz v1, :cond_10

    new-instance v3, Lk32/c;

    invoke-direct {v3, v1}, Lk32/c;-><init>(Ljava/lang/String;)V

    iget-object v0, v3, Lk32/c;->B:Ljava/lang/String;

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_e

    invoke-static {v0, p3}, Lz7/d;->B5(Ljava/lang/String;Ljava/util/Set;)Z

    move-result v0

    if-nez v0, :cond_f

    :cond_e
    const/4 v3, 0x0

    :cond_f
    if-eqz v3, :cond_10

    iget-object v0, v3, Lk32/c;->B:Ljava/lang/String;

    return-object v0

    :cond_10
    const/4 v0, 0x0

    return-object v0

    :cond_11
    return-object v1
.end method

.method public static N(Lg56/d;Ljava/lang/String;Ld38/g9;)Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    invoke-static {p0, p1, p2}, Lcom/anthropic/claude/app/main/h;->H(Lg56/d;Ljava/lang/String;Ld38/g9;)Ljava/lang/String;

    move-result-object p0

    sget-object v1, Lc67/p;->CP:Lc67/p;

    const/4 v2, 0x0

    invoke-direct {v0, p1, p0, v1, v2}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;-><init>(Ljava/lang/String;Ljava/lang/String;Lc67/p;I)V

    return-object v0
.end method

.method public static final P(Ld48/x;Ljava/lang/String;)Lg35/h;
    .locals 9

    invoke-virtual {p0}, Ld48/x;->N()I

    move-result v4

    const/4 v2, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-eqz p1, :cond_7

    invoke-virtual {p0}, Ld48/x;->K()Ld44/g2;

    move-result-object p0

    invoke-virtual {p0}, Ld44/g2;->M()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v3, Lk32/c;

    invoke-direct {v3, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    iget-object v0, v3, Lk32/c;->B:Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    const/4 v5, 0x0

    if-eqz v3, :cond_1

    iget-object v5, v3, Lk32/c;->B:Ljava/lang/String;

    :cond_1
    if-eqz v5, :cond_6

    iget-object v0, p0, Ld44/g2;->L:Ld44/bm;

    iget-object p1, v0, Ld44/bm;->D:Lp93/d1;

    :cond_2
    invoke-virtual {p1}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v6

    move-object v3, v6

    check-cast v3, Ld44/fl;

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ld44/fl;->B39()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_3
    if-eqz v1, :cond_5

    :cond_4
    const/4 v3, 0x0

    :cond_5
    invoke-virtual {p1, v6, v3}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p0, v2, v5, v8}, Ld44/g2;->F(Ld44/g2;Ljava/lang/String;Ljava/lang/String;I)V

    iget-object v0, p0, Ld44/g2;->B3:Lc48/m;

    iput-object v2, p0, Ld44/g2;->B3:Lc48/m;

    goto :goto_0

    :cond_6
    invoke-virtual {p0, p1}, Ld44/g2;->J(Ljava/lang/String;)V

    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_7

    iget-boolean v0, v0, Lc48/m;->CF:Z

    const/4 v2, 0x2

    if-eqz v0, :cond_7

    const/4 v2, 0x1

    :cond_7
    if-eqz v4, :cond_8

    if-eqz v2, :cond_8

    new-instance v0, Lg35/h;

    const v1, 0x7f142367

    invoke-direct {v0, v1}, Lg35/h;-><init>(I)V

    return-object v0

    :cond_8
    if-nez v4, :cond_9

    move v4, v2

    :cond_9
    if-eqz v4, :cond_b

    const v0, 0x7f14237f

    if-ne v4, v8, :cond_a

    const v0, 0x7f14235b

    :cond_a
    new-instance v1, Lg35/h;

    invoke-direct {v1, v0}, Lg35/h;-><init>(I)V

    return-object v1

    :cond_b
    return-object v7
.end method
