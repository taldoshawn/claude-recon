.class public abstract Lcom/anthropic/claude/chat/bottomsheet/d2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;Ld98/mm;Ll08/j;Ld98/bb2;Ld98/c58;Lp69/g;Lp69/g;Lp69/k;Lf41/g8;Le00/lg;Lp25/bd;Ld77/d;Lp90/b8;Lp69/b;Le00/l8;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Le00/kv;Lh9/m;II)V
    .locals 75

    move-object/from16 v8, p17

    move-object/from16 v9, p1

    iget-object v0, v9, Ld98/mm;->W1:Le92/jc;

    move-object/from16 v28, v0

    iget-object v0, v9, Ld98/mm;->BB3:Le92/jx;

    move-object/from16 v74, v0

    iget-object v15, v9, Ld98/mm;->XB:Le89/gj;

    check-cast v8, Lh9/bf;

    const v0, -0x57c0800e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move/from16 v0, p19

    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_0

    const/16 p14, 0x0

    :cond_0
    const v0, 0x8000

    and-int v0, p19, v0

    if-eqz v0, :cond_1

    const/16 p15, 0x0

    :cond_1
    const/high16 v0, 0x10000

    and-int v0, p19, v0

    if-eqz v0, :cond_2

    const/16 p16, 0x0

    :cond_2
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v27

    sget-object v11, Lh9/l;->B:Lh9/bs;

    move-object/from16 v0, v27

    const/4 v7, 0x0

    if-ne v0, v11, :cond_3

    invoke-static {v7}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v27

    move-object/from16 v0, v27

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v27, Lh9/c6;

    const v0, 0xe000

    and-int v0, v0, p18

    xor-int/lit16 v0, v0, 0x6000

    move-object/from16 v3, p14

    const/4 v1, 0x1

    const/16 v2, 0x4000

    if-le v0, v2, :cond_4

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    move/from16 v0, p18

    and-int/lit16 v0, v0, 0x6000

    if-eq v0, v2, :cond_5

    const/4 v1, 0x0

    :cond_5
    move-object/from16 v13, p2

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_6

    if-ne v12, v11, :cond_8

    :cond_6
    if-eqz p14, :cond_7

    iget-object v12, v3, Le00/l8;->B:Ld37/bf;

    goto :goto_0

    :cond_7
    new-instance v12, Ld45/cr;

    const/16 v0, 0x13

    invoke-direct {v12, v13, v0}, Ld45/cr;-><init>(Ll08/j;B)V

    :goto_0
    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v12, Lp69/b;

    move-object v0, v13

    move-object v1, v9

    move-object v2, v12

    move-object v3, v8

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/chat/bottomsheet/bq;->F(Ll08/j;Ld98/mm;Lp69/b;Lh9/m;II)Lp69/g;

    move-result-object v73

    move-object/from16 v0, v73

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v5

    sget-object v0, Lj93/br;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Lp69/b;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    move-object/from16 v14, p0

    if-nez v0, :cond_9

    if-ne v10, v11, :cond_c

    :cond_9
    new-instance v10, Lcom/anthropic/claude/chat/bottomsheet/fc;

    new-instance v16, Ld98/bs7;

    move-object/from16 v2, v16

    const/16 v0, 0xe

    invoke-direct {v2, v14, v9, v0}, Ld98/bs7;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v0, Ld71/h7;

    move-object/from16 v2, p12

    move-object v3, v13

    move-object/from16 v4, v27

    const/4 v6, 0x2

    invoke-direct/range {v0 .. v6}, Ld71/h7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v1, p15

    move-object/from16 v2, v16

    invoke-direct {v10, v1, v2, v0}, Lcom/anthropic/claude/chat/bottomsheet/fc;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Ld98/bs7;Ld71/h7;)V

    if-nez p15, :cond_b

    if-nez p14, :cond_a

    invoke-interface/range {v29 .. v29}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_b

    :cond_a
    const/4 v10, 0x0

    :cond_b
    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v10, Lcom/anthropic/claude/chat/bottomsheet/fc;

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x0

    if-eqz p16, :cond_18

    if-eqz v10, :cond_18

    const v0, -0x699f9765

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v6, p18, 0x9

    const v0, -0x6b66038e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v5, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld98/ws;

    const/16 v2, 0x19

    invoke-direct {v1, v13, v5, v10, v2}, Ld98/ws;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lp69/b;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v4, v0

    and-int/lit16 v0, v6, 0x1c00

    xor-int/lit16 v1, v0, 0xc00

    move-object/from16 v2, p16

    const/16 v3, 0x800

    if-le v1, v3, :cond_d

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    :cond_d
    and-int/lit16 v0, v6, 0xc00

    if-ne v0, v3, :cond_f

    :cond_e
    const/4 v0, 0x1

    goto :goto_1

    :cond_f
    const/4 v0, 0x0

    :goto_1
    or-int/2addr v0, v4

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_10

    if-ne v4, v11, :cond_11

    :cond_10
    new-instance v17, Le00/ff;

    move-object/from16 v0, v17

    invoke-direct {v0, v10, v5, v7}, Le00/ff;-><init>(Lcom/anthropic/claude/chat/bottomsheet/fc;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails;B)V

    new-instance v4, Le00/ff;

    const/4 v0, 0x1

    invoke-direct {v4, v10, v5, v0}, Le00/ff;-><init>(Lcom/anthropic/claude/chat/bottomsheet/fc;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails;B)V

    new-instance v3, Le00/ff;

    const/4 v0, 0x2

    invoke-direct {v3, v10, v5, v0}, Le00/ff;-><init>(Lcom/anthropic/claude/chat/bottomsheet/fc;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionDetails;B)V

    move-object/from16 v0, v17

    invoke-static {v9, v2, v0, v4, v3}, Lcom/anthropic/claude/chat/bottomsheet/cf;->V(Ld98/mm;Le00/kv;Lp69/g;Le00/ff;Lp69/g;)Le89/rm;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11
    check-cast v4, Le89/rm;

    move-object/from16 v5, v16

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v17

    const/16 v3, 0x800

    if-le v1, v3, :cond_12

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    :cond_12
    and-int/lit16 v0, v6, 0xc00

    if-ne v0, v3, :cond_14

    :cond_13
    const/4 v3, 0x1

    goto :goto_2

    :cond_14
    const/4 v3, 0x0

    :goto_2
    or-int v3, v17, v3

    new-instance v0, Ld98/df5;

    const/16 v1, 0x17

    invoke-direct {v0, v5, v2, v1}, Ld98/df5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v3, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    iget-object v0, v15, Le89/gj;->BS:Le89/rp;

    if-nez v0, :cond_15

    const v0, -0x146c233e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/4 v4, 0x0

    goto :goto_3

    :cond_15
    const v1, -0x29f2f8e1

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    check-cast v0, Lf41/c1;

    invoke-virtual {v0, v4, v8}, Lf41/c1;->F(Le89/rm;Lh9/m;)Le89/rl;

    move-result-object v4

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_3
    if-nez v4, :cond_16

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto :goto_4

    :cond_16
    iget-object v0, v4, Le89/rl;->C:Lf16/bh6;

    if-eqz v0, :cond_17

    iget-object v1, v10, Lcom/anthropic/claude/chat/bottomsheet/fc;->F:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_17
    iget-object v0, v4, Le89/rl;->B:Ljava/lang/String;

    new-instance v1, Le00/fb;

    const/4 v2, 0x1

    invoke-direct {v1, v4, v5, v2}, Le00/fb;-><init>(Le89/rl;Lp69/b;B)V

    const v2, 0x6bef72e4

    invoke-static {v2, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x1c

    invoke-static {v0, v7, v7, v1, v2}, Ld72/nw;->BP(Ljava/lang/String;ZLi9/d;Li9/d;I)Lh14/d9;

    move-result-object v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x1

    const v26, 0x5ffff

    invoke-static/range {v16 .. v26}, Lh14/d9;->B(Lh14/d9;Ljava/lang/String;Lg82/p;Lg82/p;Li9/d;ZZLp69/b;ZLp69/k;I)Lh14/d9;

    move-result-object v0

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_4
    move-object/from16 v1, v27

    invoke-interface {v1, v0}, Lh9/c6;->setValue(Ljava/lang/Object;)V

    :goto_5
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_18
    const v0, 0x35adbcd0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_5

    :goto_6
    iget-object v0, v14, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;->B:Ljava/util/List;

    invoke-static {v0, v9, v8, v7}, Lcom/anthropic/claude/chat/bottomsheet/d2;->C(Ljava/util/List;Ld98/mm;Lh9/m;I)V

    sget-object v0, Lm4/cm;->F:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v72

    check-cast v72, Lm4/cg;

    const v0, -0x699f7cf0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lh14/j6;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v16, v4

    check-cast v16, Lh14/j5;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    const/4 v3, 0x1

    if-ne v0, v11, :cond_1b

    if-nez p14, :cond_19

    if-nez p15, :cond_19

    iget-boolean v0, v14, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;->D:Z

    if-nez v0, :cond_19

    invoke-interface/range {v29 .. v29}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_1a

    if-eqz v16, :cond_19

    invoke-virtual/range {v16 .. v16}, Lh14/j5;->J()Z

    move-result v0

    if-eq v0, v3, :cond_1a

    :cond_19
    const/4 v1, 0x0

    :cond_1a
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1b
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1c

    const/4 v4, 0x0

    :cond_1c
    check-cast v4, Lh14/j5;

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v70

    if-nez v0, :cond_1d

    move-object/from16 v0, v70

    if-ne v0, v11, :cond_1f

    :cond_1d
    const/16 v70, 0x0

    if-eqz v4, :cond_1e

    new-instance v70, Le00/lf;

    new-instance v0, Ld98/dk;

    move-object/from16 v1, p3

    invoke-direct {v0, v13, v1, v3}, Ld98/dk;-><init>(Ll08/j;Ld98/bb2;B)V

    move-object/from16 v1, v70

    invoke-direct {v1, v4, v0}, Le00/lf;-><init>(Lh14/j5;Ld98/dk;)V

    :cond_1e
    move-object/from16 v0, v70

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1f
    check-cast v70, Le00/lf;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le00/gv;

    invoke-direct {v1, v4, v12, v7}, Le00/gv;-><init>(Lh14/j5;Lp69/b;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v34

    check-cast v34, Lp69/b;

    iget-object v0, v14, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;->B:Ljava/util/List;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v69

    if-nez v0, :cond_20

    move-object/from16 v0, v69

    if-ne v0, v11, :cond_21

    :cond_20
    sget-object v0, Lh9/bs;->CL:Lh9/bs;

    new-instance v1, Le00/fm;

    const/4 v2, 0x3

    invoke-direct {v1, v2, v9, v14}, Le00/fm;-><init>(BLd98/mm;Ljava/lang/Object;)V

    sget-object v2, Lh9/dl;->B:Lf75/q;

    new-instance v69, Lh9/b3;

    move-object/from16 v2, v69

    invoke-direct {v2, v0, v1}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_21
    check-cast v69, Lh9/dq;

    if-nez p15, :cond_24

    const v0, 0x35bf0993

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-interface/range {v69 .. v69}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ld98/d67;

    iget-object v0, v4, Ld98/d67;->JX:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_22

    const/4 v4, 0x0

    :cond_22
    sget-object v0, Ld98/d67;->K3:Ld98/d67;

    shr-int/lit8 v0, p18, 0x3

    and-int/lit16 v0, v0, 0x380

    move-object/from16 v1, p13

    invoke-static {v9, v4, v1, v8, v0}, Ld72/nh;->J(Ld98/mm;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    invoke-interface/range {v69 .. v69}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld98/d67;

    iget-object v0, v0, Ld98/d67;->JX:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_23

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    return-void

    :cond_23
    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_7

    :cond_24
    const v0, 0x35c156f0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_7
    const v0, 0x7aa88e1c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const-class v0, Lg68/b;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg68/b;

    invoke-virtual {v0}, Lg68/b;->G()Lc78/dh;

    move-result-object v0

    invoke-static {v0}, Lf07/t;->BH(Lc78/dh;)Z

    move-result v0

    if-nez v0, :cond_25

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/4 v6, 0x0

    goto :goto_8

    :cond_25
    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_26

    if-ne v6, v11, :cond_27

    :cond_26
    new-instance v6, Le00/gw;

    invoke-direct {v6, v9, v12}, Le00/gw;-><init>(Ld98/mm;Lp69/b;)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_27
    check-cast v6, Lp69/g;

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_8
    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v4, p5

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v55

    if-nez v0, :cond_28

    move-object/from16 v0, v55

    if-ne v0, v11, :cond_2a

    :cond_28
    const/16 v55, 0x0

    if-eqz p5, :cond_29

    new-instance v55, Le00/gb;

    move-object/from16 v0, v55

    invoke-direct {v0, v12, v4, v3}, Le00/gb;-><init>(Lp69/b;Lp69/g;B)V

    :cond_29
    move-object/from16 v0, v55

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2a
    check-cast v55, Lp69/g;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v4, p6

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v56

    if-nez v0, :cond_2b

    move-object/from16 v0, v56

    if-ne v0, v11, :cond_2c

    :cond_2b
    new-instance v56, Lcom/anthropic/claude/chat/bottomsheet/d0;

    move-object/from16 v0, v56

    invoke-direct {v0, v12, v4}, Lcom/anthropic/claude/chat/bottomsheet/d0;-><init>(Lp69/b;Lp69/g;)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2c
    check-cast v56, Lp69/g;

    const-class v0, Ld98/s0;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v32

    check-cast v32, Ld98/s0;

    invoke-static {v8}, Ld74/bm;->CP(Lh9/m;)Le00/kr;

    move-result-object v71

    iget-boolean v0, v14, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;->D:Z

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_2d

    if-ne v12, v11, :cond_30

    :cond_2d
    iget-boolean v0, v14, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;->D:Z

    const/4 v12, 0x0

    if-nez v0, :cond_2f

    const/16 v2, 0x14

    if-eqz v10, :cond_2e

    new-instance v4, Lp70/b7;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    new-instance v0, Le00/fw;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Le00/fw;-><init>(B)V

    new-instance v1, Ld3/dd;

    invoke-direct {v1, v2}, Ld3/dd;-><init>(B)V

    invoke-virtual {v9, v0, v1, v7}, Ld98/mm;->B47(Lp69/b;Lp69/g;Z)Li9/d;

    move-result-object v0

    if-eqz v0, :cond_2f

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/d1;

    invoke-direct {v0, v4, v9, v10}, Lcom/anthropic/claude/chat/bottomsheet/d1;-><init>(Lp70/b7;Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/fc;)V

    new-instance v12, Li9/d;

    const v1, -0x35969ffa    # -3823617.5f

    invoke-direct {v12, v1, v0, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    goto :goto_9

    :cond_2e
    new-instance v0, Ld45/cr;

    invoke-direct {v0, v13, v2}, Ld45/cr;-><init>(Ll08/j;B)V

    new-instance v1, Ld56/br;

    const/4 v2, 0x5

    invoke-direct {v1, v13, v2}, Ld56/br;-><init>(Ll08/j;B)V

    invoke-virtual {v9, v0, v1, v3}, Ld98/mm;->B47(Lp69/b;Lp69/g;Z)Li9/d;

    move-result-object v12

    :cond_2f
    :goto_9
    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_30
    check-cast v12, Lp69/l;

    iget-object v0, v15, Le89/gj;->C1:Le89/tz;

    iget-object v4, v15, Le89/gj;->C1:Le89/tz;

    if-nez v0, :cond_31

    const v0, 0x35d18058

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto :goto_a

    :cond_31
    const v1, -0x699e6737

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-interface {v0, v8}, Le89/tz;->LB(Lh9/m;)Z

    move-result v0

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    :goto_a
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v38

    if-nez v4, :cond_32

    const v0, 0x35d2f8b4

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    goto :goto_b

    :cond_32
    const v0, -0x699e5b13

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-interface {v4, v8}, Le89/tz;->FW(Lh9/m;)Z

    move-result v0

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    :goto_b
    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v39

    if-eqz v4, :cond_33

    invoke-interface {v4}, Le89/tz;->GQ()Z

    move-result v0

    const/16 v40, 0x1

    if-eq v0, v3, :cond_34

    :cond_33
    const/16 v40, 0x0

    :cond_34
    sget-object v0, Ld98/dh;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Ld98/dg;

    invoke-interface/range {v69 .. v69}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ld98/d67;

    invoke-virtual/range {p1 .. p1}, Ld98/mm;->XG()Z

    move-result v0

    iget-boolean v1, v5, Ld98/d67;->JZ:Z

    if-eqz v1, :cond_35

    const/16 v36, 0x2

    if-nez v0, :cond_36

    :cond_35
    const/16 v36, 0x1

    if-nez v1, :cond_36

    iget-boolean v0, v5, Ld98/d67;->K0:Z

    const/16 v36, 0x4

    if-nez v0, :cond_36

    const/16 v36, 0x3

    :cond_36
    move-object/from16 v2, p4

    iget-object v5, v2, Ld98/c58;->L:Le89/sb;

    and-int/lit8 v0, p18, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    if-le v0, v1, :cond_37

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_38

    :cond_37
    and-int/lit8 v0, p18, 0x30

    if-ne v0, v1, :cond_39

    :cond_38
    const/4 v1, 0x1

    goto :goto_c

    :cond_39
    const/4 v1, 0x0

    :goto_c
    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v55

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v56

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, p7

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v34

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, p3

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-static/range {v36 .. v36}, Ld2/fn;->X(I)I

    move-result v1

    invoke-virtual {v8, v1}, Lh9/bf;->J(I)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, p8

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, p9

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move/from16 v1, v38

    invoke-virtual {v8, v1}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    move/from16 v1, v39

    invoke-virtual {v8, v1}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    move/from16 v1, v40

    invoke-virtual {v8, v1}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v32

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v71

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v33

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v17

    if-nez v0, :cond_3a

    move-object/from16 v0, v17

    if-ne v0, v11, :cond_40

    :cond_3a
    const/16 v37, 0x0

    if-eqz v4, :cond_3b

    new-instance v37, Ld48/f;

    move-object/from16 v0, v37

    const/16 v1, 0x1c

    invoke-direct {v0, v4, v1}, Ld48/f;-><init>(Ljava/lang/Object;B)V

    :cond_3b
    iget-object v0, v15, Le89/gj;->C2:Le89/v3;

    const/16 v41, 0x0

    if-eqz v0, :cond_3c

    new-instance v41, Ld48/f;

    move-object/from16 v1, v41

    const/16 v5, 0x1d

    invoke-direct {v1, v0, v5}, Ld48/f;-><init>(Ljava/lang/Object;B)V

    :cond_3c
    invoke-virtual/range {p1 .. p1}, Ld98/mm;->F3()Z

    move-result v42

    iget-object v0, v15, Le89/gj;->C9:Le89/w4;

    const/16 v43, 0x0

    if-eqz v0, :cond_3d

    new-instance v1, Ld38/dk;

    const/16 v5, 0xa

    invoke-direct {v1, v0, v5}, Ld38/dk;-><init>(Ljava/lang/Object;B)V

    new-instance v43, Li9/d;

    move-object/from16 v0, v43

    const v5, -0x5cea3ea4

    invoke-direct {v0, v5, v1, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    :cond_3d
    const/16 v44, 0x0

    if-eqz v4, :cond_3e

    new-instance v0, Ld38/dk;

    const/16 v1, 0xb

    invoke-direct {v0, v4, v1}, Ld38/dk;-><init>(Ljava/lang/Object;B)V

    new-instance v44, Li9/d;

    move-object/from16 v1, v44

    const v4, 0xb7ab6bf

    invoke-direct {v1, v4, v0, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    :cond_3e
    iget-object v0, v9, Ld98/mm;->PX:Lc09/b6;

    invoke-virtual {v0}, Lc09/b6;->Q()Ld98/ct4;

    move-result-object v0

    iget-object v0, v0, Ld98/ct4;->CF:Lf60/d2;

    invoke-interface {v0}, Lf60/d2;->C7()Lf60/d1;

    move-result-object v48

    iget-object v0, v15, Le89/gj;->C7:Le89/vn;

    move-object/from16 v67, v0

    new-instance v16, Lcom/anthropic/claude/chat/bottomsheet/cv;

    const-string v21, "5b9d672866c6"

    const-string v20, ""

    move-object/from16 v18, v28

    const/16 v17, 0x2

    invoke-direct/range {v16 .. v22}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v19, Lcom/anthropic/claude/chat/bottomsheet/cw;

    const-string v24, "19ffba235c3d"

    const-string v23, ""

    move-object/from16 v21, v28

    const/16 v20, 0x1

    invoke-direct/range {v19 .. v25}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v22, Lcom/anthropic/claude/chat/bottomsheet/cx;

    const-string v27, "eb97e20ad5bd"

    const-string v26, ""

    move-object/from16 v24, v28

    const/16 v23, 0x1

    const/16 v28, 0x0

    invoke-direct/range {v22 .. v28}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    iget-object v0, v2, Ld98/c58;->L:Le89/sb;

    move-object/from16 v61, v0

    iget-object v1, v15, Le89/gj;->BW:Le89/sj;

    const/4 v0, 0x0

    if-eqz v1, :cond_3f

    new-instance v0, Ld45/c5;

    move-object/from16 v2, p3

    move-object v3, v13

    const/4 v4, 0x1

    const/16 v5, 0xa

    invoke-direct/range {v0 .. v5}, Ld45/c5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    :cond_3f
    new-instance v25, Lcom/anthropic/claude/chat/bottomsheet/cz;

    const-string v30, "dde6e80b8546"

    const-string v29, ""

    move-object/from16 v27, p1

    const/16 v26, 0x2

    const/16 v31, 0x1

    invoke-direct/range {v25 .. v31}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    iget-object v1, v9, Ld98/mm;->BB4:Le92/kd;

    move-object/from16 v68, v1

    new-instance v17, Le00/gg;

    new-instance v1, Ld98/bs7;

    move-object/from16 v3, p11

    const/16 v2, 0xf

    invoke-direct {v1, v3, v9, v2}, Ld98/bs7;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v2, -0x2d908014

    invoke-static {v2, v1}, Li9/k;->C(ILjava/lang/Object;)Li9/d;

    move-result-object v35

    new-instance v45, Le00/gx;

    move-object/from16 v1, v32

    move-object/from16 v2, v45

    invoke-direct {v2, v1, v7}, Le00/gx;-><init>(Ld98/s0;B)V

    new-instance v46, Le00/gx;

    move-object/from16 v2, v46

    const/4 v3, 0x1

    invoke-direct {v2, v1, v3}, Le00/gx;-><init>(Ld98/s0;B)V

    new-instance v26, Le00/cj;

    move-object/from16 v28, p2

    move-object/from16 v29, p3

    move-object/from16 v30, v71

    const/16 v31, 0x5

    invoke-direct/range {v26 .. v31}, Le00/cj;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v27, Ld44/fh;

    move-object/from16 v28, p1

    move-object/from16 v29, p2

    move-object/from16 v30, v34

    move-object/from16 v31, p3

    move-object/from16 v32, v71

    const/16 v34, 0xb

    invoke-direct/range {v27 .. v34}, Ld44/fh;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v60, Ld56/br;

    move-object/from16 v1, v60

    const/4 v2, 0x6

    invoke-direct {v1, v13, v2}, Ld56/br;-><init>(Ll08/j;B)V

    new-instance v63, Lcom/anthropic/claude/chat/bottomsheet/cr;

    move-object/from16 v1, v63

    invoke-direct {v1, v9}, Lcom/anthropic/claude/chat/bottomsheet/cr;-><init>(Ld98/mm;)V

    new-instance v65, Lcom/anthropic/claude/chat/bottomsheet/cs;

    move-object/from16 v1, v65

    invoke-direct {v1, v9}, Lcom/anthropic/claude/chat/bottomsheet/cs;-><init>(Ld98/mm;)V

    new-instance v66, Lcom/anthropic/claude/chat/bottomsheet/ct;

    move-object/from16 v1, v66

    invoke-direct {v1, v9}, Lcom/anthropic/claude/chat/bottomsheet/ct;-><init>(Ld98/mm;)V

    move-object/from16 v34, v17

    move-object/from16 v47, p8

    move-object/from16 v49, v12

    move-object/from16 v50, p9

    move-object/from16 v51, v16

    move-object/from16 v52, v19

    move-object/from16 v53, v22

    move-object/from16 v54, v6

    move-object/from16 v57, v26

    move-object/from16 v58, p7

    move-object/from16 v59, v27

    move-object/from16 v62, v0

    move-object/from16 v64, v25

    invoke-direct/range {v34 .. v68}, Le00/gg;-><init>(Lp69/k;ILp69/k;ZZZLp69/k;ZLp69/l;Lp69/l;Lp69/b;Lp69/b;Lf41/g8;Lf60/d1;Lp69/l;Le00/lg;Lp69/j;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/k;Lp69/g;Lp69/g;Le89/sb;Lp69/j;Lp69/g;Lp69/j;Lp69/g;Lp69/m;Le89/vn;Le92/kd;)V

    move-object/from16 v0, v17

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_40
    check-cast v17, Le00/gg;

    invoke-interface/range {v69 .. v69}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld98/d67;

    iget-object v0, v0, Ld98/d67;->K1:Ljava/util/ArrayList;

    move-object/from16 v28, v0

    invoke-interface/range {v69 .. v69}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld98/d67;

    iget-object v12, v0, Ld98/d67;->K2:Ljava/lang/String;

    iget-object v13, v14, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;->C:Le65/c6;

    iget-boolean v15, v14, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCollapsedTools;->D:Z

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/cl;

    const-string v5, "c600896e023c"

    const-string v4, ""

    move-object v2, v9

    const/4 v1, 0x2

    const/4 v3, 0x0

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    move/from16 v1, v16

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v23

    check-cast v23, Lp70/m;

    move-object/from16 v11, v74

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v16

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/cm;

    const-string v5, "9dd249413b9a"

    const-string v4, ""

    move-object v2, v11

    const/4 v1, 0x1

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    move/from16 v1, v16

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp70/m;

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v16

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/cn;

    const-string v5, "269beec07967"

    const-string v4, ""

    const/4 v1, 0x0

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    move/from16 v1, v16

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Lp70/m;

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v16

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/cp;

    const-string v5, "59d098bdd286"

    const-string v4, ""

    const/4 v1, 0x1

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    move/from16 v1, v16

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lp70/m;

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v16

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/cq;

    const-string v5, "e077ea70061a"

    const-string v4, ""

    const/4 v1, 0x0

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    move/from16 v1, v16

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lp70/m;

    if-nez v10, :cond_41

    const v0, -0x699baaf9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_d

    :cond_41
    const v0, -0x699ba760

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/dq8;

    const/16 v2, 0xb

    invoke-direct {v1, v10, v2}, Ld98/dq8;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/g;

    move-object v1, v9

    move-object v4, v8

    const/4 v5, 0x0

    const/4 v6, 0x4

    invoke-static/range {v1 .. v6}, Le54/d7;->N(Ld98/mm;Lp69/g;Lp69/g;Lh9/m;II)Lh99/f;

    move-result-object p10

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_d
    invoke-static {v8}, Le52/gl;->B(Lh9/m;)Lp23/b8;

    move-result-object v24

    move-object/from16 v0, v71

    iget-object v0, v0, Le00/kr;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v25

    check-cast v23, Lp69/j;

    move-object/from16 v4, v72

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    move/from16 v1, p18

    and-int/lit16 v0, v1, 0x380

    xor-int/lit16 v0, v0, 0x180

    move-object/from16 v5, p12

    const/16 v2, 0x100

    if-le v0, v2, :cond_42

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_43

    :cond_42
    and-int/lit16 v0, v1, 0x180

    const/4 v1, 0x0

    if-ne v0, v2, :cond_44

    :cond_43
    const/4 v1, 0x1

    :cond_44
    or-int/2addr v1, v3

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Le00/gt;

    invoke-direct {v1, v4, v5, v9, v7}, Le00/gt;-><init>(Lm4/cg;Lp90/b8;Ld98/mm;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lp69/g;

    check-cast v18, Lp69/g;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/qg;

    const/16 v2, 0x19

    invoke-direct {v1, v9, v2}, Ld98/qg;-><init>(Ld98/mm;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lp69/b;

    check-cast v20, Lp69/b;

    check-cast v21, Lp69/g;

    check-cast v22, Lp69/b;

    new-instance v0, Le00/cc;

    const/4 v1, 0x7

    invoke-direct {v0, v9, v14, v1}, Le00/cc;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x13478c8b

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v26

    const/high16 v0, 0x70000

    and-int v0, v0, p18

    const/high16 v3, 0x30000

    xor-int/2addr v0, v3

    move-object/from16 v2, p15

    const/4 v1, 0x1

    const/high16 v4, 0x20000

    if-le v0, v4, :cond_45

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_46

    :cond_45
    and-int v0, p18, v3

    if-eq v0, v4, :cond_46

    const/4 v1, 0x0

    :cond_46
    new-instance v0, Le00/dr;

    const/4 v3, 0x1

    invoke-direct {v0, v2, v3}, Le00/dr;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v27

    check-cast v27, Lp69/b;

    shr-int/lit8 v0, p18, 0x6

    and-int/lit8 v32, v0, 0x70

    shl-int/lit8 v0, p18, 0xf

    const/high16 v1, 0x70000000

    and-int/2addr v0, v1

    const/high16 v33, 0xc00000

    or-int v33, v33, v0

    move-object/from16 v9, v28

    move-object/from16 v11, v17

    move-object v14, v13

    move-object/from16 v13, v23

    move-object/from16 v17, v73

    move-object/from16 v23, p10

    move-object/from16 v28, p14

    move-object/from16 v29, v70

    move-object/from16 v30, v10

    move-object/from16 v10, p13

    move-object/from16 v31, v8

    const/16 v34, 0x0

    const/16 v35, 0x0

    invoke-static/range {v9 .. v35}, Lcom/anthropic/claude/chat/bottomsheet/ck;->B(Ljava/util/List;Lp69/b;Le00/gj;Ljava/lang/String;Lp69/j;Le65/c6;ZLp69/g;Lp69/g;Lp69/g;Lp69/b;Lp69/b;Lp69/g;Lp69/b;Lp25/bd;Lp23/b8;ZLp69/j;Lp69/b;Le00/l8;Le00/lf;Lcom/anthropic/claude/chat/bottomsheet/fc;Lh9/m;IIII)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final C(Ljava/util/List;Ld98/mm;Lh9/m;I)V
    .locals 6

    check-cast p2, Lh9/bf;

    const v0, -0x6bae2d82

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, p1, p3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, v0}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v4, p1, Ld98/mm;->S5:Le98/x;

    const/4 v2, 0x0

    if-nez v4, :cond_0

    const v0, 0x1dbff092

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    :goto_0
    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_0
    const v0, 0x1dbff093

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    const v0, -0x38d8bf50

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    new-instance v3, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p0, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le65/c6;

    iget-object v0, v0, Le65/c6;->B:Ljava/lang/String;

    invoke-static {v0, v3}, Ld54/ss;->Z(Ljava/lang/String;Ljava/util/ArrayList;)V

    goto :goto_1

    :cond_1
    invoke-static {v3}, Lp52/b2;->BS(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/d5;

    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    const v5, 0x7287310

    invoke-virtual {p2, v5, v1}, Lh9/bf;->C8(ILjava/lang/Object;)V

    invoke-virtual {v4, v0, p2, v2}, Le98/x;->B(Ljava/lang/String;Lh9/m;I)V

    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_2
    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_3
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v1, Le00/b1;

    const/4 v2, 0x2

    invoke-direct {v1, p0, p1, p3, v2}, Le00/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4
    return-void
.end method

.method public static final D(Le00/l6;Ld77/d;Le92/kd;Lh9/m;I)V
    .locals 11

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x10f1e669

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p0, p4, p4}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p3, p1, p4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p3, p2, p4, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    invoke-static {p3, v5}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_4

    .line 26
    .line 27
    iget-object v0, p0, Le00/l6;->C:Le65/c6;

    .line 28
    .line 29
    iget-object v1, v0, Le65/c6;->B:Ljava/lang/String;

    .line 30
    .line 31
    iget v4, v0, Le65/c6;->C:I

    .line 32
    .line 33
    iget v6, v0, Le65/c6;->D:I

    .line 34
    .line 35
    new-instance v3, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, ":"

    .line 44
    .line 45
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    iget-object v0, p0, Le00/l6;->F:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    const/4 v0, 0x0

    .line 70
    :cond_0
    iget-object v1, p0, Le00/l6;->D:Ljava/lang/String;

    .line 71
    .line 72
    iget-boolean v2, p0, Le00/l6;->G:Z

    .line 73
    .line 74
    iget-boolean v4, p0, Le00/l6;->B:Z

    .line 75
    .line 76
    if-eqz v4, :cond_1

    .line 77
    .line 78
    const-string v4, "thinking:"

    .line 79
    .line 80
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    goto :goto_0

    .line 85
    :cond_1
    const-string v4, "narration:"

    .line 86
    .line 87
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    :goto_0
    iget-object v6, p0, Le00/l6;->H:Lh0/f4;

    .line 92
    .line 93
    and-int/lit16 v3, v5, 0x380

    .line 94
    .line 95
    const/16 v7, 0x100

    .line 96
    .line 97
    if-eq v3, v7, :cond_2

    .line 98
    .line 99
    and-int/lit16 v3, v5, 0x200

    .line 100
    .line 101
    const/4 v7, 0x0

    .line 102
    if-eqz v3, :cond_3

    .line 103
    .line 104
    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_3

    .line 109
    .line 110
    :cond_2
    const/4 v7, 0x1

    .line 111
    :cond_3
    const/4 v8, 0x4

    .line 112
    invoke-static {v5, v8}, Lg51/r;->D(II)Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    or-int/2addr v3, v7

    .line 117
    new-instance v7, Le00/fg;

    .line 118
    .line 119
    invoke-direct {v7, p2, p0, v8}, Le00/fg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 120
    .line 121
    .line 122
    invoke-static {p3, v3, v7}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    check-cast v7, Lp69/g;

    .line 127
    .line 128
    shl-int/lit8 v3, v5, 0x9

    .line 129
    .line 130
    const v5, 0xe000

    .line 131
    .line 132
    .line 133
    and-int/2addr v3, v5

    .line 134
    or-int/lit8 v9, v3, 0x30

    .line 135
    .line 136
    move-object v3, p1

    .line 137
    move-object v8, p3

    .line 138
    const/4 v5, 0x0

    .line 139
    invoke-static/range {v0 .. v9}, Ld77/dv;->P(Ljava/lang/String;Ljava/lang/String;ZLd77/d;Ljava/lang/String;Lj6/w;Lh0/f4;Lp69/g;Lh9/m;I)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_4
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 144
    .line 145
    .line 146
    :goto_1
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-eqz v0, :cond_5

    .line 151
    .line 152
    new-instance v10, Ld79/b1;

    .line 153
    .line 154
    move p3, p4

    .line 155
    const/16 p4, 0x1c

    .line 156
    .line 157
    invoke-direct/range {v10 .. v15}, Ld79/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 158
    .line 159
    .line 160
    iput-object v10, v0, Lh9/ct;->F:Lp69/j;

    .line 161
    .line 162
    :cond_5
    return-void
.end method
