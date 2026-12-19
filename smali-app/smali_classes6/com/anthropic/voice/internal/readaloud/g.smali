.class public final Lcom/anthropic/voice/internal/readaloud/g;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CJ:B

.field public CK:Lj83/s6;

.field public CL:Ljava/util/List;

.field public CM:Lp70/b2;

.field public CN:Ljava/lang/Object;

.field public CP:Lcom/anthropic/voice/internal/readaloud/h;

.field public JX:Ll25/dk;

.field public JZ:I

.field public K0:B

.field public final synthetic K1:Ljava/util/List;

.field public final synthetic K2:Z

.field public final synthetic K3:Ll25/f0;

.field public final synthetic K4:Ll25/f0;

.field public final synthetic K5:Ll19/rw;

.field public final synthetic K6:Ld57/g;

.field public final synthetic K7:Lj84/cf1;

.field public K8:Ljava/lang/Object;

.field public K9:Ljava/io/Serializable;

.field public KB:Ljava/lang/Object;

.field public KC:Ljava/lang/Object;

.field public KD:Ljava/lang/Object;

.field public KF:Ljava/lang/Object;

.field public final synthetic KG:Ljava/lang/Object;

.field public final synthetic KH:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/anthropic/voice/internal/readaloud/h;ILl25/dk;Ljava/util/List;Lj83/s6;Ljava/util/List;ZLl25/f0;Ll25/f0;Ll19/rw;Lp90/cx;Lp90/cx;Ld57/g;Lj84/cf1;)V
    .locals 1

    const/4 v0, 0x0

    iput-byte v0, p0, Lcom/anthropic/voice/internal/readaloud/g;->CJ:B

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iput p2, p0, Lcom/anthropic/voice/internal/readaloud/g;->JZ:I

    iput-object p3, p0, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iput-object p4, p0, Lcom/anthropic/voice/internal/readaloud/g;->CL:Ljava/util/List;

    iput-object p5, p0, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;

    iput-object p6, p0, Lcom/anthropic/voice/internal/readaloud/g;->K1:Ljava/util/List;

    iput-boolean p7, p0, Lcom/anthropic/voice/internal/readaloud/g;->K2:Z

    iput-object p8, p0, Lcom/anthropic/voice/internal/readaloud/g;->K3:Ll25/f0;

    iput-object p9, p0, Lcom/anthropic/voice/internal/readaloud/g;->K4:Ll25/f0;

    iput-object p10, p0, Lcom/anthropic/voice/internal/readaloud/g;->K5:Ll19/rw;

    iput-object p11, p0, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    iput-object p12, p0, Lcom/anthropic/voice/internal/readaloud/g;->KH:Ljava/lang/Object;

    iput-object p13, p0, Lcom/anthropic/voice/internal/readaloud/g;->K6:Ld57/g;

    iput-object p14, p0, Lcom/anthropic/voice/internal/readaloud/g;->K7:Lj84/cf1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, v0}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method

.method public constructor <init>(Ll25/dk;Lp69/b;Lcom/anthropic/voice/internal/readaloud/h;Lp69/b;Ljava/util/List;ZLl25/f0;Ll25/f0;Ll19/rw;Ld57/g;Lj84/cf1;)V
    .locals 2

    .line 64
    const/4 v0, 0x1

    iput-byte v0, p0, Lcom/anthropic/voice/internal/readaloud/g;->CJ:B

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/g;->KF:Ljava/lang/Object;

    iput-object p3, p0, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    iput-object p4, p0, Lcom/anthropic/voice/internal/readaloud/g;->KH:Ljava/lang/Object;

    iput-object p5, p0, Lcom/anthropic/voice/internal/readaloud/g;->K1:Ljava/util/List;

    iput-boolean p6, p0, Lcom/anthropic/voice/internal/readaloud/g;->K2:Z

    iput-object p7, p0, Lcom/anthropic/voice/internal/readaloud/g;->K3:Ll25/f0;

    iput-object p8, p0, Lcom/anthropic/voice/internal/readaloud/g;->K4:Ll25/f0;

    iput-object p9, p0, Lcom/anthropic/voice/internal/readaloud/g;->K5:Ll19/rw;

    iput-object p10, p0, Lcom/anthropic/voice/internal/readaloud/g;->K6:Ld57/g;

    iput-object p11, p0, Lcom/anthropic/voice/internal/readaloud/g;->K7:Lj84/cf1;

    const/4 v0, 0x2

    const/4 v1, 0x0

    .line 65
    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method

