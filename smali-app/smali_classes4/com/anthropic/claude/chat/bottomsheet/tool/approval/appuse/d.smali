.class public abstract Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lp69/b;Lp69/b;Lh14/gz;Lp69/b;Lh9/m;I)V
    .locals 34

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, -0x73c6e46

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v4, p5

    invoke-static {v8, v0, v4, v4}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v4, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    and-int/lit16 v0, v4, 0x180

    if-nez v0, :cond_1

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_0

    const/16 v1, 0x100

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    move-object/from16 v5, p3

    invoke-static {v8, v5, v4, v3}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_f

    sget-object v0, Lm4/cm;->X:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v31

    check-cast v31, Lm4/dt;

    shr-int/lit8 v0, v3, 0x6

    and-int/lit8 v0, v0, 0x70

    or-int/lit8 v0, v0, 0x6

    const/4 v13, 0x0

    invoke-static {v13, v5, v8, v0}, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/d;->J(ZLp69/b;Lh9/m;I)Le15/b3;

    move-result-object v32

    sget-object v6, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Dismissed;

    shr-int/lit8 v0, v3, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/lit16 v1, v0, 0xc06

    const-class v0, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v12, v9, :cond_2

    sget-object v12, Le15/g;->CH:Le15/g;

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v12, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v9, :cond_3

    sget-object v15, Le15/b0;->CG:Le15/b0;

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v15, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_4

    sget-object v4, Le15/b0;->CH:Le15/b0;

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v4, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_5

    new-instance v7, Ld98/bf4;

    const/16 v0, 0x9

    invoke-direct {v7, v6, v0}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v11

    const v0, -0x56f13a0f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-interface/range {p3 .. p3}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_6

    const v0, -0x23d63904

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/16 v0, 0x8

    const/4 v3, 0x2

    invoke-static {v11, v13, v8, v0, v3}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    :goto_0
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_6
    const v0, -0x56f0731b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    invoke-static {v2, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_7

    if-ne v10, v9, :cond_8

    :cond_7
    new-instance v10, Ld99/bc_;

    const/4 v0, 0x7

    invoke-direct {v10, v4, v11, v6, v0}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v10, Lp69/b;

    const v0, -0x28de18e5

    invoke-static {v0, v13, v8}, Le8/l;->M(IZLh9/bf;)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v0, v17

    if-ne v0, v9, :cond_9

    invoke-static {v13, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v17

    :cond_9
    check-cast v17, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_a

    invoke-static {v13}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v14

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v14, Lh9/c6;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_b

    if-ne v3, v9, :cond_c

    :cond_b
    new-instance v3, Ld37/b8;

    const/16 v0, 0xa

    invoke-direct {v3, v10, v0}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v3, Lp69/b;

    new-instance v27, Ld99/bd;

    move-object/from16 v0, v27

    move-object/from16 v6, p1

    const/4 v5, 0x3

    invoke-direct {v0, v10, v6, v5}, Ld99/bd;-><init>(Lp69/b;Lp69/b;B)V

    shl-int/lit8 v0, v1, 0xf

    const/high16 v1, 0x380000

    and-int/2addr v0, v1

    or-int/lit16 v0, v0, 0x6e06

    move/from16 v29, v0

    sget-object v18, Lh14/h9;->CJ:Lh14/h9;

    move-object/from16 v16, v11

    move-object/from16 v20, p2

    move-object/from16 v21, v12

    move-object/from16 v23, v15

    move-object v15, v2

    move-object/from16 v25, v4

    move-object/from16 v26, v3

    move-object/from16 v28, v8

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v30, 0x0

    invoke-static/range {v14 .. v30}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_d

    if-ne v12, v9, :cond_e

    :cond_d
    new-instance v12, Lh14/h3;

    move-object v0, v12

    move-object v1, v11

    move-object v2, v14

    move-object/from16 v3, v17

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e
    check-cast v12, Lh14/h3;

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/b;

    invoke-direct {v1, v12}, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/b;-><init>(Lh14/h3;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v13}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    move-object/from16 v2, v32

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld92/bl;

    const/4 v3, 0x6

    invoke-direct {v1, v2, v3}, Ld92/bl;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v2, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    new-instance v9, Le04/g;

    move-object v10, v2

    move-object/from16 v11, v31

    move-object/from16 v13, p0

    const/4 v14, 0x5

    invoke-direct/range {v9 .. v14}, Le04/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v20, v9

    move-object v9, v12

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

    const/16 v23, 0x0

    const/16 v24, 0x7fe

    invoke-static/range {v9 .. v24}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_2

    :cond_f
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_10

    new-instance v33, Ld79/bg;

    move/from16 p4, p5

    invoke-direct/range {v33 .. v38}, Ld79/bg;-><init>(Lp69/b;Lp69/b;Lh14/gz;Lp69/b;I)V

    move-object/from16 v1, v33

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_10
    return-void
.end method

.method public static final C(ZLm4/dt;Lp69/b;Lj6/w;Lh9/m;I)V
    .locals 15

    move v2, p0

    move-object/from16 v13, p2

    move-object/from16 v14, p4

    move-object/from16 p4, p1

    check-cast v14, Lh9/bf;

    const v0, -0x381c2d4a

    invoke-virtual {v14, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p5

    invoke-static {v14, p0, v3, v3}, Lg51/d;->G(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v14, v1, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v14, v13, v3, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p3

    const/4 v4, 0x0

    invoke-static {v14, v6, v3, v4, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v14, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {v1, v14}, Lk67/fq;->C4(Lm4/dt;Lh9/m;)Lk67/fg;

    move-result-object v4

    sget-object v0, Lh14/h8;->G:Lh9/b7;

    invoke-virtual {v14, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    const v0, 0x7f140369

    invoke-static {v0, v14}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f1426af    # 1.969266E38f

    invoke-static {v1, v14}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v6, v4, v1}, Lk67/fq;->BL(Lj6/w;Lk67/fg;Ljava/lang/String;)Lj6/w;

    move-result-object v1

    invoke-virtual {v14, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v14, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    new-instance v7, Le00/fm;

    const/16 v8, 0x15

    invoke-direct {v7, v4, v5, v8}, Le00/fm;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v14, v6, v7}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/b;

    shl-int/lit8 v4, v3, 0x6

    and-int/lit16 p0, v4, 0x380

    shl-int/lit8 v3, v3, 0x3

    and-int/lit16 v3, v3, 0x1c00

    move/from16 p1, v3

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 p2, 0x1f78

    invoke-static/range {v0 .. v17}, Lg86/w;->C(Ljava/lang/String;Lj6/w;ZLp69/j;Lg86/bt;Lg86/b8;Ljava/lang/String;Lp69/b;Lj6/w;ILjava/lang/String;Ljava/lang/String;Lo1/c;Lp69/b;Lh9/m;III)V

    goto :goto_0

    :cond_0
    invoke-virtual {v14}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v14}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v14, Ld62/bf;

    move p0, v2

    move-object/from16 p1, p4

    move-object/from16 p2, v13

    move/from16 p4, p5

    const/16 p5, 0xd

    invoke-direct/range {v14 .. v20}, Ld62/bf;-><init>(ZLjava/lang/Object;Ljava/lang/Object;Lj6/w;IB)V

    iput-object v14, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final D(Lk09/n0;ZLp69/g;ZLe4/cz;ZLk67/fg;Lj6/w;ZZZZLh9/m;II)V
    .locals 34

    move-object/from16 v8, p12

    check-cast v8, Lh9/bf;

    const v0, 0x4c0358be    # 3.4431736E7f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p13

    move-object/from16 v5, p0

    invoke-static {v8, v5, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v9, p1

    invoke-static {v8, v9, v3, v0}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v7, p2

    invoke-static {v8, v7, v3, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v6, p5

    invoke-static {v8, v6, v3, v0}, Lg51/d;->CV(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    const/4 v2, 0x0

    invoke-static {v8, v1, v3, v2, v0}, Lg51/d;->F4(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move/from16 v1, p8

    invoke-static {v8, v1, v3, v2, v0}, Lg51/d;->FN(Ljava/lang/Object;ZIII)I

    move-result v0

    move/from16 v1, p9

    invoke-static {v8, v1, v3, v2, v0}, Lg51/d;->G4(Ljava/lang/Object;ZIII)I

    move-result v3

    and-int/lit8 v0, p14, 0x6

    move/from16 v4, p14

    move/from16 v11, p10

    if-nez v0, :cond_1

    invoke-virtual {v8, v11}, Lh9/bf;->M(Z)Z

    move-result v0

    const/4 v4, 0x2

    if-eqz v0, :cond_0

    const/4 v4, 0x4

    :cond_0
    or-int v4, p14, v4

    :cond_1
    and-int/lit8 v0, p14, 0x30

    move/from16 v10, p11

    if-nez v0, :cond_3

    invoke-virtual {v8, v10}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v4, v1

    :cond_3
    const v0, 0x12492493

    and-int/2addr v0, v3

    const v1, 0x12492492

    if-ne v0, v1, :cond_4

    and-int/lit8 v0, v4, 0x13

    const/4 v1, 0x0

    const/16 v4, 0x12

    if-eq v0, v4, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 v4, 0x2

    invoke-static {v9, v2, v10, v8, v4}, Lj77/w;->S(ZZZLh9/m;I)Lp53/d;

    move-result-object v9

    const/16 v0, 0x100

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lb61/f;

    const/16 v2, 0x1a

    invoke-direct {v1, v7, v2}, Lb61/f;-><init>(Lp69/g;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp69/g;

    new-instance v0, Ld55/hw;

    invoke-direct {v0, v11, v5, v6, v4}, Ld55/hw;-><init>(ZLjava/lang/Object;ZB)V

    const v1, 0x52dff0b9

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v28

    shr-int/lit8 v4, v3, 0x6

    and-int/lit16 v0, v4, 0x380

    or-int/lit16 v0, v0, 0xc00

    shr-int/lit8 v1, v3, 0x9

    const v2, 0xe000

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    shl-int/lit8 v1, v3, 0x6

    const/high16 v2, 0x70000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0xe000000

    and-int/2addr v1, v2

    or-int v30, v0, v1

    const/high16 v0, 0x380000

    and-int/2addr v0, v4

    const v1, 0x30000c00

    or-int/2addr v0, v1

    const/high16 v1, 0x1c00000

    and-int/2addr v4, v1

    or-int v31, v0, v4

    move-object/from16 v11, p4

    move-object/from16 v13, p7

    move/from16 v14, p3

    move-object/from16 v17, p6

    move/from16 v25, p8

    move/from16 v26, p9

    move-object/from16 v29, v8

    const/4 v12, 0x1

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/high16 v22, 0x41800000    # 16.0f

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v27, 0x0

    const v32, 0x4dec0

    invoke-static/range {v9 .. v32}, Lj78/c0;->W(Ljava/util/List;Lp69/g;Le4/cz;ZLj6/w;ZZLp69/b;Lk67/fg;ZZZZFFLg86/b8;ZZLjava/lang/String;Lp69/j;Lh9/m;III)V

    goto :goto_0

    :cond_6
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v33, Le15/v;

    move/from16 p12, p13

    move/from16 p13, p14

    invoke-direct/range {v33 .. v47}, Le15/v;-><init>(Lk09/n0;ZLp69/g;ZLe4/cz;ZLk67/fg;Lj6/w;ZZZZII)V

    move-object/from16 v1, v33

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method

.method public static final F(Lk09/m7;Lg46/d;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lh14/gz;Lp69/b;ZZLh9/m;II)V
    .locals 44

    move-object/from16 v8, p11

    check-cast v8, Lh9/bf;

    const v0, -0x47ea9637

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v2, p0

    move/from16 v5, p12

    invoke-static {v8, v2, v5, v5}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v5, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v5, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v5, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v5, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v5, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v5, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    const/high16 v0, 0xc00000

    and-int/2addr v0, v5

    if-nez v0, :cond_1

    invoke-virtual/range {p7 .. p7}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_0

    const/high16 v1, 0x800000

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    move-object/from16 v4, p8

    invoke-static {v8, v4, v5, v3}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p9

    const/4 v15, 0x0

    invoke-static {v8, v1, v5, v15, v0}, Lg51/d;->G4(Ljava/lang/Object;ZIII)I

    move-result v32

    and-int/lit8 v0, p13, 0x6

    move/from16 v3, p10

    move/from16 v42, p13

    if-nez v0, :cond_3

    invoke-virtual {v8, v3}, Lh9/bf;->M(Z)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_2

    const/4 v1, 0x4

    :cond_2
    or-int v42, p13, v1

    :cond_3
    const v0, 0x12492493

    and-int v0, v32, v0

    const v1, 0x12492492

    const/4 v11, 0x2

    if-ne v0, v1, :cond_4

    and-int/lit8 v0, v42, 0x3

    const/4 v1, 0x0

    if-eq v0, v11, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    and-int/lit8 v0, v32, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_18

    sget-object v0, Lm4/cm;->X:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v31

    check-cast v31, Lm4/dt;

    iget-boolean v0, v2, Lk09/m7;->G:Z

    if-eqz v0, :cond_6

    const/16 v35, 0x1

    if-nez p6, :cond_7

    :cond_6
    const/16 v35, 0x0

    :cond_7
    shr-int/lit8 v0, v32, 0x15

    and-int/lit8 v0, v0, 0x70

    move/from16 v1, v35

    invoke-static {v1, v4, v8, v0}, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/d;->J(ZLp69/b;Lh9/m;I)Le15/b3;

    move-result-object v30

    new-instance v33, Lp70/b7;

    invoke-direct/range {v33 .. v33}, Ljava/lang/Object;-><init>()V

    sget-object v6, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Dismissed;

    new-instance v22, Ld72/d1;

    move-object/from16 v0, v22

    move-object/from16 v2, v33

    const/4 v1, 0x1

    invoke-direct {v0, v2, v1}, Ld72/d1;-><init>(Lp70/b7;B)V

    move/from16 v0, v42

    const/4 v1, 0x4

    invoke-static {v0, v1}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Ld47/dh;

    invoke-direct {v1, v15, v3}, Ld47/dh;-><init>(BZ)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lp69/b;

    shr-int/lit8 v0, v32, 0x12

    and-int/lit8 v0, v0, 0x70

    or-int/lit16 v14, v0, 0xc06

    const-class v0, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v10, v9, :cond_8

    sget-object v10, Le15/g;->CJ:Le15/g;

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v10, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_9

    sget-object v4, Le15/b0;->CJ:Le15/b0;

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v4, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_a

    new-instance v7, Ld98/bf4;

    const/16 v0, 0xa

    invoke-direct {v7, v6, v0}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v12

    const v0, 0x521212f8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-interface/range {p8 .. p8}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/16 v3, 0x8

    if-eqz v0, :cond_b

    const v0, -0x3f6ac2eb

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v12, v15, v8, v3, v11}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    :goto_0
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_b
    const v0, 0x5212d9ec

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    invoke-static {v2, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_c

    if-ne v11, v9, :cond_d

    :cond_c
    new-instance v11, Ld99/bc_;

    invoke-direct {v11, v4, v12, v6, v3}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v11, Lp69/b;

    const v0, -0x28de18e5

    invoke-static {v0, v15, v8}, Le8/l;->M(IZLh9/bf;)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v0, v16

    if-ne v0, v9, :cond_e

    invoke-static {v15, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v16

    :cond_e
    check-cast v16, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v9, :cond_f

    invoke-static {v15}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v13

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_f
    check-cast v13, Lh9/c6;

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_10

    if-ne v3, v9, :cond_11

    :cond_10
    new-instance v3, Ld37/b8;

    const/16 v0, 0xb

    invoke-direct {v3, v11, v0}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11
    check-cast v3, Lp69/b;

    new-instance v26, Ld99/bd;

    move-object/from16 v0, v26

    move-object/from16 v1, p2

    const/4 v5, 0x4

    invoke-direct {v0, v11, v1, v5}, Ld99/bd;-><init>(Lp69/b;Lp69/b;B)V

    shl-int/lit8 v0, v14, 0xf

    const/high16 v1, 0x380000

    and-int/2addr v0, v1

    or-int/lit16 v0, v0, 0x6e06

    move/from16 v28, v0

    sget-object v17, Lh14/h9;->CJ:Lh14/h9;

    move-object v14, v2

    move-object v15, v12

    move-object/from16 v19, p7

    move-object/from16 v20, v10

    move-object/from16 v24, v4

    move-object/from16 v25, v3

    move-object/from16 v27, v8

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v29, 0x0

    invoke-static/range {v13 .. v29}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_12

    if-ne v10, v9, :cond_13

    :cond_12
    new-instance v10, Lh14/h3;

    move-object v0, v10

    move-object v1, v12

    move-object v2, v13

    move-object/from16 v3, v16

    move-object v5, v11

    invoke-direct/range {v0 .. v5}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_13
    check-cast v10, Lh14/h3;

    move-object/from16 v0, v33

    iput-object v10, v0, Lp70/b7;->CF:Ljava/lang/Object;

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/c;

    invoke-direct {v1, v10}, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/c;-><init>(Lh14/h3;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    const/4 v15, 0x0

    invoke-static {v0, v8, v15}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    move-object/from16 v0, p0

    iget-object v0, v0, Lk09/m7;->F:Lk09/n0;

    instance-of v0, v0, Lk09/b2;

    const/4 v2, 0x6

    if-nez v0, :cond_14

    const v0, 0x40e5294

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/16 v34, 0x0

    goto :goto_2

    :cond_14
    const v0, 0x86391d3

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/fc;

    invoke-direct {v1, v10, v2}, Le00/fc;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/g;

    and-int/lit8 v9, v32, 0x70

    shr-int/lit8 v0, v32, 0x3

    and-int/lit16 v0, v0, 0x1c00

    or-int/2addr v9, v0

    move-object/from16 v4, v30

    move-object/from16 v5, p1

    move-object/from16 v7, p4

    invoke-static/range {v4 .. v9}, Ld72/nt;->BZ(Le15/b3;Lg46/d;Lp69/g;Lp69/b;Lh9/m;I)Lb59/bl;

    move-result-object v34

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_2
    const/high16 v0, 0x43f00000    # 480.0f

    invoke-static {v0, v8}, Lj78/c0;->BN(FLh9/m;)Z

    move-result v28

    move/from16 v0, v35

    invoke-static {v0, v15, v15, v8, v2}, Lj77/w;->S(ZZZLh9/m;I)Lp53/d;

    move-result-object v0

    invoke-static {v0, v8}, Lj78/c0;->B9(Ljava/util/List;Lh9/m;)Z

    move-result v39

    invoke-static {v15, v8}, Lj78/c0;->BZ(ZLh9/m;)Z

    move-result v40

    const/4 v0, 0x1

    invoke-static {v0, v8}, Lj78/c0;->BZ(ZLh9/m;)Z

    move-result v0

    const/16 v41, 0x1

    if-eqz v0, :cond_15

    const v0, 0x41ca960

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_15
    const v0, 0x8640aad

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lk67/bc_;->P(Lh9/m;)Z

    move-result v0

    if-eqz v0, :cond_16

    if-eqz v35, :cond_17

    :cond_16
    const/16 v41, 0x0

    :cond_17
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_3
    invoke-static {}, Lk51/b4;->BM()Lj6/w;

    move-result-object v11

    new-instance v27, Le15/x;

    move-object/from16 v29, v10

    move-object/from16 v32, p0

    move/from16 v33, p9

    move-object/from16 v36, p3

    move-object/from16 v37, p6

    move-object/from16 v38, p5

    invoke-direct/range {v27 .. v41}, Le15/x;-><init>(ZLh14/h3;Le15/b3;Lm4/dt;Lk09/m7;ZLb59/bl;ZLp69/b;Lp69/b;Lp69/b;ZZZ)V

    shl-int/lit8 v0, v42, 0xc

    const v1, 0xe000

    and-int/2addr v0, v1

    or-int/lit16 v0, v0, 0xc00

    move/from16 v14, p10

    move-object/from16 v21, v27

    move-object/from16 v22, v8

    move/from16 v23, v0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x7e4

    invoke-static/range {v10 .. v25}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_4

    :cond_18
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_19

    new-instance v43, Ld98/d99;

    move/from16 p11, p12

    move/from16 p12, p13

    invoke-direct/range {v43 .. v56}, Ld98/d99;-><init>(Lk09/m7;Lg46/d;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lh14/gz;Lp69/b;ZZII)V

    move-object/from16 v1, v43

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_19
    return-void
.end method

.method public static final G(Lp69/b;Lp69/b;Ld08/c9;)V
    .locals 1

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_0

    invoke-interface {p1}, Lp69/b;->invoke()Ljava/lang/Object;

    return-void

    :cond_0
    if-eqz p0, :cond_1

    invoke-interface {p0}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public static final H(Le15/b3;Lm4/dt;ZLp69/b;Lh9/bf;)Lh14/d9;
    .locals 13

    move-object/from16 v3, p4

    const v0, 0x7f14036b

    invoke-static {v0, v3}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v1

    const/4 v4, 0x0

    if-nez p3, :cond_0

    const v0, 0x3dbff7a3

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v3, v4}, Lh9/bf;->Z(Z)V

    const/4 v7, 0x0

    goto :goto_0

    :cond_0
    const v0, 0x3dbff7a4

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Ld68/gc;

    move-object/from16 v2, p3

    const/16 v5, 0xa

    invoke-direct {v0, p0, p1, v2, v5}, Ld68/gc;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp69/b;B)V

    const v2, 0x4741174a

    invoke-static {v2, v0, v3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    invoke-virtual {v3, v4}, Lh9/bf;->Z(Z)V

    :goto_0
    new-instance v0, Lh14/d9;

    sget-object v5, Ld72/pf;->B:Li9/d;

    if-nez v5, :cond_1

    new-instance v2, Le00/h1;

    const/16 v5, 0x14

    invoke-direct {v2, v5}, Le00/h1;-><init>(B)V

    new-instance v5, Li9/d;

    const v6, 0x25698198

    invoke-direct {v5, v6, v2, v4}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v5, Ld72/pf;->B:Li9/d;

    :cond_1
    new-instance v2, Ld71/ln;

    const/4 v4, 0x2

    invoke-direct {v2, p0, p2, v4}, Ld71/ln;-><init>(Ljava/lang/Object;ZB)V

    const v4, 0x404d85dc

    invoke-static {v4, v2, v3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object p3

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 p0, 0x0

    const/4 p1, 0x0

    const/4 p2, 0x0

    const p4, 0x3ff2e

    invoke-direct/range {v0 .. v17}, Lh14/d9;-><init>(Ljava/lang/String;ILh14/hn;Lg82/p;Lp69/j;Lg82/p;Lp69/l;ZZZLp69/b;ZLe0/fl;Li9/d;ZLi9/d;I)V

    return-object v0
.end method

.method public static final J(ZLp69/b;Lh9/m;I)Le15/b3;
    .locals 7

    sget-object v0, Lg17/b;->B:Lh9/b0;

    check-cast p2, Lh9/bf;

    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg16/b2;

    invoke-virtual {p2, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v4

    and-int/lit8 v0, p3, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/16 v2, 0x20

    if-le v0, v2, :cond_0

    invoke-virtual {p2, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p3, 0x30

    const/4 v1, 0x0

    if-ne v0, v2, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    or-int/2addr v4, v1

    and-int/lit8 v0, p3, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v2, 0x4

    if-le v0, v2, :cond_3

    invoke-virtual {p2, p0}, Lh9/bf;->M(Z)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    and-int/lit8 v0, p3, 0x6

    const/4 v1, 0x0

    if-ne v0, v2, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    or-int/2addr v1, v4

    new-instance v0, Ld72/jh;

    invoke-direct {v0, v3, p1, p0}, Ld72/jh;-><init>(Lg16/b2;Lp69/b;Z)V

    invoke-static {p2, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lp69/g;

    const-class v0, Le15/b3;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v5

    const/4 p0, 0x0

    const/4 p3, 0x4

    invoke-static/range {v5 .. v10}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v0

    check-cast v0, Le15/b3;

    return-object v0
.end method
