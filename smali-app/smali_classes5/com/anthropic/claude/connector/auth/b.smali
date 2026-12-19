.class public final Lcom/anthropic/claude/connector/auth/b;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Lp90/z;

.field public CK:Lp70/b7;

.field public CL:Lp90/c7;

.field public CM:Lf52/k;

.field public CN:Ljava/lang/Throwable;

.field public CP:Lcom/anthropic/claude/connector/auth/c;

.field public JX:Ljava/lang/Object;

.field public JZ:Z

.field public K0:B

.field public final synthetic K1:Lcom/anthropic/claude/connector/auth/c;

.field public final synthetic K2:Ljava/lang/String;

.field public final synthetic K3:Landroid/content/Context;

.field public final synthetic K4:Lf52/b8;

.field public final synthetic K5:Ljava/lang/String;

.field public final synthetic K6:Ljava/lang/String;

.field public final synthetic K7:Z

.field public final synthetic K8:Z

.field public final synthetic K9:Lp69/b;

.field public final synthetic KB:Lz9/x;

.field public final synthetic KC:Lp69/b;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Landroid/content/Context;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZZLp69/b;Lz9/x;Lp69/b;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/connector/auth/b;->K1:Lcom/anthropic/claude/connector/auth/c;

    iput-object p2, p0, Lcom/anthropic/claude/connector/auth/b;->K2:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/connector/auth/b;->K3:Landroid/content/Context;

    iput-object p4, p0, Lcom/anthropic/claude/connector/auth/b;->K4:Lf52/b8;

    iput-object p5, p0, Lcom/anthropic/claude/connector/auth/b;->K5:Ljava/lang/String;

    iput-object p6, p0, Lcom/anthropic/claude/connector/auth/b;->K6:Ljava/lang/String;

    iput-boolean p7, p0, Lcom/anthropic/claude/connector/auth/b;->K7:Z

    iput-boolean p8, p0, Lcom/anthropic/claude/connector/auth/b;->K8:Z

    iput-object p9, p0, Lcom/anthropic/claude/connector/auth/b;->K9:Lp69/b;

    iput-object p10, p0, Lcom/anthropic/claude/connector/auth/b;->KB:Lz9/x;

    iput-object p11, p0, Lcom/anthropic/claude/connector/auth/b;->KC:Lp69/b;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 42

    move-object/from16 v4, p1

    move-object/from16 v8, p0

    iget-object v9, v8, Lcom/anthropic/claude/connector/auth/b;->K1:Lcom/anthropic/claude/connector/auth/c;

    iget-object v6, v9, Lcom/anthropic/claude/connector/auth/c;->V:Lf52/c2;

    move-object/from16 v25, v6

    iget-object v15, v8, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v15, Lp90/b8;

    iget-byte v0, v8, Lcom/anthropic/claude/connector/auth/b;->K0:B

    sget-object v19, Lp51/b2;->B:Lp51/b2;

    iget-boolean v1, v8, Lcom/anthropic/claude/connector/auth/b;->K8:Z

    move/from16 v18, v1

    iget-object v5, v8, Lcom/anthropic/claude/connector/auth/b;->KB:Lz9/x;

    move-object/from16 v24, v5

    sget-object v26, Lp59/b;->CF:Lp59/b;

    move-object/from16 v2, v26

    const/4 v7, 0x0

    const/4 v13, 0x1

    packed-switch v0, :pswitch_data_0

    iget-object v3, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_10

    :pswitch_0
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    return-object v19

    :pswitch_1
    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->JX:Ljava/lang/Object;

    check-cast v0, Lp69/g;

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    check-cast v0, Lf52/b4;

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    check-cast v0, Lf52/q;

    iget-object v11, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iget-object v12, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iget-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    move-object/from16 v21, v11

    move-object/from16 v22, v12

    move-object/from16 v23, v10

    :try_start_0
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_6

    :catchall_0
    move-exception v3

    goto/16 :goto_e

    :catch_0
    move-exception v3

    goto/16 :goto_a

    :pswitch_2
    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->JX:Ljava/lang/Object;

    check-cast v0, Lp69/g;

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    check-cast v0, Lf52/b4;

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    check-cast v0, Lf52/q;

    iget-object v11, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iget-object v12, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iget-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    move-object/from16 v21, v11

    move-object/from16 v22, v12

    move-object/from16 v23, v10

    :try_start_1
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_6

    :pswitch_3
    iget-boolean v6, v8, Lcom/anthropic/claude/connector/auth/b;->JZ:Z

    iget-object v3, v8, Lcom/anthropic/claude/connector/auth/b;->JX:Ljava/lang/Object;

    check-cast v3, Lf52/b8;

    iget-object v5, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    check-cast v0, Lf52/q;

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    move-object/from16 v21, v0

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    move-object/from16 v22, v0

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    move-object/from16 v23, v0

    :try_start_2
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto/16 :goto_4

    :catchall_1
    move-exception v3

    goto/16 :goto_e

    :catch_1
    move-exception v3

    :goto_0
    move-object/from16 v10, v23

    move-object/from16 v11, v21

    move-object/from16 v12, v22

    goto/16 :goto_a

    :catch_2
    move-exception v16

    goto/16 :goto_8

    :pswitch_4
    iget-object v3, v8, Lcom/anthropic/claude/connector/auth/b;->JX:Ljava/lang/Object;

    check-cast v3, Lp51/b2;

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    check-cast v0, Ld27/g;

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    check-cast v0, Lf52/q;

    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    return-object v3

    :pswitch_5
    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    check-cast v0, Ld27/g;

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    check-cast v0, Lf52/q;

    iget-object v11, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iget-object v12, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iget-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    move-object/from16 v21, v11

    move-object/from16 v22, v12

    move-object/from16 v23, v10

    :try_start_3
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto/16 :goto_3

    :pswitch_6
    iget-object v11, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iget-object v12, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iget-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    iget-object v14, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    move-object/from16 v21, v11

    move-object/from16 v22, v12

    move-object/from16 v23, v10

    :try_start_4
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto/16 :goto_2

    :catchall_2
    move-exception v3

    goto/16 :goto_e

    :catch_3
    move-exception v3

    goto :goto_0

    :pswitch_7
    iget-object v11, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iget-object v12, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iget-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    iget-object v14, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    move-object/from16 v21, v11

    move-object/from16 v22, v12

    move-object/from16 v23, v10

    :try_start_5
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_5
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_1

    :pswitch_8
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-static {}, Lp90/b9;->C()Lp90/b0;

    move-result-object v14

    new-instance v10, Lp70/b7;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lp90/bm;->B:Lp98/f;

    sget-object v3, Lp96/q;->B:Lp91/d;

    iget-object v0, v3, Lp91/d;->CK:Lp91/d;

    new-instance v1, Lf41/kn;

    const/4 v4, 0x6

    invoke-direct {v1, v14, v10, v9, v4}, Lf41/kn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v4, 0x4

    invoke-static {v15, v0, v4, v1}, Lp90/b9;->BD(Lp90/b8;Lp58/k;ILp69/j;)Lp90/cx;

    move-result-object v12

    new-instance v11, Lf52/k;

    new-instance v0, Ld72/d1;

    const/4 v1, 0x5

    invoke-direct {v0, v10, v1}, Ld72/d1;-><init>(Lp70/b7;B)V

    new-instance v1, Lf41/f1;

    const/16 v4, 0xc

    invoke-direct {v1, v9, v14, v5, v4}, Lf41/f1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-direct {v11, v0, v1}, Lf52/k;-><init>(Ld72/d1;Lf41/f1;)V

    :try_start_6
    iget-object v4, v3, Lp91/d;->CK:Lp91/d;

    new-instance v3, Lf52/v;

    invoke-direct {v3, v5, v11, v9}, Lf52/v;-><init>(Lz9/x;Lf52/k;Lcom/anthropic/claude/connector/auth/c;)V

    iput-object v15, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v14, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    iput-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    iput-object v12, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iput-object v11, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iput-byte v13, v8, Lcom/anthropic/claude/connector/auth/b;->K0:B

    invoke-static {v4, v3, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_6
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_6 .. :try_end_6} :catch_19
    .catchall {:try_start_6 .. :try_end_6} :catchall_15

    if-eq v0, v2, :cond_1a

    :goto_1
    move-object/from16 v21, v11

    move-object/from16 v22, v12

    move-object/from16 v23, v10

    :try_start_7
    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->K2:Ljava/lang/String;

    move-object/from16 v28, v0

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->K3:Landroid/content/Context;

    move-object/from16 v29, v0

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->K4:Lf52/b8;

    move-object/from16 v32, v0

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->K5:Ljava/lang/String;
    :try_end_7
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_7 .. :try_end_7} :catch_18
    .catchall {:try_start_7 .. :try_end_7} :catchall_14

    move-object/from16 v33, v0

    :try_start_8
    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->K6:Ljava/lang/String;

    move-object/from16 v34, v0

    iget-boolean v0, v8, Lcom/anthropic/claude/connector/auth/b;->K7:Z

    move/from16 v35, v0

    iget-boolean v0, v8, Lcom/anthropic/claude/connector/auth/b;->K8:Z

    move/from16 v37, v0

    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->K9:Lp69/b;

    move-object/from16 v41, v0

    iput-object v15, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v14, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    iput-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    iput-object v12, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iput-object v11, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;
    :try_end_8
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_8 .. :try_end_8} :catch_17
    .catchall {:try_start_8 .. :try_end_8} :catchall_13

    const/4 v0, 0x2

    :try_start_9
    iput-byte v0, v8, Lcom/anthropic/claude/connector/auth/b;->K0:B
    :try_end_9
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_9 .. :try_end_9} :catch_16
    .catchall {:try_start_9 .. :try_end_9} :catchall_12

    move-object/from16 v27, v9

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 p1, 0x1c0c

    :try_start_a
    invoke-static/range {v27 .. v43}, Lcom/anthropic/claude/connector/auth/c;->BD(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lf52/b8;Ljava/lang/String;Ljava/lang/String;ZZZZLp69/g;Lg74/b1;Lp69/b;Lp58/f;I)Ljava/lang/Object;

    move-result-object v4
    :try_end_a
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_a .. :try_end_a} :catch_15
    .catchall {:try_start_a .. :try_end_a} :catchall_11

    if-eq v4, v2, :cond_1a

    :goto_2
    :try_start_b
    check-cast v4, Lf52/q;

    const/4 v0, -0x1

    if-eqz v4, :cond_0

    instance-of v1, v4, Lf52/m;

    const/4 v0, 0x0

    if-nez v1, :cond_0

    instance-of v1, v4, Lf52/l;

    const/4 v0, 0x1

    if-nez v1, :cond_0

    instance-of v1, v4, Lf52/n;

    const/4 v0, -0x2

    if-eqz v1, :cond_0

    const/4 v0, 0x2

    :cond_0
    const/4 v1, -0x1

    if-eq v0, v1, :cond_12

    if-eqz v0, :cond_11

    if-eq v0, v13, :cond_10

    check-cast v4, Lf52/n;

    iget-object v3, v4, Lf52/n;->B:Ld27/g;

    const/4 v0, -0x1

    if-eqz v3, :cond_1

    instance-of v1, v3, Ld27/f;

    const/4 v0, 0x0

    if-nez v1, :cond_1

    instance-of v1, v3, Ld27/d;

    const/4 v0, -0x2

    if-eqz v1, :cond_1

    const/4 v0, 0x1

    :cond_1
    const/4 v1, -0x1

    if-eq v0, v1, :cond_f

    if-nez v0, :cond_e

    move-object v0, v3

    check-cast v0, Ld27/f;

    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ld08/cx;

    iget-object v0, v0, Ld08/cx;->D:Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0
    :try_end_b
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_b .. :try_end_b} :catch_14
    .catchall {:try_start_b .. :try_end_b} :catchall_10

    move/from16 v1, v18

    if-eqz v0, :cond_3

    :try_start_c
    iget-object v3, v8, Lcom/anthropic/claude/connector/auth/b;->K2:Ljava/lang/String;

    iput-object v7, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    iput-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    iput-object v12, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iput-object v11, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    const/4 v0, 0x3

    iput-byte v0, v8, Lcom/anthropic/claude/connector/auth/b;->K0:B
    :try_end_c
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_c .. :try_end_c} :catch_6
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    :try_start_d
    new-instance v0, Ld71/l;

    const/16 v4, 0x8

    invoke-direct {v0, v9, v8, v4}, Ld71/l;-><init>(Ljava/lang/Object;Lp58/f;B)V
    :try_end_d
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_d .. :try_end_d} :catch_5
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    :try_start_e
    invoke-virtual {v9, v3, v1, v0}, Lcom/anthropic/claude/connector/auth/c;->BJ(Ljava/lang/String;ZLd71/l;)Ljava/lang/Object;

    move-result-object v0
    :try_end_e
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_e .. :try_end_e} :catch_4
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    if-eq v0, v2, :cond_1a

    :goto_3
    iput-object v7, v9, Lcom/anthropic/claude/connector/auth/c;->BF:Ljava/lang/String;

    invoke-interface {v12, v7}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    iget-object v0, v9, Lcom/anthropic/claude/connector/auth/c;->H:Lg12/z;

    invoke-static {v0}, Lp90/b9;->BC(Lp90/b8;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_2

    invoke-virtual {v6, v0}, Lf52/c2;->B(Ljava/lang/String;)V

    :cond_2
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    sget-object v1, Lp90/bm;->B:Lp98/f;

    sget-object v1, Lp96/q;->B:Lp91/d;

    iget-object v1, v1, Lp91/d;->CK:Lp91/d;

    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v4

    new-instance v3, Lf52/v;

    invoke-direct {v3, v9, v5, v11}, Lf52/v;-><init>(Lcom/anthropic/claude/connector/auth/c;Lz9/x;Lf52/k;)V

    iput-object v7, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    move-object/from16 v0, v19

    iput-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->JX:Ljava/lang/Object;

    const/4 v0, 0x4

    iput-byte v0, v8, Lcom/anthropic/claude/connector/auth/b;->K0:B

    invoke-static {v4, v3, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v2, :cond_8

    goto/16 :goto_f

    :catch_4
    move-exception v3

    goto/16 :goto_a

    :catch_5
    move-exception v3

    goto/16 :goto_a

    :catchall_3
    move-exception v3

    goto/16 :goto_e

    :catch_6
    move-exception v3

    goto/16 :goto_a

    :cond_3
    move-object v0, v3

    :try_start_f
    check-cast v0, Ld27/f;

    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ld08/cx;

    iget-object v4, v0, Ld08/cx;->C:Ljava/lang/String;

    if-eqz v4, :cond_d

    check-cast v3, Ld27/f;

    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ld08/cx;

    iget-object v0, v0, Ld08/cx;->B:Ljava/lang/String;

    if-nez v0, :cond_4

    const/4 v4, 0x0

    :cond_4
    if-eqz v4, :cond_d

    iput-object v4, v10, Lp70/b7;->CF:Ljava/lang/Object;

    iput-object v4, v9, Lcom/anthropic/claude/connector/auth/c;->BF:Ljava/lang/String;

    iget-object v3, v8, Lcom/anthropic/claude/connector/auth/b;->K4:Lf52/b8;
    :try_end_f
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_f .. :try_end_f} :catch_10
    .catchall {:try_start_f .. :try_end_f} :catchall_d

    move-object v5, v9

    move v6, v1

    :try_start_10
    iput-object v15, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    iput-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    iput-object v12, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iput-object v11, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    iput-object v9, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v3, v8, Lcom/anthropic/claude/connector/auth/b;->JX:Ljava/lang/Object;

    iput-boolean v1, v8, Lcom/anthropic/claude/connector/auth/b;->JZ:Z

    const/4 v0, 0x5

    iput-byte v0, v8, Lcom/anthropic/claude/connector/auth/b;->K0:B
    :try_end_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_11
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_10 .. :try_end_10} :catch_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_d

    :try_start_11
    check-cast v14, Lp90/b0;

    invoke-virtual {v14, v8}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v4
    :try_end_11
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11 .. :try_end_11} :catch_11
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_11 .. :try_end_11} :catch_10
    .catchall {:try_start_11 .. :try_end_11} :catchall_c

    if-eq v4, v2, :cond_1a

    :goto_4
    :try_start_12
    check-cast v4, Lf52/b4;
    :try_end_12
    .catch Ljava/util/concurrent/CancellationException; {:try_start_12 .. :try_end_12} :catch_f
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_12 .. :try_end_12} :catch_e
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    if-eqz v4, :cond_b

    :try_start_13
    iget-object v0, v4, Lf52/b4;->D:Ljava/lang/String;

    if-nez v0, :cond_a

    iget-object v0, v4, Lf52/b4;->B:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0
    :try_end_13
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_13 .. :try_end_13} :catch_e
    .catchall {:try_start_13 .. :try_end_13} :catchall_b

    const/4 v3, 0x6

    if-eqz v0, :cond_9

    move-object/from16 v10, v23

    move-object/from16 v11, v21

    move-object/from16 v12, v22

    :try_start_14
    iget-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->KC:Lp69/b;

    new-instance v16, Lf36/bg6;

    move-object/from16 v1, v16

    const/16 v5, 0x18

    invoke-direct {v1, v15, v0, v9, v5}, Lf36/bg6;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v9}, Lcom/anthropic/claude/connector/auth/c;->B0()Z

    move-result v0
    :try_end_14
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_14 .. :try_end_14} :catch_c
    .catchall {:try_start_14 .. :try_end_14} :catchall_9

    if-eqz v0, :cond_5

    :try_start_15
    iget-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->K2:Ljava/lang/String;

    iget-object v11, v4, Lf52/b4;->B:Ljava/lang/String;

    iget-object v12, v4, Lf52/b4;->C:Ljava/lang/String;
    :try_end_15
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_15 .. :try_end_15} :catch_a
    .catchall {:try_start_15 .. :try_end_15} :catchall_7

    :try_start_16
    iget-object v13, v4, Lf52/b4;->F:Ljava/util/List;

    new-instance v14, Ld37/db;

    const/16 v0, 0x1a

    invoke-direct {v14, v0}, Ld37/db;-><init>(B)V

    iget-boolean v15, v8, Lcom/anthropic/claude/connector/auth/b;->K8:Z

    iput-object v7, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    move-object/from16 v0, v23

    iput-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    move-object/from16 v0, v22

    iput-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    move-object/from16 v0, v21

    iput-object v0, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->JX:Ljava/lang/Object;

    iput-byte v3, v8, Lcom/anthropic/claude/connector/auth/b;->K0:B
    :try_end_16
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_16 .. :try_end_16} :catch_9
    .catchall {:try_start_16 .. :try_end_16} :catchall_6

    :try_start_17
    new-instance v17, Ld38/gw;

    move-object/from16 v0, v17

    const/16 v1, 0xf

    invoke-direct {v0, v9, v8, v1}, Ld38/gw;-><init>(Ljava/lang/Object;Lp58/f;B)V
    :try_end_17
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_17 .. :try_end_17} :catch_8
    .catchall {:try_start_17 .. :try_end_17} :catchall_5

    :try_start_18
    invoke-virtual/range {v9 .. v17}, Lcom/anthropic/claude/connector/auth/c;->J(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lp69/b;ZLp69/g;Ld38/gw;)Ljava/lang/Object;

    move-result-object v0
    :try_end_18
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_18 .. :try_end_18} :catch_7
    .catchall {:try_start_18 .. :try_end_18} :catchall_4

    move-object/from16 v10, v23

    move-object/from16 v11, v21

    move-object/from16 v12, v22

    if-ne v0, v2, :cond_6

    goto/16 :goto_f

    :catchall_4
    move-exception v3

    goto/16 :goto_e

    :catch_7
    move-exception v3

    goto :goto_5

    :catchall_5
    move-exception v3

    goto/16 :goto_e

    :catch_8
    move-exception v3

    :goto_5
    move-object/from16 v10, v23

    move-object/from16 v11, v21

    move-object/from16 v12, v22

    goto/16 :goto_a

    :catchall_6
    move-exception v3

    goto/16 :goto_e

    :catch_9
    move-exception v3

    goto :goto_5

    :catchall_7
    move-exception v3

    goto/16 :goto_e

    :catch_a
    move-exception v3

    goto :goto_5

    :cond_5
    :try_start_19
    iget-object v13, v9, Lcom/anthropic/claude/connector/auth/c;->H:Lg12/z;

    new-instance v0, Ld54/mm;

    iget-object v5, v8, Lcom/anthropic/claude/connector/auth/b;->K2:Ljava/lang/String;

    iget-boolean v6, v8, Lcom/anthropic/claude/connector/auth/b;->K8:Z

    move-object v2, v9

    move-object v3, v4

    move-object v4, v1

    const/16 v1, 0x10

    invoke-direct/range {v0 .. v6}, Ld54/mm;-><init>(BLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Z)V

    const/4 v1, 0x3

    invoke-static {v13, v7, v7, v0, v1}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v3

    iput-object v7, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    iput-object v10, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    iput-object v12, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iput-object v11, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->JX:Ljava/lang/Object;

    const/4 v0, 0x7

    iput-byte v0, v8, Lcom/anthropic/claude/connector/auth/b;->K0:B

    invoke-virtual {v3, v8}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_19
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_19 .. :try_end_19} :catch_b
    .catchall {:try_start_19 .. :try_end_19} :catchall_8

    move-object/from16 v1, v26

    if-eq v0, v1, :cond_1a

    :cond_6
    :goto_6
    iput-object v7, v9, Lcom/anthropic/claude/connector/auth/c;->BF:Ljava/lang/String;

    invoke-interface {v12, v7}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    invoke-virtual {v9}, Lcom/anthropic/claude/connector/auth/c;->X()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, v10, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_7

    move-object/from16 v1, v25

    invoke-virtual {v1, v0}, Lf52/c2;->B(Ljava/lang/String;)V

    :cond_7
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    sget-object v1, Lp90/bm;->B:Lp98/f;

    sget-object v1, Lp96/q;->B:Lp91/d;

    iget-object v1, v1, Lp91/d;->CK:Lp91/d;

    invoke-virtual {v0, v1}, Lp58/b;->BV(Lp58/k;)Lp58/k;

    move-result-object v4

    new-instance v3, Lf52/v;

    move-object/from16 v0, v24

    invoke-direct {v3, v9, v0, v11}, Lf52/v;-><init>(Lcom/anthropic/claude/connector/auth/c;Lz9/x;Lf52/k;)V

    iput-object v7, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->JX:Ljava/lang/Object;

    const/16 v0, 0x8

    iput-byte v0, v8, Lcom/anthropic/claude/connector/auth/b;->K0:B

    invoke-static {v4, v3, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v26

    if-eq v0, v1, :cond_1a

    :cond_8
    return-object v19

    :catchall_8
    move-exception v3

    goto/16 :goto_e

    :catch_b
    move-exception v3

    goto/16 :goto_5

    :catchall_9
    move-exception v3

    goto/16 :goto_e

    :catch_c
    move-exception v3

    goto/16 :goto_a

    :cond_9
    :try_start_1a
    new-instance v0, Lcom/anthropic/claude/connector/auth/McpAuthException$MissingCallbackParameters;

    const-string v1, "Authentication failed: missing \'code\' parameter"

    invoke-direct {v0, v3, v1, v7}, Lcom/anthropic/claude/connector/auth/McpAuthException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    throw v0
    :try_end_1a
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_1a .. :try_end_1a} :catch_d
    .catchall {:try_start_1a .. :try_end_1a} :catchall_a

    :catchall_a
    move-exception v3

    goto/16 :goto_e

    :catch_d
    move-exception v3

    :goto_7
    move-object/from16 v10, v23

    move-object/from16 v11, v21

    move-object/from16 v12, v22

    goto/16 :goto_a

    :catchall_b
    move-exception v3

    goto/16 :goto_e

    :catch_e
    move-exception v3

    goto :goto_7

    :cond_a
    :try_start_1b
    new-instance v1, Lcom/anthropic/claude/connector/auth/McpAuthException$Denied;

    invoke-direct {v1, v0}, Lcom/anthropic/claude/connector/auth/McpAuthException$Denied;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_b
    new-instance v0, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;

    invoke-direct {v0}, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;-><init>()V

    throw v0
    :try_end_1b
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_1b .. :try_end_1b} :catch_d
    .catchall {:try_start_1b .. :try_end_1b} :catchall_a

    :catch_f
    move-exception v16

    goto :goto_8

    :catchall_c
    move-exception v3

    goto/16 :goto_e

    :catchall_d
    move-exception v3

    goto/16 :goto_e

    :catch_10
    move-exception v3

    goto :goto_a

    :catch_11
    move-exception v16

    :goto_8
    if-eqz v6, :cond_c

    :try_start_1c
    const-string v0, "cancelled"

    invoke-virtual {v5, v3, v0}, Lcom/anthropic/claude/connector/auth/c;->BH(Lf52/b8;Ljava/lang/String;)V
    :try_end_1c
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_1c .. :try_end_1c} :catch_12
    .catchall {:try_start_1c .. :try_end_1c} :catchall_e

    goto :goto_9

    :catchall_e
    move-exception v3

    goto/16 :goto_e

    :catch_12
    move-exception v3

    goto :goto_7

    :cond_c
    :goto_9
    :try_start_1d
    invoke-virtual {v5}, Lcom/anthropic/claude/connector/auth/c;->X()Z

    throw v16
    :try_end_1d
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_1d .. :try_end_1d} :catch_12
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    :cond_d
    :try_start_1e
    new-instance v3, Lcom/anthropic/claude/connector/auth/McpAuthException$StartFailed;

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "start-auth returned neither connected=true nor an auth_url/state pair"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, v0, v7}, Lcom/anthropic/claude/connector/auth/McpAuthException$StartFailed;-><init>(Ljava/lang/Throwable;Ld27/d;)V

    throw v3
    :try_end_1e
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_1e .. :try_end_1e} :catch_13
    .catchall {:try_start_1e .. :try_end_1e} :catchall_f

    :catchall_f
    move-exception v3

    goto/16 :goto_e

    :catch_13
    move-exception v3

    goto :goto_a

    :catchall_10
    move-exception v3

    goto/16 :goto_e

    :catch_14
    move-exception v3

    goto :goto_a

    :cond_e
    :try_start_1f
    new-instance v4, Lcom/anthropic/claude/connector/auth/McpAuthException$StartFailed;

    move-object v0, v3

    check-cast v0, Ld27/d;

    invoke-static {v0}, Ld27/n;->B0(Ld27/d;)Ljava/lang/Throwable;

    move-result-object v0

    check-cast v3, Ld27/d;

    invoke-direct {v4, v0, v3}, Lcom/anthropic/claude/connector/auth/McpAuthException$StartFailed;-><init>(Ljava/lang/Throwable;Ld27/d;)V

    throw v4

    :cond_f
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_10
    new-instance v0, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;

    invoke-direct {v0, v13}, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;-><init>(Z)V

    throw v0

    :cond_11
    new-instance v0, Lcom/anthropic/claude/connector/auth/McpAuthException$HandedToABrowser;

    const-string v1, "Authentication continues in a browser"

    const/4 v2, 0x6

    invoke-direct {v0, v2, v1, v7}, Lcom/anthropic/claude/connector/auth/McpAuthException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_12
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_1f
    .catch Lcom/anthropic/claude/connector/auth/McpAuthException; {:try_start_1f .. :try_end_1f} :catch_13
    .catchall {:try_start_1f .. :try_end_1f} :catchall_f

    :catchall_11
    move-exception v3

    goto :goto_e

    :catch_15
    move-exception v3

    goto :goto_a

    :catchall_12
    move-exception v3

    goto :goto_e

    :catch_16
    move-exception v3

    goto :goto_a

    :catchall_13
    move-exception v3

    goto :goto_e

    :catch_17
    move-exception v3

    goto :goto_a

    :catchall_14
    move-exception v3

    goto :goto_e

    :catch_18
    move-exception v3

    goto :goto_a

    :catchall_15
    move-exception v3

    move-object/from16 v21, v11

    move-object/from16 v22, v12

    move-object/from16 v23, v10

    goto :goto_e

    :catch_19
    move-exception v3

    :goto_a
    move-object/from16 v21, v11

    move-object/from16 v22, v12

    move-object/from16 v23, v10

    if-eqz v18, :cond_18

    :try_start_20
    instance-of v0, v3, Lcom/anthropic/claude/connector/auth/McpAuthException$ExchangeFailed;

    if-nez v0, :cond_18

    instance-of v0, v3, Lcom/anthropic/claude/connector/auth/McpAuthException$StartFailed;

    if-nez v0, :cond_18

    instance-of v0, v3, Lcom/anthropic/claude/connector/auth/McpAuthException$HandedToABrowser;
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_17

    if-nez v0, :cond_18

    :try_start_21
    iget-object v15, v8, Lcom/anthropic/claude/connector/auth/b;->K2:Ljava/lang/String;

    invoke-static {v3}, Lcom/anthropic/claude/connector/auth/c;->W(Lcom/anthropic/claude/connector/auth/McpAuthException;)Ljava/lang/String;

    move-result-object v16

    invoke-static {v3}, Lcom/anthropic/claude/connector/auth/c;->V(Lcom/anthropic/claude/connector/auth/McpAuthException;)I

    move-result v17

    invoke-static {v3}, Lf52/f;->B4(Lcom/anthropic/claude/connector/auth/McpAuthException;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_16

    if-eqz v0, :cond_14

    const/4 v1, 0x1

    if-ne v0, v1, :cond_13

    sget-object v19, Lf52/b3;->F:Lc72/bt;

    move-object v0, v3

    check-cast v0, Lcom/anthropic/claude/connector/auth/McpAuthException$Denied;

    invoke-virtual {v0}, Lcom/anthropic/claude/connector/auth/McpAuthException$Denied;->C()Ljava/lang/String;

    move-result-object v0

    const-string v1, "access_denied"

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_17

    :cond_13
    :goto_b
    const/16 v19, 0x0

    goto :goto_c

    :cond_14
    move-object v0, v3

    check-cast v0, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;

    invoke-virtual {v0}, Lcom/anthropic/claude/connector/auth/McpAuthException$Cancelled;->C()Z

    move-result v0

    if-eqz v0, :cond_15

    sget-object v19, Lf52/b3;->G:Lc72/bt;

    goto :goto_c

    :cond_15
    sget-object v19, Lf52/b3;->B:Lc72/bt;

    goto :goto_c

    :cond_16
    invoke-static {}, Lo80/k;->X()V

    goto :goto_b

    :cond_17
    :goto_c
    move-object v14, v9

    const/16 v18, 0x0

    const/16 v20, 0x8

    invoke-static/range {v14 .. v20}, Lcom/anthropic/claude/connector/auth/c;->BL(Lcom/anthropic/claude/connector/auth/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lc72/c2;I)V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_16

    goto :goto_d

    :catchall_16
    move-exception v3

    goto :goto_e

    :catchall_17
    move-exception v3

    goto :goto_e

    :cond_18
    :goto_d
    :try_start_22
    throw v3
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_17

    :goto_e
    iput-object v7, v9, Lcom/anthropic/claude/connector/auth/c;->BF:Ljava/lang/String;

    invoke-static/range {v22 .. v22}, Lp90/c7;->DK(Lp90/c7;)V

    invoke-virtual {v9}, Lcom/anthropic/claude/connector/auth/c;->X()Z

    move-result v0

    if-eqz v0, :cond_19

    move-object/from16 v0, v23

    iget-object v0, v0, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_19

    move-object/from16 v1, v25

    invoke-virtual {v1, v0}, Lf52/c2;->B(Ljava/lang/String;)V

    :cond_19
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    sget-object v1, Lp90/bm;->B:Lp98/f;

    sget-object v1, Lp96/q;->B:Lp91/d;

    iget-object v1, v1, Lp91/d;->CK:Lp91/d;

    invoke-virtual {v0, v1}, Lp58/b;->BV(Lp58/k;)Lp58/k;

    move-result-object v5

    new-instance v4, Lf52/v;

    move-object/from16 v0, v21

    move-object/from16 v1, v24

    invoke-direct {v4, v9, v1, v0}, Lf52/v;-><init>(Lcom/anthropic/claude/connector/auth/c;Lz9/x;Lf52/k;)V

    iput-object v7, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CJ:Lp90/z;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CK:Lp70/b7;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CL:Lp90/c7;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CM:Lf52/k;

    iput-object v3, v8, Lcom/anthropic/claude/connector/auth/b;->CN:Ljava/lang/Throwable;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->CP:Lcom/anthropic/claude/connector/auth/c;

    iput-object v7, v8, Lcom/anthropic/claude/connector/auth/b;->JX:Ljava/lang/Object;

    const/16 v0, 0x9

    iput-byte v0, v8, Lcom/anthropic/claude/connector/auth/b;->K0:B

    invoke-static {v5, v4, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v26

    if-ne v0, v1, :cond_1b

    :cond_1a
    :goto_f
    return-object v26

    :cond_1b
    :goto_10
    throw v3

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
