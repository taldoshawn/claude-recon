.class public abstract Lcom/anthropic/claude/app/b8;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/app/ClaudeAppOverlay$ZazzyCanyon;Lp69/b;Ld37/n;Lg66/bg;Lh9/m;I)V
    .locals 33

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, 0x14b83b49

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move-object/from16 v9, p0

    invoke-static {v8, v9, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v7, p1

    invoke-static {v8, v7, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    const/16 v10, 0xc

    invoke-static {v8, v2, v1, v10, v0}, Lg51/d;->HC(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v8, v2, v1, v10, v0}, Lg51/d;->C0(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    and-int/lit16 v5, v3, -0x1f81

    goto :goto_1

    :cond_0
    const-class v0, Ld37/n;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ld37/n;

    const-class v0, Lg66/bg;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lg66/bg;

    goto :goto_0

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B0()V

    move-object/from16 v0, p3

    iget-object v0, v0, Lg66/bg;->F:Ljava/lang/String;

    invoke-static {v0}, Lk32/dg;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "/mobile/zazzy-canyon/"

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v6, Lh9/l;->B:Lh9/bs;

    if-ne v4, v6, :cond_1

    invoke-static {}, Li93/h;->B5()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v4, Ljava/lang/String;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/4 v2, 0x0

    if-ne v3, v6, :cond_2

    invoke-static {v2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v3

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v3, Lh9/c6;

    invoke-virtual/range {p2 .. p2}, Ld37/n;->F()Ljava/lang/String;

    move-result-object v11

    and-int/lit8 v0, v5, 0xe

    const/4 v1, 0x4

    if-eq v0, v1, :cond_3

    and-int/lit8 v0, v5, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    const/4 v1, 0x1

    :cond_4
    new-instance v0, Lb7/j;

    invoke-direct {v0, v4, v9, v10}, Lb7/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lp69/g;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x20

    invoke-static {v5, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v0, :cond_5

    if-ne v15, v6, :cond_6

    :cond_5
    new-instance v15, Lcom/anthropic/claude/app/b7;

    invoke-direct {v15, v12, v7, v4, v3}, Lcom/anthropic/claude/app/b7;-><init>(Ljava/lang/String;Lp69/b;Ljava/lang/String;Lh9/c6;)V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v15, Lp69/g;

    new-instance v0, Ld37/l4;

    invoke-direct {v0, v3, v2}, Ld37/l4;-><init>(Lh9/c6;B)V

    const v1, -0x7f66b3d5

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v16

    new-instance v0, Ld37/c9;

    const/4 v1, 0x7

    invoke-direct {v0, v3, v1}, Ld37/c9;-><init>(Lh9/c6;B)V

    invoke-static {v8, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/b;

    new-instance v0, Ld3/dd;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, Ld3/dd;-><init>(B)V

    invoke-static {v8, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    sget-object v1, Lp25/g;->D:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp25/f;

    const/4 v2, 0x6

    invoke-static {v0, v1, v8, v2}, Lf36/bb8;->BS(Lp69/g;Lp25/f;Lh9/m;I)Lf36/bb9;

    move-result-object v23

    shl-int/lit8 v0, v5, 0x6

    and-int/lit16 v0, v0, 0x1c00

    const/high16 v29, 0x1b0000

    or-int v29, v0, v29

    move-object v14, v7

    move-object/from16 v28, v8

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v30, 0x0

    const v31, 0x1ef80

    invoke-static/range {v11 .. v31}, Lh45/b3;->M(Ljava/lang/String;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/g;Lp69/k;Lp69/b;ZZLp69/j;Lh43/bv;ZLp25/f;Lg37/j;Ld57/b3;Lg30/h;Lj59/bf;Lh9/m;III)V

    goto :goto_2

    :cond_7
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v32, Ld37/bg;

    move/from16 p4, p5

    const/16 p5, 0x3

    invoke-direct/range {v32 .. v38}, Ld37/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v32

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_8
    return-void
.end method

.method public static final C(Lh58/b;)Ljava/lang/String;
    .locals 3

    iget-object v2, p0, Lh58/b;->K2:Lh58/c;

    if-eqz v2, :cond_2

    iget-object v0, v2, Lh58/c;->H:Ljava/lang/String;

    const-string v1, "/mobile/zazzy-canyon"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lh58/b;->K1:Z

    if-eqz v0, :cond_1

    :cond_0
    const/4 v2, 0x0

    :cond_1
    if-eqz v2, :cond_2

    iget-object v0, v2, Lh58/c;->C:Ljava/lang/String;

    return-object v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final D(Ll04/fd;)Ljava/lang/String;
    .locals 4

    invoke-static {p0}, Ld44/ct;->B2(Ll04/fd;)Ld44/h1;

    move-result-object v0

    instance-of v1, v0, Ld55/fs;

    if-eqz v1, :cond_0

    check-cast v0, Ld55/fs;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_3

    iget-object v3, v0, Ld55/fs;->B:Lh58/b;

    if-eqz v3, :cond_3

    iget-object v2, v3, Lh58/b;->K2:Lh58/c;

    if-eqz v2, :cond_3

    iget-object v0, v2, Lh58/c;->H:Ljava/lang/String;

    const-string v1, "/mobile/zazzy-canyon"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, v3, Lh58/b;->K1:Z

    if-eqz v0, :cond_2

    :cond_1
    const/4 v2, 0x0

    :cond_2
    if-eqz v2, :cond_3

    iget-object v0, v2, Lh58/c;->C:Ljava/lang/String;

    return-object v0

    :cond_3
    const/4 v0, 0x0

    return-object v0
.end method
