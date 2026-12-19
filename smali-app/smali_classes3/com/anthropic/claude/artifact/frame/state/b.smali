.class public final Lcom/anthropic/claude/artifact/frame/state/b;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Lq41/bf;

.field public CK:Lp70/b6;

.field public CL:Ljava/lang/Object;

.field public CM:Ld69/bb;

.field public CN:Lq41/t;

.field public CP:Lp92/b;

.field public JX:J

.field public JZ:B

.field public final synthetic K0:Lcom/anthropic/claude/artifact/frame/state/c;

.field public final synthetic K1:Lp70/b7;

.field public final synthetic K2:Ld69/bb;

.field public final synthetic K3:Lp70/b2;

.field public final synthetic K4:Lp70/b7;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/artifact/frame/state/c;Lp70/b7;Ld69/bb;Lp70/b2;Lp70/b7;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/state/b;->K0:Lcom/anthropic/claude/artifact/frame/state/c;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/frame/state/b;->K1:Lp70/b7;

    iput-object p3, p0, Lcom/anthropic/claude/artifact/frame/state/b;->K2:Ld69/bb;

    iput-object p4, p0, Lcom/anthropic/claude/artifact/frame/state/b;->K3:Lp70/b2;

    iput-object p5, p0, Lcom/anthropic/claude/artifact/frame/state/b;->K4:Lp70/b7;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v8, p0

    iget-object v11, v8, Lcom/anthropic/claude/artifact/frame/state/b;->K0:Lcom/anthropic/claude/artifact/frame/state/c;

    iget-object v0, v11, Lcom/anthropic/claude/artifact/frame/state/c;->K:Lg33/n;

    move-object/from16 v17, v0

    iget-object v0, v8, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v0, Lp90/b8;

    iget-byte v3, v8, Lcom/anthropic/claude/artifact/frame/state/b;->JZ:B

    sget-object v18, Lp51/b2;->B:Lp51/b2;

    const-string v19, "This account\'s sign-out has begun"

    iget-object v9, v8, Lcom/anthropic/claude/artifact/frame/state/b;->K2:Ld69/bb;

    sget-object v22, Lp59/b;->CF:Lp59/b;

    const/4 v6, 0x0

    if-eqz v3, :cond_2

    iget-wide v13, v8, Lcom/anthropic/claude/artifact/frame/state/b;->JX:J

    const/4 v0, 0x1

    if-eq v3, v0, :cond_1

    const/4 v0, 0x2

    if-eq v3, v0, :cond_0

    iget-object v3, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CL:Ljava/lang/Object;

    check-cast v3, Lp70/b7;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    check-cast p1, Lg25/v;

    const/4 v4, 0x0

    if-eqz p1, :cond_13

    move-object/from16 v0, p1

    iget-object v4, v0, Lg25/v;->B:Ljava/lang/String;

    goto/16 :goto_a

    :cond_0
    iget-object v10, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CJ:Lq41/bf;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_1
    iget-object v15, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CP:Lp92/b;

    iget-object v0, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CN:Lq41/t;

    iget-object v7, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CM:Ld69/bb;

    iget-object v1, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CL:Ljava/lang/Object;

    move-object/from16 v16, v1

    check-cast v16, Ljava/io/Closeable;

    iget-object v12, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CK:Lp70/b6;

    iget-object v10, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CJ:Lq41/bf;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_2

    :catchall_0
    move-exception v3

    goto/16 :goto_5

    :cond_2
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-interface/range {v17 .. v17}, Lg33/n;->D()Z

    move-result v0

    if-nez v0, :cond_19

    iget-object v0, v11, Lcom/anthropic/claude/artifact/frame/state/c;->G:Ld54/vc;

    const-string v1, "save"

    const-string v2, ".part"

    const-string v3, "artifact_saves"

    invoke-virtual {v0, v3, v1, v2}, Ld54/vc;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lq41/bf;

    iget-object v0, v8, Lcom/anthropic/claude/artifact/frame/state/b;->K1:Lp70/b7;

    iput-object v10, v0, Lp70/b7;->CF:Ljava/lang/Object;

    iget-object v0, v11, Lcom/anthropic/claude/artifact/frame/state/c;->J:Ld71/j1;

    invoke-virtual {v0}, Ld71/j1;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v13

    const-wide/32 v0, 0x5265c00

    sub-long/2addr v13, v0

    invoke-virtual {v10}, Lq41/bf;->J()Lq41/bf;

    move-result-object v0

    if-eqz v0, :cond_5

    sget-object v1, Ld69/bf;->B:Lq41/b7;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v6}, Lq41/b7;->C3(Lq41/bf;Z)Ljava/util/ArrayList;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v12

    const/4 v3, 0x0

    :catchall_1
    :cond_3
    :goto_0
    if-ge v3, v12, :cond_5

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v3, v3, 0x1

    check-cast v5, Lq41/bf;

    sget-object v7, Ld69/bf;->B:Lq41/b7;

    invoke-virtual {v7, v5}, Lq41/w;->BM(Lq41/bf;)Lq41/v;

    move-result-object v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_4

    iget-object v0, v0, Lq41/v;->H:Ljava/lang/Long;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    :cond_4
    cmp-long v0, v1, v13

    if-gez v0, :cond_3

    :try_start_1
    invoke-virtual {v7, v5, v6}, Lq41/w;->B4(Lq41/bf;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :cond_5
    new-instance v12, Lp70/b6;

    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ld69/bf;->B:Lq41/b7;

    invoke-virtual {v0, v10, v6, v6}, Lq41/w;->BT(Lq41/bf;ZZ)Lq41/t;

    move-result-object v16

    :try_start_2
    iget-object v0, v9, Ld69/bb;->L:Lp92/k;

    new-instance v15, Lp92/b;

    invoke-direct {v15, v0}, Lp92/b;-><init>(Lp92/k;)V

    move-object/from16 v0, v16

    move-object v7, v9

    :goto_1
    iput-object v6, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v10, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CJ:Lq41/bf;

    iput-object v12, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CK:Lp70/b6;

    move-object/from16 v1, v16

    iput-object v1, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CL:Ljava/lang/Object;

    iput-object v7, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CM:Ld69/bb;

    iput-object v0, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CN:Lq41/t;

    iput-object v15, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CP:Lp92/b;

    iput-wide v13, v8, Lcom/anthropic/claude/artifact/frame/state/b;->JX:J

    const/4 v1, 0x1

    iput-byte v1, v8, Lcom/anthropic/claude/artifact/frame/state/b;->JZ:B

    invoke-virtual {v15, v8}, Lp92/b;->B(Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    move-object/from16 v1, p1

    move-object/from16 v2, v22

    if-eq v1, v2, :cond_12

    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-virtual {v15}, Lp92/b;->D()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iget-object v1, v7, Ld69/bb;->M:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    int-to-long v4, v2

    neg-long v4, v4

    :try_start_3
    invoke-virtual {v1, v4, v5}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    sget-object v1, Ld69/bf;->B:Lq41/b7;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    invoke-static {v3, v6}, Lg18/d;->B(Ljava/lang/String;Z)[B

    move-result-object v4
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_3

    :catch_0
    const/4 v4, 0x0

    :goto_3
    if-eqz v4, :cond_7

    :try_start_5
    iget-wide v1, v12, Lp70/b6;->CF:J

    move-wide/from16 v20, v1

    array-length v3, v4

    int-to-long v1, v3

    add-long v20, v20, v1

    move-wide/from16 v1, v20

    iput-wide v1, v12, Lp70/b6;->CF:J

    iget-wide v1, v7, Ld69/bb;->H:J

    cmp-long v1, v20, v1

    if-gtz v1, :cond_6

    array-length v1, v4

    int-to-long v1, v1

    sub-long v1, v20, v1

    array-length v5, v4

    const/4 v3, 0x0

    invoke-virtual/range {v0 .. v5}, Lq41/t;->BG(JI[BI)V

    goto :goto_1

    :catchall_2
    move-exception v3

    goto :goto_5

    :cond_6
    new-instance v0, Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException;

    const-string v1, "the page sent more bytes than it declared"

    invoke-direct {v0, v1}, Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    new-instance v0, Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException;

    const-string v1, "a chunk was not base64"

    invoke-direct {v0, v1}, Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :cond_8
    if-eqz v16, :cond_9

    :try_start_6
    invoke-interface/range {v16 .. v16}, Ljava/io/Closeable;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_4

    :catchall_3
    move-exception v3

    goto :goto_6

    :cond_9
    :goto_4
    const/4 v3, 0x0

    goto :goto_6

    :goto_5
    if-eqz v16, :cond_a

    :try_start_7
    invoke-interface/range {v16 .. v16}, Ljava/io/Closeable;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    goto :goto_6

    :catchall_4
    move-exception v0

    invoke-static {v3, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_a
    :goto_6
    if-nez v3, :cond_18

    iget-wide v0, v12, Lp70/b6;->CF:J

    iget-wide v2, v9, Ld69/bb;->H:J

    cmp-long v0, v0, v2

    if-nez v0, :cond_17

    iget-object v3, v9, Ld69/bb;->S:Lp90/bf;

    if-eqz v3, :cond_b

    iput-object v6, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v10, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CJ:Lq41/bf;

    iput-object v6, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CK:Lp70/b6;

    iput-object v6, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CL:Ljava/lang/Object;

    iput-object v6, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CM:Ld69/bb;

    iput-object v6, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CN:Lq41/t;

    iput-object v6, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CP:Lp92/b;

    iput-wide v13, v8, Lcom/anthropic/claude/artifact/frame/state/b;->JX:J

    const/4 v0, 0x2

    iput-byte v0, v8, Lcom/anthropic/claude/artifact/frame/state/b;->JZ:B

    invoke-virtual {v3, v8}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    move-object/from16 v0, p1

    move-object/from16 v1, v22

    if-eq v0, v1, :cond_12

    :goto_7
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_c

    :cond_b
    const/4 v1, 0x0

    :cond_c
    if-eqz v1, :cond_16

    invoke-interface/range {v17 .. v17}, Lg33/n;->D()Z

    move-result v0

    if-nez v0, :cond_15

    iget-object v0, v9, Ld69/bb;->N:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v6, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_d

    return-object v18

    :cond_d
    iget-object v0, v8, Lcom/anthropic/claude/artifact/frame/state/b;->K3:Lp70/b2;

    iput-boolean v1, v0, Lp70/b2;->CF:Z

    iget-object v0, v9, Ld69/bb;->B:Ld69/b9;

    iget-object v3, v8, Lcom/anthropic/claude/artifact/frame/state/b;->K4:Lp70/b7;

    if-eqz v0, :cond_10

    iget-object v8, v0, Ld69/b9;->C:Lp90/b0;

    sget-object v0, Ld69/bf;->B:Lq41/b7;

    invoke-virtual {v0, v10}, Lq41/w;->BX(Lq41/bf;)Lq41/bq;

    move-result-object v5

    new-instance v4, Lq41/l;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    :try_start_8
    invoke-virtual {v4, v5}, Lq41/l;->FD(Lq41/bq;)J

    iget-wide v0, v4, Lq41/l;->CG:J

    invoke-virtual {v4, v0, v1}, Lq41/l;->CW(J)[B

    move-result-object v7
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    :try_start_9
    check-cast v5, Lq41/b5;

    invoke-virtual {v5}, Lq41/b5;->close()V

    invoke-virtual {v4}, Lq41/l;->F()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    goto :goto_9

    :catchall_5
    move-exception v6

    goto :goto_9

    :catchall_6
    move-exception v6

    :try_start_a
    check-cast v5, Lq41/b5;

    invoke-virtual {v5}, Lq41/b5;->close()V

    invoke-virtual {v4}, Lq41/l;->F()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    goto :goto_8

    :catchall_7
    move-exception v0

    invoke-static {v6, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_8
    const/4 v7, 0x0

    :goto_9
    if-nez v6, :cond_f

    invoke-virtual {v8, v7}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    sget-object v0, Ld69/dl;->CH:Ld69/dl;

    goto :goto_b

    :cond_e
    const/4 v0, 0x0

    goto :goto_b

    :cond_f
    throw v6

    :cond_10
    iget-object v5, v11, Lcom/anthropic/claude/artifact/frame/state/c;->H:Lio/sentry/internal/debugmeta/d;

    iget-object v4, v9, Ld69/bb;->D:Ljava/lang/String;

    iput-object v6, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v6, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CJ:Lq41/bf;

    iput-object v6, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CK:Lp70/b6;

    iput-object v3, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CL:Ljava/lang/Object;

    iput-object v6, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CM:Ld69/bb;

    iput-object v6, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CN:Lq41/t;

    iput-object v6, v8, Lcom/anthropic/claude/artifact/frame/state/b;->CP:Lp92/b;

    iput-wide v13, v8, Lcom/anthropic/claude/artifact/frame/state/b;->JX:J

    const/4 v0, 0x3

    iput-byte v0, v8, Lcom/anthropic/claude/artifact/frame/state/b;->JZ:B

    :try_start_b
    iget-object v7, v5, Lio/sentry/internal/debugmeta/d;->CF:Ljava/lang/Object;

    check-cast v7, Lh34/jd;

    invoke-static {v4, v1}, Lg25/b3;->L(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_11

    const-string v4, "download"

    :cond_11
    iget-object v0, v5, Lio/sentry/internal/debugmeta/d;->CG:Ljava/lang/Object;

    check-cast v0, Lg33/n;

    new-instance v1, Ld68/r;

    invoke-direct {v1, v0, v6}, Ld68/r;-><init>(Lg33/n;B)V

    invoke-interface {v7, v10, v4, v1}, Lh34/jd;->B(Lq41/bf;Ljava/lang/String;Lp69/b;)Ljava/lang/String;

    move-result-object v4
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_b .. :try_end_b} :catch_1

    move-object/from16 v0, v22

    if-ne v4, v0, :cond_13

    :cond_12
    return-object v22

    :cond_13
    :goto_a
    const/4 v0, 0x0

    if-eqz v4, :cond_14

    new-instance v0, Ld69/dm;

    iget-object v1, v9, Ld69/bb;->D:Ljava/lang/String;

    invoke-direct {v0, v1, v4}, Ld69/dm;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :cond_14
    :goto_b
    iput-object v0, v3, Lp70/b7;->CF:Ljava/lang/Object;

    return-object v18

    :catch_1
    move-exception v0

    goto :goto_c

    :catch_2
    move-exception v0

    goto :goto_d

    :goto_c
    new-instance v1, Ljava/io/IOException;

    const-string v2, "saving the file to Downloads failed unexpectedly"

    invoke-direct {v1, v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :goto_d
    throw v0

    :cond_15
    invoke-static/range {v19 .. v19}, Lm00/d;->J(Ljava/lang/String;)V

    return-object v6

    :cond_16
    new-instance v0, Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$NotAllowedException;

    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    throw v0

    :cond_17
    new-instance v0, Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException;

    const-string v1, "the page sent fewer bytes than it declared"

    invoke-direct {v0, v1}, Lcom/anthropic/claude/artifact/frame/state/ArtifactFileSaver$SaveRejectedException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_18
    throw v3

    :cond_19
    invoke-static/range {v19 .. v19}, Lm00/d;->J(Ljava/lang/String;)V

    return-object v6
.end method
