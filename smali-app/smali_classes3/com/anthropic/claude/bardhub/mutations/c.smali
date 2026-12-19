.class public final Lcom/anthropic/claude/bardhub/mutations/c;
.super Lg51/l;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CF:I

.field public CG:I

.field public CH:I

.field public CJ:I

.field public CK:I

.field public CL:Ljava/lang/Throwable;

.field public CM:B

.field public final synthetic CN:Lp70/b2;

.field public final synthetic CP:Lp70/b7;

.field public final synthetic JX:Ljava/lang/Long;

.field public final synthetic JZ:Lp80/g;

.field public final synthetic K0:Z

.field public final synthetic K1:Lp70/b7;

.field public final synthetic K2:Lcom/anthropic/claude/bardhub/mutations/d;

.field public final synthetic K3:Ld87/bc_;

.field public final synthetic K4:Lp70/b2;

.field public final synthetic K5:Lc61/ch6;

.field public final synthetic K6:J


# direct methods
.method public constructor <init>(Lp70/b2;Lp70/b7;Ljava/lang/Long;Lp80/g;ZLp70/b7;Lcom/anthropic/claude/bardhub/mutations/d;Ld87/bc_;Lp70/b2;Lc61/ch6;JLp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/bardhub/mutations/c;->CN:Lp70/b2;

    iput-object p2, p0, Lcom/anthropic/claude/bardhub/mutations/c;->CP:Lp70/b7;

    iput-object p3, p0, Lcom/anthropic/claude/bardhub/mutations/c;->JX:Ljava/lang/Long;

    iput-object p4, p0, Lcom/anthropic/claude/bardhub/mutations/c;->JZ:Lp80/g;

    iput-boolean p5, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K0:Z

    iput-object p6, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K1:Lp70/b7;

    iput-object p7, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K2:Lcom/anthropic/claude/bardhub/mutations/d;

    iput-object p8, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K3:Ld87/bc_;

    iput-object p9, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K4:Lp70/b2;

    iput-object p10, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K5:Lc61/ch6;

    iput-wide p11, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K6:J

    const/4 v0, 0x2

    invoke-direct {p0, v0, p13}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lp58/f;)Lp58/f;
    .locals 13

    new-instance v0, Lcom/anthropic/claude/bardhub/mutations/c;

    iget-object v10, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K5:Lc61/ch6;

    iget-wide v11, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K6:J

    iget-object v1, p0, Lcom/anthropic/claude/bardhub/mutations/c;->CN:Lp70/b2;

    iget-object v2, p0, Lcom/anthropic/claude/bardhub/mutations/c;->CP:Lp70/b7;

    iget-object v3, p0, Lcom/anthropic/claude/bardhub/mutations/c;->JX:Ljava/lang/Long;

    iget-object v4, p0, Lcom/anthropic/claude/bardhub/mutations/c;->JZ:Lp80/g;

    iget-boolean v5, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K0:Z

    iget-object v6, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K1:Lp70/b7;

    iget-object v7, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K2:Lcom/anthropic/claude/bardhub/mutations/d;

    iget-object v8, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K3:Ld87/bc_;

    iget-object v9, p0, Lcom/anthropic/claude/bardhub/mutations/c;->K4:Lp70/b2;

    move-object p0, p2

    invoke-direct/range {v0 .. v13}, Lcom/anthropic/claude/bardhub/mutations/c;-><init>(Lp70/b2;Lp70/b7;Ljava/lang/Long;Lp80/g;ZLp70/b7;Lcom/anthropic/claude/bardhub/mutations/d;Ld87/bc_;Lp70/b2;Lc61/ch6;JLp58/f;)V

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    move-object/from16 v8, p0

    iget-object v9, v8, Lcom/anthropic/claude/bardhub/mutations/c;->K2:Lcom/anthropic/claude/bardhub/mutations/d;

    iget-object v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->V:Lp92/k;

    move-object/from16 v22, v0

    iget-object v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->K:Lf62/c5;

    move-object/from16 v23, v0

    iget-object v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->L:Lf62/cb;

    move-object/from16 v24, v0

    iget-byte v3, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CM:B

    iget-object v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->K4:Lp70/b2;

    move-object/from16 v25, v0

    iget-object v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CN:Lp70/b2;

    move-object/from16 v26, v0

    iget-object v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->JX:Ljava/lang/Long;

    move-object/from16 v21, v0

    iget-object v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->K1:Lp70/b7;

    move-object/from16 v18, v0

    iget-boolean v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->K0:Z

    move/from16 v19, v0

    iget-object v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->K3:Ld87/bc_;

    move-object/from16 v17, v0

    iget-object v15, v8, Lcom/anthropic/claude/bardhub/mutations/c;->K5:Lc61/ch6;

    iget-object v6, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CP:Lp70/b7;

    sget-object v16, Lp59/b;->CF:Lp59/b;

    if-eqz v3, :cond_5

    const/4 v0, 0x1

    if-eq v3, v0, :cond_4

    const/4 v0, 0x2

    if-eq v3, v0, :cond_3

    const/4 v0, 0x3

    if-eq v3, v0, :cond_2

    const/4 v0, 0x4

    if-eq v3, v0, :cond_1

    iget v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    const/4 v0, 0x5

    if-eq v3, v0, :cond_0

    iget v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iget v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iget v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_e

    :cond_0
    iget v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iget v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iget v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_d

    :cond_1
    iget v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    iget v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iget v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iget v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_c

    :cond_2
    iget v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    iget v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iget v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iget v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    iget-object v13, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CL:Ljava/lang/Throwable;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_a

    :cond_3
    iget v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    iget v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iget v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iget v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    iget-object v13, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CL:Ljava/lang/Throwable;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_9

    :cond_4
    iget v7, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CK:I

    iget v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    iget v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iget v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iget v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    :try_start_0
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_2

    :catchall_0
    move-exception v13

    goto/16 :goto_3

    :cond_5
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    const/4 v10, 0x1

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    :goto_0
    move-object/from16 v0, v26

    iget-boolean v0, v0, Lp70/b2;->CF:Z

    if-nez v0, :cond_28

    iget-object v0, v6, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_28

    if-eqz v21, :cond_6

    iget-object v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->JZ:Lp80/g;

    invoke-interface {v0}, Lp80/t;->B()J

    move-result-wide v0

    invoke-static {v0, v1}, Lp80/j;->P(J)J

    move-result-wide v0

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    cmp-long v0, v0, v2

    if-gez v0, :cond_28

    :cond_6
    if-eqz v19, :cond_7

    move-object/from16 v2, v18

    iget-object v0, v2, Lp70/b7;->CF:Ljava/lang/Object;

    if-eqz v0, :cond_7

    invoke-virtual/range {v24 .. v24}, Lf62/cb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, v2, Lp70/b7;->CF:Ljava/lang/Object;

    iput-object v0, v6, Lp70/b7;->CF:Ljava/lang/Object;

    goto/16 :goto_11

    :cond_7
    iget-object v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->S:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld87/b6;

    const/4 v7, 0x0

    if-eqz v0, :cond_8

    iget v7, v0, Ld87/b6;->JX:I

    :cond_8
    move-object/from16 v4, v17

    :try_start_1
    iget-boolean v0, v4, Ld87/bc_;->C:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    const/4 v1, 0x0

    if-eqz v0, :cond_9

    move-object/from16 v0, v25

    :try_start_2
    iget-boolean v0, v0, Lp70/b2;->CF:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-nez v0, :cond_9

    const/4 v1, 0x1

    goto :goto_1

    :catchall_1
    move-exception v13

    goto :goto_3

    :cond_9
    :goto_1
    :try_start_3
    iput-boolean v1, v4, Ld87/bc_;->G:Z

    invoke-virtual {v9}, Lcom/anthropic/claude/bardhub/mutations/d;->Q()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    const/4 v1, 0x0

    :try_start_4
    iput-object v1, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CL:Ljava/lang/Throwable;

    iput v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    iput v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iput v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iput v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    iput v7, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CK:I

    const/4 v0, 0x1

    iput-byte v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CM:B

    new-instance v0, Ld87/bd;

    invoke-direct {v0, v9, v8, v1}, Ld87/bd;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;Lp58/f;B)V

    invoke-virtual {v9, v15, v7, v0}, Lcom/anthropic/claude/bardhub/mutations/d;->C(Lc61/ch6;ILd87/bd;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v16

    if-eq v0, v1, :cond_23

    :goto_2
    move-object/from16 v0, v26

    const/4 v1, 0x1

    iput-boolean v1, v0, Lp70/b2;->CF:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v13

    goto :goto_3

    :catchall_3
    move-exception v13

    :goto_3
    move-object/from16 v4, v17

    const/4 v0, 0x0

    iput-boolean v0, v4, Ld87/bc_;->G:Z

    invoke-interface/range {p0 .. p0}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->BB(Lp58/k;)Z

    move-result v0

    move-object/from16 v2, v18

    if-nez v0, :cond_b

    instance-of v0, v13, Ljava/util/concurrent/CancellationException;

    if-nez v0, :cond_a

    iput-object v13, v2, Lp70/b7;->CF:Ljava/lang/Object;

    goto/16 :goto_11

    :cond_a
    throw v13

    :cond_b
    instance-of v0, v13, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$HungAttemptCancelled;

    move-object/from16 v1, v23

    if-eqz v0, :cond_f

    iget-object v0, v15, Lc61/ch6;->K9:Lc61/bc_;

    if-nez v0, :cond_d

    invoke-virtual {v1, v15}, Lf62/c5;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_d

    iget-boolean v0, v4, Ld87/bc_;->H:Z

    if-nez v0, :cond_d

    if-eqz v19, :cond_c

    invoke-virtual/range {v24 .. v24}, Lf62/cb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_d

    :cond_c
    :try_start_5
    iget-object v3, v9, Lcom/anthropic/claude/bardhub/mutations/d;->G:Lf62/cd;

    move-object v0, v13

    check-cast v0, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$HungAttemptCancelled;

    iget-object v4, v0, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$HungAttemptCancelled;->CF:Ld87/b5;

    check-cast v13, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$HungAttemptCancelled;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    :try_start_6
    iget-wide v0, v13, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$HungAttemptCancelled;->CG:J

    new-instance v2, Ljava/lang/Long;

    invoke-direct {v2, v0, v1}, Ljava/lang/Long;-><init>(J)V

    invoke-virtual {v3, v15, v4, v2}, Lf62/cd;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    goto/16 :goto_0

    :catchall_4
    move-exception v0

    goto :goto_4

    :catchall_5
    move-exception v0

    :goto_4
    iput-object v0, v6, Lp70/b7;->CF:Ljava/lang/Object;

    goto/16 :goto_0

    :cond_d
    new-instance v3, Ljava/lang/IllegalStateException;

    invoke-virtual {v13}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iget-boolean v0, v4, Ld87/bc_;->H:Z

    if-eqz v0, :cond_e

    new-instance v0, Lcom/anthropic/claude/bardhub/BardError$Retryable;

    invoke-direct {v0, v3}, Lcom/anthropic/claude/bardhub/BardError$Retryable;-><init>(Ljava/lang/Throwable;)V

    goto :goto_5

    :cond_e
    new-instance v0, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    invoke-direct {v0, v3}, Lcom/anthropic/claude/bardhub/BardError$Terminal;-><init>(Ljava/lang/Throwable;)V

    :goto_5
    iput-object v0, v6, Lp70/b7;->CF:Ljava/lang/Object;

    goto/16 :goto_0

    :cond_f
    iput-object v13, v2, Lp70/b7;->CF:Ljava/lang/Object;

    add-int/lit8 v12, v12, 0x1

    invoke-static {v13}, Lcom/anthropic/claude/bardhub/mutations/d;->B(Ljava/lang/Throwable;)Z

    move-result v20

    xor-int/lit8 v0, v20, 0x1

    move-object/from16 v2, v25

    iput-boolean v0, v2, Lp70/b2;->CF:Z

    if-eqz v20, :cond_10

    add-int/lit8 v11, v11, 0x1

    goto :goto_6

    :cond_10
    const/4 v11, 0x0

    :goto_6
    iget-object v4, v9, Lcom/anthropic/claude/bardhub/mutations/d;->B:Ld87/b;

    iget-object v5, v4, Ld87/b;->D:Ljava/lang/Integer;

    if-eqz v19, :cond_11

    iget-object v3, v4, Ld87/b;->K:Ljava/lang/Integer;

    goto :goto_7

    :cond_11
    iget-object v3, v4, Ld87/b;->J:Ljava/lang/Integer;

    :goto_7
    if-eqz v3, :cond_12

    if-nez v21, :cond_13

    :cond_12
    const/4 v3, 0x0

    :cond_13
    iget-boolean v0, v4, Ld87/b;->L:Z

    const/4 v4, 0x0

    if-eqz v0, :cond_15

    iget-object v0, v15, Lc61/ch6;->KC:Lc61/br;

    if-nez v0, :cond_14

    iget-object v0, v15, Lc61/ch6;->KD:Lc61/c54;

    if-nez v0, :cond_14

    iget-object v0, v15, Lc61/ch6;->KH:Lc61/dh;

    if-eqz v0, :cond_15

    :cond_14
    const/4 v4, 0x1

    :cond_15
    instance-of v0, v13, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    if-nez v0, :cond_26

    iget-object v0, v15, Lc61/ch6;->K9:Lc61/bc_;

    if-nez v0, :cond_26

    invoke-virtual {v1, v15}, Lf62/c5;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_26

    move-object/from16 v0, v17

    iget-boolean v0, v0, Ld87/bc_;->H:Z

    if-nez v0, :cond_26

    if-eqz v5, :cond_16

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ge v10, v0, :cond_26

    :cond_16
    if-eqz v3, :cond_17

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ge v11, v0, :cond_26

    :cond_17
    if-eqz v4, :cond_18

    iget v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->T:I

    if-gtz v0, :cond_26

    :cond_18
    :try_start_7
    iget-object v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->F:Lf62/cd;

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v12}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {v0, v15, v1, v13}, Lf62/cd;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    goto :goto_8

    :catchall_6
    move-exception v0

    iput-object v0, v6, Lp70/b7;->CF:Ljava/lang/Object;

    :goto_8
    iget-object v0, v6, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_27

    iget-wide v2, v8, Lcom/anthropic/claude/bardhub/mutations/c;->K6:J

    move v1, v10

    const/4 v5, 0x2

    if-eqz v4, :cond_1e

    invoke-virtual/range {v22 .. v22}, Lp92/k;->L()Ljava/lang/Object;

    iget-object v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->B:Ld87/b;

    if-eqz v20, :cond_1b

    invoke-static {v13}, Lcom/anthropic/claude/bardhub/mutations/d;->L(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_19

    invoke-static {v2}, Ld72/p1;->BT(Lcom/anthropic/claude/networking/rpc/contract/ConnectException;)Ljava/lang/Long;

    move-result-object v3

    :cond_19
    const-wide/16 v4, 0x0

    if-eqz v3, :cond_1a

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    :cond_1a
    iget-wide v2, v8, Lcom/anthropic/claude/bardhub/mutations/c;->K6:J

    invoke-virtual/range {v0 .. v5}, Ld87/b;->B38(IJJ)J

    move-result-wide v4

    new-instance v3, Ld87/bh;

    const/4 v0, 0x1

    invoke-direct {v3, v9, v0}, Ld87/bh;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;B)V

    iput-object v13, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CL:Ljava/lang/Throwable;

    iput v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    iput v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iput v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iput v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    iput v7, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CK:I

    const/4 v0, 0x2

    iput-byte v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CM:B

    invoke-static {v4, v5, v3, v8}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    move-object/from16 v0, p1

    move-object/from16 v1, v16

    if-eq v0, v1, :cond_23

    :goto_9
    const/4 v0, 0x0

    if-eqz p1, :cond_1c

    const/4 v0, 0x1

    goto :goto_b

    :cond_1b
    const/4 v1, 0x4

    invoke-static {v0, v10, v2, v3, v1}, Ld87/b;->B39(Ld87/b;IJI)J

    move-result-wide v3

    iput-object v13, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CL:Ljava/lang/Throwable;

    iput v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    iput v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iput v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iput v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    iput v7, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CK:I

    const/4 v0, 0x3

    iput-byte v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CM:B

    new-instance v0, Ld87/bd;

    invoke-direct {v0, v9, v8, v5}, Ld87/bd;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;Lp58/f;B)V

    invoke-virtual {v9, v3, v4, v7, v0}, Lcom/anthropic/claude/bardhub/mutations/d;->F(JILd87/bd;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v16

    if-eq v0, v1, :cond_23

    :goto_a
    const/4 v0, 0x0

    :cond_1c
    :goto_b
    if-nez v0, :cond_1d

    iget v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->T:I

    if-gtz v0, :cond_1d

    add-int/lit8 v0, v10, 0x1

    invoke-static {v10}, Lm90/l2;->B(I)Ljava/lang/Integer;

    goto/16 :goto_10

    :cond_1d
    iput-object v13, v6, Lp70/b7;->CF:Ljava/lang/Object;

    move v0, v10

    goto/16 :goto_10

    :cond_1e
    iget-object v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->B:Ld87/b;

    if-eqz v20, :cond_22

    invoke-static {v13}, Lcom/anthropic/claude/bardhub/mutations/d;->L(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1f

    invoke-static {v2}, Ld72/p1;->BT(Lcom/anthropic/claude/networking/rpc/contract/ConnectException;)Ljava/lang/Long;

    move-result-object v3

    :cond_1f
    const-wide/16 v4, 0x0

    if-eqz v3, :cond_20

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    :cond_20
    iget-wide v2, v8, Lcom/anthropic/claude/bardhub/mutations/c;->K6:J

    invoke-virtual/range {v0 .. v5}, Ld87/b;->B38(IJJ)J

    move-result-wide v3

    move-object/from16 v2, v16

    const/4 v1, 0x0

    if-eqz v19, :cond_21

    new-instance v5, Ld87/bh;

    invoke-direct {v5, v9, v1}, Ld87/bh;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;B)V

    iput-object v1, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CL:Ljava/lang/Throwable;

    iput v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    iput v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iput v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iput v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    iput v7, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CK:I

    const/4 v0, 0x4

    iput-byte v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CM:B

    invoke-static {v3, v4, v5, v8}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    move-object/from16 v0, p1

    if-eq v0, v2, :cond_23

    :goto_c
    check-cast p1, Lp51/b2;

    goto :goto_d

    :cond_21
    iput-object v1, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CL:Ljava/lang/Throwable;

    iput v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    iput v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iput v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iput v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    iput v7, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CK:I

    const/4 v0, 0x5

    iput-byte v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CM:B

    invoke-static {v3, v4, v8}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v2, :cond_23

    :goto_d
    add-int/lit8 v0, v10, 0x1

    invoke-static {v10}, Lm90/l2;->B(I)Ljava/lang/Integer;

    goto :goto_10

    :cond_22
    const/4 v1, 0x4

    invoke-static {v0, v10, v2, v3, v1}, Ld87/b;->B39(Ld87/b;IJI)J

    move-result-wide v3

    invoke-virtual/range {v22 .. v22}, Lp92/k;->L()Ljava/lang/Object;

    iget v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->T:I

    if-lt v14, v0, :cond_24

    const/4 v0, 0x0

    iput-object v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CL:Ljava/lang/Throwable;

    iput v10, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CF:I

    iput v12, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CG:I

    iput v11, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CH:I

    iput v14, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CJ:I

    iput v7, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CK:I

    const/4 v0, 0x6

    iput-byte v0, v8, Lcom/anthropic/claude/bardhub/mutations/c;->CM:B

    new-instance v0, Ld87/bd;

    invoke-direct {v0, v9, v8, v5}, Ld87/bd;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;Lp58/f;B)V

    invoke-virtual {v9, v3, v4, v7, v0}, Lcom/anthropic/claude/bardhub/mutations/d;->F(JILd87/bd;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v16

    if-ne v0, v1, :cond_24

    :cond_23
    return-object v16

    :cond_24
    :goto_e
    iget v0, v9, Lcom/anthropic/claude/bardhub/mutations/d;->T:I

    if-ge v14, v0, :cond_25

    add-int/lit8 v0, v14, 0x1

    goto :goto_f

    :cond_25
    add-int/lit8 v0, v10, 0x1

    move v1, v0

    move v0, v14

    move v14, v10

    move v10, v1

    :goto_f
    invoke-static {v14}, Lm90/l2;->B(I)Ljava/lang/Integer;

    move v14, v0

    move v0, v10

    :goto_10
    move v10, v0

    goto/16 :goto_0

    :cond_26
    iput-object v13, v6, Lp70/b7;->CF:Ljava/lang/Object;

    :cond_27
    move v0, v10

    goto :goto_10

    :cond_28
    :goto_11
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
