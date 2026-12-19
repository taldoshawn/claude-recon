.class public final Lcom/anthropic/claude/conversation/bardhub/connection/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Lp90/b8;

.field public volatile B0:Ljava/lang/String;

.field public B1:Z

.field public B2:Z

.field public final C:Lg04/b2;

.field public final D:Ld85/d;

.field public final F:Ljava/lang/String;

.field public final G:Lc61/g1;

.field public final H:Ld87/b;

.field public final J:Z

.field public final K:J

.field public final L:Le92/bb;

.field public final M:Ld37/s;

.field public final N:Ld98/nv;

.field public final P:Z

.field public final Q:Lf67/r;

.field public final R:Lf62/cb;

.field public S:Lp90/cx;

.field public final T:Ljava/util/concurrent/atomic/AtomicReference;

.field public volatile V:Ljava/util/concurrent/atomic/AtomicReference;

.field public final W:Lp92/k;

.field public final X:Lp92/k;

.field public Z:Z


# direct methods
.method public constructor <init>(Lp96/f;Lg04/b2;Ld85/d;Ljava/lang/String;Lc61/g1;Ld87/b;ZJLe92/bb;Ld37/s;Ld98/nv;ZLf67/r;Lf62/cb;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B:Lp90/b8;

    iput-object p2, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->C:Lg04/b2;

    iput-object p3, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->D:Ld85/d;

    iput-object p4, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->F:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->G:Lc61/g1;

    iput-object p6, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->H:Ld87/b;

    iput-boolean p7, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->J:Z

    iput-wide p8, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->K:J

    iput-object p10, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    iput-object p11, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->M:Ld37/s;

    iput-object p12, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->N:Ld98/nv;

    iput-boolean p13, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->P:Z

    iput-object p14, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    iput-object p15, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->R:Lf62/cb;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->T:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 p1, -0x1

    const/4 p3, 0x6

    invoke-static {p1, p2, p2, p3}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W:Lp92/k;

    const/4 p1, 0x7

    invoke-static {p2, p2, p2, p1}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->X:Lp92/k;

    xor-int/lit8 p1, p13, 0x1

    iput-boolean p1, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Z:Z

    return-void
.end method

.method public static D(Ljava/lang/Throwable;)Z
    .locals 2

    instance-of v0, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v1, p0

    check-cast v1, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    :cond_0
    const/4 v0, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->B()Li28/b;

    move-result-object v0

    :cond_1
    sget-object v1, Li28/b;->CN:Li28/b;

    if-ne v0, v1, :cond_3

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p0}, Lf70/v;->BF(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {p0}, Lf04/fx;->X(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    :cond_2
    const/4 v0, 0x1

    return v0

    :cond_3
    const/4 v0, 0x0

    return v0
.end method

.method public static K(Ljava/lang/Throwable;)V
    .locals 8

    const-string v4, "hub stream loop threw: "

    :try_start_0
    invoke-static {p0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v3

    const-string v0, "hub_stream_loop_fault"

    filled-new-array {v0, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Lg59/z;->CG:Lg59/z;

    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object v3, p0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xe8

    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method

.method public static M(Lp70/b2;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lb19/c2;Lf67/g;Lf14/c4;Lp70/b5;Lp70/b2;Lp70/b2;Lp70/b7;Lp70/b2;Lf67/b1;)Ljava/lang/Object;
    .locals 54

    move-object/from16 v1, p3

    move-object/from16 v7, p8

    move-object/from16 v9, p1

    move-object/from16 v10, p5

    move-object/from16 v11, p6

    move-object/from16 v13, p4

    move-object/from16 v33, p7

    move-object/from16 v37, p9

    move-object/from16 v45, p2

    sget-object v51, Lp51/b2;->B:Lp51/b2;

    sget-object v46, Lf67/l;->CH:Lf67/l;

    sget-object v29, Lg59/z;->CG:Lg59/z;

    const-string v50, "hub store threw handling a loop callback: "

    move-object/from16 v8, p10

    iget-object v0, v8, Lf67/b1;->KR:Ljava/lang/Object;

    move-object/from16 v16, v0

    sget-object v43, Lp59/b;->CF:Lp59/b;

    iget-byte v0, v8, Lf67/b1;->KS:B

    move-object/from16 v14, v43

    const/4 v12, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x3a

    const-wide/16 v52, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v3, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    check-cast v3, Ljava/util/concurrent/CancellationException;

    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_2e

    :pswitch_0
    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_0
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_2b

    :catch_0
    move-exception v3

    goto/16 :goto_2c

    :pswitch_1
    iget-object v0, v8, Lf67/b1;->K9:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/bardhub/BardError;

    iget-object v4, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    :try_start_1
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_ae

    goto/16 :goto_29

    :pswitch_2
    iget v5, v8, Lf67/b1;->KN:I

    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v1, v8, Lf67/b1;->K9:Ljava/lang/Object;

    check-cast v1, Lcom/anthropic/claude/bardhub/BardError;

    iget-object v4, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_2
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_ae

    goto/16 :goto_28

    :pswitch_3
    iget v5, v8, Lf67/b1;->KN:I

    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v1, v8, Lf67/b1;->KB:Lf67/n;

    move-object/from16 v46, v1

    iget-object v1, v8, Lf67/b1;->K9:Ljava/lang/Object;

    check-cast v1, Lcom/anthropic/claude/bardhub/BardError;

    iget-object v4, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v1

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_3
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_ae

    goto/16 :goto_27

    :pswitch_4
    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v3, v8, Lf67/b1;->K9:Ljava/lang/Object;

    check-cast v3, Lcom/anthropic/claude/bardhub/BardError;

    iget-object v4, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v1

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v1

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v1

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_4
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_ae

    goto/16 :goto_23

    :pswitch_5
    iget-object v4, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    :try_start_5
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_ae

    goto/16 :goto_21

    :pswitch_6
    iget v3, v8, Lf67/b1;->KP:I

    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v1, v8, Lf67/b1;->KH:Ljava/lang/Object;

    check-cast v1, Lf67/n;

    iget-object v1, v8, Lf67/b1;->KG:Ljava/lang/Object;

    check-cast v1, Lp90/c7;

    iget-object v1, v8, Lf67/b1;->KB:Lf67/n;

    check-cast v1, Lp90/bd;

    iget-object v1, v8, Lf67/b1;->K9:Ljava/lang/Object;

    check-cast v1, Ld85/z;

    iget-object v1, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    invoke-static {v1}, Lf52/f;->D(Ljava/lang/Throwable;)V

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v1

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v1

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v2

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_6
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto/16 :goto_1b

    :catchall_0
    move-exception v4

    goto/16 :goto_20

    :pswitch_7
    iget v0, v8, Lf67/b1;->KN:I

    move/from16 v47, v0

    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v14, v8, Lf67/b1;->KH:Ljava/lang/Object;

    check-cast v14, Lf67/g;

    iget-object v1, v8, Lf67/b1;->KG:Ljava/lang/Object;

    check-cast v1, Lp90/c7;

    iget-object v1, v8, Lf67/b1;->KB:Lf67/n;

    check-cast v1, Lp90/bd;

    iget-object v1, v8, Lf67/b1;->K9:Ljava/lang/Object;

    check-cast v1, Ld85/z;

    iget-object v1, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    invoke-static {v1}, Lf52/f;->D(Ljava/lang/Throwable;)V

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v1

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v1

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v2

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_7
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    goto/16 :goto_17

    :catchall_1
    move-exception v4

    goto/16 :goto_20

    :pswitch_8
    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v1, v8, Lf67/b1;->KH:Ljava/lang/Object;

    move-object/from16 v28, v1

    check-cast v28, Ljava/lang/Throwable;

    iget-object v1, v8, Lf67/b1;->KG:Ljava/lang/Object;

    check-cast v1, Lp90/c7;

    iget-object v1, v8, Lf67/b1;->KB:Lf67/n;

    check-cast v1, Lp90/bd;

    iget-object v1, v8, Lf67/b1;->K9:Ljava/lang/Object;

    check-cast v1, Ld85/z;

    iget-object v1, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    invoke-static {v1}, Lf52/f;->D(Ljava/lang/Throwable;)V

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v1

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v1

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v2

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_8
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    goto/16 :goto_1f

    :catchall_2
    move-exception v4

    goto/16 :goto_20

    :pswitch_9
    iget v0, v8, Lf67/b1;->KN:I

    move/from16 v47, v0

    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v1, v8, Lf67/b1;->KG:Ljava/lang/Object;

    check-cast v1, Lp90/c7;

    iget-object v1, v8, Lf67/b1;->KB:Lf67/n;

    check-cast v1, Lp90/bd;

    iget-object v1, v8, Lf67/b1;->K9:Ljava/lang/Object;

    move-object/from16 v34, v1

    check-cast v34, Ld85/z;

    iget-object v1, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    invoke-static {v1}, Lf52/f;->D(Ljava/lang/Throwable;)V

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v1

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v1

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v2

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_9
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    goto/16 :goto_16

    :catchall_3
    move-exception v4

    goto/16 :goto_20

    :pswitch_a
    iget v0, v8, Lf67/b1;->KN:I

    move/from16 v47, v0

    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v1, v8, Lf67/b1;->KG:Ljava/lang/Object;

    check-cast v1, Lp90/c7;

    iget-object v1, v8, Lf67/b1;->KB:Lf67/n;

    check-cast v1, Lp90/bd;

    iget-object v1, v8, Lf67/b1;->K9:Ljava/lang/Object;

    move-object/from16 v34, v1

    check-cast v34, Ld85/z;

    iget-object v1, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    invoke-static {v1}, Lf52/f;->D(Ljava/lang/Throwable;)V

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v1

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v1

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v2

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_a
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    goto/16 :goto_16

    :pswitch_b
    iget v0, v8, Lf67/b1;->KN:I

    move/from16 v47, v0

    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v14, v8, Lf67/b1;->KJ:Lb05/dh;

    iget-object v1, v8, Lf67/b1;->KH:Ljava/lang/Object;

    move-object/from16 p0, v1

    check-cast p0, Lp92/p;

    iget-object v5, v8, Lf67/b1;->KG:Ljava/lang/Object;

    check-cast v5, Lp90/c7;

    iget-object v4, v8, Lf67/b1;->KF:Lp70/b2;

    iget-object v1, v8, Lf67/b1;->KD:Lp70/b2;

    move-object/from16 v23, v1

    iget-object v1, v8, Lf67/b1;->KC:Lp70/b6;

    move-object/from16 v19, v1

    iget-object v1, v8, Lf67/b1;->KB:Lf67/n;

    check-cast v1, Lp90/bd;

    iget-object v1, v8, Lf67/b1;->K9:Ljava/lang/Object;

    move-object/from16 v34, v1

    check-cast v34, Ld85/z;

    iget-object v1, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    invoke-static {v1}, Lf52/f;->D(Ljava/lang/Throwable;)V

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v1

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v1

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v2

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_b
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_1
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    goto/16 :goto_d

    :catchall_4
    move-exception v28

    goto/16 :goto_1d

    :catch_1
    move-exception v16

    goto/16 :goto_14

    :pswitch_c
    iget v0, v8, Lf67/b1;->KN:I

    move/from16 v47, v0

    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v4, v8, Lf67/b1;->KF:Lp70/b2;

    iget-object v1, v8, Lf67/b1;->KD:Lp70/b2;

    move-object/from16 v23, v1

    iget-object v1, v8, Lf67/b1;->KC:Lp70/b6;

    move-object/from16 v19, v1

    iget-object v1, v8, Lf67/b1;->KB:Lf67/n;

    check-cast v1, Lp90/bd;

    iget-object v1, v8, Lf67/b1;->K9:Ljava/lang/Object;

    move-object/from16 v34, v1

    check-cast v34, Ld85/z;

    iget-object v1, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    invoke-static {v1}, Lf52/f;->D(Ljava/lang/Throwable;)V

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v1

    iget-object v5, v8, Lf67/b1;->K4:Ljava/lang/String;

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v1

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v2

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_c
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_2
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    goto/16 :goto_c

    :catchall_5
    move-exception v28

    const/4 v5, 0x0

    goto/16 :goto_1d

    :catch_2
    move-exception v16

    const/4 v5, 0x0

    goto/16 :goto_14

    :pswitch_d
    iget v0, v8, Lf67/b1;->KN:I

    move/from16 v47, v0

    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v3, v8, Lf67/b1;->KG:Ljava/lang/Object;

    check-cast v3, Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iget-object v4, v8, Lf67/b1;->KF:Lp70/b2;

    iget-object v1, v8, Lf67/b1;->KD:Lp70/b2;

    move-object/from16 v23, v1

    iget-object v1, v8, Lf67/b1;->KC:Lp70/b6;

    move-object/from16 v19, v1

    iget-object v1, v8, Lf67/b1;->KB:Lf67/n;

    check-cast v1, Lp90/bd;

    iget-object v1, v8, Lf67/b1;->K9:Ljava/lang/Object;

    move-object/from16 v34, v1

    check-cast v34, Ld85/z;

    iget-object v1, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    invoke-static {v1}, Lf52/f;->D(Ljava/lang/Throwable;)V

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v1

    iget-object v5, v8, Lf67/b1;->K4:Ljava/lang/String;

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v1

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v2

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_d
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_3
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    goto/16 :goto_b

    :catchall_6
    move-exception v16

    goto/16 :goto_8

    :catch_3
    move-exception v16

    goto/16 :goto_13

    :pswitch_e
    iget v0, v8, Lf67/b1;->KM:I

    iget v1, v8, Lf67/b1;->KL:I

    move/from16 v36, v1

    iget-wide v1, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v1

    iget v1, v8, Lf67/b1;->KK:I

    move/from16 v44, v1

    iget-object v1, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    invoke-static {v1}, Lf52/f;->D(Ljava/lang/Throwable;)V

    iget-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    move-object/from16 p4, v1

    iget-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v40, v1

    iget-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v1

    iget-object v5, v8, Lf67/b1;->K4:Ljava/lang/String;

    iget-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v1

    iget-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v1

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v1

    iget-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v1

    iget-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v1

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v1

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v2

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    :try_start_e
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    goto/16 :goto_6

    :catchall_7
    move-exception v4

    goto/16 :goto_20

    :pswitch_f
    iget-wide v0, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v0

    iget v0, v8, Lf67/b1;->KK:I

    move/from16 v44, v0

    iget-object v0, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v38, v0

    iget-object v5, v8, Lf67/b1;->K4:Ljava/lang/String;

    iget-object v0, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v0

    iget-object v0, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v0

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v0, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v0

    iget-object v0, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v0

    iget-object v0, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v0

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v0, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v0

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v0, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v0

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_2

    :pswitch_10
    iget-wide v0, v8, Lf67/b1;->KQ:J

    move-wide/from16 v48, v0

    iget v0, v8, Lf67/b1;->KK:I

    move/from16 v44, v0

    iget-object v5, v8, Lf67/b1;->K4:Ljava/lang/String;

    iget-object v0, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v42, v0

    iget-object v0, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v41, v0

    iget-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iget-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iget-object v0, v8, Lf67/b1;->JZ:Lp70/b7;

    move-object/from16 v35, v0

    iget-object v0, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v39, v0

    iget-object v0, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v37, v0

    iget-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iget-object v0, v8, Lf67/b1;->CM:Lp70/b2;

    move-object/from16 v33, v0

    iget-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iget-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iget-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iget-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iget-object v0, v8, Lf67/b1;->CG:Lb19/c2;

    move-object/from16 v45, v0

    iget-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_1

    :pswitch_11
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_12
    invoke-static/range {v16 .. v16}, Lp51/j;->F(Ljava/lang/Object;)V

    move-object/from16 v4, p0

    iget-boolean v0, v4, Lp70/b2;->CF:Z

    if-eqz v0, :cond_1

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v0, Lf62/dj;

    invoke-virtual {v0}, Lf62/dj;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v3, Lf67/s;->CK:Lf67/s;

    iput-object v12, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v12, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v12, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v12, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v12, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v12, v8, Lf67/b1;->CL:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CN:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->CP:Lp70/b2;

    const/4 v0, 0x1

    iput-byte v0, v8, Lf67/b1;->KS:B

    invoke-static {v7, v9, v3}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/s;)Lp51/b2;

    move-object/from16 v0, v51

    if-eq v0, v14, :cond_3e

    :goto_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_0
    if-eqz p2, :cond_1

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    move-object/from16 v0, p2

    invoke-virtual {v0, v2, v3}, Lb19/c2;->F(J)V

    :cond_1
    iget-boolean v0, v4, Lp70/b2;->CF:Z

    xor-int/lit8 v44, v0, 0x1

    const/4 v2, 0x1

    iput-boolean v2, v4, Lp70/b2;->CF:Z

    new-instance v39, Lp70/b2;

    invoke-direct/range {v39 .. v39}, Ljava/lang/Object;-><init>()V

    new-instance v35, Lp70/b7;

    invoke-direct/range {v35 .. v35}, Ljava/lang/Object;-><init>()V

    new-instance v6, Lp70/b7;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    new-instance v15, Lp70/b7;

    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    new-instance v41, Lp70/b2;

    invoke-direct/range {v41 .. v41}, Ljava/lang/Object;-><init>()V

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v48

    new-instance v42, Ljava/util/concurrent/atomic/AtomicReference;

    move-object/from16 v0, v42

    invoke-direct {v0, v12}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v0, Lf62/dj;

    invoke-virtual {v0}, Lf62/dj;->X()Ljava/lang/String;

    move-result-object v5

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B0:Ljava/lang/String;

    if-eqz v0, :cond_2

    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v4, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->C:Lg04/b2;

    new-instance v16, Lf67/q;

    move-object/from16 v0, v16

    invoke-direct {v0, v9, v2}, Lf67/q;-><init>(Lcom/anthropic/claude/conversation/bardhub/connection/b;B)V

    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v0, p2

    iput-object v0, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    move-object/from16 v0, p7

    iput-object v0, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v0, p9

    iput-object v0, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v0, v39

    iput-object v0, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v0, v35

    iput-object v0, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    move-object/from16 v0, v41

    iput-object v0, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v0, v42

    iput-object v0, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object v5, v8, Lf67/b1;->K4:Ljava/lang/String;

    move/from16 v0, v44

    iput v0, v8, Lf67/b1;->KK:I

    move-wide/from16 v2, v48

    iput-wide v2, v8, Lf67/b1;->KQ:J

    const/4 v0, 0x2

    iput-byte v0, v8, Lf67/b1;->KS:B

    move-object/from16 v0, v16

    invoke-virtual {v4, v0, v8}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v14, :cond_3e

    :cond_2
    :goto_1
    iput-object v5, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B0:Ljava/lang/String;

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v0, Lf62/dj;

    invoke-virtual {v0}, Lf62/dj;->Q()Ljava/lang/String;

    move-result-object v38

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    move-object/from16 v16, v0

    invoke-virtual/range {v38 .. v38}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v4, 0x1

    if-gtz v0, :cond_3

    const/4 v4, 0x0

    :cond_3
    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v0, v45

    iput-object v0, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    move-object/from16 v0, v33

    iput-object v0, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v0, v37

    iput-object v0, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v0, v39

    iput-object v0, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v0, v35

    iput-object v0, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    move-object/from16 v0, v41

    iput-object v0, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v0, v42

    iput-object v0, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object v5, v8, Lf67/b1;->K4:Ljava/lang/String;

    move-object/from16 v0, v38

    iput-object v0, v8, Lf67/b1;->K5:Ljava/lang/String;

    move/from16 v0, v44

    iput v0, v8, Lf67/b1;->KK:I

    move-wide/from16 v2, v48

    iput-wide v2, v8, Lf67/b1;->KQ:J

    const/4 v0, 0x3

    iput-byte v0, v8, Lf67/b1;->KS:B

    check-cast v16, Lf62/dj;

    move-object/from16 v0, v16

    invoke-virtual {v0, v4, v8}, Lf62/dj;->T(ZLp58/f;)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v0, v16

    if-eq v0, v14, :cond_3e

    :goto_2
    check-cast v16, Ljava/lang/Number;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->intValue()I

    move-result v36

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v0, Lf62/dj;

    invoke-virtual {v0}, Lf62/dj;->K()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-static {v0}, Lk32/d5;->B(Ljava/lang/String;)Lk32/d5;

    move-result-object v0

    goto :goto_3

    :cond_4
    const/4 v0, 0x0

    :goto_3
    iget-boolean v2, v11, Lp70/b2;->CF:Z

    if-eqz v2, :cond_5

    const/4 v0, 0x0

    :cond_5
    const/16 v40, 0x0

    if-eqz v0, :cond_6

    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    move-object/from16 v40, v0

    :cond_6
    new-instance p4, Lp70/b2;

    invoke-direct/range {p4 .. p4}, Ljava/lang/Object;-><init>()V

    iget-boolean v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->P:Z

    if-eqz v0, :cond_7

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v0, Lf62/dj;

    invoke-virtual {v0}, Lf62/dj;->G()Z

    move-result v2

    const/4 v0, 0x0

    if-eqz v2, :cond_8

    :cond_7
    const/4 v0, 0x1

    :cond_8
    const-wide/16 v2, 0x2ee0

    invoke-static {v2, v3}, Lm90/l2;->C(J)Ljava/lang/Long;

    move-result-object v34

    if-eqz v44, :cond_b

    if-nez v0, :cond_9

    invoke-virtual/range {v38 .. v38}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_b

    :cond_9
    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v2, Lf62/dj;

    iget-object v2, v2, Lf62/dj;->H:Lf62/dm;

    iget-object v2, v2, Lf62/dm;->LC:Lf62/jc;

    if-eqz v2, :cond_a

    invoke-virtual {v2}, Lf62/jc;->G()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-virtual {v2}, Lf62/jc;->C6()Z

    move-result v2

    if-nez v2, :cond_b

    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->M:Ld37/s;

    invoke-virtual {v2}, Ld37/s;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg36/n;

    invoke-static {v2}, Lg36/s;->F(Lg36/n;)Z

    move-result v2

    if-eqz v2, :cond_b

    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v2, Lf62/dj;

    invoke-virtual {v2}, Lf62/dj;->J()Z

    move-result v2

    if-eqz v2, :cond_b

    goto :goto_4

    :cond_a
    const-string v0, "stateHolder"

    invoke-static {v0}, Lp70/q;->M(Ljava/lang/String;)V

    throw v12

    :cond_b
    const/16 v34, 0x0

    :goto_4
    :try_start_f
    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v2, Lf62/dj;

    invoke-virtual {v2}, Lf62/dj;->R()V

    iget-object v4, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->D:Ld85/d;

    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->F:Ljava/lang/String;

    move-object/from16 v17, v2

    invoke-virtual/range {v38 .. v38}, Ljava/lang/String;->length()I

    move-result v2

    if-gtz v2, :cond_c

    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v2, Lf62/dj;

    invoke-virtual {v2}, Lf62/dj;->C()Z

    move-result v2
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_ad

    const/16 v18, 0x0

    if-eqz v2, :cond_d

    :cond_c
    :try_start_10
    new-instance v18, Lc61/f60;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    move-object/from16 v2, v18

    move-object/from16 v3, v38

    :try_start_11
    invoke-direct {v2, v3}, Lc61/f60;-><init>(Ljava/lang/String;)V

    goto :goto_5

    :catchall_8
    move-exception v4

    goto/16 :goto_20

    :catchall_9
    move-exception v4

    goto/16 :goto_20

    :cond_d
    :goto_5
    move-object/from16 v28, v40

    if-nez v40, :cond_e

    const/16 v28, 0x0

    :cond_e
    if-nez v28, :cond_f

    const-string v28, ""
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    :cond_f
    :try_start_12
    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->G:Lc61/g1;

    move-object/from16 v19, v2

    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v2, Lf62/dj;

    iget-object v2, v2, Lf62/dj;->H:Lf62/dm;

    iget-object v2, v2, Lf62/dm;->CG:Lf62/n;

    invoke-interface {v2}, Lf62/n;->HN()V

    sget-object v26, Lp52/b9;->CF:Lp52/b9;

    iget-boolean v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B1:Z

    xor-int/lit8 v21, v2, 0x1

    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v2, Lf62/dj;

    invoke-virtual {v2}, Lf62/dj;->H()Ljava/util/ArrayList;

    move-result-object v24

    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v2, Lf62/dj;

    invoke-virtual {v2}, Lf62/dj;->V()Z

    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v2, Lf62/dj;

    invoke-virtual {v2}, Lf62/dj;->B()Z

    new-instance v16, Lc61/dt6;

    move/from16 v20, v0

    move/from16 v27, v36

    const-wide/16 v22, 0x0

    const/16 v25, 0x0

    invoke-direct/range {v16 .. v28}, Lc61/dt6;-><init>(Ljava/lang/String;Lc61/f60;Lc61/g1;ZZJLjava/util/ArrayList;ZLjava/util/List;ILjava/lang/String;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_ac

    :try_start_13
    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v2, v45

    iput-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    move-object/from16 v2, v33

    iput-object v2, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v2, v37

    iput-object v2, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v2, v39

    iput-object v2, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v2, v35

    iput-object v2, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_ab

    :try_start_14
    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_aa

    move-object/from16 v2, v41

    :try_start_15
    iput-object v2, v8, Lf67/b1;->K2:Lp70/b2;
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a9

    move-object/from16 v2, v42

    :try_start_16
    iput-object v2, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_a8

    :try_start_17
    iput-object v5, v8, Lf67/b1;->K4:Ljava/lang/String;

    move-object/from16 v2, v38

    iput-object v2, v8, Lf67/b1;->K5:Ljava/lang/String;
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_a7

    move-object/from16 v2, v40

    :try_start_18
    iput-object v2, v8, Lf67/b1;->K6:Ljava/lang/String;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_a6

    move-object/from16 v2, p4

    :try_start_19
    iput-object v2, v8, Lf67/b1;->K7:Lp70/b2;
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_a5

    :try_start_1a
    iput-object v12, v8, Lf67/b1;->K8:Ljava/lang/Throwable;
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_a4

    move/from16 v2, v44

    :try_start_1b
    iput v2, v8, Lf67/b1;->KK:I
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_a3

    move-wide/from16 v2, v48

    :try_start_1c
    iput-wide v2, v8, Lf67/b1;->KQ:J

    move/from16 v2, v36

    iput v2, v8, Lf67/b1;->KL:I
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_a2

    :try_start_1d
    iput v0, v8, Lf67/b1;->KM:I

    const/4 v2, 0x4

    iput-byte v2, v8, Lf67/b1;->KS:B
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_a1

    move-object/from16 v2, v16

    move-object/from16 v3, v34

    :try_start_1e
    invoke-interface {v4, v2, v3, v8}, Ld85/d;->B(Lc61/dt6;Ljava/lang/Long;Lp58/f;)Ljava/lang/Object;

    move-result-object v16
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_a0

    move-object/from16 v2, v16

    if-eq v2, v14, :cond_3e

    :goto_6
    move-object/from16 v34, v16

    :try_start_1f
    check-cast v34, Ld85/z;

    move-object/from16 v2, v42

    iput-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->V:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-interface/range {v34 .. v34}, Ld85/z;->C()Lp90/bd;

    move-result-object v17

    new-instance v16, Ld5/b2;
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_9f

    move-object/from16 v18, v42

    move-object/from16 v19, v9

    move-wide/from16 v20, v48

    const/16 v22, 0x6

    :try_start_20
    invoke-direct/range {v16 .. v22}, Ld5/b2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JB)V
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_9e

    move-object/from16 v2, v16

    move-object/from16 v3, v17

    :try_start_21
    invoke-interface {v3, v2}, Lp90/c7;->BM(Lp69/g;)Lp90/bp;

    new-instance v19, Lp70/b6;

    invoke-direct/range {v19 .. v19}, Ljava/lang/Object;-><init>()V

    iget-object v3, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v3}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_9d

    :try_start_22
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    move-object/from16 v2, v19

    iput-wide v3, v2, Lp70/b6;->CF:J

    new-instance v23, Lp70/b2;

    invoke-direct/range {v23 .. v23}, Ljava/lang/Object;-><init>()V

    new-instance v4, Lp70/b2;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x1

    iput-boolean v2, v4, Lp70/b2;->CF:Z
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_9c

    const/16 v47, 0x0

    :try_start_23
    iget-object v14, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;
    :try_end_23
    .catch Ljava/util/concurrent/CancellationException; {:try_start_23 .. :try_end_23} :catch_42
    .catchall {:try_start_23 .. :try_end_23} :catchall_1b

    :try_start_24
    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v2, v45

    iput-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    move-object/from16 v2, v33

    iput-object v2, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v2, v37

    iput-object v2, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v2, v39

    iput-object v2, v8, Lf67/b1;->JX:Lp70/b2;
    :try_end_24
    .catch Ljava/util/concurrent/CancellationException; {:try_start_24 .. :try_end_24} :catch_15
    .catchall {:try_start_24 .. :try_end_24} :catchall_1b

    move-object/from16 v2, v35

    :try_start_25
    iput-object v2, v8, Lf67/b1;->JZ:Lp70/b7;
    :try_end_25
    .catch Ljava/util/concurrent/CancellationException; {:try_start_25 .. :try_end_25} :catch_14
    .catchall {:try_start_25 .. :try_end_25} :catchall_1a

    :try_start_26
    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;
    :try_end_26
    .catch Ljava/util/concurrent/CancellationException; {:try_start_26 .. :try_end_26} :catch_13
    .catchall {:try_start_26 .. :try_end_26} :catchall_19

    :try_start_27
    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;
    :try_end_27
    .catch Ljava/util/concurrent/CancellationException; {:try_start_27 .. :try_end_27} :catch_12
    .catchall {:try_start_27 .. :try_end_27} :catchall_18

    move-object/from16 v2, v41

    :try_start_28
    iput-object v2, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v2, v42

    iput-object v2, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_28
    .catch Ljava/util/concurrent/CancellationException; {:try_start_28 .. :try_end_28} :catch_11
    .catchall {:try_start_28 .. :try_end_28} :catchall_17

    :try_start_29
    iput-object v5, v8, Lf67/b1;->K4:Ljava/lang/String;
    :try_end_29
    .catch Ljava/util/concurrent/CancellationException; {:try_start_29 .. :try_end_29} :catch_10
    .catchall {:try_start_29 .. :try_end_29} :catchall_16

    move-object/from16 v2, v38

    :try_start_2a
    iput-object v2, v8, Lf67/b1;->K5:Ljava/lang/String;
    :try_end_2a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2a .. :try_end_2a} :catch_f
    .catchall {:try_start_2a .. :try_end_2a} :catchall_15

    move-object/from16 v2, v40

    :try_start_2b
    iput-object v2, v8, Lf67/b1;->K6:Ljava/lang/String;
    :try_end_2b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2b .. :try_end_2b} :catch_e
    .catchall {:try_start_2b .. :try_end_2b} :catchall_14

    move-object/from16 v2, p4

    :try_start_2c
    iput-object v2, v8, Lf67/b1;->K7:Lp70/b2;
    :try_end_2c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2c .. :try_end_2c} :catch_d
    .catchall {:try_start_2c .. :try_end_2c} :catchall_13

    :try_start_2d
    iput-object v12, v8, Lf67/b1;->K8:Ljava/lang/Throwable;
    :try_end_2d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2d .. :try_end_2d} :catch_b
    .catchall {:try_start_2d .. :try_end_2d} :catchall_11

    move-object/from16 v2, v34

    :try_start_2e
    iput-object v2, v8, Lf67/b1;->K9:Ljava/lang/Object;
    :try_end_2e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2e .. :try_end_2e} :catch_c
    .catchall {:try_start_2e .. :try_end_2e} :catchall_12

    :try_start_2f
    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    move-object/from16 v2, v19

    iput-object v2, v8, Lf67/b1;->KC:Lp70/b6;
    :try_end_2f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2f .. :try_end_2f} :catch_b
    .catchall {:try_start_2f .. :try_end_2f} :catchall_11

    move-object/from16 v2, v23

    :try_start_30
    iput-object v2, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v4, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v9, v8, Lf67/b1;->KG:Ljava/lang/Object;
    :try_end_30
    .catch Ljava/util/concurrent/CancellationException; {:try_start_30 .. :try_end_30} :catch_a
    .catchall {:try_start_30 .. :try_end_30} :catchall_10

    move/from16 v2, v44

    :try_start_31
    iput v2, v8, Lf67/b1;->KK:I
    :try_end_31
    .catch Ljava/util/concurrent/CancellationException; {:try_start_31 .. :try_end_31} :catch_9
    .catchall {:try_start_31 .. :try_end_31} :catchall_f

    move-wide/from16 v2, v48

    :try_start_32
    iput-wide v2, v8, Lf67/b1;->KQ:J
    :try_end_32
    .catch Ljava/util/concurrent/CancellationException; {:try_start_32 .. :try_end_32} :catch_8
    .catchall {:try_start_32 .. :try_end_32} :catchall_e

    move/from16 v2, v36

    :try_start_33
    iput v2, v8, Lf67/b1;->KL:I
    :try_end_33
    .catch Ljava/util/concurrent/CancellationException; {:try_start_33 .. :try_end_33} :catch_7
    .catchall {:try_start_33 .. :try_end_33} :catchall_d

    :try_start_34
    iput v0, v8, Lf67/b1;->KM:I
    :try_end_34
    .catch Ljava/util/concurrent/CancellationException; {:try_start_34 .. :try_end_34} :catch_6
    .catchall {:try_start_34 .. :try_end_34} :catchall_c

    :try_start_35
    iput v12, v8, Lf67/b1;->KN:I

    const/4 v2, 0x5

    iput-byte v2, v8, Lf67/b1;->KS:B
    :try_end_35
    .catch Ljava/util/concurrent/CancellationException; {:try_start_35 .. :try_end_35} :catch_5
    .catchall {:try_start_35 .. :try_end_35} :catchall_b

    :try_start_36
    check-cast v14, Lf62/dj;

    invoke-virtual {v14, v8}, Lf62/dj;->D(Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_36
    .catch Ljava/util/concurrent/CancellationException; {:try_start_36 .. :try_end_36} :catch_4
    .catchall {:try_start_36 .. :try_end_36} :catchall_a

    move-object/from16 v2, v43

    if-ne v3, v2, :cond_10

    goto/16 :goto_2d

    :catchall_a
    move-exception v16

    goto :goto_7

    :catch_4
    move-exception v16

    goto/16 :goto_13

    :goto_7
    move-object v3, v9

    goto :goto_8

    :catchall_b
    move-exception v16

    goto :goto_7

    :catch_5
    move-exception v16

    goto/16 :goto_13

    :catchall_c
    move-exception v16

    goto :goto_7

    :catch_6
    move-exception v16

    goto/16 :goto_13

    :catchall_d
    move-exception v16

    goto :goto_7

    :catch_7
    move-exception v16

    goto/16 :goto_13

    :catchall_e
    move-exception v16

    goto :goto_7

    :catch_8
    move-exception v16

    goto/16 :goto_13

    :catchall_f
    move-exception v16

    goto :goto_7

    :catch_9
    move-exception v16

    goto/16 :goto_13

    :catchall_10
    move-exception v16

    goto :goto_7

    :catch_a
    move-exception v16

    goto/16 :goto_13

    :catchall_11
    move-exception v16

    goto :goto_7

    :catch_b
    move-exception v16

    goto/16 :goto_13

    :catchall_12
    move-exception v16

    goto :goto_7

    :catch_c
    move-exception v16

    goto/16 :goto_13

    :catchall_13
    move-exception v16

    goto :goto_7

    :catch_d
    move-exception v16

    goto/16 :goto_13

    :catchall_14
    move-exception v16

    goto :goto_7

    :catch_e
    move-exception v16

    goto/16 :goto_13

    :catchall_15
    move-exception v16

    goto :goto_7

    :catch_f
    move-exception v16

    goto/16 :goto_13

    :catchall_16
    move-exception v16

    goto :goto_7

    :catch_10
    move-exception v16

    goto/16 :goto_13

    :catchall_17
    move-exception v16

    goto :goto_7

    :catch_11
    move-exception v16

    goto/16 :goto_13

    :catchall_18
    move-exception v16

    goto :goto_7

    :catch_12
    move-exception v16

    goto/16 :goto_13

    :catchall_19
    move-exception v16

    goto :goto_7

    :catch_13
    move-exception v16

    goto/16 :goto_13

    :catchall_1a
    move-exception v16

    goto :goto_7

    :catch_14
    move-exception v16

    goto/16 :goto_13

    :catchall_1b
    move-exception v16

    goto :goto_7

    :catch_15
    move-exception v16

    goto/16 :goto_13

    :goto_8
    :try_start_37
    iget-boolean v14, v3, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z
    :try_end_37
    .catch Ljava/util/concurrent/CancellationException; {:try_start_37 .. :try_end_37} :catch_41
    .catchall {:try_start_37 .. :try_end_37} :catchall_56

    if-nez v14, :cond_10

    const/4 v2, 0x1

    :try_start_38
    iput-boolean v2, v3, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    sget-object v26, Lg59/b1;->B:Lg59/b1;

    new-instance v27, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static/range {v16 .. v16}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v2, v50

    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v2, v27

    invoke-direct {v2, v3}, Lcom/anthropic/claude/core/telemetry/SilentException;-><init>(Ljava/lang/String;)V
    :try_end_38
    .catch Ljava/util/concurrent/CancellationException; {:try_start_38 .. :try_end_38} :catch_17
    .catchall {:try_start_38 .. :try_end_38} :catchall_1d

    const/16 v28, 0x0

    :try_start_39
    invoke-static/range {v26 .. v32}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V
    :try_end_39
    .catch Ljava/util/concurrent/CancellationException; {:try_start_39 .. :try_end_39} :catch_16
    .catchall {:try_start_39 .. :try_end_39} :catchall_1c

    goto :goto_b

    :catchall_1c
    move-exception v28

    :goto_9
    const/4 v5, 0x0

    goto/16 :goto_1d

    :catch_16
    move-exception v16

    :goto_a
    const/4 v5, 0x0

    goto/16 :goto_14

    :catchall_1d
    move-exception v28

    goto :goto_9

    :catch_17
    move-exception v16

    goto :goto_a

    :cond_10
    :goto_b
    :try_start_3a
    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->C:Lg04/b2;

    move-object/from16 v17, v2

    new-instance v16, Lf44/r5;
    :try_end_3a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3a .. :try_end_3a} :catch_3f
    .catchall {:try_start_3a .. :try_end_3a} :catchall_54

    move-object/from16 v3, v38

    move-object/from16 v14, v16

    const/16 v2, 0x13

    :try_start_3b
    invoke-direct {v14, v9, v3, v2}, Lf44/r5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v2, v45

    iput-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    move-object/from16 v2, v33

    iput-object v2, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v2, v37

    iput-object v2, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v2, v39

    iput-object v2, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v2, v35

    iput-object v2, v8, Lf67/b1;->JZ:Lp70/b7;
    :try_end_3b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3b .. :try_end_3b} :catch_40
    .catchall {:try_start_3b .. :try_end_3b} :catchall_55

    :try_start_3c
    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;
    :try_end_3c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3c .. :try_end_3c} :catch_3f
    .catchall {:try_start_3c .. :try_end_3c} :catchall_54

    :try_start_3d
    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;
    :try_end_3d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3d .. :try_end_3d} :catch_3e
    .catchall {:try_start_3d .. :try_end_3d} :catchall_53

    move-object/from16 v2, v41

    :try_start_3e
    iput-object v2, v8, Lf67/b1;->K2:Lp70/b2;
    :try_end_3e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3e .. :try_end_3e} :catch_3d
    .catchall {:try_start_3e .. :try_end_3e} :catchall_52

    move-object/from16 v2, v42

    :try_start_3f
    iput-object v2, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_3f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3f .. :try_end_3f} :catch_3c
    .catchall {:try_start_3f .. :try_end_3f} :catchall_51

    :try_start_40
    iput-object v5, v8, Lf67/b1;->K4:Ljava/lang/String;

    iput-object v3, v8, Lf67/b1;->K5:Ljava/lang/String;
    :try_end_40
    .catch Ljava/util/concurrent/CancellationException; {:try_start_40 .. :try_end_40} :catch_3b
    .catchall {:try_start_40 .. :try_end_40} :catchall_50

    move-object/from16 v2, v40

    :try_start_41
    iput-object v2, v8, Lf67/b1;->K6:Ljava/lang/String;
    :try_end_41
    .catch Ljava/util/concurrent/CancellationException; {:try_start_41 .. :try_end_41} :catch_3a
    .catchall {:try_start_41 .. :try_end_41} :catchall_4f

    move-object/from16 v2, p4

    :try_start_42
    iput-object v2, v8, Lf67/b1;->K7:Lp70/b2;
    :try_end_42
    .catch Ljava/util/concurrent/CancellationException; {:try_start_42 .. :try_end_42} :catch_39
    .catchall {:try_start_42 .. :try_end_42} :catchall_4e

    :try_start_43
    iput-object v12, v8, Lf67/b1;->K8:Ljava/lang/Throwable;
    :try_end_43
    .catch Ljava/util/concurrent/CancellationException; {:try_start_43 .. :try_end_43} :catch_38
    .catchall {:try_start_43 .. :try_end_43} :catchall_4d

    move-object/from16 v2, v34

    :try_start_44
    iput-object v2, v8, Lf67/b1;->K9:Ljava/lang/Object;
    :try_end_44
    .catch Ljava/util/concurrent/CancellationException; {:try_start_44 .. :try_end_44} :catch_37
    .catchall {:try_start_44 .. :try_end_44} :catchall_4c

    :try_start_45
    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    move-object/from16 v2, v19

    iput-object v2, v8, Lf67/b1;->KC:Lp70/b6;
    :try_end_45
    .catch Ljava/util/concurrent/CancellationException; {:try_start_45 .. :try_end_45} :catch_36
    .catchall {:try_start_45 .. :try_end_45} :catchall_4b

    move-object/from16 v2, v23

    :try_start_46
    iput-object v2, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v4, v8, Lf67/b1;->KF:Lp70/b2;
    :try_end_46
    .catch Ljava/util/concurrent/CancellationException; {:try_start_46 .. :try_end_46} :catch_35
    .catchall {:try_start_46 .. :try_end_46} :catchall_4a

    :try_start_47
    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;
    :try_end_47
    .catch Ljava/util/concurrent/CancellationException; {:try_start_47 .. :try_end_47} :catch_34
    .catchall {:try_start_47 .. :try_end_47} :catchall_49

    move/from16 v2, v44

    :try_start_48
    iput v2, v8, Lf67/b1;->KK:I
    :try_end_48
    .catch Ljava/util/concurrent/CancellationException; {:try_start_48 .. :try_end_48} :catch_33
    .catchall {:try_start_48 .. :try_end_48} :catchall_48

    move-wide/from16 v2, v48

    :try_start_49
    iput-wide v2, v8, Lf67/b1;->KQ:J
    :try_end_49
    .catch Ljava/util/concurrent/CancellationException; {:try_start_49 .. :try_end_49} :catch_32
    .catchall {:try_start_49 .. :try_end_49} :catchall_47

    move/from16 v2, v36

    :try_start_4a
    iput v2, v8, Lf67/b1;->KL:I
    :try_end_4a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4a .. :try_end_4a} :catch_31
    .catchall {:try_start_4a .. :try_end_4a} :catchall_46

    :try_start_4b
    iput v0, v8, Lf67/b1;->KM:I
    :try_end_4b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4b .. :try_end_4b} :catch_30
    .catchall {:try_start_4b .. :try_end_4b} :catchall_45

    move/from16 v2, v47

    :try_start_4c
    iput v2, v8, Lf67/b1;->KN:I
    :try_end_4c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4c .. :try_end_4c} :catch_2f
    .catchall {:try_start_4c .. :try_end_4c} :catchall_44

    const/4 v2, 0x6

    :try_start_4d
    iput-byte v2, v8, Lf67/b1;->KS:B

    move-object/from16 v3, v17

    invoke-virtual {v3, v14, v8}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_4d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4d .. :try_end_4d} :catch_2e
    .catchall {:try_start_4d .. :try_end_4d} :catchall_43

    move-object/from16 v2, v43

    if-eq v3, v2, :cond_3e

    :goto_c
    :try_start_4e
    iget-object v3, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B:Lp90/b8;

    new-instance v16, Ld55/dr;
    :try_end_4e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4e .. :try_end_4e} :catch_2d
    .catchall {:try_start_4e .. :try_end_4e} :catchall_42

    move-object/from16 v17, v9

    move-object/from16 v18, v5

    move-object/from16 v20, v41

    move-object/from16 v21, v34

    const/16 v22, 0x0

    :try_start_4f
    invoke-direct/range {v16 .. v22}, Ld55/dr;-><init>(Lcom/anthropic/claude/conversation/bardhub/connection/b;Ljava/lang/String;Lp70/b6;Lp70/b2;Ld85/z;Lp58/f;)V
    :try_end_4f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4f .. :try_end_4f} :catch_2c
    .catchall {:try_start_4f .. :try_end_4f} :catchall_41

    move-object/from16 v2, v16

    const/4 v5, 0x3

    :try_start_50
    invoke-static {v3, v12, v12, v2, v5}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v5
    :try_end_50
    .catch Ljava/util/concurrent/CancellationException; {:try_start_50 .. :try_end_50} :catch_2b
    .catchall {:try_start_50 .. :try_end_50} :catchall_40

    :try_start_51
    invoke-interface/range {v34 .. v34}, Ld85/z;->B()Lp92/p;

    move-result-object p0

    new-instance v14, Lb05/dh;

    invoke-direct {v14}, Lb05/dh;-><init>()V
    :try_end_51
    .catch Ljava/util/concurrent/CancellationException; {:try_start_51 .. :try_end_51} :catch_2a
    .catchall {:try_start_51 .. :try_end_51} :catchall_3f

    :cond_11
    :try_start_52
    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v2, v45

    iput-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    move-object/from16 v2, v33

    iput-object v2, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v2, v37

    iput-object v2, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v2, v39

    iput-object v2, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v2, v35

    iput-object v2, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    move-object/from16 v2, v41

    iput-object v2, v8, Lf67/b1;->K2:Lp70/b2;
    :try_end_52
    .catch Ljava/util/concurrent/CancellationException; {:try_start_52 .. :try_end_52} :catch_29
    .catchall {:try_start_52 .. :try_end_52} :catchall_3e

    move-object/from16 v2, v42

    :try_start_53
    iput-object v2, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_53
    .catch Ljava/util/concurrent/CancellationException; {:try_start_53 .. :try_end_53} :catch_28
    .catchall {:try_start_53 .. :try_end_53} :catchall_3d

    :try_start_54
    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;
    :try_end_54
    .catch Ljava/util/concurrent/CancellationException; {:try_start_54 .. :try_end_54} :catch_27
    .catchall {:try_start_54 .. :try_end_54} :catchall_3c

    move-object/from16 v2, v38

    :try_start_55
    iput-object v2, v8, Lf67/b1;->K5:Ljava/lang/String;
    :try_end_55
    .catch Ljava/util/concurrent/CancellationException; {:try_start_55 .. :try_end_55} :catch_26
    .catchall {:try_start_55 .. :try_end_55} :catchall_3b

    move-object/from16 v2, v40

    :try_start_56
    iput-object v2, v8, Lf67/b1;->K6:Ljava/lang/String;
    :try_end_56
    .catch Ljava/util/concurrent/CancellationException; {:try_start_56 .. :try_end_56} :catch_25
    .catchall {:try_start_56 .. :try_end_56} :catchall_3a

    move-object/from16 v2, p4

    :try_start_57
    iput-object v2, v8, Lf67/b1;->K7:Lp70/b2;
    :try_end_57
    .catch Ljava/util/concurrent/CancellationException; {:try_start_57 .. :try_end_57} :catch_24
    .catchall {:try_start_57 .. :try_end_57} :catchall_39

    :try_start_58
    iput-object v12, v8, Lf67/b1;->K8:Ljava/lang/Throwable;
    :try_end_58
    .catch Ljava/util/concurrent/CancellationException; {:try_start_58 .. :try_end_58} :catch_21
    .catchall {:try_start_58 .. :try_end_58} :catchall_36

    move-object/from16 v2, v34

    :try_start_59
    iput-object v2, v8, Lf67/b1;->K9:Ljava/lang/Object;
    :try_end_59
    .catch Ljava/util/concurrent/CancellationException; {:try_start_59 .. :try_end_59} :catch_23
    .catchall {:try_start_59 .. :try_end_59} :catchall_38

    :try_start_5a
    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    move-object/from16 v2, v19

    iput-object v2, v8, Lf67/b1;->KC:Lp70/b6;
    :try_end_5a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5a .. :try_end_5a} :catch_21
    .catchall {:try_start_5a .. :try_end_5a} :catchall_36

    move-object/from16 v2, v23

    :try_start_5b
    iput-object v2, v8, Lf67/b1;->KD:Lp70/b2;
    :try_end_5b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5b .. :try_end_5b} :catch_22
    .catchall {:try_start_5b .. :try_end_5b} :catchall_37

    :try_start_5c
    iput-object v4, v8, Lf67/b1;->KF:Lp70/b2;
    :try_end_5c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5c .. :try_end_5c} :catch_21
    .catchall {:try_start_5c .. :try_end_5c} :catchall_36

    :try_start_5d
    iput-object v5, v8, Lf67/b1;->KG:Ljava/lang/Object;

    move-object/from16 v2, p0

    iput-object v2, v8, Lf67/b1;->KH:Ljava/lang/Object;

    iput-object v14, v8, Lf67/b1;->KJ:Lb05/dh;
    :try_end_5d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5d .. :try_end_5d} :catch_20
    .catchall {:try_start_5d .. :try_end_5d} :catchall_35

    move/from16 v2, v44

    :try_start_5e
    iput v2, v8, Lf67/b1;->KK:I
    :try_end_5e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5e .. :try_end_5e} :catch_1f
    .catchall {:try_start_5e .. :try_end_5e} :catchall_34

    move-wide/from16 v2, v48

    :try_start_5f
    iput-wide v2, v8, Lf67/b1;->KQ:J
    :try_end_5f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5f .. :try_end_5f} :catch_1e
    .catchall {:try_start_5f .. :try_end_5f} :catchall_33

    move/from16 v2, v36

    :try_start_60
    iput v2, v8, Lf67/b1;->KL:I
    :try_end_60
    .catch Ljava/util/concurrent/CancellationException; {:try_start_60 .. :try_end_60} :catch_1d
    .catchall {:try_start_60 .. :try_end_60} :catchall_32

    :try_start_61
    iput v0, v8, Lf67/b1;->KM:I
    :try_end_61
    .catch Ljava/util/concurrent/CancellationException; {:try_start_61 .. :try_end_61} :catch_1c
    .catchall {:try_start_61 .. :try_end_61} :catchall_31

    move/from16 v2, v47

    :try_start_62
    iput v2, v8, Lf67/b1;->KN:I
    :try_end_62
    .catch Ljava/util/concurrent/CancellationException; {:try_start_62 .. :try_end_62} :catch_1b
    .catchall {:try_start_62 .. :try_end_62} :catchall_30

    const/4 v2, 0x7

    :try_start_63
    iput-byte v2, v8, Lf67/b1;->KS:B
    :try_end_63
    .catch Ljava/util/concurrent/CancellationException; {:try_start_63 .. :try_end_63} :catch_1a
    .catchall {:try_start_63 .. :try_end_63} :catchall_2f

    move-object/from16 p1, v6

    move-object/from16 p2, v4

    move-object/from16 p3, v9

    move-object/from16 p5, v11

    move-object/from16 p6, v13

    move-object/from16 p7, v19

    move-object/from16 p8, v7

    move-object/from16 p9, v14

    :try_start_64
    invoke-static/range {p0 .. p10}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q(Lp92/p;Lp70/b7;Lp70/b2;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b2;Lp70/b2;Lf14/c4;Lp70/b6;Lp70/b7;Lb05/dh;Lp58/f;)Ljava/lang/Object;

    move-result-object v16
    :try_end_64
    .catch Ljava/util/concurrent/CancellationException; {:try_start_64 .. :try_end_64} :catch_19
    .catchall {:try_start_64 .. :try_end_64} :catchall_2e

    move-object/from16 v2, v16

    move-object/from16 v3, v43

    if-eq v2, v3, :cond_3e

    :goto_d
    :try_start_65
    check-cast v16, Ljava/lang/Boolean;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v16
    :try_end_65
    .catch Ljava/util/concurrent/CancellationException; {:try_start_65 .. :try_end_65} :catch_18
    .catchall {:try_start_65 .. :try_end_65} :catchall_2d

    if-nez v16, :cond_11

    :try_start_66
    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v2}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v15, Lp70/b7;->CF:Ljava/lang/Object;
    :try_end_66
    .catchall {:try_start_66 .. :try_end_66} :catchall_2c

    if-eqz v5, :cond_12

    :try_start_67
    invoke-static {v5}, Lp90/c7;->DK(Lp90/c7;)V
    :try_end_67
    .catchall {:try_start_67 .. :try_end_67} :catchall_1e

    goto :goto_e

    :catchall_1e
    move-exception v4

    goto/16 :goto_20

    :cond_12
    :goto_e
    :try_start_68
    sget-object v3, Lp90/cr;->CG:Lp90/cr;

    new-instance v16, Lf67/b3;
    :try_end_68
    .catchall {:try_start_68 .. :try_end_68} :catchall_2c

    const/16 v20, 0x1

    if-nez v0, :cond_13

    const/16 v20, 0x0

    :cond_13
    move-object/from16 v17, v9

    move-object/from16 v18, v23

    move-object/from16 v19, v34

    move-wide/from16 v21, v48

    move-object/from16 v23, v42

    move-object/from16 v24, v38

    move-object/from16 v25, v10

    move-object/from16 v26, v6

    move-object/from16 v27, v15

    :try_start_69
    invoke-direct/range {v16 .. v27}, Lf67/b3;-><init>(Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b2;Ld85/z;ZJLjava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Lp70/b5;Lp70/b7;Lp70/b7;)V
    :try_end_69
    .catchall {:try_start_69 .. :try_end_69} :catchall_2b

    :try_start_6a
    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v2, v45

    iput-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    move-object/from16 v2, v33

    iput-object v2, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v2, v37

    iput-object v2, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v2, v39

    iput-object v2, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v2, v35

    iput-object v2, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    move-object/from16 v2, v41

    iput-object v2, v8, Lf67/b1;->K2:Lp70/b2;
    :try_end_6a
    .catchall {:try_start_6a .. :try_end_6a} :catchall_2a

    move-object/from16 v2, v42

    :try_start_6b
    iput-object v2, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_6b
    .catchall {:try_start_6b .. :try_end_6b} :catchall_29

    :try_start_6c
    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;
    :try_end_6c
    .catchall {:try_start_6c .. :try_end_6c} :catchall_28

    move-object/from16 v2, v38

    :try_start_6d
    iput-object v2, v8, Lf67/b1;->K5:Ljava/lang/String;
    :try_end_6d
    .catchall {:try_start_6d .. :try_end_6d} :catchall_27

    move-object/from16 v2, v40

    :try_start_6e
    iput-object v2, v8, Lf67/b1;->K6:Ljava/lang/String;
    :try_end_6e
    .catchall {:try_start_6e .. :try_end_6e} :catchall_26

    move-object/from16 v2, p4

    :try_start_6f
    iput-object v2, v8, Lf67/b1;->K7:Lp70/b2;
    :try_end_6f
    .catchall {:try_start_6f .. :try_end_6f} :catchall_25

    :try_start_70
    iput-object v12, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    move-object/from16 v2, v34

    iput-object v2, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    iput-object v12, v8, Lf67/b1;->KC:Lp70/b6;

    iput-object v12, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KH:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KJ:Lb05/dh;
    :try_end_70
    .catchall {:try_start_70 .. :try_end_70} :catchall_24

    move/from16 v2, v44

    :try_start_71
    iput v2, v8, Lf67/b1;->KK:I
    :try_end_71
    .catchall {:try_start_71 .. :try_end_71} :catchall_23

    move-wide/from16 v4, v48

    :try_start_72
    iput-wide v4, v8, Lf67/b1;->KQ:J
    :try_end_72
    .catchall {:try_start_72 .. :try_end_72} :catchall_22

    move/from16 v2, v36

    :try_start_73
    iput v2, v8, Lf67/b1;->KL:I
    :try_end_73
    .catchall {:try_start_73 .. :try_end_73} :catchall_21

    :try_start_74
    iput v0, v8, Lf67/b1;->KM:I
    :try_end_74
    .catchall {:try_start_74 .. :try_end_74} :catchall_20

    const/4 v2, 0x1

    :try_start_75
    iput v2, v8, Lf67/b1;->KN:I

    const/16 v2, 0x8

    iput-byte v2, v8, Lf67/b1;->KS:B

    move-object/from16 v2, v16

    invoke-static {v3, v2, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v2
    :try_end_75
    .catchall {:try_start_75 .. :try_end_75} :catchall_1f

    move-object/from16 v3, v43

    const/16 v47, 0x1

    if-ne v2, v3, :cond_16

    goto/16 :goto_2d

    :catchall_1f
    move-exception v4

    goto/16 :goto_20

    :catchall_20
    move-exception v4

    goto/16 :goto_20

    :catchall_21
    move-exception v4

    goto/16 :goto_20

    :catchall_22
    move-exception v4

    goto/16 :goto_20

    :catchall_23
    move-exception v4

    goto/16 :goto_20

    :catchall_24
    move-exception v4

    goto/16 :goto_20

    :catchall_25
    move-exception v4

    goto/16 :goto_20

    :catchall_26
    move-exception v4

    goto/16 :goto_20

    :catchall_27
    move-exception v4

    goto/16 :goto_20

    :catchall_28
    move-exception v4

    goto/16 :goto_20

    :catchall_29
    move-exception v4

    goto/16 :goto_20

    :catchall_2a
    move-exception v4

    goto/16 :goto_20

    :catchall_2b
    move-exception v4

    goto/16 :goto_20

    :catchall_2c
    move-exception v4

    goto/16 :goto_20

    :catchall_2d
    move-exception v28

    goto/16 :goto_1d

    :catch_18
    move-exception v16

    goto/16 :goto_14

    :catchall_2e
    move-exception v28

    goto/16 :goto_1d

    :catch_19
    move-exception v16

    goto/16 :goto_14

    :catchall_2f
    move-exception v28

    goto/16 :goto_1d

    :catch_1a
    move-exception v16

    goto/16 :goto_14

    :catchall_30
    move-exception v28

    goto/16 :goto_1d

    :catch_1b
    move-exception v16

    goto/16 :goto_14

    :catchall_31
    move-exception v28

    goto/16 :goto_1d

    :catch_1c
    move-exception v16

    goto/16 :goto_14

    :catchall_32
    move-exception v28

    goto/16 :goto_1d

    :catch_1d
    move-exception v16

    goto/16 :goto_14

    :catchall_33
    move-exception v28

    goto/16 :goto_1d

    :catch_1e
    move-exception v16

    goto/16 :goto_14

    :catchall_34
    move-exception v28

    goto/16 :goto_1d

    :catch_1f
    move-exception v16

    goto/16 :goto_14

    :catchall_35
    move-exception v28

    goto/16 :goto_1d

    :catch_20
    move-exception v16

    goto/16 :goto_14

    :catchall_36
    move-exception v28

    goto/16 :goto_1d

    :catch_21
    move-exception v16

    goto/16 :goto_14

    :catchall_37
    move-exception v28

    goto/16 :goto_1d

    :catch_22
    move-exception v16

    goto/16 :goto_14

    :catchall_38
    move-exception v28

    goto/16 :goto_1d

    :catch_23
    move-exception v16

    goto/16 :goto_14

    :catchall_39
    move-exception v28

    goto/16 :goto_1d

    :catch_24
    move-exception v16

    goto/16 :goto_14

    :catchall_3a
    move-exception v28

    goto/16 :goto_1d

    :catch_25
    move-exception v16

    goto/16 :goto_14

    :catchall_3b
    move-exception v28

    goto/16 :goto_1d

    :catch_26
    move-exception v16

    goto/16 :goto_14

    :catchall_3c
    move-exception v28

    goto/16 :goto_1d

    :catch_27
    move-exception v16

    goto :goto_14

    :catchall_3d
    move-exception v28

    goto/16 :goto_1d

    :catch_28
    move-exception v16

    goto :goto_14

    :catchall_3e
    move-exception v28

    goto/16 :goto_1d

    :catch_29
    move-exception v16

    goto :goto_14

    :catchall_3f
    move-exception v28

    goto/16 :goto_1d

    :catch_2a
    move-exception v16

    goto :goto_14

    :catchall_40
    move-exception v28

    :goto_f
    const/4 v5, 0x0

    goto/16 :goto_1d

    :catch_2b
    move-exception v16

    :goto_10
    const/4 v5, 0x0

    goto :goto_14

    :catchall_41
    move-exception v28

    goto :goto_f

    :catch_2c
    move-exception v16

    goto :goto_10

    :catchall_42
    move-exception v28

    goto :goto_f

    :catch_2d
    move-exception v16

    goto :goto_10

    :catchall_43
    move-exception v28

    :goto_11
    const/4 v5, 0x0

    goto/16 :goto_1d

    :catch_2e
    move-exception v16

    :goto_12
    const/4 v5, 0x0

    goto :goto_14

    :catchall_44
    move-exception v28

    goto :goto_11

    :catch_2f
    move-exception v16

    goto :goto_12

    :catchall_45
    move-exception v28

    goto :goto_11

    :catch_30
    move-exception v16

    goto :goto_12

    :catchall_46
    move-exception v28

    goto :goto_11

    :catch_31
    move-exception v16

    goto :goto_12

    :catchall_47
    move-exception v28

    goto :goto_11

    :catch_32
    move-exception v16

    goto :goto_12

    :catchall_48
    move-exception v28

    goto :goto_11

    :catch_33
    move-exception v16

    goto :goto_12

    :catchall_49
    move-exception v28

    goto :goto_11

    :catch_34
    move-exception v16

    goto :goto_12

    :catchall_4a
    move-exception v28

    goto :goto_11

    :catch_35
    move-exception v16

    goto :goto_12

    :catchall_4b
    move-exception v28

    goto :goto_11

    :catch_36
    move-exception v16

    goto :goto_12

    :catchall_4c
    move-exception v28

    goto :goto_11

    :catch_37
    move-exception v16

    goto :goto_12

    :catchall_4d
    move-exception v28

    goto :goto_11

    :catch_38
    move-exception v16

    goto :goto_12

    :catchall_4e
    move-exception v28

    goto :goto_11

    :catch_39
    move-exception v16

    goto :goto_12

    :catchall_4f
    move-exception v28

    goto :goto_11

    :catch_3a
    move-exception v16

    goto :goto_12

    :catchall_50
    move-exception v28

    goto :goto_11

    :catch_3b
    move-exception v16

    goto :goto_12

    :catchall_51
    move-exception v28

    goto :goto_11

    :catch_3c
    move-exception v16

    goto :goto_12

    :catchall_52
    move-exception v28

    goto :goto_11

    :catch_3d
    move-exception v16

    goto :goto_12

    :catchall_53
    move-exception v28

    goto :goto_11

    :catch_3e
    move-exception v16

    goto :goto_12

    :catchall_54
    move-exception v28

    goto :goto_11

    :catch_3f
    move-exception v16

    goto :goto_12

    :catchall_55
    move-exception v28

    goto :goto_11

    :catch_40
    move-exception v16

    goto :goto_12

    :catchall_56
    move-exception v28

    goto/16 :goto_9

    :catch_41
    move-exception v16

    goto/16 :goto_a

    :catch_42
    move-exception v16

    :goto_13
    const/4 v5, 0x0

    :try_start_76
    throw v16
    :try_end_76
    .catch Ljava/util/concurrent/CancellationException; {:try_start_76 .. :try_end_76} :catch_43
    .catchall {:try_start_76 .. :try_end_76} :catchall_57

    :catchall_57
    move-exception v28

    goto/16 :goto_1d

    :catch_43
    move-exception v16

    :goto_14
    :try_start_77
    invoke-interface/range {p10 .. p10}, Lp58/f;->getContext()Lp58/k;

    move-result-object v2

    invoke-static {v2}, Lp90/b9;->BB(Lp58/k;)Z

    move-result v2
    :try_end_77
    .catchall {:try_start_77 .. :try_end_77} :catchall_88

    if-eqz v2, :cond_22

    :try_start_78
    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v2}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v15, Lp70/b7;->CF:Ljava/lang/Object;
    :try_end_78
    .catchall {:try_start_78 .. :try_end_78} :catchall_86

    if-eqz v5, :cond_14

    :try_start_79
    invoke-static {v5}, Lp90/c7;->DK(Lp90/c7;)V
    :try_end_79
    .catchall {:try_start_79 .. :try_end_79} :catchall_58

    goto :goto_15

    :catchall_58
    move-exception v4

    goto/16 :goto_20

    :cond_14
    :goto_15
    :try_start_7a
    sget-object v3, Lp90/cr;->CG:Lp90/cr;

    new-instance v16, Lf67/b3;
    :try_end_7a
    .catchall {:try_start_7a .. :try_end_7a} :catchall_86

    const/16 v20, 0x1

    if-nez v0, :cond_15

    const/16 v20, 0x0

    :cond_15
    move-object/from16 v17, v9

    move-object/from16 v18, v23

    move-object/from16 v19, v34

    move-wide/from16 v21, v48

    move-object/from16 v23, v42

    move-object/from16 v24, v38

    move-object/from16 v25, v10

    move-object/from16 v26, v6

    move-object/from16 v27, v15

    :try_start_7b
    invoke-direct/range {v16 .. v27}, Lf67/b3;-><init>(Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b2;Ld85/z;ZJLjava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Lp70/b5;Lp70/b7;Lp70/b7;)V
    :try_end_7b
    .catchall {:try_start_7b .. :try_end_7b} :catchall_85

    :try_start_7c
    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v2, v45

    iput-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    move-object/from16 v2, v33

    iput-object v2, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v2, v37

    iput-object v2, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v2, v39

    iput-object v2, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v2, v35

    iput-object v2, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    move-object/from16 v2, v41

    iput-object v2, v8, Lf67/b1;->K2:Lp70/b2;
    :try_end_7c
    .catchall {:try_start_7c .. :try_end_7c} :catchall_84

    move-object/from16 v2, v42

    :try_start_7d
    iput-object v2, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_7d
    .catchall {:try_start_7d .. :try_end_7d} :catchall_83

    :try_start_7e
    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;
    :try_end_7e
    .catchall {:try_start_7e .. :try_end_7e} :catchall_82

    move-object/from16 v2, v38

    :try_start_7f
    iput-object v2, v8, Lf67/b1;->K5:Ljava/lang/String;
    :try_end_7f
    .catchall {:try_start_7f .. :try_end_7f} :catchall_81

    move-object/from16 v2, v40

    :try_start_80
    iput-object v2, v8, Lf67/b1;->K6:Ljava/lang/String;
    :try_end_80
    .catchall {:try_start_80 .. :try_end_80} :catchall_80

    move-object/from16 v2, p4

    :try_start_81
    iput-object v2, v8, Lf67/b1;->K7:Lp70/b2;
    :try_end_81
    .catchall {:try_start_81 .. :try_end_81} :catchall_7f

    :try_start_82
    iput-object v12, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    move-object/from16 v2, v34

    iput-object v2, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    iput-object v12, v8, Lf67/b1;->KC:Lp70/b6;

    iput-object v12, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KH:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KJ:Lb05/dh;
    :try_end_82
    .catchall {:try_start_82 .. :try_end_82} :catchall_7e

    move/from16 v2, v44

    :try_start_83
    iput v2, v8, Lf67/b1;->KK:I
    :try_end_83
    .catchall {:try_start_83 .. :try_end_83} :catchall_7d

    move-wide/from16 v4, v48

    :try_start_84
    iput-wide v4, v8, Lf67/b1;->KQ:J
    :try_end_84
    .catchall {:try_start_84 .. :try_end_84} :catchall_7c

    move/from16 v2, v36

    :try_start_85
    iput v2, v8, Lf67/b1;->KL:I
    :try_end_85
    .catchall {:try_start_85 .. :try_end_85} :catchall_7b

    :try_start_86
    iput v0, v8, Lf67/b1;->KM:I
    :try_end_86
    .catchall {:try_start_86 .. :try_end_86} :catchall_7a

    move/from16 v2, v47

    :try_start_87
    iput v2, v8, Lf67/b1;->KN:I

    const/16 v2, 0x9

    iput-byte v2, v8, Lf67/b1;->KS:B

    move-object/from16 v2, v16

    invoke-static {v3, v2, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v2
    :try_end_87
    .catchall {:try_start_87 .. :try_end_87} :catchall_79

    move-object/from16 v3, v43

    if-eq v2, v3, :cond_3e

    :cond_16
    :goto_16
    move-object v14, v1

    if-eqz v47, :cond_17

    move-object/from16 v3, v41

    :try_start_88
    iget-boolean v2, v3, Lp70/b2;->CF:Z

    if-nez v2, :cond_17

    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v2, v45

    iput-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    move-object/from16 v2, v33

    iput-object v2, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v2, v37

    iput-object v2, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v2, v39

    iput-object v2, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v2, v35

    iput-object v2, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;
    :try_end_88
    .catchall {:try_start_88 .. :try_end_88} :catchall_66

    :try_start_89
    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iput-object v3, v8, Lf67/b1;->K2:Lp70/b2;
    :try_end_89
    .catchall {:try_start_89 .. :try_end_89} :catchall_65

    move-object/from16 v2, v42

    :try_start_8a
    iput-object v2, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_8a
    .catchall {:try_start_8a .. :try_end_8a} :catchall_64

    :try_start_8b
    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;
    :try_end_8b
    .catchall {:try_start_8b .. :try_end_8b} :catchall_63

    move-object/from16 v2, v38

    :try_start_8c
    iput-object v2, v8, Lf67/b1;->K5:Ljava/lang/String;
    :try_end_8c
    .catchall {:try_start_8c .. :try_end_8c} :catchall_62

    move-object/from16 v2, v40

    :try_start_8d
    iput-object v2, v8, Lf67/b1;->K6:Ljava/lang/String;
    :try_end_8d
    .catchall {:try_start_8d .. :try_end_8d} :catchall_61

    move-object/from16 v2, p4

    :try_start_8e
    iput-object v2, v8, Lf67/b1;->K7:Lp70/b2;
    :try_end_8e
    .catchall {:try_start_8e .. :try_end_8e} :catchall_60

    :try_start_8f
    iput-object v12, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iput-object v12, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    iput-object v12, v8, Lf67/b1;->KC:Lp70/b6;

    iput-object v12, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;

    iput-object v1, v8, Lf67/b1;->KH:Ljava/lang/Object;
    :try_end_8f
    .catchall {:try_start_8f .. :try_end_8f} :catchall_5f

    move/from16 v2, v44

    :try_start_90
    iput v2, v8, Lf67/b1;->KK:I
    :try_end_90
    .catchall {:try_start_90 .. :try_end_90} :catchall_5e

    move-wide/from16 v2, v48

    :try_start_91
    iput-wide v2, v8, Lf67/b1;->KQ:J
    :try_end_91
    .catchall {:try_start_91 .. :try_end_91} :catchall_5d

    move/from16 v2, v36

    :try_start_92
    iput v2, v8, Lf67/b1;->KL:I
    :try_end_92
    .catchall {:try_start_92 .. :try_end_92} :catchall_5c

    :try_start_93
    iput v0, v8, Lf67/b1;->KM:I

    move/from16 v2, v47

    iput v2, v8, Lf67/b1;->KN:I
    :try_end_93
    .catchall {:try_start_93 .. :try_end_93} :catchall_5b

    const/16 v2, 0xb

    :try_start_94
    iput-byte v2, v8, Lf67/b1;->KS:B

    move-object/from16 v2, v34

    invoke-interface {v2, v8}, Ld85/z;->F(Lp58/f;)Ljava/lang/Object;

    move-result-object v16
    :try_end_94
    .catchall {:try_start_94 .. :try_end_94} :catchall_5a

    move-object/from16 v2, v16

    move-object/from16 v3, v43

    if-eq v2, v3, :cond_3e

    :goto_17
    :try_start_95
    check-cast v16, Ljava/lang/Boolean;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2
    :try_end_95
    .catchall {:try_start_95 .. :try_end_95} :catchall_59

    const/4 v4, 0x1

    if-eqz v2, :cond_17

    goto :goto_18

    :catchall_59
    move-exception v4

    goto/16 :goto_20

    :catchall_5a
    move-exception v4

    goto/16 :goto_20

    :catchall_5b
    move-exception v4

    goto/16 :goto_20

    :catchall_5c
    move-exception v4

    goto/16 :goto_20

    :catchall_5d
    move-exception v4

    goto/16 :goto_20

    :catchall_5e
    move-exception v4

    goto/16 :goto_20

    :catchall_5f
    move-exception v4

    goto/16 :goto_20

    :catchall_60
    move-exception v4

    goto/16 :goto_20

    :catchall_61
    move-exception v4

    goto/16 :goto_20

    :catchall_62
    move-exception v4

    goto/16 :goto_20

    :catchall_63
    move-exception v4

    goto/16 :goto_20

    :catchall_64
    move-exception v4

    goto/16 :goto_20

    :catchall_65
    move-exception v4

    goto/16 :goto_20

    :catchall_66
    move-exception v4

    goto/16 :goto_20

    :cond_17
    const/4 v4, 0x0

    :goto_18
    :try_start_96
    iget-object v2, v6, Lp70/b7;->CF:Ljava/lang/Object;
    :try_end_96
    .catchall {:try_start_96 .. :try_end_96} :catchall_78

    const/4 v5, 0x1

    if-nez v2, :cond_18

    const/4 v5, 0x0

    :cond_18
    move-wide/from16 v2, v48

    :try_start_97
    invoke-static {v15, v9, v2, v3}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->R(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;J)J

    move-result-wide v2

    invoke-virtual {v14, v4, v5, v2, v3}, Lf67/g;->C(ZZJ)Z

    move-result v2
    :try_end_97
    .catchall {:try_start_97 .. :try_end_97} :catchall_77

    if-eqz v2, :cond_1a

    const-wide/16 v2, 0x0

    if-eqz v45, :cond_19

    :try_start_98
    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v2}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    move-object/from16 v4, v45

    invoke-virtual {v4, v2, v3}, Lb19/c2;->G(J)J

    move-result-wide v2
    :try_end_98
    .catchall {:try_start_98 .. :try_end_98} :catchall_67

    goto :goto_19

    :catchall_67
    move-exception v4

    goto/16 :goto_20

    :cond_19
    :goto_19
    cmp-long v2, v2, v52

    const/4 v3, 0x1

    if-eqz v2, :cond_1b

    :cond_1a
    const/4 v3, 0x0

    :cond_1b
    move-object/from16 v14, v41

    :try_start_99
    iget-boolean v2, v14, Lp70/b2;->CF:Z
    :try_end_99
    .catchall {:try_start_99 .. :try_end_99} :catchall_77

    move-object/from16 v4, v46

    if-nez v2, :cond_1d

    if-eqz v47, :cond_1c

    :try_start_9a
    new-instance v4, Lf67/k;

    invoke-direct {v4, v3}, Lf67/k;-><init>(Z)V
    :try_end_9a
    .catchall {:try_start_9a .. :try_end_9a} :catchall_67

    goto :goto_1a

    :cond_1c
    :try_start_9b
    new-instance v4, Lf67/j;

    invoke-direct {v4, v12}, Lf67/j;-><init>(Lcom/anthropic/claude/bardhub/BardError;)V

    :cond_1d
    :goto_1a
    iget-object v2, v6, Lp70/b7;->CF:Ljava/lang/Object;
    :try_end_9b
    .catchall {:try_start_9b .. :try_end_9b} :catchall_77

    if-nez v2, :cond_1e

    if-eqz v13, :cond_1e

    :try_start_9c
    new-instance v2, Ljava/io/IOException;

    const-string v5, "the stream ended before its first event"

    invoke-direct {v2, v5}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v2, v12}, Lf14/c4;->C(Ljava/lang/Throwable;Z)V
    :try_end_9c
    .catchall {:try_start_9c .. :try_end_9c} :catchall_67

    :cond_1e
    const/16 v16, 0x1

    if-nez v0, :cond_1f

    const/16 v16, 0x0

    :cond_1f
    move-wide/from16 v17, v48

    move-object/from16 v19, v42

    move-object/from16 v20, v38

    move-object/from16 v21, v10

    move-object/from16 v22, v6

    move-object/from16 v23, v15

    move-object/from16 v24, v9

    move-object/from16 v25, v4

    :try_start_9d
    invoke-static/range {v16 .. v25}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->N(ZJLjava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Lp70/b5;Lp70/b7;Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/n;)Lf67/b;

    move-result-object v16
    :try_end_9d
    .catchall {:try_start_9d .. :try_end_9d} :catchall_76

    :try_start_9e
    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v2, v45

    iput-object v2, v8, Lf67/b1;->CG:Lb19/c2;
    :try_end_9e
    .catchall {:try_start_9e .. :try_end_9e} :catchall_75

    :try_start_9f
    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;
    :try_end_9f
    .catchall {:try_start_9f .. :try_end_9f} :catchall_74

    move-object/from16 v2, v33

    :try_start_a0
    iput-object v2, v8, Lf67/b1;->CM:Lp70/b2;
    :try_end_a0
    .catchall {:try_start_a0 .. :try_end_a0} :catchall_73

    :try_start_a1
    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v2, v37

    iput-object v2, v8, Lf67/b1;->CP:Lp70/b2;
    :try_end_a1
    .catchall {:try_start_a1 .. :try_end_a1} :catchall_72

    move-object/from16 v2, v39

    :try_start_a2
    iput-object v2, v8, Lf67/b1;->JX:Lp70/b2;
    :try_end_a2
    .catchall {:try_start_a2 .. :try_end_a2} :catchall_71

    move-object/from16 v2, v35

    :try_start_a3
    iput-object v2, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iput-object v14, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v2, v42

    iput-object v2, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_a3
    .catchall {:try_start_a3 .. :try_end_a3} :catchall_70

    :try_start_a4
    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;

    move-object/from16 v2, v38

    iput-object v2, v8, Lf67/b1;->K5:Ljava/lang/String;
    :try_end_a4
    .catchall {:try_start_a4 .. :try_end_a4} :catchall_6d

    move-object/from16 v2, v40

    :try_start_a5
    iput-object v2, v8, Lf67/b1;->K6:Ljava/lang/String;
    :try_end_a5
    .catchall {:try_start_a5 .. :try_end_a5} :catchall_6f

    move-object/from16 v2, p4

    :try_start_a6
    iput-object v2, v8, Lf67/b1;->K7:Lp70/b2;
    :try_end_a6
    .catchall {:try_start_a6 .. :try_end_a6} :catchall_6e

    :try_start_a7
    iput-object v12, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iput-object v12, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    iput-object v12, v8, Lf67/b1;->KC:Lp70/b6;

    iput-object v12, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KH:Ljava/lang/Object;
    :try_end_a7
    .catchall {:try_start_a7 .. :try_end_a7} :catchall_6d

    move/from16 v2, v44

    :try_start_a8
    iput v2, v8, Lf67/b1;->KK:I

    move-wide/from16 v4, v48

    iput-wide v4, v8, Lf67/b1;->KQ:J
    :try_end_a8
    .catchall {:try_start_a8 .. :try_end_a8} :catchall_6c

    move/from16 v2, v36

    :try_start_a9
    iput v2, v8, Lf67/b1;->KL:I
    :try_end_a9
    .catchall {:try_start_a9 .. :try_end_a9} :catchall_6b

    :try_start_aa
    iput v0, v8, Lf67/b1;->KM:I

    move/from16 v2, v47

    iput v2, v8, Lf67/b1;->KN:I

    iput v3, v8, Lf67/b1;->KP:I

    const/16 v2, 0xc

    iput-byte v2, v8, Lf67/b1;->KS:B

    move-object/from16 v2, v16

    invoke-virtual {v9, v2, v8}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->J(Lf67/b;Lp58/f;)Ljava/lang/Object;

    move-result-object v2
    :try_end_aa
    .catchall {:try_start_aa .. :try_end_aa} :catchall_6a

    move-object/from16 v4, v43

    if-eq v2, v4, :cond_3e

    :goto_1b
    if-eqz v3, :cond_21

    :try_start_ab
    iget-object v2, v6, Lp70/b7;->CF:Ljava/lang/Object;

    if-eqz v2, :cond_20

    invoke-virtual {v1}, Lf67/g;->B()Z

    move-result v2
    :try_end_ab
    .catchall {:try_start_ab .. :try_end_ab} :catchall_69

    if-nez v2, :cond_20

    :try_start_ac
    iput v12, v10, Lp70/b5;->CF:I

    goto :goto_1c

    :catchall_68
    move-exception v4

    goto/16 :goto_20

    :catchall_69
    move-exception v4

    goto/16 :goto_20

    :cond_20
    :goto_1c
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_ac
    .catchall {:try_start_ac .. :try_end_ac} :catchall_68

    invoke-static {}, Lf67/c;->B()V

    return-object v0

    :cond_21
    invoke-static {}, Lf67/c;->B()V

    goto/16 :goto_2a

    :catchall_6a
    move-exception v4

    goto/16 :goto_20

    :catchall_6b
    move-exception v4

    goto/16 :goto_20

    :catchall_6c
    move-exception v4

    goto/16 :goto_20

    :catchall_6d
    move-exception v4

    goto/16 :goto_20

    :catchall_6e
    move-exception v4

    goto/16 :goto_20

    :catchall_6f
    move-exception v4

    goto/16 :goto_20

    :catchall_70
    move-exception v4

    goto/16 :goto_20

    :catchall_71
    move-exception v4

    goto/16 :goto_20

    :catchall_72
    move-exception v4

    goto/16 :goto_20

    :catchall_73
    move-exception v4

    goto/16 :goto_20

    :catchall_74
    move-exception v4

    goto/16 :goto_20

    :catchall_75
    move-exception v4

    goto/16 :goto_20

    :catchall_76
    move-exception v4

    goto/16 :goto_20

    :catchall_77
    move-exception v4

    goto/16 :goto_20

    :catchall_78
    move-exception v4

    goto/16 :goto_20

    :catchall_79
    move-exception v4

    goto/16 :goto_20

    :catchall_7a
    move-exception v4

    goto/16 :goto_20

    :catchall_7b
    move-exception v4

    goto/16 :goto_20

    :catchall_7c
    move-exception v4

    goto/16 :goto_20

    :catchall_7d
    move-exception v4

    goto/16 :goto_20

    :catchall_7e
    move-exception v4

    goto/16 :goto_20

    :catchall_7f
    move-exception v4

    goto/16 :goto_20

    :catchall_80
    move-exception v4

    goto/16 :goto_20

    :catchall_81
    move-exception v4

    goto/16 :goto_20

    :catchall_82
    move-exception v4

    goto/16 :goto_20

    :catchall_83
    move-exception v4

    goto/16 :goto_20

    :catchall_84
    move-exception v4

    goto/16 :goto_20

    :catchall_85
    move-exception v4

    goto/16 :goto_20

    :catchall_86
    move-exception v4

    goto/16 :goto_20

    :cond_22
    move-object/from16 v2, v23

    const/4 v3, 0x1

    :try_start_ad
    iput-boolean v3, v2, Lp70/b2;->CF:Z

    throw v16
    :try_end_ad
    .catchall {:try_start_ad .. :try_end_ad} :catchall_87

    :catchall_87
    move-exception v28

    goto :goto_1d

    :catchall_88
    move-exception v28

    :goto_1d
    :try_start_ae
    iget-object v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v2}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v2

    iput-object v2, v15, Lp70/b7;->CF:Ljava/lang/Object;
    :try_end_ae
    .catchall {:try_start_ae .. :try_end_ae} :catchall_9b

    if-eqz v5, :cond_23

    :try_start_af
    invoke-static {v5}, Lp90/c7;->DK(Lp90/c7;)V
    :try_end_af
    .catchall {:try_start_af .. :try_end_af} :catchall_89

    goto :goto_1e

    :catchall_89
    move-exception v4

    goto/16 :goto_20

    :cond_23
    :goto_1e
    :try_start_b0
    sget-object v3, Lp90/cr;->CG:Lp90/cr;
    :try_end_b0
    .catchall {:try_start_b0 .. :try_end_b0} :catchall_9b

    :try_start_b1
    new-instance v16, Lf67/b3;
    :try_end_b1
    .catchall {:try_start_b1 .. :try_end_b1} :catchall_9a

    const/16 v20, 0x1

    if-nez v0, :cond_24

    const/16 v20, 0x0

    :cond_24
    move-object/from16 v17, v9

    move-object/from16 v18, v23

    move-object/from16 v19, v34

    move-wide/from16 v21, v48

    move-object/from16 v23, v42

    move-object/from16 v24, v38

    move-object/from16 v25, v10

    move-object/from16 v26, v6

    move-object/from16 v27, v15

    :try_start_b2
    invoke-direct/range {v16 .. v27}, Lf67/b3;-><init>(Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b2;Ld85/z;ZJLjava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Lp70/b5;Lp70/b7;Lp70/b7;)V

    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v2, v45

    iput-object v2, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v1, v8, Lf67/b1;->CH:Lf67/g;
    :try_end_b2
    .catchall {:try_start_b2 .. :try_end_b2} :catchall_99

    :try_start_b3
    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;
    :try_end_b3
    .catchall {:try_start_b3 .. :try_end_b3} :catchall_98

    :try_start_b4
    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;
    :try_end_b4
    .catchall {:try_start_b4 .. :try_end_b4} :catchall_97

    move-object/from16 v2, v33

    :try_start_b5
    iput-object v2, v8, Lf67/b1;->CM:Lp70/b2;
    :try_end_b5
    .catchall {:try_start_b5 .. :try_end_b5} :catchall_96

    :try_start_b6
    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;
    :try_end_b6
    .catchall {:try_start_b6 .. :try_end_b6} :catchall_95

    move-object/from16 v2, v37

    :try_start_b7
    iput-object v2, v8, Lf67/b1;->CP:Lp70/b2;
    :try_end_b7
    .catchall {:try_start_b7 .. :try_end_b7} :catchall_94

    move-object/from16 v2, v39

    :try_start_b8
    iput-object v2, v8, Lf67/b1;->JX:Lp70/b2;
    :try_end_b8
    .catchall {:try_start_b8 .. :try_end_b8} :catchall_93

    move-object/from16 v2, v35

    :try_start_b9
    iput-object v2, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;
    :try_end_b9
    .catchall {:try_start_b9 .. :try_end_b9} :catchall_92

    move-object/from16 v2, v41

    :try_start_ba
    iput-object v2, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v2, v42

    iput-object v2, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;
    :try_end_ba
    .catchall {:try_start_ba .. :try_end_ba} :catchall_91

    :try_start_bb
    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;

    move-object/from16 v2, v38

    iput-object v2, v8, Lf67/b1;->K5:Ljava/lang/String;
    :try_end_bb
    .catchall {:try_start_bb .. :try_end_bb} :catchall_8b

    move-object/from16 v2, v40

    :try_start_bc
    iput-object v2, v8, Lf67/b1;->K6:Ljava/lang/String;
    :try_end_bc
    .catchall {:try_start_bc .. :try_end_bc} :catchall_90

    move-object/from16 v2, p4

    :try_start_bd
    iput-object v2, v8, Lf67/b1;->K7:Lp70/b2;
    :try_end_bd
    .catchall {:try_start_bd .. :try_end_bd} :catchall_8f

    :try_start_be
    iput-object v12, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iput-object v12, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    iput-object v12, v8, Lf67/b1;->KC:Lp70/b6;

    iput-object v12, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;

    move-object/from16 v2, v28

    iput-object v2, v8, Lf67/b1;->KH:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KJ:Lb05/dh;
    :try_end_be
    .catchall {:try_start_be .. :try_end_be} :catchall_8b

    move/from16 v2, v44

    :try_start_bf
    iput v2, v8, Lf67/b1;->KK:I

    move-wide/from16 v4, v48

    iput-wide v4, v8, Lf67/b1;->KQ:J
    :try_end_bf
    .catchall {:try_start_bf .. :try_end_bf} :catchall_8e

    move/from16 v2, v36

    :try_start_c0
    iput v2, v8, Lf67/b1;->KL:I
    :try_end_c0
    .catchall {:try_start_c0 .. :try_end_c0} :catchall_8d

    :try_start_c1
    iput v0, v8, Lf67/b1;->KM:I
    :try_end_c1
    .catchall {:try_start_c1 .. :try_end_c1} :catchall_8c

    move/from16 v2, v47

    :try_start_c2
    iput v2, v8, Lf67/b1;->KN:I

    const/16 v2, 0xa

    iput-byte v2, v8, Lf67/b1;->KS:B

    move-object/from16 v2, v16

    invoke-static {v3, v2, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v2
    :try_end_c2
    .catchall {:try_start_c2 .. :try_end_c2} :catchall_8b

    move-object/from16 v3, v43

    if-eq v2, v3, :cond_3e

    :goto_1f
    :try_start_c3
    throw v28
    :try_end_c3
    .catchall {:try_start_c3 .. :try_end_c3} :catchall_8a

    :catchall_8a
    move-exception v4

    goto :goto_20

    :catchall_8b
    move-exception v4

    goto :goto_20

    :catchall_8c
    move-exception v4

    goto :goto_20

    :catchall_8d
    move-exception v4

    goto :goto_20

    :catchall_8e
    move-exception v4

    goto :goto_20

    :catchall_8f
    move-exception v4

    goto :goto_20

    :catchall_90
    move-exception v4

    goto :goto_20

    :catchall_91
    move-exception v4

    goto :goto_20

    :catchall_92
    move-exception v4

    goto :goto_20

    :catchall_93
    move-exception v4

    goto :goto_20

    :catchall_94
    move-exception v4

    goto :goto_20

    :catchall_95
    move-exception v4

    goto :goto_20

    :catchall_96
    move-exception v4

    goto :goto_20

    :catchall_97
    move-exception v4

    goto :goto_20

    :catchall_98
    move-exception v4

    goto :goto_20

    :catchall_99
    move-exception v4

    goto :goto_20

    :catchall_9a
    move-exception v4

    goto :goto_20

    :catchall_9b
    move-exception v4

    goto :goto_20

    :catchall_9c
    move-exception v4

    goto :goto_20

    :catchall_9d
    move-exception v4

    goto :goto_20

    :catchall_9e
    move-exception v4

    goto :goto_20

    :catchall_9f
    move-exception v4

    goto :goto_20

    :catchall_a0
    move-exception v4

    goto :goto_20

    :catchall_a1
    move-exception v4

    goto :goto_20

    :catchall_a2
    move-exception v4

    goto :goto_20

    :catchall_a3
    move-exception v4

    goto :goto_20

    :catchall_a4
    move-exception v4

    goto :goto_20

    :catchall_a5
    move-exception v4

    goto :goto_20

    :catchall_a6
    move-exception v4

    goto :goto_20

    :catchall_a7
    move-exception v4

    goto :goto_20

    :catchall_a8
    move-exception v4

    goto :goto_20

    :catchall_a9
    move-exception v4

    goto :goto_20

    :catchall_aa
    move-exception v4

    goto :goto_20

    :catchall_ab
    move-exception v4

    goto :goto_20

    :catchall_ac
    move-exception v4

    goto :goto_20

    :catchall_ad
    move-exception v4

    :goto_20
    :try_start_c4
    instance-of v2, v4, Ljava/util/concurrent/CancellationException;

    if-eqz v2, :cond_25

    sget-object v5, Lp90/cr;->CG:Lp90/cr;

    new-instance v3, Lf67/z;

    invoke-direct {v3, v7, v9, v12}, Lf67/z;-><init>(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;B)V

    iput-object v12, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v12, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v12, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v12, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v12, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v12, v8, Lf67/b1;->CL:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CN:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->CP:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->JX:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K1:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K2:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K5:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K6:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K7:Lp70/b2;

    iput-object v4, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iput-object v12, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    iput-object v12, v8, Lf67/b1;->KC:Lp70/b6;

    iput-object v12, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KH:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KJ:Lb05/dh;

    move/from16 v1, v44

    iput v1, v8, Lf67/b1;->KK:I

    move-wide/from16 v1, v48

    iput-wide v1, v8, Lf67/b1;->KQ:J

    move/from16 v1, v36

    iput v1, v8, Lf67/b1;->KL:I

    iput v0, v8, Lf67/b1;->KM:I

    const/16 v0, 0xd

    iput-byte v0, v8, Lf67/b1;->KS:B

    invoke-static {v5, v3, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v43

    if-eq v0, v1, :cond_3e

    :goto_21
    throw v4

    :cond_25
    iget-object v2, v6, Lp70/b7;->CF:Ljava/lang/Object;

    const/4 v5, 0x1

    if-nez v2, :cond_26

    const/4 v5, 0x0

    :cond_26
    move-wide/from16 v2, v48

    invoke-static {v15, v9, v2, v3}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->R(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;J)J

    move-result-wide v2

    invoke-virtual {v1, v12, v5, v2, v3}, Lf67/g;->C(ZZJ)Z

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->D(Ljava/lang/Throwable;)Z

    move-result v1

    if-eqz v1, :cond_27

    new-instance v3, Lcom/anthropic/claude/bardhub/BardError$Retryable;

    invoke-direct {v3, v4}, Lcom/anthropic/claude/bardhub/BardError$Retryable;-><init>(Ljava/lang/Throwable;)V

    goto :goto_22

    :cond_27
    sget v1, Lcom/anthropic/claude/bardhub/BardError;->CF:I

    invoke-static {v4}, Lcom/anthropic/claude/bardhub/b;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/bardhub/BardError;

    move-result-object v3

    :goto_22
    instance-of v1, v3, Lcom/anthropic/claude/bardhub/BardError$Retryable;

    if-eqz v1, :cond_2a

    instance-of v1, v4, Lcom/anthropic/claude/conversation/bardhub/connection/TimelineConnection$ClientEventFault;

    if-eqz v1, :cond_2a

    sget-object v14, Lp90/cr;->CG:Lp90/cr;

    new-instance v5, Lf67/b0;

    invoke-direct {v5, v9, v12}, Lf67/b0;-><init>(Lcom/anthropic/claude/conversation/bardhub/connection/b;B)V

    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v1, v45

    iput-object v1, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v12, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    move-object/from16 v1, v33

    iput-object v1, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v1, v37

    iput-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v1, v39

    iput-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v1, v35

    iput-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    move-object/from16 v1, v41

    iput-object v1, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v1, v42

    iput-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;

    move-object/from16 v1, v38

    iput-object v1, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v1, v40

    iput-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v1, p4

    iput-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    iput-object v4, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iput-object v3, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    iput-object v12, v8, Lf67/b1;->KC:Lp70/b6;

    iput-object v12, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KH:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KJ:Lb05/dh;

    move/from16 v1, v44

    iput v1, v8, Lf67/b1;->KK:I

    move-wide/from16 v1, v48

    iput-wide v1, v8, Lf67/b1;->KQ:J

    move/from16 v1, v36

    iput v1, v8, Lf67/b1;->KL:I

    iput v0, v8, Lf67/b1;->KM:I

    const/16 v1, 0xe

    iput-byte v1, v8, Lf67/b1;->KS:B

    invoke-static {v14, v5, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v2, v43

    if-eq v1, v2, :cond_3e

    :goto_23
    const/4 v2, 0x1

    iput-boolean v2, v11, Lp70/b2;->CF:Z

    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v5

    instance-of v1, v5, Lcom/anthropic/claude/conversation/bardhub/KeptFillFailure;

    if-eqz v1, :cond_28

    check-cast v5, Lcom/anthropic/claude/conversation/bardhub/KeptFillFailure;

    goto :goto_24

    :cond_28
    const/4 v5, 0x0

    :goto_24
    if-eqz v5, :cond_29

    iput-boolean v2, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B1:Z

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    const-string v30, "hub conversation kept fill failed"

    new-array v1, v12, [Lg59/b2;

    move-object/from16 v31, v1

    invoke-virtual {v5}, Lcom/anthropic/claude/conversation/bardhub/KeptFillFailure;->B()Lf62/jn;

    move-result-object v32

    const-string v1, "hub_conversation_kept_fill_failed"

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v33

    const/16 v34, 0x20

    invoke-static/range {v29 .. v34}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    goto :goto_25

    :cond_29
    move-object/from16 v5, v33

    iget-boolean v1, v5, Lp70/b2;->CF:Z

    if-nez v1, :cond_2a

    iput-boolean v2, v5, Lp70/b2;->CF:Z

    sget-object v26, Lg59/b1;->B:Lg59/b1;

    new-instance v27, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v4}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v14

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "hub frame handling threw a client exception; re-attaching from scratch: "

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v2, v27

    invoke-direct {v2, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;-><init>(Ljava/lang/String;)V

    const/16 v28, 0x0

    invoke-static/range {v26 .. v32}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_2a
    :goto_25
    sget-object v1, Lf70/v;->B:Lq14/w;

    invoke-static {v4}, Lf70/v;->T(Ljava/lang/Throwable;)Z

    move-result v1

    if-eqz v1, :cond_2b

    iget-object v1, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v1}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    sub-long v16, v1, v48

    iget-wide v1, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->K:J

    cmp-long v1, v16, v1

    const/4 v5, 0x1

    if-gez v1, :cond_2c

    :cond_2b
    const/4 v5, 0x0

    :cond_2c
    instance-of v1, v3, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    if-eqz v1, :cond_2d

    new-instance v46, Lf67/m;

    move-object v1, v3

    check-cast v1, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    move-object/from16 v2, v46

    invoke-direct {v2, v1}, Lf67/m;-><init>(Lcom/anthropic/claude/bardhub/BardError$Terminal;)V

    goto :goto_26

    :cond_2d
    move-object/from16 v1, v41

    iget-boolean v1, v1, Lp70/b2;->CF:Z

    if-nez v1, :cond_2e

    if-nez v5, :cond_2e

    new-instance v46, Lf67/j;

    move-object/from16 v1, v46

    invoke-direct {v1, v3}, Lf67/j;-><init>(Lcom/anthropic/claude/bardhub/BardError;)V

    :cond_2e
    :goto_26
    move-object/from16 v1, v46

    instance-of v1, v1, Lf67/j;

    if-eqz v1, :cond_2f

    invoke-static {v4}, Lg59/q;->H(Ljava/lang/Throwable;)Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_30

    :cond_2f
    const/4 v2, 0x0

    :cond_30
    move-object/from16 v1, v39

    iput-boolean v2, v1, Lp70/b2;->CF:Z

    if-nez v2, :cond_32

    instance-of v1, v4, Lcom/anthropic/claude/conversation/bardhub/connection/TimelineConnection$ClientEventFault;

    if-nez v1, :cond_32

    instance-of v1, v4, Ljava/lang/RuntimeException;

    if-nez v1, :cond_31

    instance-of v1, v4, Ljava/lang/Error;

    if-eqz v1, :cond_32

    :cond_31
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->K(Ljava/lang/Throwable;)V

    :cond_32
    if-eqz v13, :cond_33

    invoke-static {v4}, Lf04/fx;->T(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/sse/SseStreamException;

    move-result-object v1

    invoke-virtual {v13, v1, v12}, Lf14/c4;->C(Ljava/lang/Throwable;Z)V

    :cond_33
    const/16 v16, 0x1

    if-nez v0, :cond_34

    const/16 v16, 0x0

    :cond_34
    move-wide/from16 v17, v48

    move-object/from16 v19, v42

    move-object/from16 v20, v38

    move-object/from16 v21, v10

    move-object/from16 v22, v6

    move-object/from16 v23, v15

    move-object/from16 v24, v9

    move-object/from16 v25, v46

    invoke-static/range {v16 .. v25}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->N(ZJLjava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Lp70/b5;Lp70/b7;Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/n;)Lf67/b;

    move-result-object v14

    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    move-object/from16 v1, v45

    iput-object v1, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v12, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v11, v8, Lf67/b1;->CL:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    move-object/from16 v1, v37

    iput-object v1, v8, Lf67/b1;->CP:Lp70/b2;

    move-object/from16 v1, v39

    iput-object v1, v8, Lf67/b1;->JX:Lp70/b2;

    move-object/from16 v1, v35

    iput-object v1, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v6, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v15, v8, Lf67/b1;->K1:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K2:Lp70/b2;

    move-object/from16 v1, v42

    iput-object v1, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K5:Ljava/lang/String;

    move-object/from16 v1, v40

    iput-object v1, v8, Lf67/b1;->K6:Ljava/lang/String;

    move-object/from16 v1, p4

    iput-object v1, v8, Lf67/b1;->K7:Lp70/b2;

    iput-object v4, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iput-object v3, v8, Lf67/b1;->K9:Ljava/lang/Object;

    move-object/from16 v1, v46

    iput-object v1, v8, Lf67/b1;->KB:Lf67/n;

    iput-object v12, v8, Lf67/b1;->KC:Lp70/b6;

    iput-object v12, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KH:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KJ:Lb05/dh;

    move/from16 v1, v44

    iput v1, v8, Lf67/b1;->KK:I

    move-wide/from16 v1, v48

    iput-wide v1, v8, Lf67/b1;->KQ:J

    move/from16 v1, v36

    iput v1, v8, Lf67/b1;->KL:I

    iput v0, v8, Lf67/b1;->KM:I

    iput v5, v8, Lf67/b1;->KN:I

    const/16 v1, 0xf

    iput-byte v1, v8, Lf67/b1;->KS:B

    invoke-virtual {v9, v14, v8}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->J(Lf67/b;Lp58/f;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v2, v43

    if-eq v1, v2, :cond_3e

    :goto_27
    move-object/from16 v1, v46

    instance-of v1, v1, Lf67/m;

    if-eqz v1, :cond_37

    sget-object v3, Lf67/s;->CH:Lf67/s;

    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v12, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v12, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v12, v8, Lf67/b1;->CL:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CN:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->CP:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->JX:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K1:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K2:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K5:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K6:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K7:Lp70/b2;

    iput-object v4, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iput-object v12, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    move/from16 v1, v44

    iput v1, v8, Lf67/b1;->KK:I

    move-wide/from16 v1, v48

    iput-wide v1, v8, Lf67/b1;->KQ:J

    move/from16 v1, v36

    iput v1, v8, Lf67/b1;->KL:I

    iput v0, v8, Lf67/b1;->KM:I

    iput v5, v8, Lf67/b1;->KN:I

    const/16 v1, 0x10

    iput-byte v1, v8, Lf67/b1;->KS:B

    invoke-static {v7, v9, v3}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/s;)Lp51/b2;

    move-object/from16 v1, v43

    move-object/from16 v2, v51

    if-eq v2, v1, :cond_3e

    :goto_28
    iput-object v12, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v12, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v12, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v13, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v10, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v12, v8, Lf67/b1;->CL:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CN:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->CP:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->JX:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K1:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K2:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K5:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K6:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K7:Lp70/b2;

    iput-object v4, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iput-object v12, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    move/from16 v1, v44

    iput v1, v8, Lf67/b1;->KK:I

    move-wide/from16 v1, v48

    iput-wide v1, v8, Lf67/b1;->KQ:J

    move/from16 v1, v36

    iput v1, v8, Lf67/b1;->KL:I

    iput v0, v8, Lf67/b1;->KM:I

    iput v5, v8, Lf67/b1;->KN:I

    const/16 v0, 0x11

    iput-byte v0, v8, Lf67/b1;->KS:B

    invoke-virtual {v9, v8}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->H(Lp58/f;)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v0, v16

    move-object/from16 v1, v43

    if-eq v0, v1, :cond_3e

    :goto_29
    check-cast v16, Ljava/lang/Boolean;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_36

    if-eqz v13, :cond_35

    invoke-static {v4}, Lf04/fx;->T(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/sse/SseStreamException;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v13, v0, v1}, Lf14/c4;->C(Ljava/lang/Throwable;Z)V

    :cond_35
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_c4
    .catchall {:try_start_c4 .. :try_end_c4} :catchall_ae

    invoke-static {}, Lf67/c;->B()V

    return-object v0

    :cond_36
    :try_start_c5
    iput v12, v10, Lp70/b5;->CF:I

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_c5
    .catchall {:try_start_c5 .. :try_end_c5} :catchall_ae

    invoke-static {}, Lf67/c;->B()V

    return-object v0

    :cond_37
    :try_start_c6
    invoke-static {v4}, Lf04/fx;->C1(Ljava/lang/Throwable;)Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_38

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    cmp-long v1, v1, v52

    if-gtz v1, :cond_39

    :cond_38
    const/4 v3, 0x0

    :cond_39
    move-object/from16 v1, v35

    iput-object v3, v1, Lp70/b7;->CF:Ljava/lang/Object;

    if-eqz v3, :cond_3a

    iget-object v1, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W:Lp92/k;

    invoke-virtual {v1}, Lp92/k;->L()Ljava/lang/Object;
    :try_end_c6
    .catchall {:try_start_c6 .. :try_end_c6} :catchall_ae

    :cond_3a
    invoke-static {}, Lf67/c;->B()V

    :goto_2a
    if-eqz v40, :cond_3b

    invoke-virtual/range {v42 .. v42}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_3b

    move-object/from16 v1, p4

    iget-boolean v1, v1, Lp70/b2;->CF:Z

    if-nez v1, :cond_3b

    const/4 v1, 0x1

    iput-boolean v1, v11, Lp70/b2;->CF:Z

    :cond_3b
    invoke-static {v6, v15, v9}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->S(Lp70/b7;Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;)Ljava/lang/Long;

    move-result-object v1

    const-wide/16 v2, 0x0

    if-eqz v1, :cond_3c

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    :cond_3c
    const-wide/16 v4, 0x1388

    cmp-long v1, v2, v4

    if-ltz v1, :cond_3d

    iput v12, v10, Lp70/b5;->CF:I

    :cond_3d
    iget v1, v10, Lp70/b5;->CF:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v10, Lp70/b5;->CF:I

    :try_start_c7
    iput-object v9, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v12, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v12, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v12, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v12, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v12, v8, Lf67/b1;->CL:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v7, v8, Lf67/b1;->CN:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->CP:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->JX:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K1:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K2:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K5:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K6:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K7:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iput-object v12, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    iput-object v12, v8, Lf67/b1;->KC:Lp70/b6;

    iput-object v12, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KH:Ljava/lang/Object;

    move/from16 v1, v44

    iput v1, v8, Lf67/b1;->KK:I

    move-wide/from16 v1, v48

    iput-wide v1, v8, Lf67/b1;->KQ:J

    move/from16 v1, v36

    iput v1, v8, Lf67/b1;->KL:I

    iput v0, v8, Lf67/b1;->KM:I

    const/16 v1, 0x12

    iput-byte v1, v8, Lf67/b1;->KS:B
    :try_end_c7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c7 .. :try_end_c7} :catch_45

    move-object v1, v9

    move-object v2, v10

    move-object/from16 v3, v35

    move-object/from16 v4, v45

    move-object/from16 v5, v37

    move-object/from16 v6, v39

    :try_start_c8
    invoke-static/range {v1 .. v8}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->V(Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b5;Lp70/b7;Lb19/c2;Lp70/b2;Lp70/b2;Lp70/b7;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_c8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c8 .. :try_end_c8} :catch_44

    move-object/from16 v1, v43

    if-eq v0, v1, :cond_3e

    :goto_2b
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :catch_44
    move-exception v3

    goto :goto_2c

    :catch_45
    move-exception v3

    :goto_2c
    sget-object v5, Lp90/cr;->CG:Lp90/cr;

    new-instance v4, Lf67/z;

    const/4 v1, 0x1

    invoke-direct {v4, v7, v9, v1}, Lf67/z;-><init>(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;B)V

    iput-object v12, v8, Lf67/b1;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v12, v8, Lf67/b1;->CG:Lb19/c2;

    iput-object v12, v8, Lf67/b1;->CH:Lf67/g;

    iput-object v12, v8, Lf67/b1;->CJ:Lf14/c4;

    iput-object v12, v8, Lf67/b1;->CK:Lp70/b5;

    iput-object v12, v8, Lf67/b1;->CL:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CM:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->CN:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->CP:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->JX:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->JZ:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K0:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K1:Lp70/b7;

    iput-object v12, v8, Lf67/b1;->K2:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->K3:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object v12, v8, Lf67/b1;->K4:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K5:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K6:Ljava/lang/String;

    iput-object v12, v8, Lf67/b1;->K7:Lp70/b2;

    iput-object v3, v8, Lf67/b1;->K8:Ljava/lang/Throwable;

    iput-object v12, v8, Lf67/b1;->K9:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KB:Lf67/n;

    iput-object v12, v8, Lf67/b1;->KC:Lp70/b6;

    iput-object v12, v8, Lf67/b1;->KD:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KF:Lp70/b2;

    iput-object v12, v8, Lf67/b1;->KG:Ljava/lang/Object;

    iput-object v12, v8, Lf67/b1;->KH:Ljava/lang/Object;

    move/from16 v1, v44

    iput v1, v8, Lf67/b1;->KK:I

    move-wide/from16 v1, v48

    iput-wide v1, v8, Lf67/b1;->KQ:J

    move/from16 v1, v36

    iput v1, v8, Lf67/b1;->KL:I

    iput v0, v8, Lf67/b1;->KM:I

    const/16 v0, 0x13

    iput-byte v0, v8, Lf67/b1;->KS:B

    invoke-static {v5, v4, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v43

    if-ne v0, v1, :cond_3f

    :cond_3e
    :goto_2d
    return-object v43

    :cond_3f
    :goto_2e
    throw v3

    :catchall_ae
    move-exception v0

    invoke-static {}, Lf67/c;->B()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final N(ZJLjava/util/concurrent/atomic/AtomicReference;Ljava/lang/String;Lp70/b5;Lp70/b7;Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/n;)Lf67/b;
    .locals 6

    invoke-static {p6, p7, p8}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->S(Lp70/b7;Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    const/4 p3, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    sub-long/2addr v0, p1

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    :cond_0
    invoke-static {p7, p8, p1, p2}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->R(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;J)J

    move-result-wide v1

    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p4

    const/4 p6, 0x1

    if-gtz p4, :cond_1

    const/4 p6, 0x0

    :cond_1
    iget p5, p5, Lp70/b5;->CF:I

    add-int/lit8 p7, p5, 0x1

    new-instance v3, Lf67/b;

    move v5, p0

    move-object p0, v4

    move-object v4, p9

    move-wide p4, v1

    invoke-direct/range {v3 .. v13}, Lf67/b;-><init>(Lf67/n;ZLjava/lang/Long;JLjava/lang/Long;JZI)V

    return-object v3
.end method

.method public static P(Lp92/p;Lp70/b7;Lp70/b2;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b2;Lp70/b2;Lf14/c4;Lp70/b6;Lp70/b7;Lb05/dh;Lf67/b4;)Ljava/lang/Object;
    .locals 9

    move-object/from16 v5, p9

    move-object/from16 v6, p7

    move-object/from16 v8, p10

    iget-object v3, v8, Lf67/b4;->K0:Ljava/lang/Object;

    iget-byte v0, v8, Lf67/b4;->K1:B

    sget-object v7, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    if-eq v0, v1, :cond_1

    iget-object v4, v8, Lf67/b4;->JZ:Lc61/dt8;

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    goto/16 :goto_3

    :cond_0
    iget-object v5, v8, Lf67/b4;->JX:Lb05/dh;

    iget-object v6, v8, Lf67/b4;->CN:Lp70/b6;

    iget-object p6, v8, Lf67/b4;->CM:Lf14/c4;

    iget-object p5, v8, Lf67/b4;->CL:Lp70/b2;

    iget-object p4, v8, Lf67/b4;->CK:Lp70/b2;

    iget-object p3, v8, Lf67/b4;->CJ:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iget-object p2, v8, Lf67/b4;->CH:Lp70/b2;

    iget-object p1, v8, Lf67/b4;->CG:Lp70/b7;

    iget-object p0, v8, Lf67/b4;->CF:Lp92/p;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget-object v5, v8, Lf67/b4;->JX:Lb05/dh;

    iget-object v0, v8, Lf67/b4;->CP:Lp70/b7;

    move-object/from16 p8, v0

    iget-object v6, v8, Lf67/b4;->CN:Lp70/b6;

    iget-object p6, v8, Lf67/b4;->CM:Lf14/c4;

    iget-object p5, v8, Lf67/b4;->CL:Lp70/b2;

    iget-object p4, v8, Lf67/b4;->CK:Lp70/b2;

    iget-object p3, v8, Lf67/b4;->CJ:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iget-object p2, v8, Lf67/b4;->CH:Lp70/b2;

    iget-object p1, v8, Lf67/b4;->CG:Lp70/b7;

    iget-object p0, v8, Lf67/b4;->CF:Lp92/p;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    check-cast v3, Lp92/t;

    iget-object v0, v3, Lp92/t;->B:Ljava/lang/Object;

    goto :goto_0

    :cond_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iput-object p0, v8, Lf67/b4;->CF:Lp92/p;

    iput-object p1, v8, Lf67/b4;->CG:Lp70/b7;

    iput-object p2, v8, Lf67/b4;->CH:Lp70/b2;

    iput-object p3, v8, Lf67/b4;->CJ:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object p4, v8, Lf67/b4;->CK:Lp70/b2;

    iput-object p5, v8, Lf67/b4;->CL:Lp70/b2;

    iput-object p6, v8, Lf67/b4;->CM:Lf14/c4;

    iput-object v6, v8, Lf67/b4;->CN:Lp70/b6;

    move-object/from16 v0, p8

    iput-object v0, v8, Lf67/b4;->CP:Lp70/b7;

    iput-object v5, v8, Lf67/b4;->JX:Lb05/dh;

    iput-byte v1, v8, Lf67/b4;->K1:B

    invoke-interface {p0, v8}, Lp92/p;->C(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v7, :cond_d

    :goto_0
    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc61/dt8;

    if-nez v4, :cond_4

    invoke-static {v0}, Lp92/t;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_3

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_3
    throw v0

    :cond_4
    iput-object p0, v8, Lf67/b4;->CF:Lp92/p;

    iput-object p1, v8, Lf67/b4;->CG:Lp70/b7;

    iput-object p2, v8, Lf67/b4;->CH:Lp70/b2;

    iput-object p3, v8, Lf67/b4;->CJ:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object p4, v8, Lf67/b4;->CK:Lp70/b2;

    iput-object p5, v8, Lf67/b4;->CL:Lp70/b2;

    iput-object p6, v8, Lf67/b4;->CM:Lf14/c4;

    iput-object v6, v8, Lf67/b4;->CN:Lp70/b6;

    iput-object v2, v8, Lf67/b4;->CP:Lp70/b7;

    iput-object v5, v8, Lf67/b4;->JX:Lb05/dh;

    iput-object v4, v8, Lf67/b4;->JZ:Lc61/dt8;

    const/4 v0, 0x2

    iput-byte v0, v8, Lf67/b4;->K1:B

    sget-object v0, Lf67/s;->CH:Lf67/s;

    move-object/from16 v1, p8

    invoke-static {v1, p3, v0}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/s;)Lp51/b2;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    if-eq v0, v7, :cond_d

    :goto_1
    new-instance p7, Ljava/util/ArrayList;

    invoke-direct/range {p7 .. p7}, Ljava/util/ArrayList;-><init>()V

    new-instance p8, Lp70/b2;

    invoke-direct/range {p8 .. p8}, Ljava/lang/Object;-><init>()V

    new-instance p9, Lp70/b7;

    invoke-direct/range {p9 .. p9}, Ljava/lang/Object;-><init>()V

    new-instance v3, Lp70/b7;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v4, v3, Lp70/b7;->CF:Ljava/lang/Object;

    :goto_2
    iget-object v1, v3, Lp70/b7;->CF:Ljava/lang/Object;

    if-eqz v1, :cond_b

    check-cast v1, Lc61/dt8;

    iget-object v0, v1, Lc61/dt8;->CM:Lc61/lv;

    if-nez v0, :cond_b

    iget-object v0, p1, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_7

    iget-boolean v0, p2, Lp70/b2;->CF:Z

    if-eqz v0, :cond_6

    iget-object v0, v1, Lc61/dt8;->CJ:Lc61/dt4;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lc61/dt4;->G()Lc61/bs6;

    move-result-object v1

    :cond_5
    if-nez v1, :cond_7

    :cond_6
    iget-object v0, p3, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p1, Lp70/b7;->CF:Ljava/lang/Object;

    move-object/from16 v1, p8

    const/4 v0, 0x1

    iput-boolean v0, v1, Lp70/b2;->CF:Z

    :cond_7
    iput-boolean v2, p2, Lp70/b2;->CF:Z

    iget-object v0, v3, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Lc61/dt8;

    iget-object v0, v0, Lc61/dt8;->CJ:Lc61/dt4;

    if-eqz v0, :cond_8

    invoke-static {v0}, Lf04/fx;->V(Lc61/dt4;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_8

    iput-boolean v1, p4, Lp70/b2;->CF:Z

    iput-boolean v2, p5, Lp70/b2;->CF:Z

    :cond_8
    :try_start_1
    iget-object v0, v3, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Lc61/dt8;

    invoke-virtual {v5, v0}, Lb05/dh;->F(Lc61/dt8;)Lc61/dt4;

    move-result-object v0

    if-eqz v0, :cond_9

    move-object/from16 v1, p7

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_9
    iget-object v0, v3, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Lc61/dt8;

    invoke-static {v0}, Lf04/fx;->W(Lc61/dt8;)Lf60/jb;

    move-result-object v0

    if-eqz v0, :cond_a

    move-object/from16 v1, p9

    iput-object v0, v1, Lp70/b7;->CF:Ljava/lang/Object;

    :cond_a
    invoke-interface {p0}, Lp92/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v3, Lp70/b7;->CF:Ljava/lang/Object;

    goto :goto_2

    :catchall_0
    move-exception v0

    new-instance v1, Lcom/anthropic/claude/conversation/bardhub/connection/TimelineConnection$ClientEventFault;

    invoke-direct {v1, v0}, Lcom/anthropic/claude/conversation/bardhub/connection/TimelineConnection$ClientEventFault;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :catch_0
    move-exception v0

    throw v0

    :cond_b
    move-object/from16 v0, p8

    iget-boolean v0, v0, Lp70/b2;->CF:Z

    if-eqz v0, :cond_c

    if-eqz p6, :cond_c

    invoke-virtual {p6}, Lf14/c4;->D()V

    :cond_c
    iget-object v0, p3, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iput-wide v0, v6, Lp70/b6;->CF:J

    iget-object v0, p3, Lcom/anthropic/claude/conversation/bardhub/connection/b;->N:Ld98/nv;

    invoke-virtual {v0}, Ld98/nv;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    :try_start_2
    iget-object v5, p3, Lcom/anthropic/claude/conversation/bardhub/connection/b;->C:Lg04/b2;

    new-instance p0, Ld71/r1;

    move-object/from16 p1, p8

    move-object p2, p3

    move-object p3, v3

    move-object p4, v4

    move-object/from16 p5, p7

    move-object/from16 p6, p9

    move-wide/from16 p7, v0

    invoke-direct/range {p0 .. p8}, Ld71/r1;-><init>(Lp70/b2;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b7;Lc61/dt8;Ljava/util/ArrayList;Lp70/b7;J)V

    iput-object v2, v8, Lf67/b4;->CF:Lp92/p;

    iput-object v2, v8, Lf67/b4;->CG:Lp70/b7;

    iput-object v2, v8, Lf67/b4;->CH:Lp70/b2;

    iput-object v2, v8, Lf67/b4;->CJ:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v2, v8, Lf67/b4;->CK:Lp70/b2;

    iput-object v2, v8, Lf67/b4;->CL:Lp70/b2;

    iput-object v2, v8, Lf67/b4;->CM:Lf14/c4;

    iput-object v2, v8, Lf67/b4;->CN:Lp70/b6;

    iput-object v2, v8, Lf67/b4;->CP:Lp70/b7;

    iput-object v2, v8, Lf67/b4;->JX:Lb05/dh;

    iput-object v2, v8, Lf67/b4;->JZ:Lc61/dt8;

    const/4 v0, 0x3

    iput-byte v0, v8, Lf67/b4;->K1:B

    invoke-virtual {v5, p0, v8}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v0, v7, :cond_e

    :cond_d
    return-object v7

    :cond_e
    :goto_3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :catchall_1
    move-exception v0

    new-instance v1, Lcom/anthropic/claude/conversation/bardhub/connection/TimelineConnection$ClientEventFault;

    invoke-direct {v1, v0}, Lcom/anthropic/claude/conversation/bardhub/connection/TimelineConnection$ClientEventFault;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :catch_1
    move-exception v0

    throw v0
.end method

.method public static final Q(Lp92/p;Lp70/b7;Lp70/b2;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b2;Lp70/b2;Lf14/c4;Lp70/b6;Lp70/b7;Lb05/dh;Lp58/f;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lf67/b4;

    .line 2
    .line 3
    invoke-direct {v0, p10}, Lf67/b4;-><init>(Lp58/f;)V

    .line 4
    .line 5
    .line 6
    move-object p10, v0

    .line 7
    invoke-static/range {p0 .. p10}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->P(Lp92/p;Lp70/b7;Lp70/b2;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b2;Lp70/b2;Lf14/c4;Lp70/b6;Lp70/b7;Lb05/dh;Lf67/b4;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static final R(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;J)J
    .locals 2

    iget-object v0, p0, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {p1}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    :goto_0
    sub-long/2addr v0, p2

    return-wide v0
.end method

.method public static final S(Lp70/b7;Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;)Ljava/lang/Long;
    .locals 4

    iget-object v0, p0, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    iget-object v0, p1, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    iget-object p2, p2, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {p2}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    :goto_0
    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public static T(Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b5;Lp70/b7;Lb19/c2;Lp70/b2;Lp70/b2;Lp70/b7;Lf67/b5;)Ljava/lang/Object;
    .locals 26

    move-object/from16 v9, p0

    move-object/from16 v10, p1

    move-object/from16 v11, p6

    move-object/from16 v8, p7

    iget-object v3, v8, Lf67/b5;->JX:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v4, v8, Lf67/b5;->JZ:B

    sget-object v20, Lg59/z;->CG:Lg59/z;

    const-string v25, "hub store threw handling a loop callback: "

    sget-object v2, Lp51/b2;->B:Lp51/b2;

    sget-object v5, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x3a

    if-eqz v4, :cond_5

    const/4 v0, 0x1

    if-eq v4, v0, :cond_4

    const/4 v0, 0x2

    if-eq v4, v0, :cond_3

    const/4 v0, 0x3

    if-eq v4, v0, :cond_2

    const/4 v0, 0x4

    if-eq v4, v0, :cond_1

    iget v14, v8, Lf67/b5;->CP:I

    const/4 v0, 0x5

    if-eq v4, v0, :cond_0

    iget-object v10, v8, Lf67/b5;->CG:Lp70/b5;

    goto/16 :goto_9

    :cond_0
    iget-wide v12, v8, Lf67/b5;->CN:J

    iget-wide v6, v8, Lf67/b5;->CM:J

    iget-wide v15, v8, Lf67/b5;->CL:J

    iget-object v11, v8, Lf67/b5;->CJ:Lp70/b7;

    iget-object v10, v8, Lf67/b5;->CG:Lp70/b5;

    iget-object v9, v8, Lf67/b5;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    goto/16 :goto_8

    :cond_1
    iget-object v10, v8, Lf67/b5;->CG:Lp70/b5;

    goto/16 :goto_5

    :cond_2
    return-object v2

    :cond_3
    iget-object v3, v8, Lf67/b5;->CK:Lf67/t;

    iget-object v10, v8, Lf67/b5;->CG:Lp70/b5;

    goto/16 :goto_2

    :cond_4
    iget v14, v8, Lf67/b5;->CP:I

    iget-wide v12, v8, Lf67/b5;->CN:J

    iget-wide v6, v8, Lf67/b5;->CM:J

    iget-wide v15, v8, Lf67/b5;->CL:J

    iget-object v0, v8, Lf67/b5;->CK:Lf67/t;

    check-cast v0, Lp99/h;

    iget-object v11, v8, Lf67/b5;->CJ:Lp70/b7;

    iget-object v0, v8, Lf67/b5;->CH:Lp70/b2;

    move-object/from16 p5, v0

    iget-object v10, v8, Lf67/b5;->CG:Lp70/b5;

    iget-object v9, v8, Lf67/b5;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    goto/16 :goto_1

    :cond_5
    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->H:Ld87/b;

    iget v3, v10, Lp70/b5;->CF:I

    const/4 v4, 0x6

    const-wide/16 v6, 0x0

    invoke-static {v0, v3, v6, v7, v4}, Ld87/b;->B39(Ld87/b;IJI)J

    move-result-wide v15

    move-object/from16 v0, p2

    iget-object v0, v0, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    move-wide v6, v15

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    add-long/2addr v3, v15

    const-wide/16 v6, 0x7530

    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v6

    :cond_6
    const-wide/16 v3, 0x0

    if-eqz p3, :cond_7

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    move-object/from16 v0, p3

    invoke-virtual {v0, v3, v4}, Lb19/c2;->G(J)J

    move-result-wide v3

    :cond_7
    invoke-static {v6, v7, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v12

    cmp-long v0, v12, v6

    const/4 v14, 0x0

    if-lez v0, :cond_8

    const/4 v14, 0x1

    :cond_8
    move-object/from16 v3, p4

    if-eqz v14, :cond_9

    iget-boolean v0, v3, Lp70/b2;->CF:Z

    if-nez v0, :cond_9

    :try_start_0
    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v0, Lf62/dj;

    invoke-virtual {v0, v12, v13}, Lf62/dj;->N(J)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v24

    iget-boolean v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    if-nez v0, :cond_9

    const/4 v0, 0x1

    iput-boolean v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    sget-object v17, Lg59/b1;->B:Lg59/b1;

    new-instance v18, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static/range {v24 .. v24}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v4, v25

    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v4, v18

    invoke-direct {v4, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static/range {v17 .. v23}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    goto :goto_0

    :catch_0
    move-exception v0

    throw v0

    :cond_9
    :goto_0
    iput-boolean v14, v3, Lp70/b2;->CF:Z

    new-instance v3, Lp99/h;

    invoke-interface/range {p7 .. p7}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-direct {v3, v0}, Lp99/h;-><init>(Lp58/k;)V

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W:Lp92/k;

    invoke-virtual {v0}, Lp92/k;->H()Lg12/s;

    move-result-object v17

    new-instance v4, Ld58/t;

    const/16 v0, 0x18

    invoke-direct {v4, v0}, Ld58/t;-><init>(B)V

    move-object/from16 v0, v17

    invoke-virtual {v3, v0, v4}, Lp99/h;->J(Lg12/s;Lp69/j;)V

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->X:Lp92/k;

    invoke-virtual {v0}, Lp92/k;->H()Lg12/s;

    move-result-object v17

    new-instance v4, Ld58/t;

    const/16 v0, 0x19

    invoke-direct {v4, v0}, Ld58/t;-><init>(B)V

    move-object/from16 v0, v17

    invoke-virtual {v3, v0, v4}, Lp99/h;->J(Lg12/s;Lp69/j;)V

    new-instance v0, Lc72/w;

    const/16 v4, 0x1d

    invoke-direct {v0, v4}, Lc72/w;-><init>(B)V

    invoke-static {v3, v12, v13, v0}, Lp99/k;->B(Lp99/h;JLp69/g;)V

    iput-object v9, v8, Lf67/b5;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v10, v8, Lf67/b5;->CG:Lp70/b5;

    move-object/from16 v0, p5

    iput-object v0, v8, Lf67/b5;->CH:Lp70/b2;

    iput-object v11, v8, Lf67/b5;->CJ:Lp70/b7;

    iput-object v1, v8, Lf67/b5;->CK:Lf67/t;

    iput-wide v15, v8, Lf67/b5;->CL:J

    iput-wide v6, v8, Lf67/b5;->CM:J

    iput-wide v12, v8, Lf67/b5;->CN:J

    iput v14, v8, Lf67/b5;->CP:I

    const/4 v0, 0x1

    iput-byte v0, v8, Lf67/b5;->JZ:B

    invoke-static {v3, v8}, Lp99/h;->F(Lp99/h;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_10

    :goto_1
    check-cast v3, Lf67/t;

    sget-object v0, Lf67/t;->CH:Lf67/t;

    if-eq v3, v0, :cond_a

    iput-object v1, v8, Lf67/b5;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v10, v8, Lf67/b5;->CG:Lp70/b5;

    iput-object v1, v8, Lf67/b5;->CH:Lp70/b2;

    iput-object v1, v8, Lf67/b5;->CJ:Lp70/b7;

    iput-object v3, v8, Lf67/b5;->CK:Lf67/t;

    iput-wide v15, v8, Lf67/b5;->CL:J

    iput-wide v6, v8, Lf67/b5;->CM:J

    iput-wide v12, v8, Lf67/b5;->CN:J

    iput v14, v8, Lf67/b5;->CP:I

    const/4 v0, 0x2

    iput-byte v0, v8, Lf67/b5;->JZ:B

    sget-object v0, Lf67/s;->CG:Lf67/s;

    invoke-static {v11, v9, v0}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/s;)Lp51/b2;

    if-eq v2, v5, :cond_10

    :goto_2
    sget-object v0, Lf67/t;->CF:Lf67/t;

    if-ne v3, v0, :cond_11

    iput v1, v10, Lp70/b5;->CF:I

    goto/16 :goto_a

    :cond_a
    :try_start_1
    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    check-cast v0, Lf62/dj;

    invoke-virtual {v0}, Lf62/dj;->P()Z

    move-result v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    iget-boolean v3, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    if-nez v3, :cond_b

    const/4 v3, 0x1

    iput-boolean v3, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    sget-object v17, Lg59/b1;->B:Lg59/b1;

    new-instance v18, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v3, v25

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v3, v18

    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static/range {v17 .. v23}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_b
    const/4 v0, 0x0

    :goto_3
    move-object/from16 v3, p5

    iget-boolean v3, v3, Lp70/b2;->CF:Z

    if-eqz v3, :cond_f

    if-eqz v0, :cond_f

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->M:Ld37/s;

    invoke-virtual {v0}, Ld37/s;->invoke()Ljava/lang/Object;

    move-result-object v3

    instance-of v0, v3, Lg36/k;

    if-eqz v0, :cond_c

    check-cast v3, Lg36/k;

    goto :goto_4

    :cond_c
    const/4 v3, 0x0

    :goto_4
    if-nez v3, :cond_d

    iget-object v0, v11, Lp70/b7;->CF:Ljava/lang/Object;

    if-eqz v0, :cond_11

    iput-object v1, v8, Lf67/b5;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v10, v8, Lf67/b5;->CG:Lp70/b5;

    iput-object v1, v8, Lf67/b5;->CH:Lp70/b2;

    iput-object v1, v8, Lf67/b5;->CJ:Lp70/b7;

    iput-object v1, v8, Lf67/b5;->CK:Lf67/t;

    iput-wide v15, v8, Lf67/b5;->CL:J

    iput-wide v6, v8, Lf67/b5;->CM:J

    iput-wide v12, v8, Lf67/b5;->CN:J

    iput v14, v8, Lf67/b5;->CP:I

    const/4 v0, 0x4

    iput-byte v0, v8, Lf67/b5;->JZ:B

    sget-object v0, Lf67/s;->CF:Lf67/s;

    invoke-static {v11, v9, v0}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/s;)Lp51/b2;

    if-eq v2, v5, :cond_10

    :goto_5
    iput v1, v10, Lp70/b5;->CF:I

    goto/16 :goto_a

    :cond_d
    iget-object v0, v11, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_e

    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v0

    iput-object v0, v11, Lp70/b7;->CF:Ljava/lang/Object;

    :try_start_2
    iget-object v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    iget-object v4, v3, Lg36/k;->CF:Lg36/v;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    :try_start_3
    check-cast v0, Lf62/dj;

    invoke-virtual {v0, v4}, Lf62/dj;->L(Lg36/v;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_7

    :catchall_2
    move-exception v24

    goto :goto_6

    :catchall_3
    move-exception v24

    :goto_6
    iget-boolean v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    if-nez v0, :cond_e

    const/4 v0, 0x1

    iput-boolean v0, v9, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    sget-object v17, Lg59/b1;->B:Lg59/b1;

    new-instance v18, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static/range {v24 .. v24}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v4, v25

    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v4, v18

    invoke-direct {v4, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static/range {v17 .. v23}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    goto :goto_7

    :catch_1
    move-exception v0

    throw v0

    :cond_e
    :goto_7
    iput-object v9, v8, Lf67/b5;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v10, v8, Lf67/b5;->CG:Lp70/b5;

    iput-object v1, v8, Lf67/b5;->CH:Lp70/b2;

    iput-object v11, v8, Lf67/b5;->CJ:Lp70/b7;

    iput-object v1, v8, Lf67/b5;->CK:Lf67/t;

    iput-wide v15, v8, Lf67/b5;->CL:J

    iput-wide v6, v8, Lf67/b5;->CM:J

    iput-wide v12, v8, Lf67/b5;->CN:J

    iput v14, v8, Lf67/b5;->CP:I

    const/4 v0, 0x5

    iput-byte v0, v8, Lf67/b5;->JZ:B

    new-instance v0, Lf33/t;

    const/16 v4, 0x12

    invoke-direct {v0, v3, v9, v4}, Lf33/t;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0, v8}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_10

    :goto_8
    check-cast v3, Lf67/s;

    sget-object v0, Lf67/s;->CH:Lf67/s;

    if-eq v3, v0, :cond_11

    iput-object v1, v8, Lf67/b5;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v10, v8, Lf67/b5;->CG:Lp70/b5;

    iput-object v1, v8, Lf67/b5;->CH:Lp70/b2;

    iput-object v1, v8, Lf67/b5;->CJ:Lp70/b7;

    iput-object v1, v8, Lf67/b5;->CK:Lf67/t;

    iput-wide v15, v8, Lf67/b5;->CL:J

    iput-wide v6, v8, Lf67/b5;->CM:J

    iput-wide v12, v8, Lf67/b5;->CN:J

    iput v14, v8, Lf67/b5;->CP:I

    const/4 v0, 0x6

    iput-byte v0, v8, Lf67/b5;->JZ:B

    invoke-static {v11, v9, v3}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/s;)Lp51/b2;

    if-eq v2, v5, :cond_10

    :goto_9
    iput v1, v10, Lp70/b5;->CF:I

    goto :goto_a

    :cond_f
    iput-object v1, v8, Lf67/b5;->CF:Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iput-object v1, v8, Lf67/b5;->CG:Lp70/b5;

    iput-object v1, v8, Lf67/b5;->CH:Lp70/b2;

    iput-object v1, v8, Lf67/b5;->CJ:Lp70/b7;

    iput-object v1, v8, Lf67/b5;->CK:Lf67/t;

    iput-wide v15, v8, Lf67/b5;->CL:J

    iput-wide v6, v8, Lf67/b5;->CM:J

    iput-wide v12, v8, Lf67/b5;->CN:J

    iput v14, v8, Lf67/b5;->CP:I

    const/4 v0, 0x3

    iput-byte v0, v8, Lf67/b5;->JZ:B

    sget-object v0, Lf67/s;->CJ:Lf67/s;

    invoke-static {v11, v9, v0}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/s;)Lp51/b2;

    if-ne v2, v5, :cond_11

    :cond_10
    return-object v5

    :cond_11
    :goto_a
    return-object v2

    :catch_2
    move-exception v0

    throw v0
.end method

.method public static final V(Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b5;Lp70/b7;Lb19/c2;Lp70/b2;Lp70/b2;Lp70/b7;Lp58/f;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lf67/b5;

    .line 2
    .line 3
    invoke-direct {v0, p7}, Lf67/b5;-><init>(Lp58/f;)V

    .line 4
    .line 5
    .line 6
    move-object p7, v0

    .line 7
    invoke-static/range {p0 .. p7}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->T(Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp70/b5;Lp70/b7;Lb19/c2;Lp70/b2;Lp70/b2;Lp70/b7;Lf67/b5;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static final W(Lp70/b7;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lf67/s;)Lp51/b2;
    .locals 8

    iget-object v0, p0, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    sget-object v7, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    const/4 v0, 0x0

    iput-object v0, p0, Lp70/b7;->CF:Ljava/lang/Object;

    sget-object v0, Lf67/s;->CG:Lf67/s;

    if-ne p2, v0, :cond_0

    iget-object v0, p1, Lcom/anthropic/claude/conversation/bardhub/connection/b;->M:Ld37/s;

    invoke-virtual {v0}, Ld37/s;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg36/n;

    invoke-static {v0}, Lg36/s;->F(Lg36/n;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p2, Lf67/s;->CF:Lf67/s;

    :cond_0
    :try_start_0
    iget-object v3, p1, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    iget-object v0, p1, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {v0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    sub-long/2addr v0, v4

    check-cast v3, Lf62/dj;

    invoke-virtual {v3, p2, v0, v1}, Lf62/dj;->M(Lf67/s;J)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v7

    :catchall_0
    move-exception v2

    iget-boolean v0, p1, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p1, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v2}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "hub store threw handling a loop callback: "

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lg59/z;->CG:Lg59/z;

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x3a

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    goto :goto_0

    :catch_0
    move-exception v0

    throw v0

    :cond_1
    :goto_0
    return-object v7
.end method


# virtual methods
.method public final B(Lf34/m9;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p1, Lf34/m9;->CH:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lf34/m9;->CJ:B

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-object v3, p1, Lf34/m9;->CG:Ljava/lang/Object;

    check-cast v3, Lp90/cx;

    if-eq v0, v2, :cond_2

    goto :goto_0

    :cond_0
    iget-object v3, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->S:Lp90/cx;

    if-eqz v3, :cond_1

    invoke-virtual {v3, v1}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    if-eqz v3, :cond_2

    iput-object v3, p1, Lf34/m9;->CG:Ljava/lang/Object;

    iput-byte v2, p1, Lf34/m9;->CJ:B

    invoke-virtual {v3, p1}, Lp90/cm;->C6(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_4

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->S:Lp90/cx;

    if-ne v0, v3, :cond_3

    iput-object v1, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->S:Lp90/cx;

    const/4 v0, 0x0

    :cond_3
    if-nez v0, :cond_5

    new-instance v0, Lf67/q;

    invoke-direct {v0, p0, v1}, Lf67/q;-><init>(Lcom/anthropic/claude/conversation/bardhub/connection/b;B)V

    iput-object v1, p1, Lf34/m9;->CG:Ljava/lang/Object;

    const/4 v1, 0x2

    iput-byte v1, p1, Lf34/m9;->CJ:B

    iget-object p0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->C:Lg04/b2;

    invoke-virtual {p0, v0, p1}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_5

    :cond_4
    return-object v4

    :cond_5
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final C(Lc62/b2;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p1, Lc62/b2;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lc62/b2;->CH:Z

    sget-object v4, Lp51/b2;->B:Lp51/b2;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-object v3, p1, Lc62/b2;->CJ:Ljava/lang/Object;

    check-cast v3, Lp90/cx;

    goto :goto_0

    :cond_0
    iget-object v3, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->S:Lp90/cx;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lp90/cm;->F()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->W:Lp92/k;

    invoke-interface {p0, v4}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v4

    :cond_1
    iput-object v3, p1, Lc62/b2;->CJ:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lc62/b2;->CH:Z

    invoke-virtual {v3, p1}, Lp90/cm;->C6(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_2

    return-object v1

    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->S:Lp90/cx;

    if-ne v0, v3, :cond_0

    iput-object v2, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->S:Lp90/cx;

    :cond_3
    iget-boolean v0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Z:Z

    if-nez v0, :cond_4

    return-object v4

    :cond_4
    new-instance v0, Ld98/p6;

    invoke-direct {v0, p0, v2}, Ld98/p6;-><init>(Lcom/anthropic/claude/conversation/bardhub/connection/b;Lp58/f;)V

    iget-object v1, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B:Lp90/b8;

    const/4 v3, 0x3

    invoke-static {v1, v2, v2, v0, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->S:Lp90/cx;

    return-object v4
.end method

.method public final F(Lf34/hq;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p1, Lf34/hq;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lf34/hq;->CH:B

    sget-object v2, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v1, :cond_1

    goto :goto_0

    :cond_0
    iput-byte v1, p1, Lf34/hq;->CH:B

    new-instance v0, Lf34/m9;

    const/16 v1, 0x12

    invoke-direct {v0, p0, p1, v1}, Lf34/m9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B(Lf34/m9;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v2, :cond_2

    :cond_1
    const/4 v0, 0x2

    iput-byte v0, p1, Lf34/hq;->CH:B

    new-instance v0, Lc62/b2;

    const/16 v1, 0xe

    invoke-direct {v0, p0, p1, v1}, Lc62/b2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->C(Lc62/b2;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_3

    :cond_2
    return-object v2

    :cond_3
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final G(Lf67/x;)Ljava/lang/Object;
    .locals 8

    iget-object v4, p1, Lf67/x;->CG:Ljava/lang/Object;

    iget-boolean v0, p1, Lf67/x;->CH:Z

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-object v3, p1, Lf67/x;->CK:Ljava/lang/Object;

    check-cast v3, Lp70/b2;

    iget-object p0, p1, Lf67/x;->CL:Ljava/lang/Object;

    check-cast p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;

    iget-object v7, p1, Lf67/x;->CJ:Ljava/lang/Object;

    check-cast v7, Lp70/b2;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v4

    goto :goto_1

    :cond_0
    invoke-static {v4}, Ld98/fq;->S(Ljava/lang/Object;)Lp70/b2;

    move-result-object v3

    move-object v7, v3

    :try_start_1
    iget-object v4, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->Q:Lf67/r;

    iput-object v3, p1, Lf67/x;->CJ:Ljava/lang/Object;

    iput-object p0, p1, Lf67/x;->CL:Ljava/lang/Object;

    iput-object v3, p1, Lf67/x;->CK:Ljava/lang/Object;

    iput-boolean v2, p1, Lf67/x;->CH:Z

    check-cast v4, Lf62/dj;

    iget-object v0, v4, Lf62/dj;->H:Lf62/dm;

    new-instance v1, Lf44/jz;

    invoke-direct {v1, v0, p1, v2}, Lf44/jz;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v0, v1}, Lf62/dm;->DK(Lf44/jz;)Ljava/lang/Object;

    move-result-object v4
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v4, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, v3, Lp70/b2;->CF:Z
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_2

    :catchall_1
    move-exception v4

    :goto_1
    iget-boolean v0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    if-nez v0, :cond_2

    iput-boolean v2, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->B2:Z

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v4}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "hub store threw handling a loop callback: "

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lg59/z;->CG:Lg59/z;

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x3a

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_2
    :goto_2
    iget-boolean v0, v7, Lp70/b2;->CF:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :catch_0
    move-exception v0

    throw v0
.end method

.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf67/x;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lf67/x;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->G(Lf67/x;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final J(Lf67/b;Lp58/f;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    new-instance v1, Lf41/kp;

    const/16 v2, 0x11

    invoke-direct {v1, p0, p1, v2}, Lf41/kp;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v0

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final L(Lf14/c4;Ll25/f5;)Ljava/lang/Object;
    .locals 11

    iget-object v4, p2, Ll25/f5;->K0:Ljava/lang/Object;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Ll25/f5;->K1:Z

    if-eqz v0, :cond_0

    iget-object v6, p2, Ll25/f5;->JX:Ljava/lang/Object;

    check-cast v6, Lp70/b2;

    iget-object v0, p2, Ll25/f5;->CP:Ljava/lang/Object;

    check-cast v0, Lp70/b2;

    iget-object v8, p2, Ll25/f5;->CG:Lp70/b7;

    iget-object v7, p2, Ll25/f5;->CM:Ljava/io/Serializable;

    check-cast v7, Lp70/b2;

    iget-object v9, p2, Ll25/f5;->CN:Lp70/b2;

    iget-object v2, p2, Ll25/f5;->CK:Ljava/lang/Object;

    check-cast v2, Lb19/c2;

    iget-object v3, p2, Ll25/f5;->CJ:Ljava/lang/Object;

    check-cast v3, Lf67/g;

    iget-object v5, p2, Ll25/f5;->CL:Lp70/b5;

    iget-object p1, p2, Ll25/f5;->CH:Ljava/lang/Object;

    check-cast p1, Lf14/c4;

    goto :goto_0

    :cond_0
    new-instance v5, Lp70/b5;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    new-instance v3, Lf67/g;

    invoke-direct {v3}, Lf67/g;-><init>()V

    iget-boolean v0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->J:Z

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    new-instance v2, Lb19/c2;

    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->H:Ld87/b;

    iget-object v0, v0, Ld87/b;->N:Lp74/f;

    invoke-direct {v2, v0}, Lb19/c2;-><init>(Lp74/f;)V

    :cond_1
    new-instance v9, Lp70/b2;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    new-instance v7, Lp70/b2;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    new-instance v8, Lp70/b7;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lp70/b2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v6, Lp70/b2;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    :cond_2
    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v1

    invoke-static {v1}, Lp90/b9;->BB(Lp58/k;)Z

    move-result v1

    if-eqz v1, :cond_4

    iput-object p1, p2, Ll25/f5;->CH:Ljava/lang/Object;

    iput-object v5, p2, Ll25/f5;->CL:Lp70/b5;

    iput-object v3, p2, Ll25/f5;->CJ:Ljava/lang/Object;

    iput-object v2, p2, Ll25/f5;->CK:Ljava/lang/Object;

    iput-object v9, p2, Ll25/f5;->CN:Lp70/b2;

    iput-object v7, p2, Ll25/f5;->CM:Ljava/io/Serializable;

    iput-object v8, p2, Ll25/f5;->CG:Lp70/b7;

    iput-object v0, p2, Ll25/f5;->CP:Ljava/lang/Object;

    iput-object v6, p2, Ll25/f5;->JX:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, p2, Ll25/f5;->K1:Z

    new-instance v10, Lf67/b1;

    invoke-direct {v10, p2}, Lf67/b1;-><init>(Lp58/f;)V

    move-object v1, p0

    move-object v4, p1

    invoke-static/range {v0 .. v10}, Lcom/anthropic/claude/conversation/bardhub/connection/b;->M(Lp70/b2;Lcom/anthropic/claude/conversation/bardhub/connection/b;Lb19/c2;Lf67/g;Lf14/c4;Lp70/b5;Lp70/b2;Lp70/b2;Lp70/b7;Lp70/b2;Lf67/b1;)Ljava/lang/Object;

    move-result-object v4

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v4, v1, :cond_3

    return-object v1

    :cond_3
    :goto_0
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_2

    :cond_4
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final X()Ljava/lang/Long;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->T:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object p0, p0, Lcom/anthropic/claude/conversation/bardhub/connection/b;->L:Le92/bb;

    invoke-virtual {p0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    add-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method
