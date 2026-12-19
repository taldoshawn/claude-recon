.class public abstract Lcom/anthropic/claude/chat/approval/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lh14/g1;->H:Le4/d3;

    sget-object v1, Lo6/r;->CF:Lo6/r;

    invoke-static {v0, v1}, Le4/q;->R(Le4/cz;Lo6/r;)F

    move-result v0

    sput v0, Lcom/anthropic/claude/chat/approval/c;->B:F

    return-void
.end method

.method public static final B(Lf88/hn;Lp69/b;Lp69/b;Lp69/b;Lh14/gz;Lh9/m;I)V
    .locals 35

    move-object/from16 v8, p5

    check-cast v8, Lh9/bf;

    const v0, -0x7bff2a67

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v1, p6

    invoke-static {v8, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v15, p3

    invoke-static {v8, v15, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    and-int/lit16 v0, v1, 0x6000

    if-nez v0, :cond_1

    invoke-virtual/range {p4 .. p4}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_0

    const/16 v1, 0x4000

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    invoke-static {v8, v3}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_17

    sget-object v6, Lcom/anthropic/claude/chat/approval/ScheduleTaskSheetPage$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/approval/ScheduleTaskSheetPage$Dismissed;

    new-instance v0, Ld98/cj1;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, Ld98/cj1;-><init>(B)V

    const/4 v12, 0x0

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lp69/b;

    shr-int/lit8 v0, v3, 0x9

    and-int/lit8 v14, v0, 0x70

    const v17, 0xc00c06

    or-int v17, v14, v17

    const-class v0, Lcom/anthropic/claude/chat/approval/ScheduleTaskSheetPage;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v13, v9, :cond_2

    sget-object v13, Ld99/b8;->CF:Ld99/b8;

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v13, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_3

    sget-object v0, Ld99/b9;->CF:Ld99/b9;

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3
    check-cast v0, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    const/4 v14, 0x2

    if-ne v7, v9, :cond_4

    new-instance v7, Ld98/bf4;

    invoke-direct {v7, v6, v14}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v11

    const v0, -0x6844e8b8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/16 v3, 0x8

    invoke-static {v11, v12, v8, v3, v14}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    invoke-static {v2, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_5

    if-ne v10, v9, :cond_6

    :cond_5
    new-instance v10, Ld99/bc_;

    invoke-direct {v10, v5, v11, v6, v12}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v10, Lp69/b;

    const v0, -0x1a17b4e2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v11, v2, v10, v8, v3}, Lg04/b;->H(Ll08/j;Ljava/lang/String;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v0, v16

    if-ne v0, v9, :cond_7

    invoke-static {v12, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v16

    :cond_7
    check-cast v16, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_8

    invoke-static {v12}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v3, Lh9/c6;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_9

    if-ne v4, v9, :cond_a

    :cond_9
    new-instance v4, Ld37/b8;

    invoke-direct {v4, v10, v14}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v4, Lp69/b;

    new-instance v26, Ld99/bd;

    move-object/from16 v0, v26

    invoke-direct {v0, v10, v15, v12}, Ld99/bd;-><init>(Lp69/b;Lp69/b;B)V

    shl-int/lit8 v0, v17, 0xf

    const/high16 v1, 0x380000

    and-int/2addr v0, v1

    const v28, 0x30006e06

    or-int v28, v0, v28

    sget-object v17, Lh14/h9;->CK:Lh14/h9;

    move-object v14, v2

    move-object v15, v11

    move-object/from16 v19, p4

    move-object/from16 v20, v13

    move-object v13, v3

    move-object/from16 v24, v5

    move-object/from16 v25, v4

    move-object/from16 v27, v8

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v29, 0x0

    invoke-static/range {v13 .. v29}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v13

    if-nez v0, :cond_b

    if-ne v13, v9, :cond_c

    :cond_b
    new-instance v13, Lh14/h3;

    move-object v1, v13

    move-object v2, v11

    move-object/from16 v4, v16

    move-object v6, v10

    invoke-direct/range {v1 .. v6}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v13}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v13, Lh14/h3;

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/chat/approval/b;

    invoke-direct {v1, v13}, Lcom/anthropic/claude/chat/approval/b;-><init>(Lh14/h3;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    move-object/from16 v5, p0

    iget-object v0, v5, Lf88/hn;->F:Lk09/p;

    invoke-interface {v0}, Lk09/p;->getText()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lk21/cf;->B3(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    invoke-static/range {v16 .. v16}, Lk33/t;->K(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d

    const/16 v16, 0x0

    :cond_d
    if-nez v16, :cond_e

    const v0, -0x78dd5b8f

    const v1, 0x7f1407c1

    invoke-static {v8, v0, v1, v8, v12}, Ld37/b5;->Q(Lh9/bf;IILh9/bf;Z)Ljava/lang/String;

    move-result-object v16

    goto :goto_0

    :cond_e
    const v0, -0x78dd63ea

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    :goto_0
    iget-object v0, v5, Lf88/hn;->C:Ljava/lang/String;

    const v1, -0x78dd44a8

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    const/4 v0, 0x1

    invoke-static {v12, v8, v0}, Lk67/fq;->C5(ZLh9/m;I)Z

    move-result v22

    invoke-virtual {v8, v12}, Lh9/bf;->Z(Z)V

    iget-object v0, v5, Lf88/hn;->P:Ljava/util/List;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_f

    if-ne v3, v9, :cond_10

    :cond_f
    invoke-static/range {p0 .. p0}, Ld72/rt;->C2(Lf88/hn;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_10
    check-cast v3, Ljava/util/List;

    sget-object v0, Lm4/cm;->X:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lm4/dt;

    iget-object v0, v5, Lf88/hn;->H:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_11
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_12

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Lf88/gq;

    iget-object v0, v0, Lf88/gq;->B:Lk09/p5;

    new-instance v1, Lk09/p1;

    sget-object v2, Ld08/c9;->CF:Ld08/c9;

    invoke-direct {v1, v2}, Lk09/p1;-><init>(Ld08/c9;)V

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    :cond_12
    check-cast v4, Lf88/gq;

    const/16 v20, 0x0

    if-eqz v4, :cond_13

    iget-object v0, v4, Lf88/gq;->D:Ljava/lang/String;

    move-object/from16 v20, v0

    :cond_13
    iget-object v0, v5, Lf88/hn;->H:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_14
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_15

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Lf88/gq;

    iget-object v0, v0, Lf88/gq;->B:Lk09/p5;

    instance-of v0, v0, Lk09/p4;

    if-eqz v0, :cond_14

    :cond_15
    check-cast v4, Lf88/gq;

    if-eqz v4, :cond_16

    iget-object v0, v4, Lf88/gq;->D:Ljava/lang/String;

    move-object/from16 v21, v0

    :cond_16
    new-instance v14, Ld72/bb;

    move-object v15, v5

    move-object/from16 v18, p1

    move-object/from16 v19, p2

    move-object/from16 v23, v3

    invoke-direct/range {v14 .. v23}, Ld72/bb;-><init>(Lf88/hn;Ljava/lang/String;Lm4/dt;Lp69/b;Lp69/b;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V

    move-object v9, v13

    move-object/from16 v20, v14

    move-object/from16 v21, v8

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x7fe

    invoke-static/range {v9 .. v24}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_1

    :cond_17
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_18

    new-instance v30, Ld48/d;

    move/from16 v32, p6

    move-object/from16 v33, p0

    move-object/from16 v34, p3

    move-object/from16 p0, p4

    const/16 v31, 0x15

    invoke-direct/range {v30 .. v37}, Ld48/d;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/b;Lp69/b;)V

    move-object/from16 v1, v30

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_18
    return-void
.end method
