.class public abstract Lcom/anthropic/claude/app/shell/content/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lp51/p;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld54/v2;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, Ld54/v2;-><init>(B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/app/shell/content/d;->B:Lp51/p;

    return-void
.end method

.method public static final B(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;Lj6/w;Lh9/m;I)V
    .locals 32

    move-object/from16 v8, p3

    check-cast v8, Lh9/bf;

    const v0, 0x1ebe4e8a

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p4

    move-object/from16 v9, p0

    invoke-static {v8, v9, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p1

    invoke-static {v8, v10, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v11

    invoke-static {v8, v11}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_5

    const-class v0, Ld37/d6;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ld37/d6;

    const-class v0, Lg20/b;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg20/b;

    invoke-virtual {v0}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    invoke-virtual {v0}, Lc78/fh;->B()Z

    move-result v1

    and-int/lit8 v5, v11, 0xe

    move-object v0, v9

    move-object v4, v8

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x6

    invoke-static/range {v0 .. v6}, Lk58/d4;->C(Lk58/bb;ZLg35/h;Lp69/b;Lh9/m;II)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_6

    new-instance v8, Ld55/h0;

    move-object/from16 v11, p2

    move/from16 v12, p4

    const/4 v13, 0x1

    invoke-direct/range {v8 .. v13}, Ld55/h0;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;Lj6/w;IB)V

    :goto_0
    iput-object v8, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    iget-object v4, v10, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;->B:Ljava/lang/String;

    iget-object v12, v10, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;->C:Ljava/lang/String;

    shl-int/lit8 v0, v11, 0x3

    and-int/lit8 v0, v0, 0x70

    const/4 v2, 0x1

    const/4 v6, 0x0

    invoke-virtual {v9, v3, v8, v0, v2}, Lk58/bb;->C(Lp69/b;Lh9/m;II)Lk41/c;

    move-result-object v13

    iget-object v0, v7, Ld37/d6;->C:Lg76/c;

    invoke-virtual {v0}, Lg76/c;->D()Z

    move-result v16

    or-int/lit8 v0, v5, 0x40

    const/4 v1, 0x2

    invoke-static {v9, v7, v8, v0, v1}, Lcom/anthropic/claude/app/shell/content/d;->N(Lk58/bb;Ld37/d6;Lh9/m;II)Lp69/g;

    move-result-object v17

    sget-object v0, Lk58/b5;->L:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v22, v0, 0x1

    invoke-static {v9, v8, v5}, Lcom/anthropic/claude/app/shell/content/d;->M(Lk58/bb;Lh9/m;I)Lp69/g;

    move-result-object v23

    or-int/lit8 v0, v5, 0x30

    invoke-static {v9, v3, v8, v0}, Lcom/anthropic/claude/app/shell/content/d;->P(Lk58/bb;ZLh9/m;I)Lp69/j;

    move-result-object v20

    const/4 v7, 0x4

    invoke-static {v11, v7}, Lg51/r;->D(II)Z

    move-result v5

    and-int/lit8 v3, v11, 0x70

    const/16 v14, 0x20

    if-eq v3, v14, :cond_1

    and-int/lit8 v0, v11, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    or-int/2addr v1, v5

    new-instance v0, Ld55/gz;

    invoke-direct {v0, v9, v10, v6}, Ld55/gz;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/b;

    invoke-static {v11, v7}, Lg51/r;->D(II)Z

    move-result v5

    if-eq v3, v14, :cond_3

    and-int/lit8 v0, v11, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    const/4 v1, 0x1

    :cond_4
    or-int/2addr v1, v5

    new-instance v0, Ld55/gz;

    invoke-direct {v0, v9, v10, v2}, Ld55/gz;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lp69/b;

    sget-object v0, Lk41/c;->J:Lk41/c;

    shr-int/lit8 v0, v11, 0x6

    and-int/lit8 v29, v0, 0xe

    move-object v11, v4

    move-object/from16 v21, p2

    move-object/from16 v27, v8

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v28, 0x6c00

    const v30, 0xe000

    invoke-static/range {v11 .. v30}, Lf16/b49;->C(Ljava/lang/String;Ljava/lang/String;Lk41/c;Ljava/lang/String;ZZLp69/g;Lp69/b;Lp69/b;Lp69/j;Lj6/w;ZLp69/g;Ljava/lang/String;Ljava/lang/String;Lp69/g;Lh9/m;III)V

    goto :goto_1

    :cond_5
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_6

    new-instance v8, Ld55/h0;

    move-object/from16 v31, v8

    move/from16 p3, p4

    const/16 p4, 0x0

    invoke-direct/range {v31 .. v36}, Ld55/h0;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;Lj6/w;IB)V

    goto/16 :goto_0

    :cond_6
    return-void
.end method

.method public static final C(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskHistory;Lj6/w;Lh9/m;I)V
    .locals 13

    move-object/from16 v10, p3

    check-cast v10, Lh9/bf;

    const v0, -0x7488fe52

    invoke-virtual {v10, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p4

    invoke-static {v10, p0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v10, p1, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v10, p2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v8

    invoke-static {v10, v8}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p3, p4

    if-eqz v0, :cond_5

    const-class v0, Ld37/d6;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ld37/d6;

    const-class v0, Lg20/b;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg20/b;

    invoke-virtual {v0}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    invoke-virtual {v0}, Lc78/fh;->B()Z

    move-result v1

    and-int/lit8 v5, v8, 0xe

    move-object v0, p0

    move-object v4, v10

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x6

    invoke-static/range {v0 .. v6}, Lk58/d4;->C(Lk58/bb;ZLg35/h;Lp69/b;Lh9/m;II)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v10}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_6

    new-instance v12, Ld55/h6;

    const/16 p4, 0x0

    invoke-direct/range {v12 .. v17}, Ld55/h6;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskHistory;Lj6/w;IB)V

    :goto_0
    iput-object v12, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    invoke-static {v10}, Ld55/ds;->F(Lh9/m;)Ljava/util/List;

    move-result-object v6

    const-class v0, Ld98/dg3;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ld98/dg3;

    const-class v0, Ll04/c7;

    invoke-static {v0, v10}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/c7;

    and-int/lit8 v1, v8, 0xe

    invoke-static {p0, v0, v10, v1}, Lk58/b5;->K(Lk58/bb;Ll04/c7;Lh9/m;I)Lk58/cm;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lk58/cm;->B38()Ll04/bb;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v3, v0, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    :cond_1
    invoke-static {v3, v6}, Lk58/dm;->H(Lcom/anthropic/router/model/Destination;Ljava/util/List;)Ljava/lang/String;

    move-result-object v2

    iget-object v0, p1, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskHistory;->B:Ljava/lang/String;

    shl-int/lit8 v1, v8, 0x3

    and-int/lit8 v1, v1, 0x70

    const/4 v6, 0x0

    const/4 v7, 0x1

    invoke-virtual {p0, v6, v10, v1, v7}, Lk58/bb;->C(Lp69/b;Lh9/m;II)Lk41/c;

    move-result-object v1

    if-eqz v3, :cond_2

    invoke-static {v3}, Ld55/c4;->D(Lcom/anthropic/router/model/Destination;)Ljava/lang/String;

    move-result-object v6

    :cond_2
    invoke-static {v3}, Ld54/kl;->B5(Lcom/anthropic/router/model/Destination;)Lf16/w6;

    move-result-object v7

    if-nez v7, :cond_3

    iget-object v7, v9, Ld37/d6;->D:Lf86/k;

    invoke-static {v3, v7, v4}, Ld54/kl;->B3(Lcom/anthropic/router/model/Destination;Lf86/k;Ld98/dg3;)Z

    move-result v4

    const/4 v3, 0x0

    if-eqz v4, :cond_4

    :cond_3
    const/4 v3, 0x1

    :cond_4
    iget-object v4, v9, Ld37/d6;->C:Lg76/c;

    invoke-virtual {v4}, Lg76/c;->D()Z

    move-result v4

    or-int/lit8 v5, v5, 0x40

    const/4 v7, 0x2

    invoke-static {p0, v9, v10, v5, v7}, Lcom/anthropic/claude/app/shell/content/d;->N(Lk58/bb;Ld37/d6;Lh9/m;II)Lp69/g;

    move-result-object v5

    sget-object v7, Lk58/b5;->L:Lh9/b7;

    invoke-virtual {v10, v7}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    xor-int/lit8 v7, v7, 0x1

    sget-object v9, Lk41/c;->J:Lk41/c;

    shl-int/lit8 v11, v8, 0xc

    const/high16 v8, 0x380000

    and-int/2addr v11, v8

    move-object v8, v2

    move-object v9, v6

    move-object v6, p2

    const/4 v12, 0x0

    invoke-static/range {v0 .. v12}, Lf16/b49;->B(Ljava/lang/String;Lk41/c;Ljava/lang/String;ZZLp69/g;Lj6/w;ZLjava/lang/String;Ljava/lang/String;Lh9/m;II)V

    goto :goto_1

    :cond_5
    invoke-virtual {v10}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v10}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_6

    new-instance v12, Ld55/h6;

    const/16 p4, 0x1

    invoke-direct/range {v12 .. v17}, Ld55/h6;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskHistory;Lj6/w;IB)V

    goto/16 :goto_0

    :cond_6
    return-void