.method private final K(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 37

    move-object/from16 v8, p0

    iget-object v0, v8, Lg51/g;->CH:Ljava/lang/Object;

    move-object/from16 v32, v0

    check-cast v32, Lp90/b8;

    sget-object v11, Lp59/b;->CF:Lp59/b;

    iget-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    const-string v33, "during"

    const-string v34, "tts"

    const-string v35, "category"

    const/4 v6, 0x2

    const/4 v12, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Throwable;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_18

    :pswitch_0
    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Throwable;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_15

    :pswitch_1
    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Throwable;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_14

    :catchall_0
    move-exception v3

    goto/16 :goto_16

    :pswitch_2
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v0}, Lf52/f;->D(Ljava/lang/Throwable;)V

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Throwable;

    :try_start_1
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_13

    :catchall_1
    move-exception v0

    instance-of v0, v0, Ljava/util/concurrent/CancellationException;

    if-nez v0, :cond_10

    throw v12

    :pswitch_3
    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Throwable;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_11

    :pswitch_4
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_f

    :pswitch_5
    :try_start_2
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto/16 :goto_e

    :catchall_2
    move-exception v3

    goto/16 :goto_10

    :pswitch_6
    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v3, Lcom/anthropic/voice/internal/readaloud/h;

    :try_start_3
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto/16 :goto_d

    :catchall_3
    move-exception v4

    instance-of v0, v4, Ljava/util/concurrent/CancellationException;

    if-nez v0, :cond_e

    iget-object v0, v3, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    move-object/from16 v1, v34

    move-object/from16 v2, v35

    invoke-static {v2, v1}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v1

    const-string v2, "playback_probe_end"

    move-object/from16 v3, v33

    invoke-static {v3, v2}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v2

    filled-new-array {v1, v2}, [Lp51/k;

    move-result-object v1

    invoke-static {v1}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    move-result-object v1

    invoke-static {v0, v4, v6, v1, v6}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V

    goto/16 :goto_d

    :pswitch_7
    iget-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iget-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    check-cast v9, Lp70/b7;

    :try_start_4
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto/16 :goto_c

    :catchall_4
    move-exception v3

    goto/16 :goto_12

    :pswitch_8
    iget-object v6, v8, Lcom/anthropic/voice/internal/readaloud/g;->KF:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Throwable;

    iget-object v13, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v13, Ll14/d;

    iget-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    check-cast v9, Lp70/b7;

    :try_start_5
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    goto/16 :goto_8

    :catchall_5
    move-exception v3

    goto/16 :goto_12

    :pswitch_9
    iget-object v13, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v13, Ll14/d;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    move-object/from16 v36, v0

    check-cast v36, Lp70/b6;

    iget-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iget-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    check-cast v9, Lp70/b7;

    :try_start_6
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    goto/16 :goto_4

    :catchall_6
    move-exception v3

    goto/16 :goto_12

    :pswitch_a
    iget-object v13, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v13, Ll14/d;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    move-object/from16 v36, v0

    check-cast v36, Lp70/b6;

    iget-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iget-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    check-cast v9, Lp70/b7;

    :try_start_7
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    goto/16 :goto_3

    :catchall_7
    move-exception v6

    goto/16 :goto_7

    :catch_0
    move-exception v3

    goto/16 :goto_5

    :pswitch_b
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v0, Ll25/cv;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    move-object/from16 v36, v0

    check-cast v36, Lp70/b6;

    iget-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iget-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    check-cast v9, Lp70/b7;

    :try_start_8
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    goto/16 :goto_b

    :pswitch_c
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    move-object/from16 v36, v0

    check-cast v36, Lp70/b6;

    iget-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iget-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    check-cast v9, Lp70/b7;

    :try_start_9
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    goto/16 :goto_b

    :pswitch_d
    iget-object v15, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v15, Lk63/cl;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    move-object/from16 v36, v0

    check-cast v36, Lp70/b6;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    move-object/from16 v30, v0

    check-cast v30, Lp70/b5;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    move-object/from16 v31, v0

    check-cast v31, Lp70/b2;

    iget-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iget-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    check-cast v9, Lp70/b7;

    :try_start_a
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    goto/16 :goto_a

    :catchall_8
    move-exception v3

    goto/16 :goto_12

    :pswitch_e
    invoke-static/range {p1 .. p1}, Ld98/fq;->T(Ljava/lang/Object;)Lp70/b7;

    move-result-object v9

    new-instance v10, Lp70/b2;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    new-instance v31, Lp70/b2;

    invoke-direct/range {v31 .. v31}, Ljava/lang/Object;-><init>()V

    new-instance v30, Lp70/b5;

    invoke-direct/range {v30 .. v30}, Ljava/lang/Object;-><init>()V

    new-instance v36, Lp70/b6;

    invoke-direct/range {v36 .. v36}, Ljava/lang/Object;-><init>()V

    new-instance v15, Lk63/cl;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v1, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iget v2, v8, Lcom/anthropic/voice/internal/readaloud/g;->JZ:I

    new-instance v3, Ll19/zv;

    const/4 v5, 0x1

    invoke-direct {v3, v0, v1, v2, v5}, Ll19/zv;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    invoke-direct {v15, v3}, Lk63/cl;-><init>(Ll19/zv;)V

    :try_start_b
    invoke-static/range {v32 .. v32}, Lp90/b9;->Z(Lp90/b8;)V

    sget-object v0, Lcom/anthropic/voice/internal/readaloud/h;->C4:Lg65/f;

    iput-object v12, v9, Lp70/b7;->CF:Ljava/lang/Object;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iget-object v0, v0, Ll25/dk;->CK:Ll33/b;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2a

    if-eqz v0, :cond_c

    :try_start_c
    iget-object v7, v8, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1e

    iget-object v1, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    if-eqz v7, :cond_1

    :try_start_d
    iget-object v2, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    new-instance v0, Lh43/bv;

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->K1:Ljava/util/List;

    iget-boolean v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->K2:Z

    iget-object v5, v8, Lcom/anthropic/voice/internal/readaloud/g;->K3:Ll25/f0;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_d

    :try_start_e
    iget-object v6, v8, Lcom/anthropic/voice/internal/readaloud/g;->K4:Ll25/f0;

    invoke-direct/range {v0 .. v6}, Lh43/bv;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;Ljava/util/List;ZLl25/f0;Ll25/f0;)V

    new-instance v13, Lf15/dz;

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    move-object/from16 v16, v3

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    move-object/from16 v18, v3

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->K6:Ld57/g;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_c

    move-object/from16 v22, v3

    :try_start_f
    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->K7:Lj84/cf1;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_b

    move-object/from16 v23, v3

    move-object v14, v9

    move-object/from16 v17, v32

    move-object/from16 v19, v30

    move-object/from16 v20, v36

    move-object/from16 v21, v31

    const/16 v24, 0x7

    :try_start_10
    invoke-direct/range {v13 .. v24}, Lf15/dz;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v14, Lh34/kj;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    :try_start_11
    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    move-object/from16 v19, v4

    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->K6:Ld57/g;

    move-object/from16 v16, v4

    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->K7:Lj84/cf1;

    move-object/from16 v17, v4

    move-object/from16 v18, v15

    move-object v15, v3

    move-object/from16 v20, v31

    move-object/from16 v21, v30

    move-object/from16 v22, v36

    move-object/from16 v23, v9

    move-object/from16 v24, v32

    invoke-direct/range {v14 .. v24}, Lh34/kj;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ld57/g;Lj84/cf1;Lk63/cl;Ll25/dk;Lp70/b2;Lp70/b5;Lp70/b6;Lp70/b7;Lp90/b8;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_a

    :try_start_12
    iget-object v6, v8, Lcom/anthropic/voice/internal/readaloud/g;->K5:Ll19/rw;

    move-object v3, v0

    move-object v0, v1

    move-object v1, v7

    move-object v4, v13

    move-object v5, v14

    invoke-virtual/range {v0 .. v6}, Lcom/anthropic/voice/internal/readaloud/h;->T(Lj83/s6;Ll25/dk;Lh43/bv;Lf15/dz;Lh34/kj;Ll19/rw;)Ll25/cv;

    move-result-object v3

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iput-object v3, v0, Ll25/dk;->K2:Ll25/b8;

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    move-object/from16 v0, v36

    iput-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    const/4 v0, 0x3

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    new-instance v0, Ld44/d8;

    const/16 v1, 0x1a

    invoke-direct {v0, v3, v1}, Ld44/d8;-><init>(Ljava/lang/Object;B)V

    invoke-static {v0, v8}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-eq v0, v1, :cond_0

    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    :cond_0
    if-ne v0, v11, :cond_d

    goto/16 :goto_17

    :catchall_9
    move-exception v3

    goto/16 :goto_12

    :catchall_a
    move-exception v3

    goto/16 :goto_12

    :catchall_b
    move-exception v3

    goto/16 :goto_12

    :catchall_c
    move-exception v3

    goto/16 :goto_12

    :catchall_d
    move-exception v3

    goto/16 :goto_12

    :cond_1
    :try_start_13
    iget-object v0, v1, Lcom/anthropic/voice/internal/readaloud/h;->M:Li98/b2;

    invoke-virtual {v0}, Li98/b2;->B()Ll14/q;

    move-result-object v3

    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_1
    .catchall {:try_start_13 .. :try_end_13} :catchall_1c

    :try_start_14
    iget-object v0, v3, Ll14/q;->B:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll14/p;

    invoke-interface {v0}, Ll14/p;->getName()Ljava/lang/String;

    move-result-object v0
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_1
    .catchall {:try_start_14 .. :try_end_14} :catchall_1d

    :try_start_15
    iput-object v0, v4, Ll25/dk;->K7:Ljava/lang/String;

    invoke-virtual {v3}, Ll14/q;->B()Ll14/d;

    move-result-object v16

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iget-object v0, v0, Ll25/dk;->K3:Lp80/j;
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_1
    .catchall {:try_start_15 .. :try_end_15} :catchall_1c

    if-eqz v0, :cond_2

    :try_start_16
    sget-wide v2, Ll25/d9;->BD:J

    invoke-static {v2, v3}, Lp80/j;->F(J)Lp80/j;

    move-result-object v3
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_1
    .catchall {:try_start_16 .. :try_end_16} :catchall_9

    goto :goto_0

    :catch_1
    move-exception v0

    goto/16 :goto_9

    :cond_2
    :try_start_17
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_1
    .catchall {:try_start_17 .. :try_end_17} :catchall_1c

    :try_start_18
    iget-object v0, v0, Ll25/b2;->D:Lb13/bv;

    iget-object v0, v0, Lb13/bv;->K:Ljava/lang/Object;

    check-cast v0, Ld92/bw;

    invoke-static {v0, v12}, Lj77/fc;->BQ(Ll09/f;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp80/j;

    if-eqz v3, :cond_3

    iget-wide v4, v3, Lp80/j;->CF:J

    invoke-static {v4, v5}, Lp80/j;->B0(J)Z

    move-result v0
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_1
    .catchall {:try_start_18 .. :try_end_18} :catchall_1b

    if-nez v0, :cond_4

    :cond_3
    const/4 v3, 0x0

    :cond_4
    :goto_0
    move-object/from16 v13, v16

    if-eqz v3, :cond_5

    :try_start_19
    iget-wide v2, v3, Lp80/j;->CF:J

    invoke-static {v2, v3}, Lp80/j;->P(J)J

    move-result-wide v3

    iget-object v14, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iget-object v0, v14, Ll25/dk;->CK:Ll33/b;

    iget-char v0, v0, Ll33/b;->CG:C

    int-to-long v5, v0

    mul-long v2, v3, v5

    const-wide/16 v4, 0x3e8

    div-long/2addr v2, v4

    new-instance v13, Ll25/r;

    iget-object v4, v14, Ll25/dk;->KJ:Lp90/c8;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    new-instance v5, Ll25/dh;

    const/4 v6, 0x2

    invoke-direct {v5, v0, v14, v6}, Ll25/dh;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;B)V

    new-instance v6, Ll25/dh;

    const/4 v7, 0x3

    invoke-direct {v6, v0, v14, v7}, Ll25/dh;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;B)V

    new-instance v7, Ll25/dh;

    const/4 v1, 0x4

    invoke-direct {v7, v0, v14, v1}, Ll25/dh;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;B)V

    move-object v0, v13

    move-object/from16 v1, v16

    invoke-direct/range {v0 .. v7}, Ll25/r;-><init>(Ll14/d;JLp90/c8;Ll25/dh;Ll25/dh;Ll25/dh;)V
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_2
    .catchall {:try_start_19 .. :try_end_19} :catchall_9

    goto :goto_1

    :catch_2
    move-exception v0

    goto/16 :goto_9

    :cond_5
    :goto_1
    :try_start_1a
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iput-object v13, v0, Ll25/dk;->JZ:Ll14/d;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iget-object v7, v0, Ll25/dk;->K3:Lp80/j;
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_1a

    const/16 v16, 0x0

    if-eqz v7, :cond_6

    :try_start_1b
    iget-object v14, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v2, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CL:Ljava/util/List;

    iget-boolean v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->K2:Z

    iget-object v5, v8, Lcom/anthropic/voice/internal/readaloud/g;->K3:Ll25/f0;

    iget-object v6, v8, Lcom/anthropic/voice/internal/readaloud/g;->K4:Ll25/f0;
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_f

    :try_start_1c
    iget-wide v0, v7, Lp80/j;->CF:J

    move-wide/from16 v17, v0

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v19, v13

    check-cast v19, Ll25/r;

    new-instance v0, Lh43/bv;

    move-object v1, v14

    invoke-direct/range {v0 .. v6}, Lh43/bv;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;Ljava/util/List;ZLl25/f0;Ll25/f0;)V

    new-instance v20, Lj83/s6;

    move-object/from16 v1, v20

    invoke-direct {v1, v0, v14, v2, v3}, Lj83/s6;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v16, Ll25/d9;

    iget-object v0, v14, Lcom/anthropic/voice/internal/readaloud/h;->P:Lk07/fk;

    move-object/from16 v21, v0

    iget-object v0, v14, Lcom/anthropic/voice/internal/readaloud/h;->F:Ll28/n;

    new-instance v22, Ll25/cx;

    move-object/from16 v1, v22

    invoke-direct {v1, v0}, Ll25/cx;-><init>(Ll28/n;)V

    sget-wide v23, Lcom/anthropic/voice/internal/readaloud/h;->C8:J

    sget-wide v25, Lcom/anthropic/voice/internal/readaloud/h;->C9:J

    invoke-direct/range {v16 .. v26}, Ll25/d9;-><init>(JLl25/r;Lj83/s6;Lk07/fk;Ll25/cx;JJ)V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_e

    goto :goto_2

    :catchall_e
    move-exception v3

    goto/16 :goto_12

    :catchall_f
    move-exception v3

    goto/16 :goto_12

    :cond_6
    :goto_2
    :try_start_1d
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    move-object/from16 v1, v16

    iput-object v1, v0, Ll25/dk;->K2:Ll25/b8;
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_19

    :try_start_1e
    new-instance v3, Ll25/f4;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;
    :try_end_1e
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_1e} :catch_9
    .catchall {:try_start_1e .. :try_end_1e} :catchall_17

    move-object/from16 v17, v0

    :try_start_1f
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_8
    .catchall {:try_start_1f .. :try_end_1f} :catchall_16

    move-object/from16 v18, v0

    :try_start_20
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CL:Ljava/util/List;
    :try_end_20
    .catch Ljava/lang/Exception; {:try_start_20 .. :try_end_20} :catch_7
    .catchall {:try_start_20 .. :try_end_20} :catchall_16

    move-object/from16 v19, v0

    :try_start_21
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K6:Ld57/g;

    move-object/from16 v27, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K7:Lj84/cf1;

    move-object/from16 v28, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K5:Ll19/rw;
    :try_end_21
    .catch Ljava/lang/Exception; {:try_start_21 .. :try_end_21} :catch_6
    .catchall {:try_start_21 .. :try_end_21} :catchall_15

    move-object/from16 v29, v0

    move-object/from16 v20, v13

    move-object/from16 v21, v9

    move-object/from16 v22, v15

    move-object v15, v3

    move-object/from16 v23, v32

    move-object/from16 v24, v30

    move-object/from16 v25, v36

    move-object/from16 v26, v31

    :try_start_22
    invoke-direct/range {v15 .. v29}, Ll25/f4;-><init>(Ll25/d9;Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;Ljava/util/List;Ll14/d;Lp70/b7;Lk63/cl;Lp90/b8;Lp70/b5;Lp70/b6;Lp70/b2;Ld57/g;Lj84/cf1;Ll19/rw;)V
    :try_end_22
    .catch Ljava/lang/Exception; {:try_start_22 .. :try_end_22} :catch_5
    .catchall {:try_start_22 .. :try_end_22} :catchall_14

    :try_start_23
    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;
    :try_end_23
    .catch Ljava/lang/Exception; {:try_start_23 .. :try_end_23} :catch_4
    .catchall {:try_start_23 .. :try_end_23} :catchall_13

    :try_start_24
    iput-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    move-object/from16 v0, v36

    iput-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    const/4 v0, 0x4

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    invoke-static {v3, v8}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_24
    .catch Ljava/lang/Exception; {:try_start_24 .. :try_end_24} :catch_3
    .catchall {:try_start_24 .. :try_end_24} :catchall_12

    if-eq v0, v11, :cond_11

    :goto_3
    :try_start_25
    sget-wide v2, Lcom/anthropic/voice/internal/readaloud/h;->CC:J

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v1, v0, Lcom/anthropic/voice/internal/readaloud/h;->V:Lp90/b4;

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    move-object/from16 v0, v36

    iput-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    const/4 v0, 0x5

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    sget-object v6, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Lc86/r;

    move-object v4, v13

    const/16 v5, 0x12

    invoke-direct/range {v0 .. v5}, Lc86/r;-><init>(Ljava/lang/Object;JLjava/lang/Object;B)V

    invoke-static {v6, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_11

    move-object/from16 v0, p1

    if-eq v0, v11, :cond_11

    :goto_4
    :try_start_26
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_d

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v1, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    sget-object v2, Lcom/anthropic/voice/internal/readaloud/h;->C4:Lg65/f;

    invoke-virtual {v0, v13, v1}, Lcom/anthropic/voice/internal/readaloud/h;->B0(Ll14/d;Ll25/dk;)V
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_10

    goto/16 :goto_b

    :catchall_10
    move-exception v3

    goto/16 :goto_12

    :catchall_11
    move-exception v3

    goto/16 :goto_12

    :catchall_12
    move-exception v6

    goto :goto_7

    :catch_3
    move-exception v3

    goto :goto_5

    :catchall_13
    move-exception v6

    goto :goto_7

    :catch_4
    move-exception v3

    goto :goto_5

    :catchall_14
    move-exception v6

    goto :goto_7

    :catch_5
    move-exception v3

    goto :goto_5

    :catchall_15
    move-exception v6

    goto :goto_7

    :catch_6
    move-exception v3

    goto :goto_5

    :catchall_16
    move-exception v6

    goto :goto_7

    :catch_7
    move-exception v3

    goto :goto_5

    :catch_8
    move-exception v3

    goto :goto_5

    :catchall_17
    move-exception v6

    goto :goto_7

    :catch_9
    move-exception v3

    :goto_5
    :try_start_27
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    invoke-virtual {v0}, Ll25/dk;->H7()Ljava/lang/Exception;

    move-result-object v4

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-nez v0, :cond_a

    if-eqz v4, :cond_a

    if-eq v4, v3, :cond_a

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v5, v0, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    instance-of v0, v3, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;

    if-eqz v0, :cond_9

    move-object v0, v3

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;->CF:Ljava/lang/Integer;

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, -0x6

    if-eq v0, v2, :cond_8

    :cond_7
    const/4 v1, 0x0

    :cond_8
    const/4 v6, 0x3

    if-nez v1, :cond_9

    goto :goto_6

    :catchall_18
    move-exception v6

    goto :goto_7

    :cond_9
    const/4 v6, 0x2

    :goto_6
    move-object/from16 v0, v34

    move-object/from16 v1, v35

    invoke-static {v1, v0}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v0

    const-string v1, "failed_stream_tail"

    move-object/from16 v2, v33

    invoke-static {v2, v1}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v1

    filled-new-array {v0, v1}, [Lp51/k;

    move-result-object v0

    invoke-static {v0}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    move-result-object v0

    const/4 v1, 0x2

    invoke-static {v5, v3, v6, v0, v1}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V

    invoke-static {v4, v3}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    throw v4

    :cond_a
    throw v3
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_18

    :goto_7
    :try_start_28
    sget-wide v2, Lcom/anthropic/voice/internal/readaloud/h;->CC:J

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v1, v0, Lcom/anthropic/voice/internal/readaloud/h;->V:Lp90/b4;

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    iput-object v6, v8, Lcom/anthropic/voice/internal/readaloud/g;->KF:Ljava/lang/Object;

    const/4 v0, 0x6

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    sget-object v7, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Lc86/r;

    move-object v4, v13

    const/16 v5, 0x12

    invoke-direct/range {v0 .. v5}, Lc86/r;-><init>(Ljava/lang/Object;JLjava/lang/Object;B)V

    invoke-static {v7, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    move-object/from16 v0, p1

    if-eq v0, v11, :cond_11

    :goto_8
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_b

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v1, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    sget-object v2, Lcom/anthropic/voice/internal/readaloud/h;->C4:Lg65/f;

    invoke-virtual {v0, v13, v1}, Lcom/anthropic/voice/internal/readaloud/h;->B0(Ll14/d;Ll25/dk;)V

    :cond_b
    throw v6

    :catchall_19
    move-exception v3

    goto/16 :goto_12

    :catchall_1a
    move-exception v3

    goto/16 :goto_12

    :catchall_1b
    move-exception v3

    goto/16 :goto_12

    :catchall_1c
    move-exception v3

    goto/16 :goto_12

    :catchall_1d
    move-exception v3

    goto/16 :goto_12

    :goto_9
    new-instance v1, Lcom/anthropic/voice/internal/readaloud/AudioDecoderException;

    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :catchall_1e
    move-exception v3

    goto/16 :goto_12

    :cond_c
    iget-object v13, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->CL:Ljava/util/List;
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_11

    :try_start_29
    new-instance v16, Lk59/bv;
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_29

    :try_start_2a
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K5:Ll19/rw;

    move-object/from16 v17, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K6:Ld57/g;

    move-object/from16 v26, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K7:Lj84/cf1;
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_28

    move-object/from16 v27, v0

    move-object/from16 v18, v9

    move-object/from16 v19, v15

    move-object/from16 v20, v13

    move-object/from16 v21, v32

    move-object/from16 v22, v3

    move-object/from16 v23, v30

    move-object/from16 v24, v36

    move-object/from16 v25, v31

    :try_start_2b
    invoke-direct/range {v16 .. v27}, Lk59/bv;-><init>(Ll19/rw;Lp70/b7;Lk63/cl;Lcom/anthropic/voice/internal/readaloud/h;Lp90/b8;Ll25/dk;Lp70/b5;Lp70/b6;Lp70/b2;Ld57/g;Lj84/cf1;)V
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_27

    move-object/from16 v0, v32

    :try_start_2c
    iput-object v0, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    move-object/from16 v0, v31

    iput-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    move-object/from16 v0, v30

    iput-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    move-object/from16 v0, v36

    iput-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v15, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_26

    :try_start_2d
    iput-byte v5, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_25

    :try_start_2e
    new-instance v0, Ll25/dm;

    invoke-direct {v0, v13, v8}, Ll25/dm;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Lp60/l;)V

    move-object/from16 v1, v16

    invoke-virtual {v13, v3, v4, v1, v0}, Lcom/anthropic/voice/internal/readaloud/h;->F(Ll25/dk;Ljava/util/List;Lp69/j;Ll25/dm;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2e
    .catchall {:try_start_2e .. :try_end_2e} :catchall_24

    if-eq v0, v11, :cond_11

    :goto_a
    :try_start_2f
    iget-object v14, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    move-object/from16 v16, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K6:Ld57/g;

    move-object/from16 v21, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K7:Lj84/cf1;

    move-object/from16 v22, v0

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    move-object/from16 v0, v36

    iput-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-byte v6, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    new-instance v23, Ll25/f5;

    move-object/from16 v0, v23

    invoke-direct {v0, v8, v12}, Ll25/f5;-><init>(Lp58/f;B)V

    move-object v13, v15

    move-object/from16 v15, v32

    move-object/from16 v17, v30

    move-object/from16 v18, v9

    move-object/from16 v19, v36

    move-object/from16 v20, v31

    invoke-static/range {v13 .. v23}, Lcom/anthropic/voice/internal/readaloud/g;->L(Lk63/cl;Lcom/anthropic/voice/internal/readaloud/h;Lp90/b8;Ll25/dk;Lp70/b5;Lp70/b7;Lp70/b6;Lp70/b2;Ld57/g;Lj84/cf1;Ll25/f5;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_23

    if-eq v0, v11, :cond_11

    :cond_d
    :goto_b
    :try_start_30
    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    move-object/from16 v0, v36

    iget-wide v5, v0, Lp70/b6;->CF:J

    const-wide/16 v0, 0x2

    div-long/2addr v5, v0

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    const/4 v0, 0x7

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    sget-object v0, Lcom/anthropic/voice/internal/readaloud/h;->C4:Lg65/f;

    new-instance v0, Ll23/l;

    const/4 v1, 0x1

    invoke-direct {v0, v3, v8, v1}, Ll23/l;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v3, v4, v5, v6, v0}, Lcom/anthropic/voice/internal/readaloud/h;->R(Ll25/dk;JLl23/l;)Ljava/lang/Object;

    move-result-object v0
    :try_end_30
    .catchall {:try_start_30 .. :try_end_30} :catchall_22

    if-eq v0, v11, :cond_11

    :goto_c
    :try_start_31
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    invoke-virtual {v0}, Ll25/dk;->H7()Ljava/lang/Exception;

    move-result-object v0

    if-nez v0, :cond_f

    const/4 v0, 0x1

    iput-boolean v0, v10, Lp70/b2;->CF:Z
    :try_end_31
    .catchall {:try_start_31 .. :try_end_31} :catchall_20

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    invoke-static {v0}, Lj7/b;->B1(Ljava/lang/Object;)V

    :cond_e
    :goto_d
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lp90/cx;

    invoke-static {v0}, Lp90/c7;->DK(Lp90/c7;)V

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KH:Ljava/lang/Object;

    check-cast v0, Lp90/cx;

    invoke-static {v0}, Lp90/c7;->DK(Lp90/c7;)V

    :try_start_32
    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    const/16 v0, 0x9

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    sget-object v0, Lcom/anthropic/voice/internal/readaloud/h;->C4:Lg65/f;

    new-instance v0, Ll19/h0;

    const/16 v1, 0xc

    invoke-direct {v0, v3, v8, v1}, Ll19/h0;-><init>(Ljava/lang/Object;Lp58/f;B)V

    const/4 v1, 0x1

    invoke-virtual {v3, v1, v0}, Lcom/anthropic/voice/internal/readaloud/h;->BD(ZLl19/h0;)Ljava/lang/Object;

    move-result-object v0
    :try_end_32
    .catchall {:try_start_32 .. :try_end_32} :catchall_1f

    if-eq v0, v11, :cond_11

    :goto_e
    sget-object v4, Lp90/cr;->CG:Lp90/cr;

    new-instance v3, Lk63/cg;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;

    const/16 v1, 0x15

    invoke-direct {v3, v0, v1}, Lk63/cg;-><init>(Ljava/lang/Object;B)V

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    const/16 v0, 0xa

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    invoke-static {v4, v3, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v11, :cond_11

    :goto_f
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :catchall_1f
    move-exception v3

    :goto_10
    sget-object v5, Lp90/cr;->CG:Lp90/cr;

    new-instance v4, Lk63/cg;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;

    const/16 v1, 0x15

    invoke-direct {v4, v0, v1}, Lk63/cg;-><init>(Ljava/lang/Object;B)V

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    const/16 v0, 0xb

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    invoke-static {v5, v4, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v11, :cond_11

    :goto_11
    throw v3

    :catchall_20
    move-exception v3

    goto :goto_12

    :cond_f
    :try_start_33
    throw v0
    :try_end_33
    .catchall {:try_start_33 .. :try_end_33} :catchall_21

    :catchall_21
    move-exception v3

    goto :goto_12

    :catchall_22
    move-exception v3

    goto :goto_12

    :catchall_23
    move-exception v3

    goto :goto_12

    :catchall_24
    move-exception v3

    goto :goto_12

    :catchall_25
    move-exception v3

    goto :goto_12

    :catchall_26
    move-exception v3

    goto :goto_12

    :catchall_27
    move-exception v3

    goto :goto_12

    :catchall_28
    move-exception v3

    goto :goto_12

    :catchall_29
    move-exception v3

    goto :goto_12

    :catchall_2a
    move-exception v3

    :goto_12
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    invoke-static {v0}, Lj7/b;->B1(Ljava/lang/Object;)V

    :cond_10
    :goto_13
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lp90/cx;

    invoke-static {v0}, Lp90/c7;->DK(Lp90/c7;)V

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KH:Ljava/lang/Object;

    check-cast v0, Lp90/cx;

    invoke-static {v0}, Lp90/c7;->DK(Lp90/c7;)V

    :try_start_34
    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KF:Ljava/lang/Object;

    const/16 v0, 0xd

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    sget-object v0, Lcom/anthropic/voice/internal/readaloud/h;->C4:Lg65/f;

    new-instance v0, Ll19/h0;

    const/16 v1, 0xc

    invoke-direct {v0, v4, v8, v1}, Ll19/h0;-><init>(Ljava/lang/Object;Lp58/f;B)V

    const/4 v1, 0x1

    invoke-virtual {v4, v1, v0}, Lcom/anthropic/voice/internal/readaloud/h;->BD(ZLl19/h0;)Ljava/lang/Object;

    move-result-object v0
    :try_end_34
    .catchall {:try_start_34 .. :try_end_34} :catchall_2b

    if-eq v0, v11, :cond_11

    :goto_14
    sget-object v5, Lp90/cr;->CG:Lp90/cr;

    new-instance v4, Lk63/cg;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;

    const/16 v1, 0x15

    invoke-direct {v4, v0, v1}, Lk63/cg;-><init>(Ljava/lang/Object;B)V

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    const/16 v0, 0xe

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    invoke-static {v5, v4, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v11, :cond_11

    :goto_15
    throw v3

    :catchall_2b
    move-exception v3

    :goto_16
    sget-object v5, Lp90/cr;->CG:Lp90/cr;

    new-instance v4, Lk63/cg;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;

    const/16 v1, 0x15

    invoke-direct {v4, v0, v1}, Lk63/cg;-><init>(Ljava/lang/Object;B)V

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    iput-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KF:Ljava/lang/Object;

    const/16 v0, 0xf

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    invoke-static {v5, v4, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_12

    :cond_11
    :goto_17
    return-object v11

    :cond_12
    :goto_18
    throw v3

    nop

    :pswitch_data_0
    .packed-switch 0x0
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

.method public static L(Lk63/cl;Lcom/anthropic/voice/internal/readaloud/h;Lp90/b8;Ll25/dk;Lp70/b5;Lp70/b7;Lp70/b6;Lp70/b2;Ld57/g;Lj84/cf1;Ll25/f5;)Ljava/lang/Object;
    .locals 6

    move-object v0, p1

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    move-object v4, p5

    move-object p1, p8

    move-object/from16 p5, p10

    move-object p8, p7

    move-object p7, p6

    iget-object v5, p5, Ll25/f5;->K0:Ljava/lang/Object;

    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v5, p5, Ll25/f5;->K1:Z

    if-eqz v5, :cond_0

    iget-object v0, p5, Ll25/f5;->JZ:Ljava/lang/Object;

    move-object/from16 p10, v0

    check-cast p10, Ljava/util/Iterator;

    iget-object p9, p5, Ll25/f5;->JX:Ljava/lang/Object;

    check-cast p9, Lp69/k;

    iget-object p1, p5, Ll25/f5;->CP:Ljava/lang/Object;

    check-cast p1, Lp69/b;

    iget-object v0, p5, Ll25/f5;->CN:Lp70/b2;

    move-object p8, v0

    iget-object v0, p5, Ll25/f5;->CM:Ljava/io/Serializable;

    move-object p7, v0

    check-cast p7, Lp70/b6;

    iget-object v4, p5, Ll25/f5;->CG:Lp70/b7;

    iget-object v3, p5, Ll25/f5;->CL:Lp70/b5;

    iget-object v2, p5, Ll25/f5;->CK:Ljava/lang/Object;

    check-cast v2, Ll25/dk;

    iget-object v1, p5, Ll25/f5;->CJ:Ljava/lang/Object;

    check-cast v1, Lp90/b8;

    iget-object v0, p5, Ll25/f5;->CH:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    goto :goto_0

    :cond_0
    iget-object v5, p0, Lk63/cl;->CH:Ljava/lang/Object;

    check-cast v5, Ljava/util/ArrayList;

    if-nez v5, :cond_1

    sget-object v5, Lp52/b9;->CF:Lp52/b9;

    :cond_1
    const/4 p2, 0x0

    iput-object p2, p0, Lk63/cl;->CH:Ljava/lang/Object;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p10

    :cond_2
    :goto_0
    invoke-interface/range {p10 .. p10}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface/range {p10 .. p10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, [B

    iput-object v0, p5, Ll25/f5;->CH:Ljava/lang/Object;

    iput-object v1, p5, Ll25/f5;->CJ:Ljava/lang/Object;

    iput-object v2, p5, Ll25/f5;->CK:Ljava/lang/Object;

    iput-object v3, p5, Ll25/f5;->CL:Lp70/b5;

    iput-object v4, p5, Ll25/f5;->CG:Lp70/b7;

    iput-object p7, p5, Ll25/f5;->CM:Ljava/io/Serializable;

    iput-object p8, p5, Ll25/f5;->CN:Lp70/b2;

    iput-object p1, p5, Ll25/f5;->CP:Ljava/lang/Object;

    iput-object p9, p5, Ll25/f5;->JX:Ljava/lang/Object;

    move-object/from16 v5, p10

    iput-object v5, p5, Ll25/f5;->JZ:Ljava/lang/Object;

    const/4 v5, 0x1

    iput-boolean v5, p5, Ll25/f5;->K1:Z

    new-instance p4, Ll25/f6;

    invoke-direct {p4, p5}, Lp60/d;-><init>(Lp58/f;)V

    move-object v5, p7

    move-object p0, p8

    move-object p2, p9

    invoke-static/range {v0 .. v10}, Lcom/anthropic/voice/internal/readaloud/g;->P(Lcom/anthropic/voice/internal/readaloud/h;Lp90/b8;Ll25/dk;Lp70/b5;Lp70/b7;Lp70/b6;Lp70/b2;Lp69/b;Lp69/k;[BLl25/f6;)Ljava/lang/Object;

    move-result-object v5

    sget-object p0, Lp59/b;->CF:Lp59/b;

    if-ne v5, p0, :cond_2

    return-object p0

    :cond_3
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public static M(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;JLd38/fj;)Ljava/lang/Object;
    .locals 6

    sget-object v5, Lp51/b2;->B:Lp51/b2;

    iget-object v0, p4, Ld38/fj;->CH:Ljava/lang/Object;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p4, Ld38/fj;->CJ:B

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    iget-wide p2, p4, Ld38/fj;->CG:J

    iget-object v3, p4, Ld38/fj;->CM:Ljava/lang/Object;

    check-cast v3, Lp80/g;

    if-eq v0, v2, :cond_0

    return-object v5

    :cond_0
    iget-object p1, p4, Ld38/fj;->CL:Ljava/lang/Object;

    check-cast p1, Ll25/dk;

    iget-object p0, p4, Ld38/fj;->CK:Ljava/lang/Object;

    check-cast p0, Lcom/anthropic/voice/internal/readaloud/h;

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->F:Ll28/n;

    new-instance v1, Ll25/cx;

    invoke-direct {v1, v0}, Ll25/cx;-><init>(Ll28/n;)V

    invoke-virtual {v1}, Lp80/c;->B()Lp80/g;

    move-result-object v0

    check-cast v0, Lp80/b;

    invoke-virtual {v0, p2, p3}, Lp80/b;->D7(J)Lp80/g;

    move-result-object v3

    :cond_2
    :goto_0
    invoke-interface {v3}, Lp80/t;->F()Z

    move-result v0

    if-eqz v0, :cond_3

    sget-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->CB:J

    iput-object p0, p4, Ld38/fj;->CK:Ljava/lang/Object;

    iput-object p1, p4, Ld38/fj;->CL:Ljava/lang/Object;

    iput-object v3, p4, Ld38/fj;->CM:Ljava/lang/Object;

    iput-wide p2, p4, Ld38/fj;->CG:J

    iput-byte v2, p4, Ld38/fj;->CJ:B

    invoke-static {v0, v1, p4}, Lp90/b9;->W(JLp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_2

    goto :goto_1

    :cond_3
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;

    if-ne v0, p1, :cond_4

    const/4 v1, 0x0

    iput-object v1, p4, Ld38/fj;->CK:Ljava/lang/Object;

    iput-object v1, p4, Ld38/fj;->CL:Ljava/lang/Object;

    iput-object v1, p4, Ld38/fj;->CM:Ljava/lang/Object;

    iput-wide p2, p4, Ld38/fj;->CG:J

    const/4 v0, 0x2

    iput-byte v0, p4, Ld38/fj;->CJ:B

    new-instance v0, Ll19/h0;

    const/16 v2, 0xc

    invoke-direct {v0, p0, p4, v2}, Ll19/h0;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v1, v0}, Lcom/anthropic/voice/internal/readaloud/h;->BD(ZLl19/h0;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_4

    :goto_1
    return-object v4

    :cond_4
    return-object v5
.end method

.method public static N(Lp70/b7;Lk63/cl;Lcom/anthropic/voice/internal/readaloud/h;Lp90/b8;Ll25/dk;Lp70/b5;Lp70/b6;Lp70/b2;Ld57/g;Lj84/cf1;[BLl25/f5;)Ljava/lang/Object;
    .locals 12

    move-object/from16 v0, p11

    iget-object v1, v0, Ll25/f5;->K0:Ljava/lang/Object;

    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v1, v0, Ll25/f5;->K1:Z

    if-eqz v1, :cond_0

    iget-object p0, v0, Ll25/f5;->JZ:Ljava/lang/Object;

    check-cast p0, Ljava/util/Iterator;

    iget-object p1, v0, Ll25/f5;->JX:Ljava/lang/Object;

    check-cast p1, Lp69/k;

    iget-object v1, v0, Ll25/f5;->CP:Ljava/lang/Object;

    check-cast v1, Lp69/b;

    iget-object v2, v0, Ll25/f5;->CN:Lp70/b2;

    iget-object v3, v0, Ll25/f5;->CM:Ljava/io/Serializable;

    check-cast v3, Lp70/b6;

    iget-object v4, v0, Ll25/f5;->CL:Lp70/b5;

    iget-object v5, v0, Ll25/f5;->CK:Ljava/lang/Object;

    check-cast v5, Ll25/dk;

    iget-object v6, v0, Ll25/f5;->CJ:Ljava/lang/Object;

    check-cast v6, Lp90/b8;

    iget-object v7, v0, Ll25/f5;->CH:Ljava/lang/Object;

    check-cast v7, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v8, v0, Ll25/f5;->CG:Lp70/b7;

    move-object v9, v8

    move-object v8, v1

    move-object v1, v7

    move-object v7, v2

    move-object v2, v6

    move-object v6, v3

    move-object v3, v5

    move-object v5, v9

    move-object v9, p1

    goto/16 :goto_2

    :cond_0
    iget-object v1, p0, Lp70/b7;->CF:Ljava/lang/Object;

    const/4 v2, 0x0

    if-nez v1, :cond_7

    iget-object v1, p1, Lk63/cl;->CH:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    if-nez v1, :cond_1

    invoke-static/range {p10 .. p10}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    goto :goto_1

    :cond_1
    move-object/from16 v3, p10

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v3, :cond_2

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v6, v6, 0x1

    check-cast v7, [B

    array-length v7, v7

    int-to-long v7, v7

    add-long/2addr v4, v7

    goto :goto_0

    :cond_2
    iget-object v1, p1, Lk63/cl;->CG:Ljava/lang/Object;

    check-cast v1, Lp51/p;

    invoke-virtual {v1}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    cmp-long v1, v4, v6

    sget-object v3, Lp52/b9;->CF:Lp52/b9;

    if-ltz v1, :cond_4

    iget-object v1, p1, Lk63/cl;->CH:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    if-nez v1, :cond_3

    move-object v1, v3

    :cond_3
    iput-object v2, p1, Lk63/cl;->CH:Ljava/lang/Object;

    move-object p1, v1

    goto :goto_1

    :cond_4
    move-object p1, v3

    :goto_1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v5, p0

    move-object p0, p1

    move-object v1, p2

    move-object v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_6

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    move-object v10, p1

    check-cast v10, [B

    iput-object v5, v0, Ll25/f5;->CG:Lp70/b7;

    iput-object v1, v0, Ll25/f5;->CH:Ljava/lang/Object;

    iput-object v2, v0, Ll25/f5;->CJ:Ljava/lang/Object;

    iput-object v3, v0, Ll25/f5;->CK:Ljava/lang/Object;

    iput-object v4, v0, Ll25/f5;->CL:Lp70/b5;

    iput-object v6, v0, Ll25/f5;->CM:Ljava/io/Serializable;

    iput-object v7, v0, Ll25/f5;->CN:Lp70/b2;

    iput-object v8, v0, Ll25/f5;->CP:Ljava/lang/Object;

    iput-object v9, v0, Ll25/f5;->JX:Ljava/lang/Object;

    iput-object p0, v0, Ll25/f5;->JZ:Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, v0, Ll25/f5;->K1:Z

    new-instance v11, Ll25/f6;

    invoke-direct {v11, v0}, Lp60/d;-><init>(Lp58/f;)V

    invoke-static/range {v1 .. v11}, Lcom/anthropic/voice/internal/readaloud/g;->P(Lcom/anthropic/voice/internal/readaloud/h;Lp90/b8;Ll25/dk;Lp70/b5;Lp70/b7;Lp70/b6;Lp70/b2;Lp69/b;Lp69/k;[BLl25/f6;)Ljava/lang/Object;

    move-result-object p1

    sget-object v10, Lp59/b;->CF:Lp59/b;

    if-ne p1, v10, :cond_5

    return-object v10

    :cond_6
    sget-object p0, Lp51/b2;->B:Lp51/b2;

    return-object p0

    :cond_7
    invoke-static {}, Lo80/k;->T()V

    return-object v2
.end method

.method public static P(Lcom/anthropic/voice/internal/readaloud/h;Lp90/b8;Ll25/dk;Lp70/b5;Lp70/b7;Lp70/b6;Lp70/b2;Lp69/b;Lp69/k;[BLl25/f6;)Ljava/lang/Object;
    .locals 27

    move-object/from16 v7, p4

    move-object/from16 v9, p0

    move-object/from16 v11, p3

    move-object/from16 v12, p5

    move-object/from16 v13, p9

    move-object/from16 v14, p2

    move-object/from16 v15, p6

    move-object/from16 v23, p8

    move-object/from16 v8, p10

    iget-object v3, v8, Ll25/f6;->K4:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v10, v8, Ll25/f6;->K5:B

    sget-object v25, Lp51/b2;->B:Lp51/b2;

    sget-object v26, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v10, :cond_3

    if-eq v10, v1, :cond_2

    const/4 v0, 0x2

    if-eq v10, v0, :cond_1

    iget v4, v8, Ll25/f6;->K2:I

    const/4 v0, 0x3

    if-eq v10, v0, :cond_0

    iget-object v10, v8, Ll25/f6;->K0:Ljava/lang/Object;

    check-cast v10, Lp70/b7;

    iget-object v2, v8, Ll25/f6;->JZ:Lp70/b7;

    iget-object v13, v8, Ll25/f6;->JX:[B

    iget-object v0, v8, Ll25/f6;->CP:Lp69/k;

    move-object/from16 v23, v0

    iget-object v0, v8, Ll25/f6;->CN:Lp69/b;

    move-object/from16 p7, v0

    iget-object v15, v8, Ll25/f6;->CM:Lp70/b2;

    iget-object v12, v8, Ll25/f6;->CL:Lp70/b6;

    iget-object v7, v8, Ll25/f6;->CK:Lp70/b7;

    iget-object v11, v8, Ll25/f6;->CJ:Lp70/b5;

    iget-object v14, v8, Ll25/f6;->CH:Ll25/dk;

    iget-object v0, v8, Ll25/f6;->CG:Lp90/b8;

    move-object/from16 p1, v0

    iget-object v9, v8, Ll25/f6;->CF:Lcom/anthropic/voice/internal/readaloud/h;

    goto/16 :goto_8

    :cond_0
    iget-object v10, v8, Ll25/f6;->JZ:Lp70/b7;

    iget-object v13, v8, Ll25/f6;->JX:[B

    iget-object v0, v8, Ll25/f6;->CP:Lp69/k;

    move-object/from16 v23, v0

    iget-object v0, v8, Ll25/f6;->CN:Lp69/b;

    move-object/from16 p7, v0

    iget-object v15, v8, Ll25/f6;->CM:Lp70/b2;

    iget-object v12, v8, Ll25/f6;->CL:Lp70/b6;

    iget-object v7, v8, Ll25/f6;->CK:Lp70/b7;

    iget-object v11, v8, Ll25/f6;->CJ:Lp70/b5;

    iget-object v14, v8, Ll25/f6;->CH:Ll25/dk;

    iget-object v0, v8, Ll25/f6;->CG:Lp90/b8;

    move-object/from16 p1, v0

    iget-object v9, v8, Ll25/f6;->CF:Lcom/anthropic/voice/internal/readaloud/h;

    goto/16 :goto_1

    :cond_1
    iget v3, v8, Ll25/f6;->K3:I

    iget v4, v8, Ll25/f6;->K2:I

    iget-object v1, v8, Ll25/f6;->K0:Ljava/lang/Object;

    check-cast v1, Lq00/b;

    iget-object v10, v8, Ll25/f6;->JZ:Lp70/b7;

    iget-object v13, v8, Ll25/f6;->JX:[B

    iget-object v0, v8, Ll25/f6;->CP:Lp69/k;

    move-object/from16 v23, v0

    iget-object v0, v8, Ll25/f6;->CN:Lp69/b;

    move-object/from16 p7, v0

    iget-object v15, v8, Ll25/f6;->CM:Lp70/b2;

    iget-object v12, v8, Ll25/f6;->CL:Lp70/b6;

    iget-object v7, v8, Ll25/f6;->CK:Lp70/b7;

    iget-object v11, v8, Ll25/f6;->CJ:Lp70/b5;

    iget-object v14, v8, Ll25/f6;->CH:Ll25/dk;

    iget-object v0, v8, Ll25/f6;->CG:Lp90/b8;

    move-object/from16 p1, v0

    iget-object v9, v8, Ll25/f6;->CF:Lcom/anthropic/voice/internal/readaloud/h;

    goto/16 :goto_6

    :cond_2
    iget-object v3, v8, Ll25/f6;->K1:Lp70/b7;

    iget-object v4, v8, Ll25/f6;->K0:Ljava/lang/Object;

    check-cast v4, Lq00/b;

    iget-object v10, v8, Ll25/f6;->JZ:Lp70/b7;

    iget-object v13, v8, Ll25/f6;->JX:[B

    iget-object v0, v8, Ll25/f6;->CP:Lp69/k;

    move-object/from16 v23, v0

    iget-object v0, v8, Ll25/f6;->CN:Lp69/b;

    move-object/from16 p7, v0

    iget-object v15, v8, Ll25/f6;->CM:Lp70/b2;

    iget-object v12, v8, Ll25/f6;->CL:Lp70/b6;

    iget-object v7, v8, Ll25/f6;->CK:Lp70/b7;

    iget-object v11, v8, Ll25/f6;->CJ:Lp70/b5;

    iget-object v14, v8, Ll25/f6;->CH:Ll25/dk;

    iget-object v0, v8, Ll25/f6;->CG:Lp90/b8;

    move-object/from16 p1, v0

    iget-object v9, v8, Ll25/f6;->CF:Lcom/anthropic/voice/internal/readaloud/h;

    goto :goto_0

    :cond_3
    new-instance v3, Lp70/b7;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iget-object v4, v9, Lcom/anthropic/voice/internal/readaloud/h;->B5:Lq00/d;

    iput-object v9, v8, Ll25/f6;->CF:Lcom/anthropic/voice/internal/readaloud/h;

    move-object/from16 v0, p1

    iput-object v0, v8, Ll25/f6;->CG:Lp90/b8;

    iput-object v14, v8, Ll25/f6;->CH:Ll25/dk;

    iput-object v11, v8, Ll25/f6;->CJ:Lp70/b5;

    iput-object v7, v8, Ll25/f6;->CK:Lp70/b7;

    iput-object v12, v8, Ll25/f6;->CL:Lp70/b6;

    iput-object v15, v8, Ll25/f6;->CM:Lp70/b2;

    move-object/from16 v0, p7

    iput-object v0, v8, Ll25/f6;->CN:Lp69/b;

    move-object/from16 v0, p8

    iput-object v0, v8, Ll25/f6;->CP:Lp69/k;

    iput-object v13, v8, Ll25/f6;->JX:[B

    iput-object v3, v8, Ll25/f6;->JZ:Lp70/b7;

    iput-object v4, v8, Ll25/f6;->K0:Ljava/lang/Object;

    iput-object v3, v8, Ll25/f6;->K1:Lp70/b7;

    iput-byte v1, v8, Ll25/f6;->K5:B

    invoke-virtual {v4, v2, v8}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v5, v26

    move-object v10, v3

    if-eq v0, v5, :cond_e

    :goto_0
    :try_start_0
    iget-object v0, v9, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    invoke-interface {v4, v2}, Lq00/b;->S(Ljava/lang/Object;)V

    if-nez v0, :cond_4

    new-instance v0, Ll28/w;

    const-string v1, "track_null"

    invoke-direct {v0, v1}, Ll28/w;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v14, v0, v2}, Lcom/anthropic/voice/internal/readaloud/h;->N(Ll25/dk;Ll28/w;Ll17/d;)V

    return-object v25

    :cond_4
    iput-object v0, v3, Lp70/b7;->CF:Ljava/lang/Object;

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll17/d;

    iget-object v0, v0, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->getState()I

    move-result v0

    const/4 v4, 0x0

    if-eq v0, v1, :cond_5

    new-instance v0, Ll28/w;

    const-string v1, "not_initialized"

    invoke-direct {v0, v1}, Ll28/w;-><init>(Ljava/lang/String;)V

    iget-object v1, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v1, Ll17/d;

    invoke-virtual {v9, v14, v0, v1}, Lcom/anthropic/voice/internal/readaloud/h;->N(Ll25/dk;Ll28/w;Ll17/d;)V

    return-object v25

    :cond_5
    :goto_1
    array-length v0, v13

    if-ge v4, v0, :cond_10

    iget v2, v11, Lp70/b5;->CF:I

    :try_start_1
    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll17/d;

    iget-object v0, v0, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlaybackHeadPosition()I

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    new-instance v3, Ljava/lang/Integer;

    invoke-direct {v3, v0}, Ljava/lang/Integer;-><init>(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_2

    :catchall_1
    move-exception v0

    :goto_2
    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_3
    iget v0, v11, Lp70/b5;->CF:I

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    instance-of v0, v3, Lp51/l;

    if-eqz v0, :cond_6

    move-object v3, v1

    :cond_6
    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, v11, Lp70/b5;->CF:I

    :try_start_3
    iget-object v1, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v1, Ll17/d;

    array-length v2, v13

    sub-int v16, v2, v4

    iget-object v6, v1, Ll17/d;->B:Landroid/media/AudioTrack;

    iget-boolean v3, v1, Ll17/d;->C:Z

    if-nez v3, :cond_7

    move/from16 v0, v16

    invoke-virtual {v6, v13, v4, v0}, Landroid/media/AudioTrack;->write([BII)I

    move-result v3

    goto :goto_5

    :cond_7
    const/4 v3, 0x0

    :goto_4
    add-int v5, v4, v3

    sub-int v2, v16, v3

    const/4 v0, 0x1

    invoke-virtual {v6, v13, v5, v2, v0}, Landroid/media/AudioTrack;->write([BIII)I

    move-result v0

    if-gez v0, :cond_8

    if-gtz v3, :cond_9

    move v3, v0

    goto :goto_5

    :cond_8
    add-int/2addr v3, v0

    move/from16 v0, v16

    if-eq v3, v0, :cond_9

    invoke-virtual {v6}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v0

    const/4 v2, 0x3

    if-ne v0, v2, :cond_9

    iget-object v0, v1, Ll17/d;->D:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v17

    invoke-static/range {v17 .. v18}, Landroid/os/SystemClock;->sleep(J)V
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_4

    :cond_9
    :goto_5
    if-lez v3, :cond_b

    iget-object v0, v7, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_a

    add-int/2addr v4, v3

    iget-wide v0, v12, Lp70/b6;->CF:J

    int-to-long v2, v3

    add-long/2addr v0, v2

    iput-wide v0, v12, Lp70/b6;->CF:J

    iget-boolean v0, v15, Lp70/b2;->CF:Z

    if-nez v0, :cond_5

    const/4 v0, 0x1

    iput-boolean v0, v15, Lp70/b2;->CF:Z

    invoke-interface/range {p7 .. p7}, Lp69/b;->invoke()Ljava/lang/Object;

    goto/16 :goto_1

    :cond_a
    invoke-static {}, Lo80/k;->T()V

    const/4 v0, 0x0

    return-object v0

    :cond_b
    iget-object v1, v9, Lcom/anthropic/voice/internal/readaloud/h;->B5:Lq00/d;

    iput-object v9, v8, Ll25/f6;->CF:Lcom/anthropic/voice/internal/readaloud/h;

    move-object/from16 v0, p1

    iput-object v0, v8, Ll25/f6;->CG:Lp90/b8;

    iput-object v14, v8, Ll25/f6;->CH:Ll25/dk;

    iput-object v11, v8, Ll25/f6;->CJ:Lp70/b5;

    iput-object v7, v8, Ll25/f6;->CK:Lp70/b7;

    iput-object v12, v8, Ll25/f6;->CL:Lp70/b6;

    iput-object v15, v8, Ll25/f6;->CM:Lp70/b2;

    move-object/from16 v0, p7

    iput-object v0, v8, Ll25/f6;->CN:Lp69/b;

    move-object/from16 v0, v23

    iput-object v0, v8, Ll25/f6;->CP:Lp69/k;

    iput-object v13, v8, Ll25/f6;->JX:[B

    iput-object v10, v8, Ll25/f6;->JZ:Lp70/b7;

    iput-object v1, v8, Ll25/f6;->K0:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, v8, Ll25/f6;->K1:Lp70/b7;

    iput v4, v8, Ll25/f6;->K2:I

    iput v3, v8, Ll25/f6;->K3:I

    const/4 v0, 0x2

    iput-byte v0, v8, Ll25/f6;->K5:B

    invoke-virtual {v1, v2, v8}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v2, v26

    if-eq v0, v2, :cond_e

    :goto_6
    :try_start_4
    iget-object v0, v9, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;

    iget-object v2, v10, Lp70/b7;->CF:Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    const/4 v5, 0x0

    if-eq v0, v2, :cond_c

    const/4 v5, 0x1

    :cond_c
    const/4 v2, 0x0

    invoke-interface {v1, v2}, Lq00/b;->S(Ljava/lang/Object;)V

    if-nez v5, :cond_10

    move-object/from16 v0, p1

    move-object/from16 v5, p7

    move-object/from16 v6, v23

    if-nez v3, :cond_d

    iput-object v9, v8, Ll25/f6;->CF:Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v0, v8, Ll25/f6;->CG:Lp90/b8;

    iput-object v14, v8, Ll25/f6;->CH:Ll25/dk;

    iput-object v11, v8, Ll25/f6;->CJ:Lp70/b5;

    iput-object v7, v8, Ll25/f6;->CK:Lp70/b7;

    iput-object v12, v8, Ll25/f6;->CL:Lp70/b6;

    iput-object v15, v8, Ll25/f6;->CM:Lp70/b2;

    iput-object v5, v8, Ll25/f6;->CN:Lp69/b;

    iput-object v6, v8, Ll25/f6;->CP:Lp69/k;

    iput-object v13, v8, Ll25/f6;->JX:[B

    iput-object v10, v8, Ll25/f6;->JZ:Lp70/b7;

    iput-object v2, v8, Ll25/f6;->K0:Ljava/lang/Object;

    iput v4, v8, Ll25/f6;->K2:I

    iput v3, v8, Ll25/f6;->K3:I

    const/4 v0, 0x3

    iput-byte v0, v8, Ll25/f6;->K5:B

    const-wide/16 v0, 0x32

    invoke-static {v0, v1, v8}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v26

    if-ne v0, v1, :cond_5

    goto :goto_7

    :cond_d
    iget-object v2, v10, Lp70/b7;->CF:Ljava/lang/Object;

    move-object/from16 v17, v2

    check-cast v17, Ll17/d;

    iget v2, v11, Lp70/b5;->CF:I

    move/from16 v19, v2

    iget-wide v1, v12, Lp70/b6;->CF:J

    move-wide/from16 v20, v1

    iput-object v9, v8, Ll25/f6;->CF:Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v0, v8, Ll25/f6;->CG:Lp90/b8;

    iput-object v14, v8, Ll25/f6;->CH:Ll25/dk;

    iput-object v11, v8, Ll25/f6;->CJ:Lp70/b5;

    iput-object v7, v8, Ll25/f6;->CK:Lp70/b7;

    iput-object v12, v8, Ll25/f6;->CL:Lp70/b6;

    iput-object v15, v8, Ll25/f6;->CM:Lp70/b2;

    iput-object v5, v8, Ll25/f6;->CN:Lp69/b;

    iput-object v6, v8, Ll25/f6;->CP:Lp69/k;

    iput-object v13, v8, Ll25/f6;->JX:[B

    iput-object v10, v8, Ll25/f6;->JZ:Lp70/b7;

    iput-object v10, v8, Ll25/f6;->K0:Ljava/lang/Object;

    iput v4, v8, Ll25/f6;->K2:I

    iput v3, v8, Ll25/f6;->K3:I

    const/4 v0, 0x4

    iput-byte v0, v8, Ll25/f6;->K5:B

    new-instance v24, Ll25/dv;

    move-object/from16 v0, v24

    invoke-direct {v0, v9, v8}, Ll25/dv;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/f6;)V

    move-object/from16 v16, v9

    move/from16 v18, v3

    move-object/from16 v22, v14

    invoke-virtual/range {v16 .. v24}, Lcom/anthropic/voice/internal/readaloud/h;->V(Ll17/d;IIJLl25/dk;Lp69/k;Ll25/dv;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v0, v26

    move-object v2, v10

    if-ne v3, v0, :cond_f

    :cond_e
    :goto_7
    return-object v26

    :cond_f
    :goto_8
    check-cast v3, Ll17/d;

    if-eqz v3, :cond_10

    iput-object v3, v10, Lp70/b7;->CF:Ljava/lang/Object;

    const/4 v0, 0x0

    iput v0, v11, Lp70/b5;->CF:I

    const-wide/16 v0, 0x0

    iput-wide v0, v12, Lp70/b6;->CF:J

    move-object v10, v2

    goto/16 :goto_1

    :catchall_2
    move-exception v0

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0

    :catch_0
    :cond_10
    return-object v25

    :catchall_3
    move-exception v0

    invoke-interface {v4, v2}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    move-object/from16 v8, p0

    iget-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->CJ:B

    packed-switch v0, :pswitch_data_0

    sget-object v29, Lp51/b2;->B:Lp51/b2;

    iget-object v11, v8, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v11, Lp90/b8;

    sget-object v16, Lp59/b;->CF:Lp59/b;

    iget-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    const/4 v12, 0x0

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    check-cast v3, Ljava/lang/Throwable;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_0
    check-cast v3, Ljava/lang/Exception;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_8

    :cond_1
    check-cast v3, Ljava/util/concurrent/CancellationException;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_b

    :cond_2
    iget v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->JZ:I

    iget-object v6, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iget-object v7, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v15, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    check-cast v15, Lq00/d;

    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    check-cast v4, Ll17/d;

    iget-object v2, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iget-object v5, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    check-cast v5, Ll17/d;

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    check-cast v3, Ljava/lang/Float;

    iget-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    check-cast v10, Ll26/l;

    iget-object v13, v8, Lcom/anthropic/voice/internal/readaloud/g;->CL:Ljava/util/List;

    iget-object v14, v8, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_1

    :catchall_0
    move-exception v3

    goto/16 :goto_5

    :catch_0
    move-exception v3

    goto/16 :goto_7

    :catch_1
    move-exception v3

    goto/16 :goto_9

    :cond_3
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v4, Ll25/dk;

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->KF:Ljava/lang/Object;

    check-cast v3, Lp69/b;

    const/4 v5, 0x0

    if-eqz v3, :cond_6

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v1, v4, Ll25/dk;->CK:Ll33/b;

    sget-object v2, Ll33/b;->CJ:Ll33/b;

    if-ne v1, v2, :cond_4

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iget-boolean v0, v0, Ll25/b2;->K:Z

    if-nez v0, :cond_5

    :cond_4
    const/4 v3, 0x0

    :cond_5
    if-eqz v3, :cond_6

    invoke-interface {v3}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp80/j;

    :cond_6
    iput-object v5, v4, Ll25/dk;->K3:Lp80/j;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v0, Ll25/dk;

    iget-object v0, v0, Ll25/dk;->K3:Lp80/j;

    if-eqz v0, :cond_8

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v3, Ll25/dk;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iget-object v0, v0, Ll25/b2;->C:Ll25/bn;

    invoke-virtual {v0}, Ll25/bn;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_7

    const-string v0, ""

    :cond_7
    iput-object v0, v3, Ll25/dk;->K5:Ljava/lang/String;

    :cond_8
    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->KH:Ljava/lang/Object;

    check-cast v3, Lp69/b;

    const/4 v14, 0x0

    if-eqz v3, :cond_a

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v0, Ll25/dk;

    iget-object v0, v0, Ll25/dk;->K3:Lp80/j;

    if-eqz v0, :cond_9

    const/4 v3, 0x0

    :cond_9
    if-eqz v3, :cond_a

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v1, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v1, Ll25/dk;

    iget-object v2, v8, Lcom/anthropic/voice/internal/readaloud/g;->K1:Ljava/util/List;

    invoke-virtual {v0, v1, v2, v3}, Lcom/anthropic/voice/internal/readaloud/h;->Q(Ll25/dk;Ljava/util/List;Lp69/b;)Lj83/s6;

    move-result-object v14

    :cond_a
    if-eqz v14, :cond_b

    iget-object v0, v14, Lj83/s6;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->C1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll25/c9;

    iget-object v0, v0, Ll25/c9;->B:Ljava/lang/String;

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v13

    goto :goto_0

    :cond_b
    iget-object v13, v8, Lcom/anthropic/voice/internal/readaloud/g;->K1:Ljava/util/List;

    :goto_0
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->B:Lj84/b52;

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v3, Ll25/dk;

    iget-object v1, v3, Ll25/dk;->CK:Ll33/b;

    iget-object v2, v3, Ll25/dk;->CL:Lp80/j;

    iget-object v3, v3, Ll25/dk;->K5:Ljava/lang/String;

    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v4, Ll25/dk;

    iget-object v4, v4, Ll25/dk;->K6:Ljava/lang/Float;

    iget-object v7, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v7, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v9, Ll25/dk;

    new-instance v5, Ll25/dh;

    invoke-direct {v5, v9, v7}, Ll25/dh;-><init>(Ll25/dk;Lcom/anthropic/voice/internal/readaloud/h;)V

    new-instance v6, Ll25/dh;

    invoke-direct {v6, v7, v9, v12}, Ll25/dh;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;B)V

    iget-object v9, v9, Ll25/dk;->K3:Lp80/j;

    const/4 v7, 0x0

    if-eqz v9, :cond_c

    new-instance v7, Lb09/b;

    const/16 v9, 0x10

    invoke-direct {v7, v12, v9}, Lb09/b;-><init>(Ljava/lang/String;B)V

    :cond_c
    invoke-virtual/range {v0 .. v7}, Lj84/b52;->B2(Ll33/b;Lp80/j;Ljava/lang/String;Ljava/lang/Float;Lp69/g;Ll25/dh;Lb09/b;)Ll26/l;

    move-result-object v10

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v3, Ll25/dk;

    iput-object v10, v0, Lcom/anthropic/voice/internal/readaloud/h;->B3:Ll26/l;

    iput-object v3, v0, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;

    iput-object v10, v3, Ll25/dk;->KK:Ll26/l;

    instance-of v0, v10, Ll25/b5;

    xor-int/lit8 v0, v0, 0x1

    iput v0, v3, Ll25/dk;->KG:I

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iget-object v0, v0, Ll25/b2;->B:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v0, Ll25/dk;

    iget-object v0, v0, Ll25/dk;->CK:Ll33/b;

    iget-char v9, v0, Ll33/b;->CG:C

    new-instance v2, Lp70/b2;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const/4 v5, 0x0

    :try_start_1
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_9
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_7
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    :try_start_2
    invoke-virtual {v0}, Lcom/anthropic/voice/internal/readaloud/h;->W()V

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->T:Ll07/c;

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v9}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {v0, v1}, Ll07/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ll17/d;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_8
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_7
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    move-object v5, v4

    :try_start_3
    iget-object v7, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v7, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v15, v7, Lcom/anthropic/voice/internal/readaloud/h;->B5:Lq00/d;

    iget-object v6, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v6, Ll25/dk;

    iput-object v11, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v14, v8, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;

    iput-object v13, v8, Lcom/anthropic/voice/internal/readaloud/g;->CL:Ljava/util/List;

    iput-object v10, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v2, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    iput-object v15, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v7, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v6, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iput v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->JZ:I

    const/4 v0, 0x1

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    invoke-virtual {v15, v12, v8}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_6
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_5
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    move-object/from16 v1, v16

    if-eq v0, v1, :cond_11

    :goto_1
    :try_start_4
    iget-object v0, v7, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;

    const/4 v1, 0x1

    if-eq v0, v6, :cond_d

    iput-boolean v1, v2, Lp70/b2;->CF:Z

    goto :goto_2

    :catchall_1
    move-exception v0

    goto/16 :goto_4

    :cond_d
    iput-object v4, v7, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;

    iget v0, v6, Ll25/dk;->KF:I

    add-int/2addr v0, v1

    iput v0, v6, Ll25/dk;->KF:I

    iget-object v0, v4, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->play()V

    iput-boolean v1, v6, Ll25/dk;->KL:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_2
    :try_start_5
    invoke-interface {v15, v12}, Lq00/b;->S(Ljava/lang/Object;)V

    iget-boolean v0, v2, Lp70/b2;->CF:Z
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    if-eqz v0, :cond_e

    :try_start_6
    invoke-virtual {v4}, Ll17/d;->B()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception v3

    goto/16 :goto_5

    :catch_2
    move-exception v3

    :try_start_7
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    const/16 v1, 0xe

    invoke-static {v0, v3, v12, v12, v1}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V

    :goto_3
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    invoke-virtual {v0}, Lcom/anthropic/voice/internal/readaloud/h;->BK()V
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_4
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    goto/16 :goto_a

    :catch_3
    move-exception v3

    goto/16 :goto_7

    :catch_4
    move-exception v3

    goto/16 :goto_9

    :cond_e
    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iget-object v0, v0, Ll25/b2;->D:Lb13/bv;

    iget-object v0, v0, Lb13/bv;->F:Ljava/lang/Object;

    check-cast v0, Ld92/bw;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lj77/fc;->BQ(Ll09/f;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v14, :cond_f

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v0, Ll25/dk;

    iget-object v0, v0, Ll25/dk;->K3:Lp80/j;

    if-eqz v0, :cond_10

    :cond_f
    if-nez v1, :cond_10

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v0, Ll25/dk;

    iput-object v3, v0, Ll25/dk;->K6:Ljava/lang/Float;

    :cond_10
    new-instance v0, Lf34/q5;

    iget-object v2, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v2, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v4, Ll25/dk;

    const/16 v5, 0x18

    invoke-direct/range {v0 .. v5}, Lf34/q5;-><init>(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v6, 0x3

    invoke-static {v11, v12, v12, v0, v6}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v25

    new-instance v0, Le36/ch;

    iget-object v1, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v1, Lcom/anthropic/voice/internal/readaloud/h;

    iget-boolean v2, v8, Lcom/anthropic/voice/internal/readaloud/g;->K2:Z

    iget-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    check-cast v3, Ll25/dk;

    move-object v4, v14

    const/4 v5, 0x6

    invoke-direct/range {v0 .. v5}, Le36/ch;-><init>(Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v11, v12, v12, v0, v6}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v26

    iget-object v15, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v15, Lcom/anthropic/voice/internal/readaloud/h;

    iget-object v0, v15, Lcom/anthropic/voice/internal/readaloud/h;->C:Ll25/bv;

    iget-object v4, v0, Ll25/bv;->C:Lp90/b4;

    new-instance v3, Lcom/anthropic/voice/internal/readaloud/g;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->KD:Ljava/lang/Object;

    move-object/from16 v17, v0

    check-cast v17, Ll25/dk;

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K1:Ljava/util/List;

    move-object/from16 v18, v0

    iget-boolean v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K2:Z

    move/from16 v21, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K3:Ll25/f0;

    move-object/from16 v22, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K4:Ll25/f0;

    move-object/from16 v23, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K5:Ll19/rw;

    move-object/from16 v24, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K6:Ld57/g;

    move-object/from16 v27, v0

    iget-object v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K7:Lj84/cf1;

    move/from16 v16, v9

    move-object/from16 v19, v14

    move-object v14, v3

    move-object/from16 v20, v13

    move-object/from16 v28, v0

    invoke-direct/range {v14 .. v28}, Lcom/anthropic/voice/internal/readaloud/g;-><init>(Lcom/anthropic/voice/internal/readaloud/h;ILl25/dk;Ljava/util/List;Lj83/s6;Ljava/util/List;ZLl25/f0;Ll25/f0;Ll19/rw;Lp90/cx;Lp90/cx;Ld57/g;Lj84/cf1;)V

    invoke-static {v11, v4, v6, v3}, Lp90/b9;->BD(Lp90/b8;Lp58/k;ILp69/j;)Lp90/cx;

    invoke-static {v10, v13}, Lcom/anthropic/voice/internal/readaloud/h;->B4(Ll26/l;Ljava/util/List;)V

    goto/16 :goto_a

    :goto_4
    :try_start_8
    invoke-interface {v15, v12}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_4
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    :catchall_3
    move-exception v3

    goto :goto_5

    :catch_5
    move-exception v3

    goto :goto_7

    :catch_6
    move-exception v3

    goto :goto_9

    :catchall_4
    move-exception v3

    goto :goto_5

    :catch_7
    move-exception v3

    goto :goto_7

    :catch_8
    move-exception v3

    goto :goto_9

    :catch_9
    move-exception v3

    goto :goto_9

    :goto_5
    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v4, Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CL:Ljava/util/List;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iput v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->JZ:I

    const/4 v0, 0x4

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    invoke-virtual {v4, v5, v8}, Lcom/anthropic/voice/internal/readaloud/h;->X(Ll17/d;Lcom/anthropic/voice/internal/readaloud/g;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v16

    if-eq v0, v1, :cond_11

    :goto_6
    throw v3

    :goto_7
    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v4, Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CL:Ljava/util/List;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iput v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->JZ:I

    const/4 v0, 0x3

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    invoke-virtual {v4, v5, v8}, Lcom/anthropic/voice/internal/readaloud/h;->X(Ll17/d;Lcom/anthropic/voice/internal/readaloud/g;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v16

    if-eq v0, v1, :cond_11

    :goto_8
    new-instance v0, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;

    invoke-direct {v0, v3, v12, v12}, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;-><init>(Ljava/lang/Exception;Ljava/lang/Integer;Ljava/lang/Integer;)V

    throw v0

    :goto_9
    iget-object v4, v8, Lcom/anthropic/voice/internal/readaloud/g;->KG:Ljava/lang/Object;

    check-cast v4, Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v12, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CK:Lj83/s6;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CL:Ljava/util/List;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K8:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->K9:Ljava/io/Serializable;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KB:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CM:Lp70/b2;

    iput-object v3, v8, Lcom/anthropic/voice/internal/readaloud/g;->CN:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->KC:Ljava/lang/Object;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->CP:Lcom/anthropic/voice/internal/readaloud/h;

    iput-object v12, v8, Lcom/anthropic/voice/internal/readaloud/g;->JX:Ll25/dk;

    iput v9, v8, Lcom/anthropic/voice/internal/readaloud/g;->JZ:I

    const/4 v0, 0x2

    iput-byte v0, v8, Lcom/anthropic/voice/internal/readaloud/g;->K0:B

    invoke-virtual {v4, v5, v8}, Lcom/anthropic/voice/internal/readaloud/h;->X(Ll17/d;Lcom/anthropic/voice/internal/readaloud/g;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v16

    if-ne v0, v1, :cond_12

    :cond_11
    move-object/from16 v29, v16

    :goto_a
    return-object v29

    :cond_12
    :goto_b
    throw v3

    :pswitch_0
    invoke-direct/range {p0 .. p1}, Lcom/anthropic/voice/internal/readaloud/g;->K(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
