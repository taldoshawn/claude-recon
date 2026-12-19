.class public final Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;
.super Landroidx/work/CoroutineWorker;
.source "SourceFile"


# static fields
.field public static final K2:J

.field public static final K3:J

.field public static final K4:Ljava/util/Set;


# instance fields
.field public final CM:Lk88/kd;

.field public final CN:Lk92/v;

.field public final CP:Lk92/c5;

.field public final JX:Lk92/b5;

.field public final JZ:Lk92/c0;

.field public final K0:Lg12/j;

.field public final K1:Lg62/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CL:Lp80/m;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v1

    sput-wide v1, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->K2:J

    const/16 v1, 0x1e

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->K3:J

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

    sput-object v0, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->K4:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;Lk88/kd;Lk92/v;Lk92/c5;Lk92/b5;Lk92/c0;Lg12/j;Lg62/c;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    iput-object p3, p0, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->CM:Lk88/kd;

    iput-object p4, p0, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->CN:Lk92/v;

    iput-object p5, p0, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->CP:Lk92/c5;

    iput-object p6, p0, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->JX:Lk92/b5;

    iput-object p7, p0, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->JZ:Lk92/c0;

    iput-object p8, p0, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->K0:Lg12/j;

    iput-object p9, p0, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->K1:Lg62/c;

    return-void
.end method

