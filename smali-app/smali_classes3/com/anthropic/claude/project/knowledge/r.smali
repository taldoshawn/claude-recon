.class public abstract Lcom/anthropic/claude/project/knowledge/r;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Li79/bt;Lh14/h3;ZZLp69/b;Lp69/b;Lp69/b;Lp69/b;Lh9/m;I)V
    .locals 15

    move-object/from16 v12, p8

    move-object/from16 p8, p0

    check-cast v12, Lh9/bf;

    const v0, 0x5253364b

    invoke-virtual {v12, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v4, p9

    invoke-static {v12, p0, v4, v4}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v12, v1, v4, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p2

    invoke-static {v12, v1, v4, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    move/from16 v1, p3

    invoke-static {v12, v1, v4, v0}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v12, v1, v4, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v12, v1, v4, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v12, v1, v4, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p7

    invoke-static {v12, v1, v4, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v11

    invoke-static {v12, v11}, Lg51/d;->JB(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {v12}, Lk61/b9;->B(Lh9/m;)Lk61/b8;

    move-result-object v10

    invoke-virtual/range {p1 .. p1}, Lh14/h3;->Q()Z

    move-result v0

    invoke-virtual {v12, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_0

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v6, v0, :cond_1

    :cond_0
    new-instance v0, Lk51/c8;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v6

    invoke-virtual {v12, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v6, Lh9/c6;

    iget-object v14, p0, Li79/bt;->CJ:Lp92/k;

    new-instance v0, Lf19/jz;

    move-object/from16 v1, p1

    move-object v2, p0

    move/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    invoke-direct/range {v0 .. v10}, Lf19/jz;-><init>(Lh14/h3;Li79/bt;ZZLp69/b;Lh9/c6;Lp69/b;Lp69/b;Lp69/b;Lk61/b8;)V

    shr-int/lit8 v1, v11, 0x3

    and-int/lit8 v13, v1, 0xe

    move-object v7, v14

    move-object v11, v0

    move-object/from16 v0, p1

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v14, 0x0

    const/16 p0, 0x77e

    invoke-static/range {v0 .. v15}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    goto :goto_0

    :cond_2
    invoke-virtual {v12}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v12}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v14, Ld54/sp;

    move-object/from16 p0, p8

    move/from16 p8, p9

    invoke-direct/range {v14 .. v23}, Ld54/sp;-><init>(Li79/bt;Lh14/h3;ZZLp69/b;Lp69/b;Lp69/b;Lp69/b;I)V

    iput-object v14, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method
