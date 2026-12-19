.class public abstract Lcom/anthropic/claude/chat/share/k;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(ZLk67/cz;Lj6/w;Li9/d;Lh9/m;I)V
    .locals 4

    check-cast p4, Lh9/bf;

    const v0, 0x111e321

    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p4, p0, p5, p5}, Lg51/d;->G(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {p4, p1, p5, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p2, p5, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, p3, p5, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p4, v0}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Ld71/d7;

    const/16 v2, 0x9

    invoke-direct {v1, p2, p0, p3, v2}, Ld71/d7;-><init>(Ljava/lang/Object;ZLjava/lang/Object;B)V

    const v2, 0x30766d62

    invoke-static {v2, v1, p4}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit8 v0, v0, 0x30

    invoke-static {p1, v1, p4, v0}, Ld71/g3;->B5(Le4/cz;Li9/d;Lh9/m;I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p4}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v3, Ld62/bf;

    move p4, p5

    invoke-direct/range {v3 .. v8}, Ld62/bf;-><init>(ZLk67/cz;Lj6/w;Li9/d;I)V

    iput-object v3, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final C(Ljava/lang/String;Lp69/j;Lp69/g;Lj6/w;Le86/c1;Lp69/b;ZLh9/m;I)V
    .locals 32

    move-object/from16 v8, p7

    move-object/from16 v9, p4

    check-cast v8, Lh9/bf;

    const v0, -0x5dacf280

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p8

    move-object/from16 v5, p0

    invoke-static {v8, v5, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    const/16 v14, 0x18

    invoke-static {v8, v1, v3, v14, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {v8, v9, v3, v14, v0}, Lg51/d;->CH(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v14, v0}, Lg51/d;->GP(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move/from16 v1, p6

    invoke-static {v8, v1, v3, v14, v0}, Lg51/d;->DN(Ljava/lang/Object;ZIII)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_14

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p8, 0x1

    const/4 v6, 0x0

    const v26, -0xe001

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int v26, v3, v26

    goto :goto_0

    :cond_0
    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg16/b2;

    and-int/lit8 v0, v3, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v2, 0x4

    if-le v0, v2, :cond_1

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    and-int/lit8 v0, v3, 0x6

    const/4 v1, 0x0

    if-ne v0, v2, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Ld56/z;

    const/4 v2, 0x1

    invoke-direct {v1, v5, v4, v2}, Ld56/z;-><init>(Ljava/lang/String;Lg16/b2;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    const-class v0, Le86/c1;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v4

    const/4 v9, 0x4

    invoke-static/range {v4 .. v9}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v9

    check-cast v9, Le86/c1;

    and-int v26, v3, v26

    sget-object p3, Lj6/s;->CF:Lj6/s;

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B0()V

    invoke-virtual {v9}, Le86/c1;->F()Le86/d7;

    move-result-object v30

    iget-object v12, v9, Le86/c1;->JZ:Le86/cg;

    if-eqz v30, :cond_13

    move-object/from16 v0, v30

    instance-of v0, v0, Le86/d2;

    move/from16 v17, v0

    const-string v13, ", "

    move-object v2, v9

    const/4 v1, 0x0

    const/4 v3, 0x0

    if-eqz v0, :cond_4

    const v0, 0x59c61e90

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, v30

    check-cast v0, Le86/d2;

    iget-boolean v10, v0, Le86/d2;->C:Z

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v15

    new-instance v0, Le77/dg;

    const-string v4, ""

    const-string v5, "5516ef420067"

    const/16 v7, 0x1c

    invoke-direct/range {v0 .. v7}, Le77/dg;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v15, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp70/m;

    check-cast v0, Lp69/b;

    const v4, 0x7f142305

    invoke-static {v4, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v4

    const v5, 0x7f142304

    invoke-static {v5, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v13, v5}, Le8/l;->X(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v10, v4, v0, v8, v6}, Lk61/w;->B2(ZLjava/lang/String;Lp69/b;Lh9/m;I)Lp69/b;

    move-result-object v27

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_4
    const v0, -0x20ff2596

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v10

    new-instance v0, Le77/dg;

    const-string v4, ""

    const-string v5, "5516ef420067"

    const/16 v7, 0x1d

    invoke-direct/range {v0 .. v7}, Le77/dg;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v10, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v27

    check-cast v27, Lp70/m;

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    check-cast v27, Lp69/b;

    :goto_1
    move-object/from16 v0, v30

    instance-of v0, v0, Le86/d0;

    if-eqz v0, :cond_6

    const v0, 0x59c6479e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, v30

    check-cast v0, Le86/d0;

    iget-object v10, v0, Le86/d0;->C:Ljava/lang/String;

    iget-boolean v15, v0, Le86/d0;->D:Z

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    new-instance v0, Le77/dg;

    const-string v4, ""

    const-string v5, "0089e3f6e994"

    const/16 v7, 0x1a

    invoke-direct/range {v0 .. v7}, Le77/dg;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    move/from16 v1, v16

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp70/m;

    check-cast v3, Lp69/b;

    const v0, 0x7f142321

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v4

    if-nez v10, :cond_5

    const v0, 0x10c2074b

    const v1, 0x7f14231f

    invoke-static {v8, v0, v1, v8, v6}, Ld37/b5;->Q(Lh9/bf;IILh9/bf;Z)Ljava/lang/String;

    move-result-object v10

    goto :goto_2

    :cond_5
    const v0, 0x10c205f6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    :goto_2
    invoke-static {v4, v13, v10}, Le8/l;->X(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v15, v0, v3, v8, v6}, Lk61/w;->B2(ZLjava/lang/String;Lp69/b;Lh9/m;I)Lp69/b;

    move-result-object v28

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_6
    const v0, -0x20fbd8f5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v10

    new-instance v0, Le77/dg;

    const-string v4, ""

    const-string v5, "0089e3f6e994"

    const/16 v7, 0x1b

    invoke-direct/range {v0 .. v7}, Le77/dg;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v10, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v28

    check-cast v28, Lp70/m;

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    check-cast v28, Lp69/b;

    :goto_3
    const/4 v2, 0x1

    invoke-static {v8, v6, v2}, Ld68/fs;->B(Lh9/m;II)Ld68/fr;

    move-result-object v29

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld54/z7;

    const/16 v3, 0x13

    invoke-direct {v1, v9, v3}, Ld54/z7;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v6}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld92/bl;

    const/16 v4, 0x10

    invoke-direct {v1, v9, v4}, Ld92/bl;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v13, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_7

    if-ne v3, v13, :cond_8

    :cond_7
    new-instance v3, Ld45/ct;

    invoke-direct {v3, v9, v4}, Ld45/ct;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v3, Lp69/b;

    invoke-static {v3, v8, v6}, Ld61/n;->G(Lp69/b;Lh9/m;I)V

    const/4 v3, 0x2

    if-nez v17, :cond_9

    move-object/from16 v0, v30

    instance-of v0, v0, Le86/d1;

    const/4 v3, 0x3

    if-nez v0, :cond_9

    const/4 v3, 0x0

    :cond_9
    const/4 v4, 0x0

    const/4 v7, 0x2

    if-eqz v3, :cond_d

    if-eq v3, v2, :cond_c

    if-eq v3, v7, :cond_b

    const/4 v0, 0x3

    if-ne v3, v0, :cond_a

    const-string v4, "NEED_ACCESS"

    goto :goto_4

    :cond_a
    throw v6

    :cond_b
    const-string v4, "SETTING_UP"

    goto :goto_4

    :cond_c
    const-string v4, "UNSPECIFIED"

    :cond_d
    :goto_4
    const/4 v0, -0x1

    if-eqz v3, :cond_e

    invoke-static {v3}, Ld2/fn;->X(I)I

    move-result v0

    :cond_e
    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld37/k3;

    invoke-direct {v1, v3, v9}, Ld37/k3;-><init>(ILe86/c1;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v4, v0, v8, v6}, Lf07/bs;->D(Ljava/lang/Object;Lp69/g;Lh9/m;I)V

    move/from16 v1, v26

    const/high16 v0, 0x20000

    invoke-static {v1, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Le00/hr;

    move-object/from16 v2, p5

    invoke-direct {v1, v2, v14}, Le00/hr;-><init>(Lp69/b;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    shr-int/lit8 v1, v26, 0x12

    and-int/lit8 v1, v1, 0xe

    move/from16 v2, p6

    invoke-static {v2, v0, v8, v1}, Ll01/b;->B(ZLp69/b;Lh9/m;I)V

    iget-object v0, v9, Le86/c1;->K5:Lp92/k;

    invoke-static {v0, v6, v8, v6, v7}, Lk26/b0;->BJ(Lp92/p;Ljava/lang/String;Lh9/m;II)Lp69/g;

    move-result-object v0

    iget-object v1, v9, Le86/c1;->K6:Lp92/k;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    new-instance v3, Le86/cp;

    invoke-direct {v3, v0, v6}, Le86/cp;-><init>(Lp69/g;B)V

    invoke-static {v8, v2, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v1, v0, v8, v6}, Li3/b;->K(Lp92/p;Lp69/j;Lh9/m;I)V

    invoke-static {v8}, Lk54/v;->C(Lh9/m;)Lm4/dm;

    move-result-object v3

    sget-object v0, Lp25/g;->D:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v13, :cond_f

    invoke-static {v6}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v10

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_f
    check-cast v10, Lh9/c6;

    invoke-interface {v10}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    if-nez v14, :cond_10

    const v0, -0x20eb3086

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_10
    const v0, -0x20eb3085

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Le73/m;

    const/4 v1, 0x5

    invoke-direct {v0, v10, v1}, Le73/m;-><init>(Lh9/c6;B)V

    invoke-static {v8, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lp69/b;

    move-object/from16 v23, v8

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x30

    const/16 v25, 0x3fc

    invoke-static/range {v14 .. v25}, Lg90/fg;->D(Ljava/lang/String;Lp69/b;Lp69/g;Lg90/fk;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLh9/m;II)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    :goto_5
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v13, :cond_11

    new-instance v14, Le85/c;

    invoke-direct {v14, v3, v10, v4, v7}, Le85/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11
    check-cast v14, Lp69/j;

    iget-object v0, v12, Le86/cg;->K:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld69/g9;

    if-nez v0, :cond_12

    const v0, -0x20e456d8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_12
    const v1, -0x20e456d7

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const v1, 0x7169940

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    const v1, 0x7f140cbe

    invoke-static {v1, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, v12, Le86/cg;->J:Ljava/lang/String;

    const v3, 0x7f142324

    invoke-static {v3, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v4, v5

    move/from16 v10, v26

    const/high16 v5, 0x20000

    invoke-static {v10, v5}, Lg51/r;->D(II)Z

    move-result v5

    or-int/2addr v4, v5

    new-instance v5, Le82/l;

    move-object/from16 v12, p5

    const/16 v10, 0x8

    invoke-direct {v5, v9, v0, v12, v10}, Le82/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v4, v5}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    move-object v5, v8

    invoke-static/range {v0 .. v6}, Ld71/hb;->F(Ld69/g9;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    :goto_6
    const/4 v0, 0x1

    invoke-static {v6, v8, v6, v0}, Ld5/t;->B0(ILh9/m;II)Ld5/dl;

    move-result-object v15

    new-instance v3, Lc13/q;

    invoke-direct {v3, v7}, Lc13/q;-><init>(I)V

    sget-object v0, Lk22/d;->B:Lh9/b7;

    iget-object v1, v9, Le86/c1;->K8:Lk22/k;

    invoke-virtual {v0, v1}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v0

    invoke-virtual {v3, v0}, Lc13/q;->B(Ljava/lang/Object;)V

    iget-object v0, v9, Le86/c1;->K3:Le86/bw;

    invoke-static {v0, v8}, Lg92/b2;->D(Lg92/b9;Lh9/m;)[Lh9/cs;

    move-result-object v0

    invoke-virtual {v3, v0}, Lc13/q;->C(Ljava/lang/Object;)V

    iget-object v0, v3, Lc13/q;->B:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    new-array v1, v1, [Lh9/cs;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lh9/cs;

    new-instance v10, Ld98/f0;

    move-object/from16 v11, v30

    move-object v12, v9

    move-object/from16 v13, p5

    move-object/from16 v16, p3

    move-object/from16 v17, p1

    move-object/from16 v18, p2

    move-object/from16 v19, v29

    move-object/from16 v20, v28

    move-object/from16 v21, v27

    invoke-direct/range {v10 .. v21}, Ld98/f0;-><init>(Le86/d7;Le86/c1;Lp69/b;Lp69/j;Ld5/dl;Lj6/w;Lp69/j;Lp69/g;Ld68/fr;Lp69/b;Lp69/b;)V

    const v1, -0x6dd9edc0

    invoke-static {v1, v10, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x30

    invoke-static {v0, v1, v8, v2}, Lh9/j;->D([Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_7

    :cond_13
    const v0, 0x59c6180b

    invoke-static {v0, v6, v8}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_14
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_7
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_15

    new-instance v31, Ld52/t;

    move-object/from16 p4, v9

    move/from16 p7, p8

    invoke-direct/range {v31 .. v39}, Ld52/t;-><init>(Ljava/lang/String;Lp69/j;Lp69/g;Lj6/w;Le86/c1;Lp69/b;ZI)V

    move-object/from16 v1, v31

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_15
    return-void
.end method

.method public static final D(Ljava/lang/String;Ljava/util/List;Lp69/b;Lg82/p;Lh9/m;I)V
    .locals 27

    move-object/from16 v7, p4

    check-cast v7, Lh9/bf;

    const v0, 0x10bede0c

    invoke-virtual {v7, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move-object/from16 v4, p0

    invoke-static {v7, v4, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p1

    invoke-static {v7, v6, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p2

    invoke-static {v7, v5, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v7, v2, v1, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v7, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const v0, -0x4c88cbc6

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v7, v1}, Lh9/bf;->Z(Z)V

    const/4 v15, 0x1

    goto :goto_0

    :cond_0
    const v0, -0x2380446d

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lh11/cd;->B:Lh9/b7;

    invoke-virtual {v7, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v15

    invoke-virtual {v7, v1}, Lh9/bf;->Z(Z)V

    :goto_0
    new-instance v9, Le04/b1;

    const/4 v0, 0x2

    invoke-direct {v9, v4, v6, v0}, Le04/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v11, Le86/cq;

    invoke-direct {v11, v5, v1}, Le86/cq;-><init>(Lp69/b;B)V

    shr-int/lit8 v0, v3, 0x3

    and-int/lit16 v0, v0, 0x380

    move-object v10, v2

    move-object/from16 v22, v7

    move/from16 v23, v0

    const/4 v8, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x7f71

    invoke-static/range {v8 .. v25}, Lg82/db;->C(Lj6/w;Lg82/p;Lg82/p;Lg82/p;FLe4/f2;Lh0/mm;ZILp69/j;Lg82/bx;ZZLo6/h;Lh9/m;III)V

    goto :goto_1

    :cond_1
    invoke-virtual {v7}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v7}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v26, Le16/c;

    move/from16 p4, p5

    const/16 p5, 0x1b

    invoke-direct/range {v26 .. v32}, Le16/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v26

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final F(Ljava/lang/String;Le0/fl;Lp69/j;Lh9/m;I)V
    .locals 36

    move-object/from16 v8, p3

    check-cast v8, Lh9/bf;

    const v0, -0x3ba731b3

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v1, p4

    invoke-static {v8, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    const/4 v13, 0x0

    invoke-static {v8, v2, v1, v13, v0}, Lg51/d;->GD(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v34

    move/from16 v0, v34

    invoke-static {v8, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v9, Lj6/c;->K2:Lj6/k;

    sget-object v7, Lj6/s;->CF:Lj6/s;

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-static {v7, v10}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-wide v1, v1, Lj93/x;->D3:J

    sget-object v3, Lk3/k;->C:Lk3/bw;

    invoke-static {v0, v1, v2, v3}, Ld5/t;->K(Lj6/w;JLk3/c1;)Lj6/w;

    move-result-object v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_0

    sget-object v3, Le86/cr;->CF:Le86/cr;

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v3, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    invoke-static {v4, v0, v3}, Ll8/bd;->C(Lj6/w;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Lj6/w;

    move-result-object v0

    sget-object v1, Lm4/cm;->N:Lh9/b0;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lo6/r;

    sget-object v2, Le0/ds;->CF:Le0/ds;

    move-object/from16 v1, p1

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/16 v6, 0x34

    invoke-static/range {v0 .. v6}, Le0/t;->P(Lj6/w;Le0/fl;Le0/ds;ZZLe0/cz;I)Lj6/w;

    move-result-object v4

    sget-object v0, Le4/f4;->B4:Ljava/util/WeakHashMap;

    invoke-static {v8}, Le4/cx;->F(Lh9/m;)Le4/f4;

    move-result-object v0

    iget-object v0, v0, Le4/f4;->J:Le4/f;

    invoke-static {v8}, Le4/cx;->F(Lh9/m;)Le4/f4;

    move-result-object v1

    iget-object v1, v1, Le4/f4;->C:Le4/f;

    new-instance v2, Le4/ds;

    invoke-direct {v2, v0, v1}, Le4/ds;-><init>(Le4/f2;Le4/f2;)V

    new-instance v0, Le4/cl;

    const/16 v1, 0x20

    invoke-direct {v0, v2, v1}, Le4/cl;-><init>(Le4/f2;I)V

    invoke-static {v4, v0}, Le4/q;->BM(Lj6/w;Le4/f2;)Lj6/w;

    move-result-object v0

    invoke-static {v0, v8}, Lh11/b1;->N(Lj6/w;Lh9/m;)Lj6/w;

    move-result-object v0

    sget-object v1, Le4/q;->D:Le4/j;

    const/16 v2, 0x30

    invoke-static {v1, v9, v8, v2}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v29, v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->BQ()J

    move-result-wide v11

    invoke-static {v7, v10}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    const/high16 v1, 0x41800000    # 16.0f

    const/high16 v2, 0x41000000    # 8.0f

    invoke-static {v0, v1, v2}, Le4/q;->B7(Lj6/w;FF)Lj6/w;

    move-result-object v10

    new-instance v21, Lo5/m;

    move-object/from16 v0, v21

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lo5/m;-><init>(I)V

    and-int/lit8 v0, v34, 0xe

    or-int/lit8 v31, v0, 0x30

    move-object/from16 v9, p0

    move-object/from16 v30, v8

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v32, 0x0

    const v33, 0x1fbf8

    invoke-static/range {v9 .. v33}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    const/4 v9, 0x1

    if-eqz p2, :cond_1

    const v0, -0x7e867f0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v1, v7

    const/high16 v2, 0x41800000    # 16.0f

    move v4, v2

    const/high16 v5, 0x41000000    # 8.0f

    const/4 v6, 0x2

    invoke-static/range {v1 .. v6}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v0

    sget-object v1, Lj6/c;->CF:Lj6/m;

    invoke-static {v1, v3}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    shr-int/lit8 v0, v34, 0x6

    and-int/lit8 v0, v0, 0xe

    move-object/from16 v1, p2

    invoke-static {v0, v1, v8, v9, v3}, Lh0/ct;->B2(ILp69/j;Lh9/bf;ZZ)V

    goto :goto_0

    :cond_1
    const v0, 0xadc8aff

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_0
    invoke-virtual {v8, v9}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_2
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v35, Le52/cn;

    move/from16 p3, p4

    const/16 p4, 0x1c

    invoke-direct/range {v35 .. v40}, Le52/cn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v35

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method

.method public static final G(Le86/d8;Ljava/lang/String;Lp69/j;Lg82/p;Lp69/b;Lp69/j;Lj6/w;Ljava/util/List;Lp69/b;Ljava/lang/String;Lp69/j;Lp69/j;Lp69/l;Lh9/m;III)V
    .locals 35

    move-object/from16 v8, p13

    check-cast v8, Lh9/bf;

    const v0, -0x58cc8f4c

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p14

    move-object/from16 v13, p0

    invoke-static {v8, v13, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    move/from16 v5, p16

    invoke-static {v8, v1, v3, v5, v0}, Lg51/d;->GD(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v5, v0}, Lg51/d;->DM(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v3, v5, v0}, Lg51/d;->HW(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v3, v5, v0}, Lg51/d;->H0(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v3, v5, v0}, Lg51/d;->G3(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v14

    and-int/lit16 v3, v5, 0x400

    if-eqz v3, :cond_0

    or-int/lit8 v11, p15, 0x6

    goto :goto_0

    :cond_0
    and-int/lit8 v0, p15, 0x6

    move/from16 v11, p15

    if-nez v0, :cond_2

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v11, 0x2

    if-eqz v0, :cond_1

    const/4 v11, 0x4

    :cond_1
    or-int v11, p15, v11

    :cond_2
    :goto_0
    and-int/lit8 v0, p15, 0x30

    if-nez v0, :cond_5

    and-int/lit16 v0, v5, 0x800

    if-nez v0, :cond_3

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x20

    if-nez v0, :cond_4

    :cond_3
    const/16 v1, 0x10

    :cond_4
    or-int/2addr v11, v1

    :cond_5
    and-int/lit16 v4, v5, 0x1000

    if-eqz v4, :cond_6

    or-int/lit16 v11, v11, 0x180

    goto :goto_1

    :cond_6
    move/from16 v0, p15

    and-int/lit16 v0, v0, 0x180

    if-nez v0, :cond_8

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_7

    const/16 v1, 0x100

    :cond_7
    or-int/2addr v11, v1

    :cond_8
    :goto_1
    const v0, 0x12492493

    and-int/2addr v0, v14

    const v1, 0x12492492

    if-ne v0, v1, :cond_9

    and-int/lit16 v0, v11, 0x93

    const/4 v1, 0x0

    const/16 v2, 0x92

    if-eq v0, v2, :cond_a

    :cond_9
    const/4 v1, 0x1

    :cond_a
    and-int/lit8 v0, v14, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_1f

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p14, 0x1

    const/4 v2, 0x3

    const/16 v12, 0xd

    const/4 v15, 0x0

    if-eqz v0, :cond_b

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_b

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int/lit16 v0, v5, 0x800

    if-eqz v0, :cond_11

    and-int/lit8 v11, v11, -0x71

    goto :goto_2

    :cond_b
    and-int/lit16 v0, v5, 0x80

    if-eqz v0, :cond_c

    sget-object p7, Lp52/b9;->CF:Lp52/b9;

    :cond_c
    and-int/lit16 v0, v5, 0x100

    if-eqz v0, :cond_d

    const/16 p8, 0x0

    :cond_d
    and-int/lit16 v0, v5, 0x200

    if-eqz v0, :cond_e

    const/16 p9, 0x0

    :cond_e
    if-eqz v3, :cond_f

    new-instance v0, Le74/b;

    invoke-direct {v0, v12}, Le74/b;-><init>(B)V

    invoke-static {v8, v15, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p10

    check-cast p10, Lp69/j;

    :cond_f
    and-int/lit16 v0, v5, 0x800

    if-eqz v0, :cond_10

    new-instance p11, Le86/cl;

    move-object/from16 v0, p11

    invoke-direct {v0, v2}, Le86/cl;-><init>(B)V

    and-int/lit8 v11, v11, -0x71

    :cond_10
    if-eqz v4, :cond_11

    sget-object p12, Ld72/pf;->C:Li9/d;

    if-nez p12, :cond_11

    new-instance v0, Ld48/bh;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Ld48/bh;-><init>(B)V

    new-instance p12, Li9/d;

    move-object/from16 v1, p12

    const v3, 0x6d111444

    invoke-direct {v1, v3, v0, v15}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object p12, Ld72/pf;->C:Li9/d;

    :cond_11
    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B0()V

    new-instance v0, Lk56/lp;

    invoke-direct {v0, v15}, Lk56/lp;-><init>(Z)V

    invoke-static {v0, v8, v15, v15}, Lk56/q;->F(Lk56/lr;Lh9/m;II)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v31

    sget-object v9, Lh9/l;->B:Lh9/bs;

    move-object/from16 v0, v31

    if-ne v0, v9, :cond_12

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v31

    move-object/from16 v0, v31

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_12
    check-cast v31, Lp90/b8;

    invoke-interface/range {p0 .. p0}, Le86/d8;->F()Le86/d7;

    move-result-object v16

    const-class v0, Lg36/r;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg36/r;

    invoke-static {v8}, Lk67/bc_;->B7(Lh9/m;)Lh9/cj;

    move-result-object v0

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_13

    const v0, 0x5a3dad0e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, -0x57e52398

    invoke-virtual {v8, v0, v13}, Lh9/bf;->C8(ILjava/lang/Object;)V

    const/4 v0, 0x4

    invoke-static {v14, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le82/b3;

    invoke-direct {v1, v13, v3, v2}, Le82/b3;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v15}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_3
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_13
    const v0, 0x5b41ebee

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_3

    :goto_4
    const v0, 0x7f141303

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v18

    sget-object v6, Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$Closed;

    new-instance v0, Le85/h;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Le85/h;-><init>(B)V

    invoke-static {v8, v15, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    invoke-interface/range {p0 .. p0}, Le86/d8;->C5()Z

    move-result v0

    if-nez v0, :cond_14

    const/4 v4, 0x0

    :cond_14
    const-class v0, Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_15

    new-instance v7, Ld98/bf4;

    invoke-direct {v7, v6, v12}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_15
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v10

    const/4 v2, 0x3

    invoke-static {v10, v15, v8, v15, v2}, Li36/bj;->V(Ll08/j;Lp69/g;Lh9/m;II)V

    sget-object v0, Lm4/cm;->F:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v32

    check-cast v32, Lm4/cg;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld56/br;

    invoke-direct {v1, v10, v12}, Ld56/br;-><init>(Ll08/j;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lp69/g;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld56/bt;

    invoke-direct {v1, v10, v2}, Ld56/bt;-><init>(Ll08/j;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/j;

    const/4 v0, 0x4

    invoke-static {v14, v0}, Lg51/r;->D(II)Z

    move-result v19

    new-instance v0, Le76/l;

    const-string v4, ""

    const-string v5, "9769a7404d99"

    move-object v2, v13

    const/4 v1, 0x1

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x10

    invoke-direct/range {v0 .. v7}, Le76/l;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    move/from16 v1, v19

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp70/m;

    check-cast v0, Lp69/g;

    move-object/from16 v1, v17

    move-object/from16 v3, p5

    invoke-static {v3, v12, v1, v0, v8}, Ld98/cz;->D1(Lp69/j;Lp69/g;Lp69/j;Lp69/g;Lh9/m;)Lh99/f;

    move-result-object v5

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v23

    move-object/from16 v0, v23

    if-ne v0, v9, :cond_16

    invoke-static {v8}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v23

    :cond_16
    check-cast v23, Lh0/jh;

    const/4 v0, 0x3

    invoke-static {v15, v15, v8, v15, v0}, Le6/bc_;->B(IILh9/m;II)Le6/b8;

    move-result-object v21

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_17

    new-instance v0, Ld98/d45;

    invoke-direct {v0}, Ld98/d45;-><init>()V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_17
    check-cast v0, Ld98/d45;

    new-array v1, v15, [Ljava/lang/Object;

    sget-object v3, Le86/bm;->D:Lj3/n;

    new-instance v4, Le85/h;

    const/4 v6, 0x7

    invoke-direct {v4, v6}, Le85/h;-><init>(B)V

    invoke-static {v8, v15, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    const/16 v6, 0x180

    invoke-static {v1, v3, v4, v8, v6}, Lj3/b;->G([Ljava/lang/Object;Lj3/m;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Le86/bm;

    move-object/from16 v1, v16

    instance-of v1, v1, Le86/d5;

    const/4 v4, 0x0

    if-eqz v1, :cond_18

    move-object/from16 v4, v16

    check-cast v4, Le86/d5;

    :cond_18
    const/4 v12, 0x0

    if-eqz v4, :cond_19

    iget-object v12, v4, Le86/d5;->C:Lf91/j;

    :cond_19
    if-nez v12, :cond_1a

    const v1, 0x5b5bfafb

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v4, 0x0

    goto :goto_5

    :cond_1a
    const v1, 0x5b5bfafc

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    shr-int/lit8 v1, v11, 0x3

    and-int/lit8 v1, v1, 0xe

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v4, p11

    invoke-interface {v4, v8, v1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lk15/p;

    and-int/lit8 v1, v14, 0xe

    or-int/lit8 v1, v1, 0x40

    shl-int/lit8 v6, v11, 0x6

    and-int/lit16 v6, v6, 0x380

    or-int/2addr v1, v6

    move-object/from16 v6, p10

    invoke-static {v13, v4, v6, v8, v1}, Lcom/anthropic/claude/chat/share/k;->K(Le86/d8;Lk15/p;Lp69/j;Lh9/m;I)Le86/bv;

    move-result-object v4

    const-class v1, Le99/w;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Le99/w;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v9, :cond_1b

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v11

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1b
    check-cast v11, Lp90/b8;

    invoke-static {v4, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v6

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_1c

    if-ne v4, v9, :cond_1d

    :cond_1c
    new-instance v1, Lcom/anthropic/claude/chat/share/f;

    move-object v4, v10

    move-object v7, v11

    invoke-direct/range {v1 .. v7}, Lcom/anthropic/claude/chat/share/f;-><init>(Le86/d8;Le86/bm;Ll08/j;Lh99/f;Lh9/c6;Lp90/b8;)V

    invoke-virtual {v13, v1, v12, v11}, Le99/w;->B(Lf00/v;Lf91/j;Lp90/b8;)Le99/t;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1d
    check-cast v4, Le99/t;

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_5
    invoke-static {v8}, Lh14/d2;->C(Lh9/m;)Lh14/cx;

    move-result-object v24

    sget-object v1, Lk43/b;->B:Lh9/b7;

    invoke-interface/range {p0 .. p0}, Le86/d8;->R()Lp92/p;

    move-result-object v2

    invoke-virtual {v1, v2}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v6

    sget-object v1, Lh14/d2;->B:Lh9/b7;

    move-object/from16 v2, v24

    invoke-virtual {v1, v2}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v7

    sget-object v9, Lj93/d8;->F:Lh9/b7;

    invoke-interface/range {p0 .. p0}, Le86/d8;->N()Lb09/t;

    move-result-object v3

    iget-object v1, v3, Lb09/t;->CJ:Ljava/lang/Object;

    check-cast v1, Lp51/p;

    invoke-virtual {v1}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1e

    iget-object v1, v3, Lb09/t;->CF:Ljava/lang/Object;

    check-cast v1, Le52/fk;

    check-cast v1, Lj22/v;

    invoke-virtual {v1}, Lj22/v;->C()Z

    move-result v1

    if-nez v1, :cond_1e

    const v1, -0x57e3fa92

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v1

    iget-object v1, v1, Lj93/b9;->M:Lp51/p;

    invoke-virtual {v1}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj93/b9;

    :goto_6
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_7

    :cond_1e
    const v1, -0x57e3f528

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v1

    goto :goto_6

    :goto_7
    invoke-virtual {v9, v1}, Lh9/b7;->B(Ljava/lang/Object;)Lh9/cs;

    move-result-object v1

    filled-new-array {v6, v7, v1}, [Lh9/cs;

    move-result-object v1

    new-instance v9, Le86/ch;

    move-object/from16 v11, p0

    move-object/from16 v12, p5

    move-object/from16 v13, p6

    move-object/from16 v14, v16

    move-object/from16 v15, v18

    move-object/from16 v16, p7

    move-object/from16 v17, p4

    move-object/from16 v18, p3

    move-object/from16 v19, p1

    move-object/from16 v20, v4

    move-object/from16 v22, p2

    move-object/from16 v25, p12

    move-object/from16 v26, p11

    move-object/from16 v27, p10

    move-object/from16 v28, v0

    move-object/from16 v29, p8

    move-object/from16 v30, p9

    move-object/from16 v33, v5

    invoke-direct/range {v9 .. v33}, Le86/ch;-><init>(Ll08/j;Le86/d8;Lp69/j;Lj6/w;Le86/d7;Ljava/lang/String;Ljava/util/List;Lp69/b;Lg82/p;Ljava/lang/String;Le99/t;Le6/b8;Lp69/j;Lh0/jh;Lh14/cx;Lp69/l;Lp69/j;Lp69/j;Ld98/d45;Lp69/b;Ljava/lang/String;Lp90/b8;Lm4/cg;Lh99/f;)V

    const v0, -0x1d52ec0c

    invoke-static {v0, v9, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/16 v2, 0x30

    invoke-static {v1, v0, v8, v2}, Lh9/j;->D([Lh9/cs;Lp69/j;Lh9/m;I)V

    goto :goto_8

    :cond_1f
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_8
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_20

    new-instance v34, Le86/cj;

    move/from16 p13, p14

    move/from16 p14, p15

    move/from16 p15, p16

    invoke-direct/range {v34 .. v50}, Le86/cj;-><init>(Le86/d8;Ljava/lang/String;Lp69/j;Lg82/p;Lp69/b;Lp69/j;Lj6/w;Ljava/util/List;Lp69/b;Ljava/lang/String;Lp69/j;Lp69/j;Lp69/l;III)V

    move-object/from16 v1, v34

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_20
    return-void
.end method

.method public static final H(Lg59/m;)V
    .locals 3

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "function"

    invoke-static {v0, p0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object p0

    filled-new-array {p0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    const-string v2, "Unsupported in a shared chat"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-void
.end method

.method public static final J(Lp69/g;Lp69/g;Lp69/j;Le00/kf;Le86/bx;Ld98/ld;)Lk15/p;
    .locals 50

    new-instance v0, Lk15/p;

    new-instance v4, Le85/h;

    const/16 v1, 0x8

    invoke-direct {v4, v1}, Le85/h;-><init>(B)V

    new-instance v7, Le85/b3;

    invoke-direct {v7, v1}, Le85/b3;-><init>(B)V

    new-instance v8, Le85/b3;

    const/16 v1, 0x9

    invoke-direct {v8, v1}, Le85/b3;-><init>(B)V

    new-instance v9, Le85/b3;

    const/16 v1, 0xa

    invoke-direct {v9, v1}, Le85/b3;-><init>(B)V

    new-instance v10, Le85/b3;

    const/16 v1, 0xb

    invoke-direct {v10, v1}, Le85/b3;-><init>(B)V

    new-instance v11, Ld37/db;

    const/16 v1, 0x1a

    invoke-direct {v11, v1}, Ld37/db;-><init>(B)V

    new-instance v12, Lc26/b5;

    const/16 v2, 0xd

    invoke-direct {v12, v2}, Lc26/b5;-><init>(B)V

    new-instance v13, Ld37/db;

    invoke-direct {v13, v1}, Ld37/db;-><init>(B)V

    new-instance v14, Ld3/dd;

    const/16 v1, 0x14

    invoke-direct {v14, v1}, Ld3/dd;-><init>(B)V

    new-instance v20, Le85/b3;

    move-object/from16 v1, v20

    const/16 v2, 0xc

    invoke-direct {v1, v2}, Le85/b3;-><init>(B)V

    sget-object v30, Le86/b8;->CK:Le86/b8;

    const-string v1, ""

    move-object/from16 v3, p0

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    move-object/from16 v15, p1

    move-object/from16 v24, p4

    move-object/from16 v36, p5

    const/4 v2, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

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

    const v48, 0x79f78000

    const v49, 0x3fffbf

    invoke-direct/range {v0 .. v49}, Lk15/p;-><init>(Ljava/lang/String;Lp92/k;Lp69/g;Lp69/b;Lp69/j;Lp69/k;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/b;Lp69/b;Lp69/b;Lp69/g;Lp69/g;Le54/d1;Le32/fm;Le54/d1;Ld98/dj7;Lp69/g;Le54/b2;Ld98/dj7;Le54/b2;Lp69/g;Lp69/g;Le54/d1;Ld98/c32;Le54/d1;Le54/d1;Lp69/g;Le54/d1;Lg12/s;Le54/b2;Ld98/kn;Lk16/r;Lp69/k;Ljava/lang/String;Lj7/c;Lk12/f;Le54/d4;Le54/d6;Ld54/b96;Lk09/np;Le54/cj;Le54/d1;Le38/cc;ZII)V

    return-object v0
.end method

.method public static final K(Le86/d8;Lk15/p;Lp69/j;Lh9/m;I)Le86/bv;
    .locals 5

    invoke-interface {p0}, Le86/d8;->MB()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lh9/bf;

    const v1, -0x12196500

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    const-class v1, Le44/b9;

    invoke-static {v1, v0}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Le44/b9;

    invoke-virtual {v0, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    move-object v0, p3

    check-cast v0, Lh9/bf;

    const v1, -0x3112c1a9

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v0, v2}, Lh9/bf;->Z(Z)V

    const/4 v4, 0x0

    :goto_0
    and-int/lit8 v0, p4, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x4

    const/4 v3, 0x1

    if-le v0, v1, :cond_1

    move-object v0, p3

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    and-int/lit8 v0, p4, 0x6

    if-eq v0, v1, :cond_2

    const/4 v3, 0x0

    :cond_2
    and-int/lit8 v0, p4, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-le v0, v2, :cond_3

    move-object v0, p3

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    and-int/lit8 v0, p4, 0x30

    if-eq v0, v2, :cond_4

    const/4 v1, 0x0

    :cond_4
    or-int/2addr v3, v1

    and-int/lit16 v0, p4, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/4 v1, 0x1

    const/16 v2, 0x100

    if-le v0, v2, :cond_5

    move-object v0, p3

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    :cond_5
    and-int/lit16 v0, p4, 0x180

    if-eq v0, v2, :cond_6

    const/4 v1, 0x0

    :cond_6
    or-int/2addr v1, v3

    check-cast p3, Lh9/bf;

    invoke-virtual {p3, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_7

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_8

    :cond_7
    new-instance v3, Le86/bv;

    invoke-interface {p0}, Le86/d8;->MB()Z

    move-result p0

    invoke-direct {v3, p1, p2, p0, v4}, Le86/bv;-><init>(Lk15/p;Lp69/j;ZLe44/b9;)V

    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v3, Le86/bv;

    return-object v3
.end method
