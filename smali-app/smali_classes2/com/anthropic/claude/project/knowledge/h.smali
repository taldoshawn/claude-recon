.class public final Lcom/anthropic/claude/project/knowledge/h;
.super Lk67/gf;
.source "SourceFile"


# static fields
.field public static final C:Lcom/anthropic/claude/project/knowledge/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v3, Lcom/anthropic/claude/project/knowledge/h;

    new-instance v0, Lh39/b0;

    sget v1, Lcom/anthropic/claude/project/knowledge/c;->JX:I

    invoke-static {}, Lh02/b7;->C4()Lg51/n;

    move-result-object v1

    const-string v2, "project_knowledge"

    invoke-direct {v0, v2, v1}, Lh39/b0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v3, v0}, Lk67/gf;-><init>(Lh39/b0;)V

    sput-object v3, Lcom/anthropic/claude/project/knowledge/h;->C:Lcom/anthropic/claude/project/knowledge/h;

    return-void
.end method


# virtual methods
.method public final bridge synthetic B(Ljava/lang/Object;Lp69/g;Lh9/m;I)V
    .locals 0

    check-cast p1, Lcom/anthropic/claude/project/knowledge/c;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/anthropic/claude/project/knowledge/h;->D(Lcom/anthropic/claude/project/knowledge/c;Lp69/g;Lh9/m;I)V

    return-void
.end method

.method public final D(Lcom/anthropic/claude/project/knowledge/c;Lp69/g;Lh9/m;I)V
    .locals 30

    move-object/from16 v6, p3

    check-cast v6, Lh9/bf;

    const v0, 0x1d89165b

    invoke-virtual {v6, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p1

    move/from16 v1, p4

    invoke-static {v6, v0, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p2

    invoke-static {v6, v5, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v9

    invoke-static {v6, v9}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual/range {p1 .. p1}, Lcom/anthropic/claude/project/knowledge/c;->B38()Ljava/lang/String;

    move-result-object v8

    invoke-virtual/range {p1 .. p1}, Lcom/anthropic/claude/project/knowledge/c;->B39()Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

    move-result-object v10

    const-class v0, Li88/ck;

    invoke-static {v0, v6}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Li88/ck;

    sget-object v0, Lk43/b;->B:Lh9/b7;

    invoke-virtual {v6, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp92/p;

    invoke-static {v6}, Lcom/anthropic/claude/project/knowledge/p;->G(Lh9/m;)Ll08/j;

    move-result-object v12

    const/4 v4, 0x0

    new-array v0, v4, [Ljava/lang/Object;

    new-instance v1, Li63/b1;

    const/16 v2, 0xf

    invoke-direct {v1, v2}, Li63/b1;-><init>(B)V

    invoke-static {v6, v1}, Lg51/r;->B(Lh9/m;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    const/16 v2, 0x30

    invoke-static {v0, v1, v6, v2}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lh9/c6;

    invoke-virtual {v6}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v19

    sget-object v3, Lh9/l;->B:Lh9/bs;

    move-object/from16 v0, v19

    if-ne v0, v3, :cond_2

    invoke-virtual {v7, v8}, Li88/ck;->X(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v7, v8}, Li88/ck;->M(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_1

    :cond_0
    const/4 v1, 0x0

    :cond_1
    invoke-static {v1, v6}, Ld37/b5;->G(ZLh9/bf;)Lh9/cj;

    move-result-object v19

    :cond_2
    check-cast v19, Lh9/c6;

    move-object/from16 v0, v18

    invoke-virtual {v6, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v6, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v6, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v6, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v6, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/16 v2, 0x20

    invoke-static {v9, v2}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v1, v17

    invoke-virtual {v6, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v11, Lcom/anthropic/claude/project/knowledge/f;

    move-object v13, v10

    move-object v14, v7

    move-object v15, v8

    move-object/from16 v16, p2

    invoke-direct/range {v11 .. v19}, Lcom/anthropic/claude/project/knowledge/f;-><init>(Ll08/j;Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;Li88/ck;Ljava/lang/String;Lp69/g;Lp92/p;Lh9/c6;Lh9/c6;)V

    invoke-static {v6, v0, v11}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v6, v7, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v6, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v6, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v6, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-static {v9, v2}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lcom/anthropic/claude/project/knowledge/g;

    invoke-direct {v1, v7, v8, v10, v5}, Lcom/anthropic/claude/project/knowledge/g;-><init>(Li88/ck;Ljava/lang/String;Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;Lp69/g;)V

    invoke-static {v6, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v6, v7, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-interface/range {v19 .. v19}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_3

    const v0, -0x20626f0a

    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lj6/s;->CF:Lj6/s;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->F(Lj6/w;F)Lj6/w;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v4, v1}, Le4/dn;->B8(Lj6/w;Lj6/g;I)Lj6/w;

    move-result-object v20

    move-object/from16 v26, v6

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x6

    const/16 v28, 0x1e

    invoke-static/range {v20 .. v28}, Lh02/m;->B(Lj6/w;Lh02/s;JZZLh9/m;II)V

    :goto_0
    invoke-virtual {v6, v4}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_3
    const v0, 0x14156b47

    invoke-virtual {v6, v0}, Lh9/bf;->CD(I)V

    goto :goto_0

    :goto_1
    invoke-virtual {v7, v8}, Li88/ck;->X(Ljava/lang/String;)Ljava/util/List;

    move-result-object v13

    invoke-virtual {v7, v8}, Li88/ck;->M(Ljava/lang/String;)Ljava/util/List;

    move-result-object v14

    invoke-interface/range {v19 .. v19}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v15

    invoke-static {}, Lh34/fs;->B()Lh9/b7;

    move-result-object v0

    invoke-virtual {v6, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lh34/g7;

    invoke-virtual {v6, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v6, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v6}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_4

    if-ne v1, v3, :cond_5

    :cond_4
    new-instance v1, Lf53/cv;

    const/16 v0, 0x1c

    invoke-direct {v1, v7, v8, v0}, Lf53/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v6, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v1, Lp69/g;

    move-object/from16 v20, v1

    move-object/from16 v21, v6

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x6000

    const/16 v23, 0xc0

    invoke-static/range {v12 .. v23}, Lcom/anthropic/claude/project/knowledge/p;->C(Ll08/j;Ljava/util/List;Ljava/util/List;ZZLh34/g7;Lp69/b;Ljava/lang/String;Lp69/g;Lh9/m;II)V

    goto :goto_2

    :cond_6
    invoke-virtual {v6}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v6}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v29, Li63/c;

    move/from16 p3, p4

    const/16 p4, 0xb

    invoke-direct/range {v29 .. v34}, Li63/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v29

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_7
    return-void
.end method