.end method

.method public static final D(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTaskHistory;Lj6/w;Lh9/m;I)V
    .locals 14

    move-object/from16 v13, p3

    check-cast v13, Lh9/bf;

    const v0, 0x6cca885d

    invoke-virtual {v13, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p4

    invoke-static {v13, p0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v13, p1, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v13, v2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {v13, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p3, p4

    if-eqz v0, :cond_1

    const-class v0, Ld37/d6;

    invoke-static {v0, v13}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ld37/d6;

    const-class v0, Lg20/b;

    invoke-static {v0, v13}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg20/b;

    invoke-virtual {v0}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    invoke-virtual {v0}, Lc78/fh;->B()Z

    move-result v5

    and-int/lit8 v9, v3, 0xe

    move-object v4, p0

    move-object v8, v13

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x6

    invoke-static/range {v4 .. v10}, Lk58/d4;->C(Lk58/bb;ZLg35/h;Lp69/b;Lh9/m;II)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v13}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_2

    new-instance v13, Ld55/h7;

    const/16 p4, 0x0

    invoke-direct/range {v13 .. v18}, Ld55/h7;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTaskHistory;Lj6/w;IB)V

    :goto_0
    iput-object v13, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    iget-object v0, p1, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTaskHistory;->B:Ljava/lang/String;

    shl-int/lit8 v1, v3, 0x3

    and-int/lit8 v1, v1, 0x70

    const/4 v4, 0x1

    invoke-virtual {p0, v6, v13, v1, v4}, Lk58/bb;->C(Lp69/b;Lh9/m;II)Lk41/c;

    move-result-object v1

    iget-object v2, v11, Ld37/d6;->C:Lg76/c;

    invoke-virtual {v2}, Lg76/c;->D()Z

    move-result v4

    or-int/lit8 v2, v9, 0x40

    const/4 v5, 0x2

    invoke-static {p0, v11, v13, v2, v5}, Lcom/anthropic/claude/app/shell/content/d;->N(Lk58/bb;Ld37/d6;Lh9/m;II)Lp69/g;

    move-result-object v5

    sget-object v2, Lk58/b5;->L:Lh9/b7;

    invoke-virtual {v13, v2}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    xor-int/lit8 v7, v2, 0x1

    sget-object v2, Lk41/c;->J:Lk41/c;

    shl-int/lit8 v2, v3, 0xc

    const/high16 v3, 0x380000

    and-int/2addr v2, v3

    or-int/lit16 v11, v2, 0xd80

    move-object/from16 v6, p2

    move-object v10, v13

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v12, 0x300

    invoke-static/range {v0 .. v12}, Lf16/b49;->B(Ljava/lang/String;Lk41/c;Ljava/lang/String;ZZLp69/g;Lj6/w;ZLjava/lang/String;Ljava/lang/String;Lh9/m;II)V

    goto :goto_1

    :cond_1
    invoke-virtual {v13}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v13}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_2

    new-instance v13, Ld55/h7;

    const/16 p4, 0x1

    invoke-direct/range {v13 .. v18}, Ld55/h7;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTaskHistory;Lj6/w;IB)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public static final F(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;Lj6/w;Lh9/m;I)V
    .locals 38

    move-object/from16 v8, p3

    check-cast v8, Lh9/bf;

    const v0, 0x6baafe8a

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p4

    move-object/from16 v9, p0

    invoke-static {v8, v9, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v11, p1

    invoke-static {v8, v11, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v12

    invoke-static {v8, v12}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    move/from16 p3, p4

    if-eqz v0, :cond_d

    const-class v0, Ld37/d6;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ld37/d6;

    const-class v0, Ld37/n;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ld37/n;

    const-class v0, Lg20/b;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg20/b;

    invoke-virtual {v0}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    invoke-virtual {v0}, Lc78/fh;->B()Z

    move-result v1

    and-int/lit8 v13, v12, 0xe

    move-object v0, v9

    move-object v4, v8

    move v5, v13

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x6

    invoke-static/range {v0 .. v6}, Lk58/d4;->C(Lk58/bb;ZLg35/h;Lp69/b;Lh9/m;II)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v37, Ld55/h3;

    const/16 p4, 0x0

    invoke-direct/range {v37 .. v42}, Ld55/h3;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;Lj6/w;IB)V

    :goto_0
    move-object/from16 v0, v37

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    invoke-static {v8}, Ld55/ds;->F(Lh9/m;)Ljava/util/List;

    move-result-object v6

    const-class v0, Ld98/dg3;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ld98/dg3;

    const-class v5, Ll04/c7;

    invoke-static {v5, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/c7;

    and-int/lit8 v1, v12, 0xe

    invoke-static {v9, v0, v8, v1}, Lk58/b5;->K(Lk58/bb;Ll04/c7;Lh9/m;I)Lk58/cm;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lk58/cm;->B38()Ll04/bb;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v3, v0, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    :cond_1
    invoke-static {v5, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ll04/c7;

    invoke-static {v8}, Lk58/bb;->J(Lh9/m;)Z

    move-result v15

    invoke-static {v3, v6}, Lk58/dm;->H(Lcom/anthropic/router/model/Destination;Ljava/util/List;)Ljava/lang/String;

    move-result-object v20

    invoke-static {v9, v8, v13}, Lj82/g;->BF(Lk58/bb;Lh9/m;I)Lp69/b;

    move-result-object v5

    iget-object v0, v11, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;->B:Ljava/lang/String;

    move-object/from16 v30, v0

    iget-object v0, v11, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;->C:Ljava/lang/String;

    move-object/from16 v27, v0

    shl-int/lit8 v0, v12, 0x3

    and-int/lit8 v0, v0, 0x70

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v9, v1, v8, v0, v2}, Lk58/bb;->C(Lp69/b;Lh9/m;II)Lk41/c;

    move-result-object v19

    const/16 v31, 0x0

    if-eqz v3, :cond_2

    invoke-static {v3}, Ld55/c4;->D(Lcom/anthropic/router/model/Destination;)Ljava/lang/String;

    move-result-object v31

    :cond_2
    invoke-static {v3}, Ld54/kl;->B5(Lcom/anthropic/router/model/Destination;)Lf16/w6;

    move-result-object v0

    if-nez v0, :cond_3

    iget-object v0, v10, Ld37/d6;->D:Lf86/k;

    invoke-static {v3, v0, v4}, Ld54/kl;->B3(Lcom/anthropic/router/model/Destination;Lf86/k;Ld98/dg3;)Z

    move-result v0

    const/16 v21, 0x0

    if-eqz v0, :cond_4

    :cond_3
    const/16 v21, 0x1

    :cond_4
    iget-object v0, v10, Ld37/d6;->C:Lg76/c;

    invoke-virtual {v0}, Lg76/c;->D()Z

    move-result v22

    or-int/lit8 v3, v13, 0x40

    const/4 v0, 0x2

    invoke-static {v9, v10, v8, v3, v0}, Lcom/anthropic/claude/app/shell/content/d;->N(Lk58/bb;Ld37/d6;Lh9/m;II)Lp69/g;

    move-result-object v23

    sget-object v0, Lk58/b5;->L:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v28, v0, 0x1

    invoke-static {v9, v8, v13}, Lcom/anthropic/claude/app/shell/content/d;->M(Lk58/bb;Lh9/m;I)Lp69/g;

    move-result-object v29

    or-int/lit8 v0, v13, 0x30

    invoke-static {v9, v2, v8, v0}, Lcom/anthropic/claude/app/shell/content/d;->P(Lk58/bb;ZLh9/m;I)Lp69/j;

    move-result-object v26

    const v0, 0x2ce6b0cb

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0xe

    or-int/lit16 v4, v0, 0x1c0

    invoke-static {v9, v10, v8, v4, v1}, Lcom/anthropic/claude/app/shell/content/d;->N(Lk58/bb;Ld37/d6;Lh9/m;II)Lp69/g;

    move-result-object v4

    invoke-static {v8}, Lj82/g;->BC(Lh9/m;)Lp69/b;

    move-result-object v6

    xor-int/lit8 v0, v0, 0x6

    const/4 v2, 0x4

    const/4 v14, 0x1

    if-le v0, v2, :cond_5

    invoke-virtual {v8, v9}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    :cond_5
    and-int/lit8 v0, v3, 0x6

    if-eq v0, v2, :cond_6

    const/4 v14, 0x0

    :cond_6
    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v14

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    new-instance v3, Lb61/g;

    const/16 v14, 0x1c

    invoke-direct {v3, v9, v6, v4, v14}, Lb61/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;B)V

    invoke-static {v8, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v32

    check-cast v32, Lp69/g;

    invoke-static {v9, v8, v13}, Li45/c;->B1(Lk58/bb;Lh9/m;I)Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, v10, Ld37/d6;->D:Lf86/k;

    invoke-virtual {v0}, Lf86/k;->G()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, v7, Ld37/n;->B:Lg21/k;

    sget-object v3, Ld37/k;->C:Ld37/k;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld37/k;->D4()Lg21/n;

    move-result-object v3

    invoke-static {v0, v3}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    if-nez v0, :cond_8

    :cond_7
    const/16 v32, 0x0

    :cond_8
    invoke-virtual {v8, v1}, Lh9/bf;->Z(Z)V

    invoke-static {v12, v2}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->M(Z)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    invoke-virtual {v8, v3}, Lh9/bf;->J(I)Z

    move-result v4

    or-int/2addr v4, v0

    and-int/lit8 v3, v12, 0x70

    const/16 v1, 0x20

    if-eq v3, v1, :cond_9

    and-int/lit8 v0, v12, 0x40

    const/4 v6, 0x0

    if-eqz v0, :cond_a

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_9
    const/4 v6, 0x1

    :cond_a
    or-int/2addr v4, v6

    new-instance v13, Ld52/cn;

    move-object v14, v9

    move-object/from16 v17, p1

    const/16 v18, 0x8

    invoke-direct/range {v13 .. v18}, Ld52/cn;-><init>(Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v4, v13}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v24

    check-cast v24, Lp69/b;

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    if-eq v3, v1, :cond_b

    and-int/lit8 v0, v12, 0x40

    const/4 v3, 0x0

    if-eqz v0, :cond_c

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    :cond_b
    const/4 v3, 0x1

    :cond_c
    or-int/2addr v3, v4

    invoke-static {v12, v2}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v0, v3

    new-instance v3, Ld54/vb;

    const/16 v1, 0x16

    invoke-direct {v3, v5, v9, v11, v1}, Ld54/vb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v25

    check-cast v25, Lp69/b;

    sget-object v0, Lk41/c;->J:Lk41/c;

    shr-int/lit8 v0, v12, 0x6

    and-int/lit8 v35, v0, 0xe

    move-object/from16 v17, v30

    move-object/from16 v18, v27

    move-object/from16 v27, p2

    move-object/from16 v30, v20

    move-object/from16 v33, v8

    const/16 v34, 0x0

    const/16 v36, 0x0

    invoke-static/range {v17 .. v36}, Lf16/b49;->C(Ljava/lang/String;Ljava/lang/String;Lk41/c;Ljava/lang/String;ZZLp69/g;Lp69/b;Lp69/b;Lp69/j;Lj6/w;ZLp69/g;Ljava/lang/String;Ljava/lang/String;Lp69/g;Lh9/m;III)V

    goto :goto_1

    :cond_d
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v37, Ld55/h3;

    const/16 p4, 0x1

    invoke-direct/range {v37 .. v42}, Ld55/h3;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;Lj6/w;IB)V

    goto/16 :goto_0

    :cond_e
    return-void
.end method

.method public static final G(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkScheduledTasks;Lj6/w;Lh9/m;I)V
    .locals 11

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x1b263010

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
    invoke-static {p3, p1, p4, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p3, p2, p4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v8

    .line 21
    invoke-static {p3, v8}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_5

    .line 26
    .line 27
    const-class v0, Lg20/b;

    .line 28
    .line 29
    invoke-static {v0, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lg20/b;

    .line 34
    .line 35
    invoke-virtual {v0}, Lg20/b;->F()Lc78/fh;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lc78/fh;->B()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    and-int/lit8 v5, v8, 0xe

    .line 44
    .line 45
    move-object v0, p0

    .line 46
    move-object v4, p3

    .line 47
    const/4 v2, 0x0

    .line 48
    const/4 v3, 0x0

    .line 49
    const/4 v6, 0x6

    .line 50
    invoke-static/range {v0 .. v6}, Lk58/d4;->C(Lk58/bb;ZLg35/h;Lp69/b;Lh9/m;II)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    if-eqz v3, :cond_6

    .line 61
    .line 62
    new-instance v10, Ld55/h1;

    .line 63
    .line 64
    move p3, p4

    .line 65
    const/4 p4, 0x0

    .line 66
    invoke-direct/range {v10 .. v15}, Ld55/h1;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkScheduledTasks;Lj6/w;IB)V

    .line 67
    .line 68
    .line 69
    :goto_0
    iput-object v10, v3, Lh9/ct;->F:Lp69/j;

    .line 70
    .line 71
    return-void

    .line 72
    :cond_0
    const-class v0, Ld98/b55;

    .line 73
    .line 74
    invoke-static {v0, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Ld98/b55;

    .line 79
    .line 80
    invoke-static {p0, p3, v5}, Li45/c;->B1(Lk58/bb;Lh9/m;I)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    invoke-static {p0, p3, v5}, Lk58/d4;->D(Lk58/bb;Lh9/m;I)Lk58/d9;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    sget-object v1, Ld55/lc;->CH:Ld55/lc;

    .line 89
    .line 90
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    invoke-static {p0, p3, v5}, Lj82/g;->BG(Lk58/bb;Lh9/m;I)Lp69/g;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    iget-object v0, p1, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTasks;->B:Lc75/h;

    .line 99
    .line 100
    shl-int/lit8 v1, v8, 0x3

    .line 101
    .line 102
    and-int/lit8 v1, v1, 0x70

    .line 103
    .line 104
    const/4 v2, 0x1

    .line 105
    const/4 v10, 0x0

    .line 106
    invoke-virtual {p0, v10, p3, v1, v2}, Lk58/bb;->C(Lp69/b;Lh9/m;II)Lk41/c;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    const/4 v2, 0x4

    .line 111
    invoke-static {v8, v2}, Lg51/r;->D(II)Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    invoke-virtual {p3, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    or-int/2addr v2, v9

    .line 120
    new-instance v9, Ld55/h2;

    .line 121
    .line 122
    invoke-direct {v9, p0, v3, v10}, Ld55/h2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 123
    .line 124
    .line 125
    invoke-static {p3, v2, v9}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    check-cast v3, Lp69/g;

    .line 130
    .line 131
    if-nez v6, :cond_1

    .line 132
    .line 133
    if-eqz v7, :cond_2

    .line 134
    .line 135
    :cond_1
    const/4 v3, 0x0

    .line 136
    :cond_2
    invoke-static {p0, v4, p3, v5}, Lj69/l;->B0(Lk58/bb;Lp69/g;Lh9/m;I)Lp69/g;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-static {p0, p3, v5}, Lj82/g;->BH(Lk58/bb;Lh9/m;I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    invoke-virtual {p3, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    if-nez v5, :cond_3

    .line 153
    .line 154
    sget-object v5, Lh9/l;->B:Lh9/bs;

    .line 155
    .line 156
    if-ne v2, v5, :cond_4

    .line 157
    .line 158
    :cond_3
    new-instance v2, Ld55/h9;

    .line 159
    .line 160
    invoke-direct {v2, v4, v10}, Ld55/h9;-><init>(Lp69/g;B)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p3, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_4
    check-cast v2, Lp69/j;

    .line 167
    .line 168
    sget-object v4, Lk41/c;->J:Lk41/c;

    .line 169
    .line 170
    shl-int/lit8 v4, v8, 0x6

    .line 171
    .line 172
    const v5, 0xe000

    .line 173
    .line 174
    .line 175
    and-int/2addr v4, v5

    .line 176
    const/high16 v10, 0x30000

    .line 177
    .line 178
    or-int/2addr v10, v4

    .line 179
    move-object v4, p2

    .line 180
    move-object v9, p3

    .line 181
    const/4 v5, 0x1

    .line 182
    const/4 v8, 0x0

    .line 183
    invoke-static/range {v0 .. v10}, Lf16/b49;->F(Lc75/h;Lk41/c;Lp69/j;Lp69/g;Lj6/w;ZLp69/g;Ljava/lang/String;Lc68/b1;Lh9/m;I)V

    .line 184
    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_5
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 188
    .line 189
    .line 190
    :goto_1
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    if-eqz v3, :cond_6

    .line 195
    .line 196
    new-instance v10, Ld55/h1;

    .line 197
    .line 198
    move p3, p4

    .line 199
    const/4 p4, 0x1

    .line 200
    invoke-direct/range {v10 .. v15}, Ld55/h1;-><init>(Lk58/bb;Lcom/anthropic/claude/app/shell/content/CoworkScheduledTasks;Lj6/w;IB)V

    .line 201
    .line 202
    .line 203
    goto/16 :goto_0

    .line 204
    .line 205
    :cond_6
    return-void
.end method

.method public static final H(Lk58/bb;Lj6/w;Lh9/m;I)V
    .locals 8

    check-cast p2, Lh9/bf;

    const v0, -0x5b8b41d3

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p2, p0, p3, p3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p2, p1, p3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    invoke-static {p2, v3}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_3

    const-class v0, Lg20/b;

    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg20/b;

    invoke-virtual {v4}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    invoke-virtual {v0}, Lc78/fh;->B()Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_4

    new-instance v0, Ld55/h4;

    invoke-direct {v0, p0, p1, p3, v2}, Ld55/h4;-><init>(Lk58/bb;Lj6/w;IB)V

    :goto_0
    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    const-class v0, Ld98/b55;

    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ld98/b55;

    const-class v0, Lf34/q8;

    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lf34/q8;

    and-int/lit8 v0, v3, 0xe

    invoke-static {p0, p2, v0}, Lk58/d4;->D(Lk58/bb;Lh9/m;I)Lk58/d9;

    move-result-object v0

    sget-object v1, Ld55/lc;->CH:Ld55/lc;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    const/4 v0, 0x4

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {p2, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld55/h5;

    invoke-direct {v1, p0, v6, v5, v2}, Ld55/h5;-><init>(Lk58/bb;Lf34/q8;Ld98/b55;B)V

    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/g;

    invoke-virtual {v4}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    sget-object v1, Lc78/fh;->CF:Lc78/fh;

    if-ne v0, v1, :cond_1

    if-eqz v7, :cond_2

    :cond_1
    const/4 v5, 0x0

    :cond_2
    and-int/lit8 v0, v3, 0x70

    invoke-static {v5, p1, v2, p2, v0}, Lf16/b49;->G(Lp69/g;Lj6/w;Lc68/b1;Lh9/m;I)V

    goto :goto_1

    :cond_3
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_4

    new-instance v0, Ld55/h4;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p3, v1}, Ld55/h4;-><init>(Lk58/bb;Lj6/w;IB)V

    goto :goto_0

    :cond_4
    return-void
.end method

.method public static final J(Lk58/bb;Ljava/lang/String;)V
    .locals 6

    new-instance v3, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskHistory;

    invoke-direct {v3, p1}, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskHistory;-><init>(Ljava/lang/String;)V

    new-instance v4, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;

    const-string v0, ""

    invoke-direct {v4, p1, v0}, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v5, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTaskHistory;

    invoke-direct {v5, p1}, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTaskHistory;-><init>(Ljava/lang/String;)V

    new-instance v1, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    invoke-direct {v1, p1, v0}, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x4

    new-array v0, v0, [Lcom/anthropic/claude/app/shell/content/CoworkPage;

    const/4 v2, 0x0

    aput-object v3, v0, v2

    const/4 v2, 0x1

    aput-object v4, v0, v2

    const/4 v2, 0x2

    aput-object v5, v0, v2

    const/4 v2, 0x3

    aput-object v1, v0, v2

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/router/model/Destination;

    iget-object v1, p0, Lk58/bb;->B:Ll04/b6;

    new-instance v2, Ll04/db;

    invoke-direct {v2, v0}, Ll04/db;-><init>(Lcom/anthropic/router/model/Destination;)V

    invoke-virtual {v1, v2}, Ll04/b6;->J(Ll04/ck;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static final K(Lg20/b;)Z
    .locals 4

    sget-object v0, Ld01/c;->K6:Ld01/c;

    sget-object v1, Ld01/c;->CK:Ld01/c;

    sget-object v2, Ld01/c;->K0:Ld01/c;

    filled-new-array {v2, v0, v1}, [Ld01/c;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld01/c;

    invoke-static {p0, v0}, Ld37/dl;->H(Lg20/b;Ld01/c;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public static final L(Lcom/anthropic/router/model/Destination;Ll04/d0;)Ll04/fd;
    .locals 3

    new-instance v0, Ll04/fd;

    sget-object v1, Ld55/hg;->B:Ld55/hg;

    invoke-static {p0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    const-string v1, "coworkRemote"

    const/16 v2, 0x78

    invoke-direct {v0, v1, p0, p1, v2}, Ll04/fd;-><init>(Ljava/lang/String;Ljava/util/List;Ll04/d0;I)V

    return-object v0
.end method

.method public static final M(Lk58/bb;Lh9/m;I)Lp69/g;
    .locals 7

    const-class v0, Ld37/d6;

    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld37/d6;

    const-class v0, Li88/h;

    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Li88/h;

    new-instance v0, Lf23/bl;

    const/16 v3, 0xc

    invoke-direct {v0, v3}, Lf23/bl;-><init>(I)V

    and-int/lit8 v4, p2, 0xe

    invoke-static {p0, v0, p1, v4}, Ld55/ff;->M(Lk58/bb;Lf23/bl;Lh9/m;I)Lp69/g;

    move-result-object v3

    invoke-static {p1}, Lk54/l;->D(Lh9/m;)Lk54/k;

    move-result-object v5

    xor-int/lit8 v0, v4, 0x6

    const/4 v6, 0x4

    if-le v0, v6, :cond_0

    move-object v0, p1

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p2, 0x6

    const/4 v4, 0x0

    if-ne v0, v6, :cond_2

    :cond_1
    const/4 v4, 0x1

    :cond_2
    check-cast p1, Lh9/bf;

    invoke-virtual {p1, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v4

    invoke-virtual {p1, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {p1, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {p1, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v4, v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v4, :cond_3

    sget-object v4, Lh9/l;->B:Lh9/bs;

    if-ne v0, v4, :cond_4

    :cond_3
    new-instance v0, Ld55/f1;

    move-object v4, p0

    const/4 v6, 0x2

    invoke-direct/range {v0 .. v6}, Ld55/f1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p1, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v0, Lp69/g;

    return-object v0
.end method

.method public static final N(Lk58/bb;Ld37/d6;Lh9/m;II)Lp69/g;
    .locals 10

    and-int/lit8 v0, p4, 0x2

    const/4 v6, 0x1

    if-eqz v0, :cond_0

    const/4 v6, 0x0

    :cond_0
    const-class v0, Lf86/r;

    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf86/r;

    const-class v0, Ld98/b55;

    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ld98/b55;

    invoke-static {p2}, Ld55/ds;->F(Lh9/m;)Ljava/util/List;

    move-result-object v4

    const-class v0, Ll04/c7;

    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ll04/c7;

    and-int/lit8 v0, p3, 0xe

    invoke-static {p2}, Lk58/bb;->J(Lh9/m;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v1, p2}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v8

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x4

    const/4 v5, 0x1

    if-le v0, v1, :cond_1

    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    and-int/lit8 v0, p3, 0x6

    if-eq v0, v1, :cond_2

    const/4 v5, 0x0

    :cond_2
    and-int/lit8 v0, p3, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v1, 0x1

    const/16 v9, 0x20

    if-le v0, v9, :cond_3

    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    and-int/lit8 v0, p3, 0x30

    if-eq v0, v9, :cond_4

    const/4 v1, 0x0

    :cond_4
    or-int/2addr v1, v5

    check-cast p2, Lh9/bf;

    invoke-virtual {p2, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {p2, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    invoke-virtual {p2, v1}, Lh9/bf;->J(I)Z

    move-result v1

    or-int/2addr v1, v0

    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v1, :cond_5

    sget-object v1, Lh9/l;->B:Lh9/bs;

    if-ne v0, v1, :cond_6

    :cond_5
    new-instance v0, Ld55/h8;

    move-object v1, p1

    move-object v5, p0

    invoke-direct/range {v0 .. v8}, Ld55/h8;-><init>(Ld37/d6;Lf86/r;Ld98/b55;Ljava/util/List;Lk58/bb;ZLl04/c7;Lh9/c6;)V

    invoke-virtual {p2, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v0, Lp69/g;

    return-object v0
.end method

.method public static final P(Lk58/bb;ZLh9/m;I)Lp69/j;
    .locals 6

    const-class v0, Ll04/c7;

    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ll04/c7;

    and-int/lit8 v0, p3, 0xe

    invoke-static {p2}, Lk58/bb;->J(Lh9/m;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v1, p2}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v5

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x4

    if-le v0, v1, :cond_0

    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p3, 0x6

    const/4 v3, 0x0

    if-ne v0, v1, :cond_2

    :cond_1
    const/4 v3, 0x1

    :cond_2
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    check-cast p2, Lh9/bf;

    invoke-virtual {p2, v0}, Lh9/bf;->J(I)Z

    move-result v0

    or-int/2addr v3, v0

    and-int/lit8 v0, p3, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-le v0, v2, :cond_3

    invoke-virtual {p2, p1}, Lh9/bf;->M(Z)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    and-int/lit8 v0, p3, 0x30

    if-eq v0, v2, :cond_4

    const/4 v1, 0x0

    :cond_4
    or-int/2addr v1, v3

    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_5

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_6

    :cond_5
    new-instance v3, Ld55/hb;

    invoke-direct {v3, p0, p1, v4, v5}, Ld55/hb;-><init>(Lk58/bb;ZLl04/c7;Lh9/c6;)V

    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v3, Lp69/j;

    return-object v3
.end method

.method public static final Q(Ll04/cp;Ll04/bf;Ljava/lang/String;Ljava/lang/String;ZLl04/c7;)Ljava/util/List;
    .locals 10

    .line 1
    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v9, 0x0

    .line 11
    if-eqz p4, :cond_9

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget p1, p1, Ll04/bf;->CF:I

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Ll04/cp;->W(I)Ll04/fq;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Ll04/fq;->H:Ljava/util/ArrayList;

    .line 25
    .line 26
    :cond_0
    if-eqz v1, :cond_1

    .line 27
    .line 28
    move-object v0, v1

    .line 29
    :cond_1
    new-instance p1, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    .line 30
    .line 31
    invoke-direct {p1, p2, p3}, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance p5, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;

    .line 35
    .line 36
    invoke-direct {p5, p2, p3}, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    :cond_2
    invoke-interface {p2}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    const/4 p0, 0x0

    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    invoke-interface {p2}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    move-object v1, p0

    .line 59
    check-cast v1, Ll04/bb;

    .line 60
    .line 61
    iget-object v1, v1, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 62
    .line 63
    invoke-static {v1, p1}, Ll04/b7;->BF(Lcom/anthropic/router/model/Destination;Lcom/anthropic/router/model/Destination;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    :cond_3
    check-cast p0, Ll04/bb;

    .line 70
    .line 71
    if-nez p0, :cond_6

    .line 72
    .line 73
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    :cond_4
    invoke-interface {p3}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    const/4 p0, 0x0

    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    invoke-interface {p3}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    move-object v0, p0

    .line 93
    check-cast v0, Ll04/bb;

    .line 94
    .line 95
    iget-object v0, v0, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 96
    .line 97
    invoke-static {v0, p5}, Ll04/b7;->BF(Lcom/anthropic/router/model/Destination;Lcom/anthropic/router/model/Destination;)Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_4

    .line 102
    .line 103
    :cond_5
    check-cast p0, Ll04/bb;

    .line 104
    .line 105
    :cond_6
    new-instance v0, Ll04/d6;

    .line 106
    .line 107
    if-eqz p0, :cond_7

    .line 108
    .line 109
    iget-object v1, p0, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 110
    .line 111
    if-nez v1, :cond_8

    .line 112
    .line 113
    :cond_7
    move-object v1, p1

    .line 114
    :cond_8
    const/16 p0, 0x3fe

    .line 115
    .line 116
    invoke-direct/range {v0 .. v10}, Ll04/d6;-><init>(Lcom/anthropic/router/model/Destination;Ljava/lang/String;Ll04/bf;ZLl04/d0;ZIZZI)V

    .line 117
    .line 118
    .line 119
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    return-object v0

    .line 124
    :cond_9
    new-instance v1, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;

    .line 125
    .line 126
    invoke-direct {v1, p2, p3}, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-static {p0, p1, p4, p5}, Lk58/dm;->J(Ll04/cp;Ll04/bf;ZLl04/c7;)Lk58/cm;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    const/4 p1, 0x0

    .line 134
    if-eqz p0, :cond_a

    .line 135
    .line 136
    invoke-virtual {p0}, Lk58/cm;->B38()Ll04/bb;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    :cond_a
    const/4 p0, 0x0

    .line 141
    if-eqz p1, :cond_b

    .line 142
    .line 143
    iget-object p0, p1, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    .line 144
    .line 145
    :cond_b
    if-eqz p0, :cond_c

    .line 146
    .line 147
    invoke-static {p0, v1}, Ll04/b7;->BF(Lcom/anthropic/router/model/Destination;Lcom/anthropic/router/model/Destination;)Z

    .line 148
    .line 149
    .line 150
    move-result p0

    .line 151
    if-eqz p0, :cond_c

    .line 152
    .line 153
    return-object v0

    .line 154
    :cond_c
    new-instance v0, Ll04/d6;

    .line 155
    .line 156
    const/16 p0, 0x3fe

    .line 157
    .line 158
    invoke-direct/range {v0 .. v10}, Ll04/d6;-><init>(Lcom/anthropic/router/model/Destination;Ljava/lang/String;Ll04/bf;ZLl04/d0;ZIZZI)V

    .line 159
    .line 160
    .line 161
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    return-object v0
.end method
