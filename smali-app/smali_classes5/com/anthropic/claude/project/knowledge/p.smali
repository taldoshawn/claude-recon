.class public abstract Lcom/anthropic/claude/project/knowledge/p;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Li79/cp;Ljava/util/List;Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;Lp69/b;Lh34/g7;Lp69/b;Lp69/b;Lh9/m;I)V
    .locals 34

    move-object/from16 v8, p7

    const/16 v0, 0xc00

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v25

    const/4 v0, 0x6

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v32

    check-cast v8, Lh9/bf;

    const v0, -0x1ec84db

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v3, p8

    invoke-static {v8, v0, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v3, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p2

    invoke-static {v8, v14, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v27

    move/from16 v2, v27

    invoke-static {v8, v2}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_6f

    const-class v0, Lg21/k;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lg21/k;

    const-class v1, Lc68/b1;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc68/b1;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg21/k;

    const-class v29, Lg36/r;

    move-object/from16 v0, v29

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg36/r;

    const-class v0, Lh34/fx;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lh34/fx;

    const-class v0, Lh34/g9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lh34/g9;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    sget-object v10, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_0

    if-ne v11, v10, :cond_1

    :cond_0
    new-instance v11, Li79/b0;

    new-instance v0, Lh35/b4;

    invoke-direct {v0, v4}, Lh35/b4;-><init>(Lg21/k;)V

    invoke-direct {v11, v0, v5, v6, v9}, Li79/b0;-><init>(Lh35/b4;Lg36/r;Lh34/fx;Lh34/g9;)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v11, Li79/b0;

    sget-object v0, Lk43/b;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp92/p;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    const/4 v15, 0x0

    if-ne v12, v10, :cond_2

    new-instance v12, Lh35/bd;

    invoke-direct {v12, v15}, Lh35/bd;-><init>(Lh35/bc_;)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v12, Lh35/bd;

    new-instance v13, Lh35/bg;

    const-string v0, "project_knowledge"

    iget-object v1, v14, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;->B:Ljava/lang/String;

    invoke-direct {v13, v0, v1}, Lh35/bg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Li63/b1;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, Li63/b1;-><init>(B)V

    invoke-static {v8, v15, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lp69/b;

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld48/dd;

    const/16 v4, 0x12

    invoke-direct {v1, v3, v4}, Ld48/dd;-><init>(Lc68/b1;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/g;

    and-int/lit16 v0, v2, 0x380

    or-int/lit16 v0, v0, 0x6c08

    shl-int/lit8 v1, v27, 0x3

    const/high16 v2, 0x380000

    and-int/2addr v1, v2

    or-int v23, v0, v1

    sget-object v15, Lc70/sm;->CG:Lc70/sm;

    move-object/from16 v18, p5

    move-object/from16 v22, v8

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x780

    invoke-static/range {v12 .. v24}, Lh35/b7;->BF(Lh35/bd;Lh35/bg;Ll07/f;Lc70/sm;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Ljava/lang/Boolean;Lh35/c3;Lh9/m;II)Lh35/bk;

    move-result-object v30

    new-instance v0, Li55/f;

    move-object v1, v12

    move-object v2, v14

    move-object/from16 v4, p5

    const/4 v5, 0x7

    invoke-direct/range {v0 .. v5}, Li55/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_3

    if-ne v2, v10, :cond_4

    :cond_3
    new-instance v2, Lh35/bd;

    sget-object v1, Lh35/c4;->C:Lh35/c4;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lh35/c4;->X()Lg21/n;

    move-result-object v1

    new-instance v4, Lh35/bc_;

    invoke-direct {v4, v7, v1}, Lh35/bc_;-><init>(Lg21/k;Lg21/n;)V

    invoke-direct {v2, v4}, Lh35/bd;-><init>(Lh35/bc_;)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v2, Lh35/bd;

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v4, Le50/k;

    const/16 v5, 0x11

    invoke-direct {v4, v6, v5}, Le50/k;-><init>(Lp92/p;B)V

    invoke-static {v8, v1, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/g;

    iget-object v9, v14, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;->B:Ljava/lang/String;

    iget-object v1, v11, Li79/b0;->B:Lh35/b4;

    move-object/from16 v31, v1

    const v1, 0x2a7da57a

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const/4 v15, 0x0

    if-nez v6, :cond_5

    const v1, -0x4c61b65a

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v1, 0x1

    goto :goto_0

    :cond_5
    const v1, -0x7e55b94a

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    sget-object v1, Lg92/b2;->B:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_0
    const/16 v13, 0xc

    if-eqz v1, :cond_6

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v9, 0x0

    goto :goto_1

    :cond_6
    sget-object v1, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg16/b2;

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v1, v9

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v1, v9

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v1, v9

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v1, v9

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    if-nez v1, :cond_7

    if-ne v9, v10, :cond_8

    :cond_7
    new-instance v9, Li79/q;

    new-instance v1, Lh41/z;

    invoke-direct {v1, v4, v13}, Lh41/z;-><init>(Lg16/b2;B)V

    invoke-direct {v9, v1, v6, v3, v11}, Li79/q;-><init>(Lh41/z;Lp92/p;Lc68/b1;Li79/b0;)V

    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v9, Li79/q;

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v4, Li05/cl;

    const/16 v6, 0x1d

    invoke-direct {v4, v9, v6}, Li05/cl;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v1, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    invoke-static {v9, v1, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_1
    sget-object v1, Lg92/b2;->F:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    const/16 v26, 0x1

    if-eqz v1, :cond_9

    const/16 v26, 0x0

    :cond_9
    new-instance v1, Li75/cl;

    move-object/from16 v6, p3

    move-object/from16 v12, p0

    const/4 v14, 0x1

    invoke-direct {v1, v12, v6, v14}, Li75/cl;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v4, 0x1952c90d

    invoke-static {v4, v1, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v4

    instance-of v1, v12, Li79/cm;

    sget-object v28, Le81/h4;->CH:Le81/h4;

    if-eqz v1, :cond_29

    const v0, 0x1d2ec4c8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v14, v12

    check-cast v14, Li79/cm;

    iget-object v3, v14, Li79/cm;->G:Ld21/b0;

    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg16/b2;

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Li54/bn;

    const/16 v7, 0x17

    invoke-direct {v2, v3, v0, v7}, Li54/bn;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lp69/g;

    const-class v0, Li79/b7;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v19

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v18

    const/16 v23, 0x4

    invoke-static/range {v18 .. v23}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v7

    check-cast v7, Li79/b7;

    move-object/from16 v0, v29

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

    if-nez v0, :cond_a

    const v0, -0x38dd5bd2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/project/knowledge/j;

    invoke-direct {v1, v7, v3}, Lcom/anthropic/claude/project/knowledge/j;-><init>(Li79/b7;Lg36/r;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8, v15}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    :goto_2
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_a
    const v0, 0x1d32f39d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_2

    :goto_3
    new-instance v0, Le07/m;

    move-object/from16 v2, v30

    const/16 v1, 0x8

    invoke-direct {v0, v12, v6, v2, v1}, Le07/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x376987ea

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v20

    iget-object v0, v7, Li79/b7;->CK:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li79/bh;

    sget-object v0, Li79/bc_;->CH:Li79/bc_;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    const v0, -0x38dcf4ae

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, v32

    invoke-virtual {v4, v8, v0}, Li9/d;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_e

    :cond_b
    sget-object v0, Li79/bg;->CH:Li79/bg;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v24, v8

    if-eqz v0, :cond_15

    const v0, 0x1d3fac8d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_c

    if-ne v12, v10, :cond_d

    :cond_c
    new-instance v12, Li79/p;

    iget-object v0, v14, Li79/cm;->C:Ljava/lang/String;

    iget-wide v1, v7, Li79/b7;->CL:J

    iget-object v3, v7, Li79/b7;->CH:Li88/ck;

    iget-object v4, v7, Li79/b7;->CG:Ld21/b0;

    new-instance v6, Lh34/j0;

    const/16 v7, 0x1d

    invoke-direct {v6, v3, v4, v7}, Lh34/j0;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-direct {v12, v0, v1, v2, v6}, Li79/p;-><init>(Ljava/lang/String;JLh34/j0;)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v12, Li79/p;

    shr-int/lit8 v3, v27, 0x6

    const v0, 0x73466821

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    if-eqz p4, :cond_12

    invoke-virtual/range {v31 .. v31}, Lh35/b4;->B()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-static {v5, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v4

    and-int/lit16 v0, v3, 0x380

    xor-int/lit16 v0, v0, 0x180

    move-object/from16 v5, p4

    const/4 v1, 0x1

    const/16 v2, 0x100

    if-le v0, v2, :cond_e

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    :cond_e
    and-int/lit16 v0, v3, 0x180

    if-eq v0, v2, :cond_f

    const/4 v1, 0x0

    :cond_f
    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_10

    if-ne v3, v10, :cond_11

    :cond_10
    new-instance v3, Li79/b1;

    const/4 v0, 0x1

    invoke-direct {v3, v5, v12, v4, v0}, Li79/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11
    check-cast v3, Lp69/b;

    new-instance v21, Lh35/c1;

    iget-object v0, v12, Li79/p;->D:Ljava/lang/String;

    invoke-virtual {v5, v0}, Lh34/g7;->P0(Ljava/lang/String;)Z

    move-result v0

    move-object/from16 v1, v21

    invoke-direct {v1, v3, v0, v15, v13}, Lh35/c1;-><init>(Lp69/b;IZI)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_12
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/16 v21, 0x0

    :goto_4
    filled-new-array {v12}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Li75/cl;

    const/4 v2, 0x2

    invoke-direct {v1, v11, v12, v2}, Li75/cl;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v11, v3, v0, v8, v15}, Lh02/bn;->BW(Li79/b0;[Ljava/lang/Object;Lp69/j;Lh9/m;I)Lh35/c2;

    move-result-object v22

    const/4 v1, 0x0

    if-eqz v21, :cond_14

    if-eqz v9, :cond_14

    iget-object v7, v9, Li79/q;->J:Ljava/util/LinkedHashMap;

    if-nez v26, :cond_14

    invoke-interface {v7, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    invoke-virtual {v7, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg92/t;

    goto :goto_5

    :cond_13
    new-instance v0, Lh34/ht;

    iget-object v1, v12, Li79/p;->D:Ljava/lang/String;

    iget-wide v2, v12, Li79/p;->B:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    iget-object v5, v12, Li79/p;->F:Li79/n;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct/range {v0 .. v5}, Lh34/ht;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Lp69/g;)V

    iget-object v1, v9, Li79/q;->B:Lh41/z;

    invoke-virtual {v1}, Lh41/z;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh34/df;

    iget-object v4, v9, Li79/q;->H:Lh29/c8;

    iget-object v5, v9, Li79/q;->C:Lp92/p;

    iget-object v6, v9, Li79/q;->G:Lf73/j;

    check-cast v2, Lh34/m4;

    new-instance v1, Lh34/lx;

    move-object v3, v0

    invoke-direct/range {v1 .. v6}, Lh34/lx;-><init>(Lh34/m4;Lh34/hw;Lh34/h6;Lp92/p;Lp69/g;)V

    invoke-interface {v7, v12, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_14
    :goto_5
    move-object/from16 v23, v1

    invoke-virtual/range {v20 .. v25}, Li9/d;->X5(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_e

    :cond_15
    instance-of v0, v3, Li79/b9;

    if-eqz v0, :cond_28

    const v0, 0x1d47953d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object v13, v3

    check-cast v13, Li79/b9;

    instance-of v0, v13, Li79/bf;

    move/from16 v16, v0

    sget-object v15, Li79/b8;->CH:Li79/b8;

    sget-object v17, Li79/bb;->CH:Li79/bb;

    if-eqz v0, :cond_16

    check-cast v3, Li79/bf;

    iget-object v6, v3, Li79/bf;->B:Ljava/lang/String;

    goto :goto_6

    :cond_16
    move-object/from16 v0, v17

    invoke-virtual {v13, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_17

    invoke-virtual {v13, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_17

    instance-of v0, v13, Li79/bd;

    if-nez v0, :cond_17

    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_17
    const/4 v6, 0x0

    :goto_6
    const/4 v2, 0x0

    if-nez v6, :cond_18

    const v0, 0x1d4ba96d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    const/4 v12, 0x0

    goto :goto_7

    :cond_18
    const v0, 0x1d4ba96e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v14, Li79/cm;->C:Ljava/lang/String;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-nez v0, :cond_19

    if-ne v12, v10, :cond_1a

    :cond_19
    new-instance v12, Li79/m;

    iget-object v0, v14, Li79/cm;->C:Ljava/lang/String;

    invoke-direct {v12, v0, v6}, Li79/m;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1a
    check-cast v12, Li79/m;

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    :goto_7
    if-nez v12, :cond_1b

    const v0, 0x1d4d801e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    const/16 v22, 0x0

    goto :goto_8

    :cond_1b
    const v0, 0x1d4d801f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    filled-new-array {v12}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Li75/cl;

    const/4 v4, 0x3

    invoke-direct {v1, v11, v12, v4}, Li75/cl;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v11, v3, v0, v8, v2}, Lh02/bn;->BW(Li79/b0;[Ljava/lang/Object;Lp69/j;Lh9/m;I)Lh35/c2;

    move-result-object v22

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    :goto_8
    const/16 v21, 0x0

    if-nez v12, :cond_1c

    const v0, 0x1d4f8875

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto :goto_a

    :cond_1c
    const v0, 0x1d4f8876

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v27, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v3, v0, 0x40

    const v0, -0x2605155b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    if-eqz p4, :cond_1f

    invoke-virtual/range {v31 .. v31}, Lh35/b4;->B()Z

    move-result v0

    if-eqz v0, :cond_1f

    invoke-static {v5, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v4

    and-int/lit16 v0, v3, 0x380

    xor-int/lit16 v0, v0, 0x180

    move-object/from16 v5, p4

    const/4 v1, 0x1

    const/16 v10, 0x100

    if-le v0, v10, :cond_1d

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1e

    :cond_1d
    and-int/lit16 v0, v3, 0x180

    if-eq v0, v10, :cond_1e

    const/4 v1, 0x0

    :cond_1e
    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Li79/b1;

    invoke-direct {v1, v5, v12, v4, v2}, Li79/b1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    new-instance v21, Lh35/c1;

    iget-object v1, v12, Li79/m;->D:Ljava/lang/String;

    invoke-virtual {v5, v1}, Lh34/g7;->P0(Ljava/lang/String;)Z

    move-result v1

    move-object/from16 v3, v21

    const/16 v4, 0xc

    invoke-direct {v3, v0, v1, v2, v4}, Lh35/c1;-><init>(Lp69/b;IZI)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto :goto_9

    :cond_1f
    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    :goto_9
    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    :goto_a
    const/4 v0, 0x0

    if-eqz v12, :cond_22

    if-eqz v21, :cond_22

    if-eqz v9, :cond_22

    new-instance v1, Li50/cv;

    const/16 v2, 0xb

    invoke-direct {v1, v12, v2}, Li50/cv;-><init>(Ljava/lang/Object;B)V

    iget-object v10, v9, Li79/q;->J:Ljava/util/LinkedHashMap;

    if-nez v26, :cond_22

    invoke-interface {v10, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_20

    invoke-virtual {v10, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg92/t;

    goto :goto_b

    :cond_20
    invoke-interface {v1}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh34/hw;

    if-eqz v2, :cond_21

    iget-object v0, v9, Li79/q;->B:Lh41/z;

    invoke-virtual {v0}, Lh41/z;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lh34/df;

    iget-object v3, v9, Li79/q;->H:Lh29/c8;

    iget-object v4, v9, Li79/q;->C:Lp92/p;

    iget-object v5, v9, Li79/q;->G:Lf73/j;

    check-cast v1, Lh34/m4;

    new-instance v0, Lh34/lx;

    invoke-direct/range {v0 .. v5}, Lh34/lx;-><init>(Lh34/m4;Lh34/hw;Lh34/h6;Lp92/p;Lp69/g;)V

    :cond_21
    invoke-interface {v10, v12, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_22
    :goto_b
    const/4 v11, 0x0

    if-eqz v6, :cond_23

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v1

    const v2, 0x1e8480

    if-le v1, v2, :cond_23

    const v1, 0x1d53b2ef

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    move-object/from16 v23, v0

    invoke-virtual/range {v20 .. v25}, Li9/d;->X5(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_d

    :cond_23
    const v1, 0x1d553270

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    iget-object v10, v14, Li79/cm;->C:Ljava/lang/String;

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v9

    new-instance v1, Lcom/anthropic/claude/project/knowledge/l;

    const-string v6, "bd93b868d299"

    const-string v5, ""

    move-object v3, v7

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v1 .. v7}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v8, v9, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp70/m;

    check-cast v3, Lp69/b;

    move-object/from16 v1, v17

    invoke-virtual {v13, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_24

    sget-object v1, Lh36/bk;->CH:Lh36/bk;

    goto :goto_c

    :cond_24
    if-eqz v16, :cond_25

    new-instance v1, Lh36/bm;

    check-cast v13, Li79/bf;

    iget-object v2, v13, Li79/bf;->B:Ljava/lang/String;

    invoke-direct {v1, v2}, Lh36/bm;-><init>(Ljava/lang/String;)V

    goto :goto_c

    :cond_25
    invoke-virtual {v13, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_26

    new-instance v1, Lh36/bj;

    invoke-direct {v1, v3}, Lh36/bj;-><init>(Lp69/b;)V

    goto :goto_c

    :cond_26
    instance-of v1, v13, Li79/bd;

    if-eqz v1, :cond_27

    new-instance v1, Lh36/bl;

    check-cast v13, Li79/bd;

    iget-object v2, v13, Li79/bd;->B:Ljava/lang/String;

    invoke-direct {v1, v2}, Lh36/bl;-><init>(Ljava/lang/String;)V

    :goto_c
    move/from16 v2, v27

    and-int/lit16 v2, v2, 0x1c00

    or-int/lit16 v9, v2, 0x180

    move-object/from16 v2, v28

    move-object/from16 v3, p3

    move-object/from16 v4, v30

    move-object/from16 v5, v22

    move-object/from16 v6, v21

    move-object v7, v0

    move-object v0, v10

    const/4 v10, 0x0

    invoke-static/range {v0 .. v10}, Lh36/b;->S(Ljava/lang/String;Lh36/bn;Le81/h5;Lp69/b;Lh35/bp;Lh35/c2;Lh35/c1;Lg92/t;Lh9/m;II)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_d
    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_e
    const/4 v0, 0x0

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto/16 :goto_1c

    :cond_27
    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_28
    const v0, -0x38dcf7fd

    invoke-static {v0, v15, v8}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_29
    instance-of v1, v12, Li79/cn;

    if-eqz v1, :cond_6e

    const v1, 0x1d62be33    # 3.0009182E-21f

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    const-class v1, Le81/jh;

    invoke-static {v1, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Le81/jh;

    move-object v6, v12

    check-cast v6, Li79/cn;

    iget-object v13, v6, Li79/cn;->G:Lc84/cq;

    const/4 v12, -0x1

    if-eqz v13, :cond_2a

    instance-of v1, v13, Lc84/cs;

    const/4 v12, 0x0

    if-nez v1, :cond_2a

    instance-of v1, v13, Lc84/cn;

    const/4 v12, 0x1

    if-nez v1, :cond_2a

    instance-of v1, v13, Lc84/cl;

    const/4 v12, 0x2

    if-nez v1, :cond_2a

    instance-of v1, v13, Lc84/d2;

    const/4 v12, -0x2

    if-eqz v1, :cond_2a

    const/4 v12, 0x3

    :cond_2a
    if-eqz v12, :cond_48

    move-object/from16 v6, v29

    const/4 v7, 0x1

    if-eq v12, v14, :cond_3d

    const/4 v1, 0x2

    if-eq v12, v1, :cond_2c

    const/4 v0, 0x3

    if-ne v12, v0, :cond_2b

    const v0, -0x38d7fd7b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    check-cast v13, Lc84/d2;

    shr-int/lit8 v0, v27, 0x3

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v0, v0, 0x30

    move-object/from16 v1, v28

    move-object/from16 v2, p3

    invoke-static {v13, v1, v2, v8, v0}, Lh36/b;->X(Lc84/d2;Le81/h5;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_1b

    :cond_2b
    const v0, -0x38dbb748

    invoke-static {v0, v15, v8}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_2c
    const v1, 0x1db327a7

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    move-object v12, v13

    check-cast v12, Lc84/cl;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_2d

    if-ne v4, v10, :cond_2f

    :cond_2d
    invoke-virtual {v6, v13}, Le81/jh;->F(Lc84/cq;)Ljava/lang/String;

    move-result-object v1

    const/4 v4, 0x0

    if-eqz v1, :cond_2e

    new-instance v4, Lk26/b8;

    invoke-direct {v4, v1}, Lk26/b8;-><init>(Ljava/lang/String;)V

    :cond_2e
    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2f
    check-cast v4, Lk26/b8;

    const/16 v25, 0x0

    if-eqz v4, :cond_30

    iget-object v1, v4, Lk26/b8;->B:Ljava/lang/String;

    move-object/from16 v25, v1

    :cond_30
    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-nez v1, :cond_31

    if-ne v14, v10, :cond_33

    :cond_31
    sget-object v1, Le81/jj;->B:Lq41/p;

    new-instance v14, Lk26/bb;

    iget-object v15, v12, Lc84/cl;->B:Ljava/lang/String;

    iget-object v1, v12, Lc84/cl;->C:Ljava/lang/String;

    move-object/from16 v16, v1

    iget-object v1, v12, Lc84/cl;->H:Ljava/lang/Long;

    move-object/from16 v17, v1

    invoke-virtual {v12}, Lc84/cl;->HM()Ljava/lang/String;

    move-result-object v18

    iget-object v1, v12, Lc84/cl;->G:Ljava/lang/String;

    if-nez v1, :cond_32

    iget-object v1, v12, Lc84/cl;->C:Ljava/lang/String;

    :cond_32
    move-object/from16 v19, v1

    invoke-direct/range {v14 .. v19}, Lk26/bb;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_33
    check-cast v14, Lk26/bb;

    iget-object v1, v12, Lc84/cl;->C:Ljava/lang/String;

    move-object/from16 v17, v1

    shr-int/lit8 v1, v27, 0x3

    and-int/lit16 v1, v1, 0x1c00

    move-object v15, v11

    move-object/from16 v16, v25

    move-object/from16 v18, p4

    move-object/from16 v19, v5

    move-object/from16 v20, v8

    move/from16 v21, v1

    invoke-static/range {v15 .. v21}, Lh02/bn;->BV(Li79/b0;Ljava/lang/String;Ljava/lang/String;Lh34/g7;Lp69/g;Lh9/m;I)Lh36/c6;

    move-result-object v16

    sget-object v1, Ll07/j;->B:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v5

    const/4 v4, 0x1

    if-nez v5, :cond_34

    const/4 v4, 0x0

    :cond_34
    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    const/4 v5, 0x1

    if-nez v1, :cond_35

    const/4 v5, 0x0

    :cond_35
    const/4 v15, 0x0

    invoke-virtual {v2, v5, v7, v15}, Lh35/bd;->B(ZZLjava/lang/Boolean;)Lh35/bj;

    move-result-object v1

    iget-boolean v1, v1, Lh35/bj;->B:Z

    if-eqz v1, :cond_36

    invoke-static {v14}, Lh36/b;->B8(Lk26/bb;)Z

    move-result v1

    if-nez v1, :cond_37

    :cond_36
    invoke-static {v14, v15, v4, v7}, Lh36/b;->BC(Lk26/bb;ZZI)Z

    move-result v1

    if-eqz v1, :cond_38

    :cond_37
    const/4 v10, 0x1

    if-nez v26, :cond_39

    :cond_38
    const/4 v10, 0x0

    :cond_39
    new-instance v22, Lf13/c2;

    move-object v1, v0

    move-object/from16 v0, v22

    move-object v4, v3

    move-object/from16 v3, p2

    move-object/from16 v5, p5

    move-object/from16 v6, v30

    const/16 v7, 0x18

    invoke-direct/range {v0 .. v7}, Lf13/c2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v23, v16

    if-nez v16, :cond_3a

    new-instance v23, Lh36/c5;

    move-object/from16 v0, v23

    invoke-direct {v0, v15}, Lh36/c5;-><init>(Lh36/bz;)V

    :cond_3a
    iget-object v0, v12, Lc84/cl;->C:Ljava/lang/String;

    const/16 v24, 0x0

    if-eqz v25, :cond_3b

    new-instance v24, Lh29/bl;

    move-object/from16 v1, v24

    move-object/from16 v2, v25

    invoke-direct {v1, v11, v2, v0, v7}, Lh29/bl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    :cond_3b
    if-eqz v16, :cond_3c

    if-eqz v9, :cond_3c

    const v0, 0x1dd2e0af

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v10}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf44/d9;

    const/16 v2, 0x1b

    invoke-direct {v1, v9, v13, v10, v2}, Lf44/d9;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v26

    check-cast v26, Lp69/b;

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_f

    :cond_3c
    const v0, 0x1dd1cb61

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/16 v26, 0x0

    :goto_f
    move/from16 v0, v27

    and-int/lit16 v0, v0, 0x1c00

    or-int/lit16 v0, v0, 0x61b0

    move/from16 v30, v0

    shl-int/lit8 v31, v27, 0x9

    const/high16 v0, 0x70000000

    and-int v31, v31, v0

    sget-object v11, Lc70/q5;->CL:Lc70/q5;

    sget-object v13, Lh34/w;->CG:Lh34/w;

    move-object v9, v14

    move-object/from16 v10, v28

    move-object/from16 v12, p3

    move-object/from16 v28, p6

    move-object/from16 v29, v8

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x0

    const v32, 0x51fe0

    invoke-static/range {v9 .. v32}, Lh36/b;->M(Lk26/bb;Le81/h5;Lc70/q5;Lp69/b;Lh34/w;Lj6/w;ZLjava/lang/String;ZZLj6/w;Lp69/g;Lp69/g;Lp69/k;Lh36/c7;Lp69/k;Lp69/l;Lp69/b;Lp69/b;Lp69/b;Lh9/m;III)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_1b

    :cond_3d
    const v1, 0x1d9e5e8d

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    move-object v12, v13

    check-cast v12, Lc84/cn;

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_3e

    if-ne v3, v10, :cond_40

    :cond_3e
    invoke-virtual {v6, v13}, Le81/jh;->F(Lc84/cq;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    if-eqz v1, :cond_3f

    new-instance v3, Lk26/b8;

    invoke-direct {v3, v1}, Lk26/b8;-><init>(Ljava/lang/String;)V

    :cond_3f
    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_40
    check-cast v3, Lk26/b8;

    const/4 v2, 0x0

    if-eqz v3, :cond_41

    iget-object v2, v3, Lk26/b8;->B:Ljava/lang/String;

    :cond_41
    iget-object v3, v12, Lc84/cn;->C:Ljava/lang/String;

    shr-int/lit8 v14, v27, 0x3

    and-int/lit16 v7, v14, 0x1c00

    move-object v1, v11

    move-object/from16 v4, p4

    move-object v6, v8

    invoke-static/range {v1 .. v7}, Lh02/bn;->BV(Li79/b0;Ljava/lang/String;Ljava/lang/String;Lh34/g7;Lp69/g;Lh9/m;I)Lh36/c6;

    move-result-object v16

    sget-object v1, Ll07/j;->B:Lh9/b7;

    invoke-virtual {v8, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_42

    const/4 v3, 0x1

    if-nez v26, :cond_43

    :cond_42
    const/4 v3, 0x0

    :cond_43
    iget-object v4, v12, Lc84/cn;->C:Ljava/lang/String;

    const/4 v10, 0x0

    if-eqz v2, :cond_44

    new-instance v10, Lh29/bl;

    const/16 v1, 0x18

    invoke-direct {v10, v11, v2, v4, v1}, Lh29/bl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    :cond_44
    move-object/from16 v11, v16

    if-nez v16, :cond_45

    new-instance v11, Lh36/c5;

    invoke-direct {v11, v15}, Lh36/c5;-><init>(Lh36/bz;)V

    :cond_45
    const/4 v1, 0x0

    if-eqz v16, :cond_47

    if-eqz v2, :cond_47

    if-eqz v9, :cond_47

    new-instance v5, Lk26/b8;

    invoke-direct {v5, v2}, Lk26/b8;-><init>(Ljava/lang/String;)V

    new-instance v7, Lp51/k;

    invoke-direct {v7, v5, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v13, v9, Li79/q;->J:Ljava/util/LinkedHashMap;

    if-nez v3, :cond_47

    invoke-interface {v13, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_46

    invoke-virtual {v13, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg92/t;

    goto :goto_10

    :cond_46
    new-instance v3, Lh34/hv;

    invoke-direct {v3, v2, v4}, Lh34/hv;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, v9, Li79/q;->B:Lh41/z;

    invoke-virtual {v1}, Lh41/z;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh34/df;

    iget-object v4, v9, Li79/q;->H:Lh29/c8;

    iget-object v5, v9, Li79/q;->C:Lp92/p;

    iget-object v6, v9, Li79/q;->G:Lf73/j;

    check-cast v2, Lh34/m4;

    new-instance v1, Lh34/lx;

    invoke-direct/range {v1 .. v6}, Lh34/lx;-><init>(Lh34/m4;Lh34/hw;Lh34/h6;Lp92/p;Lp69/g;)V

    invoke-interface {v13, v7, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_47
    :goto_10
    and-int/lit16 v2, v14, 0x380

    or-int/lit8 v9, v2, 0x30

    move-object/from16 v2, p3

    move-object v4, v10

    move-object v5, v11

    move-object v6, v1

    move-object/from16 v1, v28

    move-object v7, v0

    move-object v0, v12

    const/4 v3, 0x0

    invoke-static/range {v0 .. v9}, Lh36/b;->N(Lc84/cn;Le81/h5;Lp69/b;Lh36/b7;Lp69/k;Lh36/c7;Lg92/t;Lp69/j;Lh9/m;I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_1b

    :cond_48
    const v0, 0x1d63f224

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v6, Li79/cn;->H:Lc84/cc;

    if-nez v0, :cond_49

    const v0, 0x1d62ef00

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, v32

    invoke-virtual {v4, v8, v0}, Li9/d;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto/16 :goto_1a

    :cond_49
    const v0, 0x1d65b26e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v15, v8, v14}, Lk67/bc_;->BN(ZLh9/m;I)Z

    move-result v0

    new-array v3, v15, [Ljava/lang/Object;

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v1

    invoke-virtual {v8, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Lg90/g8;

    const/16 v4, 0xf

    invoke-direct {v2, v0, v7, v4}, Lg90/g8;-><init>(ZLjava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v3, v0, v8, v15}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v10, :cond_4a

    invoke-static {v8}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v7

    :cond_4a
    check-cast v7, Lh0/jh;

    sget-object v0, Li79/s;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li79/r;

    if-eqz v26, :cond_4b

    const v0, 0x1d73ac82

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Li54/bn;

    const/16 v2, 0x16

    invoke-direct {v1, v3, v7, v2}, Li54/bn;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v3, v7, v0, v8}, Lh9/j;->H(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_11

    :cond_4b
    const v0, 0x1d78c31d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_11
    invoke-static {v8}, Lh35/b7;->BN(Lh9/m;)Lh35/d5;

    move-result-object v2

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/project/knowledge/m;

    invoke-direct {v1, v2, v7}, Lcom/anthropic/claude/project/knowledge/m;-><init>(Lh35/d5;Lh0/jh;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v2, v7, v0, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    check-cast v13, Lc84/cs;

    iget-object v0, v13, Lc84/cs;->B:Ljava/lang/String;

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v23

    if-nez v0, :cond_4c

    move-object/from16 v0, v23

    if-ne v0, v10, :cond_4d

    :cond_4c
    invoke-static/range {p1 .. p1}, Lcom/anthropic/claude/project/knowledge/p;->D(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v23

    invoke-virtual/range {v22 .. v23}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4d
    check-cast v23, Ljava/util/List;

    and-int/lit8 v0, v27, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_4e

    and-int/lit8 v0, v27, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_4f

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4f

    :cond_4e
    const/4 v1, 0x1

    :cond_4f
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v24

    if-nez v1, :cond_50

    move-object/from16 v0, v24

    if-ne v0, v10, :cond_52

    :cond_50
    new-instance v24, Ljava/util/HashSet;

    invoke-direct/range {v24 .. v24}, Ljava/util/HashSet;-><init>()V

    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_12
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    move-object/from16 v3, v24

    if-eqz v0, :cond_51

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li88/bn;

    iget-object v0, v0, Li88/bn;->C:Lc84/cq;

    invoke-interface {v0}, Lc84/cq;->MB()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/cp;

    invoke-direct {v1, v0}, Lk32/cp;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_51
    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_52
    check-cast v24, Ljava/util/HashSet;

    const v0, -0x38dab17d

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v25, Ljava/util/ArrayList;

    move-object/from16 v0, v23

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    move-object/from16 v1, v25

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {v23 .. v23}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v30

    :goto_13
    invoke-interface/range {v30 .. v30}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v3, 0x0

    const/4 v6, 0x0

    if-eqz v0, :cond_5c

    invoke-interface/range {v30 .. v30}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lc84/cs;

    iget-object v0, v12, Lc84/cs;->B:Ljava/lang/String;

    new-instance v4, Lk32/cp;

    invoke-direct {v4, v0}, Lk32/cp;-><init>(Ljava/lang/String;)V

    const v0, 0x11f1d619

    invoke-virtual {v8, v0, v4}, Lh9/bf;->C8(ILjava/lang/Object;)V

    iget-object v0, v12, Lc84/cs;->B:Ljava/lang/String;

    new-instance v4, Lk32/cp;

    invoke-direct {v4, v0}, Lk32/cp;-><init>(Ljava/lang/String;)V

    move-object/from16 v0, v24

    invoke-virtual {v0, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v32, v0, 0x1

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v14

    new-instance v0, Lcom/anthropic/claude/project/knowledge/n;

    const-string v5, "1ac82f1f332e"

    const-string v4, ""

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v8, v14, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp70/m;

    check-cast v18, Lp69/g;

    const v0, 0xe000

    and-int v0, v0, v27

    or-int/lit16 v4, v0, 0x200

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_53

    if-ne v3, v10, :cond_54

    :cond_53
    move-object/from16 v0, v29

    iget-object v0, v0, Le81/jh;->C:Lg66/bg;

    iget-object v0, v0, Lg66/bg;->F:Ljava/lang/String;

    iget-object v1, v12, Lc84/cs;->B:Ljava/lang/String;

    const-string v3, "organizations/{organization}/files/{file}/contents"

    invoke-static {v3, v0, v1}, Ld03/b7;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v3, Lk26/b8;

    invoke-direct {v3, v0}, Lk26/b8;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_54
    check-cast v3, Lk26/b8;

    iget-object v15, v3, Lk26/b8;->B:Ljava/lang/String;

    new-instance v0, Lk26/b8;

    invoke-direct {v0, v15}, Lk26/b8;-><init>(Ljava/lang/String;)V

    iget-object v1, v12, Lc84/cs;->C:Ljava/lang/String;

    filled-new-array {v0, v1}, [Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Li54/d6;

    const/16 v5, 0x9

    invoke-direct {v1, v11, v15, v12, v5}, Li54/d6;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v11, v3, v0, v8, v6}, Lh02/bn;->BW(Li79/b0;[Ljava/lang/Object;Lp69/j;Lh9/m;I)Lh35/c2;

    move-result-object v1

    iget-object v0, v12, Lc84/cs;->C:Ljava/lang/String;

    move-object/from16 v16, v0

    shr-int/lit8 v0, v4, 0x3

    and-int/lit16 v0, v0, 0x1c00

    move-object v14, v11

    move-object/from16 v17, p4

    move-object/from16 v19, v8

    move/from16 v20, v0

    invoke-static/range {v14 .. v20}, Lh02/bn;->BV(Li79/b0;Ljava/lang/String;Ljava/lang/String;Lh34/g7;Lp69/g;Lh9/m;I)Lh36/c6;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_55

    iget-object v3, v0, Lh36/c6;->CF:Lh35/c1;

    :cond_55
    const/16 v16, 0x0

    if-eqz v3, :cond_59

    if-eqz v9, :cond_59

    iget-object v14, v12, Lc84/cs;->B:Ljava/lang/String;

    iget-object v5, v12, Lc84/cs;->C:Ljava/lang/String;

    new-instance v0, Lk32/cp;

    invoke-direct {v0, v14}, Lk32/cp;-><init>(Ljava/lang/String;)V

    new-instance v4, Lp51/k;

    invoke-direct {v4, v0, v5}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v6, v9, Li79/q;->J:Ljava/util/LinkedHashMap;

    invoke-interface {v6, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_56

    invoke-virtual {v6, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lg92/t;

    goto :goto_14

    :cond_56
    invoke-static {v5}, Lh34/jg;->C(Ljava/lang/String;)Z

    move-result v0

    const/16 v18, 0x0

    if-nez v0, :cond_57

    new-instance v18, Lh34/hs;

    move-object/from16 v0, v18

    invoke-direct {v0, v14, v5}, Lh34/hs;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :cond_57
    if-eqz v18, :cond_58

    iget-object v0, v9, Li79/q;->B:Lh41/z;

    invoke-virtual {v0}, Lh41/z;->invoke()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lh34/df;

    iget-object v0, v9, Li79/q;->H:Lh29/c8;

    move-object/from16 v19, v0

    iget-object v0, v9, Li79/q;->C:Lp92/p;

    move-object/from16 v20, v0

    iget-object v0, v9, Li79/q;->G:Lf73/j;

    move-object/from16 v21, v0

    check-cast v17, Lh34/m4;

    new-instance v16, Lh34/lx;

    invoke-direct/range {v16 .. v21}, Lh34/lx;-><init>(Lh34/m4;Lh34/hw;Lh34/h6;Lp92/p;Lp69/g;)V

    :cond_58
    move-object/from16 v0, v16

    invoke-interface {v6, v4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_59
    :goto_14
    new-instance v17, Lc84/cc;

    move-object/from16 v18, v15

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0xe

    invoke-direct/range {v17 .. v22}, Lc84/cc;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;I)V

    new-instance v14, Lh35/ct;

    invoke-static {v12}, Lb96/b;->V(Lc84/cs;)Lc84/cc;

    move-result-object v15

    iget-object v4, v12, Lc84/cs;->C:Ljava/lang/String;

    iget-object v0, v12, Lc84/cs;->B:Ljava/lang/String;

    const/16 v18, 0x1

    if-nez v3, :cond_5a

    const/16 v18, 0x0

    :cond_5a
    iget-object v5, v12, Lc84/cs;->K:Ljava/lang/Long;

    move-object/from16 v6, v17

    invoke-static {v6, v4, v5}, Lh35/b7;->B9(Lc84/cc;Ljava/lang/String;Ljava/lang/Long;)Lc84/cc;

    move-result-object v21

    move-object/from16 v19, v16

    move-object/from16 v16, v4

    move/from16 v20, v32

    move-object/from16 v22, v17

    move-object/from16 v17, v0

    invoke-direct/range {v14 .. v22}, Lh35/ct;-><init>(Lc84/cc;Ljava/lang/String;Ljava/lang/String;ZLg92/t;ZLc84/cc;Lc84/cc;)V

    new-instance v4, Li79/v;

    const/4 v0, 0x0

    if-eqz v3, :cond_5b

    invoke-static {v3, v1}, Lh35/b7;->BW(Lh35/c1;Lh35/c2;)Lh35/c1;

    move-result-object v0

    :cond_5b
    invoke-direct {v4, v14, v1, v0}, Li79/v;-><init>(Lh35/ct;Lh35/c2;Lh35/c1;)V

    const/4 v0, 0x0

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    move-object/from16 v0, v25

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_13

    :cond_5c
    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    move-object/from16 v2, v25

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_5d

    if-ne v4, v10, :cond_5e

    :cond_5d
    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    move-object v4, v2

    :cond_5e
    check-cast v4, Ljava/util/List;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v9

    if-nez v0, :cond_5f

    if-ne v9, v10, :cond_61

    :cond_5f
    new-instance v9, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v4, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v9, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_15
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_60

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li79/v;

    iget-object v0, v0, Li79/v;->B:Lh35/ct;

    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_15

    :cond_60
    invoke-virtual {v8, v9}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_61
    check-cast v9, Ljava/util/List;

    invoke-interface/range {v23 .. v23}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v16

    const/4 v14, 0x0

    :goto_16
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_62

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc84/cs;

    iget-object v0, v0, Lc84/cs;->B:Ljava/lang/String;

    iget-object v2, v13, Lc84/cs;->B:Ljava/lang/String;

    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_63

    add-int/2addr v14, v1

    goto :goto_16

    :cond_62
    const/4 v14, -0x1

    :cond_63
    xor-int/lit8 v16, v26, 0x1

    new-instance v0, Li74/b6;

    const/16 v2, 0x10

    invoke-direct {v0, v2}, Li74/b6;-><init>(B)V

    invoke-static {v8, v3, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/g;

    new-instance v0, Li63/b1;

    const/16 v2, 0x13

    invoke-direct {v0, v2}, Li63/b1;-><init>(B)V

    invoke-static {v8, v3, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lp69/b;

    invoke-virtual/range {v31 .. v31}, Lh35/b4;->B()Z

    move-result v0

    if-eqz v0, :cond_64

    const v0, 0x1d955fb6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v2, Lf36/th;

    const/16 v5, 0x12

    invoke-direct {v2, v4, v5}, Lf36/th;-><init>(Ljava/util/List;B)V

    invoke-static {v8, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lp69/g;

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    goto :goto_17

    :cond_64
    const v0, 0x1d9609d8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    const/16 v24, 0x0

    :goto_17
    if-eqz v4, :cond_66

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_66

    :cond_65
    const/16 v25, 0x0

    goto :goto_18

    :cond_66
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_67
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_65

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li79/v;

    iget-object v0, v0, Li79/v;->C:Lh35/c2;

    iget-boolean v0, v0, Lh35/c2;->C:Z

    const/16 v25, 0x1

    if-eqz v0, :cond_67

    :goto_18
    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v2, :cond_68

    if-ne v0, v10, :cond_6d

    :cond_68
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_69
    :goto_19
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6a

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li79/v;

    iget-object v0, v0, Li79/v;->D:Lh35/c1;

    if-eqz v0, :cond_69

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_19

    :cond_6a
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-eq v0, v4, :cond_6b

    const/4 v2, 0x0

    :cond_6b
    const/4 v0, 0x0

    if-eqz v2, :cond_6c

    new-instance v0, Lcom/anthropic/claude/project/knowledge/k;

    const-string v5, "be586f670039"

    const-string v4, ""

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_6c
    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6d
    check-cast v0, Lp70/m;

    check-cast v0, Lp69/g;

    shl-int/lit8 v1, v27, 0x6

    const/high16 v2, 0x70000

    and-int/2addr v1, v2

    const v29, 0x186180

    or-int v29, v1, v29

    move-object v13, v9

    move-object/from16 v15, v28

    move-object/from16 v18, p3

    move-object/from16 v26, v7

    move-object/from16 v27, v0

    move-object/from16 v28, v8

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v30, 0xc00

    const/16 v31, 0x780

    invoke-static/range {v13 .. v31}, Lh41/v;->M(Ljava/util/List;ILe81/h5;ZLp69/g;Lp69/b;Lp69/b;Lj6/w;Lp69/b;ZLp69/g;Lp69/g;ZLh0/jh;Lp69/g;Lh9/m;III)V

    invoke-virtual {v8, v3}, Lh9/bf;->Z(Z)V

    :goto_1a
    const/4 v0, 0x0

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    :goto_1b
    const/4 v0, 0x0

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto :goto_1c

    :cond_6e
    const v0, -0x38dd5e33

    invoke-static {v0, v15, v8}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_6f
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1c
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_70

    new-instance v33, Li02/f;

    move/from16 p7, p8

    invoke-direct/range {v33 .. v41}, Li02/f;-><init>(Li79/cp;Ljava/util/List;Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;Lp69/b;Lh34/g7;Lp69/b;Lp69/b;I)V

    move-object/from16 v1, v33

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_70
    return-void
.end method

.method public static final C(Ll08/j;Ljava/util/List;Ljava/util/List;ZZLh34/g7;Lp69/b;Ljava/lang/String;Lp69/g;Lh9/m;II)V
    .locals 7

    move-object v0, p1

    move-object v1, p6

    move-object v2, p0

    move-object/from16 v6, p9

    move-object p6, p8

    move-object p8, p5

    check-cast v6, Lh9/bf;

    const v3, 0x25417634

    invoke-virtual {v6, v3}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 p1, p10

    invoke-static {v6, p0, p1, p1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v6, v0, p1, v3}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v6, p2, p1, v3}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v6, p3, p1, v3}, Lg51/d;->BV(Ljava/lang/Object;ZII)I

    move-result v3

    invoke-static {v6, p4, p1, v3}, Lg51/d;->CC(Ljava/lang/Object;ZII)I

    move-result v3

    move/from16 v4, p11

    invoke-static {v6, p5, p1, v4, v3}, Lg51/d;->HP(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v6, v1, p1, v4, v3}, Lg51/d;->GS(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    and-int/lit16 v4, v4, 0x80

    const/high16 v5, 0xc00000

    if-eqz v4, :cond_1

    :cond_0
    :goto_0
    or-int/2addr v3, v5

    goto :goto_1

    :cond_1
    and-int/2addr v5, p1

    if-nez v5, :cond_3

    const/4 v5, 0x0

    if-eqz p7, :cond_2

    new-instance v5, Lk32/dn;

    invoke-direct {v5, p7}, Lk32/dn;-><init>(Ljava/lang/String;)V

    :cond_2
    invoke-virtual {v6, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result p0

    const/high16 v5, 0x400000

    if-eqz p0, :cond_0

    const/high16 v5, 0x800000

    goto :goto_0

    :cond_3
    :goto_1
    invoke-static {v6, p6, p1, v3}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v6, v3}, Lg51/d;->J7(Ljava/lang/Object;I)Z

    move-result v5

    if-eqz v5, :cond_8

    and-int/lit8 v5, p11, 0x40

    if-eqz v5, :cond_4

    new-instance v1, Li63/b1;

    const/16 v5, 0x12

    invoke-direct {v1, v5}, Li63/b1;-><init>(B)V

    const/4 v5, 0x0

    invoke-static {v6, v5, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    :cond_4
    if-eqz v4, :cond_5

    const/4 p7, 0x0

    :cond_5
    and-int/lit8 v4, v3, 0xe

    const/4 v5, 0x1

    const/4 p0, 0x4

    if-eq v4, p0, :cond_7

    and-int/lit8 v3, v3, 0x8

    if-eqz v3, :cond_6

    invoke-virtual {v6, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    :cond_6
    const/4 v5, 0x0

    :cond_7
    new-instance v3, Li75/d;

    const/16 p0, 0xb

    invoke-direct {v3, v2, p0}, Li75/d;-><init>(Ll08/j;B)V

    invoke-static {v6, v5, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Lp69/b;

    new-instance p0, Ld54/vq;

    move-object p1, v0

    move-object/from16 p9, v1

    invoke-direct/range {p0 .. p9}, Ld54/vq;-><init>(Ljava/util/List;Ljava/util/List;ZZLp69/b;Lp69/g;Ljava/lang/String;Lh34/g7;Lp69/b;)V

    const v3, -0x54e011b6    # -5.681884E-13f

    invoke-static {v3, p0, v6}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v5

    or-int/lit16 p0, v4, 0xc00

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 p1, 0x6

    invoke-static/range {v2 .. v8}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    goto :goto_2

    :cond_8
    invoke-virtual {v6}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v6}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_9

    new-instance v6, Ld71/dh;

    move-object p0, v2

    move-object p1, v0

    move-object p5, p8

    move-object p8, p6

    move-object p6, v1

    move/from16 p9, p10

    move/from16 p10, p11

    invoke-direct/range {v6 .. v17}, Ld71/dh;-><init>(Ll08/j;Ljava/util/List;Ljava/util/List;ZZLh34/g7;Lp69/b;Ljava/lang/String;Lp69/g;II)V

    iput-object v6, v3, Lh9/ct;->F:Lp69/j;

    :cond_9
    return-void
.end method

.method public static final D(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 4

    invoke-static {p0}, Lh05/k;->CN(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p0

    new-instance v0, Li79/cq;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {p0, v0}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object p0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Li79/cp;

    instance-of v2, v1, Li79/cn;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    check-cast v1, Li79/cn;

    goto :goto_1

    :cond_1
    move-object v1, v3

    :goto_1
    if-eqz v1, :cond_2

    iget-object v1, v1, Li79/cn;->G:Lc84/cq;

    goto :goto_2

    :cond_2
    move-object v1, v3

    :goto_2
    instance-of v2, v1, Lc84/cs;

    if-eqz v2, :cond_3

    move-object v3, v1

    check-cast v3, Lc84/cs;

    :cond_3
    if-eqz v3, :cond_0

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    return-object v0
.end method

.method public static final F(Lh35/bd;Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;Lc68/b1;Lp69/b;Lh9/bf;)Lh35/bp;
    .locals 11

    .line 1
    new-instance v1, Lh35/bg;

    .line 2
    .line 3
    const-string v0, "project_knowledge"

    .line 4
    .line 5
    iget-object v2, p1, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;->B:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v1, v0, v2}, Lh35/bg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Li63/b1;

    .line 11
    .line 12
    const/16 v2, 0x14

    .line 13
    .line 14
    invoke-direct {v0, v2}, Li63/b1;-><init>(B)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static {p4, v2, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Lp69/b;

    .line 23
    .line 24
    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    new-instance v2, Ld48/dd;

    .line 29
    .line 30
    const/16 v3, 0x13

    .line 31
    .line 32
    invoke-direct {v2, p2, v3}, Ld48/dd;-><init>(Lc68/b1;B)V

    .line 33
    .line 34
    .line 35
    invoke-static {p4, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Lp69/g;

    .line 40
    .line 41
    sget-object v3, Lc70/sm;->CG:Lc70/sm;

    .line 42
    .line 43
    move-object v0, p0

    .line 44
    move-object v2, p1

    .line 45
    move-object v6, p3

    .line 46
    move-object v10, p4

    .line 47
    const/4 v7, 0x0

    .line 48
    const/4 v8, 0x0

    .line 49
    const/4 v9, 0x0

    .line 50
    const p0, 0x6006c08

    .line 51
    .line 52
    .line 53
    const/16 p1, 0x680

    .line 54
    .line 55
    invoke-static/range {v0 .. v12}, Lh35/b7;->BF(Lh35/bd;Lh35/bg;Ll07/f;Lc70/sm;Lp69/b;Lp69/g;Lp69/b;Lp69/b;Ljava/lang/Boolean;Lh35/c3;Lh9/m;II)Lh35/bk;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    return-object v0
.end method

.method public static final G(Lh9/m;)Ll08/j;
    .locals 9

    sget-object v7, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;

    const-class v0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v3

    check-cast p0, Lh9/bf;

    invoke-virtual {p0}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    sget-object v2, Lh9/l;->B:Lh9/bs;

    if-ne v5, v2, :cond_0

    sget-object v5, Li79/b5;->CG:Li79/b5;

    invoke-virtual {p0, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v5, Lp69/b;

    invoke-virtual {p0}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v2, :cond_1

    new-instance v8, Ld98/bf4;

    const/16 v0, 0x19

    invoke-direct {v8, v7, v0}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {p0, v8}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v8, Lp69/b;

    const/4 v4, 0x0

    const/4 v6, 0x0

    invoke-static/range {v3 .. v9}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v4, p0, v4, v1}, Li36/bj;->V(Ll08/j;Lp69/g;Lh9/m;II)V

    return-object v0
.end method
