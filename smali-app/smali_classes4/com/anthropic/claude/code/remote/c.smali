.class public abstract Lcom/anthropic/claude/code/remote/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lj6/w;Lp69/b;ZLh9/m;II)V
    .locals 32

    move-object/from16 v7, p3

    check-cast v7, Lh9/bf;

    const v0, -0x153f8c22

    invoke-virtual {v7, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p5, 0x6

    move/from16 v1, p5

    if-nez v0, :cond_1

    invoke-static/range {p4 .. p4}, Ld2/fn;->X(I)I

    move-result v0

    invoke-virtual {v7, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v1, 0x4

    :cond_0
    or-int v1, v1, p5

    :cond_1
    move/from16 v0, p2

    move/from16 v4, p5

    invoke-static {v7, v0, v4, v1}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v7, v1, v4, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p0

    const/4 v2, 0x0

    invoke-static {v7, v3, v4, v2, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {v7, v0}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-static {v7}, Lh12/c;->F(Lh9/m;)Le4/d3;

    move-result-object v15

    and-int/lit8 v0, v0, 0xe

    or-int/lit8 v0, v0, 0x30

    move/from16 v1, p4

    invoke-static {v1, v7, v0}, Lh12/c;->N(ILh9/m;I)Lh13/p;

    move-result-object v0

    invoke-static {v3, v0, v2}, Lh13/t;->G(Lj6/w;Lh13/p;F)Lj6/w;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v2, v7, v2, v1}, Lh13/t;->J(Lj6/w;Le2/r;Lh9/m;II)Lj6/w;

    move-result-object v0

    new-instance v3, Ln1/r;

    invoke-direct {v3, v2}, Ln1/r;-><init>(I)V

    move/from16 v1, p2

    move-object/from16 v5, p1

    const/4 v4, 0x0

    const/16 v6, 0xa

    invoke-static/range {v0 .. v6}, Lk56/cr;->N(Lj6/w;ZLjava/lang/String;Ln1/r;Le2/s;Lp69/b;I)Lj6/w;

    move-result-object v10

    sget-object v8, Lf16/xl;->BD:Li9/d;

    if-nez v8, :cond_2

    new-instance v0, Lf16/zz;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Lf16/zz;-><init>(B)V

    new-instance v8, Li9/d;

    const v1, 0x51e8f2d5

    invoke-direct {v8, v1, v0, v2}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v8, Lf16/xl;->BD:Li9/d;

    :cond_2
    sget-object v9, Lf16/xl;->BF:Li9/d;

    if-nez v9, :cond_3

    new-instance v0, Lf16/zz;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lf16/zz;-><init>(B)V

    new-instance v9, Li9/d;

    const v1, 0x28082fd6

    invoke-direct {v9, v1, v0, v2}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v9, Lf16/xl;->BF:Li9/d;

    :cond_3
    move-object/from16 v24, v7

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x36

    const/16 v26, 0x0

    const/16 v27, 0x7fb8

    invoke-static/range {v8 .. v27}, Lh13/t;->B(Lp69/j;Li9/d;Lj6/w;Lp69/j;Lp69/j;JLe4/cz;FLj6/f;FFLh01/b3;ZLp69/b;Lp69/k;Lh9/m;III)V

    goto :goto_0

    :cond_4
    invoke-virtual {v7}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v7}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v28, Le80/h;

    move/from16 v30, p4

    move/from16 v31, p5

    const/16 v29, 0x1

    invoke-direct/range {v28 .. v34}, Le80/h;-><init>(BIILj6/w;Lp69/b;Z)V

    move-object/from16 v1, v28

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final C(Le4/cz;Lp69/b;Lh9/m;I)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v14, p1

    move/from16 v1, p3

    move-object/from16 v15, p2

    check-cast v15, Lh9/bf;

    const v2, 0x4b0b3c12    # 9124882.0f

    invoke-virtual {v15, v2}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {v15, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v2

    invoke-static {v15, v14, v1, v2}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v2

    invoke-static {v15, v2}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v3

    if-eqz v3, :cond_1

    const v3, 0x7f140eb4

    invoke-static {v3, v15}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v3

    sget-object v5, Lg86/bp;->CH:Lg86/bp;

    sget-object v4, Lj6/s;->CF:Lj6/s;

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v4, v6}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v4

    invoke-static {v4, v0}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v4

    const/high16 v6, 0x41000000    # 8.0f

    const/4 v7, 0x0

    const/4 v8, 0x1

    invoke-static {v4, v7, v6, v8}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v4

    sget-object v6, Lf16/xl;->BG:Li9/d;

    if-nez v6, :cond_0

    new-instance v6, Lf16/zz;

    const/4 v7, 0x3

    invoke-direct {v6, v7}, Lf16/zz;-><init>(B)V

    new-instance v7, Li9/d;

    const v8, 0x4c8b1c90    # 7.2934528E7f

    const/4 v9, 0x0

    invoke-direct {v7, v8, v6, v9}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v7, Lf16/xl;->BG:Li9/d;

    move-object v6, v7

    :cond_0
    shl-int/lit8 v2, v2, 0x6

    and-int/lit16 v2, v2, 0x1c00

    const/16 v18, 0x1fe4

    move-object v1, v3

    const/4 v3, 0x0

    move/from16 v17, v2

    move-object v2, v4

    move-object v4, v6

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x6c00

    invoke-static/range {v1 .. v18}, Lg86/w;->C(Ljava/lang/String;Lj6/w;ZLp69/j;Lg86/bt;Lg86/b8;Ljava/lang/String;Lp69/b;Lj6/w;ILjava/lang/String;Ljava/lang/String;Lo1/c;Lp69/b;Lh9/m;III)V

    goto :goto_0

    :cond_1
    invoke-virtual {v15}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v15}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v1

    if-eqz v1, :cond_2

    new-instance v2, Lf16/c46;

    move/from16 v3, p3

    invoke-direct {v2, v0, v14, v3}, Lf16/c46;-><init>(Le4/cz;Lp69/b;I)V

    iput-object v2, v1, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final D(Lf33/b51;IZLjava/lang/String;Ljava/lang/String;Lp69/b;Lj6/w;Lh9/m;I)V
    .locals 32

    move-object/from16 v7, p7

    check-cast v7, Lh9/bf;

    const v0, -0x7ad4e6e3

    invoke-virtual {v7, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p8

    move-object/from16 v4, p0

    invoke-static {v7, v4, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v2

    and-int/lit8 v0, p8, 0x30

    if-nez v0, :cond_1

    invoke-static/range {p1 .. p1}, Ld2/fn;->X(I)I

    move-result v0

    invoke-virtual {v7, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_0

    const/16 v1, 0x20

    :cond_0
    or-int/2addr v2, v1

    :cond_1
    move/from16 v10, p2

    invoke-static {v7, v10, v3, v2}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v5, p3

    invoke-static {v7, v5, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p4

    invoke-static {v7, v6, v3, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v11, p5

    invoke-static {v7, v11, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v8, p6

    const/4 v9, 0x0

    invoke-static {v7, v8, v3, v9, v0}, Lg51/d;->DM(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v7, v3}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_8

    iget-boolean v0, v4, Lf33/b51;->D:Z

    if-eqz v0, :cond_2

    const v0, -0x19369988

    const v1, 0x7f14176b

    invoke-static {v7, v0, v1, v7, v9}, Ld37/b5;->Q(Lh9/bf;IILh9/bf;Z)Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_2
    const v0, -0xd9b96dd

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v4, Lf33/b51;->C:Lf33/sb;

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    iget-object v2, v0, Lf33/sb;->JX:Ljava/lang/String;

    :cond_3
    if-nez v2, :cond_4

    const v0, -0x19368dbe

    const v1, 0x7f140eb2

    invoke-static {v7, v0, v1, v7, v9}, Ld37/b5;->Q(Lh9/bf;IILh9/bf;Z)Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_4
    const v0, -0x19369141

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v7, v9}, Lh9/bf;->Z(Z)V

    :goto_0
    invoke-virtual {v7, v9}, Lh9/bf;->Z(Z)V

    :goto_1
    iget-boolean v0, v4, Lf33/b51;->G:Z

    if-eqz v0, :cond_5

    const v0, -0xd84281f

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld54/bd5;

    const/16 v1, 0x14

    invoke-direct {v0, v4, v10, v11, v1}, Ld54/bd5;-><init>(Ljava/lang/Object;ZLjava/lang/Object;B)V

    const v1, 0x6645d3cf

    invoke-static {v1, v0, v7}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v15

    invoke-virtual {v7, v9}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_5
    iget-boolean v0, v4, Lf33/b51;->F:Z

    if-eqz v0, :cond_6

    const v0, -0xd7c1afc

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Lf15/r0;

    const/16 v1, 0xb

    invoke-direct {v0, v4, v1}, Lf15/r0;-><init>(Ljava/lang/Object;B)V

    const v1, -0x5bba5b7a

    invoke-static {v1, v0, v7}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v15

    invoke-virtual {v7, v9}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_6
    const v0, -0xd79e4e0

    invoke-virtual {v7, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v7, v9}, Lh9/bf;->Z(Z)V

    const/4 v15, 0x0

    :goto_2
    invoke-static {v7}, Lf36/fw;->C3(Lh9/m;)Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v23, Lh01/b1;

    move-object/from16 v0, v23

    const/4 v1, 0x2

    invoke-direct {v0, v1, v1}, Lh01/b1;-><init>(II)V

    goto :goto_3

    :cond_7
    sget-object v23, Lh01/b2;->CH:Lh01/b2;

    :goto_3
    invoke-static {v7}, Lh12/c;->F(Lh9/m;)Le4/d3;

    move-result-object v18

    shr-int/lit8 v0, v3, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit8 v0, v0, 0x30

    move/from16 v1, p1

    invoke-static {v1, v7, v0}, Lh12/c;->N(ILh9/m;I)Lh13/p;

    move-result-object v0

    invoke-static {v8, v0, v9}, Lh13/t;->G(Lj6/w;Lh13/p;F)Lj6/w;

    move-result-object v13

    new-instance v0, Lf15/ss;

    const/16 v1, 0x11

    invoke-direct {v0, v4, v5, v6, v1}, Lf15/ss;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x4ee00f94

    invoke-static {v1, v0, v7}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v11

    new-instance v0, Lf16/pp;

    const/4 v1, 0x6

    invoke-direct {v0, v2, v1}, Lf16/pp;-><init>(Ljava/lang/String;B)V

    const v1, 0x341b115

    invoke-static {v1, v0, v7}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v12

    move-object/from16 v27, v7

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v28, 0x36

    const/16 v29, 0x0

    const/16 v30, 0x77a8

    invoke-static/range {v11 .. v30}, Lh13/t;->B(Lp69/j;Li9/d;Lj6/w;Lp69/j;Lp69/j;JLe4/cz;FLj6/f;FFLh01/b3;ZLp69/b;Lp69/k;Lh9/m;III)V

    goto :goto_4

    :cond_8
    invoke-virtual {v7}, Lh9/bf;->C4()V

    :goto_4
    invoke-virtual {v7}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_9

    new-instance v31, Le33/b0;

    move/from16 p7, p8

    invoke-direct/range {v31 .. v39}, Le33/b0;-><init>(Lf33/b51;IZLjava/lang/String;Ljava/lang/String;Lp69/b;Lj6/w;I)V

    move-object/from16 v1, v31

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_9
    return-void
.end method

.method public static final F(Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;Lh14/fw;Lp69/b;Lp69/g;Le6/b8;Ljava/lang/String;Lh9/m;I)V
    .locals 21

    move-object/from16 v8, p10

    check-cast v8, Lh9/bf;

    const v0, 0x59582814

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v4, p11

    move-object/from16 v5, p0

    invoke-static {v8, v5, v4, v4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p1

    invoke-static {v8, v1, v4, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v0

    move/from16 v1, p2

    invoke-static {v8, v1, v4, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v4, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v4, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p5

    invoke-static {v8, v3, v4, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    const/4 v2, 0x0

    invoke-static {v8, v1, v4, v2, v0}, Lg51/d;->FG(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v4, v2, v0}, Lg51/d;->G3(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v9

    invoke-static {v8, v9}, Lg51/d;->J4(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p11, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->C4()V

    :cond_0
    invoke-virtual {v8}, Lh9/bf;->B0()V

    const/4 v14, 0x1

    if-nez p6, :cond_1

    const/4 v14, 0x0

    :cond_1
    iget v0, v3, Lh14/fw;->D:F

    iget v1, v3, Lh14/fw;->C:F

    const/4 v3, 0x5

    invoke-static {v2, v0, v2, v1, v3}, Le4/q;->D(FFFFI)Le4/d3;

    move-result-object v2

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    const/high16 v1, 0x100000

    invoke-static {v9, v1}, Lg51/r;->D(II)Z

    move-result v3

    and-int/lit8 v1, v9, 0xe

    const/4 v4, 0x4

    if-eq v1, v4, :cond_2

    and-int/lit8 v1, v9, 0x8

    const/4 v4, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    :cond_2
    const/4 v4, 0x1

    :cond_3
    or-int/2addr v3, v4

    invoke-virtual {v8, v14}, Lh9/bf;->J(I)Z

    move-result v1

    or-int/2addr v1, v3

    const/16 v3, 0x900

    invoke-static {v9, v3}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v1, v3

    const v3, 0x804000

    invoke-static {v9, v3}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v1, v3

    const v3, 0x20000020

    invoke-static {v9, v3}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v1, v3

    new-instance v10, Lf16/c48;

    move-object/from16 v11, p6

    move-object v12, v5

    move/from16 v13, p1

    move/from16 v15, p2

    move-object/from16 v16, p3

    move-object/from16 v17, p4

    move-object/from16 v18, p7

    move-object/from16 v19, p9

    invoke-direct/range {v10 .. v19}, Lf16/c48;-><init>(Lp69/b;Ljava/util/List;ZIZLjava/lang/String;Ljava/lang/String;Lp69/g;Ljava/lang/String;)V

    invoke-static {v8, v1, v10}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    shr-int/lit8 v1, v9, 0x15

    and-int/lit8 v1, v1, 0x70

    or-int/lit8 v9, v1, 0x6

    move-object/from16 v1, p8

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v10, 0x78

    invoke-static/range {v0 .. v10}, Lh14/dv;->F(Lj6/w;Le6/b8;Le4/cz;Le4/p;Lj6/d;IILp69/g;Lh9/m;II)V

    goto :goto_0

    :cond_4
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v20, Ld56/h;

    move/from16 p10, p11

    invoke-direct/range {v20 .. v31}, Ld56/h;-><init>(Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;Lh14/fw;Lp69/b;Lp69/g;Le6/b8;Ljava/lang/String;I)V

    move-object/from16 v1, v20

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final G(Lf16/c45;Lh14/fw;Lg66/bg;Lk61/b8;Lh9/m;II)V
    .locals 8

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x101e6c34

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p4, p0, p5, p5}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p4, p1, p5, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p4, p2, p5, p6, v0}, Lg51/d;->BH(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p4, p3, p5, p6, v0}, Lg51/d;->C0(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-static {p4, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_5

    .line 30
    .line 31
    invoke-virtual {p4}, Lh9/bf;->C6()V

    .line 32
    .line 33
    .line 34
    and-int/lit8 v0, p5, 0x1

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p4}, Lh9/bf;->BC()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 45
    .line 46
    .line 47
    and-int/lit8 v0, p6, 0x4

    .line 48
    .line 49
    if-eqz v0, :cond_0

    .line 50
    .line 51
    and-int/lit16 v3, v3, -0x381

    .line 52
    .line 53
    :cond_0
    :goto_0
    and-int/lit16 v4, v3, -0x1c01

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    and-int/lit8 v0, p6, 0x4

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    const-class v0, Lg66/bg;

    .line 61
    .line 62
    invoke-static {v0, p4}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, Lg66/bg;

    .line 67
    .line 68
    and-int/lit16 v3, v3, -0x381

    .line 69
    .line 70
    :cond_2
    invoke-static {p4}, Lk61/b9;->B(Lh9/m;)Lk61/b8;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    goto :goto_0

    .line 75
    :goto_1
    invoke-virtual {p4}, Lh9/bf;->B0()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    if-ne v3, v0, :cond_3

    .line 86
    .line 87
    invoke-static {v5}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    check-cast v3, Lh9/c6;

    .line 95
    .line 96
    const/4 v0, 0x4

    .line 97
    invoke-static {v4, v0}, Lg51/r;->D(II)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    or-int/2addr v0, v1

    .line 106
    new-instance v1, Lf15/ss;

    .line 107
    .line 108
    const/16 v2, 0x12

    .line 109
    .line 110
    invoke-direct {v1, p0, p3, v3, v2}, Lf15/ss;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 111
    .line 112
    .line 113
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    check-cast v2, Lp69/j;

    .line 118
    .line 119
    sget-object v0, Lj6/s;->CF:Lj6/s;

    .line 120
    .line 121
    const/high16 v1, 0x3f800000    # 1.0f

    .line 122
    .line 123
    invoke-static {v0, v1}, Le4/dn;->W(Lj6/w;F)Lj6/w;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    new-instance v1, Lf16/hd;

    .line 128
    .line 129
    const/16 v6, 0xf

    .line 130
    .line 131
    invoke-direct {v1, v3, v6}, Lf16/hd;-><init>(Lh9/c6;B)V

    .line 132
    .line 133
    .line 134
    invoke-static {p4, v5, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    check-cast v1, Lp69/g;

    .line 139
    .line 140
    invoke-static {v0, v5, v1}, Ln1/x;->C(Lj6/w;ZLp69/g;)Lj6/w;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-static {v0, p4, v5}, Le4/z;->B(Lj6/w;Lh9/m;I)V

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lf16/c45;->J:Lh9/cj;

    .line 148
    .line 149
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    check-cast v0, Lf33/c;

    .line 154
    .line 155
    invoke-virtual {p2}, Lg66/bg;->G()Lc78/ds;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-static {v1, p4}, Li94/c2;->BW(Lc78/ds;Lh9/m;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    and-int/lit8 v3, v4, 0xe

    .line 164
    .line 165
    invoke-static {p0, p4, v3}, Lcom/anthropic/claude/code/remote/c;->M(Lf16/c45;Lh9/m;I)Lp69/b;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    iget-object v5, p0, Lf16/c45;->C:Lb08/bm;

    .line 170
    .line 171
    invoke-virtual {v5}, Lb08/bm;->M()Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-nez v5, :cond_4

    .line 176
    .line 177
    const/4 v3, 0x0

    .line 178
    :cond_4
    shl-int/lit8 v6, v4, 0x9

    .line 179
    .line 180
    const v4, 0xe000

    .line 181
    .line 182
    .line 183
    and-int/2addr v6, v4

    .line 184
    move-object v4, p1

    .line 185
    move-object v5, p4

    .line 186
    invoke-static/range {v0 .. v6}, Lf16/bg3;->B0(Lf33/c;Ljava/lang/String;Lp69/j;Lp69/b;Lh14/fw;Lh9/m;I)V

    .line 187
    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_5
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 191
    .line 192
    .line 193
    :goto_2
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    if-eqz v0, :cond_6

    .line 198
    .line 199
    new-instance v7, Ld56/bn;

    .line 200
    .line 201
    move p4, p5

    .line 202
    move p5, p6

    .line 203
    const/16 p6, 0x11

    .line 204
    .line 205
    invoke-direct/range {v7 .. v14}, Ld56/bn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIB)V

    .line 206
    .line 207
    .line 208
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 209
    .line 210
    :cond_6
    return-void
.end method

.method public static final H(Lf16/c45;Lh14/fw;Lp69/b;Le6/b8;Lf33/bx9;Lh9/m;II)V
    .locals 39

    move-object/from16 v5, p5

    check-cast v5, Lh9/bf;

    const v0, 0x2d8f00df

    invoke-virtual {v5, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p6

    move-object/from16 v7, p0

    invoke-static {v5, v7, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v5, v2, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v5, v2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p7

    move-object/from16 v3, p3

    invoke-static {v5, v3, v1, v2, v0}, Lg51/d;->C0(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v3, p4

    invoke-static {v5, v3, v1, v2, v0}, Lg51/d;->CH(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v8

    invoke-static {v5, v8}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {v5}, Lh9/bf;->C6()V

    and-int/lit8 v0, p6, 0x1

    const/4 v4, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v5}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {v5}, Lh9/bf;->C4()V

    and-int/lit8 v0, p7, 0x8

    if-eqz v0, :cond_0

    and-int/lit16 v8, v8, -0x1c01

    :cond_0
    :goto_0
    const v0, -0xe001

    and-int/2addr v8, v0

    goto :goto_1

    :cond_1
    and-int/lit8 v0, p7, 0x8

    if-eqz v0, :cond_2

    const/4 v0, 0x3

    invoke-static {v4, v4, v5, v4, v0}, Le6/bc_;->B(IILh9/m;II)Le6/b8;

    move-result-object p3

    and-int/lit16 v8, v8, -0x1c01

    :cond_2
    const-class v0, Lf33/bx9;

    invoke-static {v0, v5}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lf33/bx9;

    goto :goto_0

    :goto_1
    invoke-virtual {v5}, Lh9/bf;->B0()V

    iget-object v6, v7, Lf16/c45;->C:Lb08/bm;

    iget-object v0, v6, Lb08/bm;->G:Ljava/lang/Object;

    check-cast v0, Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/List;

    iget-object v0, v6, Lb08/bm;->H:Ljava/lang/Object;

    check-cast v0, Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    invoke-virtual {v6}, Lb08/bm;->K()Lj18/d15;

    move-result-object v0

    const/16 v18, 0x0

    if-eqz v0, :cond_3

    iget-object v0, v0, Lj18/d15;->BG:Ljava/lang/String;

    move-object/from16 v18, v0

    :cond_3
    iget-object v0, v6, Lb08/bm;->M:Ljava/lang/Object;

    check-cast v0, Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v11, v0, 0x1

    move-object/from16 v1, p4

    iget-object v0, v1, Lf33/bx9;->D:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    iget-object v0, v1, Lf33/bx9;->G:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    iget-object v0, v6, Lb08/bm;->J:Ljava/lang/Object;

    check-cast v0, Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v15, 0x0

    if-eqz v0, :cond_4

    move-object/from16 v15, p2

    :cond_4
    const/4 v2, 0x4

    invoke-static {v8, v2}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/ls;

    const/16 v3, 0xc

    invoke-direct {v1, v7, v3}, Lf16/ls;-><init>(Ljava/lang/Object;B)V

    invoke-static {v5, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lp69/g;

    shl-int/lit8 v0, v8, 0xc

    const/high16 v1, 0x70000

    and-int/2addr v0, v1

    shl-int/lit8 v1, v8, 0xf

    const/high16 v3, 0xe000000

    and-int/2addr v1, v3

    or-int v20, v0, v1

    move-object/from16 v14, p1

    move-object/from16 v17, p3

    move-object/from16 v19, v5

    invoke-static/range {v9 .. v20}, Lcom/anthropic/claude/code/remote/c;->F(Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;Lh14/fw;Lp69/b;Lp69/g;Le6/b8;Ljava/lang/String;Lh9/m;I)V

    iget-object v0, v7, Lf16/c45;->H:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf33/b51;

    if-nez v3, :cond_5

    const v0, -0x4b7ddef9

    invoke-virtual {v5, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v5, v4}, Lh9/bf;->Z(Z)V

    goto/16 :goto_5

    :cond_5
    const v0, -0x4b7ddef8

    invoke-virtual {v5, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v3, Lf33/b51;->C:Lf33/sb;

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    iget-object v1, v0, Lf33/sb;->JX:Ljava/lang/String;

    :cond_6
    if-nez v1, :cond_7

    const v0, 0x7f8af692

    invoke-virtual {v5, v0}, Lh9/bf;->CD(I)V

    const/4 v9, 0x0

    :goto_2
    invoke-virtual {v5, v4}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_7
    const v0, 0x7f8af693

    invoke-virtual {v5, v0}, Lh9/bf;->CD(I)V

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v0

    const v1, 0x7f140ebd

    invoke-static {v1, v0, v5}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v9

    goto :goto_2

    :goto_3
    if-nez v9, :cond_8

    const v0, 0x1ce37ecb

    const v1, 0x7f140ebe

    invoke-static {v5, v0, v1, v5, v4}, Ld37/b5;->Q(Lh9/bf;IILh9/bf;Z)Ljava/lang/String;

    move-result-object v9

    goto :goto_4

    :cond_8
    const v0, 0x1ce37062

    invoke-virtual {v5, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v5, v4}, Lh9/bf;->Z(Z)V

    :goto_4
    invoke-virtual {v6}, Lb08/bm;->M()Z

    move-result v0

    const v1, 0x7f140ebc

    if-eqz v0, :cond_9

    const v1, 0x7f140ebb

    :cond_9
    invoke-static {v1, v5}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v10

    const v0, 0x7f140eb9

    invoke-static {v0, v5}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v8, v2}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v5, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf16/c50;

    invoke-direct {v1, v7, v3, v4}, Lf16/c50;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v5, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lp69/b;

    invoke-static {v8, v2}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/c49;

    const/4 v2, 0x1

    invoke-direct {v1, v7, v2}, Lf16/c49;-><init>(Lf16/c45;B)V

    invoke-static {v5, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lp69/b;

    sget-object v12, Lg86/bj;->CH:Lg86/bj;

    move-object/from16 v30, v5

    const/4 v15, 0x0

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

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0xc00

    const/16 v32, 0x0

    const/16 v33, 0x0

    const v34, 0x3fffc0

    invoke-static/range {v9 .. v34}, Lg90/d2;->R(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lg86/bt;Lp69/b;Lp69/b;Lj6/w;Lp69/b;Lp69/j;ZZLjava/lang/String;Ljava/lang/String;Lp69/j;ZLjava/lang/String;Lj6/w;ZLjava/lang/String;ZZLh9/m;IIII)V

    invoke-virtual {v5, v4}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_a
    invoke-virtual {v5}, Lh9/bf;->C4()V

    :goto_5
    invoke-virtual {v5}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_b

    new-instance v35, Ld2/bv;

    move/from16 v37, p6

    move/from16 v38, p7

    const/16 v36, 0x13

    invoke-direct/range {v35 .. v43}, Ld2/bv;-><init>(BIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v35

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_b
    return-void
.end method

.method public static final J(Ljava/lang/String;Lp69/b;Lf34/d0;Lh9/m;I)V
    .locals 31

    move-object/from16 v8, p3

    check-cast v8, Lh9/bf;

    const v0, -0x2a547405

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v1, p4

    invoke-static {v8, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p1

    invoke-static {v8, v14, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    const/4 v7, 0x0

    invoke-static {v8, v2, v1, v7, v0}, Lg51/d;->BH(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p4, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->C4()V

    :cond_0
    invoke-virtual {v8}, Lh9/bf;->B0()V

    and-int/lit8 v9, v3, 0xe

    shr-int/lit8 v0, v3, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/2addr v9, v0

    move-object/from16 v4, p0

    move-object v5, v2

    const/4 v6, 0x0

    const/16 v10, 0xc

    invoke-static/range {v4 .. v10}, Lcom/anthropic/claude/code/remote/c;->N(Ljava/lang/String;Lf34/d0;Lf34/k8;Lg66/bg;Lh9/m;II)Lf16/c45;

    move-result-object v9

    sget-object v6, Lcom/anthropic/claude/code/remote/ProjectMembersDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/code/remote/ProjectMembersDestination$Dismissed;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/c49;

    invoke-direct {v1, v9, v7}, Lf16/c49;-><init>(Lf16/c45;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lp69/b;

    const-class v0, Lcom/anthropic/claude/code/remote/ProjectMembersDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    sget-object v10, Lh9/l;->B:Lh9/bs;

    if-ne v13, v10, :cond_1

    sget-object v13, Lf16/dc;->CN:Lf16/dc;

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v13, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_2

    sget-object v0, Lf16/dd;->CP:Lf16/dd;

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v0, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    const/16 v15, 0x10

    if-ne v7, v10, :cond_3

    new-instance v7, Ld98/bf4;

    invoke-direct {v7, v6, v15}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v12

    const v0, 0x33d2c1f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x2

    const/16 v3, 0x8

    const/4 v7, 0x0

    invoke-static {v12, v4, v8, v3, v0}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    invoke-static {v2, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_4

    if-ne v11, v10, :cond_5

    :cond_4
    new-instance v11, Ld99/bc_;

    const/16 v0, 0xa

    invoke-direct {v11, v5, v12, v6, v0}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v11, Lp69/b;

    const v0, -0x1a17b4e2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v12, v2, v11, v8, v3}, Lg04/b;->H(Ll08/j;Ljava/lang/String;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v0, v16

    if-ne v0, v10, :cond_6

    invoke-static {v4, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v16

    :cond_6
    check-cast v16, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v10, :cond_7

    invoke-static {v4}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v3, Lh9/c6;

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_8

    if-ne v4, v10, :cond_9

    :cond_8
    new-instance v4, Ld37/b8;

    invoke-direct {v4, v11, v15}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v4, Lp69/b;

    new-instance v26, Ld99/bd;

    move-object/from16 v0, v26

    const/4 v1, 0x6

    invoke-direct {v0, v11, v14, v1}, Ld99/bd;-><init>(Lp69/b;Lp69/b;B)V

    sget-object v17, Lh14/h9;->CF:Lh14/h9;

    sget-object v19, Lh14/gz;->CG:Lh14/gz;

    move-object v14, v2

    move-object v15, v12

    move-object/from16 v20, v13

    move-object v13, v3

    move-object/from16 v24, v5

    move-object/from16 v25, v4

    move-object/from16 v27, v8

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v28, 0x6e06

    const/16 v29, 0x0

    invoke-static/range {v13 .. v29}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_a

    if-ne v13, v10, :cond_b

    :cond_a
    new-instance v13, Lh14/h3;

    move-object v1, v13

    move-object v2, v12

    move-object/from16 v4, v16

    move-object v6, v11

    invoke-direct/range {v1 .. v6}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v13, Lh14/h3;

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/code/remote/b;

    invoke-direct {v1, v13}, Lcom/anthropic/claude/code/remote/b;-><init>(Lh14/h3;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/c53;

    invoke-direct {v1, v9, v7}, Lf16/c53;-><init>(Lf16/c45;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v9, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-static {v9, v8, v7}, Lcom/anthropic/claude/code/remote/c;->M(Lf16/c45;Lh9/m;I)Lp69/b;

    move-result-object v0

    iget-object v1, v9, Lf16/c45;->G:Lp92/k;

    move-object/from16 v16, v1

    new-instance v20, Le58/p;

    move-object/from16 v1, v20

    const/16 v2, 0x13

    invoke-direct {v1, v9, v0, v13, v2}, Le58/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object v9, v13

    move-object/from16 v21, v8

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x77e

    invoke-static/range {v9 .. v24}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_0

    :cond_c
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_d

    new-instance v30, Lf15/kt;

    move/from16 p3, p4

    const/16 p4, 0x12

    invoke-direct/range {v30 .. v35}, Lf15/kt;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v30

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_d
    return-void
.end method

.method public static final K(Lh9/m;)F
    .locals 4

    invoke-static {p0}, Lf36/fw;->C3(Lh9/m;)Z

    move-result v0

    check-cast p0, Lh9/bf;

    const/high16 v2, 0x42000000    # 32.0f

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    const v0, 0x19c9f5d3

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    invoke-static {p0}, Lcom/anthropic/claude/code/remote/c;->L(Lh9/m;)Ln4/bs;

    move-result-object v0

    iget-object v0, v0, Ln4/bs;->B:Ln4/bh;

    iget-wide v0, v0, Ln4/bh;->D:J

    invoke-static {v2, v0, v1, p0}, Lk67/bc_;->L(FJLh9/m;)F

    move-result v0

    invoke-virtual {p0, v3}, Lh9/bf;->Z(Z)V

    return v0

    :cond_0
    const v0, 0x19c9fa3a

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p0, v3}, Lh9/bf;->Z(Z)V

    return v2
.end method

.method public static final L(Lh9/m;)Ln4/bs;
    .locals 1

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {p0}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->K:Ln4/bs;

    return-object v0
.end method

.method public static final M(Lf16/c45;Lh9/m;I)Lp69/b;
    .locals 7

    const-class v0, Lg37/j;

    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg37/j;

    sget-object v0, Lm4/cm;->F:Lh9/b0;

    check-cast p1, Lh9/bf;

    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lm4/cg;

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    sget-object v4, Lh9/l;->B:Lh9/bs;

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v1

    invoke-virtual {p1, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v1, Lp90/b8;

    and-int/lit8 v0, p2, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v6, 0x4

    if-le v0, v6, :cond_1

    invoke-virtual {p1, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    and-int/lit8 v0, p2, 0x6

    const/4 v5, 0x0

    if-ne v0, v6, :cond_3

    :cond_2
    const/4 v5, 0x1

    :cond_3
    invoke-virtual {p1, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v5

    invoke-virtual {p1, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v0, v5

    invoke-virtual {p1, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v5, v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v5, :cond_4

    if-ne v0, v4, :cond_5

    :cond_4
    new-instance v0, Lf16/bh8;

    move-object v4, p0

    const/4 v5, 0x4

    invoke-direct/range {v0 .. v5}, Lf16/bh8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p1, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v0, Lp69/b;

    return-object v0
.end method

.method public static final N(Ljava/lang/String;Lf34/d0;Lf34/k8;Lg66/bg;Lh9/m;II)Lf16/c45;
    .locals 9

    and-int/lit8 v0, p6, 0x4

    if-eqz v0, :cond_0

    const-class v0, Lf34/k8;

    invoke-static {v0, p4}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lf34/k8;

    :cond_0
    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_1

    const-class v0, Lg66/bg;

    invoke-static {v0, p4}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lg66/bg;

    :cond_1
    check-cast p4, Lh9/bf;

    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    sget-object v3, Lh9/l;->B:Lh9/bs;

    if-ne v7, v3, :cond_2

    invoke-static {p4}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v7

    invoke-virtual {p4, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v7, Lp90/b8;

    and-int/lit8 v0, p5, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v2, 0x4

    if-le v0, v2, :cond_3

    invoke-virtual {p4, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    and-int/lit8 v0, p5, 0x6

    const/4 v1, 0x0

    if-ne v0, v2, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v1, :cond_6

    if-ne v6, v3, :cond_7

    :cond_6
    new-instance v6, Lf16/c45;

    new-instance v8, Lb08/bm;

    iget-object v0, p3, Lg66/bg;->D:Ljava/lang/String;

    invoke-direct {v8, p0, v0, p1}, Lb08/bm;-><init>(Ljava/lang/String;Ljava/lang/String;Lf34/d0;)V

    new-instance v0, Lf16/bh8;

    move-object v1, p0

    move-object v2, p3

    move-object v3, p1

    move-object v4, p2

    const/4 v5, 0x3

    invoke-direct/range {v0 .. v5}, Lf16/bh8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-direct {v6, p0, v8, v0, v7}, Lf16/c45;-><init>(Ljava/lang/String;Lb08/bm;Lf16/bh8;Lp90/b8;)V

    invoke-virtual {p4, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v6, Lf16/c45;

    return-object v6
.end method
