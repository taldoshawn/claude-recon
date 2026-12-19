.class public abstract Lcom/anthropic/claude/code/remote/bottomsheet/b6;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lh14/d9;Lh14/fw;Lh9/m;I)V
    .locals 9

    check-cast p2, Lh9/bf;

    const v0, -0x701315ea

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, p1, p3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p2, v3}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    const/4 v7, 0x1

    if-eqz v0, :cond_4

    iget-boolean v0, p0, Lh14/d9;->CN:Z

    iget-object v4, p0, Lh14/d9;->K6:Lp69/k;

    const/4 v8, 0x0

    if-eqz v0, :cond_0

    const v0, -0x3d0164d1

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v3, 0x3

    and-int/lit8 v0, v0, 0xe

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v4, p1, p2, v0}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v8}, Lh9/bf;->Z(Z)V

    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_5

    new-instance v0, Lf19/k5;

    invoke-direct {v0, p0, p1, p3, v8}, Lf19/k5;-><init>(Lh14/d9;Lh14/fw;IB)V

    :goto_0
    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    const v0, -0x3d00f7f4

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p2, v8}, Lh9/bf;->Z(Z)V

    iget-object v3, p0, Lh14/d9;->K4:Lp69/l;

    sget-object v0, Le4/q;->D:Le4/j;

    sget-object v1, Lj6/c;->K1:Lj6/k;

    invoke-static {v0, v1, p2, v8}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v0

    sget-object v5, Lj6/s;->CF:Lj6/s;

    invoke-static {p2, v5, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    const/4 v0, 0x1

    if-nez v3, :cond_1

    const/4 v0, 0x0

    :cond_1
    new-instance v1, Le4/cj;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-direct {v1, v2, v0}, Le4/cj;-><init>(FZ)V

    sget-object v6, Lj6/c;->CF:Lj6/m;

    invoke-static {v6, v8}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v0

    invoke-static {p2, v1, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    move-object v0, p1

    const/16 v2, 0x1d

    if-eqz v3, :cond_2

    invoke-static {p1, v8, v8, v2}, Lh14/fw;->B(Lh14/fw;FFI)Lh14/fw;

    move-result-object v0

    :cond_2
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v4, v0, p2, v1}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v7}, Lh9/bf;->Z(Z)V

    if-nez v3, :cond_3

    const v0, 0x35ccac5b

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    :goto_1
    invoke-virtual {p2, v8}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_3
    const v0, 0x35ccac5c

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x3

    invoke-static {v5, v8, v8, v0}, Lh14/hj;->C(Lj6/w;ZLh14/hf;I)Lj6/w;

    move-result-object v0

    invoke-static {v6, v8}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v1

    invoke-static {p2, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    iget v0, p1, Lh14/fw;->C:F

    new-instance v1, Lo6/h;

    invoke-direct {v1, v0}, Lo6/h;-><init>(F)V

    const/high16 v0, 0x41000000    # 8.0f

    invoke-static {v0, v1}, Lh0/ct;->N(FLo6/h;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, Lo6/h;

    iget v0, v0, Lo6/h;->CF:F

    invoke-static {p1, v0, v8, v2}, Lh14/fw;->B(Lh14/fw;FFI)Lh14/fw;

    move-result-object v0

    const/16 v1, 0x30

    invoke-static {v0, v8, v3, p2, v1}, Lh14/hd;->B(Lh14/fw;ZLp69/l;Lh9/m;I)V

    invoke-virtual {p2, v7}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :goto_2
    invoke-virtual {p2, v7}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_4
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_5

    new-instance v0, Lf19/k5;

    invoke-direct {v0, p0, p1, p3, v7}, Lf19/k5;-><init>(Lh14/d9;Lh14/fw;IB)V

    goto/16 :goto_0

    :cond_5
    return-void
.end method

.method public static final C(Lf16/p6;Lp69/b;Lp69/b;Lf19/bp;Lh9/m;I)V
    .locals 23

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, 0x17180659

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move-object/from16 v6, p0

    invoke-static {v8, v6, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v7, p1

    invoke-static {v8, v7, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v4, p3

    invoke-static {v8, v4, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v10

    invoke-static {v8, v10}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p4, p5

    if-eqz v0, :cond_d

    iget-object v9, v6, Lf16/p6;->B84:Lf33/cs8;

    const/4 v2, 0x4

    invoke-static {v10, v2}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf19/k2;

    const/4 v5, 0x0

    invoke-direct {v1, v6, v9, v5}, Lf19/k2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-virtual {v9}, Lf33/cs8;->B()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;

    if-nez v11, :cond_0

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v22, Lf19/k4;

    const/16 p5, 0x0

    invoke-direct/range {v22 .. v28}, Lf19/k4;-><init>(Lf16/p6;Lp69/b;Lp69/b;Lf19/bp;IB)V

    :goto_0
    move-object/from16 v0, v22

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    invoke-virtual/range {p0 .. p0}, Lf16/p6;->WQ()Z

    move-result v0

    if-nez v0, :cond_1

    const v0, 0x74d058c5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/code/remote/bottomsheet/z;

    invoke-direct {v1, v9}, Lcom/anthropic/claude/code/remote/bottomsheet/z;-><init>(Lf33/cs8;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v9, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v22, Lf19/k4;

    const/16 p5, 0x1

    invoke-direct/range {v22 .. v28}, Lf19/k4;-><init>(Lf16/p6;Lp69/b;Lp69/b;Lf19/bp;IB)V

    goto :goto_0

    :cond_1
    const v0, 0x74d15809

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    instance-of v0, v11, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PlanView;

    if-eqz v0, :cond_2

    const v0, 0x74d426ba

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v10, v2}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/code/remote/bottomsheet/b0;

    invoke-direct {v1, v9, v6}, Lcom/anthropic/claude/code/remote/bottomsheet/b0;-><init>(Lf33/cs8;Lf16/p6;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v9, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_2
    const v0, 0x74d6b7a9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    :goto_1
    sget-object v0, Lh14/h8;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v19

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    sget-object v3, Lh9/l;->B:Lh9/bs;

    if-ne v12, v3, :cond_3

    invoke-static {v8}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v12

    :cond_3
    check-cast v12, Lh0/jh;

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->ZB()Z

    move-result v0

    if-eqz v0, :cond_4

    const v0, -0x4ecfa6d0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v10, v2}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf19/j2;

    const/4 v13, 0x1

    invoke-direct {v1, v6, v12, v13}, Lf19/j2;-><init>(Lf16/p6;Lh0/jh;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v12, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_2
    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_4
    const v0, 0x74dc8b89

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_2

    :goto_3
    invoke-static {v10, v2}, Lg51/r;->D(II)Z

    move-result v0

    new-instance v1, Lf16/tx;

    const/16 v13, 0x19

    invoke-direct {v1, v6, v13}, Lf16/tx;-><init>(Lf16/p6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v11, v0, v8, v5, v5}, Li36/bj;->D(Lg32/j;Lp69/b;Lh9/m;II)V

    const v0, -0x4ecf89f6

    invoke-virtual {v8, v0, v11}, Lh9/bf;->C8(ILjava/lang/Object;)V

    shl-int/lit8 v0, v10, 0x3

    and-int/lit8 v0, v0, 0x70

    invoke-static {v11, v6, v8, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/b6;->F(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;Lf16/p6;Lh9/m;I)Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;

    move-result-object v0

    shr-int/lit8 v1, v10, 0x6

    and-int/lit8 v1, v1, 0x70

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v4, v0, v8, v1}, Lf19/bp;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Lh14/d9;

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    if-nez v20, :cond_5

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v22, Lf19/k4;

    const/16 p5, 0x2

    invoke-direct/range {v22 .. v28}, Lf19/k4;-><init>(Lf16/p6;Lp69/b;Lp69/b;Lf19/bp;IB)V

    goto/16 :goto_0

    :cond_5
    invoke-interface/range {v19 .. v19}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    const/4 v4, 0x1

    if-eqz v0, :cond_6

    const/4 v4, 0x0

    :cond_6
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v3, :cond_7

    new-instance v15, Lh23/cm;

    invoke-direct {v15}, Lh23/cm;-><init>()V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v15, Lh23/cm;

    if-eqz v4, :cond_8

    invoke-virtual {v15}, Lh23/cm;->B()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_9

    :cond_8
    const/4 v1, 0x0

    :cond_9
    new-instance v0, Lf16/rc;

    invoke-direct {v0, v7, v6}, Lf16/rc;-><init>(Lp69/b;Lf16/p6;)V

    invoke-static {v1, v0, v8}, Lh14/dv;->BP(ZLp69/j;Lh9/m;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v22, Lf19/k4;

    const/16 p5, 0x3

    invoke-direct/range {v22 .. v28}, Lf19/k4;-><init>(Lf16/p6;Lp69/b;Lp69/b;Lf19/bp;IB)V

    goto/16 :goto_0

    :cond_a
    if-eqz v4, :cond_b

    const v0, -0x4ecf4825

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v10, 0xe

    const/4 v1, 0x2

    invoke-static {v6, v5, v8, v0, v1}, Lcom/anthropic/claude/code/remote/bottomsheet/x;->B(Lf16/p6;Lp69/b;Lh9/m;II)V

    :goto_4
    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_b
    const v0, 0x74e6c329

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_4

    :goto_5
    iget-object v0, v6, Lf16/p6;->B86:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, v11}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    if-nez v14, :cond_c

    new-instance v14, Lk67/cb;

    invoke-direct {v14, v5}, Lk67/cb;-><init>(Z)V

    invoke-interface {v0, v11, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    check-cast v14, Lk67/cb;

    invoke-virtual/range {p0 .. p0}, Lf16/p6;->BD3()Z

    move-result v16

    invoke-static {v10, v2}, Lg51/r;->D(II)Z

    move-result v13

    new-instance v0, Lf16/dd1;

    const-string v4, ""

    const-string v5, "9a850f1b2aa4"

    move-object v2, v6

    const/4 v1, 0x2

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xf

    invoke-direct/range {v0 .. v7}, Lf16/dd1;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v13, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp70/m;

    check-cast v17, Lp69/j;

    const/4 v0, 0x4

    invoke-static {v10, v0}, Lg51/r;->D(II)Z

    move-result v10

    new-instance v0, Lf16/dd1;

    const-string v4, ""

    const-string v5, "91b12f3d5d7c"

    const/16 v7, 0x10

    invoke-direct/range {v0 .. v7}, Lf16/dd1;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v10, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp70/m;

    check-cast v18, Lp69/j;

    new-instance v1, Lf19/q;

    move-object/from16 v3, v19

    move-object v4, v9

    move-object/from16 v5, p2

    const/16 v6, 0x8

    invoke-direct/range {v1 .. v6}, Lf19/q;-><init>(Ljava/lang/Object;Lh9/c6;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v0, 0x62004f56    # 5.91725E20f

    invoke-static {v0, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v19

    move-object v10, v9

    move-object/from16 v13, v20

    move-object/from16 v20, v8

    move-object v0, v12

    move-object v12, v14

    move-object v14, v0

    const v21, 0x30036200

    invoke-static/range {v10 .. v21}, Lcom/anthropic/claude/code/remote/bottomsheet/b6;->D(Lf33/cs8;Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;Lk67/cb;Lh14/d9;Lh0/jh;Lh23/cm;ZLp69/j;Lp69/j;Li9/d;Lh9/m;I)V

    goto :goto_6

    :cond_d
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_6
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v22, Lf19/k4;

    const/16 p5, 0x4

    invoke-direct/range {v22 .. v28}, Lf19/k4;-><init>(Lf16/p6;Lp69/b;Lp69/b;Lf19/bp;IB)V

    goto/16 :goto_0

    :cond_e
    return-void
.end method

.method public static final D(Lf33/cs8;Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;Lk67/cb;Lh14/d9;Lh0/jh;Lh23/cm;ZLp69/j;Lp69/j;Li9/d;Lh9/m;I)V
    .locals 5

    move v1, p6

    move-object v3, p3

    move-object p3, p7

    move-object p7, p8

    move-object v0, p4

    move-object p4, p5

    move-object p5, v0

    check-cast p10, Lh9/bf;

    const v0, 0x139092ba

    invoke-virtual {p10, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v4, p11

    invoke-static {p10, p0, v4, v4}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p10, p1, v4, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p10, p2, v4, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p10, v3, v4, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p10, p5, v4, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p10, p4, v4, v0}, Lg51/d;->CT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p10, p6, v4, v0}, Lg51/d;->DC(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {p10, p3, v4, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p10, p8, v4, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p10, p9, v4, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p10, v0}, Lg51/d;->J4(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p1}, Lcom/anthropic/claude/code/remote/bottomsheet/n;->BM(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;)I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    new-instance v2, Ld64/ck;

    move v4, p6

    move-object p6, p9

    const/4 p8, 0x6

    invoke-direct/range {v2 .. v13}, Ld64/ck;-><init>(Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp51/d;Ljava/lang/Object;B)V

    const v4, 0x364476a5

    invoke-static {v4, v2, p10}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v2

    const/4 v4, 0x0

    const/16 p6, 0x30

    invoke-static {v0, v2, p10, p6, v4}, Lj77/cc;->D(ZLp69/j;Lh9/m;II)V

    goto :goto_1

    :cond_1
    invoke-virtual {p10}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p10}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v4, Ld98/x1;

    move p6, v1

    move-object p8, p7

    move-object p7, p3

    move-object p3, v3

    move/from16 p10, p11

    move-object v2, p4

    move-object p4, p5

    move-object p5, v2

    invoke-direct/range {v4 .. v15}, Ld98/x1;-><init>(Lf33/cs8;Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;Lk67/cb;Lh14/d9;Lh0/jh;Lh23/cm;ZLp69/j;Lp69/j;Li9/d;I)V

    iput-object v4, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final F(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;Lf16/p6;Lh9/m;I)Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;
    .locals 11

    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;

    sget-object v6, Lh9/l;->B:Lh9/bs;

    const/4 v4, 0x0

    const/4 v10, 0x0

    if-eqz v0, :cond_2

    move-object v3, p2

    check-cast v3, Lh9/bf;

    const v0, 0x76e165e4

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_0

    new-instance v0, Lf19/k3;

    invoke-direct {v0, p1, p0, v4}, Lf19/k3;-><init>(Lf16/p6;Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v0

    invoke-virtual {v3, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v0, Lh9/dq;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/dv3;

    if-eqz v0, :cond_1

    new-instance v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;

    invoke-direct {v4, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;-><init>(Lj18/dv3;)V

    :cond_1
    invoke-virtual {v3, v10}, Lh9/bf;->Z(Z)V

    goto/16 :goto_5

    :cond_2
    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;

    if-eqz v0, :cond_f

    move-object v3, p2

    check-cast v3, Lh9/bf;

    const v0, -0x2db69af9

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    move-object v7, p0

    check-cast v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;

    iget-object v0, v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;->B:Lj18/lz;

    iget-object v0, v0, Lj18/lz;->JZ:Ljava/lang/String;

    if-eqz v0, :cond_5

    const v0, 0x76e5b207

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_3

    new-instance v0, Lf19/k3;

    const/4 v1, 0x1

    invoke-direct {v0, p1, p0, v1}, Lf19/k3;-><init>(Lf16/p6;Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v0

    invoke-virtual {v3, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v0, Lh9/dq;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/lz;

    if-eqz v0, :cond_4

    iget-object v1, v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;->C:Ljava/util/List;

    new-instance v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;

    invoke-direct {v4, v0, v1}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;-><init>(Lj18/lz;Ljava/util/List;)V

    :cond_4
    invoke-virtual {v3, v10}, Lh9/bf;->Z(Z)V

    goto/16 :goto_3

    :cond_5
    const v0, 0x76e69b41

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p1}, Lf16/p6;->VH()Lf33/pv;

    move-result-object v8

    invoke-virtual {v3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_9

    iget-object v0, p1, Lf16/p6;->BH8:Ld54/q;

    invoke-virtual {p1}, Lf16/p6;->T7()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Ld54/q;->BH(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_7

    :cond_6
    const/4 v2, 0x0

    goto :goto_0

    :cond_7
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_8
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lj18/d04;

    instance-of v0, v5, Lj18/lz;

    if-eqz v0, :cond_8

    check-cast v5, Lj18/lz;

    iget-object v0, v5, Lj18/lz;->JX:Ljava/lang/String;

    iget-object v1, v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;->B:Lj18/lz;

    iget-object v1, v1, Lj18/lz;->JX:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object v0, v5, Lj18/lz;->K1:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    iget-object v1, v7, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;->B:Lj18/lz;

    iget-object v1, v1, Lj18/lz;->K1:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    if-ne v0, v1, :cond_8

    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v3, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {v3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v6, :cond_a

    new-instance v1, Le71/ck;

    const/16 v2, 0x12

    invoke-direct {v1, v0, p1, p0, v2}, Le71/ck;-><init>(ZLjava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v1}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v1

    invoke-virtual {v3, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v1, Lh9/dq;

    invoke-interface {v1}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lj18/lz;

    if-nez v5, :cond_b

    const v0, 0x76f02651

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    :goto_1
    invoke-virtual {v3, v10}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_b
    const v0, 0x76f02652

    invoke-virtual {v3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v3, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v3, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_c

    if-ne v4, v6, :cond_e

    :cond_c
    invoke-virtual {v8, v5}, Lf33/pv;->B38(Lj18/lz;)Lj18/lz;

    move-result-object v6

    iget-object v0, v8, Lf33/pv;->JX:Ljava/util/Map;

    iget-object v1, v5, Lj18/lz;->JX:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_d

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    :cond_d
    invoke-static {v5, v0}, Lf36/vw;->CW(Lj18/lz;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v0

    new-instance v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;

    invoke-direct {v4, v6, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;-><init>(Lj18/lz;Ljava/util/List;)V

    invoke-virtual {v3, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e
    check-cast v4, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$CollapsedToolCalls;

    goto :goto_1

    :goto_2
    invoke-virtual {v3, v10}, Lh9/bf;->Z(Z)V

    :goto_3
    invoke-virtual {v3, v10}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_f
    instance-of v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallRunDetail;

    if-eqz v0, :cond_10

    move-object v0, p2

    check-cast v0, Lh9/bf;

    const v1, -0x2db60599

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v0, v4}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_10
    move-object v0, p2

    check-cast v0, Lh9/bf;

    const v1, -0x2db5dd39

    invoke-virtual {v0, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v0, v4}, Lh9/bf;->Z(Z)V

    :goto_4
    move-object v4, p0

    :goto_5
    new-array v3, v10, [Ljava/lang/Object;

    check-cast p2, Lh9/bf;

    invoke-virtual {p2, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf16/c69;

    const/16 v2, 0xf

    invoke-direct {v1, v4, v2}, Lf16/c69;-><init>(Ljava/lang/Object;B)V

    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v3, p0, v0, p2}, Lk58/dm;->L([Ljava/lang/Object;Ljava/lang/Object;Lp69/b;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;

    return-object v0
.end method

.method public static final G(Lf16/p6;Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;Lp69/b;Lh14/h3;)V
    .locals 4

    iget-object v3, p0, Lf16/p6;->B84:Lf33/cs8;

    instance-of v0, p1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lf16/p6;->WQ()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lf16/p6;->WP()Lf16/c11;

    move-result-object v0

    sget-object v1, Lf16/c11;->CF:Lf16/c11;

    if-eq v0, v1, :cond_1

    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll07/h;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ll07/h;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v3}, Lf33/cs8;->B()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    iget-object p0, p0, Lf16/p6;->LS:Lf16/fz;

    iget-object v0, p0, Lf16/fz;->B:Lg21/k;

    sget-object v1, Lf16/cw;->C:Lf16/cw;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf16/cw;->FQ()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iget-object v0, v3, Lf33/cs8;->B:Lh9/cj;

    invoke-virtual {v0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, v3, Lf33/cs8;->C:Lh9/cf;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lh9/cf;->P(I)V

    return-void

    :cond_1
    instance-of v0, p1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PlanView;

    if-eqz v0, :cond_3

    iget-object v3, p3, Lh14/h3;->B:Ll08/j;

    iget-object v0, v3, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    invoke-virtual {p3}, Lh14/h3;->G()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg32/j;

    instance-of v0, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PlanView;

    if-eqz v0, :cond_2

    new-instance v0, Ld51/q;

    const/16 v1, 0x1a

    invoke-direct {v0, p1, v1}, Ld51/q;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Lh14/h2;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Lh14/h2;-><init>(B)V

    invoke-virtual {v3, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    goto :goto_0

    :cond_2
    invoke-virtual {p3, p1}, Lh14/h3;->X(Ljava/lang/Object;)V

    :goto_0
    return-void

    :cond_3
    invoke-virtual {p3, p1}, Lh14/h3;->X(Ljava/lang/Object;)V

    return-void
.end method

.method public static final H(Lf16/p6;Lj18/dv3;)Z
    .locals 2

    iget-object p0, p0, Lf16/p6;->B85:Lh9/b3;

    invoke-virtual {p0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;

    instance-of v1, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ToolCallDetail;->B:Lj18/dv3;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lj18/dv3;->CF:Ljava/lang/String;

    :cond_1
    iget-object p1, p1, Lj18/dv3;->CF:Ljava/lang/String;

    invoke-static {v1, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method
