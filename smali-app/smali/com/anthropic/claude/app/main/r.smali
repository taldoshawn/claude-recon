.class public abstract Lcom/anthropic/claude/app/main/r;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(ZLd45/g;Lh9/m;I)V
    .locals 5

    check-cast p2, Lh9/bf;

    const v0, 0x6ff29d72

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p3, 0x6

    move v3, p3

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int/2addr v3, p3

    :cond_1
    and-int/lit8 v0, p3, 0x30

    if-nez v0, :cond_4

    and-int/lit8 v0, p3, 0x40

    if-nez v0, :cond_2

    invoke-virtual {p2, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v3, v1

    :cond_4
    and-int/lit8 v0, v3, 0x13

    const/4 v1, 0x0

    const/16 v2, 0x12

    if-eq v0, v2, :cond_5

    const/4 v1, 0x1

    :cond_5
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {p2, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_b

    if-nez p0, :cond_a

    const v0, 0x7a626ae9

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0x70

    const/4 v1, 0x1

    const/16 v4, 0x20

    if-eq v0, v4, :cond_7

    and-int/lit8 v0, v3, 0x40

    if-eqz v0, :cond_6

    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_6
    const/4 v1, 0x0

    :cond_7
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_8

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_9

    :cond_8
    new-instance v3, Lc73/b;

    const/16 v0, 0x8

    invoke-direct {v3, p1, v2, v0}, Lc73/b;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v3, Lp69/j;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    invoke-static {p2, v0, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_a
    const v0, 0x7a63ed90

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_b
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_c

    new-instance v1, Ld47/c1;

    invoke-direct {v1, p0, p1, p3, v2}, Ld47/c1;-><init>(ZLjava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_c
    return-void
.end method

.method public static final C(Lg16/b2;Lh9/m;I)V
    .locals 3

    check-cast p1, Lh9/bf;

    const v0, 0x18375429

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move v1, p2

    if-nez v0, :cond_2

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    new-instance v0, Lg53/f;

    invoke-direct {v0, p0}, Lg53/f;-><init>(Lg16/b2;)V

    :cond_0
    invoke-virtual {p1, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_1

    const/4 v1, 0x4

    :cond_1
    or-int/2addr v1, p2

    :cond_2
    invoke-static {p1, v1}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    if-eqz p0, :cond_3

    const v0, -0x184d048b

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v0, p0}, Lh9/b0;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    invoke-static {}, Lh45/b3;->X()Lp69/j;

    move-result-object v1

    const/16 v2, 0x30

    invoke-static {v0, v1, p1, v2}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_3
    const v0, 0xeae0899

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :cond_4
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v1, Ld45/c0;

    const/4 v2, 0x1

    invoke-direct {v1, p0, p2, v2}, Ld45/c0;-><init>(Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final D(Lp69/b;Lp69/j;Ll01/bd;Lj6/w;Lg56/b9;Li59/d;Ld38/dw;Lg29/d;Ld45/g;Ld48/x;Lh9/m;I)V
    .locals 12

    move-object/from16 v10, p10

    check-cast v10, Lh9/bf;

    const v0, -0x2d043c65

    invoke-virtual {v10, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p11, 0x6

    move/from16 v3, p11

    if-nez v0, :cond_1

    invoke-virtual {v10, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p11

    :cond_1
    and-int/lit8 v0, p11, 0x30

    if-nez v0, :cond_3

    invoke-virtual {v10, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    move/from16 v4, p11

    and-int/lit16 v0, v4, 0x180

    if-nez v0, :cond_6

    and-int/lit16 v0, v4, 0x200

    if-nez v0, :cond_4

    invoke-virtual {v10, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_4
    invoke-virtual {v10, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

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

    invoke-virtual {v10, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_7

    const/16 v1, 0x800

    :cond_7
    or-int/2addr v3, v1

    :cond_8
    and-int/lit16 v0, v4, 0x6000

    if-nez v0, :cond_9

    or-int/lit16 v3, v3, 0x2000

    :cond_9
    const/high16 v0, 0x30000

    and-int/2addr v0, v4

    if-nez v0, :cond_a

    const/high16 v0, 0x10000

    or-int/2addr v3, v0

    :cond_a
    const/high16 v0, 0x180000

    and-int/2addr v0, v4

    if-nez v0, :cond_b

    const/high16 v0, 0x80000

    or-int/2addr v3, v0

    :cond_b
    const/high16 v0, 0xc00000

    and-int/2addr v0, v4

    if-nez v0, :cond_c

    const/high16 v0, 0x400000

    or-int/2addr v3, v0

    :cond_c
    const/high16 v0, 0x6000000

    and-int/2addr v0, v4

    if-nez v0, :cond_d

    const/high16 v0, 0x2000000

    or-int/2addr v3, v0

    :cond_d
    const/high16 v0, 0x30000000

    and-int/2addr v0, v4

    if-nez v0, :cond_e

    const/high16 v0, 0x10000000

    or-int/2addr v3, v0

    :cond_e
    const v0, 0x12492493

    and-int/2addr v0, v3

    const/4 v1, 0x0

    const v2, 0x12492492

    if-eq v0, v2, :cond_f

    const/4 v1, 0x1

    :cond_f
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v10, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_23

    invoke-virtual {v10}, Lh9/bf;->C6()V

    and-int/lit8 v0, p11, 0x1

    if-eqz v0, :cond_10

    invoke-virtual {v10}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_10

    invoke-virtual {v10}, Lh9/bf;->C4()V

    goto :goto_1

    :cond_10
    const-class v0, Lg56/b9;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lg56/b9;

    const-class v0, Li59/d;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Li59/d;

    const-class v0, Ld38/dw;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p6

    check-cast p6, Ld38/dw;

    const-class v0, Lg29/d;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p7

    check-cast p7, Lg29/d;

    const-class v0, Ld45/g;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p8

    check-cast p8, Ld45/g;

    const-class v0, Ld48/x;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p9

    check-cast p9, Ld48/x;

    :goto_1
    invoke-virtual {v10}, Lh9/bf;->B0()V

    const v0, 0x3199160

    invoke-virtual {v10, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v10, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg16/b2;

    invoke-virtual {v10, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v10}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, Lh9/l;->B:Lh9/bs;

    const/4 v9, 0x0

    if-nez v0, :cond_11

    if-ne v3, v4, :cond_12

    :cond_11
    const-class v0, Ld37/cf;

    invoke-virtual {v5, v0, v9}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ld37/cf;

    invoke-virtual {v10, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_12
    check-cast v3, Ld37/cf;

    invoke-virtual {v10, v9}, Lh9/bf;->Z(Z)V

    if-nez v3, :cond_13

    const v0, 0x6019ddf3

    invoke-virtual {v10, v0}, Lh9/bf;->CD(I)V

    :goto_2
    invoke-virtual {v10, v9}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_13
    const v0, 0x3199bce

    invoke-virtual {v10, v0}, Lh9/bf;->CD(I)V

    const v0, 0x29661514

    invoke-virtual {v10, v0}, Lh9/bf;->CD(I)V

    invoke-static {v9, v10, v9}, Ld89/fz;->B(Ld89/ln;Lh9/m;I)V

    invoke-virtual {v10, v9}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :goto_3
    move-object/from16 v1, p9

    invoke-virtual {v10, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v10}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_14

    if-ne v5, v4, :cond_15

    :cond_14
    new-instance v5, Lc62/bb;

    const/16 v0, 0xc

    invoke-direct {v5, v1, v9, v0}, Lc62/bb;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v10, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_15
    check-cast v5, Lp69/j;

    sget-object v6, Lp51/b2;->B:Lp51/b2;

    invoke-static {v10, v6, v5}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    move-object/from16 v7, p7

    invoke-virtual {v10, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v8, p6

    invoke-virtual {v10, v8}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v10}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_16

    if-ne v5, v4, :cond_17

    :cond_16
    new-instance v5, Lc63/j;

    const/16 v0, 0xe

    invoke-direct {v5, v7, v8, v9, v0}, Lc63/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v10, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_17
    check-cast v5, Lp69/j;

    invoke-static {v10, v6, v5}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    const-class v0, Ld59/h;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld59/h;

    iget-object v0, v0, Ld59/h;->B:Ld59/p;

    invoke-virtual {v0}, Ld59/p;->D()Z

    move-result v1

    if-eqz v1, :cond_1a

    invoke-virtual {v0}, Ld59/p;->B()Z

    move-result v0

    if-eqz v0, :cond_1a

    const v0, 0x60272d69

    invoke-virtual {v10, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v10, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v10, v8}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v10}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_18

    if-ne v5, v4, :cond_19

    :cond_18
    new-instance v5, Lc67/bn;

    const/16 v0, 0x11

    invoke-direct {v5, v7, v8, v0}, Lc67/bn;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v10, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_19
    check-cast v5, Lp69/j;

    invoke-static {v10, v6, v5}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v10, v9}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_1a
    const v0, 0x602ae6e7

    invoke-virtual {v10, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v10, v9}, Lh9/bf;->Z(Z)V

    :goto_4
    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {v0, p2}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object p10

    sget-object v1, Lh75/kd;->B:Lh9/b7;

    const-class v0, Le59/j;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Le59/j;

    new-array v2, v9, [Ljava/lang/Object;

    invoke-virtual {v10, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v10}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    const/4 v11, 0x1

    if-nez v0, :cond_1b

    if-ne v6, v4, :cond_1c

    :cond_1b
    new-instance v6, Ld45/bx;

    invoke-direct {v6, v5, v11}, Ld45/bx;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v10, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1c
    check-cast v6, Lp69/j;

    invoke-virtual {v10, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v10}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_1d

    if-ne v7, v4, :cond_1e

    :cond_1d
    new-instance v7, Lb66/f;

    const/16 v0, 0x10

    invoke-direct {v7, v5, v0}, Lb66/f;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v10, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1e
    check-cast v7, Lp69/g;

    new-instance v8, Lj3/n;

    invoke-direct {v8, v6, v7}, Lj3/n;-><init>(Lp69/j;Lp69/g;)V

    invoke-virtual {v10}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_1f

    new-instance v0, Ld37/db;

    const/16 v6, 0x12

    invoke-direct {v0, v6}, Ld37/db;-><init>(B)V

    invoke-virtual {v10, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1f
    check-cast v0, Lp69/b;

    const/16 v6, 0x180

    invoke-static {v2, v8, v0, v10, v6}, Lj3/b;->G([Ljava/lang/Object;Lj3/m;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    invoke-virtual {v10, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v10}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_20

    if-ne v6, v4, :cond_21

    :cond_20
    new-instance v6, Ld44/dm;

    invoke-direct {v6, v5, v11}, Ld44/dm;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v10, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_21
    check-cast v6, Lp69/b;

    invoke-virtual {v1, v6}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v4

    sget-object v0, Lj93/br;->D:Lh9/b7;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v5

    sget-object v6, Lk67/g8;->B:Lh9/b7;

    const-class v0, Lg21/t;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg21/t;

    sget-object v1, Lh75/fl;->C:Lh75/fl;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lh75/fl;->M()Lg21/h;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_22

    const v0, 0x31a5fb1

    invoke-virtual {v10, v0}, Lh9/bf;->CD(I)V

    invoke-static {v10, v9, v11}, Lk67/gc;->B(Lh9/m;II)Lk2/f;

    move-result-object v0

    invoke-virtual {v10, v9}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_22
    const v0, 0x603200c2

    invoke-virtual {v10, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v10, v9}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    :goto_5
    invoke-virtual {v6, v0}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    move-object/from16 v1, p10

    filled-new-array {v1, v4, v5, v0}, [Lh9/cs;

    move-result-object v11

    new-instance v0, Ld47/bt;

    move-object/from16 v1, p4

    move-object/from16 v2, p8

    move-object/from16 v4, p9

    move-object v5, p0

    move-object v6, p1

    move-object v7, p3

    move-object/from16 v8, p5

    invoke-direct/range {v0 .. v9}, Ld47/bt;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, -0x45a627a5

    invoke-static {v1, v0, v10}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v1, 0x30

    invoke-static {v11, v0, v10, v1}, Lh9/j;->D([Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_6

    :cond_23
    invoke-virtual {v10}, Lh9/bf;->C4()V

    :goto_6
    invoke-virtual {v10}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_24

    new-instance v11, Ld47/bv;

    move/from16 p10, p11

    invoke-direct/range {v11 .. v22}, Ld47/bv;-><init>(Lp69/b;Lp69/j;Ll01/bd;Lj6/w;Lg56/b9;Li59/d;Ld38/dw;Lg29/d;Ld45/g;Ld48/x;I)V

    iput-object v11, v0, Lh9/ct;->F:Lp69/j;

    :cond_24
    return-void
.end method

.method public static final F(Ll08/j;Ld47/ct;Ld45/g;Ld48/x;Ld37/cf;Lp69/b;Lp69/j;Lp69/b;Lj6/w;Lh9/m;I)V
    .locals 38

    move-object/from16 v8, p9

    check-cast v8, Lh9/bf;

    const v0, -0x7d5f5d12

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p10, 0x6

    move/from16 v36, p10

    if-nez v0, :cond_2

    and-int/lit8 v0, p10, 0x8

    move-object/from16 v1, p0

    if-nez v0, :cond_0

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/4 v1, 0x2

    if-eqz v0, :cond_1

    const/4 v1, 0x4

    :cond_1
    or-int v36, v1, p10

    :cond_2
    and-int/lit8 v0, p10, 0x30

    if-nez v0, :cond_5

    and-int/lit8 v0, p10, 0x40

    move-object/from16 v1, p1

    if-nez v0, :cond_3

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_1

    :cond_3
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    const/16 v1, 0x10

    if-eqz v0, :cond_4

    const/16 v1, 0x20

    :cond_4
    or-int v36, v36, v1

    :cond_5
    move/from16 v3, p10

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_8

    and-int/lit16 v0, v3, 0x200

    move-object/from16 v1, p2

    if-nez v0, :cond_6

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_2

    :cond_6
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_2
    const/16 v1, 0x80

    if-eqz v0, :cond_7

    const/16 v1, 0x100

    :cond_7
    or-int v36, v36, v1

    :cond_8
    and-int/lit16 v0, v3, 0xc00

    move-object/from16 v6, p3

    if-nez v0, :cond_b

    and-int/lit16 v0, v3, 0x1000

    if-nez v0, :cond_9

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_3

    :cond_9
    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_3
    const/16 v1, 0x400

    if-eqz v0, :cond_a

    const/16 v1, 0x800

    :cond_a
    or-int v36, v36, v1

    :cond_b
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_e

    const v0, 0x8000

    and-int/2addr v0, v3

    move-object/from16 v1, p4

    if-nez v0, :cond_c

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_4

    :cond_c
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_4
    const/16 v1, 0x2000

    if-eqz v0, :cond_d

    const/16 v1, 0x4000

    :cond_d
    or-int v36, v36, v1

    :cond_e
    const/high16 v0, 0x30000

    and-int/2addr v0, v3

    if-nez v0, :cond_10

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_f

    const/high16 v1, 0x20000

    :cond_f
    or-int v36, v36, v1

    :cond_10
    const/high16 v0, 0x180000

    and-int/2addr v0, v3

    if-nez v0, :cond_12

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_11

    const/high16 v1, 0x100000

    :cond_11
    or-int v36, v36, v1

    :cond_12
    const/high16 v0, 0xc00000

    and-int/2addr v0, v3

    if-nez v0, :cond_14

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_13

    const/high16 v1, 0x800000

    :cond_13
    or-int v36, v36, v1

    :cond_14
    const/high16 v0, 0x6000000

    and-int/2addr v0, v3

    if-nez v0, :cond_16

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_15

    const/high16 v1, 0x4000000

    :cond_15
    or-int v36, v36, v1

    :cond_16
    const v0, 0x2492493

    and-int v0, v0, v36

    const/4 v1, 0x0

    const v2, 0x2492492

    if-eq v0, v2, :cond_17

    const/4 v1, 0x1

    :cond_17
    and-int/lit8 v0, v36, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_2d

    new-instance v32, Lg06/j;

    sget-object v0, Lg06/p;->CM:Lg06/p;

    move-object/from16 v2, v32

    const/16 v1, 0xe

    const/4 v13, 0x0

    invoke-direct {v2, v0, v13, v13, v1}, Lg06/j;-><init>(Lg06/p;Lp69/b;II)V

    const-class v0, Lg67/w;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Lg67/w;

    const-class v0, Lg56/b9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lg56/b9;

    const-class v0, Lg56/d;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v31

    check-cast v31, Lg56/d;

    const-class v0, Lg53/m;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lg53/m;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v14, v9, :cond_18

    invoke-static {v8}, Ld37/b5;->M(Lh9/bf;)Ljava/lang/Object;

    move-result-object v14

    :cond_18
    sget-object v0, Lg74/p;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg74/b1;

    const-class v0, Lh80/dp;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lh80/dp;

    if-eqz v2, :cond_1b

    const v0, 0x437f03bd

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    move-object/from16 v1, v33

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_19

    if-ne v10, v9, :cond_1a

    :cond_19
    new-instance v10, Ld2/c3;

    move-object v0, v10

    move-object v3, v12

    move-object v4, v14

    const/4 v5, 0x7

    invoke-direct/range {v0 .. v5}, Ld2/c3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1a
    check-cast v10, Lp69/g;

    invoke-static {v2, v14, v10, v8}, Lh9/j;->H(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_1b
    const v0, 0x438663f4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_5
    const-class v0, Lh80/b1;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lh80/b1;

    const-class v0, Ld47/n;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ld47/n;

    const-class v0, Lc68/cl;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lc68/cl;

    const-class v0, Ld38/g9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v27

    check-cast v27, Ld38/g9;

    const-class v0, Ld38/g0;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v28

    check-cast v28, Ld38/g0;

    const v0, 0x5d048356

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v7, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v7}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg16/b2;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_1c

    if-ne v3, v9, :cond_1d

    :cond_1c
    const-class v0, Lh80/p;

    invoke-virtual {v4, v0}, Lg16/b2;->H(Ljava/lang/Class;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1d
    check-cast v3, Ljava/util/List;

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    const v0, 0x5d0491f6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg16/b2;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_1e

    if-ne v7, v9, :cond_1f

    :cond_1e
    const-class v0, Lh80/bb;

    invoke-virtual {v4, v0}, Lg16/b2;->H(Ljava/lang/Class;)Ljava/util/List;

    move-result-object v7

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1f
    check-cast v7, Ljava/util/List;

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int v16, v4, v0

    move/from16 v10, v36

    and-int/lit16 v0, v10, 0x1c00

    const/16 v4, 0x800

    if-eq v0, v4, :cond_20

    and-int/lit16 v0, v10, 0x1000

    const/4 v10, 0x0

    if-eqz v0, :cond_21

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_21

    :cond_20
    const/4 v10, 0x1

    :cond_21
    or-int v4, v16, v10

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v4, :cond_22

    if-ne v10, v9, :cond_23

    :cond_22
    new-instance v10, Ld47/bc_;

    new-instance v16, Lb7/b5;

    const-string v20, ""

    const-string v21, "421e51032e25"

    move-object/from16 v18, p3

    const/16 v17, 0x1

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x11

    invoke-direct/range {v16 .. v23}, Lb7/b5;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    move-object/from16 v0, v16

    invoke-direct {v10, v12, v11, v0}, Ld47/bc_;-><init>(Lg53/m;Lg56/b9;Lb7/b5;)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_23
    check-cast v10, Ld47/bc_;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_24

    if-ne v4, v9, :cond_25

    :cond_24
    new-instance v4, Lc73/b;

    const/16 v0, 0xa

    invoke-direct {v4, v10, v13, v0}, Lc73/b;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_25
    check-cast v4, Lp69/j;

    invoke-static {v8, v10, v4}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    const v0, 0x5d04bde3

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const-class v0, Ld47/db;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Ld47/db;

    move-object/from16 v0, v29

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    move-object/from16 v4, v31

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    move-object/from16 v4, v24

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    move-object/from16 v4, v23

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_26

    if-ne v4, v9, :cond_27

    :cond_26
    new-instance v4, Ld47/l;

    new-instance v26, Lc09/bh;

    move-object/from16 v0, v26

    const/4 v6, 0x2

    invoke-direct {v0, v11, v15, v6}, Lc09/bh;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v16, v4

    move-object/from16 v17, v29

    move-object/from16 v18, v12

    move-object/from16 v19, v11

    move-object/from16 v20, v31

    move-object/from16 v21, v5

    move-object/from16 v22, v24

    move-object/from16 v24, v3

    move-object/from16 v25, v10

    invoke-direct/range {v16 .. v26}, Ld47/l;-><init>(Lg67/w;Lg53/m;Lg56/b9;Lg56/d;Ld47/n;Lc68/cl;Ld47/db;Ljava/util/List;Ld47/bc_;Lc09/bh;)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_27
    check-cast v4, Ld47/l;

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    iget-object v0, v15, Lh80/b1;->F:Lp93/cf;

    const/4 v3, 0x3

    invoke-static {v0, v8, v13, v3}, Lh9/j;->V(Lp93/cz;Lh9/m;II)Lh9/c6;

    move-result-object v18

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_28

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_28
    check-cast v0, Lp90/b8;

    sget-object v3, Lb00/b1;->B:Lh9/b7;

    invoke-virtual {v8, v3}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lz9/b4;

    invoke-interface {v3}, Lz9/b4;->getLifecycle()Lz9/x;

    move-result-object v30

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_29

    invoke-static {v13}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_29
    check-cast v3, Lh9/c6;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v9, :cond_2a

    new-instance v5, Ld37/bq;

    const/4 v6, 0x5

    invoke-direct {v5, v3, v6}, Ld37/bq;-><init>(Lh9/c6;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2a
    check-cast v5, Lp69/g;

    sget-object v6, Lp51/b2;->B:Lp51/b2;

    invoke-static {v6, v5, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    and-int/lit8 v6, v36, 0xe

    or-int/lit16 v5, v6, 0x180

    move-object/from16 v10, p0

    const/4 v1, 0x2

    invoke-static {v10, v13, v8, v5, v1}, Lg06/x;->C(Ll08/j;Ll54/g;Lh9/m;II)Lp69/g;

    move-result-object v10

    move-object/from16 v13, v32

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v16

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-nez v16, :cond_2b

    if-ne v5, v9, :cond_2c

    :cond_2b
    new-instance v5, Lb90/b;

    const/4 v1, 0x1

    invoke-direct {v5, v13, v1}, Lb90/b;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2c
    check-cast v5, Lp69/l;

    const/4 v1, 0x1

    invoke-static {v10, v5, v1}, Ll43/s;->G(Lp69/g;Lp69/l;I)Ll43/q;

    move-result-object v5

    new-instance v10, Ld47/bz;

    move-object/from16 v13, p8

    move-object/from16 v16, v31

    move-object/from16 v17, p2

    move-object/from16 v19, p1

    move-object/from16 v20, v12

    move-object/from16 v12, p5

    move-object/from16 v21, v15

    move-object/from16 v15, p0

    move-object/from16 v22, v14

    move-object v14, v11

    move-object/from16 v11, v29

    move-object/from16 v23, v4

    move-object/from16 v24, p3

    move-object/from16 v25, v33

    move-object/from16 v26, p7

    move-object/from16 v29, v0

    move-object/from16 v31, v7

    move-object/from16 v32, v3

    move-object/from16 v33, p6

    move-object/from16 v34, v2

    move-object/from16 v35, p4

    invoke-direct/range {v10 .. v35}, Ld47/bz;-><init>(Lg67/w;Lp69/b;Lj6/w;Lg56/b9;Ll08/j;Lg56/d;Ld45/g;Lh9/c6;Ld47/ct;Lg53/m;Lh80/b1;Ljava/lang/Object;Ld47/l;Ld48/x;Lh80/dp;Lp69/b;Ld38/g9;Ld38/g0;Lp90/b8;Lz9/x;Ljava/util/List;Lh9/c6;Lp69/j;Lg74/b1;Ld37/cf;)V

    const v0, 0x496303ec    # 929854.75f

    invoke-static {v0, v10, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    or-int/lit16 v9, v6, 0xc00

    shr-int/lit8 v0, v36, 0x15

    and-int/lit8 v0, v0, 0x70

    or-int/2addr v9, v0

    move-object v4, v15

    move-object v6, v5

    move-object v5, v13

    const/4 v10, 0x0

    invoke-static/range {v4 .. v10}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    goto :goto_6

    :cond_2d
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_6
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2e

    new-instance v37, Ld37/jh;

    move/from16 p9, p10

    invoke-direct/range {v37 .. v47}, Ld37/jh;-><init>(Ll08/j;Ld47/ct;Ld45/g;Ld48/x;Ld37/cf;Lp69/b;Lp69/j;Lp69/b;Lj6/w;I)V

    move-object/from16 v1, v37

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2e
    return-void
.end method

.method public static G(Ld45/g;Lcom/anthropic/claude/app/main/MainAppScreens;Lg56/b9;Lg67/w;Lh80/b1;Lg53/m;Ljava/lang/Object;Ld48/x;Ld47/l;Lp69/g;Lh75/jw;Ld47/ct;Ll08/j;Lg56/d;Ld38/g9;Lk64/n;Lh75/lp;Lg35/h;Ljava/lang/String;I)V
    .locals 17

    move-object/from16 v9, p1

    const/high16 v0, 0x20000

    and-int v0, p19, v0

    if-eqz v0, :cond_0

    const/16 p17, 0x0

    :cond_0
    const/high16 v0, 0x40000

    and-int v0, p19, v0

    if-eqz v0, :cond_1

    const/16 p18, 0x0

    :cond_1
    const/high16 v0, 0x80000

    and-int v0, p19, v0

    const/4 v7, 0x1

    if-eqz v0, :cond_2

    const/4 v7, 0x0

    :cond_2
    const/high16 v0, 0x100000

    and-int v0, p19, v0

    const/4 v10, 0x1

    if-eqz v0, :cond_3

    const/4 v10, 0x0

    :cond_3
    invoke-virtual/range {p0 .. p0}, Ld45/g;->B()V

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const/4 v11, 0x0

    new-array v0, v11, [Lg59/b2;

    const-string v1, "Log"

    const-string v2, "Closing account scope"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    check-cast v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v0, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    invoke-virtual/range {p2 .. p2}, Lg56/b9;->R()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {p3 .. p3}, Lg66/b5;->C()Lg66/b4;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, Lg56/b9;->W()Ljava/util/LinkedHashSet;

    move-result-object v3

    new-instance v4, Lc38/q;

    move-object/from16 v5, p4

    const/16 v6, 0x16

    invoke-direct {v4, v5, v6}, Lc38/q;-><init>(Ljava/lang/Object;B)V

    invoke-static {v0, v1, v2, v3, v4}, Lcom/anthropic/claude/app/main/h;->M(Ljava/lang/String;Ljava/lang/String;Lg66/b4;Ljava/util/LinkedHashSet;Lp69/g;)Ljava/lang/String;

    move-result-object v8

    new-instance v0, Lg53/n;

    iget-object v1, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    invoke-direct {v0, v1}, Lg53/n;-><init>(Ljava/lang/String;)V

    move-object/from16 v1, p5

    move-object/from16 v2, p6

    invoke-virtual {v1, v0, v2}, Lg53/m;->L(Lg53/n;Ljava/lang/Object;)Z

    move-result v16

    sget-object v3, Lk64/k;->CG:Lk64/k;

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x1a

    if-eqz v10, :cond_4

    move-object/from16 v0, p7

    invoke-static {v0, v8}, Lcom/anthropic/claude/app/main/h;->P(Ld48/x;Ljava/lang/String;)Lg35/h;

    move-result-object v0

    if-eqz v0, :cond_4

    iget v1, v0, Lg35/h;->B:I

    invoke-interface/range {p15 .. p15}, Lk64/n;->F()Lk64/n;

    move-result-object v0

    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    :cond_4
    move-object/from16 v10, p8

    if-nez v8, :cond_6

    iget-object v0, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    invoke-virtual/range {p8 .. p8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v7, :cond_5

    if-nez v16, :cond_6

    :cond_5
    invoke-virtual {v10, v0}, Ld47/l;->B(Ljava/lang/String;)V

    :cond_6
    if-eqz v7, :cond_7

    sget-object v0, Lg53/d;->CF:Lg53/d;

    goto :goto_0

    :cond_7
    sget-object v0, Lg53/d;->CG:Lg53/d;

    :goto_0
    move-object/from16 v1, p9

    invoke-interface {v1, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v7, 0x0

    if-eqz v8, :cond_9

    iget-object v0, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->G:Ljava/lang/String;

    move-object/from16 v1, p3

    invoke-virtual {v1, v0}, Lg66/b5;->D(Ljava/lang/String;)Lg66/b4;

    move-result-object v7

    if-eqz v7, :cond_8

    iget-object v0, v7, Lg66/b4;->C:Ljava/lang/Object;

    check-cast v0, Lk32/c;

    iget-object v0, v0, Lk32/c;->B:Ljava/lang/String;

    invoke-static {v0, v8}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    :cond_8
    const/4 v7, 0x0

    :cond_9
    move-object/from16 v12, p12

    move-object/from16 v14, p13

    move-object/from16 v15, p14

    const/4 v1, 0x1

    const/16 v13, 0x8

    if-eqz v8, :cond_a

    if-eqz v7, :cond_a

    invoke-virtual/range {p10 .. p10}, Lh75/jw;->C()V

    move-object/from16 v0, p11

    invoke-static {v0, v8}, Ld47/ct;->C(Ld47/ct;Ljava/lang/String;)V

    invoke-static {v14, v8, v15}, Lcom/anthropic/claude/app/main/h;->N(Lg56/d;Ljava/lang/String;Ld38/g9;)Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    move-result-object v0

    invoke-virtual {v0, v7}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C(Lg66/b4;)V

    new-array v1, v1, [Lcom/anthropic/claude/app/main/MainAppScreens;

    aput-object v0, v1, v11

    new-instance v0, Lc08/g;

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v1, Ld47/c;

    invoke-direct {v1, v13}, Ld47/c;-><init>(B)V

    invoke-virtual {v12, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void

    :cond_a
    move-object/from16 v7, p16

    if-eqz v8, :cond_b

    invoke-static {v14, v8, v15}, Lcom/anthropic/claude/app/main/h;->H(Lg56/d;Ljava/lang/String;Ld38/g9;)Ljava/lang/String;

    move-result-object p15

    new-instance v0, Ld47/g;

    iget-object v1, v9, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    move-object/from16 v2, p15

    invoke-direct {v0, v1, v7, v2, v11}, Ld47/g;-><init>(Ljava/lang/String;Lh75/lp;Ljava/lang/String;I)V

    invoke-virtual {v10, v8, v0}, Ld47/l;->C(Ljava/lang/String;Ld47/k;)Lg66/b4;

    sget-object p16, Lg67/k;->CJ:Lg67/k;

    move-object/from16 p9, p0

    move-object/from16 p13, p3

    move-object/from16 p14, v8

    const/16 p17, 0x0

    invoke-static/range {p9 .. p17}, Lcom/anthropic/claude/app/main/r;->K(Ld45/g;Lh75/jw;Ld47/ct;Ll08/j;Lg67/w;Ljava/lang/String;Ljava/lang/String;Lg67/k;Z)V

    return-void

    :cond_b
    invoke-virtual/range {p10 .. p10}, Lh75/jw;->C()V

    new-instance v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;

    move-object/from16 v8, p18

    const/4 v9, 0x2

    invoke-direct {v0, v7, v8, v9}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;-><init>(Lh75/lp;Ljava/lang/String;I)V

    new-array v1, v1, [Lcom/anthropic/claude/app/main/MainAppScreens;

    aput-object v0, v1, v11

    new-instance v0, Lc08/g;

    invoke-direct {v0, v1, v13}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v1, Ld47/c;

    const/16 v7, 0x9

    invoke-direct {v1, v7}, Ld47/c;-><init>(B)V

    invoke-virtual {v12, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    if-eqz p17, :cond_c

    move-object/from16 v0, p17

    iget v1, v0, Lg35/h;->B:I

    invoke-interface/range {p15 .. p15}, Lk64/n;->F()Lk64/n;

    move-result-object v0

    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    :cond_c
    return-void
.end method

.method public static final H(Lg67/l;Ld47/ct;Lh75/jw;Ll08/j;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 4

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const/4 v3, 0x0

    new-array v0, v3, [Lg59/b2;

    const-string v1, "Log"

    const-string v2, "Requesting add-account flow"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    iget-object p0, p0, Lg67/l;->C:Lp92/k;

    invoke-virtual {p0}, Lp92/k;->L()Ljava/lang/Object;

    invoke-virtual {p1, v3}, Ld47/ct;->D(Ld47/cv;)V

    sget-object v0, Lcom/anthropic/claude/login/f;->B:Lh9/b7;

    sget-object v0, Lh75/gt;->JX:Lp92/k;

    invoke-virtual {v0}, Lp92/k;->L()Ljava/lang/Object;

    sget-object v0, Lh75/jm;->JX:Lp92/k;

    invoke-virtual {v0}, Lp92/k;->L()Ljava/lang/Object;

    invoke-virtual {p2}, Lh75/jw;->C()V

    new-instance v0, Lcom/anthropic/claude/app/main/MainAppScreens$AddAccount;

    invoke-direct {v0, p4, p5, p6}, Lcom/anthropic/claude/app/main/MainAppScreens$AddAccount;-><init>(ZLjava/lang/String;Ljava/lang/String;)V

    new-instance v1, Ld2/fs;

    const/4 v2, 0x4

    invoke-direct {v1, v0, v2}, Ld2/fs;-><init>(Ljava/lang/Object;B)V

    new-instance v0, Ld47/c;

    const/16 v2, 0xa

    invoke-direct {v0, v2}, Ld47/c;-><init>(B)V

    invoke-virtual {p3, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void
.end method

.method public static synthetic J(Lg67/l;Ld47/ct;Lh75/jw;Ll08/j;ZLjava/lang/String;I)V
    .locals 1

    and-int/lit8 v0, p6, 0x20

    if-eqz v0, :cond_0

    const/4 p5, 0x0

    :cond_0
    const/4 p6, 0x0

    invoke-static/range {p0 .. p6}, Lcom/anthropic/claude/app/main/r;->H(Lg67/l;Ld47/ct;Lh75/jw;Ll08/j;ZLjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static final K(Ld45/g;Lh75/jw;Ld47/ct;Ll08/j;Lg67/w;Ljava/lang/String;Ljava/lang/String;Lg67/k;Z)V
    .locals 4

    invoke-virtual {p0}, Ld45/g;->B()V

    invoke-virtual {p1}, Lh75/jw;->C()V

    invoke-static {p2, p5}, Ld47/ct;->C(Ld47/ct;Ljava/lang/String;)V

    new-instance v3, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    sget-object v0, Lg67/k;->CG:Lg67/k;

    const/4 v1, 0x0

    if-ne p7, v0, :cond_0

    if-nez p8, :cond_0

    new-instance v1, Lc65/b;

    invoke-direct {v1}, Lc65/b;-><init>()V

    :cond_0
    sget-object v0, Lc67/p;->CP:Lc67/p;

    const/4 v2, 0x0

    invoke-direct {v3, p5, p6, v0, v2}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;-><init>(Ljava/lang/String;Ljava/lang/String;Lc67/p;I)V

    iput-object v1, v3, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->CF:Lc65/b;

    invoke-virtual {p4}, Lg66/b5;->C()Lg66/b4;

    move-result-object p4

    invoke-virtual {v3, p4}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C(Lg66/b4;)V

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/app/main/MainAppScreens;

    aput-object v3, v0, v2

    new-instance v1, Lc08/g;

    const/16 v2, 0x9

    invoke-direct {v1, v0, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Ld47/c;

    const/16 v2, 0xb

    invoke-direct {v0, v2}, Ld47/c;-><init>(B)V

    invoke-virtual {p3, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void
.end method

.method public static final L(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens;Ld45/g;Lg56/d;Ld38/g9;Ld47/ct;Lp90/b8;Lz9/x;Ld59/h;Lk64/n;Lg56/b9;Ld47/d8;Z)V
    .locals 7

    move-object v5, p2

    invoke-static {p0}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p5}, Ld47/ct;->B()Ljava/util/ArrayList;

    move-result-object v0

    check-cast p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;

    iget-object v1, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->D:Ljava/lang/String;

    invoke-virtual/range {p10 .. p10}, Lg56/b9;->R()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lb72/h;

    move-object/from16 v6, p11

    const/16 v4, 0x15

    invoke-direct {v3, v6, v4}, Lb72/h;-><init>(Ljava/lang/Object;B)V

    invoke-static {v0, v1, v2, v3}, Li13/t;->B2(Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Lb72/h;)Ld47/d7;

    move-result-object v3

    const/4 v6, 0x0

    const/4 p2, 0x1

    if-nez v3, :cond_1

    if-nez p12, :cond_0

    new-instance v3, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;

    iget-object v0, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->B:Lh75/lp;

    iget v1, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->C:I

    add-int/2addr v1, p2

    iget-object v2, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;->D:Ljava/lang/String;

    invoke-direct {v3, v0, v1, v2}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;-><init>(Lh75/lp;ILjava/lang/String;)V

    new-array v0, p2, [Lcom/anthropic/claude/app/main/MainAppScreens;

    aput-object v3, v0, v6

    new-instance v1, Lc08/g;

    const/16 v2, 0xa

    invoke-direct {v1, v0, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Ld47/c;

    invoke-direct {v0, v4}, Ld47/c;-><init>(B)V

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    :cond_0
    return-void

    :cond_1
    iget-object v4, v3, Ld47/d7;->JX:Ljava/lang/String;

    invoke-virtual {v5}, Ld45/g;->B()V

    check-cast p3, Lg56/bb;

    invoke-virtual {p3, v4}, Lg56/bb;->B(Ljava/lang/String;)Lg56/c;

    move-result-object p10

    invoke-static {p3, v4, p4}, Lcom/anthropic/claude/app/main/h;->H(Lg56/d;Ljava/lang/String;Ld38/g9;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    iget-object v0, v3, Ld47/d7;->JZ:Ljava/lang/String;

    :cond_2
    invoke-static {p5, v4}, Ld47/ct;->C(Ld47/ct;Ljava/lang/String;)V

    new-instance v5, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v1, v3, Ld47/d7;->K0:Lc67/p;

    invoke-direct {v5, v4, v0, v1, v6}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;-><init>(Ljava/lang/String;Ljava/lang/String;Lc67/p;I)V

    new-array v0, p2, [Lcom/anthropic/claude/app/main/MainAppScreens;

    aput-object v5, v0, v6

    new-instance v1, Lc08/g;

    const/16 v2, 0xb

    invoke-direct {v1, v0, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Ld47/c;

    const/16 v2, 0x16

    invoke-direct {v0, v2}, Ld47/c;-><init>(B)V

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    if-eqz p12, :cond_3

    invoke-virtual/range {p10 .. p10}, Lg56/c;->B()Ljava/lang/String;

    move-result-object v3

    new-instance v1, Lb00/b;

    const/16 v0, 0x1b

    invoke-direct {v1, p0, v5, v0}, Lb00/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v0, Ld47/cf;

    move-object v2, p7

    move-object/from16 v4, p9

    move-object v5, p8

    invoke-direct/range {v0 .. v6}, Ld47/cf;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v1, 0x3

    invoke-static {p6, v6, v6, v0, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_3
    if-eqz p12, :cond_4

    new-instance v3, Lp51/k;

    const-string v0, "sign_in_dropped"

    const-string v1, "A signed-out window did not send a sign-in attempt and opened the account that another window of the app shows instead."

    invoke-direct {v3, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    new-instance v3, Lp51/k;

    const-string v0, "login_scope_closed_elsewhere"

    const-string v1, "A signed-out window opened the account that another window of the app shows, after another sign-in screen closed the login scope that this window was using."

    invoke-direct {v3, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_0
    iget-object v4, v3, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v0, v3, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v1, " Expected when a person uses two windows; nothing to fix."

    invoke-static {v0, v1}, Le8/l;->B8(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    const-string v0, "signed_out_window"

    const-string v1, "opened_shown_account"

    filled-new-array {v0, v1, v4}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Lg59/z;->CF:Lg59/z;

    const/4 v2, 0x2

    invoke-static {v3, v1, v0, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    return-void
.end method

.method public static final M(Ld45/g;Ld47/ct;Lg56/d;Ld38/g9;Ld47/d0;Lh80/b1;Ld38/g0;Ld47/l;Lg53/m;Lp90/b8;Ll08/j;Ljava/lang/String;Ljava/lang/String;Lc67/p;)V
    .locals 4

    move-object v0, p0

    move-object p0, p4

    invoke-virtual {v0}, Ld45/g;->B()V

    new-instance v3, Ld47/cw;

    iget-object v0, p1, Ld47/ct;->B:Ld47/cx;

    iget-object v1, v0, Ld47/cx;->B:Ld2/br;

    new-instance v2, Lk32/c;

    invoke-direct {v2, p11}, Lk32/c;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ld2/br;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg33/n;

    invoke-virtual {v0, p11}, Ld47/cx;->B(Ljava/lang/String;)I

    move-result v0

    const/4 p4, 0x1

    invoke-direct {v3, p11, v1, v0, p4}, Ld47/cw;-><init>(Ljava/lang/String;Lg33/n;IZ)V

    iput-object v3, p1, Ld47/ct;->D:Ld47/cw;

    check-cast p2, Lg56/bb;

    invoke-virtual {p2, p11}, Lg56/bb;->B(Ljava/lang/String;)Lg56/c;

    move-result-object v3

    if-nez p12, :cond_0

    invoke-virtual {p3, p11}, Ld38/g9;->B(Ljava/lang/String;)V

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object p6, p6, Ld38/g0;->B:Lg21/t;

    sget-object v0, Ld38/t;->C:Ld38/t;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld38/t;->K()Lg21/h;

    move-result-object v0

    invoke-static {p6, v0}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result p2

    new-instance v0, Ld37/hz;

    invoke-direct {v0, p8, p11, p4}, Ld37/hz;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v1, p12

    move-object v2, p0

    move-object p0, p5

    move-object p1, p3

    move-object p3, v0

    move-object v0, p11

    invoke-static/range {v0 .. v7}, Li45/c;->Z(Ljava/lang/String;Ljava/lang/String;Ld47/d0;Lg56/c;Lh80/b1;Ld38/g9;ZLd37/hz;)Ld47/d5;

    move-result-object v0

    :goto_0
    new-instance v1, Ld47/j;

    invoke-direct {v1, v0}, Ld47/j;-><init>(Ld47/d5;)V

    invoke-virtual {p7, p11, v1}, Ld47/l;->C(Ljava/lang/String;Ld47/k;)Lg66/b4;

    move-result-object p7

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-static {v0}, Li45/c;->N(Ld47/d5;)Ljava/lang/String;

    move-result-object v3

    :cond_1
    const/16 p0, 0x17

    const/4 p1, 0x0

    if-eqz v3, :cond_2

    invoke-virtual {p8, p11}, Lg53/m;->R(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p5, p11}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object p5

    iget-boolean v0, p5, Lh80/b0;->C:Z

    if-nez v0, :cond_2

    new-instance v0, Lg53/n;

    invoke-direct {v0, p11}, Lg53/n;-><init>(Ljava/lang/String;)V

    invoke-virtual {p8, v0}, Lg53/m;->K(Lg53/n;)Lg16/b4;

    move-result-object p8

    const-class v0, Ld45/r;

    invoke-virtual {p8, v0, p1}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld45/r;

    const-class v1, Lg12/j;

    invoke-virtual {p8, v1, p1}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg12/j;

    invoke-interface {v1}, Lg12/j;->B()Lp90/b4;

    move-result-object v1

    invoke-virtual {v0, v3, v1, p1, p4}, Ld45/r;->B(Ljava/lang/String;Lp90/b4;ZZ)Ld45/q;

    move-result-object v0

    invoke-interface {p9}, Lp90/b8;->CG()Lp58/k;

    move-result-object p9

    invoke-static {p9}, Lp90/b9;->B5(Lp58/k;)Lp90/c7;

    move-result-object v1

    new-instance v2, Lb63/b;

    invoke-direct {v2, v0, p0}, Lb63/b;-><init>(Ljava/lang/Object;B)V

    invoke-interface {v1, v2}, Lp90/c7;->BM(Lp69/g;)Lp90/bp;

    :cond_2
    new-instance v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    move-object/from16 v1, p13

    invoke-direct {v0, p11, v3, v1, p1}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;-><init>(Ljava/lang/String;Ljava/lang/String;Lc67/p;I)V

    invoke-virtual {v0, p7}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C(Lg66/b4;)V

    new-array v1, p4, [Lcom/anthropic/claude/app/main/MainAppScreens;

    aput-object v0, v1, p1

    new-instance v0, Lc08/g;

    const/16 v2, 0xc

    invoke-direct {v0, v1, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v1, Ld47/c;

    invoke-direct {v1, p0}, Ld47/c;-><init>(B)V

    invoke-virtual {p10, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void
.end method

.method public static final N(Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;)Z
    .locals 2

    if-eq p0, p1, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->F:I

    iget v1, p1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->F:I

    if-gt v0, v1, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public static final P(Ld48/x;Lh9/bf;)Z
    .locals 11

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Ld48/x;->K()Ld44/g2;

    move-result-object p0

    iget-object v0, p0, Ld44/g2;->S:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v4

    const v0, -0xc4b5ab8

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    invoke-static {p1}, Lg74/q;->D(Lh9/m;)Lg74/b0;

    move-result-object v3

    const/4 v7, 0x0

    const/4 v9, 0x0

    if-nez v3, :cond_0

    invoke-virtual {p1, v7}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p0

    if-nez v0, :cond_1

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne p0, v0, :cond_2

    :cond_1
    new-instance p0, Ld44/fp;

    iget v0, v3, Lg74/b0;->B:I

    iget-object v1, v3, Lg74/b0;->C:Lg74/n;

    invoke-direct {p0, v0, v1}, Ld44/fp;-><init>(ILg74/n;)V

    invoke-virtual {p1, p0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast p0, Ld44/fp;

    invoke-static {p1}, Ld54/tl;->B(Lh9/m;)Ljava/util/List;

    move-result-object v5

    invoke-static {v3, p0, p1}, Lb0/c;->BD(Lg74/b0;Ld44/fp;Lh9/m;)Ld44/bb;

    move-result-object v0

    if-nez v0, :cond_5

    invoke-virtual {v3}, Lg74/b0;->B()Z

    move-result v0

    if-eqz v0, :cond_6

    if-eqz v5, :cond_3

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6

    :cond_3
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh53/g;

    iget-object v1, p0, Ld44/fp;->D:Lg74/b0;

    invoke-interface {v0, v1}, Lh53/g;->F(Lg74/b0;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_5
    const/4 v7, 0x1

    :cond_6
    invoke-virtual {p1, v9}, Lh9/bf;->Z(Z)V

    :goto_0
    const-class v0, Lg48/k;

    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg48/k;

    iget-wide v5, v0, Lg48/k;->B:J

    new-array v3, v9, [Ljava/lang/Object;

    invoke-virtual {p1, v5, v6}, Lh9/bf;->K(J)Z

    move-result v0

    invoke-virtual {p1, v4}, Lh9/bf;->J(I)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld47/bp;

    invoke-direct {v1, v5, v6, v4}, Ld47/bp;-><init>(JI)V

    invoke-static {p1, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v3, v0, p1, v9}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [J

    if-eqz v7, :cond_8

    int-to-long v3, v4

    aget-wide v1, v0, v9

    const/4 v10, 0x1

    aget-wide v7, v0, v10

    cmp-long v0, v1, v5

    if-eqz v0, :cond_7

    const-wide/16 v7, 0x0

    :cond_7
    cmp-long v0, v3, v7

    if-lez v0, :cond_8

    return v10

    :cond_8
    return v9
.end method

.method public static final Q(Ld59/h;Lh9/m;)Lp69/b;
    .locals 3

    invoke-virtual {p0}, Ld59/h;->F()Z

    move-result v0

    move-object v1, p1

    check-cast v1, Lh9/bf;

    invoke-virtual {v1, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    check-cast p1, Lh9/bf;

    invoke-virtual {p1, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_0

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v2, v0, :cond_1

    :cond_0
    new-instance v2, Ld44/dm;

    const/4 v0, 0x3

    invoke-direct {v2, p0, v0}, Ld44/dm;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {p1, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v2, Lp69/b;

    return-object v2
.end method

.method public static final R(Lg16/b2;)Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;
    .locals 13

    const-class v0, Lg56/b9;

    const/4 v12, 0x0

    invoke-virtual {p0, v0, v12}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lg56/b9;

    const-class v0, Lg67/w;

    invoke-virtual {p0, v0, v12}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg67/w;

    invoke-static {}, Lj4/k;->B()Lj4/l;

    move-result-object v4

    const/4 v7, 0x0

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Lj4/l;->G()Lp69/g;

    move-result-object v7

    :cond_0
    invoke-static {v4}, Lj4/k;->C(Lj4/l;)Lj4/l;

    move-result-object v8

    :try_start_0
    invoke-virtual {v5}, Lg66/b5;->C()Lg66/b4;

    move-result-object v3

    invoke-virtual {v5}, Lg66/b5;->B()Lg66/b4;

    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    invoke-static {v4, v8, v7}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    if-nez v3, :cond_1

    iget-object v3, v5, Lg67/w;->G:Lg66/b4;

    :cond_1
    if-eqz v3, :cond_2

    const-class v0, Lh80/b1;

    invoke-virtual {p0, v0, v12}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh80/b1;

    iget-object v1, v3, Lg66/b4;->C:Ljava/lang/Object;

    check-cast v1, Lk32/c;

    iget-object v1, v1, Lk32/c;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object v0

    iget-boolean v0, v0, Lh80/b0;->C:Z

    move-object v7, v3

    if-eqz v0, :cond_3

    :cond_2
    const/4 v7, 0x0

    :cond_3
    invoke-static {}, Lj4/k;->B()Lj4/l;

    move-result-object v4

    const/4 v8, 0x0

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Lj4/l;->G()Lp69/g;

    move-result-object v8

    :cond_4
    invoke-static {v4}, Lj4/k;->C(Lj4/l;)Lj4/l;

    move-result-object v9

    const/4 v11, 0x0

    if-eqz v7, :cond_6

    :try_start_1
    iget-object v0, v7, Lg66/b4;->C:Ljava/lang/Object;

    check-cast v0, Lk32/c;

    iget-object v0, v0, Lk32/c;->B:Ljava/lang/String;

    new-instance v5, Lk32/c;

    invoke-direct {v5, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    iget-object v0, v5, Lk32/c;->B:Ljava/lang/String;

    invoke-virtual {v6}, Lg56/b9;->W()Ljava/util/LinkedHashSet;

    move-result-object v1

    new-instance v2, Lk32/c;

    invoke-direct {v2, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    const/4 v5, 0x0

    :cond_5
    if-eqz v5, :cond_6

    iget-object v11, v5, Lk32/c;->B:Ljava/lang/String;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_6
    :goto_0
    const/4 v5, 0x0

    if-eqz v11, :cond_7

    new-instance v5, Lk32/c;

    invoke-direct {v5, v11}, Lk32/c;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :goto_1
    invoke-static {v4, v9, v8}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    throw v0

    :cond_7
    :goto_2
    invoke-static {v4, v9, v8}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    const/4 v4, 0x0

    if-eqz v5, :cond_8

    iget-object v4, v5, Lk32/c;->B:Ljava/lang/String;

    :cond_8
    if-nez v4, :cond_9

    invoke-virtual {v6}, Lg56/b9;->R()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_9

    return-object v12

    :cond_9
    const-class v0, Lg56/d;

    invoke-virtual {p0, v0, v12}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/d;

    const-class v1, Ld38/g9;

    invoke-virtual {p0, v1, v12}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld38/g9;

    invoke-static {v0, v4, v1}, Lcom/anthropic/claude/app/main/h;->N(Lg56/d;Ljava/lang/String;Ld38/g9;)Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    move-result-object v0

    if-eqz v3, :cond_a

    move-object v10, v7

    :cond_a
    invoke-virtual {v0, v10}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C(Lg66/b4;)V

    return-object v0

    :catchall_1
    move-exception v0

    invoke-static {v4, v8, v7}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    throw v0
.end method