.method public static P(Ljava/lang/Throwable;)V
    .locals 3

    invoke-static {p0}, Lg59/q;->J(Ljava/lang/Throwable;)Z

    move-result v0

    const-string v2, "usage_widget_refresh: failed"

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

    const/16 v1, 0xe

    invoke-direct {v0, p0, p1, v1}, Lj97/bd;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->L(Lj97/bd;)Ljava/lang/Object;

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

    const/4 v11, 0x6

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

    new-instance v0, Lh34/k7;

    const/16 v1, 0x1b

    invoke-direct {v0, p0, p1, v1}, Lh34/k7;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->N(Lh34/k7;)Ljava/lang/Object;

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
    invoke-static {v1}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->P(Ljava/lang/Throwable;)V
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

    const-string v5, "usage_widget_refresh: stopped"

    const-string v0, "trigger"

    invoke-virtual {p0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->M()Lg59/m;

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
    .locals 3

    iget-object p0, p0, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget-object v2, p0, Landroidx/work/WorkerParameters;->D:Ljava/util/HashSet;

    const-string v0, "usage_widget_refresh_now"

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lg59/m;

    const-string v1, "now"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_0
    const-string v0, "usage_widget_refresh_periodic"

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lg59/m;

    const-string v1, "periodic"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_1
    const-string v0, "usage_widget_refresh_after_reset"

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lg59/m;

    const-string v1, "after_reset"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_2
    const-string v0, "usage_widget_refresh_ring_end"

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Lg59/m;

    const-string v1, "ring_end"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_3
    new-instance v0, Lg59/m;

    const-string v1, "unknown"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public final N(Lh34/k7;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v2, p0

    iget-object v12, v2, Lc08/b0;->CG:Landroidx/work/WorkerParameters;

    iget v11, v12, Landroidx/work/WorkerParameters;->F:I

    move-object/from16 v13, p1

    iget-object v3, v13, Lh34/k7;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v4, v13, Lh34/k7;->CK:B

    const-string v21, "usage_widget_refresh_now"

    const-string v22, "Log"

    const-string v19, "attempt"

    iget-object v0, v2, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->K0:Lg12/j;

    move-object/from16 v20, v0

    iget-object v6, v2, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->K1:Lg62/c;

    iget-object v0, v2, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->CN:Lk92/v;

    move-object/from16 v23, v0

    sget-object v17, Lk92/bv;->CH:Lk92/bv;

    sget-object v16, Lk92/bt;->CH:Lk92/bt;

    const-string v10, "trigger"

    iget-object v7, v2, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->CP:Lk92/c5;

    sget-object v8, Lp59/b;->CF:Lp59/b;

    move-object/from16 v14, v22

    const/4 v5, 0x5

    const/4 v9, 0x0

    const/4 v15, 0x1

    packed-switch v4, :pswitch_data_0

    iget-object v4, v13, Lh34/k7;->CM:Ljava/lang/Object;

    check-cast v4, Lk92/b6;

    iget-object v0, v13, Lh34/k7;->CG:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_6

    :pswitch_0
    iget-object v11, v13, Lh34/k7;->CP:Ljava/lang/Object;

    check-cast v11, Lk92/c2;

    iget-object v6, v13, Lh34/k7;->CN:Ljava/lang/Object;

    check-cast v6, Lp80/n;

    iget-object v0, v13, Lh34/k7;->CG:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_5

    :pswitch_1
    iget-object v6, v13, Lh34/k7;->CN:Ljava/lang/Object;

    check-cast v6, Lp80/n;

    iget-object v4, v13, Lh34/k7;->CM:Ljava/lang/Object;

    check-cast v4, Lk92/b6;

    iget-object v5, v13, Lh34/k7;->CL:Ljava/lang/Object;

    check-cast v5, Lk92/bz;

    iget-object v0, v13, Lh34/k7;->CG:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_4

    :pswitch_2
    iget-object v6, v13, Lh34/k7;->CN:Ljava/lang/Object;

    check-cast v6, Lp80/n;

    iget-object v4, v13, Lh34/k7;->CM:Ljava/lang/Object;

    check-cast v4, Lk92/b6;

    iget-object v5, v13, Lh34/k7;->CL:Ljava/lang/Object;

    check-cast v5, Lk92/bz;

    iget-object v0, v13, Lh34/k7;->CG:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_2

    :pswitch_3
    iget-object v4, v13, Lh34/k7;->CM:Ljava/lang/Object;

    check-cast v4, Lk92/b6;

    iget-object v5, v13, Lh34/k7;->CL:Ljava/lang/Object;

    check-cast v5, Lk92/bz;

    iget-object v0, v13, Lh34/k7;->CG:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_1

    :pswitch_4
    iget-object v0, v13, Lh34/k7;->CG:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    return-object v17

    :pswitch_5
    iget-object v0, v13, Lh34/k7;->CG:Ljava/lang/Object;

    check-cast v0, Lk88/k7;

    check-cast v0, Lg16/b2;

    goto/16 :goto_0

    :pswitch_6
    iget-object v0, v13, Lh34/k7;->CL:Ljava/lang/Object;

    check-cast v0, Lk92/bz;

    check-cast v0, Lk92/b6;

    goto/16 :goto_a

    :pswitch_7
    iget-object v4, v13, Lh34/k7;->CG:Ljava/lang/Object;

    check-cast v4, Lk88/k7;

    goto/16 :goto_8

    :pswitch_8
    iget-object v0, v13, Lh34/k7;->CL:Ljava/lang/Object;

    check-cast v0, Lk92/bz;

    check-cast v0, Lk92/b6;

    goto/16 :goto_7

    :pswitch_9
    iput-byte v15, v13, Lh34/k7;->CK:B

    iget-object v0, v2, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->JX:Lk92/b5;

    check-cast v0, Lk92/c;

    invoke-virtual {v0, v13}, Lk92/c;->B(Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v8, :cond_16

    :pswitch_a
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "usage_widget_refresh: no widget placed"

    new-array v1, v9, [Lg59/b2;

    invoke-static {v0, v1, v14}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-object v17

    :cond_0
    invoke-interface {v6}, Lg62/c;->F()Lp80/n;

    move-result-object v0

    const/4 v1, 0x2

    iput-byte v1, v13, Lh34/k7;->CK:B

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lj97/bd;

    const/16 v3, 0xa

    invoke-direct {v1, v7, v13, v3}, Lj97/bd;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v7, v0, v1}, Lk88/kk;->K(Lp80/n;Lj97/bd;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v8, :cond_16

    :pswitch_b
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "usage_widget_refresh: app not opened for too long, schedule down"

    invoke-static {v1, v0, v14}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-object v17

    :cond_1
    const/4 v0, 0x3

    iput-byte v0, v13, Lh34/k7;->CK:B

    iget-object v0, v2, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->CM:Lk88/kd;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lk88/db;

    invoke-direct {v1, v0, v9, v13, v5}, Lk88/db;-><init>(Ljava/lang/Object;ZLp58/f;B)V

    invoke-virtual {v0, v9, v1}, Lk88/kd;->C(ZLk88/db;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v8, :cond_16

    :pswitch_c
    move-object v4, v3

    check-cast v4, Lk88/kb;

    instance-of v0, v4, Lk88/k5;

    if-eqz v0, :cond_10

    check-cast v4, Lk88/k5;

    iget-object v0, v4, Lk88/k5;->B:Lg16/b2;

    iput-object v9, v13, Lh34/k7;->CG:Ljava/lang/Object;

    const/4 v1, 0x7

    iput-byte v1, v13, Lh34/k7;->CK:B

    invoke-interface/range {v20 .. v20}, Lg12/j;->B()Lp90/b4;

    move-result-object v1

    new-instance v3, Li34/n;

    const/16 v4, 0xe

    invoke-direct {v3, v0, v4}, Li34/n;-><init>(Lg16/b2;B)V

    invoke-static {v1, v3, v13}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v8, :cond_16

    :goto_0
    move-object v5, v3

    check-cast v5, Lk92/bz;

    iget-object v4, v5, Lk92/bz;->B:Lk92/b6;

    iget-object v0, v5, Lk92/bz;->D:Ljava/lang/Boolean;

    if-nez v0, :cond_2

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "usage_widget_refresh: no flag values"

    new-array v1, v9, [Lg59/b2;

    invoke-static {v0, v1, v14}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-object v16

    :cond_2
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "usage_widget_refresh: flags off"

    new-array v1, v9, [Lg59/b2;

    invoke-static {v0, v1, v14}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    iput-object v9, v13, Lh34/k7;->CG:Ljava/lang/Object;

    iput-object v9, v13, Lh34/k7;->CL:Ljava/lang/Object;

    iput-object v9, v13, Lh34/k7;->CM:Ljava/lang/Object;

    const/16 v0, 0x8

    iput-byte v0, v13, Lh34/k7;->CK:B

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lk88/kj;

    const/4 v1, 0x4

    invoke-direct {v0, v7, v13, v1}, Lk88/kj;-><init>(Lk88/kk;Lp58/f;B)V

    invoke-virtual {v7, v4, v0}, Lk88/kk;->M(Lk92/b6;Lk88/kj;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_c

    goto/16 :goto_9

    :cond_3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    new-instance v3, Lk87/cg;

    const/16 v0, 0x9

    invoke-direct {v3, v2, v5, v0}, Lk87/cg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v9, v13, Lh34/k7;->CG:Ljava/lang/Object;

    iput-object v5, v13, Lh34/k7;->CL:Ljava/lang/Object;

    iput-object v4, v13, Lh34/k7;->CM:Ljava/lang/Object;

    iput-byte v0, v13, Lh34/k7;->CK:B

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lk88/kj;

    invoke-direct {v0, v7, v13, v15}, Lk88/kj;-><init>(Lk88/kk;Lp58/f;B)V

    invoke-virtual {v7, v4, v3, v0}, Lk88/kk;->F(Lk92/b6;Lp69/b;Lk88/kj;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v8, :cond_16

    :goto_1
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v6}, Lg62/c;->F()Lp80/n;

    move-result-object v6

    iget-object v0, v12, Landroidx/work/WorkerParameters;->D:Ljava/util/HashSet;

    move-object/from16 v1, v21

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    iput-object v9, v13, Lh34/k7;->CG:Ljava/lang/Object;

    iput-object v5, v13, Lh34/k7;->CL:Ljava/lang/Object;

    iput-object v4, v13, Lh34/k7;->CM:Ljava/lang/Object;

    iput-object v6, v13, Lh34/k7;->CN:Ljava/lang/Object;

    const/16 v0, 0xa

    iput-byte v0, v13, Lh34/k7;->CK:B

    iget-object v0, v7, Lk88/kk;->J:Lp93/p;

    invoke-static {v0, v13}, Lp93/v;->B6(Lp93/p;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v8, :cond_16

    :goto_2
    check-cast v3, Lk92/c2;

    sget v0, Lk92/c3;->C:I

    if-eqz v3, :cond_7

    iget-object v0, v3, Lk92/c2;->B:Lk92/b6;

    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, v3, Lk92/c2;->C:Lp80/n;

    invoke-virtual {v6, v0}, Lp80/n;->F(Lp80/n;)J

    move-result-wide v14

    const-wide/16 v0, 0x0

    invoke-static {v14, v15, v0, v1}, Lp80/j;->J(JJ)I

    move-result v18

    if-ltz v18, :cond_7

    sget-wide v0, Lk92/c3;->B:J

    invoke-static {v14, v15, v0, v1}, Lp80/j;->J(JJ)I

    move-result v0

    if-gez v0, :cond_7

    iget-object v0, v3, Lk92/c2;->D:Ljava/util/List;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6

    :cond_4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_5
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk92/bc_;

    iget-object v0, v0, Lk92/bc_;->G:Lp80/n;

    if-eqz v0, :cond_5

    iget-object v1, v3, Lk92/c2;->C:Lp80/n;

    invoke-virtual {v0, v1}, Lp80/n;->B(Lp80/n;)I

    move-result v1

    if-lez v1, :cond_5

    invoke-virtual {v0, v6}, Lp80/n;->B(Lp80/n;)I

    move-result v0

    if-gtz v0, :cond_5

    goto :goto_3

    :cond_6
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v11}, Ljava/lang/Integer;-><init>(I)V

    new-instance v2, Lg59/b2;

    move-object/from16 v3, v19

    invoke-direct {v2, v3, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0, v2}, [Lg59/b2;

    move-result-object v0

    const-string v1, "usage_widget_refresh: fresh enough"

    move-object/from16 v2, v22

    invoke-static {v1, v0, v2}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-object v16

    :cond_7
    :goto_3
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v11}, Ljava/lang/Integer;-><init>(I)V

    new-instance v3, Lg59/b2;

    move-object/from16 v11, v19

    invoke-direct {v3, v11, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0, v3}, [Lg59/b2;

    move-result-object v0

    const-string v1, "usage_widget_refresh: started"

    move-object/from16 v3, v22

    invoke-static {v1, v0, v3}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    invoke-interface/range {v20 .. v20}, Lg12/j;->C()Lp90/b4;

    move-result-object v14

    new-instance v3, Lk88/f4;

    const/4 v0, 0x4

    invoke-direct {v3, v5, v4, v0}, Lk88/f4;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v9, v13, Lh34/k7;->CG:Ljava/lang/Object;

    iput-object v5, v13, Lh34/k7;->CL:Ljava/lang/Object;

    iput-object v4, v13, Lh34/k7;->CM:Ljava/lang/Object;

    iput-object v6, v13, Lh34/k7;->CN:Ljava/lang/Object;

    const/16 v0, 0xb

    iput-byte v0, v13, Lh34/k7;->CK:B

    invoke-static {v14, v3, v13}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v8, :cond_16

    :goto_4
    check-cast v3, Ld27/g;

    if-eqz v3, :cond_e

    instance-of v0, v3, Ld27/f;

    if-eqz v0, :cond_9

    check-cast v3, Ld27/f;

    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ld33/bm;

    invoke-static {v0, v4, v6}, Lj77/b8;->BR(Ld33/bm;Lk92/b6;Lp80/n;)Lk92/c2;

    move-result-object v11

    new-instance v3, Lk73/j;

    const/16 v0, 0x14

    invoke-direct {v3, v2, v5, v4, v0}, Lk73/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v9, v13, Lh34/k7;->CG:Ljava/lang/Object;

    iput-object v9, v13, Lh34/k7;->CL:Ljava/lang/Object;

    iput-object v9, v13, Lh34/k7;->CM:Ljava/lang/Object;

    iput-object v6, v13, Lh34/k7;->CN:Ljava/lang/Object;

    iput-object v11, v13, Lh34/k7;->CP:Ljava/lang/Object;

    const/16 v0, 0xc

    iput-byte v0, v13, Lh34/k7;->CK:B

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lk88/kj;

    const/4 v1, 0x5

    invoke-direct {v0, v7, v13, v1}, Lk88/kj;-><init>(Lk88/kk;Lp58/f;B)V

    invoke-virtual {v7, v11, v3, v0}, Lk88/kk;->N(Ljava/lang/Object;Lp69/b;Lk88/kj;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v8, :cond_16

    :goto_5
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v17

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v4, "wrote"

    invoke-direct {v1, v4, v3}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "usage_widget_refresh: fetched"

    move-object/from16 v3, v22

    invoke-static {v1, v0, v3}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    if-eqz v17, :cond_18

    iget-object v0, v12, Landroidx/work/WorkerParameters;->D:Ljava/util/HashSet;

    move-object/from16 v1, v21

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object v0, v2, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->JZ:Lk92/c0;

    check-cast v0, Lk92/bs;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lk92/bs;->C(Z)V

    :cond_8
    new-instance v0, Lk92/bw;

    invoke-static {v11, v6}, Lk92/c3;->B(Lk92/c2;Lp80/n;)Lp80/n;

    move-result-object v1

    invoke-direct {v0, v1}, Lk92/bw;-><init>(Lp80/n;)V

    return-object v0

    :cond_9
    instance-of v0, v3, Ld27/b;

    if-eqz v0, :cond_d

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v12

    move-object v0, v3

    check-cast v0, Ld27/b;

    iget-object v5, v0, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    iget v6, v0, Ld27/b;->CF:I

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v6}, Ljava/lang/Integer;-><init>(I)V

    new-instance v10, Lg59/b2;

    const-string v1, "status"

    invoke-direct {v10, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v5}, Lc98/n;->H(Lcom/anthropic/claude/api/errors/b;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "edge"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v12, v10, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "usage_widget_refresh: failed"

    move-object/from16 v2, v22

    invoke-static {v1, v0, v2}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    sget-object v0, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->K4:Ljava/util/Set;

    invoke-static {v6, v0}, Lz7/d;->B3(ILjava/util/Set;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-static {v5}, Lc98/n;->G(Lcom/anthropic/claude/api/errors/b;)Z

    move-result v0

    if-nez v0, :cond_b

    :cond_a
    check-cast v3, Ld27/d;

    invoke-static {v3, v9}, Ld27/n;->V(Ld27/d;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_18

    :cond_b
    iput-object v9, v13, Lh34/k7;->CG:Ljava/lang/Object;

    iput-object v9, v13, Lh34/k7;->CL:Ljava/lang/Object;

    iput-object v4, v13, Lh34/k7;->CM:Ljava/lang/Object;

    iput-object v9, v13, Lh34/k7;->CN:Ljava/lang/Object;

    const/16 v0, 0xd

    iput-byte v0, v13, Lh34/k7;->CK:B

    invoke-virtual {v7, v4, v13}, Lk88/kk;->C(Lk92/b6;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v8, :cond_16

    :goto_6
    check-cast v23, Lk92/g;

    invoke-virtual/range {v23 .. v23}, Lk92/g;->C()Lk92/b6;

    move-result-object v0

    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_18

    :cond_c
    return-object v17

    :cond_d
    check-cast v3, Ld27/c;

    iget-object v0, v3, Ld27/c;->B:Ljava/lang/Throwable;

    invoke-static {v0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->P(Ljava/lang/Throwable;)V

    return-object v16

    :cond_e
    invoke-static {}, Lo80/k;->X()V

    return-object v9

    :cond_f
    invoke-static {}, Lo80/k;->X()V

    return-object v9

    :cond_10
    sget-object v0, Lk88/k8;->CH:Lk88/k8;

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "usage_widget_refresh: signed out"

    invoke-static {v1, v0, v14}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-object v17

    :cond_11
    sget-object v0, Lk88/k6;->CH:Lk88/k6;

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    check-cast v23, Lk92/g;

    invoke-virtual/range {v23 .. v23}, Lk92/g;->C()Lk92/b6;

    move-result-object v3

    if-eqz v3, :cond_18

    move-object/from16 v0, v23

    invoke-virtual {v0, v3}, Lk92/g;->F(Lk92/b6;)Z

    move-result v0

    if-nez v0, :cond_12

    const/4 v3, 0x0

    :cond_12
    if-eqz v3, :cond_18

    iput-object v9, v13, Lh34/k7;->CG:Ljava/lang/Object;

    iput-object v9, v13, Lh34/k7;->CL:Ljava/lang/Object;

    const/4 v0, 0x4

    iput-byte v0, v13, Lh34/k7;->CK:B

    invoke-virtual {v7, v3, v13}, Lk88/kk;->C(Lk92/b6;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v8, :cond_16

    :goto_7
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v16

    :cond_13
    sget-object v0, Lk88/k9;->CH:Lk88/k9;

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "usage_widget_refresh: session not restored"

    invoke-static {v1, v0, v14}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-object v16

    :cond_14
    instance-of v0, v4, Lk88/k7;

    if-eqz v0, :cond_19

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/widget/usage/UsageWidgetRefreshWorker;->M()Lg59/m;

    move-result-object v0

    invoke-static {v10, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "usage_widget_refresh: sign-in ended"

    invoke-static {v1, v0, v14}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    move-object v0, v4

    check-cast v0, Lk88/k7;

    iput-object v0, v13, Lh34/k7;->CG:Ljava/lang/Object;

    iput-byte v5, v13, Lh34/k7;->CK:B

    iget-object v0, v7, Lk88/kk;->J:Lp93/p;

    invoke-static {v0, v13}, Lp93/v;->B6(Lp93/p;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v8, :cond_16

    :goto_8
    check-cast v3, Lk92/c2;

    if-eqz v3, :cond_18

    iget-object v3, v3, Lk92/c2;->B:Lk92/b6;

    if-eqz v3, :cond_18

    iget-object v0, v3, Lk92/b6;->B:Ljava/lang/String;

    check-cast v4, Lk88/k7;

    iget-object v1, v4, Lk88/k7;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    const/4 v3, 0x0

    :cond_15
    if-eqz v3, :cond_18

    iput-object v9, v13, Lh34/k7;->CG:Ljava/lang/Object;

    iput-object v9, v13, Lh34/k7;->CL:Ljava/lang/Object;

    const/4 v0, 0x6

    iput-byte v0, v13, Lh34/k7;->CK:B

    invoke-virtual {v7, v3, v13}, Lk88/kk;->C(Lk92/b6;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v8, :cond_17

    :cond_16
    :goto_9
    return-object v8

    :cond_17
    :goto_a
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_18
    return-object v16

    :cond_19
    invoke-static {}, Lo80/k;->X()V

    return-object v9

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_a
        :pswitch_b
        :pswitch_c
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
