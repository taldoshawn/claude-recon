.class public final Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# static fields
.field public static final K2:J

.field public static final K3:J

.field public static final K4:Ljava/util/Set;


# instance fields
.field public final CM:Lk88/kd;

.field public final CN:Lk92/v;

.field public final CP:Lk89/bd;

.field public final JX:Lk89/w;

.field public final JZ:Lk89/b5;

.field public final K0:Lg12/j;

.field public final K1:Lg62/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CM:Lp80/m;

    const/4 v1, 0x2

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->K2:J

    sget-object v0, Lp80/m;->CL:Lp80/m;

    const/4 v1, 0x5

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->K3:J

    const/16 v0, 0x191

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v1, 0x193

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v0, v1}, [Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->K4:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lk88/kd;Lk92/v;Lk89/bd;Lk89/w;Lk89/b5;Lg12/j;Lg62/c;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->CM:Lk88/kd;

    iput-object p4, p0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->CN:Lk92/v;

    iput-object p5, p0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->CP:Lk89/bd;

    iput-object p6, p0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->JX:Lk89/w;

    iput-object p7, p0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->JZ:Lk89/b5;

    iput-object p8, p0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->K0:Lg12/j;

    iput-object p9, p0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->K1:Lg62/c;

    return-void
.end method

.method public static P(Ljava/lang/Throwable;)V
    .locals 3

    invoke-static {p0}, Lg59/q;->J(Ljava/lang/Throwable;)Z

    move-result v0

    const-string v2, "code_sessions_widget_refresh: failed"

    if-eqz v0, :cond_0

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "error_name"

    invoke-static {v0, p0}, Lg04/b;->BH(Ljava/lang/String;Ljava/lang/Throwable;)Lg59/b2;

    move-result-object p0

    filled-new-array {p0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-void

    :cond_0
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const/16 v1, 0x8

    invoke-static {p0, v2, v0, v1}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    return-void
.end method


# virtual methods
.method public final H(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lj97/bd;

    check-cast p1, Lb70/j;

    const/16 v1, 0xb

    invoke-direct {v0, p0, p1, v1}, Lj97/bd;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->L(Lj97/bd;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final L(Lj97/bd;)Ljava/lang/Object;
    .locals 12

    iget-object v6, p1, Lj97/bd;->CG:Ljava/lang/Object;

    iget-byte v0, p1, Lj97/bd;->CH:B

    sget-object v7, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    const/4 v2, 0x3

    const/4 v8, 0x2

    const/4 v10, 0x0

    const/4 v11, 0x5

    if-eqz v0, :cond_2

    if-eq v0, v1, :cond_1

    if-eq v0, v8, :cond_0

    if-eq v0, v2, :cond_0

    iget-object v5, p1, Lj97/bd;->CJ:Ljava/lang/Object;

    check-cast v5, Ljava/io/Serializable;

    check-cast v5, Ljava/lang/Throwable;

    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_0
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    iget-object v4, p1, Lj97/bd;->CJ:Ljava/lang/Object;

    check-cast v4, Ljava/io/Serializable;

    check-cast v4, Lp70/b7;

    iget-object v5, p1, Lj97/bd;->CK:Ljava/lang/Object;

    check-cast v5, Lp70/b7;

    move-object v3, v5

    :try_start_0
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v5

    goto/16 :goto_4

    :catch_0
    move-exception v1

    goto :goto_1

    :catch_1
    move-exception v6

    goto :goto_3

    :cond_2
    invoke-static {v6}, Ld98/fq;->T(Ljava/lang/Object;)Lp70/b7;

    move-result-object v4

    move-object v3, v4

    :try_start_1
    iput-object v4, p1, Lj97/bd;->CK:Ljava/lang/Object;

    iput-object v4, p1, Lj97/bd;->CJ:Ljava/lang/Object;

    iput-byte v1, p1, Lj97/bd;->CH:B

    new-instance v0, Le38/gl;

    invoke-direct {v0, p0, p1, v2}, Le38/gl;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->N(Le38/gl;)Ljava/lang/Enum;

    move-result-object v6
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-object v5, v4

    if-eq v6, v7, :cond_5

    :goto_0
    :try_start_2
    iput-object v6, v4, Lp70/b7;->CF:Ljava/lang/Object;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    new-instance v1, Lk67/fk;

    invoke-direct {v1, p0, v5, v11}, Lk67/fk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v10, p1, Lj97/bd;->CK:Ljava/lang/Object;

    iput-object v10, p1, Lj97/bd;->CJ:Ljava/lang/Object;

    iput-byte v8, p1, Lj97/bd;->CH:B

    invoke-static {v0, v1, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v7, :cond_3

    goto :goto_5

    :catchall_1
    move-exception v5

    goto :goto_4

    :catch_2
    move-exception v1

    goto :goto_1

    :catch_3
    move-exception v6

    goto :goto_3

    :goto_1
    :try_start_3
    invoke-static {v1}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->P(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    new-instance v1, Lk67/fk;

    invoke-direct {v1, p0, v3, v11}, Lk67/fk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v10, p1, Lj97/bd;->CK:Ljava/lang/Object;

    iput-object v10, p1, Lj97/bd;->CJ:Ljava/lang/Object;

    iput-byte v2, p1, Lj97/bd;->CH:B

    invoke-static {v0, v1, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v7, :cond_5

    :cond_3
    :goto_2
    invoke-static {}, Lc08/z;->C()Lc08/x;

    move-result-object v0

    return-object v0

    :goto_3
    :try_start_4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    const/16 v4, -0x200

    if-lt v0, v1, :cond_4

    iget-object v0, p0, Lc08/b0;->CH:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v4

    :cond_4
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v5, "code_sessions_widget_refresh: stopped"

    const-string v0, "trigger"

    invoke-virtual {p0}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v1

    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v8

    const-string v9, "stop_reason"

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v4}, Ljava/lang/Integer;-><init>(I)V

    new-instance v1, Lg59/b2;

    invoke-direct {v1, v9, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v8, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    invoke-static {v5, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    throw v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_4
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    new-instance v1, Lk67/fk;

    invoke-direct {v1, p0, v3, v11}, Lk67/fk;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v10, p1, Lj97/bd;->CK:Ljava/lang/Object;

    iput-object v5, p1, Lj97/bd;->CJ:Ljava/lang/Object;

    const/4 v2, 0x4

    iput-byte v2, p1, Lj97/bd;->CH:B

    invoke-static {v0, v1, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_6

    :cond_5
    :goto_5
    return-object v7

    :cond_6
    :goto_6
    throw v5
.end method

.method public final M()Lg59/m;
    .locals 2

    iget-object p0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v0, p0, Landroidx/work/WorkerParameters;->D:Ljava/util/HashSet;

    const-string v1, "code_sessions_widget_refresh_now"

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lg59/m;

    const-string v1, "now"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_0
    iget-object v0, p0, Landroidx/work/WorkerParameters;->D:Ljava/util/HashSet;

    const-string v1, "code_sessions_widget_refresh_push"

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lg59/m;

    const-string v1, "push"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_1
    new-instance v0, Lg59/m;

    const-string v1, "periodic"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public final N(Le38/gl;)Ljava/lang/Enum;
    .locals 26

    move-object/from16 v15, p1

    iget-object v6, v15, Le38/gl;->CJ:Ljava/lang/Object;

    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v3, v15, Le38/gl;->CK:B

    move-object/from16 v13, p0

    iget-object v12, v13, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    const-string v24, "Log"

    iget-object v0, v13, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->K0:Lg12/j;

    move-object/from16 v18, v0

    iget-object v5, v13, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->K1:Lg62/c;

    iget-object v0, v13, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->CN:Lk92/v;

    move-object/from16 v23, v0

    const-string v25, "trigger"

    sget-object v17, Lk89/b3;->CG:Lk89/b3;

    sget-object v16, Lk89/b3;->CF:Lk89/b3;

    iget-object v7, v13, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->CP:Lk89/bd;

    sget-object v8, Lp59/b;->CF:Lp59/b;

    const/4 v2, 0x5

    const/4 v4, 0x1

    const/4 v10, 0x2

    const/4 v11, 0x0

    packed-switch v3, :pswitch_data_0

    iget-object v0, v15, Le38/gl;->K0:Ljava/lang/Object;

    check-cast v0, [Lp80/n;

    check-cast v0, Ld27/g;

    iget-object v0, v15, Le38/gl;->JZ:Ljava/io/Serializable;

    check-cast v0, [Lp80/n;

    check-cast v0, Lp80/n;

    iget-object v3, v15, Le38/gl;->CN:Ljava/lang/Object;

    check-cast v3, Lk92/b6;

    iget-object v0, v15, Le38/gl;->CL:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_5

    :pswitch_0
    iget-object v0, v15, Le38/gl;->K0:Ljava/lang/Object;

    check-cast v0, [Lp80/n;

    check-cast v0, Ld27/g;

    iget-object v0, v15, Le38/gl;->JZ:Ljava/io/Serializable;

    check-cast v0, [Lp80/n;

    check-cast v0, Lp80/n;

    iget-object v0, v15, Le38/gl;->CL:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    return-object v16

    :pswitch_1
    iget-boolean v14, v15, Le38/gl;->CG:Z

    iget-object v0, v15, Le38/gl;->JZ:Ljava/io/Serializable;

    check-cast v0, [Lp80/n;

    check-cast v0, Lp80/n;

    iget-object v2, v15, Le38/gl;->JX:Ljava/lang/Object;

    check-cast v2, Lcom/anthropic/claude/widget/codesessions/q;

    iget-object v5, v15, Le38/gl;->CP:Ljava/lang/Object;

    check-cast v5, Lp80/n;

    iget-object v3, v15, Le38/gl;->CN:Ljava/lang/Object;

    check-cast v3, Lk92/b6;

    iget-object v4, v15, Le38/gl;->CM:Ljava/lang/Object;

    check-cast v4, Lk89/b4;

    iget-object v0, v15, Le38/gl;->CL:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_4

    :pswitch_2
    iget-boolean v14, v15, Le38/gl;->CG:Z

    iget-object v0, v15, Le38/gl;->JZ:Ljava/io/Serializable;

    check-cast v0, [Lp80/n;

    check-cast v0, Lp80/n;

    iget-object v2, v15, Le38/gl;->JX:Ljava/lang/Object;

    check-cast v2, Lcom/anthropic/claude/widget/codesessions/q;

    iget-object v5, v15, Le38/gl;->CP:Ljava/lang/Object;

    check-cast v5, Lp80/n;

    iget-object v3, v15, Le38/gl;->CN:Ljava/lang/Object;

    check-cast v3, Lk92/b6;

    iget-object v4, v15, Le38/gl;->CM:Ljava/lang/Object;

    check-cast v4, Lk89/b4;

    iget-object v0, v15, Le38/gl;->CL:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_3

    :pswitch_3
    iget-boolean v0, v15, Le38/gl;->CH:Z

    iget-boolean v14, v15, Le38/gl;->CG:Z

    iget-object v10, v15, Le38/gl;->K0:Ljava/lang/Object;

    check-cast v10, [Lp80/n;

    iget-object v1, v15, Le38/gl;->JZ:Ljava/io/Serializable;

    move-object/from16 v19, v1

    check-cast v19, [Lp80/n;

    iget-object v2, v15, Le38/gl;->JX:Ljava/lang/Object;

    check-cast v2, Lcom/anthropic/claude/widget/codesessions/q;

    iget-object v5, v15, Le38/gl;->CP:Ljava/lang/Object;

    check-cast v5, Lp80/n;

    iget-object v3, v15, Le38/gl;->CN:Ljava/lang/Object;

    check-cast v3, Lk92/b6;

    iget-object v4, v15, Le38/gl;->CM:Ljava/lang/Object;

    check-cast v4, Lk89/b4;

    iget-object v1, v15, Le38/gl;->CL:Ljava/lang/Object;

    check-cast v1, Lk88/k7;

    check-cast v1, Lg16/b2;

    goto/16 :goto_2

    :pswitch_4
    iget-boolean v14, v15, Le38/gl;->CG:Z

    iget-object v5, v15, Le38/gl;->CP:Ljava/lang/Object;

    check-cast v5, Lp80/n;

    iget-object v3, v15, Le38/gl;->CN:Ljava/lang/Object;

    check-cast v3, Lk92/b6;

    iget-object v4, v15, Le38/gl;->CM:Ljava/lang/Object;

    check-cast v4, Lk89/b4;

    iget-object v0, v15, Le38/gl;->CL:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_1

    :pswitch_5
    iget-object v0, v15, Le38/gl;->CL:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    return-object v17

    :pswitch_6
    iget-object v0, v15, Le38/gl;->CL:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_0

    :pswitch_7
    iget-object v0, v15, Le38/gl;->CM:Ljava/lang/Object;

    check-cast v0, Lk89/b4;

    check-cast v0, Lk92/b6;

    goto/16 :goto_a

    :pswitch_8
    iget-object v3, v15, Le38/gl;->CL:Ljava/lang/Object;

    check-cast v3, Lk88/k7;

    goto/16 :goto_8

    :pswitch_9
    iget-object v0, v15, Le38/gl;->CM:Ljava/lang/Object;

    check-cast v0, Lk89/b4;

    check-cast v0, Lk92/b6;

    goto/16 :goto_7

    :pswitch_a
    return-object v17

    :pswitch_b
    iput-byte v4, v15, Le38/gl;->CK:B

    iget-object v0, v13, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->JX:Lk89/w;

    check-cast v0, Lk89/bk;

    invoke-virtual {v0, v15}, Lk89/bk;->B(Lp58/f;)Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v8, :cond_13

    :pswitch_c
    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lk87/bc_;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, Lk87/bc_;-><init>(B)V

    iput-byte v10, v15, Le38/gl;->CK:B

    invoke-virtual {v7, v0, v15}, Lk88/kk;->H(Lp69/b;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_e

    goto/16 :goto_9

    :cond_0
    invoke-interface {v5}, Lg62/c;->F()Lp80/n;

    move-result-object v0

    const/4 v1, 0x3

    iput-byte v1, v15, Le38/gl;->CK:B

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lj97/bd;

    const/16 v3, 0xa

    invoke-direct {v1, v7, v15, v3}, Lj97/bd;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v7, v0, v1}, Lk88/kk;->K(Lp80/n;Lj97/bd;)Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v8, :cond_13

    :pswitch_d
    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    move-object/from16 v1, v25

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "code_sessions_widget_refresh: app not opened for too long, schedule down"

    move-object/from16 v2, v24

    invoke-static {v1, v0, v2}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-object v17

    :cond_1
    const/4 v0, 0x4

    iput-byte v0, v15, Le38/gl;->CK:B

    iget-object v0, v13, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->CM:Lk88/kd;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lk88/db;

    invoke-direct {v1, v0, v11, v15, v2}, Lk88/db;-><init>(Ljava/lang/Object;ZLp58/f;B)V

    invoke-virtual {v0, v4, v1}, Lk88/kd;->C(ZLk88/db;)Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v8, :cond_13

    :pswitch_e
    move-object v3, v6

    check-cast v3, Lk88/kb;

    instance-of v0, v3, Lk88/k5;

    if-eqz v0, :cond_d

    check-cast v3, Lk88/k5;

    iget-object v0, v3, Lk88/k5;->B:Lg16/b2;

    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    const/16 v1, 0x9

    iput-byte v1, v15, Le38/gl;->CK:B

    invoke-interface/range {v18 .. v18}, Lg12/j;->B()Lp90/b4;

    move-result-object v1

    new-instance v2, Li34/n;

    const/16 v3, 0xd

    invoke-direct {v2, v0, v3}, Li34/n;-><init>(Lg16/b2;B)V

    invoke-static {v1, v2, v15}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v8, :cond_13

    :goto_0
    move-object v4, v6

    check-cast v4, Lk89/b4;

    iget-object v3, v4, Lk89/b4;->B:Lk92/b6;

    iget-object v0, v4, Lk89/b4;->C:Lk89/v;

    invoke-virtual {v0}, Lk89/v;->B()Ljava/lang/Boolean;

    move-result-object v0

    if-eqz v0, :cond_15

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v14

    if-nez v14, :cond_2

    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->CM:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->CN:Ljava/lang/Object;

    iput-boolean v14, v15, Le38/gl;->CG:Z

    const/16 v0, 0xa

    iput-byte v0, v15, Le38/gl;->CK:B

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lk88/kj;

    const/4 v1, 0x4

    invoke-direct {v0, v7, v15, v1}, Lk88/kj;-><init>(Lk88/kk;Lp58/f;B)V

    invoke-virtual {v7, v3, v0}, Lk88/kk;->M(Lk92/b6;Lk88/kj;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_e

    goto/16 :goto_9

    :cond_2
    invoke-interface {v5}, Lg62/c;->F()Lp80/n;

    move-result-object v5

    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    iput-object v4, v15, Le38/gl;->CM:Ljava/lang/Object;

    iput-object v3, v15, Le38/gl;->CN:Ljava/lang/Object;

    iput-object v5, v15, Le38/gl;->CP:Ljava/lang/Object;

    iput-boolean v14, v15, Le38/gl;->CG:Z

    const/16 v0, 0xb

    iput-byte v0, v15, Le38/gl;->CK:B

    iget-object v0, v7, Lk88/kk;->J:Lp93/p;

    invoke-static {v0, v15}, Lp93/v;->B6(Lp93/p;Lp58/f;)Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v8, :cond_13

    :goto_1
    move-object v2, v6

    check-cast v2, Lcom/anthropic/claude/widget/codesessions/q;

    if-eqz v2, :cond_3

    iget-object v0, v2, Lcom/anthropic/claude/widget/codesessions/q;->B:Lk92/b6;

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    const/4 v2, 0x0

    :cond_4
    new-array v10, v10, [Lp80/n;

    const/4 v0, 0x0

    if-eqz v2, :cond_5

    iget-object v0, v2, Lcom/anthropic/claude/widget/codesessions/q;->C:Lp80/n;

    :cond_5
    aput-object v0, v10, v11

    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    iput-object v4, v15, Le38/gl;->CM:Ljava/lang/Object;

    iput-object v3, v15, Le38/gl;->CN:Ljava/lang/Object;

    iput-object v5, v15, Le38/gl;->CP:Ljava/lang/Object;

    iput-object v2, v15, Le38/gl;->JX:Ljava/lang/Object;

    iput-object v10, v15, Le38/gl;->JZ:Ljava/io/Serializable;

    iput-object v10, v15, Le38/gl;->K0:Ljava/lang/Object;

    iput-boolean v14, v15, Le38/gl;->CG:Z

    const/4 v0, 0x1

    iput-boolean v0, v15, Le38/gl;->CH:Z

    const/16 v0, 0xc

    iput-byte v0, v15, Le38/gl;->CK:B

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lk88/db;

    const/4 v1, 0x6

    invoke-direct {v0, v7, v11, v15, v1}, Lk88/db;-><init>(Ljava/lang/Object;ZLp58/f;B)V

    invoke-virtual {v7, v0}, Lk89/bd;->Q(Lk88/db;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v19, v10

    const/4 v0, 0x1

    if-eq v6, v8, :cond_13

    :goto_2
    aput-object v6, v10, v0

    invoke-static/range {v19 .. v19}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->CG(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    move-result-object v6

    check-cast v6, Lp80/n;

    iget-object v0, v12, Landroidx/work/WorkerParameters;->D:Ljava/util/HashSet;

    const-string v1, "code_sessions_widget_refresh_now"

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    if-eqz v6, :cond_7

    invoke-virtual {v5, v6}, Lp80/n;->F(Lp80/n;)J

    move-result-wide v21

    iget-object v10, v12, Landroidx/work/WorkerParameters;->D:Ljava/util/HashSet;

    const-string v6, "code_sessions_widget_refresh_push"

    invoke-virtual {v10, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v10

    sget-wide v19, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->K3:J

    move-wide/from16 v0, v19

    if-nez v10, :cond_6

    sget-wide v0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->K2:J

    const/4 v9, 0x2

    invoke-static {v0, v1, v9}, Lp80/j;->L(JI)J

    move-result-wide v0

    :cond_6
    move-wide/from16 v9, v21

    invoke-static {v9, v10, v0, v1}, Lp80/j;->J(JJ)I

    move-result v0

    if-gez v0, :cond_7

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    move-object/from16 v1, v25

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "code_sessions_widget_refresh: fresh enough"

    move-object/from16 v2, v24

    invoke-static {v1, v0, v2}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    iget-object v0, v12, Landroidx/work/WorkerParameters;->D:Ljava/util/HashSet;

    invoke-virtual {v0, v6}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15

    invoke-static/range {v19 .. v22}, Lp80/j;->B1(JJ)J

    move-result-wide v0

    iget-object v2, v13, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->JZ:Lk89/b5;

    check-cast v2, Lk89/b2;

    invoke-virtual {v2, v0, v1}, Lk89/b2;->D(J)V

    return-object v16

    :cond_7
    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    iput-object v4, v15, Le38/gl;->CM:Ljava/lang/Object;

    iput-object v3, v15, Le38/gl;->CN:Ljava/lang/Object;

    iput-object v5, v15, Le38/gl;->CP:Ljava/lang/Object;

    iput-object v2, v15, Le38/gl;->JX:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->JZ:Ljava/io/Serializable;

    iput-object v11, v15, Le38/gl;->K0:Ljava/lang/Object;

    iput-boolean v14, v15, Le38/gl;->CG:Z

    const/16 v0, 0xd

    iput-byte v0, v15, Le38/gl;->CK:B

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lk89/bc_;

    invoke-direct {v0, v7, v15, v11}, Lk89/bc_;-><init>(Lk89/bd;Lp58/f;B)V

    invoke-virtual {v7, v5, v0}, Lk89/bd;->R(Lp80/n;Lk89/bc_;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v8, :cond_13

    :goto_3
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    move-object/from16 v1, v25

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v6

    iget v0, v12, Landroidx/work/WorkerParameters;->F:I

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    new-instance v0, Lg59/b2;

    const-string v10, "attempt"

    invoke-direct {v0, v10, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v6, v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "code_sessions_widget_refresh: started"

    move-object/from16 v6, v24

    invoke-static {v1, v0, v6}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    invoke-interface/range {v18 .. v18}, Lg12/j;->C()Lp90/b4;

    move-result-object v10

    new-instance v6, Lk87/cz;

    const/4 v0, 0x5

    invoke-direct {v6, v4, v0}, Lk87/cz;-><init>(Ljava/lang/Object;B)V

    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    iput-object v4, v15, Le38/gl;->CM:Ljava/lang/Object;

    iput-object v3, v15, Le38/gl;->CN:Ljava/lang/Object;

    iput-object v5, v15, Le38/gl;->CP:Ljava/lang/Object;

    iput-object v2, v15, Le38/gl;->JX:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->JZ:Ljava/io/Serializable;

    iput-boolean v14, v15, Le38/gl;->CG:Z

    const/16 v0, 0xe

    iput-byte v0, v15, Le38/gl;->CK:B

    invoke-static {v10, v6, v15}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v8, :cond_13

    :goto_4
    check-cast v6, Ld27/g;

    if-eqz v6, :cond_c

    instance-of v0, v6, Ld27/f;

    if-eqz v0, :cond_8

    check-cast v6, Ld27/f;

    iget-object v1, v6, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v1, Lj18/dg2;

    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->CM:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->CN:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->CP:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->JX:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->JZ:Ljava/io/Serializable;

    iput-object v11, v15, Le38/gl;->K0:Ljava/lang/Object;

    iput-boolean v14, v15, Le38/gl;->CG:Z

    const/16 v0, 0xf

    iput-byte v0, v15, Le38/gl;->CK:B

    new-instance v6, Lk80/c;

    const/16 v0, 0x16

    invoke-direct {v6, v13, v15, v0}, Lk80/c;-><init>(Ljava/lang/Object;Lp58/f;B)V

    move-object v0, v13

    invoke-virtual/range {v0 .. v6}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->Q(Lj18/dg2;Lcom/anthropic/claude/widget/codesessions/q;Lk92/b6;Lk89/b4;Lp80/n;Lk80/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_15

    goto/16 :goto_9

    :cond_8
    instance-of v0, v6, Ld27/b;

    if-eqz v0, :cond_b

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    move-object/from16 v1, v25

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v10

    move-object v0, v6

    check-cast v0, Ld27/b;

    iget-object v4, v0, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    iget v5, v0, Ld27/b;->CF:I

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v5}, Ljava/lang/Integer;-><init>(I)V

    new-instance v1, Lg59/b2;

    const-string v2, "status"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v10, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "code_sessions_widget_refresh: failed"

    move-object/from16 v2, v24

    invoke-static {v1, v0, v2}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    sget-object v0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->K4:Ljava/util/Set;

    invoke-static {v5, v0}, Lz7/d;->B3(ILjava/util/Set;)Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-static {v4}, Lc98/n;->G(Lcom/anthropic/claude/api/errors/b;)Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-static {v4}, Lc98/l;->F(Lcom/anthropic/claude/api/errors/b;)Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_9
    check-cast v6, Ld27/d;

    invoke-static {v6, v11}, Ld27/n;->V(Ld27/d;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_15

    :cond_a
    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->CM:Ljava/lang/Object;

    iput-object v3, v15, Le38/gl;->CN:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->CP:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->JX:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->JZ:Ljava/io/Serializable;

    iput-object v11, v15, Le38/gl;->K0:Ljava/lang/Object;

    iput-boolean v14, v15, Le38/gl;->CG:Z

    const/16 v0, 0x10

    iput-byte v0, v15, Le38/gl;->CK:B

    invoke-virtual {v7, v3, v15}, Lk88/kk;->C(Lk92/b6;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v8, :cond_13

    :goto_5
    check-cast v23, Lk92/g;

    invoke-virtual/range {v23 .. v23}, Lk92/g;->C()Lk92/b6;

    move-result-object v0

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15

    goto :goto_6

    :cond_b
    check-cast v6, Ld27/c;

    iget-object v0, v6, Ld27/c;->B:Ljava/lang/Throwable;

    invoke-static {v0}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->P(Ljava/lang/Throwable;)V

    return-object v16

    :cond_c
    invoke-static {}, Lo80/k;->X()V

    return-object v11

    :cond_d
    sget-object v0, Lk88/k8;->CH:Lk88/k8;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    new-instance v0, Lk87/bc_;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Lk87/bc_;-><init>(B)V

    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    iput-byte v2, v15, Le38/gl;->CK:B

    invoke-virtual {v7, v0, v15}, Lk88/kk;->H(Lp69/b;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v8, :cond_13

    :cond_e
    :goto_6
    :pswitch_f
    return-object v17

    :cond_f
    sget-object v0, Lk88/k6;->CH:Lk88/k6;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    check-cast v23, Lk92/g;

    invoke-virtual/range {v23 .. v23}, Lk92/g;->C()Lk92/b6;

    move-result-object v3

    if-eqz v3, :cond_15

    move-object/from16 v0, v23

    invoke-virtual {v0, v3}, Lk92/g;->F(Lk92/b6;)Z

    move-result v0

    if-nez v0, :cond_10

    const/4 v3, 0x0

    :cond_10
    if-eqz v3, :cond_15

    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->CM:Ljava/lang/Object;

    const/4 v0, 0x6

    iput-byte v0, v15, Le38/gl;->CK:B

    invoke-virtual {v7, v3, v15}, Lk88/kk;->C(Lk92/b6;Lp58/f;)Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v8, :cond_13

    :goto_7
    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v16

    :cond_11
    sget-object v0, Lk88/k9;->CH:Lk88/k9;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    instance-of v0, v3, Lk88/k7;

    if-eqz v0, :cond_16

    move-object v0, v3

    check-cast v0, Lk88/k7;

    iput-object v0, v15, Le38/gl;->CL:Ljava/lang/Object;

    const/4 v0, 0x7

    iput-byte v0, v15, Le38/gl;->CK:B

    iget-object v0, v7, Lk88/kk;->J:Lp93/p;

    invoke-static {v0, v15}, Lp93/v;->B6(Lp93/p;Lp58/f;)Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v8, :cond_13

    :goto_8
    check-cast v6, Lcom/anthropic/claude/widget/codesessions/q;

    if-eqz v6, :cond_15

    iget-object v4, v6, Lcom/anthropic/claude/widget/codesessions/q;->B:Lk92/b6;

    if-eqz v4, :cond_15

    iget-object v0, v4, Lk92/b6;->B:Ljava/lang/String;

    check-cast v3, Lk88/k7;

    iget-object v1, v3, Lk88/k7;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    const/4 v4, 0x0

    :cond_12
    if-eqz v4, :cond_15

    iput-object v11, v15, Le38/gl;->CL:Ljava/lang/Object;

    iput-object v11, v15, Le38/gl;->CM:Ljava/lang/Object;

    const/16 v0, 0x8

    iput-byte v0, v15, Le38/gl;->CK:B

    invoke-virtual {v7, v4, v15}, Lk88/kk;->C(Lk92/b6;Lp58/f;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v8, :cond_14

    :cond_13
    :goto_9
    return-object v8

    :cond_14
    :goto_a
    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_15
    return-object v16

    :cond_16
    invoke-static {}, Lo80/k;->X()V

    return-object v11

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_c
        :pswitch_f
        :pswitch_d
        :pswitch_e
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

.method public final Q(Lj18/dg2;Lcom/anthropic/claude/widget/codesessions/q;Lk92/b6;Lk89/b4;Lp80/n;Lk80/c;)Ljava/lang/Object;
    .locals 6

    iget-object v3, p6, Lk80/c;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p6, Lk80/c;->CH:Z

    sget-object v4, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_2

    iget-object v0, p1, Lj18/dg2;->B:Ljava/util/List;

    invoke-static {v0}, Lcom/anthropic/claude/widget/codesessions/p;->B(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p1, Lj18/dg2;->B:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    iget-object v0, p2, Lcom/anthropic/claude/widget/codesessions/q;->D:Ljava/util/List;

    :cond_0
    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    return-object v4

    :cond_1
    new-instance v5, Lcom/anthropic/claude/widget/codesessions/q;

    invoke-direct {v5, p3, p5, v3}, Lcom/anthropic/claude/widget/codesessions/q;-><init>(Lk92/b6;Lp80/n;Ljava/util/List;)V

    new-instance v3, Lk73/j;

    const/16 v0, 0x13

    invoke-direct {v3, p0, p4, p3, v0}, Lk73/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x1

    iput-boolean v0, p6, Lk80/c;->CH:Z

    iget-object v0, p0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->CP:Lk89/bd;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lk88/kj;

    const/4 v2, 0x5

    invoke-direct {v1, v0, p6, v2}, Lk88/kj;-><init>(Lk88/kk;Lp58/f;B)V

    invoke-virtual {v0, v5, v3, v1}, Lk88/kk;->N(Ljava/lang/Object;Lp69/b;Lk88/kj;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_2

    return-object v0

    :cond_2
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "trigger"

    invoke-virtual {p0}, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetRefreshWorker;->M()Lg59/m;

    move-result-object p0

    invoke-static {v0, p0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "wrote"

    invoke-direct {v1, v2, v3}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    const-string v2, "code_sessions_widget_refresh: fetched"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-object v4
.end method
