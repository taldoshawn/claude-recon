.class public abstract Lcom/anthropic/claude/code/remote/bottomsheet/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lh14/h3;Lp69/b;Lh9/m;I)V
    .locals 9

    check-cast p2, Lh9/bf;

    const v0, -0x233a771a

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, p1, p3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, v0}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {p0}, Lh14/h3;->Q()Z

    move-result v0

    const/4 v8, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v2

    if-eqz v2, :cond_b

    new-instance v0, Lf19/l;

    invoke-direct {v0, p0, p1, p3, v8}, Lf19/l;-><init>(Lh14/h3;Lp69/b;IB)V

    :goto_0
    iput-object v0, v2, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    sget-object v0, Lm4/cm;->M:Lh9/b0;

    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ll4/c;

    invoke-static {p2}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v7

    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    sget-object v5, Lh9/l;->B:Lh9/bs;

    if-ne v0, v5, :cond_6

    invoke-virtual {v3}, Ll4/c;->B()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_4

    invoke-static {}, Lj4/k;->B()Lj4/l;

    move-result-object v2

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lj4/l;->G()Lp69/g;

    move-result-object v4

    :cond_1
    invoke-static {v2}, Lj4/k;->C(Lj4/l;)Lj4/l;

    move-result-object v6

    :try_start_0
    invoke-virtual {v7}, Lk61/h;->BD()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-interface {p1}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_2
    :goto_1
    const/4 v1, 0x1

    :cond_3
    invoke-static {v2, v6, v4}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    const/4 v0, 0x0

    if-eqz v1, :cond_5

    goto :goto_3

    :goto_2
    invoke-static {v2, v6, v4}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    throw v0

    :cond_4
    :goto_3
    const/4 v0, 0x1

    :cond_5
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {p2, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_9

    const v0, -0x3e78d8cc

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p2, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p2, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_7

    if-ne v2, v5, :cond_8

    :cond_7
    new-instance v2, Lf16/c50;

    const/16 v0, 0x1d

    invoke-direct {v2, p0, v3, v0}, Lf16/c50;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p2, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v2, Lp69/b;

    invoke-static {v8, v2, p2, v8}, Lk51/b4;->B(ILp69/b;Lh9/m;I)V

    :goto_4
    invoke-virtual {p2, v8}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_9
    const v0, 0x6f5f5c3c

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    goto :goto_4

    :cond_a
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_5
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v2

    if-eqz v2, :cond_b

    new-instance v0, Lf19/l;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p3, v1}, Lf19/l;-><init>(Lh14/h3;Lp69/b;IB)V

    goto/16 :goto_0

    :cond_b
    return-void
.end method

.method public static final C(Lp69/g;Lh9/m;)Lf19/k;
    .locals 33

    move-object/from16 v8, p1

    check-cast v8, Lh9/bf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v13, v9, :cond_0

    new-instance v13, Lf36/np;

    invoke-direct {v13}, Lf36/np;-><init>()V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v13, Lf36/np;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    const/4 v12, 0x0

    if-ne v14, v9, :cond_1

    invoke-static {v12}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v14

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v14, Lh9/c6;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v9, :cond_2

    invoke-static {v8}, Lh0/ct;->B0(Lh9/bf;)Lm3/cf;

    move-result-object v15

    :cond_2
    check-cast v15, Lm3/cf;

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld71/ph;

    const/16 v2, 0x11

    invoke-direct {v1, v15, v2}, Ld71/ph;-><init>(Lm3/cf;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh14/j6;->B(Lp69/b;Lh9/m;)Lh14/j5;

    move-result-object v0

    const-class v1, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    new-instance v1, Lf16/cz3;

    const/16 v3, 0x19

    invoke-direct {v1, v3}, Lf16/cz3;-><init>(B)V

    invoke-static {v8, v12, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lp69/g;

    move-object/from16 v4, p0

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v3, Le46/l;

    const/16 v5, 0x18

    invoke-direct {v3, v4, v5}, Le46/l;-><init>(Lp69/g;B)V

    invoke-static {v8, v1, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lp69/g;

    new-instance v1, Lf16/c50;

    const/16 v3, 0x1c

    invoke-direct {v1, v0, v13, v3}, Lf16/c50;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v25

    move-object/from16 v3, v25

    if-ne v3, v9, :cond_3

    sget-object v25, Lf19/m;->CG:Lf19/m;

    move-object/from16 v3, v25

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v25, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v9, :cond_4

    sget-object v4, Lf19/m;->CH:Lf19/m;

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v4, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_5

    new-instance v7, Lf19/m;

    const/4 v3, 0x4

    invoke-direct {v7, v3}, Lf19/m;-><init>(B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v7, Lp69/b;

    sget-object v6, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Closed;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Closed;

    const/4 v3, 0x1

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v10

    const v3, 0x2e64fbd5

    invoke-virtual {v8, v3}, Lh9/bf;->CD(I)V

    const/16 v3, 0x8

    const/4 v6, 0x2

    invoke-static {v10, v12, v8, v3, v6}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    new-instance v4, Le77/t;

    const/16 v5, 0xe

    invoke-direct {v4, v10, v14, v12, v5}, Le77/t;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    invoke-static {v8, v3, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/j;

    invoke-static {v8, v10, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    invoke-static {v2, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v3, :cond_6

    if-ne v11, v9, :cond_7

    :cond_6
    new-instance v11, Lf16/df;

    invoke-direct {v11, v5, v10, v6}, Lf16/df;-><init>(Lh14/b4;Ll08/j;B)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v11, Lp69/b;

    const v3, -0x28de18e5

    invoke-static {v3, v12, v8}, Le8/l;->M(IZLh9/bf;)Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v3, v19

    if-ne v3, v9, :cond_8

    invoke-static {v12, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v19

    :cond_8
    check-cast v19, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_9

    invoke-static {v12}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v3, Lh9/c6;

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v6, v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v6, :cond_a

    if-ne v4, v9, :cond_b

    :cond_a
    new-instance v4, Ld37/b8;

    const/16 v6, 0x11

    invoke-direct {v4, v11, v6}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v4, Lp69/b;

    new-instance v29, Le58/c1;

    move-object/from16 v6, v29

    const/16 v7, 0x10

    invoke-direct {v6, v11, v1, v7}, Le58/c1;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v20, Lh14/h9;->CF:Lh14/h9;

    sget-object v22, Lh14/gz;->CG:Lh14/gz;

    move-object/from16 v16, v3

    move-object/from16 v17, v2

    move-object/from16 v18, v10

    move-object/from16 v27, v5

    move-object/from16 v28, v4

    move-object/from16 v30, v8

    const/16 v24, 0x0

    const/16 v26, 0x0

    const v31, 0x36e06

    const/16 v32, 0x0

    invoke-static/range {v16 .. v32}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v1, :cond_c

    if-ne v12, v9, :cond_d

    :cond_c
    new-instance v12, Lh14/h3;

    move-object v1, v12

    move-object v2, v10

    move-object/from16 v4, v19

    move-object v6, v11

    invoke-direct/range {v1 .. v6}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v12, Lh14/h3;

    iput-object v12, v15, Lm3/cf;->B:Ljava/lang/Object;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_e

    if-ne v3, v9, :cond_f

    :cond_e
    new-instance v3, Lf19/k;

    invoke-direct {v3, v12, v13, v14, v0}, Lf19/k;-><init>(Lh14/h3;Lf36/np;Lh9/c6;Lh14/j5;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_f
    check-cast v3, Lf19/k;

    return-object v3
.end method
