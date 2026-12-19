.class public abstract Lcom/anthropic/claude/project/knowledge/t;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ll01/z;Lp69/b;Lp69/b;Lh9/m;I)V
    .locals 6

    check-cast p3, Lh9/bf;

    const v0, 0x64ee0b31

    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p3, p0, p4, p4}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p1, p4, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p3, p2, p4, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v4

    invoke-static {p3, v4}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ll01/z;->D()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp51/b2;

    if-nez v0, :cond_0

    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v5, Li79/c9;

    move p3, p4

    const/4 p4, 0x0

    invoke-direct/range {v5 .. v10}, Li79/c9;-><init>(Ll01/z;Lp69/b;Lp69/b;IB)V

    iput-object v5, v0, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    invoke-interface {p1}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li79/x;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {p3, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x104

    invoke-static {v4, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf41/k7;

    const/16 v2, 0x1a

    invoke-direct {v1, v3, p0, p2, v2}, Lf41/k7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p3, v3, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p3}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v5, Li79/c9;

    move p3, p4

    const/4 p4, 0x1

    invoke-direct/range {v5 .. v10}, Li79/c9;-><init>(Ll01/z;Lp69/b;Lp69/b;IB)V

    iput-object v5, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final C(Li79/cl;Lp69/b;Lj6/w;Ll01/z;Lp69/b;Li79/c7;Lc68/b1;Lh9/m;I)V
    .locals 43

    move-object/from16 v8, p7

    move-object/from16 v9, p5

    check-cast v8, Lh9/bf;

    const v0, -0x1e965493

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p8

    move-object/from16 v6, p0

    invoke-static {v8, v6, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    const/16 v1, 0x60

    invoke-static {v8, v2, v3, v1, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v8, v2, v3, v1, v0}, Lg51/d;->C0(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v2, p4

    invoke-static {v8, v2, v3, v1, v0}, Lg51/d;->GL(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {v8, v9, v3, v1, v0}, Lg51/d;->HN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v2, p6

    invoke-static {v8, v2, v3, v1, v0}, Lg51/d;->HR(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_14

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p8, 0x1

    const/4 v11, 0x0

    const v36, -0x3f0001

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int v36, v3, v36

    goto :goto_0

    :cond_0
    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg16/b2;

    invoke-static {v8}, Lf07/x;->FJ(Lh9/m;)Z

    move-result v5

    const v0, -0x7ec67035    # -3.40823E-38f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v2, 0x4

    if-le v0, v2, :cond_1

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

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

    invoke-virtual {v8, v5}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf44/q2;

    const/16 v2, 0x18

    invoke-direct {v1, v6, v4, v5, v2}, Lf44/q2;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    const-class v0, Li79/c7;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v4

    const/4 v6, 0x0

    const/4 v9, 0x4

    invoke-static/range {v4 .. v9}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v9

    check-cast v9, Li79/c7;

    iget-object v0, v9, Li79/c7;->CN:Le92/hm;

    invoke-static {v0, v8, v11}, Li36/bj;->H(Le92/hm;Lh9/m;I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    const-class v0, Lc68/b1;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p6

    check-cast p6, Lc68/b1;

    and-int v36, v3, v36

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B0()V

    move-object/from16 v2, p6

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld51/cq;

    const/16 v14, 0x19

    invoke-direct {v1, v2, v14}, Ld51/cq;-><init>(Lc68/b1;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v11}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Li79/c4;

    const/4 v2, 0x1

    invoke-direct {v1, v9, v2}, Li79/c4;-><init>(Li79/c7;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v11}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Li79/c4;

    const/4 v12, 0x2

    invoke-direct {v1, v9, v12}, Li79/c4;-><init>(Li79/c7;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v11}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v39

    sget-object v10, Lh9/l;->B:Lh9/bs;

    move-object/from16 v0, v39

    if-ne v0, v10, :cond_4

    invoke-static {v8}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v39

    :cond_4
    check-cast v39, Lh0/jh;

    const v0, 0x7f1412e2

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v40

    invoke-static {v8}, Lk51/c0;->K(Lh9/m;)Lk51/bz;

    move-result-object v34

    invoke-static {v8}, Lk51/c0;->K(Lh9/m;)Lk51/bz;

    move-result-object v35

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Li79/c3;

    invoke-direct {v1, v9, v2}, Li79/c3;-><init>(Li79/c7;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v11}, Lf07/x;->FD(Lp69/g;Lh9/m;I)Lh9/cj;

    invoke-static {v8}, Lh14/d2;->C(Lh9/m;)Lh14/cx;

    move-result-object v37

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v10, :cond_5

    new-instance v2, Li79/r;

    invoke-direct {v2}, Li79/r;-><init>()V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v2, Li79/r;

    iget-object v0, v9, Li79/c7;->JX:Lp92/k;

    move-object/from16 v1, v37

    move-object/from16 v3, v39

    move-object v4, v8

    const/16 v5, 0xd80

    invoke-static/range {v0 .. v5}, Li79/s;->B(Lp92/p;Lh14/cx;Li79/r;Lh0/jh;Lh9/m;I)V

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf33/d3;

    const/16 v4, 0x1c

    invoke-direct {v1, v9, v4}, Lf33/d3;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    const-string v1, "project-knowledge"

    invoke-static {v1, v11, v0, v8, v12}, Lh34/j1;->B0(Ljava/lang/String;Lp69/k;Lp69/j;Lh9/m;I)Lh34/g7;

    move-result-object v41

    const-class v0, Li75/cs;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Li75/cs;

    invoke-virtual {v8, v13}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_6

    if-ne v7, v10, :cond_7

    :cond_6
    new-instance v0, Li79/cd;

    invoke-direct {v0, v13, v11}, Li79/cd;-><init>(Li75/cs;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v7

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v7, Lh9/dq;

    invoke-static {v8}, Lk51/b4;->BJ(Lh9/m;)Lk51/jj;

    move-result-object v0

    invoke-virtual {v0, v8, v11}, Lk51/jj;->B(Lh9/m;I)Lk51/jh;

    move-result-object v38

    sget-object v6, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$Closed;

    new-instance v0, Li74/b6;

    invoke-direct {v0, v14}, Li74/b6;-><init>(B)V

    invoke-static {v8, v11, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lp69/g;

    new-instance v4, Ld51/ch;

    move-object/from16 v0, v38

    invoke-direct {v4, v0, v12}, Ld51/ch;-><init>(Lk51/jh;B)V

    const-class v0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v24

    sget-object v21, Lh14/g1;->G:Lh14/h9;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v10, :cond_8

    sget-object v1, Li79/cj;->CF:Li79/cj;

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v1, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_9

    sget-object v0, Li79/b5;->CJ:Li79/b5;

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v0, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v10, :cond_a

    sget-object v5, Li79/b5;->CK:Li79/b5;

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v5, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v10, :cond_b

    new-instance v12, Ld98/bf4;

    const/16 v14, 0x1b

    invoke-direct {v12, v6, v14}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v12, Lp69/b;

    move-object/from16 v14, v24

    move-object/from16 v16, v5

    move-object/from16 v18, v6

    move-object/from16 v19, v12

    move-object/from16 v20, v8

    const/4 v15, 0x1

    const/16 v17, 0x0

    invoke-static/range {v14 .. v20}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v14

    const v5, -0xe9b8666

    invoke-virtual {v8, v5}, Lh9/bf;->CD(I)V

    const/4 v3, 0x2

    const/16 v5, 0x8

    invoke-static {v14, v11, v8, v5, v3}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    move-object/from16 v3, v24

    invoke-static {v3, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v15

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v5, v12

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v5, :cond_c

    if-ne v12, v10, :cond_d

    :cond_c
    new-instance v12, Ld99/bc_;

    const/16 v5, 0xf

    invoke-direct {v12, v15, v14, v6, v5}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v12, Lp69/b;

    const v5, -0x28de18e5

    invoke-static {v5, v11, v8}, Le8/l;->M(IZLh9/bf;)Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v5, v20

    if-ne v5, v10, :cond_e

    invoke-static {v11, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v20

    :cond_e
    check-cast v20, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v10, :cond_f

    invoke-static {v11}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_f
    check-cast v5, Lh9/c6;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v16

    or-int v16, v6, v16

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v16, :cond_10

    if-ne v6, v10, :cond_11

    :cond_10
    new-instance v6, Li75/b5;

    const/4 v3, 0x1

    invoke-direct {v6, v12, v3}, Li75/b5;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11
    check-cast v6, Lp69/b;

    new-instance v30, Lf4/bg;

    move-object/from16 v11, v30

    const/16 v3, 0xa

    invoke-direct {v11, v12, v4, v3}, Lf4/bg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v23, Lh14/gz;->CG:Lh14/gz;

    move-object/from16 v17, v5

    move-object/from16 v18, v24

    move-object/from16 v19, v14

    move-object/from16 v24, v1

    move-object/from16 v26, v0

    move-object/from16 v28, v15

    move-object/from16 v29, v6

    move-object/from16 v31, v8

    const/16 v25, 0x0

    const/16 v27, 0x0

    const v32, 0x30e06

    const/16 v33, 0x0

    invoke-static/range {v17 .. v33}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_12

    if-ne v11, v10, :cond_13

    :cond_12
    new-instance v11, Lh14/h3;

    move-object/from16 v16, v14

    move-object/from16 v18, v20

    move-object/from16 v19, v15

    move-object v15, v11

    move-object/from16 v20, v12

    invoke-direct/range {v15 .. v20}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_13
    check-cast v11, Lh14/h3;

    move/from16 v1, v36

    const/16 v0, 0x4000

    invoke-static {v1, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Li79/b1;

    move-object/from16 v4, p4

    const/4 v3, 0x3

    invoke-direct {v1, v4, v13, v11, v3}, Li79/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lp69/b;

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Li79/c2;

    const/16 v3, 0xc

    invoke-direct {v1, v9, v3}, Li79/c2;-><init>(Li79/c7;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf19/br;

    const/16 v3, 0xe

    invoke-direct {v1, v11, v3}, Lf19/br;-><init>(Lh14/h3;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    shr-int/lit8 v1, v36, 0x9

    and-int/2addr v1, v3

    move-object/from16 v3, p3

    invoke-static {v3, v4, v0, v8, v1}, Lcom/anthropic/claude/project/knowledge/t;->B(Ll01/z;Lp69/b;Lp69/b;Lh9/m;I)V

    invoke-virtual {v9}, Li79/c7;->P2()Li79/x;

    move-result-object v4

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Li54/bt;

    const/16 v3, 0x9

    invoke-direct {v1, v9, v11, v3}, Li54/bt;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v4, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    new-instance v26, Ld68/k4;

    move-object/from16 v27, v9

    move-object/from16 v28, v37

    move-object/from16 v29, v2

    move-object/from16 v30, p2

    move-object/from16 v31, p0

    move-object/from16 v32, v11

    move-object/from16 v36, p1

    move-object/from16 v37, v7

    invoke-direct/range {v26 .. v41}, Ld68/k4;-><init>(Li79/c7;Lh14/cx;Li79/r;Lj6/w;Li79/cl;Lh14/h3;Lp69/b;Lk51/bz;Lk51/bz;Lp69/b;Lh9/dq;Lk51/jh;Lh0/jh;Ljava/lang/String;Lh34/g7;)V

    move-object/from16 v0, v26

    const v1, 0x50e23d4b

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v3

    move-object v4, v8

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/16 v5, 0x180

    const/4 v6, 0x3

    invoke-static/range {v1 .. v6}, Lj93/d8;->B(ZLj93/b9;Lp69/j;Lh9/m;II)V

    goto :goto_1

    :cond_14
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_15

    new-instance v42, Li02/f;

    move-object/from16 p5, v9

    move/from16 p7, p8

    invoke-direct/range {v42 .. v50}, Li02/f;-><init>(Li79/cl;Lp69/b;Lj6/w;Ll01/z;Lp69/b;Li79/c7;Lc68/b1;I)V

    move-object/from16 v1, v42

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_15
    return-void
.end method

.method public static final D(Li79/c7;Lk51/bz;Lk51/bz;Ljava/lang/String;Le4/cz;Lh34/g7;Lj6/w;Lh9/m;I)V
    .locals 38

    move-object/from16 v8, p7

    move-object/from16 v9, p0

    iget-object v12, v9, Li79/c7;->CH:Li88/ck;

    iget-object v0, v9, Li79/c7;->K4:Lh9/cj;

    move-object/from16 v36, v0

    iget-object v10, v9, Li79/c7;->CG:Li79/cl;

    check-cast v8, Lh9/bf;

    const v0, -0x658d9718

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p8

    invoke-static {v8, v9, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v15, p1

    invoke-static {v8, v15, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p4

    invoke-static {v8, v14, v3, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p6

    const/4 v7, 0x0

    invoke-static {v8, v5, v3, v7, v0}, Lg51/d;->DM(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p7, p8

    if-eqz v0, :cond_10

    invoke-static {v8}, Lcom/anthropic/claude/project/knowledge/p;->G(Lh9/m;)Ll08/j;

    move-result-object v24

    invoke-static/range {v24 .. v24}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v4

    instance-of v0, v4, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

    if-eqz v0, :cond_0

    check-cast v4, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_1

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v11, v0, :cond_2

    :cond_1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v11

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v11, Lh9/c6;

    iget-object v0, v9, Li79/c7;->K7:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v16

    invoke-virtual/range {p0 .. p0}, Li79/c7;->P1()Z

    move-result v0

    const/4 v6, 0x1

    if-nez v0, :cond_3

    invoke-virtual/range {v36 .. v36}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld27/d;

    if-eqz v0, :cond_3

    invoke-static {v0}, Ld27/n;->M(Ld27/d;)Z

    move-result v0

    if-ne v0, v6, :cond_3

    const v0, -0x3883e086

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Ll01/v;->B(Lh9/m;)Z

    move-result v0

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_3
    const v0, 0x2807d49b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_4

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_11

    new-instance v37, Li79/cg;

    const/16 p8, 0x0

    invoke-direct/range {v37 .. v46}, Li79/cg;-><init>(Li79/c7;Lk51/bz;Lk51/bz;Ljava/lang/String;Le4/cz;Lh34/g7;Lj6/w;IB)V

    :goto_2
    move-object/from16 v0, v37

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_4
    invoke-virtual/range {p0 .. p0}, Li79/c7;->P0()Ld27/d;

    move-result-object v0

    const/16 v31, 0x0

    if-eqz v0, :cond_7

    invoke-static {v0}, Ld27/n;->Q(Ld27/d;)Z

    move-result v1

    if-eqz v1, :cond_5

    sget-object v31, Ld27/z;->CG:Ld27/z;

    goto :goto_3

    :cond_5
    invoke-static {v0}, Ld27/n;->J(Ld27/d;)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v31, Ld27/z;->CF:Ld27/z;

    goto :goto_3

    :cond_6
    sget-object v31, Ld27/z;->CH:Ld27/z;

    :cond_7
    :goto_3
    const/4 v0, 0x0

    if-eqz v31, :cond_8

    invoke-virtual/range {v31 .. v31}, Ld27/z;->D()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    :cond_8
    shr-int/lit8 v1, v3, 0x3

    and-int/lit8 v1, v1, 0xe

    const/4 v2, 0x4

    invoke-static {v15, v0, v8, v1, v2}, Lk51/b4;->X(Lk51/bz;Ljava/lang/Boolean;Lh9/m;II)Lk51/b9;

    move-result-object v33

    invoke-virtual/range {p0 .. p0}, Li79/c7;->P1()Z

    move-result v0

    sget-object v13, Lj6/s;->CF:Lj6/s;

    if-eqz v0, :cond_9

    if-eqz v16, :cond_9

    const v0, -0x3883bdd3

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0x70

    or-int/lit8 v0, v0, 0x6

    invoke-static {v13, v15, v8, v0}, Lk51/c0;->P(Lj6/w;Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v30

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_9
    const v0, -0x3883b890

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    move-object/from16 v30, v13

    :goto_4
    if-nez v16, :cond_a

    const v0, -0x3883b07c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0x70

    or-int/lit8 v0, v0, 0x6

    invoke-static {v13, v15, v8, v0}, Lk51/c0;->L(Lj6/w;Lk51/bz;Lh9/m;I)Lj6/w;

    move-result-object v27

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_a
    const v0, -0x3883ac50

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    move-object/from16 v27, v13

    :goto_5
    new-instance v0, Lk67/cx;

    invoke-direct {v0, v14}, Lk67/cx;-><init>(Le4/cz;)V

    invoke-static/range {p4 .. p4}, Lk67/bc_;->B0(Le4/cz;)Lk67/cz;

    move-result-object v1

    new-instance v2, Lk67/d0;

    invoke-direct {v2, v0, v1}, Lk67/d0;-><init>(Le4/cz;Le4/cz;)V

    invoke-static {v5, v2}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v0

    sget-object v1, Le4/q;->D:Le4/j;

    sget-object v2, Lj6/c;->K1:Lj6/k;

    invoke-static {v1, v2, v8, v7}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    const v0, 0x55093a42

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v9, Li79/c7;->KD:Lh9/b3;

    invoke-virtual {v0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ld21/b6;

    const/4 v15, 0x1

    if-nez v5, :cond_b

    const/4 v15, 0x0

    :cond_b
    const v0, 0x3c23d70a    # 0.01f

    invoke-static {v7, v0, v6}, Ld2/c5;->J(Ld3/bf;FI)Ld2/cc;

    move-result-object v0

    sget-object v1, Lj6/c;->JX:Lj6/l;

    const/16 v14, 0xd

    invoke-static {v7, v1, v7, v7, v14}, Ld2/c5;->G(Ld3/bf;Lj6/f;ZLp69/g;I)Ld2/cc;

    move-result-object v2

    invoke-virtual {v0, v2}, Ld2/cc;->B(Ld2/cc;)Ld2/cc;

    move-result-object v17

    const/4 v0, 0x3

    invoke-static {v7, v7, v0}, Ld2/c5;->K(Ld3/bf;FI)Ld2/cd;

    move-result-object v0

    invoke-static {v7, v1, v7, v7, v14}, Ld2/c5;->R(Ld3/bf;Lj6/f;ZLp69/g;I)Ld2/cd;

    move-result-object v1

    invoke-virtual {v0, v1}, Ld2/cd;->B(Ld2/cd;)Ld2/cd;

    move-result-object v18

    new-instance v0, Li74/b7;

    invoke-direct {v0, v5, v6}, Li74/b7;-><init>(Ld21/b6;B)V

    const v1, -0x6bcd8826

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v20

    sget-object v14, Le4/b7;->B:Le4/b7;

    move-object/from16 v21, v8

    const/16 v16, 0x0

    const/16 v19, 0x0

    const v22, 0x186c06

    const/16 v23, 0x12

    invoke-static/range {v14 .. v23}, Ld2/r;->L(Le4/b7;ZLj6/w;Ld2/cc;Ld2/cd;Ljava/lang/String;Lp69/k;Lh9/m;II)V

    invoke-interface/range {p4 .. p4}, Le4/cz;->GT()F

    move-result v0

    const/high16 v1, 0x41800000    # 16.0f

    add-float/2addr v0, v1

    add-float/2addr v0, v7

    new-instance v5, Le4/d3;

    const/high16 v2, 0x40c00000    # 6.0f

    invoke-direct {v5, v1, v2, v1, v0}, Le4/d3;-><init>(FFFF)V

    invoke-virtual/range {p0 .. p0}, Li79/c7;->P4()Z

    move-result v0

    if-eqz v0, :cond_c

    const v0, 0x551eee85

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x6

    invoke-static {v13, v8, v0}, Lh01/bk;->CD(Lj6/w;Lh9/m;I)Lj6/w;

    move-result-object v0

    invoke-static {v5, v0, v8, v7}, Lh04/h;->B1(Le4/d3;Lj6/w;Lh9/m;I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_c
    const v0, 0x5520f850

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    new-instance v0, Li79/ch;

    invoke-direct {v0, v7}, Li79/ch;-><init>(B)V

    invoke-static {v0, v8}, Lk67/cs;->B(Lp69/j;Lh9/m;)Lh9/cs;

    move-result-object v0

    new-instance v22, Lh0/ck;

    move-object/from16 v23, p0

    move-object/from16 v25, v4

    move-object/from16 v26, v5

    move-object/from16 v28, p2

    move-object/from16 v29, v11

    move-object/from16 v32, p1

    move-object/from16 v34, p3

    const/16 v35, 0x3

    invoke-direct/range {v22 .. v35}, Lh0/ck;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v1, v22

    const v2, 0x7b004af2

    invoke-static {v2, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x38

    invoke-static {v0, v1, v8, v2}, Lh9/j;->C(Lh9/cs;Lp69/j;Lh9/m;I)V

    invoke-virtual {v8, v7}, Lh9/bf;->Z(Z)V

    :goto_6
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Li54/cj;

    const/16 v2, 0x12

    invoke-direct {v1, v11, v2}, Li54/cj;-><init>(Lh9/c6;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v30

    check-cast v30, Lp69/b;

    iget-object v0, v10, Li79/cl;->B:Ljava/lang/String;

    invoke-virtual {v12, v0}, Li88/ck;->X(Ljava/lang/String;)Ljava/util/List;

    move-result-object v25

    iget-object v0, v10, Li79/cl;->B:Ljava/lang/String;

    invoke-virtual {v12, v0}, Li88/ck;->M(Ljava/lang/String;)Ljava/util/List;

    move-result-object v26

    invoke-virtual/range {p0 .. p0}, Li79/c7;->P1()Z

    move-result v27

    invoke-virtual/range {v36 .. v36}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld27/d;

    const/16 v28, 0x1

    if-nez v0, :cond_d

    const/16 v28, 0x0

    :cond_d
    iget-object v0, v10, Li79/cl;->B:Ljava/lang/String;

    move-object/from16 v31, v0

    and-int/lit8 v0, v3, 0xe

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-eq v0, v2, :cond_f

    and-int/lit8 v0, v3, 0x8

    if-eqz v0, :cond_e

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    :cond_e
    const/4 v1, 0x0

    :cond_f
    new-instance v13, Li54/bq;

    const-string v17, ""

    const-string v18, "18b8b8f30207"

    move-object v15, v9

    const/4 v14, 0x1

    const/16 v20, 0x15

    invoke-direct/range {v13 .. v20}, Li54/bq;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v8, v1, v13}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v32

    check-cast v32, Lp70/m;

    check-cast v32, Lp69/g;

    const/high16 v34, 0x70000

    and-int v34, v3, v34

    move-object/from16 v29, p5

    move-object/from16 v33, v8

    const/16 v35, 0x0

    invoke-static/range {v24 .. v35}, Lcom/anthropic/claude/project/knowledge/p;->C(Ll08/j;Ljava/util/List;Ljava/util/List;ZZLh34/g7;Lp69/b;Ljava/lang/String;Lp69/g;Lh9/m;II)V

    goto :goto_7

    :cond_10
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_7
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_11

    new-instance v37, Li79/cg;

    const/16 p8, 0x1

    invoke-direct/range {v37 .. v46}, Li79/cg;-><init>(Li79/c7;Lk51/bz;Lk51/bz;Ljava/lang/String;Le4/cz;Lh34/g7;Lj6/w;IB)V

    goto/16 :goto_2

    :cond_11
    return-void
.end method

.method public static final F(Lp69/b;Ljava/lang/String;Lj6/w;Lj6/w;Ljava/lang/String;ZLg82/p;Lh9/m;II)V
    .locals 28

    move-object/from16 v8, p7

    check-cast v8, Lh9/bf;

    const v0, 0xbe68859

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v3, p0

    move/from16 v4, p8

    invoke-static {v8, v3, v4, v4}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p1

    invoke-static {v8, v5, v4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p9

    move-object/from16 v2, p2

    invoke-static {v8, v2, v4, v1, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v8, v2, v4, v1, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v6, p4

    invoke-static {v8, v6, v4, v1, v0}, Lg51/d;->CH(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move/from16 v2, p5

    invoke-static {v8, v2, v4, v1, v0}, Lg51/d;->D6(Ljava/lang/Object;ZIII)I

    move-result v0

    move-object/from16 v2, p6

    invoke-static {v8, v2, v4, v1, v0}, Lg51/d;->DM(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v4

    invoke-static {v8, v4}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p8, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->C4()V

    goto :goto_0

    :cond_0
    and-int/lit8 v0, p9, 0x8

    sget-object p2, Lj6/s;->CF:Lj6/s;

    if-eqz v0, :cond_1

    move-object/from16 p3, p2

    :cond_1
    and-int/lit8 v0, p9, 0x20

    if-eqz v0, :cond_2

    const/16 p5, 0x0

    :cond_2
    and-int/lit8 v0, p9, 0x40

    if-eqz v0, :cond_3

    const/16 p6, 0x0

    :cond_3
    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B0()V

    sget-object v0, Lk41/c;->J:Lk41/c;

    sget-object v1, Lk41/d;->B:Lh9/b7;

    const/4 v1, 0x0

    const/4 v2, 0x4

    const/16 v7, 0x3a

    invoke-static {v0, v2, v1, v3, v7}, Lk41/c;->B(Lk41/c;ILh0/df;Lp69/b;I)Lk41/c;

    move-result-object v3

    new-instance v10, Lg82/s;

    new-instance v0, Li79/cc;

    move-object/from16 v2, p3

    invoke-direct {v0, v6, v2, v5, v1}, Li79/cc;-><init>(Ljava/lang/String;Lj6/w;Ljava/lang/String;B)V

    const v2, -0x507b4cf7

    invoke-static {v2, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/4 v2, 0x6

    invoke-direct {v10, v2, v0, v1, v6}, Lg82/s;-><init>(ILi9/d;Lj6/w;Ljava/lang/String;)V

    if-eqz p5, :cond_4

    const/4 v0, 0x5

    const/16 v2, 0x3e

    invoke-static {v3, v0, v1, v1, v2}, Lk41/c;->B(Lk41/c;ILh0/df;Lp69/b;I)Lk41/c;

    move-result-object v3

    :cond_4
    const/4 v0, 0x3

    invoke-static {v3, v1, v1, v8, v0}, Lg82/bl;->F(Lk41/c;Lj6/w;ZLh9/m;I)Lg82/n;

    move-result-object v11

    shr-int/lit8 v0, v4, 0x6

    and-int/lit8 v24, v0, 0xe

    shr-int/lit8 v0, v4, 0x9

    and-int/lit16 v0, v0, 0x1c00

    or-int v24, v24, v0

    move-object/from16 v9, p2

    move-object/from16 v12, p6

    move-object/from16 v23, v8

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x7ff0

    invoke-static/range {v9 .. v26}, Lg82/db;->C(Lj6/w;Lg82/p;Lg82/p;Lg82/p;FLe4/f2;Lh0/mm;ZILp69/j;Lg82/bx;ZZLo6/h;Lh9/m;III)V

    goto :goto_1

    :cond_5
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v27, Ld79/bh;

    move/from16 p7, p8

    move/from16 p8, p9

    invoke-direct/range {v27 .. v36}, Ld79/bh;-><init>(Lp69/b;Ljava/lang/String;Lj6/w;Lj6/w;Ljava/lang/String;ZLg82/p;II)V

    move-object/from16 v1, v27

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_6
    return-void
.end method
