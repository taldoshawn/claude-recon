.class public final Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# static fields
.field public static final K3:J

.field public static final synthetic K4:I


# instance fields
.field public final CM:Lk88/kd;

.field public final CN:Lg12/j;

.field public final CP:Lk88/jh;

.field public final JX:Lk88/fv;

.field public final JZ:Lg29/d;

.field public final K0:Lk88/jn;

.field public final K1:Lk88/k1;

.field public final K2:Lp80/z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Lj15/k;->B:Lj15/j;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-wide v0, Lj15/j;->C:J

    sget-object v2, Lp80/m;->CM:Lp80/m;

    invoke-static {v0, v1, v2}, Lp80/j;->B6(JLp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->K3:J

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lk88/kd;Lg12/j;Lk88/jh;Lk88/fv;Lg29/d;Lk88/jn;Lk88/k1;Lp80/z;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->CM:Lk88/kd;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->CN:Lg12/j;

    .line 7
    .line 8
    iput-object p5, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->CP:Lk88/jh;

    .line 9
    .line 10
    iput-object p6, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->JX:Lk88/fv;

    .line 11
    .line 12
    iput-object p7, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->JZ:Lg29/d;

    .line 13
    .line 14
    iput-object p8, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->K0:Lk88/jn;

    .line 15
    .line 16
    iput-object p9, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->K1:Lk88/k1;

    .line 17
    .line 18
    iput-object p10, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->K2:Lp80/z;

    .line 19
    .line 20
    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lk88/kd;Lg12/j;Lk88/jh;Lk88/fv;Lg29/d;Lk88/jn;Lk88/k1;Lp80/z;ILp70/j;)V
    .locals 1

    .line 64
    and-int/lit16 v0, p11, 0x200

    if-eqz v0, :cond_0

    .line 65
    sget-object p10, Lp80/w;->B:Lp80/w;

    .line 66
    :cond_0
    invoke-direct/range {p0 .. p10}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lk88/kd;Lg12/j;Lk88/jh;Lk88/fv;Lg29/d;Lk88/jn;Lk88/k1;Lp80/z;)V

    return-void
.end method

