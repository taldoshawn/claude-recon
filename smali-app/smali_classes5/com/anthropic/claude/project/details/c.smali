.class public abstract Lcom/anthropic/claude/project/details/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lh0/mn;->B:Le4/d3;

    sget v0, Lh0/mn;->D:F

    sput v0, Lcom/anthropic/claude/project/details/c;->B:F

    return-void
.end method

.method public static final B(Li75/c1;Lp69/b;Lj6/w;Lh9/m;I)V
    .locals 4

    check-cast p3, Lh9/bf;

    const v0, 0x27e8047c

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p3, p0, p4, p4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p1, p4, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    const/4 v1, 0x0

    invoke-static {p3, p2, p4, v1, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {p3, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p3}, Ll01/m;->K(Lh9/m;)Z

    move-result v0

    if-eqz v0, :cond_0

    const v0, -0xedc3e22

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x1

    :goto_0
    invoke-virtual {p3, v1}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_0
    const v0, -0x320717bc

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lg92/h;->D:Lh9/b7;

    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    goto :goto_0

    :goto_1
    if-nez v0, :cond_1

    iget-object v0, p0, Li75/c1;->KL:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lk43/b;->B:Lh9/b7;

    iget-object v1, p0, Li75/c1;->KN:Lp92/k;

    invoke-virtual {v0, v1}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    new-instance v1, Li54/d6;

    const/4 v2, 0x6

    invoke-direct {v1, p0, p2, p1, v2}, Li54/d6;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v2, 0x3996f7bc

    invoke-static {v2, v1, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x30

    invoke-static {v0, v1, p3, v2}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_2

    :cond_1
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v3, Li75/c8;

    move p3, p4

    const/4 p4, 0x0

    invoke-direct/range {v3 .. v8}, Li75/c8;-><init>(Li75/c1;Lp69/b;Lj6/w;IB)V

    iput-object v3, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_2
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v3, Li75/c8;

    move p3, p4

    const/4 p4, 0x1

    invoke-direct/range {v3 .. v8}, Li75/c8;-><init>(Li75/c1;Lp69/b;Lj6/w;IB)V

    iput-object v3, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method

.method public static final C(ZLi9/d;Lh9/m;I)V
    .locals 5

    check-cast p2, Lh9/bf;

    const v0, -0x7799425

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->G(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {p2, p1, p3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    invoke-static {p2, v4}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v3, Lj6/s;->CF:Lj6/s;

    const/4 v2, 0x0

    if-eqz p0, :cond_0

    const v0, -0xf650cc1

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    invoke-static {v3, v2}, Lk0/l;->C(Lj6/w;F)Lj6/w;

    move-result-object v0

    new-instance v1, Li74/b6;

    const/4 v3, 0x7

    invoke-direct {v1, v3}, Li74/b6;-><init>(B)V

    invoke-static {p2, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    invoke-static {v0, v1}, Ln1/x;->B(Lj6/w;Lp69/g;)Lj6/w;

    move-result-object v0

    new-instance v1, Li74/b6;

    const/16 v3, 0xa

    invoke-direct {v1, v3}, Li74/b6;-><init>(B)V

    invoke-static {p2, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    invoke-static {v0, v1}, Lk1/d;->F(Lj6/w;Lp69/g;)Lj6/w;

    move-result-object v3

    :goto_0
    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_0
    const v0, -0xf65079d

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    sget-object v0, Lj6/c;->CF:Lj6/m;

    invoke-static {v0, v2}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v0

    invoke-static {p2, v3, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    shr-int/lit8 v0, v4, 0x3

    and-int/lit8 v0, v0, 0xe

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1}, Ld98/fq;->W(ILi9/d;Lh9/bf;Z)V

    goto :goto_2

    :cond_1
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Ld54/fz;

    const/16 v2, 0xe

    invoke-direct {v1, p0, p1, p3, v2}, Ld54/fz;-><init>(ZLi9/d;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final D(Li75/cg;Lk41/c;ZLp69/j;Lp69/j;Lp69/g;Lp69/j;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lj6/w;ZZLk47/df;Le50/br;Li75/ct;Li75/c1;Lc68/b1;Lh9/m;II)V
    .locals 55

    move-object/from16 v8, p20

    check-cast v8, Lh9/bf;

    const v0, 0x1d1819a1

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v3, p21

    invoke-static {v8, v0, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    const/high16 v2, 0x80000

    invoke-static {v8, v1, v3, v2, v0}, Lg51/d;->GL(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v3, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    move-object/from16 v0, p10

    move/from16 v5, p22

    invoke-static {v8, v0, v5, v5}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p11

    invoke-static {v8, v1, v5, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    and-int/lit16 v0, v5, 0x180

    if-nez v0, :cond_1

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_0

    const/16 v1, 0x100

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    and-int/lit16 v0, v5, 0xc00

    if-nez v0, :cond_3

    move/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_2

    const/16 v1, 0x800

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    and-int/lit16 v0, v5, 0x6000

    if-nez v0, :cond_5

    move/from16 v0, p14

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_4

    const/16 v1, 0x4000

    :cond_4
    or-int/2addr v3, v1

    :cond_5
    const/high16 v0, 0x30000

    and-int/2addr v0, v5

    if-nez v0, :cond_7

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_6

    const/high16 v1, 0x20000

    :cond_6
    or-int/2addr v3, v1

    :cond_7
    const/high16 v0, 0x180000

    and-int/2addr v0, v5

    if-nez v0, :cond_9

    move-object/from16 v0, p16

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x100000

    if-nez v0, :cond_8

    move v1, v2

    :cond_8
    or-int/2addr v3, v1

    :cond_9
    const/high16 v0, 0xc00000

    and-int/2addr v0, v5

    if-nez v0, :cond_c

    const/4 v0, -0x1

    if-eqz p17, :cond_a

    invoke-virtual/range {p17 .. p17}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    :cond_a
    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_b

    const/high16 v1, 0x800000

    :cond_b
    or-int/2addr v3, v1

    :cond_c
    const/high16 v25, 0x6000000

    and-int v0, p22, v25

    move-object/from16 v9, p18

    if-nez v0, :cond_f

    const/high16 v0, 0x8000000

    and-int/2addr v0, v5

    if-nez v0, :cond_d

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_d
    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/high16 v1, 0x2000000

    if-eqz v0, :cond_e

    const/high16 v1, 0x4000000

    :cond_e
    or-int/2addr v3, v1

    :cond_f
    const/high16 v0, 0x30000000

    and-int/2addr v0, v5

    if-nez v0, :cond_10

    const/high16 v0, 0x10000000

    or-int/2addr v3, v0

    :cond_10
    const v1, 0x12492493

    and-int v0, v4, v1

    const v2, 0x12492492

    if-ne v0, v2, :cond_11

    and-int v0, v3, v1

    const/4 v1, 0x0

    if-eq v0, v2, :cond_12

    :cond_11
    const/4 v1, 0x1

    :cond_12
    and-int/lit8 v0, v4, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_3a

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p21, 0x1

    const v33, -0x70000001

    if-eqz v0, :cond_13

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_13

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int v33, v3, v33

    goto :goto_1

    :cond_13
    const-class v0, Lc68/b1;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p19

    check-cast p19, Lc68/b1;

    and-int v33, v33, v3

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B0()V

    move-object/from16 v2, p19

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld54/l5;

    const/16 v3, 0x10

    invoke-direct {v1, v2, v3}, Ld54/l5;-><init>(Lc68/b1;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    const-string v1, "project page viewed"

    const/4 v6, 0x6

    invoke-static {v1, v0, v8, v6}, Ll01/m;->B(Ljava/lang/String;Lp69/b;Lh9/m;I)V

    const/high16 v10, 0xe000000

    and-int v10, v33, v10

    xor-int v10, v10, v25

    const/4 v1, 0x1

    const/high16 v14, 0x4000000

    if-le v10, v14, :cond_14

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    :cond_14
    and-int v0, v33, v25

    if-eq v0, v14, :cond_15

    const/4 v1, 0x0

    :cond_15
    new-instance v0, Li75/br;

    const/4 v2, 0x3

    invoke-direct {v0, v9, v2}, Li75/br;-><init>(Li75/c1;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    const/4 v13, 0x0

    const/4 v15, 0x1

    invoke-static {v13, v0, v8, v13, v15}, Ll01/m;->F(Ll56/d;Lp69/g;Lh9/m;II)V

    const/4 v1, 0x1

    if-le v10, v14, :cond_16

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_17

    :cond_16
    and-int v0, v33, v25

    if-eq v0, v14, :cond_17

    const/4 v1, 0x0

    :cond_17
    new-instance v0, Li75/br;

    const/4 v2, 0x4

    invoke-direct {v0, v9, v2}, Li75/br;-><init>(Li75/c1;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v13, v0, v8, v13, v15}, Ll01/m;->F(Ll56/d;Lp69/g;Lh9/m;II)V

    const/4 v1, 0x1

    if-le v10, v14, :cond_18

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19

    :cond_18
    and-int v0, v33, v25

    if-eq v0, v14, :cond_19

    const/4 v1, 0x0

    :cond_19
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v11, Lh9/l;->B:Lh9/bs;

    if-nez v1, :cond_1a

    if-ne v3, v11, :cond_1b

    :cond_1a
    new-instance v3, Lf16/bk2;

    const/16 v0, 0x19

    invoke-direct {v3, v9, v0}, Lf16/bk2;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1b
    check-cast v3, Lp69/b;

    invoke-static {v3, v8, v13}, Ld61/n;->H(Lp69/b;Lh9/m;I)V

    invoke-static {v8}, Lk56/mn;->C(Lh9/m;)Lz9/b4;

    move-result-object v1

    const/4 v2, 0x1

    if-le v10, v14, :cond_1c

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    :cond_1c
    and-int v0, v33, v25

    if-eq v0, v14, :cond_1d

    const/4 v2, 0x0

    :cond_1d
    new-instance v0, Li75/b8;

    const/16 v3, 0xa

    invoke-direct {v0, v9, v3}, Li75/b8;-><init>(Li75/c1;B)V

    invoke-static {v8, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/g;

    sget-object v0, Li75/c1;->MF:Ljava/util/List;

    shr-int/lit8 v0, v33, 0x18

    and-int/lit8 v0, v0, 0xe

    or-int/lit8 v4, v0, 0x8

    move-object v0, v9

    move-object v3, v8

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lh47/d;->Q(Ljava/lang/Object;Lz9/b4;Lp69/g;Lh9/m;II)V

    new-instance v3, Li00/b7;

    const/16 v0, 0x1c

    invoke-direct {v3, v0}, Li00/b7;-><init>(B)V

    const/4 v1, 0x1

    if-le v10, v14, :cond_1e

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1f

    :cond_1e
    and-int v0, v33, v25

    if-eq v0, v14, :cond_1f

    const/4 v1, 0x0

    :cond_1f
    new-instance v0, Li75/c7;

    const/4 v7, 0x2

    invoke-direct {v0, v9, v7}, Li75/c7;-><init>(Li75/c1;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v13, v8, v0, v3}, Lk56/pq;->B(ILh9/m;Lp69/b;Lp69/j;)V

    const/4 v1, 0x1

    if-le v10, v14, :cond_20

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_21

    :cond_20
    and-int v0, v33, v25

    if-eq v0, v14, :cond_21

    const/4 v1, 0x0

    :cond_21
    new-instance v0, Li75/br;

    const/4 v2, 0x5

    invoke-direct {v0, v9, v2}, Li75/br;-><init>(Li75/c1;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    sget-object v1, Ll56/d;->CJ:Ll56/d;

    invoke-static {v1, v0, v8, v6, v13}, Ll01/m;->F(Ll56/d;Lp69/g;Lh9/m;II)V

    invoke-static {v8}, Lk67/bc_;->B7(Lh9/m;)Lh9/cj;

    move-result-object v0

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_24

    const v0, 0x37797360

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v1, 0x1

    if-le v10, v14, :cond_22

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_23

    :cond_22
    and-int v0, v33, v25

    if-eq v0, v14, :cond_23

    const/4 v1, 0x0

    :cond_23
    new-instance v0, Li75/br;

    invoke-direct {v0, v9, v7}, Li75/br;-><init>(Li75/c1;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v13}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    :goto_2
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_24
    const v0, -0x484a1adf

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_2

    :goto_3
    invoke-static {v9, v8, v4}, Lcom/anthropic/claude/project/details/c;->K(Li75/c1;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v37

    move-object/from16 v0, v37

    if-ne v0, v11, :cond_25

    invoke-static {v8}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v37

    :cond_25
    check-cast v37, Lh0/jh;

    sget-object v6, Lcom/anthropic/claude/project/details/TickedChatsSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/project/details/TickedChatsSheetDestination$Closed;

    iget-object v0, v9, Li75/c1;->KM:Ljava/lang/String;

    iget-object v12, v9, Li75/c1;->KN:Lp92/k;

    iget-object v1, v9, Li75/c1;->M0:Le50/bl;

    move-object/from16 v53, v1

    const-string v1, "ticked-chats-sheet-"

    invoke-static {v1, v0}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v11, :cond_26

    sget-object v4, Li75/f;->CK:Li75/f;

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_26
    check-cast v4, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v11, :cond_27

    new-instance v7, Ld98/bf4;

    const/16 v0, 0x17

    invoke-direct {v7, v6, v0}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_27
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v32

    const/4 v0, 0x3

    invoke-static {v13, v13, v8, v13, v0}, Le6/bc_;->B(IILh9/m;II)Le6/b8;

    move-result-object v2

    invoke-static {v8}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v3

    move-object/from16 v1, v37

    const/16 v0, 0x30

    invoke-static {v12, v1, v8, v0}, Lf89/p;->D(Lp92/p;Lh0/jh;Lh9/m;I)V

    invoke-virtual/range {p18 .. p18}, Li75/c1;->PL()Ld27/z;

    move-result-object v0

    if-eqz v0, :cond_28

    invoke-virtual {v0}, Ld27/z;->B()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v15, :cond_29

    :cond_28
    const/4 v1, 0x0

    :cond_29
    invoke-static {v1, v8}, Lf07/b3;->BQ(ZLh9/m;)Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f141301

    invoke-static {v1, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v1

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", "

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v4

    const v0, 0x7f141a8f

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v5

    const/4 v1, 0x1

    if-le v10, v14, :cond_2a

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2b

    :cond_2a
    and-int v0, v33, v25

    if-eq v0, v14, :cond_2b

    const/4 v1, 0x0

    :cond_2b
    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int v7, v0, v1

    new-instance v0, Ld55/bg;

    move-object v1, v9

    const/16 v6, 0x1d

    invoke-direct/range {v0 .. v6}, Ld55/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v13, v0, v8, v13, v15}, Ll01/m;->F(Ll56/d;Lp69/g;Lh9/m;II)V

    iget-object v0, v9, Lg06/t;->CF:Lp90/b8;

    const/4 v7, 0x2

    invoke-static {v7, v12, v0, v8}, Li90/l;->B2(ILp92/p;Lp90/b8;Lh9/m;)Lp69/j;

    move-result-object v23

    invoke-static {v7, v12, v8}, Li90/l;->B3(ILp92/p;Lh9/m;)Lp69/g;

    move-result-object v24

    move-object/from16 v18, v8

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x6000

    const/16 v20, 0xf

    invoke-static/range {v15 .. v20}, Lh0/mn;->B(Lh0/mr;Lp69/b;Ld3/p;Lh9/m;II)Lh0/dl;

    move-result-object v5

    invoke-static {v8}, Lg82/fm;->C(Lh9/m;)Z

    move-result v0

    sget-object v3, Lj6/s;->CF:Lj6/s;

    if-nez v0, :cond_2c

    const v0, -0x482167f7

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_2c
    const v0, -0x4820dffa

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lh01/bl;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2d

    const v0, 0x377ad55c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v2, v5, v8, v13}, Lh11/cd;->B(Le0/fl;Lh0/dl;Lh9/m;I)V

    :goto_4
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_2d
    const v0, -0x481f4c5f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_4

    :goto_5
    iget-object v0, v5, Lh0/dl;->G:Lh0/dk;

    invoke-static {v3, v0, v13}, Ll7/h;->B(Lj6/w;Ll7/b;Ll7/f;)Lj6/w;

    move-result-object v3

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_6
    invoke-static {v8}, Lk67/bc_;->R(Lh9/m;)Z

    move-result v0

    xor-int/lit8 v39, v0, 0x1

    invoke-virtual/range {v53 .. v53}, Lh74/c;->K()Z

    move-result v4

    move-object/from16 v12, v53

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v15, Li62/cq;

    const-string v19, ""

    const-string v20, "218f7b775e53"

    move-object/from16 v17, v53

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x1c

    invoke-direct/range {v15 .. v22}, Li62/cq;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v0, v15}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp70/m;

    check-cast v0, Lp69/b;

    const/16 v1, 0x180

    const/4 v15, 0x1

    invoke-static {v4, v0, v15, v8, v1}, Lk51/k3;->B(ZLp69/b;ZLh9/m;I)Lk51/k2;

    move-result-object v6

    invoke-static {v8}, Lk51/c0;->K(Lh9/m;)Lk51/bz;

    move-result-object v4

    const v0, 0x7f1412e2

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v30

    if-le v10, v14, :cond_2e

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2f

    :cond_2e
    and-int v0, v33, v25

    const/4 v1, 0x0

    if-ne v0, v14, :cond_30

    :cond_2f
    const/4 v1, 0x1

    :cond_30
    new-instance v0, Li75/b8;

    const/16 v7, 0xb

    invoke-direct {v0, v9, v7}, Li75/b8;-><init>(Li75/c1;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v13}, Lf07/x;->FD(Lp69/g;Lh9/m;I)Lh9/cj;

    invoke-virtual/range {p18 .. p18}, Li75/c1;->P6()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    const/4 v1, 0x1

    if-le v10, v14, :cond_31

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_32

    :cond_31
    and-int v0, v33, v25

    if-eq v0, v14, :cond_32

    const/4 v1, 0x0

    :cond_32
    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Li54/bt;

    const/4 v10, 0x7

    invoke-direct {v1, v9, v4, v10}, Li54/bt;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v7, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual/range {v53 .. v53}, Lh74/c;->K()Z

    move-result v7

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld72/jw;

    invoke-direct {v1, v6, v10}, Ld72/jw;-><init>(Lk51/k2;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    const-string v1, "project-chats-selection"

    const/4 v10, 0x6

    invoke-static {v1, v7, v10, v0, v8}, Lk58/j;->D(Ljava/lang/String;ZILp69/b;Lh9/m;)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v31

    move-object/from16 v0, v31

    if-ne v0, v11, :cond_33

    invoke-static {v13, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v31

    :cond_33
    check-cast v31, Lh9/cf;

    if-eqz p15, :cond_34

    sget v0, Lk47/m;->B:F

    const/high16 v7, 0x41a00000    # 20.0f

    goto :goto_7

    :cond_34
    invoke-virtual/range {p18 .. p18}, Li75/c1;->P4()Z

    move-result v0

    if-eqz v0, :cond_37

    invoke-virtual/range {p18 .. p18}, Li75/c1;->PG()Li75/t;

    move-result-object v0

    if-eqz v0, :cond_35

    iget-boolean v0, v0, Li75/t;->H:Z

    if-eq v0, v15, :cond_37

    :cond_35
    if-nez p13, :cond_37

    invoke-virtual/range {p18 .. p18}, Li75/c1;->PK()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_36

    invoke-virtual/range {p18 .. p18}, Li75/c1;->P6()Z

    move-result v0

    if-eqz v0, :cond_37

    :cond_36
    sget v7, Lg86/dq;->C:F

    goto :goto_7

    :cond_37
    const/4 v7, 0x0

    :goto_7
    invoke-virtual/range {p18 .. p18}, Li75/c1;->PG()Li75/t;

    move-result-object v0

    const/16 v34, 0x0

    if-eqz v0, :cond_38

    iget-object v0, v0, Li75/t;->C:Ljava/lang/String;

    move-object/from16 v34, v0

    :cond_38
    if-nez v34, :cond_39

    const v0, 0x377bc18d

    const v1, 0x7f1412ea

    invoke-static {v8, v0, v1, v8, v13}, Ld37/b5;->Q(Lh9/bf;IILh9/bf;Z)Ljava/lang/String;

    move-result-object v34

    goto :goto_8

    :cond_39
    const v0, 0x377bbee3

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    :goto_8
    new-instance v20, Lh0/ck;

    move-object/from16 v21, p18

    move-object/from16 v22, p0

    move-object/from16 v25, p9

    move-object/from16 v26, p1

    move-object/from16 v27, v5

    move-object/from16 v28, v6

    move-object/from16 v29, v4

    invoke-direct/range {v20 .. v32}, Lh0/ck;-><init>(Li75/c1;Li75/cg;Lp69/j;Lp69/g;Lp69/b;Lk41/c;Lh0/dl;Lk51/k2;Lk51/bz;Ljava/lang/String;Lh9/cf;Ll08/j;)V

    move-object/from16 v0, v20

    const v1, 0x6f601fe6

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v35

    new-instance v15, Li75/c2;

    move-object/from16 v16, p18

    move-object/from16 v17, p15

    move-object/from16 v18, p19

    move-object/from16 v19, p0

    move-object/from16 v20, p11

    move/from16 v21, v39

    const/16 v22, 0x0

    invoke-direct/range {v15 .. v22}, Li75/c2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    const v0, -0xbb67f19

    invoke-static {v0, v15, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v36

    new-instance v0, Ld51/cd;

    move-object/from16 v5, v37

    const/16 v1, 0x1a

    invoke-direct {v0, v5, v1}, Ld51/cd;-><init>(Lh0/jh;B)V

    const v1, 0x7932e1e8

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v37

    new-instance v14, Ld64/l;

    move/from16 v15, p13

    move/from16 v16, p2

    move-object/from16 v17, p18

    move/from16 v18, p14

    move-object/from16 v19, p19

    move-object/from16 v20, p0

    move-object/from16 v21, p8

    move-object/from16 v22, v2

    invoke-direct/range {v14 .. v22}, Ld64/l;-><init>(ZZLi75/c1;ZLc68/b1;Li75/cg;Lp69/b;Le6/b8;)V

    const v0, -0x1e3bd17

    invoke-static {v0, v14, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v38

    new-instance v14, Li75/c4;

    move-object v15, v4

    move-object/from16 v16, v30

    move/from16 v18, v39

    move-object/from16 v19, p15

    move/from16 v20, v7

    move-object/from16 v21, v3

    move-object/from16 v22, p4

    move-object/from16 v23, p5

    move-object/from16 v24, p7

    move-object/from16 v25, p3

    move-object/from16 v26, p16

    move-object/from16 v27, p17

    move-object/from16 v28, v2

    move-object/from16 v29, p10

    move-object/from16 v30, p6

    invoke-direct/range {v14 .. v30}, Li75/c4;-><init>(Lk51/bz;Ljava/lang/String;Li75/c1;ZLk47/df;FLj6/w;Lp69/j;Lp69/g;Lp69/b;Lp69/j;Le50/br;Li75/ct;Le6/b8;Lp69/b;Lp69/j;)V

    const v0, 0x482f08db

    invoke-static {v0, v14, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v48

    shr-int/lit8 v0, v33, 0x6

    and-int/lit8 v50, v0, 0xe

    const v0, 0x36d80

    or-int v50, v50, v0

    move-object/from16 v33, p12

    move-object/from16 v49, v8

    const/16 v39, 0x0

    const-wide/16 v40, 0x0

    const-wide/16 v42, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v51, 0xc00

    const/16 v52, 0x1fc0

    invoke-static/range {v33 .. v52}, Lh11/b1;->C(Lj6/w;Ljava/lang/String;Lp69/j;Lp69/j;Lp69/j;Lp69/j;IJJZLe4/f2;FLjava/lang/Boolean;Li9/d;Lh9/m;III)V

    invoke-virtual/range {v53 .. v53}, Lh74/c;->K()Z

    move-result v0

    invoke-static {v0, v8, v13}, Le51/j;->F(ZLh9/m;I)V

    invoke-static {v12, v8, v13}, Le51/j;->J(Le50/bl;Lh9/m;I)V

    new-instance v0, Li54/d6;

    move-object/from16 v1, v32

    move-object/from16 v2, p0

    const/4 v3, 0x5

    invoke-direct {v0, v9, v2, v1, v3}, Li54/d6;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x39f2bfb6

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v1, 0x30

    invoke-static {v12, v0, v8, v1}, Le51/j;->D(Le50/bl;Li9/d;Lh9/m;I)V

    goto :goto_9

    :cond_3a
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_9
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3b

    new-instance v54, Lf16/cr9;

    move/from16 p20, p21

    move/from16 p21, p22

    invoke-direct/range {v54 .. v76}, Lf16/cr9;-><init>(Li75/cg;Lk41/c;ZLp69/j;Lp69/j;Lp69/g;Lp69/j;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lj6/w;ZZLk47/df;Le50/br;Li75/ct;Li75/c1;Lc68/b1;II)V

    move-object/from16 v1, v54

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_3b
    return-void
.end method

.method public static final F(Lj6/w;Ljava/lang/String;Lh9/m;I)V
    .locals 12

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x2cebc8fa    # -6.365783E11f

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p1, p3, p3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static {p2, p0, p3, v2, v0}, Lg51/d;->B5(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {p2, v0}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x2

    .line 25
    invoke-static {p1, v0}, Lk67/bc_;->BK(Ljava/lang/String;I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Li74/b6;

    .line 30
    .line 31
    const/16 v3, 0xb

    .line 32
    .line 33
    invoke-direct {v1, v3}, Li74/b6;-><init>(B)V

    .line 34
    .line 35
    .line 36
    invoke-static {p2, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lp69/g;

    .line 41
    .line 42
    invoke-static {p0, v2, v1}, Ln1/x;->C(Lj6/w;ZLp69/g;)Lj6/w;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    move-object v9, p2

    .line 47
    const-wide/16 v2, 0x0

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    const/4 v5, 0x2

    .line 51
    const/4 v6, 0x2

    .line 52
    const/4 v7, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    const v10, 0x36000

    .line 55
    .line 56
    .line 57
    const/16 v11, 0xcc

    .line 58
    .line 59
    invoke-static/range {v0 .. v11}, Lj93/bh;->B(Ljava/lang/String;Lj6/w;JLo5/m;IILp69/g;Ln4/bs;Lh9/m;II)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 64
    .line 65
    .line 66
    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_1

    .line 71
    .line 72
    new-instance v1, Lf36/bh9;

    .line 73
    .line 74
    const/16 v2, 0x11

    .line 75
    .line 76
    invoke-direct {v1, p1, p0, p3, v2}, Lf36/bh9;-><init>(Ljava/lang/String;Lj6/w;IB)V

    .line 77
    .line 78
    .line 79
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 80
    .line 81
    :cond_1
    return-void
.end method

.method public static final G(ZLjava/lang/String;Li75/t;Ljava/lang/String;ZZZLp69/j;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lk41/c;Lh0/dl;Lp69/g;Lk51/k2;Lk51/bz;ZLjava/lang/String;Lj6/w;Lh9/m;II)V
    .locals 34

    move-object/from16 v8, p20

    check-cast v8, Lh9/bf;

    const v0, -0x13b6a396

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p21

    move/from16 v5, p0

    invoke-static {v8, v5, v3, v3}, Lg51/d;->G(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->CC(Ljava/lang/Object;ZII)I

    move-result v0

    move/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->CV(Ljava/lang/Object;ZII)I

    move-result v0

    move/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->DC(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v3, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    move-object/from16 v0, p10

    move/from16 v4, p22

    invoke-static {v8, v0, v4, v4}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p11

    invoke-static {v8, v1, v4, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p12

    invoke-static {v8, v6, v4, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p13

    invoke-static {v8, v10, v4, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p14

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v9, p15

    invoke-static {v8, v9, v4, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p16

    invoke-static {v8, v1, v4, v0}, Lg51/d;->DB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p17

    invoke-static {v8, v1, v4, v0}, Lg51/d;->DT(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p18

    invoke-static {v8, v1, v4, v0}, Lg51/d;->F9(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    const/high16 v0, 0x30000000

    or-int/2addr v4, v0

    const v1, 0x12492493

    and-int v0, v3, v1

    const v2, 0x12492492

    if-ne v0, v2, :cond_0

    and-int v0, v4, v1

    const/4 v1, 0x0

    if-eq v0, v2, :cond_1

    :cond_0
    const/4 v1, 0x1

    :cond_1
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, v10, Lh0/dl;->B:Lh0/mr;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    const/4 v1, 0x1

    if-nez v0, :cond_2

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v7, v0, :cond_3

    :cond_2
    new-instance v0, Lh0/r;

    invoke-direct {v0, v10, v1}, Lh0/r;-><init>(Lh0/dl;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v7

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v7, Lh9/dq;

    const/16 v19, 0x1

    if-nez p17, :cond_4

    if-eqz p0, :cond_4

    iget-object v0, v9, Lk51/k2;->B:Lk51/bz;

    iget-object v0, v0, Lk51/bz;->B:Lk61/cc;

    invoke-interface {v0}, Lk61/cc;->BD()Z

    move-result v0

    if-eqz v0, :cond_4

    const/16 v19, 0x0

    :cond_4
    sget-object v0, Lk41/c;->J:Lk41/c;

    shr-int/lit8 v32, v4, 0x6

    const/4 v0, 0x0

    invoke-static {v6, v0, v5, v8, v1}, Lg82/bl;->F(Lk41/c;Lj6/w;ZLh9/m;I)Lg82/n;

    move-result-object v0

    new-instance v1, Ld45/c6;

    const/16 v2, 0x13

    invoke-direct {v1, v2, v5}, Ld45/c6;-><init>(BZ)V

    const v2, 0x13435e1b

    invoke-static {v2, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    invoke-static {v0, v1}, Lg82/q;->F(Lg82/p;Lp69/k;)Lg82/p;

    move-result-object v13

    new-instance v16, Li75/cc;

    move-object/from16 v17, p14

    move/from16 v18, p0

    move-object/from16 v20, p15

    move-object/from16 v21, p16

    move-object/from16 v22, p3

    move-object/from16 v23, p18

    move-object/from16 v24, v7

    invoke-direct/range {v16 .. v24}, Li75/cc;-><init>(Lp69/g;ZZLk51/k2;Lk51/bz;Ljava/lang/String;Ljava/lang/String;Lh9/dq;)V

    new-instance v20, Lcom/anthropic/claude/project/details/b;

    move-object/from16 v21, p2

    move-object/from16 v22, p9

    move/from16 v23, p4

    move/from16 v24, p5

    move-object/from16 v25, p8

    move-object/from16 v26, p10

    move/from16 v27, p0

    move/from16 v28, p6

    move-object/from16 v29, p7

    move-object/from16 v30, p1

    move-object/from16 v31, p11

    invoke-direct/range {v20 .. v31}, Lcom/anthropic/claude/project/details/b;-><init>(Li75/t;Lp69/b;ZZLp69/g;Lp69/g;ZZLp69/j;Ljava/lang/String;Lp69/b;)V

    sget-object p19, Lj6/s;->CF:Lj6/s;

    move-object/from16 v0, p19

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v11

    new-instance v0, Ld56/l;

    move-object v1, v9

    move v2, v5

    move/from16 v3, v19

    move-object/from16 v4, p16

    move-object/from16 v5, p3

    move-object/from16 v6, p18

    invoke-direct/range {v0 .. v7}, Ld56/l;-><init>(Lk51/k2;ZZLk51/bz;Ljava/lang/String;Ljava/lang/String;Lh9/dq;)V

    and-int/lit8 v19, v32, 0x70

    const/high16 v1, 0xc00000

    or-int v19, v19, v1

    sget v1, Lcom/anthropic/claude/project/details/c;->B:F

    move-object/from16 v9, v16

    move-object/from16 v14, v20

    move/from16 v16, v1

    move-object/from16 v17, v0

    move-object/from16 v18, v8

    const/4 v12, 0x0

    const/4 v15, 0x0

    invoke-static/range {v9 .. v19}, Lg82/c9;->B(Lg82/p;Lh0/dl;Lj6/w;Lh0/mm;Lg82/p;Lg82/p;FFLp69/j;Lh9/m;I)V

    goto :goto_0

    :cond_5
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v33, Li75/c6;

    move/from16 p20, p21

    move/from16 p21, p22

    invoke-direct/range {v33 .. v55}, Li75/c6;-><init>(ZLjava/lang/String;Li75/t;Ljava/lang/String;ZZZLp69/j;Lp69/g;Lp69/b;Lp69/g;Lp69/b;Lk41/c;Lh0/dl;Lp69/g;Lk51/k2;Lk51/bz;ZLjava/lang/String;Lj6/w;II)V

    move-object/from16 v1, v33

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_6
    return-void
.end method

.method public static final H(ILh9/m;Lj6/w;Ljava/lang/String;Ljava/lang/String;Lp69/b;)V
    .locals 18

    move/from16 v5, p0

    move-object/from16 v4, p2

    move-object/from16 v1, p3

    move-object/from16 v2, p4

    move-object/from16 v3, p5

    move-object/from16 v15, p1

    check-cast v15, Lh9/bf;

    const v0, 0x5655c48d

    invoke-virtual {v15, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {v15, v1, v5, v5}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v15, v2, v5, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v15, v3, v5, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    const/4 v6, 0x0

    invoke-static {v15, v4, v5, v6, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {v15, v0}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lj93/b3;->L:Lf3/l;

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/high16 v6, 0x7f800000    # Float.POSITIVE_INFINITY

    invoke-static {v0, v6}, Lk67/d8;->C(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-interface {v0, v4}, Lj6/w;->TS(Lj6/w;)Lj6/w;

    move-result-object v6

    new-instance v0, Li54/d6;

    const/4 v8, 0x7

    invoke-direct {v0, v1, v2, v3, v8}, Li54/d6;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v8, -0x7aeae958

    invoke-static {v8, v0, v15}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v14

    const/high16 v16, 0xc00000

    const/16 v17, 0x7c

    const-wide/16 v8, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-static/range {v6 .. v17}, Lh0/k0;->B(Lj6/w;Lk3/c1;JJFLd5/b5;Lp69/j;Lh9/m;II)V

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v15}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v7

    if-eqz v7, :cond_1

    new-instance v0, Le52/fw;

    const/16 v6, 0x9

    invoke-direct/range {v0 .. v6}, Le52/fw;-><init>(Ljava/lang/String;Ljava/lang/String;Lp69/b;Lj6/w;IB)V

    iput-object v0, v7, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final J(Lj6/w;Lp69/b;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x30e8c4e1

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p1, p3, p3}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-static {p2, p0, p3, v1, v0}, Lg51/d;->B5(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-static {p2, v3}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    sget-object v0, Lg98/d;->F:Lg98/c;

    .line 25
    .line 26
    iget-object v0, v0, Lg98/c;->DV:Lg98/d;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-static {v0, p2, v1}, Lg98/w;->B(Lg98/d;Lh9/m;I)Lk9/d;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f14073e

    .line 34
    .line 35
    .line 36
    invoke-static {v1, p2}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, Lf36/x6;

    .line 41
    .line 42
    const/16 v4, 0x11

    .line 43
    .line 44
    invoke-direct {v2, p1, v4}, Lf36/x6;-><init>(Lp69/b;B)V

    .line 45
    .line 46
    .line 47
    const v4, 0x3dce611a

    .line 48
    .line 49
    .line 50
    invoke-static {v4, v2, p2}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    shl-int/lit8 v2, v3, 0x3

    .line 55
    .line 56
    and-int/lit16 v7, v2, 0x380

    .line 57
    .line 58
    const v2, 0x30008

    .line 59
    .line 60
    .line 61
    or-int/2addr v7, v2

    .line 62
    sget-object p0, Lj6/s;->CF:Lj6/s;

    .line 63
    .line 64
    move-object v2, p0

    .line 65
    move-object v6, p2

    .line 66
    const/4 v3, 0x0

    .line 67
    const/4 v4, 0x0

    .line 68
    const/16 v8, 0x18

    .line 69
    .line 70
    invoke-static/range {v0 .. v8}, Lg94/g;->B(Lk9/d;Ljava/lang/String;Lj6/w;Ljava/lang/String;Lp69/j;Lp69/j;Lh9/m;II)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 75
    .line 76
    .line 77
    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-eqz v0, :cond_1

    .line 82
    .line 83
    new-instance v1, Lg90/dm;

    .line 84
    .line 85
    const/16 v2, 0x9

    .line 86
    .line 87
    invoke-direct {v1, p1, p0, p3, v2}, Lg90/dm;-><init>(Lp69/b;Lj6/w;IB)V

    .line 88
    .line 89
    .line 90
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 91
    .line 92
    :cond_1
    return-void
.end method

.method public static final K(Li75/c1;Lh9/m;I)V
    .locals 5

    check-cast p1, Lh9/bf;

    const v0, -0x26ca5932

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p1, p0, p2, p2}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    const/16 v1, 0x36

    const/4 v4, 0x4

    invoke-static {v2, v2, p1, v1, v4}, Lk67/fq;->BH(ZZLh9/m;II)Z

    move-result v3

    and-int/lit8 v1, v0, 0xe

    if-eq v1, v4, :cond_0

    and-int/lit8 v0, v0, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v1, 0x1

    :cond_1
    invoke-virtual {p1, v3}, Lh9/bf;->M(Z)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Lg90/g8;

    const/16 v4, 0xe

    invoke-direct {v1, p0, v3, v4}, Lg90/g8;-><init>(Ljava/lang/Object;ZB)V

    invoke-static {p1, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, p1}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v1, Li75/c3;

    invoke-direct {v1, p0, p2, v2}, Li75/c3;-><init>(Li75/c1;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method

.method public static final L(Li75/c1;Lh9/m;I)V
    .locals 48

    move-object/from16 v8, p1

    check-cast v8, Lh9/bf;

    const v0, -0x2b6e3b4f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v0, p2

    move-object/from16 v9, p0

    invoke-static {v8, v9, v0, v0}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v43

    move/from16 v0, v43

    invoke-static {v8, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2e

    iget-object v13, v9, Li75/c1;->M0:Le50/bl;

    invoke-virtual {v13}, Le50/bl;->V()Le81/b9;

    move-result-object v1

    instance-of v0, v1, Le81/b7;

    if-eqz v0, :cond_0

    check-cast v1, Le81/b7;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v13}, Le50/bl;->X()Le50/c7;

    move-result-object v25

    invoke-virtual {v13}, Le50/bl;->V()Le81/b9;

    move-result-object v14

    instance-of v0, v14, Le81/bc_;

    if-eqz v0, :cond_1

    check-cast v14, Le81/bc_;

    goto :goto_1

    :cond_1
    const/4 v14, 0x0

    :goto_1
    if-eqz v14, :cond_2

    iget-boolean v0, v14, Le81/bc_;->K4:Z

    if-nez v0, :cond_3

    :cond_2
    const/4 v14, 0x0

    :cond_3
    invoke-virtual {v13}, Lh74/c;->J()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->size()I

    move-result v0

    const/4 v2, 0x1

    if-le v0, v2, :cond_4

    invoke-virtual {v13}, Le50/bl;->Z()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, v9, Li75/c1;->K9:Li88/d;

    invoke-virtual {v0, v2}, Li88/d;->C(Z)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, v9, Li75/c1;->M3:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/16 v28, 0x1

    if-nez v0, :cond_5

    :cond_4
    const/16 v28, 0x0

    :cond_5
    sget-object v0, Le50/bf;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Ld37/ck;

    if-eqz v24, :cond_6

    invoke-virtual {v13}, Le50/bl;->B0()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_6
    const/16 v24, 0x0

    :cond_7
    if-nez v25, :cond_8

    if-nez v14, :cond_8

    if-nez v28, :cond_8

    const/4 v2, 0x0

    if-eqz v24, :cond_9

    :cond_8
    const/4 v2, 0x1

    :cond_9
    iget-object v0, v9, Li75/c1;->M1:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v12, 0x0

    if-eqz v0, :cond_a

    iget-object v12, v9, Li75/c1;->M2:Lh73/c;

    :cond_a
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v26, Li75/cx;->CH:Li75/cx;

    sget-object v6, Lh9/l;->B:Lh9/bs;

    if-ne v4, v6, :cond_b

    invoke-static/range {v26 .. v26}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v4, Lh9/c6;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v6, :cond_c

    new-instance v3, Li75/n;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v3, Li75/n;

    if-eqz v1, :cond_d

    iput-object v1, v3, Li75/n;->B:Le81/b7;

    :cond_d
    iget-object v10, v3, Li75/n;->B:Le81/b7;

    invoke-interface {v4}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Li75/d1;

    instance-of v3, v11, Li75/d0;

    if-eqz v3, :cond_10

    move-object v0, v11

    check-cast v0, Li75/d0;

    iget-object v5, v0, Li75/d0;->B:Ljava/lang/String;

    const/4 v7, 0x0

    if-eqz v10, :cond_e

    iget-object v0, v10, Le81/b7;->CF:Lc84/m;

    if-eqz v0, :cond_e

    iget-object v7, v0, Lc84/m;->B:Ljava/lang/String;

    :cond_e
    const/4 v0, 0x0

    if-eqz v7, :cond_f

    invoke-static {v5, v7}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :cond_f
    const/16 v45, 0x1

    if-nez v0, :cond_11

    :cond_10
    const/16 v45, 0x0

    :cond_11
    if-eqz v3, :cond_14

    move-object v0, v11

    check-cast v0, Li75/d0;

    iget-object v3, v0, Li75/d0;->B:Ljava/lang/String;

    const/4 v5, 0x0

    if-eqz v1, :cond_12

    iget-object v0, v1, Le81/b7;->CF:Lc84/m;

    if-eqz v0, :cond_12

    iget-object v5, v0, Lc84/m;->B:Ljava/lang/String;

    :cond_12
    const/4 v0, 0x0

    if-eqz v5, :cond_13

    invoke-static {v3, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :cond_13
    const/16 v46, 0x1

    if-eqz v0, :cond_15

    :cond_14
    const/16 v46, 0x0

    :cond_15
    if-nez v12, :cond_16

    const/4 v7, 0x1

    if-nez v46, :cond_17

    sget-object v0, Li75/cz;->CH:Li75/cz;

    invoke-static {v11, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_16

    if-eqz v2, :cond_17

    :cond_16
    const/4 v7, 0x0

    :cond_17
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v8, v7}, Lh9/bf;->M(Z)Z

    move-result v3

    new-instance v5, Ld54/bn4;

    const/16 v15, 0x1c

    invoke-direct {v5, v7, v4, v15}, Ld54/bn4;-><init>(ZLh9/c6;B)V

    invoke-static {v8, v3, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    invoke-static {v8, v0, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-static {v8}, Lh02/bk;->BT(Lh9/m;)Lh73/d;

    move-result-object v44

    new-instance v0, Li54/cj;

    const/16 v3, 0xc

    invoke-direct {v0, v4, v3}, Li54/cj;-><init>(Lh9/c6;B)V

    const/4 v15, 0x0

    invoke-static {v8, v15, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lp69/b;

    sget-object v0, Lj6/c;->CF:Lj6/m;

    invoke-static {v0, v15}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v0

    sget-object v16, Lj6/s;->CF:Lj6/s;

    move-object/from16 v3, v16

    invoke-static {v8, v3, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    if-nez v1, :cond_18

    if-nez v2, :cond_18

    const/16 v22, 0x0

    if-eqz v12, :cond_19

    :cond_18
    const/16 v22, 0x1

    :cond_19
    invoke-virtual {v13}, Lh74/c;->J()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->size()I

    move-result v3

    const/4 v0, 0x4

    const/4 v5, 0x1

    invoke-static {v3, v5, v15, v8, v0}, Lh02/b7;->BC(IZZLh9/m;I)Ljava/lang/String;

    move-result-object v20

    move-object/from16 v5, v44

    iget-object v0, v5, Lh73/d;->J:Lj6/w;

    invoke-static {v0, v12, v5, v8, v15}, Lh02/bk;->BW(Lj6/w;Lh73/c;Lh73/d;Lh9/m;I)Lj6/w;

    move-result-object v5

    invoke-virtual {v13}, Lh74/c;->K()Z

    move-result v0

    if-eqz v0, :cond_1c

    const v0, 0x41d242a0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, v26

    invoke-static {v11, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    iget-object v0, v13, Le50/bl;->S:Lh74/b;

    invoke-virtual {v0}, Lh74/b;->F()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1b

    :cond_1a
    const/4 v3, 0x1

    :cond_1b
    const/16 v0, 0x1e

    invoke-static {v3, v15, v8, v15, v0}, Lk51/l;->BH(ZLp69/g;Lh9/m;II)Lj6/w;

    move-result-object v16

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_1c
    const v0, 0x41d2501f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_2
    move-object/from16 v0, v16

    invoke-interface {v5, v0}, Lj6/w;->TS(Lj6/w;)Lj6/w;

    move-result-object v19

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v2}, Lh9/bf;->M(Z)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int v16, v0, v3

    new-instance v0, Lf09/bg;

    move-object v3, v12

    const/4 v5, 0x1

    invoke-direct/range {v0 .. v5}, Lf09/bg;-><init>(Le81/b7;ZLh73/c;Lh9/c6;B)V

    move/from16 v1, v16

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lp69/b;

    move-object/from16 v18, v8

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-static/range {v16 .. v22}, Lh02/bk;->W(IILh9/m;Lj6/w;Ljava/lang/String;Lp69/b;Z)V

    move-object/from16 v0, v26

    invoke-static {v11, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    if-nez v45, :cond_1d

    const/4 v3, 0x1

    if-eqz v7, :cond_1e

    :cond_1d
    const/4 v3, 0x0

    :cond_1e
    move-object/from16 v0, v25

    invoke-static {v3, v0, v8}, Lf04/ds;->CL(ZLjava/lang/Object;Lh9/m;)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Le50/c7;

    invoke-static {v3, v14, v8}, Lf04/ds;->CL(ZLjava/lang/Object;Lh9/m;)Ljava/lang/Object;

    move-result-object v27

    check-cast v27, Le81/bc_;

    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v3, v0, v8}, Lf04/ds;->CL(ZLjava/lang/Object;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v28

    move-object/from16 v0, v24

    invoke-static {v3, v0, v8}, Lf04/ds;->CL(ZLjava/lang/Object;Lh9/m;)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Ld37/ck;

    new-instance v19, Lf16/j9;

    move/from16 v20, v3

    move-object/from16 v21, v12

    move-object/from16 v22, v44

    move/from16 v24, v2

    move-object/from16 v25, p0

    invoke-direct/range {v19 .. v29}, Lf16/j9;-><init>(ZLh73/c;Lh73/d;Lp69/b;ZLi75/c1;Le50/c7;Le81/bc_;ZLd37/ck;)V

    move-object/from16 v0, v19

    const v1, 0x6a111dc2

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v1, 0x30

    invoke-static {v13, v0, v8, v1}, Le51/j;->D(Le50/bl;Li9/d;Lh9/m;I)V

    const/4 v14, 0x1

    if-eqz v10, :cond_2d

    const v0, -0x776bb0f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v10, Le81/b7;->CF:Lc84/m;

    iget-object v0, v0, Lc84/m;->B:Ljava/lang/String;

    new-instance v1, Lk32/bp;

    invoke-direct {v1, v0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    const v0, 0x41d2e2d9

    invoke-virtual {v8, v0, v1}, Lh9/bf;->C8(ILjava/lang/Object;)V

    iget-object v0, v10, Le81/b7;->CF:Lc84/m;

    move-object/from16 v24, v0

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

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const v42, 0xffeff

    invoke-static/range {v24 .. v42}, Lc84/m;->B(Lc84/m;Lp80/n;Lp80/n;Ljava/lang/String;Ljava/lang/String;Lc84/k;ZLjava/lang/String;Lc84/db;Ljava/lang/String;Ljava/lang/Boolean;Lc84/b0;Lc84/v;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Lc84/bb;I)Lc84/m;

    move-result-object v21

    and-int/lit8 v11, v43, 0xe

    const/4 v4, 0x4

    if-eq v11, v4, :cond_1f

    and-int/lit8 v0, v43, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_20

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_20

    :cond_1f
    const/4 v1, 0x1

    :cond_20
    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Li54/bl;

    const/16 v2, 0x1d

    invoke-direct {v1, v9, v10, v2}, Li54/bl;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v6, :cond_21

    sget-object v10, Li75/h;->CP:Li75/h;

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_21
    check-cast v10, Lp69/g;

    new-instance v0, Li63/b1;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Li63/b1;-><init>(B)V

    invoke-static {v8, v15, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Lp69/b;

    if-eq v11, v4, :cond_22

    and-int/lit8 v0, v43, 0x8

    const/4 v13, 0x0

    if-eqz v0, :cond_23

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_23

    :cond_22
    const/4 v13, 0x1

    :cond_23
    new-instance v0, Li75/cf;

    const-string v4, ""

    const-string v5, "740bd93f3a72"

    move-object v2, v9

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    invoke-direct/range {v0 .. v7}, Li75/cf;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v13, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v28

    check-cast v28, Lp70/m;

    check-cast v28, Lp69/b;

    iget-object v0, v9, Li75/c1;->KM:Ljava/lang/String;

    const-string v1, "selection-bar-"

    invoke-static {v1, v0}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v32

    const/4 v0, 0x4

    if-eq v11, v0, :cond_24

    and-int/lit8 v0, v43, 0x8

    const/4 v13, 0x0

    if-eqz v0, :cond_25

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_25

    :cond_24
    const/4 v13, 0x1

    :cond_25
    new-instance v0, Li54/bq;

    const-string v4, ""

    const-string v5, "609ef4665cb9"

    const/4 v1, 0x1

    const/16 v7, 0xf

    invoke-direct/range {v0 .. v7}, Li54/bq;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v13, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lp70/m;

    check-cast v33, Lp69/g;

    const/4 v4, 0x4

    if-eq v11, v4, :cond_26

    and-int/lit8 v0, v43, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_27

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_27

    :cond_26
    const/4 v1, 0x1

    :cond_27
    new-instance v0, Li75/b7;

    const/16 v5, 0x1d

    invoke-direct {v0, v9, v5}, Li75/b7;-><init>(Li75/c1;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v34

    check-cast v34, Lp69/b;

    if-eq v11, v4, :cond_28

    and-int/lit8 v0, v43, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_29

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_29

    :cond_28
    const/4 v1, 0x1

    :cond_29
    new-instance v0, Li75/c7;

    invoke-direct {v0, v9, v15}, Li75/c7;-><init>(Li75/c1;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v35

    check-cast v35, Lp69/b;

    if-eq v11, v4, :cond_2a

    and-int/lit8 v0, v43, 0x8

    const/4 v11, 0x0

    if-eqz v0, :cond_2b

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2b

    :cond_2a
    const/4 v11, 0x1

    :cond_2b
    new-instance v0, Li75/cf;

    const-string v4, ""

    const-string v5, "3ebcc86582e5"

    const/4 v1, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v0 .. v7}, Li75/cf;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v11, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v36

    check-cast v36, Lp70/m;

    check-cast v36, Lp69/b;

    iget-object v0, v9, Li75/c1;->KN:Lp92/k;

    move-object/from16 v40, v0

    if-eqz v12, :cond_2c

    new-instance v41, Lf09/bh;

    move-object/from16 v0, v41

    move-object/from16 v1, v44

    invoke-direct {v0, v12, v1, v14}, Lf09/bh;-><init>(Lh73/c;Lh73/d;B)V

    :cond_2c
    xor-int/lit8 v42, v46, 0x1

    move/from16 v22, v45

    move-object/from16 v25, v10

    move-object/from16 v43, v8

    const v44, 0x1b6180

    const/16 v45, 0x6

    const/16 v46, 0x0

    const v47, 0x70300

    invoke-static/range {v21 .. v47}, Lcom/anthropic/claude/chat/menu/c;->B(Lc84/m;ZLp69/b;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Lp69/b;Lj6/w;Le50/v;ZLjava/lang/String;Lp69/g;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lp69/j;Lp69/g;Lp92/p;Lp69/j;ZLh9/m;IIII)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_2d
    const v0, -0x7613bd5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_3
    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_2e
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2f

    new-instance v1, Li75/c3;

    move/from16 v2, p2

    const/4 v3, 0x1

    invoke-direct {v1, v9, v2, v3}, Li75/c3;-><init>(Li75/c1;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2f
    return-void
.end method
