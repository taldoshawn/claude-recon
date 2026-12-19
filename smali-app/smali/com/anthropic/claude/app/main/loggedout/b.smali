.class public abstract Lcom/anthropic/claude/app/main/loggedout/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lh75/fj;Lp69/b;Lp69/b;Lp69/k;Lp69/j;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lh75/lp;Lp69/j;Lp69/g;Lh9/m;II)V
    .locals 8

    move-object v0, p1

    move-object p1, p4

    move-object p4, p7

    move-object p7, p3

    move-object p3, p6

    move-object p6, v0

    move-object v0, p5

    move-object/from16 p5, p12

    move-object/from16 p12, v0

    check-cast p5, Lh9/bf;

    const v0, -0x7e30e4b2

    invoke-virtual {p5, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v1, p13, 0x6

    move/from16 v0, p13

    if-nez v1, :cond_1

    invoke-virtual {p5, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, v0, p13

    :cond_1
    and-int/lit8 v1, p13, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p5, p6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    const/16 v2, 0x10

    if-eqz v1, :cond_2

    const/16 v2, 0x20

    :cond_2
    or-int/2addr v0, v2

    :cond_3
    move/from16 v3, p13

    and-int/lit16 v1, v3, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p5, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    const/16 v2, 0x80

    if-eqz v1, :cond_4

    const/16 v2, 0x100

    :cond_4
    or-int/2addr v0, v2

    :cond_5
    and-int/lit16 v1, v3, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {p5, p7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    const/16 v2, 0x400

    if-eqz v1, :cond_6

    const/16 v2, 0x800

    :cond_6
    or-int/2addr v0, v2

    :cond_7
    and-int/lit16 v1, v3, 0x6000

    if-nez v1, :cond_9

    invoke-virtual {p5, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    const/16 v2, 0x2000

    if-eqz v1, :cond_8

    const/16 v2, 0x4000

    :cond_8
    or-int/2addr v0, v2

    :cond_9
    const/high16 v1, 0x30000

    and-int/2addr v1, v3

    if-nez v1, :cond_b

    move-object/from16 v1, p12

    invoke-virtual {p5, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    const/high16 v2, 0x10000

    if-eqz v1, :cond_a

    const/high16 v2, 0x20000

    :cond_a
    or-int/2addr v0, v2

    :cond_b
    const/high16 v1, 0x180000

    and-int/2addr v1, v3

    if-nez v1, :cond_d

    invoke-virtual {p5, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    const/high16 v2, 0x80000

    if-eqz v1, :cond_c

    const/high16 v2, 0x100000

    :cond_c
    or-int/2addr v0, v2

    :cond_d
    const/high16 v1, 0xc00000

    and-int/2addr v1, v3

    if-nez v1, :cond_f

    invoke-virtual {p5, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    const/high16 v2, 0x400000

    if-eqz v1, :cond_e

    const/high16 v2, 0x800000

    :cond_e
    or-int/2addr v0, v2

    :cond_f
    const/high16 v1, 0x6000000

    and-int/2addr v1, v3

    if-nez v1, :cond_11

    move-object/from16 v1, p8

    invoke-virtual {p5, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    const/high16 v2, 0x2000000

    if-eqz v1, :cond_10

    const/high16 v2, 0x4000000

    :cond_10
    or-int/2addr v0, v2

    :cond_11
    const/high16 v1, 0x30000000

    and-int/2addr v1, v3

    if-nez v1, :cond_14

    const/4 v1, -0x1

    if-eqz p9, :cond_12

    invoke-virtual/range {p9 .. p9}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    :cond_12
    invoke-virtual {p5, v1}, Lh9/bf;->J(I)Z

    move-result v1

    const/high16 v2, 0x10000000

    if-eqz v1, :cond_13

    const/high16 v2, 0x20000000

    :cond_13
    or-int/2addr v0, v2

    :cond_14
    and-int/lit8 v1, p14, 0x6

    move/from16 v3, p14

    if-nez v1, :cond_16

    move-object/from16 v1, p10

    invoke-virtual {p5, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x2

    if-eqz v1, :cond_15

    const/4 v3, 0x4

    :cond_15
    or-int v3, p14, v3

    :cond_16
    and-int/lit8 v1, p14, 0x30

    if-nez v1, :cond_18

    move-object/from16 v1, p11

    invoke-virtual {p5, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    const/16 v2, 0x10

    if-eqz v1, :cond_17

    const/16 v2, 0x20

    :cond_17
    or-int/2addr v3, v2

    :cond_18
    const v1, 0x12492493

    and-int/2addr v1, v0

    const v2, 0x12492492

    if-ne v1, v2, :cond_19

    and-int/lit8 v1, v3, 0x13

    const/4 v2, 0x0

    const/16 v3, 0x12

    if-eq v1, v3, :cond_1a

    :cond_19
    const/4 v2, 0x1

    :cond_1a
    and-int/lit8 v1, v0, 0x1

    invoke-virtual {p5, v2, v1}, Lh9/bf;->C1(ZI)Z

    move-result v1

    if-eqz v1, :cond_1c

    invoke-virtual {p5}, Lh9/bf;->C6()V

    and-int/lit8 v1, p13, 0x1

    if-eqz v1, :cond_1b

    invoke-virtual {p5}, Lh9/bf;->BC()Z

    move-result v1

    if-nez v1, :cond_1b

    invoke-virtual {p5}, Lh9/bf;->C4()V

    :cond_1b
    invoke-virtual {p5}, Lh9/bf;->B0()V

    new-instance v1, Ld49/b;

    move-object/from16 v2, p9

    move-object v3, p6

    move-object/from16 v4, p10

    move-object/from16 v5, p11

    move-object/from16 v6, p8

    move-object v7, p7

    invoke-direct/range {v1 .. v12}, Ld49/b;-><init>(Lh75/lp;Lp69/b;Lp69/j;Lp69/g;Lp69/j;Lp69/k;Lh75/fj;Lp69/j;Lp69/b;Lp69/b;Lp69/b;)V

    const v2, -0x10e82055

    invoke-static {v2, v1, p5}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v3

    shr-int/lit8 v0, v0, 0xc

    and-int/lit8 v0, v0, 0x70

    or-int/lit16 v5, v0, 0xc06

    sget-object v0, Lh75/kb;->CH:Lh75/kb;

    move-object/from16 v1, p12

    move-object v4, p5

    const/4 v2, 0x0

    const/4 v6, 0x4

    invoke-static/range {v0 .. v6}, Lh75/bm;->P(Lh75/kb;Lp69/b;Lg53/m;Li9/d;Lh9/m;II)V

    goto :goto_1

    :cond_1c
    invoke-virtual {p5}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1d

    new-instance v7, Ld49/c;

    move-object/from16 p5, p12

    move/from16 p12, p13

    move/from16 p13, p14

    move-object v1, p1

    move-object p1, p6

    move-object p6, p3

    move-object p3, p7

    move-object p7, p4

    move-object p4, v1

    invoke-direct/range {v7 .. v21}, Ld49/c;-><init>(Lh75/fj;Lp69/b;Lp69/b;Lp69/k;Lp69/j;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lh75/lp;Lp69/j;Lp69/g;II)V

    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    :cond_1d
    return-void
.end method