.method public static L(Lg59/m;Lp69/g;Lk80/c;)Ljava/lang/Object;
    .locals 2

    iget-object v1, p2, Lk80/c;->CG:Ljava/lang/Object;

    iget-boolean v0, p2, Lk80/c;->CH:Z

    if-eqz v0, :cond_0

    iget-object p0, p2, Lk80/c;->CJ:Ljava/lang/Object;

    check-cast p0, Lg59/m;

    :try_start_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iput-object p0, p2, Lk80/c;->CJ:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p2, Lk80/c;->CH:Z

    invoke-interface {p1, p2}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v1, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :goto_1
    invoke-static {p0, v0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->T(Lg59/m;Ljava/lang/Exception;)V

    const/4 v0, 0x0

    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :catch_1
    move-exception v0

    throw v0
.end method

.method public static T(Lg59/m;Ljava/lang/Exception;)V
    .locals 5

    invoke-static {p1}, Lg59/q;->J(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "step"

    invoke-static {v0, p0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object p0

    const-string v0, "error"

    invoke-static {v0, p1}, Lg04/b;->BH(Ljava/lang/String;Ljava/lang/Throwable;)Lg59/b2;

    move-result-object p1

    filled-new-array {p0, p1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    const-string v2, "widget_refresh: failed"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-void

    :cond_0
    new-instance v4, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {p1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v0, "widget_refresh: "

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " failed: "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {v4, v0, v1, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 1

    new-instance v0, Lk88/fp;

    check-cast p1, Lb70/j;

    invoke-direct {v0, p0, p1}, Lk88/fp;-><init>(Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;Lb70/j;)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->M(Lk88/fp;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final M(Lk88/fp;)Ljava/lang/Object;
    .locals 39

    move-object/from16 v8, p1

    iget-object v11, v8, Lk88/fp;->K4:Ljava/lang/Object;

    iget-byte v3, v8, Lk88/fp;->K6:B

    move-object/from16 v10, p0

    iget-object v0, v10, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->JZ:Lg29/d;

    move-object/from16 v27, v0

    const-string v34, "sessions"

    const-string v35, "projects"

    const-string v36, "chats"

    const-string v37, "lists"

    iget-object v0, v10, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->CM:Lk88/kd;

    move-object/from16 v32, v0

    iget-object v0, v10, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->JX:Lk88/fv;

    move-object/from16 v26, v0

    iget-object v0, v10, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->CP:Lk88/jh;

    move-object/from16 v33, v0

    const-string v21, "work_id"

    const-string v20, "attempt"

    const-string v31, "trigger"

    sget-object v38, Lp59/b;->CF:Lp59/b;

    move-object/from16 v10, v31

    const/4 v13, 0x0

    packed-switch v3, :pswitch_data_0

    iget-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v7, Ljava/lang/Throwable;

    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_3f

    :pswitch_0
    iget v0, v8, Lk88/fp;->JX:I

    move/from16 v22, v0

    iget-object v0, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Exception;

    iget-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    :try_start_0
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_3a

    :catchall_0
    move-exception v7

    goto/16 :goto_3d

    :pswitch_1
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_3b

    :pswitch_2
    iget v0, v8, Lk88/fp;->JX:I

    iget-object v6, v8, Lk88/fp;->CP:Ljava/lang/Object;

    check-cast v6, Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CN:Ljava/lang/Object;

    check-cast v1, Lp80/t;

    iget-object v1, v8, Lk88/fp;->CM:Ljava/lang/Object;

    check-cast v1, Lp69/b;

    iget-object v1, v8, Lk88/fp;->CK:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v1, Lg16/b2;

    iget-object v5, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    move-object/from16 v23, v1

    iget-object v14, v8, Lk88/fp;->CF:Lp70/b2;

    move-object v2, v14

    move-object v3, v1

    move-object v4, v5

    move/from16 v22, v0

    :try_start_1
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_2e

    :catchall_1
    move-exception v7

    goto/16 :goto_3d

    :catch_0
    move-exception v7

    goto/16 :goto_39

    :catch_1
    move-exception v16

    goto/16 :goto_3c

    :pswitch_3
    iget v0, v8, Lk88/fp;->JZ:I

    move/from16 v17, v0

    iget-boolean v0, v8, Lk88/fp;->K3:Z

    move/from16 v27, v0

    iget-boolean v0, v8, Lk88/fp;->K2:Z

    move/from16 v28, v0

    iget-boolean v0, v8, Lk88/fp;->K1:Z

    move/from16 v26, v0

    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v0, v8, Lk88/fp;->JX:I

    move/from16 v22, v0

    iget-object v0, v8, Lk88/fp;->CN:Ljava/lang/Object;

    check-cast v0, Lp80/t;

    iget-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    iget-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v0, Lg16/b2;

    iget-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    :try_start_2
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto/16 :goto_2d

    :catchall_2
    move-exception v7

    goto/16 :goto_3d

    :catch_2
    move-exception v7

    :goto_0
    move/from16 v0, v22

    move-object v5, v4

    move-object v14, v2

    move-object/from16 v23, v3

    goto/16 :goto_39

    :catch_3
    move-exception v16

    :goto_1
    move/from16 v0, v22

    move-object v5, v4

    move-object v14, v2

    move-object/from16 v23, v3

    goto/16 :goto_3c

    :pswitch_4
    iget v0, v8, Lk88/fp;->JZ:I

    move/from16 v17, v0

    iget-boolean v0, v8, Lk88/fp;->K3:Z

    move/from16 v27, v0

    iget-boolean v0, v8, Lk88/fp;->K2:Z

    move/from16 v28, v0

    iget-boolean v0, v8, Lk88/fp;->K1:Z

    move/from16 v26, v0

    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v0, v8, Lk88/fp;->JX:I

    move/from16 v22, v0

    iget-object v0, v8, Lk88/fp;->CN:Ljava/lang/Object;

    check-cast v0, Lp80/t;

    iget-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    iget-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v7, Lg16/b2;

    iget-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    :try_start_3
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto/16 :goto_2b

    :catchall_3
    move-exception v7

    goto/16 :goto_3d

    :catch_4
    move-exception v7

    goto :goto_0

    :catch_5
    move-exception v16

    goto :goto_1

    :pswitch_5
    iget-object v3, v8, Lk88/fp;->CP:Ljava/lang/Object;

    iget-object v0, v8, Lk88/fp;->CN:Ljava/lang/Object;

    check-cast v0, Lp80/t;

    iget-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    :goto_2
    iget-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v0, Lg16/b2;

    :goto_3
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V

    return-object v3

    :pswitch_6
    iget-boolean v0, v8, Lk88/fp;->K3:Z

    move/from16 v27, v0

    iget-boolean v0, v8, Lk88/fp;->K2:Z

    move/from16 v28, v0

    iget-boolean v0, v8, Lk88/fp;->K1:Z

    move/from16 v26, v0

    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v0, v8, Lk88/fp;->JX:I

    move/from16 v22, v0

    iget-object v0, v8, Lk88/fp;->CN:Ljava/lang/Object;

    check-cast v0, Lp80/t;

    iget-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    check-cast v0, Lp69/b;

    iget-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v0, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v0, Lg16/b2;

    iget-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    :try_start_4
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_6
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto/16 :goto_21

    :catchall_4
    move-exception v7

    goto/16 :goto_3d

    :catch_6
    move-exception v7

    :goto_4
    move/from16 v0, v22

    move-object v5, v4

    move-object v14, v2

    move-object/from16 v23, v3

    goto/16 :goto_39

    :catch_7
    move-exception v16

    :goto_5
    move/from16 v0, v22

    move-object v5, v4

    move-object v14, v2

    move-object/from16 v23, v3

    goto/16 :goto_3c

    :pswitch_7
    iget-boolean v0, v8, Lk88/fp;->K3:Z

    move/from16 v27, v0

    iget-boolean v0, v8, Lk88/fp;->K2:Z

    move/from16 v28, v0

    iget-boolean v0, v8, Lk88/fp;->K1:Z

    move/from16 v26, v0

    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v0, v8, Lk88/fp;->JX:I

    move/from16 v22, v0

    iget-object v0, v8, Lk88/fp;->CN:Ljava/lang/Object;

    check-cast v0, Lp80/t;

    iget-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    move-object/from16 v29, v0

    check-cast v29, Lp69/b;

    iget-object v0, v8, Lk88/fp;->CL:Lk88/fn;

    move-object/from16 v25, v0

    iget-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Ljava/lang/String;

    iget-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v7, Lg16/b2;

    iget-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    :try_start_5
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_9
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_8
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    goto/16 :goto_20

    :catchall_5
    move-exception v7

    goto/16 :goto_3d

    :catch_8
    move-exception v7

    goto :goto_4

    :catch_9
    move-exception v16

    goto :goto_5

    :pswitch_8
    iget-boolean v0, v8, Lk88/fp;->K3:Z

    move/from16 v27, v0

    iget-boolean v0, v8, Lk88/fp;->K2:Z

    move/from16 v28, v0

    iget-boolean v0, v8, Lk88/fp;->K1:Z

    move/from16 v26, v0

    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v0, v8, Lk88/fp;->JX:I

    move/from16 v22, v0

    iget-object v0, v8, Lk88/fp;->CN:Ljava/lang/Object;

    move-object/from16 v30, v0

    check-cast v30, Lp80/t;

    iget-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    move-object/from16 v29, v0

    check-cast v29, Lp69/b;

    iget-object v0, v8, Lk88/fp;->CL:Lk88/fn;

    move-object/from16 v25, v0

    iget-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Ljava/lang/String;

    iget-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v7, Lg16/b2;

    iget-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    move/from16 v0, v22

    move-object v5, v4

    move-object v14, v2

    move-object/from16 v23, v3

    :try_start_6
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_b
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_a
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    goto/16 :goto_1b

    :catchall_6
    move-exception v7

    goto/16 :goto_3d

    :catch_a
    move-exception v7

    goto/16 :goto_39

    :catch_b
    move-exception v16

    goto/16 :goto_3c

    :pswitch_9
    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v12, v8, Lk88/fp;->JX:I

    iget-object v0, v8, Lk88/fp;->CN:Ljava/lang/Object;

    move-object/from16 v30, v0

    check-cast v30, Lp80/t;

    iget-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    move-object/from16 v29, v0

    check-cast v29, Lp69/b;

    iget-object v0, v8, Lk88/fp;->CL:Lk88/fn;

    move-object/from16 v25, v0

    iget-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Ljava/lang/String;

    iget-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v7, Lg16/b2;

    iget-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    move v0, v12

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move-object v5, v15

    move-object v14, v6

    move/from16 v22, v12

    move-object/from16 v23, v1

    :try_start_7
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_d
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_c
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    goto/16 :goto_1a

    :catchall_7
    move-exception v7

    goto/16 :goto_3d

    :catch_c
    move-exception v7

    goto/16 :goto_39

    :catch_d
    move-exception v16

    goto/16 :goto_3c

    :pswitch_a
    iget-object v3, v8, Lk88/fp;->CN:Ljava/lang/Object;

    check-cast v3, Lc08/z;

    iget-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    check-cast v0, Lk88/jl;

    goto/16 :goto_2

    :pswitch_b
    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v12, v8, Lk88/fp;->JX:I

    iget-object v0, v8, Lk88/fp;->CL:Lk88/fn;

    move-object/from16 v25, v0

    iget-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Ljava/lang/String;

    iget-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v7, Lg16/b2;

    iget-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    move v0, v12

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move-object v5, v15

    move-object v14, v6

    move/from16 v22, v12

    move-object/from16 v23, v1

    :try_start_8
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_f
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_e
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    goto/16 :goto_16

    :catchall_8
    move-exception v7

    goto/16 :goto_3d

    :catch_e
    move-exception v7

    goto/16 :goto_39

    :catch_f
    move-exception v16

    goto/16 :goto_3c

    :pswitch_c
    iget-object v3, v8, Lk88/fp;->CM:Ljava/lang/Object;

    check-cast v3, Lc08/z;

    goto/16 :goto_2

    :pswitch_d
    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v12, v8, Lk88/fp;->JX:I

    iget-object v0, v8, Lk88/fp;->CL:Lk88/fn;

    move-object/from16 v25, v0

    iget-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Ljava/lang/String;

    iget-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v7, Lg16/b2;

    iget-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    move v0, v12

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move-object v5, v15

    move-object v14, v6

    move/from16 v22, v12

    move-object/from16 v23, v1

    :try_start_9
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_f
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_e
    .catchall {:try_start_9 .. :try_end_9} :catchall_8

    goto/16 :goto_14

    :pswitch_e
    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v0, v8, Lk88/fp;->JX:I

    iget-object v1, v8, Lk88/fp;->CK:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v1, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v1, Lg16/b2;

    iget-object v5, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    move-object/from16 v23, v1

    iget-object v14, v8, Lk88/fp;->CF:Lp70/b2;

    move-object v2, v14

    move-object v3, v1

    move-object v4, v5

    move/from16 v22, v0

    :try_start_a
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_1
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_10
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    move v12, v0

    move-object v15, v5

    goto/16 :goto_12

    :catch_10
    move-exception v7

    goto/16 :goto_39

    :pswitch_f
    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v12, v8, Lk88/fp;->JX:I

    iget-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Ljava/lang/String;

    iget-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v7, Lg16/b2;

    iget-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    move v0, v12

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move-object v5, v15

    move-object v14, v6

    move/from16 v22, v12

    move-object/from16 v23, v1

    :try_start_b
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_f
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_e
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    goto/16 :goto_11

    :pswitch_10
    iget-object v3, v8, Lk88/fp;->CK:Ljava/lang/Object;

    :goto_6
    iget-object v0, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v0, Lk88/kb;

    goto/16 :goto_3

    :pswitch_11
    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v12, v8, Lk88/fp;->JX:I

    iget-object v0, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v0, Lk88/kb;

    iget-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    move v0, v12

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move-object v5, v15

    move-object v14, v6

    move/from16 v22, v12

    move-object/from16 v23, v1

    :try_start_c
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_12
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_11
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    goto/16 :goto_36

    :catch_11
    move-exception v7

    goto/16 :goto_39

    :catch_12
    move-exception v16

    goto/16 :goto_3c

    :pswitch_12
    iget-object v3, v8, Lk88/fp;->CK:Ljava/lang/Object;

    check-cast v3, Lc08/z;

    goto :goto_6

    :pswitch_13
    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v12, v8, Lk88/fp;->JX:I

    iget-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    move v0, v12

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move-object v5, v15

    move-object v14, v6

    move/from16 v22, v12

    move-object/from16 v23, v1

    :try_start_d
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_c
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    goto/16 :goto_10

    :pswitch_14
    iget-object v3, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    check-cast v3, Lc08/z;

    goto/16 :goto_3

    :pswitch_15
    iget-boolean v9, v8, Lk88/fp;->K0:Z

    iget v12, v8, Lk88/fp;->JX:I

    iget-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    move v0, v12

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move-object v5, v15

    move-object v14, v6

    move/from16 v22, v12

    move-object/from16 v23, v1

    :try_start_e
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e .. :try_end_e} :catch_12
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_11
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    goto/16 :goto_f

    :pswitch_16
    iget v12, v8, Lk88/fp;->JX:I

    iget-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    move v0, v12

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move-object v5, v15

    move-object v14, v6

    move/from16 v22, v12

    move-object/from16 v23, v1

    :try_start_f
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f .. :try_end_f} :catch_14
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_13
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    goto/16 :goto_a

    :catchall_9
    move-exception v7

    goto/16 :goto_3d

    :catch_13
    move-exception v7

    goto/16 :goto_39

    :catch_14
    move-exception v16

    goto/16 :goto_3c

    :pswitch_17
    iget v12, v8, Lk88/fp;->JX:I

    iget-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iget-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iget-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    move v0, v12

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move-object v5, v15

    move-object v14, v6

    move/from16 v22, v12

    move-object/from16 v23, v1

    :try_start_10
    invoke-static {v11}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_14
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_13
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    goto/16 :goto_7

    :pswitch_18
    invoke-static {v11}, Ld98/fq;->S(Ljava/lang/Object;)Lp70/b2;

    move-result-object v2

    new-instance v3, Lp70/b2;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const/4 v11, 0x1

    iput-boolean v11, v3, Lp70/b2;->CF:Z

    new-instance v4, Lp70/b2;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    move-object v5, v4

    move-object/from16 v23, v3

    const/4 v0, 0x0

    const/16 v22, 0x0

    :try_start_11
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->P()Z

    move-result v1
    :try_end_11
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11 .. :try_end_11} :catch_7e
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_7d
    .catchall {:try_start_11 .. :try_end_11} :catchall_40

    if-eqz v1, :cond_0

    move-object v14, v2

    :try_start_12
    invoke-virtual/range {p0 .. p0}, Lc08/b0;->C()I

    move-result v1
    :try_end_12
    .catch Ljava/util/concurrent/CancellationException; {:try_start_12 .. :try_end_12} :catch_18
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_17
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    if-lez v1, :cond_0

    :try_start_13
    sget-object v6, Lg59/b1;->B:Lg59/b1;

    const-string v7, "widget_refresh: tapped refresh brought back by WorkManager after a stop or death; spinner cleared, nothing fetched"

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->Q()Lg59/m;

    move-result-object v1

    invoke-static {v10, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v9

    invoke-virtual/range {p0 .. p0}, Lc08/b0;->C()I

    move-result v1

    invoke-static {v1}, Lm90/l2;->B(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v10, v20

    invoke-static {v10, v1}, Lg04/b;->BG(Ljava/lang/String;Ljava/lang/Number;)Lg59/b2;

    move-result-object v1

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->R()Lg59/m;

    move-result-object v11

    move-object/from16 v10, v21

    invoke-static {v10, v11}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v11

    filled-new-array {v9, v1, v11}, [Lg59/b2;

    move-result-object v1

    invoke-static {v6, v7, v1}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v7
    :try_end_13
    .catch Ljava/util/concurrent/CancellationException; {:try_start_13 .. :try_end_13} :catch_16
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_15
    .catchall {:try_start_13 .. :try_end_13} :catchall_a

    sget-object v9, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object/from16 v1, p0

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput v13, v8, Lk88/fp;->JX:I

    const/4 v1, 0x1

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v9, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v7

    :catchall_a
    move-exception v7

    goto/16 :goto_3d

    :catch_15
    move-exception v7

    goto/16 :goto_39

    :catch_16
    move-exception v16

    goto/16 :goto_3c

    :catchall_b
    move-exception v7

    goto/16 :goto_3d

    :catch_17
    move-exception v7

    goto/16 :goto_39

    :catch_18
    move-exception v16

    goto/16 :goto_3c

    :cond_0
    :try_start_14
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->P()Z

    move-result v7
    :try_end_14
    .catch Ljava/util/concurrent/CancellationException; {:try_start_14 .. :try_end_14} :catch_7c
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_7b
    .catchall {:try_start_14 .. :try_end_14} :catchall_3f

    move-object v1, v3

    move-object v6, v2

    move-object/from16 v9, v38

    move-object/from16 v19, p1

    const/4 v12, 0x0

    if-eqz v7, :cond_1

    :try_start_15
    iput-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iput v13, v8, Lk88/fp;->JX:I

    const/4 v7, 0x2

    iput-byte v7, v8, Lk88/fp;->K6:B
    :try_end_15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_15 .. :try_end_15} :catch_26
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_25
    .catchall {:try_start_15 .. :try_end_15} :catchall_12

    move-object/from16 v14, v33

    :try_start_16
    check-cast v14, Lk88/c3;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "widget_any_shows_list"
    :try_end_16
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16 .. :try_end_16} :catch_24
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_23
    .catchall {:try_start_16 .. :try_end_16} :catchall_11

    :try_start_17
    const-string v16, "Failed to read whether any widget shows the list"
    :try_end_17
    .catch Ljava/util/concurrent/CancellationException; {:try_start_17 .. :try_end_17} :catch_22
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_21
    .catchall {:try_start_17 .. :try_end_17} :catchall_10

    :try_start_18
    sget-object v17, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_18
    .catch Ljava/util/concurrent/CancellationException; {:try_start_18 .. :try_end_18} :catch_20
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_1f
    .catchall {:try_start_18 .. :try_end_18} :catchall_f

    :try_start_19
    new-instance v18, Lk88/bq;

    move-object/from16 v7, v18

    invoke-direct {v7, v14, v13, v13}, Lk88/bq;-><init>(Lk88/c3;Lp58/f;B)V
    :try_end_19
    .catch Ljava/util/concurrent/CancellationException; {:try_start_19 .. :try_end_19} :catch_1e
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_1d
    .catchall {:try_start_19 .. :try_end_19} :catchall_e

    :try_start_1a
    invoke-virtual/range {v14 .. v19}, Lk88/c3;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v11
    :try_end_1a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1a .. :try_end_1a} :catch_1c
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_1b
    .catchall {:try_start_1a .. :try_end_1a} :catchall_d

    move-object v15, v4

    if-eq v11, v9, :cond_1f

    :goto_7
    move-object v14, v6

    :try_start_1b
    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9
    :try_end_1b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1b .. :try_end_1b} :catch_1a
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_19
    .catchall {:try_start_1b .. :try_end_1b} :catchall_c

    goto :goto_b

    :catchall_c
    move-exception v7

    goto/16 :goto_3d

    :catch_19
    move-exception v7

    goto/16 :goto_39

    :catch_1a
    move-exception v16

    goto/16 :goto_3c

    :catchall_d
    move-exception v7

    goto/16 :goto_3d

    :catch_1b
    move-exception v7

    goto :goto_8

    :catch_1c
    move-exception v16

    goto :goto_9

    :catchall_e
    move-exception v7

    goto/16 :goto_3d

    :catch_1d
    move-exception v7

    goto :goto_8

    :catch_1e
    move-exception v16

    goto :goto_9

    :catchall_f
    move-exception v7

    goto/16 :goto_3d

    :catch_1f
    move-exception v7

    goto :goto_8

    :catch_20
    move-exception v16

    goto :goto_9

    :catchall_10
    move-exception v7

    goto/16 :goto_3d

    :catch_21
    move-exception v7

    goto :goto_8

    :catch_22
    move-exception v16

    goto :goto_9

    :catchall_11
    move-exception v7

    goto/16 :goto_3d

    :catch_23
    move-exception v7

    :goto_8
    move-object v14, v2

    goto/16 :goto_39

    :catch_24
    move-exception v16

    :goto_9
    move-object v14, v2

    goto/16 :goto_3c

    :catchall_12
    move-exception v7

    goto/16 :goto_3d

    :catch_25
    move-exception v7

    goto :goto_8

    :catch_26
    move-exception v16

    goto :goto_9

    :cond_1
    :try_start_1c
    iput-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v4, v8, Lk88/fp;->CH:Lp70/b2;
    :try_end_1c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1c .. :try_end_1c} :catch_78
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_77
    .catchall {:try_start_1c .. :try_end_1c} :catchall_3d

    :try_start_1d
    iput v13, v8, Lk88/fp;->JX:I
    :try_end_1d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1d .. :try_end_1d} :catch_7a
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_79
    .catchall {:try_start_1d .. :try_end_1d} :catchall_3e

    const/4 v7, 0x3

    :try_start_1e
    iput-byte v7, v8, Lk88/fp;->K6:B
    :try_end_1e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1e .. :try_end_1e} :catch_78
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_1e} :catch_77
    .catchall {:try_start_1e .. :try_end_1e} :catchall_3d

    move-object/from16 v14, v33

    :try_start_1f
    check-cast v14, Lk88/c3;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v15, "widget_any_draws_list"

    const-string v16, "Failed to read whether any widget has room for the list"

    sget-object v17, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v18, Lk88/m;

    move-object/from16 v7, v18

    invoke-direct {v7, v14, v13, v11}, Lk88/m;-><init>(Lk88/c3;Lp58/f;B)V

    invoke-virtual/range {v14 .. v19}, Lk88/c3;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v11
    :try_end_1f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1f .. :try_end_1f} :catch_76
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_75
    .catchall {:try_start_1f .. :try_end_1f} :catchall_3c

    move-object v15, v4

    if-eq v11, v9, :cond_1f

    :goto_a
    move-object v14, v6

    :try_start_20
    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9
    :try_end_20
    .catch Ljava/util/concurrent/CancellationException; {:try_start_20 .. :try_end_20} :catch_74
    .catch Ljava/lang/Exception; {:try_start_20 .. :try_end_20} :catch_73
    .catchall {:try_start_20 .. :try_end_20} :catchall_3b

    :goto_b
    if-nez v9, :cond_4

    :try_start_21
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->P()Z

    move-result v0
    :try_end_21
    .catch Ljava/util/concurrent/CancellationException; {:try_start_21 .. :try_end_21} :catch_2a
    .catch Ljava/lang/Exception; {:try_start_21 .. :try_end_21} :catch_29
    .catchall {:try_start_21 .. :try_end_21} :catchall_14

    if-eqz v0, :cond_2

    :try_start_22
    sget-object v5, Lg59/b1;->B:Lg59/b1;

    const-string v7, "widget_refresh: no widget shows the list"

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->Q()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    invoke-static {v5, v7, v0}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V
    :try_end_22
    .catch Ljava/util/concurrent/CancellationException; {:try_start_22 .. :try_end_22} :catch_28
    .catch Ljava/lang/Exception; {:try_start_22 .. :try_end_22} :catch_27
    .catchall {:try_start_22 .. :try_end_22} :catchall_13

    goto :goto_e

    :catchall_13
    move-exception v7

    goto/16 :goto_3d

    :catch_27
    move-exception v7

    :goto_c
    move-object v4, v15

    goto/16 :goto_0

    :catch_28
    move-exception v16

    :goto_d
    move-object v4, v15

    goto/16 :goto_1

    :cond_2
    :try_start_23
    sget-object v5, Lg59/b1;->B:Lg59/b1;

    const-string v7, "widget_refresh: no widget has room for the list"

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->Q()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    invoke-static {v5, v7, v0}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V

    :goto_e
    check-cast v26, Lk88/fm;

    move-object/from16 v0, v26

    invoke-virtual {v0, v13}, Lk88/fm;->B(Z)V

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->P()Z

    move-result v0
    :try_end_23
    .catch Ljava/util/concurrent/CancellationException; {:try_start_23 .. :try_end_23} :catch_2a
    .catch Ljava/lang/Exception; {:try_start_23 .. :try_end_23} :catch_29
    .catchall {:try_start_23 .. :try_end_23} :catchall_14

    if-nez v0, :cond_3

    const/4 v0, 0x1

    :try_start_24
    iput-boolean v0, v15, Lp70/b2;->CF:Z

    sget-object v7, Lp90/cr;->CG:Lp90/cr;

    new-instance v5, Lk88/fq;

    move-object/from16 v0, p0

    invoke-direct {v5, v0, v13}, Lk88/fq;-><init>(Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;B)V

    iput-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/4 v0, 0x4

    iput-byte v0, v8, Lk88/fp;->K6:B

    invoke-static {v7, v5, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_24
    .catch Ljava/util/concurrent/CancellationException; {:try_start_24 .. :try_end_24} :catch_28
    .catch Ljava/lang/Exception; {:try_start_24 .. :try_end_24} :catch_27
    .catchall {:try_start_24 .. :try_end_24} :catchall_13

    move-object/from16 v2, v38

    if-eq v0, v2, :cond_1f

    :cond_3
    :goto_f
    move-object v2, v6

    :try_start_25
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v7
    :try_end_25
    .catch Ljava/util/concurrent/CancellationException; {:try_start_25 .. :try_end_25} :catch_2a
    .catch Ljava/lang/Exception; {:try_start_25 .. :try_end_25} :catch_29
    .catchall {:try_start_25 .. :try_end_25} :catchall_14

    sget-object v11, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object/from16 v1, p0

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/4 v1, 0x5

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v11, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v7

    :catchall_14
    move-exception v7

    goto/16 :goto_3d

    :catch_29
    move-exception v7

    goto :goto_c

    :catch_2a
    move-exception v16

    goto :goto_d

    :cond_4
    :try_start_26
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->P()Z

    move-result v0
    :try_end_26
    .catch Ljava/util/concurrent/CancellationException; {:try_start_26 .. :try_end_26} :catch_72
    .catch Ljava/lang/Exception; {:try_start_26 .. :try_end_26} :catch_71
    .catchall {:try_start_26 .. :try_end_26} :catchall_3a

    if-nez v0, :cond_5

    :try_start_27
    invoke-virtual/range {v27 .. v27}, Lg29/d;->C()Lg29/b;

    move-result-object v0

    iget-boolean v0, v0, Lg29/b;->B:Z

    if-eqz v0, :cond_5

    sget-object v5, Lg59/b1;->B:Lg59/b1;

    const-string v7, "widget_refresh: held, app in foreground"

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->Q()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v11

    invoke-virtual/range {p0 .. p0}, Lc08/b0;->C()I

    move-result v0

    invoke-static {v0}, Lm90/l2;->B(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v10, v20

    invoke-static {v10, v0}, Lg04/b;->BG(Ljava/lang/String;Ljava/lang/Number;)Lg59/b2;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->R()Lg59/m;

    move-result-object v14

    move-object/from16 v10, v21

    invoke-static {v10, v14}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v14

    filled-new-array {v11, v0, v14}, [Lg59/b2;

    move-result-object v0

    invoke-static {v5, v7, v0}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V

    invoke-static {}, Lc08/z;->B()Lc08/w;

    move-result-object v7
    :try_end_27
    .catch Ljava/util/concurrent/CancellationException; {:try_start_27 .. :try_end_27} :catch_2c
    .catch Ljava/lang/Exception; {:try_start_27 .. :try_end_27} :catch_2b
    .catchall {:try_start_27 .. :try_end_27} :catchall_15

    sget-object v11, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object/from16 v1, p0

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/4 v1, 0x6

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v11, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v7

    :catchall_15
    move-exception v7

    goto/16 :goto_3d

    :catch_2b
    move-exception v7

    goto/16 :goto_c

    :catch_2c
    move-exception v16

    goto/16 :goto_d

    :cond_5
    :try_start_28
    iput-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/4 v0, 0x7

    iput-byte v0, v8, Lk88/fp;->K6:B
    :try_end_28
    .catch Ljava/util/concurrent/CancellationException; {:try_start_28 .. :try_end_28} :catch_6c
    .catch Ljava/lang/Exception; {:try_start_28 .. :try_end_28} :catch_6b
    .catchall {:try_start_28 .. :try_end_28} :catchall_37

    :try_start_29
    invoke-virtual/range {v32 .. v32}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lk88/db;

    move-object/from16 v5, v32

    const/4 v7, 0x5

    invoke-direct {v0, v5, v13, v8, v7}, Lk88/db;-><init>(Ljava/lang/Object;ZLp58/f;B)V

    invoke-virtual {v5, v13, v0}, Lk88/kd;->C(ZLk88/db;)Ljava/lang/Object;

    move-result-object v11
    :try_end_29
    .catch Ljava/util/concurrent/CancellationException; {:try_start_29 .. :try_end_29} :catch_70
    .catch Ljava/lang/Exception; {:try_start_29 .. :try_end_29} :catch_6f
    .catchall {:try_start_29 .. :try_end_29} :catchall_39

    move-object/from16 v0, v38

    if-eq v11, v0, :cond_1f

    :goto_10
    :try_start_2a
    check-cast v11, Lk88/kb;

    instance-of v0, v11, Lk88/k5;

    move-object/from16 v10, p0

    if-eqz v0, :cond_18

    check-cast v11, Lk88/k5;

    iget-object v7, v11, Lk88/k5;->B:Lg16/b2;

    iget-object v5, v11, Lk88/k5;->C:Ljava/lang/String;

    move-object/from16 v24, v5

    iput-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v5, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v0, 0xd

    iput-byte v0, v8, Lk88/fp;->K6:B

    invoke-virtual {v10, v7, v8}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->S(Lg16/b2;Lp58/f;)Ljava/lang/Object;

    move-result-object v11
    :try_end_2a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2a .. :try_end_2a} :catch_6c
    .catch Ljava/lang/Exception; {:try_start_2a .. :try_end_2a} :catch_6b
    .catchall {:try_start_2a .. :try_end_2a} :catchall_37

    move-object/from16 v0, v38

    if-eq v11, v0, :cond_1f

    :goto_11
    move-object/from16 v25, v11

    :try_start_2b
    check-cast v25, Lk88/fn;
    :try_end_2b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2b .. :try_end_2b} :catch_30
    .catch Ljava/lang/Exception; {:try_start_2b .. :try_end_2b} :catch_6a
    .catchall {:try_start_2b .. :try_end_2b} :catchall_35

    move-object/from16 v14, v38

    if-nez v25, :cond_6

    :try_start_2c
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v5, "widget_refresh: chat not enabled for the org"

    new-array v11, v13, [Lg59/b2;

    invoke-static {v0, v5, v11}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V

    iput-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v0, 0xe

    iput-byte v0, v8, Lk88/fp;->K6:B

    new-instance v0, Lk88/fs;

    move-object/from16 v10, p0

    const/4 v5, 0x1

    invoke-direct {v0, v10, v8, v5}, Lk88/fs;-><init>(Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;Lp58/f;B)V

    invoke-virtual {v10, v7, v0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->W(Lg16/b2;Lk88/fs;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2c .. :try_end_2c} :catch_30
    .catch Ljava/lang/Exception; {:try_start_2c .. :try_end_2c} :catch_2f
    .catchall {:try_start_2c .. :try_end_2c} :catchall_17

    if-eq v0, v14, :cond_1f

    :goto_12
    :try_start_2d
    check-cast v26, Lk88/fm;

    move-object/from16 v0, v26

    invoke-virtual {v0, v13}, Lk88/fm;->B(Z)V

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v7
    :try_end_2d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2d .. :try_end_2d} :catch_2e
    .catch Ljava/lang/Exception; {:try_start_2d .. :try_end_2d} :catch_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_16

    sget-object v11, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object/from16 v1, p0

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v7, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v1, 0xf

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v11, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v7

    :catchall_16
    move-exception v7

    goto/16 :goto_3d

    :catch_2d
    move-exception v7

    goto/16 :goto_c

    :catch_2e
    move-exception v16

    goto/16 :goto_d

    :goto_13
    move v0, v12

    move-object v5, v15

    move-object v14, v6

    goto/16 :goto_39

    :catchall_17
    move-exception v7

    goto/16 :goto_3d

    :catch_2f
    move-exception v7

    goto :goto_13

    :catch_30
    move-exception v16

    move v0, v12

    move-object v5, v15

    move-object v14, v6

    goto/16 :goto_3c

    :cond_6
    :try_start_2e
    invoke-virtual/range {p0 .. p0}, Lc08/b0;->D()Ljava/util/HashSet;

    move-result-object v0

    const-string v5, "widget_chat_list_refresh_seed"

    invoke-virtual {v0, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0
    :try_end_2e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2e .. :try_end_2e} :catch_35
    .catch Ljava/lang/Exception; {:try_start_2e .. :try_end_2e} :catch_2f
    .catchall {:try_start_2e .. :try_end_2e} :catchall_36

    if-eqz v0, :cond_9

    move-object/from16 v10, v25

    :try_start_2f
    iget-object v5, v10, Lk88/fn;->D:Lj82/fw;
    :try_end_2f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2f .. :try_end_2f} :catch_35
    .catch Ljava/lang/Exception; {:try_start_2f .. :try_end_2f} :catch_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_1a

    if-eqz v5, :cond_7

    :try_start_30
    iput-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    move-object/from16 v0, v24

    iput-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v10, v8, Lk88/fp;->CL:Lk88/fn;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v0, 0x10

    iput-byte v0, v8, Lk88/fp;->K6:B

    invoke-virtual {v5, v8}, Lj82/fw;->D(Lp58/f;)Ljava/lang/Object;

    move-result-object v11
    :try_end_30
    .catch Ljava/util/concurrent/CancellationException; {:try_start_30 .. :try_end_30} :catch_30
    .catch Ljava/lang/Exception; {:try_start_30 .. :try_end_30} :catch_2f
    .catchall {:try_start_30 .. :try_end_30} :catchall_17

    if-eq v11, v14, :cond_1f

    :goto_14
    move v0, v12

    move-object v5, v15

    move-object v14, v6

    :try_start_31
    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_31
    .catch Ljava/util/concurrent/CancellationException; {:try_start_31 .. :try_end_31} :catch_32
    .catch Ljava/lang/Exception; {:try_start_31 .. :try_end_31} :catch_31
    .catchall {:try_start_31 .. :try_end_31} :catchall_18

    const/4 v2, 0x1

    if-eqz v0, :cond_8

    :cond_7
    const/4 v2, 0x0

    goto :goto_15

    :catchall_18
    move-exception v7

    goto/16 :goto_3d

    :catch_31
    move-exception v7

    goto/16 :goto_39

    :catch_32
    move-exception v16

    goto/16 :goto_3c

    :cond_8
    :goto_15
    if-eqz v2, :cond_9

    :try_start_32
    sget-object v3, Lg59/b1;->B:Lg59/b1;

    const-string v4, "widget_refresh: seed skipped, the sessions cache granted no claim"

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->Q()Lg59/m;

    move-result-object v0

    move-object/from16 v2, v31

    invoke-static {v2, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v5

    invoke-virtual/range {p0 .. p0}, Lc08/b0;->C()I

    move-result v0

    invoke-static {v0}, Lm90/l2;->B(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v2, v20

    invoke-static {v2, v0}, Lg04/b;->BG(Ljava/lang/String;Ljava/lang/Number;)Lg59/b2;

    move-result-object v0

    filled-new-array {v5, v0}, [Lg59/b2;

    move-result-object v0

    invoke-static {v3, v4, v0}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v7
    :try_end_32
    .catch Ljava/util/concurrent/CancellationException; {:try_start_32 .. :try_end_32} :catch_34
    .catch Ljava/lang/Exception; {:try_start_32 .. :try_end_32} :catch_33
    .catchall {:try_start_32 .. :try_end_32} :catchall_19

    sget-object v11, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object v2, v6

    move-object v3, v1

    move-object/from16 v1, p0

    move-object v4, v15

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v7, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v1, 0x11

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v11, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v7

    :catchall_19
    move-exception v7

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    goto/16 :goto_3d

    :catch_33
    move-exception v7

    goto/16 :goto_13

    :catch_34
    move-exception v16

    move v0, v12

    move-object v5, v15

    move-object v14, v6

    goto/16 :goto_3c

    :catchall_1a
    move-exception v7

    goto/16 :goto_3d

    :catch_35
    move-exception v16

    move v0, v12

    move-object v5, v15

    move-object v14, v6

    goto/16 :goto_3c

    :cond_9
    move-object v2, v6

    move-object v14, v6

    :try_start_33
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->P()Z

    move-result v0
    :try_end_33
    .catch Ljava/util/concurrent/CancellationException; {:try_start_33 .. :try_end_33} :catch_30
    .catch Ljava/lang/Exception; {:try_start_33 .. :try_end_33} :catch_6a
    .catchall {:try_start_33 .. :try_end_33} :catchall_35

    if-nez v0, :cond_c

    move-object/from16 v0, p0

    move-object v5, v15

    :try_start_34
    iget-object v11, v0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->K0:Lk88/jn;

    iput-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    move-object/from16 v10, v24

    iput-object v10, v8, Lk88/fp;->CK:Ljava/lang/Object;

    move-object/from16 v0, v25

    iput-object v0, v8, Lk88/fp;->CL:Lk88/fn;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z
    :try_end_34
    .catch Ljava/util/concurrent/CancellationException; {:try_start_34 .. :try_end_34} :catch_40
    .catch Ljava/lang/Exception; {:try_start_34 .. :try_end_34} :catch_3f
    .catchall {:try_start_34 .. :try_end_34} :catchall_1f

    const/16 v0, 0x12

    :try_start_35
    iput-byte v0, v8, Lk88/fp;->K6:B

    invoke-virtual {v11, v10, v8}, Lk88/jn;->B(Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v11
    :try_end_35
    .catch Ljava/util/concurrent/CancellationException; {:try_start_35 .. :try_end_35} :catch_3e
    .catch Ljava/lang/Exception; {:try_start_35 .. :try_end_35} :catch_3d
    .catchall {:try_start_35 .. :try_end_35} :catchall_1e

    move-object/from16 v0, v38

    if-eq v11, v0, :cond_1f

    :goto_16
    :try_start_36
    check-cast v11, Lk88/jl;

    instance-of v0, v11, Lk88/jk;
    :try_end_36
    .catch Ljava/util/concurrent/CancellationException; {:try_start_36 .. :try_end_36} :catch_3c
    .catch Ljava/lang/Exception; {:try_start_36 .. :try_end_36} :catch_3b
    .catchall {:try_start_36 .. :try_end_36} :catchall_1d

    if-eqz v0, :cond_a

    :try_start_37
    sget-object v19, Lg59/b1;->B:Lg59/b1;

    const-string v7, "widget_refresh: skipped, backing off after a background fetch that was cut short or is still running"

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->Q()Lg59/m;

    move-result-object v0

    move-object/from16 v4, v31

    invoke-static {v4, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v14

    invoke-virtual/range {p0 .. p0}, Lc08/b0;->C()I

    move-result v0

    invoke-static {v0}, Lm90/l2;->B(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v4, v20

    invoke-static {v4, v0}, Lg04/b;->BG(Ljava/lang/String;Ljava/lang/Number;)Lg59/b2;

    move-result-object v17

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->R()Lg59/m;

    move-result-object v0

    move-object/from16 v4, v21

    invoke-static {v4, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v16

    const-string v18, "unfinished_runs"

    move-object v0, v11

    check-cast v0, Lk88/jk;

    iget v0, v0, Lk88/jk;->C:I

    invoke-static {v0}, Lm90/l2;->B(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v4, v18

    invoke-static {v4, v0}, Lg04/b;->BG(Ljava/lang/String;Ljava/lang/Number;)Lg59/b2;

    move-result-object v0

    const-string v18, "backoff_seconds_left"

    check-cast v11, Lk88/jk;
    :try_end_37
    .catch Ljava/util/concurrent/CancellationException; {:try_start_37 .. :try_end_37} :catch_39
    .catch Ljava/lang/Exception; {:try_start_37 .. :try_end_37} :catch_38
    .catchall {:try_start_37 .. :try_end_37} :catchall_1c

    :try_start_38
    iget-wide v4, v11, Lk88/jk;->B:J

    invoke-static {v4, v5}, Lp80/j;->R(J)J

    move-result-wide v4

    invoke-static {v4, v5}, Lm90/l2;->C(J)Ljava/lang/Long;

    move-result-object v4

    move-object/from16 v5, v18

    invoke-static {v5, v4}, Lg04/b;->BG(Ljava/lang/String;Ljava/lang/Number;)Lg59/b2;

    move-result-object v4

    move-object/from16 v5, v16

    move-object/from16 v10, v17

    filled-new-array {v14, v10, v5, v0, v4}, [Lg59/b2;

    move-result-object v0

    move-object/from16 v4, v19

    invoke-static {v4, v7, v0}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v7
    :try_end_38
    .catch Ljava/util/concurrent/CancellationException; {:try_start_38 .. :try_end_38} :catch_37
    .catch Ljava/lang/Exception; {:try_start_38 .. :try_end_38} :catch_36
    .catchall {:try_start_38 .. :try_end_38} :catchall_1b

    sget-object v11, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object/from16 v1, p0

    move-object v4, v15

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v13, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v7, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v1, 0x13

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v11, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v7

    :catchall_1b
    move-exception v7

    :goto_17
    move-object v4, v15

    goto/16 :goto_3d

    :catch_36
    move-exception v7

    goto/16 :goto_c

    :catch_37
    move-exception v16

    goto/16 :goto_d

    :catchall_1c
    move-exception v7

    goto :goto_17

    :catch_38
    move-exception v7

    goto/16 :goto_c

    :catch_39
    move-exception v16

    goto/16 :goto_d

    :cond_a
    :try_start_39
    sget-object v0, Lk88/jj;->CH:Lk88/jj;

    invoke-static {v11, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    const/4 v12, 0x1

    goto :goto_19

    :cond_b
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_39
    .catch Ljava/util/concurrent/CancellationException; {:try_start_39 .. :try_end_39} :catch_2e
    .catch Ljava/lang/Exception; {:try_start_39 .. :try_end_39} :catch_3a
    .catchall {:try_start_39 .. :try_end_39} :catchall_16

    :catch_3a
    move-exception v7

    :goto_18
    move v0, v12

    goto/16 :goto_39

    :catchall_1d
    move-exception v7

    goto/16 :goto_3d

    :catch_3b
    move-exception v7

    goto :goto_18

    :catch_3c
    move-exception v16

    goto/16 :goto_d

    :catchall_1e
    move-exception v7

    goto/16 :goto_3d

    :catch_3d
    move-exception v7

    goto :goto_18

    :catch_3e
    move-exception v16

    move v0, v12

    goto/16 :goto_3c

    :catchall_1f
    move-exception v7

    goto/16 :goto_3d

    :catch_3f
    move-exception v7

    goto/16 :goto_13

    :catch_40
    move-exception v16

    move v0, v12

    goto/16 :goto_3c

    :cond_c
    :goto_19
    :try_start_3a
    new-instance v29, Lk87/cg;

    move-object/from16 v2, v29

    move-object/from16 v3, v24

    move-object/from16 v10, p0

    const/4 v0, 0x7

    invoke-direct {v2, v10, v3, v0}, Lk87/cg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v18, Lg59/b1;->B:Lg59/b1;

    const-string v19, "widget_refresh: started"
    :try_end_3a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3a .. :try_end_3a} :catch_69
    .catch Ljava/lang/Exception; {:try_start_3a .. :try_end_3a} :catch_68
    .catchall {:try_start_3a .. :try_end_3a} :catchall_34

    :try_start_3b
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->Q()Lg59/m;

    move-result-object v0

    move-object/from16 v2, v31

    invoke-static {v2, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v11

    invoke-virtual/range {p0 .. p0}, Lc08/b0;->C()I

    move-result v0

    invoke-static {v0}, Lm90/l2;->B(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v2, v20

    invoke-static {v2, v0}, Lg04/b;->BG(Ljava/lang/String;Ljava/lang/Number;)Lg59/b2;

    move-result-object v4

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->R()Lg59/m;

    move-result-object v0

    move-object/from16 v2, v21

    invoke-static {v2, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v16

    const-string v17, "app_foreground"
    :try_end_3b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3b .. :try_end_3b} :catch_67
    .catch Ljava/lang/Exception; {:try_start_3b .. :try_end_3b} :catch_66
    .catchall {:try_start_3b .. :try_end_3b} :catchall_33

    move-object v5, v15

    :try_start_3c
    invoke-virtual/range {v27 .. v27}, Lg29/d;->C()Lg29/b;

    move-result-object v0

    iget-boolean v0, v0, Lg29/b;->B:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    move-object/from16 v2, v17

    invoke-static {v2, v0}, Lg04/b;->BD(Ljava/lang/String;Ljava/lang/Boolean;)Lg59/b2;

    move-result-object v17

    invoke-virtual/range {v25 .. v25}, Lk88/fn;->B()Lg59/m;

    move-result-object v0

    move-object/from16 v2, v37

    invoke-static {v2, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v3

    move-object/from16 v0, v16

    move-object/from16 v2, v17

    filled-new-array {v11, v4, v0, v2, v3}, [Lg59/b2;

    move-result-object v0

    move-object/from16 v2, v18

    move-object/from16 v3, v19

    invoke-static {v2, v3, v0}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V

    iget-object v0, v10, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->K2:Lp80/z;

    invoke-interface {v0}, Lp80/z;->B()Lp80/t;

    move-result-object v30

    iget-object v0, v10, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->CN:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v3

    new-instance v16, Ld55/dr;
    :try_end_3c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3c .. :try_end_3c} :catch_65
    .catch Ljava/lang/Exception; {:try_start_3c .. :try_end_3c} :catch_64
    .catchall {:try_start_3c .. :try_end_3c} :catchall_32

    move-object/from16 v17, p0

    move-object/from16 v18, v25

    move-object/from16 v19, v29

    const/16 v20, 0x0

    const/16 v21, 0x5

    :try_start_3d
    invoke-direct/range {v16 .. v21}, Ld55/dr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    iput-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    move-object/from16 v0, v24

    iput-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    move-object/from16 v0, v25

    iput-object v0, v8, Lk88/fp;->CL:Lk88/fn;

    move-object/from16 v0, v29

    iput-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    move-object/from16 v0, v30

    iput-object v0, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v0, 0x14

    iput-byte v0, v8, Lk88/fp;->K6:B

    move-object/from16 v0, v16

    invoke-static {v3, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v11
    :try_end_3d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3d .. :try_end_3d} :catch_63
    .catch Ljava/lang/Exception; {:try_start_3d .. :try_end_3d} :catch_62
    .catchall {:try_start_3d .. :try_end_3d} :catchall_31

    move-object/from16 v0, v38

    if-eq v11, v0, :cond_1f

    :goto_1a
    :try_start_3e
    check-cast v11, Lp51/q;

    iget-object v0, v11, Lp51/q;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    iget-object v0, v11, Lp51/q;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v28

    iget-object v0, v11, Lp51/q;->CH:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v27
    :try_end_3e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3e .. :try_end_3e} :catch_61
    .catch Ljava/lang/Exception; {:try_start_3e .. :try_end_3e} :catch_60
    .catchall {:try_start_3e .. :try_end_3e} :catchall_30

    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    if-eqz v12, :cond_d

    :try_start_3f
    sget-object v11, Lp90/cr;->CG:Lp90/cr;

    new-instance v5, Lh34/gd;

    move-object/from16 v10, p0

    const/16 v0, 0x1d

    invoke-direct {v5, v10, v13, v0}, Lh34/gd;-><init>(Ljava/lang/Object;Lp58/f;B)V

    iput-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    move-object/from16 v0, v24

    iput-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    move-object/from16 v0, v25

    iput-object v0, v8, Lk88/fp;->CL:Lk88/fn;

    move-object/from16 v0, v29

    iput-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    move-object/from16 v0, v30

    iput-object v0, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    move/from16 v0, v26

    iput-boolean v0, v8, Lk88/fp;->K1:Z

    move/from16 v0, v28

    iput-boolean v0, v8, Lk88/fp;->K2:Z

    move/from16 v0, v27

    iput-boolean v0, v8, Lk88/fp;->K3:Z

    const/16 v0, 0x15

    iput-byte v0, v8, Lk88/fp;->K6:B

    invoke-static {v11, v5, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3f .. :try_end_3f} :catch_42
    .catch Ljava/lang/Exception; {:try_start_3f .. :try_end_3f} :catch_41
    .catchall {:try_start_3f .. :try_end_3f} :catchall_20

    move-object/from16 v5, v38

    if-eq v0, v5, :cond_1f

    :goto_1b
    const/4 v12, 0x0

    goto :goto_1f

    :catchall_20
    move-exception v7

    :goto_1c
    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move/from16 v22, v12

    goto/16 :goto_3d

    :catch_41
    move-exception v7

    :goto_1d
    move v0, v12

    move-object v5, v15

    move-object v14, v6

    move-object/from16 v23, v1

    goto/16 :goto_39

    :catch_42
    move-exception v16

    :goto_1e
    move v0, v12

    move-object v5, v15

    move-object v14, v6

    move-object/from16 v23, v1

    goto/16 :goto_3c

    :cond_d
    :goto_1f
    move/from16 v22, v12

    :try_start_40
    sget-object v5, Lg59/b1;->B:Lg59/b1;
    :try_end_40
    .catch Ljava/util/concurrent/CancellationException; {:try_start_40 .. :try_end_40} :catch_5f
    .catch Ljava/lang/Exception; {:try_start_40 .. :try_end_40} :catch_5e
    .catchall {:try_start_40 .. :try_end_40} :catchall_2f

    :try_start_41
    const-string v6, "widget_refresh: fetched"
    :try_end_41
    .catch Ljava/util/concurrent/CancellationException; {:try_start_41 .. :try_end_41} :catch_5d
    .catch Ljava/lang/Exception; {:try_start_41 .. :try_end_41} :catch_5c
    .catchall {:try_start_41 .. :try_end_41} :catchall_2e

    :try_start_42
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->Q()Lg59/m;

    move-result-object v0

    move-object/from16 v1, v31

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v16

    invoke-virtual/range {v25 .. v25}, Lk88/fn;->B()Lg59/m;

    move-result-object v0

    move-object/from16 v1, v37

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v17

    invoke-static/range {v26 .. v26}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    move-object/from16 v1, v36

    invoke-static {v1, v0}, Lg04/b;->BD(Ljava/lang/String;Ljava/lang/Boolean;)Lg59/b2;

    move-result-object v18

    invoke-static/range {v27 .. v27}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    move-object/from16 v1, v35

    invoke-static {v1, v0}, Lg04/b;->BD(Ljava/lang/String;Ljava/lang/Boolean;)Lg59/b2;

    move-result-object v19

    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    move-object/from16 v1, v34

    invoke-static {v1, v0}, Lg04/b;->BD(Ljava/lang/String;Ljava/lang/Boolean;)Lg59/b2;

    move-result-object v20

    const-string v11, "elapsed_ms"

    invoke-interface/range {v30 .. v30}, Lp80/t;->B()J

    move-result-wide v0

    invoke-static {v0, v1}, Lp80/j;->P(J)J

    move-result-wide v0

    invoke-static {v0, v1}, Lm90/l2;->C(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v11, v0}, Lg04/b;->BG(Ljava/lang/String;Ljava/lang/Number;)Lg59/b2;

    move-result-object v21

    filled-new-array/range {v16 .. v21}, [Lg59/b2;

    move-result-object v0

    invoke-static {v5, v6, v0}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V
    :try_end_42
    .catch Ljava/util/concurrent/CancellationException; {:try_start_42 .. :try_end_42} :catch_5b
    .catch Ljava/lang/Exception; {:try_start_42 .. :try_end_42} :catch_5a
    .catchall {:try_start_42 .. :try_end_42} :catchall_2d

    if-nez v26, :cond_e

    :try_start_43
    iput-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    move-object/from16 v0, v24

    iput-object v0, v8, Lk88/fp;->CK:Ljava/lang/Object;

    move-object/from16 v0, v25

    iput-object v0, v8, Lk88/fp;->CL:Lk88/fn;

    move-object/from16 v0, v29

    iput-object v0, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    move/from16 v0, v26

    iput-boolean v0, v8, Lk88/fp;->K1:Z

    move/from16 v0, v28

    iput-boolean v0, v8, Lk88/fp;->K2:Z

    move/from16 v0, v27

    iput-boolean v0, v8, Lk88/fp;->K3:Z

    const/16 v0, 0x16

    iput-byte v0, v8, Lk88/fp;->K6:B

    invoke-virtual/range {v32 .. v32}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lk88/db;

    move-object/from16 v5, v32

    const/4 v1, 0x5

    invoke-direct {v0, v5, v13, v8, v1}, Lk88/db;-><init>(Ljava/lang/Object;ZLp58/f;B)V

    invoke-virtual {v5, v13, v0}, Lk88/kd;->C(ZLk88/db;)Ljava/lang/Object;

    move-result-object v11
    :try_end_43
    .catch Ljava/util/concurrent/CancellationException; {:try_start_43 .. :try_end_43} :catch_4a
    .catch Ljava/lang/Exception; {:try_start_43 .. :try_end_43} :catch_49
    .catchall {:try_start_43 .. :try_end_43} :catchall_24

    move-object/from16 v0, v38

    if-eq v11, v0, :cond_1f

    :goto_20
    move-object v1, v3

    move-object v6, v2

    move/from16 v12, v22

    move-object v15, v4

    :try_start_44
    instance-of v0, v11, Lk88/k7;
    :try_end_44
    .catch Ljava/util/concurrent/CancellationException; {:try_start_44 .. :try_end_44} :catch_48
    .catch Ljava/lang/Exception; {:try_start_44 .. :try_end_44} :catch_47
    .catchall {:try_start_44 .. :try_end_44} :catchall_23

    if-eqz v0, :cond_e

    const/4 v0, 0x1

    :try_start_45
    iput-boolean v0, v2, Lp70/b2;->CF:Z

    iput-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v4, v8, Lk88/fp;->CH:Lp70/b2;
    :try_end_45
    .catch Ljava/util/concurrent/CancellationException; {:try_start_45 .. :try_end_45} :catch_46
    .catch Ljava/lang/Exception; {:try_start_45 .. :try_end_45} :catch_45
    .catchall {:try_start_45 .. :try_end_45} :catchall_22

    :try_start_46
    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v13, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    move/from16 v0, v26

    iput-boolean v0, v8, Lk88/fp;->K1:Z

    move/from16 v0, v28

    iput-boolean v0, v8, Lk88/fp;->K2:Z

    move/from16 v0, v27

    iput-boolean v0, v8, Lk88/fp;->K3:Z

    const/16 v0, 0x17

    iput-byte v0, v8, Lk88/fp;->K6:B

    new-instance v0, Lk88/fs;

    move-object/from16 v10, p0

    invoke-direct {v0, v10, v8, v13}, Lk88/fs;-><init>(Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;Lp58/f;B)V

    move-object/from16 v5, v24

    invoke-virtual {v10, v5, v0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->V(Ljava/lang/String;Lk88/fs;)Ljava/lang/Object;

    move-result-object v11
    :try_end_46
    .catch Ljava/util/concurrent/CancellationException; {:try_start_46 .. :try_end_46} :catch_44
    .catch Ljava/lang/Exception; {:try_start_46 .. :try_end_46} :catch_43
    .catchall {:try_start_46 .. :try_end_46} :catchall_21

    move-object/from16 v0, v38

    if-eq v11, v0, :cond_1f

    :goto_21
    sget-object v7, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object/from16 v1, p0

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v13, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput-object v11, v8, Lk88/fp;->CP:Ljava/lang/Object;

    move/from16 v1, v22

    iput v1, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    move/from16 v1, v26

    iput-boolean v1, v8, Lk88/fp;->K1:Z

    move/from16 v1, v28

    iput-boolean v1, v8, Lk88/fp;->K2:Z

    move/from16 v1, v27

    iput-boolean v1, v8, Lk88/fp;->K3:Z

    const/16 v1, 0x18

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v7, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v11

    :goto_22
    move-object v1, v3

    move-object v6, v2

    move/from16 v12, v22

    move-object v15, v4

    goto/16 :goto_1c

    :catchall_21
    move-exception v7

    goto :goto_22

    :catch_43
    move-exception v7

    goto/16 :goto_1d

    :catch_44
    move-exception v16

    goto/16 :goto_1e

    :catchall_22
    move-exception v7

    goto :goto_22

    :catch_45
    move-exception v7

    goto/16 :goto_1d

    :catch_46
    move-exception v16

    goto/16 :goto_1e

    :catchall_23
    move-exception v7

    goto :goto_22

    :catch_47
    move-exception v7

    :goto_23
    move/from16 v0, v22

    move-object v5, v4

    move-object v14, v2

    move-object/from16 v23, v3

    goto/16 :goto_39

    :catch_48
    move-exception v16

    goto/16 :goto_1e

    :catchall_24
    move-exception v7

    goto :goto_22

    :catch_49
    move-exception v7

    goto :goto_23

    :catch_4a
    move-exception v16

    move-object v1, v3

    move-object v6, v2

    move-object v15, v4

    goto/16 :goto_1e

    :cond_e
    if-eqz v26, :cond_10

    move-object/from16 v1, v25

    :try_start_47
    iget-object v0, v1, Lk88/fn;->C:Li88/ck;

    if-eqz v0, :cond_f

    if-eqz v27, :cond_10

    :cond_f
    iget-object v0, v1, Lk88/fn;->D:Lj82/fw;
    :try_end_47
    .catch Ljava/util/concurrent/CancellationException; {:try_start_47 .. :try_end_47} :catch_4c
    .catch Ljava/lang/Exception; {:try_start_47 .. :try_end_47} :catch_4b
    .catchall {:try_start_47 .. :try_end_47} :catchall_25

    const/16 v17, 0x0

    if-eqz v0, :cond_11

    if-nez v28, :cond_11

    goto :goto_27

    :catchall_25
    move-exception v7

    :goto_24
    move-object v1, v3

    move-object v6, v2

    move/from16 v12, v22

    move-object v15, v4

    goto/16 :goto_1c

    :catch_4b
    move-exception v7

    :goto_25
    move-object v1, v3

    move-object v6, v2

    move/from16 v12, v22

    move-object v15, v4

    goto/16 :goto_1d

    :catch_4c
    move-exception v16

    :goto_26
    move-object v1, v3

    move-object v6, v2

    move/from16 v12, v22

    move-object v15, v4

    goto/16 :goto_1e

    :cond_10
    :goto_27
    const/16 v17, 0x1

    :cond_11
    if-eqz v17, :cond_12

    move-object v5, v4

    move-object v14, v2

    move-object/from16 v23, v3

    :try_start_48
    sget-object v11, Lg59/b1;->B:Lg59/b1;

    const-string v12, "widget_refresh: partial"
    :try_end_48
    .catch Ljava/util/concurrent/CancellationException; {:try_start_48 .. :try_end_48} :catch_50
    .catch Ljava/lang/Exception; {:try_start_48 .. :try_end_48} :catch_4f
    .catchall {:try_start_48 .. :try_end_48} :catchall_27

    :try_start_49
    invoke-static/range {v26 .. v26}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    move-object/from16 v0, v36

    invoke-static {v0, v1}, Lg04/b;->BD(Ljava/lang/String;Ljava/lang/Boolean;)Lg59/b2;

    move-result-object v15

    invoke-static/range {v27 .. v27}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    move-object/from16 v0, v35

    invoke-static {v0, v1}, Lg04/b;->BD(Ljava/lang/String;Ljava/lang/Boolean;)Lg59/b2;

    move-result-object v1

    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    move-object/from16 v6, v34

    invoke-static {v6, v0}, Lg04/b;->BD(Ljava/lang/String;Ljava/lang/Boolean;)Lg59/b2;

    move-result-object v0

    filled-new-array {v15, v1, v0}, [Lg59/b2;

    move-result-object v0

    invoke-static {v11, v12, v0}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V
    :try_end_49
    .catch Ljava/util/concurrent/CancellationException; {:try_start_49 .. :try_end_49} :catch_4e
    .catch Ljava/lang/Exception; {:try_start_49 .. :try_end_49} :catch_4d
    .catchall {:try_start_49 .. :try_end_49} :catchall_26

    goto :goto_2a

    :catchall_26
    move-exception v7

    goto/16 :goto_3d

    :catch_4d
    move-exception v7

    :goto_28
    move/from16 v0, v22

    goto/16 :goto_39

    :catch_4e
    move-exception v16

    :goto_29
    move/from16 v0, v22

    goto/16 :goto_3c

    :catchall_27
    move-exception v7

    goto/16 :goto_3d

    :catch_4f
    move-exception v7

    goto :goto_28

    :catch_50
    move-exception v16

    goto :goto_29

    :cond_12
    :goto_2a
    const/4 v1, 0x0

    if-nez v26, :cond_13

    if-nez v27, :cond_13

    if-eqz v28, :cond_14

    :cond_13
    :try_start_4a
    invoke-interface/range {v29 .. v29}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_14

    const/4 v1, 0x1

    :cond_14
    iput-boolean v1, v2, Lp70/b2;->CF:Z

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->P()Z

    move-result v0
    :try_end_4a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4a .. :try_end_4a} :catch_59
    .catch Ljava/lang/Exception; {:try_start_4a .. :try_end_4a} :catch_58
    .catchall {:try_start_4a .. :try_end_4a} :catchall_2c

    if-eqz v0, :cond_15

    if-eqz v26, :cond_15

    :try_start_4b
    sget-object v11, Lp90/cr;->CG:Lp90/cr;

    new-instance v5, Lk88/f4;

    move-object/from16 v0, v24

    move-object/from16 v6, p0

    const/4 v1, 0x1

    invoke-direct {v5, v6, v0, v1}, Lk88/f4;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v13, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CN:Ljava/lang/Object;

    move/from16 v0, v22

    iput v0, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    move/from16 v0, v26

    iput-boolean v0, v8, Lk88/fp;->K1:Z

    move/from16 v0, v28

    iput-boolean v0, v8, Lk88/fp;->K2:Z

    move/from16 v0, v27

    iput-boolean v0, v8, Lk88/fp;->K3:Z

    move/from16 v0, v17

    iput v0, v8, Lk88/fp;->JZ:I

    const/16 v0, 0x19

    iput-byte v0, v8, Lk88/fp;->K6:B

    invoke-static {v11, v5, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4b .. :try_end_4b} :catch_52
    .catch Ljava/lang/Exception; {:try_start_4b .. :try_end_4b} :catch_51
    .catchall {:try_start_4b .. :try_end_4b} :catchall_28

    move-object/from16 v1, v38

    if-ne v0, v1, :cond_15

    goto/16 :goto_3e

    :catchall_28
    move-exception v7

    goto/16 :goto_22

    :catch_51
    move-exception v7

    goto/16 :goto_23

    :catch_52
    move-exception v16

    move-object v1, v3

    move-object v6, v2

    move/from16 v12, v22

    move-object v15, v4

    goto/16 :goto_1e

    :cond_15
    :goto_2b
    move/from16 v0, v22

    move-object v5, v4

    move-object v14, v2

    move-object/from16 v23, v3

    :try_start_4c
    iget-boolean v1, v2, Lp70/b2;->CF:Z
    :try_end_4c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4c .. :try_end_4c} :catch_57
    .catch Ljava/lang/Exception; {:try_start_4c .. :try_end_4c} :catch_53
    .catchall {:try_start_4c .. :try_end_4c} :catchall_2b

    if-eqz v1, :cond_16

    :try_start_4d
    iput-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v13, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput v0, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    move/from16 v1, v26

    iput-boolean v1, v8, Lk88/fp;->K1:Z

    move/from16 v1, v28

    iput-boolean v1, v8, Lk88/fp;->K2:Z

    move/from16 v1, v27

    iput-boolean v1, v8, Lk88/fp;->K3:Z

    move/from16 v1, v17

    iput v1, v8, Lk88/fp;->JZ:I

    const/16 v1, 0x1a

    iput-byte v1, v8, Lk88/fp;->K6:B

    new-instance v1, Lk88/fs;

    move-object/from16 v6, p0

    const/4 v10, 0x1

    invoke-direct {v1, v6, v8, v10}, Lk88/fs;-><init>(Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;Lp58/f;B)V

    invoke-virtual {v6, v7, v1}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->W(Lg16/b2;Lk88/fs;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4d .. :try_end_4d} :catch_54
    .catch Ljava/lang/Exception; {:try_start_4d .. :try_end_4d} :catch_53
    .catchall {:try_start_4d .. :try_end_4d} :catchall_29

    move-object/from16 v1, v38

    if-ne v0, v1, :cond_16

    goto/16 :goto_3e

    :goto_2c
    move-object v2, v14

    move-object/from16 v3, v23

    move-object v4, v5

    goto/16 :goto_3d

    :catchall_29
    move-exception v7

    goto :goto_2c

    :catch_53
    move-exception v7

    goto/16 :goto_23

    :catch_54
    move-exception v16

    goto/16 :goto_3c

    :cond_16
    :goto_2d
    move/from16 v0, v22

    move-object v5, v4

    move-object v14, v2

    move-object/from16 v23, v3

    :try_start_4e
    iget-boolean v1, v2, Lp70/b2;->CF:Z
    :try_end_4e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4e .. :try_end_4e} :catch_57
    .catch Ljava/lang/Exception; {:try_start_4e .. :try_end_4e} :catch_53
    .catchall {:try_start_4e .. :try_end_4e} :catchall_2b

    if-eqz v1, :cond_17

    :try_start_4f
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->P()Z

    move-result v1

    if-nez v1, :cond_17

    if-nez v17, :cond_17

    iput-object v2, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v4, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v13, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput-object v3, v8, Lk88/fp;->CP:Ljava/lang/Object;

    iput v0, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    move/from16 v1, v26

    iput-boolean v1, v8, Lk88/fp;->K1:Z

    move/from16 v1, v28

    iput-boolean v1, v8, Lk88/fp;->K2:Z

    move/from16 v1, v27

    iput-boolean v1, v8, Lk88/fp;->K3:Z

    move/from16 v1, v17

    iput v1, v8, Lk88/fp;->JZ:I

    const/16 v1, 0x1b

    iput-byte v1, v8, Lk88/fp;->K6:B

    check-cast v33, Lk88/c3;

    move-object/from16 v1, v33

    invoke-virtual {v1, v8}, Lk88/c3;->S(Lp58/f;)Ljava/lang/Object;

    move-result-object v11
    :try_end_4f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4f .. :try_end_4f} :catch_54
    .catch Ljava/lang/Exception; {:try_start_4f .. :try_end_4f} :catch_53
    .catchall {:try_start_4f .. :try_end_4f} :catchall_29

    move-object/from16 v1, v38

    move-object v6, v3

    if-eq v11, v1, :cond_1f

    :goto_2e
    :try_start_50
    check-cast v11, Ljava/lang/Boolean;

    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iput-boolean v1, v6, Lp70/b2;->CF:Z

    iget-boolean v1, v3, Lp70/b2;->CF:Z

    if-nez v1, :cond_17

    sget-object v3, Lg59/b1;->B:Lg59/b1;

    const-string v4, "widget_refresh: nothing new for the widgets to show, so no redraw"

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->Q()Lg59/m;

    move-result-object v1

    move-object/from16 v2, v31

    invoke-static {v2, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v1

    filled-new-array {v1}, [Lg59/b2;

    move-result-object v1

    invoke-static {v3, v4, v1}, Lg59/b1;->D(Lg59/b1;Ljava/lang/String;[Lg59/b2;)V
    :try_end_50
    .catch Ljava/util/concurrent/CancellationException; {:try_start_50 .. :try_end_50} :catch_56
    .catch Ljava/lang/Exception; {:try_start_50 .. :try_end_50} :catch_55
    .catchall {:try_start_50 .. :try_end_50} :catchall_2a

    goto :goto_2f

    :catchall_2a
    move-exception v7

    goto :goto_2c

    :catch_55
    move-exception v7

    move-object v2, v14

    move-object/from16 v3, v23

    move-object v4, v5

    goto/16 :goto_23

    :catch_56
    move-exception v16

    goto/16 :goto_3c

    :cond_17
    :goto_2f
    sget-object v9, Lp90/cr;->CG:Lp90/cr;

    new-instance v1, Ld48/k;

    move-object/from16 v2, p0

    move-object v3, v14

    move-object/from16 v4, v23

    const/4 v6, 0x0

    const/4 v7, 0x7

    invoke-direct/range {v1 .. v7}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v13, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CP:Ljava/lang/Object;

    iput v0, v8, Lk88/fp;->JX:I

    const/16 v0, 0x1c

    iput-byte v0, v8, Lk88/fp;->K6:B

    invoke-static {v9, v1, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-ne v0, v1, :cond_1e

    goto/16 :goto_3e

    :catchall_2b
    move-exception v7

    :goto_30
    move-object v2, v14

    move-object/from16 v3, v23

    move-object v4, v5

    move/from16 v22, v0

    goto/16 :goto_3d

    :catch_57
    move-exception v16

    goto/16 :goto_3c

    :catchall_2c
    move-exception v7

    goto/16 :goto_24

    :catch_58
    move-exception v7

    goto/16 :goto_25

    :catch_59
    move-exception v16

    goto/16 :goto_26

    :catchall_2d
    move-exception v7

    goto/16 :goto_24

    :catch_5a
    move-exception v7

    goto/16 :goto_25

    :catch_5b
    move-exception v16

    goto/16 :goto_26

    :catchall_2e
    move-exception v7

    goto/16 :goto_24

    :catch_5c
    move-exception v7

    goto/16 :goto_25

    :catch_5d
    move-exception v16

    goto/16 :goto_26

    :catchall_2f
    move-exception v7

    goto/16 :goto_24

    :catch_5e
    move-exception v7

    goto/16 :goto_25

    :catch_5f
    move-exception v16

    goto/16 :goto_26

    :catchall_30
    move-exception v7

    goto/16 :goto_1c

    :catch_60
    move-exception v7

    goto/16 :goto_1d

    :catch_61
    move-exception v16

    goto/16 :goto_1e

    :catchall_31
    move-exception v7

    :goto_31
    move-object v2, v6

    move-object v3, v1

    move-object v4, v15

    move/from16 v22, v12

    goto/16 :goto_3d

    :catch_62
    move-exception v7

    :goto_32
    move v0, v12

    goto/16 :goto_39

    :catch_63
    move-exception v16

    :goto_33
    move v0, v12

    goto/16 :goto_3c

    :catchall_32
    move-exception v7

    goto :goto_31

    :catch_64
    move-exception v7

    goto :goto_32

    :catch_65
    move-exception v16

    goto :goto_33

    :catchall_33
    move-exception v7

    goto :goto_31

    :catch_66
    move-exception v7

    goto/16 :goto_1d

    :catch_67
    move-exception v16

    goto/16 :goto_1e

    :catchall_34
    move-exception v7

    goto :goto_31

    :catch_68
    move-exception v7

    goto/16 :goto_1d

    :catch_69
    move-exception v16

    goto/16 :goto_1e

    :catchall_35
    move-exception v7

    goto/16 :goto_3d

    :catch_6a
    move-exception v7

    goto/16 :goto_13

    :catchall_36
    move-exception v7

    goto/16 :goto_3d

    :catchall_37
    move-exception v7

    goto/16 :goto_3d

    :catch_6b
    move-exception v7

    :goto_34
    move-object v3, v1

    goto/16 :goto_0

    :catch_6c
    move-exception v16

    :goto_35
    move-object v3, v1

    goto/16 :goto_1

    :cond_18
    :try_start_51
    sget-object v0, Lk88/k8;->CH:Lk88/k8;

    invoke-static {v11, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v5, 0x0

    if-eqz v0, :cond_19

    const-string v0, "signed_out"

    invoke-static {v0}, Lg04/b;->S(Ljava/lang/String;)Lg59/m;

    move-result-object v0

    invoke-virtual {v10, v0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->N(Lg59/m;)Lc08/x;

    move-result-object v7
    :try_end_51
    .catch Ljava/util/concurrent/CancellationException; {:try_start_51 .. :try_end_51} :catch_6e
    .catch Ljava/lang/Exception; {:try_start_51 .. :try_end_51} :catch_6d
    .catchall {:try_start_51 .. :try_end_51} :catchall_38

    sget-object v11, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object v1, v10

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v7, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v1, 0x8

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v11, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v7

    :catchall_38
    move-exception v7

    move-object v3, v1

    goto/16 :goto_3d

    :catch_6d
    move-exception v7

    goto :goto_34

    :catch_6e
    move-exception v16

    goto :goto_35

    :cond_19
    :try_start_52
    sget-object v0, Lk88/k9;->CH:Lk88/k9;

    invoke-static {v11, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0
    :try_end_52
    .catch Ljava/util/concurrent/CancellationException; {:try_start_52 .. :try_end_52} :catch_6e
    .catch Ljava/lang/Exception; {:try_start_52 .. :try_end_52} :catch_6d
    .catchall {:try_start_52 .. :try_end_52} :catchall_38

    const-string v16, "unrestored"

    if-eqz v0, :cond_1a

    :try_start_53
    invoke-static/range {v16 .. v16}, Lg04/b;->S(Ljava/lang/String;)Lg59/m;

    move-result-object v0

    invoke-virtual {v10, v0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->N(Lg59/m;)Lc08/x;

    move-result-object v7
    :try_end_53
    .catch Ljava/util/concurrent/CancellationException; {:try_start_53 .. :try_end_53} :catch_6e
    .catch Ljava/lang/Exception; {:try_start_53 .. :try_end_53} :catch_6d
    .catchall {:try_start_53 .. :try_end_53} :catchall_38

    sget-object v11, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object v1, v10

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v7, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v1, 0x9

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v11, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v7

    :cond_1a
    :try_start_54
    sget-object v0, Lk88/k6;->CH:Lk88/k6;

    invoke-static {v11, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v7, 0x1

    if-eqz v0, :cond_1b

    iput-boolean v7, v6, Lp70/b2;->CF:Z

    invoke-static/range {v16 .. v16}, Lg04/b;->S(Ljava/lang/String;)Lg59/m;

    move-result-object v0

    invoke-virtual {v10, v0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->N(Lg59/m;)Lc08/x;

    move-result-object v7
    :try_end_54
    .catch Ljava/util/concurrent/CancellationException; {:try_start_54 .. :try_end_54} :catch_6e
    .catch Ljava/lang/Exception; {:try_start_54 .. :try_end_54} :catch_6d
    .catchall {:try_start_54 .. :try_end_54} :catchall_38

    sget-object v11, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object v1, v10

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v7, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v1, 0xa

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v11, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v7

    :cond_1b
    :try_start_55
    instance-of v0, v11, Lk88/k7;

    if-eqz v0, :cond_1c

    iput-boolean v7, v6, Lp70/b2;->CF:Z

    check-cast v11, Lk88/k7;

    iget-object v3, v11, Lk88/k7;->B:Ljava/lang/String;

    iput-object v6, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v1, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v15, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v0, 0xb

    iput-byte v0, v8, Lk88/fp;->K6:B

    new-instance v0, Lk88/fs;

    invoke-direct {v0, v10, v8, v13}, Lk88/fs;-><init>(Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;Lp58/f;B)V

    invoke-virtual {v10, v3, v0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->V(Ljava/lang/String;Lk88/fs;)Ljava/lang/Object;

    move-result-object v11
    :try_end_55
    .catch Ljava/util/concurrent/CancellationException; {:try_start_55 .. :try_end_55} :catch_6e
    .catch Ljava/lang/Exception; {:try_start_55 .. :try_end_55} :catch_6d
    .catchall {:try_start_55 .. :try_end_55} :catchall_38

    move-object/from16 v0, v38

    if-eq v11, v0, :cond_1f

    :goto_36
    sget-object v7, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object v3, v1

    move-object/from16 v1, p0

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v11, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput v12, v8, Lk88/fp;->JX:I

    iput-boolean v9, v8, Lk88/fp;->K0:Z

    const/16 v1, 0xc

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v7, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    return-object v11

    :cond_1c
    :try_start_56
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_56
    .catch Ljava/util/concurrent/CancellationException; {:try_start_56 .. :try_end_56} :catch_6e
    .catch Ljava/lang/Exception; {:try_start_56 .. :try_end_56} :catch_6d
    .catchall {:try_start_56 .. :try_end_56} :catchall_38

    :catchall_39
    move-exception v7

    goto/16 :goto_3d

    :catch_6f
    move-exception v7

    goto/16 :goto_34

    :catch_70
    move-exception v16

    goto/16 :goto_35

    :catchall_3a
    move-exception v7

    goto/16 :goto_3d

    :catch_71
    move-exception v7

    goto/16 :goto_34

    :catch_72
    move-exception v16

    goto/16 :goto_35

    :catchall_3b
    move-exception v7

    goto/16 :goto_3d

    :catch_73
    move-exception v7

    goto :goto_39

    :catch_74
    move-exception v16

    goto/16 :goto_3c

    :catchall_3c
    move-exception v7

    goto/16 :goto_3d

    :catch_75
    move-exception v7

    :goto_37
    move-object v14, v2

    goto :goto_39

    :catch_76
    move-exception v16

    :goto_38
    move-object v14, v2

    goto/16 :goto_3c

    :catchall_3d
    move-exception v7

    goto/16 :goto_3d

    :catch_77
    move-exception v7

    goto :goto_37

    :catch_78
    move-exception v16

    goto :goto_38

    :catchall_3e
    move-exception v7

    goto/16 :goto_3d

    :catch_79
    move-exception v7

    goto :goto_37

    :catch_7a
    move-exception v16

    goto :goto_38

    :catchall_3f
    move-exception v7

    goto :goto_3d

    :catch_7b
    move-exception v7

    goto :goto_37

    :catch_7c
    move-exception v16

    goto :goto_38

    :catchall_40
    move-exception v7

    goto :goto_3d

    :catch_7d
    move-exception v7

    goto :goto_37

    :goto_39
    :try_start_57
    const-string v1, "run"

    invoke-static {v1}, Lg04/b;->S(Ljava/lang/String;)Lg59/m;

    move-result-object v1

    invoke-static {v1, v7}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->T(Lg59/m;Ljava/lang/Exception;)V

    move-object v2, v14

    move-object/from16 v3, v23

    move-object v4, v5

    move/from16 v22, v0

    if-eqz v0, :cond_1d

    sget-object v7, Lp90/cr;->CG:Lp90/cr;

    new-instance v6, Lk88/fq;

    move-object/from16 v9, p0

    const/4 v1, 0x1

    invoke-direct {v6, v9, v1}, Lk88/fq;-><init>(Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;B)V

    iput-object v14, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v3, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v5, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v13, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CP:Ljava/lang/Object;

    iput v0, v8, Lk88/fp;->JX:I

    const/16 v1, 0x1d

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v7, v6, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v1
    :try_end_57
    .catchall {:try_start_57 .. :try_end_57} :catchall_41

    move-object/from16 v6, v38

    if-ne v1, v6, :cond_1d

    goto :goto_3e

    :catchall_41
    move-exception v7

    goto/16 :goto_30

    :cond_1d
    :goto_3a
    sget-object v7, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object/from16 v1, p0

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v13, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CP:Ljava/lang/Object;

    move/from16 v1, v22

    iput v1, v8, Lk88/fp;->JX:I

    const/16 v1, 0x1e

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v7, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-eq v0, v1, :cond_1f

    :cond_1e
    :goto_3b
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0

    :catch_7e
    move-exception v16

    goto/16 :goto_38

    :goto_3c
    :try_start_58
    throw v16
    :try_end_58
    .catchall {:try_start_58 .. :try_end_58} :catchall_41

    :goto_3d
    sget-object v9, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Ld48/k;

    move-object/from16 v1, p0

    const/4 v5, 0x0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld48/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;Lp58/f;B)V

    iput-object v13, v8, Lk88/fp;->CF:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CG:Lp70/b2;

    iput-object v13, v8, Lk88/fp;->CH:Lp70/b2;

    iput-object v7, v8, Lk88/fp;->CJ:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CK:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CL:Lk88/fn;

    iput-object v13, v8, Lk88/fp;->CM:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CN:Ljava/lang/Object;

    iput-object v13, v8, Lk88/fp;->CP:Ljava/lang/Object;

    move/from16 v1, v22

    iput v1, v8, Lk88/fp;->JX:I

    const/16 v1, 0x1f

    iput-byte v1, v8, Lk88/fp;->K6:B

    invoke-static {v9, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v38

    if-ne v0, v1, :cond_20

    :cond_1f
    :goto_3e
    return-object v38

    :cond_20
    :goto_3f
    throw v7

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_18
        :pswitch_14
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_c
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
        :pswitch_1
    .end packed-switch
.end method

.method public final N(Lg59/m;)Lc08/x;
    .locals 5

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "trigger"

    invoke-virtual {p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->Q()Lg59/m;

    move-result-object v1

    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v4

    iget-object v0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget v0, v0, Landroidx/work/WorkerParameters;->F:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lg59/b2;

    const-string v1, "attempt"

    invoke-direct {v3, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "work_id"

    invoke-virtual {p0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->R()Lg59/m;

    move-result-object p0

    invoke-static {v0, p0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    const-string v1, "session"

    invoke-static {v1, p1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object p1

    filled-new-array {v4, v3, v0, p1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    const-string v2, "widget_refresh: no session"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0
.end method

.method public final P()Z
    .locals 2

    iget-object p0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v0, p0, Landroidx/work/WorkerParameters;->D:Ljava/util/HashSet;

    const-string v1, "widget_chat_list_refresh_tap"

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method public final Q()Lg59/m;
    .locals 3

    iget-object p0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v2, p0, Landroidx/work/WorkerParameters;->D:Ljava/util/HashSet;

    const-string v0, "widget_chat_list_refresh_tap"

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lg59/m;

    const-string v1, "tap"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_0
    const-string v0, "widget_chat_list_refresh_seed"

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lg59/m;

    const-string v1, "seed"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_1
    const-string v0, "widget_chat_list_refresh_periodic"

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lg59/m;

    const-string v1, "periodic"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_2
    new-instance v0, Lg59/m;

    const-string v1, "unknown"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public final R()Lg59/m;
    .locals 2

    iget-object p0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v0, p0, Landroidx/work/WorkerParameters;->B:Ljava/util/UUID;

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lg59/m;

    invoke-direct {v1, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final S(Lg16/b2;Lp58/f;)Ljava/lang/Object;
    .locals 4

    iget-object p0, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->CN:Lg12/j;

    invoke-interface {p0}, Lg12/j;->B()Lp90/b4;

    move-result-object v0

    new-instance v1, Ld38/gq;

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-direct {v1, p1, v2, v3}, Ld38/gq;-><init>(Lg16/b2;Lp58/f;B)V

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final V(Ljava/lang/String;Lk88/fs;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p2, Lk88/fs;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lk88/fs;->CJ:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p2, Lk88/fs;->CJ:Z

    iget-object v0, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->K1:Lk88/k1;

    check-cast v0, Lk88/dz;

    iget-object v1, v0, Lk88/dz;->D:Lg12/j;

    invoke-interface {v1}, Lg12/j;->C()Lp90/b4;

    move-result-object v1

    new-instance v2, Lk51/b;

    const/16 v3, 0x1d

    invoke-direct {v2, v0, p1, v3}, Lk51/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v1, v2, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-eq v0, v1, :cond_0

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    :cond_0
    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    new-instance v0, Lg59/m;

    const-string v1, "sign_in_ended"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->N(Lg59/m;)Lc08/x;

    move-result-object v0

    return-object v0
.end method

.method public final W(Lg16/b2;Lk88/fs;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p2, Lk88/fs;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lk88/fs;->CJ:Z

    sget-object v2, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_0

    return-object v2

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->CP:Lk88/jh;

    check-cast v0, Lk88/c3;

    invoke-virtual {v0}, Lk88/c3;->D()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v3, Lg59/m;

    const-string v0, "saved_list"

    invoke-direct {v3, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    new-instance v0, Lk88/ft;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lk88/ft;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v1, 0x1

    iput-boolean v1, p2, Lk88/fs;->CJ:Z

    new-instance v1, Lk80/c;

    invoke-direct {v1, p0, p2}, Lk80/c;-><init>(Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;Lp58/f;)V

    invoke-static {v3, v0, v1}, Lcom/anthropic/claude/widget/WidgetChatListRefreshWorker;->L(Lg59/m;Lp69/g;Lk80/c;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    return-object v2
.end method
